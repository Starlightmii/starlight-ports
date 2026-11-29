package com.coui.appcompat.anim.ability;

import android.graphics.Rect;
import android.view.ViewGroup;
import com.coui.appcompat.poplist.COUITouchRecyclerView;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r implements g1.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3243b;

    public /* synthetic */ r(Object obj, int i9) {
        this.f3242a = i9;
        this.f3243b = obj;
    }

    @Override // g1.g
    public final void a(g1.h hVar, float f3, float f10) {
        switch (this.f3242a) {
            case 0:
                ((s) this.f3243b).k(f3 / 10000.0f);
                break;
            case 1:
                COUITouchRecyclerView cOUITouchRecyclerView = (COUITouchRecyclerView) this.f3243b;
                Rect rect = cOUITouchRecyclerView.f3866r;
                float f11 = (rect.left + rect.right) / 2.0f;
                float f12 = (rect.top + rect.bottom) / 2.0f;
                Rect rect2 = cOUITouchRecyclerView.f3867s;
                float fSqrt = (float) Math.sqrt(Math.pow(((rect2.top + rect2.bottom) / 2.0f) - f12, 2.0d) + Math.pow(((rect2.left + rect2.right) / 2.0f) - f11, 2.0d));
                float fMax = Math.max(0.0f, Math.min(1.0f, fSqrt > 0.0f ? f3 / fSqrt : 1.0f));
                Rect rect3 = cOUITouchRecyclerView.f3863i;
                Rect rect4 = new Rect(rect3);
                int i9 = rect.left;
                int iRound = Math.round(((rect2.left - i9) * fMax) + i9);
                int i10 = rect.top;
                int iRound2 = Math.round(((rect2.top - i10) * fMax) + i10);
                int i11 = rect.right;
                int iRound3 = Math.round(((rect2.right - i11) * fMax) + i11);
                int i12 = rect.bottom;
                rect3.set(iRound, iRound2, iRound3, Math.round(((rect2.bottom - i12) * fMax) + i12));
                float f13 = cOUITouchRecyclerView.J;
                cOUITouchRecyclerView.I = androidx.view.e.a(cOUITouchRecyclerView.K, f13, fMax, f13);
                float f14 = cOUITouchRecyclerView.M;
                cOUITouchRecyclerView.L = androidx.view.e.a(cOUITouchRecyclerView.N, f14, fMax, f14);
                cOUITouchRecyclerView.F();
                cOUITouchRecyclerView.f3869u.setBounds(rect3);
                if (!cOUITouchRecyclerView.f3873z) {
                    cOUITouchRecyclerView.B();
                }
                rect4.union(rect3);
                cOUITouchRecyclerView.invalidate(rect4);
                break;
            default:
                w1.i iVar = (w1.i) this.f3243b;
                iVar.getClass();
                float fMax2 = Math.max(0.0f, Math.min(1.0f, (f3 - 0.2f) / 0.8f));
                ViewGroup.LayoutParams layoutParams = iVar.d.getLayoutParams();
                int i13 = iVar.f13503h;
                layoutParams.width = (int) (((i13 + iVar.f13498a) * fMax2) + i13);
                float fMax3 = Math.max(0.0f, Math.min((0.6f - f3) / 0.6f, 1.0f));
                iVar.c.setAlpha(fMax3);
                if (fMax3 == 0.0f) {
                    iVar.c.setVisibility(8);
                } else {
                    iVar.c.setVisibility(0);
                }
                iVar.requestLayout();
                iVar.f13511v = f3;
                break;
        }
    }
}
