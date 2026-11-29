package com.google.android.gms.common;

import aa.g;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.heytap.backup.sdk.common.plugin.BRPluginConfig;
import e4.b;
import i4.l;
import java.util.Arrays;
import s4.a;

/* JADX INFO: loaded from: classes.dex */
public class Feature extends AbstractSafeParcelable {
    public static final Parcelable.Creator<Feature> CREATOR = new b(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5017a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5018b;
    public final long c;
    public final boolean d;

    public Feature(String str, int i9, long j2, boolean z10) {
        this.f5017a = str;
        this.f5018b = i9;
        this.c = j2;
        this.d = z10;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Feature) {
            Feature feature = (Feature) obj;
            if (l.g(this.f5017a, feature.f5017a) && k() == feature.k() && this.d == feature.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f5017a, Long.valueOf(k()), Boolean.valueOf(this.d)});
    }

    public final long k() {
        long j2 = this.c;
        return j2 == -1 ? this.f5018b : j2;
    }

    public final String toString() {
        g gVar = new g(this);
        gVar.a(this.f5017a, "name");
        gVar.a(Long.valueOf(k()), BRPluginConfig.VERSION);
        gVar.a(Boolean.valueOf(this.d), "is_fully_rolled_out");
        return gVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iI0 = a.i0(20293, parcel);
        a.d0(parcel, 1, this.f5017a, false);
        a.h0(parcel, 2, 4);
        parcel.writeInt(this.f5018b);
        long jK = k();
        a.h0(parcel, 3, 8);
        parcel.writeLong(jK);
        a.h0(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        a.j0(parcel, iI0);
    }

    public Feature(String str, long j2) {
        this(str, -1, j2, false);
    }
}
