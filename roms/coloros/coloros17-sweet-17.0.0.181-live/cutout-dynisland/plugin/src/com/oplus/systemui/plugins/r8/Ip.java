package com.oplus.systemui.plugins.r8;

import android.os.Parcel;
import android.util.SparseIntArray;

/* JADX INFO: loaded from: classes2.dex */
public final class Ip extends Hp {
    public final SparseIntArray d;
    public final Parcel e;
    public final int f;
    public final int g;
    public final String h;
    public int i;
    public int j;
    public int k;

    public Ip(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new C0668x2(0), new C0668x2(0), new C0668x2(0));
    }

    @Override // com.oplus.systemui.plugins.r8.Hp
    public final Ip a() {
        Parcel parcel = this.e;
        int iDataPosition = parcel.dataPosition();
        int i = this.j;
        if (i == this.f) {
            i = this.g;
        }
        return new Ip(parcel, iDataPosition, i, com.heytap.log.a.j(new StringBuilder(), this.h, "  "), this.a, this.b, this.c);
    }

    @Override // com.oplus.systemui.plugins.r8.Hp
    public final boolean e(int i) {
        while (this.j < this.g) {
            int i2 = this.k;
            if (i2 == i) {
                return true;
            }
            if (String.valueOf(i2).compareTo(String.valueOf(i)) > 0) {
                return false;
            }
            int i3 = this.j;
            Parcel parcel = this.e;
            parcel.setDataPosition(i3);
            int i4 = parcel.readInt();
            this.k = parcel.readInt();
            this.j += i4;
        }
        return this.k == i;
    }

    @Override // com.oplus.systemui.plugins.r8.Hp
    public final void h(int i) {
        int i2 = this.i;
        SparseIntArray sparseIntArray = this.d;
        Parcel parcel = this.e;
        if (i2 >= 0) {
            int i3 = sparseIntArray.get(i2);
            int iDataPosition = parcel.dataPosition();
            parcel.setDataPosition(i3);
            parcel.writeInt(iDataPosition - i3);
            parcel.setDataPosition(iDataPosition);
        }
        this.i = i;
        sparseIntArray.put(i, parcel.dataPosition());
        parcel.writeInt(0);
        parcel.writeInt(i);
    }

    public Ip(Parcel parcel, int i, int i2, String str, C0668x2 c0668x2, C0668x2 c0668x3, C0668x2 c0668x4) {
        super(c0668x2, c0668x3, c0668x4);
        this.d = new SparseIntArray();
        this.i = -1;
        this.k = -1;
        this.e = parcel;
        this.f = i;
        this.g = i2;
        this.j = i;
        this.h = str;
    }
}
