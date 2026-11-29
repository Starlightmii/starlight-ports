package com.oplus.ota.shelf;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f8140a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f8141b = "";
    public String c = "";
    public int d = -1000;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f8142e = "";

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("InstallRecordAppBean{ mPackageName=");
        sb2.append(this.f8140a);
        sb2.append(", mInstallType=");
        sb2.append(this.f8141b);
        sb2.append(", mPath=");
        sb2.append(this.c);
        sb2.append(", mResult=");
        sb2.append(this.d);
        sb2.append(", mErrorMsg=");
        return androidx.view.e.p(sb2, this.f8142e, " }");
    }
}
