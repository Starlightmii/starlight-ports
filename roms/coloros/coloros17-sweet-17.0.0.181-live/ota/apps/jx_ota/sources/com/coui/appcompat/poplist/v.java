package com.coui.appcompat.poplist;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.w1;
import com.google.android.setupcompat.internal.TemplateLayout;

/* JADX INFO: loaded from: classes.dex */
public final class v implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4136b;

    public /* synthetic */ v(Object obj, int i9) {
        this.f4135a = i9;
        this.f4136b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        View view;
        Object obj = this.f4136b;
        switch (this.f4135a) {
            case 0:
                COUITouchRecyclerView cOUITouchRecyclerView = (COUITouchRecyclerView) obj;
                if (cOUITouchRecyclerView.isAttachedToWindow()) {
                    int i9 = cOUITouchRecyclerView.R;
                    if (i9 == -1) {
                        cOUITouchRecyclerView.E();
                    } else {
                        androidx.recyclerview.widget.t0 adapter = cOUITouchRecyclerView.getAdapter();
                        int itemCount = adapter != null ? adapter.getItemCount() : 0;
                        for (int iMax = Math.max(0, i9); iMax < itemCount; iMax++) {
                            w1 w1VarFindViewHolderForAdapterPosition = cOUITouchRecyclerView.findViewHolderForAdapterPosition(iMax);
                            if (w1VarFindViewHolderForAdapterPosition != null && (view = w1VarFindViewHolderForAdapterPosition.itemView) != null && view.isEnabled() && cOUITouchRecyclerView.A(view, iMax)) {
                                Rect rect = cOUITouchRecyclerView.f3867s;
                                float[] fArr = cOUITouchRecyclerView.f3857a;
                                if (cOUITouchRecyclerView.z(view, iMax, rect, fArr)) {
                                    cOUITouchRecyclerView.f3873z = false;
                                    cOUITouchRecyclerView.D = view;
                                    cOUITouchRecyclerView.G = iMax;
                                    cOUITouchRecyclerView.D(rect, fArr[0]);
                                    cOUITouchRecyclerView.E();
                                    cOUITouchRecyclerView.R = -1;
                                    com.coui.appcompat.anim.ability.i iVar = cOUITouchRecyclerView.S;
                                    cOUITouchRecyclerView.S = null;
                                    cOUITouchRecyclerView.invalidate();
                                    if (iVar != null) {
                                        iVar.run();
                                    }
                                    break;
                                }
                            }
                        }
                    }
                } else {
                    boolean z10 = COUITouchRecyclerView.T;
                    cOUITouchRecyclerView.E();
                    cOUITouchRecyclerView.R = -1;
                    cOUITouchRecyclerView.S = null;
                }
                break;
            case 1:
                TemplateLayout templateLayout = (TemplateLayout) obj;
                templateLayout.getViewTreeObserver().removeOnPreDrawListener(templateLayout.d);
                templateLayout.setXFraction(templateLayout.c);
                break;
            case 2:
                ((CoordinatorLayout) obj).v(0);
                break;
            default:
                z5.o oVar = (z5.o) obj;
                float rotation = oVar.f13778v.getRotation();
                if (oVar.f13771o != rotation) {
                    oVar.f13771o = rotation;
                    oVar.q();
                }
                break;
        }
        return true;
    }
}
