package com.oplus.systemui.plugins.r8;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.y4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0698y4 extends View.BaseSavedState {
    public static final Parcelable.Creator<C0698y4> CREATOR = new M1(1);
    public int a;
    public float b;

    public final String toString() {
        return "IndicatorSavedState{" + Integer.toHexString(System.identityHashCode(this)) + "mDotsCount = " + this.a + " mCurrentPosition = " + this.b + "}";
    }

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.a);
        parcel.writeFloat(this.b);
    }
}
