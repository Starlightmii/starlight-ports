package com.heytap.log.core;

import android.os.StatFs;
import android.text.TextUtils;
import android.util.Log;
import com.heytap.log.Logger;
import com.oplus.utrace.lib.ConstValuesKt;
import com.oplus.utrace.lib.SdkConfigData;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: classes.dex */
public final class i extends Thread {
    public boolean A;
    public final b c;
    public final b d;
    public File f;
    public File g;
    public long h;
    public long i;
    public f j;
    public f k;
    public final LinkedBlockingQueue l;
    public final String m;
    public final String n;
    public final String o;
    public final long p;
    public final long q;
    public final long r;
    public final String s;
    public final String t;
    public j u;
    public final com.oplus.systemui.plugins.baseservice.common.d v;
    public final String w;
    public final String x;
    public final long y;
    public final Logger z;
    public final Object b = new Object();
    public volatile boolean e = true;

    public i(Logger logger, LinkedBlockingQueue linkedBlockingQueue, String str, String str2, long j, long j2, long j3, String str3, String str4, String str5, long j4) {
        new ConcurrentLinkedQueue();
        String strJ = com.heytap.log.a.j(new StringBuilder(), File.separator, "kws");
        this.A = false;
        this.z = logger;
        this.l = linkedBlockingQueue;
        this.m = str;
        this.n = str2;
        this.o = str5;
        this.p = j;
        this.q = j2;
        this.r = j3;
        this.s = str3;
        this.t = str4;
        this.c = new b();
        this.v = new com.oplus.systemui.plugins.baseservice.common.d(3);
        this.d = new b();
        this.w = com.heytap.log.a.f(str, strJ);
        this.x = com.heytap.log.a.f(str2, strJ);
        this.y = j4;
    }

    public static boolean d(String str) {
        if (!TextUtils.isEmpty(str)) {
            ArrayList arrayListF = f(new File(str));
            if (arrayListF.size() != 1) {
                int size = arrayListF.size();
                File file = null;
                long j = LongCompanionObject.MAX_VALUE;
                int i = 0;
                while (i < size) {
                    Object obj = arrayListF.get(i);
                    i++;
                    File file2 = (File) obj;
                    long jLastModified = file2.lastModified();
                    if (jLastModified < j) {
                        file = file2;
                        j = jLastModified;
                    }
                }
                if (file != null && file.exists() && file.delete()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static ArrayList f(File file) {
        ArrayList arrayList = new ArrayList();
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isFile()) {
                    arrayList.add(file2);
                } else if (file2.isDirectory()) {
                    arrayList.addAll(f(file2));
                }
            }
        }
        return arrayList;
    }

    public final void a(e eVar) {
        long j;
        long j2;
        long j3;
        f fVar;
        if (eVar.a()) {
            if (this.j == null) {
                f fVar2 = new f();
                this.j = fVar2;
                fVar2.c = new h(this, 0);
                String strA = com.heytap.log.util.c.a(this.m);
                String strA2 = com.heytap.log.util.c.a(this.n);
                int i = (int) this.q;
                String str = this.s;
                String str2 = this.t;
                this.z.k.getClass();
                fVar2.logan_init(strA, strA2, i, str, str2, 768000);
                this.j.logan_debug(this.z.h);
            }
            LoganModel$Action loganModel$Action = eVar.a;
            LoganModel$Action loganModel$Action2 = LoganModel$Action.b;
            LoganModel$Action loganModel$Action3 = LoganModel$Action.d;
            com.oplus.systemui.plugins.baseservice.common.d dVar = this.v;
            b bVar = this.c;
            if (loganModel$Action == loganModel$Action2) {
                l lVar = eVar.b;
                File file = this.f;
                j = ConstValuesKt.MB;
                String str3 = this.n;
                if (file == null) {
                    this.f = new File(str3);
                }
                boolean zC = bVar.c();
                String str4 = this.o;
                if (zC) {
                    this.j.logan_flush();
                    j2 = 60000;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    j3 = SdkConfigData.TraceCacheMetrics.DEFAULT_DB_DELAY_SEND;
                    long j4 = jCurrentTimeMillis - this.p;
                    b(j4);
                    c(j4, this.x);
                    this.j.logan_open(b.a(jCurrentTimeMillis, str4));
                    this.A = false;
                } else {
                    j2 = 60000;
                    j3 = SdkConfigData.TraceCacheMetrics.DEFAULT_DB_DELAY_SEND;
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                if (jCurrentTimeMillis2 - this.h > j3) {
                    this.h = System.currentTimeMillis();
                    g();
                }
                if (jCurrentTimeMillis2 - this.i > j2) {
                    this.i = System.currentTimeMillis();
                    String strA3 = b.a(jCurrentTimeMillis2, str4);
                    if (!TextUtils.isEmpty(str3) && !TextUtils.isEmpty(strA3)) {
                        File file2 = new File(com.heytap.log.a.j(com.heytap.log.a.m(str3), File.separator, strA3));
                        if (file2.isFile() && file2.length() > this.q * ConstValuesKt.MB) {
                            this.A = true;
                        }
                    }
                }
                if (!this.A) {
                    String strD = dVar.D(lVar.b, lVar.a, lVar.c);
                    f fVar3 = this.j;
                    if (fVar3 != null) {
                        fVar3.logan_write(lVar.g, strD, lVar.f, lVar.e, lVar.d);
                    }
                }
            } else {
                j = ConstValuesKt.MB;
                j2 = 60000;
                j3 = SdkConfigData.TraceCacheMetrics.DEFAULT_DB_DELAY_SEND;
                if (loganModel$Action == LoganModel$Action.c) {
                    throw null;
                }
                if (loganModel$Action == loganModel$Action3) {
                    e();
                }
            }
            if (eVar.a()) {
                f fVar4 = this.k;
                long j5 = this.q;
                String str5 = this.x;
                if (fVar4 == null) {
                    f fVar5 = new f();
                    this.k = fVar5;
                    fVar5.c = new h(this, 1);
                    Logger logger = this.z;
                    logger.k.getClass();
                    fVar5.logan_init(com.heytap.log.util.c.a(this.w), com.heytap.log.util.c.a(str5), (int) j5, this.s, this.t, 768000);
                    this.k.logan_debug(logger.h);
                }
                LoganModel$Action loganModel$Action4 = eVar.a;
                if (loganModel$Action4 != loganModel$Action2 || eVar.b.h) {
                    if (loganModel$Action4 != loganModel$Action2) {
                        if (loganModel$Action4 != loganModel$Action3 || (fVar = this.k) == null) {
                            return;
                        }
                        fVar.logan_flush();
                        return;
                    }
                    l lVar2 = eVar.b;
                    f fVar6 = this.k;
                    if (this.g == null) {
                        this.g = new File(str5);
                    }
                    boolean zC2 = this.d.c();
                    String str6 = this.o;
                    if (zC2) {
                        fVar6.logan_flush();
                        long jCurrentTimeMillis3 = System.currentTimeMillis();
                        long j6 = jCurrentTimeMillis3 - this.p;
                        b(j6);
                        c(j6, str5);
                        fVar6.logan_open(b.a(jCurrentTimeMillis3, str6));
                        this.A = false;
                    }
                    long jCurrentTimeMillis4 = System.currentTimeMillis();
                    if (jCurrentTimeMillis4 - this.h > j3) {
                        this.h = System.currentTimeMillis();
                        g();
                    }
                    if (jCurrentTimeMillis4 - this.i > j2) {
                        this.i = System.currentTimeMillis();
                        bVar.getClass();
                        String strA4 = b.a(jCurrentTimeMillis4, str6);
                        String str7 = this.n;
                        if (!TextUtils.isEmpty(str7) && !TextUtils.isEmpty(strA4)) {
                            File file3 = new File(com.heytap.log.a.j(com.heytap.log.a.m(str7), File.separator, strA4));
                            if (file3.isFile() && file3.length() > j5 * j) {
                                this.A = true;
                            }
                        }
                    }
                    if (this.A) {
                        return;
                    }
                    String strD2 = lVar2.c;
                    if (dVar != null) {
                        strD2 = dVar.D(lVar2.b, lVar2.a, strD2);
                    }
                    fVar6.logan_write(lVar2.g, strD2, lVar2.f, lVar2.e, lVar2.d);
                }
            }
        }
    }

    public final void b(long j) {
        File[] fileArrListFiles;
        int i;
        Logger logger = this.z;
        File file = new File(this.n);
        if (file.isDirectory()) {
            try {
                fileArrListFiles = file.listFiles();
            } catch (Exception unused) {
                logger.d("HLog", "delete Expired File failure !");
                fileArrListFiles = null;
            }
            File[] fileArr = fileArrListFiles;
            if (fileArr != null) {
                int length = fileArr.length;
                char c = 0;
                int i2 = 0;
                while (i2 < length) {
                    File file2 = fileArr[i2];
                    if (file2 == null) {
                        i = i2;
                    } else {
                        try {
                            String[] strArrSplit = file2.getName().split("\\.")[c].split("_");
                            if (strArrSplit.length >= 5) {
                                long time = new SimpleDateFormat("yyyy-MM-dd-HH").parse(strArrSplit[strArrSplit.length - 4] + "-" + strArrSplit[strArrSplit.length - 3] + "-" + strArrSplit[strArrSplit.length - 2] + "-" + strArrSplit[strArrSplit.length - 1]).getTime();
                                if (time <= j) {
                                    logger.c("HLog_LoganThread", file2.getName() + "被删除");
                                    file2.delete();
                                } else if (time <= System.currentTimeMillis() - ConstValuesKt.HOUR) {
                                    double length2 = (file2.length() / ConstValuesKt.KB) / ConstValuesKt.KB;
                                    long j2 = this.q;
                                    i = i2;
                                    if (length2 > (j2 * 0.5d) + j2) {
                                        try {
                                            logger.c("HLog_LoganThread", file2.getName() + "被删除");
                                            file2.delete();
                                        } catch (Exception e) {
                                            e = e;
                                            logger.d("HLog_LoganThread", "deleteExpiredFile : " + e.toString());
                                        }
                                    }
                                }
                            }
                            i = i2;
                        } catch (Exception e2) {
                            e = e2;
                            i = i2;
                        }
                    }
                    i2 = i + 1;
                    c = 0;
                }
            }
        }
    }

    public final void c(long j, String str) {
        File[] fileArrListFiles;
        int i;
        Logger logger = this.z;
        File file = new File(str);
        if (file.isDirectory()) {
            try {
                fileArrListFiles = file.listFiles();
            } catch (Exception unused) {
                logger.d("HLog", "delete Expired File failure !");
                fileArrListFiles = null;
            }
            File[] fileArr = fileArrListFiles;
            if (fileArr != null) {
                int length = fileArr.length;
                char c = 0;
                int i2 = 0;
                while (i2 < length) {
                    File file2 = fileArr[i2];
                    if (file2 == null) {
                        i = i2;
                    } else {
                        try {
                            String[] strArrSplit = file2.getName().split("\\.")[c].split("_");
                            if (strArrSplit.length >= 5) {
                                long time = new SimpleDateFormat("yyyy-MM-dd-HH").parse(strArrSplit[strArrSplit.length - 4] + "-" + strArrSplit[strArrSplit.length - 3] + "-" + strArrSplit[strArrSplit.length - 2] + "-" + strArrSplit[strArrSplit.length - 1]).getTime();
                                if (time <= j) {
                                    logger.c("HLog_LoganThread", file2.getName() + "被删除");
                                    file2.delete();
                                } else if (time <= System.currentTimeMillis() - ConstValuesKt.HOUR) {
                                    double length2 = (file2.length() / ConstValuesKt.KB) / ConstValuesKt.KB;
                                    long j2 = this.q;
                                    i = i2;
                                    if (length2 > (j2 * 0.5d) + j2) {
                                        try {
                                            logger.c("HLog_LoganThread", file2.getName() + "被删除");
                                            file2.delete();
                                        } catch (Exception e) {
                                            e = e;
                                            logger.d("HLog_LoganThread", "deleteExpiredFile : " + e.toString());
                                        }
                                    }
                                }
                            }
                            i = i2;
                        } catch (Exception e2) {
                            e = e2;
                            i = i2;
                        }
                    }
                    i2 = i + 1;
                    c = 0;
                }
            }
        }
    }

    public final synchronized void e() {
        try {
            f fVar = this.j;
            if (fVar != null) {
                fVar.logan_flush();
            }
            f fVar2 = this.k;
            if (fVar2 != null) {
                fVar2.logan_flush();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void g() {
        String str;
        Logger logger;
        File[] fileArrListFiles;
        do {
            str = this.n;
            File file = new File(str);
            boolean zIsDirectory = file.isDirectory();
            logger = this.z;
            if (!zIsDirectory) {
                break;
            }
            try {
                fileArrListFiles = file.listFiles();
            } catch (Exception unused) {
                logger.d("HLog", "delete Expired File failure !");
                fileArrListFiles = null;
            }
            if (fileArrListFiles == null) {
                break;
            }
            long length = 0;
            for (File file2 : fileArrListFiles) {
                if (file2 != null) {
                    try {
                        if (file2.getName().split("\\.")[0].split("_").length >= 5) {
                            length += file2.length();
                        }
                    } catch (Exception e) {
                        logger.d("HLog_LoganThread", "allDog3sFilsSizeValid : " + e.toString());
                    }
                }
            }
            boolean zL = logger.l();
            long j = this.y;
            if (zL) {
                logger.c("HLog", "allDog3sFilsSizeValid maxLimitFile : " + j);
                logger.c("HLog", "allDog3sFilsSizeValid dogsSize : " + length);
            }
            if (j - length > 0) {
                break;
            }
        } while (d(str));
        do {
            try {
                StatFs statFs = new StatFs(str);
                long availableBlocks = ((long) statFs.getAvailableBlocks()) * ((long) statFs.getBlockSize());
                boolean zL2 = logger.l();
                long j2 = this.r;
                if (zL2) {
                    logger.c("HLog_LoganThread", "current sdkcard size : " + availableBlocks + " config min size : " + j2);
                }
                if (availableBlocks > j2) {
                    return;
                }
            } catch (IllegalArgumentException e2) {
                logger.d("HLog_LoganThread", "isCanWriteSDCard : " + e2.toString());
            }
        } while (d(str));
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0055 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        f fVar;
        super.run();
        while (this.e) {
            try {
                e eVar = (e) this.l.take();
                this.z.o.getAndDecrement();
                if (eVar != null) {
                    a(eVar);
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
        synchronized (this) {
            f fVar2 = this.j;
            try {
                if (fVar2 != null) {
                    try {
                        fVar2.logan_clean();
                    } catch (Exception e) {
                        Log.e("HLog_LoganThread", "Error cleaning main logan protocol: " + e.getMessage());
                    }
                    this.j = null;
                    fVar = this.k;
                    if (fVar != null) {
                        try {
                            try {
                                fVar.logan_clean();
                            } catch (Exception e2) {
                                Log.e("HLog_LoganThread", "Error cleaning key logan protocol: " + e2.getMessage());
                            }
                            this.k = null;
                        } catch (Throwable th) {
                            this.k = null;
                            throw th;
                        }
                    }
                } else {
                    fVar = this.k;
                    if (fVar != null) {
                        fVar.logan_clean();
                        this.k = null;
                    }
                }
            } catch (Throwable th2) {
                this.j = null;
                throw th2;
            }
            throw th;
        }
        Log.e("HLog_LoganThread", "***********************************************");
        Log.e("HLog_LoganThread", "*******************LoganThread线程退出*****************");
        Log.e("HLog_LoganThread", "***********************************************");
    }
}
