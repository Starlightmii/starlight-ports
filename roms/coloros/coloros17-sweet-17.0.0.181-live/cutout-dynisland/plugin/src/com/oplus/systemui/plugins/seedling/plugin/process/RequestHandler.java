package com.oplus.systemui.plugins.seedling.plugin.process;

import android.app.Notification;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.service.notification.StatusBarNotification;
import com.android.systemui.plugins.statusbar.SeedlingPlugin;
import com.heytap.log.a;
import com.heytap.log.core.bean.b;
import com.heytap.log.strategy.f;
import com.oplus.seedling.sdk.statistics.StatisticsTrackUtil;
import com.oplus.systemui.plugins.baseservice.g;
import com.oplus.systemui.plugins.baseservice.i;
import com.oplus.systemui.plugins.baseservice.keyguard.LockNtfMode;
import com.oplus.systemui.plugins.common.track.k;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.livealert.lib.SourceType;
import com.oplus.systemui.plugins.livealert.lib.ViewSize;
import com.oplus.systemui.plugins.livealert.lib.h;
import com.oplus.systemui.plugins.livealert.lib.l;
import com.oplus.systemui.plugins.livealert.lib.m;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.F2;
import com.oplus.systemui.plugins.r8.H6;
import com.oplus.systemui.plugins.r8.I6;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.systemui.plugins.seedling.aod.c;
import com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e;
import com.oplus.systemui.plugins.seedling.data.interactor.n;
import com.oplus.systemui.plugins.seedling.notification.j;
import com.oplus.systemui.plugins.seedling.notification.rule.NotificationLAStyle;
import com.oplus.systemui.plugins.seedling.notification.rule.d;
import com.oplus.systemui.plugins.seedling.plugin.ContextHandler;
import com.oplus.systemui.plugins.seedling.plugin.LiveAlertStarterResolver;
import com.oplus.systemui.plugins.seedling.state.q;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class RequestHandler extends HandlerBase {
    private static final String ACTION_TYPE = "actionType";
    public static final int ACTION_TYPE_LEFT_SWIPE = 2002;
    public static final int ACTION_TYPE_LEFT_SWIPE_CLICK_DELETE = 2004;
    public static final int ACTION_TYPE_NOTIFICATION_CLICK = 2001;
    public static final int ACTION_TYPE_RIGHT_DELETE = 2003;
    public static final int ACTION_TYPE_STATUSBAR_LONG_CLICK = 1001;
    public static final Companion Companion = new Companion(null);
    private static final String IS_FROM = "isFrom";
    private static final String KEY_DISABLE_NTF_CONTENT_BG_COLOR = "disableNtfContentBgColor";
    private static final String KEY_IS_ANIMATION_RUNNING = "isAnimationRunning";
    private static final String KEY_LOCK_CAPSULE_MODE = "lockCapsuleMode";
    private static final String METHOD_INIT_NOTIFICATIONS = "initNotifications";
    private static final String METHOD_INTERCEPTOR_HUN = "interceptorHun";
    private static final String METHOD_LOCK_CAPSULE_COLOR_CHANGED = "onLockCapsuleColorChanged";
    private static final String METHOD_LOCK_NTF_ANIMATION_STATE_CHANGED = "onLockNtfAnimationStateChanged";
    private static final String METHOD_LOCK_NTF_MODE_CHANGED = "onLockNtfModeChanged";
    private static final String METHOD_NOTIFICATION_ADD = "notificationAdd";
    private static final String METHOD_NOTIFICATION_REMOVE = "notificationRemove";
    private static final String METHOD_NOTIFICATION_UPDATE = "notificationUpdate";
    private static final String METHOD_ON_KEYGUARD_STATE_CHANGED = "keyguardChanged";
    private static final String METHOD_ON_LIVE_NOTIFICATION_POST = "onLiveNotificationPost";
    private static final String METHOD_ON_SCREEN_STATE_CHANGED = "screenChanged";
    private static final String METHOD_REPORT_STATISTICS = "reportStatistics";
    private static final String METHOD_RESET_MINI_CARD = "resetMiniCard";
    private static final String METHOD_SHOULD_NOTIFICATION_ALERT = "shouldNotificationAlert";
    private static final String METHOD_START_AVTIVITY = "pluginStartActivity";
    private static final String METHOD_UNLOCK_ANIMATION_STARTED = "onUnlockAnimationStarted";
    private static final String METHOD_UPDATE_CARD_CONFIG = "updateCardConfig";
    private static final String PARAMS_CURRENT_ITEM = "curItem";
    private static final String PARAMS_LOCK_NTF_MODE = "lockNtfMode";
    private static final String PARAMS_REASON = "reason";
    private static final String PARAMS_RESULT = "result";
    private static final String PARAMS_SBN = "sbn";
    private static final String PARAMS_SBN_LIST = "sbnList";
    private static final String PARAM_IS_KEYGUARD_OCCLUDED = "isKeyguardOccluded";
    private static final String PARAM_IS_KEYGUARD_VISIBLE = "isKeyguardVisible";
    private static final String PARAM_IS_SCREEN_ON = "isScreenOn";
    private static final String PARAM_NOTIFICATION_IMPORTANCE = "notification_importance";
    private static final String PARAM_STATUS_BAR_NOTIFICATION = "statusBarNotification";
    private static final String SERVICE_KEY = "serviceKey";
    private static final String TAG = "RequestHandler";
    public static final int TYPE_LOCK_SCREEN_CAPSULE = 1;
    public static final int TYPE_NOTIFICATION_LG = 0;
    private static final String VALUE_CAN_LIVE_ALERT = "canLiveAlert";
    private static final String VALUE_ENABLE_LOCK_IMMERSIVE = "enableLockImmersive";
    private static final String VALUE_LIVE_ALERT_SHOW_FLAG = "liveAlertShowFlag";

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Bundle aodClick(Bundle bundle) {
        Pair pair;
        String string = bundle.getString("seedlingId");
        o.t("Aod", TAG, "aod Click is received");
        Pair pair2 = null;
        if (string == null || !StringsKt.p(string, "|")) {
            o.j("Aod", TAG, "aodClick seedlingId is null or don't contains |", 8);
            return null;
        }
        List listD = StringsKt.D(string, new String[]{"|"}, 0, 6);
        if (listD.size() < 2) {
            o.j("Aod", TAG, "aodClick seedling split fail", 8);
            return null;
        }
        String str = (String) listD.get(0);
        String str2 = (String) listD.get(1);
        Context pluginContext = getPluginContext();
        if (pluginContext != null) {
            c cVarT = c.g.t(pluginContext);
            o.d("Aod", "AodViewModel", a.h("aodOnClick seedlingId=", str, " serviceInstanceId=", str2), null, 8);
            if (!cVarT.f.isEmpty() && str != null) {
                Iterator it = cVarT.f.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        pair = new Pair(Boolean.FALSE, null);
                        break;
                    }
                    n nVar = (n) it.next();
                    if (Intrinsics.areEqual(str, nVar.a.q())) {
                        m mVar = nVar.a;
                        if (Intrinsics.areEqual(str2, mVar.t().getString(StatisticsTrackUtil.KEY_SERVICE_INSTANCE_ID))) {
                            o.d("Aod", "AodViewModel", a.h("aodOnClick serviceId=", mVar.q(), ", pkg=", mVar.e()), null, 8);
                            try {
                                h hVarE = nVar.E(ViewSize.d);
                                if (hVarE != null) {
                                    hVarE.performClick(null);
                                }
                            } catch (ActivityNotFoundException e) {
                                o.d("Aod", "AodViewModel", a.B("onClick ActivityNotFoundException ", e.getMessage()), null, 8);
                            }
                            pair = new Pair(Boolean.TRUE, mVar.e());
                            break;
                        }
                    }
                }
            } else {
                pair = new Pair(Boolean.FALSE, null);
                break;
            }
            pair2 = pair;
        }
        Bundle bundle2 = new Bundle();
        if (pair2 != null) {
            bundle2.putBoolean("aodClickHandled", ((Boolean) pair2.c()).booleanValue());
            bundle2.putString("aodPkg", (String) pair2.d());
        }
        return bundle2;
    }

    private final void callKeyguardState() {
        Bundle bundleCall;
        Bundle bundle = new Bundle();
        bundle.putString("method", METHOD_ON_KEYGUARD_STATE_CHANGED);
        SeedlingPlugin.IStub stub = getStub();
        if (stub == null || (bundleCall = stub.call(bundle)) == null) {
            return;
        }
        onKeyguardStateChanged(bundleCall);
    }

    private static final Unit callKeyguardState$lambda$13() {
        o.B("Track", TAG, "call METHOD_ON_KEYGUARD_STATE_CHANGED failed", 8);
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Bundle callPluginStartActivity(Bundle bundle) {
        boolean z;
        String serviceKey = bundle.getString(SERVICE_KEY);
        int i = bundle.getInt(IS_FROM);
        o.t("Base", TAG, "callPluginStartActivity: serviceKey=" + serviceKey + ", pluginContext=" + getPluginContext());
        Context pluginContext = getPluginContext();
        if (pluginContext != null) {
            j jVarY = j.w.y(pluginContext);
            if (serviceKey != null) {
                Intrinsics.checkNotNullParameter(serviceKey, "servicekey");
                n nVarC = jVarY.c(serviceKey);
                StringBuilder sbL = a.l(i, "plugin startActivity Notification OnClick: ", serviceKey, ", isFrom = ", " info = ");
                sbL.append(nVarC);
                o.d("Notification", "NotificationController", sbL.toString(), null, 8);
                if (nVarC != null) {
                    if (nVarC.I() && i != 1) {
                        com.oplus.systemui.livealert.seedling.origin.o runnable = new com.oplus.systemui.livealert.seedling.origin.o(serviceKey, 1 == true ? 1 : 0);
                        Handler handler = com.oplus.systemui.plugins.common.util.n.a;
                        Intrinsics.checkNotNullParameter(runnable, "runnable");
                        com.oplus.systemui.plugins.common.util.n.a.postDelayed(runnable, 500L);
                    }
                    h hVarE = nVarC.E(ViewSize.e);
                    if (hVarE == null) {
                        hVarE = nVarC.E(ViewSize.d);
                    }
                    m mVar = nVarC.a;
                    boolean zS = mVar.s();
                    e eVar = com.oplus.systemui.plugins.seedling.notification.c.g;
                    e eVar2 = q.i;
                    z = false;
                    e eVar3 = com.oplus.systemui.plugins.seedling.card.ui.viewmodel.h.r;
                    com.heytap.log.core.bean.c cVar = k.g;
                    Context context = jVarY.a;
                    if (zS && jVarY.i != null && com.oplus.systemui.plugins.seedling.notification.m.c(nVarC) && i == 1) {
                        h hVarE2 = nVarC.E(ViewSize.c);
                        o.d("Notification", "NotificationController", "miniCardWrapper:" + hVarE2 + ", notifyinfo.sourceType=" + mVar.getSourceType(), null, 8);
                        if ((mVar.getSourceType() == SourceType.SOURCE_NOTIFICATION || mVar.getSourceType() == SourceType.SOURCE_COMMON) && hVarE2 != null) {
                            hVarE2.performClick(null);
                        }
                        k kVarR = cVar.r();
                        List list = eVar3.p(context).d;
                        ArrayList arrayList = new ArrayList(I6.W(list));
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((com.oplus.systemui.plugins.seedling.card.data.model.a) it.next()).x);
                        }
                        kVarR.g(context, serviceKey, arrayList, eVar2.D().c.b, 17, b.c(serviceKey, null, 0), eVar.w(context).b());
                    } else {
                        if (hVarE != null) {
                            hVarE.performClick(null);
                        }
                        k kVarR2 = cVar.r();
                        List list2 = eVar3.p(context).d;
                        ArrayList arrayList2 = new ArrayList(I6.W(list2));
                        Iterator it2 = list2.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(((com.oplus.systemui.plugins.seedling.card.data.model.a) it2.next()).x);
                        }
                        kVarR2.g(context, serviceKey, arrayList2, eVar2.D().c.b, 4, b.c(serviceKey, null, 0), eVar.w(context).b());
                    }
                } else {
                    z = false;
                }
                Bundle bundle2 = new Bundle();
                Intrinsics.checkNotNullParameter(serviceKey, "serviceKey");
                n nVarC2 = jVarY.c(serviceKey);
                bundle2.putBoolean(VALUE_ENABLE_LOCK_IMMERSIVE, (nVarC2 != null && nVarC2.x() && nVarC2.l) ? true : z);
                return bundle2;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Iterable, java.lang.Object] */
    public final Bundle canShowHeadsUpNotification(Bundle bundle) {
        Object next;
        Bundle bundle2 = new Bundle();
        Context pluginContext = getPluginContext();
        if (pluginContext != null) {
            com.oplus.systemui.plugins.seedling.card.ui.viewmodel.o oVarQ = com.oplus.systemui.plugins.seedling.card.ui.viewmodel.o.z.q(pluginContext);
            Iterator it = oVarQ.c.e.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((com.oplus.systemui.plugins.seedling.card.data.model.a) next).m != 0);
            bundle2.putBoolean("canShow", next == null && !oVarQ.l);
        }
        return bundle2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Bundle enableSource(Bundle bundle) {
        boolean z = bundle.getBoolean("liteSeedlingEnable", false);
        a.u("enableSource: liteSeedlingEnable: ", "Base", TAG, z);
        if (z) {
            e eVar = com.oplus.systemui.plugins.seedling.data.interactor.q.c;
            com.oplus.systemui.plugins.seedling.data.interactor.q qVarV = eVar.v();
            SourceType sourceType = SourceType.SOURCE_SEEDLING;
            qVarV.b();
            eVar.v().a();
        }
        return new Bundle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Bundle hasNotificationSeedling(Bundle bundle) {
        Object next;
        Bundle bundle2 = new Bundle();
        Context pluginContext = getPluginContext();
        boolean z = false;
        if (pluginContext != null) {
            List notificationinfoList = j.w.y(pluginContext).d;
            Intrinsics.checkNotNullExpressionValue(notificationinfoList, "notificationinfoList");
            Iterator it = notificationinfoList.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!b.z(((n) next).a.q()));
            n nVar = (n) next;
            int size = notificationinfoList.size();
            if (nVar != null ? size > 1 : size > 0) {
                z = true;
            }
        }
        bundle2.putBoolean("NotificationSeeding", z);
        return bundle2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Bundle initNotificationData(Bundle bundle) {
        List sbnList = bundle.getParcelableArrayList(PARAMS_SBN_LIST, StatusBarNotification.class);
        if (sbnList == null) {
            sbnList = EmptyList.b;
        }
        o.t("Track", TAG, "initNotificationData " + sbnList.size());
        com.oplus.systemui.plugins.baseservice.notification.c cVar = (com.oplus.systemui.plugins.baseservice.notification.c) ((com.oplus.systemui.plugins.baseservice.notification.a) f.r(com.oplus.systemui.plugins.baseservice.notification.a.class));
        synchronized (cVar) {
            try {
                Intrinsics.checkNotNullParameter(sbnList, "sbnList");
                Iterator it = cVar.a.iterator();
                if (it.hasNext()) {
                    if (it.next() == null) {
                        throw null;
                    }
                    throw new ClassCastException();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return new Bundle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Bundle interceptorHun(Bundle bundle) {
        ArrayList arrayList;
        com.oplus.systemui.plugins.baseservice.notification.c cVar = (com.oplus.systemui.plugins.baseservice.notification.c) ((com.oplus.systemui.plugins.baseservice.notification.a) f.r(com.oplus.systemui.plugins.baseservice.notification.a.class));
        cVar.getClass();
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (((StatusBarNotification) bundle.getParcelable(PARAMS_SBN, StatusBarNotification.class)) != null && ((arrayList = cVar.c) == null || !arrayList.isEmpty())) {
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                it.next().getClass();
                throw new ClassCastException();
            }
        }
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("result", false);
        return bundle2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Bundle notificationAdded(Bundle bundle) {
        StatusBarNotification sbn = (StatusBarNotification) bundle.getParcelable(PARAMS_SBN, StatusBarNotification.class);
        if (sbn != null) {
            o.t("Track", TAG, "notificationAdded " + sbn.getKey() + " postTime: " + sbn.getPostTime());
            com.oplus.systemui.plugins.baseservice.notification.c cVar = (com.oplus.systemui.plugins.baseservice.notification.c) ((com.oplus.systemui.plugins.baseservice.notification.a) f.r(com.oplus.systemui.plugins.baseservice.notification.a.class));
            synchronized (cVar) {
                try {
                    Intrinsics.checkNotNullParameter(sbn, "sbn");
                    Intrinsics.checkNotNullParameter(bundle, "bundle");
                    Iterator it = cVar.a.iterator();
                    if (it.hasNext()) {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return new Bundle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Bundle notificationRemoved(Bundle bundle) {
        StatusBarNotification sbn = (StatusBarNotification) bundle.getParcelable(PARAMS_SBN, StatusBarNotification.class);
        if (sbn != null) {
            o.t("Track", TAG, "notificationRemoved " + sbn.getKey());
            com.oplus.systemui.plugins.baseservice.notification.c cVar = (com.oplus.systemui.plugins.baseservice.notification.c) ((com.oplus.systemui.plugins.baseservice.notification.a) f.r(com.oplus.systemui.plugins.baseservice.notification.a.class));
            cVar.getClass();
            Intrinsics.checkNotNullParameter(sbn, "sbn");
            Iterator it = cVar.a.iterator();
            if (it.hasNext()) {
                it.next().getClass();
                throw new ClassCastException();
            }
        }
        return new Bundle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Bundle notificationUpdated(Bundle bundle) {
        StatusBarNotification sbn = (StatusBarNotification) bundle.getParcelable(PARAMS_SBN, StatusBarNotification.class);
        if (sbn != null) {
            o.t("Track", TAG, "notificationUpdated " + sbn.getKey() + " postTime: " + sbn.getPostTime());
            com.oplus.systemui.plugins.baseservice.notification.c cVar = (com.oplus.systemui.plugins.baseservice.notification.c) ((com.oplus.systemui.plugins.baseservice.notification.a) f.r(com.oplus.systemui.plugins.baseservice.notification.a.class));
            cVar.getClass();
            Intrinsics.checkNotNullParameter(sbn, "sbn");
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            Iterator it = cVar.a.iterator();
            if (it.hasNext()) {
                it.next().getClass();
                throw new ClassCastException();
            }
        }
        return new Bundle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Bundle onKeyguardStateChanged(Bundle bundle) {
        if (!bundle.containsKey(PARAM_IS_KEYGUARD_VISIBLE) || !bundle.containsKey(PARAM_IS_KEYGUARD_OCCLUDED)) {
            return null;
        }
        boolean z = bundle.getBoolean(PARAM_IS_KEYGUARD_VISIBLE);
        boolean z2 = bundle.getBoolean(PARAM_IS_KEYGUARD_OCCLUDED);
        Context pluginContext = getPluginContext();
        StringBuilder sbN = AbstractC0517rj.n("onKeyguardStateChanged: isKeyguardVisible=", z, ", isKeyguardOccluded=", z2, ", pluginContext=");
        sbN.append(pluginContext);
        o.t("Base", TAG, sbN.toString());
        if (getPluginContext() == null) {
            return null;
        }
        q qVarD = q.i.D();
        qVarD.a = true;
        g gVar = qVarD.c;
        if (gVar.b == z && gVar.f == z2) {
            return null;
        }
        gVar.b = z;
        gVar.f = z2;
        Iterator it = qVarD.f.iterator();
        while (it.hasNext()) {
            ((com.oplus.systemui.plugins.seedling.state.e) it.next()).h(z);
        }
        Iterator it2 = qVarD.e.iterator();
        while (it2.hasNext()) {
            ((com.oplus.systemui.plugins.seedling.state.f) it2.next()).c(gVar.j, gVar.b);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:21:0x0062  */
    /* JADX WARN: Code duplicated, block: B:40:0x0090  */
    /* JADX WARN: Type inference failed for: r9v3, types: [com.oplus.systemui.plugins.r8.ge, java.lang.Object] */
    public final Bundle onLiveNotificationPost(Bundle bundle) {
        Bundle bundle2;
        if (bundle.containsKey(PARAM_STATUS_BAR_NOTIFICATION)) {
            Object obj = bundle.get(PARAM_STATUS_BAR_NOTIFICATION);
            int i = bundle.getInt(PARAM_NOTIFICATION_IMPORTANCE, 3);
            if (obj instanceof StatusBarNotification) {
                int i2 = 0;
                if (getPluginContext() != null) {
                    d dVar = (d) d.c.getValue();
                    StatusBarNotification sbn = (StatusBarNotification) obj;
                    dVar.getClass();
                    Intrinsics.checkNotNullParameter(sbn, "sbn");
                    Notification notification = sbn.getNotification();
                    String string = (notification == null || (bundle2 = notification.extras) == null) ? null : bundle2.getString("android.template");
                    Intrinsics.checkNotNull(notification);
                    NotificationLAStyle notificationLAStyleI = d.i(string, notification);
                    if (dVar.h(sbn, notificationLAStyleI)) {
                        i2 = 7;
                    } else {
                        Notification notification2 = sbn.getNotification();
                        if (notificationLAStyleI == NotificationLAStyle.h) {
                            if (d.f(sbn, notificationLAStyleI)) {
                                i2 = 7;
                            }
                        } else if (notificationLAStyleI == NotificationLAStyle.g) {
                            Intrinsics.checkNotNull(notification2);
                            Bundle bundle3 = notification2.extras;
                            if ((bundle3 != null ? bundle3.getInt("android.callType", 0) : 0) == 2) {
                                if (d.d(sbn, notificationLAStyleI)) {
                                    if (d.b(notification2)) {
                                        i2 = 7;
                                    } else {
                                        i2 = 1;
                                    }
                                }
                            } else if (d.c(sbn, notificationLAStyleI, i) || d.g(sbn, notificationLAStyleI) || d.e(sbn)) {
                                i2 = 7;
                            }
                        } else if (d.c(sbn, notificationLAStyleI, i)) {
                            i2 = 7;
                        } else {
                            i2 = 7;
                        }
                        String key = sbn.getKey();
                        String packageName = sbn.getPackageName();
                        boolean zA = d.a(notification);
                        boolean zB = d.b(notification);
                        StringBuilder sbM = AbstractC0517rj.m("onLiveNotificationPost: ", key, ", pkg=", packageName, ", style=");
                        sbM.append(notificationLAStyleI);
                        sbM.append(", isGroupSummary=");
                        sbM.append(zA);
                        sbM.append(", importance=");
                        sbM.append(i);
                        sbM.append(", isPromoteOngoing=");
                        sbM.append(zB);
                        sbM.append(", result: ");
                        sbM.append(i2);
                        o.d("Notification", "NotificationLARuleManager", sbM.toString(), null, 8);
                    }
                }
                Bundle bundle4 = new Bundle();
                bundle4.putInt(VALUE_LIVE_ALERT_SHOW_FLAG, i2);
                return bundle4;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Bundle onLockCapsuleColorChanged(Bundle bundle) {
        boolean z = bundle.getBoolean(KEY_LOCK_CAPSULE_MODE);
        o.t("Track", TAG, "onLockCapsuleColorChanged " + z);
        com.oplus.systemui.plugins.baseservice.keyguard.d dVar = (com.oplus.systemui.plugins.baseservice.keyguard.d) ((com.oplus.systemui.plugins.baseservice.keyguard.b) f.r(com.oplus.systemui.plugins.baseservice.keyguard.b.class));
        synchronized (dVar) {
            dVar.c = z;
            ArrayList arrayList = dVar.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((com.oplus.systemui.plugins.baseservice.keyguard.a) obj).c(z);
            }
        }
        return new Bundle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Bundle onLockNtfAnimationStateChanged(Bundle bundle) {
        boolean z = bundle.getBoolean(KEY_IS_ANIMATION_RUNNING);
        o.t("Track", TAG, "onLockNtfAnimationStateChanged " + z);
        com.oplus.systemui.plugins.baseservice.keyguard.d dVar = (com.oplus.systemui.plugins.baseservice.keyguard.d) ((com.oplus.systemui.plugins.baseservice.keyguard.b) f.r(com.oplus.systemui.plugins.baseservice.keyguard.b.class));
        synchronized (dVar) {
            ArrayList arrayList = dVar.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((com.oplus.systemui.plugins.baseservice.keyguard.a) obj).a(z);
            }
        }
        return new Bundle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Bundle onLockNtfModeChanged(Bundle bundle) {
        List curItem;
        int i = bundle.getInt(PARAMS_LOCK_NTF_MODE);
        String reason = String.valueOf(bundle.getInt(PARAMS_REASON));
        String[] stringArray = bundle.getStringArray(PARAMS_CURRENT_ITEM);
        if (stringArray == null || (curItem = F2.W(stringArray)) == null) {
            curItem = EmptyList.b;
        }
        o.t("Track", TAG, "onLockNtfModeChanged lockNtfMode:" + i + ", reason:" + reason + ", curItem:" + curItem);
        com.oplus.systemui.plugins.baseservice.keyguard.d dVar = (com.oplus.systemui.plugins.baseservice.keyguard.d) ((com.oplus.systemui.plugins.baseservice.keyguard.b) f.r(com.oplus.systemui.plugins.baseservice.keyguard.b.class));
        synchronized (dVar) {
            try {
                Intrinsics.checkNotNullParameter(reason, "reason");
                Intrinsics.checkNotNullParameter(curItem, "curItem");
                LockNtfMode lockNtfMode = LockNtfMode.b;
                if (i != 0) {
                    if (i == 1) {
                        lockNtfMode = LockNtfMode.c;
                    } else if (i == 2) {
                        lockNtfMode = LockNtfMode.d;
                    }
                }
                if (lockNtfMode != dVar.b) {
                    dVar.b = lockNtfMode;
                }
                ArrayList arrayList = dVar.a;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    ((com.oplus.systemui.plugins.baseservice.keyguard.a) obj).b(lockNtfMode, reason, curItem);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return new Bundle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Bundle onResetMiniCard(Bundle bundle) {
        o.t("Track", TAG, "onResetMiniCard");
        return new Bundle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Bundle onScreenStateChanged(Bundle bundle) {
        if (!bundle.containsKey(PARAM_IS_SCREEN_ON)) {
            return null;
        }
        boolean z = bundle.getBoolean(PARAM_IS_SCREEN_ON);
        o.t("Base", TAG, "onScreenStateChanged: isScreenOn=" + z + " pluginContext=" + getPluginContext());
        if (getPluginContext() == null) {
            return null;
        }
        q qVarD = q.i.D();
        g gVar = qVarD.c;
        if (gVar.a == z) {
            return null;
        }
        a.u("onScreenStateChanged isScreenOn: ", "Base", "SysUiStateHelper", z);
        gVar.a = z;
        Iterator it = qVarD.e.iterator();
        while (it.hasNext()) {
            ((com.oplus.systemui.plugins.seedling.state.f) it.next()).g(z);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Bundle onUnlockAnimationStarted(Bundle bundle) {
        Context hostContext;
        com.oplus.systemui.plugins.seedling.notification.surface.e eVarA;
        o.t("Track", TAG, "[onUnlockAnimationStarted] " + bundle);
        String[] stringArray = bundle.getStringArray(PARAMS_CURRENT_ITEM);
        String str = (stringArray == null || stringArray.length == 0) ? null : stringArray[0];
        if (str != null && (hostContext = getHostContext()) != null && (eVarA = com.oplus.systemui.plugins.seedling.notification.c.g.w(hostContext).a(str)) != null) {
            eVarA.h(str, true);
            eVarA.f(str);
        }
        return new Bundle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Bundle onUpdateCardConfig(Bundle bundle) {
        Context pluginContext = getPluginContext();
        if (pluginContext != null) {
            int i = bundle.getInt(KEY_DISABLE_NTF_CONTENT_BG_COLOR, 0);
            j.w.y(pluginContext).b = i;
            o.t("Track", TAG, "onUpdateCardConfig " + i);
        }
        return new Bundle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Bundle processCheckAvailable(Bundle bundle) {
        l lVar;
        int i = 0;
        int i2 = bundle.getInt("userId", 0);
        boolean z = bundle.getBoolean("liteSeedlingEnable", false);
        o.t("Base", TAG, "handleCheckAvailableAsync: userId=" + i2 + ", liteSeedlingEnable: " + z);
        if (z || ((Boolean) com.oplus.systemui.plugins.common.config.a.e.getValue()).booleanValue()) {
            com.oplus.systemui.plugins.seedling.data.interactor.q qVarV = com.oplus.systemui.plugins.seedling.data.interactor.q.c.v();
            SourceType sourceType = SourceType.SOURCE_SEEDLING;
            qVarV.b();
        }
        Context hostContext = getHostContext();
        if (hostContext != null) {
            i.h.p(hostContext).b(i2);
            final com.oplus.systemui.plugins.seedling.data.interactor.q qVarV2 = com.oplus.systemui.plugins.seedling.data.interactor.q.c.v();
            final com.oplus.systemui.livealert.seedling.source.g gVar = new com.oplus.systemui.livealert.seedling.source.g(9, this);
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
            ContextHandler.Companion companion = ContextHandler.Companion;
            Context sysUiCtx = companion.getInstance().getSysUiCtx();
            if (sysUiCtx != null) {
                int i3 = ((i) f.r(i.class)).f;
                Context pluginCtx = companion.getInstance().getPluginCtx();
                if (pluginCtx != null) {
                    Object obj = com.oplus.systemui.plugins.seedling.util.b.c;
                    Looper looper = b.q().getLooper();
                    Intrinsics.checkNotNullExpressionValue(looper, "getLooper(...)");
                    lVar = new l(sysUiCtx, pluginCtx, i3, looper);
                } else {
                    lVar = null;
                }
                if (lVar != null) {
                    Iterator it = L6.r0(qVarV2.a.values()).iterator();
                    while (true) {
                        final int i4 = i;
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        i = i4 + 1;
                        if (i4 < 0) {
                            H6.V();
                            throw null;
                        }
                        final Pair pair = (Pair) next;
                        if (((Boolean) pair.d()).booleanValue()) {
                            o.t("Base", "LiveAlertSourceResolver", "source: " + pair + ", type: " + ((com.oplus.systemui.plugins.livealert.lib.e) pair.c()).getSourceType() + " already attached.");
                        } else {
                            o.t("Base", "LiveAlertSourceResolver", "source: " + pair + ", type: " + ((com.oplus.systemui.plugins.livealert.lib.e) pair.c()).getSourceType());
                            ((com.oplus.systemui.plugins.livealert.lib.e) pair.c()).attach(lVar, new Function1() { // from class: com.oplus.systemui.plugins.seedling.data.interactor.o
                                /* JADX WARN: Code duplicated, block: B:11:0x00a3  */
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    Boolean bool = (Boolean) obj2;
                                    boolean zBooleanValue = bool.booleanValue();
                                    LinkedHashMap linkedHashMap = qVarV2.a;
                                    Pair pair2 = pair;
                                    linkedHashMap.put(((com.oplus.systemui.plugins.livealert.lib.e) pair2.c()).getSourceType(), new Pair(pair2.c(), bool));
                                    SourceType sourceType2 = ((com.oplus.systemui.plugins.livealert.lib.e) pair2.c()).getSourceType();
                                    Ref.BooleanRef booleanRef3 = booleanRef2;
                                    com.oplus.systemui.plugins.common.util.o.t("Base", "LiveAlertSourceResolver", "source: " + pair2 + ", type: " + sourceType2 + ", result: " + zBooleanValue + ", " + booleanRef3.element);
                                    Ref.BooleanRef booleanRef4 = booleanRef;
                                    if (zBooleanValue) {
                                        booleanRef4.element = true;
                                        m mVar = m.o;
                                        com.oplus.systemui.plugins.livealert.lib.g builder = ((com.oplus.systemui.plugins.livealert.lib.e) pair2.c()).getLiveAlertViewBuilder();
                                        mVar.getClass();
                                        Intrinsics.checkNotNullParameter(builder, "builder");
                                        mVar.c.put(builder.getSourceType(), builder);
                                        mVar.e(((com.oplus.systemui.plugins.livealert.lib.e) pair2.c()).getLiveAlertRepository());
                                    }
                                    if (!booleanRef3.element) {
                                        if (booleanRef4.element) {
                                            booleanRef3.element = true;
                                            gVar.invoke(Boolean.valueOf(booleanRef4.element));
                                        } else {
                                            if (i4 == linkedHashMap.values().size() - 1) {
                                                booleanRef3.element = true;
                                                gVar.invoke(Boolean.valueOf(booleanRef4.element));
                                            }
                                        }
                                    }
                                    return Unit.a;
                                }
                            });
                        }
                    }
                }
            }
        }
        return new Bundle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit processCheckAvailable$lambda$20$lambda$19(RequestHandler requestHandler, boolean z) {
        PluginCheckAvailable pluginAvailable = requestHandler.getPluginAvailable();
        if (pluginAvailable != null) {
            pluginAvailable.notifyPluginAvailableAndRetry(z);
        }
        ((LiveAlertStarterResolver) f.r(LiveAlertStarterResolver.class)).resolve();
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object reportStatistics(Bundle bundle) {
        int i;
        Context pluginContext;
        String string = bundle.getString(ACTION_TYPE);
        if (string == null) {
            o.B("Track", TAG, "actionType is null.", 8);
            return null;
        }
        String string2 = bundle.getString(SERVICE_KEY);
        if (string2 == null) {
            o.B("Track", TAG, "serviceKey is null.", 8);
            return null;
        }
        String string3 = bundle.containsKey(StatisticsTrackUtil.KEY_SERVICE_ID) ? bundle.getString(StatisticsTrackUtil.KEY_SERVICE_ID) : (String) L6.b0(StringsKt.D(string2, new String[]{"|"}, 0, 6));
        if (string3 == null) {
            o.B("Track", TAG, "serviceId is null.", 8);
            return null;
        }
        try {
            i = Integer.parseInt(string);
        } catch (NumberFormatException e) {
            o.h("Track", TAG, "actionType.toInt() error.", e);
            i = -1;
        }
        if (i != -1 && ((i == 1001 || i == 2001 || i == 2002) && (pluginContext = getPluginContext()) != null)) {
            k.g.r().i(4, i, pluginContext, string3, b.c(string2.toString(), null, 0));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r4v3, types: [com.oplus.systemui.plugins.r8.ge, java.lang.Object] */
    public final Bundle shouldNotificationAlert(Bundle bundle) {
        boolean zE;
        Bundle bundle2;
        String string = null;
        if (bundle.containsKey(PARAM_STATUS_BAR_NOTIFICATION)) {
            Object obj = bundle.get(PARAM_STATUS_BAR_NOTIFICATION);
            int i = bundle.getInt(PARAM_NOTIFICATION_IMPORTANCE, 3);
            if (obj instanceof StatusBarNotification) {
                if (getPluginContext() != null) {
                    d dVar = (d) d.c.getValue();
                    StatusBarNotification sbn = (StatusBarNotification) obj;
                    dVar.getClass();
                    Intrinsics.checkNotNullParameter(sbn, "sbn");
                    Notification notification = sbn.getNotification();
                    if (notification != null && (bundle2 = notification.extras) != null) {
                        string = bundle2.getString("android.template");
                    }
                    Notification notification2 = sbn.getNotification();
                    Intrinsics.checkNotNullExpressionValue(notification2, "getNotification(...)");
                    NotificationLAStyle notificationLAStyleI = d.i(string, notification2);
                    zE = true;
                    if (!dVar.h(sbn, notificationLAStyleI) && !d.d(sbn, notificationLAStyleI) && !d.f(sbn, notificationLAStyleI) && !d.c(sbn, notificationLAStyleI, i) && !d.g(sbn, notificationLAStyleI)) {
                        zE = d.e(sbn);
                    }
                } else {
                    zE = false;
                }
                Bundle bundle3 = new Bundle();
                bundle3.putBoolean(VALUE_CAN_LIVE_ALERT, zE);
                return bundle3;
            }
        }
        return null;
    }

    @Override // com.oplus.systemui.plugins.seedling.plugin.process.HandlerBase
    public void bindStub(SeedlingPlugin.IStub iStub) {
        super.bindStub(iStub);
        callKeyguardState();
    }

    @Override // com.oplus.systemui.plugins.seedling.plugin.process.HandlerBase
    public void destroy() {
        PluginCheckAvailable pluginAvailable = getPluginAvailable();
        if (pluginAvailable != null) {
            pluginAvailable.release();
        }
        super.destroy();
    }

    @Override // com.oplus.systemui.plugins.seedling.plugin.process.HandlerBase
    public void dump(PrintWriter pw) {
        Intrinsics.checkNotNullParameter(pw, "pw");
        pw.println("RequestHandler  state: ");
        pw.println("\tprocessors: " + getProcessors());
    }

    @Override // com.oplus.systemui.plugins.seedling.plugin.process.HandlerBase
    public String getProcessorKey() {
        return "method";
    }

    @Override // com.oplus.systemui.plugins.seedling.plugin.process.HandlerBase
    public HandlerBase init(Context hostContext, Context pluginContext) {
        Intrinsics.checkNotNullParameter(hostContext, "hostContext");
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        setPluginAvailable(new PluginCheckAvailable(TAG));
        return super.init(hostContext, pluginContext);
    }

    @Override // com.oplus.systemui.plugins.seedling.plugin.process.HandlerBase
    public void register() {
        HashMap<String, Function1<Bundle, Object>> processors = getProcessors();
        processors.put("checkAvailable", new RequestHandler$register$1$1(this));
        processors.put("enableSource", new RequestHandler$register$1$2(this));
        processors.put("hasNotificationSeeding", new RequestHandler$register$1$3(this));
        processors.put("aodClick", new RequestHandler$register$1$4(this));
        processors.put("canShowHeadsUpNotification", new RequestHandler$register$1$5(this));
        processors.put(METHOD_REPORT_STATISTICS, new RequestHandler$register$1$6(this));
        processors.put(METHOD_START_AVTIVITY, new RequestHandler$register$1$7(this));
        processors.put(METHOD_ON_KEYGUARD_STATE_CHANGED, new RequestHandler$register$1$8(this));
        processors.put(METHOD_SHOULD_NOTIFICATION_ALERT, new RequestHandler$register$1$9(this));
        processors.put(METHOD_ON_SCREEN_STATE_CHANGED, new RequestHandler$register$1$10(this));
        processors.put(METHOD_INIT_NOTIFICATIONS, new RequestHandler$register$1$11(this));
        processors.put(METHOD_NOTIFICATION_ADD, new RequestHandler$register$1$12(this));
        processors.put(METHOD_NOTIFICATION_UPDATE, new RequestHandler$register$1$13(this));
        processors.put(METHOD_NOTIFICATION_REMOVE, new RequestHandler$register$1$14(this));
        processors.put(METHOD_INTERCEPTOR_HUN, new RequestHandler$register$1$15(this));
        processors.put(METHOD_LOCK_NTF_MODE_CHANGED, new RequestHandler$register$1$16(this));
        processors.put(METHOD_LOCK_CAPSULE_COLOR_CHANGED, new RequestHandler$register$1$17(this));
        processors.put(METHOD_LOCK_NTF_ANIMATION_STATE_CHANGED, new RequestHandler$register$1$18(this));
        processors.put(METHOD_RESET_MINI_CARD, new RequestHandler$register$1$19(this));
        processors.put(METHOD_UNLOCK_ANIMATION_STARTED, new RequestHandler$register$1$20(this));
        processors.put(METHOD_UPDATE_CARD_CONFIG, new RequestHandler$register$1$21(this));
        processors.put(METHOD_ON_LIVE_NOTIFICATION_POST, new RequestHandler$register$1$22(this));
    }
}
