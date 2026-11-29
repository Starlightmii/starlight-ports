package com.coui.appcompat.progressbar;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        COUICircularProgressBar.SavedState savedState = new COUICircularProgressBar.SavedState(parcel);
        savedState.f4378a = ((Integer) parcel.readValue(COUICircularProgressBar.SavedState.class.getClassLoader())).intValue();
        savedState.f4379b = ((Integer) parcel.readValue(COUICircularProgressBar.SavedState.class.getClassLoader())).intValue();
        return savedState;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i9) {
        return new COUICircularProgressBar.SavedState[i9];
    }
}
