package mc;

import com.oplus.ota.downloader.DownloadException;
import com.oplus.ota.downloader.DownloadPauseException;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11578a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f11579b;
    public long c;
    public String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f11580e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f11581f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f11582g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f11583h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f11584i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public jc.e f11585j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public DownloadException f11586k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public DownloadPauseException f11587l;

    public final void a(d dVar) {
        this.f11585j = dVar.f11604s;
        this.d = dVar.f11592g;
        this.f11579b = dVar.f11598m;
        this.c = dVar.f11597l;
        this.f11580e = dVar.f11596k;
        this.f11581f = dVar.f11606u;
        this.f11578a = dVar.f11588a;
        this.f11582g = dVar.f11607v;
        this.f11583h = dVar.f11609y;
        this.f11584i = dVar.f11610z;
        DownloadException downloadException = dVar.f11602q;
        if (downloadException != null) {
            this.f11586k = new DownloadException(downloadException.getCode(), downloadException.getMessage(), downloadException.getCause());
            if (downloadException.getCode() == 2) {
                this.f11586k.setGKACode(downloadException.getGKACode());
            }
        }
        DownloadPauseException downloadPauseException = dVar.f11603r;
        if (downloadPauseException != null) {
            this.f11587l = new DownloadPauseException(downloadPauseException.getCode(), downloadPauseException.getMessage(), downloadPauseException.getCause());
        }
    }
}
