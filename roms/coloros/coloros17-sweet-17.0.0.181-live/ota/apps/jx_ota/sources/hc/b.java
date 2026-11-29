package hc;

import android.content.Context;
import android.operator.OplusOperatorManager;
import android.os.Bundle;
import android.os.Environment;
import android.os.FileUtils;
import android.os.SystemProperties;
import android.text.TextUtils;
import android.util.ArrayMap;
import androidx.view.e;
import com.oplus.ota.db.PackageListInfo;
import ic.c;
import ic.f;
import ic.i;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import n8.l;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f9620a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9621b = -1;
    public String c;
    public long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f9622e;

    public b(Context context) {
        this.f9620a = context;
    }

    public static String a() {
        return SystemProperties.get("ro.build.type", "");
    }

    public static String b() {
        return SystemProperties.get("ro.build.cota.version_code", "");
    }

    public static String c() {
        return SystemProperties.get("ro.build.cota.version_name", "");
    }

    public static boolean d(String str) {
        if (TextUtils.isEmpty(str)) {
            l.c("CotaPackageHelper", "cota info is null.");
            return false;
        }
        try {
            String strOptString = new JSONObject(str).optString("patchMd5");
            String str2 = (String) f.f9938f.l("", "cota_md5");
            String str3 = (String) i.f9941f.l("null", "cota_per_md5");
            l.c("CotaPackageHelper", "cota patchMd5:" + strOptString + " localMd5:" + str2 + " checkDownMd5:" + str3);
            return (str2.equals(strOptString) || str3.equals(strOptString)) ? false : true;
        } catch (Exception e3) {
            l.d("CotaPackageHelper", "hasUpdateCotaVersion failed:" + e3.toString());
            return false;
        }
    }

    public static void g(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("cotaVersionName");
            long jOptLong = jSONObject.optLong("patchSize");
            String strOptString2 = jSONObject.optString("downUrl");
            String strOptString3 = jSONObject.optString("patchMd5");
            String strOptString4 = jSONObject.optString("cotaPackageName");
            String strOptString5 = jSONObject.optString("newCotaVersion");
            String strOptString6 = jSONObject.optString("appShowCotaVersion");
            f.f9938f.u(strOptString3, "cota_id");
            f.f9938f.r(11, "cota_type");
            f.f9938f.s("cota_size", jOptLong);
            f.f9938f.u(strOptString2, "cota_url");
            f.f9938f.u(strOptString2, "cota_active_url");
            f.f9938f.u("", "cota_streaming_property_files");
            f.f9938f.u("", "cota_streaming_extra_params");
            f.f9938f.u("", "cota_streaming_properties");
            f.f9938f.u(strOptString5, "cota_codename");
            f.f9938f.u(strOptString, "cota_codeversion");
            f.f9938f.u(strOptString4, "cota_packagename");
            f.f9938f.u(strOptString3, "cota_md5");
            f.f9938f.u(strOptString6, "app_show_cota_version");
        } catch (Exception e3) {
            l.d("CotaPackageHelper", "parse cota failed:" + e3.toString());
        }
    }

    public static void h() {
        l.c("CotaPackageHelper", "remove cota failed times.");
        i.f9941f.m("cota_failed_times");
    }

    public final void e(PackageListInfo packageListInfo) {
        if (packageListInfo == null || packageListInfo.f7949i == null) {
            l.c("CotaPackageHelper", "info or info.downloadState is null");
            return;
        }
        int iE = i.f9941f.e(0, "cota_failed_times");
        for (int i9 = 0; i9 < packageListInfo.f7949i.size(); i9++) {
            if (((Integer) packageListInfo.f7949i.get(i9)).intValue() != 2) {
                if (11 == ((Integer) packageListInfo.c.get(i9)).intValue()) {
                    int i10 = iE + 1;
                    i.f9941f.r(i10, "cota_failed_times");
                    if (i10 < 3) {
                        dc.a.m(i10, "retry to download cota, times:", "CotaPackageHelper");
                        return;
                    }
                    i.f9941f.u((String) packageListInfo.f7945e.get(i9), "cota_per_md5");
                    f.f9938f.m("cota_id");
                    f.f9938f.m("cota_type");
                    f.f9938f.m("cota_size");
                    f.f9938f.m("cota_url");
                    f.f9938f.m("cota_active_url");
                    f.f9938f.m("cota_streaming_property_files");
                    f.f9938f.m("cota_streaming_extra_params");
                    f.f9938f.m("cota_streaming_properties");
                    f.f9938f.m("cota_codeversion");
                    f.f9938f.m("cota_codename");
                    f.f9938f.m("cota_packagename");
                    f.f9938f.m("cota_md5");
                    f.f9938f.m("app_show_cota_version");
                    f.f9938f.m("image_path");
                    ic.b bVar = ic.b.f9933g;
                    bVar.getClass();
                    try {
                        bVar.f9934a.getContentResolver().delete(c.f9935a, "type=11", null);
                    } catch (Exception e3) {
                        l.d("DbHelper", "remove type failed: " + e3.toString());
                    }
                    f.f9938f.p("clear_data_query_again", true);
                    l.c("CotaPackageHelper", "try times upper 3times.");
                    return;
                }
                return;
            }
        }
    }

    public final void f() {
        boolean z10;
        ArrayList arrayList;
        boolean z11 = false;
        if (!f.f9938f.c("android_cross_version", false)) {
            l.c("CotaPackageHelper", "not cross android version pass mount cota.");
            return;
        }
        PackageListInfo packageListInfoC = ic.b.f9933g.c();
        if (packageListInfoC == null || (arrayList = packageListInfoC.f7951p) == null) {
            l.d("CotaPackageHelper", "package info or path is null.");
            z10 = false;
        } else {
            z10 = false;
            for (int i9 = 0; i9 < arrayList.size(); i9++) {
                z10 = ((Integer) packageListInfoC.c.get(i9)).intValue() == 11;
                if (z10) {
                    this.c = (String) arrayList.get(i9);
                    break;
                }
            }
        }
        if (!z10) {
            l.c("CotaPackageHelper", "has not cota package.");
            return;
        }
        l.c("CotaPackageHelper", "start copy cota package.");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (TextUtils.isEmpty(this.c) || !new File(this.c).exists()) {
            l.d("CotaPackageHelper", "cota package path is empty or not exists.");
        } else {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(Environment.getDataDirectory());
            String strP = e.p(sb2, File.separator, "cota");
            String str = this.c;
            e9.a.g0();
            try {
                ZipFile zipFile = new ZipFile(str);
                try {
                    Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
                    while (enumerationEntries.hasMoreElements()) {
                        ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                        String name = zipEntryNextElement.getName();
                        String str2 = strP + File.separator + "ota_" + name.substring(name.lastIndexOf("/") + 1);
                        if (!zipEntryNextElement.isDirectory()) {
                            l.g("CotaPackageHelper", "unzip path：" + str2);
                            BufferedInputStream bufferedInputStream = new BufferedInputStream(zipFile.getInputStream(zipEntryNextElement));
                            try {
                                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(str2));
                                try {
                                    FileUtils.copy(bufferedInputStream, bufferedOutputStream);
                                    if (str2.contains(".img")) {
                                        f.f9938f.u(str2, "image_path");
                                    }
                                    bufferedOutputStream.close();
                                    bufferedInputStream.close();
                                } catch (Throwable th) {
                                    try {
                                        bufferedOutputStream.close();
                                    } catch (Throwable th2) {
                                        th.addSuppressed(th2);
                                    }
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                try {
                                    bufferedInputStream.close();
                                } catch (Throwable th4) {
                                    th3.addSuppressed(th4);
                                }
                                throw th3;
                            }
                        }
                    }
                    zipFile.close();
                    z11 = true;
                } catch (Throwable th5) {
                    try {
                        zipFile.close();
                    } catch (Throwable th6) {
                        th5.addSuppressed(th6);
                    }
                    throw th5;
                }
            } catch (Exception e3) {
                dc.a.o(e3, new StringBuilder("unZipFile.Exception = "), "CotaPackageHelper");
            }
            this.d = System.currentTimeMillis() - jCurrentTimeMillis;
        }
        if (z11) {
            try {
                final long jCurrentTimeMillis2 = System.currentTimeMillis();
                final CountDownLatch countDownLatch = new CountDownLatch(1);
                new Thread(new Runnable() { // from class: hc.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i10;
                        b bVar = this.f9618a;
                        long j2 = jCurrentTimeMillis2;
                        CountDownLatch countDownLatch2 = countDownLatch;
                        bVar.getClass();
                        l.c("CotaPackageHelper", "start to mountCota.");
                        String strI = f.f9938f.i("image_path");
                        String strI2 = f.f9938f.i("new_otaVersion");
                        String strI3 = f.f9938f.i("cota_codename");
                        String strI4 = f.f9938f.i("cota_codeversion");
                        String strI5 = f.f9938f.i("cota_packagename");
                        Bundle bundle = new Bundle();
                        bundle.putString("image_path", strI);
                        bundle.putString("ota_codeversion", strI2);
                        bundle.putString("cota_codename", strI3);
                        bundle.putString("cota_codeversion", strI4);
                        bundle.putString("cota_packagename", strI5);
                        try {
                            OplusOperatorManager.class.getDeclaredMethod("mountCotaImage", Bundle.class).invoke(OplusOperatorManager.getInstance(), bundle);
                            l.c("OsVersionDepDecoupling", "mount success.");
                            i10 = 0;
                        } catch (Exception e10) {
                            l.d("OsVersionDepDecoupling", "mountCotaImage failed:" + e10.toString());
                            i10 = 2;
                        }
                        bVar.f9621b = i10;
                        bVar.f9622e = System.currentTimeMillis() - j2;
                        countDownLatch2.countDown();
                    }
                }, "mount_cota").start();
                this.f9621b = countDownLatch.await(10L, TimeUnit.SECONDS) ? this.f9621b : 3;
                l.c("CotaPackageHelper", "mount end result:" + this.f9621b);
            } catch (Exception e10) {
                l.d("CotaPackageHelper", "mount image failed:" + e10.toString());
            }
        } else {
            this.f9621b = 1;
            l.d("CotaPackageHelper", "copy cota package failed, not need to mount");
        }
        dc.a.r(new StringBuilder("copy file and mount finish. result:"), this.f9621b, "CotaPackageHelper");
        String strI = f.f9938f.i("cota_packagename");
        long jG = f.f9938f.g("cota_size", -1L);
        Context context = this.f9620a;
        int i10 = this.f9621b;
        long j2 = this.d;
        long j3 = this.f9622e;
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put("cota_mount_result", String.valueOf(i10));
        arrayMap.put("cota_copy_consume_time", String.valueOf(j2));
        arrayMap.put("cota_mount_consume_time", String.valueOf(j3));
        arrayMap.put("cota_package_name", strI);
        arrayMap.put("cota_size", String.valueOf(jG));
        ed.a.g(arrayMap);
        dc.a.d(arrayMap, new StringBuilder("report cota mount: "), "DcsUtil", "2002").onCommon(context, "ota_report", "cota_mount_data", arrayMap);
    }
}
