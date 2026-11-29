package com.oplusos.romupdate.service;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.text.TextUtils;
import com.heytap.mcssdk.constant.a;
import com.heytap.msp.push.mode.DataMessage;
import com.heytap.msp.push.service.DataMessageCallbackService;
import defpackage.bc;
import defpackage.g8;
import defpackage.j5;
import defpackage.k1;
import defpackage.l1;
import defpackage.nb;
import defpackage.rd;
import defpackage.yb;
import defpackage.ye;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class UpdatePushService extends DataMessageCallbackService {

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public static class PushParams {

        @rd("action")
        private String mAction;

        @rd("androids")
        private List<String> mAndroids;

        @rd("busCode")
        private String mBusCode;

        @rd("expectVersion")
        private String mExpectVersion;

        @rd("imeiLimit")
        private String mImeiLimit;

        @rd("OSes")
        private List<String> mOSes;

        @rd("operatorLimitType")
        private int mOperatorLimitType;

        @rd("operators")
        private List<String> mOperators;

        @rd("otaPrefixes")
        private List<String> mOtaPrefixes;

        @rd("otaVersionRegex")
        private String mOtaVersionRegex;

        @rd("productNames")
        private List<String> mProductNames;

        @rd("randomTime")
        private int mRandomTime;

        private PushParams() {
        }

        public String getAction() {
            return this.mAction;
        }

        public List<String> getAndroids() {
            return this.mAndroids;
        }

        public String getBusCode() {
            return this.mBusCode;
        }

        public String getExpectVersion() {
            return this.mExpectVersion;
        }

        public String getImeiLimit() {
            return this.mImeiLimit;
        }

        public List<String> getOSes() {
            return this.mOSes;
        }

        public int getOperatorLimitType() {
            return this.mOperatorLimitType;
        }

        public List<String> getOperators() {
            return this.mOperators;
        }

        public List<String> getOtaPrefixes() {
            return this.mOtaPrefixes;
        }

        public String getOtaVersionRegex() {
            return this.mOtaVersionRegex;
        }

        public List<String> getProductNames() {
            return this.mProductNames;
        }

        public int getRandomTime() {
            return this.mRandomTime;
        }
    }

    public static boolean a(String str, List list) {
        if (list == null) {
            return false;
        }
        if (list.isEmpty()) {
            return true;
        }
        if (str == null) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (str.equalsIgnoreCase(((String) it.next()).trim())) {
                return true;
            }
        }
        return false;
    }

    @Override // android.app.Service
    public final void onCreate() {
        ye.k(this);
        super.onCreate();
    }

    /* JADX WARN: Code duplicated, block: B:102:0x036d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:106:0x0376  */
    /* JADX WARN: Code duplicated, block: B:149:0x0454  */
    /* JADX WARN: Code duplicated, block: B:150:0x0456  */
    /* JADX WARN: Code duplicated, block: B:153:0x04b0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:162:0x04c2  */
    /* JADX WARN: Code duplicated, block: B:165:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:166:0x04d4  */
    /* JADX WARN: Code duplicated, block: B:169:0x04ec  */
    /* JADX WARN: Code duplicated, block: B:171:0x0500  */
    /* JADX WARN: Code duplicated, block: B:172:0x0506  */
    /* JADX WARN: Code duplicated, block: B:174:0x0529  */
    /* JADX WARN: Code duplicated, block: B:175:0x0549  */
    /* JADX WARN: Code duplicated, block: B:36:0x0173  */
    /* JADX WARN: Code duplicated, block: B:38:0x017b  */
    /* JADX WARN: Code duplicated, block: B:40:0x0202  */
    /* JADX WARN: Code duplicated, block: B:42:0x0212  */
    /* JADX WARN: Code duplicated, block: B:46:0x0235 A[Catch: Exception -> 0x0252, TryCatch #9 {Exception -> 0x0252, blocks: (B:44:0x022d, B:46:0x0235, B:49:0x0245, B:51:0x024b), top: B:195:0x022d }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0243 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:53:0x0250  */
    /* JADX WARN: Code duplicated, block: B:55:0x0259  */
    /* JADX WARN: Code duplicated, block: B:58:0x0291  */
    /* JADX WARN: Code duplicated, block: B:59:0x0293 A[PHI: r19
      0x0293: PHI (r19v7 com.oplusos.romupdate.service.UpdatePushService$PushParams) = 
      (r19v3 com.oplusos.romupdate.service.UpdatePushService$PushParams)
      (r19v8 com.oplusos.romupdate.service.UpdatePushService$PushParams)
     binds: [B:70:0x02b7, B:58:0x0291] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:60:0x0297  */
    /* JADX WARN: Code duplicated, block: B:62:0x029d  */
    /* JADX WARN: Code duplicated, block: B:64:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:67:0x02ad A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:72:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:76:0x02f9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:82:0x032a  */
    /* JADX WARN: Code duplicated, block: B:83:0x032c  */
    /* JADX WARN: Code duplicated, block: B:85:0x0332  */
    /* JADX WARN: Code duplicated, block: B:86:0x0334 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x0337  */
    /* JADX WARN: Code duplicated, block: B:91:0x0351  */
    /* JADX WARN: Code duplicated, block: B:92:0x0353  */
    /* JADX WARN: Code duplicated, block: B:94:0x0356  */
    /* JADX WARN: Code duplicated, block: B:95:0x0358 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x035a  */
    /* JADX WARN: Code duplicated, block: B:99:0x035e  */
    /* JADX WARN: Instruction removed from duplicated block: B:175:0x0549, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:38:0x017b, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r20v0 */
    /* JADX WARN: Type inference failed for: r20v1 */
    /* JADX WARN: Type inference failed for: r20v10 */
    /* JADX WARN: Type inference failed for: r20v11 */
    /* JADX WARN: Type inference failed for: r20v12 */
    /* JADX WARN: Type inference failed for: r20v13 */
    /* JADX WARN: Type inference failed for: r20v14 */
    /* JADX WARN: Type inference failed for: r20v15 */
    /* JADX WARN: Type inference failed for: r20v16 */
    /* JADX WARN: Type inference failed for: r20v17 */
    /* JADX WARN: Type inference failed for: r20v18 */
    /* JADX WARN: Type inference failed for: r20v19 */
    /* JADX WARN: Type inference failed for: r20v2 */
    /* JADX WARN: Type inference failed for: r20v20 */
    /* JADX WARN: Type inference failed for: r20v3, types: [android.content.ContentResolver] */
    /* JADX WARN: Type inference failed for: r20v4 */
    /* JADX WARN: Type inference failed for: r20v5 */
    /* JADX WARN: Type inference failed for: r20v6 */
    /* JADX WARN: Type inference failed for: r20v7 */
    /* JADX WARN: Type inference failed for: r20v8 */
    /* JADX WARN: Type inference failed for: r20v9 */
    /* JADX WARN: Type inference failed for: r3v30, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r4v11, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v17 */
    @Override // com.heytap.msp.push.service.DataMessageCallbackService, com.heytap.msp.push.callback.IDataMessageCallBackService
    public final void processMessage(Context context, DataMessage dataMessage) throws Throwable {
        int i;
        String str;
        PushParams pushParams;
        Context applicationContext;
        String str2;
        PushParams pushParams2;
        int i2;
        boolean z;
        String str3;
        String action;
        Context applicationContext2;
        int randomTime;
        String string;
        String strReplace;
        String strT;
        String imeiLimit;
        String strTrim;
        int length;
        ?? r6;
        int i3;
        int i4;
        boolean zA;
        boolean zA2;
        String otaVersionRegex;
        boolean zMatches;
        boolean zA3;
        int operatorLimitType;
        boolean z2;
        boolean z3;
        String busCode;
        boolean z4;
        boolean z5;
        ?? r20;
        ?? r21;
        boolean z6;
        ?? r22;
        String strG;
        String str4;
        nb.a("UpdatePushService", "the push message comming!");
        nb.a("UpdatePushService", "the type is " + dataMessage.getType() + ", the Message ID is " + dataMessage.getMessageID() + ", the taskID is " + dataMessage.getTaskID() + ", the AppId is " + dataMessage.getAppId() + ", the global id is " + dataMessage.getGlobalId() + ", the appPackage is " + dataMessage.getAppPackage() + ", the description is " + dataMessage.getDescription());
        String globalId = dataMessage.getGlobalId();
        String str5 = !TextUtils.isEmpty(globalId) ? globalId : "";
        String content = dataMessage.getContent();
        nb.a("UpdatePushService", "content is " + content);
        String[] strArr = l1.a;
        int i5 = 0;
        try {
            if (content != null && content.length() >= 15) {
                int length2 = content.length();
                int i6 = length2 - 15;
                String strSubstring = content.substring(0, i6);
                String strSubstring2 = content.substring(i6, length2);
                String strSubstring3 = strSubstring2.substring(0, 1);
                String str6 = l1.a[TextUtils.isEmpty(strSubstring3) ? 0 : Integer.parseInt(strSubstring3)] + strSubstring2.substring(4, 12);
                try {
                    SecretKeySpec secretKeySpec = new SecretKeySpec(str6.getBytes(), "AES");
                    String strA = l1.a(str6.getBytes());
                    int length3 = strA.length() / 2;
                    byte[] bArr = new byte[length3];
                    int i7 = 0;
                    while (i7 < length3) {
                        int i8 = i7 * 2;
                        i = i5;
                        try {
                            bArr[i7] = Integer.valueOf(strA.substring(i8, i8 + 2), 16).byteValue();
                            i7++;
                            i5 = i;
                        } catch (Exception e) {
                            e = e;
                            e.printStackTrace();
                            str = null;
                            nb.a("UpdatePushService", "the push jsonString is " + str);
                            pushParams = (PushParams) new bc(1).d(str, PushParams.class);
                            if (pushParams == null) {
                                yb.r(context, str5, 101, System.currentTimeMillis());
                                return;
                            }
                            nb.a("UpdatePushService", "PushParms: action is " + pushParams.getAction() + ", busCode is " + pushParams.getBusCode() + ", expectVersion is " + pushParams.getExpectVersion() + ", imeiLimit is " + pushParams.getImeiLimit() + ", androids is " + pushParams.getAndroids() + ", otaPrefixs is " + pushParams.getOtaPrefixes() + ", OSes is " + pushParams.getOSes() + ", otaVersionRegex is " + pushParams.getOtaVersionRegex() + ", operatorLimitType is " + pushParams.getOperatorLimitType() + ", randomTime is " + pushParams.getRandomTime());
                            applicationContext = getApplicationContext();
                            if (applicationContext != null) {
                                string = g8.A(applicationContext).getString("pref.openid_guid", "");
                                if (TextUtils.isEmpty(string)) {
                                    g8.l(applicationContext);
                                    string = g8.A(applicationContext).getString("pref.openid_guid", "");
                                }
                                String strG2 = g8.g("ro.oplus.pipeline.carrier", "");
                                String strS = g8.s(applicationContext);
                                String strI = g8.i();
                                try {
                                    strG = g8.g("ro.build.version.ota", "");
                                    if (strG != null) {
                                        str4 = strG.split("_")[i];
                                        if (g8.o() == 1) {
                                            strReplace = str4;
                                        } else {
                                            strReplace = str4;
                                        }
                                    } else {
                                        strReplace = null;
                                    }
                                } catch (Exception unused) {
                                    nb.b("PropertiesUtils", "get ro.build.version.ota error!");
                                }
                                String strX = g8.x();
                                strT = g8.t();
                                nb.a("UpdatePushService", "productName is " + strX + ", android is " + strI + ", otaPrefix is " + strReplace + ", OS is " + strS);
                                imeiLimit = pushParams.getImeiLimit();
                                if (imeiLimit != null) {
                                    if (imeiLimit.isEmpty()) {
                                        pushParams2 = pushParams;
                                    } else {
                                        strTrim = imeiLimit.trim();
                                        length = strTrim.length();
                                        if (length == 5) {
                                            pushParams2 = pushParams;
                                            r6 = i;
                                        } else {
                                            pushParams2 = pushParams;
                                            if (string.length() >= 2) {
                                                r6 = i;
                                            } else {
                                                try {
                                                    i3 = Integer.parseInt(strTrim.substring(i, 2), 16);
                                                    int i9 = Integer.parseInt(strTrim.substring(length - 2, length), 16);
                                                    i4 = Integer.parseInt(string, 16);
                                                    nb.a("UpdatePushService", "start is: " + i3 + ", ends is: " + i9 + ", imeiLastTwoValue is: " + i4);
                                                    if (i4 >= i3) {
                                                    }
                                                } catch (Exception unused2) {
                                                    nb.a("UpdatePushService", "parseInt error");
                                                }
                                                r6 = 0;
                                            }
                                        }
                                    }
                                    r6 = 1;
                                } else {
                                    pushParams2 = pushParams;
                                    r6 = i;
                                }
                                boolean zA4 = a(strS, pushParams2.getOSes());
                                boolean zA5 = a(strI, pushParams2.getAndroids());
                                zA = a(strReplace, pushParams2.getOtaPrefixes());
                                zA2 = a(strX, pushParams2.getProductNames());
                                otaVersionRegex = pushParams2.getOtaVersionRegex();
                                if (otaVersionRegex == null) {
                                    zMatches = false;
                                } else if (otaVersionRegex.isEmpty()) {
                                    zMatches = true;
                                } else if (strT == null) {
                                    zMatches = false;
                                } else {
                                    zMatches = Pattern.matches("(?i)".concat(otaVersionRegex), strT);
                                }
                                zA3 = a(strG2, pushParams2.getOperators());
                                operatorLimitType = pushParams2.getOperatorLimitType();
                                if (operatorLimitType != -1) {
                                    if (operatorLimitType == 1) {
                                        z2 = true;
                                    } else if (operatorLimitType == 0) {
                                        z2 = false;
                                    } else {
                                        z3 = false;
                                    }
                                    if (zA3 == z2) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                } else {
                                    z3 = true;
                                }
                                busCode = pushParams2.getBusCode();
                                String expectVersion = pushParams2.getExpectVersion();
                                if (busCode == null) {
                                    str2 = str5;
                                    z4 = zA2;
                                    z5 = zMatches;
                                    r20 = zA;
                                    i2 = 101;
                                    r21 = r20;
                                } else {
                                    str2 = str5;
                                    z4 = zA2;
                                    z5 = zMatches;
                                    r20 = zA;
                                    i2 = 101;
                                    r21 = r20;
                                }
                                if (i2 != 101) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                ?? sb = new StringBuilder("bIi is ");
                                sb.append(r6);
                                sb.append(", bExVer is ");
                                sb.append(z6);
                                sb.append(", bOp is ");
                                sb.append(zA3);
                                sb.append(", bOS is ");
                                sb.append(zA4);
                                sb.append(", bOpWithLimit is ");
                                sb.append(z3);
                                sb.append(", bAdVer is ");
                                sb.append(zA5);
                                sb.append(", bOtaPx is ");
                                ?? r4 = r21;
                                sb.append(r4);
                                sb.append(", bPrName is ");
                                boolean z7 = z4;
                                sb.append(z7);
                                sb.append(", bOtaVerRx is ");
                                boolean z8 = z5;
                                sb.append(z8);
                                nb.a("UpdatePushService", sb.toString());
                                if (r6 != 0) {
                                }
                                StringBuilder sb2 = new StringBuilder("the toAct is ");
                                if (i2 != 101) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                sb2.append(z);
                                nb.a("UpdatePushService", sb2.toString());
                                str3 = str2;
                                yb.r(context, str3, i2, System.currentTimeMillis());
                                if (i2 == 0) {
                                    nb.a("UpdatePushService", "the condition is matched");
                                    action = pushParams2.getAction();
                                    action.getClass();
                                    if (action.equals("queryRusUpdate")) {
                                        nb.a("UpdatePushService", "start service");
                                        applicationContext2 = getApplicationContext();
                                        g8.A(applicationContext2).edit().putBoolean("pref.filter_check_alarm_set_by_push", true).apply();
                                        randomTime = pushParams2.getRandomTime();
                                        if (randomTime < 1) {
                                            boolean z9 = ye.a;
                                            Intent intent = new Intent("com.oplus.romupdate.broadcast.rom_update_filter_check");
                                            intent.setPackage(applicationContext2.getPackageName());
                                            intent.putExtra("query_mode", "push");
                                            intent.putExtra("msg_code", str3);
                                            applicationContext2.sendBroadcast(intent, "oplus.permission.OPLUS_COMPONENT_SAFE");
                                        } else {
                                            boolean z10 = ye.a;
                                            long jCurrentTimeMillis = System.currentTimeMillis() + 120000 + ((long) (Math.random() * ((long) randomTime) * a.e));
                                            nb.a("TimeUtils", "push alarm is " + jCurrentTimeMillis);
                                            ye.g(applicationContext2, jCurrentTimeMillis, "push", str3);
                                        }
                                    } else {
                                        nb.a("UpdatePushService", "wrong action name");
                                    }
                                }
                                stopSelf();
                            }
                            str2 = str5;
                            pushParams2 = pushParams;
                            StringBuilder sb3 = new StringBuilder("the toAct is ");
                            if (i2 != 101) {
                                z = true;
                            } else {
                                z = false;
                            }
                            sb3.append(z);
                            nb.a("UpdatePushService", sb3.toString());
                            str3 = str2;
                            yb.r(context, str3, i2, System.currentTimeMillis());
                            if (i2 == 0) {
                                nb.a("UpdatePushService", "the condition is matched");
                                action = pushParams2.getAction();
                                action.getClass();
                                if (action.equals("queryRusUpdate")) {
                                    nb.a("UpdatePushService", "wrong action name");
                                } else {
                                    nb.a("UpdatePushService", "start service");
                                    applicationContext2 = getApplicationContext();
                                    g8.A(applicationContext2).edit().putBoolean("pref.filter_check_alarm_set_by_push", true).apply();
                                    randomTime = pushParams2.getRandomTime();
                                    if (randomTime < 1) {
                                        boolean z11 = ye.a;
                                        Intent intent2 = new Intent("com.oplus.romupdate.broadcast.rom_update_filter_check");
                                        intent2.setPackage(applicationContext2.getPackageName());
                                        intent2.putExtra("query_mode", "push");
                                        intent2.putExtra("msg_code", str3);
                                        applicationContext2.sendBroadcast(intent2, "oplus.permission.OPLUS_COMPONENT_SAFE");
                                    } else {
                                        boolean z12 = ye.a;
                                        long jCurrentTimeMillis2 = System.currentTimeMillis() + 120000 + ((long) (Math.random() * ((long) randomTime) * a.e));
                                        nb.a("TimeUtils", "push alarm is " + jCurrentTimeMillis2);
                                        ye.g(applicationContext2, jCurrentTimeMillis2, "push", str3);
                                    }
                                }
                            }
                            stopSelf();
                        }
                    }
                    i = i5;
                    IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr);
                    Cipher cipher = Cipher.getInstance("AES/CTR/NoPadding");
                    cipher.init(2, secretKeySpec, ivParameterSpec);
                    str = new String(cipher.doFinal(k1.b(strSubstring.getBytes())));
                } catch (Exception e2) {
                    e = e2;
                    i = 0;
                }
                nb.a("UpdatePushService", "the push jsonString is " + str);
                pushParams = (PushParams) new bc(1).d(str, PushParams.class);
                if (pushParams == null) {
                    yb.r(context, str5, 101, System.currentTimeMillis());
                    return;
                }
                nb.a("UpdatePushService", "PushParms: action is " + pushParams.getAction() + ", busCode is " + pushParams.getBusCode() + ", expectVersion is " + pushParams.getExpectVersion() + ", imeiLimit is " + pushParams.getImeiLimit() + ", androids is " + pushParams.getAndroids() + ", otaPrefixs is " + pushParams.getOtaPrefixes() + ", OSes is " + pushParams.getOSes() + ", otaVersionRegex is " + pushParams.getOtaVersionRegex() + ", operatorLimitType is " + pushParams.getOperatorLimitType() + ", randomTime is " + pushParams.getRandomTime());
                applicationContext = getApplicationContext();
                if (applicationContext != null) {
                    string = g8.A(applicationContext).getString("pref.openid_guid", "");
                    if (TextUtils.isEmpty(string)) {
                        g8.l(applicationContext);
                        string = g8.A(applicationContext).getString("pref.openid_guid", "");
                    }
                    String strG3 = g8.g("ro.oplus.pipeline.carrier", "");
                    String strS2 = g8.s(applicationContext);
                    String strI2 = g8.i();
                    strG = g8.g("ro.build.version.ota", "");
                    if (strG != null) {
                        str4 = strG.split("_")[i];
                        if (g8.o() == 1 || str4 == null || !str4.contains("PDTTest")) {
                            strReplace = str4;
                        } else {
                            strReplace = str4.replace("PDTTest", "");
                        }
                    } else {
                        strReplace = null;
                    }
                    String strX2 = g8.x();
                    strT = g8.t();
                    nb.a("UpdatePushService", "productName is " + strX2 + ", android is " + strI2 + ", otaPrefix is " + strReplace + ", OS is " + strS2);
                    imeiLimit = pushParams.getImeiLimit();
                    if (imeiLimit != null) {
                        if (imeiLimit.isEmpty()) {
                            pushParams2 = pushParams;
                        } else {
                            strTrim = imeiLimit.trim();
                            length = strTrim.length();
                            if (length == 5 || string == null) {
                                pushParams2 = pushParams;
                            } else {
                                pushParams2 = pushParams;
                                if (string.length() >= 2) {
                                    i3 = Integer.parseInt(strTrim.substring(i, 2), 16);
                                    int i10 = Integer.parseInt(strTrim.substring(length - 2, length), 16);
                                    i4 = Integer.parseInt(string, 16);
                                    nb.a("UpdatePushService", "start is: " + i3 + ", ends is: " + i10 + ", imeiLastTwoValue is: " + i4);
                                    if (i4 >= i3 || i4 > i10) {
                                        r6 = 0;
                                    }
                                }
                            }
                            r6 = i;
                        }
                        r6 = 1;
                    } else {
                        pushParams2 = pushParams;
                        r6 = i;
                    }
                    boolean zA6 = a(strS2, pushParams2.getOSes());
                    boolean zA7 = a(strI2, pushParams2.getAndroids());
                    zA = a(strReplace, pushParams2.getOtaPrefixes());
                    zA2 = a(strX2, pushParams2.getProductNames());
                    otaVersionRegex = pushParams2.getOtaVersionRegex();
                    if (otaVersionRegex == null) {
                        zMatches = false;
                    } else if (otaVersionRegex.isEmpty()) {
                        zMatches = true;
                    } else if (strT == null) {
                        zMatches = false;
                    } else {
                        zMatches = Pattern.matches("(?i)".concat(otaVersionRegex), strT);
                    }
                    zA3 = a(strG3, pushParams2.getOperators());
                    operatorLimitType = pushParams2.getOperatorLimitType();
                    if (operatorLimitType != -1) {
                        if (operatorLimitType == 1) {
                            z2 = true;
                        } else if (operatorLimitType == 0) {
                            z2 = false;
                        } else {
                            z3 = false;
                        }
                        if (zA3 == z2) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                    } else {
                        z3 = true;
                    }
                    busCode = pushParams2.getBusCode();
                    String expectVersion2 = pushParams2.getExpectVersion();
                    if (busCode == null && expectVersion2 != null && !busCode.isEmpty()) {
                        ?? contentResolver = getContentResolver();
                        str2 = str5;
                        z5 = zMatches;
                        String[] strArr2 = {"filterName", "version"};
                        try {
                            z4 = zA2;
                            try {
                                Cursor cursorQuery = contentResolver.query(j5.a, strArr2, "filterName= '" + busCode + "'", null, null);
                                try {
                                    if (cursorQuery != null) {
                                        try {
                                            contentResolver = zA;
                                            contentResolver = contentResolver;
                                            if (cursorQuery.getCount() >= 1) {
                                                try {
                                                    cursorQuery.moveToFirst();
                                                    String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("filterName"));
                                                    String string3 = cursorQuery.getString(cursorQuery.getColumnIndex("version"));
                                                    long j = Long.parseLong(string3);
                                                    long j2 = Long.parseLong(expectVersion2);
                                                    nb.a("UpdatePushService", "fileName is " + string2 + ", version is " + string3 + ", busCode is " + busCode + ", expectVersion is " + expectVersion2);
                                                    if (!string2.equalsIgnoreCase(busCode) || j >= j2) {
                                                        if (j == j2) {
                                                            cursorQuery.close();
                                                            i2 = 102;
                                                            r21 = contentResolver;
                                                        } else {
                                                            cursorQuery.close();
                                                            r20 = contentResolver;
                                                        }
                                                    }
                                                    if (i2 != 101) {
                                                        z6 = true;
                                                    } else {
                                                        z6 = false;
                                                    }
                                                    ?? sb4 = new StringBuilder("bIi is ");
                                                    sb4.append(r6);
                                                    sb4.append(", bExVer is ");
                                                    sb4.append(z6);
                                                    sb4.append(", bOp is ");
                                                    sb4.append(zA3);
                                                    sb4.append(", bOS is ");
                                                    sb4.append(zA6);
                                                    sb4.append(", bOpWithLimit is ");
                                                    sb4.append(z3);
                                                    sb4.append(", bAdVer is ");
                                                    sb4.append(zA7);
                                                    sb4.append(", bOtaPx is ");
                                                    ?? r5 = r21;
                                                    sb4.append(r5);
                                                    sb4.append(", bPrName is ");
                                                    boolean z13 = z4;
                                                    sb4.append(z13);
                                                    sb4.append(", bOtaVerRx is ");
                                                    boolean z14 = z5;
                                                    sb4.append(z14);
                                                    nb.a("UpdatePushService", sb4.toString());
                                                    if (r6 != 0 || !z6 || !z3 || !zA6 || !zA7 || r5 == 0 || !z13 || !z14) {
                                                    }
                                                    StringBuilder sb5 = new StringBuilder("the toAct is ");
                                                    if (i2 != 101) {
                                                        z = true;
                                                    } else {
                                                        z = false;
                                                    }
                                                    sb5.append(z);
                                                    nb.a("UpdatePushService", sb5.toString());
                                                    str3 = str2;
                                                    yb.r(context, str3, i2, System.currentTimeMillis());
                                                    if (i2 == 0) {
                                                        nb.a("UpdatePushService", "the condition is matched");
                                                        action = pushParams2.getAction();
                                                        action.getClass();
                                                        if (action.equals("queryRusUpdate")) {
                                                            nb.a("UpdatePushService", "wrong action name");
                                                        } else {
                                                            nb.a("UpdatePushService", "start service");
                                                            applicationContext2 = getApplicationContext();
                                                            g8.A(applicationContext2).edit().putBoolean("pref.filter_check_alarm_set_by_push", true).apply();
                                                            randomTime = pushParams2.getRandomTime();
                                                            if (randomTime < 1) {
                                                                boolean z15 = ye.a;
                                                                Intent intent3 = new Intent("com.oplus.romupdate.broadcast.rom_update_filter_check");
                                                                intent3.setPackage(applicationContext2.getPackageName());
                                                                intent3.putExtra("query_mode", "push");
                                                                intent3.putExtra("msg_code", str3);
                                                                applicationContext2.sendBroadcast(intent3, "oplus.permission.OPLUS_COMPONENT_SAFE");
                                                            } else {
                                                                boolean z16 = ye.a;
                                                                long jCurrentTimeMillis3 = System.currentTimeMillis() + 120000 + ((long) (Math.random() * ((long) randomTime) * a.e));
                                                                nb.a("TimeUtils", "push alarm is " + jCurrentTimeMillis3);
                                                                ye.g(applicationContext2, jCurrentTimeMillis3, "push", str3);
                                                            }
                                                        }
                                                    }
                                                    stopSelf();
                                                } catch (Throwable th) {
                                                    th = th;
                                                    Throwable th2 = th;
                                                    try {
                                                        cursorQuery.close();
                                                        throw th2;
                                                    } catch (Throwable th3) {
                                                        th2.addSuppressed(th3);
                                                        throw th2;
                                                    }
                                                }
                                            }
                                            cursorQuery.close();
                                            i2 = 0;
                                            r21 = contentResolver;
                                            if (i2 != 101) {
                                                z6 = true;
                                            } else {
                                                z6 = false;
                                            }
                                            ?? sb6 = new StringBuilder("bIi is ");
                                            sb6.append(r6);
                                            sb6.append(", bExVer is ");
                                            sb6.append(z6);
                                            sb6.append(", bOp is ");
                                            sb6.append(zA3);
                                            sb6.append(", bOS is ");
                                            sb6.append(zA6);
                                            sb6.append(", bOpWithLimit is ");
                                            sb6.append(z3);
                                            sb6.append(", bAdVer is ");
                                            sb6.append(zA7);
                                            sb6.append(", bOtaPx is ");
                                            ?? r7 = r21;
                                            sb6.append(r7);
                                            sb6.append(", bPrName is ");
                                            boolean z17 = z4;
                                            sb6.append(z17);
                                            sb6.append(", bOtaVerRx is ");
                                            boolean z18 = z5;
                                            sb6.append(z18);
                                            nb.a("UpdatePushService", sb6.toString());
                                            if (r6 != 0) {
                                            }
                                            StringBuilder sb7 = new StringBuilder("the toAct is ");
                                            if (i2 != 101) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            sb7.append(z);
                                            nb.a("UpdatePushService", sb7.toString());
                                            str3 = str2;
                                            yb.r(context, str3, i2, System.currentTimeMillis());
                                            if (i2 == 0) {
                                                nb.a("UpdatePushService", "the condition is matched");
                                                action = pushParams2.getAction();
                                                action.getClass();
                                                if (action.equals("queryRusUpdate")) {
                                                    nb.a("UpdatePushService", "wrong action name");
                                                } else {
                                                    nb.a("UpdatePushService", "start service");
                                                    applicationContext2 = getApplicationContext();
                                                    g8.A(applicationContext2).edit().putBoolean("pref.filter_check_alarm_set_by_push", true).apply();
                                                    randomTime = pushParams2.getRandomTime();
                                                    if (randomTime < 1) {
                                                        boolean z19 = ye.a;
                                                        Intent intent4 = new Intent("com.oplus.romupdate.broadcast.rom_update_filter_check");
                                                        intent4.setPackage(applicationContext2.getPackageName());
                                                        intent4.putExtra("query_mode", "push");
                                                        intent4.putExtra("msg_code", str3);
                                                        applicationContext2.sendBroadcast(intent4, "oplus.permission.OPLUS_COMPONENT_SAFE");
                                                    } else {
                                                        boolean z110 = ye.a;
                                                        long jCurrentTimeMillis4 = System.currentTimeMillis() + 120000 + ((long) (Math.random() * ((long) randomTime) * a.e));
                                                        nb.a("TimeUtils", "push alarm is " + jCurrentTimeMillis4);
                                                        ye.g(applicationContext2, jCurrentTimeMillis4, "push", str3);
                                                    }
                                                }
                                            }
                                            stopSelf();
                                        } catch (Throwable th4) {
                                            th = th4;
                                            contentResolver = zA;
                                        }
                                    } else {
                                        contentResolver = zA;
                                    }
                                    if (cursorQuery != null) {
                                        cursorQuery.close();
                                    }
                                    i2 = 0;
                                    r21 = contentResolver;
                                } catch (Exception e3) {
                                    e = e3;
                                    r22 = contentResolver;
                                    nb.a("UpdatePushService", "query error when compare expect version in push: " + e.getMessage());
                                    r20 = r22;
                                }
                            } catch (Exception e4) {
                                e = e4;
                                r22 = zA;
                                nb.a("UpdatePushService", "query error when compare expect version in push: " + e.getMessage());
                                r20 = r22;
                                i2 = 101;
                                r21 = r20;
                                if (i2 != 101) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                ?? sb8 = new StringBuilder("bIi is ");
                                sb8.append(r6);
                                sb8.append(", bExVer is ");
                                sb8.append(z6);
                                sb8.append(", bOp is ");
                                sb8.append(zA3);
                                sb8.append(", bOS is ");
                                sb8.append(zA6);
                                sb8.append(", bOpWithLimit is ");
                                sb8.append(z3);
                                sb8.append(", bAdVer is ");
                                sb8.append(zA7);
                                sb8.append(", bOtaPx is ");
                                ?? r8 = r21;
                                sb8.append(r8);
                                sb8.append(", bPrName is ");
                                boolean z111 = z4;
                                sb8.append(z111);
                                sb8.append(", bOtaVerRx is ");
                                boolean z112 = z5;
                                sb8.append(z112);
                                nb.a("UpdatePushService", sb8.toString());
                                i2 = r6 != 0 ? 101 : 101;
                                StringBuilder sb9 = new StringBuilder("the toAct is ");
                                if (i2 != 101) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                sb9.append(z);
                                nb.a("UpdatePushService", sb9.toString());
                                str3 = str2;
                                yb.r(context, str3, i2, System.currentTimeMillis());
                                if (i2 == 0) {
                                    nb.a("UpdatePushService", "the condition is matched");
                                    action = pushParams2.getAction();
                                    action.getClass();
                                    if (action.equals("queryRusUpdate")) {
                                        nb.a("UpdatePushService", "wrong action name");
                                    } else {
                                        nb.a("UpdatePushService", "start service");
                                        applicationContext2 = getApplicationContext();
                                        g8.A(applicationContext2).edit().putBoolean("pref.filter_check_alarm_set_by_push", true).apply();
                                        randomTime = pushParams2.getRandomTime();
                                        if (randomTime < 1) {
                                            boolean z113 = ye.a;
                                            Intent intent5 = new Intent("com.oplus.romupdate.broadcast.rom_update_filter_check");
                                            intent5.setPackage(applicationContext2.getPackageName());
                                            intent5.putExtra("query_mode", "push");
                                            intent5.putExtra("msg_code", str3);
                                            applicationContext2.sendBroadcast(intent5, "oplus.permission.OPLUS_COMPONENT_SAFE");
                                        } else {
                                            boolean z114 = ye.a;
                                            long jCurrentTimeMillis5 = System.currentTimeMillis() + 120000 + ((long) (Math.random() * ((long) randomTime) * a.e));
                                            nb.a("TimeUtils", "push alarm is " + jCurrentTimeMillis5);
                                            ye.g(applicationContext2, jCurrentTimeMillis5, "push", str3);
                                        }
                                    }
                                }
                                stopSelf();
                            }
                        } catch (Exception e5) {
                            e = e5;
                            z4 = zA2;
                        }
                        if (i2 != 101) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        ?? sb10 = new StringBuilder("bIi is ");
                        sb10.append(r6);
                        sb10.append(", bExVer is ");
                        sb10.append(z6);
                        sb10.append(", bOp is ");
                        sb10.append(zA3);
                        sb10.append(", bOS is ");
                        sb10.append(zA6);
                        sb10.append(", bOpWithLimit is ");
                        sb10.append(z3);
                        sb10.append(", bAdVer is ");
                        sb10.append(zA7);
                        sb10.append(", bOtaPx is ");
                        ?? r9 = r21;
                        sb10.append(r9);
                        sb10.append(", bPrName is ");
                        boolean z115 = z4;
                        sb10.append(z115);
                        sb10.append(", bOtaVerRx is ");
                        boolean z116 = z5;
                        sb10.append(z116);
                        nb.a("UpdatePushService", sb10.toString());
                        if (r6 != 0) {
                        }
                        StringBuilder sb11 = new StringBuilder("the toAct is ");
                        if (i2 != 101) {
                            z = true;
                        } else {
                            z = false;
                        }
                        sb11.append(z);
                        nb.a("UpdatePushService", sb11.toString());
                        str3 = str2;
                        yb.r(context, str3, i2, System.currentTimeMillis());
                        if (i2 == 0) {
                            nb.a("UpdatePushService", "the condition is matched");
                            action = pushParams2.getAction();
                            action.getClass();
                            if (action.equals("queryRusUpdate")) {
                                nb.a("UpdatePushService", "wrong action name");
                            } else {
                                nb.a("UpdatePushService", "start service");
                                applicationContext2 = getApplicationContext();
                                g8.A(applicationContext2).edit().putBoolean("pref.filter_check_alarm_set_by_push", true).apply();
                                randomTime = pushParams2.getRandomTime();
                                if (randomTime < 1) {
                                    boolean z117 = ye.a;
                                    Intent intent6 = new Intent("com.oplus.romupdate.broadcast.rom_update_filter_check");
                                    intent6.setPackage(applicationContext2.getPackageName());
                                    intent6.putExtra("query_mode", "push");
                                    intent6.putExtra("msg_code", str3);
                                    applicationContext2.sendBroadcast(intent6, "oplus.permission.OPLUS_COMPONENT_SAFE");
                                } else {
                                    boolean z118 = ye.a;
                                    long jCurrentTimeMillis6 = System.currentTimeMillis() + 120000 + ((long) (Math.random() * ((long) randomTime) * a.e));
                                    nb.a("TimeUtils", "push alarm is " + jCurrentTimeMillis6);
                                    ye.g(applicationContext2, jCurrentTimeMillis6, "push", str3);
                                }
                            }
                        }
                        stopSelf();
                    }
                    str2 = str5;
                    z4 = zA2;
                    z5 = zMatches;
                    r20 = zA;
                    i2 = 101;
                    r21 = r20;
                    if (i2 != 101) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    ?? sb12 = new StringBuilder("bIi is ");
                    sb12.append(r6);
                    sb12.append(", bExVer is ");
                    sb12.append(z6);
                    sb12.append(", bOp is ");
                    sb12.append(zA3);
                    sb12.append(", bOS is ");
                    sb12.append(zA6);
                    sb12.append(", bOpWithLimit is ");
                    sb12.append(z3);
                    sb12.append(", bAdVer is ");
                    sb12.append(zA7);
                    sb12.append(", bOtaPx is ");
                    ?? r10 = r21;
                    sb12.append(r10);
                    sb12.append(", bPrName is ");
                    boolean z119 = z4;
                    sb12.append(z119);
                    sb12.append(", bOtaVerRx is ");
                    boolean z1110 = z5;
                    sb12.append(z1110);
                    nb.a("UpdatePushService", sb12.toString());
                    if (r6 != 0) {
                    }
                    StringBuilder sb13 = new StringBuilder("the toAct is ");
                    if (i2 != 101) {
                        z = true;
                    } else {
                        z = false;
                    }
                    sb13.append(z);
                    nb.a("UpdatePushService", sb13.toString());
                    str3 = str2;
                    yb.r(context, str3, i2, System.currentTimeMillis());
                    if (i2 == 0) {
                        nb.a("UpdatePushService", "the condition is matched");
                        action = pushParams2.getAction();
                        action.getClass();
                        if (action.equals("queryRusUpdate")) {
                            nb.a("UpdatePushService", "wrong action name");
                        } else {
                            nb.a("UpdatePushService", "start service");
                            applicationContext2 = getApplicationContext();
                            g8.A(applicationContext2).edit().putBoolean("pref.filter_check_alarm_set_by_push", true).apply();
                            randomTime = pushParams2.getRandomTime();
                            if (randomTime < 1) {
                                boolean z1111 = ye.a;
                                Intent intent7 = new Intent("com.oplus.romupdate.broadcast.rom_update_filter_check");
                                intent7.setPackage(applicationContext2.getPackageName());
                                intent7.putExtra("query_mode", "push");
                                intent7.putExtra("msg_code", str3);
                                applicationContext2.sendBroadcast(intent7, "oplus.permission.OPLUS_COMPONENT_SAFE");
                            } else {
                                boolean z1112 = ye.a;
                                long jCurrentTimeMillis7 = System.currentTimeMillis() + 120000 + ((long) (Math.random() * ((long) randomTime) * a.e));
                                nb.a("TimeUtils", "push alarm is " + jCurrentTimeMillis7);
                                ye.g(applicationContext2, jCurrentTimeMillis7, "push", str3);
                            }
                        }
                    }
                    stopSelf();
                }
                str2 = str5;
                pushParams2 = pushParams;
                StringBuilder sb14 = new StringBuilder("the toAct is ");
                if (i2 != 101) {
                    z = true;
                } else {
                    z = false;
                }
                sb14.append(z);
                nb.a("UpdatePushService", sb14.toString());
                str3 = str2;
                yb.r(context, str3, i2, System.currentTimeMillis());
                if (i2 == 0) {
                    nb.a("UpdatePushService", "the condition is matched");
                    action = pushParams2.getAction();
                    action.getClass();
                    if (action.equals("queryRusUpdate")) {
                        nb.a("UpdatePushService", "wrong action name");
                    } else {
                        nb.a("UpdatePushService", "start service");
                        applicationContext2 = getApplicationContext();
                        g8.A(applicationContext2).edit().putBoolean("pref.filter_check_alarm_set_by_push", true).apply();
                        randomTime = pushParams2.getRandomTime();
                        if (randomTime < 1) {
                            boolean z1113 = ye.a;
                            Intent intent8 = new Intent("com.oplus.romupdate.broadcast.rom_update_filter_check");
                            intent8.setPackage(applicationContext2.getPackageName());
                            intent8.putExtra("query_mode", "push");
                            intent8.putExtra("msg_code", str3);
                            applicationContext2.sendBroadcast(intent8, "oplus.permission.OPLUS_COMPONENT_SAFE");
                        } else {
                            boolean z1114 = ye.a;
                            long jCurrentTimeMillis8 = System.currentTimeMillis() + 120000 + ((long) (Math.random() * ((long) randomTime) * a.e));
                            nb.a("TimeUtils", "push alarm is " + jCurrentTimeMillis8);
                            ye.g(applicationContext2, jCurrentTimeMillis8, "push", str3);
                        }
                    }
                }
                stopSelf();
            }
            i = 0;
            pushParams = (PushParams) new bc(1).d(str, PushParams.class);
        } catch (Exception e6) {
            nb.a("UpdatePushService", "parse json error in push: " + e6.getMessage());
            pushParams = null;
        }
        str = null;
        nb.a("UpdatePushService", "the push jsonString is " + str);
        if (pushParams == null) {
            yb.r(context, str5, 101, System.currentTimeMillis());
            return;
        }
        nb.a("UpdatePushService", "PushParms: action is " + pushParams.getAction() + ", busCode is " + pushParams.getBusCode() + ", expectVersion is " + pushParams.getExpectVersion() + ", imeiLimit is " + pushParams.getImeiLimit() + ", androids is " + pushParams.getAndroids() + ", otaPrefixs is " + pushParams.getOtaPrefixes() + ", OSes is " + pushParams.getOSes() + ", otaVersionRegex is " + pushParams.getOtaVersionRegex() + ", operatorLimitType is " + pushParams.getOperatorLimitType() + ", randomTime is " + pushParams.getRandomTime());
        applicationContext = getApplicationContext();
        if (applicationContext != null) {
            string = g8.A(applicationContext).getString("pref.openid_guid", "");
            if (TextUtils.isEmpty(string)) {
                g8.l(applicationContext);
                string = g8.A(applicationContext).getString("pref.openid_guid", "");
            }
            String strG4 = g8.g("ro.oplus.pipeline.carrier", "");
            String strS3 = g8.s(applicationContext);
            String strI3 = g8.i();
            strG = g8.g("ro.build.version.ota", "");
            if (strG != null) {
                str4 = strG.split("_")[i];
                if (g8.o() == 1) {
                    strReplace = str4;
                } else {
                    strReplace = str4;
                }
            } else {
                strReplace = null;
            }
            String strX3 = g8.x();
            strT = g8.t();
            nb.a("UpdatePushService", "productName is " + strX3 + ", android is " + strI3 + ", otaPrefix is " + strReplace + ", OS is " + strS3);
            imeiLimit = pushParams.getImeiLimit();
            if (imeiLimit != null) {
                if (imeiLimit.isEmpty()) {
                    pushParams2 = pushParams;
                } else {
                    strTrim = imeiLimit.trim();
                    length = strTrim.length();
                    if (length == 5) {
                        pushParams2 = pushParams;
                        r6 = i;
                    } else {
                        pushParams2 = pushParams;
                        if (string.length() >= 2) {
                            r6 = i;
                        } else {
                            i3 = Integer.parseInt(strTrim.substring(i, 2), 16);
                            int i11 = Integer.parseInt(strTrim.substring(length - 2, length), 16);
                            i4 = Integer.parseInt(string, 16);
                            nb.a("UpdatePushService", "start is: " + i3 + ", ends is: " + i11 + ", imeiLastTwoValue is: " + i4);
                            if (i4 >= i3) {
                            }
                            r6 = 0;
                        }
                    }
                }
                r6 = 1;
            } else {
                pushParams2 = pushParams;
                r6 = i;
            }
            boolean zA8 = a(strS3, pushParams2.getOSes());
            boolean zA9 = a(strI3, pushParams2.getAndroids());
            zA = a(strReplace, pushParams2.getOtaPrefixes());
            zA2 = a(strX3, pushParams2.getProductNames());
            otaVersionRegex = pushParams2.getOtaVersionRegex();
            if (otaVersionRegex == null) {
                zMatches = false;
            } else if (otaVersionRegex.isEmpty()) {
                zMatches = true;
            } else if (strT == null) {
                zMatches = false;
            } else {
                zMatches = Pattern.matches("(?i)".concat(otaVersionRegex), strT);
            }
            zA3 = a(strG4, pushParams2.getOperators());
            operatorLimitType = pushParams2.getOperatorLimitType();
            if (operatorLimitType != -1) {
                if (operatorLimitType == 1) {
                    z2 = true;
                } else if (operatorLimitType == 0) {
                    z2 = false;
                } else {
                    z3 = false;
                }
                if (zA3 == z2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
            } else {
                z3 = true;
            }
            busCode = pushParams2.getBusCode();
            String expectVersion3 = pushParams2.getExpectVersion();
            if (busCode == null) {
                str2 = str5;
                z4 = zA2;
                z5 = zMatches;
                r20 = zA;
                i2 = 101;
                r21 = r20;
            } else {
                str2 = str5;
                z4 = zA2;
                z5 = zMatches;
                r20 = zA;
                i2 = 101;
                r21 = r20;
            }
            if (i2 != 101) {
                z6 = true;
            } else {
                z6 = false;
            }
            ?? sb15 = new StringBuilder("bIi is ");
            sb15.append(r6);
            sb15.append(", bExVer is ");
            sb15.append(z6);
            sb15.append(", bOp is ");
            sb15.append(zA3);
            sb15.append(", bOS is ");
            sb15.append(zA8);
            sb15.append(", bOpWithLimit is ");
            sb15.append(z3);
            sb15.append(", bAdVer is ");
            sb15.append(zA9);
            sb15.append(", bOtaPx is ");
            ?? r11 = r21;
            sb15.append(r11);
            sb15.append(", bPrName is ");
            boolean z1115 = z4;
            sb15.append(z1115);
            sb15.append(", bOtaVerRx is ");
            boolean z1116 = z5;
            sb15.append(z1116);
            nb.a("UpdatePushService", sb15.toString());
            if (r6 != 0) {
            }
            StringBuilder sb16 = new StringBuilder("the toAct is ");
            if (i2 != 101) {
                z = true;
            } else {
                z = false;
            }
            sb16.append(z);
            nb.a("UpdatePushService", sb16.toString());
            str3 = str2;
            yb.r(context, str3, i2, System.currentTimeMillis());
            if (i2 == 0) {
                nb.a("UpdatePushService", "the condition is matched");
                action = pushParams2.getAction();
                action.getClass();
                if (action.equals("queryRusUpdate")) {
                    nb.a("UpdatePushService", "wrong action name");
                } else {
                    nb.a("UpdatePushService", "start service");
                    applicationContext2 = getApplicationContext();
                    g8.A(applicationContext2).edit().putBoolean("pref.filter_check_alarm_set_by_push", true).apply();
                    randomTime = pushParams2.getRandomTime();
                    if (randomTime < 1) {
                        boolean z1117 = ye.a;
                        Intent intent9 = new Intent("com.oplus.romupdate.broadcast.rom_update_filter_check");
                        intent9.setPackage(applicationContext2.getPackageName());
                        intent9.putExtra("query_mode", "push");
                        intent9.putExtra("msg_code", str3);
                        applicationContext2.sendBroadcast(intent9, "oplus.permission.OPLUS_COMPONENT_SAFE");
                    } else {
                        boolean z1118 = ye.a;
                        long jCurrentTimeMillis9 = System.currentTimeMillis() + 120000 + ((long) (Math.random() * ((long) randomTime) * a.e));
                        nb.a("TimeUtils", "push alarm is " + jCurrentTimeMillis9);
                        ye.g(applicationContext2, jCurrentTimeMillis9, "push", str3);
                    }
                }
            }
            stopSelf();
        }
        str2 = str5;
        pushParams2 = pushParams;
        StringBuilder sb17 = new StringBuilder("the toAct is ");
        if (i2 != 101) {
            z = true;
        } else {
            z = false;
        }
        sb17.append(z);
        nb.a("UpdatePushService", sb17.toString());
        str3 = str2;
        yb.r(context, str3, i2, System.currentTimeMillis());
        if (i2 == 0) {
            nb.a("UpdatePushService", "the condition is matched");
            action = pushParams2.getAction();
            action.getClass();
            if (action.equals("queryRusUpdate")) {
                nb.a("UpdatePushService", "wrong action name");
            } else {
                nb.a("UpdatePushService", "start service");
                applicationContext2 = getApplicationContext();
                g8.A(applicationContext2).edit().putBoolean("pref.filter_check_alarm_set_by_push", true).apply();
                randomTime = pushParams2.getRandomTime();
                if (randomTime < 1) {
                    boolean z1119 = ye.a;
                    Intent intent10 = new Intent("com.oplus.romupdate.broadcast.rom_update_filter_check");
                    intent10.setPackage(applicationContext2.getPackageName());
                    intent10.putExtra("query_mode", "push");
                    intent10.putExtra("msg_code", str3);
                    applicationContext2.sendBroadcast(intent10, "oplus.permission.OPLUS_COMPONENT_SAFE");
                } else {
                    boolean z11110 = ye.a;
                    long jCurrentTimeMillis10 = System.currentTimeMillis() + 120000 + ((long) (Math.random() * ((long) randomTime) * a.e));
                    nb.a("TimeUtils", "push alarm is " + jCurrentTimeMillis10);
                    ye.g(applicationContext2, jCurrentTimeMillis10, "push", str3);
                }
            }
        }
        stopSelf();
    }
}
