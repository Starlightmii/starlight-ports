package com.oplus.ota.enterprise.download;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Process;
import android.os.StatFs;
import com.allawn.cryptography.entity.ExceptionCode;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.concurrent.Callable;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public final class f implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f8024a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f8025b;
    public IEnterpriseProgressObserver c;
    public EnterpriseDownloadInfo d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f8026e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f8027f;

    public final void a() {
        EnterpriseDownloadInfo enterpriseDownloadInfo = this.d;
        File file = new File(enterpriseDownloadInfo.f8002f);
        if (file.exists()) {
            l.c("EnterpriseDownloadTask", "delete downloaded file " + enterpriseDownloadInfo.f8002f + ", result=" + file.delete());
        }
    }

    public final int b() {
        char c;
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.f8025b.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo != null && activeNetworkInfo.isAvailable()) {
            switch (activeNetworkInfo.getType()) {
                case 0:
                case 2:
                case 3:
                case 4:
                case 5:
                    String extraInfo = activeNetworkInfo.getExtraInfo();
                    c = (!"uniwap".equals(extraInfo) && !"3gwap".equals(extraInfo)) ? (char) 2 : (char) 3;
                    break;
                case 1:
                    c = 1;
                    break;
                case 6:
                    c = 4;
                    break;
                case 7:
                    c = 6;
                    break;
                default:
                    c = 5;
                    break;
            }
        } else {
            c = 0;
        }
        if (c == 1 || c == 6) {
            return 0;
        }
        EnterpriseDownloadInfo enterpriseDownloadInfo = this.d;
        if (c == 2) {
            return enterpriseDownloadInfo.f8003g == 0 ? 0 : 1;
        }
        return enterpriseDownloadInfo.f8003g == 0 ? 2 : 1;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0345 A[Catch: all -> 0x061e, Exception -> 0x0627, TryCatch #45 {Exception -> 0x0627, all -> 0x061e, blocks: (B:101:0x033b, B:103:0x0345, B:105:0x034b, B:107:0x034f), top: B:433:0x033b }] */
    /* JADX WARN: Code duplicated, block: B:105:0x034b A[Catch: all -> 0x061e, Exception -> 0x0627, TryCatch #45 {Exception -> 0x0627, all -> 0x061e, blocks: (B:101:0x033b, B:103:0x0345, B:105:0x034b, B:107:0x034f), top: B:433:0x033b }] */
    /* JADX WARN: Code duplicated, block: B:110:0x0355  */
    /* JADX WARN: Code duplicated, block: B:113:0x035a  */
    /* JADX WARN: Code duplicated, block: B:116:0x0368 A[Catch: all -> 0x04b8, Exception -> 0x04d2, TRY_LEAVE, TryCatch #8 {all -> 0x04b8, blocks: (B:99:0x032d, B:114:0x0361, B:116:0x0368, B:118:0x0373), top: B:368:0x032d }] */
    /* JADX WARN: Code duplicated, block: B:121:0x038e  */
    /* JADX WARN: Code duplicated, block: B:127:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:130:0x03a9 A[Catch: Exception -> 0x03b4, all -> 0x04b0, TryCatch #6 {all -> 0x04b0, blocks: (B:125:0x0399, B:128:0x03a5, B:130:0x03a9, B:132:0x03ad), top: B:364:0x0399 }] */
    /* JADX WARN: Code duplicated, block: B:137:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:166:0x0413  */
    /* JADX WARN: Code duplicated, block: B:169:0x041d  */
    /* JADX WARN: Code duplicated, block: B:173:0x0424 A[Catch: all -> 0x0443, Exception -> 0x0445, TRY_ENTER, TRY_LEAVE, TryCatch #12 {all -> 0x0443, blocks: (B:167:0x0417, B:173:0x0424, B:187:0x0449, B:198:0x046a, B:217:0x050a), top: B:372:0x0417 }] */
    /* JADX WARN: Code duplicated, block: B:187:0x0449 A[Catch: all -> 0x0443, Exception -> 0x0445, TRY_ENTER, TRY_LEAVE, TryCatch #12 {all -> 0x0443, blocks: (B:167:0x0417, B:173:0x0424, B:187:0x0449, B:198:0x046a, B:217:0x050a), top: B:372:0x0417 }] */
    /* JADX WARN: Code duplicated, block: B:197:0x0468  */
    /* JADX WARN: Code duplicated, block: B:201:0x0492  */
    /* JADX WARN: Code duplicated, block: B:230:0x0573  */
    /* JADX WARN: Code duplicated, block: B:231:0x0577  */
    /* JADX WARN: Code duplicated, block: B:233:0x057b  */
    /* JADX WARN: Code duplicated, block: B:234:0x057f  */
    /* JADX WARN: Code duplicated, block: B:236:0x0583  */
    /* JADX WARN: Code duplicated, block: B:237:0x058c  */
    /* JADX WARN: Code duplicated, block: B:239:0x0594  */
    /* JADX WARN: Code duplicated, block: B:243:0x05f1  */
    /* JADX WARN: Code duplicated, block: B:245:0x05f7  */
    /* JADX WARN: Code duplicated, block: B:248:0x0606  */
    /* JADX WARN: Code duplicated, block: B:250:0x0611  */
    /* JADX WARN: Code duplicated, block: B:274:0x0698 A[Catch: all -> 0x06d8, TryCatch #17 {all -> 0x06d8, blocks: (B:272:0x067a, B:274:0x0698, B:276:0x069c, B:278:0x06b3, B:292:0x06dc, B:304:0x0701, B:319:0x073b, B:332:0x0766), top: B:379:0x067a }] */
    /* JADX WARN: Code duplicated, block: B:278:0x06b3 A[Catch: all -> 0x06d8, TRY_LEAVE, TryCatch #17 {all -> 0x06d8, blocks: (B:272:0x067a, B:274:0x0698, B:276:0x069c, B:278:0x06b3, B:292:0x06dc, B:304:0x0701, B:319:0x073b, B:332:0x0766), top: B:379:0x067a }] */
    /* JADX WARN: Code duplicated, block: B:292:0x06dc A[Catch: all -> 0x06d8, TRY_ENTER, TRY_LEAVE, TryCatch #17 {all -> 0x06d8, blocks: (B:272:0x067a, B:274:0x0698, B:276:0x069c, B:278:0x06b3, B:292:0x06dc, B:304:0x0701, B:319:0x073b, B:332:0x0766), top: B:379:0x067a }] */
    /* JADX WARN: Code duplicated, block: B:304:0x0701 A[Catch: all -> 0x06d8, TRY_ENTER, TRY_LEAVE, TryCatch #17 {all -> 0x06d8, blocks: (B:272:0x067a, B:274:0x0698, B:276:0x069c, B:278:0x06b3, B:292:0x06dc, B:304:0x0701, B:319:0x073b, B:332:0x0766), top: B:379:0x067a }] */
    /* JADX WARN: Code duplicated, block: B:317:0x0737  */
    /* JADX WARN: Code duplicated, block: B:332:0x0766 A[Catch: all -> 0x06d8, TRY_ENTER, TRY_LEAVE, TryCatch #17 {all -> 0x06d8, blocks: (B:272:0x067a, B:274:0x0698, B:276:0x069c, B:278:0x06b3, B:292:0x06dc, B:304:0x0701, B:319:0x073b, B:332:0x0766), top: B:379:0x067a }] */
    /* JADX WARN: Code duplicated, block: B:360:0x06f3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:364:0x0399 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:366:0x0784 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:370:0x0794 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:373:0x03bc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:375:0x070e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:380:0x071e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:382:0x0536 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:385:0x07b0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:392:0x07c0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:394:0x06ba A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:402:0x06ca A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:404:0x0747 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:410:0x06e3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:415:0x0757 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:429:0x01a9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:438:0x02d8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:440:0x0421 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:442:0x069c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:443:0x073b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:447:0x03e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:448:0x04f4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:449:0x04e2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x028a  */
    /* JADX WARN: Code duplicated, block: B:81:0x02be A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:83:0x02c6 A[Catch: all -> 0x0246, Exception -> 0x0252, TryCatch #48 {Exception -> 0x0252, all -> 0x0246, blocks: (B:48:0x01b7, B:50:0x01d1, B:52:0x01d9, B:54:0x0230, B:56:0x0236, B:58:0x023c, B:82:0x02c0, B:83:0x02c6, B:85:0x02cd, B:88:0x02d8, B:89:0x02e7, B:91:0x02ed, B:93:0x02f3, B:64:0x025e, B:66:0x0264), top: B:428:0x01b7 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x02cd A[Catch: all -> 0x0246, Exception -> 0x0252, TRY_LEAVE, TryCatch #48 {Exception -> 0x0252, all -> 0x0246, blocks: (B:48:0x01b7, B:50:0x01d1, B:52:0x01d9, B:54:0x0230, B:56:0x0236, B:58:0x023c, B:82:0x02c0, B:83:0x02c6, B:85:0x02cd, B:88:0x02d8, B:89:0x02e7, B:91:0x02ed, B:93:0x02f3, B:64:0x025e, B:66:0x0264), top: B:428:0x01b7 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x02e7 A[Catch: all -> 0x0246, Exception -> 0x0252, TryCatch #48 {Exception -> 0x0252, all -> 0x0246, blocks: (B:48:0x01b7, B:50:0x01d1, B:52:0x01d9, B:54:0x0230, B:56:0x0236, B:58:0x023c, B:82:0x02c0, B:83:0x02c6, B:85:0x02cd, B:88:0x02d8, B:89:0x02e7, B:91:0x02ed, B:93:0x02f3, B:64:0x025e, B:66:0x0264), top: B:428:0x01b7 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x02ed A[Catch: all -> 0x0246, Exception -> 0x0252, TryCatch #48 {Exception -> 0x0252, all -> 0x0246, blocks: (B:48:0x01b7, B:50:0x01d1, B:52:0x01d9, B:54:0x0230, B:56:0x0236, B:58:0x023c, B:82:0x02c0, B:83:0x02c6, B:85:0x02cd, B:88:0x02d8, B:89:0x02e7, B:91:0x02ed, B:93:0x02f3, B:64:0x025e, B:66:0x0264), top: B:428:0x01b7 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:332:0x0766, please report this as an issue */
    @Override // java.util.concurrent.Callable
    public final Object call() throws Throwable {
        HttpURLConnection httpURLConnection;
        String str;
        Throwable th;
        InputStream inputStream;
        IOException iOException;
        EnterpriseDownloadTask$Result enterpriseDownloadTask$Result;
        StringBuilder sb2;
        int iB;
        int contentLength;
        String str2;
        long j2;
        EnterpriseDownloadTask$Result enterpriseDownloadTask$Result2;
        long j3;
        long j4;
        Context context;
        RandomAccessFile randomAccessFile;
        byte[] bArr;
        long j10;
        int i9;
        long j11;
        long j12;
        int i10;
        boolean z10;
        int i11;
        int i12;
        long j13;
        File file;
        long j14;
        long j15;
        boolean z11;
        int iB2;
        int i13;
        f fVar = this;
        String str3 = " close is ioException,";
        String str4 = " close raf ioException,";
        StringBuilder sb3 = new StringBuilder();
        sb3.append(sc.a.c());
        File file2 = new File(androidx.view.e.p(sb3, sc.a.f13059a, "enterprise_update.ota"));
        boolean zExists = file2.exists();
        EnterpriseDownloadInfo enterpriseDownloadInfo = fVar.d;
        if (!zExists) {
            StatFs statFs = new StatFs(sc.a.c());
            if (statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong() < enterpriseDownloadInfo.d) {
                l.i("EnterpriseDownloadTask", " sd card space not enough, require " + enterpriseDownloadInfo.c);
                return EnterpriseDownloadTask$Result.FAILED_NO_SPACE;
            }
        }
        long j16 = 0;
        if (enterpriseDownloadInfo.c == j16 && file2.exists()) {
            l.i("EnterpriseDownloadTask", "residual file from last download:" + file2.getAbsolutePath());
        }
        enterpriseDownloadInfo.f8002f = sc.a.c();
        l.i("EnterpriseDownloadTask", "temp-file :" + sc.a.c());
        l.i("EnterpriseDownloadTask", "temp-file.getAbsolutePath :" + file2.getAbsolutePath());
        int i14 = 4;
        int i15 = 3;
        while (true) {
            long j17 = enterpriseDownloadInfo.d;
            j16 = j16;
            long j18 = enterpriseDownloadInfo.c;
            String str5 = enterpriseDownloadInfo.f7999a;
            RandomAccessFile randomAccessFile2 = null;
            try {
                try {
                    HttpURLConnection httpURLConnection2 = (HttpURLConnection) new URL(str5).openConnection();
                    httpURLConnection2.setConnectTimeout(ExceptionCode.ACCESS_ID_INCONSISTENT_ERROR);
                    httpURLConnection2.setReadTimeout(30000);
                    i14 = i14;
                    httpURLConnection = httpURLConnection2;
                } catch (IOException e3) {
                    dc.a.n(e3, new StringBuilder("create connection IOException:"), "EnterpriseDownloadTask");
                    httpURLConnection = null;
                } catch (IllegalArgumentException e10) {
                    l.c("EnterpriseDownloadTask", "create connection IllegalArgumentException:" + e10.toString());
                    httpURLConnection = null;
                }
            } catch (MalformedURLException unused) {
            }
            Process.setThreadPriority(10);
            l.i("EnterpriseDownloadTask", "set normal download speed; url=" + str5);
            if (!file2.exists()) {
                dc.a.q("create download file, success=", "EnterpriseDownloadTask", file2.createNewFile());
            }
            if (httpURLConnection == null) {
                l.c("EnterpriseDownloadTask", " download fail, connection==null");
                return EnterpriseDownloadTask$Result.PAUSED_NETWORK_ERR;
            }
            try {
                httpURLConnection.setRequestMethod("GET");
                long jMin = Math.min(file2.length(), j18);
                String str6 = "bytes=" + jMin + "-";
                if (j18 <= jMin) {
                    l.c("EnterpriseDownloadTask", " rangeValue is:" + str6 + " rangeStart:" + jMin);
                    httpURLConnection.setRequestProperty("RANGE", str6);
                    httpURLConnection.setRequestProperty("Content-type", "application/octet-stream");
                    httpURLConnection.connect();
                    contentLength = httpURLConnection.getContentLength();
                    str2 = "otapackage";
                    if (contentLength < 0) {
                        StringBuilder sb4 = new StringBuilder();
                        str = str3;
                        sb4.append(" leftLength < 0: file length:");
                        str4 = str4;
                        sb4.append(file2.length());
                        sb4.append(" download size is:");
                        sb4.append(j18);
                        l.c("EnterpriseDownloadTask", sb4.toString());
                        if (j17 != j18) {
                        }
                        l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                        httpURLConnection.disconnect();
                        return enterpriseDownloadTask$Result2;
                    }
                    str = str3;
                    str4 = str4;
                    j2 = jMin;
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append("size =");
                    j3 = j17;
                    sb5.append(j3);
                    sb5.append("; leftLength=");
                    sb5.append(contentLength);
                    sb5.append("; downloadedSize=");
                    sb5.append(j18);
                    l.c("EnterpriseDownloadTask", sb5.toString());
                    if (j3 >= 2147483647L) {
                        j4 = contentLength;
                        if (j3 != j4 + j18) {
                            l.i("EnterpriseDownloadTask", " download fail,size != leftLength + downloadedSize");
                            i15--;
                            context = fVar.f8025b;
                            if (i15 == 0) {
                                l.i("EnterpriseDownloadTask", "Package changed deleteOTAFile and  deleteItem");
                                sc.a.b(context);
                                oc.a.a(context);
                                enterpriseDownloadTask$Result2 = EnterpriseDownloadTask$Result.FAILED;
                                l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                httpURLConnection.disconnect();
                                return enterpriseDownloadTask$Result2;
                            }
                            if (enterpriseDownloadInfo.c == 0) {
                                l.i("EnterpriseDownloadTask", "package does not match!! Reset");
                                enterpriseDownloadInfo.d = j4;
                                oc.a.m(context, j4);
                                oc.a.o(context, j4);
                            }
                            l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                            httpURLConnection.disconnect();
                            i14 = i14;
                            str3 = str;
                            str4 = str4;
                        }
                    } else {
                        j4 = contentLength;
                        if (j3 != j4 + j18) {
                            l.i("EnterpriseDownloadTask", " download fail,size != leftLength + downloadedSize");
                            i15--;
                            context = fVar.f8025b;
                            if (i15 == 0) {
                                l.i("EnterpriseDownloadTask", "Package changed deleteOTAFile and  deleteItem");
                                sc.a.b(context);
                                oc.a.a(context);
                                enterpriseDownloadTask$Result2 = EnterpriseDownloadTask$Result.FAILED;
                                l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                httpURLConnection.disconnect();
                                return enterpriseDownloadTask$Result2;
                            }
                            if (enterpriseDownloadInfo.c == 0) {
                                l.i("EnterpriseDownloadTask", "package does not match!! Reset");
                                enterpriseDownloadInfo.d = j4;
                                oc.a.m(context, j4);
                                oc.a.o(context, j4);
                            }
                            l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                            httpURLConnection.disconnect();
                            i14 = i14;
                            str3 = str;
                            str4 = str4;
                        }
                    }
                    randomAccessFile = new RandomAccessFile(file2, "rws");
                    l.c("EnterpriseDownloadTask", "RandomAccessFile mode remove d, modified to rws");
                    randomAccessFile.setLength(j3);
                    long j19 = j18;
                    long j20 = j2;
                    randomAccessFile.seek(j20);
                    inputStream = httpURLConnection.getInputStream();
                    bArr = new byte[4096];
                    l.g("EnterpriseDownloadTask", "before while");
                    j10 = 0;
                    i9 = 0;
                    j11 = j20;
                    j12 = j19;
                    while (true) {
                        if (!Thread.currentThread().isInterrupted()) {
                            i10 = i9;
                            if (fVar.f8024a) {
                            }
                            if (z10) {
                                str2 = str2;
                                i11 = 46;
                                i12 = i10;
                                break;
                            }
                            str2 = str2;
                            i9 = inputStream.read(bArr, 0, 4096);
                            if (i9 != -1) {
                                i11 = 46;
                                i12 = i9;
                                break;
                            }
                            randomAccessFile.write(bArr, 0, i9);
                            long j21 = i9;
                            j14 = j3;
                            j11 += j21;
                            j15 = j10 + j21;
                            enterpriseDownloadInfo.f8001e = 2;
                            bArr = bArr;
                            randomAccessFile = randomAccessFile;
                            i15 = i15;
                            httpURLConnection = httpURLConnection;
                            inputStream = inputStream;
                            if (j15 < j14 * 0.005d) {
                                if (Thread.currentThread().isInterrupted()) {
                                    fVar = this;
                                } else {
                                    fVar = this;
                                    if (fVar.f8024a) {
                                    }
                                    if (z11) {
                                        enterpriseDownloadInfo.c = j11;
                                        fVar.c.onDownloadUpdated(enterpriseDownloadInfo);
                                        j15 = j16;
                                    }
                                    if (file2.exists()) {
                                        str = str;
                                        str4 = str4;
                                        iB2 = b();
                                        if (iB2 != 0) {
                                            i13 = i15 - 1;
                                            if (i13 != 0) {
                                                l.c("EnterpriseDownloadTask", "network disconnected");
                                                Thread.sleep(1000L);
                                                j10 = j15;
                                                i15 = i13;
                                            } else if (iB2 == 1) {
                                                enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.PAUSED_WAIT_WIFI;
                                                l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                randomAccessFile.close();
                                                inputStream.close();
                                            } else {
                                                enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.PAUSED_WAIT_NETWORK;
                                                l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                randomAccessFile.close();
                                                inputStream.close();
                                            }
                                        } else {
                                            i15 = i15;
                                            j10 = j15;
                                        }
                                        j3 = j14;
                                        j12 = j11;
                                    } else {
                                        enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.FAILED_FILE_DELETE;
                                        l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                        randomAccessFile.close();
                                        inputStream.close();
                                    }
                                }
                                z11 = false;
                                if (z11) {
                                    enterpriseDownloadInfo.c = j11;
                                    fVar.c.onDownloadUpdated(enterpriseDownloadInfo);
                                    j15 = j16;
                                }
                                if (file2.exists()) {
                                    enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.FAILED_FILE_DELETE;
                                    l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                    randomAccessFile.close();
                                    inputStream.close();
                                } else {
                                    str = str;
                                    str4 = str4;
                                    iB2 = b();
                                    if (iB2 != 0) {
                                        i13 = i15 - 1;
                                        if (i13 != 0) {
                                            l.c("EnterpriseDownloadTask", "network disconnected");
                                            Thread.sleep(1000L);
                                            j10 = j15;
                                            i15 = i13;
                                        } else if (iB2 == 1) {
                                            enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.PAUSED_WAIT_WIFI;
                                            l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                            randomAccessFile.close();
                                            inputStream.close();
                                        } else {
                                            enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.PAUSED_WAIT_NETWORK;
                                            l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                            randomAccessFile.close();
                                            inputStream.close();
                                        }
                                    } else {
                                        i15 = i15;
                                        j10 = j15;
                                    }
                                    j3 = j14;
                                    j12 = j11;
                                }
                            } else {
                                if (Thread.currentThread().isInterrupted()) {
                                    fVar = this;
                                    if (fVar.f8024a) {
                                    }
                                    if (z11) {
                                        enterpriseDownloadInfo.c = j11;
                                        fVar.c.onDownloadUpdated(enterpriseDownloadInfo);
                                        j15 = j16;
                                    }
                                    if (file2.exists()) {
                                        enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.FAILED_FILE_DELETE;
                                        l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                        randomAccessFile.close();
                                        inputStream.close();
                                    } else {
                                        str = str;
                                        str4 = str4;
                                        iB2 = b();
                                        if (iB2 != 0) {
                                            i13 = i15 - 1;
                                            if (i13 != 0) {
                                                l.c("EnterpriseDownloadTask", "network disconnected");
                                                Thread.sleep(1000L);
                                                j10 = j15;
                                                i15 = i13;
                                            } else if (iB2 == 1) {
                                                enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.PAUSED_WAIT_WIFI;
                                                l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                randomAccessFile.close();
                                                inputStream.close();
                                            } else {
                                                enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.PAUSED_WAIT_NETWORK;
                                                l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                randomAccessFile.close();
                                                inputStream.close();
                                            }
                                        } else {
                                            i15 = i15;
                                            j10 = j15;
                                        }
                                        j3 = j14;
                                        j12 = j11;
                                    }
                                } else {
                                    fVar = this;
                                }
                                z11 = false;
                                if (z11) {
                                    enterpriseDownloadInfo.c = j11;
                                    fVar.c.onDownloadUpdated(enterpriseDownloadInfo);
                                    j15 = j16;
                                }
                                if (file2.exists()) {
                                    enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.FAILED_FILE_DELETE;
                                    l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                    randomAccessFile.close();
                                    inputStream.close();
                                } else {
                                    str = str;
                                    str4 = str4;
                                    iB2 = b();
                                    if (iB2 != 0) {
                                        i13 = i15 - 1;
                                        if (i13 != 0) {
                                            l.c("EnterpriseDownloadTask", "network disconnected");
                                            Thread.sleep(1000L);
                                            j10 = j15;
                                            i15 = i13;
                                        } else if (iB2 == 1) {
                                            enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.PAUSED_WAIT_WIFI;
                                            l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                            randomAccessFile.close();
                                            inputStream.close();
                                        } else {
                                            enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.PAUSED_WAIT_NETWORK;
                                            l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                            randomAccessFile.close();
                                            inputStream.close();
                                        }
                                    } else {
                                        i15 = i15;
                                        j10 = j15;
                                    }
                                    j3 = j14;
                                    j12 = j11;
                                }
                            }
                            e = e;
                            i15 = i15;
                            randomAccessFile2 = randomAccessFile;
                            l.c("EnterpriseDownloadTask", " download exception " + e.toString());
                            iB = b();
                            if (iB != 0) {
                                i15--;
                                if (i15 == 0) {
                                    l.d("EnterpriseDownloadTask", "netWaitType=" + iB);
                                    if (iB == 1) {
                                        enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.PAUSED_WAIT_WIFI;
                                        l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                        if (randomAccessFile2 != null) {
                                            randomAccessFile2.close();
                                        }
                                        if (inputStream != null) {
                                            inputStream.close();
                                        }
                                    } else {
                                        enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.PAUSED_WAIT_NETWORK;
                                        l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                        if (randomAccessFile2 != null) {
                                            randomAccessFile2.close();
                                        }
                                        if (inputStream != null) {
                                            inputStream.close();
                                        }
                                    }
                                } else {
                                    l.c("EnterpriseDownloadTask", "try other times!");
                                    Thread.sleep(1000L);
                                    l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                    if (randomAccessFile2 != null) {
                                        randomAccessFile2.close();
                                    }
                                    if (inputStream != null) {
                                        inputStream.close();
                                    }
                                    httpURLConnection.disconnect();
                                    fVar = fVar;
                                    str3 = str;
                                    i14 = i14;
                                }
                            } else {
                                i14--;
                                if (i14 == 0) {
                                    l.c("EnterpriseDownloadTask", "network connected but download exception, do not retry anymore");
                                    enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.PAUSED_NETWORK_ERR;
                                    l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                    if (randomAccessFile2 != null) {
                                        randomAccessFile2.close();
                                    }
                                    if (inputStream != null) {
                                        inputStream.close();
                                    }
                                } else {
                                    l.c("EnterpriseDownloadTask", "network connected but download exception, retry in 5s, numConnectRetry=" + i14);
                                    Thread.sleep(5000L);
                                    l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                    if (randomAccessFile2 != null) {
                                        randomAccessFile2.close();
                                    }
                                    if (inputStream != null) {
                                        inputStream.close();
                                    }
                                    httpURLConnection.disconnect();
                                    fVar = fVar;
                                    str3 = str;
                                }
                            }
                        } else {
                            i10 = i9;
                        }
                        z10 = false;
                        if (z10) {
                            str2 = str2;
                            i11 = 46;
                            i12 = i10;
                            break;
                        }
                        str2 = str2;
                        i9 = inputStream.read(bArr, 0, 4096);
                        if (i9 != -1) {
                            i11 = 46;
                            i12 = i9;
                            break;
                        }
                        randomAccessFile.write(bArr, 0, i9);
                        long j22 = i9;
                        j14 = j3;
                        j11 += j22;
                        j15 = j10 + j22;
                        enterpriseDownloadInfo.f8001e = 2;
                        bArr = bArr;
                        randomAccessFile = randomAccessFile;
                        i15 = i15;
                        httpURLConnection = httpURLConnection;
                        inputStream = inputStream;
                        if (j15 < j14 * 0.005d) {
                            if (Thread.currentThread().isInterrupted()) {
                                fVar = this;
                                if (fVar.f8024a) {
                                }
                                if (z11) {
                                    enterpriseDownloadInfo.c = j11;
                                    fVar.c.onDownloadUpdated(enterpriseDownloadInfo);
                                    j15 = j16;
                                }
                                if (file2.exists()) {
                                    enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.FAILED_FILE_DELETE;
                                    l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                    randomAccessFile.close();
                                    inputStream.close();
                                } else {
                                    str = str;
                                    str4 = str4;
                                    iB2 = b();
                                    if (iB2 != 0) {
                                        i13 = i15 - 1;
                                        if (i13 != 0) {
                                            l.c("EnterpriseDownloadTask", "network disconnected");
                                            Thread.sleep(1000L);
                                            j10 = j15;
                                            i15 = i13;
                                        } else if (iB2 == 1) {
                                            enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.PAUSED_WAIT_WIFI;
                                            l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                            randomAccessFile.close();
                                            inputStream.close();
                                        } else {
                                            enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.PAUSED_WAIT_NETWORK;
                                            l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                            randomAccessFile.close();
                                            inputStream.close();
                                        }
                                    } else {
                                        i15 = i15;
                                        j10 = j15;
                                    }
                                    j3 = j14;
                                    j12 = j11;
                                }
                            } else {
                                fVar = this;
                            }
                            z11 = false;
                            if (z11) {
                                enterpriseDownloadInfo.c = j11;
                                fVar.c.onDownloadUpdated(enterpriseDownloadInfo);
                                j15 = j16;
                            }
                            if (file2.exists()) {
                                enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.FAILED_FILE_DELETE;
                                l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                randomAccessFile.close();
                                inputStream.close();
                            } else {
                                str = str;
                                str4 = str4;
                                iB2 = b();
                                if (iB2 != 0) {
                                    i13 = i15 - 1;
                                    if (i13 != 0) {
                                        l.c("EnterpriseDownloadTask", "network disconnected");
                                        Thread.sleep(1000L);
                                        j10 = j15;
                                        i15 = i13;
                                    } else if (iB2 == 1) {
                                        enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.PAUSED_WAIT_WIFI;
                                        l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                        randomAccessFile.close();
                                        inputStream.close();
                                    } else {
                                        enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.PAUSED_WAIT_NETWORK;
                                        l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                        randomAccessFile.close();
                                        inputStream.close();
                                    }
                                } else {
                                    i15 = i15;
                                    j10 = j15;
                                }
                                j3 = j14;
                                j12 = j11;
                            }
                        } else {
                            if (Thread.currentThread().isInterrupted()) {
                                fVar = this;
                                if (fVar.f8024a) {
                                }
                                if (z11) {
                                    enterpriseDownloadInfo.c = j11;
                                    fVar.c.onDownloadUpdated(enterpriseDownloadInfo);
                                    j15 = j16;
                                }
                                if (file2.exists()) {
                                    enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.FAILED_FILE_DELETE;
                                    l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                    randomAccessFile.close();
                                    inputStream.close();
                                } else {
                                    str = str;
                                    str4 = str4;
                                    iB2 = b();
                                    if (iB2 != 0) {
                                        i13 = i15 - 1;
                                        if (i13 != 0) {
                                            l.c("EnterpriseDownloadTask", "network disconnected");
                                            Thread.sleep(1000L);
                                            j10 = j15;
                                            i15 = i13;
                                        } else if (iB2 == 1) {
                                            enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.PAUSED_WAIT_WIFI;
                                            l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                            randomAccessFile.close();
                                            inputStream.close();
                                        } else {
                                            enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.PAUSED_WAIT_NETWORK;
                                            l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                            randomAccessFile.close();
                                            inputStream.close();
                                        }
                                    } else {
                                        i15 = i15;
                                        j10 = j15;
                                    }
                                    j3 = j14;
                                    j12 = j11;
                                }
                            } else {
                                fVar = this;
                            }
                            z11 = false;
                            if (z11) {
                                enterpriseDownloadInfo.c = j11;
                                fVar.c.onDownloadUpdated(enterpriseDownloadInfo);
                                j15 = j16;
                            }
                            if (file2.exists()) {
                                enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.FAILED_FILE_DELETE;
                                l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                randomAccessFile.close();
                                inputStream.close();
                            } else {
                                str = str;
                                str4 = str4;
                                iB2 = b();
                                if (iB2 != 0) {
                                    i13 = i15 - 1;
                                    if (i13 != 0) {
                                        l.c("EnterpriseDownloadTask", "network disconnected");
                                        Thread.sleep(1000L);
                                        j10 = j15;
                                        i15 = i13;
                                    } else if (iB2 == 1) {
                                        enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.PAUSED_WAIT_WIFI;
                                        l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                        randomAccessFile.close();
                                        inputStream.close();
                                    } else {
                                        enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.PAUSED_WAIT_NETWORK;
                                        l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                        randomAccessFile.close();
                                        inputStream.close();
                                    }
                                } else {
                                    i15 = i15;
                                    j10 = j15;
                                }
                                j3 = j14;
                                j12 = j11;
                            }
                        }
                        e = e;
                        i15 = i15;
                        randomAccessFile2 = randomAccessFile;
                        l.c("EnterpriseDownloadTask", " download exception " + e.toString());
                        iB = b();
                        if (iB != 0) {
                            i15--;
                            if (i15 == 0) {
                                l.d("EnterpriseDownloadTask", "netWaitType=" + iB);
                                if (iB == 1) {
                                    enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.PAUSED_WAIT_WIFI;
                                    l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                    if (randomAccessFile2 != null) {
                                        randomAccessFile2.close();
                                    }
                                    if (inputStream != null) {
                                        inputStream.close();
                                    }
                                } else {
                                    enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.PAUSED_WAIT_NETWORK;
                                    l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                    if (randomAccessFile2 != null) {
                                        randomAccessFile2.close();
                                    }
                                    if (inputStream != null) {
                                        inputStream.close();
                                    }
                                }
                            } else {
                                l.c("EnterpriseDownloadTask", "try other times!");
                                Thread.sleep(1000L);
                                l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                if (randomAccessFile2 != null) {
                                    randomAccessFile2.close();
                                }
                                if (inputStream != null) {
                                    inputStream.close();
                                }
                                httpURLConnection.disconnect();
                                fVar = fVar;
                                str3 = str;
                                i14 = i14;
                            }
                        } else {
                            i14--;
                            if (i14 == 0) {
                                l.c("EnterpriseDownloadTask", "network connected but download exception, do not retry anymore");
                                enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.PAUSED_NETWORK_ERR;
                                l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                if (randomAccessFile2 != null) {
                                    randomAccessFile2.close();
                                }
                                if (inputStream != null) {
                                    inputStream.close();
                                }
                            } else {
                                l.c("EnterpriseDownloadTask", "network connected but download exception, retry in 5s, numConnectRetry=" + i14);
                                Thread.sleep(5000L);
                                l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                if (randomAccessFile2 != null) {
                                    randomAccessFile2.close();
                                }
                                if (inputStream != null) {
                                    inputStream.close();
                                }
                                httpURLConnection.disconnect();
                                fVar = fVar;
                                str3 = str;
                            }
                        }
                    }
                    l.g("EnterpriseDownloadTask", "run out of  while readed = [" + i12 + "]");
                    l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                    randomAccessFile.close();
                    if (inputStream != 0) {
                        inputStream.close();
                    }
                    httpURLConnection.disconnect();
                    l.c("EnterpriseDownloadTask", "mCancled=" + fVar.f8024a + ", mPaused=" + fVar.f8026e + ", mAutoJobPaused " + fVar.f8027f);
                    if (fVar.f8024a) {
                        return EnterpriseDownloadTask$Result.CANCELED;
                    }
                    if (fVar.f8026e) {
                        return EnterpriseDownloadTask$Result.PAUSED_MANUAL;
                    }
                    if (fVar.f8027f) {
                        l.c("EnterpriseDownloadTask", "Auto job pause!");
                        return EnterpriseDownloadTask$Result.PAUSED_AUTO_JOB;
                    }
                    j13 = j12;
                    enterpriseDownloadInfo.c = j13;
                    if (j3 == j13) {
                        l.c("EnterpriseDownloadTask", " download okay,download successfully ,downloadedSize = " + j13);
                        String str7 = enterpriseDownloadInfo.f7999a;
                        String strSubstring = str7.substring(str7.lastIndexOf(i11));
                        StringBuilder sb6 = new StringBuilder();
                        sb6.append(file2.getParent());
                        file = new File(androidx.view.e.q(sb6, File.separator, str2, strSubstring));
                        l.c("EnterpriseDownloadTask", " to file is:" + file.getAbsolutePath());
                        enterpriseDownloadInfo.f8002f = file.getAbsolutePath();
                        if (file.exists()) {
                            l.c("EnterpriseDownloadTask", " toFile exist");
                            if (file2.renameTo(file)) {
                                l.c("EnterpriseDownloadTask", " rename ok ");
                                return EnterpriseDownloadTask$Result.SUCCESS;
                            }
                        } else if (file.createNewFile()) {
                            l.c("EnterpriseDownloadTask", " create and rename ok");
                            return EnterpriseDownloadTask$Result.SUCCESS;
                        }
                    }
                    return EnterpriseDownloadTask$Result.FAILED;
                }
                try {
                    l.i("EnterpriseDownloadTask", "something happened to donwloaded file, change downloaded size to 0.");
                    j18 = jMin;
                    l.c("EnterpriseDownloadTask", " rangeValue is:" + str6 + " rangeStart:" + jMin);
                    httpURLConnection.setRequestProperty("RANGE", str6);
                    httpURLConnection.setRequestProperty("Content-type", "application/octet-stream");
                    httpURLConnection.connect();
                    contentLength = httpURLConnection.getContentLength();
                    str2 = "otapackage";
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        if (contentLength < 0) {
                                            try {
                                                StringBuilder sb7 = new StringBuilder();
                                                str = str3;
                                                try {
                                                    sb7.append(" leftLength < 0: file length:");
                                                    str4 = str4;
                                                    try {
                                                        sb7.append(file2.length());
                                                        sb7.append(" download size is:");
                                                        sb7.append(j18);
                                                        l.c("EnterpriseDownloadTask", sb7.toString());
                                                        if (j17 != j18 && file2.length() == j18) {
                                                            l.c("EnterpriseDownloadTask", " download okay,download successfully");
                                                            String str8 = enterpriseDownloadInfo.f7999a;
                                                            String strSubstring2 = str8.substring(str8.lastIndexOf(46));
                                                            StringBuilder sb8 = new StringBuilder();
                                                            j2 = jMin;
                                                            sb8.append(file2.getParent());
                                                            sb8.append(File.separator);
                                                            sb8.append("otapackage");
                                                            sb8.append(strSubstring2);
                                                            File file3 = new File(sb8.toString());
                                                            l.c("EnterpriseDownloadTask", "Target File:" + file3.getAbsolutePath());
                                                            enterpriseDownloadInfo.f8002f = file3.getAbsolutePath();
                                                            if (file3.exists()) {
                                                                if (file2.renameTo(file3)) {
                                                                    enterpriseDownloadTask$Result2 = EnterpriseDownloadTask$Result.SUCCESS;
                                                                }
                                                            } else if (file3.createNewFile() && file2.renameTo(file3)) {
                                                                enterpriseDownloadTask$Result2 = EnterpriseDownloadTask$Result.SUCCESS;
                                                            }
                                                            l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                            httpURLConnection.disconnect();
                                                            return enterpriseDownloadTask$Result2;
                                                        }
                                                        StringBuilder sb9 = new StringBuilder();
                                                        sb9.append("size =");
                                                        j3 = j17;
                                                        sb9.append(j3);
                                                        sb9.append("; leftLength=");
                                                        sb9.append(contentLength);
                                                        sb9.append("; downloadedSize=");
                                                        sb9.append(j18);
                                                        l.c("EnterpriseDownloadTask", sb9.toString());
                                                        if (j3 >= 2147483647L || contentLength >= 0) {
                                                            j4 = contentLength;
                                                            if (j3 != j4 + j18) {
                                                                l.i("EnterpriseDownloadTask", " download fail,size != leftLength + downloadedSize");
                                                                i15--;
                                                                context = fVar.f8025b;
                                                                if (i15 == 0) {
                                                                    l.i("EnterpriseDownloadTask", "Package changed deleteOTAFile and  deleteItem");
                                                                    sc.a.b(context);
                                                                    oc.a.a(context);
                                                                    enterpriseDownloadTask$Result2 = EnterpriseDownloadTask$Result.FAILED;
                                                                    l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                                    httpURLConnection.disconnect();
                                                                    return enterpriseDownloadTask$Result2;
                                                                }
                                                                if (enterpriseDownloadInfo.c == 0 && enterpriseDownloadInfo.d != j4) {
                                                                    l.i("EnterpriseDownloadTask", "package does not match!! Reset");
                                                                    enterpriseDownloadInfo.d = j4;
                                                                    oc.a.m(context, j4);
                                                                    oc.a.o(context, j4);
                                                                }
                                                                l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                                httpURLConnection.disconnect();
                                                                i14 = i14;
                                                                str3 = str;
                                                                str4 = str4;
                                                            }
                                                        } else {
                                                            l.i("EnterpriseDownloadTask", "the left size of package bigger than 2G, skip leftLength check");
                                                        }
                                                        randomAccessFile = new RandomAccessFile(file2, "rws");
                                                        l.c("EnterpriseDownloadTask", "RandomAccessFile mode remove d, modified to rws");
                                                        randomAccessFile.setLength(j3);
                                                        long j110 = j18;
                                                        long j23 = j2;
                                                        randomAccessFile.seek(j23);
                                                        inputStream = httpURLConnection.getInputStream();
                                                        bArr = new byte[4096];
                                                        l.g("EnterpriseDownloadTask", "before while");
                                                        j10 = 0;
                                                        i9 = 0;
                                                        j11 = j23;
                                                        j12 = j110;
                                                        while (true) {
                                                            try {
                                                                if (!Thread.currentThread().isInterrupted()) {
                                                                    i10 = i9;
                                                                    if (fVar.f8024a && !fVar.f8026e && !fVar.f8027f) {
                                                                        z10 = true;
                                                                    }
                                                                    if (z10) {
                                                                        str2 = str2;
                                                                        i11 = 46;
                                                                        i12 = i10;
                                                                        break;
                                                                    }
                                                                    str2 = str2;
                                                                    try {
                                                                        i9 = inputStream.read(bArr, 0, 4096);
                                                                        if (i9 != -1) {
                                                                            i11 = 46;
                                                                            i12 = i9;
                                                                            break;
                                                                        }
                                                                        randomAccessFile.write(bArr, 0, i9);
                                                                        long j24 = i9;
                                                                        j14 = j3;
                                                                        j11 += j24;
                                                                        j15 = j10 + j24;
                                                                        try {
                                                                            enterpriseDownloadInfo.f8001e = 2;
                                                                            bArr = bArr;
                                                                            randomAccessFile = randomAccessFile;
                                                                            i15 = i15;
                                                                            httpURLConnection = httpURLConnection;
                                                                            inputStream = inputStream;
                                                                            if (j15 < j14 * 0.005d || j15 >= 1048576) {
                                                                                try {
                                                                                    try {
                                                                                        if (Thread.currentThread().isInterrupted()) {
                                                                                            fVar = this;
                                                                                            try {
                                                                                                if (fVar.f8024a && !fVar.f8026e && !fVar.f8027f) {
                                                                                                    z11 = true;
                                                                                                }
                                                                                                if (z11) {
                                                                                                    try {
                                                                                                        enterpriseDownloadInfo.c = j11;
                                                                                                        fVar.c.onDownloadUpdated(enterpriseDownloadInfo);
                                                                                                        j15 = j16;
                                                                                                    } catch (Throwable th2) {
                                                                                                        th = th2;
                                                                                                        str = str;
                                                                                                        str4 = str4;
                                                                                                        randomAccessFile2 = randomAccessFile;
                                                                                                        l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                                                                        if (randomAccessFile2 != null) {
                                                                                                            try {
                                                                                                                randomAccessFile2.close();
                                                                                                            } catch (IOException e11) {
                                                                                                                dc.a.n(e11, new StringBuilder(str4), "EnterpriseDownloadTask");
                                                                                                            }
                                                                                                        }
                                                                                                        if (inputStream != null) {
                                                                                                            try {
                                                                                                                inputStream.close();
                                                                                                            } catch (IOException e12) {
                                                                                                                dc.a.n(e12, new StringBuilder(str), "EnterpriseDownloadTask");
                                                                                                            }
                                                                                                        }
                                                                                                        httpURLConnection.disconnect();
                                                                                                        throw th;
                                                                                                    }
                                                                                                }
                                                                                            } catch (Exception e13) {
                                                                                                e = e13;
                                                                                                str = str;
                                                                                                str4 = str4;
                                                                                                i15 = i15;
                                                                                                randomAccessFile2 = randomAccessFile;
                                                                                                l.c("EnterpriseDownloadTask", " download exception " + e.toString());
                                                                                                iB = b();
                                                                                                if (iB != 0) {
                                                                                                    i15--;
                                                                                                    if (i15 == 0) {
                                                                                                        l.d("EnterpriseDownloadTask", "netWaitType=" + iB);
                                                                                                        if (iB == 1) {
                                                                                                            enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.PAUSED_WAIT_WIFI;
                                                                                                            l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                                                                            if (randomAccessFile2 != null) {
                                                                                                                try {
                                                                                                                    randomAccessFile2.close();
                                                                                                                } catch (IOException e14) {
                                                                                                                    dc.a.n(e14, new StringBuilder(str4), "EnterpriseDownloadTask");
                                                                                                                }
                                                                                                            }
                                                                                                            if (inputStream != null) {
                                                                                                                try {
                                                                                                                    inputStream.close();
                                                                                                                } catch (IOException e15) {
                                                                                                                    iOException = e15;
                                                                                                                    sb2 = new StringBuilder(str);
                                                                                                                    dc.a.n(iOException, sb2, "EnterpriseDownloadTask");
                                                                                                                }
                                                                                                            }
                                                                                                        } else {
                                                                                                            enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.PAUSED_WAIT_NETWORK;
                                                                                                            l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                                                                            if (randomAccessFile2 != null) {
                                                                                                                try {
                                                                                                                    randomAccessFile2.close();
                                                                                                                } catch (IOException e16) {
                                                                                                                    dc.a.n(e16, new StringBuilder(str4), "EnterpriseDownloadTask");
                                                                                                                }
                                                                                                            }
                                                                                                            if (inputStream != null) {
                                                                                                                try {
                                                                                                                    inputStream.close();
                                                                                                                } catch (IOException e17) {
                                                                                                                    iOException = e17;
                                                                                                                    sb2 = new StringBuilder(str);
                                                                                                                    dc.a.n(iOException, sb2, "EnterpriseDownloadTask");
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    } else {
                                                                                                        l.c("EnterpriseDownloadTask", "try other times!");
                                                                                                        Thread.sleep(1000L);
                                                                                                        l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                                                                        if (randomAccessFile2 != null) {
                                                                                                            try {
                                                                                                                randomAccessFile2.close();
                                                                                                            } catch (IOException e18) {
                                                                                                                dc.a.n(e18, new StringBuilder(str4), "EnterpriseDownloadTask");
                                                                                                            }
                                                                                                        }
                                                                                                        if (inputStream != null) {
                                                                                                            try {
                                                                                                                inputStream.close();
                                                                                                            } catch (IOException e19) {
                                                                                                                dc.a.n(e19, new StringBuilder(str), "EnterpriseDownloadTask");
                                                                                                            }
                                                                                                        }
                                                                                                        httpURLConnection.disconnect();
                                                                                                        fVar = fVar;
                                                                                                        str3 = str;
                                                                                                        i14 = i14;
                                                                                                    }
                                                                                                } else {
                                                                                                    i14--;
                                                                                                    if (i14 == 0) {
                                                                                                        l.c("EnterpriseDownloadTask", "network connected but download exception, do not retry anymore");
                                                                                                        enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.PAUSED_NETWORK_ERR;
                                                                                                        l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                                                                        if (randomAccessFile2 != null) {
                                                                                                            try {
                                                                                                                randomAccessFile2.close();
                                                                                                            } catch (IOException e20) {
                                                                                                                dc.a.n(e20, new StringBuilder(str4), "EnterpriseDownloadTask");
                                                                                                            }
                                                                                                        }
                                                                                                        if (inputStream != null) {
                                                                                                            try {
                                                                                                                inputStream.close();
                                                                                                            } catch (IOException e21) {
                                                                                                                iOException = e21;
                                                                                                                sb2 = new StringBuilder(str);
                                                                                                                dc.a.n(iOException, sb2, "EnterpriseDownloadTask");
                                                                                                            }
                                                                                                        }
                                                                                                    } else {
                                                                                                        l.c("EnterpriseDownloadTask", "network connected but download exception, retry in 5s, numConnectRetry=" + i14);
                                                                                                        Thread.sleep(5000L);
                                                                                                        l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                                                                        if (randomAccessFile2 != null) {
                                                                                                            try {
                                                                                                                randomAccessFile2.close();
                                                                                                            } catch (IOException e22) {
                                                                                                                dc.a.n(e22, new StringBuilder(str4), "EnterpriseDownloadTask");
                                                                                                            }
                                                                                                        }
                                                                                                        if (inputStream != null) {
                                                                                                            try {
                                                                                                                inputStream.close();
                                                                                                            } catch (IOException e23) {
                                                                                                                dc.a.n(e23, new StringBuilder(str), "EnterpriseDownloadTask");
                                                                                                            }
                                                                                                        }
                                                                                                        httpURLConnection.disconnect();
                                                                                                        fVar = fVar;
                                                                                                        str3 = str;
                                                                                                    }
                                                                                                }
                                                                                                httpURLConnection.disconnect();
                                                                                                return enterpriseDownloadTask$Result;
                                                                                            }
                                                                                        } else {
                                                                                            fVar = this;
                                                                                        }
                                                                                        z11 = false;
                                                                                        if (z11) {
                                                                                            enterpriseDownloadInfo.c = j11;
                                                                                            fVar.c.onDownloadUpdated(enterpriseDownloadInfo);
                                                                                            j15 = j16;
                                                                                        }
                                                                                    } catch (Throwable th3) {
                                                                                        th = th3;
                                                                                        str = str;
                                                                                        str4 = str4;
                                                                                        th = th;
                                                                                        randomAccessFile2 = randomAccessFile;
                                                                                        l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                                                        if (randomAccessFile2 != null) {
                                                                                            randomAccessFile2.close();
                                                                                        }
                                                                                        if (inputStream != null) {
                                                                                            inputStream.close();
                                                                                        }
                                                                                        httpURLConnection.disconnect();
                                                                                        throw th;
                                                                                    }
                                                                                } catch (Exception e24) {
                                                                                    e = e24;
                                                                                    fVar = this;
                                                                                }
                                                                            } else {
                                                                                fVar = this;
                                                                            }
                                                                            try {
                                                                                try {
                                                                                    if (file2.exists()) {
                                                                                        enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.FAILED_FILE_DELETE;
                                                                                        l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                                                        try {
                                                                                            randomAccessFile.close();
                                                                                        } catch (IOException e25) {
                                                                                            dc.a.n(e25, new StringBuilder(str4), "EnterpriseDownloadTask");
                                                                                        }
                                                                                        try {
                                                                                            inputStream.close();
                                                                                        } catch (IOException e26) {
                                                                                            iOException = e26;
                                                                                            sb2 = new StringBuilder(str);
                                                                                            dc.a.n(iOException, sb2, "EnterpriseDownloadTask");
                                                                                        }
                                                                                    } else {
                                                                                        str = str;
                                                                                        str4 = str4;
                                                                                        try {
                                                                                            try {
                                                                                                iB2 = b();
                                                                                                if (iB2 != 0) {
                                                                                                    i13 = i15 - 1;
                                                                                                    if (i13 != 0) {
                                                                                                        try {
                                                                                                            l.c("EnterpriseDownloadTask", "network disconnected");
                                                                                                            Thread.sleep(1000L);
                                                                                                            j10 = j15;
                                                                                                            i15 = i13;
                                                                                                        } catch (Exception e27) {
                                                                                                            e = e27;
                                                                                                            i15 = i13;
                                                                                                        }
                                                                                                    } else if (iB2 == 1) {
                                                                                                        enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.PAUSED_WAIT_WIFI;
                                                                                                        l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                                                                        try {
                                                                                                            randomAccessFile.close();
                                                                                                        } catch (IOException e28) {
                                                                                                            dc.a.n(e28, new StringBuilder(str4), "EnterpriseDownloadTask");
                                                                                                        }
                                                                                                        try {
                                                                                                            inputStream.close();
                                                                                                        } catch (IOException e29) {
                                                                                                            iOException = e29;
                                                                                                            sb2 = new StringBuilder(str);
                                                                                                            dc.a.n(iOException, sb2, "EnterpriseDownloadTask");
                                                                                                        }
                                                                                                    } else {
                                                                                                        enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.PAUSED_WAIT_NETWORK;
                                                                                                        l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                                                                        try {
                                                                                                            randomAccessFile.close();
                                                                                                        } catch (IOException e30) {
                                                                                                            dc.a.n(e30, new StringBuilder(str4), "EnterpriseDownloadTask");
                                                                                                        }
                                                                                                        try {
                                                                                                            inputStream.close();
                                                                                                        } catch (IOException e31) {
                                                                                                            iOException = e31;
                                                                                                            sb2 = new StringBuilder(str);
                                                                                                            dc.a.n(iOException, sb2, "EnterpriseDownloadTask");
                                                                                                        }
                                                                                                    }
                                                                                                } else {
                                                                                                    i15 = i15;
                                                                                                    j10 = j15;
                                                                                                }
                                                                                                j3 = j14;
                                                                                                j12 = j11;
                                                                                            } catch (Throwable th4) {
                                                                                                th = th4;
                                                                                                th = th;
                                                                                                randomAccessFile2 = randomAccessFile;
                                                                                                l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                                                                if (randomAccessFile2 != null) {
                                                                                                    randomAccessFile2.close();
                                                                                                }
                                                                                                if (inputStream != null) {
                                                                                                    inputStream.close();
                                                                                                }
                                                                                                httpURLConnection.disconnect();
                                                                                                throw th;
                                                                                            }
                                                                                        } catch (Exception e32) {
                                                                                            e = e32;
                                                                                            i15 = i15;
                                                                                        }
                                                                                    }
                                                                                } catch (Exception e33) {
                                                                                    e = e33;
                                                                                    str = str;
                                                                                    str4 = str4;
                                                                                    i15 = i15;
                                                                                }
                                                                            } catch (Throwable th5) {
                                                                                th = th5;
                                                                                str = str;
                                                                                str4 = str4;
                                                                                th = th;
                                                                                randomAccessFile2 = randomAccessFile;
                                                                                l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                                                if (randomAccessFile2 != null) {
                                                                                    randomAccessFile2.close();
                                                                                }
                                                                                if (inputStream != null) {
                                                                                    inputStream.close();
                                                                                }
                                                                                httpURLConnection.disconnect();
                                                                                throw th;
                                                                            }
                                                                        } catch (Exception e34) {
                                                                            e = e34;
                                                                            randomAccessFile = randomAccessFile;
                                                                            inputStream = inputStream;
                                                                            httpURLConnection = httpURLConnection;
                                                                            str = str;
                                                                            str4 = str4;
                                                                            fVar = this;
                                                                        }
                                                                    } catch (Exception e35) {
                                                                        e = e35;
                                                                        randomAccessFile = randomAccessFile;
                                                                        inputStream = inputStream;
                                                                        httpURLConnection = httpURLConnection;
                                                                        str = str;
                                                                        str4 = str4;
                                                                        fVar = fVar;
                                                                    }
                                                                    e = e32;
                                                                    i15 = i15;
                                                                    randomAccessFile2 = randomAccessFile;
                                                                    try {
                                                                        l.c("EnterpriseDownloadTask", " download exception " + e.toString());
                                                                        iB = b();
                                                                        if (iB != 0) {
                                                                            i15--;
                                                                            if (i15 == 0) {
                                                                                l.d("EnterpriseDownloadTask", "netWaitType=" + iB);
                                                                                if (iB == 1) {
                                                                                    enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.PAUSED_WAIT_WIFI;
                                                                                    l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                                                    if (randomAccessFile2 != null) {
                                                                                        randomAccessFile2.close();
                                                                                    }
                                                                                    if (inputStream != null) {
                                                                                        inputStream.close();
                                                                                    }
                                                                                } else {
                                                                                    enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.PAUSED_WAIT_NETWORK;
                                                                                    l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                                                    if (randomAccessFile2 != null) {
                                                                                        randomAccessFile2.close();
                                                                                    }
                                                                                    if (inputStream != null) {
                                                                                        inputStream.close();
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                l.c("EnterpriseDownloadTask", "try other times!");
                                                                                Thread.sleep(1000L);
                                                                                l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                                                if (randomAccessFile2 != null) {
                                                                                    randomAccessFile2.close();
                                                                                }
                                                                                if (inputStream != null) {
                                                                                    inputStream.close();
                                                                                }
                                                                                httpURLConnection.disconnect();
                                                                                fVar = fVar;
                                                                                str3 = str;
                                                                                i14 = i14;
                                                                            }
                                                                        } else {
                                                                            i14--;
                                                                            if (i14 == 0) {
                                                                                l.c("EnterpriseDownloadTask", "network connected but download exception, do not retry anymore");
                                                                                enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.PAUSED_NETWORK_ERR;
                                                                                l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                                                if (randomAccessFile2 != null) {
                                                                                    randomAccessFile2.close();
                                                                                }
                                                                                if (inputStream != null) {
                                                                                    inputStream.close();
                                                                                }
                                                                            } else {
                                                                                l.c("EnterpriseDownloadTask", "network connected but download exception, retry in 5s, numConnectRetry=" + i14);
                                                                                Thread.sleep(5000L);
                                                                                l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                                                if (randomAccessFile2 != null) {
                                                                                    randomAccessFile2.close();
                                                                                }
                                                                                if (inputStream != null) {
                                                                                    inputStream.close();
                                                                                }
                                                                                httpURLConnection.disconnect();
                                                                                fVar = fVar;
                                                                                str3 = str;
                                                                            }
                                                                        }
                                                                    } catch (Throwable th6) {
                                                                        th = th6;
                                                                        l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                                        if (randomAccessFile2 != null) {
                                                                            randomAccessFile2.close();
                                                                        }
                                                                        if (inputStream != null) {
                                                                            inputStream.close();
                                                                        }
                                                                        httpURLConnection.disconnect();
                                                                        throw th;
                                                                    }
                                                                } else {
                                                                    i10 = i9;
                                                                }
                                                                z10 = false;
                                                                if (z10) {
                                                                    str2 = str2;
                                                                    i11 = 46;
                                                                    i12 = i10;
                                                                    break;
                                                                }
                                                                str2 = str2;
                                                                i9 = inputStream.read(bArr, 0, 4096);
                                                                if (i9 != -1) {
                                                                    i11 = 46;
                                                                    i12 = i9;
                                                                    break;
                                                                }
                                                                randomAccessFile.write(bArr, 0, i9);
                                                                long j25 = i9;
                                                                j14 = j3;
                                                                j11 += j25;
                                                                j15 = j10 + j25;
                                                                enterpriseDownloadInfo.f8001e = 2;
                                                                bArr = bArr;
                                                                randomAccessFile = randomAccessFile;
                                                                i15 = i15;
                                                                httpURLConnection = httpURLConnection;
                                                                inputStream = inputStream;
                                                                if (j15 < j14 * 0.005d) {
                                                                    if (Thread.currentThread().isInterrupted()) {
                                                                        fVar = this;
                                                                        if (fVar.f8024a) {
                                                                        }
                                                                        if (z11) {
                                                                            enterpriseDownloadInfo.c = j11;
                                                                            fVar.c.onDownloadUpdated(enterpriseDownloadInfo);
                                                                            j15 = j16;
                                                                        }
                                                                        if (file2.exists()) {
                                                                            enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.FAILED_FILE_DELETE;
                                                                            l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                                            randomAccessFile.close();
                                                                            inputStream.close();
                                                                        } else {
                                                                            str = str;
                                                                            str4 = str4;
                                                                            iB2 = b();
                                                                            if (iB2 != 0) {
                                                                                i13 = i15 - 1;
                                                                                if (i13 != 0) {
                                                                                    l.c("EnterpriseDownloadTask", "network disconnected");
                                                                                    Thread.sleep(1000L);
                                                                                    j10 = j15;
                                                                                    i15 = i13;
                                                                                } else if (iB2 == 1) {
                                                                                    enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.PAUSED_WAIT_WIFI;
                                                                                    l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                                                    randomAccessFile.close();
                                                                                    inputStream.close();
                                                                                } else {
                                                                                    enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.PAUSED_WAIT_NETWORK;
                                                                                    l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                                                    randomAccessFile.close();
                                                                                    inputStream.close();
                                                                                }
                                                                            } else {
                                                                                i15 = i15;
                                                                                j10 = j15;
                                                                            }
                                                                            j3 = j14;
                                                                            j12 = j11;
                                                                        }
                                                                    } else {
                                                                        fVar = this;
                                                                    }
                                                                    z11 = false;
                                                                    if (z11) {
                                                                        enterpriseDownloadInfo.c = j11;
                                                                        fVar.c.onDownloadUpdated(enterpriseDownloadInfo);
                                                                        j15 = j16;
                                                                    }
                                                                    if (file2.exists()) {
                                                                        enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.FAILED_FILE_DELETE;
                                                                        l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                                        randomAccessFile.close();
                                                                        inputStream.close();
                                                                    } else {
                                                                        str = str;
                                                                        str4 = str4;
                                                                        iB2 = b();
                                                                        if (iB2 != 0) {
                                                                            i13 = i15 - 1;
                                                                            if (i13 != 0) {
                                                                                l.c("EnterpriseDownloadTask", "network disconnected");
                                                                                Thread.sleep(1000L);
                                                                                j10 = j15;
                                                                                i15 = i13;
                                                                            } else if (iB2 == 1) {
                                                                                enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.PAUSED_WAIT_WIFI;
                                                                                l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                                                randomAccessFile.close();
                                                                                inputStream.close();
                                                                            } else {
                                                                                enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.PAUSED_WAIT_NETWORK;
                                                                                l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                                                randomAccessFile.close();
                                                                                inputStream.close();
                                                                            }
                                                                        } else {
                                                                            i15 = i15;
                                                                            j10 = j15;
                                                                        }
                                                                        j3 = j14;
                                                                        j12 = j11;
                                                                    }
                                                                } else {
                                                                    if (Thread.currentThread().isInterrupted()) {
                                                                        fVar = this;
                                                                        if (fVar.f8024a) {
                                                                        }
                                                                        if (z11) {
                                                                            enterpriseDownloadInfo.c = j11;
                                                                            fVar.c.onDownloadUpdated(enterpriseDownloadInfo);
                                                                            j15 = j16;
                                                                        }
                                                                        if (file2.exists()) {
                                                                            enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.FAILED_FILE_DELETE;
                                                                            l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                                            randomAccessFile.close();
                                                                            inputStream.close();
                                                                        } else {
                                                                            str = str;
                                                                            str4 = str4;
                                                                            iB2 = b();
                                                                            if (iB2 != 0) {
                                                                                i13 = i15 - 1;
                                                                                if (i13 != 0) {
                                                                                    l.c("EnterpriseDownloadTask", "network disconnected");
                                                                                    Thread.sleep(1000L);
                                                                                    j10 = j15;
                                                                                    i15 = i13;
                                                                                } else if (iB2 == 1) {
                                                                                    enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.PAUSED_WAIT_WIFI;
                                                                                    l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                                                    randomAccessFile.close();
                                                                                    inputStream.close();
                                                                                } else {
                                                                                    enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.PAUSED_WAIT_NETWORK;
                                                                                    l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                                                    randomAccessFile.close();
                                                                                    inputStream.close();
                                                                                }
                                                                            } else {
                                                                                i15 = i15;
                                                                                j10 = j15;
                                                                            }
                                                                            j3 = j14;
                                                                            j12 = j11;
                                                                        }
                                                                    } else {
                                                                        fVar = this;
                                                                    }
                                                                    z11 = false;
                                                                    if (z11) {
                                                                        enterpriseDownloadInfo.c = j11;
                                                                        fVar.c.onDownloadUpdated(enterpriseDownloadInfo);
                                                                        j15 = j16;
                                                                    }
                                                                    if (file2.exists()) {
                                                                        enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.FAILED_FILE_DELETE;
                                                                        l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                                        randomAccessFile.close();
                                                                        inputStream.close();
                                                                    } else {
                                                                        str = str;
                                                                        str4 = str4;
                                                                        iB2 = b();
                                                                        if (iB2 != 0) {
                                                                            i13 = i15 - 1;
                                                                            if (i13 != 0) {
                                                                                l.c("EnterpriseDownloadTask", "network disconnected");
                                                                                Thread.sleep(1000L);
                                                                                j10 = j15;
                                                                                i15 = i13;
                                                                            } else if (iB2 == 1) {
                                                                                enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.PAUSED_WAIT_WIFI;
                                                                                l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                                                randomAccessFile.close();
                                                                                inputStream.close();
                                                                            } else {
                                                                                enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.PAUSED_WAIT_NETWORK;
                                                                                l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                                                randomAccessFile.close();
                                                                                inputStream.close();
                                                                            }
                                                                        } else {
                                                                            i15 = i15;
                                                                            j10 = j15;
                                                                        }
                                                                        j3 = j14;
                                                                        j12 = j11;
                                                                    }
                                                                }
                                                                e = e32;
                                                                i15 = i15;
                                                                randomAccessFile2 = randomAccessFile;
                                                                l.c("EnterpriseDownloadTask", " download exception " + e.toString());
                                                                iB = b();
                                                                if (iB != 0) {
                                                                    i15--;
                                                                    if (i15 == 0) {
                                                                        l.d("EnterpriseDownloadTask", "netWaitType=" + iB);
                                                                        if (iB == 1) {
                                                                            enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.PAUSED_WAIT_WIFI;
                                                                            l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                                            if (randomAccessFile2 != null) {
                                                                                randomAccessFile2.close();
                                                                            }
                                                                            if (inputStream != null) {
                                                                                inputStream.close();
                                                                            }
                                                                        } else {
                                                                            enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.PAUSED_WAIT_NETWORK;
                                                                            l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                                            if (randomAccessFile2 != null) {
                                                                                randomAccessFile2.close();
                                                                            }
                                                                            if (inputStream != null) {
                                                                                inputStream.close();
                                                                            }
                                                                        }
                                                                    } else {
                                                                        l.c("EnterpriseDownloadTask", "try other times!");
                                                                        Thread.sleep(1000L);
                                                                        l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                                        if (randomAccessFile2 != null) {
                                                                            randomAccessFile2.close();
                                                                        }
                                                                        if (inputStream != null) {
                                                                            inputStream.close();
                                                                        }
                                                                        httpURLConnection.disconnect();
                                                                        fVar = fVar;
                                                                        str3 = str;
                                                                        i14 = i14;
                                                                    }
                                                                } else {
                                                                    i14--;
                                                                    if (i14 == 0) {
                                                                        l.c("EnterpriseDownloadTask", "network connected but download exception, do not retry anymore");
                                                                        enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.PAUSED_NETWORK_ERR;
                                                                        l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                                        if (randomAccessFile2 != null) {
                                                                            randomAccessFile2.close();
                                                                        }
                                                                        if (inputStream != null) {
                                                                            inputStream.close();
                                                                        }
                                                                    } else {
                                                                        l.c("EnterpriseDownloadTask", "network connected but download exception, retry in 5s, numConnectRetry=" + i14);
                                                                        Thread.sleep(5000L);
                                                                        l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                                        if (randomAccessFile2 != null) {
                                                                            randomAccessFile2.close();
                                                                        }
                                                                        if (inputStream != null) {
                                                                            inputStream.close();
                                                                        }
                                                                        httpURLConnection.disconnect();
                                                                        fVar = fVar;
                                                                        str3 = str;
                                                                    }
                                                                }
                                                            } catch (Exception e36) {
                                                                e = e36;
                                                                randomAccessFile = randomAccessFile;
                                                                inputStream = inputStream;
                                                                i15 = i15;
                                                                httpURLConnection = httpURLConnection;
                                                                str = str;
                                                                str4 = str4;
                                                                fVar = fVar;
                                                            } catch (Throwable th7) {
                                                                th = th7;
                                                                randomAccessFile = randomAccessFile;
                                                                inputStream = inputStream;
                                                                httpURLConnection = httpURLConnection;
                                                            }
                                                        }
                                                        l.g("EnterpriseDownloadTask", "run out of  while readed = [" + i12 + "]");
                                                        l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                        randomAccessFile.close();
                                                        if (inputStream != 0) {
                                                            try {
                                                                inputStream.close();
                                                            } catch (IOException e37) {
                                                                dc.a.n(e37, new StringBuilder(str), "EnterpriseDownloadTask");
                                                            }
                                                        }
                                                        httpURLConnection.disconnect();
                                                        l.c("EnterpriseDownloadTask", "mCancled=" + fVar.f8024a + ", mPaused=" + fVar.f8026e + ", mAutoJobPaused " + fVar.f8027f);
                                                        if (fVar.f8024a) {
                                                            return EnterpriseDownloadTask$Result.CANCELED;
                                                        }
                                                        if (fVar.f8026e) {
                                                            return EnterpriseDownloadTask$Result.PAUSED_MANUAL;
                                                        }
                                                        if (fVar.f8027f) {
                                                            l.c("EnterpriseDownloadTask", "Auto job pause!");
                                                            return EnterpriseDownloadTask$Result.PAUSED_AUTO_JOB;
                                                        }
                                                        j13 = j12;
                                                        enterpriseDownloadInfo.c = j13;
                                                        if (j3 == j13 && file2.length() == j13) {
                                                            l.c("EnterpriseDownloadTask", " download okay,download successfully ,downloadedSize = " + j13);
                                                            String str9 = enterpriseDownloadInfo.f7999a;
                                                            String strSubstring3 = str9.substring(str9.lastIndexOf(i11));
                                                            StringBuilder sb10 = new StringBuilder();
                                                            sb10.append(file2.getParent());
                                                            file = new File(androidx.view.e.q(sb10, File.separator, str2, strSubstring3));
                                                            l.c("EnterpriseDownloadTask", " to file is:" + file.getAbsolutePath());
                                                            enterpriseDownloadInfo.f8002f = file.getAbsolutePath();
                                                            if (file.exists()) {
                                                                l.c("EnterpriseDownloadTask", " toFile exist");
                                                                if (file2.renameTo(file)) {
                                                                    l.c("EnterpriseDownloadTask", " rename ok ");
                                                                    return EnterpriseDownloadTask$Result.SUCCESS;
                                                                }
                                                            } else if (file.createNewFile() && file2.renameTo(file)) {
                                                                l.c("EnterpriseDownloadTask", " create and rename ok");
                                                                return EnterpriseDownloadTask$Result.SUCCESS;
                                                            }
                                                        }
                                                        return EnterpriseDownloadTask$Result.FAILED;
                                                    } catch (Exception e38) {
                                                        e = e38;
                                                        fVar = fVar;
                                                        httpURLConnection = httpURLConnection;
                                                        inputStream = null;
                                                        str = str;
                                                        str4 = str4;
                                                    } catch (Throwable th8) {
                                                        th = th8;
                                                        httpURLConnection = httpURLConnection;
                                                        inputStream = null;
                                                        str = str;
                                                        str4 = str4;
                                                        l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                        if (randomAccessFile2 != null) {
                                                            randomAccessFile2.close();
                                                        }
                                                        if (inputStream != null) {
                                                            inputStream.close();
                                                        }
                                                        httpURLConnection.disconnect();
                                                        throw th;
                                                    }
                                                } catch (Exception e39) {
                                                    e = e39;
                                                    fVar = fVar;
                                                    httpURLConnection = httpURLConnection;
                                                    inputStream = null;
                                                    str = str;
                                                } catch (Throwable th9) {
                                                    th = th9;
                                                    th = th;
                                                    httpURLConnection = httpURLConnection;
                                                    inputStream = null;
                                                    str = str;
                                                    l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                    if (randomAccessFile2 != null) {
                                                        randomAccessFile2.close();
                                                    }
                                                    if (inputStream != null) {
                                                        inputStream.close();
                                                    }
                                                    httpURLConnection.disconnect();
                                                    throw th;
                                                }
                                            } catch (Exception e40) {
                                                e = e40;
                                                str = str3;
                                            } catch (Throwable th10) {
                                                th = th10;
                                                str = str3;
                                            }
                                        } else {
                                            str = str3;
                                            str4 = str4;
                                        }
                                        randomAccessFile.close();
                                    } catch (IOException e41) {
                                        dc.a.n(e41, new StringBuilder(str4), "EnterpriseDownloadTask");
                                    }
                                    bArr = new byte[4096];
                                    l.g("EnterpriseDownloadTask", "before while");
                                    j10 = 0;
                                    i9 = 0;
                                    j11 = j23;
                                    j12 = j110;
                                    while (true) {
                                        if (!Thread.currentThread().isInterrupted()) {
                                            i10 = i9;
                                            if (fVar.f8024a) {
                                            }
                                            if (z10) {
                                                str2 = str2;
                                                i11 = 46;
                                                i12 = i10;
                                                break;
                                            }
                                            str2 = str2;
                                            i9 = inputStream.read(bArr, 0, 4096);
                                            if (i9 != -1) {
                                                i11 = 46;
                                                i12 = i9;
                                                break;
                                            }
                                            randomAccessFile.write(bArr, 0, i9);
                                            long j26 = i9;
                                            j14 = j3;
                                            j11 += j26;
                                            j15 = j10 + j26;
                                            enterpriseDownloadInfo.f8001e = 2;
                                            bArr = bArr;
                                            randomAccessFile = randomAccessFile;
                                            i15 = i15;
                                            httpURLConnection = httpURLConnection;
                                            inputStream = inputStream;
                                            if (j15 < j14 * 0.005d) {
                                                if (Thread.currentThread().isInterrupted()) {
                                                    fVar = this;
                                                    if (fVar.f8024a) {
                                                    }
                                                    if (z11) {
                                                        enterpriseDownloadInfo.c = j11;
                                                        fVar.c.onDownloadUpdated(enterpriseDownloadInfo);
                                                        j15 = j16;
                                                    }
                                                    if (file2.exists()) {
                                                        enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.FAILED_FILE_DELETE;
                                                        l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                        randomAccessFile.close();
                                                        inputStream.close();
                                                    } else {
                                                        str = str;
                                                        str4 = str4;
                                                        iB2 = b();
                                                        if (iB2 != 0) {
                                                            i13 = i15 - 1;
                                                            if (i13 != 0) {
                                                                l.c("EnterpriseDownloadTask", "network disconnected");
                                                                Thread.sleep(1000L);
                                                                j10 = j15;
                                                                i15 = i13;
                                                            } else if (iB2 == 1) {
                                                                enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.PAUSED_WAIT_WIFI;
                                                                l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                                randomAccessFile.close();
                                                                inputStream.close();
                                                            } else {
                                                                enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.PAUSED_WAIT_NETWORK;
                                                                l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                                randomAccessFile.close();
                                                                inputStream.close();
                                                            }
                                                        } else {
                                                            i15 = i15;
                                                            j10 = j15;
                                                        }
                                                        j3 = j14;
                                                        j12 = j11;
                                                    }
                                                } else {
                                                    fVar = this;
                                                }
                                                z11 = false;
                                                if (z11) {
                                                    enterpriseDownloadInfo.c = j11;
                                                    fVar.c.onDownloadUpdated(enterpriseDownloadInfo);
                                                    j15 = j16;
                                                }
                                                if (file2.exists()) {
                                                    enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.FAILED_FILE_DELETE;
                                                    l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                    randomAccessFile.close();
                                                    inputStream.close();
                                                } else {
                                                    str = str;
                                                    str4 = str4;
                                                    iB2 = b();
                                                    if (iB2 != 0) {
                                                        i13 = i15 - 1;
                                                        if (i13 != 0) {
                                                            l.c("EnterpriseDownloadTask", "network disconnected");
                                                            Thread.sleep(1000L);
                                                            j10 = j15;
                                                            i15 = i13;
                                                        } else if (iB2 == 1) {
                                                            enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.PAUSED_WAIT_WIFI;
                                                            l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                            randomAccessFile.close();
                                                            inputStream.close();
                                                        } else {
                                                            enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.PAUSED_WAIT_NETWORK;
                                                            l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                            randomAccessFile.close();
                                                            inputStream.close();
                                                        }
                                                    } else {
                                                        i15 = i15;
                                                        j10 = j15;
                                                    }
                                                    j3 = j14;
                                                    j12 = j11;
                                                }
                                            } else {
                                                if (Thread.currentThread().isInterrupted()) {
                                                    fVar = this;
                                                    if (fVar.f8024a) {
                                                    }
                                                    if (z11) {
                                                        enterpriseDownloadInfo.c = j11;
                                                        fVar.c.onDownloadUpdated(enterpriseDownloadInfo);
                                                        j15 = j16;
                                                    }
                                                    if (file2.exists()) {
                                                        enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.FAILED_FILE_DELETE;
                                                        l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                        randomAccessFile.close();
                                                        inputStream.close();
                                                    } else {
                                                        str = str;
                                                        str4 = str4;
                                                        iB2 = b();
                                                        if (iB2 != 0) {
                                                            i13 = i15 - 1;
                                                            if (i13 != 0) {
                                                                l.c("EnterpriseDownloadTask", "network disconnected");
                                                                Thread.sleep(1000L);
                                                                j10 = j15;
                                                                i15 = i13;
                                                            } else if (iB2 == 1) {
                                                                enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.PAUSED_WAIT_WIFI;
                                                                l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                                randomAccessFile.close();
                                                                inputStream.close();
                                                            } else {
                                                                enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.PAUSED_WAIT_NETWORK;
                                                                l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                                randomAccessFile.close();
                                                                inputStream.close();
                                                            }
                                                        } else {
                                                            i15 = i15;
                                                            j10 = j15;
                                                        }
                                                        j3 = j14;
                                                        j12 = j11;
                                                    }
                                                } else {
                                                    fVar = this;
                                                }
                                                z11 = false;
                                                if (z11) {
                                                    enterpriseDownloadInfo.c = j11;
                                                    fVar.c.onDownloadUpdated(enterpriseDownloadInfo);
                                                    j15 = j16;
                                                }
                                                if (file2.exists()) {
                                                    enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.FAILED_FILE_DELETE;
                                                    l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                    randomAccessFile.close();
                                                    inputStream.close();
                                                } else {
                                                    str = str;
                                                    str4 = str4;
                                                    iB2 = b();
                                                    if (iB2 != 0) {
                                                        i13 = i15 - 1;
                                                        if (i13 != 0) {
                                                            l.c("EnterpriseDownloadTask", "network disconnected");
                                                            Thread.sleep(1000L);
                                                            j10 = j15;
                                                            i15 = i13;
                                                        } else if (iB2 == 1) {
                                                            enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.PAUSED_WAIT_WIFI;
                                                            l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                            randomAccessFile.close();
                                                            inputStream.close();
                                                        } else {
                                                            enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.PAUSED_WAIT_NETWORK;
                                                            l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                            randomAccessFile.close();
                                                            inputStream.close();
                                                        }
                                                    } else {
                                                        i15 = i15;
                                                        j10 = j15;
                                                    }
                                                    j3 = j14;
                                                    j12 = j11;
                                                }
                                            }
                                            e = e32;
                                            i15 = i15;
                                            randomAccessFile2 = randomAccessFile;
                                            l.c("EnterpriseDownloadTask", " download exception " + e.toString());
                                            iB = b();
                                            if (iB != 0) {
                                                i15--;
                                                if (i15 == 0) {
                                                    l.d("EnterpriseDownloadTask", "netWaitType=" + iB);
                                                    if (iB == 1) {
                                                        enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.PAUSED_WAIT_WIFI;
                                                        l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                        if (randomAccessFile2 != null) {
                                                            randomAccessFile2.close();
                                                        }
                                                        if (inputStream != null) {
                                                            inputStream.close();
                                                        }
                                                    } else {
                                                        enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.PAUSED_WAIT_NETWORK;
                                                        l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                        if (randomAccessFile2 != null) {
                                                            randomAccessFile2.close();
                                                        }
                                                        if (inputStream != null) {
                                                            inputStream.close();
                                                        }
                                                    }
                                                } else {
                                                    l.c("EnterpriseDownloadTask", "try other times!");
                                                    Thread.sleep(1000L);
                                                    l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                    if (randomAccessFile2 != null) {
                                                        randomAccessFile2.close();
                                                    }
                                                    if (inputStream != null) {
                                                        inputStream.close();
                                                    }
                                                    httpURLConnection.disconnect();
                                                    fVar = fVar;
                                                    str3 = str;
                                                    i14 = i14;
                                                }
                                            } else {
                                                i14--;
                                                if (i14 == 0) {
                                                    l.c("EnterpriseDownloadTask", "network connected but download exception, do not retry anymore");
                                                    enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.PAUSED_NETWORK_ERR;
                                                    l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                    if (randomAccessFile2 != null) {
                                                        randomAccessFile2.close();
                                                    }
                                                    if (inputStream != null) {
                                                        inputStream.close();
                                                    }
                                                } else {
                                                    l.c("EnterpriseDownloadTask", "network connected but download exception, retry in 5s, numConnectRetry=" + i14);
                                                    Thread.sleep(5000L);
                                                    l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                    if (randomAccessFile2 != null) {
                                                        randomAccessFile2.close();
                                                    }
                                                    if (inputStream != null) {
                                                        inputStream.close();
                                                    }
                                                    httpURLConnection.disconnect();
                                                    fVar = fVar;
                                                    str3 = str;
                                                }
                                            }
                                        } else {
                                            i10 = i9;
                                        }
                                        z10 = false;
                                        if (z10) {
                                            str2 = str2;
                                            i11 = 46;
                                            i12 = i10;
                                            break;
                                        }
                                        str2 = str2;
                                        i9 = inputStream.read(bArr, 0, 4096);
                                        if (i9 != -1) {
                                            i11 = 46;
                                            i12 = i9;
                                            break;
                                        }
                                        randomAccessFile.write(bArr, 0, i9);
                                        long j27 = i9;
                                        j14 = j3;
                                        j11 += j27;
                                        j15 = j10 + j27;
                                        enterpriseDownloadInfo.f8001e = 2;
                                        bArr = bArr;
                                        randomAccessFile = randomAccessFile;
                                        i15 = i15;
                                        httpURLConnection = httpURLConnection;
                                        inputStream = inputStream;
                                        if (j15 < j14 * 0.005d) {
                                            if (Thread.currentThread().isInterrupted()) {
                                                fVar = this;
                                                if (fVar.f8024a) {
                                                }
                                                if (z11) {
                                                    enterpriseDownloadInfo.c = j11;
                                                    fVar.c.onDownloadUpdated(enterpriseDownloadInfo);
                                                    j15 = j16;
                                                }
                                                if (file2.exists()) {
                                                    enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.FAILED_FILE_DELETE;
                                                    l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                    randomAccessFile.close();
                                                    inputStream.close();
                                                } else {
                                                    str = str;
                                                    str4 = str4;
                                                    iB2 = b();
                                                    if (iB2 != 0) {
                                                        i13 = i15 - 1;
                                                        if (i13 != 0) {
                                                            l.c("EnterpriseDownloadTask", "network disconnected");
                                                            Thread.sleep(1000L);
                                                            j10 = j15;
                                                            i15 = i13;
                                                        } else if (iB2 == 1) {
                                                            enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.PAUSED_WAIT_WIFI;
                                                            l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                            randomAccessFile.close();
                                                            inputStream.close();
                                                        } else {
                                                            enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.PAUSED_WAIT_NETWORK;
                                                            l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                            randomAccessFile.close();
                                                            inputStream.close();
                                                        }
                                                    } else {
                                                        i15 = i15;
                                                        j10 = j15;
                                                    }
                                                    j3 = j14;
                                                    j12 = j11;
                                                }
                                            } else {
                                                fVar = this;
                                            }
                                            z11 = false;
                                            if (z11) {
                                                enterpriseDownloadInfo.c = j11;
                                                fVar.c.onDownloadUpdated(enterpriseDownloadInfo);
                                                j15 = j16;
                                            }
                                            if (file2.exists()) {
                                                enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.FAILED_FILE_DELETE;
                                                l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                randomAccessFile.close();
                                                inputStream.close();
                                            } else {
                                                str = str;
                                                str4 = str4;
                                                iB2 = b();
                                                if (iB2 != 0) {
                                                    i13 = i15 - 1;
                                                    if (i13 != 0) {
                                                        l.c("EnterpriseDownloadTask", "network disconnected");
                                                        Thread.sleep(1000L);
                                                        j10 = j15;
                                                        i15 = i13;
                                                    } else if (iB2 == 1) {
                                                        enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.PAUSED_WAIT_WIFI;
                                                        l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                        randomAccessFile.close();
                                                        inputStream.close();
                                                    } else {
                                                        enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.PAUSED_WAIT_NETWORK;
                                                        l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                        randomAccessFile.close();
                                                        inputStream.close();
                                                    }
                                                } else {
                                                    i15 = i15;
                                                    j10 = j15;
                                                }
                                                j3 = j14;
                                                j12 = j11;
                                            }
                                        } else {
                                            if (Thread.currentThread().isInterrupted()) {
                                                fVar = this;
                                                if (fVar.f8024a) {
                                                }
                                                if (z11) {
                                                    enterpriseDownloadInfo.c = j11;
                                                    fVar.c.onDownloadUpdated(enterpriseDownloadInfo);
                                                    j15 = j16;
                                                }
                                                if (file2.exists()) {
                                                    enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.FAILED_FILE_DELETE;
                                                    l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                    randomAccessFile.close();
                                                    inputStream.close();
                                                } else {
                                                    str = str;
                                                    str4 = str4;
                                                    iB2 = b();
                                                    if (iB2 != 0) {
                                                        i13 = i15 - 1;
                                                        if (i13 != 0) {
                                                            l.c("EnterpriseDownloadTask", "network disconnected");
                                                            Thread.sleep(1000L);
                                                            j10 = j15;
                                                            i15 = i13;
                                                        } else if (iB2 == 1) {
                                                            enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.PAUSED_WAIT_WIFI;
                                                            l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                            randomAccessFile.close();
                                                            inputStream.close();
                                                        } else {
                                                            enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.PAUSED_WAIT_NETWORK;
                                                            l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                            randomAccessFile.close();
                                                            inputStream.close();
                                                        }
                                                    } else {
                                                        i15 = i15;
                                                        j10 = j15;
                                                    }
                                                    j3 = j14;
                                                    j12 = j11;
                                                }
                                            } else {
                                                fVar = this;
                                            }
                                            z11 = false;
                                            if (z11) {
                                                enterpriseDownloadInfo.c = j11;
                                                fVar.c.onDownloadUpdated(enterpriseDownloadInfo);
                                                j15 = j16;
                                            }
                                            if (file2.exists()) {
                                                enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.FAILED_FILE_DELETE;
                                                l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                randomAccessFile.close();
                                                inputStream.close();
                                            } else {
                                                str = str;
                                                str4 = str4;
                                                iB2 = b();
                                                if (iB2 != 0) {
                                                    i13 = i15 - 1;
                                                    if (i13 != 0) {
                                                        l.c("EnterpriseDownloadTask", "network disconnected");
                                                        Thread.sleep(1000L);
                                                        j10 = j15;
                                                        i15 = i13;
                                                    } else if (iB2 == 1) {
                                                        enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.PAUSED_WAIT_WIFI;
                                                        l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                        randomAccessFile.close();
                                                        inputStream.close();
                                                    } else {
                                                        enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.PAUSED_WAIT_NETWORK;
                                                        l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                        randomAccessFile.close();
                                                        inputStream.close();
                                                    }
                                                } else {
                                                    i15 = i15;
                                                    j10 = j15;
                                                }
                                                j3 = j14;
                                                j12 = j11;
                                            }
                                        }
                                        e = e32;
                                        i15 = i15;
                                        randomAccessFile2 = randomAccessFile;
                                        l.c("EnterpriseDownloadTask", " download exception " + e.toString());
                                        iB = b();
                                        if (iB != 0) {
                                            i15--;
                                            if (i15 == 0) {
                                                l.d("EnterpriseDownloadTask", "netWaitType=" + iB);
                                                if (iB == 1) {
                                                    enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.PAUSED_WAIT_WIFI;
                                                    l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                    if (randomAccessFile2 != null) {
                                                        randomAccessFile2.close();
                                                    }
                                                    if (inputStream != null) {
                                                        inputStream.close();
                                                    }
                                                } else {
                                                    enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.PAUSED_WAIT_NETWORK;
                                                    l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                    if (randomAccessFile2 != null) {
                                                        randomAccessFile2.close();
                                                    }
                                                    if (inputStream != null) {
                                                        inputStream.close();
                                                    }
                                                }
                                            } else {
                                                l.c("EnterpriseDownloadTask", "try other times!");
                                                Thread.sleep(1000L);
                                                l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                if (randomAccessFile2 != null) {
                                                    randomAccessFile2.close();
                                                }
                                                if (inputStream != null) {
                                                    inputStream.close();
                                                }
                                                httpURLConnection.disconnect();
                                                fVar = fVar;
                                                str3 = str;
                                                i14 = i14;
                                            }
                                        } else {
                                            i14--;
                                            if (i14 == 0) {
                                                l.c("EnterpriseDownloadTask", "network connected but download exception, do not retry anymore");
                                                enterpriseDownloadTask$Result = EnterpriseDownloadTask$Result.PAUSED_NETWORK_ERR;
                                                l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                if (randomAccessFile2 != null) {
                                                    randomAccessFile2.close();
                                                }
                                                if (inputStream != null) {
                                                    inputStream.close();
                                                }
                                            } else {
                                                l.c("EnterpriseDownloadTask", "network connected but download exception, retry in 5s, numConnectRetry=" + i14);
                                                Thread.sleep(5000L);
                                                l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                                if (randomAccessFile2 != null) {
                                                    randomAccessFile2.close();
                                                }
                                                if (inputStream != null) {
                                                    inputStream.close();
                                                }
                                                httpURLConnection.disconnect();
                                                fVar = fVar;
                                                str3 = str;
                                            }
                                        }
                                    }
                                    l.g("EnterpriseDownloadTask", "run out of  while readed = [" + i12 + "]");
                                    l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                    if (inputStream != 0) {
                                        inputStream.close();
                                    }
                                    httpURLConnection.disconnect();
                                    l.c("EnterpriseDownloadTask", "mCancled=" + fVar.f8024a + ", mPaused=" + fVar.f8026e + ", mAutoJobPaused " + fVar.f8027f);
                                    if (fVar.f8024a) {
                                        return EnterpriseDownloadTask$Result.CANCELED;
                                    }
                                    if (fVar.f8026e) {
                                        return EnterpriseDownloadTask$Result.PAUSED_MANUAL;
                                    }
                                    if (fVar.f8027f) {
                                        l.c("EnterpriseDownloadTask", "Auto job pause!");
                                        return EnterpriseDownloadTask$Result.PAUSED_AUTO_JOB;
                                    }
                                    j13 = j12;
                                    enterpriseDownloadInfo.c = j13;
                                    if (j3 == j13) {
                                        l.c("EnterpriseDownloadTask", " download okay,download successfully ,downloadedSize = " + j13);
                                        String str10 = enterpriseDownloadInfo.f7999a;
                                        String strSubstring4 = str10.substring(str10.lastIndexOf(i11));
                                        StringBuilder sb11 = new StringBuilder();
                                        sb11.append(file2.getParent());
                                        file = new File(androidx.view.e.q(sb11, File.separator, str2, strSubstring4));
                                        l.c("EnterpriseDownloadTask", " to file is:" + file.getAbsolutePath());
                                        enterpriseDownloadInfo.f8002f = file.getAbsolutePath();
                                        if (file.exists()) {
                                            l.c("EnterpriseDownloadTask", " toFile exist");
                                            if (file2.renameTo(file)) {
                                                l.c("EnterpriseDownloadTask", " rename ok ");
                                                return EnterpriseDownloadTask$Result.SUCCESS;
                                            }
                                        } else if (file.createNewFile()) {
                                            l.c("EnterpriseDownloadTask", " create and rename ok");
                                            return EnterpriseDownloadTask$Result.SUCCESS;
                                        }
                                    }
                                    return EnterpriseDownloadTask$Result.FAILED;
                                } catch (Throwable th11) {
                                    th = th11;
                                    randomAccessFile = randomAccessFile;
                                    inputStream = inputStream;
                                    httpURLConnection = httpURLConnection;
                                }
                            } catch (Exception e42) {
                                e = e42;
                                randomAccessFile = randomAccessFile;
                                inputStream = inputStream;
                            }
                            l.c("EnterpriseDownloadTask", "RandomAccessFile mode remove d, modified to rws");
                            randomAccessFile.setLength(j3);
                            long j111 = j18;
                            long j28 = j2;
                            randomAccessFile.seek(j28);
                            inputStream = httpURLConnection.getInputStream();
                        } catch (Exception e43) {
                            e = e43;
                            randomAccessFile = randomAccessFile;
                            httpURLConnection = httpURLConnection;
                            str = str;
                            str4 = str4;
                            fVar = fVar;
                            inputStream = null;
                        } catch (Throwable th12) {
                            randomAccessFile = randomAccessFile;
                            httpURLConnection = httpURLConnection;
                            str = str;
                            str4 = str4;
                            th = th12;
                            inputStream = null;
                        }
                        StringBuilder sb12 = new StringBuilder();
                        sb12.append("size =");
                        j3 = j17;
                        sb12.append(j3);
                        sb12.append("; leftLength=");
                        sb12.append(contentLength);
                        sb12.append("; downloadedSize=");
                        sb12.append(j18);
                        l.c("EnterpriseDownloadTask", sb12.toString());
                        if (j3 >= 2147483647L) {
                            j4 = contentLength;
                            if (j3 != j4 + j18) {
                                l.i("EnterpriseDownloadTask", " download fail,size != leftLength + downloadedSize");
                                i15--;
                                context = fVar.f8025b;
                                if (i15 == 0) {
                                    l.i("EnterpriseDownloadTask", "Package changed deleteOTAFile and  deleteItem");
                                    sc.a.b(context);
                                    oc.a.a(context);
                                    enterpriseDownloadTask$Result2 = EnterpriseDownloadTask$Result.FAILED;
                                    l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                    httpURLConnection.disconnect();
                                    return enterpriseDownloadTask$Result2;
                                }
                                if (enterpriseDownloadInfo.c == 0) {
                                    l.i("EnterpriseDownloadTask", "package does not match!! Reset");
                                    enterpriseDownloadInfo.d = j4;
                                    oc.a.m(context, j4);
                                    oc.a.o(context, j4);
                                }
                                l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                httpURLConnection.disconnect();
                                i14 = i14;
                                str3 = str;
                                str4 = str4;
                            }
                        } else {
                            j4 = contentLength;
                            if (j3 != j4 + j18) {
                                l.i("EnterpriseDownloadTask", " download fail,size != leftLength + downloadedSize");
                                i15--;
                                context = fVar.f8025b;
                                if (i15 == 0) {
                                    l.i("EnterpriseDownloadTask", "Package changed deleteOTAFile and  deleteItem");
                                    sc.a.b(context);
                                    oc.a.a(context);
                                    enterpriseDownloadTask$Result2 = EnterpriseDownloadTask$Result.FAILED;
                                    l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                    httpURLConnection.disconnect();
                                    return enterpriseDownloadTask$Result2;
                                }
                                if (enterpriseDownloadInfo.c == 0) {
                                    l.i("EnterpriseDownloadTask", "package does not match!! Reset");
                                    enterpriseDownloadInfo.d = j4;
                                    oc.a.m(context, j4);
                                    oc.a.o(context, j4);
                                }
                                l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                                httpURLConnection.disconnect();
                                i14 = i14;
                                str3 = str;
                                str4 = str4;
                            }
                        }
                        randomAccessFile = new RandomAccessFile(file2, "rws");
                    } catch (Exception e44) {
                        e = e44;
                        str = str;
                        str4 = str4;
                        inputStream = null;
                    } catch (Throwable th13) {
                        th = th13;
                        str = str;
                        str4 = str4;
                        th = th;
                        inputStream = null;
                        l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                        if (randomAccessFile2 != null) {
                            randomAccessFile2.close();
                        }
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        httpURLConnection.disconnect();
                        throw th;
                    }
                    j2 = jMin;
                } catch (Exception e45) {
                    e = e45;
                    str = str3;
                    httpURLConnection = httpURLConnection;
                    inputStream = null;
                    fVar = fVar;
                } catch (Throwable th14) {
                    th = th14;
                    str = str3;
                    httpURLConnection = httpURLConnection;
                    inputStream = null;
                    l.c("EnterpriseDownloadTask", "finally disconnect the connection!");
                    if (randomAccessFile2 != null) {
                        randomAccessFile2.close();
                    }
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    httpURLConnection.disconnect();
                    throw th;
                }
            } catch (Exception e46) {
                e = e46;
                str = str3;
            } catch (Throwable th15) {
                th = th15;
                str = str3;
            }
            httpURLConnection.disconnect();
            return enterpriseDownloadTask$Result;
        }
    }
}
