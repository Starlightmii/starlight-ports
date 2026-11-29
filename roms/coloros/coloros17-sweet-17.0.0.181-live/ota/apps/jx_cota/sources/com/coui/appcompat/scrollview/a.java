package com.coui.appcompat.scrollview;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        COUIHorizontalScrollView.COUISavedState cOUISavedState = new COUIHorizontalScrollView.COUISavedState(parcel, COUIHorizontalScrollView.COUISavedState.class.getClassLoader());
        cOUISavedState.f3726a = parcel.readInt();
        return cOUISavedState;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i7) {
        return new COUIHorizontalScrollView.COUISavedState[i7];
    }
}
