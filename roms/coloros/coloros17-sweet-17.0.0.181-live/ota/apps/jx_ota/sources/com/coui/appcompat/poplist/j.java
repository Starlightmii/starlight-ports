package com.coui.appcompat.poplist;

import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: loaded from: classes.dex */
public final class j implements AdapterView.OnItemLongClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4022a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m f4023b;

    public /* synthetic */ j(m mVar, int i9) {
        this.f4022a = i9;
        this.f4023b = mVar;
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public final boolean onItemLongClick(AdapterView adapterView, View view, int i9, long j2) {
        m mVar = this.f4023b;
        switch (this.f4022a) {
            case 0:
                if (a0.e(i9)) {
                    return mVar.h(view, i9 / 2);
                }
                return false;
            default:
                int[] iArr = a0.f3897z;
                int i10 = i9 / 2;
                if (mVar.f4064z.d()) {
                    i10--;
                }
                if (i10 < 0) {
                    mVar.f4063y.d(true);
                    return true;
                }
                mVar.j(i10);
                return false;
        }
    }
}
