package com.coui.appcompat.progressbar;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        COUICircularProgressBar.SavedState savedState = new COUICircularProgressBar.SavedState(parcel);
        savedState.f3542a = ((Integer) parcel.readValue(COUICircularProgressBar.SavedState.class.getClassLoader())).intValue();
        savedState.f3543b = ((Integer) parcel.readValue(COUICircularProgressBar.SavedState.class.getClassLoader())).intValue();
        return savedState;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i7) {
        return new COUICircularProgressBar.SavedState[i7];
    }
}
