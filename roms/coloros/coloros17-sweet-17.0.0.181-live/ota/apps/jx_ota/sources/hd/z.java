package hd;

import android.content.Context;
import android.os.SystemProperties;
import android.text.TextUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.attribute.PosixFilePermission;
import java.text.SimpleDateFormat;
import java.util.HashSet;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class z implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f9708a;

    public z(Context context) {
        this.f9708a = context;
    }

    public static void a(File file) {
        if (!file.exists()) {
            n8.l.d("ZipVABLogRunnable", file.getName() + " file not exits");
            return;
        }
        if (file.isFile()) {
            if (file.delete()) {
                return;
            }
            n8.l.d("ZipVABLogRunnable", file.getName() + " delete failed");
            return;
        }
        if (file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                if (new File("/data/persist_log/DCS/de/vab_log/").getPath().equals(file.getPath()) || file.delete()) {
                    return;
                }
                n8.l.d("ZipVABLogRunnable", file.getName() + " delete failed.");
                return;
            }
            for (File file2 : fileArrListFiles) {
                a(file2);
            }
            if (new File("/data/persist_log/DCS/de/vab_log/").getPath().equals(file.getPath()) || file.delete()) {
                return;
            }
            n8.l.d("ZipVABLogRunnable", file.getName() + " delete failed");
        }
    }

    public static boolean b(File file, ZipOutputStream zipOutputStream) {
        try {
            n8.l.c("ZipVABLogRunnable", "start zipFiles : " + file.getName());
            if (!file.isFile()) {
                File[] fileArrListFiles = file.listFiles();
                n8.l.c("ZipVABLogRunnable", "zipFiles fileList");
                if (fileArrListFiles == null) {
                    return true;
                }
                if (fileArrListFiles.length <= 0) {
                    zipOutputStream.putNextEntry(new ZipEntry(file.getName()));
                    zipOutputStream.closeEntry();
                }
                for (File file2 : fileArrListFiles) {
                    if (!b(file2, zipOutputStream)) {
                        n8.l.i("ZipVABLogRunnable", "zipFiles error ,return");
                        return false;
                    }
                }
                return true;
            }
            n8.l.c("ZipVABLogRunnable", "is file : " + file.getName());
            ZipEntry zipEntry = new ZipEntry(file.getName());
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                zipOutputStream.putNextEntry(zipEntry);
                byte[] bArr = new byte[4096];
                while (true) {
                    int i9 = fileInputStream.read(bArr);
                    if (i9 == -1) {
                        zipOutputStream.closeEntry();
                        fileInputStream.close();
                        return true;
                    }
                    zipOutputStream.write(bArr, 0, i9);
                    e.printStackTrace();
                    return false;
                }
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Exception e3) {
            e3.printStackTrace();
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:56:0x017f  */
    @Override // java.lang.Runnable
    public final void run() {
        boolean zB;
        boolean z10;
        n8.l.c("ZipVABLogRunnable", "start report update_engine_log");
        File file = new File("/data/persist_log/DCS/de/vab_log/");
        if (!file.exists()) {
            n8.l.c("ZipVABLogRunnable", "vab_log create failed:" + file.getPath());
            return;
        }
        a(file);
        File file2 = new File("/mnt/oplus/op2/update_engine_log/");
        File file3 = new File("/data/persist_log/DCS/de/vab_log//vabLog@" + System.currentTimeMillis() + "@" + SystemProperties.get("ro.build.version.ota") + "@" + new SimpleDateFormat("yyyy_MM_dd_HH_mm_ss").format(Long.valueOf(System.currentTimeMillis())) + ".zip");
        File[] fileArrListFiles = file2.listFiles();
        if (fileArrListFiles == null || fileArrListFiles.length <= 0) {
            zB = false;
        } else {
            try {
                ZipOutputStream zipOutputStream = new ZipOutputStream(new FileOutputStream(file3));
                try {
                    zB = b(file2, zipOutputStream);
                    zipOutputStream.close();
                } catch (Throwable th) {
                    try {
                        zipOutputStream.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            } catch (Exception e3) {
                n8.l.d("ZipVABLogRunnable", "zip file error:" + e3.toString());
                zB = false;
            }
        }
        int i9 = 1;
        boolean z11 = file3.length() > 104857600;
        Context context = this.f9708a;
        if (!zB || z11) {
            n8.l.c("ZipVABLogRunnable", "zipFolder error delete log， reason:success:" + zB + "  limit:" + z11);
            if (!zB) {
                i9 = -1;
            } else if (z11) {
                i9 = -2;
            }
            ed.a.B(i9, context);
            a(file);
            ic.i.v().p("report_log_to_eap", false);
            return;
        }
        PosixFilePermission[] posixFilePermissionArr = {PosixFilePermission.OWNER_READ, PosixFilePermission.OWNER_WRITE, PosixFilePermission.OWNER_EXECUTE, PosixFilePermission.GROUP_READ, PosixFilePermission.GROUP_WRITE, PosixFilePermission.GROUP_EXECUTE, PosixFilePermission.OTHERS_READ, PosixFilePermission.OTHERS_WRITE, PosixFilePermission.OTHERS_EXECUTE};
        if (file3.exists()) {
            String absolutePath = file3.getAbsolutePath();
            if (TextUtils.isEmpty(absolutePath)) {
                n8.l.c("ZipVABLogRunnable", "dir is empty!");
            } else {
                if (new File(absolutePath).exists()) {
                    try {
                        HashSet hashSet = new HashSet();
                        Path path = Paths.get(absolutePath, new String[0]);
                        for (int i10 = 0; i10 < 9; i10++) {
                            hashSet.add(posixFilePermissionArr[i10]);
                        }
                        Files.setPosixFilePermissions(path, hashSet);
                        n8.l.c("ZipVABLogRunnable", "change permission success :" + absolutePath);
                        z10 = true;
                    } catch (IOException e10) {
                        n8.l.c("ZipVABLogRunnable", "change permission failed !");
                        e10.printStackTrace();
                        z10 = false;
                    }
                    dc.a.q("finish update vab log, chmod:", "ZipVABLogRunnable", z10);
                    if (!z10) {
                        a(file);
                        i9 = -3;
                    }
                    ic.f.v().o("key_log_file_name", file3.getName());
                    ic.f.v().s("key_zip_file_size", file3.length());
                    ed.a.B(i9, context);
                    ic.i.v().p("report_log_to_eap", false);
                }
                n8.l.c("ZipVABLogRunnable", "file " + absolutePath + " not exists");
            }
        } else {
            n8.l.d("ZipVABLogRunnable", "file " + file3.getName() + " not exists");
        }
        z10 = false;
        dc.a.q("finish update vab log, chmod:", "ZipVABLogRunnable", z10);
        if (!z10) {
            a(file);
            i9 = -3;
        }
        ic.f.v().o("key_log_file_name", file3.getName());
        ic.f.v().s("key_zip_file_size", file3.length());
        ed.a.B(i9, context);
        ic.i.v().p("report_log_to_eap", false);
    }
}
