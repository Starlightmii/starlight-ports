package com.oplus.vfxsdk.common;

import android.os.Trace;
import android.util.Base64;
import android.util.Log;
import com.oplus.seedling.sdk.statistics.StatisticsTrackUtil;
import com.oplus.systemui.plugins.r8.AbstractC0423o8;
import com.oplus.systemui.plugins.r8.AbstractC0510rc;
import com.oplus.systemui.plugins.r8.AbstractC0594uc;
import com.oplus.systemui.plugins.r8.AbstractC0697y3;
import com.oplus.systemui.plugins.r8.C0142e6;
import com.oplus.systemui.plugins.r8.C0641w3;
import com.oplus.systemui.plugins.r8.C0669x3;
import com.oplus.systemui.plugins.r8.I6;
import com.oplus.systemui.plugins.r8.Im;
import com.oplus.systemui.plugins.r8.InterfaceC0232hc;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.systemui.plugins.r8.Oc;
import com.oplus.systemui.plugins.r8.Qc;
import com.oplus.systemui.plugins.r8.Rc;
import com.oplus.systemui.plugins.r8.fr;
import com.oplus.utrace.db.UTraceSQLiteHelperKt;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class COEParse {
    public static final C0669x3 Companion = new C0669x3();
    private static final Map<String, String> builtinAnimLineMap = kotlin.collections.a.J(new Pair("_translate_", "builtin_translate"), new Pair("_scale_", "builtin_scale"), new Pair("_layout_", "builtin_layout"), new Pair("_rotate_", "builtin_rotate"));
    private final String TAG = "COEParse";

    private final int getId(JSONObject jSONObject) {
        try {
            return jSONObject.optInt("id");
        } catch (Error unused) {
            return 0;
        }
    }

    private final boolean parseAnimKey(JSONObject jSONObject, String str, ArrayList<AnimKey> arrayList) throws JSONException {
        if (jSONObject.optJSONArray(str) == null) {
            return false;
        }
        int length = jSONObject.getJSONArray(str).length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject2 = jSONObject.getJSONArray(str).getJSONObject(i);
            float fOptDouble = (float) jSONObject2.optDouble("time");
            float fOptDouble2 = (float) jSONObject2.optDouble("value");
            String strOptString = jSONObject2.optString(UTraceSQLiteHelperKt.COL_TYPE);
            String strOptString2 = jSONObject2.optString("expr", null);
            String strOptString3 = jSONObject2.optString("ipol", "bezier");
            Intrinsics.checkNotNull(jSONObject2);
            float[] floatArray = parseFloatArray(jSONObject2, "bezier", fr.b);
            float[] floatArray2 = parseFloatArray(jSONObject2, "spring", fr.a);
            fr.m(floatArray);
            Intrinsics.checkNotNull(strOptString);
            Intrinsics.checkNotNull(strOptString3);
            arrayList.add(new AnimKey(fOptDouble, fOptDouble2, strOptString, fOptDouble2, strOptString3, floatArray, floatArray2, strOptString2, null, 256, null));
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001c  */
    /* JADX WARN: Code duplicated, block: B:80:0x02a0  */
    private final HashMap<String, AnimatorValue> parseAnimator(JSONArray jSONArray) throws JSONException {
        int i;
        int i2;
        AnimLine animLine;
        JSONArray jSONArrayOptJSONArray;
        String str;
        JSONArray jSONArray2 = jSONArray;
        HashMap<String, AnimatorValue> map = jSONArray2 != null ? new HashMap<>() : null;
        if (jSONArray2 != null) {
            int length = jSONArray2.length();
            int i3 = 0;
            while (i3 < length) {
                JSONObject jSONObjectOptJSONObject = jSONArray2.optJSONObject(i3);
                if (jSONObjectOptJSONObject == null) {
                    i = length;
                    i2 = i3;
                } else {
                    int id = getId(jSONObjectOptJSONObject);
                    String strOptString = jSONObjectOptJSONObject.optString("name");
                    float fOptDouble = (float) jSONObjectOptJSONObject.optDouble(StatisticsTrackUtil.KEY_DURATION);
                    ArrayList arrayList = new ArrayList();
                    JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("animLines");
                    if (jSONArrayOptJSONArray2 == null) {
                        i = length;
                        i2 = i3;
                    } else {
                        int length2 = jSONArrayOptJSONArray2.length();
                        int i4 = 0;
                        while (i4 < length2) {
                            int i5 = length;
                            JSONObject jSONObject = jSONObjectOptJSONObject.getJSONArray("animLines").getJSONObject(i4);
                            String strOptString2 = jSONObject.optString("nodeId");
                            String strOptString3 = jSONObject.optString("key");
                            int i6 = i4;
                            String strOptString4 = jSONObject.optString("name");
                            int i7 = i3;
                            Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                            int i8 = id;
                            String str2 = (String) L6.h0(StringsKt.E(strOptString4, new char[]{'.'}));
                            Intrinsics.checkNotNull(jSONObject);
                            UniformType uniformType = parseUniformType(jSONObject);
                            float fOptDouble2 = (float) jSONObject.optDouble("lastTime");
                            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("animKeys");
                            if (jSONObjectOptJSONObject2 != null) {
                                Map<String, String> map2 = builtinAnimLineMap;
                                if (map2.get(strOptString3) != null) {
                                    String str3 = map2.get(strOptString3);
                                    Intrinsics.checkNotNull(str3);
                                    str = str3;
                                } else {
                                    str = str2;
                                }
                                switch (uniformType.ordinal()) {
                                    case 0:
                                    case 1:
                                    case 2:
                                    case 3:
                                        ArrayList arrayList2 = new ArrayList();
                                        C0142e6 c0142e6 = new C0142e6();
                                        UniformType uniformType2 = UniformType.e;
                                        if (parseAnimKey(jSONObjectOptJSONObject2, uniformType == uniformType2 ? "r" : "x", arrayList2)) {
                                            Intrinsics.checkNotNull(strOptString2);
                                            Intrinsics.checkNotNull(strOptString3);
                                            arrayList.add(new AnimLine(strOptString2, strOptString3, str, uniformType, 0, fOptDouble2, (InterfaceC0232hc[]) arrayList2.toArray(new InterfaceC0232hc[0]), c0142e6));
                                        }
                                        ArrayList arrayList3 = new ArrayList();
                                        if (parseAnimKey(jSONObjectOptJSONObject2, uniformType == uniformType2 ? "g" : "y", arrayList3)) {
                                            Intrinsics.checkNotNull(strOptString2);
                                            Intrinsics.checkNotNull(strOptString3);
                                            arrayList.add(new AnimLine(strOptString2, strOptString3, str, uniformType, 1, fOptDouble2, (InterfaceC0232hc[]) arrayList3.toArray(new InterfaceC0232hc[0]), c0142e6));
                                        }
                                        if (uniformType == UniformType.c || uniformType == UniformType.d || uniformType == uniformType2) {
                                            ArrayList arrayList4 = new ArrayList();
                                            if (parseAnimKey(jSONObjectOptJSONObject2, uniformType == uniformType2 ? "b" : "z", arrayList4)) {
                                                Intrinsics.checkNotNull(strOptString2);
                                                Intrinsics.checkNotNull(strOptString3);
                                                arrayList.add(new AnimLine(strOptString2, strOptString3, str, uniformType, 2, fOptDouble2, (InterfaceC0232hc[]) arrayList4.toArray(new InterfaceC0232hc[0]), c0142e6));
                                            }
                                        }
                                        if (uniformType == UniformType.d || uniformType == uniformType2) {
                                            ArrayList arrayList5 = new ArrayList();
                                            if (parseAnimKey(jSONObjectOptJSONObject2, uniformType == uniformType2 ? "a" : "w", arrayList5)) {
                                                Intrinsics.checkNotNull(strOptString2);
                                                Intrinsics.checkNotNull(strOptString3);
                                                arrayList.add(new AnimLine(strOptString2, strOptString3, str, uniformType, 3, fOptDouble2, (InterfaceC0232hc[]) arrayList5.toArray(new InterfaceC0232hc[0]), c0142e6));
                                            }
                                        }
                                        break;
                                    case 4:
                                    case 5:
                                    case 6:
                                        ArrayList<AnimKey> arrayList6 = new ArrayList<>();
                                        parseAnimKey(jSONObjectOptJSONObject2, "value", arrayList6);
                                        Intrinsics.checkNotNull(strOptString2);
                                        Intrinsics.checkNotNull(strOptString3);
                                        arrayList.add(new AnimLine(strOptString2, strOptString3, str, uniformType, 0, fOptDouble2, (InterfaceC0232hc[]) arrayList6.toArray(new InterfaceC0232hc[0]), null));
                                        break;
                                }
                            }
                            i4 = i6 + 1;
                            length = i5;
                            i3 = i7;
                            id = i8;
                        }
                        i = length;
                        i2 = i3;
                        int i9 = id;
                        JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("eventLine");
                        if (jSONObjectOptJSONObject3 != null) {
                            String strOptString5 = jSONObjectOptJSONObject3.optString("nodeId");
                            float fOptDouble3 = (float) jSONObjectOptJSONObject3.optDouble("lastTime");
                            JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("animKeys");
                            if (jSONObjectOptJSONObject4 == null || (jSONArrayOptJSONArray = jSONObjectOptJSONObject4.optJSONArray(StatisticsTrackUtil.KEY_EVENT)) == null) {
                                animLine = null;
                            } else {
                                ArrayList arrayList7 = new ArrayList();
                                int length3 = jSONArrayOptJSONArray.length();
                                for (int i10 = 0; i10 < length3; i10++) {
                                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i10);
                                    float fOptDouble4 = (float) jSONObject2.optDouble("time");
                                    String strOptString6 = jSONObject2.optString(UTraceSQLiteHelperKt.COL_TYPE);
                                    String strOptString7 = jSONObject2.optString("eventType");
                                    String strOptString8 = jSONObject2.optString("action");
                                    String strOptString9 = jSONObject2.optString("name");
                                    JSONArray jSONArrayOptJSONArray3 = jSONObject2.optJSONArray("linkIds");
                                    ArrayList arrayList8 = new ArrayList();
                                    int length4 = jSONArrayOptJSONArray3.length();
                                    for (int i11 = 0; i11 < length4; i11++) {
                                        arrayList8.add(Integer.valueOf(jSONArrayOptJSONArray3.optInt(i11)));
                                    }
                                    String strOptString10 = jSONObject2.optString("custom");
                                    Intrinsics.checkNotNull(strOptString6);
                                    Intrinsics.checkNotNull(strOptString7);
                                    arrayList7.add(new EventKey(fOptDouble4, strOptString6, 0.0f, 0.0f, strOptString7, strOptString8, strOptString9, (Integer[]) arrayList8.toArray(new Integer[0]), strOptString10));
                                }
                                Intrinsics.checkNotNull(strOptString5);
                                animLine = new AnimLine(strOptString5, StatisticsTrackUtil.KEY_EVENT, StatisticsTrackUtil.KEY_EVENT, UniformType.m, 0, fOptDouble3, (InterfaceC0232hc[]) arrayList7.toArray(new InterfaceC0232hc[0]), null);
                            }
                        } else {
                            animLine = null;
                        }
                        Intrinsics.checkNotNull(strOptString);
                        AnimatorValue animatorValue = new AnimatorValue(i9, strOptString, fOptDouble, (AnimLine[]) arrayList.toArray(new AnimLine[0]), animLine);
                        if (map != null) {
                            map.put(strOptString, animatorValue);
                        }
                    }
                }
                i3 = i2 + 1;
                jSONArray2 = jSONArray;
                length = i;
            }
        }
        return map;
    }

    private final Effect[] parseEffects(JSONArray jSONArray, boolean z, HashMap<String, Object> map) throws JSONException {
        if (jSONArray == null || jSONArray.length() == 0) {
            return new Effect[0];
        }
        int length = jSONArray.length();
        Effect[] effectArr = new Effect[length];
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            String strOptString = jSONObject.optString("cs");
            int iOptInt = jSONObject.optInt("value");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("uniforms");
            HashMap map2 = new HashMap();
            if (jSONArrayOptJSONArray != null) {
                int length2 = jSONArrayOptJSONArray.length();
                for (int i2 = 0; i2 < length2; i2++) {
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i2);
                    Intrinsics.checkNotNull(jSONObject2);
                    Pair<String, Uniform> uniform = parseUniform(jSONObject2, z, map);
                    map2.put((String) uniform.a(), (Uniform) uniform.b());
                }
                Unit unit = Unit.a;
            }
            effectArr[i] = new Effect(iOptInt, strOptString, map2);
        }
        return effectArr;
    }

    private final HashMap<String, String[]> parseExprRecord(JSONObject jSONObject) throws JSONException {
        Pair pair;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("exprRecord");
        if (jSONArrayOptJSONArray == null) {
            return null;
        }
        Rc rcI = AbstractC0594uc.I(0, jSONArrayOptJSONArray.length());
        ArrayList arrayList = new ArrayList();
        Iterator it = rcI.iterator();
        while (((Qc) it).d) {
            JSONArray jSONArray = jSONArrayOptJSONArray.getJSONArray(((Oc) it).nextInt());
            if (jSONArray.length() >= 2) {
                ArrayList arrayList2 = new ArrayList();
                int length = jSONArray.length();
                for (int i = 1; i < length; i++) {
                    arrayList2.add(jSONArray.get(i).toString());
                }
                pair = new Pair(jSONArray.getString(0), arrayList2.toArray(new String[0]));
            } else {
                pair = null;
            }
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        LinkedHashMap linkedHashMapP = kotlin.collections.a.P(kotlin.collections.a.O(arrayList));
        Intrinsics.checkNotNull(linkedHashMapP, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.Array<kotlin.String>>{ kotlin.collections.TypeAliasesKt.HashMap<kotlin.String, kotlin.Array<kotlin.String>> }");
        return linkedHashMapP;
    }

    private final float[] parseFloatArray(JSONObject jSONObject, String str, float[] fArr) throws JSONException {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
        if (jSONArrayOptJSONArray == null) {
            return fArr;
        }
        Rc rcI = AbstractC0594uc.I(0, jSONArrayOptJSONArray.length());
        ArrayList arrayList = new ArrayList(I6.W(rcI));
        Iterator it = rcI.iterator();
        while (((Qc) it).d) {
            arrayList.add(Float.valueOf((float) jSONArrayOptJSONArray.getDouble(((Oc) it).nextInt())));
        }
        return L6.q0(arrayList);
    }

    private final Layer parseLayer(JSONObject jSONObject, boolean z, HashMap<String, Object> map, int i) throws JSONException {
        HashMap<String, PassParams[]> params;
        boolean zOptBoolean = jSONObject.optBoolean("enableBlend", false);
        boolean zOptBoolean2 = jSONObject.optBoolean("enable", true);
        int iOptInt = jSONObject.optInt("blendSfactor");
        int iOptInt2 = jSONObject.optInt("blendDfactor");
        boolean zOptBoolean3 = jSONObject.optBoolean("enableBlendA", false);
        int iOptInt3 = zOptBoolean3 ? jSONObject.optInt("blendSfactorA") : iOptInt;
        int iOptInt4 = zOptBoolean3 ? jSONObject.optInt("blendDfactorA") : iOptInt2;
        String strOptString = jSONObject.optString("id", "");
        String strOptString2 = jSONObject.optString(UTraceSQLiteHelperKt.COL_TYPE, "Node");
        String strOptString3 = jSONObject.optString("name", "");
        int iOptInt5 = jSONObject.optInt("order", i);
        TransformData transform = parseTransform(jSONObject);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("postProcessor");
        PostProcessorData[] postProcessor = jSONArrayOptJSONArray != null ? parsePostProcessor(jSONArrayOptJSONArray) : null;
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("render");
        RendPass[] renders = jSONArrayOptJSONArray2 != null ? parseRenders(jSONArrayOptJSONArray2, z, map) : null;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("params");
        if (jSONObjectOptJSONObject != null) {
            Intrinsics.checkNotNull(renders);
            params = parseParams(jSONObjectOptJSONObject, renders);
        } else {
            params = null;
        }
        JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("animators");
        HashMap<String, AnimatorValue> animator = jSONArrayOptJSONArray3 != null ? parseAnimator(jSONArrayOptJSONArray3) : null;
        Intrinsics.checkNotNull(strOptString);
        Intrinsics.checkNotNull(strOptString3);
        Intrinsics.checkNotNull(strOptString2);
        Intrinsics.checkNotNull(renders);
        return new Layer(strOptString, strOptString3, strOptString2, transform, postProcessor, renders, params, animator, zOptBoolean, zOptBoolean2, iOptInt, iOptInt2, iOptInt3, iOptInt4, iOptInt5);
    }

    public static /* synthetic */ Layer parseLayer$default(COEParse cOEParse, JSONObject jSONObject, boolean z, HashMap map, int i, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            i = 0;
        }
        return cOEParse.parseLayer(jSONObject, z, map, i);
    }

    private final HashMap<String, PassParams[]> parseParams(JSONObject jSONObject, RendPass[] rendPassArr) throws JSONException {
        Iterator<String> itKeys;
        String str;
        Iterator<String> it;
        String str2;
        JSONObject jSONObject2 = jSONObject;
        String str3 = "bezier";
        HashMap map = jSONObject2 != null ? new HashMap() : null;
        if (jSONObject2 != null && (itKeys = jSONObject2.keys()) != null) {
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONArray jSONArray = jSONObject2.getJSONArray(next);
                ArrayList arrayList = new ArrayList();
                int length = jSONArray.length();
                int i = 0;
                while (i < length) {
                    ArrayList arrayList2 = new ArrayList();
                    JSONObject jSONObject3 = jSONArray.getJSONObject(i);
                    Iterator<String> itKeys2 = jSONObject3.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
                    while (itKeys2.hasNext()) {
                        String next2 = itKeys2.next();
                        try {
                            Uniform uniform = rendPassArr[i].getUniforms().get(next2);
                            UniformType type = uniform != null ? uniform.getType() : null;
                            JSONObject jSONObject4 = jSONObject3.getJSONObject(next2);
                            it = itKeys2;
                            try {
                                int iOptInt = jSONObject4.optInt("delay");
                                long jOptLong = jSONObject4.optLong(StatisticsTrackUtil.KEY_DURATION);
                                String strOptString = jSONObject4.optString("ipol", str3);
                                Intrinsics.checkNotNull(jSONObject4);
                                float[] floatArray = parseFloatArray(jSONObject4, str3, fr.b);
                                fr.m(floatArray);
                                str = str3;
                                try {
                                    float[] floatArray2 = parseFloatArray(jSONObject4, "spring", fr.a);
                                    Object[] uniformValue = parseUniformValue(type, jSONObject4);
                                    if (!(uniformValue.length == 0) && type != null) {
                                        Intrinsics.checkNotNull(next2);
                                        Intrinsics.checkNotNull(strOptString);
                                        try {
                                            UniformValue uniformValue2 = new UniformValue(next2, type, uniformValue, iOptInt, jOptLong, strOptString, floatArray, floatArray2);
                                            str2 = next2;
                                            try {
                                                arrayList2.add(uniformValue2);
                                            } catch (JSONException e) {
                                                e = e;
                                                e.printStackTrace();
                                                Log.e("VFX:COE_LOGGER", this.TAG + "=>Error parsing JSON for uniform " + str2, e);
                                            } catch (Exception e2) {
                                                e = e2;
                                                e.printStackTrace();
                                                Log.e("VFX:COE_LOGGER", this.TAG + "=>Error processing uniform " + str2, e);
                                            }
                                        } catch (JSONException e3) {
                                            e = e3;
                                            str2 = next2;
                                        } catch (Exception e4) {
                                            e = e4;
                                            str2 = next2;
                                        }
                                    }
                                } catch (JSONException e5) {
                                    e = e5;
                                    str2 = next2;
                                    e.printStackTrace();
                                    Log.e("VFX:COE_LOGGER", this.TAG + "=>Error parsing JSON for uniform " + str2, e);
                                    itKeys2 = it;
                                    str3 = str;
                                } catch (Exception e6) {
                                    e = e6;
                                    str2 = next2;
                                    e.printStackTrace();
                                    Log.e("VFX:COE_LOGGER", this.TAG + "=>Error processing uniform " + str2, e);
                                    itKeys2 = it;
                                    str3 = str;
                                }
                            } catch (JSONException e7) {
                                e = e7;
                                str = str3;
                            } catch (Exception e8) {
                                e = e8;
                                str = str3;
                            }
                        } catch (JSONException e9) {
                            e = e9;
                            str = str3;
                            it = itKeys2;
                        } catch (Exception e10) {
                            e = e10;
                            str = str3;
                            it = itKeys2;
                        }
                        itKeys2 = it;
                        str3 = str;
                    }
                    arrayList.add(new PassParams((UniformValue[]) arrayList2.toArray(new UniformValue[0])));
                    i++;
                    str3 = str3;
                }
                String str4 = str3;
                if (map != null) {
                    Intrinsics.checkNotNull(next);
                    map.put(next, arrayList.toArray(new PassParams[0]));
                }
                jSONObject2 = jSONObject;
                str3 = str4;
            }
        }
        return map;
    }

    private final PostProcessorData[] parsePostProcessor(JSONArray jSONArray) throws JSONException {
        if (jSONArray.length() == 0) {
            return null;
        }
        int length = jSONArray.length();
        PostProcessorData[] postProcessorDataArr = new PostProcessorData[length];
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            String strOptString = jSONObject.optString("id");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("properties");
            HashMap map = new HashMap();
            if (jSONArrayOptJSONArray != null) {
                int length2 = jSONArrayOptJSONArray.length();
                Unit[] unitArr = new Unit[length2];
                for (int i2 = 0; i2 < length2; i2++) {
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i2);
                    Intrinsics.checkNotNull(jSONObject2);
                    Pair uniform$default = parseUniform$default(this, jSONObject2, false, null, 4, null);
                    map.put((String) uniform$default.a(), (Uniform) uniform$default.b());
                    unitArr[i2] = Unit.a;
                }
            }
            Intrinsics.checkNotNull(strOptString);
            postProcessorDataArr[i] = new PostProcessorData(strOptString, map);
        }
        return postProcessorDataArr;
    }

    private final RendPass parseRender(JSONObject jSONObject, boolean z, HashMap<String, Object> map, int i) throws JSONException {
        String str;
        String str2;
        int i2;
        String str3;
        StatusAnim[] statusAnimArr;
        String strOptString = jSONObject.optString("vs");
        String strOptString2 = jSONObject.optString("fs");
        String strOptString3 = jSONObject.optString("cs");
        int iOptInt = jSONObject.optInt("order", i);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("uniforms");
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("status");
        Effect[] effects = parseEffects(jSONObject.optJSONArray("effects"), z, map);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (jSONArrayOptJSONArray2 != null) {
            int length = jSONArrayOptJSONArray2.length();
            statusAnimArr = new StatusAnim[length];
            int i3 = 0;
            while (i3 < length) {
                JSONObject jSONObject2 = jSONArrayOptJSONArray2.getJSONObject(i3);
                String strOptString4 = jSONObject2.optString("name");
                JSONArray jSONArray = jSONArrayOptJSONArray2;
                JSONArray jSONArrayOptJSONArray3 = jSONObject2.optJSONArray("anims");
                int length2 = jSONArrayOptJSONArray3.length();
                String str4 = strOptString;
                Anim[] animArr = new Anim[length2];
                String str5 = strOptString2;
                int i4 = 0;
                while (i4 < length2) {
                    int i5 = iOptInt;
                    JSONObject jSONObject3 = jSONArrayOptJSONArray3.getJSONObject(i4);
                    JSONArray jSONArray2 = jSONArrayOptJSONArray3;
                    String strOptString5 = jSONObject3.optString("uniformName");
                    String strOptString6 = jSONObject3.optString(UTraceSQLiteHelperKt.COL_TYPE);
                    JSONArray jSONArrayOptJSONArray4 = jSONObject3.optJSONArray("beizer");
                    int i6 = i4;
                    Object objOpt = jSONObject3.opt("value");
                    long jOptLong = jSONObject3.optLong(StatisticsTrackUtil.KEY_DURATION);
                    int length3 = jSONArrayOptJSONArray4.length();
                    Float[] fArr = new Float[length3];
                    int i7 = 0;
                    while (i7 < length3) {
                        fArr[i7] = Float.valueOf((float) jSONArrayOptJSONArray4.getDouble(i7));
                        i7++;
                        strOptString3 = strOptString3;
                        length = length;
                    }
                    Intrinsics.checkNotNull(strOptString5);
                    Intrinsics.checkNotNull(strOptString6);
                    Intrinsics.checkNotNull(objOpt);
                    animArr[i6] = new Anim(strOptString5, strOptString6, fArr, objOpt, jOptLong);
                    i4 = i6 + 1;
                    iOptInt = i5;
                    jSONArrayOptJSONArray3 = jSONArray2;
                }
                Intrinsics.checkNotNull(strOptString4);
                statusAnimArr[i3] = new StatusAnim(strOptString4, animArr);
                i3++;
                jSONArrayOptJSONArray2 = jSONArray;
                strOptString = str4;
                strOptString2 = str5;
            }
            str = strOptString;
            str2 = strOptString2;
            i2 = iOptInt;
            str3 = strOptString3;
        } else {
            str = strOptString;
            str2 = strOptString2;
            i2 = iOptInt;
            str3 = strOptString3;
            statusAnimArr = null;
        }
        StatusAnim[] statusAnimArr2 = statusAnimArr;
        if (jSONArrayOptJSONArray != null) {
            int length4 = jSONArrayOptJSONArray.length();
            for (int i8 = 0; i8 < length4; i8++) {
                JSONObject jSONObject4 = jSONArrayOptJSONArray.getJSONObject(i8);
                Intrinsics.checkNotNull(jSONObject4);
                Pair<String, Uniform> uniform = parseUniform(jSONObject4, z, map);
                linkedHashMap.put((String) uniform.a(), (Uniform) uniform.b());
            }
        }
        Intrinsics.checkNotNull(str);
        Intrinsics.checkNotNull(str2);
        return new RendPass(str, str2, i2, linkedHashMap, statusAnimArr2, str3, effects);
    }

    public static /* synthetic */ RendPass parseRender$default(COEParse cOEParse, JSONObject jSONObject, boolean z, HashMap map, int i, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            i = 0;
        }
        return cOEParse.parseRender(jSONObject, z, map, i);
    }

    private final RendPass[] parseRenders(JSONArray jSONArray, boolean z, HashMap<String, Object> map) throws JSONException {
        int length = jSONArray.length();
        RendPass[] rendPassArr = new RendPass[length];
        int i = 0;
        int i2 = 0;
        while (i < length) {
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            Intrinsics.checkNotNull(jSONObject);
            rendPassArr[i] = parseRender(jSONObject, z, map, i2);
            i++;
            i2++;
        }
        return rendPassArr;
    }

    private final TransformData parseTransform(JSONObject jSONObject) throws JSONException {
        Float[] fArr;
        String[] strArr;
        Float[] fArr2;
        Float[] fArr3;
        Float[] fArr4;
        Float[] fArr5;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("layout");
        if (jSONArrayOptJSONArray != null) {
            Rc rcI = AbstractC0594uc.I(0, jSONArrayOptJSONArray.length());
            ArrayList arrayList = new ArrayList(I6.W(rcI));
            Iterator it = rcI.iterator();
            while (((Qc) it).d) {
                arrayList.add(Float.valueOf((float) jSONArrayOptJSONArray.getDouble(((Oc) it).nextInt())));
            }
            fArr = (Float[]) arrayList.toArray(new Float[0]);
        } else {
            fArr = null;
        }
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("layout_expr");
        if (jSONArrayOptJSONArray2 != null) {
            Rc rcI2 = AbstractC0594uc.I(0, jSONArrayOptJSONArray2.length());
            ArrayList arrayList2 = new ArrayList(I6.W(rcI2));
            Iterator it2 = rcI2.iterator();
            while (((Qc) it2).d) {
                arrayList2.add(jSONArrayOptJSONArray2.optString(((Oc) it2).nextInt()));
            }
            strArr = (String[]) arrayList2.toArray(new String[0]);
        } else {
            strArr = null;
        }
        JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("scale");
        if (jSONArrayOptJSONArray3 != null) {
            Rc rcI3 = AbstractC0594uc.I(0, jSONArrayOptJSONArray3.length());
            ArrayList arrayList3 = new ArrayList(I6.W(rcI3));
            Iterator it3 = rcI3.iterator();
            while (((Qc) it3).d) {
                arrayList3.add(Float.valueOf((float) jSONArrayOptJSONArray3.getDouble(((Oc) it3).nextInt())));
            }
            fArr2 = (Float[]) arrayList3.toArray(new Float[0]);
        } else {
            fArr2 = null;
        }
        JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray("rotate");
        if (jSONArrayOptJSONArray4 != null) {
            Rc rcI4 = AbstractC0594uc.I(0, jSONArrayOptJSONArray4.length());
            ArrayList arrayList4 = new ArrayList(I6.W(rcI4));
            Iterator it4 = rcI4.iterator();
            while (((Qc) it4).d) {
                arrayList4.add(Float.valueOf((float) jSONArrayOptJSONArray4.getDouble(((Oc) it4).nextInt())));
            }
            fArr3 = (Float[]) arrayList4.toArray(new Float[0]);
        } else {
            fArr3 = null;
        }
        JSONArray jSONArrayOptJSONArray5 = jSONObject.optJSONArray("margin");
        if (jSONArrayOptJSONArray5 != null) {
            Rc rcI5 = AbstractC0594uc.I(0, jSONArrayOptJSONArray5.length());
            ArrayList arrayList5 = new ArrayList(I6.W(rcI5));
            Iterator it5 = rcI5.iterator();
            while (((Qc) it5).d) {
                arrayList5.add(Float.valueOf((float) jSONArrayOptJSONArray5.getDouble(((Oc) it5).nextInt())));
            }
            fArr4 = (Float[]) arrayList5.toArray(new Float[0]);
        } else {
            fArr4 = null;
        }
        JSONArray jSONArrayOptJSONArray6 = jSONObject.optJSONArray("padding");
        if (jSONArrayOptJSONArray6 != null) {
            Rc rcI6 = AbstractC0594uc.I(0, jSONArrayOptJSONArray6.length());
            ArrayList arrayList6 = new ArrayList(I6.W(rcI6));
            Iterator it6 = rcI6.iterator();
            while (((Qc) it6).d) {
                arrayList6.add(Float.valueOf((float) jSONArrayOptJSONArray6.getDouble(((Oc) it6).nextInt())));
            }
            fArr5 = (Float[]) arrayList6.toArray(new Float[0]);
        } else {
            fArr5 = null;
        }
        String strOptString = jSONObject.optString("positionType", null);
        String strOptString2 = jSONObject.optString("valign", null);
        String strOptString3 = jSONObject.optString("halign", null);
        if (fArr == null || fArr2 == null || fArr3 == null) {
            return null;
        }
        return new TransformData(fArr, strArr, fArr2, fArr3, fArr4, fArr5, strOptString, strOptString2, strOptString3);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0140  */
    /* JADX WARN: Code duplicated, block: B:38:0x0144  */
    /* JADX WARN: Code duplicated, block: B:40:0x0147  */
    private final Pair<String, Uniform> parseUniform(JSONObject jSONObject, boolean z, HashMap<String, Object> map) throws JSONException {
        Object obj;
        Object objValueOf;
        int id = getId(jSONObject);
        String strOptString = jSONObject.optString("uniformName");
        UniformType uniformType = parseUniformType(jSONObject);
        int iOptInt = jSONObject.optInt("w");
        if (iOptInt == 0) {
            iOptInt = jSONObject.optInt("width");
        }
        int iOptInt2 = jSONObject.optInt("h");
        if (iOptInt2 == 0) {
            iOptInt2 = jSONObject.optInt("height");
        }
        float fOptDouble = (float) jSONObject.optDouble("x");
        float fOptDouble2 = (float) jSONObject.optDouble("y");
        float fOptDouble3 = (float) jSONObject.optDouble("z");
        float fOptDouble4 = (float) jSONObject.optDouble("w");
        int iOptInt3 = jSONObject.optInt("format", 0);
        boolean zOptBoolean = jSONObject.optBoolean("flip", true);
        int iOptInt4 = jSONObject.optInt("wrapMode", 10497);
        String strOptString2 = jSONObject.optString("mediaType");
        int iOptInt5 = jSONObject.optInt("colorMode", 32856);
        int iOrdinal = uniformType.ordinal();
        if (iOrdinal == 3) {
            fOptDouble = (float) jSONObject.optDouble("x");
            fOptDouble2 = (float) jSONObject.optDouble("y");
            fOptDouble3 = (float) jSONObject.optDouble("z");
            fOptDouble4 = (float) jSONObject.optDouble("w");
            objValueOf = new Float[]{Float.valueOf(fOptDouble), Float.valueOf(fOptDouble2), Float.valueOf(fOptDouble3), Float.valueOf(fOptDouble4)};
        } else if (iOrdinal == 4) {
            objValueOf = Integer.valueOf(jSONObject.optInt("value", 0));
        } else if (iOrdinal == 9) {
            if (z) {
                String strOptString3 = jSONObject.optString("value");
                if (strOptString3 == null || !StringsKt__StringsJVMKt.startsWith$default(strOptString3, "url://id/", false, 2, null) || map == null) {
                    obj = null;
                } else {
                    Intrinsics.checkNotNull(strOptString3);
                    String strSubstring = strOptString3.substring(9);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
                    objValueOf = map.get(strSubstring);
                }
                float f = fOptDouble;
                float f2 = fOptDouble4;
                if (uniformType == UniformType.j) {
                    if (iOptInt == 0) {
                        iOptInt = 100;
                    }
                    if (iOptInt2 == 0) {
                        iOptInt2 = 100;
                    }
                }
                Intrinsics.checkNotNull(strOptString);
                Integer numValueOf = Integer.valueOf(iOptInt4);
                Intrinsics.checkNotNull(strOptString2);
                return new Pair<>(strOptString, new Uniform(id, strOptString, uniformType, obj, f, fOptDouble2, fOptDouble3, f2, iOptInt, iOptInt2, iOptInt3, zOptBoolean, numValueOf, strOptString2, null, Integer.valueOf(iOptInt5), 16384, null));
            }
            objValueOf = jSONObject.optString("value");
        } else if (iOrdinal != 10) {
            objValueOf = Float.valueOf((float) jSONObject.optDouble("value"));
        } else {
            Float[] fArr = {Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f)};
            Intrinsics.checkNotNullParameter(fArr, "<this>");
            float[] fArr2 = new float[4];
            int i = 0;
            for (int i2 = 4; i < i2; i2 = 4) {
                fArr2[i] = fArr[i].floatValue();
                i++;
            }
            objValueOf = parseFloatArray(jSONObject, "value", fArr2);
        }
        obj = objValueOf;
        float f3 = fOptDouble;
        float f4 = fOptDouble4;
        if (uniformType == UniformType.j) {
            if (iOptInt == 0) {
                iOptInt = 100;
            }
            if (iOptInt2 == 0) {
                iOptInt2 = 100;
            }
        }
        Intrinsics.checkNotNull(strOptString);
        Integer numValueOf2 = Integer.valueOf(iOptInt4);
        Intrinsics.checkNotNull(strOptString2);
        return new Pair<>(strOptString, new Uniform(id, strOptString, uniformType, obj, f3, fOptDouble2, fOptDouble3, f4, iOptInt, iOptInt2, iOptInt3, zOptBoolean, numValueOf2, strOptString2, null, Integer.valueOf(iOptInt5), 16384, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Pair parseUniform$default(COEParse cOEParse, JSONObject jSONObject, boolean z, HashMap map, int i, Object obj) throws JSONException {
        if ((i & 4) != 0) {
            map = null;
        }
        return cOEParse.parseUniform(jSONObject, z, map);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x003a  */
    /* JADX WARN: Code duplicated, block: B:12:0x003d A[RETURN] */
    private final UniformType parseUniformType(JSONObject jSONObject) {
        String strOptString = jSONObject.optString(UTraceSQLiteHelperKt.COL_TYPE);
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        String lowerCase = strOptString.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        for (UniformType uniformType : UniformType.values()) {
            String lowerCase2 = uniformType.name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            if (Intrinsics.areEqual(lowerCase2, lowerCase)) {
                if (uniformType == null) {
                    return UniformType.h;
                }
                return uniformType;
            }
        }
        uniformType = null;
        if (uniformType == null) {
            return UniformType.h;
        }
        return uniformType;
    }

    private final Object[] parseUniformValue(UniformType uniformType, JSONObject jSONObject) throws JSONException {
        switch (uniformType == null ? -1 : AbstractC0697y3.a[uniformType.ordinal()]) {
            case 1:
                return new Object[]{Integer.valueOf(jSONObject.getInt("value"))};
            case 2:
            case 3:
                return new Object[]{Float.valueOf((float) jSONObject.getDouble("value"))};
            case 4:
                JSONArray jSONArray = jSONObject.getJSONArray("value");
                return new Object[]{Float.valueOf((float) jSONArray.getDouble(0)), Float.valueOf((float) jSONArray.getDouble(1)), Float.valueOf((float) jSONArray.getDouble(2)), Float.valueOf((float) jSONArray.getDouble(3))};
            case 5:
                JSONArray jSONArray2 = jSONObject.getJSONArray("value");
                return new Object[]{Float.valueOf((float) jSONArray2.getDouble(0)), Float.valueOf((float) jSONArray2.getDouble(1))};
            case 6:
                JSONArray jSONArray3 = jSONObject.getJSONArray("value");
                return new Object[]{Float.valueOf((float) jSONArray3.getDouble(0)), Float.valueOf((float) jSONArray3.getDouble(1)), Float.valueOf((float) jSONArray3.getDouble(2))};
            case 7:
                JSONArray jSONArray4 = jSONObject.getJSONArray("value");
                return new Object[]{Float.valueOf((float) jSONArray4.getDouble(0)), Float.valueOf((float) jSONArray4.getDouble(1)), Float.valueOf((float) jSONArray4.getDouble(2)), Float.valueOf((float) jSONArray4.getDouble(3))};
            default:
                return new Object[0];
        }
    }

    public final String getTAG() {
        return this.TAG;
    }

    public final COEData parse(byte[] contentBytes, boolean z) throws JSONException, IOException {
        HashMap<String, AnimatorValue> animator;
        int length;
        JSONArray jSONArray;
        JSONArray jSONArray2;
        JSONObject jSONObject;
        String str;
        Layer layer;
        Intrinsics.checkNotNullParameter(contentBytes, "contentBytes");
        Trace.beginSection("parseProtocl");
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashMap<String, Object> map = new HashMap<>();
        String str2 = "";
        if (z) {
            ZipInputStream zipInputStream = new ZipInputStream(new ByteArrayInputStream(contentBytes));
            while (true) {
                try {
                    ZipEntry nextEntry = zipInputStream.getNextEntry();
                    if (nextEntry == null) {
                        break;
                    }
                    if (!nextEntry.isDirectory()) {
                        String name = nextEntry.getName();
                        if (Intrinsics.areEqual("data", name)) {
                            StringBuilder sb = new StringBuilder();
                            byte[] bArr = new byte[20480];
                            while (true) {
                                int i = zipInputStream.read(bArr);
                                if (i <= 0) {
                                    break;
                                }
                                Charset UTF_8 = StandardCharsets.UTF_8;
                                Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
                                sb.append(new String(bArr, 0, i, UTF_8));
                            }
                            String string = sb.toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            String strSubstring = string.substring(2);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
                            byte[] bArrDecode = Base64.decode(strSubstring, 0);
                            Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
                            str2 = StringsKt.decodeToString(bArrDecode);
                        } else if (((int) nextEntry.getSize()) != 0) {
                            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect((int) nextEntry.getSize());
                            Channels.newChannel(zipInputStream).read(byteBufferAllocateDirect);
                            Intrinsics.checkNotNull(name);
                            Intrinsics.checkNotNull(byteBufferAllocateDirect);
                            map.put(name, byteBufferAllocateDirect);
                        }
                    }
                    zipInputStream.closeEntry();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AbstractC0423o8.g(zipInputStream, th);
                        throw th2;
                    }
                }
            }
            Unit unit = Unit.a;
            zipInputStream.close();
        }
        if (!z) {
            str2 = new String(contentBytes, Charsets.UTF_8);
        }
        JSONObject jSONObject2 = new JSONObject(str2);
        String strOptString = jSONObject2.optString("name");
        int iOptInt = jSONObject2.optInt("v");
        int iOptInt2 = jSONObject2.optInt("mV");
        long jOptLong = jSONObject2.optLong("cT");
        long jOptLong2 = jSONObject2.optLong("coeV");
        TransformData transform = parseTransform(jSONObject2);
        JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("postProcessor");
        JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("render");
        JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("params");
        JSONArray jSONArrayOptJSONArray3 = jSONObject2.optJSONArray("animators");
        HashMap<String, String[]> exprRecord = parseExprRecord(jSONObject2);
        JSONArray jSONArrayOptJSONArray4 = jSONObject2.optJSONArray("layers");
        if (jSONArrayOptJSONArray2 != null) {
            length = 1;
            animator = null;
        } else {
            animator = parseAnimator(jSONArrayOptJSONArray3);
            length = 0;
        }
        if (jSONArrayOptJSONArray4 != null) {
            length = jSONArrayOptJSONArray4.length() + length;
        }
        int i2 = length;
        Layer[] layerArr = new Layer[i2];
        int i3 = 0;
        int i4 = 0;
        while (i4 < i2) {
            if (i4 != 0 || jSONArrayOptJSONArray2 == null) {
                jSONArray = jSONArrayOptJSONArray;
                jSONArray2 = jSONArrayOptJSONArray2;
                jSONObject = jSONObjectOptJSONObject;
                str = strOptString;
                Intrinsics.checkNotNull(jSONArrayOptJSONArray4);
                JSONObject jSONObject3 = jSONArrayOptJSONArray4.getJSONObject(i4);
                Intrinsics.checkNotNullExpressionValue(jSONObject3, "getJSONObject(...)");
                layer = parseLayer(jSONObject3, z, map, i3);
                i3++;
            } else {
                PostProcessorData[] postProcessor = jSONArrayOptJSONArray != null ? parsePostProcessor(jSONArrayOptJSONArray) : null;
                RendPass[] renders = parseRenders(jSONArrayOptJSONArray2, z, map);
                HashMap<String, PassParams[]> params = parseParams(jSONObjectOptJSONObject, renders);
                HashMap<String, AnimatorValue> animator2 = parseAnimator(jSONArrayOptJSONArray3);
                Intrinsics.checkNotNull(strOptString);
                JSONArray jSONArray3 = jSONArrayOptJSONArray2;
                str = strOptString;
                jSONArray2 = jSONArray3;
                jSONObject = jSONObjectOptJSONObject;
                jSONArray = jSONArrayOptJSONArray;
                layer = new Layer("", str, "Node", transform, postProcessor, renders, params, animator2, false, false, 0, 0, 0, 0, 0, 32256, null);
            }
            layerArr[i4] = layer;
            i4++;
            jSONArrayOptJSONArray3 = jSONArrayOptJSONArray3;
            strOptString = str;
            iOptInt = iOptInt;
            jSONArrayOptJSONArray2 = jSONArray2;
            jSONObjectOptJSONObject = jSONObject;
            jSONArrayOptJSONArray = jSONArray;
        }
        int i5 = iOptInt;
        String str3 = strOptString;
        map.clear();
        Log.d("VFX:COE_LOGGER", this.TAG + "=>parse time: " + (System.currentTimeMillis() - jCurrentTimeMillis));
        com.heytap.log.collect.auto.d dVar = Im.a;
        Intrinsics.checkNotNull(str3);
        if (AbstractC0510rc.l(str3) != null) {
            Intrinsics.checkNotNullParameter(str3, "<set-?>");
            int length2 = contentBytes.length;
            System.currentTimeMillis();
        }
        Trace.endSection();
        return new COEData(str3, i5, iOptInt2, jOptLong, jOptLong2, layerArr, new C0641w3(exprRecord), animator);
    }
}
