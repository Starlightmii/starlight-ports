package com.oplus.systemui.plugins.seedling;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.Process;
import android.os.SystemClock;
import android.util.Log;
import com.oplus.systemui.livealert.classic.origin.h;
import com.oplus.systemui.livealert.seedling.source.SeedlingServerProvider;
import com.oplus.systemui.plugins.common.config.a;
import com.oplus.systemui.plugins.common.util.n;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.r8.AbstractC0324kl;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.H6;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.systemui.plugins.seedling.data.config.e;
import com.oplus.systemui.plugins.seedling.plugin.ContextHandler;
import com.oplus.systemui.plugins.seedling.plugin.LiveAlertStarterResolver;
import com.oplus.systemui.plugins.seedling.state.f;
import com.oplus.systemui.plugins.seedling.state.q;
import com.oplus.systemui.plugins.seedling.state.u;
import com.oplus.systemui.plugins.seedling.state.v;
import com.oplus.wrapper.os.SystemProperties;
import com.oplus.wrapper.os.UserHandle;
import java.lang.ref.SoftReference;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* JADX INFO: loaded from: classes.dex */
public final class SeedlingCardServerProvider extends ContentProvider {
    public static final List g = H6.S("sendLiveAlert", "cancelLiveAlert");
    public static final List h = H6.S("live_alert_notification", "live_alert_notification_post", "live_alert_notification_remove");
    public static final List i = AbstractC0324kl.B("com.oplus.systemui.livealert.classic.source.DefaultLiveAlertProvider");
    public ContentProvider b;
    public ContentProvider c;
    public ContentProvider d;
    public final ConcurrentHashMap e = new ConcurrentHashMap();
    public final List f;

    public SeedlingCardServerProvider() {
        String str = SystemProperties.get("debug.systemui.live_alert_pkgs", "");
        Intrinsics.checkNotNullExpressionValue(str, "get(...)");
        this.f = StringsKt.D(str, new String[]{","}, 0, 6);
    }

    public static boolean a() {
        int appId = UserHandle.getAppId(Binder.getCallingUid());
        return appId == 1000 || appId == UserHandle.getAppId(Process.myUid());
    }

    public static boolean b(String str) {
        InterfaceC0206ge interfaceC0206ge = a.k;
        Log.i(SeedlingServerProvider.TAG, "isOplusConfigGo " + ((Boolean) interfaceC0206ge.getValue()).booleanValue());
        return ((Boolean) interfaceC0206ge.getValue()).booleanValue() && i.contains(str);
    }

    public final ContentProvider c() throws IllegalAccessException, InstantiationException, InvocationTargetException {
        if (this.d == null) {
            Context pluginCtx = ContextHandler.Companion.getInstance().getPluginCtx();
            ContentProvider contentProvider = null;
            if (pluginCtx != null) {
                try {
                    if (!b("com.oplus.systemui.livealert.seedling.source.SeedlingServerProvider")) {
                        Object objNewInstance = pluginCtx.getClassLoader().loadClass("com.oplus.systemui.livealert.seedling.source.SeedlingServerProvider").getDeclaredConstructor(null).newInstance(null);
                        ContentProvider contentProvider2 = objNewInstance instanceof ContentProvider ? (ContentProvider) objNewInstance : null;
                        if (contentProvider2 != null) {
                            contentProvider2.onCreate();
                        }
                        contentProvider = contentProvider2;
                    }
                } catch (NoSuchMethodException e) {
                    Log.e(SeedlingServerProvider.TAG, "create plugin provider failed " + e);
                }
            }
            this.d = contentProvider;
        }
        return this.d;
    }

    @Override // android.content.ContentProvider
    public final Bundle call(String method, String str, Bundle bundle) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(method, "method");
        ContentProvider contentProviderC = c();
        if (contentProviderC != null) {
            return contentProviderC.call(method, str, bundle);
        }
        return null;
    }

    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(uri, "uri");
        ContentProvider contentProviderC = c();
        if (contentProviderC != null) {
            return contentProviderC.delete(uri, str, strArr);
        }
        return 0;
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(uri, "uri");
        ContentProvider contentProviderC = c();
        if (contentProviderC != null) {
            return contentProviderC.getType(uri);
        }
        return null;
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues contentValues) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(uri, "uri");
        ContentProvider contentProviderC = c();
        if (contentProviderC != null) {
            return contentProviderC.insert(uri, contentValues);
        }
        return null;
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() throws IllegalAccessException, InstantiationException, InvocationTargetException {
        ContentProvider contentProviderC = c();
        if (contentProviderC == null) {
            return true;
        }
        contentProviderC.onCreate();
        return true;
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(uri, "uri");
        ContentProvider contentProviderC = c();
        if (contentProviderC != null) {
            return contentProviderC.query(uri, strArr, str, strArr2, str2);
        }
        return null;
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(uri, "uri");
        ContentProvider contentProviderC = c();
        if (contentProviderC != null) {
            return contentProviderC.update(uri, contentValues, str, strArr);
        }
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:117:0x02c3  */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object, java.util.Collection, java.util.List] */
    @Override // android.content.ContentProvider
    public final Bundle call(String authority, String method, String str, Bundle bundle) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        String strB;
        ContentProvider contentProvider;
        ContentProvider contentProvider2;
        Long l;
        PackageManager packageManager;
        Intrinsics.checkNotNullParameter(authority, "authority");
        Intrinsics.checkNotNullParameter(method, "method");
        int callingUid = Binder.getCallingUid();
        int callingPid = Binder.getCallingPid();
        ConcurrentHashMap concurrentHashMap = this.e;
        int size = concurrentHashMap.size();
        StringBuilder sbM = AbstractC0517rj.m("seedling provider called ", authority, " w/ ", method, " ");
        com.heytap.log.a.x(sbM, callingUid, " ", callingPid, " ");
        sbM.append(size);
        o.t("Base", SeedlingServerProvider.TAG, sbM.toString());
        if (Intrinsics.areEqual(method, "transfer_to_fluid")) {
            if (!a()) {
                return null;
            }
            Bundle bundle2 = new Bundle();
            bundle2.putBoolean("success", true);
            u uVarE = u.f.E();
            Bundle bundle3 = bundle == null ? new Bundle() : bundle;
            Intrinsics.checkNotNullParameter(bundle3, "bundle");
            boolean z = bundle3.getBoolean("collapsePanel", false);
            boolean z2 = bundle3.getBoolean("hideCapsule", false);
            int iOptInt = uVarE.b.optInt("curState", -1);
            StringBuilder sbN = AbstractC0517rj.n("window controller call ", z, ", ", z2, ", ");
            sbN.append(iOptInt);
            o.t("Base", "WindowController", sbN.toString());
            if (!z2 || (iOptInt != 22 && iOptInt != 32)) {
                n.a(new h(z2, uVarE, 7));
            }
            q qVarD = q.i.D();
            v windowState = new v(z, z2);
            Intrinsics.checkNotNullParameter(windowState, "windowState");
            com.oplus.systemui.plugins.seedling.state.n nVar = qVarD.b;
            if (!Intrinsics.areEqual(windowState, nVar.k)) {
                Intrinsics.checkNotNullParameter(windowState, "<set-?>");
                nVar.k = windowState;
                Iterator it = qVarD.e.iterator();
                while (it.hasNext()) {
                    ((f) it.next()).d(windowState);
                }
            }
            return bundle2;
        }
        if (g.contains(method)) {
            if (!a()) {
                int callingUid2 = Binder.getCallingUid();
                Context pluginCtx = ContextHandler.Companion.getInstance().getPluginCtx();
                boolean zA0 = L6.a0(this.f, (pluginCtx == null || (packageManager = pluginCtx.getPackageManager()) == null) ? null : packageManager.getNameForUid(callingUid2));
                o.t("Base", SeedlingServerProvider.TAG, method + "  checkPkg " + zA0);
                if (zA0 && Intrinsics.areEqual("sendLiveAlert", method)) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    SoftReference softReference = (SoftReference) concurrentHashMap.get(Integer.valueOf(callingUid2));
                    boolean z3 = Math.abs(jElapsedRealtime - ((softReference == null || (l = (Long) softReference.get()) == null) ? 0L : l.longValue())) >= 150;
                    o.t("Base", SeedlingServerProvider.TAG, method + "  checkFreq " + z3);
                    concurrentHashMap.put(Integer.valueOf(callingUid2), new SoftReference(Long.valueOf(jElapsedRealtime)));
                    zA0 = z3;
                }
                if (!zA0) {
                    return null;
                }
            }
            if (this.b == null) {
                Context pluginCtx2 = ContextHandler.Companion.getInstance().getPluginCtx();
                if (pluginCtx2 != null) {
                    try {
                        Object objNewInstance = pluginCtx2.getClassLoader().loadClass("com.oplus.systemui.livealert.classic.source.DefaultLiveAlertProvider").getDeclaredConstructor(null).newInstance(null);
                        contentProvider2 = objNewInstance instanceof ContentProvider ? (ContentProvider) objNewInstance : null;
                        if (contentProvider2 != null) {
                            contentProvider2.onCreate();
                        }
                    } catch (NoSuchMethodException e) {
                        Log.e(SeedlingServerProvider.TAG, "create plugin provider failed " + e);
                        contentProvider2 = null;
                    }
                } else {
                    contentProvider2 = null;
                }
                this.b = contentProvider2;
            }
            ContentProvider contentProvider3 = this.b;
            if (contentProvider3 != null) {
                return contentProvider3.call(authority, method, str, bundle);
            }
            return null;
        }
        if (h.contains(method)) {
            if (!a()) {
                return null;
            }
            if (this.c == null) {
                Context pluginCtx3 = ContextHandler.Companion.getInstance().getPluginCtx();
                if (pluginCtx3 != null) {
                    try {
                        if (b("com.oplus.systemui.livealert.notification.source.NotificationLiveAlertProvider")) {
                            contentProvider = null;
                        } else {
                            Object objNewInstance2 = pluginCtx3.getClassLoader().loadClass("com.oplus.systemui.livealert.notification.source.NotificationLiveAlertProvider").getDeclaredConstructor(null).newInstance(null);
                            contentProvider = objNewInstance2 instanceof ContentProvider ? (ContentProvider) objNewInstance2 : null;
                            if (contentProvider != null) {
                                contentProvider.onCreate();
                            }
                        }
                    } catch (NoSuchMethodException e2) {
                        Log.e(SeedlingServerProvider.TAG, "create plugin provider failed " + e2);
                    }
                } else {
                    contentProvider = null;
                }
                this.c = contentProvider;
            }
            ContentProvider contentProvider4 = this.c;
            if (contentProvider4 != null) {
                return contentProvider4.call(authority, method, str, bundle);
            }
            return null;
        }
        if (StringsKt.p("get_white_list", method)) {
            o.t("Base", SeedlingServerProvider.TAG, "METHOD_GET_WHITE_LIST");
            Object obj = com.oplus.systemui.plugins.seedling.data.config.n.h;
            ArrayList<? extends Parcelable> arrayList = com.heytap.log.strategy.f.z().f;
            o.t("EntryData", "WhiteListDataManager", "getCanDeleteData: deleteDataList:" + arrayList);
            Bundle bundle4 = new Bundle();
            bundle4.putParcelableArrayList("whiteList", arrayList);
            return bundle4;
        }
        if (!Intrinsics.areEqual("live_alert_notification_settings", method)) {
            if (Intrinsics.areEqual("ums_reset", method)) {
                o.t("Base", SeedlingServerProvider.TAG, "checkSeedlingAfterUmsReset");
                com.oplus.systemui.plugins.seedling.data.interactor.q.c.v().a();
                return null;
            }
            try {
                Iterator<T> it2 = ((LiveAlertStarterResolver) com.heytap.log.strategy.f.r(LiveAlertStarterResolver.class)).getStarters().iterator();
                if (it2.hasNext()) {
                    if (it2.next() == null) {
                        throw null;
                    }
                    throw new ClassCastException();
                }
            } catch (IllegalArgumentException e3) {
                int callingUid3 = Binder.getCallingUid();
                int callingPid2 = Binder.getCallingPid();
                String message = e3.getMessage();
                StringBuilder sbM2 = AbstractC0517rj.m("error: ", authority, " w/ ", method, " ");
                com.heytap.log.a.x(sbM2, callingUid3, " ", callingPid2, " ");
                sbM2.append(message);
                o.j("Base", SeedlingServerProvider.TAG, sbM2.toString(), 8);
            }
            ContentProvider contentProviderC = c();
            if (contentProviderC != null) {
                return contentProviderC.call(authority, method, str, bundle);
            }
            return null;
        }
        Object obj2 = com.oplus.systemui.plugins.seedling.data.config.n.h;
        com.oplus.systemui.plugins.seedling.data.config.n nVarZ = com.heytap.log.strategy.f.z();
        nVarZ.getClass();
        ArrayList<String> arrayList2 = new ArrayList<>();
        Collection<e> collectionValues = nVarZ.e.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        for (e eVar : collectionValues) {
            ?? r3 = eVar.u;
            if ((r3.isEmpty() || r3.contains("2")) ? false : true) {
                String str2 = eVar.a;
                if (StringsKt__StringsJVMKt.startsWith$default(str2, "laid_", false, 2, null)) {
                    strB = com.oplus.systemui.plugins.seedling.data.config.n.b(str2);
                } else {
                    strB = null;
                }
            } else {
                strB = null;
            }
            if (strB != null) {
                arrayList2.add(strB);
            }
        }
        Object obj3 = com.oplus.systemui.plugins.seedling.data.config.n.h;
        ArrayList<String> arrayList3 = new ArrayList<>(com.heytap.log.strategy.f.z().e());
        o.t("Base", SeedlingServerProvider.TAG, "disableSettings: " + arrayList2 + ", ignore: " + arrayList3);
        Bundle bundle5 = new Bundle();
        bundle5.putStringArrayList("disableSettings", arrayList2);
        bundle5.putStringArrayList("ignorePromotedPermission", arrayList3);
        return bundle5;
    }
}
