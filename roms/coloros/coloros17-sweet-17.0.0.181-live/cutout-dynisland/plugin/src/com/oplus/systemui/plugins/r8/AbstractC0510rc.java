package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.XmlResourceParser;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import com.oplus.channel.server.utils.Constants;
import com.oplus.os.OplusBuild;
import com.oplus.pantanal.log.common.ILog;
import com.oplus.pantanal.plugin.PluginFileUtilsKt;
import com.oplus.seedling.sdk.seedling.SeedlingUIData;
import com.pantanal.server.content.recommendlist.ServiceInfo;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.random.Random$Default;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.rc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0510rc {
    public static NetworkInfo a = null;
    public static Boolean b = null;
    public static volatile String c = "";
    public static String d = "";
    public static C0095ce e = null;
    public static boolean f = false;
    public static boolean g = false;

    public static float A(Context context, Yn yn) {
        float f2 = Wn.a;
        float f3 = yn.a;
        Intrinsics.checkNotNullParameter(context, "context");
        return Math.max(TypedValue.applyDimension(1, f3, context.getResources().getDisplayMetrics()), 1.0f);
    }

    public static final long B(long j, long j2, String str, long j3) {
        String property;
        int i = AbstractC0215gn.a;
        try {
            property = System.getProperty(str);
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            return j;
        }
        Long longOrNull = StringsKt.toLongOrNull(property);
        if (longOrNull == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + property + '\'').toString());
        }
        long jLongValue = longOrNull.longValue();
        if (j2 <= jLongValue && jLongValue <= j3) {
            return jLongValue;
        }
        throw new IllegalStateException(("System property '" + str + "' should be in range " + j2 + ".." + j3 + ", but is '" + jLongValue + '\'').toString());
    }

    public static int C(int i, int i2, String str) {
        return (int) B(i, 1, str, (i2 & 8) != 0 ? IntCompanionObject.MAX_VALUE : 2097150);
    }

    public static final String D(int i, long j) {
        if (j >= 0) {
            String string = Long.toString(j, CharsKt.checkRadix(i));
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        long j2 = i;
        long j3 = ((j >>> 1) / j2) << 1;
        long j4 = j - (j3 * j2);
        if (j4 >= j2) {
            j4 -= j2;
            j3++;
        }
        StringBuilder sb = new StringBuilder();
        String string2 = Long.toString(j3, CharsKt.checkRadix(i));
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        sb.append(string2);
        String string3 = Long.toString(j4, CharsKt.checkRadix(i));
        Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
        sb.append(string3);
        return sb.toString();
    }

    public static final float a(float[] fArr, int i, float f2) {
        return (i < 0 || i >= fArr.length) ? f2 : fArr[i];
    }

    public static final boolean b(Object[] objArr, int i, int i2, List list) {
        if (i2 == list.size()) {
            for (int i3 = 0; i3 < i2; i3++) {
                if (Intrinsics.areEqual(objArr[i + i3], list.get(i3))) {
                }
            }
            return true;
        }
        return false;
    }

    public static final String c(Object[] objArr, int i, int i2, AbstractC0470q abstractC0470q) {
        StringBuilder sb = new StringBuilder((i2 * 3) + 2);
        sb.append("[");
        for (int i3 = 0; i3 < i2; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            Object obj = objArr[i + i3];
            if (obj == abstractC0470q) {
                sb.append("(this Collection)");
            } else {
                sb.append(obj);
            }
        }
        sb.append("]");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static void d(String str, boolean z) {
        if (!z) {
            throw new IllegalArgumentException(str);
        }
    }

    public static void e(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static final String f(String callbackId) {
        Intrinsics.checkNotNullParameter(callbackId, "callbackId");
        Intrinsics.checkNotNullParameter("observeWithCallback", Constants.METHOD_CALLBACK);
        String str = callbackId + "&observeWithCallback";
        Intrinsics.checkNotNullExpressionValue(str, "stringBuilder.toString()");
        return str;
    }

    public static Object g(Context context, String key, Object obj) {
        Object string;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter("SeedlingSdk", "preferencesName");
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences("SeedlingSdk", 0);
            if (sharedPreferences == null) {
                string = obj;
            } else if (obj instanceof Integer) {
                string = Integer.valueOf(sharedPreferences.getInt(key, ((Integer) obj).intValue()));
            } else if (obj instanceof Float) {
                string = Float.valueOf(sharedPreferences.getFloat(key, ((Float) obj).floatValue()));
            } else if (obj instanceof Boolean) {
                string = Boolean.valueOf(sharedPreferences.getBoolean(key, ((Boolean) obj).booleanValue()));
            } else if (obj instanceof Long) {
                string = Long.valueOf(sharedPreferences.getLong(key, ((Long) obj).longValue()));
            } else if (Intrinsics.areEqual(obj, (Object) false)) {
                string = sharedPreferences.getStringSet(key, obj instanceof Set ? (Set) obj : null);
            } else {
                string = sharedPreferences.getString(key, obj.toString());
            }
        } catch (Exception e2) {
            StringBuilder sbM = AbstractC0517rj.m("get failed: ", "SeedlingSdk", ": [", key, ", ");
            sbM.append(obj);
            sbM.append("], ");
            sbM.append((Object) e2.getMessage());
            Ze.c("SPUtils", sbM.toString());
        }
        StringBuilder sbM2 = AbstractC0517rj.m("get: ", "SeedlingSdk", ": [", key, ", ");
        sbM2.append(string);
        sbM2.append(", ");
        sbM2.append(obj);
        sbM2.append(']');
        Ze.a("SPUtils", sbM2.toString());
        return string;
    }

    public static String i(Context context, String pkgName, String fileName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pkgName, "pkgName");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        try {
            XmlResourceParser xml = context.getPackageManager().getResourcesForApplication(pkgName).getXml(context.getPackageManager().getResourcesForApplication(pkgName).getIdentifier(fileName, "xml", pkgName));
            try {
                for (int next = xml.next(); next != 1 && next != 2; next = xml.next()) {
                }
                String name = xml.getName();
                Intrinsics.checkNotNullExpressionValue(name, "parser.name");
                if (!Intrinsics.areEqual("card-provider", name)) {
                    Ze.g("SendNewPhoneSceneHelper", Intrinsics.stringPlus("parseCardProviderInfo: Meta-data does not start with tag<card-provider> ,nodeName:", name));
                    AbstractC0324kl.n(xml, null);
                    return null;
                }
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                int attributeCount = attributeSetAsAttributeSet.getAttributeCount();
                if (attributeCount > 0) {
                    int i = 0;
                    while (true) {
                        int i2 = i + 1;
                        String name2 = attributeSetAsAttributeSet.getAttributeName(i);
                        String attributeValue = attributeSetAsAttributeSet.getAttributeValue(i);
                        Intrinsics.checkNotNullExpressionValue(name2, "name");
                        if (StringsKt__StringsJVMKt.startsWith$default(name2, "oplus_card_", false, 2, null)) {
                            Intrinsics.checkNotNullExpressionValue(name2, "name");
                            name2 = name2.substring(11);
                            Intrinsics.checkNotNullExpressionValue(name2, "this as java.lang.String).substring(startIndex)");
                        }
                        if (Intrinsics.areEqual(name2, "path")) {
                            Ze.e("SendNewPhoneSceneHelper", "getAppSuggestionRPKPathFromUMS: name:" + ((Object) name2) + ", attributeValue: " + ((Object) attributeValue));
                            AbstractC0324kl.n(xml, null);
                            return attributeValue;
                        }
                        if (i2 >= attributeCount) {
                            break;
                        }
                        i = i2;
                    }
                }
                Unit unit = Unit.a;
                AbstractC0324kl.n(xml, null);
                return null;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC0324kl.n(xml, th);
                    throw th2;
                }
            }
        } catch (Exception e2) {
            Ze.c("SendNewPhoneSceneHelper", Intrinsics.stringPlus("getAppSuggestionRPKPathFromUMS: error, exception:", e2.getMessage()));
            return null;
        }
    }

    public static int j(Context context, int i, int i2) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i, typedValue, true);
        return typedValue.resourceId != 0 ? i : i2;
    }

    public static C0704ya l(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        com.heytap.log.collect.auto.d dVar = Im.a;
        if (((HashMap) dVar.c).get(key) != null) {
            Object obj = ((HashMap) dVar.c).get(key);
            Intrinsics.checkNotNull(obj);
            return (C0704ya) obj;
        }
        C0704ya c0704ya = new C0704ya();
        ((HashMap) dVar.c).put(key, c0704ya);
        return c0704ya;
    }

    public static String m(Context context) {
        int subtype;
        if (a == null) {
            try {
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                if (connectivityManager != null) {
                    a = connectivityManager.getActiveNetworkInfo();
                }
            } catch (Exception unused) {
            }
        }
        NetworkInfo networkInfo = a;
        if (networkInfo == null) {
            return "UNKNOWN";
        }
        if (!networkInfo.isAvailable() && !networkInfo.isConnected()) {
            return "UNKNOWN";
        }
        int type = networkInfo.getType();
        byte b2 = 0;
        if (type == 1) {
            subtype = -101;
        } else {
            subtype = type == 0 ? networkInfo.getSubtype() : 0;
        }
        if (subtype == -101) {
            b2 = -101;
        } else if (subtype != 20) {
            switch (subtype) {
                case 1:
                case 2:
                case 4:
                case 7:
                case SeedlingUIData.REMIND_LEVEL_STRONG_SHORT /* 11 */:
                    b2 = 1;
                    break;
                case 3:
                case 5:
                case 6:
                case 8:
                case 9:
                case 10:
                case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
                case 14:
                case 15:
                    b2 = 2;
                    break;
                case SeedlingUIData.REMIND_LEVEL_STRONG_ALWAYS /* 13 */:
                    b2 = 3;
                    break;
            }
        } else {
            b2 = 4;
        }
        if (b2 == -101) {
            return "WIFI";
        }
        if (b2 == 1) {
            return "2G";
        }
        if (b2 == 2) {
            return "3G";
        }
        if (b2 != 3) {
            return b2 != 4 ? "UNKNOWN" : "5G";
        }
        return "4G";
    }

    public static String o(Context context) {
        if (TextUtils.isEmpty(d) && context != null) {
            if (e == null) {
                ConcurrentHashMap concurrentHashMap = C0095ce.b;
                C0095ce c0095ce = (C0095ce) concurrentHashMap.get("drs_sdk_storage");
                if (c0095ce == null) {
                    synchronized (concurrentHashMap) {
                        try {
                            c0095ce = (C0095ce) concurrentHashMap.get("drs_sdk_storage");
                            if (c0095ce == null) {
                                c0095ce = new C0095ce(context, "drs_sdk_storage");
                                concurrentHashMap.put("drs_sdk_storage", c0095ce);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                e = c0095ce;
            }
            s();
        }
        if (TextUtils.isEmpty(d) && e != null) {
            s();
        }
        String str = d;
        return str != null ? str : "";
    }

    public static void p(String str, List list, String str2) {
        Object objA;
        String str3;
        try {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ServiceInfo serviceInfo = (ServiceInfo) it.next();
                if (Intrinsics.areEqual(serviceInfo.getServiceId(), str2) && (str3 = serviceInfo.getSizeToCardConfig().get(1)) != null && str3.length() != 0 && str != null && str.length() != 0) {
                    Map mapAsMutableMap = TypeIntrinsics.asMutableMap(serviceInfo.getSizeToCardConfig());
                    JSONObject jSONObject = new JSONObject(str3);
                    jSONObject.put("instantCardUrl", str);
                    String string = jSONObject.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "jsonObject.toString()");
                    mapAsMutableMap.put(1, string);
                }
            }
            objA = Unit.a;
        } catch (Throwable th) {
            objA = kotlin.b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            Ze.a("SendNewPhoneSceneHelper", Intrinsics.stringPlus("hand service config error:", thA.getMessage()));
        }
    }

    public static final boolean q(Context context) {
        Object objA;
        Intrinsics.checkNotNullParameter(context, "context");
        Boolean bool = b;
        if (bool != null) {
            return bool.booleanValue();
        }
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z = false;
        try {
            if (OplusBuild.VERSION.SDK_VERSION < 30) {
                ILog.DefaultImpls.i$default(Oh.b, "PantanalUtils", "below OS14, card service not running in UMS", false, null, false, 0, false, null, 252, null);
            } else if (Vh.a(context)) {
                objA = Unit.a;
                if (Result.a(objA) != null) {
                    ILog.DefaultImpls.i$default(Oh.b, "PantanalUtils", "onFailure below OS14, card service not running in UMS", false, null, false, 0, false, null, 252, null);
                } else {
                    ILog.DefaultImpls.i$default(Oh.b, "PantanalUtils", "UMS support card service", false, null, false, 0, false, null, 252, null);
                    z = true;
                }
            } else {
                ILog.DefaultImpls.i$default(Oh.b, "PantanalUtils", "UMS not support card service", false, null, false, 0, false, null, 252, null);
            }
        } catch (Throwable th) {
            objA = kotlin.b.a(th);
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        b = boolValueOf;
        Intrinsics.checkNotNull(boolValueOf);
        return z;
    }

    public static void s() {
        boolean zContains;
        try {
            C0095ce c0095ce = e;
            if (c0095ce != null) {
                SharedPreferences sharedPreferences = (SharedPreferences) c0095ce.a.c;
                if (sharedPreferences == null) {
                    zContains = false;
                } else {
                    try {
                        zContains = sharedPreferences.contains("USERTOKEN");
                    } catch (Throwable unused) {
                        zContains = false;
                    }
                }
                if (zContains) {
                    SharedPreferences sharedPreferences2 = (SharedPreferences) e.a.c;
                    String string = "";
                    if (sharedPreferences2 != null) {
                        try {
                            string = sharedPreferences2.getString("USERTOKEN", "");
                        } catch (Throwable unused2) {
                        }
                    }
                    d = string;
                }
            }
        } catch (Exception e2) {
            AbstractC0594uc.h("DRS_SDK_COMMON_UserTokenHelper", "loadFromCacheIfPossible error: " + e2.getMessage());
        }
    }

    public static String t(String str) {
        String string;
        try {
            Uri uri = Uri.parse(str);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(uriString)");
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            Intrinsics.checkNotNullExpressionValue(queryParameterNames, "uri.queryParameterNames");
            int iH = kotlin.collections.a.H(I6.W(queryParameterNames));
            if (iH < 16) {
                iH = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iH);
            for (Object obj : queryParameterNames) {
                linkedHashMap.put(obj, uri.getQueryParameter((String) obj));
            }
            LinkedHashMap linkedHashMapP = kotlin.collections.a.P(linkedHashMap);
            linkedHashMapP.put("__LOAD_STRATEGY__", PluginFileUtilsKt.VAL_FORCE_COPY_STATUS_ON);
            Uri.Builder builderPath = new Uri.Builder().scheme(uri.getScheme()).encodedAuthority(uri.getEncodedAuthority()).path(uri.getPath());
            for (Map.Entry entry : linkedHashMapP.entrySet()) {
                builderPath.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
            }
            string = builderPath.build().toString();
        } catch (Exception e2) {
            Ze.c("SendNewPhoneSceneHelper", Intrinsics.stringPlus("Error modifying URI: ", e2.getMessage()));
            string = "";
        }
        Intrinsics.checkNotNullExpressionValue(string, "try {\n            // 解析 …      \"\" // 返回空\n        }");
        Ze.e("SendNewPhoneSceneHelper", Intrinsics.stringPlus("modifyAPPSuggestionRPKUriStrategy:modifyUri: ", string));
        return string;
    }

    public static final C0369ma u(String str) {
        return new C0369ma(Executors.newScheduledThreadPool(1, new ThreadFactoryC0088c7(str, new AtomicInteger())));
    }

    public static final long v(Random$Default random$Default, C0151ef range) {
        Intrinsics.checkNotNullParameter(random$Default, "<this>");
        Intrinsics.checkNotNullParameter(range, "range");
        long j = range.b;
        long j2 = range.c;
        if (j > j2) {
            throw new IllegalArgumentException("Cannot get random in empty range: " + range);
        }
        if (j2 < LongCompanionObject.MAX_VALUE) {
            random$Default.getClass();
            return AbstractC0266ij.c.f(j, j2 + 1);
        }
        if (j <= Long.MIN_VALUE) {
            random$Default.getClass();
            return AbstractC0266ij.c.e();
        }
        random$Default.getClass();
        return AbstractC0266ij.c.f(j - 1, j2) + 1;
    }

    public static Pair w(String str) {
        Object objA;
        try {
            List listD = StringsKt.D(str, new String[]{","}, 0, 6);
            objA = listD.size() >= 2 ? new Pair(Long.valueOf(Long.parseLong((String) listD.get(0))), Integer.valueOf(Integer.parseInt((String) listD.get(1)))) : null;
        } catch (Throwable th) {
            objA = kotlin.b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            Ze.c("SendNewPhoneSceneHelper", Intrinsics.stringPlus("parseVersionData error: ", thA.getMessage()));
        }
        return (Pair) (objA instanceof Result.Failure ? null : objA);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void x(Context context, String key, String str, int i) {
        SharedPreferences.Editor editorEdit;
        boolean z = (i & 16) == 0;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter("SeedlingSdk", "preferencesName");
        StringBuilder sb = new StringBuilder("put: ");
        com.heytap.log.a.z(sb, "SeedlingSdk", ": [", key, ", ");
        sb.append((Object) str);
        sb.append(']');
        Ze.a("PreferencesUtils", sb.toString());
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences("SeedlingSdk", 0);
            if (sharedPreferences != null && (editorEdit = sharedPreferences.edit()) != null) {
                if (!(str instanceof Set)) {
                    editorEdit.putString(key, str == 0 ? null : str.toString());
                } else {
                    if (str == 0) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
                    }
                    editorEdit.putStringSet(key, (Set) str);
                }
                if (z) {
                    editorEdit.commit();
                } else {
                    editorEdit.apply();
                }
            }
        } catch (Exception e2) {
            StringBuilder sbM = AbstractC0517rj.m("put failed: ", "SeedlingSdk", ": [", key, ", ");
            sbM.append((Object) str);
            sbM.append("], ");
            sbM.append((Object) e2.getMessage());
            Ze.c("SPUtils", sbM.toString());
        }
    }

    public static Cg y(MappedByteBuffer mappedByteBuffer) throws IOException {
        long j;
        ByteBuffer byteBufferDuplicate = mappedByteBuffer.duplicate();
        byteBufferDuplicate.order(ByteOrder.BIG_ENDIAN);
        byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
        int i = byteBufferDuplicate.getShort() & 65535;
        if (i > 100) {
            throw new IOException("Cannot read metadata.");
        }
        byteBufferDuplicate.position(byteBufferDuplicate.position() + 6);
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                j = -1;
                break;
            }
            int i3 = byteBufferDuplicate.getInt();
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
            j = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
            if (1835365473 == i3) {
                break;
            }
            i2++;
        }
        if (j != -1) {
            byteBufferDuplicate.position(byteBufferDuplicate.position() + ((int) (j - ((long) byteBufferDuplicate.position()))));
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 12);
            long j2 = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
            for (int i4 = 0; i4 < j2; i4++) {
                int i5 = byteBufferDuplicate.getInt();
                long j3 = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
                byteBufferDuplicate.getInt();
                if (1164798569 == i5 || 1701669481 == i5) {
                    byteBufferDuplicate.position((int) (j3 + j));
                    Cg cg = new Cg();
                    byteBufferDuplicate.order(ByteOrder.LITTLE_ENDIAN);
                    int iPosition = byteBufferDuplicate.position() + byteBufferDuplicate.getInt(byteBufferDuplicate.position());
                    cg.e = byteBufferDuplicate;
                    cg.b = iPosition;
                    int i6 = iPosition - byteBufferDuplicate.getInt(iPosition);
                    cg.c = i6;
                    cg.d = ((ByteBuffer) cg.e).getShort(i6);
                    return cg;
                }
            }
        }
        throw new IOException("Cannot read metadata.");
    }

    public static final void z(Object[] objArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(objArr, "<this>");
        while (i < i2) {
            Intrinsics.checkNotNullParameter(objArr, "<this>");
            objArr[i] = null;
            i++;
        }
    }

    public abstract Method h(Class cls, Field field);

    public abstract Constructor k(Class cls);

    public abstract String[] n(Class cls);

    public abstract boolean r(Class cls);
}
