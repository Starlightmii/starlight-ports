package mc;

import android.content.Context;
import android.os.Process;
import androidx.appcompat.app.i;
import com.allawn.cryptography.entity.ExceptionCode;
import com.oplus.ota.downloader.DownloadException;
import com.oplus.ota.downloader.DownloadPauseException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.UnknownHostException;
import okio.Segment;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f11573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f11574b;
    public final i c;
    public final e d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f11575e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11576f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f11577g = 0;

    public b(Context context, d dVar, a aVar, i iVar, e eVar) {
        this.f11575e = context;
        this.f11573a = dVar;
        this.f11574b = aVar;
        this.c = iVar;
        this.d = eVar;
    }

    public static void a(d dVar) {
        if (15 == dVar.f11588a) {
            throw new DownloadPauseException(51);
        }
        if (20 == dVar.f11588a) {
            DownloadException downloadException = dVar.f11602q;
            if (downloadException == null) {
                throw new DownloadException(5, "download error");
            }
            throw downloadException;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final void b(String str) throws Throwable {
        IOException iOException;
        Throwable th;
        ProtocolException protocolException;
        MalformedURLException malformedURLException;
        FileNotFoundException fileNotFoundException;
        Throwable th2;
        Context context = this.f11575e;
        a aVar = this.f11574b;
        HttpURLConnection httpURLConnection = null;
        try {
            try {
                HttpURLConnection httpURLConnection2 = (HttpURLConnection) new URL(str).openConnection();
                try {
                    try {
                        httpURLConnection2.setConnectTimeout(ExceptionCode.ACCESS_ID_INCONSISTENT_ERROR);
                        httpURLConnection2.setReadTimeout(30000);
                        httpURLConnection2.setRequestMethod("GET");
                        long j2 = aVar.f11570j;
                        long jB = j2 + aVar.b();
                        httpURLConnection2.setRequestProperty("RANGE", "bytes=" + jB + "-" + aVar.a());
                        StringBuilder sb2 = new StringBuilder("oplus-ota|");
                        sb2.append(u4.d.x(context, "com.oplus.ota"));
                        httpURLConnection2.addRequestProperty("userId", sb2.toString());
                        httpURLConnection2.addRequestProperty("marketName", com.oplus.ota.downloader.util.b.n());
                        int i9 = com.oplus.ota.downloader.util.b.i(context);
                        d dVar = this.f11573a;
                        if (i9 == 1 || i9 == 2) {
                            int i10 = dVar.f11608w;
                            if (i10 == 1 || i10 == 0) {
                                com.oplus.ota.downloader.util.b.a(httpURLConnection2, context, str, i9);
                            }
                        } else {
                            s4.a.h("DownloadFilePieceThread", "not gka download, add header for ocs verify");
                            com.oplus.ota.downloader.util.b.b(httpURLConnection2, this.c.b(), context);
                        }
                        File file = new File(dVar.f11593h);
                        int responseCode = httpURLConnection2.getResponseCode();
                        try {
                            try {
                                if (206 == responseCode) {
                                    try {
                                        try {
                                            long contentLengthLong = httpURLConnection2.getContentLengthLong();
                                            long j3 = aVar.f11570j + contentLengthLong;
                                            long j4 = aVar.f11567g;
                                            if (j4 != j3) {
                                                s4.a.k("DownloadFilePieceThread", "threadId:" + aVar.c() + " download size not match totalPieceSize = " + j4 + " contentLength = " + contentLengthLong + " progress = " + aVar.f11570j);
                                                throw new DownloadException(3, "download size not match");
                                            }
                                            aVar.d(u4.d.A(httpURLConnection2));
                                            InputStream inputStream = httpURLConnection2.getInputStream();
                                            try {
                                                com.oplus.ota.downloader.util.a aVar2 = new com.oplus.ota.downloader.util.a(dVar.f11593h);
                                                try {
                                                    try {
                                                        aVar2.b(jB, true);
                                                        int i11 = 4096;
                                                        byte[] bArr = new byte[4096];
                                                        a(dVar);
                                                        long j10 = 0;
                                                        while (true) {
                                                            int i12 = inputStream.read(bArr, 0, i11);
                                                            HttpURLConnection httpURLConnection3 = httpURLConnection2;
                                                            e eVar = this.d;
                                                            if (i12 == -1) {
                                                                aVar.f11570j = j4;
                                                                eVar.g();
                                                                aVar2.close();
                                                                inputStream.close();
                                                                eVar.f(aVar);
                                                                httpURLConnection2 = httpURLConnection3;
                                                                break;
                                                            }
                                                            try {
                                                                aVar2.write(bArr, 0, i12);
                                                                j10 += (long) i12;
                                                                if (aVar2.f7963a) {
                                                                    aVar.f11570j = j2 + j10;
                                                                    eVar.g();
                                                                    aVar2.f7963a = false;
                                                                }
                                                                if (!file.exists()) {
                                                                    throw new DownloadException(1, "file not exits in downloading.");
                                                                }
                                                                a(dVar);
                                                                httpURLConnection2 = httpURLConnection3;
                                                                i11 = 4096;
                                                            } catch (Throwable th3) {
                                                                th = th3;
                                                                Throwable th4 = th;
                                                                try {
                                                                    aVar2.close();
                                                                    throw th4;
                                                                } catch (Throwable th5) {
                                                                    th4.addSuppressed(th5);
                                                                    throw th4;
                                                                }
                                                            }
                                                        }
                                                    } catch (Throwable th6) {
                                                        th = th6;
                                                        Throwable th7 = th;
                                                        if (inputStream == null) {
                                                            throw th7;
                                                        }
                                                        try {
                                                            inputStream.close();
                                                            throw th7;
                                                        } catch (Throwable th8) {
                                                            th7.addSuppressed(th8);
                                                            throw th7;
                                                        }
                                                    }
                                                } catch (Throwable th9) {
                                                    th = th9;
                                                }
                                            } catch (Throwable th10) {
                                                th = th10;
                                            }
                                        } catch (SocketException | SocketTimeoutException | UnknownHostException e3) {
                                            e = e3;
                                            th = e;
                                            throw new DownloadPauseException(50, "connect error:" + th, th);
                                        }
                                    } catch (FileNotFoundException e10) {
                                        e = e10;
                                        fileNotFoundException = e;
                                        throw new DownloadException(1, "file not found:" + fileNotFoundException, fileNotFoundException);
                                    } catch (MalformedURLException e11) {
                                        e = e11;
                                        malformedURLException = e;
                                        throw new DownloadException(9, "Bad link:" + malformedURLException, malformedURLException);
                                    } catch (ProtocolException e12) {
                                        e = e12;
                                        protocolException = e;
                                        s4.a.l(protocolException);
                                        throw new DownloadPauseException(53, "Protocol error:" + protocolException.getMessage(), protocolException);
                                    } catch (IOException e13) {
                                        e = e13;
                                        iOException = e;
                                        throw new DownloadPauseException(52, "IO Exception:" + iOException, iOException);
                                    } catch (Throwable th11) {
                                        th = th11;
                                        th2 = th;
                                        httpURLConnection = httpURLConnection2;
                                        if (httpURLConnection == null) {
                                            throw th2;
                                        }
                                        httpURLConnection.disconnect();
                                        throw th2;
                                    }
                                } else {
                                    if (302 != responseCode && 301 != responseCode) {
                                        if (200 != responseCode) {
                                            throw new DownloadException(2, responseCode, "download unsupportedresponse code: " + responseCode);
                                        }
                                        int i13 = dVar.f11608w;
                                        if (i13 != 1 && i13 != 0) {
                                            s4.a.h("DownloadFilePieceThread", "only ota download need check gka");
                                            throw new DownloadException(2, responseCode, "only ota download need check gka");
                                        }
                                        try {
                                            InputStream inputStream2 = httpURLConnection2.getInputStream();
                                            try {
                                                byte[] bArr2 = new byte[Segment.SHARE_MINIMUM];
                                                StringBuilder sb3 = new StringBuilder();
                                                do {
                                                    int i14 = inputStream2.read(bArr2);
                                                    if (i14 <= 0) {
                                                        s4.a.k("DownloadFilePieceThread", "download denied, response msg:" + ((Object) sb3));
                                                        throw new DownloadException(2, new JSONObject(sb3.toString()).optInt("responseCode", 2), sb3.toString());
                                                    }
                                                    sb3.append(new String(bArr2, 0, i14));
                                                } while (sb3.length() <= 2048);
                                                s4.a.h("DownloadFilePieceThread", "GKA error msg is too long");
                                                throw new DownloadException(2, responseCode, "GKA error msg is too long");
                                            } catch (Throwable th12) {
                                                if (inputStream2 == null) {
                                                    throw th12;
                                                }
                                                try {
                                                    inputStream2.close();
                                                    throw th12;
                                                } catch (Throwable th13) {
                                                    th12.addSuppressed(th13);
                                                    throw th12;
                                                }
                                            }
                                        } catch (JSONException unused) {
                                            throw new DownloadException(2, "parse json errresponse code: " + responseCode);
                                        }
                                    }
                                    httpURLConnection2 = httpURLConnection2;
                                    b(httpURLConnection2.getHeaderField("location"));
                                }
                                httpURLConnection2.disconnect();
                            } catch (SocketException | SocketTimeoutException | UnknownHostException e14) {
                                e = e14;
                            }
                        } catch (FileNotFoundException e15) {
                            e = e15;
                        } catch (MalformedURLException e16) {
                            e = e16;
                        } catch (ProtocolException e17) {
                            e = e17;
                        } catch (IOException e18) {
                            e = e18;
                        } catch (Throwable th14) {
                            th = th14;
                        }
                    } catch (SocketException | SocketTimeoutException | UnknownHostException e19) {
                        th = e19;
                    }
                } catch (FileNotFoundException e20) {
                    fileNotFoundException = e20;
                    throw new DownloadException(1, "file not found:" + fileNotFoundException, fileNotFoundException);
                } catch (MalformedURLException e21) {
                    malformedURLException = e21;
                } catch (ProtocolException e22) {
                    protocolException = e22;
                } catch (IOException e23) {
                    iOException = e23;
                } catch (Throwable th15) {
                    th2 = th15;
                    httpURLConnection = httpURLConnection2;
                }
            } catch (Throwable th16) {
                th2 = th16;
            }
        } catch (FileNotFoundException e24) {
            fileNotFoundException = e24;
            throw new DownloadException(1, "file not found:" + fileNotFoundException, fileNotFoundException);
        } catch (MalformedURLException e25) {
            malformedURLException = e25;
        } catch (ProtocolException e26) {
            protocolException = e26;
        } catch (SocketException | SocketTimeoutException | UnknownHostException e27) {
            th = e27;
        } catch (IOException e28) {
            iOException = e28;
        }
    }

    public final boolean c() {
        d dVar = this.f11573a;
        boolean z10 = dVar.f11588a == 20;
        e eVar = this.d;
        a aVar = this.f11574b;
        if (z10) {
            eVar.d(aVar, dVar.f11602q);
            return false;
        }
        if (dVar.f11588a == 15) {
            eVar.e(aVar, dVar.f11603r);
            return false;
        }
        if (aVar.f11570j < aVar.f11567g) {
            return true;
        }
        eVar.f(aVar);
        return false;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        long j2;
        String str;
        e eVar = this.d;
        if (!c()) {
            s4.a.h("DownloadFilePieceThread", "before downloading return");
            return;
        }
        while (true) {
            d dVar = this.f11573a;
            if (dVar.f11588a == 15 || dVar.f11588a == 20) {
                return;
            }
            a aVar = this.f11574b;
            if (aVar.f11570j >= aVar.f11567g) {
                return;
            }
            try {
                if (dVar.f11599n) {
                    str = dVar.f11600o ? dVar.f11590e : dVar.d;
                    Process.setThreadPriority(10);
                } else {
                    str = dVar.c;
                    Process.setThreadPriority(10);
                }
                b(str);
            } catch (DownloadException e3) {
                s4.a.h("DownloadFilePieceThread", "downloadException:" + e3 + " return threadId:" + aVar.f11564b);
                eVar.d(aVar, e3);
                return;
            } catch (DownloadPauseException e10) {
                int i9 = this.f11576f;
                this.c.getClass();
                if (i9 >= 3 || 51 == e10.getCode() || this.f11577g >= 6) {
                    eVar.e(aVar, e10);
                    return;
                }
                if (e10.getCode() == 53 || e10.getCode() == 50) {
                    this.f11577g++;
                    s4.a.h("DownloadFilePieceThread", "threadId: " + aVar.f11564b + " :retry " + this.f11577g + " times and 5s: " + e10.toString());
                    j2 = 6000;
                } else {
                    this.f11576f++;
                    s4.a.h("DownloadFilePieceThread", "threadId: " + aVar.f11564b + " :retry " + this.f11576f + " times and 3s: " + e10.toString());
                    j2 = 3000;
                }
                try {
                    Thread.sleep(j2);
                } catch (InterruptedException e11) {
                    s4.a.k("DownloadFilePieceThread", e11.toString());
                }
                boolean z10 = dVar.f11601p;
                Context context = this.f11575e;
                boolean z11 = false;
                if (context == null) {
                    s4.a.k("d", "wait net type, context is null");
                } else {
                    int iB = u4.d.B(context);
                    s4.a.h("d", "wait net type: " + iB);
                    if (iB != 1 && iB != 3 && iB == 2) {
                        z11 = !z10;
                    }
                }
                if (z11) {
                    s4.a.h("DownloadFilePieceThread", "need to pause, supportDownload: " + z10);
                    eVar.e(aVar, e10);
                    return;
                }
                if (!c()) {
                    s4.a.h("DownloadFilePieceThread", "in retry, but pause");
                    return;
                }
            } catch (Exception e12) {
                s4.a.h("DownloadFilePieceThread", "otherException:" + e12 + " return threadId:" + aVar.f11564b);
                eVar.d(aVar, new DownloadException(7, e12));
                return;
            }
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DownloadFilePieceThread{mDownloadInfo=");
        sb2.append(this.f11573a);
        sb2.append(", mDownloadPieceInfo=");
        sb2.append(this.f11574b);
        sb2.append(", mConfig=");
        sb2.append(this.c);
        sb2.append(", mDownloadListener=");
        sb2.append(this.d);
        sb2.append(", mRetryCount=");
        return dc.a.g(sb2, this.f11576f, '}');
    }
}
