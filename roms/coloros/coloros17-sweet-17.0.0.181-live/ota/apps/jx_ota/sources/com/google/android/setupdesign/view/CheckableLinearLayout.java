package com.google.android.setupdesign.view;

import android.R;
import android.annotation.TargetApi;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Checkable;
import android.widget.LinearLayout;

/* JADX INFO: loaded from: classes.dex */
public class CheckableLinearLayout extends LinearLayout implements Checkable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f5972a;

    public CheckableLinearLayout(Context context) {
        super(context);
        this.f5972a = false;
        setFocusable(true);
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.f5972a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i9) {
        return this.f5972a ? View.mergeDrawableStates(super.onCreateDrawableState(i9 + 1), new int[]{R.attr.state_checked}) : super.onCreateDrawableState(i9);
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z10) {
        this.f5972a = z10;
        refreshDrawableState();
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!this.f5972a);
    }

    public CheckableLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5972a = false;
        setFocusable(true);
    }

    @TargetApi(11)
    public CheckableLinearLayout(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f5972a = false;
        setFocusable(true);
    }
}
