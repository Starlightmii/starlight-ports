package v2;

import android.os.StrictMode;
import com.bumptech.glide.manager.n;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.apache.commons.lang3.StringUtils;
import v1.j;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f9799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f9800b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final File f9801c;
    public final File d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f9803f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public BufferedWriter f9806i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f9807k;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f9805h = 0;
    public final LinkedHashMap j = new LinkedHashMap(0, 0.75f, true);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f9808l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ThreadPoolExecutor f9809m = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new a());

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final j f9810n = new j(1, this);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f9802e = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f9804g = 1;

    public c(File file, long j) {
        this.f9799a = file;
        this.f9800b = new File(file, "journal");
        this.f9801c = new File(file, "journal.tmp");
        this.d = new File(file, "journal.bkp");
        this.f9803f = j;
    }

    public static void D(BufferedWriter bufferedWriter) {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            bufferedWriter.flush();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public static c G(File file, long j) throws IOException {
        if (j <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        File file2 = new File(file, "journal.bkp");
        if (file2.exists()) {
            File file3 = new File(file, "journal");
            if (file3.exists()) {
                file2.delete();
            } else {
                L(file2, file3, false);
            }
        }
        c cVar = new c(file, j);
        if (cVar.f9800b.exists()) {
            try {
                cVar.I();
                cVar.H();
                return cVar;
            } catch (IOException e10) {
                System.out.println("DiskLruCache " + file + " is corrupt: " + e10.getMessage() + ", removing");
                cVar.close();
                f.a(cVar.f9799a);
            }
        }
        file.mkdirs();
        c cVar2 = new c(file, j);
        cVar2.K();
        return cVar2;
    }

    public static void L(File file, File file2, boolean z10) throws IOException {
        if (z10) {
            n(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    public static void b(c cVar, n nVar, boolean z10) {
        synchronized (cVar) {
            b bVar = (b) nVar.f2988b;
            if (bVar.f9797f != nVar) {
                throw new IllegalStateException();
            }
            if (z10 && !bVar.f9796e) {
                for (int i7 = 0; i7 < cVar.f9804g; i7++) {
                    if (!((boolean[]) nVar.f2989c)[i7]) {
                        nVar.a();
                        throw new IllegalStateException("Newly created entry didn't create value for index " + i7);
                    }
                    if (!bVar.d[i7].exists()) {
                        nVar.a();
                        return;
                    }
                }
            }
            for (int i10 = 0; i10 < cVar.f9804g; i10++) {
                File file = bVar.d[i10];
                if (!z10) {
                    n(file);
                } else if (file.exists()) {
                    File file2 = bVar.f9795c[i10];
                    file.renameTo(file2);
                    long j = bVar.f9794b[i10];
                    long length = file2.length();
                    bVar.f9794b[i10] = length;
                    cVar.f9805h = (cVar.f9805h - j) + length;
                }
            }
            cVar.f9807k++;
            bVar.f9797f = null;
            if (bVar.f9796e || z10) {
                bVar.f9796e = true;
                cVar.f9806i.append((CharSequence) "CLEAN");
                cVar.f9806i.append(' ');
                cVar.f9806i.append((CharSequence) bVar.f9793a);
                cVar.f9806i.append((CharSequence) bVar.a());
                cVar.f9806i.append('\n');
                if (z10) {
                    cVar.f9808l++;
                }
            } else {
                cVar.j.remove(bVar.f9793a);
                cVar.f9806i.append((CharSequence) "REMOVE");
                cVar.f9806i.append(' ');
                cVar.f9806i.append((CharSequence) bVar.f9793a);
                cVar.f9806i.append('\n');
            }
            D(cVar.f9806i);
            if (cVar.f9805h > cVar.f9803f || cVar.F()) {
                cVar.f9809m.submit(cVar.f9810n);
            }
        }
    }

    public static void j(BufferedWriter bufferedWriter) {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            bufferedWriter.close();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public static void n(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    public final synchronized y8.c E(String str) {
        if (this.f9806i == null) {
            throw new IllegalStateException("cache is closed");
        }
        b bVar = (b) this.j.get(str);
        if (bVar == null) {
            return null;
        }
        if (!bVar.f9796e) {
            return null;
        }
        for (File file : bVar.f9795c) {
            if (!file.exists()) {
                return null;
            }
        }
        this.f9807k++;
        this.f9806i.append((CharSequence) "READ");
        this.f9806i.append(' ');
        this.f9806i.append((CharSequence) str);
        this.f9806i.append('\n');
        if (F()) {
            this.f9809m.submit(this.f9810n);
        }
        return new y8.c(14, bVar.f9795c);
    }

    public final boolean F() {
        int i7 = this.f9807k;
        return i7 >= 2000 && i7 >= this.j.size();
    }

    public final void H() throws IOException {
        n(this.f9801c);
        Iterator it = this.j.values().iterator();
        while (it.hasNext()) {
            b bVar = (b) it.next();
            n nVar = bVar.f9797f;
            int i7 = this.f9804g;
            int i10 = 0;
            if (nVar == null) {
                while (i10 < i7) {
                    this.f9805h += bVar.f9794b[i10];
                    i10++;
                }
            } else {
                bVar.f9797f = null;
                while (i10 < i7) {
                    n(bVar.f9795c[i10]);
                    n(bVar.d[i10]);
                    i10++;
                }
                it.remove();
            }
        }
    }

    public final void I() {
        File file = this.f9800b;
        e eVar = new e(new FileInputStream(file), f.f9816a);
        try {
            String strB = eVar.b();
            String strB2 = eVar.b();
            String strB3 = eVar.b();
            String strB4 = eVar.b();
            String strB5 = eVar.b();
            if (!"libcore.io.DiskLruCache".equals(strB) || !"1".equals(strB2) || !Integer.toString(this.f9802e).equals(strB3) || !Integer.toString(this.f9804g).equals(strB4) || !"".equals(strB5)) {
                throw new IOException("unexpected journal header: [" + strB + ", " + strB2 + ", " + strB4 + ", " + strB5 + "]");
            }
            int i7 = 0;
            while (true) {
                try {
                    J(eVar.b());
                    i7++;
                } catch (EOFException unused) {
                    this.f9807k = i7 - this.j.size();
                    if (eVar.f9815e == -1) {
                        K();
                    } else {
                        this.f9806i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file, true), f.f9816a));
                    }
                    try {
                        eVar.close();
                        return;
                    } catch (RuntimeException e10) {
                        throw e10;
                    } catch (Exception unused2) {
                        return;
                    }
                }
            }
        } catch (Throwable th) {
            try {
                eVar.close();
            } catch (RuntimeException e11) {
                throw e11;
            } catch (Exception unused3) {
            }
            throw th;
        }
    }

    public final void J(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            throw new IOException("unexpected journal line: ".concat(str));
        }
        int i7 = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i7);
        LinkedHashMap linkedHashMap = this.j;
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i7);
            if (iIndexOf == 6 && str.startsWith("REMOVE")) {
                linkedHashMap.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i7, iIndexOf2);
        }
        b bVar = (b) linkedHashMap.get(strSubstring);
        if (bVar == null) {
            bVar = new b(this, strSubstring);
            linkedHashMap.put(strSubstring, bVar);
        }
        if (iIndexOf2 == -1 || iIndexOf != 5 || !str.startsWith("CLEAN")) {
            if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
                bVar.f9797f = new n(this, bVar);
                return;
            } else {
                if (iIndexOf2 != -1 || iIndexOf != 4 || !str.startsWith("READ")) {
                    throw new IOException("unexpected journal line: ".concat(str));
                }
                return;
            }
        }
        String[] strArrSplit = str.substring(iIndexOf2 + 1).split(StringUtils.SPACE);
        bVar.f9796e = true;
        bVar.f9797f = null;
        if (strArrSplit.length != bVar.f9798g.f9804g) {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArrSplit));
        }
        for (int i10 = 0; i10 < strArrSplit.length; i10++) {
            try {
                bVar.f9794b[i10] = Long.parseLong(strArrSplit[i10]);
            } catch (NumberFormatException unused) {
                throw new IOException("unexpected journal line: " + Arrays.toString(strArrSplit));
            }
        }
    }

    public final synchronized void K() {
        try {
            BufferedWriter bufferedWriter = this.f9806i;
            if (bufferedWriter != null) {
                j(bufferedWriter);
            }
            BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f9801c), f.f9816a));
            try {
                bufferedWriter2.write("libcore.io.DiskLruCache");
                bufferedWriter2.write(StringUtils.LF);
                bufferedWriter2.write("1");
                bufferedWriter2.write(StringUtils.LF);
                bufferedWriter2.write(Integer.toString(this.f9802e));
                bufferedWriter2.write(StringUtils.LF);
                bufferedWriter2.write(Integer.toString(this.f9804g));
                bufferedWriter2.write(StringUtils.LF);
                bufferedWriter2.write(StringUtils.LF);
                for (b bVar : this.j.values()) {
                    if (bVar.f9797f != null) {
                        bufferedWriter2.write("DIRTY " + bVar.f9793a + '\n');
                    } else {
                        bufferedWriter2.write("CLEAN " + bVar.f9793a + bVar.a() + '\n');
                    }
                }
                j(bufferedWriter2);
                if (this.f9800b.exists()) {
                    L(this.f9800b, this.d, true);
                }
                L(this.f9801c, this.f9800b, false);
                this.d.delete();
                this.f9806i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f9800b, true), f.f9816a));
            } catch (Throwable th) {
                j(bufferedWriter2);
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void M() {
        while (this.f9805h > this.f9803f) {
            String str = (String) ((Map.Entry) this.j.entrySet().iterator().next()).getKey();
            synchronized (this) {
                try {
                    if (this.f9806i == null) {
                        throw new IllegalStateException("cache is closed");
                    }
                    b bVar = (b) this.j.get(str);
                    if (bVar != null && bVar.f9797f == null) {
                        for (int i7 = 0; i7 < this.f9804g; i7++) {
                            File file = bVar.f9795c[i7];
                            if (file.exists() && !file.delete()) {
                                throw new IOException("failed to delete " + file);
                            }
                            long j = this.f9805h;
                            long[] jArr = bVar.f9794b;
                            this.f9805h = j - jArr[i7];
                            jArr[i7] = 0;
                        }
                        this.f9807k++;
                        this.f9806i.append((CharSequence) "REMOVE");
                        this.f9806i.append(' ');
                        this.f9806i.append((CharSequence) str);
                        this.f9806i.append('\n');
                        this.j.remove(str);
                        if (F()) {
                            this.f9809m.submit(this.f9810n);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            if (this.f9806i == null) {
                return;
            }
            ArrayList arrayList = new ArrayList(this.j.values());
            int size = arrayList.size();
            int i7 = 0;
            while (i7 < size) {
                Object obj = arrayList.get(i7);
                i7++;
                n nVar = ((b) obj).f9797f;
                if (nVar != null) {
                    nVar.a();
                }
            }
            M();
            j(this.f9806i);
            this.f9806i = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final n o(String str) {
        synchronized (this) {
            try {
                if (this.f9806i == null) {
                    throw new IllegalStateException("cache is closed");
                }
                b bVar = (b) this.j.get(str);
                if (bVar == null) {
                    bVar = new b(this, str);
                    this.j.put(str, bVar);
                } else if (bVar.f9797f != null) {
                    return null;
                }
                n nVar = new n(this, bVar);
                bVar.f9797f = nVar;
                this.f9806i.append((CharSequence) "DIRTY");
                this.f9806i.append(' ');
                this.f9806i.append((CharSequence) str);
                this.f9806i.append('\n');
                D(this.f9806i);
                return nVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
