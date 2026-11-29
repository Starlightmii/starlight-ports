package com.google.android.setupdesign;

import android.R;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import x6.c;
import x6.g;

/* JADX INFO: loaded from: classes.dex */
public class GlifListLayout extends GlifLayout {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public c f5965p;

    public GlifListLayout(Context context) {
        super(context, 0);
        o(null, 0);
    }

    @Override // com.google.android.setupdesign.GlifLayout, com.google.android.setupcompat.PartnerCustomizationLayout, com.google.android.setupcompat.internal.TemplateLayout
    public final ViewGroup a(int i9) {
        if (i9 == 0) {
            i9 = R.id.list;
        }
        return super.a(i9);
    }

    @Override // com.google.android.setupdesign.GlifLayout, com.google.android.setupcompat.PartnerCustomizationLayout, com.google.android.setupcompat.internal.TemplateLayout
    public final View g(LayoutInflater layoutInflater, int i9) {
        if (i9 == 0) {
            i9 = R$layout.sud_glif_list_template;
        }
        return super.g(layoutInflater, i9);
    }

    public ListAdapter getAdapter() {
        ListView listViewA = this.f5965p.a();
        if (listViewA == null) {
            return null;
        }
        ListAdapter adapter = listViewA.getAdapter();
        return adapter instanceof HeaderViewListAdapter ? ((HeaderViewListAdapter) adapter).getWrappedAdapter() : adapter;
    }

    public Drawable getDivider() {
        return this.f5965p.c;
    }

    @Deprecated
    public int getDividerInset() {
        return this.f5965p.f13571e;
    }

    public int getDividerInsetEnd() {
        return this.f5965p.f13572f;
    }

    public int getDividerInsetStart() {
        return this.f5965p.f13571e;
    }

    public ListView getListView() {
        return this.f5965p.a();
    }

    public final void o(AttributeSet attributeSet, int i9) {
        c cVar = new c(this, attributeSet, i9);
        this.f5965p = cVar;
        i(c.class, cVar);
        g gVar = (g) c(g.class);
        getListView();
        gVar.getClass();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i9, int i10, int i11, int i12) {
        super.onLayout(z10, i9, i10, i11, i12);
        c cVar = this.f5965p;
        if (cVar.c == null) {
            cVar.b();
        }
    }

    public void setAdapter(ListAdapter listAdapter) {
        ListView listViewA = this.f5965p.a();
        if (listViewA != null) {
            listViewA.setAdapter(listAdapter);
        }
    }

    @Deprecated
    public void setDividerInset(int i9) {
        c cVar = this.f5965p;
        cVar.f13571e = i9;
        cVar.f13572f = 0;
        cVar.b();
    }

    public GlifListLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o(attributeSet, 0);
    }

    @TargetApi(11)
    public GlifListLayout(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        o(attributeSet, i9);
    }
}
