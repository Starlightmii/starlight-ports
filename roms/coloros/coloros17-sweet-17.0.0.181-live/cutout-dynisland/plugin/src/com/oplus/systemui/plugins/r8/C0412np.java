package com.oplus.systemui.plugins.r8;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.np, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0412np implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        C0440op c0440op = new C0440op();
        c0440op.a = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
        c0440op.b = parcel.readString();
        c0440op.c = parcel.readString();
        c0440op.d = parcel.readString();
        c0440op.e = parcel.readString();
        c0440op.f = parcel.readInt();
        c0440op.g = parcel.readString();
        c0440op.h = parcel.readString();
        return c0440op;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new C0440op[i];
    }
}
