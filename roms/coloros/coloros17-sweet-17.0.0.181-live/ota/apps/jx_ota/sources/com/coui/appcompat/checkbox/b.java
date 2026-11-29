package com.coui.appcompat.checkbox;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        COUICheckBox.SavedState savedState = new COUICheckBox.SavedState(parcel);
        savedState.f3419a = 0;
        savedState.f3419a = ((Integer) parcel.readValue(null)).intValue();
        return savedState;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i9) {
        return new COUICheckBox.SavedState[i9];
    }
}
