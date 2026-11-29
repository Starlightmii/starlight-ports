package com.oplus.ota.db;

import android.os.Parcel;
import android.os.Parcelable;
import e4.b;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class PackageListInfo implements Parcelable {
    public static final Parcelable.Creator<PackageListInfo> CREATOR = new b(22);
    public ArrayList A;
    public ArrayList B;
    public ArrayList C;
    public ArrayList D;
    public ArrayList E;
    public ArrayList F;
    public ArrayList G;
    public ArrayList H;
    public ArrayList I;
    public int J;
    public int K;
    public int L;
    public int M;
    public boolean N;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f7943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList f7944b;
    public ArrayList c;
    public ArrayList d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList f7945e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList f7946f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ArrayList f7947g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList f7948h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ArrayList f7949i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ArrayList f7950j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ArrayList f7951p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ArrayList f7952r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ArrayList f7953s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public ArrayList f7954t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ArrayList f7955u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ArrayList f7956v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ArrayList f7957w;
    public ArrayList x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ArrayList f7958y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public ArrayList f7959z;

    public PackageListInfo() {
        this.f7943a = new ArrayList();
        this.f7944b = new ArrayList();
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.f7945e = new ArrayList();
        this.f7946f = new ArrayList();
        this.f7947g = new ArrayList();
        this.f7948h = new ArrayList();
        this.f7949i = new ArrayList();
        this.f7950j = new ArrayList();
        this.f7951p = new ArrayList();
        this.f7952r = new ArrayList();
        this.f7953s = new ArrayList();
        this.f7954t = new ArrayList();
        this.f7955u = new ArrayList();
        this.f7956v = new ArrayList();
        this.f7957w = new ArrayList();
        this.x = new ArrayList();
        this.f7958y = new ArrayList();
        this.f7959z = new ArrayList();
        this.A = new ArrayList();
        this.B = new ArrayList();
        this.C = new ArrayList();
        this.D = new ArrayList();
        this.E = new ArrayList();
        this.F = new ArrayList();
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.I = new ArrayList();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        parcel.writeList(this.f7943a);
        parcel.writeList(this.f7944b);
        parcel.writeList(this.c);
        parcel.writeList(this.d);
        parcel.writeList(this.f7945e);
        parcel.writeList(this.f7946f);
        parcel.writeList(this.f7947g);
        parcel.writeList(this.f7948h);
        parcel.writeList(this.f7949i);
        parcel.writeList(this.f7950j);
        parcel.writeList(this.f7951p);
        parcel.writeList(this.f7952r);
        parcel.writeList(this.f7953s);
        parcel.writeList(this.f7954t);
        parcel.writeList(this.f7955u);
        parcel.writeList(this.f7956v);
        parcel.writeList(this.f7957w);
        parcel.writeList(this.x);
        parcel.writeList(this.f7958y);
        parcel.writeList(this.f7959z);
        parcel.writeList(this.A);
        parcel.writeList(this.B);
        parcel.writeList(this.C);
        parcel.writeList(this.D);
        parcel.writeList(this.E);
        parcel.writeList(this.F);
        parcel.writeList(this.G);
        parcel.writeList(this.H);
        parcel.writeList(this.I);
        parcel.writeInt(this.J);
        parcel.writeInt(this.K);
        parcel.writeInt(this.L);
        parcel.writeInt(this.M);
        parcel.writeBoolean(this.N);
    }

    public PackageListInfo(PackageListInfo packageListInfo) {
        this.f7943a = packageListInfo.f7943a;
        this.f7944b = packageListInfo.f7944b;
        this.c = packageListInfo.c;
        this.d = packageListInfo.d;
        this.f7945e = packageListInfo.f7945e;
        this.f7946f = packageListInfo.f7946f;
        this.f7947g = packageListInfo.f7947g;
        this.f7948h = packageListInfo.f7948h;
        this.f7949i = packageListInfo.f7949i;
        this.f7950j = packageListInfo.f7950j;
        this.f7951p = packageListInfo.f7951p;
        this.f7952r = packageListInfo.f7952r;
        this.f7953s = packageListInfo.f7953s;
        this.f7954t = packageListInfo.f7954t;
        this.f7955u = packageListInfo.f7955u;
        this.f7956v = packageListInfo.f7956v;
        this.f7957w = packageListInfo.f7957w;
        this.x = packageListInfo.x;
        this.f7958y = packageListInfo.f7958y;
        this.f7959z = packageListInfo.f7959z;
        this.A = packageListInfo.A;
        this.B = packageListInfo.B;
        this.C = packageListInfo.C;
        this.H = packageListInfo.H;
        this.I = packageListInfo.I;
        this.J = packageListInfo.J;
        this.K = packageListInfo.K;
        this.L = packageListInfo.L;
        this.M = packageListInfo.M;
        this.N = packageListInfo.N;
        this.D = packageListInfo.D;
        this.E = packageListInfo.E;
        this.F = packageListInfo.F;
        this.G = packageListInfo.G;
    }
}
