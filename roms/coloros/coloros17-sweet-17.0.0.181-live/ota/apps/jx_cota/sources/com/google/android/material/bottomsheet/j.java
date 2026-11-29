package com.google.android.material.bottomsheet;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

/* JADX INFO: loaded from: classes.dex */
public final class j extends i0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f4295a;

    public j(n nVar) {
        this.f4295a = nVar;
    }

    @Override // i0.b
    public final void onInitializeAccessibilityNodeInfo(View view, j0.g gVar) {
        super.onInitializeAccessibilityNodeInfo(view, gVar);
        boolean z10 = this.f4295a.cancelable;
        AccessibilityNodeInfo accessibilityNodeInfo = gVar.f6407a;
        if (!z10) {
            accessibilityNodeInfo.setDismissable(false);
        } else {
            gVar.a(1048576);
            accessibilityNodeInfo.setDismissable(true);
        }
    }

    @Override // i0.b
    public final boolean performAccessibilityAction(View view, int i7, Bundle bundle) {
        if (i7 == 1048576) {
            n nVar = this.f4295a;
            if (nVar.cancelable) {
                nVar.cancel();
                return true;
            }
        }
        return super.performAccessibilityAction(view, i7, bundle);
    }
}
