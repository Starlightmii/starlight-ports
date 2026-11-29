package com.google.android.material.datepicker;

import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class x<S> extends d0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4507b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public DateSelector f4508c;
    public CalendarConstraints d;

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f4507b = bundle.getInt("THEME_RES_ID_KEY");
        this.f4508c = (DateSelector) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.d = (CalendarConstraints) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return this.f4508c.f(layoutInflater.cloneInContext(new ContextThemeWrapper(getContext(), this.f4507b)), viewGroup, this.d, new v(this, 1));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        bundle.putInt("THEME_RES_ID_KEY", this.f4507b);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f4508c);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.d);
    }
}
