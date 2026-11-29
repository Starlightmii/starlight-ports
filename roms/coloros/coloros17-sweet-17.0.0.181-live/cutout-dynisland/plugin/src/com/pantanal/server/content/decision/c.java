package com.pantanal.server.content.decision;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import com.oplus.channel.server.IUserContext;
import com.oplus.systemui.plugins.r8.AbstractC0324kl;
import com.oplus.systemui.plugins.r8.AbstractC0423o8;
import com.oplus.systemui.plugins.r8.AbstractC0510rc;
import com.oplus.systemui.plugins.r8.C0369ma;
import com.oplus.systemui.plugins.r8.C0730z8;
import com.oplus.systemui.plugins.r8.Cm;
import com.oplus.systemui.plugins.r8.Hc;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.Uo;
import com.oplus.systemui.plugins.r8.Ze;
import com.oplus.utrace.hlog.HLogFilesCollector;
import com.oplus.utrace.sdk.UTraceContext;
import com.pantanal.server.content.recommendlist.ServiceInfo;
import com.pantanal.server.content.utils.UTraceUtils$ErrorType;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    public static final InterfaceC0206ge c = kotlin.a.b(new Function0<Uri>() { // from class: com.pantanal.server.content.decision.SceneDecisionDao$Companion$SCENE_DECISION_URI$2
        @Override // kotlin.jvm.functions.Function0
        public final Uri invoke() {
            return Uri.parse("content://com.oplus.pantanal.ums.scenedecision");
        }
    });
    public static final InterfaceC0206ge d = kotlin.a.b(new Function0<Uri>() { // from class: com.pantanal.server.content.decision.SceneDecisionDao$Companion$SCENE_DECISION_QUERY_ALL_URI$2
        @Override // kotlin.jvm.functions.Function0
        public final Uri invoke() {
            return Uri.parse("content://com.oplus.pantanal.ums.scenedecision/scene_all_data");
        }
    });
    public static Cm e;
    public final C0369ma a = AbstractC0510rc.u("#entrance_scene_register");
    public volatile AtomicBoolean b = new AtomicBoolean(false);

    public static ContentProviderClient a(UTraceContext uTraceContext) {
        C0730z8 c0730z8 = com.pantanal.server.content.sdk.a.c;
        IUserContext iUserContext = c0730z8.j().b;
        InterfaceC0206ge interfaceC0206ge = c;
        if (iUserContext != null) {
            Ze.e("SceneDecisionDao", Intrinsics.stringPlus("get IUserContext, call SceneDecisionDao getClient() ,userId ", Integer.valueOf(iUserContext.getUserId())));
            Uri SCENE_DECISION_URI = (Uri) interfaceC0206ge.getValue();
            Intrinsics.checkNotNullExpressionValue(SCENE_DECISION_URI, "SCENE_DECISION_URI");
            return iUserContext.acquireUnstableContentProviderClient(Uo.c(uTraceContext, Hc.q(SCENE_DECISION_URI)));
        }
        Ze.e("SceneDecisionDao", "get Context, call SceneDecisionDao getClient()");
        ContentResolver contentResolver = c0730z8.h().getContentResolver();
        Uri SCENE_DECISION_URI2 = (Uri) interfaceC0206ge.getValue();
        Intrinsics.checkNotNullExpressionValue(SCENE_DECISION_URI2, "SCENE_DECISION_URI");
        return contentResolver.acquireUnstableContentProviderClient(Uo.c(uTraceContext, SCENE_DECISION_URI2));
    }

    public static ArrayList b(UTraceContext uTraceContext) {
        Object objA;
        Object objA2;
        ArrayList arrayList = new ArrayList();
        try {
            ContentProviderClient contentProviderClientA = a(uTraceContext);
            if (contentProviderClientA == null) {
                Uo.f(uTraceContext, UTraceUtils$ErrorType.c, "scene query getClient is null", 9310022);
                return new ArrayList();
            }
            try {
                Ze.a("SceneDecisionDao", Intrinsics.stringPlus("engineVersion : ", Integer.valueOf(com.pantanal.server.content.sdk.a.g)));
                Uri SCENE_DECISION_QUERY_ALL_URI = (Uri) d.getValue();
                Intrinsics.checkNotNullExpressionValue(SCENE_DECISION_QUERY_ALL_URI, "SCENE_DECISION_QUERY_ALL_URI");
                Cursor cursorQuery = contentProviderClientA.query(Uo.d(uTraceContext, Hc.q(SCENE_DECISION_QUERY_ALL_URI), com.pantanal.server.content.sdk.a.g), null, null, null, null);
                if (cursorQuery == null) {
                    objA = null;
                } else {
                    try {
                        Ze.e("SceneDecisionDao", Intrinsics.stringPlus("scene decision query, cursor count: ", Integer.valueOf(cursorQuery.getCount())));
                        while (cursorQuery.moveToNext()) {
                            try {
                                Ze.a("SceneDecisionDao", "fromCursor start");
                                ServiceInfo serviceInfoG = Hc.g(cursorQuery);
                                Ze.a("SceneDecisionDao", "fromCursor end");
                                Ze.e("SceneDecisionDao", "scene decision dao query from ums, serviceInfo:[serviceId=" + serviceInfoG.getServiceId() + ",serviceInstanceId=" + serviceInfoG.getServiceInstanceId() + ",supportCardSizes=" + serviceInfoG.getSupportCardSizes() + ",score=" + serviceInfoG.getScore() + ",supportEntrance=" + serviceInfoG.getSupportEntrance() + ",timeStamp=" + serviceInfoG.getTimeStamp() + ",subdomain=" + ((Object) serviceInfoG.getSubdomain()) + ",useTemplate=" + serviceInfoG.getUseTemplate() + ",serviceType=" + serviceInfoG.getServiceType() + ",versionCode=" + serviceInfoG.getVersionCode() + ",needToWait=" + serviceInfoG.getNeedToWaitCardData() + ",cloudRemindSwitch=" + serviceInfoG.getCloudRemindSwitch() + ",isSceneFocus=" + serviceInfoG.isSceneFocus() + ",brandCode=" + ((Object) serviceInfoG.getBrandCode()) + ",instanceId=" + serviceInfoG.getInstanceId() + ",sceneId=" + serviceInfoG.getSceneId() + ",sceneUpdateTime=" + serviceInfoG.getSceneUpdateTime() + ",updateTime=" + serviceInfoG.getUpdateTime() + ']');
                                objA2 = Boolean.valueOf(arrayList.add(serviceInfoG));
                            } catch (Throwable th) {
                                objA2 = kotlin.b.a(th);
                            }
                            Throwable thA = Result.a(objA2);
                            if (thA != null) {
                                Ze.c("SceneDecisionDao", Intrinsics.stringPlus("get item from cursor error, abandon this item, error：", thA.getMessage()));
                            }
                        }
                        Unit unit = Unit.a;
                        cursorQuery.close();
                        objA = Unit.a;
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            AbstractC0423o8.g(cursorQuery, th2);
                            throw th3;
                        }
                    }
                }
                AbstractC0324kl.n(contentProviderClientA, null);
            } catch (Throwable th4) {
                try {
                    throw th4;
                } catch (Throwable th5) {
                    AbstractC0324kl.n(contentProviderClientA, th4);
                    throw th5;
                }
            }
        } catch (Throwable th6) {
            objA = kotlin.b.a(th6);
        }
        Throwable thA2 = Result.a(objA);
        if (thA2 == null) {
            Hc.v("SceneDecisionDao", arrayList, "queryAll", HLogFilesCollector.KEY_UPLOAD_FILE_RESULT_RESULT_CODE);
            return arrayList;
        }
        Ze.c("SceneDecisionDao", Intrinsics.stringPlus("query error:", thA2.getMessage()));
        Uo.f(uTraceContext, UTraceUtils$ErrorType.d, "scene query error", 9310021);
        return new ArrayList();
    }
}
