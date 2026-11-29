package com.oplus.anim;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class p implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        EffectiveAnimationView.SavedState savedState = new EffectiveAnimationView.SavedState(parcel);
        savedState.f5126a = parcel.readString();
        savedState.f5128c = parcel.readFloat();
        savedState.d = parcel.readInt() == 1;
        savedState.f5129e = parcel.readString();
        savedState.f5130f = parcel.readInt();
        savedState.f5131g = parcel.readInt();
        return savedState;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i7) {
        return new EffectiveAnimationView.SavedState[i7];
    }
}
