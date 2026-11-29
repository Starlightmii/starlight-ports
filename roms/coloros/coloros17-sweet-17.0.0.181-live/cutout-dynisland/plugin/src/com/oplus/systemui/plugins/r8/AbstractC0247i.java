package com.oplus.systemui.plugins.r8;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0247i implements Parcelable {
    private final Parcelable mSuperState;
    public static final AbstractC0247i EMPTY_STATE = new C0191g();
    public static final Parcelable.Creator<AbstractC0247i> CREATOR = new C0219h(0);

    public AbstractC0247i() {
        this.mSuperState = null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final Parcelable getSuperState() {
        return this.mSuperState;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.mSuperState, i);
    }

    public AbstractC0247i(Parcelable parcelable) {
        if (parcelable != null) {
            this.mSuperState = parcelable == EMPTY_STATE ? null : parcelable;
            return;
        }
        throw new IllegalArgumentException("superState must not be null");
    }

    public AbstractC0247i(Parcel parcel, ClassLoader classLoader) {
        Parcelable parcelable = parcel.readParcelable(classLoader);
        this.mSuperState = parcelable == null ? EMPTY_STATE : parcelable;
    }
}
