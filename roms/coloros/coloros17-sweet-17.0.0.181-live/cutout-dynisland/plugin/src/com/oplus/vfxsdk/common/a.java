package com.oplus.vfxsdk.common;

import android.util.Log;
import android.view.Choreographer;
import android.view.animation.PathInterpolator;
import com.oplus.systemui.livealert.classic.origin.m;
import com.oplus.systemui.plugins.r8.AbstractC0163f;
import com.oplus.systemui.plugins.r8.AbstractC0423o8;
import com.oplus.systemui.plugins.r8.C0080c;
import com.oplus.systemui.plugins.r8.C0108d;
import com.oplus.systemui.plugins.r8.C0135e;
import com.oplus.systemui.plugins.r8.C0142e6;
import com.oplus.systemui.plugins.r8.C0248i0;
import com.oplus.systemui.plugins.r8.C0358m;
import com.oplus.systemui.plugins.r8.Da;
import com.oplus.systemui.plugins.r8.E2;
import com.oplus.systemui.plugins.r8.Ec;
import com.oplus.systemui.plugins.r8.F2;
import com.oplus.systemui.plugins.r8.Fa;
import com.oplus.systemui.plugins.r8.InterfaceC0260ic;
import com.oplus.systemui.plugins.r8.InterfaceC0427oc;
import com.oplus.systemui.plugins.r8.InterfaceC0622vc;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.systemui.plugins.r8.R0;
import com.oplus.systemui.plugins.r8.Vg;
import com.oplus.systemui.plugins.r8.Wg;
import com.oplus.systemui.plugins.r8.Wh;
import com.oplus.systemui.plugins.r8.Xh;
import com.oplus.systemui.plugins.r8.Yh;
import com.oplus.systemui.plugins.r8.Zh;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements d {
    public final COEData b;
    public final int c;
    public AnimatorType d;
    public final HashMap e;
    public final HashMap f;
    public InterfaceC0260ic g;
    public final ArrayList h;
    public final R0 i;
    public Function0 j;
    public Function0 k;

    public a(COEData coeData, int i) {
        Intrinsics.checkNotNullParameter(coeData, "coeData");
        this.b = coeData;
        this.c = i;
        this.d = AnimatorType.b;
        this.e = new HashMap();
        this.f = new HashMap();
        this.h = new ArrayList();
        this.i = new R0();
    }

    /* JADX WARN: Type inference failed for: r17v0, types: [float[], java.io.Serializable] */
    public static void d(a aVar, C0248i0 c0248i0) {
        HashMap<String, PassParams[]> params;
        PassParams[] passParamsArr;
        int i;
        float fFloatValue;
        PathInterpolator interpolator = new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f);
        Intrinsics.checkNotNullParameter(interpolator, "interpolator");
        Layer layer = (Layer) F2.R(aVar.b.getLayers(), aVar.c);
        ArrayList arrayList = aVar.h;
        if (layer == null || (params = layer.getParams()) == null || (passParamsArr = params.get("default")) == null) {
            return;
        }
        Intrinsics.checkNotNullParameter(passParamsArr, "<this>");
        com.oplus.systemui.livealert.classic.origin.a iteratorFactory = new com.oplus.systemui.livealert.classic.origin.a(3, passParamsArr);
        Intrinsics.checkNotNullParameter(iteratorFactory, "iteratorFactory");
        C0358m c0358m = new C0358m((Iterator) iteratorFactory.invoke());
        while (((Iterator) c0358m.d).hasNext()) {
            Ec ec = (Ec) c0358m.next();
            PassParams passParams = (PassParams) ec.b;
            C0108d update = new C0108d(ec.a, c0248i0);
            HashMap map = new HashMap();
            UniformValue[] uniformPrams = passParams.getUniformPrams();
            int length = uniformPrams.length;
            int i2 = 0;
            int i3 = 0;
            while (i3 < length) {
                UniformValue uniformValue = uniformPrams[i3];
                int iOrdinal = uniformValue.getType().ordinal();
                if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3) {
                    i = i2;
                    float[] bezier = uniformValue.getBezier();
                    String name = uniformValue.getName();
                    Object[] values = uniformValue.getValues();
                    ArrayList arrayList2 = new ArrayList(values.length);
                    int length2 = values.length;
                    for (int i4 = i; i4 < length2; i4++) {
                        Object obj = values[i4];
                        if (obj instanceof Integer) {
                            fFloatValue = ((Number) obj).intValue();
                        } else {
                            if (!(obj instanceof Float)) {
                                throw new IllegalArgumentException(com.heytap.log.a.B("Invalid value type for parameter ", uniformValue.getName()));
                            }
                            fFloatValue = ((Number) obj).floatValue();
                        }
                        arrayList2.add(Float.valueOf(fFloatValue));
                    }
                    Wh param = new Wh(name, L6.q0(arrayList2), new PathInterpolator(bezier[i], bezier[1], bezier[2], bezier[3]), 400L);
                    String name2 = uniformValue.getName();
                    Intrinsics.checkNotNullParameter(param, "param");
                    Intrinsics.checkNotNullParameter(update, "update");
                    map.put(name2, new Yh(param, update));
                } else if (iOrdinal == 4) {
                    i = i2;
                    String name3 = uniformValue.getName();
                    String name4 = uniformValue.getName();
                    Object obj2 = uniformValue.getValues()[i];
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
                    interpolator = interpolator;
                    map.put(name3, new Zh(new Wh(name4, (Integer) obj2, interpolator, 400L), update));
                } else if (iOrdinal != 6) {
                    i = i2;
                } else {
                    float[] bezier2 = uniformValue.getBezier();
                    String name5 = uniformValue.getName();
                    String name6 = uniformValue.getName();
                    Object obj3 = uniformValue.getValues()[i2];
                    Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Float");
                    i = i2;
                    map.put(name5, new Xh(new Wh(name6, (Float) obj3, new PathInterpolator(bezier2[i], bezier2[1], bezier2[2], bezier2[3]), uniformValue.getDuration()), update));
                    interpolator = interpolator;
                }
                i3++;
                i2 = i;
            }
            map.size();
            arrayList.add(map);
        }
    }

    public static void g(Uniform uniform, HashMap map) {
        C0142e6 c0142e6 = new C0142e6();
        String name = uniform.getName();
        Intrinsics.checkNotNullParameter(name, "<set-?>");
        c0142e6.a = name;
        UniformType type = uniform.getType();
        Intrinsics.checkNotNullParameter(type, "<set-?>");
        c0142e6.b = type;
        if (!Intrinsics.areEqual(uniform.getName(), "iResolution")) {
            switch (uniform.getType().ordinal()) {
                case 0:
                    float[] values = {uniform.getX(), uniform.getY()};
                    Intrinsics.checkNotNullParameter(values, "values");
                    c0142e6.c = values;
                    break;
                case 1:
                    float[] values2 = {uniform.getX(), uniform.getY(), uniform.getZ()};
                    Intrinsics.checkNotNullParameter(values2, "values");
                    c0142e6.c = values2;
                    break;
                case 2:
                case 3:
                    float[] values3 = {uniform.getX(), uniform.getY(), uniform.getZ(), uniform.getW()};
                    Intrinsics.checkNotNullParameter(values3, "values");
                    c0142e6.c = values3;
                    break;
                case 4:
                    Object value = uniform.getValue();
                    Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.Int");
                    c0142e6.d((Integer) value);
                    break;
                case 5:
                    Object value2 = uniform.getValue();
                    Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type kotlin.Float");
                    c0142e6.d((Float) value2);
                    break;
                case 6:
                    Object value3 = uniform.getValue();
                    Intrinsics.checkNotNull(value3, "null cannot be cast to non-null type kotlin.Float");
                    c0142e6.d((Float) value3);
                    break;
                case 7:
                case 8:
                case 9:
                    break;
                default:
                    Log.w("VFX:AbsAnimator", "Unsupported uniform type: " + uniform.getType().name());
                    break;
            }
        }
        map.put(uniform.getName(), c0142e6);
    }

    public static void h(AbstractC0163f abstractC0163f, Object[] objArr) {
        float fFloatValue;
        if (abstractC0163f instanceof Xh) {
            Object obj = objArr[0];
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Float");
            ((Xh) abstractC0163f).b((Float) obj);
            return;
        }
        if (abstractC0163f instanceof Zh) {
            Object obj2 = objArr[0];
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
            ((Zh) abstractC0163f).b((Integer) obj2);
            return;
        }
        if (abstractC0163f instanceof Yh) {
            Yh yh = (Yh) abstractC0163f;
            ArrayList arrayList = new ArrayList(objArr.length);
            for (Object obj3 : objArr) {
                if (obj3 instanceof Integer) {
                    fFloatValue = ((Number) obj3).intValue();
                } else {
                    if (!(obj3 instanceof Float)) {
                        throw new IllegalArgumentException("cannot convert");
                    }
                    fFloatValue = ((Number) obj3).floatValue();
                }
                arrayList.add(Float.valueOf(fFloatValue));
            }
            yh.b(L6.q0(arrayList));
        }
    }

    public final void a(String str, Function1 function1) {
        this.d = AnimatorType.b;
        HashMap map = this.e;
        if (map == null || !map.containsKey(str)) {
            return;
        }
        Object obj = map.get(str);
        Intrinsics.checkNotNull(obj);
        function1.invoke(obj);
    }

    public C0142e6 b(final String uniformName) {
        Intrinsics.checkNotNullParameter(uniformName, "uniformName");
        Set setEntrySet = this.f.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        Intrinsics.checkNotNullParameter(setEntrySet, "<this>");
        E2 e2 = new E2(1, setEntrySet);
        Function1<Map.Entry<Integer, HashMap<String, C0142e6>>, C0142e6> transform = new Function1<Map.Entry<Integer, HashMap<String, C0142e6>>, C0142e6>() { // from class: com.oplus.vfxsdk.common.AbsAnimator$getUniformData$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final C0142e6 invoke(Map.Entry<Integer, HashMap<String, C0142e6>> entry) {
                Map.Entry<Integer, HashMap<String, C0142e6>> it = entry;
                Intrinsics.checkNotNullParameter(it, "it");
                return it.getValue().get(uniformName);
            }
        };
        Intrinsics.checkNotNullParameter(e2, "<this>");
        Intrinsics.checkNotNullParameter(transform, "transform");
        Fa fa = new Fa(e2, transform);
        Intrinsics.checkNotNullParameter(fa, "<this>");
        m predicate = new m(9);
        Intrinsics.checkNotNullParameter(fa, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        Fa fa2 = new Fa(fa, predicate);
        Intrinsics.checkNotNull(fa2, "null cannot be cast to non-null type kotlin.sequences.Sequence<T of kotlin.sequences.SequencesKt___SequencesKt.filterNotNull>");
        Intrinsics.checkNotNullParameter(fa2, "<this>");
        Da da = new Da(fa2, (byte) 0);
        return (C0142e6) (!da.hasNext() ? null : da.next());
    }

    public HashMap c(InterfaceC0622vc interfaceC0622vc, InterfaceC0427oc interfaceC0427oc) {
        HashMap<String, AnimatorValue> animParams;
        COEData cOEData;
        Iterator<Map.Entry<String, AnimatorValue>> it;
        COEData cOEData2 = this.b;
        Layer layer = (Layer) F2.R(cOEData2.getLayers(), this.c);
        HashMap map = this.e;
        if (layer != null && (animParams = layer.getAnimParams()) != null) {
            Iterator<Map.Entry<String, AnimatorValue>> it2 = animParams.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry<String, AnimatorValue> next = it2.next();
                String animName = next.getKey();
                AnimatorValue animatorValue = next.getValue();
                Intrinsics.checkNotNullParameter(animName, "animName");
                Intrinsics.checkNotNullParameter(animatorValue, "animatorValue");
                AnimLine[] animLines = animatorValue.getAnimLines();
                int length = animLines.length;
                int i = 0;
                while (i < length) {
                    AnimLine animLine = animLines[i];
                    Intrinsics.checkNotNullParameter(animLine, "animLine");
                    String name = animLine.getName();
                    ArrayList arrayList = this.h;
                    int size = arrayList.size();
                    int i2 = 0;
                    boolean z = false;
                    while (true) {
                        if (i2 >= size) {
                            cOEData = cOEData2;
                            it = it2;
                            animLines = animLines;
                            break;
                        }
                        Object obj = arrayList.get(i2);
                        i2++;
                        Iterator it3 = ((Map) obj).entrySet().iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                cOEData = cOEData2;
                                it = it2;
                                break;
                            }
                            Map.Entry entry = (Map.Entry) it3.next();
                            cOEData = cOEData2;
                            String str = (String) entry.getKey();
                            it = it2;
                            AbstractC0163f parameter = (AbstractC0163f) entry.getValue();
                            if (Intrinsics.areEqual(str, name)) {
                                Intrinsics.checkNotNullParameter(animLine, "animLine");
                                Intrinsics.checkNotNullParameter(parameter, "parameter");
                                animLine.setUpdate(new Wg(1, parameter));
                                Intrinsics.checkNotNullParameter(animLine, "animLine");
                                Intrinsics.checkNotNullParameter(parameter, "parameter");
                                animLine.setPop(new Vg(1, parameter));
                                z = true;
                                break;
                            }
                            it2 = it;
                            cOEData2 = cOEData;
                        }
                        if (z) {
                            break;
                        }
                        animLines = animLines;
                        it2 = it;
                        cOEData2 = cOEData;
                    }
                    C0142e6 c0142e6B = b(animLine.getName());
                    if (c0142e6B != null) {
                        animLine.setChannelData(c0142e6B);
                    }
                    animLine.setUpdate(interfaceC0622vc);
                    animLine.setPop(interfaceC0427oc);
                    i++;
                    animLines = animLines;
                    it2 = it;
                    cOEData2 = cOEData;
                }
                COEData cOEData3 = cOEData2;
                Animator animator = new Animator(animatorValue, cOEData3.getExpressions(), this.g);
                animator.init();
                map.put(animName, animator);
                it2 = it2;
                cOEData2 = cOEData3;
            }
        }
        return map;
    }

    public final void e() {
        PostProcessorData[] postProcessor;
        RendPass[] render;
        Layer layer = (Layer) F2.R(this.b.getLayers(), this.c);
        HashMap map = this.f;
        if (layer != null && (render = layer.getRender()) != null) {
            int length = render.length;
            int i = 0;
            int i2 = 0;
            while (i < length) {
                RendPass rendPass = render[i];
                int i3 = i2 + 1;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                map.put(Integer.valueOf(i2), linkedHashMap);
                Set<String> setKeySet = rendPass.getUniforms().keySet();
                Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                Iterator<T> it = setKeySet.iterator();
                while (it.hasNext()) {
                    Uniform uniform = rendPass.getUniforms().get((String) it.next());
                    if (uniform != null) {
                        Intrinsics.checkNotNull(uniform);
                        g(uniform, linkedHashMap);
                    }
                }
                Effect[] effects = rendPass.getEffects();
                if (effects != null) {
                    for (Effect effect : effects) {
                        Iterator<Map.Entry<String, Uniform>> it2 = effect.getUniforms().entrySet().iterator();
                        while (it2.hasNext()) {
                            g(it2.next().getValue(), linkedHashMap);
                        }
                    }
                }
                i++;
                i2 = i3;
            }
        }
        if (layer == null || (postProcessor = layer.getPostProcessor()) == null) {
            return;
        }
        for (PostProcessorData postProcessorData : postProcessor) {
            HashMap map2 = (HashMap) map.get(0);
            for (Map.Entry<String, Uniform> entry : postProcessorData.getProperties().entrySet()) {
                entry.getKey();
                Uniform value = entry.getValue();
                if (map2 != null) {
                    g(value, map2);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0245  */
    /* JADX WARN: Code duplicated, block: B:137:0x0218 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:72:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:74:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:75:0x01be  */
    /* JADX WARN: Code duplicated, block: B:77:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:79:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:80:0x01df  */
    /* JADX WARN: Code duplicated, block: B:82:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:84:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:86:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:87:0x0202  */
    /* JADX WARN: Code duplicated, block: B:89:0x0206  */
    /* JADX WARN: Code duplicated, block: B:95:0x022c  */
    /* JADX WARN: Code duplicated, block: B:96:0x022e  */
    /* JADX WARN: Code duplicated, block: B:98:0x0237 A[LOOP:3: B:97:0x0235->B:98:0x0237, LOOP_END] */
    public void f(String stateKey, boolean z, Function0 function0) {
        HashMap<String, PassParams[]> params;
        PassParams[] passParamsArr;
        ArrayList arrayList;
        int i;
        AbstractC0163f param;
        Object obj;
        Object[] values;
        Object objValueOf;
        ArrayList arrayList2;
        int length;
        int i2;
        float[] fArrQ0;
        float[] fArr;
        int length2;
        float[] fArr2;
        int i3;
        Object obj2;
        float fFloatValue;
        Object obj3;
        Object obj4;
        Intrinsics.checkNotNullParameter(stateKey, "stateKey");
        ArrayList arrayList3 = this.h;
        boolean zIsEmpty = arrayList3.isEmpty();
        int i4 = 0;
        R0 r0 = this.i;
        if (zIsEmpty) {
            Log.w("VFX:COE_LOGGER", "onTriger defaultPassParam is null");
        } else {
            HashMap map = this.e;
            if (map != null) {
                Iterator it = map.entrySet().iterator();
                while (it.hasNext()) {
                    ((Animator) ((Map.Entry) it.next()).getValue()).stop();
                }
            }
            r0.a = false;
            r0.c.clear();
            Choreographer.getInstance().removeFrameCallback(r0.d);
        }
        ArrayList arrayList4 = new ArrayList();
        Layer layer = (Layer) F2.R(this.b.getLayers(), this.c);
        if (layer != null && (params = layer.getParams()) != null && (passParamsArr = params.get(stateKey)) != null) {
            Intrinsics.checkNotNullParameter(passParamsArr, "<this>");
            com.oplus.systemui.livealert.classic.origin.a iteratorFactory = new com.oplus.systemui.livealert.classic.origin.a(3, passParamsArr);
            Intrinsics.checkNotNullParameter(iteratorFactory, "iteratorFactory");
            C0358m c0358m = new C0358m((Iterator) iteratorFactory.invoke());
            while (((Iterator) c0358m.d).hasNext()) {
                Ec ec = (Ec) c0358m.next();
                UniformValue[] uniformPrams = ((PassParams) ec.b).getUniformPrams();
                int length3 = uniformPrams.length;
                int i5 = i4;
                while (i5 < length3) {
                    UniformValue target = uniformPrams[i5];
                    Map map2 = (Map) L6.d0(arrayList3, ec.a);
                    if (map2 == null || (param = (AbstractC0163f) map2.get(target.getName())) == null) {
                        arrayList = arrayList3;
                        i = i4;
                    } else {
                        Intrinsics.checkNotNullParameter(param, "param");
                        Intrinsics.checkNotNullParameter(target, "target");
                        Object[] values2 = target.getValues();
                        if (param instanceof Xh) {
                            if (values2.length != 0) {
                                Object obj5 = values2[i4];
                                if ((obj5 instanceof Number) && ((Number) ((Xh) param).c).floatValue() == ((Number) obj5).floatValue()) {
                                    arrayList = arrayList3;
                                    i = i4;
                                }
                            }
                            arrayList = arrayList3;
                            i = i4;
                            obj = param.c;
                            values = target.getValues();
                            if (obj instanceof Integer) {
                                obj4 = values[i];
                                if (obj4 instanceof Integer) {
                                    Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.Int");
                                    objValueOf = Integer.valueOf(((Integer) obj4).intValue() - ((Number) obj).intValue());
                                } else if (obj instanceof Float) {
                                    obj3 = values[i];
                                    if (obj3 instanceof Float) {
                                        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Float");
                                        objValueOf = Float.valueOf(((Float) obj3).floatValue() - ((Number) obj).floatValue());
                                    } else if (obj instanceof float[]) {
                                        arrayList2 = new ArrayList(values.length);
                                        length = values.length;
                                        i2 = i;
                                        while (i2 < length) {
                                            int i6 = i2;
                                            obj2 = values[i6];
                                            Object[] objArr = values;
                                            if (obj2 instanceof Integer) {
                                                fFloatValue = ((Number) obj2).intValue();
                                            } else {
                                                if (obj2 instanceof Float) {
                                                    throw new IllegalArgumentException("cannot convert");
                                                }
                                                fFloatValue = ((Number) obj2).floatValue();
                                            }
                                            arrayList2.add(Float.valueOf(fFloatValue));
                                            i2 = i6 + 1;
                                            values = objArr;
                                        }
                                        fArrQ0 = L6.q0(arrayList2);
                                        fArr = (float[]) obj;
                                        if (fArr.length != fArrQ0.length) {
                                            objValueOf = null;
                                        } else {
                                            length2 = fArr.length;
                                            fArr2 = new float[length2];
                                            for (i3 = i; i3 < length2; i3++) {
                                                fArr2[i3] = fArrQ0[i3] - fArr[i3];
                                            }
                                            objValueOf = fArr2;
                                        }
                                    } else {
                                        objValueOf = null;
                                    }
                                } else if (obj instanceof float[]) {
                                    arrayList2 = new ArrayList(values.length);
                                    length = values.length;
                                    i2 = i;
                                    while (i2 < length) {
                                        int i7 = i2;
                                        obj2 = values[i7];
                                        Object[] objArr2 = values;
                                        if (obj2 instanceof Integer) {
                                            fFloatValue = ((Number) obj2).intValue();
                                        } else {
                                            if (obj2 instanceof Float) {
                                                throw new IllegalArgumentException("cannot convert");
                                            }
                                            fFloatValue = ((Number) obj2).floatValue();
                                        }
                                        arrayList2.add(Float.valueOf(fFloatValue));
                                        i2 = i7 + 1;
                                        values = objArr2;
                                    }
                                    fArrQ0 = L6.q0(arrayList2);
                                    fArr = (float[]) obj;
                                    if (fArr.length != fArrQ0.length) {
                                        objValueOf = null;
                                    } else {
                                        length2 = fArr.length;
                                        fArr2 = new float[length2];
                                        while (i3 < length2) {
                                            fArr2[i3] = fArrQ0[i3] - fArr[i3];
                                        }
                                        objValueOf = fArr2;
                                    }
                                } else {
                                    objValueOf = null;
                                }
                            } else if (obj instanceof Float) {
                                obj3 = values[i];
                                if (obj3 instanceof Float) {
                                    Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Float");
                                    objValueOf = Float.valueOf(((Float) obj3).floatValue() - ((Number) obj).floatValue());
                                } else if (obj instanceof float[]) {
                                    arrayList2 = new ArrayList(values.length);
                                    length = values.length;
                                    i2 = i;
                                    while (i2 < length) {
                                        int i8 = i2;
                                        obj2 = values[i8];
                                        Object[] objArr3 = values;
                                        if (obj2 instanceof Integer) {
                                            fFloatValue = ((Number) obj2).intValue();
                                        } else {
                                            if (obj2 instanceof Float) {
                                                throw new IllegalArgumentException("cannot convert");
                                            }
                                            fFloatValue = ((Number) obj2).floatValue();
                                        }
                                        arrayList2.add(Float.valueOf(fFloatValue));
                                        i2 = i8 + 1;
                                        values = objArr3;
                                    }
                                    fArrQ0 = L6.q0(arrayList2);
                                    fArr = (float[]) obj;
                                    if (fArr.length != fArrQ0.length) {
                                        objValueOf = null;
                                    } else {
                                        length2 = fArr.length;
                                        fArr2 = new float[length2];
                                        while (i3 < length2) {
                                            fArr2[i3] = fArrQ0[i3] - fArr[i3];
                                        }
                                        objValueOf = fArr2;
                                    }
                                } else {
                                    objValueOf = null;
                                }
                            } else if (obj instanceof float[]) {
                                arrayList2 = new ArrayList(values.length);
                                length = values.length;
                                i2 = i;
                                while (i2 < length) {
                                    int i9 = i2;
                                    obj2 = values[i9];
                                    Object[] objArr4 = values;
                                    if (obj2 instanceof Integer) {
                                        fFloatValue = ((Number) obj2).intValue();
                                    } else {
                                        if (obj2 instanceof Float) {
                                            throw new IllegalArgumentException("cannot convert");
                                        }
                                        fFloatValue = ((Number) obj2).floatValue();
                                    }
                                    arrayList2.add(Float.valueOf(fFloatValue));
                                    i2 = i9 + 1;
                                    values = objArr4;
                                }
                                fArrQ0 = L6.q0(arrayList2);
                                fArr = (float[]) obj;
                                if (fArr.length != fArrQ0.length) {
                                    objValueOf = null;
                                } else {
                                    length2 = fArr.length;
                                    fArr2 = new float[length2];
                                    while (i3 < length2) {
                                        fArr2[i3] = fArrQ0[i3] - fArr[i3];
                                    }
                                    objValueOf = fArr2;
                                }
                            } else {
                                objValueOf = null;
                            }
                            if (objValueOf != null) {
                                Intrinsics.checkNotNull(param, "null cannot be cast to non-null type com.oplus.vfxsdk.common.parameter.AbsParameter<*>");
                                arrayList4.add(new C0080c(param, target, param.a(), (Serializable) objValueOf));
                            }
                        } else {
                            if (!(param instanceof Zh)) {
                                if (param instanceof Yh) {
                                    int length4 = values2.length;
                                    i = i4;
                                    float[] fArr3 = (float[]) ((Yh) param).c;
                                    arrayList = arrayList3;
                                    if (length4 == fArr3.length) {
                                        if (values2.length != 0 || fArr3.length != 0) {
                                            try {
                                                int length5 = values2.length;
                                                int i10 = i;
                                                while (true) {
                                                    if (i10 < length5) {
                                                        Object obj6 = values2[i10];
                                                        int i11 = length5;
                                                        if (!(obj6 instanceof Number)) {
                                                            throw new IllegalArgumentException("Unsupported type: " + Reflection.getOrCreateKotlinClass(obj6.getClass()).getSimpleName());
                                                        }
                                                        if (((float[]) ((Yh) param).c)[i10] == ((Number) obj6).floatValue()) {
                                                            i10++;
                                                            length5 = i11;
                                                        }
                                                    }
                                                }
                                            } catch (Exception e) {
                                                throw new IllegalArgumentException(com.heytap.log.a.B("Error converting target values: ", e.getMessage()), e);
                                            }
                                        }
                                    }
                                }
                                obj = param.c;
                                values = target.getValues();
                                if (obj instanceof Integer) {
                                    obj4 = values[i];
                                    if (obj4 instanceof Integer) {
                                        Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.Int");
                                        objValueOf = Integer.valueOf(((Integer) obj4).intValue() - ((Number) obj).intValue());
                                    } else if (obj instanceof Float) {
                                        obj3 = values[i];
                                        if (obj3 instanceof Float) {
                                            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Float");
                                            objValueOf = Float.valueOf(((Float) obj3).floatValue() - ((Number) obj).floatValue());
                                        } else if (obj instanceof float[]) {
                                            arrayList2 = new ArrayList(values.length);
                                            length = values.length;
                                            i2 = i;
                                            while (i2 < length) {
                                                int i12 = i2;
                                                obj2 = values[i12];
                                                Object[] objArr5 = values;
                                                if (obj2 instanceof Integer) {
                                                    fFloatValue = ((Number) obj2).intValue();
                                                } else {
                                                    if (obj2 instanceof Float) {
                                                        throw new IllegalArgumentException("cannot convert");
                                                    }
                                                    fFloatValue = ((Number) obj2).floatValue();
                                                }
                                                arrayList2.add(Float.valueOf(fFloatValue));
                                                i2 = i12 + 1;
                                                values = objArr5;
                                            }
                                            fArrQ0 = L6.q0(arrayList2);
                                            fArr = (float[]) obj;
                                            if (fArr.length != fArrQ0.length) {
                                                objValueOf = null;
                                            } else {
                                                length2 = fArr.length;
                                                fArr2 = new float[length2];
                                                while (i3 < length2) {
                                                    fArr2[i3] = fArrQ0[i3] - fArr[i3];
                                                }
                                                objValueOf = fArr2;
                                            }
                                        } else {
                                            objValueOf = null;
                                        }
                                    } else if (obj instanceof float[]) {
                                        arrayList2 = new ArrayList(values.length);
                                        length = values.length;
                                        i2 = i;
                                        while (i2 < length) {
                                            int i13 = i2;
                                            obj2 = values[i13];
                                            Object[] objArr6 = values;
                                            if (obj2 instanceof Integer) {
                                                fFloatValue = ((Number) obj2).intValue();
                                            } else {
                                                if (obj2 instanceof Float) {
                                                    throw new IllegalArgumentException("cannot convert");
                                                }
                                                fFloatValue = ((Number) obj2).floatValue();
                                            }
                                            arrayList2.add(Float.valueOf(fFloatValue));
                                            i2 = i13 + 1;
                                            values = objArr6;
                                        }
                                        fArrQ0 = L6.q0(arrayList2);
                                        fArr = (float[]) obj;
                                        if (fArr.length != fArrQ0.length) {
                                            objValueOf = null;
                                        } else {
                                            length2 = fArr.length;
                                            fArr2 = new float[length2];
                                            while (i3 < length2) {
                                                fArr2[i3] = fArrQ0[i3] - fArr[i3];
                                            }
                                            objValueOf = fArr2;
                                        }
                                    } else {
                                        objValueOf = null;
                                    }
                                } else if (obj instanceof Float) {
                                    obj3 = values[i];
                                    if (obj3 instanceof Float) {
                                        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Float");
                                        objValueOf = Float.valueOf(((Float) obj3).floatValue() - ((Number) obj).floatValue());
                                    } else if (obj instanceof float[]) {
                                        arrayList2 = new ArrayList(values.length);
                                        length = values.length;
                                        i2 = i;
                                        while (i2 < length) {
                                            int i14 = i2;
                                            obj2 = values[i14];
                                            Object[] objArr7 = values;
                                            if (obj2 instanceof Integer) {
                                                fFloatValue = ((Number) obj2).intValue();
                                            } else {
                                                if (obj2 instanceof Float) {
                                                    throw new IllegalArgumentException("cannot convert");
                                                }
                                                fFloatValue = ((Number) obj2).floatValue();
                                            }
                                            arrayList2.add(Float.valueOf(fFloatValue));
                                            i2 = i14 + 1;
                                            values = objArr7;
                                        }
                                        fArrQ0 = L6.q0(arrayList2);
                                        fArr = (float[]) obj;
                                        if (fArr.length != fArrQ0.length) {
                                            objValueOf = null;
                                        } else {
                                            length2 = fArr.length;
                                            fArr2 = new float[length2];
                                            while (i3 < length2) {
                                                fArr2[i3] = fArrQ0[i3] - fArr[i3];
                                            }
                                            objValueOf = fArr2;
                                        }
                                    } else {
                                        objValueOf = null;
                                    }
                                } else if (obj instanceof float[]) {
                                    arrayList2 = new ArrayList(values.length);
                                    length = values.length;
                                    i2 = i;
                                    while (i2 < length) {
                                        int i15 = i2;
                                        obj2 = values[i15];
                                        Object[] objArr8 = values;
                                        if (obj2 instanceof Integer) {
                                            fFloatValue = ((Number) obj2).intValue();
                                        } else {
                                            if (obj2 instanceof Float) {
                                                throw new IllegalArgumentException("cannot convert");
                                            }
                                            fFloatValue = ((Number) obj2).floatValue();
                                        }
                                        arrayList2.add(Float.valueOf(fFloatValue));
                                        i2 = i15 + 1;
                                        values = objArr8;
                                    }
                                    fArrQ0 = L6.q0(arrayList2);
                                    fArr = (float[]) obj;
                                    if (fArr.length != fArrQ0.length) {
                                        objValueOf = null;
                                    } else {
                                        length2 = fArr.length;
                                        fArr2 = new float[length2];
                                        while (i3 < length2) {
                                            fArr2[i3] = fArrQ0[i3] - fArr[i3];
                                        }
                                        objValueOf = fArr2;
                                    }
                                } else {
                                    objValueOf = null;
                                }
                                if (objValueOf != null) {
                                    Intrinsics.checkNotNull(param, "null cannot be cast to non-null type com.oplus.vfxsdk.common.parameter.AbsParameter<*>");
                                    arrayList4.add(new C0080c(param, target, param.a(), (Serializable) objValueOf));
                                }
                            } else if (values2.length != 0) {
                                Object obj7 = values2[i4];
                                if ((obj7 instanceof Number) && ((Number) ((Zh) param).c).intValue() == ((Number) obj7).intValue()) {
                                    arrayList = arrayList3;
                                    i = i4;
                                }
                            }
                            arrayList = arrayList3;
                            i = i4;
                            obj = param.c;
                            values = target.getValues();
                            if (obj instanceof Integer) {
                                obj4 = values[i];
                                if (obj4 instanceof Integer) {
                                    Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.Int");
                                    objValueOf = Integer.valueOf(((Integer) obj4).intValue() - ((Number) obj).intValue());
                                } else if (obj instanceof Float) {
                                    obj3 = values[i];
                                    if (obj3 instanceof Float) {
                                        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Float");
                                        objValueOf = Float.valueOf(((Float) obj3).floatValue() - ((Number) obj).floatValue());
                                    } else if (obj instanceof float[]) {
                                        arrayList2 = new ArrayList(values.length);
                                        length = values.length;
                                        i2 = i;
                                        while (i2 < length) {
                                            int i16 = i2;
                                            obj2 = values[i16];
                                            Object[] objArr9 = values;
                                            if (obj2 instanceof Integer) {
                                                fFloatValue = ((Number) obj2).intValue();
                                            } else {
                                                if (obj2 instanceof Float) {
                                                    throw new IllegalArgumentException("cannot convert");
                                                }
                                                fFloatValue = ((Number) obj2).floatValue();
                                            }
                                            arrayList2.add(Float.valueOf(fFloatValue));
                                            i2 = i16 + 1;
                                            values = objArr9;
                                        }
                                        fArrQ0 = L6.q0(arrayList2);
                                        fArr = (float[]) obj;
                                        if (fArr.length != fArrQ0.length) {
                                            objValueOf = null;
                                        } else {
                                            length2 = fArr.length;
                                            fArr2 = new float[length2];
                                            while (i3 < length2) {
                                                fArr2[i3] = fArrQ0[i3] - fArr[i3];
                                            }
                                            objValueOf = fArr2;
                                        }
                                    } else {
                                        objValueOf = null;
                                    }
                                } else if (obj instanceof float[]) {
                                    arrayList2 = new ArrayList(values.length);
                                    length = values.length;
                                    i2 = i;
                                    while (i2 < length) {
                                        int i17 = i2;
                                        obj2 = values[i17];
                                        Object[] objArr10 = values;
                                        if (obj2 instanceof Integer) {
                                            fFloatValue = ((Number) obj2).intValue();
                                        } else {
                                            if (obj2 instanceof Float) {
                                                throw new IllegalArgumentException("cannot convert");
                                            }
                                            fFloatValue = ((Number) obj2).floatValue();
                                        }
                                        arrayList2.add(Float.valueOf(fFloatValue));
                                        i2 = i17 + 1;
                                        values = objArr10;
                                    }
                                    fArrQ0 = L6.q0(arrayList2);
                                    fArr = (float[]) obj;
                                    if (fArr.length != fArrQ0.length) {
                                        objValueOf = null;
                                    } else {
                                        length2 = fArr.length;
                                        fArr2 = new float[length2];
                                        while (i3 < length2) {
                                            fArr2[i3] = fArrQ0[i3] - fArr[i3];
                                        }
                                        objValueOf = fArr2;
                                    }
                                } else {
                                    objValueOf = null;
                                }
                            } else if (obj instanceof Float) {
                                obj3 = values[i];
                                if (obj3 instanceof Float) {
                                    Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Float");
                                    objValueOf = Float.valueOf(((Float) obj3).floatValue() - ((Number) obj).floatValue());
                                } else if (obj instanceof float[]) {
                                    arrayList2 = new ArrayList(values.length);
                                    length = values.length;
                                    i2 = i;
                                    while (i2 < length) {
                                        int i18 = i2;
                                        obj2 = values[i18];
                                        Object[] objArr11 = values;
                                        if (obj2 instanceof Integer) {
                                            fFloatValue = ((Number) obj2).intValue();
                                        } else {
                                            if (obj2 instanceof Float) {
                                                throw new IllegalArgumentException("cannot convert");
                                            }
                                            fFloatValue = ((Number) obj2).floatValue();
                                        }
                                        arrayList2.add(Float.valueOf(fFloatValue));
                                        i2 = i18 + 1;
                                        values = objArr11;
                                    }
                                    fArrQ0 = L6.q0(arrayList2);
                                    fArr = (float[]) obj;
                                    if (fArr.length != fArrQ0.length) {
                                        objValueOf = null;
                                    } else {
                                        length2 = fArr.length;
                                        fArr2 = new float[length2];
                                        while (i3 < length2) {
                                            fArr2[i3] = fArrQ0[i3] - fArr[i3];
                                        }
                                        objValueOf = fArr2;
                                    }
                                } else {
                                    objValueOf = null;
                                }
                            } else if (obj instanceof float[]) {
                                arrayList2 = new ArrayList(values.length);
                                length = values.length;
                                i2 = i;
                                while (i2 < length) {
                                    int i19 = i2;
                                    obj2 = values[i19];
                                    Object[] objArr12 = values;
                                    if (obj2 instanceof Integer) {
                                        fFloatValue = ((Number) obj2).intValue();
                                    } else {
                                        if (obj2 instanceof Float) {
                                            throw new IllegalArgumentException("cannot convert");
                                        }
                                        fFloatValue = ((Number) obj2).floatValue();
                                    }
                                    arrayList2.add(Float.valueOf(fFloatValue));
                                    i2 = i19 + 1;
                                    values = objArr12;
                                }
                                fArrQ0 = L6.q0(arrayList2);
                                fArr = (float[]) obj;
                                if (fArr.length != fArrQ0.length) {
                                    objValueOf = null;
                                } else {
                                    length2 = fArr.length;
                                    fArr2 = new float[length2];
                                    while (i3 < length2) {
                                        fArr2[i3] = fArrQ0[i3] - fArr[i3];
                                    }
                                    objValueOf = fArr2;
                                }
                            } else {
                                objValueOf = null;
                            }
                            if (objValueOf != null) {
                                Intrinsics.checkNotNull(param, "null cannot be cast to non-null type com.oplus.vfxsdk.common.parameter.AbsParameter<*>");
                                arrayList4.add(new C0080c(param, target, param.a(), (Serializable) objValueOf));
                            }
                        }
                    }
                    i5++;
                    i4 = i;
                    arrayList3 = arrayList;
                }
            }
        }
        int i20 = i4;
        if (z) {
            int size = arrayList4.size();
            int i21 = i20;
            while (i21 < size) {
                Object obj8 = arrayList4.get(i21);
                i21++;
                C0080c c0080c = (C0080c) obj8;
                h(c0080c.a, c0080c.b.getValues());
            }
            if (function0 != null) {
                return;
            }
            return;
        }
        if (arrayList4.isEmpty()) {
            if (function0 != null) {
            }
            Log.w("VFX:AbsAnimator", "state:" + stateKey + " animParameters empty");
            return;
        }
        int size2 = arrayList4.size();
        int i22 = i20;
        while (i22 < size2) {
            Object obj9 = arrayList4.get(i22);
            i22++;
            C0080c c0080c2 = (C0080c) obj9;
            long duration = c0080c2.b.getDuration();
            AbstractC0163f abstractC0163f = c0080c2.a;
            UniformValue uniformValue = c0080c2.b;
            if (duration < 10) {
                h(abstractC0163f, uniformValue.getValues());
                c0080c2.e = true;
            } else {
                boolean zAreEqual = Intrinsics.areEqual(uniformValue.getIpol(), "bezier");
                Wh wh = abstractC0163f.a;
                if (zAreEqual) {
                    PathInterpolator pathInterpolator = new PathInterpolator(uniformValue.getBezier()[i20], uniformValue.getBezier()[1], uniformValue.getBezier()[2], uniformValue.getBezier()[3]);
                    Intrinsics.checkNotNullParameter(pathInterpolator, "<set-?>");
                    wh.c = pathInterpolator;
                } else if (Intrinsics.areEqual(uniformValue.getIpol(), "spring")) {
                    defpackage.a aVarO = AbstractC0423o8.o(uniformValue.getSpring()[i20], uniformValue.getSpring()[1], uniformValue.getSpring()[2]);
                    Intrinsics.checkNotNullParameter(aVarO, "<set-?>");
                    wh.c = aVarO;
                }
            }
        }
        C0135e listener = new C0135e(arrayList4, this, function0);
        r0.getClass();
        Intrinsics.checkNotNullParameter(listener, "listener");
        r0.c.add(listener);
        r0.a = true;
        r0.b = System.currentTimeMillis();
        Choreographer.getInstance().postFrameCallback(r0.d);
        Function0 function1 = this.j;
        if (function1 != null) {
        }
    }
}
