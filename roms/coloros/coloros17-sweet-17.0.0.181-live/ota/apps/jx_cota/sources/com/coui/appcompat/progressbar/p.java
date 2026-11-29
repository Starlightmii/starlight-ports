package com.coui.appcompat.progressbar;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class p implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        COUILoadProgress.SavedState savedState = new COUILoadProgress.SavedState(parcel);
        savedState.f3617a = ((Integer) parcel.readValue(null)).intValue();
        savedState.f3618b = ((Integer) parcel.readValue(null)).intValue();
        return savedState;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i7) {
        return new COUILoadProgress.SavedState[i7];
    }
}
