package com.google.android.material.datepicker;

import android.view.View;
import android.widget.AdapterView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class y implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MaterialCalendarGridView f5555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a0 f5556b;

    public y(a0 a0Var, MaterialCalendarGridView materialCalendarGridView) {
        this.f5556b = a0Var;
        this.f5555a = materialCalendarGridView;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i9, long j2) {
        MaterialCalendarGridView materialCalendarGridView = this.f5555a;
        x xVarA = materialCalendarGridView.a();
        if (i9 < xVarA.f5552a.m() || i9 > xVarA.b()) {
            return;
        }
        n nVar = this.f5556b.c;
        long jLongValue = materialCalendarGridView.a().getItem(i9).longValue();
        MaterialCalendar materialCalendar = nVar.f5529a;
        if (materialCalendar.f5478b0.c.e(jLongValue)) {
            materialCalendar.f5477a0.j(jLongValue);
            Iterator it = materialCalendar.Y.iterator();
            while (it.hasNext()) {
                ((t) it.next()).b(materialCalendar.f5477a0.i());
            }
            materialCalendar.f5482g0.getAdapter().notifyDataSetChanged();
            RecyclerView recyclerView = materialCalendar.f5481f0;
            if (recyclerView != null) {
                recyclerView.getAdapter().notifyDataSetChanged();
            }
        }
    }
}
