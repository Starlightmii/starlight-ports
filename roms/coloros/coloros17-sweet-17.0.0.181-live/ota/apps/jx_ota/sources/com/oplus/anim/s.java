package com.oplus.anim;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class s implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        EffectiveAnimationView.SavedState savedState = new EffectiveAnimationView.SavedState(parcel);
        savedState.f7230a = parcel.readString();
        savedState.c = parcel.readFloat();
        savedState.d = parcel.readInt() == 1;
        savedState.f7232e = parcel.readString();
        savedState.f7233f = parcel.readInt();
        savedState.f7234g = parcel.readInt();
        return savedState;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i9) {
        return new EffectiveAnimationView.SavedState[i9];
    }
}
