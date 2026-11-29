package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class f implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        ArrayList arrayList = parcel.readArrayList(CalendarConstraints.DateValidator.class.getClassLoader());
        int i7 = parcel.readInt();
        g gVar = CompositeDateValidator.d;
        if (i7 != 2 && i7 == 1) {
            gVar = CompositeDateValidator.f4400c;
        }
        arrayList.getClass();
        return new CompositeDateValidator(arrayList, gVar);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i7) {
        return new CompositeDateValidator[i7];
    }
}
