package com.coui.appcompat.scrollview;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        COUINestedScrollView.COUISavedState cOUISavedState = new COUINestedScrollView.COUISavedState(parcel, COUINestedScrollView.COUISavedState.class.getClassLoader());
        cOUISavedState.f4555a = parcel.readInt();
        return cOUISavedState;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i9) {
        return new COUINestedScrollView.COUISavedState[i9];
    }
}
