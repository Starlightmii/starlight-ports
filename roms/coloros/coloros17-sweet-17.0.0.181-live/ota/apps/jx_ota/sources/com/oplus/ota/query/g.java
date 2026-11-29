package com.oplus.ota.query;

import android.app.admin.DevicePolicyManager;
import android.content.ContentValues;
import android.content.Context;
import android.os.Bundle;
import android.os.PowerManager;
import android.os.SystemProperties;
import android.provider.Settings;
import android.text.TextUtils;
import com.heytap.mcssdk.mode.Message;
import com.heytap.msp.okipc.Constants;
import com.heytap.mspsdk.constants.MspSdkCode;
import com.oplus.ota.OTAApplication;
import com.oplus.ota.db.PackageListInfo;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URI;
import n8.l;
import okhttp3.f0;
import okhttp3.k0;
import okhttp3.m0;

/* JADX INFO: loaded from: classes2.dex */
public final class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f8085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.oplus.ota.service.i f8086b;
    public final String c;
    public String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f8087e;

    public g(Context context, com.oplus.ota.service.i iVar, String str, String str2) {
        this.f8085a = context;
        this.f8086b = iVar;
        this.c = str;
        this.d = str2;
    }

    public static void c(PackageListInfo packageListInfo) {
        l.g("QueryOTAUpdateRunnable", "saveOTAUpdateResponse: " + packageListInfo.toString());
        for (int i9 = 0; i9 < packageListInfo.f7943a.size(); i9++) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("package_name", (String) packageListInfo.f7943a.get(i9));
            contentValues.put("version_name", (String) packageListInfo.f7944b.get(i9));
            contentValues.put(Message.TYPE, (Integer) packageListInfo.c.get(i9));
            contentValues.put("size", (Long) packageListInfo.d.get(i9));
            contentValues.put("md5", (String) packageListInfo.f7945e.get(i9));
            contentValues.put("url", (String) packageListInfo.f7947g.get(i9));
            contentValues.put("active_url", (String) packageListInfo.f7948h.get(i9));
            contentValues.put(Constants.ID, (String) packageListInfo.f7952r.get(i9));
            contentValues.put("streaming_property_files", (String) packageListInfo.f7953s.get(i9));
            contentValues.put("streaming_extra_params", (String) packageListInfo.f7954t.get(i9));
            contentValues.put("streaming_properties", (String) packageListInfo.f7955u.get(i9));
            if (((Integer) packageListInfo.c.get(i9)).intValue() == 0 || ((Integer) packageListInfo.c.get(i9)).intValue() == 1) {
                contentValues.put("shards_size", (Long) packageListInfo.H.get(i9));
                contentValues.put("pcdn_auto_url", (String) packageListInfo.I.get(i9));
            }
            l.h("QueryOTAUpdateRunnable", "insert value: " + contentValues.toString(), null);
            ic.b.f9933g.a(contentValues);
        }
    }

    public final void a(int i9) {
        Context context = this.f8085a;
        if (context != null) {
            try {
                ((DevicePolicyManager) context.getSystemService(DevicePolicyManager.class)).notifyPendingSystemUpdate(System.currentTimeMillis());
                l.g("QueryOTAUpdateRunnable", "status is " + i9 + " need notifyPendingSystemUpdate");
            } catch (Exception e3) {
                l.g("QueryOTAUpdateRunnable", "notifyPendingSystemUpdate err" + e3);
            }
        }
    }

    public final int b(m0 m0Var, String str) {
        byte b4;
        if (str.equals("query_version_update")) {
            if (m0Var == null || (dd.a.U(this.f8085a) && dd.a.R())) {
                b4 = -1;
            } else {
                PackageListInfo packageListInfoR = this.f8087e ? v6.a.R(m0Var, this.f8085a) : v6.a.M(m0Var, this.f8085a, false, this.d);
                if (packageListInfoR == null || !packageListInfoR.N) {
                    if (n8.g.Z0() && (n8.g.Q0(this.f8085a) || n8.g.p1(this.f8085a))) {
                        n8.g.z(this.f8085a, true);
                        l.g("QueryOTAUpdateRunnable", "QueryOTAUpdateRunnableisDisableMajorvu value is true, abandon OSCrossUpgrade or AndroidCrossUpgrade");
                    } else if (packageListInfoR != null) {
                        try {
                            if (n8.g.B1()) {
                                String strI = ic.f.v().i("realAndroidVersion");
                                String strA = n8.h.a();
                                String str2 = SystemProperties.get("persist.sys.sellmode.android.upgrade", "");
                                l.c("QueryOTAUpdateRunnable", "sellmode realUpdateAndroid: " + strI + " ,localAndroid: " + strA + " ,sellModeUpgarde: " + str2);
                                String strReplace = strI.replace(" ", "").replace("Android", "");
                                if (n8.g.Q0(this.f8085a) && !strReplace.equals(str2)) {
                                    l.g("QueryOTAUpdateRunnable", "version is not same, forbid update!");
                                    n8.g.j(this.f8085a);
                                    n8.g.z(this.f8085a, true);
                                    n8.g.C(this.f8085a);
                                }
                            }
                        } catch (Exception e3) {
                            l.g("QueryOTAUpdateRunnable", "get pms_sellmode Error!" + e3);
                        }
                        int i9 = packageListInfoR.M;
                        if (i9 == 1) {
                            long jM = ic.b.f9933g.m();
                            if (ic.b.f9933g.n() <= 0) {
                                c(packageListInfoR);
                            } else if (jM <= 0) {
                                l.g("QueryOTAUpdateRunnable", "updateOTAUpdateResponse: " + packageListInfoR.toString());
                                for (int i10 = 0; i10 < packageListInfoR.f7943a.size(); i10++) {
                                    ContentValues contentValues = new ContentValues();
                                    contentValues.put("package_name", (String) packageListInfoR.f7943a.get(i10));
                                    contentValues.put("version_name", (String) packageListInfoR.f7944b.get(i10));
                                    contentValues.put(Message.TYPE, (Integer) packageListInfoR.c.get(i10));
                                    contentValues.put("size", (Long) packageListInfoR.d.get(i10));
                                    contentValues.put("md5", (String) packageListInfoR.f7945e.get(i10));
                                    contentValues.put("url", (String) packageListInfoR.f7947g.get(i10));
                                    contentValues.put("active_url", (String) packageListInfoR.f7948h.get(i10));
                                    contentValues.put(Constants.ID, (String) packageListInfoR.f7952r.get(i10));
                                    contentValues.put("streaming_property_files", (String) packageListInfoR.f7953s.get(i10));
                                    contentValues.put("streaming_extra_params", (String) packageListInfoR.f7954t.get(i10));
                                    contentValues.put("streaming_properties", (String) packageListInfoR.f7955u.get(i10));
                                    if (((Integer) packageListInfoR.c.get(i10)).intValue() == 0 || ((Integer) packageListInfoR.c.get(i10)).intValue() == 1) {
                                        contentValues.put("shards_size", (Long) packageListInfoR.H.get(i10));
                                        contentValues.put("pcdn_auto_url", (String) packageListInfoR.I.get(i10));
                                    }
                                    l.h("QueryOTAUpdateRunnable", "update value: " + contentValues.toString(), null);
                                    ic.b bVar = ic.b.f9933g;
                                    bVar.getClass();
                                    bVar.f9934a.getContentResolver().update(ic.c.f9935a, contentValues, "md5='" + contentValues.get("md5") + "'", null);
                                }
                            }
                            a(4);
                        } else if (i9 == 2) {
                            b4 = 5;
                        } else {
                            if (!this.f8087e) {
                                c(packageListInfoR);
                                a(1);
                            }
                            b4 = 1;
                        }
                    } else {
                        l.d("QueryOTAUpdateRunnable", "updateResInfo is null");
                    }
                    b4 = -1;
                } else {
                    b4 = packageListInfoR.M == 1 ? (byte) 4 : (byte) 6;
                }
            }
        } else if (!str.equals("query_description")) {
            b4 = -3;
        } else if (m0Var != null) {
            ta.b bVarK = v6.a.K(m0Var, this.f8085a);
            if (bVarK == null) {
                l.d("QueryOTAUpdateRunnable", "updateResInfo is null");
            } else if (!TextUtils.isEmpty((String) bVarK.f13182b)) {
                ic.f.f9938f.u((String) bVarK.f13182b, "old_description");
                ic.f.f9938f.u((String) bVarK.c, "old_timestampH5");
                ic.f.f9938f.u((String) bVarK.d, "old_versionTypeH5");
                ic.f.f9938f.u((String) bVarK.f13183e, "old_first_title");
                b4 = 2;
            }
            b4 = -2;
        } else {
            b4 = -2;
        }
        if (this.f8087e) {
            if (b4 == 6) {
                return 12;
            }
            if (b4 == 1) {
                Settings.Global.putInt(this.f8085a.getContentResolver(), "oplus.ota.hasCheckUpdate", 1);
                return 2;
            }
            Settings.Global.putInt(this.f8085a.getContentResolver(), "oplus.ota.hasCheckUpdate", 2);
            return 5;
        }
        if (b4 == -3) {
            if (str.equals("query_version_update")) {
                ed.a.k(this.f8085a, 0, 0);
            }
            return 10;
        }
        if (b4 == -2) {
            return 9;
        }
        if (b4 == -1) {
            ed.a.k(this.f8085a, 0, 0);
            return 5;
        }
        if (b4 == 1) {
            n8.g.K2(this.f8085a);
            ed.a.k(this.f8085a, 1, 0);
            return 2;
        }
        if (b4 == 2) {
            return 6;
        }
        if (b4 != 4) {
            if (b4 != 5) {
                return b4 != 6 ? 0 : 12;
            }
            ed.a.k(this.f8085a, 2, 0);
            return 11;
        }
        n8.g.K2(this.f8085a);
        if (com.oplus.ota.shelf.g.q()) {
            ed.a.k(this.f8085a, 2, 1);
        } else {
            ed.a.k(this.f8085a, 2, 0);
        }
        return 8;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x029e A[Catch: all -> 0x01c7, TryCatch #6 {all -> 0x01c7, blocks: (B:45:0x01ae, B:71:0x01f5, B:72:0x01fc, B:74:0x0200, B:77:0x020f, B:79:0x0219, B:90:0x024e, B:107:0x02b3, B:108:0x02b6, B:91:0x0257, B:101:0x0281, B:102:0x0284, B:103:0x0291, B:104:0x029e, B:105:0x02ab, B:85:0x0227, B:88:0x023a, B:65:0x01e0, B:66:0x01e5, B:68:0x01e9, B:69:0x01ed, B:50:0x01bd, B:57:0x01ce), top: B:169:0x01ae }] */
    /* JADX WARN: Code duplicated, block: B:105:0x02ab A[Catch: all -> 0x01c7, TryCatch #6 {all -> 0x01c7, blocks: (B:45:0x01ae, B:71:0x01f5, B:72:0x01fc, B:74:0x0200, B:77:0x020f, B:79:0x0219, B:90:0x024e, B:107:0x02b3, B:108:0x02b6, B:91:0x0257, B:101:0x0281, B:102:0x0284, B:103:0x0291, B:104:0x029e, B:105:0x02ab, B:85:0x0227, B:88:0x023a, B:65:0x01e0, B:66:0x01e5, B:68:0x01e9, B:69:0x01ed, B:50:0x01bd, B:57:0x01ce), top: B:169:0x01ae }] */
    /* JADX WARN: Code duplicated, block: B:107:0x02b3 A[Catch: all -> 0x01c7, TryCatch #6 {all -> 0x01c7, blocks: (B:45:0x01ae, B:71:0x01f5, B:72:0x01fc, B:74:0x0200, B:77:0x020f, B:79:0x0219, B:90:0x024e, B:107:0x02b3, B:108:0x02b6, B:91:0x0257, B:101:0x0281, B:102:0x0284, B:103:0x0291, B:104:0x029e, B:105:0x02ab, B:85:0x0227, B:88:0x023a, B:65:0x01e0, B:66:0x01e5, B:68:0x01e9, B:69:0x01ed, B:50:0x01bd, B:57:0x01ce), top: B:169:0x01ae }] */
    /* JADX WARN: Code duplicated, block: B:117:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:119:0x02df  */
    /* JADX WARN: Code duplicated, block: B:120:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:122:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:123:0x0303  */
    /* JADX WARN: Code duplicated, block: B:124:0x0328  */
    /* JADX WARN: Code duplicated, block: B:125:0x033e  */
    /* JADX WARN: Code duplicated, block: B:126:0x0352  */
    /* JADX WARN: Code duplicated, block: B:127:0x036a  */
    /* JADX WARN: Code duplicated, block: B:128:0x037e  */
    /* JADX WARN: Code duplicated, block: B:129:0x0392  */
    /* JADX WARN: Code duplicated, block: B:131:0x039c  */
    /* JADX WARN: Code duplicated, block: B:132:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:134:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:135:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:137:0x03da  */
    /* JADX WARN: Code duplicated, block: B:138:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:140:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:141:0x040a  */
    /* JADX WARN: Code duplicated, block: B:142:0x0421  */
    /* JADX WARN: Code duplicated, block: B:144:0x042b  */
    /* JADX WARN: Code duplicated, block: B:145:0x0440  */
    /* JADX WARN: Code duplicated, block: B:147:0x044a  */
    /* JADX WARN: Code duplicated, block: B:155:0x046d  */
    /* JADX WARN: Code duplicated, block: B:159:0x0175 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:169:0x01ae A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:170:0x020f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:176:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:178:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:57:0x01ce A[Catch: all -> 0x01c7, Exception -> 0x01ca, TryCatch #5 {Exception -> 0x01ca, blocks: (B:45:0x01ae, B:71:0x01f5, B:74:0x0200, B:65:0x01e0, B:66:0x01e5, B:68:0x01e9, B:69:0x01ed, B:50:0x01bd, B:57:0x01ce), top: B:168:0x01ae }] */
    /* JADX WARN: Code duplicated, block: B:59:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:60:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:62:0x01db  */
    /* JADX WARN: Code duplicated, block: B:64:0x01de  */
    /* JADX WARN: Code duplicated, block: B:65:0x01e0 A[Catch: all -> 0x01c7, Exception -> 0x01ca, TryCatch #5 {Exception -> 0x01ca, blocks: (B:45:0x01ae, B:71:0x01f5, B:74:0x0200, B:65:0x01e0, B:66:0x01e5, B:68:0x01e9, B:69:0x01ed, B:50:0x01bd, B:57:0x01ce), top: B:168:0x01ae }] */
    /* JADX WARN: Code duplicated, block: B:66:0x01e5 A[Catch: all -> 0x01c7, Exception -> 0x01ca, TryCatch #5 {Exception -> 0x01ca, blocks: (B:45:0x01ae, B:71:0x01f5, B:74:0x0200, B:65:0x01e0, B:66:0x01e5, B:68:0x01e9, B:69:0x01ed, B:50:0x01bd, B:57:0x01ce), top: B:168:0x01ae }] */
    /* JADX WARN: Code duplicated, block: B:68:0x01e9 A[Catch: all -> 0x01c7, Exception -> 0x01ca, TryCatch #5 {Exception -> 0x01ca, blocks: (B:45:0x01ae, B:71:0x01f5, B:74:0x0200, B:65:0x01e0, B:66:0x01e5, B:68:0x01e9, B:69:0x01ed, B:50:0x01bd, B:57:0x01ce), top: B:168:0x01ae }] */
    /* JADX WARN: Code duplicated, block: B:71:0x01f5 A[Catch: all -> 0x01c7, Exception -> 0x01ca, TRY_LEAVE, TryCatch #5 {Exception -> 0x01ca, blocks: (B:45:0x01ae, B:71:0x01f5, B:74:0x0200, B:65:0x01e0, B:66:0x01e5, B:68:0x01e9, B:69:0x01ed, B:50:0x01bd, B:57:0x01ce), top: B:168:0x01ae }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0200 A[Catch: all -> 0x01c7, Exception -> 0x01ca, TRY_ENTER, TRY_LEAVE, TryCatch #5 {Exception -> 0x01ca, blocks: (B:45:0x01ae, B:71:0x01f5, B:74:0x0200, B:65:0x01e0, B:66:0x01e5, B:68:0x01e9, B:69:0x01ed, B:50:0x01bd, B:57:0x01ce), top: B:168:0x01ae }] */
    /* JADX WARN: Code duplicated, block: B:85:0x0227 A[Catch: all -> 0x01c7, Exception -> 0x0222, TRY_LEAVE, TryCatch #6 {all -> 0x01c7, blocks: (B:45:0x01ae, B:71:0x01f5, B:72:0x01fc, B:74:0x0200, B:77:0x020f, B:79:0x0219, B:90:0x024e, B:107:0x02b3, B:108:0x02b6, B:91:0x0257, B:101:0x0281, B:102:0x0284, B:103:0x0291, B:104:0x029e, B:105:0x02ab, B:85:0x0227, B:88:0x023a, B:65:0x01e0, B:66:0x01e5, B:68:0x01e9, B:69:0x01ed, B:50:0x01bd, B:57:0x01ce), top: B:169:0x01ae }] */
    /* JADX WARN: Code duplicated, block: B:90:0x024e A[Catch: all -> 0x01c7, TryCatch #6 {all -> 0x01c7, blocks: (B:45:0x01ae, B:71:0x01f5, B:72:0x01fc, B:74:0x0200, B:77:0x020f, B:79:0x0219, B:90:0x024e, B:107:0x02b3, B:108:0x02b6, B:91:0x0257, B:101:0x0281, B:102:0x0284, B:103:0x0291, B:104:0x029e, B:105:0x02ab, B:85:0x0227, B:88:0x023a, B:65:0x01e0, B:66:0x01e5, B:68:0x01e9, B:69:0x01ed, B:50:0x01bd, B:57:0x01ce), top: B:169:0x01ae }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0257 A[Catch: all -> 0x01c7, TryCatch #6 {all -> 0x01c7, blocks: (B:45:0x01ae, B:71:0x01f5, B:72:0x01fc, B:74:0x0200, B:77:0x020f, B:79:0x0219, B:90:0x024e, B:107:0x02b3, B:108:0x02b6, B:91:0x0257, B:101:0x0281, B:102:0x0284, B:103:0x0291, B:104:0x029e, B:105:0x02ab, B:85:0x0227, B:88:0x023a, B:65:0x01e0, B:66:0x01e5, B:68:0x01e9, B:69:0x01ed, B:50:0x01bd, B:57:0x01ce), top: B:169:0x01ae }] */
    /* JADX WARN: Code duplicated, block: B:93:0x0270  */
    /* JADX WARN: Instruction removed from duplicated block: B:91:0x0257, please report this as an issue */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        PowerManager.WakeLock wakeLock;
        Context context;
        String str;
        int i9;
        k0 k0Var;
        int iB;
        int iB2;
        int iHashCode;
        byte b4;
        f0 f0VarA;
        k0 k0VarF;
        Throwable th;
        FileWriter fileWriter;
        FileWriter fileWriter2;
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) this.f8085a.getSystemService("power")).newWakeLock(1, "ota:ota_query_zip");
        wakeLockNewWakeLock.acquire(20000L);
        if (ec.g.m()) {
            wakeLock = wakeLockNewWakeLock;
        } else {
            String strA = hd.f.a(this.f8085a);
            String strZ = n8.h.z();
            String string = "";
            if ("".equals(strZ)) {
                strZ = "NULL";
            }
            String str2 = strZ;
            String str3 = n8.g.f11863a;
            try {
                URI uriCreate = URI.create(hd.b.f9625a);
                if (uriCreate != null) {
                    string = uriCreate.toString();
                }
            } catch (IllegalArgumentException | NullPointerException e3) {
                l.i("CommonUtil", "getPostDomainForRecovery error" + e3.toString());
                string = "";
            }
            String strP = n8.h.p();
            String strA2 = n8.h.A();
            wakeLock = wakeLockNewWakeLock;
            File file = new File("/data/ota_package/recovery");
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(file, "file");
            l.c("QueryOTAUpdateRunnable", "write for recovery");
            try {
                try {
                    fileWriter2 = new FileWriter(file2);
                    try {
                        try {
                            fileWriter2.write("id=" + strA + System.lineSeparator());
                            fileWriter2.write("ro.product.name=" + str2 + System.lineSeparator());
                            StringBuilder sb2 = new StringBuilder("operator=");
                            sb2.append(System.lineSeparator());
                            fileWriter2.write(sb2.toString());
                            fileWriter2.write("url=" + string + System.lineSeparator());
                            StringBuilder sb3 = new StringBuilder("trackregion=");
                            sb3.append(System.lineSeparator());
                            fileWriter2.write(sb3.toString());
                            fileWriter2.write("uregion=" + System.lineSeparator());
                            fileWriter2.write("nv_carrier=" + strP + System.lineSeparator());
                            StringBuilder sb4 = new StringBuilder("part_carrier=");
                            sb4.append(System.lineSeparator());
                            fileWriter2.write(sb4.toString());
                            fileWriter2.write("prjNum=" + strA2);
                            fileWriter2.close();
                        } catch (Exception e10) {
                            e = e10;
                            e.printStackTrace();
                            if (fileWriter2 != null) {
                                fileWriter2.close();
                            }
                            this.f8087e = ic.i.f9941f.c("taste", false);
                            l.g("QueryOTAUpdateRunnable", "tasteMode = " + this.f8087e);
                            context = this.f8085a;
                            str = this.c;
                            synchronized (OTAApplication.f7926e) {
                                try {
                                    try {
                                        iHashCode = str.hashCode();
                                        if (iHashCode != -1063181721) {
                                            if (iHashCode == -351662331) {
                                                b4 = 1;
                                            }
                                            b4 = -1;
                                        } else if (str.equals("query_version_update")) {
                                            b4 = 0;
                                        } else {
                                            b4 = -1;
                                        }
                                        if (b4 != 0) {
                                            if (this.f8087e) {
                                                this.d = "taste";
                                            }
                                            f0VarA = i.A(context, this.d);
                                        } else if (b4 != 1) {
                                            f0VarA = null;
                                        } else {
                                            f0VarA = i.z(context);
                                        }
                                        if (f0VarA == null) {
                                            l.g("QueryOTAUpdateRunnable", "QueryOTAUpdateRunnable request is null");
                                            iB2 = 1;
                                        } else {
                                            i9 = 1;
                                            if (Settings.Secure.getInt(this.f8085a.getContentResolver(), "user_setup_complete", 0) != 1) {
                                                try {
                                                    if (TextUtils.equals(this.d, "manual")) {
                                                    }
                                                } catch (Exception e11) {
                                                    e = e11;
                                                    l.d("QueryOTAUpdateRunnable", "" + e);
                                                    k0Var = null;
                                                }
                                            }
                                            k0Var = k0VarF;
                                            if (k0Var == null) {
                                                l.g("QueryOTAUpdateRunnable", "QueryOTAUpdateRunnable response is null");
                                                iB2 = i9;
                                            } else {
                                                iB = k0Var.b();
                                                l.g("QueryOTAUpdateRunnable", "QueryOTAHttpTask response state is " + iB);
                                                if (iB != 200) {
                                                    iB2 = b(k0Var.f12211g, str);
                                                } else if (iB == 204) {
                                                    Settings.Global.putInt(this.f8085a.getContentResolver(), "oplus.ota.hasCheckUpdate", 2);
                                                    iB2 = 3;
                                                } else {
                                                    Settings.Global.putInt(this.f8085a.getContentResolver(), "oplus.ota.hasCheckUpdate", 2);
                                                    iB2 = 3;
                                                }
                                            }
                                            if (k0Var != null) {
                                                k0Var.close();
                                            }
                                        }
                                    } catch (Exception e12) {
                                        e = e12;
                                        i9 = 1;
                                    }
                                    if (!this.f8087e) {
                                    }
                                    switch (iB2) {
                                        case 1:
                                            if (this.c.equals("query_version_update")) {
                                                l.g("QueryOTAUpdateRunnable", "ota update version response is null, the query response is null");
                                                this.f8086b.sendMessage(this.f8086b.obtainMessage(MspSdkCode.EXCEPTION_CODE_2007_NO_VALID_ANNOTATION));
                                            } else if (this.c.equals("query_description")) {
                                                l.g("QueryOTAUpdateRunnable", "ota update description status code is not 200, is null");
                                                this.f8086b.sendMessage(this.f8086b.obtainMessage(MspSdkCode.EXCEPTION_CODE_2006_NO_EXIST_GUIDE_SDK));
                                            }
                                            break;
                                        case 2:
                                            l.g("QueryOTAUpdateRunnable", "ota has update info!!");
                                            this.f8086b.sendMessage(n8.g.y(this.f8086b, MspSdkCode.EXCEPTION_CODE_2003_MISS_SDK_KIT_NAME, this.d));
                                            break;
                                        case 3:
                                            if (this.c.equals("query_version_update")) {
                                                l.g("QueryOTAUpdateRunnable", "ota update version status code is not 200, default no update");
                                                this.f8086b.sendMessage(this.f8086b.obtainMessage(MspSdkCode.EXCEPTION_CODE_2001_DOWN_APP));
                                            } else if (this.c.equals("query_description")) {
                                                l.g("QueryOTAUpdateRunnable", "ota update description status code is not 200, default none");
                                                this.f8086b.sendMessage(this.f8086b.obtainMessage(MspSdkCode.EXCEPTION_CODE_2006_NO_EXIST_GUIDE_SDK));
                                            }
                                            break;
                                        case 4:
                                            if (this.c.equals("query_version_update")) {
                                                l.g("QueryOTAUpdateRunnable", "ota update version status code is not 200, the server has error");
                                                this.f8086b.sendMessage(this.f8086b.obtainMessage(MspSdkCode.EXCEPTION_CODE_2005_NOT_INSTALL_MSP));
                                            } else if (this.c.equals("query_description")) {
                                                l.g("QueryOTAUpdateRunnable", "ota update description status code is not 200, bad gateway");
                                                this.f8086b.sendMessage(this.f8086b.obtainMessage(MspSdkCode.EXCEPTION_CODE_2006_NO_EXIST_GUIDE_SDK));
                                            }
                                            break;
                                        case 5:
                                            l.g("QueryOTAUpdateRunnable", "ota don`t have update info!!");
                                            this.f8086b.sendMessage(this.f8086b.obtainMessage(MspSdkCode.EXCEPTION_CODE_2001_DOWN_APP));
                                            break;
                                        case 6:
                                            l.g("QueryOTAUpdateRunnable", "ota has new update description info!!");
                                            this.f8086b.sendMessage(this.f8086b.obtainMessage(MspSdkCode.EXCEPTION_CODE_2006_NO_EXIST_GUIDE_SDK));
                                            break;
                                        case 7:
                                        case 10:
                                        default:
                                            l.g("QueryOTAUpdateRunnable", "default no update");
                                            if (this.c.equals("query_version_update")) {
                                                this.f8086b.sendMessage(this.f8086b.obtainMessage(MspSdkCode.EXCEPTION_CODE_2001_DOWN_APP));
                                            } else if (this.c.equals("query_description")) {
                                                this.f8086b.sendMessage(this.f8086b.obtainMessage(MspSdkCode.EXCEPTION_CODE_2006_NO_EXIST_GUIDE_SDK));
                                            }
                                            break;
                                        case 8:
                                            l.g("QueryOTAUpdateRunnable", "ota has same new version!");
                                            this.f8086b.sendMessage(n8.g.y(this.f8086b, MspSdkCode.EXCEPTION_CODE_2004_IPC_BUNDLE_NULL, this.d));
                                            break;
                                        case 9:
                                            l.g("QueryOTAUpdateRunnable", "ota has none update description info!!");
                                            this.f8086b.sendMessage(this.f8086b.obtainMessage(MspSdkCode.EXCEPTION_CODE_2006_NO_EXIST_GUIDE_SDK));
                                            break;
                                        case 11:
                                            l.g("QueryOTAUpdateRunnable", "ota has same new version, but opex has version down, need to check down.");
                                            this.f8086b.sendMessage(this.f8086b.obtainMessage(11202));
                                            break;
                                        case 12:
                                            l.g("QueryOTAUpdateRunnable", "ota has shelfOTA version!");
                                            android.os.Message messageObtainMessage = this.f8086b.obtainMessage(12001);
                                            Bundle bundle = new Bundle();
                                            bundle.putString("query_update_mode", this.d);
                                            messageObtainMessage.setData(bundle);
                                            this.f8086b.sendMessage(messageObtainMessage);
                                            break;
                                    }
                                    try {
                                        Thread.sleep(200L);
                                    } catch (InterruptedException e13) {
                                        e13.printStackTrace();
                                    }
                                    if (wakeLock.isHeld()) {
                                        wakeLock.release();
                                    }
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        fileWriter = fileWriter2;
                        if (fileWriter != null) {
                            throw th;
                        }
                        try {
                            fileWriter.close();
                            throw th;
                        } catch (IOException e14) {
                            e14.printStackTrace();
                            throw th;
                        }
                    }
                } catch (IOException e15) {
                    e15.printStackTrace();
                }
            } catch (Exception e16) {
                e = e16;
                fileWriter2 = null;
            } catch (Throwable th4) {
                th = th4;
                fileWriter = null;
                if (fileWriter != null) {
                    throw th;
                }
                fileWriter.close();
                throw th;
            }
        }
        this.f8087e = ic.i.f9941f.c("taste", false);
        l.g("QueryOTAUpdateRunnable", "tasteMode = " + this.f8087e);
        context = this.f8085a;
        str = this.c;
        synchronized (OTAApplication.f7926e) {
            iHashCode = str.hashCode();
            if (iHashCode != -1063181721) {
                if (iHashCode == -351662331 && str.equals("query_description")) {
                    b4 = 1;
                } else {
                    b4 = -1;
                }
            } else if (str.equals("query_version_update")) {
                b4 = 0;
            } else {
                b4 = -1;
            }
            if (b4 != 0) {
                if (this.f8087e) {
                    this.d = "taste";
                }
                f0VarA = i.A(context, this.d);
            } else if (b4 != 1) {
                f0VarA = null;
            } else {
                f0VarA = i.z(context);
            }
            if (f0VarA == null) {
                l.g("QueryOTAUpdateRunnable", "QueryOTAUpdateRunnable request is null");
                iB2 = 1;
            } else {
                i9 = 1;
                if (Settings.Secure.getInt(this.f8085a.getContentResolver(), "user_setup_complete", 0) != 1) {
                    k0VarF = (TextUtils.equals(this.d, "manual") || !"query_version_update".equals(str)) ? null : ((okhttp3.internal.connection.i) OTAApplication.d().newCall(f0VarA)).f();
                }
                k0Var = k0VarF;
                if (k0Var == null) {
                    l.g("QueryOTAUpdateRunnable", "QueryOTAUpdateRunnable response is null");
                    iB2 = i9;
                } else {
                    iB = k0Var.b();
                    l.g("QueryOTAUpdateRunnable", "QueryOTAHttpTask response state is " + iB);
                    if (iB != 200) {
                        iB2 = b(k0Var.f12211g, str);
                    } else if (iB == 204 && iB != 304 && iB != 403 && iB != 404) {
                        switch (iB) {
                            case Constants.STATUS_INTER_ERROR /* 500 */:
                            case 501:
                            case Constants.STATUS_ERROR_ROUTE /* 502 */:
                            case Constants.STATUS_ERROR_KIT_UNCAUGHT /* 503 */:
                            case Constants.STATUS_ERROR_TIMEOUT /* 504 */:
                                Settings.Global.putInt(this.f8085a.getContentResolver(), "oplus.ota.hasCheckUpdate", 2);
                                iB2 = 4;
                                break;
                            default:
                                Settings.Global.putInt(this.f8085a.getContentResolver(), "oplus.ota.hasCheckUpdate", 2);
                                iB2 = 0;
                                break;
                        }
                    } else {
                        Settings.Global.putInt(this.f8085a.getContentResolver(), "oplus.ota.hasCheckUpdate", 2);
                        iB2 = 3;
                    }
                }
                if (k0Var != null) {
                    k0Var.close();
                }
            }
        }
        if (!this.f8087e && iB2 != 12) {
            ic.i.f9941f.m("taste");
            return;
        }
        switch (iB2) {
            case 1:
                if (this.c.equals("query_version_update")) {
                    l.g("QueryOTAUpdateRunnable", "ota update version response is null, the query response is null");
                    this.f8086b.sendMessage(this.f8086b.obtainMessage(MspSdkCode.EXCEPTION_CODE_2007_NO_VALID_ANNOTATION));
                } else if (this.c.equals("query_description")) {
                    l.g("QueryOTAUpdateRunnable", "ota update description status code is not 200, is null");
                    this.f8086b.sendMessage(this.f8086b.obtainMessage(MspSdkCode.EXCEPTION_CODE_2006_NO_EXIST_GUIDE_SDK));
                }
                break;
            case 2:
                l.g("QueryOTAUpdateRunnable", "ota has update info!!");
                this.f8086b.sendMessage(n8.g.y(this.f8086b, MspSdkCode.EXCEPTION_CODE_2003_MISS_SDK_KIT_NAME, this.d));
                break;
            case 3:
                if (this.c.equals("query_version_update")) {
                    l.g("QueryOTAUpdateRunnable", "ota update version status code is not 200, default no update");
                    this.f8086b.sendMessage(this.f8086b.obtainMessage(MspSdkCode.EXCEPTION_CODE_2001_DOWN_APP));
                } else if (this.c.equals("query_description")) {
                    l.g("QueryOTAUpdateRunnable", "ota update description status code is not 200, default none");
                    this.f8086b.sendMessage(this.f8086b.obtainMessage(MspSdkCode.EXCEPTION_CODE_2006_NO_EXIST_GUIDE_SDK));
                }
                break;
            case 4:
                if (this.c.equals("query_version_update")) {
                    l.g("QueryOTAUpdateRunnable", "ota update version status code is not 200, the server has error");
                    this.f8086b.sendMessage(this.f8086b.obtainMessage(MspSdkCode.EXCEPTION_CODE_2005_NOT_INSTALL_MSP));
                } else if (this.c.equals("query_description")) {
                    l.g("QueryOTAUpdateRunnable", "ota update description status code is not 200, bad gateway");
                    this.f8086b.sendMessage(this.f8086b.obtainMessage(MspSdkCode.EXCEPTION_CODE_2006_NO_EXIST_GUIDE_SDK));
                }
                break;
            case 5:
                l.g("QueryOTAUpdateRunnable", "ota don`t have update info!!");
                this.f8086b.sendMessage(this.f8086b.obtainMessage(MspSdkCode.EXCEPTION_CODE_2001_DOWN_APP));
                break;
            case 6:
                l.g("QueryOTAUpdateRunnable", "ota has new update description info!!");
                this.f8086b.sendMessage(this.f8086b.obtainMessage(MspSdkCode.EXCEPTION_CODE_2006_NO_EXIST_GUIDE_SDK));
                break;
            case 7:
            case 10:
            default:
                l.g("QueryOTAUpdateRunnable", "default no update");
                if (this.c.equals("query_version_update")) {
                    this.f8086b.sendMessage(this.f8086b.obtainMessage(MspSdkCode.EXCEPTION_CODE_2001_DOWN_APP));
                } else if (this.c.equals("query_description")) {
                    this.f8086b.sendMessage(this.f8086b.obtainMessage(MspSdkCode.EXCEPTION_CODE_2006_NO_EXIST_GUIDE_SDK));
                }
                break;
            case 8:
                l.g("QueryOTAUpdateRunnable", "ota has same new version!");
                this.f8086b.sendMessage(n8.g.y(this.f8086b, MspSdkCode.EXCEPTION_CODE_2004_IPC_BUNDLE_NULL, this.d));
                break;
            case 9:
                l.g("QueryOTAUpdateRunnable", "ota has none update description info!!");
                this.f8086b.sendMessage(this.f8086b.obtainMessage(MspSdkCode.EXCEPTION_CODE_2006_NO_EXIST_GUIDE_SDK));
                break;
            case 11:
                l.g("QueryOTAUpdateRunnable", "ota has same new version, but opex has version down, need to check down.");
                this.f8086b.sendMessage(this.f8086b.obtainMessage(11202));
                break;
            case 12:
                l.g("QueryOTAUpdateRunnable", "ota has shelfOTA version!");
                android.os.Message messageObtainMessage2 = this.f8086b.obtainMessage(12001);
                Bundle bundle2 = new Bundle();
                bundle2.putString("query_update_mode", this.d);
                messageObtainMessage2.setData(bundle2);
                this.f8086b.sendMessage(messageObtainMessage2);
                break;
        }
        Thread.sleep(200L);
        if (wakeLock.isHeld()) {
            wakeLock.release();
        }
    }
}
