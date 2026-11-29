package com.google.android.gms.auth.api.accounttransfer;

import a4.a;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.server.response.FastJsonResponse$Field;
import com.google.android.gms.internal.auth.zzbz;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class zzo extends zzbz {
    public static final Parcelable.Creator<zzo> CREATOR = new a(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final HashMap f4959f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashSet f4960a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4961b;
    public final ArrayList c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final zzs f4962e;

    static {
        HashMap map = new HashMap();
        f4959f = map;
        map.put("authenticatorData", new FastJsonResponse$Field(11, true, 11, true, "authenticatorData", 2, zzu.class));
        map.put("progress", new FastJsonResponse$Field(11, false, 11, false, "progress", 4, zzs.class));
    }

    public zzo(HashSet hashSet, int i9, ArrayList arrayList, int i10, zzs zzsVar) {
        this.f4960a = hashSet;
        this.f4961b = i9;
        this.c = arrayList;
        this.d = i10;
        this.f4962e = zzsVar;
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse
    public final /* synthetic */ Map a() {
        return f4959f;
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse
    public final Object k(FastJsonResponse$Field fastJsonResponse$Field) {
        int i9 = fastJsonResponse$Field.f5162g;
        if (i9 == 1) {
            return Integer.valueOf(this.f4961b);
        }
        if (i9 == 2) {
            return this.c;
        }
        if (i9 == 4) {
            return this.f4962e;
        }
        throw new IllegalStateException("Unknown SafeParcelable id=" + fastJsonResponse$Field.f5162g);
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse
    public final boolean m(FastJsonResponse$Field fastJsonResponse$Field) {
        return this.f4960a.contains(Integer.valueOf(fastJsonResponse$Field.f5162g));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iI0 = s4.a.i0(20293, parcel);
        HashSet hashSet = this.f4960a;
        if (hashSet.contains(1)) {
            s4.a.h0(parcel, 1, 4);
            parcel.writeInt(this.f4961b);
        }
        if (hashSet.contains(2)) {
            s4.a.g0(parcel, 2, this.c, true);
        }
        if (hashSet.contains(3)) {
            s4.a.h0(parcel, 3, 4);
            parcel.writeInt(this.d);
        }
        if (hashSet.contains(4)) {
            s4.a.c0(parcel, 4, this.f4962e, i9, true);
        }
        s4.a.j0(parcel, iI0);
    }
}
