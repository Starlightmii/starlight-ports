package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class CompositeDateValidator implements CalendarConstraints.DateValidator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f5473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f5474b;
    public static final d c = new d();
    public static final e d = new e();
    public static final Parcelable.Creator<CompositeDateValidator> CREATOR = new f();

    public CompositeDateValidator(ArrayList arrayList, g gVar) {
        this.f5474b = arrayList;
        this.f5473a = gVar;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.google.android.material.datepicker.CalendarConstraints.DateValidator
    public final boolean e(long j2) {
        return this.f5473a.a(this.f5474b, j2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CompositeDateValidator)) {
            return false;
        }
        CompositeDateValidator compositeDateValidator = (CompositeDateValidator) obj;
        return this.f5474b.equals(compositeDateValidator.f5474b) && this.f5473a.getId() == compositeDateValidator.f5473a.getId();
    }

    public final int hashCode() {
        return this.f5474b.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        parcel.writeList(this.f5474b);
        parcel.writeInt(this.f5473a.getId());
    }
}
