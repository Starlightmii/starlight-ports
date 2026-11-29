package com.coui.appcompat.viewpager;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class j implements Parcelable.ClassLoaderCreator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        COUIViewPager2.SavedState savedState = new COUIViewPager2.SavedState(parcel, null);
        savedState.f4836a = parcel.readInt();
        savedState.f4837b = parcel.readInt();
        savedState.c = parcel.readParcelable(null);
        return savedState;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i9) {
        return new COUIViewPager2.SavedState[i9];
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        COUIViewPager2.SavedState savedState = new COUIViewPager2.SavedState(parcel, classLoader);
        savedState.f4836a = parcel.readInt();
        savedState.f4837b = parcel.readInt();
        savedState.c = parcel.readParcelable(classLoader);
        return savedState;
    }
}
