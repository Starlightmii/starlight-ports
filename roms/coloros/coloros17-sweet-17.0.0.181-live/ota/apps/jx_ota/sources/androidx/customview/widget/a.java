package androidx.customview.widget;

import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;

/* JADX INFO: loaded from: classes.dex */
public final class a extends a0.g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f1463b;

    public a(b bVar) {
        this.f1463b = bVar;
    }

    @Override // a0.g
    public final a0.e a(int i9) {
        return new a0.e(AccessibilityNodeInfo.obtain(this.f1463b.obtainAccessibilityNodeInfo(i9).f32a));
    }

    @Override // a0.g
    public final a0.e b(int i9) {
        b bVar = this.f1463b;
        int i10 = i9 == 2 ? bVar.mAccessibilityFocusedVirtualViewId : bVar.mKeyboardFocusedVirtualViewId;
        if (i10 == Integer.MIN_VALUE) {
            return null;
        }
        return a(i10);
    }

    @Override // a0.g
    public final boolean c(int i9, int i10, Bundle bundle) {
        return this.f1463b.performAction(i9, i10, bundle);
    }
}
