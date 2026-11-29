package com.coui.appcompat.poplist;

import android.util.Log;
import android.view.View;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4127a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f4128b = new HashMap();
    public boolean c = false;
    public boolean d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ COUITouchListView f4129e;

    public t(COUITouchListView cOUITouchListView) {
        this.f4129e = cOUITouchListView;
    }

    public final void a(int i9, boolean z10) {
        COUITouchListView cOUITouchListView = this.f4129e;
        int i10 = cOUITouchListView.f3845h;
        if (i10 != -1 && COUITouchListView.b(cOUITouchListView.getChildAt(i10 - cOUITouchListView.getFirstVisiblePosition()))) {
            float f3 = z10 ? 1.0f : 0.0f;
            int i11 = cOUITouchListView.f3845h;
            if (i11 > 0 && (!z10 || i9 != -2)) {
                b(f3, (i11 - 1) - cOUITouchListView.getFirstVisiblePosition());
            }
            if (cOUITouchListView.f3845h < cOUITouchListView.getCount() - 1) {
                if (z10 && i9 == 2) {
                    return;
                }
                b(f3, (cOUITouchListView.f3845h + 1) - cOUITouchListView.getFirstVisiblePosition());
            }
        }
    }

    public final void b(float f3, int i9) {
        COUITouchListView cOUITouchListView = this.f4129e;
        View childAt = cOUITouchListView.getChildAt(i9);
        if (childAt == null || this.c || this.d || childAt.getAlpha() == f3) {
            return;
        }
        int firstVisiblePosition = cOUITouchListView.getFirstVisiblePosition() + i9;
        if (firstVisiblePosition < 0 || firstVisiblePosition >= cOUITouchListView.getAdapter().getCount()) {
            Log.e("COUITouchListView", "startDividerAnimation adapterPosition in error range！,getAdapter().getCount():" + cOUITouchListView.getAdapter().getCount() + ",position:" + i9 + ",getFirstVisiblePosition():" + cOUITouchListView.getFirstVisiblePosition());
            return;
        }
        if (cOUITouchListView.getAdapter().getItemViewType(firstVisiblePosition) == 2) {
            return;
        }
        HashMap map = this.f4128b;
        g1.i iVar = (g1.i) map.get(childAt);
        if (iVar == null) {
            iVar = new g1.i(new androidx.dynamicanimation.animation.h());
            g1.j jVar = new g1.j();
            jVar.a(0.0f);
            jVar.b(0.25f);
            iVar.x = jVar;
            iVar.h(0.002f);
            iVar.b(new s(childAt, 0));
            iVar.j(1.0f);
            map.put(childAt, iVar);
        }
        iVar.k(f3);
    }
}
