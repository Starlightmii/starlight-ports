package com.coui.appcompat.searchview;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        COUISearchBar.COUISavedState cOUISavedState = new COUISearchBar.COUISavedState(parcel);
        cOUISavedState.f4627a = parcel.readFloat();
        return cOUISavedState;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i9) {
        return new COUISearchBar.COUISavedState[i9];
    }
}
