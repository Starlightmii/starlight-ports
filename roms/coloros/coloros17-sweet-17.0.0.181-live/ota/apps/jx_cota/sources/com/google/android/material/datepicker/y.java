package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class y implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4509a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f4509a) {
            case 0:
                return Month.k(parcel.readInt(), parcel.readInt());
            case 1:
                return new DateValidatorPointBackward(parcel.readLong());
            case 2:
                return new DateValidatorPointForward(parcel.readLong());
            case 3:
                RangeDateSelector rangeDateSelector = new RangeDateSelector();
                rangeDateSelector.f4414b = null;
                rangeDateSelector.f4415c = null;
                rangeDateSelector.d = null;
                rangeDateSelector.f4416e = null;
                rangeDateSelector.f4414b = (Long) parcel.readValue(Long.class.getClassLoader());
                rangeDateSelector.f4415c = (Long) parcel.readValue(Long.class.getClassLoader());
                return rangeDateSelector;
            default:
                SingleDateSelector singleDateSelector = new SingleDateSelector();
                singleDateSelector.f4417a = (Long) parcel.readValue(Long.class.getClassLoader());
                return singleDateSelector;
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i7) {
        switch (this.f4509a) {
            case 0:
                return new Month[i7];
            case 1:
                return new DateValidatorPointBackward[i7];
            case 2:
                return new DateValidatorPointForward[i7];
            case 3:
                return new RangeDateSelector[i7];
            default:
                return new SingleDateSelector[i7];
        }
    }
}
