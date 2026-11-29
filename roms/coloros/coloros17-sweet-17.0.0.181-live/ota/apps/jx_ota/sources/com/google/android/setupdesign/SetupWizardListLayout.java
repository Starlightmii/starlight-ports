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
public class SetupWizardListLayout extends SetupWizardLayout {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f5968e;

    public SetupWizardListLayout(Context context) {
        super(context, 0);
        k(null, 0);
    }

    @Override // com.google.android.setupdesign.SetupWizardLayout, com.google.android.setupcompat.internal.TemplateLayout
    public final ViewGroup a(int i9) {
        if (i9 == 0) {
            i9 = R.id.list;
        }
        return super.a(i9);
    }

    @Override // com.google.android.setupdesign.SetupWizardLayout, com.google.android.setupcompat.internal.TemplateLayout
    public final View g(LayoutInflater layoutInflater, int i9) {
        if (i9 == 0) {
            i9 = R$layout.sud_list_template;
        }
        return super.g(layoutInflater, i9);
    }

    public ListAdapter getAdapter() {
        ListView listViewA = this.f5968e.a();
        if (listViewA == null) {
            return null;
        }
        ListAdapter adapter = listViewA.getAdapter();
        return adapter instanceof HeaderViewListAdapter ? ((HeaderViewListAdapter) adapter).getWrappedAdapter() : adapter;
    }

    public Drawable getDivider() {
        return this.f5968e.c;
    }

    @Deprecated
    public int getDividerInset() {
        return this.f5968e.f13571e;
    }

    public int getDividerInsetEnd() {
        return this.f5968e.f13572f;
    }

    public int getDividerInsetStart() {
        return this.f5968e.f13571e;
    }

    public ListView getListView() {
        return this.f5968e.a();
    }

    public final void k(AttributeSet attributeSet, int i9) {
        c cVar = new c(this, attributeSet, i9);
        this.f5968e = cVar;
        i(c.class, cVar);
        g gVar = (g) c(g.class);
        getListView();
        gVar.getClass();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i9, int i10, int i11, int i12) {
        super.onLayout(z10, i9, i10, i11, i12);
        c cVar = this.f5968e;
        if (cVar.c == null) {
            cVar.b();
        }
    }

    public void setAdapter(ListAdapter listAdapter) {
        ListView listViewA = this.f5968e.a();
        if (listViewA != null) {
            listViewA.setAdapter(listAdapter);
        }
    }

    @Deprecated
    public void setDividerInset(int i9) {
        c cVar = this.f5968e;
        cVar.f13571e = i9;
        cVar.f13572f = 0;
        cVar.b();
    }

    public SetupWizardListLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        k(attributeSet, 0);
    }

    @TargetApi(11)
    public SetupWizardListLayout(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        k(attributeSet, i9);
    }
}
