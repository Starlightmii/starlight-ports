package jc;

import android.content.Context;
import android.text.TextUtils;
import com.allawn.cryptography.entity.ExceptionCode;
import com.oplus.ota.db.PackageListInfo;
import com.oplus.ota.download.DownloadResult;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import n8.l;
import okio.Segment;

/* JADX INFO: loaded from: classes2.dex */
public final class h implements Callable, Runnable {
    public static DownloadResult d = DownloadResult.NONE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f10445a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final PackageListInfo f10446b;
    public final Context c;

    public h(Context context, PackageListInfo packageListInfo) {
        this.f10446b = packageListInfo;
        this.c = context;
    }

    public static boolean c(PackageListInfo packageListInfo) throws Throwable {
        File file = new File(i.d());
        if (!file.exists()) {
            l.d("MetadataDownloadTask", "verifyMetadataFile filePath not exists " + i.d());
            return false;
        }
        byte[] bArr = new byte[Segment.SHARE_MINIMUM];
        FileInputStream fileInputStream = null;
        try {
            try {
                if (file.length() > 2147483647L) {
                    l.d("MetadataDownloadTask", "MetadataFile file bigger than 2G ");
                    return false;
                }
                int length = (int) file.length();
                byte[] bArr2 = new byte[length];
                l.g("MetadataDownloadTask", "verify metadata File length: " + length);
                FileInputStream fileInputStream2 = new FileInputStream(file);
                int i9 = 0;
                while (true) {
                    try {
                        int i10 = fileInputStream2.read(bArr);
                        if (i10 != -1) {
                            l.c("MetadataDownloadTask", "fileInputStream readLength: " + i10);
                            System.arraycopy(bArr, 0, bArr2, i9, i10);
                            i9 += i10;
                        } else {
                            try {
                                break;
                            } catch (IOException e3) {
                                l.d("MetadataDownloadTask", "FileInputStream close IOException: " + e3.getMessage());
                            }
                        }
                    } catch (Exception e10) {
                        e = e10;
                        fileInputStream = fileInputStream2;
                        l.d("MetadataDownloadTask", "verifyMetadataFile Exception: " + e.getMessage());
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (IOException e11) {
                                l.d("MetadataDownloadTask", "FileInputStream close IOException: " + e11.getMessage());
                            }
                        }
                        return false;
                    } catch (Throwable th) {
                        th = th;
                        fileInputStream = fileInputStream2;
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (IOException e12) {
                                l.d("MetadataDownloadTask", "FileInputStream close IOException: " + e12.getMessage());
                            }
                        }
                        throw th;
                    }
                }
                fileInputStream2.close();
                String str = (String) packageListInfo.f7954t.get(0);
                String[] strArrSplit = str.split(":");
                if (strArrSplit.length != 2) {
                    l.d("MetadataDownloadTask", "ota streaming extra params params is error: ".concat(str));
                    return false;
                }
                String str2 = strArrSplit[0];
                String str3 = strArrSplit[1];
                if (!TextUtils.isEmpty(str2) && !str2.equals("metadata_hash")) {
                    l.d("MetadataDownloadTask", "ota streaming extra params params is error: ".concat(str));
                    return false;
                }
                String strW0 = n8.g.w0(bArr2);
                if (!TextUtils.isEmpty(strW0) && !TextUtils.isEmpty(str3) && strW0.equalsIgnoreCase(str3)) {
                    return true;
                }
                l.d("MetadataDownloadTask", "realHash: " + strW0 + ",  metadataHash: " + str3);
                return false;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e13) {
            e = e13;
        }
    }

    /* JADX WARN: Code duplicated, block: B:160:0x02c5 A[Catch: all -> 0x030a, TryCatch #23 {all -> 0x030a, blocks: (B:158:0x02a7, B:160:0x02c5, B:162:0x02ca, B:164:0x02e1, B:180:0x030e, B:194:0x0337, B:208:0x036a), top: B:271:0x02a7 }] */
    /* JADX WARN: Code duplicated, block: B:164:0x02e1 A[Catch: all -> 0x030a, TRY_LEAVE, TryCatch #23 {all -> 0x030a, blocks: (B:158:0x02a7, B:160:0x02c5, B:162:0x02ca, B:164:0x02e1, B:180:0x030e, B:194:0x0337, B:208:0x036a), top: B:271:0x02a7 }] */
    /* JADX WARN: Code duplicated, block: B:180:0x030e A[Catch: all -> 0x030a, TRY_ENTER, TRY_LEAVE, TryCatch #23 {all -> 0x030a, blocks: (B:158:0x02a7, B:160:0x02c5, B:162:0x02ca, B:164:0x02e1, B:180:0x030e, B:194:0x0337, B:208:0x036a), top: B:271:0x02a7 }] */
    /* JADX WARN: Code duplicated, block: B:194:0x0337 A[Catch: all -> 0x030a, TRY_ENTER, TRY_LEAVE, TryCatch #23 {all -> 0x030a, blocks: (B:158:0x02a7, B:160:0x02c5, B:162:0x02ca, B:164:0x02e1, B:180:0x030e, B:194:0x0337, B:208:0x036a), top: B:271:0x02a7 }] */
    /* JADX WARN: Code duplicated, block: B:208:0x036a A[Catch: all -> 0x030a, TRY_ENTER, TRY_LEAVE, TryCatch #23 {all -> 0x030a, blocks: (B:158:0x02a7, B:160:0x02c5, B:162:0x02ca, B:164:0x02e1, B:180:0x030e, B:194:0x0337, B:208:0x036a), top: B:271:0x02a7 }] */
    /* JADX WARN: Code duplicated, block: B:247:0x03aa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:249:0x02e8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:251:0x0341 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:258:0x03ba A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:262:0x02f8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:264:0x0315 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:267:0x0351 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:274:0x0389 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:278:0x0325 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:284:0x0399 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:301:0x02ca A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:208:0x036a, please report this as an issue */
    public final DownloadResult a() throws Throwable {
        File file;
        long j2;
        HttpURLConnection httpURLConnection;
        ec.h hVar;
        long j3;
        Throwable th;
        InputStream inputStream;
        RandomAccessFile randomAccessFile;
        int i9;
        int iK0;
        IOException iOException;
        StringBuilder sb2;
        RandomAccessFile randomAccessFile2;
        int i10;
        Context context = this.c;
        DownloadResult downloadResult = d;
        if (downloadResult != DownloadResult.NONE) {
            return downloadResult;
        }
        PackageListInfo packageListInfo = this.f10446b;
        ec.h hVarJ = ec.g.j(packageListInfo, "metadata");
        if (hVarJ == null) {
            return DownloadResult.FAILED;
        }
        long j4 = hVarJ.c;
        loop0: while (true) {
            file = new File(i.d());
            boolean zExists = file.exists();
            j2 = hVarJ.d;
            if (zExists) {
                if (file.length() == j2 && c(packageListInfo)) {
                    return DownloadResult.SUCCESS;
                }
                hd.e.c(file);
            }
            if (n8.g.N(hd.e.m()) < j2 && !file.exists()) {
                l.i("MetadataDownloadTask", " sd card space not enough, require " + j2);
                return DownloadResult.FAILED_NO_SPACE;
            }
            if (!file.exists()) {
                dc.a.q("create download file, success=", "MetadataDownloadTask", file.createNewFile());
            }
            try {
                try {
                    HttpURLConnection httpURLConnection2 = (HttpURLConnection) new URL(hVarJ.f8749b).openConnection();
                    httpURLConnection2.setConnectTimeout(ExceptionCode.ACCESS_ID_INCONSISTENT_ERROR);
                    httpURLConnection2.setReadTimeout(30000);
                    httpURLConnection = httpURLConnection2;
                } catch (IOException e3) {
                    dc.a.n(e3, new StringBuilder("create connection IOException:"), "MetadataDownloadTask");
                    httpURLConnection = null;
                } catch (IllegalArgumentException e10) {
                    l.c("MetadataDownloadTask", "create connection IllegalArgumentException:" + e10.toString());
                    httpURLConnection = null;
                }
            } catch (MalformedURLException unused) {
            }
            if (httpURLConnection == null) {
                l.c("MetadataDownloadTask", " download fail, connection==null");
                return DownloadResult.PAUSED_NETWORK_ERR;
            }
            try {
                try {
                    httpURLConnection.setRequestMethod("GET");
                    HttpURLConnection httpURLConnection3 = httpURLConnection;
                    try {
                        httpURLConnection = httpURLConnection3;
                        httpURLConnection.setRequestProperty("RANGE", "bytes=" + j4 + "-" + ((j4 + j2) - 1));
                        httpURLConnection.setRequestProperty("Content-type", "application/octet-stream");
                        httpURLConnection.connect();
                        ec.h hVar2 = hVarJ;
                        j3 = j4;
                        try {
                            long contentLengthLong = httpURLConnection.getContentLengthLong();
                            l.c("MetadataDownloadTask", "leftLength=" + contentLengthLong);
                            if (j2 != contentLengthLong) {
                                l.i("MetadataDownloadTask", " download fail,payloadMetadataSize != leftLength");
                                l.c("MetadataDownloadTask", "finally disconnect the connection!");
                                httpURLConnection.disconnect();
                                hVarJ = hVar2;
                                j4 = j3;
                            } else {
                                randomAccessFile2 = new RandomAccessFile(file, "rws");
                                try {
                                    l.c("MetadataDownloadTask", "RandomAccessFile mode remove d, modified to rws");
                                    inputStream = httpURLConnection.getInputStream();
                                    try {
                                        try {
                                            byte[] bArr = new byte[Segment.SHARE_MINIMUM];
                                            l.g("MetadataDownloadTask", "payloadMetadata before while");
                                            int i11 = 0;
                                            i9 = 3;
                                            while (true) {
                                                try {
                                                    if (!(d == DownloadResult.NONE)) {
                                                        packageListInfo = packageListInfo;
                                                        i10 = i11;
                                                        break loop0;
                                                    }
                                                    hVar = hVar2;
                                                    try {
                                                        i10 = inputStream.read(bArr, 0, Segment.SHARE_MINIMUM);
                                                        packageListInfo = packageListInfo;
                                                        if (i10 == -1) {
                                                            break loop0;
                                                        }
                                                        try {
                                                            randomAccessFile2.write(bArr, 0, i10);
                                                            if (!file.exists()) {
                                                                DownloadResult downloadResult2 = DownloadResult.FAILED_FILE_DELETE;
                                                                l.c("MetadataDownloadTask", "finally disconnect the connection!");
                                                                try {
                                                                    randomAccessFile2.close();
                                                                } catch (IOException e11) {
                                                                    dc.a.n(e11, new StringBuilder(" close raf ioException,"), "MetadataDownloadTask");
                                                                }
                                                                try {
                                                                    inputStream.close();
                                                                } catch (IOException e12) {
                                                                    dc.a.n(e12, new StringBuilder(" close is ioException,"), "MetadataDownloadTask");
                                                                }
                                                                httpURLConnection.disconnect();
                                                                return downloadResult2;
                                                            }
                                                            int iK1 = n8.g.K0(context);
                                                            if (iK1 != 0 && (i9 = i9 - 1) == 0) {
                                                                if (iK1 == 1) {
                                                                    DownloadResult downloadResult3 = DownloadResult.PAUSED_WAIT_WIFI;
                                                                    l.c("MetadataDownloadTask", "finally disconnect the connection!");
                                                                    try {
                                                                        randomAccessFile2.close();
                                                                    } catch (IOException e13) {
                                                                        dc.a.n(e13, new StringBuilder(" close raf ioException,"), "MetadataDownloadTask");
                                                                    }
                                                                    try {
                                                                        inputStream.close();
                                                                    } catch (IOException e14) {
                                                                        dc.a.n(e14, new StringBuilder(" close is ioException,"), "MetadataDownloadTask");
                                                                    }
                                                                    httpURLConnection.disconnect();
                                                                    return downloadResult3;
                                                                }
                                                                DownloadResult downloadResult4 = DownloadResult.PAUSED_WAIT_NETWORK;
                                                                l.c("MetadataDownloadTask", "finally disconnect the connection!");
                                                                try {
                                                                    randomAccessFile2.close();
                                                                } catch (IOException e15) {
                                                                    dc.a.n(e15, new StringBuilder(" close raf ioException,"), "MetadataDownloadTask");
                                                                }
                                                                try {
                                                                    inputStream.close();
                                                                } catch (IOException e16) {
                                                                    dc.a.n(e16, new StringBuilder(" close is ioException,"), "MetadataDownloadTask");
                                                                }
                                                                httpURLConnection.disconnect();
                                                                return downloadResult4;
                                                            }
                                                            i11 = i10;
                                                            hVar2 = hVar;
                                                            packageListInfo = packageListInfo;
                                                        } catch (Exception e17) {
                                                            e = e17;
                                                            randomAccessFile = randomAccessFile2;
                                                            try {
                                                                l.i("MetadataDownloadTask", " download exception " + e.toString());
                                                                iK0 = n8.g.K0(context);
                                                                if (iK0 == 0) {
                                                                    l.c("MetadataDownloadTask", "network connected but download exception, retry in 5s, numConnectRetry=3");
                                                                    Thread.sleep(5000L);
                                                                    l.c("MetadataDownloadTask", "finally disconnect the connection!");
                                                                    if (randomAccessFile != null) {
                                                                        try {
                                                                            randomAccessFile.close();
                                                                        } catch (IOException e18) {
                                                                            dc.a.n(e18, new StringBuilder(" close raf ioException,"), "MetadataDownloadTask");
                                                                        }
                                                                    }
                                                                    if (inputStream != null) {
                                                                        try {
                                                                            inputStream.close();
                                                                        } catch (IOException e19) {
                                                                            iOException = e19;
                                                                            sb2 = new StringBuilder(" close is ioException,");
                                                                            dc.a.n(iOException, sb2, "MetadataDownloadTask");
                                                                            httpURLConnection.disconnect();
                                                                            j4 = j3;
                                                                            hVarJ = hVar;
                                                                            packageListInfo = packageListInfo;
                                                                        }
                                                                    }
                                                                } else {
                                                                    if (i9 - 1 == 0) {
                                                                        l.d("MetadataDownloadTask", "netWaitType=" + iK0);
                                                                        if (iK0 == 1) {
                                                                            DownloadResult downloadResult5 = DownloadResult.PAUSED_WAIT_WIFI;
                                                                            l.c("MetadataDownloadTask", "finally disconnect the connection!");
                                                                            if (randomAccessFile != null) {
                                                                                try {
                                                                                    randomAccessFile.close();
                                                                                } catch (IOException e20) {
                                                                                    dc.a.n(e20, new StringBuilder(" close raf ioException,"), "MetadataDownloadTask");
                                                                                }
                                                                            }
                                                                            if (inputStream != null) {
                                                                                try {
                                                                                    inputStream.close();
                                                                                } catch (IOException e21) {
                                                                                    dc.a.n(e21, new StringBuilder(" close is ioException,"), "MetadataDownloadTask");
                                                                                }
                                                                            }
                                                                            httpURLConnection.disconnect();
                                                                            return downloadResult5;
                                                                        }
                                                                        DownloadResult downloadResult6 = DownloadResult.PAUSED_WAIT_NETWORK;
                                                                        l.c("MetadataDownloadTask", "finally disconnect the connection!");
                                                                        if (randomAccessFile != null) {
                                                                            try {
                                                                                randomAccessFile.close();
                                                                            } catch (IOException e22) {
                                                                                dc.a.n(e22, new StringBuilder(" close raf ioException,"), "MetadataDownloadTask");
                                                                            }
                                                                        }
                                                                        if (inputStream != null) {
                                                                            try {
                                                                                inputStream.close();
                                                                            } catch (IOException e23) {
                                                                                dc.a.n(e23, new StringBuilder(" close is ioException,"), "MetadataDownloadTask");
                                                                            }
                                                                        }
                                                                        httpURLConnection.disconnect();
                                                                        return downloadResult6;
                                                                    }
                                                                    l.c("MetadataDownloadTask", "try other times!");
                                                                    l.c("MetadataDownloadTask", "finally disconnect the connection!");
                                                                    if (randomAccessFile != null) {
                                                                        try {
                                                                            randomAccessFile.close();
                                                                        } catch (IOException e24) {
                                                                            dc.a.n(e24, new StringBuilder(" close raf ioException,"), "MetadataDownloadTask");
                                                                        }
                                                                    }
                                                                    if (inputStream != null) {
                                                                        try {
                                                                            inputStream.close();
                                                                        } catch (IOException e25) {
                                                                            iOException = e25;
                                                                            sb2 = new StringBuilder(" close is ioException,");
                                                                            dc.a.n(iOException, sb2, "MetadataDownloadTask");
                                                                            httpURLConnection.disconnect();
                                                                            j4 = j3;
                                                                            hVarJ = hVar;
                                                                            packageListInfo = packageListInfo;
                                                                        }
                                                                    }
                                                                }
                                                                httpURLConnection.disconnect();
                                                                j4 = j3;
                                                                hVarJ = hVar;
                                                                packageListInfo = packageListInfo;
                                                            } catch (Throwable th2) {
                                                                th = th2;
                                                                l.c("MetadataDownloadTask", "finally disconnect the connection!");
                                                                if (randomAccessFile != null) {
                                                                    try {
                                                                        randomAccessFile.close();
                                                                    } catch (IOException e26) {
                                                                        dc.a.n(e26, new StringBuilder(" close raf ioException,"), "MetadataDownloadTask");
                                                                    }
                                                                }
                                                                if (inputStream != null) {
                                                                    try {
                                                                        inputStream.close();
                                                                    } catch (IOException e27) {
                                                                        dc.a.n(e27, new StringBuilder(" close is ioException,"), "MetadataDownloadTask");
                                                                    }
                                                                }
                                                                httpURLConnection.disconnect();
                                                                throw th;
                                                            }
                                                        }
                                                    } catch (Exception e28) {
                                                        e = e28;
                                                        packageListInfo = packageListInfo;
                                                    }
                                                } catch (Exception e29) {
                                                    e = e29;
                                                    packageListInfo = packageListInfo;
                                                    hVar = hVar2;
                                                }
                                            }
                                        } catch (Exception e30) {
                                            e = e30;
                                            packageListInfo = packageListInfo;
                                            hVar = hVar2;
                                            randomAccessFile = randomAccessFile2;
                                            i9 = 3;
                                            l.i("MetadataDownloadTask", " download exception " + e.toString());
                                            iK0 = n8.g.K0(context);
                                            if (iK0 == 0) {
                                                l.c("MetadataDownloadTask", "network connected but download exception, retry in 5s, numConnectRetry=3");
                                                Thread.sleep(5000L);
                                                l.c("MetadataDownloadTask", "finally disconnect the connection!");
                                                if (randomAccessFile != null) {
                                                    randomAccessFile.close();
                                                }
                                                if (inputStream != null) {
                                                    inputStream.close();
                                                }
                                            } else {
                                                if (i9 - 1 == 0) {
                                                    l.d("MetadataDownloadTask", "netWaitType=" + iK0);
                                                    if (iK0 == 1) {
                                                        DownloadResult downloadResult7 = DownloadResult.PAUSED_WAIT_WIFI;
                                                        l.c("MetadataDownloadTask", "finally disconnect the connection!");
                                                        if (randomAccessFile != null) {
                                                            randomAccessFile.close();
                                                        }
                                                        if (inputStream != null) {
                                                            inputStream.close();
                                                        }
                                                        httpURLConnection.disconnect();
                                                        return downloadResult7;
                                                    }
                                                    DownloadResult downloadResult8 = DownloadResult.PAUSED_WAIT_NETWORK;
                                                    l.c("MetadataDownloadTask", "finally disconnect the connection!");
                                                    if (randomAccessFile != null) {
                                                        randomAccessFile.close();
                                                    }
                                                    if (inputStream != null) {
                                                        inputStream.close();
                                                    }
                                                    httpURLConnection.disconnect();
                                                    return downloadResult8;
                                                }
                                                l.c("MetadataDownloadTask", "try other times!");
                                                l.c("MetadataDownloadTask", "finally disconnect the connection!");
                                                if (randomAccessFile != null) {
                                                    randomAccessFile.close();
                                                }
                                                if (inputStream != null) {
                                                    inputStream.close();
                                                }
                                            }
                                            httpURLConnection.disconnect();
                                            j4 = j3;
                                            hVarJ = hVar;
                                            packageListInfo = packageListInfo;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        randomAccessFile = randomAccessFile2;
                                        l.c("MetadataDownloadTask", "finally disconnect the connection!");
                                        if (randomAccessFile != null) {
                                            randomAccessFile.close();
                                        }
                                        if (inputStream != null) {
                                            inputStream.close();
                                        }
                                        httpURLConnection.disconnect();
                                        throw th;
                                    }
                                } catch (Exception e31) {
                                    e = e31;
                                    packageListInfo = packageListInfo;
                                    hVar = hVar2;
                                    randomAccessFile = randomAccessFile2;
                                    inputStream = null;
                                } catch (Throwable th4) {
                                    th = th4;
                                    randomAccessFile = randomAccessFile2;
                                    inputStream = null;
                                }
                            }
                        } catch (Exception e32) {
                            e = e32;
                            hVar = hVar2;
                            inputStream = null;
                            randomAccessFile = null;
                            i9 = 3;
                            l.i("MetadataDownloadTask", " download exception " + e.toString());
                            iK0 = n8.g.K0(context);
                            if (iK0 == 0) {
                                l.c("MetadataDownloadTask", "network connected but download exception, retry in 5s, numConnectRetry=3");
                                Thread.sleep(5000L);
                                l.c("MetadataDownloadTask", "finally disconnect the connection!");
                                if (randomAccessFile != null) {
                                    randomAccessFile.close();
                                }
                                if (inputStream != null) {
                                    inputStream.close();
                                }
                            } else {
                                if (i9 - 1 == 0) {
                                    l.d("MetadataDownloadTask", "netWaitType=" + iK0);
                                    if (iK0 == 1) {
                                        DownloadResult downloadResult9 = DownloadResult.PAUSED_WAIT_WIFI;
                                        l.c("MetadataDownloadTask", "finally disconnect the connection!");
                                        if (randomAccessFile != null) {
                                            randomAccessFile.close();
                                        }
                                        if (inputStream != null) {
                                            inputStream.close();
                                        }
                                        httpURLConnection.disconnect();
                                        return downloadResult9;
                                    }
                                    DownloadResult downloadResult10 = DownloadResult.PAUSED_WAIT_NETWORK;
                                    l.c("MetadataDownloadTask", "finally disconnect the connection!");
                                    if (randomAccessFile != null) {
                                        randomAccessFile.close();
                                    }
                                    if (inputStream != null) {
                                        inputStream.close();
                                    }
                                    httpURLConnection.disconnect();
                                    return downloadResult10;
                                }
                                l.c("MetadataDownloadTask", "try other times!");
                                l.c("MetadataDownloadTask", "finally disconnect the connection!");
                                if (randomAccessFile != null) {
                                    randomAccessFile.close();
                                }
                                if (inputStream != null) {
                                    inputStream.close();
                                }
                            }
                            httpURLConnection.disconnect();
                            j4 = j3;
                            hVarJ = hVar;
                            packageListInfo = packageListInfo;
                        }
                    } catch (Exception e33) {
                        e = e33;
                        hVar = hVarJ;
                        j3 = j4;
                        httpURLConnection = httpURLConnection3;
                    } catch (Throwable th5) {
                        th = th5;
                        httpURLConnection = httpURLConnection3;
                        th = th;
                        inputStream = null;
                        randomAccessFile = null;
                        l.c("MetadataDownloadTask", "finally disconnect the connection!");
                        if (randomAccessFile != null) {
                            randomAccessFile.close();
                        }
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        httpURLConnection.disconnect();
                        throw th;
                    }
                } catch (Throwable th6) {
                    th = th6;
                }
            } catch (Exception e34) {
                e = e34;
                hVar = hVarJ;
                j3 = j4;
            }
        }
        l.g("MetadataDownloadTask", "run out of  while readed = [" + i10 + "]");
        l.c("MetadataDownloadTask", "finally disconnect the connection!");
        try {
            randomAccessFile2.close();
        } catch (IOException e35) {
            dc.a.n(e35, new StringBuilder(" close raf ioException,"), "MetadataDownloadTask");
        }
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException e36) {
                dc.a.n(e36, new StringBuilder(" close is ioException,"), "MetadataDownloadTask");
            }
        }
        httpURLConnection.disconnect();
        DownloadResult downloadResult11 = d;
        if (downloadResult11 != DownloadResult.NONE) {
            return downloadResult11;
        }
        if (file.length() == j2 && c(packageListInfo)) {
            l.c("MetadataDownloadTask", " download metadata successfully");
            return DownloadResult.SUCCESS;
        }
        hd.e.c(file);
        return DownloadResult.FAILED;
    }

    public final void b() {
        synchronized (h.class) {
            try {
                DownloadResult downloadResult = d;
                DownloadResult downloadResult2 = DownloadResult.NONE;
                if (!(downloadResult == downloadResult2) && this.f10445a.get()) {
                    d = downloadResult2;
                }
                this.f10445a.set(true);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        try {
            try {
                DownloadResult downloadResultA = a();
                b();
                return downloadResultA;
            } catch (Exception e3) {
                throw e3;
            }
        } catch (Throwable th) {
            b();
            throw th;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            try {
                a();
            } catch (Exception e3) {
                l.i("MetadataDownloadTask", "downloadMetadata Exception: " + e3.getMessage());
            }
        } finally {
            b();
        }
    }
}
