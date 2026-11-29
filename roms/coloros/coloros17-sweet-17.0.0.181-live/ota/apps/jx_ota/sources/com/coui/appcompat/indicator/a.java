package com.coui.appcompat.indicator;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        COUIPageIndicator.IndicatorSavedState indicatorSavedState = new COUIPageIndicator.IndicatorSavedState(parcel, COUIPageIndicator.IndicatorSavedState.class.getClassLoader());
        indicatorSavedState.f3657a = 0;
        indicatorSavedState.f3658b = 0.0f;
        indicatorSavedState.f3657a = parcel.readInt();
        indicatorSavedState.f3658b = parcel.readFloat();
        return indicatorSavedState;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i9) {
        return new COUIPageIndicator.IndicatorSavedState[i9];
    }
}
