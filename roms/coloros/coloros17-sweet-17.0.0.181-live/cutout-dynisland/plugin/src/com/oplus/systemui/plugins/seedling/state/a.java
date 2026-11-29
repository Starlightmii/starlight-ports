package com.oplus.systemui.plugins.seedling.state;

import android.app.ActivityManager;
import android.app.OplusActivityManager;
import android.app.OplusActivityTaskManager;
import android.os.Bundle;
import android.os.Handler;
import com.oplus.systemui.plugins.r8.L6;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ c c;

    public /* synthetic */ a(c cVar, int i) {
        this.b = i;
        this.c = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int iIntValue;
        c cVar = this.c;
        int i = 0;
        switch (this.b) {
            case 0:
                cVar.f.run();
                break;
            case 1:
                List visibleTasks = OplusActivityTaskManager.getInstance().getVisibleTasks(0);
                if (visibleTasks != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : visibleTasks) {
                        ActivityManager.RunningTaskInfo runningTaskInfo = (ActivityManager.RunningTaskInfo) obj;
                        Intrinsics.checkNotNull(runningTaskInfo);
                        cVar.getClass();
                        Bundle bundle = (Bundle) com.oplus.systemui.plugins.common.util.o.e(runningTaskInfo, "mOplusExtraBundle");
                        Boolean boolValueOf = bundle != null ? Boolean.valueOf(bundle.getBoolean("is_transient_hide_for_task_info")) : null;
                        Boolean boolValueOf2 = bundle != null ? Boolean.valueOf(bundle.getBoolean("androidx.activity.HasCaption")) : null;
                        com.oplus.systemui.plugins.common.util.o.d("Base", "AppFrontManager", "isTransient " + boolValueOf + " isFreeform " + boolValueOf2 + " visibleTasksFilter " + runningTaskInfo, null, 8);
                        if (Intrinsics.areEqual(boolValueOf, Boolean.FALSE) || Intrinsics.areEqual(boolValueOf2, Boolean.TRUE)) {
                            arrayList.add(obj);
                        }
                    }
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj2 = arrayList.get(i);
                        i++;
                        linkedHashSet.add(Integer.valueOf(((ActivityManager.RunningTaskInfo) obj2).taskId));
                    }
                    com.oplus.systemui.plugins.common.util.n.a(new com.oplus.systemui.livealert.classic.source.d(21, cVar, linkedHashSet));
                }
                break;
            default:
                String packageName = new OplusActivityManager().getTopActivityComponentName().getPackageName();
                Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
                List visibleTasks2 = OplusActivityTaskManager.getInstance().getVisibleTasks(0);
                if (visibleTasks2 == null || visibleTasks2.isEmpty()) {
                    iIntValue = 0;
                } else {
                    iIntValue = ((Number) com.oplus.systemui.plugins.common.util.o.e(L6.b0(visibleTasks2), "userId")).intValue();
                    com.oplus.systemui.plugins.common.util.n.a(new b(cVar, visibleTasks2, 1));
                }
                com.oplus.systemui.plugins.common.util.o.d("Base", "AppFrontManager", cVar.hashCode() + " updateTopPackage " + iIntValue + " " + packageName + " " + visibleTasks2, null, 8);
                if (packageName.length() > 0) {
                    Pair pair = new Pair(packageName, Integer.valueOf(iIntValue));
                    Handler handler = com.oplus.systemui.plugins.common.util.n.a;
                    com.heytap.log.brd.a runnable = cVar.f;
                    Intrinsics.checkNotNullParameter(runnable, "runnable");
                    com.oplus.systemui.plugins.common.util.n.a.removeCallbacks(runnable);
                    runnable.d = pair;
                    com.oplus.systemui.plugins.common.util.n.a(new a(cVar, i));
                }
                break;
        }
    }
}
