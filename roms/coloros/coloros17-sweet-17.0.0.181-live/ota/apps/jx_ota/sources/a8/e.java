package a8;

import android.app.AlarmManager;
import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.OplusBaseConfiguration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import androidx.core.view.a1;
import androidx.preference.Preference;
import androidx.preference.PreferenceCategory;
import androidx.preference.PreferenceGroup;
import androidx.preference.PreferenceScreen;
import com.allawn.cryptography.util.KeyUtil;
import com.allawn.cryptography.util.cbor.CborTagType;
import com.coui.appcompat.preference.ListSelectedItemLayout;
import com.google.android.gms.internal.auth.zzee;
import com.google.common.util.concurrent.d0;
import com.oplus.ota.db.PackageListInfo;
import com.oplus.util.OplusTypeCastingHelper;
import com.support.appcompat.R$attr;
import com.support.appcompat.R$styleable;
import ic.f;
import ic.i;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.X509EncodedKeySpec;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.ExecutionException;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.j;
import kotlin.random.Random$Default;
import kotlin.reflect.w;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.channels.q;
import kotlinx.coroutines.y;
import n8.g;
import n8.h;
import okhttp3.f0;
import retrofit2.n;
import v8.l;

/* JADX INFO: loaded from: classes.dex */
public abstract class e implements a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile String f168a = "30819f300d06092a864886f70d010101050003818d0030818902818100e98125b956467aff1be1fb03177b3acea2435d8aea6ebee323e11549cb8e1bc960eea65e07dfbcfdd3b036e9155d17331ec8b510078aec0c869777108e0e5963596fbf2bdeae17932c0ed385501c3b56539c9488dc613bff603404ba5f09a17a0ebb2d587f76f9b1b4e94ee553725f7bb40b8b27c3e819ed8aecddc1d5e510a90203010001";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile boolean f169b = false;
    public static volatile Context c = null;
    public static volatile boolean d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f170e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static String f171f = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static w8.b f172g;

    public static String A() {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
    }

    public static synchronized String B(Context context) {
        if (f169b) {
            e9.a.G("AcIntercept.Rsa", "getNetRequestRsaPublicKey from memory:" + Thread.currentThread());
            return f168a;
        }
        String string = ((SharedPreferences) d.p(context).f167b).getString("key_rsa_pubkey", "");
        if (!TextUtils.isEmpty(string)) {
            e9.a.G("AcIntercept.Rsa", "refresh rsa public key:" + Thread.currentThread());
            f168a = string;
        }
        f169b = true;
        e9.a.G("AcIntercept.Rsa", "getNetRequestRsaPublicKey at last  " + Thread.currentThread());
        return f168a;
    }

    public static int C(Preference preference) {
        PreferenceGroup preferenceGroup = preference.O;
        int i9 = 0;
        if (preferenceGroup == null) {
            return 0;
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < preferenceGroup.V.size(); i10++) {
            Preference preferenceH = preferenceGroup.H(i10);
            if (preferenceH.C) {
                arrayList.add(preferenceH);
            }
        }
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (preference == arrayList.get(i11)) {
                i9 = i11;
                break;
            }
        }
        Object obj = i9 > 0 ? (Preference) arrayList.get(i9 - 1) : null;
        Object obj2 = i9 < size - 1 ? (Preference) arrayList.get(i9 + 1) : null;
        int i12 = (obj == null || (!(preferenceGroup instanceof PreferenceScreen) ? !(obj instanceof PreferenceCategory) : (obj instanceof com.coui.appcompat.preference.e) && ((com.coui.appcompat.preference.e) obj).a())) ? 1 : 2;
        if (obj2 != null) {
            if (preferenceGroup instanceof PreferenceScreen) {
                if ((obj2 instanceof com.coui.appcompat.preference.e) && ((com.coui.appcompat.preference.e) obj2).a()) {
                    return i12;
                }
            } else if (!(obj2 instanceof PreferenceCategory)) {
                return i12;
            }
        }
        return i12 == 1 ? 4 : 3;
    }

    public static void D(Context context) {
        boolean zIsDeviceProtectedStorage = context.isDeviceProtectedStorage();
        if (context instanceof Application) {
            c = context;
        } else {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            if (zIsDeviceProtectedStorage) {
                com.oplus.drs.rom.sdk.comm.log.c.b("FBE", "currentBuildVersion is " + Build.VERSION.SDK_INT + ", isFBEVersion:" + "file".equals(l.a("ro.crypto.type")), new Object[0]);
                if ("file".equals(l.a("ro.crypto.type"))) {
                    context = context.createDeviceProtectedStorageContext();
                }
            }
            c = context;
        }
        com.oplus.drs.rom.sdk.comm.log.c.f("DrsSdkCore", "context de=" + c.isDeviceProtectedStorage(), new Object[0]);
        Context context2 = c;
        d = context2.getPackageName().equals(w.u(context2));
    }

    public static boolean E(Context context) {
        if (context == null) {
            return false;
        }
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(R$styleable.COUITheme);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUITheme_isCOUIDarkTheme, false);
        typedArrayObtainStyledAttributes.recycle();
        return z10;
    }

    public static boolean F(Context context) {
        if (context == null || context.getTheme() == null) {
            return false;
        }
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(R$styleable.COUITheme);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUITheme_isCOUIDarkTheme, false);
        boolean z11 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUITheme_isCOUILightTheme, false);
        typedArrayObtainStyledAttributes.recycle();
        if (z10) {
            return true;
        }
        return !z11 && 32 == (context.getResources().getConfiguration().uiMode & 48);
    }

    public static boolean G() {
        boolean z10;
        PackageListInfo packageListInfoC = ic.b.f9933g.c();
        if (packageListInfoC != null) {
            int size = packageListInfoC.f7943a.size();
            int i9 = 0;
            while (true) {
                if (i9 >= size) {
                    n8.l.c("FlowControlUtil", "flowcontrol current is not ota package or ota package has downloaded finish");
                    z10 = false;
                    break;
                }
                if ((((Integer) packageListInfoC.c.get(i9)).intValue() == 0 || ((Integer) packageListInfoC.c.get(i9)).intValue() == 1) && ((Integer) packageListInfoC.f7949i.get(i9)).intValue() != 2) {
                    dc.a.m(i9, "flowcontrol current type is ota not download finish, current i is: ", "FlowControlUtil");
                    z10 = true;
                    break;
                }
                i9++;
            }
        } else {
            z10 = false;
            break;
        }
        boolean zI = h.I();
        boolean zC = f.f9938f.c("auto_download", false);
        boolean zC2 = f.f9938f.c("is_band_width_control", false);
        boolean zB1 = g.B1();
        boolean zV0 = g.V0();
        n8.l.c("FlowControlUtil", "flowcontrol the isOtaPackageNotDownloadFinish is:" + z10 + " and the isExpVersion is: " + zI + " and the isAutoDownload is: " + zC + " and the isBandWidthControl is: " + zC2 + " and the isSellMode is: " + zB1 + " and the isDailyOTA is: " + zV0);
        return !z10 || zI || !zC || !zC2 || zB1 || zV0;
    }

    public static boolean H(long j2) {
        long jW = g.w((String) i.f9941f.l("", "key_questionnaire_market_date"));
        int iE = i.f9941f.e(14, "key_questionnaire_market_duration_limit");
        long jE = ((long) i.f9941f.e(7, "key_questionnaire_active_duration_limit")) * 86400000;
        long j3 = jW + jE;
        long j4 = (((long) iE) * 86400000) + jW + jE;
        StringBuilder sbK = dc.a.k("user meet questionnaire conditions, alarmTime:", j2, ", alarmMinTime:");
        sbK.append(j3);
        sbK.append(", alarmMaxTime:");
        sbK.append(j4);
        n8.l.c("QuestionnaireStrategy", sbK.toString());
        if (j2 >= j3 && j2 <= j4) {
            return true;
        }
        n8.l.d("QuestionnaireStrategy", "the alarmTime is illegal, return");
        return false;
    }

    public static void I() {
        try {
            w8.b bVar = f172g;
            if (bVar != null) {
                SharedPreferences sharedPreferences = bVar.f13530a.f13531a;
                boolean zContains = false;
                if (sharedPreferences != null) {
                    try {
                        zContains = sharedPreferences.contains("USERTOKEN");
                    } catch (Throwable unused) {
                    }
                }
                if (zContains) {
                    f171f = f172g.c("USERTOKEN", "");
                }
            }
        } catch (Exception e3) {
            a.a.r("DRS_SDK_COMMON_UserTokenHelper", "loadFromCacheIfPossible error: " + e3.getMessage());
        }
    }

    public static final long J(Random$Default random$Default, vf.e eVar) {
        j.g(random$Default, "<this>");
        if (eVar.isEmpty()) {
            throw new IllegalArgumentException("Cannot get random in empty range: " + eVar);
        }
        long j2 = eVar.f13471b;
        long j3 = eVar.f13470a;
        if (j2 < Long.MAX_VALUE) {
            return random$Default.nextLong(j3, j2 + 1);
        }
        return j3 > Long.MIN_VALUE ? random$Default.nextLong(j3 - 1, j2) + 1 : random$Default.nextLong();
    }

    public static void K(View view, int i9) {
        if (view instanceof ListSelectedItemLayout) {
            ((ListSelectedItemLayout) view).setPositionInGroup(i9);
        }
    }

    public static void L(Context context, long j2) {
        int iE = i.f9941f.e(0, "key_questionnaire_alarm_delay_count");
        if (!H(j2)) {
            n8.l.d("QuestionnaireStrategy", "the delay triggerTime is illegal, return");
        } else if (N(context, "oplus.intent.action.NEW_USER_QUESTIONNAIRE_NOTIFY", "key_questionnaire_alarm_time", "key_questionnaire_alarm_delay_count", j2)) {
            i.f9941f.r(iE + 1, "key_questionnaire_alarm_delay_count");
        }
    }

    public static void M(Context context, long j2) {
        int iE = i.f9941f.e(0, "key_phone_questionnaire_alarm_delay_count");
        if (N(context, "oplus.intent.action.PHONE_QUESTIONNAIRE_NOTIFY", "key_phone_questionnaire_alarm_time", "key_phone_questionnaire_alarm_delay_count", j2)) {
            i.f9941f.r(iE + 1, "key_phone_questionnaire_alarm_delay_count");
        }
    }

    public static boolean N(Context context, String str, String str2, String str3, long j2) {
        if (context == null) {
            return false;
        }
        Intent intent = new Intent(str);
        intent.setPackage("com.oplus.ota");
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 335544320);
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        alarmManager.cancel(broadcast);
        n8.l.c("QuestionnaireStrategy", "setQuestionnaireAlarm triggerTime = " + g.E2(j2));
        alarmManager.setExact(1, j2, broadcast);
        i.f9941f.s(str2, j2);
        i.f9941f.r(0, str3);
        return true;
    }

    public static void O(Context context, long j2) {
        int iE = i.f9941f.e(0, "key_tablet_questionnaire_alarm_delay_count");
        if (N(context, "oplus.intent.action.TABLET_QUESTIONNAIRE_NOTIFY", "key_tablet_questionnaire_alarm_time", "key_tablet_questionnaire_alarm_delay_count", j2)) {
            i.f9941f.r(iE + 1, "key_tablet_questionnaire_alarm_delay_count");
        }
    }

    public static void P(Context context, long j2) {
        int iE = i.f9941f.e(0, "key_upgrade_satisfaction_questionnaire_alarm_delay_count");
        if (N(context, "oplus.intent.action.UPGRADE_SATISFACTION_QUESTIONNAIRE_NOTIFY", "key_upgrade_satisfaction_questionnaire_alarm_time", "key_upgrade_satisfaction_questionnaire_alarm_delay_count", j2)) {
            i.f9941f.r(iE + 1, "key_upgrade_satisfaction_questionnaire_alarm_delay_count");
        }
    }

    public static String Q(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            if (str == null) {
                str = "";
            }
            byte[] bArrDigest = messageDigest.digest(str.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb2 = new StringBuilder(bArrDigest.length * 2);
            for (byte b4 : bArrDigest) {
                sb2.append(String.format(Locale.US, "%02x", Byte.valueOf(b4)));
            }
            return sb2.toString();
        } catch (Throwable unused) {
            return "";
        }
    }

    public static final void S(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i9) {
        if (i9 < 0 || byteBuffer2.remaining() < i9 || byteBuffer3.remaining() < i9 || byteBuffer.remaining() < i9) {
            throw new IllegalArgumentException("That combination of buffers, offsets and length to xor result in out-of-bond accesses.");
        }
        for (int i10 = 0; i10 < i9; i10++) {
            byteBuffer.put((byte) (byteBuffer2.get() ^ byteBuffer3.get()));
        }
    }

    public static final byte[] T(byte[] bArr, int i9, byte[] bArr2, int i10, int i11) {
        if (i11 < 0 || bArr.length - i11 < i9 || bArr2.length - i11 < i10) {
            throw new IllegalArgumentException("That combination of buffers, offsets and length to xor result in out-of-bond accesses.");
        }
        byte[] bArr3 = new byte[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            bArr3[i12] = (byte) (bArr[i12 + i9] ^ bArr2[i12 + i10]);
        }
        return bArr3;
    }

    public static final byte[] U(byte[] bArr, byte[] bArr2) {
        if (bArr.length == bArr2.length) {
            return T(bArr, 0, bArr2, 0, bArr.length);
        }
        throw new IllegalArgumentException("The lengths of x and y should match.");
    }

    public static int V(int i9) {
        int[] iArr = {1, 2, 3, 4, 5, 6};
        for (int i10 = 0; i10 < 6; i10++) {
            int i11 = iArr[i10];
            int i12 = i11 - 1;
            if (i11 == 0) {
                throw null;
            }
            if (i12 == i9) {
                return i11;
            }
        }
        return 1;
    }

    public static String W(zzee zzeeVar) {
        StringBuilder sb2 = new StringBuilder(zzeeVar.zzd());
        for (int i9 = 0; i9 < zzeeVar.zzd(); i9++) {
            byte bZza = zzeeVar.zza(i9);
            if (bZza == 34) {
                sb2.append("\\\"");
            } else if (bZza == 39) {
                sb2.append("\\'");
            } else if (bZza != 92) {
                switch (bZza) {
                    case 7:
                        sb2.append("\\a");
                        break;
                    case 8:
                        sb2.append("\\b");
                        break;
                    case 9:
                        sb2.append("\\t");
                        break;
                    case 10:
                        sb2.append("\\n");
                        break;
                    case 11:
                        sb2.append("\\v");
                        break;
                    case 12:
                        sb2.append("\\f");
                        break;
                    case 13:
                        sb2.append("\\r");
                        break;
                    default:
                        if (bZza < 32 || bZza > 126) {
                            sb2.append('\\');
                            sb2.append((char) (((bZza >>> 6) & 3) + 48));
                            sb2.append((char) (((bZza >>> 3) & 7) + 48));
                            sb2.append((char) ((bZza & 7) + 48));
                        } else {
                            sb2.append((char) bZza);
                        }
                        break;
                }
            } else {
                sb2.append("\\\\");
            }
        }
        return sb2.toString();
    }

    public static void d(String str, String str2) {
        if (f170e) {
            Log.d("SauAar", str + ": " + str2);
        }
    }

    public static final Object e(d0 d0Var, ContinuationImpl continuationImpl) throws Throwable {
        try {
            if (d0Var.isDone()) {
                return com.google.common.util.concurrent.w.c(d0Var);
            }
            kotlinx.coroutines.i iVar = new kotlinx.coroutines.i(1, v6.a.A(continuationImpl));
            iVar.v();
            d0Var.addListener(new ta.a(d0Var, 4, iVar, false), com.google.common.util.concurrent.w.b());
            iVar.k(new q(d0Var, 2));
            Object objU = iVar.u();
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            return objU;
        } catch (ExecutionException e3) {
            Throwable cause = e3.getCause();
            j.d(cause);
            throw cause;
        }
    }

    public static final String f(Number number, Number number2) {
        return "Random range is empty: [" + number + ", " + number2 + ").";
    }

    public static void g(String str, String str2) {
        if (f170e) {
            Log.i("SauAar", str + ": " + str2);
        }
    }

    public static boolean h(Context context, String str, String str2, String str3) {
        if (context == null) {
            return false;
        }
        Intent intent = new Intent(str);
        intent.setPackage("com.oplus.ota");
        ((AlarmManager) context.getSystemService("alarm")).cancel(PendingIntent.getBroadcast(context, 0, intent, 335544320));
        n8.l.c("QuestionnaireStrategy", "cancelQuestionnaireAlarm");
        i.f9941f.m(str2);
        i.f9941f.m(str3);
        return true;
    }

    public static void i(Context context) {
        if (context == null) {
            return;
        }
        long jG = i.f9941f.g("key_questionnaire_alarm_time", 0L);
        long jG2 = i.f9941f.g("key_upgrade_satisfaction_questionnaire_alarm_time", 0L);
        long jG3 = i.f9941f.g("key_phone_questionnaire_alarm_time", 0L);
        long jG4 = i.f9941f.g("key_tablet_questionnaire_alarm_time", 0L);
        if (jG == 0 && jG2 == 0 && jG3 == 0 && jG4 == 0) {
            n8.l.c("QuestionnaireStrategy", "there is no questionnaire alarm before, return");
            return;
        }
        boolean zC = i.f9941f.c("key_questionnaire_feature_enabled", false);
        boolean zC2 = i.f9941f.c("key_upgrade_satisfaction_questionnaire_feature_enabled", false);
        boolean zC3 = i.f9941f.c("key_phone_questionnaire_feature_enabled", false);
        boolean zC4 = i.f9941f.c("key_tablet_questionnaire_feature_enabled", false);
        if (!zC && !zC2 && !zC3 && !zC4) {
            n8.l.c("QuestionnaireStrategy", "all questionnaire disabled, return");
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jG != 0) {
            if (jCurrentTimeMillis > jG) {
                n8.l.c("QuestionnaireStrategy", "questionnaire alarm have timeout");
                if (H(jCurrentTimeMillis)) {
                    n8.l.c("QuestionnaireStrategy", "currentTime meet questionnaire condition, notify directly");
                    hd.g.j(context).B();
                }
                i.f9941f.m("key_questionnaire_alarm_time");
                i.f9941f.m("key_questionnaire_alarm_delay_count");
            } else {
                n8.l.c("QuestionnaireStrategy", "questionnaire alarm have not come, restore");
                N(context, "oplus.intent.action.NEW_USER_QUESTIONNAIRE_NOTIFY", "key_questionnaire_alarm_time", "key_questionnaire_alarm_delay_count", jG);
            }
        }
        if (jG2 != 0) {
            if (jCurrentTimeMillis > jG2) {
                n8.l.c("QuestionnaireStrategy", "upgrade satisfaction questionnaire alarm have timeout, notify directly");
                hd.g.j(context).H();
                i.f9941f.m("key_upgrade_satisfaction_questionnaire_alarm_time");
                i.f9941f.m("key_upgrade_satisfaction_questionnaire_alarm_delay_count");
            } else {
                n8.l.c(r3, "upgrade satisfaction questionnaire alarm have not come, restore");
                N(context, "oplus.intent.action.UPGRADE_SATISFACTION_QUESTIONNAIRE_NOTIFY", "key_upgrade_satisfaction_questionnaire_alarm_time", "key_upgrade_satisfaction_questionnaire_alarm_delay_count", jG2);
            }
        }
        if (jG3 != 0) {
            if (jCurrentTimeMillis > jG3) {
                n8.l.c(r3, "phone questionnaire alarm have timeout, notify directly");
                hd.g.j(context).C();
                i.f9941f.m("key_phone_questionnaire_alarm_time");
                i.f9941f.m("key_phone_questionnaire_alarm_delay_count");
            } else {
                n8.l.c(r3, "phone questionnaire alarm have not come, restore");
                N(context, "oplus.intent.action.PHONE_QUESTIONNAIRE_NOTIFY", "key_phone_questionnaire_alarm_time", "key_phone_questionnaire_alarm_delay_count", jG2);
            }
        }
        if (jG4 != 0) {
            if (jCurrentTimeMillis <= jG4) {
                n8.l.c(r3, "tablet questionnaire alarm have not come, restore");
                N(context, "oplus.intent.action.TABLET_QUESTIONNAIRE_NOTIFY", "key_tablet_questionnaire_alarm_time", "key_tablet_questionnaire_alarm_delay_count", jG2);
            } else {
                n8.l.c(r3, "tablet questionnaire alarm have timeout, notify directly");
                hd.g.j(context).G();
                i.f9941f.m("key_tablet_questionnaire_alarm_time");
                i.f9941f.m("key_tablet_questionnaire_alarm_delay_count");
            }
        }
    }

    public static void j(Context context) {
        if (Settings.System.getLong(context.getContentResolver(), "key_questionnaire_active_time", 0L) == 0) {
            new dd.b(context, 0).start();
        }
    }

    public static byte[] l(byte[]... bArr) throws GeneralSecurityException {
        int length = 0;
        for (byte[] bArr2 : bArr) {
            if (length > CborTagType.MAX_VALUE - bArr2.length) {
                throw new GeneralSecurityException("exceeded size limit");
            }
            length += bArr2.length;
        }
        byte[] bArr3 = new byte[length];
        int length2 = 0;
        for (byte[] bArr4 : bArr) {
            System.arraycopy(bArr4, 0, bArr3, length2, bArr4.length);
            length2 += bArr4.length;
        }
        return bArr3;
    }

    public static String m(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return Q("");
        }
        Collections.sort(arrayList);
        StringBuilder sb2 = new StringBuilder();
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            if (i9 > 0) {
                sb2.append('\n');
            }
            sb2.append((String) arrayList.get(i9));
        }
        return Q(sb2.toString());
    }

    public static void n(String str, String str2) {
        Log.w("SauAar", str + ": " + str2);
    }

    public static String o(String str) throws InvalidKeySpecException, NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance(KeyUtil.RSA).generatePublic(new X509EncodedKeySpec(Base64.decode("MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAnroYy8KlC0/RpsCufm/kMFIAOVDQksKKeXPrg3m1Y/pBhKwIWg6QRLOF3vWbyDcw4WDOkXHWpF0HF106/SkamjELRqRJWTk/wrJb/yYKUHzue2oZ+YqaA/RLpue8S2aQ7d6ubcQuhHfZDCJYzEl+76+2KWE4EL8Mm8JAIG2+O6iifIbc5Ip3HNNkcrf6lILuIgdeGSTIxtfCvblc+lWhZGGGGmzU/Xc7fip9mI09+Ex9/0YFqaQlRG37Q0GgCWbEgJJHfutV562MJNis8cgC/vz1PCb6Ghcr+XKIaWyPZOVNFhLWkCEqISPlIPiu+EkfFmzngqKjFxKeQbeUcI54xwIDAQAB", 0)));
        Cipher cipher = Cipher.getInstance("RSA/NONE/OAEPPadding");
        cipher.init(1, publicKeyGeneratePublic, new OAEPParameterSpec("SHA-256", "MGF1", new MGF1ParameterSpec("SHA-256"), PSource.PSpecified.DEFAULT));
        return Base64.encodeToString(cipher.doFinal(str.getBytes()), 0);
    }

    public static final boolean p(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr2 == null || bArr.length != bArr2.length) {
            return false;
        }
        int i9 = 0;
        for (int i10 = 0; i10 < bArr.length; i10++) {
            i9 |= bArr[i10] ^ bArr2[i10];
        }
        return i9 == 0;
    }

    public static yf.b q(y yVar, sf.c cVar) {
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
        CoroutineStart coroutineStart = CoroutineStart.DEFAULT;
        if (!coroutineStart.isLazy()) {
            yf.c cVar2 = new yf.c(a0.q(yVar, emptyCoroutineContext));
            coroutineStart.invoke(cVar, cVar2, cVar2);
            return cVar2.d;
        }
        throw new IllegalArgumentException((coroutineStart + " start is not supported").toString());
    }

    public static Context s() {
        Context context = c;
        if (context != null) {
            return context;
        }
        throw new IllegalStateException("TrackApi not initialized. Call static init first.");
    }

    public static Annotation t(f0 f0Var, Class cls) {
        Method method;
        if (f0Var == null || (method = ((n) n.class.cast(f0Var.f12104e.get(n.class))).f12885a) == null) {
            return null;
        }
        for (Annotation annotation : method.getDeclaredAnnotations()) {
            if (annotation.annotationType().equals(cls)) {
                return annotation;
            }
        }
        return null;
    }

    public static Context u(Context context) {
        Context applicationContext = context.getApplicationContext();
        return applicationContext != null ? applicationContext : context;
    }

    public static int v(int i9, Context context) {
        if (i9 == R$attr.couiColorFocus || i9 == R$attr.couiColorDisable) {
            return u.a.f(w(context, R$attr.couiColorContainerTheme, 0), Color.alpha(w(context, i9, 0)));
        }
        if (i9 != R$attr.couiColorFocusOutline) {
            return w(context, i9, 0);
        }
        return u.a.f(w(context, R$attr.couiColorLabelTheme, 0), Color.alpha(w(context, i9, 0)));
    }

    public static int w(Context context, int i9, int i10) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{i9});
        int color = typedArrayObtainStyledAttributes.getColor(0, i10);
        typedArrayObtainStyledAttributes.recycle();
        return color;
    }

    public static int x(int i9, Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{i9});
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return dimensionPixelSize;
    }

    public static int y(Configuration configuration) {
        try {
            OplusBaseConfiguration oplusBaseConfiguration = (OplusBaseConfiguration) OplusTypeCastingHelper.typeCasting(OplusBaseConfiguration.class, configuration);
            if (oplusBaseConfiguration != null) {
                return oplusBaseConfiguration.getOplusExtraConfiguration().mFlipFont;
            }
            return -1;
        } catch (Exception e3) {
            n8.l.d("ConfigurationNative", e3.toString());
            return -1;
        }
    }

    public static float z(int i9, Context context) {
        TypedValue typedValue = new TypedValue();
        try {
            context.getResources().getValue(i9, typedValue, true);
            return typedValue.getFloat();
        } catch (Resources.NotFoundException | NumberFormatException e3) {
            Log.e("COUIContextUtil", "getFloat: failed error=" + e3);
            return 0.0f;
        }
    }

    public abstract void R(com.google.gson.h hVar);

    @Override // androidx.core.view.a1
    public void b(View view) {
    }

    @Override // androidx.core.view.a1
    public void c() {
    }

    public void k(Context context) {
    }

    public abstract void r(Context context);
}
