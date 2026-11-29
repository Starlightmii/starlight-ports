package ec;

import android.content.Context;
import android.os.SystemProperties;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.ArraySet;
import androidx.emoji2.text.n;
import com.oplus.ota.db.PackageListInfo;
import ic.i;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.nio.file.attribute.PosixFilePermission;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;
import java.util.zip.ZipEntry;
import java.util.zip.ZipException;
import java.util.zip.ZipFile;
import java.util.zip.ZipInputStream;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ArrayList f8747a;

    static {
        ArrayList arrayList = new ArrayList();
        f8747a = arrayList;
        arrayList.add(2);
        arrayList.add(3);
        arrayList.add(4);
        arrayList.add(5);
        arrayList.add(11);
    }

    public static void A(String str) {
        String str2;
        try {
            l.c("ABUpdateUtils", "writeUpdateType");
            File file = new File("/data/cache/recovery/last_install");
            if (file.exists()) {
                file.delete();
            }
            try {
                file.createNewFile();
            } catch (Exception e3) {
                l.c("ABUpdateUtils", "createNewFile exception: " + e3.getMessage());
            }
            try {
                e(file);
                n8.g.k(file.getAbsolutePath());
            } catch (Exception e10) {
                l.c("ABUpdateUtils", "change permission exception: " + e10.getMessage());
            }
            FileWriter fileWriter = new FileWriter(file);
            try {
                try {
                    fileWriter.write(str);
                    fileWriter.flush();
                    try {
                        fileWriter.close();
                    } catch (IOException e11) {
                        str2 = " close fileWriter ioException," + e11.toString();
                        l.c("ABUpdateUtils", str2);
                    }
                } catch (Exception e12) {
                    e12.printStackTrace();
                    try {
                        fileWriter.close();
                    } catch (IOException e13) {
                        str2 = " close fileWriter ioException," + e13.toString();
                        l.c("ABUpdateUtils", str2);
                    }
                }
                l.c("ABUpdateUtils", "writeLastInstallFlag succ");
            } catch (Throwable th) {
                try {
                    fileWriter.close();
                } catch (IOException e14) {
                    l.c("ABUpdateUtils", " close fileWriter ioException," + e14.toString());
                }
                throw th;
            }
        } catch (Exception e15) {
            l.c("ABUpdateUtils", "writeLastInstallFlag ex" + e15.getMessage());
            e15.printStackTrace();
        }
    }

    public static void a() {
        int iE = ic.f.f9938f.e(0, "flow_control_pcdn_retry_count") + 1;
        ic.f.f9938f.r(iE, "flow_control_pcdn_retry_count");
        l.c("ABUpdateUtils", "addPcdnDownloadFailedCounts failedCounts: " + iE);
    }

    public static void b() {
        int iE = ic.f.f9938f.e(0, "streaming_update_failed_counts") + 1;
        ic.f.f9938f.r(iE, "streaming_update_failed_counts");
        l.c("ABUpdateUtils", "addStreamingUpdateFailedCounts: 1, failedCounts: " + iE + ", queryFullPackagetrue");
        if (iE >= 5) {
            i.f9941f.p("last_install_failed", true);
            ic.f.f9938f.p("clear_data_query_again", true);
        }
    }

    public static boolean c() {
        int iE = ic.f.f9938f.e(0, "streaming_update_failed_counts");
        l.c("ABUpdateUtils", "failedCounts: " + iE + "/5");
        return iE < 5;
    }

    public static boolean d(File file) {
        PosixFilePermission[] posixFilePermissionArr = {PosixFilePermission.OWNER_READ, PosixFilePermission.OWNER_WRITE, PosixFilePermission.OWNER_EXECUTE, PosixFilePermission.GROUP_READ, PosixFilePermission.GROUP_WRITE, PosixFilePermission.GROUP_EXECUTE, PosixFilePermission.OTHERS_READ, PosixFilePermission.OTHERS_WRITE, PosixFilePermission.OTHERS_EXECUTE};
        if (file.exists()) {
            return n8.g.l(file.getAbsolutePath(), posixFilePermissionArr);
        }
        l.c("ABUpdateUtils", "file " + file.getName() + " not exists");
        return false;
    }

    public static void e(File file) {
        PosixFilePermission[] posixFilePermissionArr = {PosixFilePermission.OWNER_READ, PosixFilePermission.OWNER_WRITE, PosixFilePermission.OWNER_EXECUTE, PosixFilePermission.GROUP_READ, PosixFilePermission.GROUP_WRITE, PosixFilePermission.GROUP_EXECUTE, PosixFilePermission.OTHERS_READ};
        if (file.exists()) {
            n8.g.l(file.getAbsolutePath(), posixFilePermissionArr);
            return;
        }
        l.c("ABUpdateUtils", "file " + file.getName() + " not exists");
    }

    public static void f(Context context, boolean z10) {
        if (m()) {
            int iU = u(context);
            l.i("ABUpdateUtils", "clearInstallRecord updateEngineUser= " + iU + " ,needCancelAndReset = " + z10);
            List list = a.f8730b;
            if (list.contains(Integer.valueOf(iU))) {
                g(context, list);
                if (z10) {
                    new Thread(new n(2)).start();
                }
            }
        }
    }

    public static void g(Context context, List list) {
        if (list == null) {
            l.d("ABUpdateUtils", "resetLastInstallFlag error: updateEngineUser == null");
            return;
        }
        int iU = u(context);
        l.c("ABUpdateUtils", "resetLastInstallFlag lastUpdateEngineUser = " + iU + ", updateEngineUser = " + list);
        if (list.contains(Integer.valueOf(iU))) {
            Settings.Global.putInt(context.getContentResolver(), "vab_update_user_type", 0);
        }
    }

    public static String[] h(ArrayList arrayList) {
        return arrayList.size() < 1 ? new String[0] : (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public static int i(int i9, Context context) {
        int iU = u(context);
        if (i9 == iU) {
            return 0;
        }
        if (i9 > iU) {
            return 1;
        }
        List list = a.f8730b;
        if (list.contains(Integer.valueOf(iU)) && list.contains(Integer.valueOf(i9))) {
            l.d("ABUpdateUtils", "UpdateEngineUser");
            return 1;
        }
        if (80 != iU || b.f8731a.contains(Integer.valueOf(f.i().d))) {
            return -1;
        }
        String str = SystemProperties.get("oplus.vab.update.dialog.reboot", "");
        l.c("ABUpdateUtils", "isSAUGlobalRebootDialogPopup = " + str);
        return TextUtils.isEmpty(str) ? 1 : -1;
    }

    public static h j(PackageListInfo packageListInfo, String str) {
        String str2;
        if (packageListInfo == null) {
            l.d("ABUpdateUtils", "mPackageListInfo is null");
            return null;
        }
        l.c("ABUpdateUtils", "componentName: ".concat(str));
        String str3 = (String) packageListInfo.f7953s.get(0);
        if (!str3.contains(str)) {
            l.d("ABUpdateUtils", "ota_streaming_property_files params is error : ".concat(str3));
            return null;
        }
        String[] strArrSplit = str3.split(",");
        int length = strArrSplit.length;
        int i9 = 0;
        while (true) {
            if (i9 >= length) {
                str2 = "";
                break;
            }
            str2 = strArrSplit[i9];
            if (str2.startsWith(str)) {
                break;
            }
            i9++;
        }
        String[] strArrSplit2 = str2.split(":");
        if (strArrSplit2.length < 3) {
            l.d("ABUpdateUtils", str.concat(" params is error"));
            return null;
        }
        long j2 = Long.parseLong(strArrSplit2[1]);
        long j3 = Long.parseLong(strArrSplit2[2]);
        ArraySet arraySet = new ArraySet(((String) packageListInfo.f7955u.get(0)).split("%strProSep%"));
        ArrayList arrayList = packageListInfo.f7947g;
        if (arrayList.size() > 0) {
            ArrayList arrayList2 = packageListInfo.f7948h;
            if (arrayList2.size() > 0) {
                String str4 = (String) arrayList.get(0);
                String str5 = (String) arrayList2.get(0);
                h hVar = new h();
                hVar.f8748a = str4;
                hVar.f8749b = str5;
                hVar.c = j2;
                hVar.d = j3;
                hVar.f8750e = arraySet;
                return hVar;
            }
        }
        l.d("ABUpdateUtils", " UpdatePackageListInfo is error");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.zip.ZipFile] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.util.zip.ZipInputStream] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.util.zip.ZipInputStream] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v0, types: [boolean] */
    public static ArrayList k(File file, String str) {
        ZipFile zipFile;
        l.c("ABUpdateUtils", "getZipFileContent enter");
        ?? r1 = 0;
        str = null;
        String str2 = null;
         = 0;
         = 0;
        ?? r6 = 0;
        if (file != null) {
            ?? Exists = file.exists();
            try {
                if (Exists != 0) {
                    try {
                        e9.a.g0();
                        zipFile = new ZipFile(file);
                        try {
                            Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
                            ArrayList arrayList = new ArrayList();
                            while (enumerationEntries.hasMoreElements()) {
                                ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                                if (zipEntryNextElement.getName().equals(str)) {
                                    Scanner scanner = new Scanner(zipFile.getInputStream(zipEntryNextElement));
                                    while (scanner.hasNextLine()) {
                                        String strNextLine = scanner.nextLine();
                                        l.c("ABUpdateUtils", "getZipFileContent line = " + strNextLine);
                                        arrayList.add(strNextLine);
                                    }
                                    scanner.close();
                                    break;
                                }
                            }
                            l.c("ABUpdateUtils", "getZipFileContent end ");
                            try {
                                zipFile.close();
                            } catch (Exception e3) {
                                e3.printStackTrace();
                            }
                            return arrayList;
                        } catch (ZipException e10) {
                            e = e10;
                            e.printStackTrace();
                            if (zipFile != null) {
                                try {
                                    zipFile.close();
                                } catch (Exception e11) {
                                    e11.printStackTrace();
                                }
                            }
                            l.c("ABUpdateUtils", "getZipFileContent2 start ");
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                try {
                                    try {
                                        e9.a.g0();
                                        ZipInputStream zipInputStream = new ZipInputStream(new FileInputStream(file));
                                        while (true) {
                                            try {
                                                ZipEntry nextEntry = zipInputStream.getNextEntry();
                                                if (nextEntry == null) {
                                                    break;
                                                }
                                                if (str.equals(nextEntry.getName())) {
                                                    Scanner scanner2 = new Scanner(zipInputStream);
                                                    while (scanner2.hasNextLine()) {
                                                        String strNextLine2 = scanner2.nextLine();
                                                        String str3 = "getZipFileContent2 line = " + strNextLine2;
                                                        l.c("ABUpdateUtils", str3);
                                                        arrayList2.add(strNextLine2);
                                                        str2 = str3;
                                                    }
                                                    scanner2.close();
                                                    break;
                                                }
                                            } catch (IOException e12) {
                                                e = e12;
                                                r6 = zipInputStream;
                                                e.printStackTrace();
                                                if (r6 != 0) {
                                                    r6.close();
                                                    r6 = r6;
                                                }
                                                l.c("ABUpdateUtils", "getZipFileContent2 end ");
                                                return arrayList2;
                                            } catch (Throwable th) {
                                                th = th;
                                                r6 = zipInputStream;
                                                if (r6 != 0) {
                                                    try {
                                                        r6.close();
                                                    } catch (IOException e13) {
                                                        e13.printStackTrace();
                                                    }
                                                }
                                                throw th;
                                            }
                                        }
                                        zipInputStream.close();
                                        r6 = str2;
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                } catch (IOException e14) {
                                    e = e14;
                                }
                            } catch (IOException e15) {
                                e15.printStackTrace();
                            }
                            l.c("ABUpdateUtils", "getZipFileContent2 end ");
                            return arrayList2;
                        } catch (IOException e16) {
                            e = e16;
                            e.printStackTrace();
                            if (zipFile != null) {
                                try {
                                    zipFile.close();
                                } catch (Exception e17) {
                                    e17.printStackTrace();
                                }
                            }
                            return null;
                        }
                    } catch (ZipException e18) {
                        e = e18;
                        zipFile = null;
                    } catch (IOException e19) {
                        e = e19;
                        zipFile = null;
                    } catch (Throwable th3) {
                        th = th3;
                        if (r1 != 0) {
                            try {
                                r1.close();
                            } catch (Exception e20) {
                                e20.printStackTrace();
                            }
                        }
                        throw th;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                r1 = Exists;
            }
        }
        l.c("ABUpdateUtils", "File not exists");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.zip.ZipInputStream] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.zip.ZipInputStream] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    public static ArrayList l(InputStream inputStream) throws Throwable {
        ArrayList arrayList = new ArrayList();
        ?? r6 = 0;
        str = null;
        String str = null;
        r6 = 0;
        r6 = 0;
        try {
            try {
                try {
                    e9.a.g0();
                    ZipInputStream zipInputStream = new ZipInputStream(inputStream);
                    while (true) {
                        try {
                            ZipEntry nextEntry = zipInputStream.getNextEntry();
                            if (nextEntry == null) {
                                break;
                            }
                            if ("META-INF/com/android/metadata".equals(nextEntry.getName())) {
                                Scanner scanner = new Scanner(zipInputStream);
                                while (scanner.hasNextLine()) {
                                    String strNextLine = scanner.nextLine();
                                    l.c("ABUpdateUtils", "getZipFileContentInputStream line = " + strNextLine);
                                    arrayList.add(strNextLine);
                                    str = "ABUpdateUtils";
                                }
                                scanner.close();
                                break;
                            }
                        } catch (IOException e3) {
                            e = e3;
                            r6 = zipInputStream;
                            e.printStackTrace();
                            if (r6 != 0) {
                                r6.close();
                                r6 = r6;
                            }
                            return arrayList;
                        } catch (Throwable th) {
                            th = th;
                            r6 = zipInputStream;
                            if (r6 != 0) {
                                try {
                                    r6.close();
                                } catch (IOException e10) {
                                    e10.printStackTrace();
                                }
                            }
                            throw th;
                        }
                    }
                    zipInputStream.close();
                    r6 = str;
                } catch (IOException e11) {
                    e11.printStackTrace();
                }
            } catch (IOException e12) {
                e = e12;
            }
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static boolean m() {
        return SystemProperties.getBoolean("ro.virtual_ab.enabled", false);
    }

    public static boolean n() {
        String str = SystemProperties.get("persist.vendor.oplus.verify_result");
        l.g("ABUpdateUtils", "check merged: persist.vendor.oplus.verify_result = " + str);
        return (TextUtils.isEmpty(str) || str.contains("merge_verify")) ? false : true;
    }

    public static boolean o() {
        String str = SystemProperties.get("oplus.vab.update.dialog", "");
        l.c("ABUpdateUtils", "isOTAGlobalDialogPopup = " + str);
        return str.equalsIgnoreCase("ota");
    }

    public static boolean p() {
        String str = SystemProperties.get("oplus.vab.update.dialog", "");
        l.c("ABUpdateUtils", "isSAUGlobalDialogPopup = " + str);
        return str.equalsIgnoreCase("sau");
    }

    public static boolean q() {
        return !hd.b.f9642t && m();
    }

    public static boolean r() {
        return hd.b.f9642t && m();
    }

    public static boolean s() {
        String str = SystemProperties.get("persist.vendor.oplus.update_status");
        String str2 = SystemProperties.get("persist.vendor.oplus.verify_result");
        l.g("ABUpdateUtils", "persist.vendor.oplus.update_status = " + str);
        l.g("ABUpdateUtils", "persist.vendor.oplus.verify_result = " + str2);
        return "Merging".equalsIgnoreCase(str) || "merge_verify_start".equalsIgnoreCase(str2);
    }

    public static HashMap t(List list) {
        if (list == null) {
            return null;
        }
        HashMap map = new HashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (str.contains("=")) {
                int iIndexOf = str.indexOf("=");
                map.put(str.substring(0, iIndexOf), str.substring(iIndexOf + 1));
            }
        }
        return map;
    }

    public static int u(Context context) {
        int i9 = Settings.Global.getInt(context.getContentResolver(), "vab_update_user_type", 0);
        dc.a.m(i9, "readLastInstallFlag: ", "ABUpdateUtils");
        return i9;
    }

    public static void v(Context context, boolean z10) {
        try {
            f.i().o();
            try {
                ic.f.f9938f.r(13, "update_state");
                n8.g.D(context);
                n8.g.A2();
                dd.a.d0(context, z10);
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        } catch (Exception e10) {
            l.c("ABUpdateUtils", "rebootToUpdate exception");
            e10.printStackTrace();
        }
    }

    public static void w() {
        ic.f.f9938f.r(0, "streaming_update_failed_counts");
    }

    public static void x(boolean z10) {
        l.c("ABUpdateUtils", "setOTAGlobalDialogPopup = " + z10);
        if (!m()) {
            l.c("ABUpdateUtils", "is not Support AB Update ,ota do not set dialog popup");
        } else if (z10) {
            SystemProperties.set("oplus.vab.update.dialog", "ota");
        } else {
            SystemProperties.set("oplus.vab.update.dialog", "");
        }
    }

    public static boolean y(String[] strArr) {
        boolean z10;
        boolean z11 = true;
        try {
            Method[] methods = Class.forName("android.os.UpdateEngine").getMethods();
            int length = methods.length;
            int i9 = 0;
            while (true) {
                if (i9 >= length) {
                    ic.f.f9938f.p("ab_update_have_switch_slot_method", false);
                    z10 = true;
                    break;
                }
                if (TextUtils.equals(methods[i9].getName(), "switchSlot")) {
                    ic.f.f9938f.p("ab_update_have_switch_slot_method", true);
                    z10 = false;
                    break;
                }
                i9++;
            }
        } catch (Exception e3) {
            dc.a.o(e3, new StringBuilder("hasSwitchSlotMethod exception: "), "OsVersionDepDecoupling");
        }
        for (String str : strArr) {
            if ("POWERWASH=1".equalsIgnoreCase(str)) {
                ic.f.f9938f.p("ab_update_power_wash", true);
                z10 = true;
            }
        }
        if (ic.f.f9938f.c("ab_update_switch_slot_on_reboot_flag", false)) {
            z10 = true;
        }
        if (n8.g.B1()) {
            ic.f.f9938f.p("ab_update_auto_switch_slot_in_sell_mode", true);
        } else {
            z11 = z10;
        }
        l.i("ABUpdateUtils", "shouldAutoSwitchSlotOnReboot return " + z11);
        return z11;
    }

    public static void z(int i9, Context context) {
        l.c("ABUpdateUtils", "writeInstallFlag: " + i9);
        Settings.Global.putInt(context.getContentResolver(), "vab_update_user_type", i9);
    }
}
