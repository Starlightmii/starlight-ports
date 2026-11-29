package uc;

import aa.g;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.FileUtils;
import android.os.Handler;
import android.os.Message;
import android.os.PowerManager;
import hd.e;
import ic.f;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f13326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f13327b;
    public Handler c;
    public PowerManager.WakeLock d;

    public final void a(int i9) {
        dc.a.m(i9, "sendCMDToService, key = result,value = ", "CopyLocalPackageRunnable");
        Handler handler = this.c;
        Message messageObtainMessage = handler.obtainMessage();
        messageObtainMessage.what = 11101;
        Bundle bundle = new Bundle();
        bundle.putInt("result", i9);
        messageObtainMessage.setData(bundle);
        handler.sendMessage(messageObtainMessage);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x013a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:107:0x01a6 A[EDGE_INSN: B:107:0x01a6->B:85:0x01a6 BREAK  A[LOOP:0: B:3:0x0003->B:78:0x0187], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x00db A[Catch: all -> 0x0070, Exception -> 0x0074, TRY_ENTER, TryCatch #12 {Exception -> 0x0074, all -> 0x0070, blocks: (B:16:0x006b, B:28:0x009f, B:30:0x00a5, B:32:0x00b4, B:39:0x00db, B:41:0x00e2, B:49:0x0104, B:51:0x010a, B:63:0x0155), top: B:104:0x006b }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00e2 A[Catch: all -> 0x0070, Exception -> 0x0074, TRY_LEAVE, TryCatch #12 {Exception -> 0x0074, all -> 0x0070, blocks: (B:16:0x006b, B:28:0x009f, B:30:0x00a5, B:32:0x00b4, B:39:0x00db, B:41:0x00e2, B:49:0x0104, B:51:0x010a, B:63:0x0155), top: B:104:0x006b }] */
    /* JADX WARN: Code duplicated, block: B:49:0x0104 A[Catch: all -> 0x0070, Exception -> 0x0074, TRY_ENTER, TryCatch #12 {Exception -> 0x0074, all -> 0x0070, blocks: (B:16:0x006b, B:28:0x009f, B:30:0x00a5, B:32:0x00b4, B:39:0x00db, B:41:0x00e2, B:49:0x0104, B:51:0x010a, B:63:0x0155), top: B:104:0x006b }] */
    /* JADX WARN: Code duplicated, block: B:51:0x010a A[Catch: all -> 0x0070, Exception -> 0x0074, TRY_LEAVE, TryCatch #12 {Exception -> 0x0074, all -> 0x0070, blocks: (B:16:0x006b, B:28:0x009f, B:30:0x00a5, B:32:0x00b4, B:39:0x00db, B:41:0x00e2, B:49:0x0104, B:51:0x010a, B:63:0x0155), top: B:104:0x006b }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0155 A[Catch: all -> 0x0070, Exception -> 0x0074, TRY_ENTER, TRY_LEAVE, TryCatch #12 {Exception -> 0x0074, all -> 0x0070, blocks: (B:16:0x006b, B:28:0x009f, B:30:0x00a5, B:32:0x00b4, B:39:0x00db, B:41:0x00e2, B:49:0x0104, B:51:0x010a, B:63:0x0155), top: B:104:0x006b }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0187 A[LOOP:0: B:3:0x0003->B:78:0x0187, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:92:0x0120 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x00e9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final int b(String str) throws Throwable {
        StringBuilder sb2;
        InputStream inputStreamOpenInputStream;
        long length;
        int i9 = 1;
        for (int i10 = 0; i10 < 3; i10++) {
            Context context = this.f13326a;
            InputStream inputStream = null;
            try {
                try {
                    File file = new File(str);
                    l.c("CopyLocalPackageRunnable", "path = " + str + "file name = " + file.getName());
                    File file2 = new File(e.i() + File.separator + "localUpdate.zip");
                    if (file2.exists()) {
                        file2.delete();
                    }
                    if (file.exists()) {
                        inputStreamOpenInputStream = new FileInputStream(str);
                        try {
                            length = file.length();
                        } catch (Exception e3) {
                            inputStream = inputStreamOpenInputStream;
                            e = e3;
                            e.printStackTrace();
                            l.d("CopyLocalPackageRunnable", e.getMessage());
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (IOException e10) {
                                    e = e10;
                                    sb2 = new StringBuilder(" close ioException,");
                                    sb2.append(e.getMessage());
                                    l.c("CopyLocalPackageRunnable", sb2.toString());
                                }
                            }
                        } catch (Throwable th) {
                            th = th;
                            inputStream = inputStreamOpenInputStream;
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (IOException e11) {
                                    l.c("CopyLocalPackageRunnable", " close ioException," + e11.getMessage());
                                }
                            }
                            throw th;
                        }
                    } else {
                        Uri uri = Uri.parse(str);
                        try {
                            context.getContentResolver().takePersistableUriPermission(uri, 1);
                            l.c("CopyLocalPackageRunnable", "uri is granted");
                            if (uri == null) {
                                i9 = -8;
                            } else {
                                long jK = g.g(context, uri).k();
                                inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                                length = jK;
                            }
                        } catch (SecurityException unused) {
                            l.d("CopyLocalPackageRunnable", "takePersistableUriPermission ex");
                            i9 = -7;
                        }
                        if (i9 == 1) {
                            break;
                        }
                    }
                    if (ec.g.m()) {
                        long jN = length - n8.g.N(e.h());
                        if (jN > 0) {
                            f.v().s("ab_update_free_memory_size", jN);
                            if (inputStreamOpenInputStream != null) {
                                try {
                                    inputStreamOpenInputStream.close();
                                } catch (IOException e12) {
                                    l.c("CopyLocalPackageRunnable", " close ioException," + e12.getMessage());
                                }
                            }
                            i9 = -104;
                        } else {
                            l.d("CopyLocalPackageRunnable", "start copy file");
                            if (inputStreamOpenInputStream == null) {
                                l.d("CopyLocalPackageRunnable", "in is null");
                                if (inputStreamOpenInputStream != null) {
                                    try {
                                        inputStreamOpenInputStream.close();
                                    } catch (IOException e13) {
                                        e = e13;
                                        sb2 = new StringBuilder(" close ioException,");
                                        sb2.append(e.getMessage());
                                        l.c("CopyLocalPackageRunnable", sb2.toString());
                                    }
                                }
                                i9 = -105;
                            } else if (FileUtils.copyToFile(inputStreamOpenInputStream, file2)) {
                                v6.a.i(file2);
                                f.v().o("local_pkg_path", file2.getAbsolutePath());
                                if (n8.g.N2(file2) == 1) {
                                    try {
                                        inputStreamOpenInputStream.close();
                                    } catch (IOException e14) {
                                        l.c("CopyLocalPackageRunnable", " close ioException," + e14.getMessage());
                                    }
                                    i9 = 1;
                                } else {
                                    try {
                                        inputStreamOpenInputStream.close();
                                    } catch (IOException e15) {
                                        l.c("CopyLocalPackageRunnable", " close ioException," + e15.getMessage());
                                    }
                                    i9 = -19;
                                }
                            } else {
                                l.c("CopyLocalPackageRunnable", "copyToFile fail!");
                                try {
                                    inputStreamOpenInputStream.close();
                                } catch (IOException e16) {
                                    e = e16;
                                    sb2 = new StringBuilder(" close ioException,");
                                    sb2.append(e.getMessage());
                                    l.c("CopyLocalPackageRunnable", sb2.toString());
                                }
                                i9 = -105;
                            }
                        }
                    } else {
                        l.d("CopyLocalPackageRunnable", "start copy file");
                        if (inputStreamOpenInputStream == null) {
                            l.d("CopyLocalPackageRunnable", "in is null");
                            if (inputStreamOpenInputStream != null) {
                                inputStreamOpenInputStream.close();
                            }
                            i9 = -105;
                        } else if (FileUtils.copyToFile(inputStreamOpenInputStream, file2)) {
                            v6.a.i(file2);
                            f.v().o("local_pkg_path", file2.getAbsolutePath());
                            if (n8.g.N2(file2) == 1) {
                                inputStreamOpenInputStream.close();
                                i9 = 1;
                            } else {
                                inputStreamOpenInputStream.close();
                                i9 = -19;
                            }
                        } else {
                            l.c("CopyLocalPackageRunnable", "copyToFile fail!");
                            inputStreamOpenInputStream.close();
                            i9 = -105;
                        }
                    }
                } catch (Exception e17) {
                    e = e17;
                }
                if (i9 == 1) {
                    break;
                    break;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        return i9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PowerManager.WakeLock wakeLock = this.d;
        Context context = this.f13326a;
        if (wakeLock == null) {
            PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) context.getSystemService("power")).newWakeLock(536870913, "ota:CopyLocalPackageRunnable");
            this.d = wakeLockNewWakeLock;
            wakeLockNewWakeLock.acquire();
        }
        boolean zM = ec.g.m();
        String str = this.f13327b;
        if (zM) {
            String strZ = n8.g.Z(context, Uri.parse(str));
            if (strZ.contains("oplus_component_local.zip") || strZ.contains("oplus_ota_downgrade.zip") || strZ.contains("oplus_ota_opex_local.zip")) {
                a(1);
            } else {
                a(b(str));
            }
        } else if (dd.a.V(context)) {
            a(-115);
        } else {
            String strZ2 = n8.g.Z(context, Uri.parse(str));
            if (strZ2.contains("oplus_component_local.zip") || strZ2.contains("oplus_ota_downgrade.zip") || strZ2.contains("oplus_ota_opex_local.zip")) {
                a(1);
            } else if (v6.a.C()) {
                a(b(str));
            } else {
                a(-104);
            }
        }
        PowerManager.WakeLock wakeLock2 = this.d;
        if (wakeLock2 != null) {
            wakeLock2.release();
            this.d = null;
        }
    }
}
