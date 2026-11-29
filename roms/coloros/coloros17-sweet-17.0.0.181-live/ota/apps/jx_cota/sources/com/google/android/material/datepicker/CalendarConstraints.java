package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class CalendarConstraints implements Parcelable {
    public static final Parcelable.Creator<CalendarConstraints> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Month f4395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Month f4396b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DateValidator f4397c;
    public final Month d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4398e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f4399f;

    public interface DateValidator extends Parcelable {
        boolean e(long j);
    }

    public CalendarConstraints(Month month, Month month2, DateValidator dateValidator, Month month3) {
        this.f4395a = month;
        this.f4396b = month2;
        this.d = month3;
        this.f4397c = dateValidator;
        if (month3 != null && month.f4407a.compareTo(month3.f4407a) > 0) {
            throw new IllegalArgumentException("start Month cannot be after current Month");
        }
        if (month3 != null && month3.compareTo(month2) > 0) {
            throw new IllegalArgumentException("current Month cannot be after end Month");
        }
        this.f4399f = month.p(month2) + 1;
        this.f4398e = (month2.f4409c - month.f4409c) + 1;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CalendarConstraints)) {
            return false;
        }
        CalendarConstraints calendarConstraints = (CalendarConstraints) obj;
        return this.f4395a.equals(calendarConstraints.f4395a) && this.f4396b.equals(calendarConstraints.f4396b) && Objects.equals(this.d, calendarConstraints.d) && this.f4397c.equals(calendarConstraints.f4397c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f4395a, this.f4396b, this.d, this.f4397c});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeParcelable(this.f4395a, 0);
        parcel.writeParcelable(this.f4396b, 0);
        parcel.writeParcelable(this.d, 0);
        parcel.writeParcelable(this.f4397c, 0);
    }
}
