package cc;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Process;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Base64;
import com.google.gson.h;
import com.platform.usercenter.network.header.UCHeaderHelperV2;
import com.platform.usercenter.tools.device.UCDeviceInfoUtil;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public final class b extends a8.e {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final String[] f2896p = {"/ueventd.android_x86.rc", "/init.android_x86.rc", "/fstab.android_x86"};

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final TreeMap f2897q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final String[] f2898r;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2899h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f2900i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f2901j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f2902k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f2903l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f2904m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f2905n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f2906o;

    static {
        TreeMap treeMap = new TreeMap();
        f2897q = treeMap;
        treeMap.put("LUDASHI", new String[]{"/system/bin/ludashi-prop", "/system/etc/init.ludashi.sh"});
        treeMap.put("MUMU", new String[]{"/system/etc/mumu-configs/device-prop-configs/mumu.config"});
        treeMap.put("TIANTIAN", new String[]{"/system/etc/init.tiantian.sh", "/system/lib/egl/libEGL_tiantianVM.so", "/system/lib/egl/libGLESv1_CM_tiantianVM.so", "/system/lib/egl/libGLESv2_tiantianVM.so"});
        treeMap.put("NOX", new String[]{"/system/bin/nox-prop", "/system/bin/nox-vbox-sf", "/system/bin/noxd", "/system/lib/libnoxd.so", "/system/app/Helper/NoxHelp_zh.apk", "/data/property/persist.nox.model"});
        treeMap.put("DROID4X", new String[]{"/system/bin/droid4x", "/system/bin/droid4x-prop", "/system/bin/droid4x-vbox-sf", "/system/bin/droid4x_setprop"});
        treeMap.put("MEMU", new String[]{"/data/misc/profiles/cur/0/com.microvirt.memuime", "/data/misc/profiles/ref/com.microvirt.memuime"});
        treeMap.put("TENCENT", new String[]{"/system/lib/egl/libEGL_tencent.so", "/system/lib/egl/libGLESv2_tencent.so", "/system/lib64/egl/libEGL_tencent.so", "/system/lib64/egl/libGLESv2_tencent.so"});
        f2898r = new String[]{"ZGUucm9idi5hbmRyb2lkLnhwb3NlZC5pbnN0YWxsZXI=\n", "Y29tLnNhdXJpay5zdWJzdHJhdGU=\n"};
    }

    @Override // a8.e
    public final void R(h hVar) {
        h hVar2 = new h();
        hVar2.i(Boolean.valueOf(this.f2899h), "isRoot");
        hVar2.i(Boolean.valueOf(this.f2904m), "isVirtual");
        hVar2.k("vmApp", this.f2900i);
        hVar2.i(Boolean.valueOf(this.f2901j), "hookFrame");
        hVar2.i(Boolean.valueOf(this.f2902k), "hookMethods");
        hVar2.i(Boolean.valueOf(this.f2903l), "isFileExist");
        hVar2.i(Boolean.valueOf(this.f2905n), "OSisDebuggable");
        hVar2.j("roSecure", Integer.valueOf(this.f2906o));
        hVar.h("EnvInfo", hVar2);
    }

    /* JADX WARN: Code duplicated, block: B:231:0x0414 A[Catch: Exception -> 0x0477, TryCatch #4 {Exception -> 0x0477, blocks: (B:229:0x040a, B:231:0x0414, B:232:0x0417, B:234:0x0423, B:235:0x0426, B:237:0x042f, B:238:0x0432, B:240:0x0437, B:242:0x043f, B:246:0x0448, B:245:0x0447), top: B:270:0x040a }] */
    /* JADX WARN: Code duplicated, block: B:232:0x0417 A[Catch: Exception -> 0x0477, TryCatch #4 {Exception -> 0x0477, blocks: (B:229:0x040a, B:231:0x0414, B:232:0x0417, B:234:0x0423, B:235:0x0426, B:237:0x042f, B:238:0x0432, B:240:0x0437, B:242:0x043f, B:246:0x0448, B:245:0x0447), top: B:270:0x040a }] */
    /* JADX WARN: Code duplicated, block: B:234:0x0423 A[Catch: Exception -> 0x0477, TryCatch #4 {Exception -> 0x0477, blocks: (B:229:0x040a, B:231:0x0414, B:232:0x0417, B:234:0x0423, B:235:0x0426, B:237:0x042f, B:238:0x0432, B:240:0x0437, B:242:0x043f, B:246:0x0448, B:245:0x0447), top: B:270:0x040a }] */
    /* JADX WARN: Code duplicated, block: B:235:0x0426 A[Catch: Exception -> 0x0477, TryCatch #4 {Exception -> 0x0477, blocks: (B:229:0x040a, B:231:0x0414, B:232:0x0417, B:234:0x0423, B:235:0x0426, B:237:0x042f, B:238:0x0432, B:240:0x0437, B:242:0x043f, B:246:0x0448, B:245:0x0447), top: B:270:0x040a }] */
    /* JADX WARN: Code duplicated, block: B:237:0x042f A[Catch: Exception -> 0x0477, TryCatch #4 {Exception -> 0x0477, blocks: (B:229:0x040a, B:231:0x0414, B:232:0x0417, B:234:0x0423, B:235:0x0426, B:237:0x042f, B:238:0x0432, B:240:0x0437, B:242:0x043f, B:246:0x0448, B:245:0x0447), top: B:270:0x040a }] */
    /* JADX WARN: Code duplicated, block: B:238:0x0432 A[Catch: Exception -> 0x0477, TryCatch #4 {Exception -> 0x0477, blocks: (B:229:0x040a, B:231:0x0414, B:232:0x0417, B:234:0x0423, B:235:0x0426, B:237:0x042f, B:238:0x0432, B:240:0x0437, B:242:0x043f, B:246:0x0448, B:245:0x0447), top: B:270:0x040a }] */
    /* JADX WARN: Code duplicated, block: B:240:0x0437 A[Catch: Exception -> 0x0477, TryCatch #4 {Exception -> 0x0477, blocks: (B:229:0x040a, B:231:0x0414, B:232:0x0417, B:234:0x0423, B:235:0x0426, B:237:0x042f, B:238:0x0432, B:240:0x0437, B:242:0x043f, B:246:0x0448, B:245:0x0447), top: B:270:0x040a }] */
    /* JADX WARN: Code duplicated, block: B:242:0x043f A[Catch: Exception -> 0x0477, TryCatch #4 {Exception -> 0x0477, blocks: (B:229:0x040a, B:231:0x0414, B:232:0x0417, B:234:0x0423, B:235:0x0426, B:237:0x042f, B:238:0x0432, B:240:0x0437, B:242:0x043f, B:246:0x0448, B:245:0x0447), top: B:270:0x040a }] */
    /* JADX WARN: Code duplicated, block: B:244:0x0445  */
    /* JADX WARN: Code duplicated, block: B:245:0x0447 A[Catch: Exception -> 0x0477, TryCatch #4 {Exception -> 0x0477, blocks: (B:229:0x040a, B:231:0x0414, B:232:0x0417, B:234:0x0423, B:235:0x0426, B:237:0x042f, B:238:0x0432, B:240:0x0437, B:242:0x043f, B:246:0x0448, B:245:0x0447), top: B:270:0x040a }] */
    /* JADX WARN: Code duplicated, block: B:248:0x046e  */
    /* JADX WARN: Code duplicated, block: B:251:0x0473  */
    /* JADX WARN: Code duplicated, block: B:257:0x0486  */
    /* JADX WARN: Code duplicated, block: B:311:0x046f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:312:0x046f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:6:0x0012 A[EDGE_INSN: B:6:0x0012->B:19:0x0052 BREAK  A[LOOP:14: B:13:0x003f->B:17:0x004f]] */
    /* JADX WARN: Instruction removed from duplicated block: B:238:0x0432, please report this as an issue */
    @Override // a8.e
    public final void r(Context context) throws Throwable {
        boolean z10;
        File[] fileArrListFiles;
        String str;
        String strL;
        String strT;
        String[] strArrSplit;
        int i9;
        int i10;
        int iLastIndexOf;
        int i11;
        String strSubstring;
        BufferedReader bufferedReader;
        StringBuffer stringBuffer;
        BufferedReader bufferedReader2;
        String str2 = Build.TAGS;
        if (str2 != null && str2.contains("test-keys")) {
            z10 = true;
            break;
        }
        try {
            if (new File("/system/app/Superuser.apk").exists()) {
                z10 = true;
                break;
            }
            String[] strArr = {"/sbin/su", "/system/bin/su", "/system/xbin/su", "/data/local/xbin/su", "/data/local/bin/su", "/system/sd/xbin/su", "/system/bin/failsafe/su", "/data/local/su"};
            int i12 = 0;
            while (true) {
                if (i12 >= 8) {
                    z10 = false;
                    break;
                } else {
                    if (new File(strArr[i12]).exists()) {
                        z10 = true;
                        break;
                    }
                    i12++;
                }
            }
        } catch (Exception e3) {
            a.a.q(e3.toString());
        }
        this.f2899h = z10;
        TreeMap treeMap = f2897q;
        Iterator it = treeMap.keySet().iterator();
        loop0: while (true) {
            if (!it.hasNext()) {
                File file = new File("/");
                String[] strArr2 = f2896p;
                if (!file.isDirectory() || (fileArrListFiles = file.listFiles()) == null) {
                    break;
                    break;
                }
                loop12: for (File file2 : fileArrListFiles) {
                    String path = file2.getPath();
                    int i13 = 0;
                    while (true) {
                        if (i13 < 3) {
                            if (path.equals(strArr2[i13])) {
                                this.f2900i = "LEIDIAN";
                                break;
                            }
                            i13++;
                        }
                    }
                }
                break;
            }
            String str3 = (String) it.next();
            for (String str4 : (String[]) treeMap.get(str3)) {
                File file3 = new File(str4);
                if (file3.exists() || file3.length() > 0) {
                    this.f2900i = str3;
                    break loop0;
                }
            }
        }
        PackageManager packageManager = context.getPackageManager();
        String[] strArr3 = f2898r;
        int length = strArr3.length;
        int i14 = 0;
        while (true) {
            if (i14 >= length) {
                this.f2901j = false;
                break;
            }
            try {
                packageManager.getApplicationInfo(new String(Base64.decode(strArr3[i14].getBytes("UTF-8"), 0)), 0);
                this.f2901j = true;
                break;
            } catch (Exception unused) {
                i14++;
            }
        }
        try {
            throw new Exception("blah");
        } catch (Exception e10) {
            int i15 = 0;
            boolean z11 = false;
            for (StackTraceElement stackTraceElement : e10.getStackTrace()) {
                if (stackTraceElement.getClassName().equals("com.android.internal.os.ZygoteInit") && (i15 = i15 + 1) == 2) {
                    a.a.q("Substrate is active on the device.");
                    z11 = true;
                }
                if (stackTraceElement.getClassName().equals("com.saurik.substrate.MS$2") && stackTraceElement.getMethodName().equals("invoked")) {
                    a.a.q("A method on the stack trace has been hooked using Substrate.");
                    z11 = true;
                }
                if (stackTraceElement.getClassName().equals("de.robv.android.xposed.XposedBridge") && stackTraceElement.getMethodName().equals("main")) {
                    a.a.q("Xposed is active on the device.");
                    z11 = true;
                }
                if (stackTraceElement.getClassName().equals("de.robv.android.xposed.XposedBridge") && stackTraceElement.getMethodName().equals("handleHookedMethod")) {
                    a.a.q("A method on the stack trace has been hooked using Xposed.");
                    z11 = true;
                }
            }
            try {
                try {
                    HashSet<String> hashSet = new HashSet();
                    BufferedReader bufferedReader3 = new BufferedReader(new FileReader("/proc/" + Process.myPid() + "/maps"));
                    while (true) {
                        String line = bufferedReader3.readLine();
                        if (line == null) {
                            break;
                        } else if (line.endsWith(".so") || line.endsWith(".jar")) {
                            hashSet.add(line.substring(line.lastIndexOf(" ") + 1));
                        }
                    }
                    for (String str5 : hashSet) {
                        if (str5.contains("com.saurik.substrate")) {
                            a.a.q("Substrate shared object found: " + str5);
                            z11 = true;
                        }
                        if (str5.contains("XposedBridge.jar")) {
                            a.a.q("Xposed JAR found: " + str5);
                            z11 = true;
                        }
                    }
                    bufferedReader3.close();
                    while (true) {
                        String line2 = bufferedReader2.readLine();
                        if (line2 == null) {
                            break;
                        } else {
                            stringBuffer.append(line2);
                        }
                    }
                } catch (Exception e11) {
                    a.a.q(e11.toString());
                }
                Process processStart = new ProcessBuilder("/system/bin/cat", UCDeviceInfoUtil.PROC_CPU_INFO).start();
                stringBuffer = new StringBuffer();
                bufferedReader2 = new BufferedReader(new InputStreamReader(processStart.getInputStream(), UCHeaderHelperV2.UTF_8));
                bufferedReader2.close();
                String lowerCase = stringBuffer.toString().toLowerCase();
                if (lowerCase.contains("intel") || lowerCase.contains("amd")) {
                    this.f2903l = true;
                } else {
                    String str6 = Build.PRODUCT;
                    if (str6.contains("sdk") || str6.contains("sdk_x86") || str6.contains("sdk_google") || str6.contains("Andy") || str6.contains("Droid4X") || str6.contains("nox") || str6.contains("vbox86p")) {
                        this.f2903l = true;
                    } else {
                        String str7 = Build.MANUFACTURER;
                        if (str7.equals("Genymotion") || str7.contains("Andy") || str7.contains("nox") || str7.contains("TiantianVM") || Build.BRAND.contains("Andy")) {
                            this.f2903l = true;
                        } else {
                            String str8 = Build.DEVICE;
                            if (str8.contains("Andy") || str8.contains("Droid4X") || str8.contains("nox") || str8.contains("vbox86p")) {
                                this.f2903l = true;
                            } else {
                                String str9 = Build.MODEL;
                                if (str9.contains("Emulator") || str9.equals("google_sdk") || str9.contains("Droid4X") || str9.contains("TiantianVM") || str9.contains("Andy") || str9.equals("Android SDK built for x86_64") || str9.equals("Android SDK built for x86")) {
                                    this.f2903l = true;
                                } else {
                                    String str10 = Build.HARDWARE;
                                    if (str10.equals("vbox86") || str10.contains("nox") || str10.contains("ttVM_x86")) {
                                        this.f2903l = true;
                                    } else {
                                        String str11 = Build.FINGERPRINT;
                                        if (str11.contains("generic/sdk/generic") || str11.contains("generic_x86/sdk_x86/generic_x86") || str11.contains("Andy") || str11.contains("ttVM_Hdragon") || str11.contains("generic/google_sdk/generic") || str11.contains("vbox86p") || str11.contains("generic/vbox86p/vbox86p")) {
                                            this.f2903l = true;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            } catch (Exception e12) {
                a.a.q(e12.toString());
            }
            this.f2902k = z11;
            if (TextUtils.isEmpty("kge&ya`gg&eioak")) {
                str = "";
            } else {
                byte[] bytes = "kge&ya`gg&eioak".getBytes();
                int length2 = bytes.length;
                for (int i16 = 0; i16 < length2; i16++) {
                    bytes[i16] = (byte) (bytes[i16] ^ 8);
                }
                str = new String(bytes);
            }
            String[] strArr4 = {"com.bly.dkplat", "com.lbe.parallel", "com.excelliance.dualaid", "com.lody.virtual", str};
            String path2 = context.getFilesDir().getPath();
            boolean z12 = false;
            for (int i17 = 0; i17 < 5; i17++) {
                if (path2.contains(strArr4[i17])) {
                    z12 = true;
                }
            }
            try {
                bufferedReader = new BufferedReader(new FileReader("/proc/self/maps"));
                bufferedReader.close();
            } catch (Exception e13) {
                a.a.q(e13.toString());
            }
            try {
                while (true) {
                    try {
                        String line3 = bufferedReader.readLine();
                        if (line3 == null) {
                            break;
                        }
                        for (int i18 = 0; i18 < 5; i18++) {
                            if (line3.contains(strArr4[i18])) {
                                z12 = true;
                            }
                        }
                        strL = u4.d.L();
                        if (TextUtils.isEmpty(strL)) {
                            this.f2904m = z12;
                        } else {
                            strT = u4.d.t("ps");
                            if (TextUtils.isEmpty(strT)) {
                                this.f2904m = z12;
                            } else {
                                strArrSplit = strT.split("\n");
                                if (strArrSplit.length <= 0) {
                                    this.f2904m = z12;
                                } else {
                                    i10 = 0;
                                    for (String str12 : strArrSplit) {
                                        if (!str12.contains(strL)) {
                                            iLastIndexOf = str12.lastIndexOf(" ");
                                            if (iLastIndexOf <= 0) {
                                                i11 = 0;
                                            } else {
                                                i11 = iLastIndexOf + 1;
                                            }
                                            strSubstring = str12.substring(i11, str12.length());
                                            Locale locale = Locale.CHINA;
                                            if (new File("/data/data/" + strSubstring).exists()) {
                                                i10++;
                                            }
                                        }
                                    }
                                    if (i10 > 1) {
                                        z12 = true;
                                    }
                                    this.f2904m = z12;
                                }
                            }
                        }
                        this.f2905n = Settings.Secure.getInt(context.getContentResolver(), "adb_enabled", 0) > 0;
                        Class<?> cls = Class.forName("android.os.SystemProperties");
                        this.f2906o = ((Integer) cls.getMethod("getInt", String.class, Integer.TYPE).invoke(cls, "ro.secure", -1)).intValue();
                        return;
                    } catch (Throwable th) {
                        try {
                            bufferedReader.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                    a.a.q(e13.toString());
                }
                Class<?> cls2 = Class.forName("android.os.SystemProperties");
                this.f2906o = ((Integer) cls2.getMethod("getInt", String.class, Integer.TYPE).invoke(cls2, "ro.secure", -1)).intValue();
                return;
            } catch (Exception e14) {
                a.a.q(e14.toString());
                this.f2906o = -1;
                return;
            }
            try {
                strL = u4.d.L();
                if (TextUtils.isEmpty(strL)) {
                    this.f2904m = z12;
                } else {
                    strT = u4.d.t("ps");
                    if (TextUtils.isEmpty(strT)) {
                        this.f2904m = z12;
                    } else {
                        strArrSplit = strT.split("\n");
                        if (strArrSplit.length <= 0) {
                            this.f2904m = z12;
                        } else {
                            i10 = 0;
                            while (i9 < r5) {
                                if (!str12.contains(strL)) {
                                    iLastIndexOf = str12.lastIndexOf(" ");
                                    if (iLastIndexOf <= 0) {
                                        i11 = 0;
                                    } else {
                                        i11 = iLastIndexOf + 1;
                                    }
                                    strSubstring = str12.substring(i11, str12.length());
                                    Locale locale2 = Locale.CHINA;
                                    if (new File("/data/data/" + strSubstring).exists()) {
                                        i10++;
                                    }
                                }
                            }
                            if (i10 > 1) {
                                z12 = true;
                            }
                            this.f2904m = z12;
                        }
                    }
                }
            } catch (Exception unused2) {
                this.f2904m = z12;
            }
            this.f2905n = Settings.Secure.getInt(context.getContentResolver(), "adb_enabled", 0) > 0;
        }
    }
}
