package com.oplus.systemui.plugins.r8;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public final class Pn extends AbstractC0247i {
    public static final Parcelable.Creator<Pn> CREATOR = new C0219h(2);
    public int a;
    public boolean b;

    public Pn(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.a = parcel.readInt();
        this.b = parcel.readInt() != 0;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0247i, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.a);
        parcel.writeInt(this.b ? 1 : 0);
    }
}
