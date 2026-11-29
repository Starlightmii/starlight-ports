package com.google.android.gms.auth.api.accounttransfer;

import a4.a;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.server.response.FastJsonResponse$Field;
import com.google.android.gms.internal.auth.zzbz;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class zzu extends zzbz {
    public static final Parcelable.Creator<zzu> CREATOR = new a(2);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final HashMap f4968g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashSet f4969a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4970b;
    public final zzw c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f4971e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f4972f;

    static {
        HashMap map = new HashMap();
        f4968g = map;
        map.put("authenticatorInfo", new FastJsonResponse$Field(11, false, 11, false, "authenticatorInfo", 2, zzw.class));
        map.put("signature", new FastJsonResponse$Field(7, false, 7, false, "signature", 3, null));
        map.put("package", new FastJsonResponse$Field(7, false, 7, false, "package", 4, null));
    }

    public zzu(HashSet hashSet, int i9, zzw zzwVar, String str, String str2, String str3) {
        this.f4969a = hashSet;
        this.f4970b = i9;
        this.c = zzwVar;
        this.d = str;
        this.f4971e = str2;
        this.f4972f = str3;
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse
    public final /* synthetic */ Map a() {
        return f4968g;
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse
    public final Object k(FastJsonResponse$Field fastJsonResponse$Field) {
        int i9 = fastJsonResponse$Field.f5162g;
        if (i9 == 1) {
            return Integer.valueOf(this.f4970b);
        }
        if (i9 == 2) {
            return this.c;
        }
        if (i9 == 3) {
            return this.d;
        }
        if (i9 == 4) {
            return this.f4971e;
        }
        throw new IllegalStateException("Unknown SafeParcelable id=" + fastJsonResponse$Field.f5162g);
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse
    public final boolean m(FastJsonResponse$Field fastJsonResponse$Field) {
        return this.f4969a.contains(Integer.valueOf(fastJsonResponse$Field.f5162g));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iI0 = s4.a.i0(20293, parcel);
        HashSet hashSet = this.f4969a;
        if (hashSet.contains(1)) {
            s4.a.h0(parcel, 1, 4);
            parcel.writeInt(this.f4970b);
        }
        if (hashSet.contains(2)) {
            s4.a.c0(parcel, 2, this.c, i9, true);
        }
        if (hashSet.contains(3)) {
            s4.a.d0(parcel, 3, this.d, true);
        }
        if (hashSet.contains(4)) {
            s4.a.d0(parcel, 4, this.f4971e, true);
        }
        if (hashSet.contains(5)) {
            s4.a.d0(parcel, 5, this.f4972f, true);
        }
        s4.a.j0(parcel, iI0);
    }
}
