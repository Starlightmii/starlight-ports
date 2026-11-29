package com.oplus.channel.server;

import android.content.Context;
import com.oplus.channel.server.factory.PullerFactory;
import com.oplus.channel.server.factory.SystemApiClient;
import com.oplus.channel.server.provider.IServerProvider;
import com.oplus.channel.server.utils.AsyncCallExecutor;
import com.oplus.channel.server.utils.LogUtil;
import com.oplus.channel.server.utils.ServerDI;
import com.oplus.channel.server.utils.WorkHandler;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Result;
import kotlin.Unit;
import kotlin.a;
import kotlin.b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes.dex */
public final class ServerChannel {
    public static final String TAG = "ServerChannel";
    private static SystemApiClient systemApiClient;
    public static final ServerChannel INSTANCE = new ServerChannel();
    private static final AtomicInteger seqInt = new AtomicInteger(1);
    private static final ConcurrentHashMap<String, IServerImpl> serverMap = new ConcurrentHashMap<>();
    private static final AtomicBoolean isInitialed = new AtomicBoolean(false);

    private ServerChannel() {
    }

    public static /* synthetic */ void initChannel$default(ServerChannel serverChannel, Context context, SystemApiClient systemApiClient2, int i, Object obj) {
        if ((i & 2) != 0) {
            systemApiClient2 = null;
        }
        serverChannel.initChannel(context, systemApiClient2);
    }

    private final void initChannelWithContext(SystemApiClient systemApiClient2, final Context context) {
        Object objA;
        synchronized (serverMap) {
            LogUtil.i(TAG, "initChannelWithContext");
            try {
                systemApiClient = systemApiClient2;
                ServerDI serverDI = ServerDI.INSTANCE;
                final Function0<Context> function0 = new Function0<Context>() { // from class: com.oplus.channel.server.ServerChannel$initChannelWithContext$1$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    public final Context invoke() {
                        return context;
                    }
                };
                if (serverDI.getSingleInstanceMap().get(Reflection.getOrCreateKotlinClass(Context.class)) != null) {
                    throw new IllegalStateException("Object of the same class type are injected");
                }
                serverDI.getSingleInstanceMap().put(Reflection.getOrCreateKotlinClass(Context.class), a.b(new Function0<Context>() { // from class: com.oplus.channel.server.ServerChannel$initChannelWithContext$lambda-7$lambda-5$$inlined$single$1
                    {
                        super(0);
                    }

                    /* JADX WARN: Type inference failed for: r0v2, types: [android.content.Context, java.lang.Object] */
                    @Override // kotlin.jvm.functions.Function0
                    public final Context invoke() {
                        return function0.invoke();
                    }
                }));
                ServerChannel$initChannelWithContext$1$1$2 serverChannel$initChannelWithContext$1$1$2 = new Function1<List<? extends Object>, IClientPuller>() { // from class: com.oplus.channel.server.ServerChannel$initChannelWithContext$1$1$2
                    @Override // kotlin.jvm.functions.Function1
                    public final IClientPuller invoke(List<? extends Object> it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        LogUtil.i(ServerChannel.TAG, "initChannelWithContext,factory<IClientPuller>");
                        PullerFactory pullerFactory = PullerFactory.INSTANCE;
                        ServerDI serverDI2 = ServerDI.INSTANCE;
                        Object obj = it.get(0);
                        if (obj == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                        String str = (String) obj;
                        Object obj2 = it.get(1);
                        if (obj2 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                        String str2 = (String) obj2;
                        Object obj3 = it.get(2);
                        if (obj3 != null) {
                            return pullerFactory.createPuller(str, str2, (ClientConfig) obj3);
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.oplus.channel.server.ClientConfig");
                    }
                };
                if (serverDI.getFactoryInstanceMap().get(Reflection.getOrCreateKotlinClass(IClientPuller.class)) != null) {
                    throw new IllegalStateException("Factory of the same class type are injected");
                }
                serverDI.getFactoryInstanceMap().put(Reflection.getOrCreateKotlinClass(IClientPuller.class), serverChannel$initChannelWithContext$1$1$2);
                AsyncCallExecutor.Companion.getINSTANCE().run(TAG, new Function0<Unit>() { // from class: com.oplus.channel.server.ServerChannel$initChannelWithContext$1$1$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        LogUtil.registerDebugContentObserver(context);
                    }
                });
                objA = Unit.a;
                Throwable thA = Result.a(objA);
                if (thA != null) {
                    LogUtil.e(TAG, Intrinsics.stringPlus("initChannelWithContext e:", thA.getMessage()));
                }
            } catch (Throwable th) {
                objA = b.a(th);
            }
        }
    }

    public final IServerBusiness createBusinessServer(String serverAuthority) {
        IServerImpl iServerImpl;
        Intrinsics.checkNotNullParameter(serverAuthority, "serverAuthority");
        ConcurrentHashMap<String, IServerImpl> concurrentHashMap = serverMap;
        synchronized (concurrentHashMap) {
            if (concurrentHashMap.containsKey(serverAuthority)) {
                throw new IllegalStateException("cannot create a same name Server!");
            }
            LogUtil.i(TAG, Intrinsics.stringPlus("createBusinessServer, serverAuthority=", serverAuthority));
            iServerImpl = new IServerImpl(serverAuthority);
            concurrentHashMap.put(serverAuthority, iServerImpl);
        }
        return iServerImpl;
    }

    public final boolean destroyBusinessServer(String serverAuthority) {
        boolean z;
        Intrinsics.checkNotNullParameter(serverAuthority, "serverAuthority");
        ConcurrentHashMap<String, IServerImpl> concurrentHashMap = serverMap;
        synchronized (concurrentHashMap) {
            LogUtil.i(TAG, Intrinsics.stringPlus("destroyBusinessServer, serverAuthority=", serverAuthority));
            IServerImpl iServerImplRemove = concurrentHashMap.remove(serverAuthority);
            if (iServerImplRemove != null) {
                iServerImplRemove.destroy();
            }
            z = iServerImplRemove != null;
        }
        return z;
    }

    public final void destroyServer() {
        ConcurrentHashMap<String, IServerImpl> concurrentHashMap = serverMap;
        synchronized (concurrentHashMap) {
            try {
                int i = 0;
                if (isInitialed.compareAndSet(true, false)) {
                    LogUtil.i(TAG, "destroyServer");
                    WorkHandler.Companion.getInstance().quitSafely();
                    Enumeration<String> enumerationKeys = concurrentHashMap.keys();
                    Intrinsics.checkNotNullExpressionValue(enumerationKeys, "serverMap.keys()");
                    ArrayList list = Collections.list(enumerationKeys);
                    Intrinsics.checkNotNullExpressionValue(list, "java.util.Collections.list(this)");
                    int size = list.size();
                    while (i < size) {
                        Object obj = list.get(i);
                        i++;
                        String it = (String) obj;
                        ServerChannel serverChannel = INSTANCE;
                        Intrinsics.checkNotNullExpressionValue(it, "it");
                        serverChannel.destroyBusinessServer(it);
                    }
                    ServerDI.INSTANCE.destroy();
                } else {
                    LogUtil.w(TAG, "destroyServer, not need to destroy");
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final AtomicInteger getSeqInt() {
        return seqInt;
    }

    public final IServerProvider getServerProviderByAuthority(String serverAuthority) {
        Intrinsics.checkNotNullParameter(serverAuthority, "serverAuthority");
        ConcurrentHashMap<String, IServerImpl> concurrentHashMap = serverMap;
        IServerImpl iServerImpl = concurrentHashMap.get(serverAuthority);
        if (iServerImpl == null) {
            StringBuilder sbO = com.heytap.log.a.o("getServerProviderByAuthority, server == null, serverAuthority=", serverAuthority, ", serverMap=");
            sbO.append(concurrentHashMap.keys());
            sbO.append(", ");
            sbO.append(kotlin.collections.a.N(concurrentHashMap));
            LogUtil.d(TAG, sbO.toString());
        }
        return iServerImpl;
    }

    public final SystemApiClient getSystemApiClient() {
        return systemApiClient;
    }

    public final void initChannel(Context context, SystemApiClient systemApiClient2) {
        Intrinsics.checkNotNullParameter(context, "context");
        synchronized (serverMap) {
            try {
                LogUtil.i(TAG, "initChannel by Context");
                if (isInitialed.compareAndSet(false, true)) {
                    INSTANCE.initChannelWithContext(systemApiClient2, context);
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final AtomicBoolean isChannelInitialed() {
        return isInitialed;
    }

    public static /* synthetic */ void initChannel$default(ServerChannel serverChannel, IUserContext iUserContext, SystemApiClient systemApiClient2, int i, Object obj) {
        if ((i & 2) != 0) {
            systemApiClient2 = null;
        }
        serverChannel.initChannel(iUserContext, systemApiClient2);
    }

    public final void initChannel(final IUserContext userContext, SystemApiClient systemApiClient2) {
        Object objA;
        Intrinsics.checkNotNullParameter(userContext, "userContext");
        synchronized (serverMap) {
            LogUtil.i(TAG, "initChannel by IUserContext");
            try {
                if (isInitialed.compareAndSet(false, true)) {
                    ServerDI serverDI = ServerDI.INSTANCE;
                    final Function0<IUserContext> function0 = new Function0<IUserContext>() { // from class: com.oplus.channel.server.ServerChannel$initChannel$2$1$1
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final IUserContext invoke() {
                            return userContext;
                        }
                    };
                    if (serverDI.getSingleInstanceMap().get(Reflection.getOrCreateKotlinClass(IUserContext.class)) == null) {
                        serverDI.getSingleInstanceMap().put(Reflection.getOrCreateKotlinClass(IUserContext.class), a.b(new Function0<IUserContext>() { // from class: com.oplus.channel.server.ServerChannel$initChannel$lambda-4$lambda-1$$inlined$single$1
                            {
                                super(0);
                            }

                            /* JADX WARN: Type inference failed for: r0v2, types: [com.oplus.channel.server.IUserContext, java.lang.Object] */
                            @Override // kotlin.jvm.functions.Function0
                            public final IUserContext invoke() {
                                return function0.invoke();
                            }
                        }));
                        INSTANCE.initChannelWithContext(systemApiClient2, userContext.getContext());
                    } else {
                        throw new IllegalStateException("Object of the same class type are injected");
                    }
                }
                objA = Unit.a;
            } catch (Throwable th) {
                objA = b.a(th);
            }
            Throwable thA = Result.a(objA);
            if (thA != null) {
                try {
                    ServerDI serverDI2 = ServerDI.INSTANCE;
                    final Function0<IUserContext> function1 = new Function0<IUserContext>() { // from class: com.oplus.channel.server.ServerChannel$initChannel$2$2$1$1
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final IUserContext invoke() {
                            return userContext;
                        }
                    };
                    if (serverDI2.getSingleInstanceMap().get(Reflection.getOrCreateKotlinClass(IUserContext.class)) == null) {
                        serverDI2.getSingleInstanceMap().put(Reflection.getOrCreateKotlinClass(IUserContext.class), a.b(new Function0<IUserContext>() { // from class: com.oplus.channel.server.ServerChannel$initChannel$lambda-4$lambda-3$lambda-2$$inlined$single$1
                            {
                                super(0);
                            }

                            /* JADX WARN: Type inference failed for: r0v2, types: [com.oplus.channel.server.IUserContext, java.lang.Object] */
                            @Override // kotlin.jvm.functions.Function0
                            public final IUserContext invoke() {
                                return function1.invoke();
                            }
                        }));
                        INSTANCE.initChannelWithContext(systemApiClient2, userContext.getContext());
                        Unit unit = Unit.a;
                        LogUtil.e(TAG, Intrinsics.stringPlus("initChannel e:", thA.getMessage()));
                    } else {
                        throw new IllegalStateException("Object of the same class type are injected");
                    }
                } catch (Throwable th2) {
                    b.a(th2);
                }
            }
        }
    }
}
