package com.coui.appcompat.poplist;

import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: loaded from: classes.dex */
public final class i implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4011a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m f4012b;

    public /* synthetic */ i(m mVar, int i9) {
        this.f4011a = i9;
        this.f4012b = mVar;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i9, long j2) {
        m mVar = this.f4012b;
        switch (this.f4011a) {
            case 0:
                if (a0.e(i9)) {
                    int i10 = i9 / 2;
                    AdapterView.OnItemClickListener onItemClickListener = mVar.A;
                    if (onItemClickListener != null) {
                        onItemClickListener.onItemClick(adapterView, view, i10, j2);
                    }
                    if (mVar.f4053n.getParent() == null || mVar.K == i10) {
                        mVar.x(view, i10);
                    } else {
                        mVar.f4063y.d(false);
                        mVar.f4063y.f3828b = new ae.c(this, view, i10, 1);
                    }
                    break;
                }
                break;
            default:
                int[] iArr = a0.f3897z;
                int i11 = i9 / 2;
                if (mVar.f4064z.d()) {
                    i11--;
                }
                int i12 = i11;
                if (i12 >= 0) {
                    AdapterView.OnItemClickListener onItemClickListener2 = mVar.B;
                    if (onItemClickListener2 != null) {
                        onItemClickListener2.onItemClick(adapterView, view, i12, j2);
                    }
                    break;
                } else {
                    COUIPopupMenuRootView cOUIPopupMenuRootView = mVar.f4063y;
                    View.OnClickListener onClickListener = cOUIPopupMenuRootView.f3839u;
                    if (onClickListener != null) {
                        if (view == null) {
                            view = cOUIPopupMenuRootView.f3842y;
                        }
                        if (view != null) {
                            onClickListener.onClick(view);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
