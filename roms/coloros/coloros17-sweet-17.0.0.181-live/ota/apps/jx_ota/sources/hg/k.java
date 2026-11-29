package hg;

import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.content.res.Configuration;
import android.graphics.Typeface;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.view.animation.AnimationUtils;
import androidx.emoji2.text.n;
import androidx.emoji2.text.q;
import androidx.emoji2.text.r;
import com.allawn.cryptography.util.KeyUtil;
import com.customer.feedback.sdk.util.LogUtil;
import com.heytap.nearx.tangramconfig.AreaHostServiceKt;
import com.oplus.drs.core.provider.DcsCompatEventConverter;
import com.oplus.drs.core.provider.DrsTrackProvider;
import com.oplus.drs.rom.sdk.comm.util.NetworkUtil$NetworkStateReceiver;
import com.oplus.ota.R;
import com.oplus.ota.enterprise.EnterpriseJobService;
import com.oppo.obus.common.configmetadata.core.entity.common.MinCommonConfig;
import com.oppo.obus.common.configmetadata.core.entity.host.MinHostConfig;
import com.oppo.obus.common.configmetadata.core.enums.Area;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import kotlin.Pair;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile Context f9724a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static com.oplus.drs.rom.sdk.comm.util.a f9725b = null;
    public static NetworkUtil$NetworkStateReceiver c = null;
    public static NetworkInfo d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static RSAPublicKey f9726e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static int f9727f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static int f9728g = -1;

    public static ArrayList A(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        for (int i9 = 0; i9 < jSONArray.length(); i9++) {
            try {
                Object obj = jSONArray.get(i9);
                if (obj instanceof JSONObject) {
                    arrayList.add(B((JSONObject) obj));
                } else if (obj instanceof JSONArray) {
                    arrayList.add(A((JSONArray) obj));
                } else {
                    arrayList.add(obj);
                }
            } catch (JSONException unused) {
            }
        }
        return arrayList;
    }

    public static HashMap B(JSONObject jSONObject) {
        HashMap map = new HashMap();
        if (jSONObject == null) {
            return map;
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                Object obj = jSONObject.get(next);
                if (obj instanceof JSONObject) {
                    map.put(next, B((JSONObject) obj));
                } else if (obj instanceof JSONArray) {
                    map.put(next, A((JSONArray) obj));
                } else {
                    map.put(next, obj);
                }
            } catch (JSONException unused) {
            }
        }
        return map;
    }

    public static JSONArray C(List list) {
        JSONArray jSONArray = new JSONArray();
        for (Object obj : list) {
            if (obj instanceof Map) {
                jSONArray.put(E((Map) obj));
            } else if (obj instanceof List) {
                jSONArray.put(C((List) obj));
            } else if ((obj instanceof JSONObject) || (obj instanceof JSONArray)) {
                jSONArray.put(obj);
            } else {
                jSONArray.put(obj);
            }
        }
        return jSONArray;
    }

    public static long D(int i9, byte[] bArr) {
        return ((long) (((bArr[i9 + 3] & 255) << 24) | (bArr[i9] & 255) | ((bArr[i9 + 1] & 255) << 8) | ((bArr[i9 + 2] & 255) << 16))) & 4294967295L;
    }

    public static JSONObject E(Map map) {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : map.entrySet()) {
            try {
                Object value = entry.getValue();
                if (value instanceof Map) {
                    jSONObject.put((String) entry.getKey(), E((Map) value));
                } else if (value instanceof List) {
                    jSONObject.put((String) entry.getKey(), C((List) value));
                } else if ((value instanceof JSONObject) || (value instanceof JSONArray)) {
                    jSONObject.put((String) entry.getKey(), value);
                } else {
                    jSONObject.put((String) entry.getKey(), value);
                }
            } catch (JSONException unused) {
            }
        }
        return jSONObject;
    }

    public static Typeface F(Configuration configuration, Typeface typeface) {
        int i9 = configuration.fontWeightAdjustment;
        if (i9 == Integer.MAX_VALUE || i9 == 0) {
            return null;
        }
        return Typeface.create(typeface, o9.e.i(typeface.getWeight() + configuration.fontWeightAdjustment, 1, 1000), typeface.isItalic());
    }

    public static int G(List list) {
        int i9 = 0;
        if (list != null && !list.isEmpty()) {
            i9 = list.get(0) != null ? ((h9.d) list.get(0)).f9605k : 0;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                h9.d dVar = (h9.d) it.next();
                if (dVar != null) {
                    if (i9 == 0) {
                        i9 = dVar.f9605k;
                    } else if (dVar.f9605k != i9) {
                        v8.d.k("EventRulesProviderDelegate", "resolveDbEventVersion: multi-version rules detected, appId=" + dVar.f9597a + ", expectedVersion=" + i9 + ", actualVersion=" + dVar.f9605k);
                        return Math.min(i9, dVar.f9605k);
                    }
                }
            }
        }
        return i9;
    }

    public static boolean H(String str) {
        MinCommonConfig minCommonConfig = x8.b.c.f2627g;
        if (minCommonConfig == null) {
            return true;
        }
        Integer sdkFilterGlobalSwitch = minCommonConfig.getSdkFilterGlobalSwitch();
        if (sdkFilterGlobalSwitch != null && sdkFilterGlobalSwitch.intValue() == 0) {
            return false;
        }
        List<String> sdkFilterWhiteAppIdList = minCommonConfig.getSdkFilterWhiteAppIdList();
        if (sdkFilterWhiteAppIdList == null || sdkFilterWhiteAppIdList.isEmpty() || TextUtils.isEmpty(str) || !sdkFilterWhiteAppIdList.contains(str)) {
            return true;
        }
        v8.d.e("EventRulesProviderDelegate", "sdk prefilter disabled by white appId list, appId=" + str);
        return false;
    }

    public static void I(Context context) {
        long j2;
        Calendar calendar = Calendar.getInstance();
        int i9 = calendar.get(11);
        int i10 = calendar.get(12);
        int i11 = calendar.get(13);
        int i12 = (i10 * 60) + (i9 * 3600) + i11;
        StringBuilder sbT = androidx.view.e.t("hour: ", i9, ", minute: ", i10, ", second: ");
        sbT.append(i11);
        sbT.append(", currentTime: ");
        sbT.append(i12);
        n8.l.c("EnterpriseOTAStrategy", sbT.toString());
        ic.f fVar = new ic.f(context);
        int i13 = 24000;
        int iE = fVar.e(24000, "check_cycle_round");
        int iE2 = fVar.e(-1, "check_cycle_offset");
        if (iE2 >= 86400 || iE2 < 0) {
            iE2 = new Random().nextInt(24000);
            fVar.r(iE2, "check_cycle_offset");
            fVar.m("check_cycle_stregy_version");
        }
        if (iE <= 0) {
            fVar.m("check_cycle_stregy_version");
        } else {
            i13 = iE;
        }
        n8.l.c("EnterpriseOTAStrategy", "checkCycleRound: " + i13 + ", checkCycleOffset: " + iE2);
        ArrayList arrayList = new ArrayList();
        for (int i14 = iE2; i14 < 86400 && i14 >= 0; i14 += i13) {
            arrayList.add(Integer.valueOf(i14));
        }
        arrayList.add(Integer.valueOf(iE2 + 86400));
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                j2 = -1;
                break;
            }
            int iIntValue = ((Integer) it.next()).intValue();
            if (i12 <= iIntValue) {
                j2 = ((long) (iIntValue - i12)) * 1000;
                break;
            }
        }
        n8.l.c("EnterpriseOTAStrategy", "diTriggerTime: " + j2);
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        jobScheduler.cancel(20200628);
        if (j2 >= 0) {
            JobInfo.Builder builder = new JobInfo.Builder(20200628, new ComponentName(context.getPackageName(), EnterpriseJobService.class.getName()));
            builder.setMinimumLatency(j2);
            builder.setRequiredNetworkType(1);
            JobInfo jobInfoBuild = builder.build();
            jobScheduler.schedule(jobInfoBuild);
            n8.l.c("EnterpriseOTAStrategy", "set job : id is " + jobInfoBuild.getId());
        }
    }

    public static void J(View view, Activity activity) {
        int integer = activity.getResources().getInteger(R.integer.coui_animation_time_move_slow);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "Alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(integer);
        objectAnimatorOfFloat.setInterpolator(AnimationUtils.loadInterpolator(activity, R.anim.coui_curve_opacity_inout));
        objectAnimatorOfFloat.start();
    }

    public static final Pair K(Object obj, String str) {
        return new Pair(obj, str);
    }

    public static void L(long j2, byte[] bArr, int i9) {
        int i10 = 0;
        while (i10 < 4) {
            bArr[i9 + i10] = (byte) (255 & j2);
            i10++;
            j2 >>= 8;
        }
    }

    public static void M(Context context) {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager != null) {
                d = connectivityManager.getActiveNetworkInfo();
            }
        } catch (Exception unused) {
        }
    }

    public static /* synthetic */ String N(int i9) {
        switch (i9) {
            case 1:
                return "NONE";
            case 2:
                return "BOOLEAN_VALUE";
            case 3:
                return "STRING_VALUE";
            case 4:
                return "INT_VALUE";
            case 5:
                return "LONG_VALUE";
            case 6:
                return "FLOAT_VALUE";
            case 7:
                return "DOUBLE_VALUE";
            default:
                return "BUNDLE_VALUE";
        }
    }

    public static String O(String str, Object... objArr) {
        int length;
        int iIndexOf;
        StringBuilder sb2 = new StringBuilder(str.length() + (objArr.length * 16));
        int i9 = 0;
        int i10 = 0;
        while (true) {
            length = objArr.length;
            if (i9 >= length || (iIndexOf = str.indexOf("%s", i10)) == -1) {
                break;
            }
            sb2.append((CharSequence) str, i10, iIndexOf);
            sb2.append(P(objArr[i9]));
            i10 = iIndexOf + 2;
            i9++;
        }
        sb2.append((CharSequence) str, i10, str.length());
        if (i9 < length) {
            String str2 = " [";
            while (i9 < objArr.length) {
                sb2.append(str2);
                sb2.append(P(objArr[i9]));
                i9++;
                str2 = ", ";
            }
            sb2.append(']');
        }
        return sb2.toString();
    }

    public static String P(Object obj) {
        if (obj == null) {
            return "null";
        }
        try {
            return obj.toString();
        } catch (Exception e3) {
            String name = obj.getClass().getName();
            String hexString = Integer.toHexString(System.identityHashCode(obj));
            String strQ = androidx.view.e.q(new StringBuilder(name.length() + 1 + String.valueOf(hexString).length()), name, "@", hexString);
            Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(strQ), (Throwable) e3);
            String name2 = e3.getClass().getName();
            StringBuilder sb2 = new StringBuilder(strQ.length() + 8 + name2.length() + 1);
            dc.a.s(sb2, "<", strQ, " threw ", name2);
            sb2.append(">");
            return sb2.toString();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.lang.Object, org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Object, org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2, types: [int] */
    /* JADX WARN: Type inference failed for: r7v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v4 */
    public static String a(String str, int i9, int i10, boolean z10, boolean z11, List list, String str2, boolean z12) throws JSONException {
        ?? jSONObject = new JSONObject();
        if (str == null) {
            str = "";
        }
        jSONObject.put("appId", str);
        jSONObject.put(DrsTrackProvider.ARG_EVENT_VERSION, i9);
        jSONObject.put(DrsTrackProvider.ARG_SAMPLE_VERSION, i10);
        jSONObject.put("prefilterEnabled", z10);
        jSONObject.put("notModified", z11);
        jSONObject.put("debugMode", z12);
        if (!z10 || z11) {
            return jSONObject.toString();
        }
        ?? jSONArray = new JSONArray();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                h9.d dVar = (h9.d) it.next();
                if (dVar != null) {
                    int i11 = dVar.f9603i;
                    ?? T = 0;
                    int i12 = i11 == 4 ? 1 : 0;
                    if (i11 == 4) {
                        T = TextUtils.isEmpty(str2) ? 1 : j8.b.t(dVar.f9604j, str2);
                    }
                    if (i12 != 1 || T != 1 || dVar.f9602h == 2) {
                        ?? jSONObject2 = new JSONObject();
                        jSONObject2.put("eventGroup", dVar.c);
                        jSONObject2.put(DcsCompatEventConverter.EVT_EVENT_ID, dVar.d);
                        jSONObject2.put("statusDecision", i12);
                        jSONObject2.put("samplingDecision", T);
                        jSONObject2.put("uploadType", dVar.f9602h);
                        jSONArray.put(jSONObject2);
                    }
                }
            }
        }
        jSONObject.put("rules", jSONArray);
        return jSONObject.toString();
    }

    public static String b(String str, int i9, int i10, String str2, boolean z10) {
        String str3;
        try {
            if (!TextUtils.isEmpty(str) && x8.b.c != null) {
                ((ThreadPoolExecutor) r8.e.f()).execute(new n(3));
                boolean z11 = o9.e.z(str);
                boolean zH = H(str);
                a9.a aVar = (a9.a) x8.b.c.f2629i.get(str);
                int i11 = aVar != null ? aVar.f173a : 0;
                int iJ = x8.b.c.j(str);
                boolean z12 = true;
                boolean z13 = i11 == i9 && iJ == i10;
                List listEmptyList = Collections.emptyList();
                if (!zH) {
                    z12 = false;
                } else if (!z13 || z10) {
                    listEmptyList = x8.b.c.f2632l.e(str);
                    z12 = false;
                } else {
                    List listE = x8.b.c.f2632l.e(str);
                    int iG = G(listE);
                    if (iG > 0 && iG != i11) {
                        v8.d.k("EventRulesProviderDelegate", "memory/db event version mismatch, force full snapshot, appId=" + str + ", memoryEventVersion=" + i11 + ", dbEventVersion=" + iG);
                        z12 = false;
                        listEmptyList = listE;
                        i11 = iG;
                    }
                }
                int size = listEmptyList != null ? listEmptyList.size() : 0;
                StringBuilder sb2 = new StringBuilder("buildResponse appId=");
                sb2.append(str);
                sb2.append(", debugMode=");
                sb2.append(z11);
                sb2.append(", prefilterEnabled=");
                sb2.append(zH);
                sb2.append(", notModified=");
                sb2.append(z12);
                sb2.append(", versionsMatch=");
                sb2.append(z13);
                sb2.append(", currentEventVersion=");
                sb2.append(i11);
                sb2.append(", currentSampleVersion=");
                sb2.append(iJ);
                sb2.append(", totalDbRules=");
                sb2.append(size);
                sb2.append(", duid=");
                if (str2 == null || str2.isEmpty()) {
                    str3 = "(empty)";
                } else if (str2.length() <= 8) {
                    str3 = str2;
                } else {
                    str3 = "***" + str2.substring(str2.length() - 8);
                }
                sb2.append(str3);
                sb2.append(", forceFull=");
                sb2.append(z10);
                v8.d.j("EventRulesProviderDelegate", sb2.toString());
                return a(str, i11, iJ, zH, z12, listEmptyList, str2, z11);
            }
            v8.d.k("EventRulesProviderDelegate", "buildResponse: appId empty or configService null, return default. appId=" + str);
            return a(str, 0, 0, true, false, Collections.emptyList(), null, false);
        } catch (Throwable th) {
            v8.d.i("EventRulesProviderDelegate", "buildResponse exception: " + th.getMessage());
            try {
                return a(str, 0, 0, true, false, Collections.emptyList(), null, false);
            } catch (Exception unused) {
                return androidx.view.e.p(new StringBuilder("{\"appId\":\""), str == null ? "" : str, "\",\"prefilterEnabled\":true,\"notModified\":false,\"debugMode\":false}");
            }
        }
    }

    public static boolean c(Context context) {
        int iE = new ic.f(context).e(0, "ab_update_retry_times");
        n8.l.c("EnterpriseOTAStrategy", "canRetry :" + iE + "/3");
        return iE < 3;
    }

    public static void d(int i9) {
        if (2 > i9 || i9 >= 37) {
            StringBuilder sbR = androidx.view.e.r(i9, "radix ", " was not in valid range ");
            sbR.append(new vf.c(2, 36, 1));
            throw new IllegalArgumentException(sbR.toString());
        }
    }

    public static int e(byte b4, byte b6) {
        return Byte.toUnsignedInt(b4) - Byte.toUnsignedInt(b6);
    }

    public static byte[] f(byte[] bArr, byte[] bArr2) {
        if (bArr.length != 32) {
            throw new IllegalArgumentException("The key length in bytes must be 32.");
        }
        byte b4 = 0;
        long jD = D(0, bArr) & 67108863;
        long jD2 = (D(3, bArr) >> 2) & 67108611;
        long jD3 = (D(6, bArr) >> 4) & 67092735;
        long jD4 = (D(9, bArr) >> 6) & 66076671;
        long jD5 = (D(12, bArr) >> 8) & 1048575;
        long j2 = jD2 * 5;
        long j3 = jD3 * 5;
        long j4 = jD4 * 5;
        long j10 = jD5 * 5;
        int i9 = 17;
        byte[] bArr3 = new byte[17];
        long j11 = 0;
        int i10 = 0;
        long j12 = 0;
        long j13 = 0;
        long j14 = 0;
        long j15 = 0;
        while (i10 < bArr2.length) {
            int iMin = Math.min(16, bArr2.length - i10);
            System.arraycopy(bArr2, i10, bArr3, b4, iMin);
            bArr3[iMin] = 1;
            if (iMin != 16) {
                Arrays.fill(bArr3, iMin + 1, i9, b4);
            }
            long jD6 = j15 + (D(b4, bArr3) & 67108863);
            long jD7 = j11 + ((D(3, bArr3) >> 2) & 67108863);
            long jD8 = j12 + ((D(6, bArr3) >> 4) & 67108863);
            long jD9 = j13 + ((D(9, bArr3) >> 6) & 67108863);
            long jD10 = j14 + (((D(12, bArr3) >> 8) & 67108863) | ((long) (bArr3[16] << 24)));
            long j16 = (jD10 * j2) + (jD9 * j3) + (jD8 * j4) + (jD7 * j10) + (jD6 * jD);
            long j17 = (jD10 * j3) + (jD9 * j4) + (jD8 * j10) + (jD7 * jD) + (jD6 * jD2);
            long j18 = (jD10 * j4) + (jD9 * j10) + (jD8 * jD) + (jD7 * jD2) + (jD6 * jD3);
            long j19 = (jD10 * j10) + (jD9 * jD) + (jD8 * jD2) + (jD7 * jD3) + (jD6 * jD4);
            long j20 = jD9 * jD2;
            long j21 = jD10 * jD;
            long j22 = j17 + (j16 >> 26);
            long j23 = j18 + (j22 >> 26);
            long j24 = j19 + (j23 >> 26);
            long j25 = j21 + j20 + (jD8 * jD3) + (jD7 * jD4) + (jD6 * jD5) + (j24 >> 26);
            long j26 = j25 >> 26;
            j14 = j25 & 67108863;
            long j27 = (j26 * 5) + (j16 & 67108863);
            long j28 = j27 & 67108863;
            j11 = (j22 & 67108863) + (j27 >> 26);
            i10 += 16;
            j12 = j23 & 67108863;
            j13 = j24 & 67108863;
            b4 = 0;
            i9 = 17;
            j15 = j28;
        }
        long j29 = j12 + (j11 >> 26);
        long j30 = j29 & 67108863;
        long j31 = j13 + (j29 >> 26);
        long j32 = j31 & 67108863;
        long j33 = j14 + (j31 >> 26);
        long j34 = j33 & 67108863;
        long j35 = ((j33 >> 26) * 5) + j15;
        long j36 = j35 >> 26;
        long j37 = j35 & 67108863;
        long j38 = (j11 & 67108863) + j36;
        long j39 = j37 + 5;
        long j40 = j39 & 67108863;
        long j41 = j38 + (j39 >> 26);
        long j42 = j30 + (j41 >> 26);
        long j43 = j32 + (j42 >> 26);
        long j44 = (j34 + (j43 >> 26)) - 67108864;
        long j45 = j44 >> 63;
        long j46 = ~j45;
        long j47 = (j38 & j45) | (j41 & 67108863 & j46);
        long j48 = (j30 & j45) | (j42 & 67108863 & j46);
        long j49 = (j32 & j45) | (j43 & 67108863 & j46);
        long j50 = ((j37 & j45) | (j40 & j46) | (j47 << 26)) & 4294967295L;
        long j51 = ((j47 >> 6) | (j48 << 20)) & 4294967295L;
        long j52 = ((j48 >> 12) | (j49 << 14)) & 4294967295L;
        long j53 = ((((j44 & j46) | (j34 & j45)) << 8) | (j49 >> 18)) & 4294967295L;
        long jD11 = D(16, bArr) + j50;
        long jD12 = D(20, bArr) + j51 + (jD11 >> 32);
        long jD13 = D(24, bArr) + j52 + (jD12 >> 32);
        long jD14 = (D(28, bArr) + j53 + (jD13 >> 32)) & 4294967295L;
        byte[] bArr4 = new byte[16];
        L(jD11 & 4294967295L, bArr4, 0);
        L(jD12 & 4294967295L, bArr4, 4);
        L(jD13 & 4294967295L, bArr4, 8);
        L(jD14, bArr4, 12);
        return bArr4;
    }

    public static r g(Context context) {
        ProviderInfo providerInfo;
        com.oplus.ota.enterprise.download.b bVar;
        ApplicationInfo applicationInfo;
        PackageManager packageManager = context.getPackageManager();
        v6.a.h(packageManager, "Package manager required to locate emoji font provider");
        Iterator<ResolveInfo> it = packageManager.queryIntentContentProviders(new Intent("androidx.content.action.LOAD_EMOJI_FONT"), 0).iterator();
        while (true) {
            if (!it.hasNext()) {
                providerInfo = null;
                break;
            }
            providerInfo = it.next().providerInfo;
            if (providerInfo != null && (applicationInfo = providerInfo.applicationInfo) != null && (applicationInfo.flags & 1) == 1) {
                break;
            }
        }
        if (providerInfo == null) {
            bVar = null;
        } else {
            try {
                String str = providerInfo.authority;
                String str2 = providerInfo.packageName;
                Signature[] signatureArr = packageManager.getPackageInfo(str2, 64).signatures;
                ArrayList arrayList = new ArrayList();
                for (Signature signature : signatureArr) {
                    arrayList.add(signature.toByteArray());
                }
                bVar = new com.oplus.ota.enterprise.download.b(str, str2, "emojicompat-emoji-font", Collections.singletonList(arrayList));
            } catch (PackageManager.NameNotFoundException e3) {
                Log.wtf("emoji2.text.DefaultEmojiConfig", e3);
                bVar = null;
            }
        }
        if (bVar == null) {
            return null;
        }
        return new r(new q(context, bVar));
    }

    public static h9.c h(String str, String str2, String str3, long j2) {
        if (TextUtils.isEmpty("149700")) {
            throw new IllegalArgumentException("appId is null or empty");
        }
        if (TextUtils.isEmpty("reconciliation")) {
            throw new IllegalArgumentException("logTag is null or empty");
        }
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("eventId is null or empty");
        }
        if (TextUtils.isEmpty(str2)) {
            throw new IllegalArgumentException("bodyJson is null or empty");
        }
        if (TextUtils.isEmpty(str3)) {
            throw new IllegalArgumentException("sequenceId is null or empty");
        }
        if (j2 <= 0) {
            j2 = System.currentTimeMillis();
        }
        h9.c cVar = new h9.c("149700", "reconciliation", str, null, str3, j2, 1);
        cVar.f9579f = str2;
        cVar.f9596w = null;
        cVar.d = null;
        cVar.f9578e = null;
        cVar.f9591r = 1;
        cVar.f9588o = 0;
        return cVar;
    }

    public static com.coui.animatekit.core.context.a i() {
        Object objPutIfAbsent;
        if (Looper.myLooper() == null) {
            throw new IllegalStateException("AnimationContext.currentThread requires a looper thread");
        }
        Looper looperMyLooper = Looper.myLooper();
        kotlin.jvm.internal.j.d(looperMyLooper);
        if (Looper.getMainLooper() == looperMyLooper) {
            return (com.coui.animatekit.core.context.a) com.coui.animatekit.core.context.a.c.getValue();
        }
        ConcurrentHashMap concurrentHashMap = com.coui.animatekit.core.context.a.d;
        Object aVar = concurrentHashMap.get(looperMyLooper);
        if (aVar == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(looperMyLooper, (aVar = new com.coui.animatekit.core.context.a(looperMyLooper)))) != null) {
            aVar = objPutIfAbsent;
        }
        return (com.coui.animatekit.core.context.a) aVar;
    }

    public static String j(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        byte[] bytes = str.getBytes();
        int length = bytes.length;
        for (int i9 = 0; i9 < length; i9++) {
            bytes[i9] = (byte) (bytes[i9] ^ 8);
        }
        return new String(bytes);
    }

    public static final boolean k(char c4, char c6, boolean z10) {
        if (c4 == c6) {
            return true;
        }
        if (!z10) {
            return false;
        }
        char upperCase = Character.toUpperCase(c4);
        char upperCase2 = Character.toUpperCase(c6);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }

    public static String l(Context context, String str) {
        try {
            if (f9726e == null) {
                InputStream inputStreamOpen = context.getApplicationContext().getResources().getAssets().open("feedback_public_key.pem");
                try {
                    f9726e = o(p(inputStreamOpen));
                    inputStreamOpen.close();
                } catch (IOException unused) {
                    throw new IOException("公钥数据流读取错误");
                } catch (NullPointerException unused2) {
                    throw new IOException("公钥输入流为空");
                }
            }
            return n(str, f9726e);
        } catch (Exception e3) {
            LogUtil.e("RsaUtil", "exceptionInfo：" + e3);
            return "";
        }
    }

    public static String m(InputStream inputStream) {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            try {
                try {
                    String line = bufferedReader.readLine();
                    if (line != null) {
                        sb2.append(line);
                    } else {
                        try {
                            break;
                        } catch (Exception e3) {
                            LogUtil.e("BaseHelper", "exceptionInfo：" + e3);
                        }
                    }
                } catch (Exception e10) {
                    LogUtil.e("BaseHelper", "exceptionInfo：" + e10);
                    try {
                        inputStream.close();
                    } catch (Exception e11) {
                        LogUtil.e("BaseHelper", "exceptionInfo：" + e11);
                    }
                }
            } catch (Throwable th) {
                try {
                    inputStream.close();
                } catch (Exception e12) {
                    LogUtil.e("BaseHelper", "exceptionInfo：" + e12);
                }
                throw th;
            }
        }
        inputStream.close();
        return sb2.toString();
    }

    public static String n(String str, RSAPublicKey rSAPublicKey) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, IOException {
        Cipher cipher = Cipher.getInstance("RSA/None/PKCS1Padding");
        cipher.init(1, rSAPublicKey);
        int length = str.getBytes().length;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i9 = 0;
        int i10 = 0;
        while (true) {
            int i11 = length - i9;
            if (i11 <= 0) {
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
                return Base64.encodeToString(byteArray, 2);
            }
            byte[] bArrDoFinal = i11 > 117 ? cipher.doFinal(str.getBytes(), i9, 117) : cipher.doFinal(str.getBytes(), i9, i11);
            byteArrayOutputStream.write(bArrDoFinal, 0, bArrDoFinal.length);
            i10++;
            i9 = i10 * 117;
        }
    }

    public static RSAPublicKey o(String str) throws IOException {
        try {
            return (RSAPublicKey) KeyFactory.getInstance(KeyUtil.RSA).generatePublic(new X509EncodedKeySpec(Base64.decode(str, 0)));
        } catch (NullPointerException unused) {
            throw new IOException("公钥数据为空");
        } catch (NoSuchAlgorithmException unused2) {
            throw new IOException("无此算法");
        } catch (InvalidKeySpecException unused3) {
            throw new IOException("公钥非法");
        }
    }

    public static String p(InputStream inputStream) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                return sb2.toString();
            }
            if (line.charAt(0) != '-') {
                sb2.append(line);
                sb2.append('\r');
            }
        }
    }

    public static Context q(Context context) {
        Context applicationContext = context.getApplicationContext();
        return applicationContext != null ? applicationContext : context;
    }

    public static Area r(String str) {
        Area areaValueOf = null;
        if (!TextUtils.isEmpty(str)) {
            String strS = s(str);
            if (!TextUtils.isEmpty(strS)) {
                try {
                    areaValueOf = Area.valueOf(strS);
                } catch (Exception unused) {
                    v8.d.k("AreaUtil", "Area.valueOf failed for: " + strS);
                }
            }
            return areaValueOf == null ? t(str) : areaValueOf;
        }
        String strA = v8.k.f13406a;
        if (TextUtils.isEmpty(strA)) {
            strA = v8.k.a();
        }
        String strS2 = s(strA);
        if (!TextUtils.isEmpty(strS2)) {
            try {
                areaValueOf = Area.valueOf(strS2);
            } catch (Exception unused2) {
                v8.d.k("AreaUtil", "Area.valueOf failed for: " + strS2);
            }
        }
        return areaValueOf == null ? t(strA) : areaValueOf;
    }

    public static String s(String str) {
        Map<Area, List<String>> areaRegionMapping;
        String str2;
        HashMap map = c9.a.f2881a;
        String str3 = "SG";
        if (str != null && !str.isEmpty() && (str2 = (String) c9.a.f2881a.get(str.toUpperCase())) != null) {
            str3 = str2;
        }
        MinCommonConfig minCommonConfig = x8.b.c.f2627g;
        if (minCommonConfig != null && (areaRegionMapping = minCommonConfig.getAreaRegionMapping()) != null && !areaRegionMapping.isEmpty()) {
            for (Map.Entry<Area, List<String>> entry : areaRegionMapping.entrySet()) {
                List<String> value = entry.getValue();
                if (value != null && value.contains(str)) {
                    return entry.getKey().toString();
                }
            }
        }
        return str3;
    }

    public static Area t(String str) {
        if (TextUtils.isEmpty(str)) {
            return Area.SG;
        }
        String upperCase = str.toUpperCase();
        if ("CN".equals(upperCase) || AreaHostServiceKt.OC.equals(upperCase)) {
            return Area.CN;
        }
        String str2 = v8.k.f13406a;
        if (str.isEmpty() ? false : v8.k.f13407b.contains(str.toUpperCase())) {
            return Area.EU;
        }
        if ("US".equals(upperCase)) {
            return Area.US;
        }
        if ("RU".equals(upperCase)) {
            return Area.RU;
        }
        return "IN".equals(upperCase) ? Area.IN : Area.SG;
    }

    public static final String u() {
        String str;
        String str2;
        String strU;
        int i9 = f9728g;
        if (i9 < 0) {
            return "";
        }
        if (i9 == 0) {
            str = "cn";
        } else if (i9 == 1) {
            str = "in";
        } else if (i9 == 2) {
            str = "vn";
        } else if (i9 != 3) {
            str = i9 != 4 ? "" : "ru";
        } else {
            str = "sg";
        }
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (i9 != 0) {
            if (i9 != 4) {
                str2 = "-feedback.heytapmobile.com";
            } else {
                strU = dc.a.u("https://feedback-static-", str, ".allawnos.com");
            }
            return strU;
        }
        str2 = "-feedback.heytapmobi.com";
        strU = dc.a.u("https://static-", str, str2);
        return strU;
    }

    public static final String v() {
        String str;
        String str2;
        String strU;
        int i9 = f9728g;
        if (i9 < 0) {
            return "";
        }
        if (i9 == 0) {
            str = "cn";
        } else if (i9 == 1) {
            str = "in";
        } else if (i9 == 2) {
            str = "vn";
        } else if (i9 != 3) {
            str = i9 != 4 ? "" : "ru";
        } else {
            str = "sg";
        }
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (i9 != 0) {
            if (i9 != 4) {
                str2 = "-feedback.heytapmobile.com";
            } else {
                strU = dc.a.u("https://feedback-rest-", str, ".allawnos.com");
            }
            return strU;
        }
        str2 = "-feedback.heytapmobi.com";
        strU = dc.a.u("https://rest-", str, str2);
        return strU;
    }

    public static String w() {
        String str = v8.k.f13406a;
        return TextUtils.isEmpty(str) ? v8.k.a() : str;
    }

    public static boolean x(String str) {
        return str == null || str.trim().isEmpty();
    }

    public static boolean y(MinHostConfig minHostConfig) {
        return (minHostConfig == null || x(minHostConfig.getBizHost()) || x(minHostConfig.getTechHost())) ? false : true;
    }

    public static final boolean z(char c4) {
        return Character.isWhitespace(c4) || Character.isSpaceChar(c4);
    }
}
