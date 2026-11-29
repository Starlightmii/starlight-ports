package com.coui.appcompat.preference;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class j implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        COUIInputPreference.SavedState savedState = new COUIInputPreference.SavedState(parcel);
        savedState.f4191a = parcel.readString();
        return savedState;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i9) {
        return new COUIInputPreference.SavedState[i9];
    }
}
