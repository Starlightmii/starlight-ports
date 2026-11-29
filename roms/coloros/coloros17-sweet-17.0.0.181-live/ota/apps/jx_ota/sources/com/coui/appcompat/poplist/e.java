package com.coui.appcompat.poplist;

import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m f3973b;

    public /* synthetic */ e(m mVar, int i9) {
        this.f3972a = i9;
        this.f3973b = mVar;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i9, long j2) {
        switch (this.f3972a) {
            case 0:
                m.a(this.f3973b, adapterView, view, i9, j2);
                break;
            default:
                m.b(this.f3973b, adapterView, view, i9, j2);
                break;
        }
    }
}
