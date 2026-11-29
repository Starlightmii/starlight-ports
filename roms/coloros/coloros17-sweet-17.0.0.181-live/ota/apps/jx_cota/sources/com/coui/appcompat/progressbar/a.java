package com.coui.appcompat.progressbar;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        COUICircleProgressBar.SavedState savedState = new COUICircleProgressBar.SavedState(parcel);
        savedState.f3523a = ((Integer) parcel.readValue(null)).intValue();
        return savedState;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i7) {
        return new COUICircleProgressBar.SavedState[i7];
    }
}
