package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.provider.Settings;
import com.coui.appcompat.vibrateutil.VibrateUtils;
import com.oplus.pantanal.plugin.PluginFileUtilsKt;
import com.oplus.utrace.sdk.ULog;
import com.oplus.utrace.sdk.UTraceContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.w4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0642w4 extends ContentObserver {
    public final /* synthetic */ int a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0642w4(Handler handler, int i) {
        super(handler);
        this.a = i;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z, Uri uri) {
        String path;
        String path2;
        switch (this.a) {
            case 0:
                super.onChange(z, uri);
                Context context = com.coui.appcompat.a.i;
                if (context != null) {
                    if (com.coui.appcompat.a.b.equals(uri)) {
                        com.coui.appcompat.a.h(context, 1);
                    } else if (com.coui.appcompat.a.c.equals(uri)) {
                        com.coui.appcompat.a.h(context, 2);
                    }
                }
                break;
            case 1:
                super.onChange(z, uri);
                Context context2 = com.coui.appcompat.a.i;
                if (context2 != null) {
                    if (com.coui.appcompat.a.e.equals(uri)) {
                        com.coui.appcompat.a.g(512);
                    } else if (com.coui.appcompat.a.d.equals(uri)) {
                        com.coui.appcompat.a.g(256);
                    }
                    com.coui.appcompat.a.h(context2, 1);
                    com.coui.appcompat.a.h(context2, 2);
                }
                break;
            case 2:
                super.onChange(z, uri);
                UTraceContext uTraceContextI = Uo.i("931000", Uo.g(uri));
                Uo.b(uTraceContextI, kotlin.collections.a.I(new Pair("static_sdk_ver", "1.1.48-beta949a1af-SNAPSHOT")));
                Ze.e("DecisionCenter", "receive onChange event from ums,call DecisionCenter onChange()");
                com.pantanal.server.content.decision.a.j(com.pantanal.server.content.decision.a.c, null, uTraceContextI, 1);
                break;
            case 3:
                ULog.d("LogUtils", Intrinsics.stringPlus("logSwitchObserver onChange ", uri));
                boolean zAreEqual = Intrinsics.areEqual(uri == null ? null : uri.getQueryParameter("log_switch_status"), PluginFileUtilsKt.VAL_FORCE_COPY_STATUS_ON);
                Ze.b = zAreEqual;
                ULog.d("LogUtils", Intrinsics.stringPlus("oppoRefreshLogSwitch sDebuggable : ", Boolean.valueOf(zAreEqual)));
                if (!Ze.b) {
                    Ze.d = 4;
                    Ze.c = false;
                } else {
                    Ze.d = 2;
                    Ze.c = true;
                }
                break;
            case 4:
                Ze.e("SceneDecisionCenter", "receive change(" + z + ") from ums, call SceneDecisionCenter onChange()");
                UTraceContext uTraceContextI2 = Uo.i("931002", Uo.g(uri));
                Uo.b(uTraceContextI2, kotlin.collections.a.I(new Pair("static_sdk_ver", "1.1.48-beta949a1af-SNAPSHOT")));
                com.pantanal.server.content.decision.b.i(com.pantanal.server.content.decision.b.a, null, uTraceContextI2, 1);
                break;
            case 5:
                super.onChange(z, uri);
                Ze.f("SeedlingSdkDebugUtil", Intrinsics.stringPlus("onChange uri = ", uri));
                if (uri != null && (path2 = uri.getPath()) != null && StringsKt.p(path2, "loadfail")) {
                    LinkedHashSet linkedHashSet = AbstractC0130dl.b;
                    linkedHashSet.clear();
                    LinkedHashSet linkedHashSet2 = AbstractC0130dl.c;
                    linkedHashSet2.clear();
                    String queryParameter = uri.getQueryParameter("serviceIds");
                    String queryParameter2 = uri.getQueryParameter("positions");
                    Ze.a("SeedlingSdkDebugUtil", Intrinsics.stringPlus("loadFailOnChange getQueryParameter serviceIds = ", queryParameter));
                    Ze.a("SeedlingSdkDebugUtil", Intrinsics.stringPlus("loadFailOnChange getQueryParameter positions = ", queryParameter2));
                    if (queryParameter != null && !StringsKt.isBlank(queryParameter)) {
                        linkedHashSet.addAll(L6.u0(StringsKt.D(queryParameter, new String[]{","}, 0, 6)));
                    }
                    if (queryParameter2 != null && !StringsKt.isBlank(queryParameter2)) {
                        List listD = StringsKt.D(queryParameter2, new String[]{","}, 0, 6);
                        ArrayList arrayList = new ArrayList(I6.W(listD));
                        Iterator it = listD.iterator();
                        while (it.hasNext()) {
                            arrayList.add(Integer.valueOf(Integer.parseInt((String) it.next())));
                        }
                        linkedHashSet2.addAll(arrayList);
                    }
                    Ze.a("SeedlingSdkDebugUtil", Intrinsics.stringPlus("loadFailOnChange mShouldRenderFailServiceIds = ", linkedHashSet));
                    Ze.a("SeedlingSdkDebugUtil", Intrinsics.stringPlus("loadFailOnChange mShouldRenderFailPositionsInDecisionList = ", linkedHashSet2));
                } else if (uri != null && (path = uri.getPath()) != null && StringsKt.p(path, "initsdkfail")) {
                    String queryParameter3 = uri.getQueryParameter("is_trigger_init_sdk_fail");
                    AbstractC0130dl.d = Intrinsics.areEqual(PluginFileUtilsKt.VAL_FORCE_COPY_STATUS_ON, queryParameter3);
                    Ze.a("SeedlingSdkDebugUtil", "loadFailOnChange getQueryParameter paramsIsInitFail = " + ((Object) queryParameter3) + ", isForceInitSdkFail = " + AbstractC0130dl.d);
                }
                break;
            default:
                super.onChange(z, uri);
                break;
        }
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        switch (this.a) {
            case 6:
                super.onChange(z);
                boolean unused = VibrateUtils.sHapticEnable = Settings.System.getInt(VibrateUtils.sContext.getContentResolver(), "haptic_feedback_enabled", 0) == 1;
                break;
            default:
                super.onChange(z);
                break;
        }
    }
}
