package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class CompositeDateValidator implements CalendarConstraints.DateValidator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f4401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f4402b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d f4400c = new d();
    public static final e d = new e();
    public static final Parcelable.Creator<CompositeDateValidator> CREATOR = new f();

    public CompositeDateValidator(ArrayList arrayList, g gVar) {
        this.f4402b = arrayList;
        this.f4401a = gVar;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.google.android.material.datepicker.CalendarConstraints.DateValidator
    public final boolean e(long j) {
        return this.f4401a.a(this.f4402b, j);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CompositeDateValidator)) {
            return false;
        }
        CompositeDateValidator compositeDateValidator = (CompositeDateValidator) obj;
        return this.f4402b.equals(compositeDateValidator.f4402b) && this.f4401a.getId() == compositeDateValidator.f4401a.getId();
    }

    public final int hashCode() {
        return this.f4402b.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeList(this.f4402b);
        parcel.writeInt(this.f4401a.getId());
    }
}
