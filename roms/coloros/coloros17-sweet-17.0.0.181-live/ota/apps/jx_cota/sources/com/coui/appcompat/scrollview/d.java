package com.coui.appcompat.scrollview;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        COUIScrollView.COUISavedState cOUISavedState = new COUIScrollView.COUISavedState(parcel, COUIScrollView.COUISavedState.class.getClassLoader());
        cOUISavedState.f3775a = parcel.readInt();
        return cOUISavedState;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i7) {
        return new COUIScrollView.COUISavedState[i7];
    }
}
