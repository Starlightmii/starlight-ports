package com.oplus.systemui.plugins.r8;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.pq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0469pq extends View.BaseSavedState {
    public static final Parcelable.Creator<C0469pq> CREATOR = new C0219h(3);
    public int a;
    public int b;
    public Parcelable c;

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.a);
        parcel.writeInt(this.b);
        parcel.writeParcelable(this.c, i);
    }
}
