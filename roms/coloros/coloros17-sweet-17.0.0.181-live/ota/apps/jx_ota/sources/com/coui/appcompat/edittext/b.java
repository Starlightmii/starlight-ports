package com.coui.appcompat.edittext;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        COUIEditText.COUISavedState cOUISavedState = new COUIEditText.COUISavedState(parcel);
        cOUISavedState.f3579a = parcel.readString();
        return cOUISavedState;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i9) {
        return new COUIEditText.COUISavedState[i9];
    }
}
