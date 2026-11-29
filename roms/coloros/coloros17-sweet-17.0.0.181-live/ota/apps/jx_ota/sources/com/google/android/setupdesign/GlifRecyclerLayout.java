package com.google.android.setupdesign;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t0;
import u6.b;
import x6.f;
import x6.g;
import z6.d;

/* JADX INFO: loaded from: classes.dex */
public class GlifRecyclerLayout extends GlifLayout {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public f f5966p;

    public GlifRecyclerLayout(Context context) {
        super(context, 0);
        o(null, 0);
    }

    @Override // com.google.android.setupdesign.GlifLayout, com.google.android.setupcompat.PartnerCustomizationLayout, com.google.android.setupcompat.internal.TemplateLayout
    public ViewGroup a(int i9) {
        if (i9 == 0) {
            i9 = R$id.sud_recycler_view;
        }
        return super.a(i9);
    }

    @Override // com.google.android.setupcompat.internal.TemplateLayout
    public final View b(int i9) {
        View viewFindViewById;
        View view = this.f5966p.c;
        return (view == null || (viewFindViewById = view.findViewById(i9)) == null) ? super.findViewById(i9) : viewFindViewById;
    }

    @Override // com.google.android.setupdesign.GlifLayout, com.google.android.setupcompat.PartnerCustomizationLayout, com.google.android.setupcompat.internal.TemplateLayout
    public View g(LayoutInflater layoutInflater, int i9) {
        if (i9 == 0) {
            i9 = R$layout.sud_glif_recycler_template;
        }
        return super.g(layoutInflater, i9);
    }

    public t0 getAdapter() {
        t0 adapter = this.f5966p.f13577b.getAdapter();
        return adapter instanceof d ? ((d) adapter).f13785a : adapter;
    }

    public Drawable getDivider() {
        return this.f5966p.f13579f;
    }

    @Deprecated
    public int getDividerInset() {
        return this.f5966p.f13580g;
    }

    public int getDividerInsetEnd() {
        return this.f5966p.f13581h;
    }

    public int getDividerInsetStart() {
        return this.f5966p.f13580g;
    }

    public RecyclerView getRecyclerView() {
        return this.f5966p.f13577b;
    }

    @Override // com.google.android.setupcompat.internal.TemplateLayout
    public void h() {
        View viewFindViewById = findViewById(R$id.sud_recycler_view);
        if (!(viewFindViewById instanceof RecyclerView)) {
            throw new IllegalStateException("GlifRecyclerLayout should use a template with recycler view");
        }
        this.f5966p = new f(this, (RecyclerView) viewFindViewById);
    }

    public final void o(AttributeSet attributeSet, int i9) {
        this.f5966p.a(attributeSet, i9);
        i(f.class, this.f5966p);
        g gVar = (g) c(g.class);
        getRecyclerView();
        gVar.getClass();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i9, int i10, int i11, int i12) {
        super.onLayout(z10, i9, i10, i11, i12);
        f fVar = this.f5966p;
        if (fVar.f13579f == null) {
            fVar.b();
        }
    }

    public void setAdapter(t0 t0Var) {
        this.f5966p.f13577b.setAdapter(t0Var);
    }

    @Deprecated
    public void setDividerInset(int i9) {
        f fVar = this.f5966p;
        fVar.f13580g = i9;
        fVar.f13581h = 0;
        fVar.b();
    }

    public void setDividerItemDecoration(b bVar) {
        f fVar = this.f5966p;
        b bVar2 = fVar.d;
        RecyclerView recyclerView = fVar.f13577b;
        recyclerView.removeItemDecoration(bVar2);
        fVar.d = bVar;
        recyclerView.addItemDecoration(bVar);
        fVar.b();
    }

    public GlifRecyclerLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o(attributeSet, 0);
    }

    @TargetApi(11)
    public GlifRecyclerLayout(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        o(attributeSet, i9);
    }
}
