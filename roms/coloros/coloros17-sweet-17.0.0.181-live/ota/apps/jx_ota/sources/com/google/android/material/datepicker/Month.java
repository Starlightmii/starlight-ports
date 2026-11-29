package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.format.DateUtils;
import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;

/* JADX INFO: loaded from: classes.dex */
final class Month implements Comparable<Month>, Parcelable {
    public static final Parcelable.Creator<Month> CREATOR = new w(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Calendar f5488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5489b;
    public final int c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f5490e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f5491f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f5492g;

    public Month(Calendar calendar) {
        calendar.set(5, 1);
        Calendar calendarB = g0.b(calendar);
        this.f5488a = calendarB;
        this.f5489b = calendarB.get(2);
        this.c = calendarB.get(1);
        this.d = calendarB.getMaximum(7);
        this.f5490e = calendarB.getActualMaximum(5);
        this.f5491f = calendarB.getTimeInMillis();
    }

    public static Month k(int i9, int i10) {
        Calendar calendarF = g0.f(null);
        calendarF.set(1, i9);
        calendarF.set(2, i10);
        return new Month(calendarF);
    }

    public static Month l(long j2) {
        Calendar calendarF = g0.f(null);
        calendarF.setTimeInMillis(j2);
        return new Month(calendarF);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(Month month) {
        return this.f5488a.compareTo(month.f5488a);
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
        return this.f5489b == month.f5489b && this.c == month.c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f5489b), Integer.valueOf(this.c)});
    }

    public final int m() {
        Calendar calendar = this.f5488a;
        int firstDayOfWeek = calendar.get(7) - calendar.getFirstDayOfWeek();
        return firstDayOfWeek < 0 ? firstDayOfWeek + this.d : firstDayOfWeek;
    }

    public final long n(int i9) {
        Calendar calendarB = g0.b(this.f5488a);
        calendarB.set(5, i9);
        return calendarB.getTimeInMillis();
    }

    public final String o() {
        if (this.f5492g == null) {
            this.f5492g = DateUtils.formatDateTime(null, this.f5488a.getTimeInMillis(), 8228);
        }
        return this.f5492g;
    }

    public final int p(Month month) {
        if (!(this.f5488a instanceof GregorianCalendar)) {
            throw new IllegalArgumentException("Only Gregorian calendars are supported.");
        }
        return (month.f5489b - this.f5489b) + ((month.c - this.c) * 12);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        parcel.writeInt(this.c);
        parcel.writeInt(this.f5489b);
    }
}
