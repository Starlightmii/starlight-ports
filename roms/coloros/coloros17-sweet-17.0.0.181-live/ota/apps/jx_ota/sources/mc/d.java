package mc;

import com.oplus.ota.downloader.DownloadException;
import com.oplus.ota.downloader.DownloadPauseException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class d {
    public final long A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile int f11588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f11589b;
    public final String c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f11590e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f11591f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f11592g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f11593h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f11594i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f11595j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f11596k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f11597l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f11598m;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public DownloadException f11602q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public DownloadPauseException f11603r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public jc.e f11604s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public String f11606u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public String f11607v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f11608w;
    public int x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f11609y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public long f11610z;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f11599n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f11600o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f11601p = true;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public ArrayList f11605t = new ArrayList();

    public d(String str, String str2, String str3, String str4, String str5, String str6, int i9, long j2, long j3, long j4, int i10, int i11, int i12, int i13, long j10, long j11) {
        this.f11592g = str;
        this.f11589b = str2;
        this.c = str3;
        this.d = str4;
        this.f11590e = str5;
        this.f11591f = str6;
        this.f11588a = i9;
        this.f11594i = j2;
        this.f11597l = j3;
        this.f11598m = j4;
        this.f11595j = i10;
        this.f11593h = androidx.view.e.l(str2, ".tmp");
        this.f11608w = i11;
        this.x = i12;
        this.f11609y = i13;
        this.f11610z = j10;
        this.A = j11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d.class != obj.getClass()) {
            return false;
        }
        return this.f11592g.equals(((d) obj).f11592g);
    }

    public final int hashCode() {
        return this.f11592g.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DownloadInfo{mStatus=");
        sb2.append(this.f11588a);
        sb2.append(", mPath='");
        sb2.append(this.f11589b);
        sb2.append("', mManualUrl='");
        sb2.append(this.c);
        sb2.append("', mAutoUrl='");
        sb2.append(this.d);
        sb2.append("', mPcdnAutoUrl='");
        sb2.append(this.f11590e);
        sb2.append("', mMd5='");
        sb2.append(this.f11591f);
        sb2.append("', mDownloadId='");
        sb2.append(this.f11592g);
        sb2.append("', mDownloadPath='");
        sb2.append(this.f11593h);
        sb2.append("', mCreateTime=");
        sb2.append(this.f11594i);
        sb2.append(", mDownloadPieceNum=");
        sb2.append(this.f11595j);
        sb2.append(", mSpeed='");
        sb2.append(this.f11596k);
        sb2.append("', mTotalSize=");
        sb2.append(this.f11597l);
        sb2.append(", mDownloadProgress=");
        sb2.append(this.f11598m);
        sb2.append(", mIsSpeedMode=");
        sb2.append(this.f11599n);
        sb2.append(", mIsSupportDataDownload=");
        sb2.append(this.f11601p);
        sb2.append(", mDownloadException=");
        sb2.append(this.f11602q);
        sb2.append(", mDownloadPauseException=");
        sb2.append(this.f11603r);
        sb2.append(", mDownloadListener=");
        sb2.append(this.f11604s);
        sb2.append(", mDownloadFilePieces=");
        sb2.append(this.f11605t);
        sb2.append(", mRealMd5='");
        sb2.append(this.f11607v);
        sb2.append("', mType='");
        sb2.append(this.f11608w);
        sb2.append("', mShardsCount='");
        sb2.append(this.x);
        sb2.append("', mShardsNumber='");
        sb2.append(this.f11609y);
        sb2.append("', mShardsSize='");
        sb2.append(this.f11610z);
        sb2.append("', mFlowControlShardsSize='");
        return androidx.view.e.n(sb2, this.A, "'}");
    }
}
