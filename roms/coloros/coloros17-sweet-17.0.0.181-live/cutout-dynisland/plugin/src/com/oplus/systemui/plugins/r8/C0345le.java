package com.oplus.systemui.plugins.r8;

import android.app.Activity;
import android.app.FragmentManager;
import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.le, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0345le extends O9 {
    @Override // com.oplus.systemui.plugins.r8.O9, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        int i = Gj.b;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Gj.a.Companion.getClass();
        Intrinsics.checkNotNullParameter(activity, "activity");
        activity.registerActivityLifecycleCallbacks(new Gj.a());
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager.findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag") == null) {
            fragmentManager.beginTransaction().add(new Gj(), "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
            fragmentManager.executePendingTransactions();
        }
    }
}
