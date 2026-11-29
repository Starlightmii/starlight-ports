package com.google.android.setupdesign;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t0;
import x6.f;
import x6.g;
import z6.d;

/* JADX INFO: loaded from: classes.dex */
public class SetupWizardRecyclerLayout extends SetupWizardLayout {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public f f5969e;

    public SetupWizardRecyclerLayout(Context context) {
        super(context, 0);
        k(null, 0);
    }

    @Override // com.google.android.setupdesign.SetupWizardLayout, com.google.android.setupcompat.internal.TemplateLayout
    public ViewGroup a(int i9) {
        if (i9 == 0) {
            i9 = R$id.sud_recycler_view;
        }
        return super.a(i9);
    }

    @Override // com.google.android.setupcompat.internal.TemplateLayout
    public final View b(int i9) {
        View viewFindViewById;
        View view = this.f5969e.c;
        return (view == null || (viewFindViewById = view.findViewById(i9)) == null) ? super.findViewById(i9) : viewFindViewById;
    }

    @Override // com.google.android.setupdesign.SetupWizardLayout, com.google.android.setupcompat.internal.TemplateLayout
    public View g(LayoutInflater layoutInflater, int i9) {
        if (i9 == 0) {
            i9 = R$layout.sud_recycler_template;
        }
        return super.g(layoutInflater, i9);
    }

    public t0 getAdapter() {
        t0 adapter = this.f5969e.f13577b.getAdapter();
        return adapter instanceof d ? ((d) adapter).f13785a : adapter;
    }

    public Drawable getDivider() {
        return this.f5969e.f13579f;
    }

    @Deprecated
    public int getDividerInset() {
        return this.f5969e.f13580g;
    }

    public int getDividerInsetEnd() {
        return this.f5969e.f13581h;
    }

    public int getDividerInsetStart() {
        return this.f5969e.f13580g;
    }

    public RecyclerView getRecyclerView() {
        return this.f5969e.f13577b;
    }

    @Override // com.google.android.setupcompat.internal.TemplateLayout
    public void h() {
        View viewFindViewById = findViewById(R$id.sud_recycler_view);
        if (!(viewFindViewById instanceof RecyclerView)) {
            throw new IllegalStateException("SetupWizardRecyclerLayout should use a template with recycler view");
        }
        this.f5969e = new f(this, (RecyclerView) viewFindViewById);
    }

    public final void k(AttributeSet attributeSet, int i9) {
        this.f5969e.a(attributeSet, i9);
        i(f.class, this.f5969e);
        g gVar = (g) c(g.class);
        getRecyclerView();
        gVar.getClass();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i9, int i10, int i11, int i12) {
        super.onLayout(z10, i9, i10, i11, i12);
        f fVar = this.f5969e;
        if (fVar.f13579f == null) {
            fVar.b();
        }
    }

    public void setAdapter(t0 t0Var) {
        this.f5969e.f13577b.setAdapter(t0Var);
    }

    @Deprecated
    public void setDividerInset(int i9) {
        f fVar = this.f5969e;
        fVar.f13580g = i9;
        fVar.f13581h = 0;
        fVar.b();
    }

    public SetupWizardRecyclerLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        k(attributeSet, 0);
    }

    public SetupWizardRecyclerLayout(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        k(attributeSet, i9);
    }
}
