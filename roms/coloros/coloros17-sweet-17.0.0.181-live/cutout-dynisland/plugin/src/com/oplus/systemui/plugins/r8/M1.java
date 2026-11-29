package com.oplus.systemui.plugins.r8;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.versionedparcelable.ParcelImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class M1 implements Parcelable.Creator {
    public final /* synthetic */ int a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel source) {
        switch (this.a) {
            case 0:
                N1 n1 = new N1(source);
                n1.a = source.readByte() != 0;
                return n1;
            case 1:
                C0698y4 c0698y4 = new C0698y4(source, C0698y4.class.getClassLoader());
                c0698y4.a = 0;
                c0698y4.b = 0.0f;
                c0698y4.a = source.readInt();
                c0698y4.b = source.readFloat();
                return c0698y4;
            case 2:
                Intrinsics.checkNotNullParameter(source, "source");
                V4 v4 = new V4(source);
                v4.a = source.readInt();
                v4.b = source.readInt();
                return v4;
            case 3:
                C0290jf c0290jf = new C0290jf(source);
                c0290jf.a = source.readString();
                c0290jf.c = source.readFloat();
                c0290jf.d = source.readInt() == 1;
                c0290jf.e = source.readString();
                c0290jf.f = source.readInt();
                c0290jf.g = source.readInt();
                return c0290jf;
            case 4:
                Qg qg = new Qg(source);
                qg.a = source.readInt();
                return qg;
            default:
                return new ParcelImpl(source);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new N1[i];
            case 1:
                return new C0698y4[i];
            case 2:
                return new V4[i];
            case 3:
                return new C0290jf[i];
            case 4:
                return new Qg[i];
            default:
                return new ParcelImpl[i];
        }
    }
}
