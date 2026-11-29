package kc;

import android.text.TextUtils;
import jc.e;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10798a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f10799b;
    public final String c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f10800e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f10801f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f10802g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f10803h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f10804i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f10805j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f10806k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public e f10807l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f10808m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final long f10809n;

    public b(String str, String str2, String str3, String str4, String str5, String str6, long j2, boolean z10, boolean z11, boolean z12, e eVar, int i9, long j3) {
        this.f10798a = 1;
        this.f10799b = str;
        this.c = str2;
        this.d = str3;
        this.f10800e = str4;
        this.f10801f = str5;
        this.f10802g = str6;
        this.f10803h = j2;
        this.f10804i = z10;
        this.f10805j = z11;
        this.f10806k = z12;
        this.f10807l = eVar;
        this.f10808m = i9;
        this.f10809n = j3;
    }

    public b a() {
        if (TextUtils.isEmpty(this.f10799b)) {
            throw new IllegalArgumentException("please check id illegal.");
        }
        if (TextUtils.isEmpty(this.f10801f)) {
            throw new IllegalArgumentException("please check path illegal.");
        }
        if (TextUtils.isEmpty(this.f10802g)) {
            throw new IllegalArgumentException("please check md5 illegal.");
        }
        if (TextUtils.isEmpty(this.c)) {
            throw new IllegalArgumentException("please check manual url illegal.");
        }
        if (TextUtils.isEmpty(this.d)) {
            throw new IllegalArgumentException("please check auto url illegal.");
        }
        if (TextUtils.isEmpty(this.f10800e)) {
            throw new IllegalArgumentException("please check pcdn auto url illegal.");
        }
        long j2 = this.f10803h;
        if (j2 <= 0) {
            throw new IllegalArgumentException("please check total size cannot be less than or equals 0.");
        }
        int i9 = this.f10808m;
        if (i9 < 0) {
            throw new IllegalArgumentException("please check download type illegal.");
        }
        long j3 = this.f10809n;
        if (j3 < 0) {
            throw new IllegalArgumentException("please check flow control shards size cannot be less than or equals 0.");
        }
        boolean z10 = this.f10804i;
        boolean z11 = this.f10805j;
        boolean z12 = this.f10806k;
        e eVar = this.f10807l;
        return new b(this.f10799b, this.c, this.d, this.f10800e, this.f10801f, this.f10802g, j2, z10, z11, z12, eVar, i9, j3);
    }

    public String toString() {
        switch (this.f10798a) {
            case 1:
                return "DownloadRequest{mId='" + this.f10799b + "', mManualUrl='" + this.c + "', mAutoUrl='" + this.d + "', mPcdnAutoUrl='" + this.f10800e + "', mPath='" + this.f10801f + "', mMd5='" + this.f10802g + "', mTotalSize=" + this.f10803h + ", mIsAutoDownload=" + this.f10804i + ", mIsPcdnAutoDownload=" + this.f10805j + ", mDownloadListener=" + this.f10807l + ", mType=" + this.f10808m + ", mFlowControlShardsSize=" + this.f10809n + '}';
            default:
                return super.toString();
        }
    }

    public b(String str, String str2, String str3, String str4, String str5, String str6, long j2, int i9, long j3) {
        this.f10798a = 0;
        this.f10806k = true;
        this.f10799b = str;
        this.c = str2;
        this.d = str3;
        this.f10800e = str4;
        this.f10801f = str5;
        this.f10802g = str6;
        this.f10803h = j2;
        this.f10808m = i9;
        this.f10809n = j3;
    }
}
