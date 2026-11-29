package hd;

import android.content.Context;
import android.os.StatFs;
import android.text.TextUtils;
import com.oplus.ota.OTAApplication;
import java.io.File;
import java.io.FileInputStream;
import java.security.MessageDigest;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f9659a = File.separator;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f9660b = "/data/ota_package/OTA";
    public static final String c = "/data/sota_package";
    public static final String d = ".SAU/zip";

    public static void a(OTAApplication oTAApplication, String str) {
        File fileL;
        File[] fileArrListFiles;
        n8.l.i("FileManager", "changeFileName");
        if (".localUpdatePackage".equals(str)) {
            fileL = i();
        } else if (".app".equals(str)) {
            fileL = k();
        } else {
            fileL = ".rus".equals(str) ? l(oTAApplication) : g();
        }
        n8.l.i("FileManager", "changeFileName dirFile : " + fileL);
        if (!fileL.exists() || (fileArrListFiles = fileL.listFiles()) == null || fileArrListFiles.length == 0) {
            return;
        }
        for (int i9 = 0; i9 < fileArrListFiles.length; i9++) {
            String strL = androidx.view.e.l(fileArrListFiles[i9].getName(), ".old");
            StringBuilder sb2 = new StringBuilder();
            sb2.append(fileL);
            boolean zRenameTo = fileArrListFiles[i9].renameTo(new File(androidx.view.e.p(sb2, File.separator, strL)));
            n8.l.i("FileManager", "changeFileName renameTo : " + zRenameTo);
            if (!zRenameTo) {
                fileArrListFiles[i9].delete();
                n8.l.i("FileManager", "changeFileName rename fail delete ");
            }
        }
    }

    public static boolean b(String str) {
        if (!TextUtils.isEmpty(str) && !str.contains("../") && !str.contains("..\\") && !str.contains("/") && !str.contains("\\")) {
            return false;
        }
        n8.l.d("FileManager", "resolveUnderDir: illegal path traversal, raw=" + str);
        return true;
    }

    public static void c(File file) {
        if (!file.exists()) {
            n8.l.d("FileManager", file.getName() + " not exist");
            return;
        }
        if (file.isFile()) {
            if (file.delete()) {
                return;
            }
            n8.l.d("FileManager", file.getName() + " delete failed");
            return;
        }
        if (file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                if (file.delete()) {
                    return;
                }
                n8.l.d("FileManager", file.getName() + " delete failed");
                return;
            }
            for (File file2 : fileArrListFiles) {
                c(file2);
            }
            if (file.delete()) {
                return;
            }
            n8.l.d("FileManager", file.getName() + " delete failed");
        }
    }

    public static void d() {
        n8.l.i("FileManager", "deleteLocalFile");
        c(i());
    }

    public static void e(OTAApplication oTAApplication, String str) {
        File fileL;
        File[] fileArrListFiles;
        n8.l.i("FileManager", "deleteRenamedFile");
        if (".localUpdatePackage".equals(str)) {
            fileL = i();
        } else if (".app".equals(str)) {
            fileL = k();
        } else {
            fileL = ".rus".equals(str) ? l(oTAApplication) : g();
        }
        n8.l.i("FileManager", "deleteRenamedFile dirFile : " + fileL);
        if (!fileL.exists() || (fileArrListFiles = fileL.listFiles()) == null || fileArrListFiles.length == 0) {
            return;
        }
        for (int i9 = 0; i9 < fileArrListFiles.length; i9++) {
            if (fileArrListFiles[i9].getName().contains(".old") && fileArrListFiles[i9].exists()) {
                fileArrListFiles[i9].delete();
                n8.l.i("FileManager", "deleteRenamedFile  success!");
            }
        }
    }

    public static long f(String str) {
        try {
            StatFs statFs = new StatFs(str);
            return ((long) statFs.getAvailableBlocks()) * ((long) statFs.getBlockSize());
        } catch (Exception e3) {
            n8.l.d("FileManager", "getAvailableSize error" + e3.toString());
            return 0L;
        }
    }

    public static File g() {
        File file = new File(androidx.view.e.p(androidx.view.e.s(m()), f9659a, ".otaPackage"));
        if (!file.exists()) {
            boolean zMkdirs = file.mkdirs();
            ec.g.d(file);
            if (!zMkdirs) {
                n8.l.d("FileManager", "download dir mkdirs failed!");
            }
        }
        return file;
    }

    public static String h() {
        return m();
    }

    public static File i() {
        File file = new File(androidx.view.e.p(androidx.view.e.s(m()), f9659a, ".localUpdatePackage"));
        if (!file.exists()) {
            boolean zMkdirs = file.mkdirs();
            ec.g.d(file);
            if (!zMkdirs) {
                n8.l.d("FileManager", "localUpdate dir mkdirs failed!");
            }
        }
        return file;
    }

    public static String j() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(f9660b);
        File file = new File(androidx.view.e.p(sb2, f9659a, ".otaPackage"));
        if (!file.exists()) {
            boolean zMkdirs = file.mkdirs();
            ec.g.d(file);
            if (!zMkdirs) {
                n8.l.d("FileManager", "download dir mkdirs failed!");
            }
        }
        return file.getAbsolutePath();
    }

    public static File k() {
        String str = c;
        File file = new File(str);
        if (!file.exists() && !file.mkdirs()) {
            n8.l.d("FileManager", "sota download dir mkdirs failed!");
        }
        File file2 = new File(androidx.view.e.p(androidx.view.e.s(str), f9659a, ".app"));
        if (!file2.exists() && !file2.mkdirs()) {
            n8.l.d("FileManager", "sota download dir mkdirs failed!");
        }
        return file2;
    }

    public static File l(Context context) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(context.getFilesDir());
        File file = new File(androidx.view.e.p(sb2, f9659a, ".rus"));
        if (!file.exists() && !file.mkdirs()) {
            n8.l.d("FileManager", "sota download dir mkdirs failed!");
        }
        return file;
    }

    public static String m() {
        String str = f9660b;
        File file = new File(str);
        if (!file.exists()) {
            boolean zMkdirs = file.mkdirs();
            ec.g.d(file);
            if (!zMkdirs) {
                n8.l.d("FileManager", "download dir mkdirs failed!");
            }
        }
        return str;
    }

    public static String n(File file) {
        int i9;
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                byte[] bArr = new byte[4096];
                MessageDigest messageDigest = MessageDigest.getInstance("md5");
                while (true) {
                    int i10 = fileInputStream.read(bArr);
                    if (i10 <= 0) {
                        break;
                    }
                    messageDigest.update(bArr, 0, i10);
                    n8.l.e("FileManager", "md5 got Exception", e);
                    return null;
                }
                byte[] bArrDigest = messageDigest.digest();
                StringBuilder sb2 = new StringBuilder();
                for (byte b4 : bArrDigest) {
                    String hexString = Integer.toHexString(b4 & 255);
                    if (hexString.length() == 1) {
                        sb2.append("0".concat(hexString));
                    } else {
                        sb2.append(hexString);
                    }
                }
                String lowerCase = sb2.toString().toLowerCase(Locale.getDefault());
                fileInputStream.close();
                return lowerCase;
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Exception e3) {
            n8.l.e("FileManager", "md5 got Exception", e3);
            return null;
        }
    }

    public static boolean o(String str, long j2, String str2) {
        File file = new File(str);
        if (!file.exists()) {
            n8.l.d("FileManager", "original File not exist!!");
        }
        String strN = n(file);
        if (strN == null) {
            return false;
        }
        if (!strN.equalsIgnoreCase(str2)) {
            n8.l.d("FileManager", "verifyOriginalPackage md5 failed");
            return false;
        }
        if (file.length() == j2) {
            return true;
        }
        StringBuilder sbK = dc.a.k("verifyOriginalPackage size failed, database size = ", j2, " file size = ");
        sbK.append(file.length());
        n8.l.d("FileManager", sbK.toString());
        return false;
    }
}
