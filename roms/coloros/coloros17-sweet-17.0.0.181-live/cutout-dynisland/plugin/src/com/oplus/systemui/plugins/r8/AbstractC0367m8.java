package com.oplus.systemui.plugins.r8;

import com.oplus.pantanal.log.common.ILog;
import com.oplus.seedling.sdk.seedling.NewSeedlingCardOptions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.m8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0367m8 {
    public static final NewSeedlingCardOptions a(int i, String optionStr) {
        Intrinsics.checkNotNullParameter(optionStr, "optionStr");
        JSONObject jSONObjectC = c(optionStr);
        if (jSONObjectC == null) {
            ILog.DefaultImpls.w$default(Oh.b, "DataUtils", "parseOptions fail, because optionsObject is null. optionStr:".concat(optionStr), false, null, false, 0, false, null, 252, null);
            return new NewSeedlingCardOptions(null, false, null, false, null, null, null, null, null, null, null, 0, false, null, null, null, false, 131071, null);
        }
        ILog.DefaultImpls.d$default(Oh.b, "DataUtils", "parseOptions optionsObject:" + jSONObjectC, false, null, false, 0, false, null, 252, null);
        return b(jSONObjectC, i);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001f  */
    /* JADX WARN: Code duplicated, block: B:19:0x0038  */
    /* JADX WARN: Code duplicated, block: B:206:0x0369  */
    /* JADX WARN: Code duplicated, block: B:208:0x036c  */
    /* JADX WARN: Code duplicated, block: B:210:0x036f  */
    /* JADX WARN: Code duplicated, block: B:213:0x0375  */
    /* JADX WARN: Code duplicated, block: B:215:0x0378  */
    /* JADX WARN: Code duplicated, block: B:216:0x037b  */
    /* JADX WARN: Code duplicated, block: B:219:0x037f  */
    /* JADX WARN: Code duplicated, block: B:222:0x0383 A[DONT_INVERT, PHI: r2
      0x0383: PHI (r2v17 int) = (r2v16 int), (r2v20 int) binds: [B:207:0x036a, B:212:0x0373] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:223:0x0385  */
    /* JADX WARN: Code duplicated, block: B:226:0x038b  */
    /* JADX WARN: Code duplicated, block: B:227:0x0391  */
    /* JADX WARN: Code duplicated, block: B:230:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:36:0x0072  */
    /* JADX WARN: Code duplicated, block: B:44:0x008c  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a2  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16, types: [boolean] */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v41 */
    /* JADX WARN: Type inference failed for: r23v1, types: [boolean] */
    public static final NewSeedlingCardOptions b(JSONObject jSONObject, int i) {
        String str;
        Boolean bool;
        Boolean bool2;
        String str2;
        Boolean bool3;
        List listR0;
        int i2;
        LinkedHashMap linkedHashMap;
        ?? r11;
        int i3;
        ?? r12;
        String str3 = "";
        if (jSONObject.isNull("pageId")) {
            str = "";
        } else {
            Object objOpt = jSONObject.opt("pageId");
            if (!(objOpt instanceof String)) {
                objOpt = null;
            }
            String str4 = (String) objOpt;
            if (str4 == null) {
                str = "";
            } else {
                str = str4;
            }
        }
        Boolean bool4 = Boolean.FALSE;
        if (jSONObject.isNull("isMilestone")) {
            bool = bool4;
        } else {
            Object objOpt2 = jSONObject.opt("isMilestone");
            if (!(objOpt2 instanceof Boolean)) {
                objOpt2 = null;
            }
            bool = (Boolean) objOpt2;
            if (bool == null) {
                bool = bool4;
            }
        }
        boolean zBooleanValue = bool.booleanValue();
        Integer num = 1;
        if (!jSONObject.isNull("importance")) {
            Object objOpt3 = jSONObject.opt("importance");
            if (!(objOpt3 instanceof Integer)) {
                objOpt3 = null;
            }
            Integer num2 = (Integer) objOpt3;
            if (num2 != null) {
                num = num2;
            }
        }
        int iIntValue = num.intValue();
        if (jSONObject.isNull("requestHideStatusBar")) {
            bool2 = bool4;
        } else {
            Object objOpt4 = jSONObject.opt("requestHideStatusBar");
            if (!(objOpt4 instanceof Boolean)) {
                objOpt4 = null;
            }
            bool2 = (Boolean) objOpt4;
            if (bool2 == null) {
                bool2 = bool4;
            }
        }
        boolean zBooleanValue2 = bool2.booleanValue();
        if (jSONObject.isNull("dataSourcePkgName")) {
            str2 = "";
        } else {
            Object objOpt5 = jSONObject.opt("dataSourcePkgName");
            if (!(objOpt5 instanceof String)) {
                objOpt5 = null;
            }
            str2 = (String) objOpt5;
            if (str2 == null) {
                str2 = "";
            }
        }
        if (jSONObject.isNull("requestShowPanel")) {
            bool3 = bool4;
        } else {
            Object objOpt6 = jSONObject.opt("requestShowPanel");
            if (!(objOpt6 instanceof Boolean)) {
                objOpt6 = null;
            }
            bool3 = (Boolean) objOpt6;
            if (bool3 == null) {
                bool3 = bool4;
            }
        }
        if (!jSONObject.isNull("notificationIdList")) {
            Object objOpt7 = jSONObject.opt("notificationIdList");
            if (!(objOpt7 instanceof String)) {
                objOpt7 = null;
            }
            String str5 = (String) objOpt7;
            if (str5 != null) {
                str3 = str5;
            }
        }
        int i4 = 0;
        if (str3.length() <= 2) {
            listR0 = EmptyList.b;
        } else {
            String strSubstring = str3.substring(1, str3.length() - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            List listD = StringsKt.D(strSubstring, new String[]{","}, 0, 6);
            ArrayList arrayList = new ArrayList(I6.W(listD));
            Iterator it = listD.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(Integer.parseInt(StringsKt__StringsKt.trim((CharSequence) ((String) it.next())).toString())));
            }
            listR0 = L6.r0(arrayList);
        }
        JSONObject jSONObject2 = new JSONObject();
        if (!jSONObject.isNull("showHostMap")) {
            Object objOpt8 = jSONObject.opt("showHostMap");
            if (!(objOpt8 instanceof JSONObject)) {
                objOpt8 = null;
            }
            JSONObject jSONObject3 = (JSONObject) objOpt8;
            if (jSONObject3 != null) {
                jSONObject2 = jSONObject3;
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Iterator<String> itKeys = jSONObject2.keys();
        while (itKeys.hasNext()) {
            String key = itKeys.next();
            int i5 = i4;
            Object obj = jSONObject2.get(key);
            if (!(obj instanceof Boolean)) {
                obj = null;
            }
            Boolean bool5 = (Boolean) obj;
            if (bool5 != null) {
                Intrinsics.checkNotNullExpressionValue(key, "key");
                linkedHashMap2.put(Integer.valueOf(Integer.parseInt(key)), bool5);
            }
            i4 = i5;
        }
        int i6 = i4;
        JSONObject jSONObject4 = new JSONObject();
        if (!jSONObject.isNull("lockScreenShowHostMap")) {
            Object objOpt9 = jSONObject.opt("lockScreenShowHostMap");
            if (!(objOpt9 instanceof JSONObject)) {
                objOpt9 = null;
            }
            JSONObject jSONObject5 = (JSONObject) objOpt9;
            if (jSONObject5 != null) {
                jSONObject4 = jSONObject5;
            }
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        Iterator<String> itKeys2 = jSONObject4.keys();
        while (itKeys2.hasNext()) {
            String key2 = itKeys2.next();
            Object obj2 = jSONObject4.get(key2);
            if (!(obj2 instanceof Boolean)) {
                obj2 = null;
            }
            Boolean bool6 = (Boolean) obj2;
            if (bool6 != null) {
                Intrinsics.checkNotNullExpressionValue(key2, "key");
                linkedHashMap3.put(Integer.valueOf(Integer.parseInt(key2)), bool6);
            }
        }
        int i7 = -1;
        Integer num3 = -1;
        if (!jSONObject.isNull("cancelPanelActionConfig")) {
            Object objOpt10 = jSONObject.opt("cancelPanelActionConfig");
            if (!(objOpt10 instanceof Integer)) {
                objOpt10 = null;
            }
            Integer num4 = (Integer) objOpt10;
            if (num4 != null) {
                num3 = num4;
            }
        }
        int iIntValue2 = num3.intValue();
        JSONObject jSONObject6 = new JSONObject();
        if (!jSONObject.isNull("panelActionConfigMap")) {
            Object objOpt11 = jSONObject.opt("panelActionConfigMap");
            if (!(objOpt11 instanceof JSONObject)) {
                objOpt11 = null;
            }
            JSONObject jSONObject7 = (JSONObject) objOpt11;
            if (jSONObject7 != null) {
                jSONObject6 = jSONObject7;
            }
        }
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        Iterator<String> itKeys3 = jSONObject6.keys();
        while (itKeys3.hasNext()) {
            int i8 = i7;
            String key3 = itKeys3.next();
            List list = listR0;
            Object obj3 = jSONObject6.get(key3);
            int i9 = iIntValue2;
            if (!(obj3 instanceof Integer)) {
                obj3 = null;
            }
            Integer num5 = (Integer) obj3;
            if (num5 != null) {
                Intrinsics.checkNotNullExpressionValue(key3, "key");
                linkedHashMap4.put(Integer.valueOf(Integer.parseInt(key3)), num5);
            }
            listR0 = list;
            i7 = i8;
            iIntValue2 = i9;
        }
        List list2 = listR0;
        int i10 = iIntValue2;
        Integer numValueOf = Integer.valueOf(i7);
        if (!jSONObject.isNull("controlAction")) {
            Object objOpt12 = jSONObject.opt("controlAction");
            if (!(objOpt12 instanceof Integer)) {
                objOpt12 = null;
            }
            Integer num6 = (Integer) objOpt12;
            if (num6 != null) {
                numValueOf = num6;
            }
        }
        int iIntValue3 = numValueOf.intValue();
        Integer numValueOf2 = Integer.valueOf(i6);
        if (!jSONObject.isNull("remind_type")) {
            Object objOpt13 = jSONObject.opt("remind_type");
            if (!(objOpt13 instanceof Integer)) {
                objOpt13 = null;
            }
            Integer num7 = (Integer) objOpt13;
            if (num7 != null) {
                numValueOf2 = num7;
            }
        }
        int iIntValue4 = numValueOf2.intValue();
        Boolean bool7 = Boolean.FALSE;
        if (!jSONObject.isNull("should_focus")) {
            Object objOpt14 = jSONObject.opt("should_focus");
            if (!(objOpt14 instanceof Boolean)) {
                objOpt14 = null;
            }
            Boolean bool8 = (Boolean) objOpt14;
            if (bool8 != null) {
                bool7 = bool8;
            }
        }
        boolean zBooleanValue3 = bool7.booleanValue();
        Long l = -1L;
        if (!jSONObject.isNull("focus_timestamp")) {
            Object objOpt15 = jSONObject.opt("focus_timestamp");
            if (!(objOpt15 instanceof Long)) {
                objOpt15 = null;
            }
            Long l2 = (Long) objOpt15;
            if (l2 != null) {
                l = l2;
            }
        }
        long jLongValue = l.longValue();
        JSONObject jSONObject8 = new JSONObject();
        if (!jSONObject.isNull("extensibleAction")) {
            Object objOpt16 = jSONObject.opt("extensibleAction");
            if (!(objOpt16 instanceof JSONObject)) {
                objOpt16 = null;
            }
            JSONObject jSONObject9 = (JSONObject) objOpt16;
            if (jSONObject9 != null) {
                jSONObject8 = jSONObject9;
            }
        }
        try {
            linkedHashMap = new LinkedHashMap();
            Iterator<String> itKeys4 = jSONObject8.keys();
            while (itKeys4.hasNext()) {
                String next = itKeys4.next();
                Object obj4 = jSONObject8.get(next);
                i2 = iIntValue3;
                Object obj5 = obj4 == null ? null : obj4;
                if (obj5 != null) {
                    if (next == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    try {
                        linkedHashMap.put(next, obj5);
                    } catch (Throwable th) {
                        th = th;
                        Throwable thA = Result.a(kotlin.b.a(th));
                        if (thA != null) {
                            ILog.DefaultImpls.i$default(Oh.b, "DataUtils", "change json to map error: " + thA, false, null, false, 0, false, null, 252, null);
                        }
                        linkedHashMap = new LinkedHashMap();
                        LinkedHashMap linkedHashMap5 = linkedHashMap;
                        if (zBooleanValue) {
                            i3 = 1;
                            if (i == 1) {
                                if (i != 2) {
                                    switch (i) {
                                        case 4:
                                        case 16:
                                        case 256:
                                        case 512:
                                            if (iIntValue >= 3) {
                                                i6 = 1;
                                            }
                                            break;
                                        case 8:
                                            if (iIntValue >= 4) {
                                                i6 = 1;
                                            }
                                            break;
                                        case 128:
                                            if (iIntValue >= 5) {
                                                i6 = 1;
                                            }
                                            break;
                                        case 2048:
                                        case 4096:
                                        case 8192:
                                        case 16384:
                                        case 32768:
                                        case 65536:
                                        case 262144:
                                        case 1073741824:
                                            break;
                                    }
                                }
                                i3 = 1;
                                if (iIntValue >= i3) {
                                    i6 = i3;
                                }
                            } else if (iIntValue >= i3) {
                                i6 = i3;
                            }
                            if (i == 8) {
                                r12 = i6 & (!zBooleanValue2 ? 1 : 0);
                            } else {
                                r12 = i6;
                            }
                            ILog.DefaultImpls.v$default(Oh.b, "DataUtils", "entranceType: " + i + " lastShouldShow: " + r12, false, null, false, 0, false, null, 252, null);
                            r11 = r12;
                        } else {
                            r11 = i6;
                        }
                        return new NewSeedlingCardOptions(str2, zBooleanValue, bool3, zBooleanValue2, Integer.valueOf(iIntValue), list2, linkedHashMap2, linkedHashMap3, Integer.valueOf(i10), linkedHashMap4, Integer.valueOf(i2), iIntValue4, zBooleanValue3, Long.valueOf(jLongValue), str, linkedHashMap5, r11);
                    }
                }
                iIntValue3 = i2;
            }
            i2 = iIntValue3;
            ILog.DefaultImpls.v$default(Oh.b, "DataUtils", "jsonObjectToMap: " + linkedHashMap, false, null, false, 0, false, null, 252, null);
        } catch (Throwable th2) {
            th = th2;
            i2 = iIntValue3;
        }
        LinkedHashMap linkedHashMap6 = linkedHashMap;
        if (zBooleanValue) {
            i3 = 1;
            if (i == 1) {
                if (i != 2) {
                    switch (i) {
                        case 4:
                        case 16:
                        case 256:
                        case 512:
                            if (iIntValue >= 3) {
                                i6 = 1;
                            }
                            break;
                        case 8:
                            if (iIntValue >= 4) {
                                i6 = 1;
                            }
                            break;
                        case 128:
                            if (iIntValue >= 5) {
                                i6 = 1;
                            }
                            break;
                        case 2048:
                        case 4096:
                        case 8192:
                        case 16384:
                        case 32768:
                        case 65536:
                        case 262144:
                        case 1073741824:
                            break;
                    }
                }
                i3 = 1;
                if (iIntValue >= i3) {
                    i6 = i3;
                }
            } else if (iIntValue >= i3) {
                i6 = i3;
            }
            if (i == 8) {
                r12 = i6 & (!zBooleanValue2 ? 1 : 0);
            } else {
                r12 = i6;
            }
            ILog.DefaultImpls.v$default(Oh.b, "DataUtils", "entranceType: " + i + " lastShouldShow: " + r12, false, null, false, 0, false, null, 252, null);
            r11 = r12;
        } else {
            r11 = i6;
        }
        return new NewSeedlingCardOptions(str2, zBooleanValue, bool3, zBooleanValue2, Integer.valueOf(iIntValue), list2, linkedHashMap2, linkedHashMap3, Integer.valueOf(i10), linkedHashMap4, Integer.valueOf(i2), iIntValue4, zBooleanValue3, Long.valueOf(jLongValue), str, linkedHashMap6, r11);
    }

    public static final JSONObject c(String jsonStr) {
        Object objA;
        Intrinsics.checkNotNullParameter(jsonStr, "jsonStr");
        try {
            objA = new JSONObject(jsonStr);
        } catch (Throwable th) {
            objA = kotlin.b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            ILog.DefaultImpls.e$default(Oh.b, "DataUtils", "toJsonObject error, msg = " + thA.getMessage() + ", length:" + jsonStr.length(), false, null, false, 0, false, null, 252, null);
        }
        if (objA instanceof Result.Failure) {
            objA = null;
        }
        return (JSONObject) objA;
    }
}
