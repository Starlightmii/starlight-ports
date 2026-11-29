package com.google.android.material.datepicker;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.b1;
import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
public final class o extends b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Calendar f5530a = g0.f(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Calendar f5531b = g0.f(null);
    public final /* synthetic */ MaterialCalendar c;

    public o(MaterialCalendar materialCalendar) {
        this.c = materialCalendar;
    }

    @Override // androidx.recyclerview.widget.b1
    public final void b(Canvas canvas, RecyclerView recyclerView) {
        Object obj;
        if ((recyclerView.getAdapter() instanceof j0) && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
            j0 j0Var = (j0) recyclerView.getAdapter();
            GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
            MaterialCalendar materialCalendar = this.c;
            for (androidx.core.util.c cVar : materialCalendar.f5477a0.d()) {
                Object obj2 = cVar.f1374a;
                if (obj2 != null && (obj = cVar.f1375b) != null) {
                    long jLongValue = ((Long) obj2).longValue();
                    Calendar calendar = this.f5530a;
                    calendar.setTimeInMillis(jLongValue);
                    long jLongValue2 = ((Long) obj).longValue();
                    Calendar calendar2 = this.f5531b;
                    calendar2.setTimeInMillis(jLongValue2);
                    int i9 = calendar.get(1) - j0Var.f5525a.f5478b0.f5469a.c;
                    int i10 = calendar2.get(1) - j0Var.f5525a.f5478b0.f5469a.c;
                    View viewQ = gridLayoutManager.q(i9);
                    View viewQ2 = gridLayoutManager.q(i10);
                    int i11 = gridLayoutManager.F;
                    int i12 = i9 / i11;
                    int i13 = i10 / i11;
                    int i14 = i12;
                    while (i14 <= i13) {
                        View viewQ3 = gridLayoutManager.q(gridLayoutManager.F * i14);
                        if (viewQ3 != null) {
                            canvas.drawRect(i14 == i12 ? (viewQ.getWidth() / 2) + viewQ.getLeft() : 0, viewQ3.getTop() + ((Rect) ((c) materialCalendar.f5480e0.d).c).top, i14 == i13 ? (viewQ2.getWidth() / 2) + viewQ2.getLeft() : recyclerView.getWidth(), viewQ3.getBottom() - ((Rect) ((c) materialCalendar.f5480e0.d).c).bottom, (Paint) materialCalendar.f5480e0.f1013h);
                        }
                        i14++;
                    }
                }
            }
        }
    }
}
