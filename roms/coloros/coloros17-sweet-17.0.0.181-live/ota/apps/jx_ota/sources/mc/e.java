package mc;

import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import androidx.appcompat.app.i;
import com.google.android.gms.internal.common.f;
import com.heytap.backup.sdk.common.utils.Constants;
import com.oplus.ota.downloader.DownloadException;
import com.oplus.ota.downloader.DownloadPauseException;
import java.io.File;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import okio.Segment;

/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f11611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ExecutorService f11612b;
    public final kc.a c;
    public final ta.d d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i f11613e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Context f11615g;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicBoolean f11614f = new AtomicBoolean(false);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f11616h = System.currentTimeMillis();

    public e(Context context, d dVar, ExecutorService executorService, ta.d dVar2, i iVar, kc.a aVar) {
        this.f11615g = context;
        this.f11611a = dVar;
        this.f11612b = executorService;
        this.c = aVar;
        this.d = dVar2;
        this.f11613e = iVar;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x008c  */
    public final void a() {
        String strL;
        StringBuilder sb2 = new StringBuilder("downloadInfo type = ");
        d dVar = this.f11611a;
        sb2.append(dVar.f11608w);
        s4.a.C("DownloadTask", 2, sb2.toString());
        String str = dVar.f11591f;
        boolean zEqualsIgnoreCase = false;
        if (dVar.f11608w == 20) {
            File file = new File(dVar.f11589b);
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                try {
                    InputStream inputStreamNewInputStream = Files.newInputStream(file.toPath(), new OpenOption[0]);
                    try {
                        byte[] bArr = new byte[Segment.SHARE_MINIMUM];
                        while (true) {
                            int i9 = inputStreamNewInputStream.read(bArr);
                            if (i9 == -1) {
                                break;
                            } else {
                                messageDigest.update(bArr, 0, i9);
                            }
                            s4.a.k("d", "sum sha256 error" + e);
                            strL = u4.d.l(messageDigest.digest());
                            dVar.f11607v = strL;
                            s4.a.C("DownloadTask", 2, dc.a.f("server sha256:", str, " and real sha256:", strL));
                            if (!TextUtils.isEmpty(strL)) {
                                zEqualsIgnoreCase = strL.equalsIgnoreCase(str);
                            }
                        }
                        inputStreamNewInputStream.close();
                    } catch (Throwable th) {
                        if (inputStreamNewInputStream != null) {
                            try {
                                inputStreamNewInputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                } catch (Exception e3) {
                    s4.a.k("d", "sum sha256 error" + e3);
                }
                strL = u4.d.l(messageDigest.digest());
            } catch (NoSuchAlgorithmException unused) {
                strL = "";
            }
            dVar.f11607v = strL;
            s4.a.C("DownloadTask", 2, dc.a.f("server sha256:", str, " and real sha256:", strL));
            if (!TextUtils.isEmpty(strL)) {
                zEqualsIgnoreCase = strL.equalsIgnoreCase(str);
            }
        } else {
            String strS = u4.d.S(new File(dVar.f11589b));
            dVar.f11607v = strS;
            s4.a.C("DownloadTask", 2, dc.a.f("server md5:", str, " and realMd5:", strS));
            if (!TextUtils.isEmpty(strS)) {
                zEqualsIgnoreCase = strS.equalsIgnoreCase(str);
            }
        }
        if (!zEqualsIgnoreCase) {
            this.f11611a.f11588a = 20;
            this.f11611a.f11602q = new DownloadException(4, "download md5 verify error.");
            c(this.f11611a);
            return;
        }
        this.f11611a.f11588a = 25;
        if (this.c != null) {
            kc.a.f10792g.remove(this.f11611a);
            s4.a.h("DownloadManager", "success to remove caches");
        }
        this.d.n(this.f11611a);
    }

    public final void b() {
        d dVar = this.f11611a;
        Iterator it = dVar.f11605t.iterator();
        long j2 = 0;
        while (it.hasNext()) {
            j2 += ((a) it.next()).f11570j;
        }
        long j3 = j2 - dVar.f11598m;
        if (j3 < 0) {
            dVar.f11596k = "0";
        } else {
            dVar.f11596k = String.valueOf(j3);
        }
        StringBuilder sbK = dc.a.k("download all progress: ", j2, " and speed:");
        sbK.append(j3);
        s4.a.h("DownloadTask", sbK.toString());
        dVar.f11598m = j2;
    }

    public final void c(d dVar) {
        StringBuilder sb2 = new StringBuilder();
        d dVar2 = this.f11611a;
        Iterator it = dVar2.f11605t.iterator();
        while (it.hasNext()) {
            String str = ((a) it.next()).f11572l;
            if (str != null) {
                sb2.append(str);
                sb2.append(Constants.DataMigration.SPLIT_TAG);
            }
        }
        dVar2.f11606u = sb2.toString();
        this.c.getClass();
        kc.a.f10792g.remove(dVar);
        s4.a.h("DownloadManager", "success to remove caches");
        this.d.n(dVar);
    }

    public final void d(a aVar, DownloadException downloadException) {
        synchronized (this) {
            try {
                d dVar = this.f11611a;
                if (dVar.f11602q == null) {
                    dVar.f11602q = downloadException;
                }
                dVar.f11588a = 20;
                aVar.f11571k = false;
                Iterator it = this.f11611a.f11605t.iterator();
                while (it.hasNext()) {
                    if (((a) it.next()).f11571k) {
                        return;
                    }
                }
                c(this.f11611a);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e(a aVar, DownloadPauseException downloadPauseException) {
        synchronized (this) {
            try {
                d dVar = this.f11611a;
                if (dVar.f11603r == null) {
                    dVar.f11603r = downloadPauseException;
                }
                dVar.f11588a = 15;
                aVar.f11571k = false;
                Iterator it = this.f11611a.f11605t.iterator();
                while (it.hasNext()) {
                    if (((a) it.next()).f11571k) {
                        return;
                    }
                }
                c(this.f11611a);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void f(a aVar) {
        synchronized (this) {
            boolean zRenameTo = false;
            try {
                aVar.f11571k = false;
                Iterator it = this.f11611a.f11605t.iterator();
                while (it.hasNext()) {
                    if (((a) it.next()).f11571k) {
                        return;
                    }
                }
                b();
                d dVar = this.f11611a;
                int i9 = dVar.f11608w;
                if ((i9 == 0 || i9 == 1) && dVar.f11598m != dVar.f11597l) {
                    for (a aVar2 : dVar.f11605t) {
                        if (aVar2.f11568h == aVar.f11568h + 1) {
                            this.f11611a.f11610z = aVar2.f11569i;
                            break;
                        }
                    }
                    if (this.f11611a.f11598m == aVar.f11569i * ((long) (aVar.f11568h + 1))) {
                        s4.a.C("DownloadTask", 1, "onDownloadSuccess thread:" + aVar.f11564b);
                        this.f11611a.f11588a = 26;
                        if (this.c != null) {
                            kc.a.f10792g.remove(this.f11611a);
                            s4.a.h("DownloadManager", "success to remove caches");
                        }
                        d dVar2 = this.f11611a;
                        dVar2.f11609y = aVar.f11568h + 1;
                        this.d.n(dVar2);
                    }
                } else if (dVar.f11598m == dVar.f11597l) {
                    this.d.n(dVar);
                    s4.a.C("DownloadTask", 1, "onDownloadSuccess thread:" + aVar.f11564b);
                    d dVar3 = this.f11611a;
                    try {
                        zRenameTo = new File(dVar3.f11593h).renameTo(new File(dVar3.f11589b));
                    } catch (Exception e3) {
                        s4.a.k("d", "rename failed: " + e3.toString());
                    }
                    if (zRenameTo) {
                        a();
                    } else {
                        this.f11611a.f11588a = 20;
                        this.f11611a.f11602q = new DownloadException(8, "download file rename failed.");
                        c(this.f11611a);
                    }
                } else {
                    if (dVar.f11588a == 15) {
                        s4.a.k("DownloadTask", "need to pause status:" + this.f11611a.f11588a);
                        DownloadPauseException downloadPauseException = this.f11611a.f11603r;
                        if (downloadPauseException == null) {
                            downloadPauseException = new DownloadPauseException(51, "has not download finish.");
                        }
                        e(aVar, downloadPauseException);
                        return;
                    }
                    d dVar4 = this.f11611a;
                    int i10 = dVar4.f11595j;
                    int size = dVar4.f11605t.size();
                    d dVar5 = this.f11611a;
                    s4.a.k("DownloadTask", "progress is error when download finish. size: " + size + " pieceNum: " + i10 + " progress:" + dVar5.f11598m + " totalSize:" + dVar5.f11597l);
                    this.f11611a.f11588a = 20;
                    this.f11611a.f11602q = new DownloadException(10, "progress not right.");
                    c(this.f11611a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g() {
        if (this.f11614f.get()) {
            return;
        }
        synchronized (this) {
            try {
                if (!this.f11614f.get()) {
                    this.f11614f.set(true);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (Math.abs(jCurrentTimeMillis - this.f11616h) > 1000) {
                        b();
                        ta.d dVar = this.d;
                        d dVar2 = this.f11611a;
                        if (!dVar.t(dVar2) && 10 >= dVar2.f11588a) {
                            dVar2.f11588a = 20;
                            dVar2.f11602q = new DownloadException(6, "database error");
                            s4.a.h("DownloadResponse", "download database error, but in downloading return");
                        } else if (dVar2.f11588a == 10) {
                            ((c) dVar.d).a(dVar2);
                            Message messageObtainMessage = ((f) dVar.c).obtainMessage();
                            c cVar = (c) dVar.d;
                            messageObtainMessage.obj = cVar;
                            messageObtainMessage.what = cVar.f11578a;
                            messageObtainMessage.sendToTarget();
                        }
                        this.f11616h = jCurrentTimeMillis;
                    }
                    this.f11614f.set(false);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void h() {
        String str;
        String str2;
        s4.a.h("DownloadTask", "begin downloading, totalSize: " + this.f11611a.f11597l + " has download: " + this.f11611a.f11598m);
        ArrayList<a> arrayList = this.f11611a.f11605t;
        ArrayList<b> arrayList2 = new ArrayList();
        this.f11611a.f11588a = 10;
        this.d.n(this.f11611a);
        d dVar = this.f11611a;
        String str3 = dVar.f11593h;
        long j2 = dVar.f11597l;
        try {
            com.oplus.ota.downloader.util.a aVar = new com.oplus.ota.downloader.util.a(str3);
            try {
                aVar.setLength(j2);
                aVar.close();
            } catch (Throwable th) {
                try {
                    aVar.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        } catch (Exception e3) {
            s4.a.k("DownloadTask", e3.toString());
        }
        int i9 = this.f11611a.f11608w;
        String str4 = " end to ";
        String str5 = " :start form ";
        String str6 = ", isDownloading, skip this thread";
        String str7 = "shardsNumber = ";
        boolean z10 = true;
        String str8 = "thread";
        if (i9 == 0 || i9 == 1) {
            String str9 = ", isDownloading, skip this thread";
            String str10 = "shardsNumber = ";
            for (a aVar2 : arrayList) {
                if (this.f11611a.f11609y != aVar2.f11568h) {
                    str = str9;
                    str2 = str10;
                } else if (aVar2.f11571k) {
                    StringBuilder sb2 = new StringBuilder("thread");
                    sb2.append(aVar2.f11564b);
                    String str11 = str10;
                    sb2.append(str11);
                    sb2.append(aVar2.f11568h);
                    sb2.append(str9);
                    s4.a.h("DownloadTask", sb2.toString());
                    str10 = str11;
                } else {
                    str2 = str10;
                    aVar2.f11571k = z10;
                    long j3 = aVar2.f11570j;
                    long j4 = aVar2.f11565e;
                    s4.a.h("DownloadTask", "thread" + aVar2.f11564b + str2 + aVar2.f11568h + str5 + j4 + str4 + aVar2.f11566f + " progress:" + (j4 + j3));
                    str = str9;
                    arrayList2.add(new b(this.f11615g, this.f11611a, aVar2, this.f11613e, this));
                }
                str9 = str;
                str10 = str2;
                str4 = str4;
                str5 = str5;
                z10 = true;
            }
        } else {
            for (a aVar3 : arrayList) {
                if (aVar3.f11571k) {
                    s4.a.h("DownloadTask", str8 + aVar3.f11564b + str7 + aVar3.f11568h + str6);
                } else {
                    aVar3.f11571k = true;
                    long j10 = aVar3.f11570j;
                    String str12 = str6;
                    long j11 = aVar3.f11565e;
                    s4.a.h("DownloadTask", str8 + aVar3.f11564b + " :start form " + j11 + " end to " + aVar3.f11566f + " progress:" + (j11 + j10));
                    arrayList2.add(new b(this.f11615g, this.f11611a, aVar3, this.f11613e, this));
                    str8 = str8;
                    str6 = str12;
                    str7 = str7;
                }
            }
        }
        for (b bVar : arrayList2) {
            if (bVar != null) {
                this.f11612b.submit(bVar);
            }
        }
    }
}
