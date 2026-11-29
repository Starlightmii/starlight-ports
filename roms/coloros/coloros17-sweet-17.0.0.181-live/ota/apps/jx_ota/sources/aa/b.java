package aa;

import android.content.Context;
import android.text.TextUtils;
import androidx.appcompat.app.i;
import com.allawn.cryptography.entity.ExceptionCode;
import com.oplus.ota.downloader.DownloadException;
import com.oplus.ota.downloader.DownloadPauseException;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;
import java.util.ArrayList;
import okio.Segment;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f182b;
    public final Object c;
    public final Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f183e;

    public /* synthetic */ b(Object obj, Context context, String str, Object obj2, int i9) {
        this.f181a = i9;
        this.f183e = obj;
        this.c = context;
        this.f182b = str;
        this.d = obj2;
    }

    public void a(String str) throws Throwable {
        Context context = (Context) this.f182b;
        HttpURLConnection httpURLConnection = null;
        try {
            try {
                HttpURLConnection httpURLConnection2 = (HttpURLConnection) new URL(str).openConnection();
                try {
                    httpURLConnection2.setConnectTimeout(ExceptionCode.ACCESS_ID_INCONSISTENT_ERROR);
                    httpURLConnection2.setReadTimeout(30000);
                    httpURLConnection2.setRequestMethod("GET");
                    httpURLConnection2.setRequestProperty("Range", "bytes=0-");
                    httpURLConnection2.addRequestProperty("userId", "oplus-ota|" + u4.d.x(context, "com.oplus.ota"));
                    httpURLConnection2.addRequestProperty("marketName", com.oplus.ota.downloader.util.b.n());
                    int i9 = com.oplus.ota.downloader.util.b.i(context);
                    mc.d dVar = (mc.d) this.c;
                    if (i9 == 1 || i9 == 2) {
                        int i10 = dVar.f11608w;
                        if (i10 == 1 || i10 == 0) {
                            com.oplus.ota.downloader.util.b.a(httpURLConnection2, context, str, i9);
                        }
                    } else {
                        s4.a.h("GetInfoThread", "not gka download, add header for ocs verify");
                        com.oplus.ota.downloader.util.b.b(httpURLConnection2, (lc.a) ((i) this.f183e).f477b, context);
                    }
                    int responseCode = httpURLConnection2.getResponseCode();
                    if (206 == responseCode) {
                        b(httpURLConnection2);
                    } else {
                        if (302 != responseCode && 301 != responseCode) {
                            if (200 != responseCode) {
                                throw new DownloadException(2, responseCode, "download unsupportedresponse code: " + responseCode);
                            }
                            int i11 = dVar.f11608w;
                            if (i11 != 1 && i11 != 0) {
                                s4.a.h("GetInfoThread", "only ota download need check gka");
                                throw new DownloadException(2, responseCode, "only ota download need check gka");
                            }
                            try {
                                InputStream inputStream = httpURLConnection2.getInputStream();
                                try {
                                    byte[] bArr = new byte[Segment.SHARE_MINIMUM];
                                    StringBuilder sb2 = new StringBuilder();
                                    do {
                                        int i12 = inputStream.read(bArr);
                                        if (i12 <= 0) {
                                            s4.a.k("GetInfoThread", "download denied, response msg:" + ((Object) sb2));
                                            throw new DownloadException(2, new JSONObject(sb2.toString()).optInt("responseCode", 2), sb2.toString());
                                        }
                                        sb2.append(new String(bArr, 0, i12));
                                    } while (sb2.length() <= 2048);
                                    s4.a.h("GetInfoThread", "GKA error msg is too long");
                                    throw new DownloadException(2, responseCode, "GKA error msg is too long");
                                } catch (Throwable th) {
                                    if (inputStream != null) {
                                        try {
                                            inputStream.close();
                                        } catch (Throwable th2) {
                                            th.addSuppressed(th2);
                                        }
                                    }
                                    throw th;
                                }
                            } catch (JSONException unused) {
                                throw new DownloadException(2, "parse json errresponse code: " + responseCode);
                            }
                        }
                        a(httpURLConnection2.getHeaderField("location"));
                    }
                    httpURLConnection2.disconnect();
                } catch (MalformedURLException e3) {
                    e = e3;
                    throw new DownloadException(9, "Bad link: " + e, e);
                } catch (ProtocolException e10) {
                    e = e10;
                    throw new DownloadPauseException(53, "Protocol error: " + e, e);
                } catch (IOException e11) {
                    e = e11;
                    throw new DownloadPauseException(52, "IO error: " + e, e);
                } catch (Throwable th3) {
                    th = th3;
                    httpURLConnection = httpURLConnection2;
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (MalformedURLException e12) {
            e = e12;
        } catch (ProtocolException e13) {
            e = e13;
        } catch (IOException e14) {
            e = e14;
        }
    }

    public void b(HttpURLConnection httpURLConnection) {
        int i9;
        long j2;
        long j3;
        String headerField = httpURLConnection.getHeaderField("Content-Length");
        long contentLengthLong = (TextUtils.isEmpty(headerField) || "0".equals(headerField) || "-1".equals(headerField)) ? httpURLConnection.getContentLengthLong() : Long.parseLong(headerField);
        if (contentLengthLong <= 0) {
            throw new DownloadException(3, "contentLength <= 0");
        }
        mc.d dVar = (mc.d) this.c;
        if (dVar.f11597l != contentLengthLong) {
            throw new DownloadException(3, "download size not match");
        }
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
        mc.e eVar = (mc.e) this.d;
        mc.d dVar2 = eVar.f11611a;
        dVar2.f11597l = contentLengthLong;
        int i10 = eVar.f11613e.f476a;
        s4.a.h("DownloadTask", "success to get download info, totalSize = " + contentLengthLong + ", begin to segmented, config:" + i10);
        ArrayList arrayList = new ArrayList();
        int i11 = dVar2.f11608w;
        boolean z10 = true;
        int i12 = 0;
        if (i11 == 0 || i11 == 1) {
            long j4 = dVar2.A;
            long j10 = dVar2.f11597l;
            if (j4 < 104857600 || j4 > j10) {
                j4 = 1073741824;
            }
            long j11 = j10 % j4;
            if (j11 == 0) {
                i9 = (int) (j10 / j4);
                z10 = false;
            } else {
                i9 = ((int) (j10 / j4)) + 1;
            }
            dVar2.x = i9;
            dVar2.f11609y = 0;
            int i13 = 0;
            int i14 = 0;
            while (i13 < i9) {
                long j12 = (z10 && i13 == i9 + (-1)) ? j11 : j4;
                int i15 = i9;
                int i16 = i13 + 1;
                long j13 = dVar2.x != i16 ? ((long) i13) * j12 : contentLengthLong - j12;
                long j14 = contentLengthLong;
                long j15 = j12 / ((long) i10);
                int i17 = i14;
                int i18 = 0;
                while (i18 < i10) {
                    long j16 = j4;
                    boolean z11 = z10;
                    long j17 = (((long) i18) * j15) + j13;
                    if (i18 == i10 - 1) {
                        j3 = j13 + j12;
                        j2 = 1;
                    } else {
                        j2 = 1;
                        j3 = j17 + j15;
                    }
                    mc.a aVar = new mc.a(i17, dVar2.f11592g, dVar2.f11589b, j17, j3 - j2, i13, j12);
                    arrayList.add(aVar);
                    s4.a.h("DownloadTask", "downloadPieceInfo " + aVar);
                    i18++;
                    j15 = j15;
                    i17++;
                    z10 = z11;
                    j4 = j16;
                }
                z10 = z10;
                i14 = i17;
                i9 = i15;
                contentLengthLong = j14;
                i13 = i16;
            }
        } else {
            long j18 = contentLengthLong / ((long) i10);
            while (i12 < i10) {
                long j19 = j18 * ((long) i12);
                arrayList.add(new mc.a(i12, dVar2.f11592g, dVar2.f11589b, j19, i12 == i10 + (-1) ? contentLengthLong - 1 : (j19 + j18) - 1, 0, 0L));
                i12++;
            }
        }
        dVar2.f11605t = arrayList;
        dVar2.f11595j = arrayList.size();
        eVar.h();
    }

    /* JADX WARN: Code restructure failed: missing block: B:174:?, code lost:
    
        return;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 702
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: aa.b.run():void");
    }

    public /* synthetic */ b(Object obj, Object obj2, Object obj3, Object obj4, int i9) {
        this.f181a = i9;
        this.c = obj;
        this.d = obj2;
        this.f182b = obj3;
        this.f183e = obj4;
    }

    public /* synthetic */ b(Object obj, String str, Object obj2, Object obj3, int i9) {
        this.f181a = i9;
        this.f183e = obj;
        this.f182b = str;
        this.c = obj2;
        this.d = obj3;
    }
}
