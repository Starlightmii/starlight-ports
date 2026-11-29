package com.google.android.material.datepicker;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.p1;
import androidx.recyclerview.widget.x0;
import java.util.ArrayList;
import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
public final class p extends x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Calendar f4463a = i0.f(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Calendar f4464b = i0.f(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ s f4465c;

    public p(s sVar) {
        this.f4465c = sVar;
    }

    @Override // androidx.recyclerview.widget.x0
    public final void onDraw(Canvas canvas, RecyclerView recyclerView, p1 p1Var) {
        p pVar = this;
        if ((recyclerView.getAdapter() instanceof l0) && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
            l0 l0Var = (l0) recyclerView.getAdapter();
            GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
            s sVar = pVar.f4465c;
            ArrayList arrayListD = sVar.f4473c.d();
            int size = arrayListD.size();
            int i7 = 0;
            while (i7 < size) {
                Object obj = arrayListD.get(i7);
                i7++;
                h0.b bVar = (h0.b) obj;
                Object obj2 = bVar.f6115a;
                if (obj2 != null) {
                    Object obj3 = bVar.f6116b;
                    if (obj3 != null) {
                        long jLongValue = ((Long) obj2).longValue();
                        Calendar calendar = pVar.f4463a;
                        calendar.setTimeInMillis(jLongValue);
                        long jLongValue2 = ((Long) obj3).longValue();
                        Calendar calendar2 = pVar.f4464b;
                        calendar2.setTimeInMillis(jLongValue2);
                        int i10 = calendar.get(1) - l0Var.f4460a.d.f4395a.f4409c;
                        int i11 = calendar2.get(1) - l0Var.f4460a.d.f4395a.f4409c;
                        View viewQ = gridLayoutManager.q(i10);
                        View viewQ2 = gridLayoutManager.q(i11);
                        int i12 = gridLayoutManager.F;
                        int i13 = i10 / i12;
                        int i14 = i11 / i12;
                        for (int i15 = i13; i15 <= i14; i15++) {
                            View viewQ3 = gridLayoutManager.q(gridLayoutManager.F * i15);
                            if (viewQ3 != null) {
                                int top = viewQ3.getTop() + ((Rect) sVar.f4476g.d.f10282b).top;
                                int bottom = viewQ3.getBottom() - ((Rect) sVar.f4476g.d.f10282b).bottom;
                                canvas.drawRect(i15 == i13 ? (viewQ.getWidth() / 2) + viewQ.getLeft() : 0, top, i15 == i14 ? (viewQ2.getWidth() / 2) + viewQ2.getLeft() : recyclerView.getWidth(), bottom, sVar.f4476g.f4431h);
                            }
                        }
                    }
                }
                pVar = this;
            }
        }
    }
}
