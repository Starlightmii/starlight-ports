package pantanal.app;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import com.oplus.channel.server.ClientConfig;
import com.oplus.channel.server.ClientProxy;
import com.oplus.channel.server.IServerBusiness;
import com.oplus.pantanal.log.common.ILog;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.Oh;
import com.oplus.systemui.plugins.r8.Vh;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.Unit;
import kotlin.a;
import kotlin.b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import pantanal.app.bean.CardViewInfo;

/* JADX INFO: loaded from: classes.dex */
public final class SuperChannelProxyManager {
    private static final String SUPER_CLIENT_NAME_SPLIT = "_";
    private static final String TAG = "SuperChannelProxyManager";
    private static IServerBusiness channelServerBusiness;
    public static final SuperChannelProxyManager INSTANCE = new SuperChannelProxyManager();
    private static final InterfaceC0206ge clientProxyMap$delegate = a.b(new Function0<ConcurrentHashMap<String, ClientProxy>>() { // from class: pantanal.app.SuperChannelProxyManager$clientProxyMap$2
        @Override // kotlin.jvm.functions.Function0
        public final ConcurrentHashMap<String, ClientProxy> invoke() {
            return new ConcurrentHashMap<>();
        }
    });

    private SuperChannelProxyManager() {
    }

    private final ClientProxy createClientProxy(CardViewInfo cardViewInfo, int i) {
        Oh oh = Oh.b;
        ILog.DefaultImpls.i$default(oh, TAG, "createClientProxy, cardConfigInfo:" + cardViewInfo, false, null, false, 0, false, null, 252, null);
        if (channelServerBusiness == null) {
            ILog.DefaultImpls.i$default(oh, TAG, "serverBusiness is null when createClientProxy in super channel", false, null, false, 0, false, null, 252, null);
            return null;
        }
        String componentName = cardViewInfo.getComponentName();
        String packageName = cardViewInfo.getPackageName();
        if (componentName != null && componentName.length() != 0 && packageName != null && packageName.length() != 0) {
            ClientConfig clientConfig = new ClientConfig(packageName, resolveAuthority(cardViewInfo), componentName, 1, true, false, false, 96, null);
            try {
                String clientProxyName = getClientProxyName(componentName, i);
                IServerBusiness iServerBusiness = channelServerBusiness;
                ClientProxy clientProxyCreateClientProxy$default = iServerBusiness != null ? IServerBusiness.createClientProxy$default(iServerBusiness, clientProxyName, clientConfig, null, 4, null) : null;
                getClientProxyMap().put(clientProxyName, clientProxyCreateClientProxy$default);
                ILog.DefaultImpls.i$default(oh, TAG, "createClientProxy success, clientName:" + clientProxyName + ",clientConfig=" + clientConfig, false, null, false, 0, false, null, 252, null);
                return clientProxyCreateClientProxy$default;
            } catch (Exception e) {
                ILog.DefaultImpls.i$default(Oh.b, TAG, com.heytap.log.a.B("createClientProxy error, exception:", e.getMessage()), false, null, false, 0, false, null, 252, null);
            }
        }
        return null;
    }

    private final void destroyClientProxy(String str, boolean z) {
        Object objA;
        Unit unit;
        Oh oh = Oh.b;
        ILog.DefaultImpls.i$default(oh, TAG, com.heytap.log.a.B("destroyClientProxy,begin clientName = ", str), false, null, false, 0, false, null, 252, null);
        IServerBusiness iServerBusiness = channelServerBusiness;
        if (iServerBusiness != null) {
            try {
                iServerBusiness.destroyClientProxy(str);
                ILog.DefaultImpls.i$default(oh, TAG, "destroyClientProxy success, clientName:" + str, false, null, false, 0, false, null, 252, null);
                objA = Unit.a;
            } catch (Throwable th) {
                objA = b.a(th);
            }
            Throwable thA = Result.a(objA);
            if (thA != null) {
                ILog.DefaultImpls.i$default(Oh.b, TAG, com.heytap.log.a.h("destroyClientProxy error, clientName:", str, ", errorMsg:", thA.getMessage()), false, null, false, 0, false, null, 252, null);
            }
            if (z) {
                SuperChannelProxyManager superChannelProxyManager = INSTANCE;
                if (superChannelProxyManager.getClientProxyMap().containsKey(str)) {
                    superChannelProxyManager.getClientProxyMap().remove(str);
                }
            }
            unit = Unit.a;
        } else {
            unit = null;
        }
        if (unit == null) {
            ILog.DefaultImpls.i$default(Oh.b, TAG, com.heytap.log.a.B("destroyClientProxy fail, because serverBusiness is null, clientName:", str), false, null, false, 0, false, null, 252, null);
        }
    }

    public static /* synthetic */ void destroyClientProxy$default(SuperChannelProxyManager superChannelProxyManager, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        superChannelProxyManager.destroyClientProxy(str, z);
    }

    private final ConcurrentHashMap<String, ClientProxy> getClientProxyMap() {
        return (ConcurrentHashMap) clientProxyMap$delegate.getValue();
    }

    private final String resolveAuthority(CardViewInfo cardViewInfo) {
        Object objA;
        PackageManager packageManager;
        String str = "";
        if (pantanal.internal.datachannel.b.k == null) {
            ILog.DefaultImpls.i$default(Oh.b, TAG, "super channel resolveAuthority: get applicationContext is null", false, null, false, 0, false, null, 252, null);
            return "";
        }
        String componentName = cardViewInfo.getComponentName();
        String packageName = cardViewInfo.getPackageName();
        if (componentName == null || componentName.length() == 0 || packageName == null || packageName.length() == 0) {
            return "";
        }
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(packageName, componentName));
        try {
            Context context = pantanal.internal.datachannel.b.k;
            objA = null;
            List<ResolveInfo> listQueryIntentContentProviders = (context == null || (packageManager = context.getPackageManager()) == null) ? null : packageManager.queryIntentContentProviders(intent, 640);
            if (listQueryIntentContentProviders != null) {
                if (listQueryIntentContentProviders.size() > 0) {
                    String str2 = listQueryIntentContentProviders.get(0).providerInfo.authority;
                    Intrinsics.checkNotNullExpressionValue(str2, "resolveInfoList[0].providerInfo.authority");
                    str = str2;
                }
                objA = Unit.a;
            }
        } catch (Throwable th) {
            objA = b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            ILog.DefaultImpls.i$default(Oh.b, TAG, com.heytap.log.a.B("resolveAuthority: e = ", thA.getMessage()), false, null, false, 0, false, null, 252, null);
        }
        return Vh.c(pantanal.internal.datachannel.b.k, str);
    }

    public final void destroyAllClientProxy() {
        Iterator<Map.Entry<String, ClientProxy>> it = getClientProxyMap().entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, ClientProxy> next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "iterator.next()");
            String key = next.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "entry.key");
            destroyClientProxy(key, false);
            it.remove();
        }
        channelServerBusiness = null;
    }

    public final ClientProxy getClientProxy(String clientName, int i, CardViewInfo cardViewInfo) {
        Intrinsics.checkNotNullParameter(clientName, "clientName");
        Intrinsics.checkNotNullParameter(cardViewInfo, "cardViewInfo");
        ClientProxy clientProxyCreateClientProxy = getClientProxyMap().get(clientName);
        if (clientProxyCreateClientProxy == null) {
            clientProxyCreateClientProxy = createClientProxy(cardViewInfo, i);
        }
        ILog.DefaultImpls.i$default(Oh.b, TAG, "getClientProxy of " + clientName + ": " + clientProxyCreateClientProxy + ",  clientProxyMap.size=" + getClientProxyMap().size(), false, null, false, 0, false, null, 252, null);
        return clientProxyCreateClientProxy;
    }

    public final String getClientProxyName(String componentName, int i) {
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        String str = componentName + SUPER_CLIENT_NAME_SPLIT + i;
        Intrinsics.checkNotNullExpressionValue(str, "builder.toString()");
        return str;
    }

    public final void setServerBusiness(IServerBusiness iServerBusiness) {
        channelServerBusiness = iServerBusiness;
    }
}
