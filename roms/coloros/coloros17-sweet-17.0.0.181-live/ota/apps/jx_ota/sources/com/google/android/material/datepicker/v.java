package com.google.android.material.datepicker;

import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class v<S> extends b0 {
    public int Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public DateSelector f5548a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public CalendarConstraints f5549b0;

    @Override // androidx.fragment.app.u
    public final View B(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return this.f5548a0.f(layoutInflater.cloneInContext(new ContextThemeWrapper(k(), this.Z)), viewGroup, this.f5549b0, new t(1, this));
    }

    @Override // androidx.fragment.app.u
    public final void J(Bundle bundle) {
        bundle.putInt("THEME_RES_ID_KEY", this.Z);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f5548a0);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f5549b0);
    }

    @Override // androidx.fragment.app.u
    public final void z(Bundle bundle) {
        super.z(bundle);
        if (bundle == null) {
            bundle = this.f1758f;
        }
        this.Z = bundle.getInt("THEME_RES_ID_KEY");
        this.f5548a0 = (DateSelector) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.f5549b0 = (CalendarConstraints) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
    }
}
