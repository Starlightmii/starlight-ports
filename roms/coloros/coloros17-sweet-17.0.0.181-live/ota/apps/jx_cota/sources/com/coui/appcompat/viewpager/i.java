package com.coui.appcompat.viewpager;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class i implements Parcelable.ClassLoaderCreator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        COUIViewPager2.SavedState savedState = new COUIViewPager2.SavedState(parcel, null);
        savedState.f4109a = parcel.readInt();
        savedState.f4110b = parcel.readInt();
        savedState.f4111c = parcel.readParcelable(null);
        return savedState;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i7) {
        return new COUIViewPager2.SavedState[i7];
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        COUIViewPager2.SavedState savedState = new COUIViewPager2.SavedState(parcel, classLoader);
        savedState.f4109a = parcel.readInt();
        savedState.f4110b = parcel.readInt();
        savedState.f4111c = parcel.readParcelable(classLoader);
        return savedState;
    }
}
