package com.oplus.systemui.plugins.r8;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class X4 extends E {
    public final /* synthetic */ com.coui.appcompat.seekbar.core.a a;

    public X4(com.coui.appcompat.seekbar.core.a aVar) {
        this.a = aVar;
    }

    @Override // com.oplus.systemui.plugins.r8.E
    public final void onInitializeAccessibilityNodeInfo(View host, K info) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(info, "info");
        super.onInitializeAccessibilityNodeInfo(host, info);
        info.a(F.j);
        com.coui.appcompat.seekbar.core.a aVar = this.a;
        AccessibilityNodeInfo.RangeInfo rangeInfoObtain = AccessibilityNodeInfo.RangeInfo.obtain(1, aVar.getMin(), aVar.getMax(), aVar.getProgress());
        AccessibilityNodeInfo accessibilityNodeInfo = info.a;
        accessibilityNodeInfo.setRangeInfo(rangeInfoObtain);
        accessibilityNodeInfo.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", aVar.z);
        G.c(accessibilityNodeInfo, com.coui.appcompat.seekbar.core.b.c(aVar, aVar.getProgress()));
        if (aVar.isEnabled()) {
            int progress = aVar.getProgress();
            if (progress > aVar.getMin()) {
                accessibilityNodeInfo.addAction(8192);
            }
            if (progress < aVar.getMax()) {
                accessibilityNodeInfo.addAction(4096);
            }
        }
    }

    @Override // com.oplus.systemui.plugins.r8.E
    public final boolean performAccessibilityAction(View host, int i, Bundle bundle) {
        Intrinsics.checkNotNullParameter(host, "host");
        com.coui.appcompat.seekbar.core.a aVar = this.a;
        if (!aVar.isEnabled()) {
            return false;
        }
        if (i == 4096) {
            aVar.s(aVar.getProgress() + (aVar.getMIncrement() > 0 ? aVar.getMIncrement() : 1), false, true);
            aVar.announceForAccessibility(com.coui.appcompat.seekbar.core.b.c(aVar, aVar.getProgress()));
            return true;
        }
        if (i != 8192) {
            return super.performAccessibilityAction(host, i, bundle);
        }
        aVar.s(aVar.getProgress() - (aVar.getMIncrement() > 0 ? aVar.getMIncrement() : 1), false, true);
        aVar.announceForAccessibility(com.coui.appcompat.seekbar.core.b.c(aVar, aVar.getProgress()));
        return true;
    }
}
