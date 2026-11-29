package com.coui.appcompat.preference;

import android.view.KeyEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import com.support.appcompat.R$string;

/* JADX INFO: loaded from: classes.dex */
public final class m extends View.AccessibilityDelegate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f4320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ COUIMarkPreference f4321b;

    public m(COUIMarkPreference cOUIMarkPreference, View view) {
        this.f4321b = cOUIMarkPreference;
        this.f4320a = view;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, this.f4321b.f1886a.getResources().getString(R$string.coui_accessibility_select)));
        KeyEvent.Callback callback = this.f4320a;
        if ((callback instanceof Checkable) && ((Checkable) callback).isChecked()) {
            accessibilityNodeInfo.setClickable(false);
            accessibilityNodeInfo.removeAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK);
        }
    }
}
