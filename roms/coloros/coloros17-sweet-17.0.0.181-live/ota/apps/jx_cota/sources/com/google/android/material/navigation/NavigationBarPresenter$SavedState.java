package com.google.android.material.navigation;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.material.internal.ParcelableSparseArray;

/* JADX INFO: loaded from: classes.dex */
class NavigationBarPresenter$SavedState implements Parcelable {
    public static final Parcelable.Creator<NavigationBarPresenter$SavedState> CREATOR = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ParcelableSparseArray f4612b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeInt(this.f4611a);
        parcel.writeParcelable(this.f4612b, 0);
    }
}
