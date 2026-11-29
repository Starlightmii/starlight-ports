package com.oplus.ota.opex;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningDetails;
import android.content.pm.SigningInfo;
import android.os.SystemProperties;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Log;
import com.coui.appcompat.progressbar.o;
import com.oplus.ota.db.PackageListInfo;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.attribute.PosixFilePermission;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.j;
import kotlin.n;
import kotlin.text.Regex;
import kotlin.text.v;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public abstract class f {
    public static void a(String str) {
        File[] fileArrListFiles;
        if (TextUtils.isEmpty(str) || (fileArrListFiles = new File(str).listFiles()) == null || fileArrListFiles.length == 0) {
            return;
        }
        n8.g.k(str);
        n8.g.l(str, new PosixFilePermission[]{PosixFilePermission.OWNER_READ, PosixFilePermission.OWNER_WRITE, PosixFilePermission.OWNER_EXECUTE, PosixFilePermission.GROUP_READ, PosixFilePermission.GROUP_WRITE, PosixFilePermission.GROUP_EXECUTE});
        for (File file : fileArrListFiles) {
            n8.g.k(file.getAbsolutePath());
            n8.g.l(file.getAbsolutePath(), new PosixFilePermission[]{PosixFilePermission.OWNER_READ, PosixFilePermission.OWNER_WRITE, PosixFilePermission.OWNER_EXECUTE, PosixFilePermission.GROUP_READ, PosixFilePermission.GROUP_WRITE, PosixFilePermission.GROUP_EXECUTE});
            if (file.isDirectory()) {
                String absolutePath = file.getAbsolutePath();
                j.f(absolutePath, "getAbsolutePath(...)");
                a(absolutePath);
            }
        }
    }

    public static ArrayList b(Context context, PackageListInfo packageListInfo) {
        l.c("OpexPackageHelper", "start copy opex package.");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = packageListInfo.f7943a;
        if (arrayList2.size() == 0) {
            l.c("OpexPackageHelper", "opexInfo is null, copy failed.");
            return arrayList;
        }
        int size = arrayList2.size();
        for (int i9 = 0; i9 < size; i9++) {
            Integer num = (Integer) packageListInfo.c.get(i9);
            if (num != null && num.intValue() == 20) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                d dVar = new d();
                Object obj = arrayList2.get(i9);
                j.f(obj, "get(...)");
                dVar.f8051a = (String) obj;
                Object obj2 = packageListInfo.f7944b.get(i9);
                j.f(obj2, "get(...)");
                dVar.f8052b = (String) obj2;
                dVar.c = String.valueOf(packageListInfo.d.get(i9));
                String strName = e(context, packageListInfo, i9, false).name();
                j.g(strName, "<set-?>");
                dVar.d = strName;
                String strValueOf = String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis);
                j.g(strValueOf, "<set-?>");
                dVar.f8053e = strValueOf;
                arrayList.add(dVar);
            }
        }
        return arrayList;
    }

    public static boolean c(int i9, Context context, String str, String str2, String str3) {
        File file;
        if (TextUtils.isEmpty(str) || !new File(str).exists()) {
            l.d("OpexPackageHelper", "opex package path is empty or not exists.");
            return false;
        }
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            l.d("OpexPackageHelper", "opex copy failed. opexBusinessCode or opexVersionCode is null");
            return false;
        }
        String str4 = File.separator;
        StringBuilder sbL = dc.a.l("/data/oplus/os/opex/mount", str4, str2, str4, str3);
        sbL.append(str4);
        String string = sbL.toString();
        File file2 = new File(string);
        if (!file2.exists() && !file2.mkdirs()) {
            l.d("OpexPackageHelper", "targetFileDir mkdir error");
            return false;
        }
        if (20 == i9) {
            file = new File(string + str2 + "_" + str3 + ".zip");
        } else {
            file = new File(string + str2 + "_" + str3 + ".opex");
        }
        File file3 = new File(str);
        if (file.exists()) {
            l.d("OpexPackageHelper", "targetFile already exist, sau opex create the file");
            return true;
        }
        boolean zX = n8.g.x(file3, file);
        a("/data/oplus/os/opex/");
        String absolutePath = file.getAbsolutePath();
        j.f(absolutePath, "getAbsolutePath(...)");
        if (r(context, absolutePath)) {
            return zX;
        }
        l.d("OpexPackageHelper", "targetFile verifySignature failed! copy failed");
        file.delete();
        return false;
    }

    public static ArrayList d(Context context) {
        l.c("OpexPackageHelper", "start copy opex package.");
        ArrayList arrayList = new ArrayList();
        PackageListInfo packageListInfoH = ic.b.f9933g.h();
        if (packageListInfoH == null || packageListInfoH.f7943a.size() == 0) {
            l.c("OpexPackageHelper", "opexInfo is null, copy failed.");
            return arrayList;
        }
        int size = packageListInfoH.f7943a.size();
        for (int i9 = 0; i9 < size; i9++) {
            Integer num = (Integer) packageListInfoH.c.get(i9);
            if (num != null && num.intValue() == 20) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                d dVar = new d();
                Object obj = packageListInfoH.f7943a.get(i9);
                j.f(obj, "get(...)");
                dVar.f8051a = (String) obj;
                Object obj2 = packageListInfoH.f7944b.get(i9);
                j.f(obj2, "get(...)");
                dVar.f8052b = (String) obj2;
                dVar.c = String.valueOf(packageListInfoH.d.get(i9));
                String strName = e(context, packageListInfoH, i9, true).name();
                j.g(strName, "<set-?>");
                dVar.d = strName;
                String strValueOf = String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis);
                j.g(strValueOf, "<set-?>");
                dVar.f8053e = strValueOf;
                arrayList.add(dVar);
            }
        }
        return arrayList;
    }

    public static OpexPackageHelper$OpexCopyResultCode e(Context context, PackageListInfo packageListInfo, int i9, boolean z10) {
        OpexPackageHelper$OpexCopyResultCode opexPackageHelper$OpexCopyResultCode = OpexPackageHelper$OpexCopyResultCode.SUCCESS;
        l.c("OpexPackageHelper", "start copySingleOpexPackage " + packageListInfo);
        if (TextUtils.isEmpty((CharSequence) packageListInfo.f7951p.get(i9))) {
            return OpexPackageHelper$OpexCopyResultCode.FAILED_FILE_PATH_EMPTY;
        }
        Object obj = packageListInfo.f7951p.get(i9);
        j.f(obj, "get(...)");
        Object obj2 = packageListInfo.c.get(i9);
        j.f(obj2, "get(...)");
        OpexPackageHelper$OpexCopyResultCode opexPackageHelper$OpexCopyResultCodeQ = q(context, ((Number) obj2).intValue(), (String) obj);
        OpexPackageHelper$OpexCopyResultCode opexPackageHelper$OpexCopyResultCode2 = OpexPackageHelper$OpexCopyResultCode.SUCCESS;
        if (opexPackageHelper$OpexCopyResultCodeQ == opexPackageHelper$OpexCopyResultCode2) {
            Object obj3 = packageListInfo.f7951p.get(i9);
            j.f(obj3, "get(...)");
            Object obj4 = packageListInfo.f7943a.get(i9);
            j.f(obj4, "get(...)");
            Object obj5 = packageListInfo.f7944b.get(i9);
            j.f(obj5, "get(...)");
            Object obj6 = packageListInfo.c.get(i9);
            j.f(obj6, "get(...)");
            if (!c(((Number) obj6).intValue(), context, (String) obj3, (String) obj4, (String) obj5)) {
                return OpexPackageHelper$OpexCopyResultCode.FAILED_COPY_FAIL;
            }
        }
        if (opexPackageHelper$OpexCopyResultCodeQ == opexPackageHelper$OpexCopyResultCode2) {
            Object obj7 = packageListInfo.f7943a.get(i9);
            j.f(obj7, "get(...)");
            Object obj8 = packageListInfo.f7944b.get(i9);
            j.f(obj8, "get(...)");
            p((String) obj7, (String) obj8);
            if (z10) {
                Object obj9 = packageListInfo.f7943a.get(i9);
                j.f(obj9, "get(...)");
                String str = (String) obj9;
                Object obj10 = packageListInfo.f7944b.get(i9);
                j.f(obj10, "get(...)");
                String str2 = (String) obj10;
                HashSet hashSetJ = j();
                hashSetJ.add(str + "_" + str2);
                ic.f.f9938f.t(hashSetJ, "opexOtaMountRecord");
                l.c("OpexPackageHelper", "save ota opex mount record: " + str + ", " + str2);
            }
        }
        return opexPackageHelper$OpexCopyResultCodeQ;
    }

    public static ArrayList f(Context context) {
        PackageListInfo packageListInfo;
        int i9;
        OpexPackageHelper$OpexCopyResultCode opexPackageHelper$OpexCopyResultCode;
        j.g(context, "context");
        l.c("OpexPackageHelper", "start copy sota opex package.");
        ArrayList arrayList = new ArrayList();
        PackageListInfo packageListInfoJ = ic.b.f9933g.j();
        if (packageListInfoJ == null || packageListInfoJ.f7943a.size() == 0) {
            l.c("OpexPackageHelper", "opexInfo is null, copy failed.");
            return arrayList;
        }
        int size = packageListInfoJ.f7943a.size();
        int i10 = 0;
        while (i10 < size) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            d dVar = new d();
            Object obj = packageListInfoJ.f7943a.get(i10);
            j.f(obj, "get(...)");
            dVar.f8051a = (String) obj;
            Object obj2 = packageListInfoJ.f7944b.get(i10);
            j.f(obj2, "get(...)");
            dVar.f8052b = (String) obj2;
            dVar.c = String.valueOf(packageListInfoJ.d.get(i10));
            OpexPackageHelper$OpexCopyResultCode opexPackageHelper$OpexCopyResultCode2 = OpexPackageHelper$OpexCopyResultCode.SUCCESS;
            l.c("OpexPackageHelper", "start copySingleSotaOpexPackage " + packageListInfoJ);
            if (TextUtils.isEmpty((CharSequence) packageListInfoJ.f7951p.get(i10))) {
                opexPackageHelper$OpexCopyResultCode = OpexPackageHelper$OpexCopyResultCode.FAILED_FILE_PATH_EMPTY;
                packageListInfo = packageListInfoJ;
                i9 = size;
            } else {
                ArrayList arrayList2 = packageListInfoJ.f7951p;
                Object obj3 = arrayList2.get(i10);
                j.f(obj3, "get(...)");
                ArrayList arrayList3 = packageListInfoJ.c;
                Object obj4 = arrayList3.get(i10);
                j.f(obj4, "get(...)");
                OpexPackageHelper$OpexCopyResultCode opexPackageHelper$OpexCopyResultCodeQ = q(context, ((Number) obj4).intValue(), (String) obj3);
                OpexPackageHelper$OpexCopyResultCode opexPackageHelper$OpexCopyResultCode3 = OpexPackageHelper$OpexCopyResultCode.SUCCESS;
                ArrayList arrayList4 = packageListInfoJ.f7944b;
                ArrayList arrayList5 = packageListInfoJ.f7943a;
                if (opexPackageHelper$OpexCopyResultCodeQ == opexPackageHelper$OpexCopyResultCode3) {
                    Object obj5 = arrayList2.get(i10);
                    j.f(obj5, "get(...)");
                    packageListInfo = packageListInfoJ;
                    Object obj6 = arrayList5.get(i10);
                    j.f(obj6, "get(...)");
                    i9 = size;
                    Object obj7 = arrayList4.get(i10);
                    j.f(obj7, "get(...)");
                    Object obj8 = arrayList3.get(i10);
                    j.f(obj8, "get(...)");
                    if (!c(((Number) obj8).intValue(), context, (String) obj5, (String) obj6, (String) obj7)) {
                        opexPackageHelper$OpexCopyResultCode = OpexPackageHelper$OpexCopyResultCode.FAILED_COPY_FAIL;
                    }
                } else {
                    packageListInfo = packageListInfoJ;
                    i9 = size;
                }
                if (opexPackageHelper$OpexCopyResultCodeQ == opexPackageHelper$OpexCopyResultCode3) {
                    Object obj9 = arrayList5.get(i10);
                    j.f(obj9, "get(...)");
                    Object obj10 = arrayList4.get(i10);
                    j.f(obj10, "get(...)");
                    p((String) obj9, (String) obj10);
                }
                opexPackageHelper$OpexCopyResultCode = opexPackageHelper$OpexCopyResultCodeQ;
            }
            String strName = opexPackageHelper$OpexCopyResultCode.name();
            j.g(strName, "<set-?>");
            dVar.d = strName;
            String strValueOf = String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis);
            j.g(strValueOf, "<set-?>");
            dVar.f8053e = strValueOf;
            arrayList.add(dVar);
            i10++;
            packageListInfoJ = packageListInfo;
            size = i9;
        }
        return arrayList;
    }

    public static void g(int i9, Context context, ArrayList arrayList) {
        j.g(context, "context");
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put("opex_copy_packages_result_list", arrayList.toString());
        ed.a.g(arrayMap);
        arrayMap.put("package_type", String.valueOf(i9));
        dc.a.d(arrayMap, new StringBuilder("report sendOpexCopyInfoFeedback: "), "DcsUtil", "2002").onCommon(context, "ota_report", "opex_copy_data", arrayMap);
    }

    public static PackageListInfo h(String str) {
        l.c("OpexPackageHelper", "getAllSubOpexList path = ".concat(str));
        File[] fileArrListFiles = new File(str).listFiles();
        PackageListInfo packageListInfo = new PackageListInfo();
        if (fileArrListFiles == null) {
            l.c("OpexPackageHelper", "getAllSubOpexList subFiles = null");
            return null;
        }
        int length = fileArrListFiles.length;
        for (int i9 = 0; i9 < length; i9++) {
            if (fileArrListFiles[i9].isDirectory()) {
                String path = fileArrListFiles[i9].getPath();
                j.f(path, "getPath(...)");
                h(path);
            }
            String name = fileArrListFiles[i9].getName();
            j.f(name, "getName(...)");
            if (v.U(name, "ovl_update", false)) {
                dc.a.p("get opex file = ", fileArrListFiles[i9].getPath(), "OpexPackageHelper");
                if (ec.g.k(fileArrListFiles[i9], "opex.cfg") == null) {
                    l.d("OpexPackageHelper", fileArrListFiles[i9].getPath() + "is not a opex package");
                } else {
                    if (!fileArrListFiles[i9].exists() || !fileArrListFiles[i9].canRead()) {
                        l.d("OpexPackageHelper", "can not access:" + fileArrListFiles[i9].getAbsolutePath());
                        return null;
                    }
                    o oVar = new o(5);
                    oVar.f4501b = fileArrListFiles[i9];
                    a aVarC = oVar.c();
                    if (aVarC == null) {
                        l.d("OpexPackageHelper", "cfg build error:" + fileArrListFiles[i9].getAbsolutePath());
                        return null;
                    }
                    packageListInfo.f7943a.add(aVarC.f8035a);
                    packageListInfo.f7944b.add(String.valueOf(aVarC.f8036b));
                    packageListInfo.d.add(Long.valueOf(fileArrListFiles[i9].length()));
                    packageListInfo.c.add(20);
                    packageListInfo.f7951p.add(fileArrListFiles[i9].getAbsolutePath());
                }
            }
        }
        return packageListInfo;
    }

    public static ArrayList i() {
        final ArrayList arrayList = new ArrayList();
        File file = new File("/data/oplus/os/opex/OpexResult");
        if (!file.exists()) {
            l.i("OpexPackageHelper", "opex result file is not exists.");
            return arrayList;
        }
        if (!file.canRead()) {
            l.d("OpexPackageHelper", "opex result file can not access.");
            return arrayList;
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
            try {
                bufferedReader.lines().forEach(new b(new sf.b() { // from class: com.oplus.ota.opex.OpexPackageHelper$getMountOpexResult$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // sf.b
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((String) obj);
                        return n.f10928a;
                    }

                    public final void invoke(String str) {
                        if (TextUtils.isEmpty(str)) {
                            return;
                        }
                        l.c("OpexPackageHelper", "result: " + str);
                        j.d(str);
                        List<String> listSplit = new Regex("/").split(str, 5);
                        if (listSplit.isEmpty()) {
                            return;
                        }
                        String str2 = listSplit.get(0);
                        e eVar = new e();
                        eVar.f8054a = "";
                        eVar.f8055b = "";
                        eVar.c = false;
                        eVar.d = 0;
                        eVar.f8056e = "";
                        if (j.b(str2, "s")) {
                            eVar.c = true;
                            String str3 = 1 < listSplit.size() ? listSplit.get(1) : "The value for index 1 is undefined";
                            j.g(str3, "<set-?>");
                            eVar.f8054a = str3;
                            String str4 = 2 < listSplit.size() ? listSplit.get(2) : "The value for index 2 is undefined";
                            j.g(str4, "<set-?>");
                            eVar.f8055b = str4;
                        } else {
                            eVar.c = false;
                            String str5 = 1 < listSplit.size() ? listSplit.get(1) : "The value for index 1 is undefined";
                            j.g(str5, "<set-?>");
                            eVar.f8054a = str5;
                            String str6 = 2 < listSplit.size() ? listSplit.get(2) : "The value for index 2 is undefined";
                            j.g(str6, "<set-?>");
                            eVar.f8055b = str6;
                            eVar.d = Integer.parseInt(3 < listSplit.size() ? listSplit.get(3) : "The value for index 3 is undefined") * (-1);
                            String str7 = 4 < listSplit.size() ? listSplit.get(4) : "The value for index 4 is undefined";
                            j.g(str7, "<set-?>");
                            eVar.f8056e = str7;
                        }
                        arrayList.add(eVar);
                    }
                }, 0));
                kotlin.io.b.a(bufferedReader, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    kotlin.io.b.a(bufferedReader, th);
                    throw th2;
                }
            }
        } catch (IOException e3) {
            l.d("OpexPackageHelper", "Exception!" + e3);
        }
        return arrayList;
    }

    public static HashSet j() {
        HashSet hashSet = new HashSet((Set) ic.f.f9938f.h(new HashSet(), "opexOtaMountRecord"));
        l.c("OpexPackageHelper", "ota opex mount record set: " + hashSet);
        return hashSet;
    }

    public static boolean k() {
        PackageListInfo packageListInfoH = ic.b.f9933g.h();
        return packageListInfoH != null && packageListInfoH.f7943a.size() > 0;
    }

    public static boolean l() {
        String str = SystemProperties.get("oplus.ota_opex.done", "0");
        j.f(str, "get(...)");
        return j.b(str, "1");
    }

    public static boolean m() {
        return SystemProperties.getBoolean("oplus.opex.merge", false);
    }

    public static void n(Context context) {
        j.g(context, "context");
        if (!m()) {
            l.d("OpexPackageHelper", "the device is not support Opex.");
            return;
        }
        try {
            if (ic.f.f9938f.c("is_local_update", false)) {
                l.c("OpexPackageHelper", "opex local install");
                String absolutePath = hd.e.i().getAbsolutePath();
                j.f(absolutePath, "getAbsolutePath(...)");
                PackageListInfo packageListInfoH = h(absolutePath);
                if (packageListInfoH != null && packageListInfoH.f7943a.size() > 0) {
                    l.c("OpexPackageHelper", "mCopyResultList=" + b(context, packageListInfoH));
                }
            } else {
                g(20, context, d(context));
            }
        } catch (IOException e3) {
            l.d("OpexPackageHelper", "copyOpexPackageToData error " + e3);
        }
    }

    public static void o(Context context) {
        j.g(context, "context");
        if (!m()) {
            l.d("OpexPackageHelper", "the device is not support Opex.");
            return;
        }
        try {
            g(40, context, f(context));
        } catch (IOException e3) {
            l.d("OpexPackageHelper", "copySotaOpexPackageToData error " + e3);
        }
    }

    public static void p(String str, String str2) {
        File file = new File("/data/oplus/os/ota_opex/OpexNewPackage");
        if (!new File(file.getParent()).exists()) {
            new File(file.getParent()).mkdirs();
        }
        String str3 = File.separator;
        String strLineSeparator = System.lineSeparator();
        StringBuilder sbL = dc.a.l("/data/oplus/os/opex/mount", str3, str, str3, str2);
        sbL.append(strLineSeparator);
        byte[] bytes = sbL.toString().getBytes(kotlin.text.c.f10965a);
        j.f(bytes, "getBytes(...)");
        FileOutputStream fileOutputStream = new FileOutputStream(file, true);
        try {
            fileOutputStream.write(bytes);
            kotlin.io.b.a(fileOutputStream, null);
            a("/data/oplus/os/ota_opex");
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                kotlin.io.b.a(fileOutputStream, th);
                throw th2;
            }
        }
    }

    public static OpexPackageHelper$OpexCopyResultCode q(Context context, int i9, String str) {
        if (TextUtils.isEmpty(str)) {
            return OpexPackageHelper$OpexCopyResultCode.FAILED_FILE_PATH_EMPTY;
        }
        OpexPackageHelper$OpexCopyResultCode opexPackageHelper$OpexCopyResultCode = OpexPackageHelper$OpexCopyResultCode.SUCCESS;
        l.c("OpexPackageHelper", "start verifyOpexInfo ".concat(str));
        if (!r(context, str)) {
            l.d("OpexPackageHelper", "verifySignature failed! signature mismatch");
            return OpexPackageHelper$OpexCopyResultCode.FAILED_SIGNATURE_MISMATCH;
        }
        if (20 != i9) {
            return opexPackageHelper$OpexCopyResultCode;
        }
        o oVar = new o(5);
        oVar.f4501b = new File(str);
        a aVarC = oVar.c();
        String strI = ic.f.f9938f.i("realOtaVersion");
        if ("".equals(strI)) {
            strI = ic.f.f9938f.i("new_otaVersion");
        }
        String[] strArr = aVarC.f8042j;
        boolean z10 = aVarC.f8043k == 0;
        if (strArr == null || strArr.length == 0) {
            return opexPackageHelper$OpexCopyResultCode;
        }
        if (!TextUtils.isEmpty(strI) && Arrays.asList(strArr).contains(strI) == z10) {
            return opexPackageHelper$OpexCopyResultCode;
        }
        StringBuilder sbV = androidx.view.e.v("ota ver not match. local=", strI, ", limit=");
        sbV.append(Arrays.toString(aVarC.f8042j));
        String string = sbV.toString();
        if (l.f11878b) {
            Log.e(l.c, string);
        }
        return OpexPackageHelper$OpexCopyResultCode.FAILED_NEW_OTA_VERSION_MISMATCH;
    }

    public static boolean r(Context context, String str) {
        if (!new File(str).exists()) {
            l.d("OpexPackageHelper", "opexFilePath " + str + " is not exists.");
            return false;
        }
        boolean zS = s(context, str, "opex/ovl_update_sign_256.zip");
        if (zS) {
            l.c("OpexPackageHelper", "verifySignature with SHA256 certificate success");
            return zS;
        }
        l.c("OpexPackageHelper", "SHA256 certificate verification failed, try SHA1 certificate as fallback");
        return s(context, str, "opex/ovl_update_sign_1.zip");
    }

    public static boolean s(Context context, String str, String str2) {
        File file = new File(context.getCacheDir(), j.b(str2, "opex/ovl_update_sign_256.zip") ? "cert_256.zip" : "cert.zip");
        if (!new File(file.getParent()).exists()) {
            new File(file.getParent()).mkdirs();
        }
        if (file.exists()) {
            file.delete();
        }
        try {
            InputStream inputStreamOpen = context.getAssets().open(str2);
            try {
                n8.g.B2(inputStreamOpen, file);
                kotlin.io.b.a(inputStreamOpen, null);
                if (!file.exists()) {
                    l.d("OpexPackageHelper", "cert file create failed or empty: ".concat(str2));
                    return false;
                }
                PackageInfo packageArchiveInfo = context.getPackageManager().getPackageArchiveInfo(str, PackageManager.PackageInfoFlags.of(134217728L));
                PackageInfo packageArchiveInfo2 = context.getPackageManager().getPackageArchiveInfo(file.getAbsolutePath(), PackageManager.PackageInfoFlags.of(134217728L));
                if (packageArchiveInfo2 != null && packageArchiveInfo != null) {
                    SigningInfo signingInfo = packageArchiveInfo.signingInfo;
                    SigningDetails signingDetails = signingInfo != null ? signingInfo.getSigningDetails() : null;
                    SigningInfo signingInfo2 = packageArchiveInfo2.signingInfo;
                    return Signature.areExactMatch(signingDetails, signingInfo2 != null ? signingInfo2.getApkContentsSigners() : null);
                }
                l.d("OpexPackageHelper", "certPkgInfo or opexPkgInfo is null");
                return false;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    kotlin.io.b.a(inputStreamOpen, th);
                    throw th2;
                }
            }
        } catch (IOException e3) {
            l.d("OpexPackageHelper", "verifySignature!" + e3);
            return false;
        }
    }
}
