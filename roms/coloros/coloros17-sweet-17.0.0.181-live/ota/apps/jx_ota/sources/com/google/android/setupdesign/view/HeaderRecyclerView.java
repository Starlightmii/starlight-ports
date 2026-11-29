package com.google.android.setupdesign.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e1;
import androidx.recyclerview.widget.t0;
import com.google.android.setupdesign.R$styleable;
import z6.d;

/* JADX INFO: loaded from: classes.dex */
public class HeaderRecyclerView extends RecyclerView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f5975a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5976b;

    public HeaderRecyclerView(Context context) {
        super(context);
        l(null, 0);
    }

    public View getHeader() {
        return this.f5975a;
    }

    public final void l(AttributeSet attributeSet, int i9) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.SudHeaderRecyclerView, i9, 0);
        this.f5976b = typedArrayObtainStyledAttributes.getResourceId(R$styleable.SudHeaderRecyclerView_sudHeader, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        int i9 = this.f5975a != null ? 1 : 0;
        accessibilityEvent.setItemCount(accessibilityEvent.getItemCount() - i9);
        accessibilityEvent.setFromIndex(Math.max(accessibilityEvent.getFromIndex() - i9, 0));
        accessibilityEvent.setToIndex(Math.max(accessibilityEvent.getToIndex() - i9, 0));
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setAdapter(t0 t0Var) {
        if (this.f5975a != null && t0Var != null) {
            d dVar = new d(t0Var);
            dVar.f13786b = this.f5975a;
            t0Var = dVar;
        }
        super.setAdapter(t0Var);
    }

    public void setHeader(View view) {
        this.f5975a = view;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setLayoutManager(e1 e1Var) {
        super.setLayoutManager(e1Var);
        if (e1Var == null || this.f5975a != null || this.f5976b == 0) {
            return;
        }
        this.f5975a = LayoutInflater.from(getContext()).inflate(this.f5976b, (ViewGroup) this, false);
    }

    public HeaderRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        l(attributeSet, 0);
    }

    public HeaderRecyclerView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        l(attributeSet, i9);
    }
}
