package com.oplus.channel.server;

import com.oplus.channel.server.data.Command;
import com.oplus.channel.server.provider.IServerProvider;
import com.oplus.channel.server.utils.DIValue;
import com.oplus.channel.server.utils.LogUtil;
import com.oplus.channel.server.utils.ServerDI;
import com.oplus.systemui.plugins.r8.F2;
import com.oplus.systemui.plugins.r8.Pd;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes.dex */
public final class IServerImpl extends IServerBusiness implements IServerProvider {
    static final /* synthetic */ Pd[] $$delegatedProperties = {Reflection.property0(new PropertyReference0Impl(IServerImpl.class, "puller", "<v#0>", 0))};
    public static final Companion Companion = new Companion(null);
    public static final String TAG = "IServerImpl";
    private volatile int _idleState;
    private final ConcurrentHashMap<String, ClientProxy> clientMap;
    private final String serverAuthority;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public IServerImpl(String serverAuthority) {
        Intrinsics.checkNotNullParameter(serverAuthority, "serverAuthority");
        this.serverAuthority = serverAuthority;
        this._idleState = -1;
        this.clientMap = new ConcurrentHashMap<>();
    }

    /* JADX INFO: renamed from: createClientProxy$lambda-1$lambda-0, reason: not valid java name */
    private static final IClientPuller m7createClientProxy$lambda1$lambda0(DIValue<IClientPuller> dIValue) {
        return dIValue.getValue(null, $$delegatedProperties[0]);
    }

    @Override // com.oplus.channel.server.IServerBusiness
    public ClientProxy createClientProxy(String clientName, ClientConfig config, ICommandHandler iCommandHandler) {
        Intrinsics.checkNotNullParameter(clientName, "clientName");
        Intrinsics.checkNotNullParameter(config, "config");
        LogUtil.d(TAG, "createClientProxy clientName = [" + clientName + "], config = [" + config + ']');
        synchronized (this.clientMap) {
            if (this.clientMap.containsKey(clientName)) {
                LogUtil.e(TAG, "createClientProxy error! We've created it ! clientName = [" + clientName + "],");
                ClientProxy clientProxy = this.clientMap.get(clientName);
                Intrinsics.checkNotNull(clientProxy);
                Intrinsics.checkNotNullExpressionValue(clientProxy, "clientMap[clientName]!!");
                return clientProxy;
            }
            LogUtil.i(TAG, "createClientProxy,injectFactory<IClientPuller>,serverAuthority:" + this.serverAuthority + ",clientName = [" + clientName + "], config = [" + config + ']');
            ServerDI serverDI = ServerDI.INSTANCE;
            Object[] objArr = {this.serverAuthority, clientName, config};
            if (serverDI.getFactoryInstanceMap().get(Reflection.getOrCreateKotlinClass(IClientPuller.class)) == null) {
                throw new IllegalStateException("the class are not injected");
            }
            Function1<List<? extends Object>, ?> function1 = serverDI.getFactoryInstanceMap().get(Reflection.getOrCreateKotlinClass(IClientPuller.class));
            if (function1 == null) {
                throw new IllegalStateException("the factory are not injected");
            }
            ClientProxyImpl clientProxyImpl = new ClientProxyImpl(clientName, m7createClientProxy$lambda1$lambda0(new DIValue(function1.invoke(F2.W(objArr)))), config, iCommandHandler);
            this.clientMap.put(clientName, clientProxyImpl);
            return clientProxyImpl;
        }
    }

    public final void destroy() {
        synchronized (this.clientMap) {
            try {
                LogUtil.i(TAG, "destroy");
                Enumeration<String> enumerationKeys = this.clientMap.keys();
                Intrinsics.checkNotNullExpressionValue(enumerationKeys, "clientMap.keys()");
                ArrayList list = Collections.list(enumerationKeys);
                Intrinsics.checkNotNullExpressionValue(list, "java.util.Collections.list(this)");
                int size = list.size();
                int i = 0;
                while (i < size) {
                    Object obj = list.get(i);
                    i++;
                    String it = (String) obj;
                    Intrinsics.checkNotNullExpressionValue(it, "it");
                    destroyClientProxy(it);
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.oplus.channel.server.IServerBusiness
    public boolean destroyClientProxy(String clientName) {
        boolean z;
        Intrinsics.checkNotNullParameter(clientName, "clientName");
        synchronized (this.clientMap) {
            LogUtil.i(TAG, Intrinsics.stringPlus("destroyClientProxy, clientName=", clientName));
            ClientProxy clientProxyRemove = this.clientMap.remove(clientName);
            z = false;
            if (clientProxyRemove != null) {
                ClientProxy.DefaultImpls.destroy$default(clientProxyRemove, false, 1, null);
                z = true;
            }
        }
        return z;
    }

    @Override // com.oplus.channel.server.provider.IServerProvider
    public List<Command> getCommandList(String clientName) {
        Intrinsics.checkNotNullParameter(clientName, "clientName");
        ClientProxy clientProxy = this.clientMap.get(clientName);
        LogUtil.i(TAG, "getCommandList, clientName=" + clientName + ", clientProxy=" + clientProxy);
        List<Command> commandList = clientProxy == null ? null : clientProxy.getCommandList();
        return commandList == null ? EmptyList.b : commandList;
    }

    @Override // com.oplus.channel.server.provider.IServerProvider
    public int getIdleState() {
        return this._idleState;
    }

    @Override // com.oplus.channel.server.IServerBusiness
    public void markIdle() {
        this._idleState = -1;
    }

    @Override // com.oplus.channel.server.provider.IServerProvider
    public List<Command> pullCommand(String clientName) {
        Intrinsics.checkNotNullParameter(clientName, "clientName");
        ClientProxy clientProxy = this.clientMap.get(clientName);
        LogUtil.i(TAG, "pullCommand, clientName=" + clientName + ", clientProxy=" + clientProxy);
        List<Command> listPullCommand$default = clientProxy != null ? ClientProxy.DefaultImpls.pullCommand$default(clientProxy, false, 1, null) : null;
        return listPullCommand$default == null ? EmptyList.b : listPullCommand$default;
    }

    @Override // com.oplus.channel.server.provider.IServerProvider
    public void runCallback(String clientName, String callbackId, byte[] data) {
        Intrinsics.checkNotNullParameter(clientName, "clientName");
        Intrinsics.checkNotNullParameter(callbackId, "callbackId");
        Intrinsics.checkNotNullParameter(data, "data");
        ClientProxy clientProxy = this.clientMap.get(clientName);
        LogUtil.i(TAG, "runCallback, clientName=" + clientName + ", clientProxy=" + clientProxy);
        if (clientProxy == null) {
            return;
        }
        clientProxy.runCallback(callbackId, data);
    }

    @Override // com.oplus.channel.server.IServerBusiness
    public void unMarkIdle() {
        this._idleState = 0;
    }
}
