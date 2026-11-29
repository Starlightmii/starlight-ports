package com.google.android.material.datepicker;

import android.view.View;
import android.widget.AdapterView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class a0 implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MaterialCalendarGridView f4418a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c0 f4419b;

    public a0(c0 c0Var, MaterialCalendarGridView materialCalendarGridView) {
        this.f4419b = c0Var;
        this.f4418a = materialCalendarGridView;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i7, long j) {
        MaterialCalendarGridView materialCalendarGridView = this.f4418a;
        z zVarA = materialCalendarGridView.a();
        if (i7 < zVarA.f4511a.m() || i7 > zVarA.b()) {
            return;
        }
        o oVar = this.f4419b.f4434c;
        long jLongValue = materialCalendarGridView.a().getItem(i7).longValue();
        s sVar = oVar.f4462a;
        if (sVar.d.f4397c.e(jLongValue)) {
            sVar.f4473c.j(jLongValue);
            Iterator it = sVar.f4435a.iterator();
            while (it.hasNext()) {
                ((v) it.next()).b(sVar.f4473c.i());
            }
            sVar.f4478i.getAdapter().notifyDataSetChanged();
            RecyclerView recyclerView = sVar.f4477h;
            if (recyclerView != null) {
                recyclerView.getAdapter().notifyDataSetChanged();
            }
        }
    }
}
