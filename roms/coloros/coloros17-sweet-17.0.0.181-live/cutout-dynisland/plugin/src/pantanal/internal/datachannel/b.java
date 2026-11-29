package pantanal.internal.datachannel;

import android.content.Context;
import com.oplus.channel.server.ClientConfig;
import com.oplus.channel.server.ClientProxy;
import com.oplus.channel.server.IServerBusiness;
import com.oplus.channel.server.IUserContext;
import com.oplus.channel.server.ServerChannel;
import com.oplus.channel.server.factory.SystemApiClient;
import com.oplus.pantanal.log.common.ILog;
import com.oplus.systemui.plugins.r8.AbstractC0264ih;
import com.oplus.systemui.plugins.r8.AbstractC0510rc;
import com.oplus.systemui.plugins.r8.E6;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.Nh;
import com.oplus.systemui.plugins.r8.Oh;
import com.oplus.utrace.lib.PackageNames;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import pantanal.app.bean.Entrance;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static final E6 j = new E6();
    public static Context k;
    public static volatile b l;
    public final Entrance a;
    public IServerBusiness g;
    public volatile Nh h;
    public final ClientConfig b = new ClientConfig(PackageNames.ASSISTANT_SCREEN, "com.coloros.assistantscreen.client.provider", "com.oplus.cardservice.interfaces.facade.CardComponentService", 2, false, false, false, 112, null);
    public final ClientConfig c = new ClientConfig("com.oplus.pantanal.ums", "com.oplus.pantanal.ums.cardservice.provider.CardServiceClientProvider", "com.oplus.pantanal.ums.cardservice.service.CardComponentService", 3, false, false, false, 112, null);
    public final InterfaceC0206ge d = kotlin.a.b(new Function0<ClientConfig>() { // from class: pantanal.internal.datachannel.ClientProxyManager$umsClientConfigLite$2
        @Override // kotlin.jvm.functions.Function0
        public final ClientConfig invoke() {
            return new ClientConfig("com.oplus.pantanal.ums", "com.oplus.pantanal.ums.cardservice.provider.CardServiceClientProvider", "com.oplus.pantanal.ums.cardservice.service.CardComponentService", 2, false, false, false, 48, null);
        }
    });
    public final Object e = new Object();
    public final AtomicBoolean f = new AtomicBoolean(false);
    public final ConcurrentHashMap i = new ConcurrentHashMap();

    public b(Entrance entrance) {
        this.a = entrance;
    }

    public final ClientProxy a(Entrance entrance) {
        ClientConfig clientConfig;
        Nh nh = this.h;
        if ((nh != null ? nh.b : null) == null) {
            ILog.DefaultImpls.e$default(Oh.b, "ClientProxyManager", "createClientProxyByEntrance return null,because context is null.", false, null, false, 0, false, null, 252, null);
            return null;
        }
        if (this.g == null) {
            ILog.DefaultImpls.e$default(Oh.b, "ClientProxyManager", "createClientProxyByEntrance return null,because serverBusiness is null.", false, null, false, 0, false, null, 252, null);
            return null;
        }
        Nh nh2 = this.h;
        Intrinsics.checkNotNull(nh2);
        if (AbstractC0510rc.q(nh2.b)) {
            Nh nh3 = this.h;
            if (AbstractC0264ih.b(nh3 != null ? nh3.b : null)) {
                ILog.DefaultImpls.d$default(Oh.b, "ClientProxyManager", "createClientProxyByEntrance,create client proxy with ums lite config.", false, null, false, 0, false, null, 252, null);
                clientConfig = (ClientConfig) this.d.getValue();
            } else {
                clientConfig = this.c;
            }
        } else {
            clientConfig = this.b;
        }
        ClientConfig clientConfig2 = clientConfig;
        IServerBusiness iServerBusiness = this.g;
        ClientProxy clientProxyCreateClientProxy$default = iServerBusiness != null ? IServerBusiness.createClientProxy$default(iServerBusiness, entrance.getClientName(), clientConfig2, null, 4, null) : null;
        ILog.DefaultImpls.i$default(Oh.b, "ClientProxyManager", "createClientProxyByEntrance done,entrance = " + entrance + ",config = " + clientConfig2 + ",clientProxy = " + clientProxyCreateClientProxy$default, false, null, false, 0, false, null, 252, null);
        return clientProxyCreateClientProxy$default;
    }

    public final void b() {
        Oh oh = Oh.b;
        ConcurrentHashMap concurrentHashMap = this.i;
        ILog.DefaultImpls.i$default(oh, "ClientProxyManager", "destroyAllClientProxy begin,init state = " + concurrentHashMap, false, null, false, 0, false, null, 252, null);
        if (this.g == null) {
            ILog.DefaultImpls.i$default(oh, "ClientProxyManager", "destroyAllClientProxy error,serverBusiness is null.", false, null, false, 0, false, null, 252, null);
            return;
        }
        Iterator it = concurrentHashMap.entrySet().iterator();
        while (it.hasNext()) {
            Entrance entranceFindByType = Entrance.Companion.findByType(((Number) ((Map.Entry) it.next()).getKey()).intValue());
            IServerBusiness iServerBusiness = this.g;
            Boolean boolValueOf = iServerBusiness != null ? Boolean.valueOf(iServerBusiness.destroyClientProxy(entranceFindByType.getClientName())) : null;
            ILog.DefaultImpls.i$default(Oh.b, "ClientProxyManager", "destroyAllClientProxy done,result = " + boolValueOf + ",entrance = " + entranceFindByType, false, null, false, 0, false, null, 252, null);
        }
        concurrentHashMap.clear();
    }

    public final void c() {
        Object objA;
        IUserContext iUserContext;
        if (this.h == null) {
            ILog.DefaultImpls.e$default(Oh.b, "ClientProxyManager", "doInitServerChannel failed,contextProxy is null,should init first.", false, null, false, 0, false, null, 252, null);
            return;
        }
        try {
            Nh nh = this.h;
            if (nh == null || (iUserContext = nh.a) == null) {
                ServerChannel serverChannel = ServerChannel.INSTANCE;
                Nh nh2 = this.h;
                Intrinsics.checkNotNull(nh2);
                ServerChannel.initChannel$default(serverChannel, nh2.b, (SystemApiClient) null, 2, (Object) null);
                ILog.DefaultImpls.i$default(Oh.b, "ClientProxyManager", "doInitServerChannel, initChannel success with normal context.", false, null, false, 0, false, null, 252, null);
                objA = Unit.a;
            } else {
                ServerChannel.initChannel$default(ServerChannel.INSTANCE, iUserContext, (SystemApiClient) null, 2, (Object) null);
                ILog.DefaultImpls.i$default(Oh.b, "ClientProxyManager", "doInitServerChannel, initChannel success with userContext, userId:" + iUserContext.getUserId(), false, null, false, 0, false, null, 252, null);
                objA = iUserContext;
            }
        } catch (Throwable th) {
            objA = kotlin.b.a(th);
        }
        if (Result.a(objA) != null) {
            ILog.DefaultImpls.e$default(Oh.b, "ClientProxyManager", "doInitServerChannel failed,contextProxy is null,should init first.", false, null, false, 0, false, null, 252, null);
        }
    }

    public final ClientProxy d(Entrance entrance) {
        Intrinsics.checkNotNullParameter(entrance, "entrance");
        if (this.i.containsKey(Integer.valueOf(entrance.getEntranceType()))) {
            return (ClientProxy) this.i.get(Integer.valueOf(entrance.getEntranceType()));
        }
        synchronized (this.i) {
            try {
                if (this.i.containsKey(Integer.valueOf(entrance.getEntranceType()))) {
                    ILog.DefaultImpls.i$default(Oh.b, "ClientProxyManager", "getClientProxyByEntrance already created by other thread,map = " + this.i, false, null, false, 0, false, null, 252, null);
                } else {
                    ClientProxy clientProxyA = a(entrance);
                    if (clientProxyA != null) {
                        this.i.put(Integer.valueOf(entrance.getEntranceType()), clientProxyA);
                        ILog.DefaultImpls.i$default(Oh.b, "ClientProxyManager", "getClientProxyByEntrance,no cache," + entrance + " create a new clientProxy" + clientProxyA + "and save to cache = " + this.i, false, null, false, 0, false, null, 252, null);
                    } else {
                        ILog.DefaultImpls.w$default(Oh.b, "ClientProxyManager", "getClientProxyByEntrance,createClientProxyByEntrance return null.", false, null, false, 0, false, null, 252, null);
                    }
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return (ClientProxy) this.i.get(Integer.valueOf(entrance.getEntranceType()));
    }
}
