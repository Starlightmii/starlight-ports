package com.google.android.gms.auth.api.accounttransfer;

import a4.a;
import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.server.response.FastJsonResponse$Field;
import com.google.android.gms.internal.auth.zzbz;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class zzw extends zzbz {
    public static final Parcelable.Creator<zzw> CREATOR = new a(3);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final HashMap f4973h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashSet f4974a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4975b;
    public final String c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f4976e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final PendingIntent f4977f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final DeviceMetaData f4978g;

    static {
        HashMap map = new HashMap();
        f4973h = map;
        map.put("accountType", new FastJsonResponse$Field(7, false, 7, false, "accountType", 2, null));
        map.put(ClientDataEntity.COL_STATUS, new FastJsonResponse$Field(0, false, 0, false, ClientDataEntity.COL_STATUS, 3, null));
        map.put("transferBytes", new FastJsonResponse$Field(8, false, 8, false, "transferBytes", 4, null));
    }

    public zzw(HashSet hashSet, int i9, String str, int i10, byte[] bArr, PendingIntent pendingIntent, DeviceMetaData deviceMetaData) {
        this.f4974a = hashSet;
        this.f4975b = i9;
        this.c = str;
        this.d = i10;
        this.f4976e = bArr;
        this.f4977f = pendingIntent;
        this.f4978g = deviceMetaData;
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse
    public final /* synthetic */ Map a() {
        return f4973h;
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse
    public final Object k(FastJsonResponse$Field fastJsonResponse$Field) {
        int i9 = fastJsonResponse$Field.f5162g;
        if (i9 == 1) {
            return Integer.valueOf(this.f4975b);
        }
        if (i9 == 2) {
            return this.c;
        }
        if (i9 == 3) {
            return Integer.valueOf(this.d);
        }
        if (i9 == 4) {
            return this.f4976e;
        }
        throw new IllegalStateException("Unknown SafeParcelable id=" + fastJsonResponse$Field.f5162g);
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse
    public final boolean m(FastJsonResponse$Field fastJsonResponse$Field) {
        return this.f4974a.contains(Integer.valueOf(fastJsonResponse$Field.f5162g));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iI0 = s4.a.i0(20293, parcel);
        HashSet hashSet = this.f4974a;
        if (hashSet.contains(1)) {
            s4.a.h0(parcel, 1, 4);
            parcel.writeInt(this.f4975b);
        }
        if (hashSet.contains(2)) {
            s4.a.d0(parcel, 2, this.c, true);
        }
        if (hashSet.contains(3)) {
            s4.a.h0(parcel, 3, 4);
            parcel.writeInt(this.d);
        }
        if (hashSet.contains(4)) {
            s4.a.Z(parcel, 4, this.f4976e, true);
        }
        if (hashSet.contains(5)) {
            s4.a.c0(parcel, 5, this.f4977f, i9, true);
        }
        if (hashSet.contains(6)) {
            s4.a.c0(parcel, 6, this.f4978g, i9, true);
        }
        s4.a.j0(parcel, iI0);
    }
}
