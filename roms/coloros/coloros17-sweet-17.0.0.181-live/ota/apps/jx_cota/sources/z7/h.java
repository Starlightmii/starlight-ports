package z7;

import android.content.Context;
import android.os.StatFs;
import android.util.SparseArray;
import com.oplus.app.OplusHansFreezeManager;
import com.oplus.wrapper.os.SystemProperties;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Timer;
import javax.net.ssl.HttpsURLConnection;
import ka.i;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.IOUtils;
import r8.g0;
import r8.h0;
import r8.s;
import r8.x;

/* JADX INFO: loaded from: classes.dex */
public final class h extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f11102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f11103b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f11104c;
    public g8.a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11105e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11106f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f11107g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f11108h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f11109i;
    public int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f11110k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f11111l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f11112m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final HashMap f11113n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f11114o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f11115p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f11116q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final long f11117r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public volatile String f11118s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final SparseArray f11119t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Object f11120u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final f8.b f11121v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f11122w;

    public h(Context context, int i7) {
        i.e(context, "context");
        this.f11106f = 1;
        this.f11111l = new ArrayList();
        this.f11113n = new HashMap();
        this.f11117r = r8.a.c0();
        this.f11118s = "";
        this.f11119t = new SparseArray();
        this.f11120u = new Object();
        this.f11102a = context;
        this.f11103b = i7;
        f8.b.f5722b.getClass();
        this.f11121v = w6.e.v(i7);
    }

    public static HttpsURLConnection b(File file, g8.a aVar) throws IOException {
        URLConnection uRLConnectionOpenConnection = new URL(aVar.f6074a).openConnection();
        i.c(uRLConnectionOpenConnection, "null cannot be cast to non-null type javax.net.ssl.HttpsURLConnection");
        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) uRLConnectionOpenConnection;
        httpsURLConnection.setConnectTimeout(10000);
        httpsURLConnection.setReadTimeout(30000);
        httpsURLConnection.setRequestMethod("GET");
        long jMin = Math.min(file.length(), aVar.d);
        if (aVar.d > jMin) {
            g0.d("DownloadThread", "origin size = " + aVar.d + ", change it to file size=" + jMin);
            aVar.d = jMin;
        }
        String str = "bytes=" + jMin + '-';
        httpsURLConnection.setRequestProperty("RANGE", str);
        httpsURLConnection.setRequestProperty("Content-type", "application/octet-stream");
        httpsURLConnection.connect();
        g0.a("DownloadThread", "file length = " + file.length() + " + ,rangeValue: " + str);
        return httpsURLConnection;
    }

    public static boolean d(File file, String str) throws Throwable {
        g0.a("DownloadThread", "COTA zip MD5 = " + r8.a.f(file) + ", expected=" + str);
        return i.a(str, r8.a.f(file));
    }

    public static String f(File file, g8.a aVar) {
        StringBuilder sb = new StringBuilder();
        String parent = file.getParent();
        i.b(parent);
        sb.append(parent);
        sb.append(IOUtils.DIR_SEPARATOR_UNIX);
        return a0.c.q(sb, aVar.f6075b, ".img");
    }

    public static void n(long j) {
        try {
            Thread.sleep(j);
        } catch (InterruptedException e10) {
            g0.b("DownloadThread", "SLEEP_TIME_SHORT InterruptedException:" + e10.getMessage());
        }
    }

    public final void a(int i7, a aVar) {
        i.e(aVar, "action");
        synchronized (this.f11120u) {
            try {
                ArrayList arrayList = (ArrayList) this.f11119t.get(i7);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(aVar);
                this.f11119t.set(i7, arrayList);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean c(File file, g8.a aVar) {
        g0.a("DownloadThread", "checkDownFile: interrupt=" + this.f11109i + ", status=" + z2.i.d(g()) + ", info=" + aVar);
        if (!this.f11109i && g() != 8 && aVar.d == aVar.f6076c && d(file, aVar.f6078f)) {
            return true;
        }
        m(8);
        return false;
    }

    public final void e(int i7) {
        a0.c.w("onAction: ", i7, "DownloadThread");
        synchronized (this.f11120u) {
            ArrayList arrayList = (ArrayList) this.f11119t.get(i7);
            if (arrayList != null) {
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((a) arrayList.get(i10)).a(this);
                }
            }
        }
    }

    public final int g() {
        int i7 = this.f11122w;
        if (i7 != 0) {
            return i7;
        }
        i.h("mDownloadStatus");
        throw null;
    }

    public final void h(ArrayList arrayList) {
        this.f11108h = 0L;
        int i7 = 0;
        this.f11109i = false;
        this.j = 0;
        this.f11105e = 0;
        this.f11110k = null;
        this.f11107g = 0L;
        this.f11106f = 1;
        this.f11111l.clear();
        this.f11112m = false;
        this.f11114o = 0;
        this.f11115p = 0;
        this.f11116q = 0;
        this.f11113n.clear();
        this.f11104c = arrayList;
        if (this.f11105e == 0) {
            int size = arrayList.size();
            this.f11105e = size;
            HashMap map = r8.a.f8516f;
            if (map == null) {
                i.h("domainPrefValueMap");
                throw null;
            }
            f8.b bVar = this.f11121v;
            x xVar = (x) map.get(bVar);
            if (i.a(xVar != null ? xVar.a(0, "count") : null, 0)) {
                a0.c.w("the all pending count: ", size, "DownloadThread");
                HashMap map2 = r8.a.f8516f;
                if (map2 == null) {
                    i.h("domainPrefValueMap");
                    throw null;
                }
                x xVar2 = (x) map2.get(bVar);
                if (xVar2 != null) {
                    xVar2.e(Integer.valueOf(size), "count");
                }
            }
        }
        m(1);
        int size2 = arrayList.size();
        while (i7 < size2) {
            Object obj = arrayList.get(i7);
            i7++;
            g8.a aVar = (g8.a) obj;
            this.f11107g += aVar.d;
            this.f11108h += aVar.f6076c;
            k(aVar);
        }
    }

    public final void i(String str, String str2) {
        int i7 = this.f11103b;
        if (i7 == -1) {
            g0.a("DownloadThread", "downloading app icon, do not mount.");
            return;
        }
        try {
            if (i7 == 2) {
                try {
                    Timer timer = new Timer();
                    timer.schedule(new f(str2, this), this.f11117r);
                    synchronized (this.f11113n) {
                    }
                } catch (Exception e10) {
                    g0.b("DownloadHelper", e10.getMessage());
                    g0.b("DownloadHelper", "call mountImage.");
                    return;
                }
            }
            this.f11118s = str2;
            f8.d dVarE = e.k().m(this.f11103b).e(str2);
            i.b(dVarE);
            i.e(str, "<set-?>");
            dVarE.f5734c = str;
            h0.i(this.f11103b, dVarE);
            g0.b("DownloadHelper", "call mountImage.");
        } catch (Throwable th) {
            g0.b("DownloadHelper", "call mountImage.");
            throw th;
        }
    }

    public final void j(int i7) {
        g0.a("DownloadThread", "onProgress: " + i7);
        e(3);
    }

    public final void k(g8.a aVar) {
        String str = aVar.f6075b + ',' + aVar.d + ',' + aVar.f6076c + ',' + aVar.f6078f + ',' + aVar.f6074a;
        HashMap map = r8.a.f8516f;
        if (map == null) {
            i.h("domainPrefValueMap");
            throw null;
        }
        x xVar = (x) map.get(this.f11121v);
        if (xVar != null) {
            xVar.e(str, "item_" + aVar.f6077e);
        }
    }

    public final void l(File file, g8.a aVar) throws IOException {
        StringBuilder sb = new StringBuilder("/data/cota//");
        sb.append(aVar.f6075b);
        sb.append(this.f11103b == -1 ? ".png" : ".zip");
        File file2 = new File(sb.toString());
        file2.deleteOnExit();
        file.renameTo(file2);
        o(file2, aVar);
    }

    public final void m(int i7) {
        if (i7 != 0) {
            this.f11122w = i7;
            return;
        }
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        String name = i.class.getName();
        int i10 = 0;
        while (!stackTrace[i10].getClassName().equals(name)) {
            i10++;
        }
        while (stackTrace[i10].getClassName().equals(name)) {
            i10++;
        }
        StackTraceElement stackTraceElement = stackTrace[i10];
        NullPointerException nullPointerException = new NullPointerException("Parameter specified as non-null is null: method " + stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName() + ", parameter <set-?>");
        i.g(nullPointerException, i.class.getName());
        throw nullPointerException;
    }

    public final void o(File file, g8.a aVar) throws IOException {
        if (this.f11103b == -1) {
            g0.a("DownloadThread", "app icon, do not need to unzip.");
            return;
        }
        if (r8.a.F1(file.getCanonicalPath(), file.getParent(), aVar.f6075b + ".img")) {
            return;
        }
        m(8);
    }

    /* JADX WARN: Code duplicated, block: B:158:0x0397  */
    /* JADX WARN: Code duplicated, block: B:159:0x0399  */
    /* JADX WARN: Code duplicated, block: B:161:0x039c A[Catch: all -> 0x038d, TryCatch #12 {all -> 0x038d, blocks: (B:140:0x0345, B:142:0x0367, B:144:0x036d, B:156:0x0390, B:169:0x03b8, B:175:0x03c6, B:182:0x03e3, B:183:0x03e9, B:184:0x03ef, B:185:0x03f5, B:196:0x0431, B:198:0x044d, B:242:0x05a3, B:161:0x039c, B:165:0x03ab), top: B:345:0x0345 }] */
    /* JADX WARN: Code duplicated, block: B:163:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:164:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:165:0x03ab A[Catch: all -> 0x038d, TryCatch #12 {all -> 0x038d, blocks: (B:140:0x0345, B:142:0x0367, B:144:0x036d, B:156:0x0390, B:169:0x03b8, B:175:0x03c6, B:182:0x03e3, B:183:0x03e9, B:184:0x03ef, B:185:0x03f5, B:196:0x0431, B:198:0x044d, B:242:0x05a3, B:161:0x039c, B:165:0x03ab), top: B:345:0x0345 }] */
    /* JADX WARN: Code duplicated, block: B:167:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:168:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:196:0x0431 A[Catch: all -> 0x038d, TRY_ENTER, TryCatch #12 {all -> 0x038d, blocks: (B:140:0x0345, B:142:0x0367, B:144:0x036d, B:156:0x0390, B:169:0x03b8, B:175:0x03c6, B:182:0x03e3, B:183:0x03e9, B:184:0x03ef, B:185:0x03f5, B:196:0x0431, B:198:0x044d, B:242:0x05a3, B:161:0x039c, B:165:0x03ab), top: B:345:0x0345 }] */
    /* JADX WARN: Code duplicated, block: B:201:0x045b  */
    /* JADX WARN: Code duplicated, block: B:203:0x0463  */
    /* JADX WARN: Code duplicated, block: B:205:0x0468  */
    /* JADX WARN: Code duplicated, block: B:207:0x046d  */
    /* JADX WARN: Code duplicated, block: B:210:0x0476  */
    /* JADX WARN: Code duplicated, block: B:212:0x04a3 A[PHI: r1 r26
      0x04a3: PHI (r1v22 z7.h) = (r1v6 z7.h), (r1v7 z7.h), (r1v7 z7.h), (r1v23 z7.h) binds: [B:209:0x0474, B:152:0x0386, B:153:0x0388, B:45:0x0193] A[DONT_GENERATE, DONT_INLINE]
      0x04a3: PHI (r26v10 java.util.ArrayList) = (r26v3 java.util.ArrayList), (r26v4 java.util.ArrayList), (r26v4 java.util.ArrayList), (r26v11 java.util.ArrayList) binds: [B:209:0x0474, B:152:0x0386, B:153:0x0388, B:45:0x0193] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:214:0x04c1  */
    /* JADX WARN: Code duplicated, block: B:216:0x04de  */
    /* JADX WARN: Code duplicated, block: B:218:0x04ea  */
    /* JADX WARN: Code duplicated, block: B:219:0x04f1  */
    /* JADX WARN: Code duplicated, block: B:222:0x0512  */
    /* JADX WARN: Code duplicated, block: B:224:0x051a  */
    /* JADX WARN: Code duplicated, block: B:230:0x053d  */
    /* JADX WARN: Code duplicated, block: B:232:0x0540  */
    /* JADX WARN: Code duplicated, block: B:234:0x0544  */
    /* JADX WARN: Code duplicated, block: B:235:0x0556  */
    /* JADX WARN: Code duplicated, block: B:238:0x0590  */
    /* JADX WARN: Code duplicated, block: B:241:0x05a2  */
    /* JADX WARN: Code duplicated, block: B:245:0x05c0  */
    /* JADX WARN: Code duplicated, block: B:247:0x05c8  */
    /* JADX WARN: Code duplicated, block: B:249:0x05cd  */
    /* JADX WARN: Code duplicated, block: B:251:0x05d2  */
    /* JADX WARN: Code duplicated, block: B:255:0x05e2  */
    /* JADX WARN: Code duplicated, block: B:257:0x05ea  */
    /* JADX WARN: Code duplicated, block: B:259:0x05ef  */
    /* JADX WARN: Code duplicated, block: B:261:0x05f4  */
    /* JADX WARN: Code duplicated, block: B:355:0x0539 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:356:0x0535 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:357:0x059c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:365:0x044d A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:196:0x0431, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:210:0x0476, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:212:0x04a3, please report this as an issue */
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() throws Throwable {
        File file;
        ArrayList arrayList;
        long j;
        InputStream inputStream;
        InputStream inputStream2;
        int iO;
        int i7;
        int i10;
        RandomAccessFile randomAccessFile;
        int i11;
        StringBuilder sb;
        ArrayList arrayList2;
        String str;
        HashMap map;
        f8.b bVar;
        x xVar;
        Object objA;
        String str2;
        HashMap map2;
        x xVar2;
        Object objA2;
        h hVar = this;
        OplusHansFreezeManager.getInstance().requestFrozenDelay(hVar.f11102a, 600000L, "download packages", new g());
        e eVarK = e.k();
        Context context = hVar.f11102a;
        eVarK.getClass();
        e.r(context);
        long j3 = 0;
        long j4 = SystemProperties.getLong("sys.oplus.cota_thread_delay", 0L);
        if (j4 != 0) {
            g0.a("DownloadThread", "setting delay: " + j4);
            Thread.sleep(j4);
        }
        ArrayList arrayList3 = hVar.f11104c;
        if (arrayList3 == null) {
            i.h("mDownloadInfos");
            throw null;
        }
        hVar.f11122w = 3;
        int size = arrayList3.size();
        int i12 = 0;
        while (i12 < size) {
            i12++;
            g8.a aVar = (g8.a) arrayList3.get(i12);
            g0.a("DownloadThread", "downloading info = " + aVar);
            hVar.d = aVar;
            size = size;
            long j6 = SystemProperties.getLong("sys.oplus.cota_thread_item_delay", j3);
            if (j6 != j3) {
                g0.a("DownloadThread", "delay " + j6 + " for item: " + aVar);
                Thread.sleep(j6);
            }
            long j7 = aVar.d;
            long j10 = aVar.f6076c;
            if (j7 == j10) {
                g0.a("DownloadThread", "already download ignore.");
                HashMap map3 = r8.a.f8516f;
                if (map3 == null) {
                    i.h("domainPrefValueMap");
                    throw null;
                }
                x xVar3 = (x) map3.get(f8.b.TYPE_PAC);
                if (xVar3 != null) {
                    objA2 = xVar3.a(Boolean.FALSE, "load_" + aVar.f6075b);
                } else {
                    objA2 = null;
                }
                i.c(objA2, "null cannot be cast to non-null type kotlin.Boolean");
                if (!((Boolean) objA2).booleanValue()) {
                    File file2 = new File(a0.c.q(new StringBuilder("/data/cota//"), aVar.f6075b, ".tmp"));
                    if (file2.exists()) {
                        g0.a("DownloadThread", "already download start mount.");
                        if (hVar.c(file2, aVar)) {
                            hVar.l(file2, aVar);
                            hVar.i(f(file2, aVar), aVar.f6075b);
                        }
                    } else {
                        File file3 = new File(a0.c.q(new StringBuilder("/data/cota//"), aVar.f6075b, ".zip"));
                        if (file3.exists() && d(file3, aVar.f6078f)) {
                            g0.a("DownloadThread", "already download start unzip and mount.");
                            file3.deleteOnExit();
                            hVar.o(file3, aVar);
                            hVar.i(f(file3, aVar), aVar.f6075b);
                        } else {
                            g0.a("DownloadThread", "checkMd5 fail.");
                        }
                    }
                }
            } else {
                e.k().getClass();
                StatFs statFs = new StatFs("/data/cota/");
                int i13 = -1;
                if (statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong() > j10 / FileUtils.ONE_MB) {
                    StringBuilder sb2 = new StringBuilder("/data/cota//");
                    String str3 = aVar.f6075b;
                    File file4 = new File(a0.c.q(sb2, str3, ".tmp"));
                    if (!file4.exists()) {
                        try {
                            file4.createNewFile();
                        } catch (IOException e10) {
                            hVar.m(8);
                            g0.b("DownloadThread", "create file error, " + e10);
                            file = null;
                        }
                    }
                    file = file4;
                    if (file != null) {
                        hVar.k(aVar);
                        int i14 = 4;
                        HttpsURLConnection httpsURLConnectionB = null;
                        RandomAccessFile randomAccessFile2 = null;
                        int i15 = 5;
                        while (true) {
                            boolean z10 = hVar.f11112m;
                            int i16 = hVar.f11103b;
                            Context context2 = hVar.f11102a;
                            if (z10 || i16 == i13 || !r8.a.F0(context2) || e.k().j(i16) || s.f().A) {
                                try {
                                    httpsURLConnectionB = b(file, aVar);
                                    RandomAccessFile randomAccessFile3 = new RandomAccessFile(file, "rwd");
                                    try {
                                        try {
                                            randomAccessFile3.setLength(j10);
                                            StringBuilder sb3 = new StringBuilder();
                                            arrayList = arrayList3;
                                            try {
                                                sb3.append(" size=");
                                                sb3.append(j10);
                                                g0.a("DownloadThread", sb3.toString());
                                                j = j10;
                                                try {
                                                    try {
                                                        randomAccessFile3.seek(aVar.d);
                                                        hVar.f11106f = r8.a.O(context2);
                                                        InputStream inputStream3 = httpsURLConnectionB.getInputStream();
                                                        int i17 = 4096;
                                                        try {
                                                            try {
                                                                byte[] bArr = new byte[4096];
                                                                while (!hVar.f11109i) {
                                                                    context2 = context2;
                                                                    try {
                                                                        int i18 = inputStream3.read(bArr, 0, i17);
                                                                        if (i18 == -1) {
                                                                            break;
                                                                        }
                                                                        if (i18 != 0) {
                                                                            randomAccessFile3.write(bArr, 0, i18);
                                                                            try {
                                                                                try {
                                                                                    i16 = i16;
                                                                                    long j11 = i18;
                                                                                    try {
                                                                                        aVar.d += j11;
                                                                                        hVar = this;
                                                                                        inputStream2 = inputStream3;
                                                                                        randomAccessFile = randomAccessFile3;
                                                                                        try {
                                                                                            try {
                                                                                                hVar.f11107g += j11;
                                                                                                try {
                                                                                                    hVar.f11122w = 5;
                                                                                                    hVar.k(aVar);
                                                                                                    int i19 = (int) ((hVar.f11107g / hVar.f11108h) * 100);
                                                                                                    if (!hVar.f11109i && i19 > hVar.j) {
                                                                                                        hVar.j = i19;
                                                                                                        g0.a("DownloadThread", " percent= " + i19);
                                                                                                        hVar.j(i19);
                                                                                                    }
                                                                                                    randomAccessFile3 = randomAccessFile;
                                                                                                    i16 = i16;
                                                                                                    inputStream3 = inputStream2;
                                                                                                    i17 = 4096;
                                                                                                } catch (Exception e11) {
                                                                                                    e = e11;
                                                                                                }
                                                                                            } catch (Exception e12) {
                                                                                                e = e12;
                                                                                            }
                                                                                        } catch (Throwable th) {
                                                                                            th = th;
                                                                                            randomAccessFile2 = randomAccessFile;
                                                                                            inputStream = inputStream2;
                                                                                            if (hVar.f11109i) {
                                                                                                hVar.m(6);
                                                                                                hVar.f11110k = "Download was interrupted";
                                                                                            }
                                                                                            if (inputStream != null) {
                                                                                                inputStream.close();
                                                                                            }
                                                                                            if (httpsURLConnectionB != null) {
                                                                                                httpsURLConnectionB.disconnect();
                                                                                            }
                                                                                            if (randomAccessFile2 != null) {
                                                                                                randomAccessFile2.close();
                                                                                            }
                                                                                            throw th;
                                                                                        }
                                                                                    } catch (Exception e13) {
                                                                                        e = e13;
                                                                                        hVar = this;
                                                                                        inputStream2 = inputStream3;
                                                                                        randomAccessFile = randomAccessFile3;
                                                                                    }
                                                                                } catch (Throwable th2) {
                                                                                    th = th2;
                                                                                    hVar = this;
                                                                                    inputStream2 = inputStream3;
                                                                                    randomAccessFile = randomAccessFile3;
                                                                                    randomAccessFile2 = randomAccessFile;
                                                                                    inputStream = inputStream2;
                                                                                    if (hVar.f11109i) {
                                                                                        hVar.m(6);
                                                                                        hVar.f11110k = "Download was interrupted";
                                                                                    }
                                                                                    if (inputStream != null) {
                                                                                        inputStream.close();
                                                                                    }
                                                                                    if (httpsURLConnectionB != null) {
                                                                                        httpsURLConnectionB.disconnect();
                                                                                    }
                                                                                    if (randomAccessFile2 != null) {
                                                                                        randomAccessFile2.close();
                                                                                    }
                                                                                    throw th;
                                                                                }
                                                                            } catch (Exception e14) {
                                                                                e = e14;
                                                                                hVar = this;
                                                                                inputStream2 = inputStream3;
                                                                                randomAccessFile = randomAccessFile3;
                                                                                i16 = i16;
                                                                            }
                                                                        }
                                                                    } catch (Exception e15) {
                                                                        e = e15;
                                                                        inputStream2 = inputStream3;
                                                                        randomAccessFile = randomAccessFile3;
                                                                        i16 = i16;
                                                                    }
                                                                    randomAccessFile2 = randomAccessFile;
                                                                    try {
                                                                        hVar.f11110k = e.getMessage();
                                                                        g0.a("DownloadThread", "download exception,mDownloadExceptionInfo=" + hVar.f11110k);
                                                                        if (r8.a.O0(context2) || !r8.a.L0()) {
                                                                            iO = r8.a.O(context2);
                                                                            if (iO != 1) {
                                                                                i7 = 0;
                                                                            } else if (iO == 2) {
                                                                                if (e.k().j(i16)) {
                                                                                    i7 = 0;
                                                                                } else {
                                                                                    i7 = 2;
                                                                                }
                                                                            } else if (e.k().i()) {
                                                                                i7 = 3;
                                                                            } else {
                                                                                i7 = 1;
                                                                            }
                                                                            if (!hVar.f11112m || i7 == 0) {
                                                                                g0.a("DownloadThread", "netWaitType=" + i7 + ",retry in 3s, numRetry=" + i15);
                                                                                i10 = i14 + (-1);
                                                                                if (i10 == 0) {
                                                                                    g0.a("DownloadThread", "download exception, do not retry anymore");
                                                                                    hVar.m(8);
                                                                                    if (hVar.f11109i) {
                                                                                        hVar.m(6);
                                                                                        hVar.f11110k = "Download was interrupted";
                                                                                    }
                                                                                    if (inputStream2 != null) {
                                                                                        inputStream2.close();
                                                                                    }
                                                                                    if (httpsURLConnectionB != null) {
                                                                                        httpsURLConnectionB.disconnect();
                                                                                    }
                                                                                    if (randomAccessFile2 != null) {
                                                                                        randomAccessFile2.close();
                                                                                    }
                                                                                } else {
                                                                                    g0.a("DownloadThread", "download exception, retry in 5s, numConnectRetry=" + i10);
                                                                                    n(com.heytap.mcssdk.constant.a.f5015r);
                                                                                    if (hVar.f11109i) {
                                                                                        hVar.m(6);
                                                                                        hVar.f11110k = "Download was interrupted";
                                                                                    }
                                                                                    if (inputStream2 != null) {
                                                                                        inputStream2.close();
                                                                                    }
                                                                                    if (httpsURLConnectionB != null) {
                                                                                        httpsURLConnectionB.disconnect();
                                                                                    }
                                                                                    if (randomAccessFile2 != null) {
                                                                                        randomAccessFile2.close();
                                                                                    }
                                                                                    i14 = i10;
                                                                                    i13 = -1;
                                                                                    arrayList3 = arrayList;
                                                                                    j10 = j;
                                                                                }
                                                                            } else {
                                                                                int i20 = i15 - 1;
                                                                                if (i15 == 0) {
                                                                                    g0.b("DownloadThread", "netWaitType=" + i7);
                                                                                    if (i7 == 1 || i7 == 2 || i7 == 3) {
                                                                                        hVar.m(8);
                                                                                    }
                                                                                    if (hVar.f11109i) {
                                                                                        hVar.m(6);
                                                                                        hVar.f11110k = "Download was interrupted";
                                                                                    }
                                                                                    if (inputStream2 != null) {
                                                                                        inputStream2.close();
                                                                                    }
                                                                                    if (httpsURLConnectionB != null) {
                                                                                        httpsURLConnectionB.disconnect();
                                                                                    }
                                                                                    if (randomAccessFile2 != null) {
                                                                                        randomAccessFile2.close();
                                                                                    }
                                                                                } else {
                                                                                    g0.a("DownloadThread", "netWaitType=" + i7 + ",retry in 3s, numRetry=" + i20);
                                                                                    n(3000L);
                                                                                    if (hVar.f11109i) {
                                                                                        hVar.m(6);
                                                                                        hVar.f11110k = "Download was interrupted";
                                                                                    }
                                                                                    if (inputStream2 != null) {
                                                                                        inputStream2.close();
                                                                                    }
                                                                                    if (httpsURLConnectionB != null) {
                                                                                        httpsURLConnectionB.disconnect();
                                                                                    }
                                                                                    if (randomAccessFile2 != null) {
                                                                                        randomAccessFile2.close();
                                                                                    }
                                                                                    i15 = i20;
                                                                                    arrayList3 = arrayList;
                                                                                    j10 = j;
                                                                                    i13 = -1;
                                                                                }
                                                                            }
                                                                            if (hVar.c(file, aVar)) {
                                                                                hVar.l(file, aVar);
                                                                                hVar.i(f(file, aVar), str3);
                                                                                g0.a("DownloadThread", "item=" + aVar + " download success.");
                                                                                hVar.f11111l.add(aVar);
                                                                            }
                                                                        } else {
                                                                            g0.a("DownloadThread", "UserSetupCompleted SilentDownload do not retry anymore");
                                                                            if (hVar.f11109i) {
                                                                                hVar.m(6);
                                                                                hVar.f11110k = "Download was interrupted";
                                                                            }
                                                                            if (inputStream2 != null) {
                                                                                inputStream2.close();
                                                                            }
                                                                            if (httpsURLConnectionB != null) {
                                                                                httpsURLConnectionB.disconnect();
                                                                            }
                                                                            if (randomAccessFile2 != null) {
                                                                                randomAccessFile2.close();
                                                                            }
                                                                        }
                                                                        g0.a("DownloadThread", "onItemFail: " + aVar.f6075b);
                                                                        hVar.e(2);
                                                                        i11 = hVar.f11103b;
                                                                        if (i11 == -1) {
                                                                            StringBuilder sb4 = new StringBuilder("/data/cota//");
                                                                            str = aVar.f6075b;
                                                                            r8.a.o(new File(a0.c.q(sb4, str, ".png")));
                                                                            map = r8.a.f8516f;
                                                                            if (map == null) {
                                                                                i.h("domainPrefValueMap");
                                                                                throw null;
                                                                            }
                                                                            bVar = hVar.f11121v;
                                                                            xVar = (x) map.get(bVar);
                                                                            if (xVar != null) {
                                                                                objA = xVar.a("", "apk_icon_download_failure_list");
                                                                            } else {
                                                                                objA = null;
                                                                            }
                                                                            i.c(objA, "null cannot be cast to non-null type kotlin.String");
                                                                            str2 = ((String) objA) + ',' + str;
                                                                            map2 = r8.a.f8516f;
                                                                            if (map2 == null) {
                                                                                i.h("domainPrefValueMap");
                                                                                throw null;
                                                                            }
                                                                            xVar2 = (x) map2.get(bVar);
                                                                            if (xVar2 != null) {
                                                                                xVar2.e(str2, "apk_icon_download_failure_list");
                                                                            }
                                                                            r8.a.j1(hVar.f11102a, r8.a.T(), 0, aVar.f6075b, "", 0L, 4);
                                                                        } else if (i11 == 2) {
                                                                            if (hVar.f11109i) {
                                                                                r8.a.j1(hVar.f11102a, r8.a.T(), 0, aVar.f6075b, "", 0L, 3);
                                                                            } else {
                                                                                r8.a.j1(hVar.f11102a, r8.a.T(), 0, aVar.f6075b, "", 0L, 4);
                                                                            }
                                                                        }
                                                                        sb = new StringBuilder("download ");
                                                                        sb.append(aVar);
                                                                        sb.append(" error: ");
                                                                        sb.append(z2.i.d(hVar.g()));
                                                                        sb.append(", ");
                                                                        arrayList2 = hVar.f11104c;
                                                                        if (arrayList2 == null) {
                                                                            i.h("mDownloadInfos");
                                                                            throw null;
                                                                        }
                                                                        sb.append(arrayList2);
                                                                        g0.b("DownloadThread", sb.toString());
                                                                    } catch (Throwable th3) {
                                                                        th = th3;
                                                                        inputStream = inputStream2;
                                                                        if (hVar.f11109i) {
                                                                            hVar.m(6);
                                                                            hVar.f11110k = "Download was interrupted";
                                                                        }
                                                                        if (inputStream != null) {
                                                                            inputStream.close();
                                                                        }
                                                                        if (httpsURLConnectionB != null) {
                                                                            httpsURLConnectionB.disconnect();
                                                                        }
                                                                        if (randomAccessFile2 != null) {
                                                                            randomAccessFile2.close();
                                                                        }
                                                                        throw th;
                                                                    }
                                                                }
                                                                InputStream inputStream4 = inputStream3;
                                                                RandomAccessFile randomAccessFile4 = randomAccessFile3;
                                                                if (hVar.f11109i) {
                                                                    hVar.m(6);
                                                                    hVar.f11110k = "Download was interrupted";
                                                                }
                                                                if (inputStream4 != null) {
                                                                    inputStream4.close();
                                                                }
                                                                httpsURLConnectionB.disconnect();
                                                                randomAccessFile4.close();
                                                            } catch (Exception e16) {
                                                                e = e16;
                                                                inputStream2 = inputStream3;
                                                                i16 = i16;
                                                                context2 = context2;
                                                                randomAccessFile = randomAccessFile3;
                                                            }
                                                        } catch (Throwable th4) {
                                                            th = th4;
                                                        }
                                                    } catch (Exception e17) {
                                                        e = e17;
                                                        randomAccessFile2 = randomAccessFile3;
                                                        inputStream2 = null;
                                                    }
                                                } catch (Exception e18) {
                                                    e = e18;
                                                }
                                            } catch (Exception e19) {
                                                e = e19;
                                                j = j10;
                                                randomAccessFile2 = randomAccessFile3;
                                                inputStream2 = null;
                                                hVar.f11110k = e.getMessage();
                                                g0.a("DownloadThread", "download exception,mDownloadExceptionInfo=" + hVar.f11110k);
                                                if (r8.a.O0(context2)) {
                                                }
                                                iO = r8.a.O(context2);
                                                if (iO != 1) {
                                                    i7 = 0;
                                                } else if (iO == 2) {
                                                    if (e.k().j(i16)) {
                                                        i7 = 0;
                                                    } else {
                                                        i7 = 2;
                                                    }
                                                } else if (e.k().i()) {
                                                    i7 = 3;
                                                } else {
                                                    i7 = 1;
                                                }
                                                if (hVar.f11112m) {
                                                    g0.a("DownloadThread", "netWaitType=" + i7 + ",retry in 3s, numRetry=" + i15);
                                                    i10 = i14 + (-1);
                                                    if (i10 == 0) {
                                                        g0.a("DownloadThread", "download exception, do not retry anymore");
                                                        hVar.m(8);
                                                        if (hVar.f11109i) {
                                                            hVar.m(6);
                                                            hVar.f11110k = "Download was interrupted";
                                                        }
                                                        if (inputStream2 != null) {
                                                            inputStream2.close();
                                                        }
                                                        if (httpsURLConnectionB != null) {
                                                            httpsURLConnectionB.disconnect();
                                                        }
                                                        if (randomAccessFile2 != null) {
                                                            randomAccessFile2.close();
                                                        }
                                                        if (hVar.c(file, aVar)) {
                                                            hVar.l(file, aVar);
                                                            hVar.i(f(file, aVar), str3);
                                                            g0.a("DownloadThread", "item=" + aVar + " download success.");
                                                            hVar.f11111l.add(aVar);
                                                        } else {
                                                            g0.a("DownloadThread", "onItemFail: " + aVar.f6075b);
                                                            hVar.e(2);
                                                            i11 = hVar.f11103b;
                                                            if (i11 == -1) {
                                                                StringBuilder sb5 = new StringBuilder("/data/cota//");
                                                                str = aVar.f6075b;
                                                                r8.a.o(new File(a0.c.q(sb5, str, ".png")));
                                                                map = r8.a.f8516f;
                                                                if (map == null) {
                                                                    i.h("domainPrefValueMap");
                                                                    throw null;
                                                                }
                                                                bVar = hVar.f11121v;
                                                                xVar = (x) map.get(bVar);
                                                                if (xVar != null) {
                                                                    objA = xVar.a("", "apk_icon_download_failure_list");
                                                                } else {
                                                                    objA = null;
                                                                }
                                                                i.c(objA, "null cannot be cast to non-null type kotlin.String");
                                                                str2 = ((String) objA) + ',' + str;
                                                                map2 = r8.a.f8516f;
                                                                if (map2 == null) {
                                                                    i.h("domainPrefValueMap");
                                                                    throw null;
                                                                }
                                                                xVar2 = (x) map2.get(bVar);
                                                                if (xVar2 != null) {
                                                                    xVar2.e(str2, "apk_icon_download_failure_list");
                                                                }
                                                                r8.a.j1(hVar.f11102a, r8.a.T(), 0, aVar.f6075b, "", 0L, 4);
                                                            } else if (i11 == 2) {
                                                                if (hVar.f11109i) {
                                                                    r8.a.j1(hVar.f11102a, r8.a.T(), 0, aVar.f6075b, "", 0L, 4);
                                                                } else {
                                                                    r8.a.j1(hVar.f11102a, r8.a.T(), 0, aVar.f6075b, "", 0L, 3);
                                                                }
                                                            }
                                                            sb = new StringBuilder("download ");
                                                            sb.append(aVar);
                                                            sb.append(" error: ");
                                                            sb.append(z2.i.d(hVar.g()));
                                                            sb.append(", ");
                                                            arrayList2 = hVar.f11104c;
                                                            if (arrayList2 == null) {
                                                                i.h("mDownloadInfos");
                                                                throw null;
                                                            }
                                                            sb.append(arrayList2);
                                                            g0.b("DownloadThread", sb.toString());
                                                        }
                                                        arrayList3 = arrayList;
                                                    } else {
                                                        g0.a("DownloadThread", "download exception, retry in 5s, numConnectRetry=" + i10);
                                                        n(com.heytap.mcssdk.constant.a.f5015r);
                                                        if (hVar.f11109i) {
                                                            hVar.m(6);
                                                            hVar.f11110k = "Download was interrupted";
                                                        }
                                                        if (inputStream2 != null) {
                                                            inputStream2.close();
                                                        }
                                                        if (httpsURLConnectionB != null) {
                                                            httpsURLConnectionB.disconnect();
                                                        }
                                                        if (randomAccessFile2 != null) {
                                                            randomAccessFile2.close();
                                                        }
                                                        i14 = i10;
                                                        i13 = -1;
                                                        arrayList3 = arrayList;
                                                        j10 = j;
                                                    }
                                                } else {
                                                    g0.a("DownloadThread", "netWaitType=" + i7 + ",retry in 3s, numRetry=" + i15);
                                                    i10 = i14 + (-1);
                                                    if (i10 == 0) {
                                                        g0.a("DownloadThread", "download exception, do not retry anymore");
                                                        hVar.m(8);
                                                        if (hVar.f11109i) {
                                                            hVar.m(6);
                                                            hVar.f11110k = "Download was interrupted";
                                                        }
                                                        if (inputStream2 != null) {
                                                            inputStream2.close();
                                                        }
                                                        if (httpsURLConnectionB != null) {
                                                            httpsURLConnectionB.disconnect();
                                                        }
                                                        if (randomAccessFile2 != null) {
                                                            randomAccessFile2.close();
                                                        }
                                                        if (hVar.c(file, aVar)) {
                                                            hVar.l(file, aVar);
                                                            hVar.i(f(file, aVar), str3);
                                                            g0.a("DownloadThread", "item=" + aVar + " download success.");
                                                            hVar.f11111l.add(aVar);
                                                        } else {
                                                            g0.a("DownloadThread", "onItemFail: " + aVar.f6075b);
                                                            hVar.e(2);
                                                            i11 = hVar.f11103b;
                                                            if (i11 == -1) {
                                                                StringBuilder sb6 = new StringBuilder("/data/cota//");
                                                                str = aVar.f6075b;
                                                                r8.a.o(new File(a0.c.q(sb6, str, ".png")));
                                                                map = r8.a.f8516f;
                                                                if (map == null) {
                                                                    i.h("domainPrefValueMap");
                                                                    throw null;
                                                                }
                                                                bVar = hVar.f11121v;
                                                                xVar = (x) map.get(bVar);
                                                                if (xVar != null) {
                                                                    objA = xVar.a("", "apk_icon_download_failure_list");
                                                                } else {
                                                                    objA = null;
                                                                }
                                                                i.c(objA, "null cannot be cast to non-null type kotlin.String");
                                                                str2 = ((String) objA) + ',' + str;
                                                                map2 = r8.a.f8516f;
                                                                if (map2 == null) {
                                                                    i.h("domainPrefValueMap");
                                                                    throw null;
                                                                }
                                                                xVar2 = (x) map2.get(bVar);
                                                                if (xVar2 != null) {
                                                                    xVar2.e(str2, "apk_icon_download_failure_list");
                                                                }
                                                                r8.a.j1(hVar.f11102a, r8.a.T(), 0, aVar.f6075b, "", 0L, 4);
                                                            } else if (i11 == 2) {
                                                                if (hVar.f11109i) {
                                                                    r8.a.j1(hVar.f11102a, r8.a.T(), 0, aVar.f6075b, "", 0L, 4);
                                                                } else {
                                                                    r8.a.j1(hVar.f11102a, r8.a.T(), 0, aVar.f6075b, "", 0L, 3);
                                                                }
                                                            }
                                                            sb = new StringBuilder("download ");
                                                            sb.append(aVar);
                                                            sb.append(" error: ");
                                                            sb.append(z2.i.d(hVar.g()));
                                                            sb.append(", ");
                                                            arrayList2 = hVar.f11104c;
                                                            if (arrayList2 == null) {
                                                                i.h("mDownloadInfos");
                                                                throw null;
                                                            }
                                                            sb.append(arrayList2);
                                                            g0.b("DownloadThread", sb.toString());
                                                        }
                                                        arrayList3 = arrayList;
                                                    } else {
                                                        g0.a("DownloadThread", "download exception, retry in 5s, numConnectRetry=" + i10);
                                                        n(com.heytap.mcssdk.constant.a.f5015r);
                                                        if (hVar.f11109i) {
                                                            hVar.m(6);
                                                            hVar.f11110k = "Download was interrupted";
                                                        }
                                                        if (inputStream2 != null) {
                                                            inputStream2.close();
                                                        }
                                                        if (httpsURLConnectionB != null) {
                                                            httpsURLConnectionB.disconnect();
                                                        }
                                                        if (randomAccessFile2 != null) {
                                                            randomAccessFile2.close();
                                                        }
                                                        i14 = i10;
                                                        i13 = -1;
                                                        arrayList3 = arrayList;
                                                        j10 = j;
                                                    }
                                                }
                                                j3 = 0;
                                            }
                                        } catch (Exception e20) {
                                            e = e20;
                                            arrayList = arrayList3;
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        randomAccessFile2 = randomAccessFile3;
                                        inputStream = null;
                                        if (hVar.f11109i) {
                                            hVar.m(6);
                                            hVar.f11110k = "Download was interrupted";
                                        }
                                        if (inputStream != null) {
                                            inputStream.close();
                                        }
                                        if (httpsURLConnectionB != null) {
                                            httpsURLConnectionB.disconnect();
                                        }
                                        if (randomAccessFile2 != null) {
                                            randomAccessFile2.close();
                                        }
                                        throw th;
                                    }
                                } catch (Exception e21) {
                                    e = e21;
                                    arrayList = arrayList3;
                                    j = j10;
                                } catch (Throwable th6) {
                                    th = th6;
                                }
                                if (hVar.c(file, aVar)) {
                                    hVar.l(file, aVar);
                                    hVar.i(f(file, aVar), str3);
                                    g0.a("DownloadThread", "item=" + aVar + " download success.");
                                    hVar.f11111l.add(aVar);
                                } else {
                                    g0.a("DownloadThread", "onItemFail: " + aVar.f6075b);
                                    hVar.e(2);
                                    i11 = hVar.f11103b;
                                    if (i11 == -1) {
                                        StringBuilder sb7 = new StringBuilder("/data/cota//");
                                        str = aVar.f6075b;
                                        r8.a.o(new File(a0.c.q(sb7, str, ".png")));
                                        map = r8.a.f8516f;
                                        if (map == null) {
                                            i.h("domainPrefValueMap");
                                            throw null;
                                        }
                                        bVar = hVar.f11121v;
                                        xVar = (x) map.get(bVar);
                                        if (xVar != null) {
                                            objA = xVar.a("", "apk_icon_download_failure_list");
                                        } else {
                                            objA = null;
                                        }
                                        i.c(objA, "null cannot be cast to non-null type kotlin.String");
                                        str2 = ((String) objA) + ',' + str;
                                        map2 = r8.a.f8516f;
                                        if (map2 == null) {
                                            i.h("domainPrefValueMap");
                                            throw null;
                                        }
                                        xVar2 = (x) map2.get(bVar);
                                        if (xVar2 != null) {
                                            xVar2.e(str2, "apk_icon_download_failure_list");
                                        }
                                        r8.a.j1(hVar.f11102a, r8.a.T(), 0, aVar.f6075b, "", 0L, 4);
                                    } else if (i11 == 2) {
                                        if (hVar.f11109i) {
                                            r8.a.j1(hVar.f11102a, r8.a.T(), 0, aVar.f6075b, "", 0L, 4);
                                        } else {
                                            r8.a.j1(hVar.f11102a, r8.a.T(), 0, aVar.f6075b, "", 0L, 3);
                                        }
                                    }
                                    sb = new StringBuilder("download ");
                                    sb.append(aVar);
                                    sb.append(" error: ");
                                    sb.append(z2.i.d(hVar.g()));
                                    sb.append(", ");
                                    arrayList2 = hVar.f11104c;
                                    if (arrayList2 == null) {
                                        i.h("mDownloadInfos");
                                        throw null;
                                    }
                                    sb.append(arrayList2);
                                    g0.b("DownloadThread", sb.toString());
                                }
                            } else {
                                g0.b("DownloadThread", "Mobile Network Active but don't allow download");
                                int i21 = i15 - 1;
                                if (i15 == 0) {
                                    hVar.m(8);
                                } else {
                                    g0.a("DownloadThread", ",need to retry in 3s, numRetry=" + i21);
                                    n(3000L);
                                    i15 = i21;
                                }
                            }
                        }
                    }
                    arrayList3 = arrayList;
                } else {
                    hVar.m(1);
                    g0.a("DownloadThread", "storage not enough.");
                }
                arrayList = arrayList3;
                g0.a("DownloadThread", "onItemFail: " + aVar.f6075b);
                hVar.e(2);
                i11 = hVar.f11103b;
                if (i11 == -1) {
                    StringBuilder sb8 = new StringBuilder("/data/cota//");
                    str = aVar.f6075b;
                    r8.a.o(new File(a0.c.q(sb8, str, ".png")));
                    map = r8.a.f8516f;
                    if (map == null) {
                        i.h("domainPrefValueMap");
                        throw null;
                    }
                    bVar = hVar.f11121v;
                    xVar = (x) map.get(bVar);
                    if (xVar != null) {
                        objA = xVar.a("", "apk_icon_download_failure_list");
                    } else {
                        objA = null;
                    }
                    i.c(objA, "null cannot be cast to non-null type kotlin.String");
                    str2 = ((String) objA) + ',' + str;
                    map2 = r8.a.f8516f;
                    if (map2 == null) {
                        i.h("domainPrefValueMap");
                        throw null;
                    }
                    xVar2 = (x) map2.get(bVar);
                    if (xVar2 != null) {
                        xVar2.e(str2, "apk_icon_download_failure_list");
                    }
                    r8.a.j1(hVar.f11102a, r8.a.T(), 0, aVar.f6075b, "", 0L, 4);
                } else if (i11 == 2) {
                    if (hVar.f11109i) {
                        r8.a.j1(hVar.f11102a, r8.a.T(), 0, aVar.f6075b, "", 0L, 4);
                    } else {
                        r8.a.j1(hVar.f11102a, r8.a.T(), 0, aVar.f6075b, "", 0L, 3);
                    }
                }
                sb = new StringBuilder("download ");
                sb.append(aVar);
                sb.append(" error: ");
                sb.append(z2.i.d(hVar.g()));
                sb.append(", ");
                arrayList2 = hVar.f11104c;
                if (arrayList2 == null) {
                    i.h("mDownloadInfos");
                    throw null;
                }
                sb.append(arrayList2);
                g0.b("DownloadThread", sb.toString());
                arrayList3 = arrayList;
            }
            j3 = 0;
        }
        ArrayList arrayList4 = arrayList3;
        int i22 = hVar.f11103b;
        f8.b bVar2 = f8.b.TYPE_PAC;
        if (i22 == 2) {
            HashMap map4 = r8.a.f8516f;
            if (map4 == null) {
                i.h("domainPrefValueMap");
                throw null;
            }
            x xVar4 = (x) map4.get(bVar2);
            if (xVar4 != null) {
                xVar4.e(Boolean.TRUE, "historical_download_failure_reported");
            }
            if (hVar.f11111l.size() > 0) {
                hVar.f11114o = hVar.f11111l.size();
            }
        }
        if (hVar.g() != 8 && hVar.g() != 6) {
            HashMap map5 = r8.a.f8516f;
            if (map5 == null) {
                i.h("domainPrefValueMap");
                throw null;
            }
            x xVar5 = (x) map5.get(hVar.f11121v);
            if (xVar5 != null) {
                xVar5.e(1, "status");
            }
        }
        if (hVar.f11111l.size() == arrayList4.size()) {
            hVar.f11122w = 9;
            g0.a("DownloadThread", "onSuccess");
            HashMap map6 = r8.a.f8516f;
            if (map6 == null) {
                i.h("domainPrefValueMap");
                throw null;
            }
            x xVar6 = (x) map6.get(hVar.f11121v);
            if (xVar6 != null) {
                xVar6.e(1, "status");
            }
            hVar.e(0);
        } else if (hVar.f11111l.size() > 0) {
            hVar.f11122w = 9;
            g0.a("DownloadThread", "onPartialSuccess");
            HashMap map7 = r8.a.f8516f;
            if (map7 == null) {
                i.h("domainPrefValueMap");
                throw null;
            }
            x xVar7 = (x) map7.get(hVar.f11121v);
            if (xVar7 != null) {
                xVar7.e(2, "status");
            }
            hVar.e(1);
        } else {
            g0.a("DownloadThread", "onFail");
            HashMap map8 = r8.a.f8516f;
            if (map8 == null) {
                i.h("domainPrefValueMap");
                throw null;
            }
            x xVar8 = (x) map8.get(hVar.f11121v);
            if (xVar8 != null) {
                xVar8.e(3, "status");
            }
        }
        hVar.d = null;
        synchronized (hVar.f11120u) {
            hVar.f11119t.clear();
        }
        OplusHansFreezeManager.getInstance().cancelFrozenDelay(hVar.f11102a);
    }
}
