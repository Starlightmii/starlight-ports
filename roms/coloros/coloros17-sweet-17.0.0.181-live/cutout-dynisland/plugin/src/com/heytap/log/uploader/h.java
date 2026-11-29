package com.heytap.log.uploader;

/* JADX INFO: loaded from: classes2.dex */
public final class h {
    public String a;
    public long b;
    public long c;
    public boolean d;
    public String e;

    public final String toString() {
        StringBuilder sb = new StringBuilder("UploadMultiBody{business='");
        sb.append(this.a);
        sb.append("', subType='', startTime=");
        sb.append(this.b);
        sb.append(", endTime=");
        sb.append(this.c);
        sb.append(", useWifi=");
        sb.append(this.d);
        sb.append(", traceId='");
        return com.heytap.log.a.j(sb, this.e, "', tracePkg='null', uploadCheckerListener=null}");
    }
}
