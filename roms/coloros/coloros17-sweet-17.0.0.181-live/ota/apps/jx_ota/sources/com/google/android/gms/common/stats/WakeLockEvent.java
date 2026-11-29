package com.google.android.gms.common.stats;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import dc.a;
import java.util.ArrayList;
import q4.b;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class WakeLockEvent extends StatsEvent {
    public static final Parcelable.Creator<WakeLockEvent> CREATOR = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f5179b;
    public final int c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f5180e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f5181f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f5182g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f5183h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f5184i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f5185j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f5186p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final String f5187r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final float f5188s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final long f5189t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final boolean f5190u;

    public WakeLockEvent(int i9, long j2, int i10, String str, int i11, ArrayList arrayList, String str2, long j3, int i12, String str3, String str4, float f3, long j4, String str5, boolean z10) {
        this.f5178a = i9;
        this.f5179b = j2;
        this.c = i10;
        this.d = str;
        this.f5180e = str3;
        this.f5181f = str5;
        this.f5182g = i11;
        this.f5183h = arrayList;
        this.f5184i = str2;
        this.f5185j = j3;
        this.f5186p = i12;
        this.f5187r = str4;
        this.f5188s = f3;
        this.f5189t = j4;
        this.f5190u = z10;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final long k() {
        return this.f5179b;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final int l() {
        return this.c;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final String m() {
        ArrayList arrayList = this.f5183h;
        String strJoin = arrayList == null ? "" : TextUtils.join(",", arrayList);
        String str = this.d;
        int length = String.valueOf(str).length();
        int i9 = this.f5182g;
        int length2 = String.valueOf(i9).length() + length + 2;
        int length3 = String.valueOf(strJoin).length();
        int i10 = this.f5186p;
        int length4 = String.valueOf(i10).length() + length2 + 1 + length3 + 1;
        String str2 = this.f5180e;
        if (str2 == null) {
            str2 = "";
        }
        int length5 = str2.length() + length4 + 1 + 1;
        String str3 = this.f5187r;
        if (str3 == null) {
            str3 = "";
        }
        int length6 = str3.length() + length5 + 1;
        float f3 = this.f5188s;
        int length7 = String.valueOf(f3).length() + length6 + 1;
        String str4 = this.f5181f;
        String str5 = str4 != null ? str4 : "";
        int length8 = str5.length() + length7 + 1;
        boolean z10 = this.f5190u;
        StringBuilder sb2 = new StringBuilder(length8 + String.valueOf(z10).length());
        sb2.append("\t");
        sb2.append(str);
        sb2.append("\t");
        sb2.append(i9);
        sb2.append("\t");
        sb2.append(strJoin);
        sb2.append("\t");
        sb2.append(i10);
        a.s(sb2, "\t", str2, "\t", str3);
        sb2.append("\t");
        sb2.append(f3);
        sb2.append("\t");
        sb2.append(str5);
        sb2.append("\t");
        sb2.append(z10);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iI0 = s4.a.i0(20293, parcel);
        s4.a.h0(parcel, 1, 4);
        parcel.writeInt(this.f5178a);
        s4.a.h0(parcel, 2, 8);
        parcel.writeLong(this.f5179b);
        s4.a.d0(parcel, 4, this.d, false);
        s4.a.h0(parcel, 5, 4);
        parcel.writeInt(this.f5182g);
        s4.a.e0(parcel, 6, this.f5183h);
        s4.a.h0(parcel, 8, 8);
        parcel.writeLong(this.f5185j);
        s4.a.d0(parcel, 10, this.f5180e, false);
        s4.a.h0(parcel, 11, 4);
        parcel.writeInt(this.c);
        s4.a.d0(parcel, 12, this.f5184i, false);
        s4.a.d0(parcel, 13, this.f5187r, false);
        s4.a.h0(parcel, 14, 4);
        parcel.writeInt(this.f5186p);
        s4.a.h0(parcel, 15, 4);
        parcel.writeFloat(this.f5188s);
        s4.a.h0(parcel, 16, 8);
        parcel.writeLong(this.f5189t);
        s4.a.d0(parcel, 17, this.f5181f, false);
        s4.a.h0(parcel, 18, 4);
        parcel.writeInt(this.f5190u ? 1 : 0);
        s4.a.j0(parcel, iI0);
    }
}
