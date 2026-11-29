package com.oplus.ota.enterprise.download;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public class EnterpriseDownloadInfo implements Parcelable {
    public static final Parcelable.Creator<EnterpriseDownloadInfo> CREATOR = new a4.a(22);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f7999a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f8000b;
    public long c;
    public long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8001e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f8002f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f8003g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f8004h;

    public EnterpriseDownloadInfo() {
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        parcel.writeString(this.f7999a);
        parcel.writeString(this.f8000b);
        parcel.writeLong(this.c);
        parcel.writeLong(this.d);
        parcel.writeInt(this.f8001e);
        parcel.writeString(this.f8002f);
        parcel.writeInt(this.f8003g);
        parcel.writeInt(this.f8004h);
    }

    public EnterpriseDownloadInfo(EnterpriseDownloadInfo enterpriseDownloadInfo) {
        this.f7999a = enterpriseDownloadInfo.f7999a;
        this.f8000b = enterpriseDownloadInfo.f8000b;
        this.d = enterpriseDownloadInfo.d;
        this.f8001e = enterpriseDownloadInfo.f8001e;
        this.c = enterpriseDownloadInfo.c;
        this.f8002f = enterpriseDownloadInfo.f8002f;
        this.f8003g = enterpriseDownloadInfo.f8003g;
        this.f8004h = enterpriseDownloadInfo.f8004h;
    }
}
