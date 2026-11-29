package com.coui.appcompat.indicator;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        COUIPageIndicator2.IndicatorSavedState indicatorSavedState = new COUIPageIndicator2.IndicatorSavedState(parcel, COUIPageIndicator2.IndicatorSavedState.class.getClassLoader());
        indicatorSavedState.f3674a = 0;
        indicatorSavedState.f3675b = 0.0f;
        indicatorSavedState.f3674a = parcel.readInt();
        indicatorSavedState.f3675b = parcel.readFloat();
        return indicatorSavedState;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i9) {
        return new COUIPageIndicator2.IndicatorSavedState[i9];
    }
}
