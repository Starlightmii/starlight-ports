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
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.R$dimen;
import com.google.android.material.R$id;
import com.google.android.material.R$integer;
import com.google.android.material.R$layout;
import com.google.android.material.button.MaterialButton;
import i0.o0;

/* JADX INFO: loaded from: classes.dex */
public final class s<S> extends d0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4472b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public DateSelector f4473c;
    public CalendarConstraints d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Month f4474e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4475f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c f4476g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public RecyclerView f4477h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public RecyclerView f4478i;
    public View j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public View f4479k;

    @Override // com.google.android.material.datepicker.d0
    public final void j(v vVar) {
        this.f4435a.add(vVar);
    }

    public final void k(Month month) {
        c0 c0Var = (c0) this.f4478i.getAdapter();
        int iP = c0Var.f4432a.f4395a.p(month);
        int iP2 = iP - c0Var.f4432a.f4395a.p(this.f4474e);
        boolean z10 = Math.abs(iP2) > 3;
        boolean z11 = iP2 > 0;
        this.f4474e = month;
        if (z10 && z11) {
            this.f4478i.scrollToPosition(iP - 3);
            this.f4478i.post(new l(this, iP));
        } else if (!z10) {
            this.f4478i.post(new l(this, iP));
        } else {
            this.f4478i.scrollToPosition(iP + 3);
            this.f4478i.post(new l(this, iP));
        }
    }

    public final void l(int i7) {
        this.f4475f = i7;
        if (i7 == 2) {
            this.f4477h.getLayoutManager().r0(this.f4474e.f4409c - ((l0) this.f4477h.getAdapter()).f4460a.d.f4395a.f4409c);
            this.j.setVisibility(0);
            this.f4479k.setVisibility(8);
            return;
        }
        if (i7 == 1) {
            this.j.setVisibility(8);
            this.f4479k.setVisibility(0);
            k(this.f4474e);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f4472b = bundle.getInt("THEME_RES_ID_KEY");
        this.f4473c = (DateSelector) bundle.getParcelable("GRID_SELECTOR_KEY");
        this.d = (CalendarConstraints) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f4474e = (Month) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i7;
        int i10;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(getContext(), this.f4472b);
        this.f4476g = new c(contextThemeWrapper);
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        Month month = this.d.f4395a;
        if (w.m(contextThemeWrapper, R.attr.windowFullscreen)) {
            i7 = R$layout.mtrl_calendar_vertical;
            i10 = 1;
        } else {
            i7 = R$layout.mtrl_calendar_horizontal;
            i10 = 0;
        }
        View viewInflate = layoutInflaterCloneInContext.inflate(i7, viewGroup, false);
        Resources resources = requireContext().getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R$dimen.mtrl_calendar_navigation_bottom_padding) + resources.getDimensionPixelOffset(R$dimen.mtrl_calendar_navigation_top_padding) + resources.getDimensionPixelSize(R$dimen.mtrl_calendar_navigation_height);
        int dimensionPixelSize = resources.getDimensionPixelSize(R$dimen.mtrl_calendar_days_of_week_height);
        int i11 = z.f4510f;
        viewInflate.setMinimumHeight(dimensionPixelOffset + dimensionPixelSize + (resources.getDimensionPixelOffset(R$dimen.mtrl_calendar_month_vertical_padding) * (i11 - 1)) + (resources.getDimensionPixelSize(R$dimen.mtrl_calendar_day_height) * i11) + resources.getDimensionPixelOffset(R$dimen.mtrl_calendar_bottom_padding));
        GridView gridView = (GridView) viewInflate.findViewById(R$id.mtrl_calendar_days_of_week);
        o0.j(gridView, new m(0));
        gridView.setAdapter((ListAdapter) new k());
        gridView.setNumColumns(month.d);
        gridView.setEnabled(false);
        this.f4478i = (RecyclerView) viewInflate.findViewById(R$id.mtrl_calendar_months);
        getContext();
        this.f4478i.setLayoutManager(new n(this, i10, i10));
        this.f4478i.setTag("MONTHS_VIEW_GROUP_TAG");
        c0 c0Var = new c0(contextThemeWrapper, this.f4473c, this.d, new o(this));
        this.f4478i.setAdapter(c0Var);
        int integer = contextThemeWrapper.getResources().getInteger(R$integer.mtrl_calendar_year_selector_span);
        int i12 = R$id.mtrl_calendar_year_selector_frame;
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(i12);
        this.f4477h = recyclerView;
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
            this.f4477h.setLayoutManager(new GridLayoutManager(integer, 0));
            this.f4477h.setAdapter(new l0(this));
            this.f4477h.addItemDecoration(new p(this));
        }
        int i13 = R$id.month_navigation_fragment_toggle;
        if (viewInflate.findViewById(i13) != null) {
            MaterialButton materialButton = (MaterialButton) viewInflate.findViewById(i13);
            materialButton.setTag("SELECTOR_TOGGLE_TAG");
            o0.j(materialButton, new com.google.android.material.button.e(1, this));
            MaterialButton materialButton2 = (MaterialButton) viewInflate.findViewById(R$id.month_navigation_previous);
            materialButton2.setTag("NAVIGATION_PREV_TAG");
            MaterialButton materialButton3 = (MaterialButton) viewInflate.findViewById(R$id.month_navigation_next);
            materialButton3.setTag("NAVIGATION_NEXT_TAG");
            this.j = viewInflate.findViewById(i12);
            this.f4479k = viewInflate.findViewById(R$id.mtrl_calendar_day_selector_frame);
            l(1);
            materialButton.setText(this.f4474e.o());
            this.f4478i.addOnScrollListener(new q(this, c0Var, materialButton));
            materialButton.setOnClickListener(new a8.b0(3, this));
            materialButton3.setOnClickListener(new r(this, c0Var, 0));
            materialButton2.setOnClickListener(new r(this, c0Var, 1));
        }
        if (!w.m(contextThemeWrapper, R.attr.windowFullscreen)) {
            new androidx.recyclerview.widget.k0().b(this.f4478i);
        }
        this.f4478i.scrollToPosition(c0Var.f4432a.f4395a.p(this.f4474e));
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        bundle.putInt("THEME_RES_ID_KEY", this.f4472b);
        bundle.putParcelable("GRID_SELECTOR_KEY", this.f4473c);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.d);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.f4474e);
    }
}
