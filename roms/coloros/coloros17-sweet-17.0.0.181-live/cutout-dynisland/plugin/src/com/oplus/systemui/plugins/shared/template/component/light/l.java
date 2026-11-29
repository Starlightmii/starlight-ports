package com.oplus.systemui.plugins.shared.template.component.light;

import com.oplus.systemui.plugins.r8.AbstractC0594uc;
import com.oplus.utrace.db.UTraceSQLiteHelperKt;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class l {
    public static final Set a = AbstractC0594uc.D("u_commonArray");

    public static Integer a(Object obj) {
        Number number = obj instanceof Number ? (Number) obj : null;
        if (number != null) {
            return Integer.valueOf(number.intValue());
        }
        return null;
    }

    public static Float b(Object obj) {
        Number number = obj instanceof Number ? (Number) obj : null;
        if (number != null) {
            return Float.valueOf(number.floatValue());
        }
        return null;
    }

    public static String c(JSONObject jSONObject, String str) {
        Object objOpt = jSONObject.opt(str);
        if (objOpt == null || Intrinsics.areEqual(objOpt, JSONObject.NULL)) {
            objOpt = null;
        }
        if (objOpt != null) {
            if (objOpt instanceof String) {
                return (String) objOpt;
            }
            if ((objOpt instanceof Number) || (objOpt instanceof Boolean)) {
                return objOpt.toString();
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:80:0x0122  */
    /* JADX WARN: Code duplicated, block: B:82:0x012c  */
    /* JADX WARN: Code duplicated, block: B:84:0x013a  */
    public static void d(Object obj, g gVar) {
        String strC;
        Float fB;
        JSONArray jSONArray;
        int i = 0;
        if (!(obj instanceof JSONObject)) {
            if (obj instanceof JSONArray) {
                JSONArray jSONArray2 = (JSONArray) obj;
                int length = jSONArray2.length();
                while (i < length) {
                    d(jSONArray2.opt(i), gVar);
                    i++;
                }
                return;
            }
            return;
        }
        JSONObject jSONObject = (JSONObject) obj;
        String strC2 = c(jSONObject, UTraceSQLiteHelperKt.COL_TYPE);
        if (strC2 != null && (((strC = c(jSONObject, "uniformName")) != null || (strC = c(jSONObject, "name")) != null) && !a.contains(strC))) {
            int iHashCode = strC2.hashCode();
            if (iHashCode != 104431) {
                if (iHashCode != 97526364) {
                    if (iHashCode == 948852093 && strC2.equals("FloatArray")) {
                        Object objOpt = jSONObject.opt("keys");
                        if (objOpt == null || Intrinsics.areEqual(objOpt, JSONObject.NULL)) {
                            Object objOpt2 = jSONObject.opt("values");
                            jSONArray = objOpt2 instanceof JSONArray ? (JSONArray) objOpt2 : null;
                            if (jSONArray != null) {
                                Integer numA = a(jSONObject.opt("key"));
                                int iIntValue = numA != null ? numA.intValue() : 0;
                                int length2 = jSONArray.length();
                                while (i < length2) {
                                    Float fB2 = b(jSONArray.opt(i));
                                    if (fB2 != null) {
                                        gVar.e(strC, iIntValue + i, fB2.floatValue());
                                    }
                                    i++;
                                }
                            } else {
                                Integer numA2 = a(jSONObject.opt("key"));
                                if (numA2 != null) {
                                    int iIntValue2 = numA2.intValue();
                                    Float fB3 = b(jSONObject.opt("value"));
                                    if (fB3 != null) {
                                        gVar.e(strC, iIntValue2, fB3.floatValue());
                                    }
                                }
                            }
                        } else {
                            JSONArray jSONArray3 = objOpt instanceof JSONArray ? (JSONArray) objOpt : null;
                            if (jSONArray3 != null) {
                                Object objOpt3 = jSONObject.opt("values");
                                jSONArray = objOpt3 instanceof JSONArray ? (JSONArray) objOpt3 : null;
                                if (jSONArray != null && jSONArray3.length() == jSONArray.length()) {
                                    int length3 = jSONArray3.length();
                                    while (i < length3) {
                                        Integer numA3 = a(jSONArray3.opt(i));
                                        if (numA3 != null) {
                                            int iIntValue3 = numA3.intValue();
                                            Float fB4 = b(jSONArray.opt(i));
                                            if (fB4 != null) {
                                                gVar.e(strC, iIntValue3, fB4.floatValue());
                                            }
                                        }
                                        i++;
                                    }
                                }
                            }
                        }
                    }
                } else if (strC2.equals("float")) {
                    fB = b(jSONObject.opt("value"));
                    if (fB != null) {
                        float fFloatValue = fB.floatValue();
                        Integer numA4 = a(jSONObject.opt("key"));
                        gVar.e(strC, numA4 != null ? numA4.intValue() : 0, fFloatValue);
                    }
                }
            } else if (strC2.equals("int")) {
                fB = b(jSONObject.opt("value"));
                if (fB != null) {
                    float fFloatValue2 = fB.floatValue();
                    Integer numA5 = a(jSONObject.opt("key"));
                    gVar.e(strC, numA5 != null ? numA5.intValue() : 0, fFloatValue2);
                }
            }
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            d(jSONObject.opt(itKeys.next()), gVar);
        }
    }
}
