package com.google.android.gms.auth;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import i4.l;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class TokenData extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<TokenData> CREATOR = new a4.a(14);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4952b;
    public final Long c;
    public final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f4953e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f4954f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f4955g;

    public TokenData(int i9, String str, Long l4, boolean z10, boolean z11, ArrayList arrayList, String str2) {
        this.f4951a = i9;
        l.c(str);
        this.f4952b = str;
        this.c = l4;
        this.d = z10;
        this.f4953e = z11;
        this.f4954f = arrayList;
        this.f4955g = str2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof TokenData)) {
            return false;
        }
        TokenData tokenData = (TokenData) obj;
        return TextUtils.equals(this.f4952b, tokenData.f4952b) && l.g(this.c, tokenData.c) && this.d == tokenData.d && this.f4953e == tokenData.f4953e && l.g(this.f4954f, tokenData.f4954f) && l.g(this.f4955g, tokenData.f4955g);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f4952b, this.c, Boolean.valueOf(this.d), Boolean.valueOf(this.f4953e), this.f4954f, this.f4955g});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iI0 = s4.a.i0(20293, parcel);
        s4.a.h0(parcel, 1, 4);
        parcel.writeInt(this.f4951a);
        s4.a.d0(parcel, 2, this.f4952b, false);
        s4.a.b0(parcel, 3, this.c);
        s4.a.h0(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        s4.a.h0(parcel, 5, 4);
        parcel.writeInt(this.f4953e ? 1 : 0);
        s4.a.e0(parcel, 6, this.f4954f);
        s4.a.d0(parcel, 7, this.f4955g, false);
        s4.a.j0(parcel, iI0);
    }
}
