package com.google.android.material.datepicker;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.p0;
import androidx.recyclerview.widget.s1;
import com.google.android.material.R$layout;
import com.google.android.material.R$string;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class l0 extends p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f4460a;

    public l0(s sVar) {
        this.f4460a = sVar;
    }

    @Override // androidx.recyclerview.widget.p0
    public final int getItemCount() {
        return this.f4460a.d.f4398e;
    }

    @Override // androidx.recyclerview.widget.p0
    public final void onBindViewHolder(s1 s1Var, int i7) {
        k0 k0Var = (k0) s1Var;
        s sVar = this.f4460a;
        int i10 = sVar.d.f4395a.f4409c + i7;
        String string = k0Var.f4457a.getContext().getString(R$string.mtrl_picker_navigate_to_year_description);
        String str = String.format(Locale.getDefault(), "%d", Integer.valueOf(i10));
        TextView textView = k0Var.f4457a;
        textView.setText(str);
        textView.setContentDescription(String.format(string, Integer.valueOf(i10)));
        c cVar = sVar.f4476g;
        Calendar calendarE = i0.e();
        x1.j0 j0Var = calendarE.get(1) == i10 ? cVar.f4429f : cVar.d;
        ArrayList arrayListH = sVar.f4473c.h();
        int size = arrayListH.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayListH.get(i11);
            i11++;
            calendarE.setTimeInMillis(((Long) obj).longValue());
            if (calendarE.get(1) == i10) {
                j0Var = cVar.f4428e;
            }
        }
        j0Var.d(textView);
        textView.setOnClickListener(new j0(this, i10));
    }

    @Override // androidx.recyclerview.widget.p0
    public final s1 onCreateViewHolder(ViewGroup viewGroup, int i7) {
        return new k0((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.mtrl_calendar_year, viewGroup, false));
    }
}
