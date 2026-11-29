package com.airbnb.lottie;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        LottieAnimationView.SavedState savedState = new LottieAnimationView.SavedState(parcel);
        savedState.f2753a = parcel.readString();
        savedState.f2755c = parcel.readFloat();
        savedState.d = parcel.readInt() == 1;
        savedState.f2756e = parcel.readString();
        savedState.f2757f = parcel.readInt();
        savedState.f2758g = parcel.readInt();
        return savedState;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i7) {
        return new LottieAnimationView.SavedState[i7];
    }
}
