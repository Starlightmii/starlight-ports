package com.coui.appcompat.poplist;

import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;

/* JADX INFO: loaded from: classes.dex */
public final class x extends View.AccessibilityDelegate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4142a;

    public x(int i9) {
        this.f4142a = i9;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i9, Bundle bundle) {
        super.performAccessibilityAction(view, i9, bundle);
        if (i9 != 16) {
            return true;
        }
        ViewParent parent = view.getParent();
        if (!(parent instanceof COUITouchListView)) {
            return true;
        }
        COUITouchListView cOUITouchListView = (COUITouchListView) parent;
        int firstVisiblePosition = this.f4142a - cOUITouchListView.getFirstVisiblePosition();
        cOUITouchListView.performItemClick(cOUITouchListView.getChildAt(firstVisiblePosition), firstVisiblePosition, cOUITouchListView.getItemIdAtPosition(firstVisiblePosition));
        return true;
    }
}
