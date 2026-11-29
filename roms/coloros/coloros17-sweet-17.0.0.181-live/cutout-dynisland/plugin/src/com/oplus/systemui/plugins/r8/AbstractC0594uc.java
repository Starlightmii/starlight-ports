package com.oplus.systemui.plugins.r8;

import android.app.AppOpsManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Binder;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.security.keystore.KeyGenParameterSpec;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.COUIRecyclerView;
import com.coe.expr.ExpressionException;
import com.oplus.utrace.utils.DcsCommon;
import com.pantanal.server.content.upkmanage.entity.UpkEntity;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;
import java.security.KeyStore;
import java.security.MessageDigest;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ThreadPoolExecutor;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.EmptySet;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.uc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0594uc {
    public static volatile Wg a = null;
    public static volatile Vg b = null;
    public static boolean c = false;

    public static SecretKey A(String str) {
        try {
            Log.e("IDHelper", "generateSecretKey, alias:" + str);
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
            keyGenerator.init(new KeyGenParameterSpec.Builder(str, 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").build());
            return keyGenerator.generateKey();
        } catch (Exception e) {
            StringBuilder sb = new StringBuilder("1017:");
            sb.append(e.getMessage() != null ? e.getMessage() : e.getLocalizedMessage());
            Log.e("IDHelper", sb.toString());
            return null;
        }
    }

    public static byte[] B(String str, String str2, String str3) {
        try {
            byte[] bArrDecode = Base64.decode(str2, 2);
            byte[] bArrDecode2 = Base64.decode(str3, 2);
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            GCMParameterSpec gCMParameterSpec = new GCMParameterSpec(128, bArrDecode2);
            SecretKey secretKeyC = C(str);
            if (secretKeyC == null) {
                return null;
            }
            cipher.init(2, secretKeyC, gCMParameterSpec);
            return cipher.doFinal(bArrDecode);
        } catch (Exception e) {
            StringBuilder sb = new StringBuilder("1015:");
            sb.append(e.getMessage() != null ? e.getMessage() : e.getLocalizedMessage());
            Log.e("IDHelper", sb.toString());
            return null;
        }
    }

    public static SecretKey C(String str) {
        SecretKey secretKey = null;
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            KeyStore.Entry entry = keyStore.getEntry(str, null);
            secretKey = entry != null ? ((KeyStore.SecretKeyEntry) entry).getSecretKey() : null;
            return secretKey == null ? A(str) : secretKey;
        } catch (Exception e) {
            StringBuilder sb = new StringBuilder("1016:");
            sb.append(e.getMessage() != null ? e.getMessage() : e.getLocalizedMessage());
            Log.e("IDHelper", sb.toString());
            return secretKey;
        }
    }

    public static Set D(Object obj) {
        Set setSingleton = Collections.singleton(obj);
        Intrinsics.checkNotNullExpressionValue(setSingleton, "singleton(...)");
        return setSingleton;
    }

    public static Set E(Object... elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        Intrinsics.checkNotNullParameter(elements, "<this>");
        int length = elements.length;
        if (length == 0) {
            return EmptySet.b;
        }
        if (length == 1) {
            return D(elements[0]);
        }
        LinkedHashSet destination = new LinkedHashSet(kotlin.collections.a.H(elements.length));
        Intrinsics.checkNotNullParameter(elements, "<this>");
        Intrinsics.checkNotNullParameter(destination, "destination");
        for (Object obj : elements) {
            destination.add(obj);
        }
        return destination;
    }

    public static void F(COUIRecyclerView cOUIRecyclerView, int i) {
        String strValueOf = "com.oplus.inner.view.ViewWrapper";
        try {
            Class.forName("com.oplus.inner.view.ViewWrapper");
        } catch (Exception e) {
            Log.d("ViewNative", e.toString());
            P3.p().getClass();
            char[] cArr = new char[32];
            for (int i2 = 0; i2 < 32; i2++) {
                cArr[i2] = P3.d[P3.e[i2]];
            }
            strValueOf = String.valueOf(cArr);
        }
        try {
            Class.forName(strValueOf).getDeclaredMethod("setScrollXForColor", View.class, Integer.TYPE).invoke(null, cOUIRecyclerView, Integer.valueOf(i));
        } catch (Exception e2) {
            Log.d("ViewNative", e2.toString());
        }
    }

    public static void G(COUIRecyclerView cOUIRecyclerView, int i) {
        String strValueOf = "com.oplus.inner.view.ViewWrapper";
        try {
            Class.forName("com.oplus.inner.view.ViewWrapper");
        } catch (Exception e) {
            Log.d("ViewNative", e.toString());
            P3.p().getClass();
            char[] cArr = new char[32];
            for (int i2 = 0; i2 < 32; i2++) {
                cArr[i2] = P3.d[P3.e[i2]];
            }
            strValueOf = String.valueOf(cArr);
        }
        try {
            Class.forName(strValueOf).getDeclaredMethod("setScrollYForColor", View.class, Integer.TYPE).invoke(null, cOUIRecyclerView, Integer.valueOf(i));
        } catch (Exception e2) {
            Log.d("ViewNative", e2.toString());
        }
    }

    public static String H(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            if (str == null) {
                str = "";
            }
            byte[] bArrDigest = messageDigest.digest(str.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder(bArrDigest.length * 2);
            for (byte b2 : bArrDigest) {
                sb.append(String.format(Locale.US, "%02x", Byte.valueOf(b2)));
            }
            return sb.toString();
        } catch (Throwable unused) {
            return "";
        }
    }

    public static Rc I(int i, int i2) {
        if (i2 > Integer.MIN_VALUE) {
            return new Rc(i, i2 - 1, 1);
        }
        Rc rc = Rc.e;
        return Rc.e;
    }

    public static void J(InterfaceC0622vc interfaceC0622vc, String key, Float value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        interfaceC0622vc.f(value, key);
    }

    public static void K(String str, String str2) {
        Log.w("OplusTrack-".concat(str), str2);
    }

    public static final void a(char c2) {
        throw new ExpressionException("Invalid token '" + c2 + '\'');
    }

    public static final float b(float f, float f2, float f3) {
        if (f3 <= 0.0f) {
            return 0.0f;
        }
        return Math.signum(f) * (1.0f - (1.0f / (((Math.abs(f) * f2) / f3) + 1.0f))) * f3;
    }

    public static int c(Context context, String str) {
        int iC;
        int iMyPid = Process.myPid();
        int iMyUid = Process.myUid();
        String packageName = context.getPackageName();
        if (context.checkPermission(str, iMyPid, iMyUid) != -1) {
            String strD = AbstractC0305k2.d(str);
            if (strD != null) {
                if (packageName == null) {
                    String[] packagesForUid = context.getPackageManager().getPackagesForUid(iMyUid);
                    if (packagesForUid != null && packagesForUid.length > 0) {
                        packageName = packagesForUid[0];
                    }
                }
                int iMyUid2 = Process.myUid();
                String packageName2 = context.getPackageName();
                if (iMyUid2 == iMyUid && Objects.equals(packageName2, packageName)) {
                    AppOpsManager appOpsManagerC = AbstractC0333l2.c(context);
                    iC = AbstractC0333l2.a(appOpsManagerC, strD, Binder.getCallingUid(), packageName);
                    if (iC == 0) {
                        iC = AbstractC0333l2.a(appOpsManagerC, strD, iMyUid, AbstractC0333l2.b(context));
                    }
                } else {
                    iC = AbstractC0305k2.c((AppOpsManager) AbstractC0305k2.a(context, AppOpsManager.class), strD, packageName);
                }
                if (iC != 0) {
                    return -2;
                }
            }
            return 0;
        }
        return -1;
    }

    public static float d(float f, float f2, float f3) {
        if (f2 <= f3) {
            if (f < f2) {
                return f2;
            }
            return f > f3 ? f3 : f;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f3 + " is less than minimum " + f2 + '.');
    }

    public static int e(int i, int i2, int i3) {
        if (i2 <= i3) {
            if (i < i2) {
                return i2;
            }
            return i > i3 ? i3 : i;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i3 + " is less than minimum " + i2 + '.');
    }

    public static void f(String str, String str2) {
        if (c) {
            Log.d("OplusTrack-".concat(str), str2);
        }
    }

    public static String g(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return H("");
        }
        Collections.sort(arrayList);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < arrayList.size(); i++) {
            if (i > 0) {
                sb.append('\n');
            }
            sb.append((String) arrayList.get(i));
        }
        return H(sb.toString());
    }

    public static void h(String str, String str2) {
        Log.e("OplusTrack-".concat(str), str2);
    }

    public static String i(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        byte[] bytes = str.getBytes();
        int length = bytes.length;
        for (int i = 0; i < length; i++) {
            bytes[i] = (byte) (bytes[i] ^ 8);
        }
        return new String(bytes);
    }

    public static String j() {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
    }

    public static final int k(int i, int i2, int i3) {
        if (i3 > 0) {
            if (i < i2) {
                int i4 = i2 % i3;
                if (i4 < 0) {
                    i4 += i3;
                }
                int i5 = i % i3;
                if (i5 < 0) {
                    i5 += i3;
                }
                int i6 = (i4 - i5) % i3;
                if (i6 < 0) {
                    i6 += i3;
                }
                return i2 - i6;
            }
        } else {
            if (i3 >= 0) {
                throw new IllegalArgumentException("Step is zero.");
            }
            if (i > i2) {
                int i7 = -i3;
                int i8 = i % i7;
                if (i8 < 0) {
                    i8 += i7;
                }
                int i9 = i2 % i7;
                if (i9 < 0) {
                    i9 += i7;
                }
                int i10 = (i8 - i9) % i7;
                if (i10 < 0) {
                    i10 += i7;
                }
                return i10 + i2;
            }
        }
        return i2;
    }

    public static Om l(Context context) {
        int i;
        HashMap mapK;
        if (Hc.j) {
            if (!Hc.h) {
                Log.e("IDHelper", DcsCommon.EVENT_ID_CAUGHT_EXCEPTION);
            } else if (!Hc.i) {
                Log.e("IDHelper", "1002");
            } else if (Looper.myLooper() == Looper.getMainLooper()) {
                Log.e("IDHelper", "1003");
            } else {
                ThreadPoolExecutor threadPoolExecutor = jr.a;
                i = 12 <= ur.a ? 10000 : 10001;
                if (i != 10000) {
                    throw new RuntimeException(i + "");
                }
                ArrayList arrayListG = jr.g();
                kr krVarQ = kr.q();
                if (context != null && context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                mapK = krVarQ.k(context, arrayListG);
            }
            return new Om("", "");
        }
        ThreadPoolExecutor threadPoolExecutor2 = jr.a;
        i = 12 <= ur.a ? 10000 : 10001;
        if (i != 10000) {
            throw new RuntimeException(i + "");
        }
        ArrayList arrayListG2 = jr.g();
        if (!AbstractC0510rc.f) {
            Log.e("IDHelper", DcsCommon.EVENT_ID_CAUGHT_EXCEPTION);
        } else if (!AbstractC0510rc.g) {
            Log.e("IDHelper", "1002");
        } else if (Looper.myLooper() == Looper.getMainLooper()) {
            Log.e("IDHelper", "1003");
        } else {
            qr qrVarQ = qr.q();
            if (context != null && context.getApplicationContext() != null) {
                context = context.getApplicationContext();
            }
            mapK = qrVarQ.k(context, arrayListG2);
        }
        mapK = new HashMap();
        int size = arrayListG2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayListG2.get(i2);
            i2++;
            String str = (String) obj;
            mapK.put(str, str == "OUID_STATUS" ? "FALSE" : "");
        }
        if (mapK.get("GUID") != null) {
        }
        String str2 = mapK.get("OUID") == null ? "" : (String) mapK.get("OUID");
        "TRUE".equalsIgnoreCase(mapK.get("OUID_STATUS") != null ? (String) mapK.get("OUID_STATUS") : "FALSE");
        if (mapK.get("AUID") != null) {
        }
        if (mapK.get("APID") != null) {
        }
        return new Om(str2, mapK.get("DUID") != null ? (String) mapK.get("DUID") : "");
    }

    public static void m(String str, String str2) {
        if (c) {
            Log.i("OplusTrack-".concat(str), str2);
        }
    }

    public static void n(Context context) {
        boolean z;
        boolean z2;
        rr rrVar = or.a;
        Context applicationContext = (context == null || context.getApplicationContext() == null) ? context : context.getApplicationContext();
        rrVar.h = applicationContext;
        try {
            PackageInfo packageInfo = applicationContext.getPackageManager().getPackageInfo("com.oplus.stdid", 0);
            if (packageInfo == null || packageInfo.versionCode < 1) {
                z = false;
            } else {
                ThreadPoolExecutor threadPoolExecutor = jr.a;
                z = true;
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        Hc.i = z;
        if (z) {
            Hc.j = true;
        } else {
            Hc.j = false;
            rr rrVar2 = tr.a;
            rrVar2.h = (context == null || context.getApplicationContext() == null) ? context : context.getApplicationContext();
            try {
                PackageInfo packageInfo2 = rrVar2.h.getPackageManager().getPackageInfo(jr.b("Y29tLmhleXRhcC5vcGVuaWQ="), 0);
                z2 = packageInfo2 != null && packageInfo2.versionCode >= 1;
            } catch (PackageManager.NameNotFoundException unused2) {
            }
            AbstractC0510rc.g = z2;
            if (z2) {
                qr.q().b = "OP_APP";
            } else {
                rr rrVar3 = wr.a;
                if (context != null && context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                rrVar3.h = context;
                try {
                    rrVar3.h.getPackageManager().getPackageInfo(jr.b("Y29tLmNvbG9yb3MubWNz"), 0);
                } catch (PackageManager.NameNotFoundException unused3) {
                }
                qr.q().b = "MCS_APP";
            }
            AbstractC0510rc.f = true;
        }
        Hc.h = true;
    }

    public static final float o(float f, float f2, float f3) {
        float fSignum;
        if (f3 > 0.0f) {
            float fAbs = Math.abs(f);
            if (fAbs >= f3) {
                fSignum = Math.signum(f);
            } else {
                float f4 = f3 - fAbs;
                if (f2 > 0.0f && f4 > 0.0f) {
                    f3 = (f3 * fAbs) / (f2 * f4);
                    fSignum = Math.signum(f);
                }
            }
            return fSignum * f3;
        }
        return f;
    }

    public static boolean p(MotionEvent motionEvent, int i) {
        return (motionEvent.getSource() & i) == i;
    }

    public static final void q(UpkEntity upkEntity, String outPath) {
        Intrinsics.checkNotNullParameter(outPath, "outPath");
        Ze.e("UpkUtils", Intrinsics.stringPlus("call isNeedDeleteFile(), upk info:", upkEntity));
        if (upkEntity == null || !Intrinsics.areEqual(upkEntity.getFilesDirectoryPath(), outPath)) {
            StringBuilder sb = new StringBuilder("need delete file，serviceId:");
            sb.append((Object) (upkEntity == null ? null : upkEntity.getServiceId()));
            sb.append(",local path:");
            sb.append((Object) (upkEntity != null ? upkEntity.getFilesDirectoryPath() : null));
            sb.append(", remote path:");
            sb.append(outPath);
            Ze.e("UpkUtils", sb.toString());
            Ze.b("FileUtils", Intrinsics.stringPlus("delete file:", outPath));
            if (outPath == null || outPath.length() == 0) {
                return;
            }
            AbstractC0324kl.I(new File(outPath));
        }
    }

    public static ArrayList r(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                Object obj = jSONArray.get(i);
                if (obj instanceof JSONObject) {
                    arrayList.add(s((JSONObject) obj));
                } else if (obj instanceof JSONArray) {
                    arrayList.add(r((JSONArray) obj));
                } else {
                    arrayList.add(obj);
                }
            } catch (JSONException unused) {
            }
        }
        return arrayList;
    }

    public static HashMap s(JSONObject jSONObject) {
        HashMap map = new HashMap();
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    Object obj = jSONObject.get(next);
                    if (obj instanceof JSONObject) {
                        map.put(next, s((JSONObject) obj));
                    } else if (obj instanceof JSONArray) {
                        map.put(next, r((JSONArray) obj));
                    } else {
                        map.put(next, obj);
                    }
                } catch (JSONException unused) {
                }
            }
        }
        return map;
    }

    public static JSONArray t(List list) {
        JSONArray jSONArray = new JSONArray();
        for (Object obj : list) {
            if (obj instanceof Map) {
                jSONArray.put(u((Map) obj));
            } else if (obj instanceof List) {
                jSONArray.put(t((List) obj));
            } else if ((obj instanceof JSONObject) || (obj instanceof JSONArray)) {
                jSONArray.put(obj);
            } else {
                jSONArray.put(obj);
            }
        }
        return jSONArray;
    }

    public static JSONObject u(Map map) {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : map.entrySet()) {
            try {
                Object value = entry.getValue();
                if (value instanceof Map) {
                    jSONObject.put((String) entry.getKey(), u((Map) value));
                } else if (value instanceof List) {
                    jSONObject.put((String) entry.getKey(), t((List) value));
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

    public static MappedByteBuffer v(Context context, Uri uri) {
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r", null);
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return null;
                }
                return null;
            }
            try {
                FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                try {
                    FileChannel channel = fileInputStream.getChannel();
                    MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                    fileInputStream.close();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return map;
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                try {
                    parcelFileDescriptorOpenFileDescriptor.close();
                    throw th3;
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                    throw th3;
                }
            }
        } catch (IOException unused) {
        }
    }

    public static Set w(Object... elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        LinkedHashSet destination = new LinkedHashSet(kotlin.collections.a.H(elements.length));
        Intrinsics.checkNotNullParameter(elements, "<this>");
        Intrinsics.checkNotNullParameter(destination, "destination");
        for (Object obj : elements) {
            destination.add(obj);
        }
        return destination;
    }

    public static final void x(kotlinx.coroutines.c dispatch) {
        Object objA;
        Object objA2;
        Intrinsics.checkNotNullParameter(dispatch, "dispatch");
        Ze.e("ReleaseJobUtils", "call release dispatch");
        try {
            kotlinx.coroutines.a.b(dispatch);
            objA = Unit.a;
        } catch (Throwable th) {
            objA = kotlin.b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            Ze.c("ReleaseJobUtils", Intrinsics.stringPlus("cancel children error:", thA.getMessage()));
        }
        try {
            kotlinx.coroutines.a.a(dispatch, null);
            objA2 = Unit.a;
        } catch (Throwable th2) {
            objA2 = kotlin.b.a(th2);
        }
        Throwable thA2 = Result.a(objA2);
        if (thA2 != null) {
            Ze.c("ReleaseJobUtils", Intrinsics.stringPlus("cancel error:", thA2.getMessage()));
        }
    }

    public static final void y(InterfaceC0066bd interfaceC0066bd) {
        if (interfaceC0066bd != null && interfaceC0066bd.a()) {
            Ze.a("ReleaseJobUtils", "call release job");
            interfaceC0066bd.b(null);
        }
    }

    public static int z(float f) {
        if (Float.isNaN(f)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        return Math.round(f);
    }
}
