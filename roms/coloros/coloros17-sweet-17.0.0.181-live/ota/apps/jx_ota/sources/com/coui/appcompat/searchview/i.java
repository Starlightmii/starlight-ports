package com.coui.appcompat.searchview;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class i implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        COUISearchViewAnimate.COUISavedState cOUISavedState = new COUISearchViewAnimate.COUISavedState(parcel);
        cOUISavedState.f4661a = parcel.readFloat();
        return cOUISavedState;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i9) {
        return new COUISearchViewAnimate.COUISavedState[i9];
    }
}
