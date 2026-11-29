package com.google.android.material.datepicker;

import android.R;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.core.view.t0;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.o0;
import com.google.android.material.R$dimen;
import com.google.android.material.R$id;
import com.google.android.material.R$integer;
import com.google.android.material.R$layout;
import com.google.android.material.button.MaterialButton;

/* JADX INFO: loaded from: classes.dex */
public final class MaterialCalendar<S> extends b0 {
    public int Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public DateSelector f5477a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public CalendarConstraints f5478b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public Month f5479c0;
    public CalendarSelector d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public androidx.constraintlayout.motion.widget.g f5480e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public RecyclerView f5481f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public RecyclerView f5482g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public View f5483h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public View f5484i0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class CalendarSelector {
        public static final CalendarSelector DAY;
        public static final CalendarSelector YEAR;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ CalendarSelector[] f5485a;

        static {
            CalendarSelector calendarSelector = new CalendarSelector("DAY", 0);
            DAY = calendarSelector;
            CalendarSelector calendarSelector2 = new CalendarSelector("YEAR", 1);
            YEAR = calendarSelector2;
            f5485a = new CalendarSelector[]{calendarSelector, calendarSelector2};
        }

        public static CalendarSelector valueOf(String str) {
            return (CalendarSelector) Enum.valueOf(CalendarSelector.class, str);
        }

        public static CalendarSelector[] values() {
            return (CalendarSelector[]) f5485a.clone();
        }
    }

    @Override // androidx.fragment.app.u
    public final View B(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i9;
        int i10;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(k(), this.Z);
        this.f5480e0 = new androidx.constraintlayout.motion.widget.g(contextThemeWrapper);
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        Month month = this.f5478b0.f5469a;
        if (u.f0(R.attr.windowFullscreen, contextThemeWrapper)) {
            i9 = R$layout.mtrl_calendar_vertical;
            i10 = 1;
        } else {
            i9 = R$layout.mtrl_calendar_horizontal;
            i10 = 0;
        }
        View viewInflate = layoutInflaterCloneInContext.inflate(i9, viewGroup, false);
        Resources resources = U().getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R$dimen.mtrl_calendar_navigation_bottom_padding) + resources.getDimensionPixelOffset(R$dimen.mtrl_calendar_navigation_top_padding) + resources.getDimensionPixelSize(R$dimen.mtrl_calendar_navigation_height);
        int dimensionPixelSize = resources.getDimensionPixelSize(R$dimen.mtrl_calendar_days_of_week_height);
        int i11 = x.f5551f;
        viewInflate.setMinimumHeight(dimensionPixelOffset + dimensionPixelSize + (resources.getDimensionPixelOffset(R$dimen.mtrl_calendar_month_vertical_padding) * (i11 - 1)) + (resources.getDimensionPixelSize(R$dimen.mtrl_calendar_day_height) * i11) + resources.getDimensionPixelOffset(R$dimen.mtrl_calendar_bottom_padding));
        GridView gridView = (GridView) viewInflate.findViewById(R$id.mtrl_calendar_days_of_week);
        t0.j(gridView, new l(0));
        gridView.setAdapter((ListAdapter) new k());
        gridView.setNumColumns(month.d);
        gridView.setEnabled(false);
        this.f5482g0 = (RecyclerView) viewInflate.findViewById(R$id.mtrl_calendar_months);
        this.f5482g0.setLayoutManager(new m(this, i10, i10));
        this.f5482g0.setTag("MONTHS_VIEW_GROUP_TAG");
        a0 a0Var = new a0(contextThemeWrapper, this.f5477a0, this.f5478b0, new n(this));
        this.f5482g0.setAdapter(a0Var);
        int integer = contextThemeWrapper.getResources().getInteger(R$integer.mtrl_calendar_year_selector_span);
        int i12 = R$id.mtrl_calendar_year_selector_frame;
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(i12);
        this.f5481f0 = recyclerView;
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
            this.f5481f0.setLayoutManager(new GridLayoutManager(integer, 0));
            this.f5481f0.setAdapter(new j0(this));
            this.f5481f0.addItemDecoration(new o(this));
        }
        int i13 = R$id.month_navigation_fragment_toggle;
        if (viewInflate.findViewById(i13) != null) {
            MaterialButton materialButton = (MaterialButton) viewInflate.findViewById(i13);
            materialButton.setTag("SELECTOR_TOGGLE_TAG");
            t0.j(materialButton, new androidx.preference.a0(this, 2));
            MaterialButton materialButton2 = (MaterialButton) viewInflate.findViewById(R$id.month_navigation_previous);
            materialButton2.setTag("NAVIGATION_PREV_TAG");
            MaterialButton materialButton3 = (MaterialButton) viewInflate.findViewById(R$id.month_navigation_next);
            materialButton3.setTag("NAVIGATION_NEXT_TAG");
            this.f5483h0 = viewInflate.findViewById(i12);
            this.f5484i0 = viewInflate.findViewById(R$id.mtrl_calendar_day_selector_frame);
            c0(CalendarSelector.DAY);
            materialButton.setText(this.f5479c0.o());
            this.f5482g0.addOnScrollListener(new p(this, a0Var, materialButton));
            materialButton.setOnClickListener(new r(3, this));
            materialButton3.setOnClickListener(new q(this, a0Var, 0));
            materialButton2.setOnClickListener(new q(this, a0Var, 1));
        }
        if (!u.f0(R.attr.windowFullscreen, contextThemeWrapper)) {
            new o0().b(this.f5482g0);
        }
        this.f5482g0.scrollToPosition(a0Var.f5497a.f5469a.p(this.f5479c0));
        return viewInflate;
    }

    @Override // androidx.fragment.app.u
    public final void J(Bundle bundle) {
        bundle.putInt("THEME_RES_ID_KEY", this.Z);
        bundle.putParcelable("GRID_SELECTOR_KEY", this.f5477a0);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f5478b0);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.f5479c0);
    }

    @Override // com.google.android.material.datepicker.b0
    public final void a0(t tVar) {
        this.Y.add(tVar);
    }

    public final void b0(Month month) {
        a0 a0Var = (a0) this.f5482g0.getAdapter();
        int iP = a0Var.f5497a.f5469a.p(month);
        int iP2 = iP - a0Var.f5497a.f5469a.p(this.f5479c0);
        boolean z10 = Math.abs(iP2) > 3;
        boolean z11 = iP2 > 0;
        this.f5479c0 = month;
        if (z10 && z11) {
            this.f5482g0.scrollToPosition(iP - 3);
            this.f5482g0.post(new androidx.emoji2.text.h(this, iP, 3));
        } else if (!z10) {
            this.f5482g0.post(new androidx.emoji2.text.h(this, iP, 3));
        } else {
            this.f5482g0.scrollToPosition(iP + 3);
            this.f5482g0.post(new androidx.emoji2.text.h(this, iP, 3));
        }
    }

    public final void c0(CalendarSelector calendarSelector) {
        this.d0 = calendarSelector;
        if (calendarSelector == CalendarSelector.YEAR) {
            this.f5481f0.getLayoutManager().r0(this.f5479c0.c - ((j0) this.f5481f0.getAdapter()).f5525a.f5478b0.f5469a.c);
            this.f5483h0.setVisibility(0);
            this.f5484i0.setVisibility(8);
            return;
        }
        if (calendarSelector == CalendarSelector.DAY) {
            this.f5483h0.setVisibility(8);
            this.f5484i0.setVisibility(0);
            b0(this.f5479c0);
        }
    }

    @Override // androidx.fragment.app.u
    public final void z(Bundle bundle) {
        super.z(bundle);
        if (bundle == null) {
            bundle = this.f1758f;
        }
        this.Z = bundle.getInt("THEME_RES_ID_KEY");
        this.f5477a0 = (DateSelector) bundle.getParcelable("GRID_SELECTOR_KEY");
        this.f5478b0 = (CalendarConstraints) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f5479c0 = (Month) bundle.getParcelable("CURRENT_MONTH_KEY");
    }
}
