package com.google.android.gms.auth.api.accounttransfer;

import a4.a;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.server.response.FastJsonResponse$Field;
import com.google.android.gms.internal.auth.zzbz;
import com.heytap.msp.v2.result.BaseAppError;
import java.util.ArrayList;
import java.util.Map;
import k.b;

/* JADX INFO: loaded from: classes.dex */
public final class zzs extends zzbz {
    public static final Parcelable.Creator<zzs> CREATOR = new a(1);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final b f4963g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f4965b;
    public final ArrayList c;
    public final ArrayList d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f4966e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f4967f;

    static {
        b bVar = new b();
        f4963g = bVar;
        bVar.put("registered", FastJsonResponse$Field.k(2, "registered"));
        bVar.put("in_progress", FastJsonResponse$Field.k(3, "in_progress"));
        bVar.put(BaseAppError.CODE_SUCCESS_INFO, FastJsonResponse$Field.k(4, BaseAppError.CODE_SUCCESS_INFO));
        bVar.put("failed", FastJsonResponse$Field.k(5, "failed"));
        bVar.put("escrowed", FastJsonResponse$Field.k(6, "escrowed"));
    }

    public zzs(int i9, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, ArrayList arrayList5) {
        this.f4964a = i9;
        this.f4965b = arrayList;
        this.c = arrayList2;
        this.d = arrayList3;
        this.f4966e = arrayList4;
        this.f4967f = arrayList5;
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse
    public final Map a() {
        return f4963g;
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse
    public final Object k(FastJsonResponse$Field fastJsonResponse$Field) {
        switch (fastJsonResponse$Field.f5162g) {
            case 1:
                return Integer.valueOf(this.f4964a);
            case 2:
                return this.f4965b;
            case 3:
                return this.c;
            case 4:
                return this.d;
            case 5:
                return this.f4966e;
            case 6:
                return this.f4967f;
            default:
                throw new IllegalStateException("Unknown SafeParcelable id=" + fastJsonResponse$Field.f5162g);
        }
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse
    public final boolean m(FastJsonResponse$Field fastJsonResponse$Field) {
        return true;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iI0 = s4.a.i0(20293, parcel);
        s4.a.h0(parcel, 1, 4);
        parcel.writeInt(this.f4964a);
        s4.a.e0(parcel, 2, this.f4965b);
        s4.a.e0(parcel, 3, this.c);
        s4.a.e0(parcel, 4, this.d);
        s4.a.e0(parcel, 5, this.f4966e);
        s4.a.e0(parcel, 6, this.f4967f);
        s4.a.j0(parcel, iI0);
    }
}
