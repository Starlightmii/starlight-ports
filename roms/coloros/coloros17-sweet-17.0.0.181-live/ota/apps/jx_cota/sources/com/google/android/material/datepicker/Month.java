package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.format.DateUtils;
import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;

/* JADX INFO: loaded from: classes.dex */
final class Month implements Comparable<Month>, Parcelable {
    public static final Parcelable.Creator<Month> CREATOR = new y(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Calendar f4407a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4408b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4409c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4410e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f4411f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f4412g;

    public Month(Calendar calendar) {
        calendar.set(5, 1);
        Calendar calendarB = i0.b(calendar);
        this.f4407a = calendarB;
        this.f4408b = calendarB.get(2);
        this.f4409c = calendarB.get(1);
        this.d = calendarB.getMaximum(7);
        this.f4410e = calendarB.getActualMaximum(5);
        this.f4411f = calendarB.getTimeInMillis();
    }

    public static Month k(int i7, int i10) {
        Calendar calendarF = i0.f(null);
        calendarF.set(1, i7);
        calendarF.set(2, i10);
        return new Month(calendarF);
    }

    public static Month l(long j) {
        Calendar calendarF = i0.f(null);
        calendarF.setTimeInMillis(j);
        return new Month(calendarF);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(Month month) {
        return this.f4407a.compareTo(month.f4407a);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Month)) {
            return false;
        }
        Month month = (Month) obj;
        return this.f4408b == month.f4408b && this.f4409c == month.f4409c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f4408b), Integer.valueOf(this.f4409c)});
    }

    public final int m() {
        Calendar calendar = this.f4407a;
        int firstDayOfWeek = calendar.get(7) - calendar.getFirstDayOfWeek();
        return firstDayOfWeek < 0 ? firstDayOfWeek + this.d : firstDayOfWeek;
    }

    public final long n(int i7) {
        Calendar calendarB = i0.b(this.f4407a);
        calendarB.set(5, i7);
        return calendarB.getTimeInMillis();
    }

    public final String o() {
        if (this.f4412g == null) {
            this.f4412g = DateUtils.formatDateTime(null, this.f4407a.getTimeInMillis(), 8228);
        }
        return this.f4412g;
    }

    public final int p(Month month) {
        if (!(this.f4407a instanceof GregorianCalendar)) {
            throw new IllegalArgumentException("Only Gregorian calendars are supported.");
        }
        return (month.f4408b - this.f4408b) + ((month.f4409c - this.f4409c) * 12);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeInt(this.f4409c);
        parcel.writeInt(this.f4408b);
    }
}
