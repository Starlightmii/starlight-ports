package com.coui.appcompat.poplist;

import android.view.View;
import android.widget.AbsListView;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class r implements AbsListView.OnScrollListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ COUITouchListView f4107a;

    public r(COUITouchListView cOUITouchListView) {
        this.f4107a = cOUITouchListView;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i9, int i10, int i11) {
        COUITouchListView cOUITouchListView = this.f4107a;
        ArrayList arrayList = cOUITouchListView.f3852u;
        if (arrayList != null) {
            int iIntValue = ((Integer) arrayList.get(i9)).intValue();
            View childAt = absListView.getChildAt(0);
            if (childAt != null) {
                iIntValue = (iIntValue - childAt.getHeight()) - childAt.getTop();
            }
            cOUITouchListView.f3855y = iIntValue;
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i9) {
        t tVar = this.f4107a.C;
        if (tVar.f4127a != i9) {
            if ((i9 == 1 || i9 == 2) && !tVar.f4129e.f3851t) {
                for (Map.Entry entry : tVar.f4128b.entrySet()) {
                    g1.i iVar = (g1.i) entry.getValue();
                    if (iVar.f9042i) {
                        iVar.m();
                        ((View) entry.getKey()).setAlpha(1.0f);
                    }
                }
                tVar.c = true;
            } else {
                tVar.c = false;
            }
            tVar.f4127a = i9;
        }
    }
}
