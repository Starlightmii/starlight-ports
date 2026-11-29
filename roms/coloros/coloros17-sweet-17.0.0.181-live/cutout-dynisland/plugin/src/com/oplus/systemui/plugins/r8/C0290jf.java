package com.oplus.systemui.plugins.r8;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.jf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0290jf extends View.BaseSavedState {
    public static final Parcelable.Creator<C0290jf> CREATOR = new M1(3);
    public String a;
    public int b;
    public float c;
    public boolean d;
    public String e;
    public int f;
    public int g;

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.a);
        parcel.writeFloat(this.c);
        parcel.writeInt(this.d ? 1 : 0);
        parcel.writeString(this.e);
        parcel.writeInt(this.f);
        parcel.writeInt(this.g);
    }
}
