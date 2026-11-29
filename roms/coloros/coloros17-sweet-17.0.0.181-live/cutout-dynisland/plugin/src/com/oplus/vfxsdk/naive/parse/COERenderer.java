package com.oplus.vfxsdk.naive.parse;

import android.graphics.BitmapFactory;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import android.util.Base64;
import android.util.Log;
import android.view.animation.PathInterpolator;
import com.heytap.log.collect.auto.d;
import com.oplus.systemui.plugins.r8.AbstractC0163f;
import com.oplus.systemui.plugins.r8.AbstractC0510rc;
import com.oplus.systemui.plugins.r8.Ac;
import com.oplus.systemui.plugins.r8.C0142e6;
import com.oplus.systemui.plugins.r8.C0248i0;
import com.oplus.systemui.plugins.r8.C0358m;
import com.oplus.systemui.plugins.r8.C0555t1;
import com.oplus.systemui.plugins.r8.C0667x1;
import com.oplus.systemui.plugins.r8.C0704ya;
import com.oplus.systemui.plugins.r8.C3;
import com.oplus.systemui.plugins.r8.D0;
import com.oplus.systemui.plugins.r8.D3;
import com.oplus.systemui.plugins.r8.E3;
import com.oplus.systemui.plugins.r8.Ec;
import com.oplus.systemui.plugins.r8.F2;
import com.oplus.systemui.plugins.r8.Im;
import com.oplus.systemui.plugins.r8.InterfaceC0232hc;
import com.oplus.systemui.plugins.r8.InterfaceC0260ic;
import com.oplus.systemui.plugins.r8.InterfaceC0622vc;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.systemui.plugins.r8.P3;
import com.oplus.systemui.plugins.r8.RunnableC0725z3;
import com.oplus.systemui.plugins.r8.S0;
import com.oplus.systemui.plugins.r8.Vg;
import com.oplus.systemui.plugins.r8.Wg;
import com.oplus.systemui.plugins.r8.Wh;
import com.oplus.systemui.plugins.r8.Xh;
import com.oplus.systemui.plugins.r8.Yh;
import com.oplus.systemui.plugins.r8.Zh;
import com.oplus.vfxsdk.common.Anim;
import com.oplus.vfxsdk.common.AnimLine;
import com.oplus.vfxsdk.common.Animator;
import com.oplus.vfxsdk.common.AnimatorValue;
import com.oplus.vfxsdk.common.COEData;
import com.oplus.vfxsdk.common.COEParse;
import com.oplus.vfxsdk.common.Effect;
import com.oplus.vfxsdk.common.Layer;
import com.oplus.vfxsdk.common.PassParams;
import com.oplus.vfxsdk.common.PostProcessorData;
import com.oplus.vfxsdk.common.RendPass;
import com.oplus.vfxsdk.common.StatusAnim;
import com.oplus.vfxsdk.common.TransformData;
import com.oplus.vfxsdk.common.Uniform;
import com.oplus.vfxsdk.common.UniformType;
import com.oplus.vfxsdk.common.UniformValue;
import com.oplus.vfxsdk.common.a;
import com.oplus.vfxsdk.naive.coe.api.ICOEEngineListener;
import com.oplus.vfxsdk.naive.coe.engine.BaseRenderer;
import com.oplus.vfxsdk.naive.coe.engine.Material;
import com.oplus.vfxsdk.naive.coe.engine.NativeEngine;
import com.oplus.vfxsdk.naive.coe.engine.NativeRenderer;
import com.oplus.vfxsdk.naive.coe.engine.ParticleEffect;
import com.oplus.vfxsdk.naive.coe.engine.ParticleEmitter;
import com.oplus.vfxsdk.naive.coe.engine.Pass;
import com.oplus.vfxsdk.naive.coe.engine.PostProcessor;
import com.oplus.vfxsdk.naive.coe.engine.RenderTexture;
import com.oplus.vfxsdk.naive.coe.engine.TexCreateInfo;
import com.oplus.vfxsdk.naive.coe.engine.Texture;
import com.oplus.vfxsdk.naive.coe.engine.Transform;
import com.oplus.vfxsdk.naive.parse.COERenderer;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.function.BiConsumer;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes2.dex */
public final class COERenderer extends BaseRenderer {
    private final String TAG;
    private String[] animListenedList;
    private E3 animListener;
    private HashMap<String, D3> animTracker;
    private a animator;
    private final InterfaceC0622vc builtinUpdate;
    private final boolean cacheData;
    private final COEData coeData;
    private final float height;
    private final ArrayList<SystemUniform> iResolution;
    private final int layerIndex;
    private final float[] layout;
    private float layoutHeight;
    private float layoutWidth;
    private ICOEEngineListener renderListener;
    private final float[] rotation;
    private final HashMap<String, RenderTexture> rt;
    private final float[] scale;
    private final HashMap<String, StatusData[]> statusAnim;
    private final float width;

    public /* synthetic */ COERenderer(NativeEngine nativeEngine, float f, float f2, ICOEEngineListener iCOEEngineListener, COEData cOEData, int i, boolean z, InterfaceC0260ic interfaceC0260ic, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(nativeEngine, f, f2, (i2 & 8) != 0 ? null : iCOEEngineListener, cOEData, i, (i2 & 64) != 0 ? false : z, interfaceC0260ic);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$2(Function2 tmp0, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj, obj2);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0060  */
    /* JADX WARN: Code duplicated, block: B:33:0x008f  */
    /* JADX WARN: Code duplicated, block: B:75:0x0126  */
    /* JADX WARN: Code duplicated, block: B:95:0x015f  */
    private final float[] computeRelativeLayout(TransformData transformData) {
        float[] fArr;
        String str;
        String str2;
        float f;
        float fFloatValue;
        float fFloatValue2;
        float f2;
        Float[] layout = transformData.getLayout();
        Float[] margin = transformData.getMargin();
        int i = 4;
        if (margin != null) {
            Intrinsics.checkNotNullParameter(margin, "<this>");
            int length = margin.length;
            fArr = new float[length];
            for (int i2 = 0; i2 < length; i2++) {
                fArr[i2] = margin[i2].floatValue();
            }
        } else {
            fArr = new float[]{0.0f, 0.0f, 0.0f, 0.0f};
        }
        String halign = transformData.getHalign();
        if (halign == null) {
            str = "left";
        } else {
            int iHashCode = halign.hashCode();
            if (iHashCode != -1364013995) {
                if (iHashCode == 3317767) {
                    halign.equals("left");
                } else if (iHashCode == 108511772 && halign.equals("right")) {
                    str = "right";
                }
                str = "left";
            } else if (halign.equals("center")) {
                str = "center";
            } else {
                str = "left";
            }
        }
        String valign = transformData.getValign();
        if (valign == null) {
            str2 = "top";
        } else {
            int iHashCode2 = valign.hashCode();
            if (iHashCode2 != -1383228885) {
                if (iHashCode2 != -1364013995) {
                    if (iHashCode2 == 115029) {
                        valign.equals("top");
                    }
                } else if (valign.equals("center")) {
                    str2 = "center";
                }
                str2 = "top";
            } else if (valign.equals("bottom")) {
                str2 = "bottom";
            } else {
                str2 = "top";
            }
        }
        String positionType = transformData.getPositionType();
        if (positionType == null) {
            positionType = "static";
        }
        float f3 = this.layoutWidth;
        float f4 = this.layoutHeight;
        float fFloatValue3 = (layout.length >= 3 ? layout[2] : layout[0]).floatValue();
        float fFloatValue4 = (layout.length >= 4 ? layout[3] : layout[1]).floatValue();
        if (Intrinsics.areEqual(positionType, "static")) {
            fFloatValue2 = transformData.getLayout()[0].floatValue();
            fFloatValue = transformData.getLayout()[1].floatValue();
        } else {
            float f5 = fArr[0] + 0.0f;
            float f6 = fArr[1] + 0.0f;
            int iHashCode3 = str.hashCode();
            if (iHashCode3 != -1364013995) {
                if (iHashCode3 != 3317767) {
                    if (iHashCode3 == 108511772 && str.equals("right")) {
                        f = ((f3 + 0.0f) - fFloatValue3) - fArr[2];
                    } else {
                        f = f5;
                    }
                } else if (str.equals("left")) {
                    f = fArr[0] + 0.0f;
                } else {
                    f = f5;
                }
            } else if (str.equals("center")) {
                f = ((f3 - fFloatValue3) / 2.0f) + 0.0f;
            } else {
                f = f5;
            }
            int iHashCode4 = str2.hashCode();
            if (iHashCode4 != -1383228885) {
                if (iHashCode4 != -1364013995) {
                    if (iHashCode4 == 115029 && str2.equals("top")) {
                        f2 = fArr[1];
                        fFloatValue = f2 + 0.0f;
                    } else {
                        fFloatValue = f6;
                    }
                } else if (str2.equals("center")) {
                    f2 = (f4 - fFloatValue4) / 2.0f;
                    fFloatValue = f2 + 0.0f;
                } else {
                    fFloatValue = f6;
                }
            } else if (str2.equals("bottom")) {
                fFloatValue = ((f4 + 0.0f) - fFloatValue4) - fArr[3];
            } else {
                fFloatValue = f6;
            }
            fFloatValue2 = f;
            i = 4;
        }
        float[] fArr2 = new float[i];
        fArr2[0] = fFloatValue2;
        fArr2[1] = fFloatValue;
        fArr2[2] = fFloatValue3;
        fArr2[3] = fFloatValue4;
        return fArr2;
    }

    public static /* synthetic */ Texture createTexture$default(COERenderer cOERenderer, String str, TexCreateInfo.WrapMode wrapMode, boolean z, TexCreateInfo.FilterMode filterMode, TexCreateInfo.PixelFormat pixelFormat, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        boolean z2 = z;
        if ((i & 8) != 0) {
            filterMode = TexCreateInfo.FilterMode.NEAREST;
        }
        TexCreateInfo.FilterMode filterMode2 = filterMode;
        if ((i & 16) != 0) {
            pixelFormat = TexCreateInfo.PixelFormat.RGBA8Unorm;
        }
        return cOERenderer.createTexture(str, wrapMode, z2, filterMode2, pixelFormat);
    }

    private final void initParticle() {
        if (Intrinsics.areEqual(getLayer().getType(), "Particle")) {
            ParticleEmitter particleEmitter = new ParticleEmitter(getEngine(), getLayer().getRender()[0].getCs());
            NativeRenderer nativeRenderer = getNativeRenderer();
            if (nativeRenderer != null) {
                nativeRenderer.g(particleEmitter);
            }
            getLayer().getRender()[0].getUniforms();
            for (Map.Entry<String, Uniform> entry : getLayer().getRender()[0].getUniforms().entrySet()) {
                entry.getKey();
                updateUniformValue(entry.getValue(), 0);
            }
            Effect[] effects = getLayer().getRender()[0].getEffects();
            if (effects != null) {
                for (Effect effect : effects) {
                    ParticleEffect particleEffect = new ParticleEffect(getEngine(), effect.getCs());
                    NativeRenderer nativeRenderer2 = getNativeRenderer();
                    if (nativeRenderer2 != null) {
                        nativeRenderer2.b(particleEffect);
                    }
                    Iterator<Map.Entry<String, Uniform>> it = effect.getUniforms().entrySet().iterator();
                    while (it.hasNext()) {
                        updateUniformValue(it.next().getValue(), 0);
                    }
                }
            }
        }
    }

    private final void initPostProcessor() {
        PostProcessorData[] postProcessor;
        PostProcessorData[] postProcessor2;
        Layer layer = (Layer) F2.R(this.coeData.getLayers(), this.layerIndex);
        if ((layer != null ? layer.getPostProcessor() : null) != null) {
            Layer layer2 = (Layer) F2.R(this.coeData.getLayers(), this.layerIndex);
            if (layer2 == null || (postProcessor2 = layer2.getPostProcessor()) == null || postProcessor2.length != 0) {
                getNativeRenderer().h(new PostProcessor(getEngine()));
                Layer layer3 = (Layer) F2.R(this.coeData.getLayers(), this.layerIndex);
                if (layer3 == null || (postProcessor = layer3.getPostProcessor()) == null) {
                    return;
                }
                for (PostProcessorData postProcessorData : postProcessor) {
                    int iIntValue = 0;
                    int iIntValue2 = 0;
                    for (Map.Entry<String, Uniform> entry : postProcessorData.getProperties().entrySet()) {
                        String key = entry.getKey();
                        Uniform value = entry.getValue();
                        updateUniformValue(value, 0);
                        if (Intrinsics.areEqual(key, "batchEnabled")) {
                            Object value2 = value.getValue();
                            Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type kotlin.Int");
                            iIntValue = ((Integer) value2).intValue();
                        }
                        if (Intrinsics.areEqual(key, "standalone")) {
                            Object value3 = value.getValue();
                            Intrinsics.checkNotNull(value3, "null cannot be cast to non-null type kotlin.Int");
                            iIntValue2 = ((Integer) value3).intValue();
                        }
                    }
                    PostProcessor postProcessor3 = getNativeRenderer().d;
                    if (postProcessor3 != null) {
                        postProcessor3.b(iIntValue != 0);
                    }
                    PostProcessor postProcessor4 = getNativeRenderer().d;
                    if (postProcessor4 != null) {
                        postProcessor4.c(iIntValue2 != 0);
                    }
                    PostProcessor postProcessor5 = getNativeRenderer().d;
                    if (postProcessor5 != null) {
                        postProcessor5.a(postProcessorData.getId(), getMaterial());
                    }
                }
            }
        }
    }

    private final void initRenderPass() {
        StatusData statusData;
        int i = 1;
        Trace.beginSection("loadGLResources");
        System.currentTimeMillis();
        getNativeRenderer().d(getLayer().getEnable());
        RendPass[] render = getLayer().getRender();
        int length = render.length;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < length) {
            RendPass rendPass = render[i3];
            int i5 = i4 + 1;
            Pass pass = new Pass(getEngine(), rendPass.getVs(), rendPass.getFs(), rendPass.getOrder());
            if (i4 == getLayer().getRender().length - i) {
                pass.c(getLayer().getEnableBlend());
                pass.setBlendSrcFactor(getLayer().getBlendSfactor());
                pass.setBlendDstFactor(getLayer().getBlendDfactor());
                pass.b(getLayer().getBlendSfactorAlpha());
                pass.a(getLayer().getBlendDfactorAlpha());
            }
            int iAddPass = addPass(pass);
            Set<String> setKeySet = rendPass.getUniforms().keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            Iterator<T> it = setKeySet.iterator();
            while (it.hasNext()) {
                Uniform uniform = rendPass.getUniforms().get((String) it.next());
                if (uniform != null) {
                    Intrinsics.checkNotNull(uniform);
                    updateUniformValue(uniform, iAddPass);
                }
            }
            Vg vg = new Vg(5, pass);
            StatusAnim[] status = rendPass.getStatus();
            if (status != null) {
                int length2 = status.length;
                int i6 = i2;
                while (i6 < length2) {
                    StatusAnim statusAnim = status[i6];
                    int length3 = statusAnim.getAnims().length;
                    StatusData[] statusDataArr = new StatusData[length3];
                    int i7 = i2;
                    while (i7 < length3) {
                        Anim anim = statusAnim.getAnims()[i7];
                        int i8 = i;
                        RendPass[] rendPassArr = render;
                        int i9 = length;
                        int i10 = i3;
                        PathInterpolator pathInterpolator = new PathInterpolator(anim.getBezier()[i2].floatValue(), anim.getBezier()[i8].floatValue(), anim.getBezier()[2].floatValue(), anim.getBezier()[3].floatValue());
                        if (Intrinsics.areEqual(anim.getType(), "Int")) {
                            String uniformName = anim.getUniformName();
                            Object value = anim.getValue();
                            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.Int");
                            statusData = new StatusData(anim.getValue(), new Zh(new Wh(uniformName, (Integer) value, pathInterpolator, anim.getDuration()), vg));
                        } else {
                            String uniformName2 = anim.getUniformName();
                            Object value2 = anim.getValue();
                            Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type kotlin.Float");
                            statusData = new StatusData(anim.getValue(), new Xh(new Wh(uniformName2, (Float) value2, pathInterpolator, anim.getDuration()), vg));
                        }
                        statusDataArr[i7] = statusData;
                        i7++;
                        i = i8;
                        render = rendPassArr;
                        length = i9;
                        i3 = i10;
                        i2 = 0;
                    }
                    this.statusAnim.put(statusAnim.getName(), statusDataArr);
                    i6++;
                    i = i;
                    render = render;
                    i2 = 0;
                }
            }
            i3++;
            i4 = i5;
            i = i;
            render = render;
            length = length;
            i2 = 0;
        }
        d dVar = Im.a;
        if (AbstractC0510rc.l(this.coeData.getName()) != null) {
            System.currentTimeMillis();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final void initTransform() {
        String str;
        String str2;
        String str3;
        String str4;
        TransformData transform = getLayer().getTransform();
        if (transform != null) {
            float[] fArrComputeRelativeLayout = computeRelativeLayout(transform);
            String[] layout_expr = transform.getLayout_expr();
            if (layout_expr == null || layout_expr.length == 0) {
                float[] fArr = this.layout;
                fArr[0] = fArrComputeRelativeLayout[0];
                fArr[1] = fArrComputeRelativeLayout[1];
                fArr[2] = fArrComputeRelativeLayout[2];
                fArr[3] = fArrComputeRelativeLayout[3];
            } else {
                float[] fArr2 = this.layout;
                String[] layout_expr2 = transform.getLayout_expr();
                String str5 = "";
                if (layout_expr2 == null || (str = (String) F2.R(layout_expr2, 0)) == null) {
                    str = "";
                }
                fArr2[0] = layoutExpr(str, fArrComputeRelativeLayout[0]);
                float[] fArr3 = this.layout;
                String[] layout_expr3 = transform.getLayout_expr();
                if (layout_expr3 == null || (str2 = (String) F2.R(layout_expr3, 1)) == null) {
                    str2 = "";
                }
                fArr3[1] = layoutExpr(str2, fArrComputeRelativeLayout[1]);
                float[] fArr4 = this.layout;
                String[] layout_expr4 = transform.getLayout_expr();
                if (layout_expr4 == null || (str3 = (String) F2.R(layout_expr4, 2)) == null) {
                    str3 = "";
                }
                fArr4[2] = layoutExpr(str3, fArrComputeRelativeLayout[2]);
                float[] fArr5 = this.layout;
                String[] layout_expr5 = transform.getLayout_expr();
                if (layout_expr5 != null && (str4 = (String) F2.R(layout_expr5, 3)) != null) {
                    str5 = str4;
                }
                fArr5[3] = layoutExpr(str5, fArrComputeRelativeLayout[3]);
            }
            this.scale[0] = transform.getScale()[0].floatValue();
            this.scale[1] = transform.getScale()[1].floatValue();
            this.scale[2] = transform.getScale()[2].floatValue();
            this.rotation[0] = transform.getRotate()[0].floatValue();
            this.rotation[1] = transform.getRotate()[1].floatValue();
            this.rotation[2] = transform.getRotate()[2].floatValue();
            a animator = getAnimator();
            Intrinsics.checkNotNull(animator, "null cannot be cast to non-null type com.oplus.vfxsdk.common.AnimatorNative");
            for (Map.Entry entry : ((S0) animator).m.entrySet()) {
                String str6 = (String) entry.getKey();
                C0142e6 c0142e6 = (C0142e6) entry.getValue();
                switch (str6.hashCode()) {
                    case -192516410:
                        if (str6.equals("builtin_layout")) {
                            float[] fArr6 = this.layout;
                            float[] values = {fArr6[2], fArr6[3]};
                            c0142e6.getClass();
                            Intrinsics.checkNotNullParameter(values, "values");
                            c0142e6.c = values;
                        }
                        break;
                    case -7974665:
                        if (str6.equals("builtin_rotate")) {
                            float[] fArr7 = this.rotation;
                            float[] values2 = {fArr7[0], fArr7[1]};
                            c0142e6.getClass();
                            Intrinsics.checkNotNullParameter(values2, "values");
                            c0142e6.c = values2;
                        }
                        break;
                    case 554480174:
                        if (str6.equals("builtin_scale")) {
                            float[] fArr8 = this.scale;
                            float[] values3 = {fArr8[0], fArr8[1]};
                            c0142e6.getClass();
                            Intrinsics.checkNotNullParameter(values3, "values");
                            c0142e6.c = values3;
                        }
                        break;
                    case 952338482:
                        if (str6.equals("builtin_translate")) {
                            float[] fArr9 = this.layout;
                            float[] values4 = {fArr9[0], fArr9[1]};
                            c0142e6.getClass();
                            Intrinsics.checkNotNullParameter(values4, "values");
                            c0142e6.c = values4;
                        }
                        break;
                }
            }
        }
        updateTransform();
    }

    private final float layoutExpr(String str, float f) {
        return str.length() > 0 ? this.coeData.getExpressions().a(str, f).floatValue() : f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onAnimEnd$lambda$10(COERenderer this$0, String key) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(key, "$key");
        this$0.getClass();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onAnimStart$lambda$6(COERenderer this$0, String key) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(key, "$key");
        this$0.getClass();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onAnimUpdate$lambda$7(COERenderer this$0, String key, double d, float[] values) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(key, "$key");
        Intrinsics.checkNotNullParameter(values, "$values");
        this$0.getClass();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateTransform() {
        float[] fArr = this.layout;
        float f = fArr[2];
        float[] fArr2 = this.scale;
        float f2 = fArr2[0] * f;
        float f3 = this.layoutWidth;
        float f4 = f2 / f3;
        float f5 = fArr[3];
        float f6 = fArr2[1] * f5;
        float f7 = this.layoutHeight;
        float f8 = f6 / f7;
        float[] fArr3 = this.rotation;
        float f9 = fArr3[0];
        float f10 = fArr3[1];
        float f11 = fArr3[2];
        float f12 = ((((f * 0.5f) + fArr[0]) * 2.0f) / f3) - 1.0f;
        float f13 = ((((f7 - fArr[1]) - (f5 * 0.5f)) * 2.0f) / f7) - 1.0f;
        Transform transform = getNativeRenderer().c;
        if (transform != null) {
            transform.c(f4, f8);
        }
        Transform transform2 = getNativeRenderer().c;
        if (transform2 != null) {
            transform2.a(f9, f10, f11);
        }
        Transform transform3 = getNativeRenderer().c;
        if (transform3 != null) {
            transform3.b(f12, f13);
        }
    }

    private final void updateUniformValue(Uniform uniform, int i) {
        TexCreateInfo.WrapMode wrapMode;
        TexCreateInfo.PixelFormat pixelFormat;
        Texture textureCreateTexture;
        ArrayList arrayList;
        ArrayList arrayList2;
        Material material = getMaterial();
        if (material == null) {
            return;
        }
        if (Intrinsics.areEqual(uniform.getName(), "iResolution")) {
            material.f(uniform.getName(), Float.valueOf(this.width), Float.valueOf(this.height));
            this.iResolution.add(new SystemUniform(i, uniform));
            return;
        }
        if (uniform.getType() == UniformType.i) {
            RenderTexture renderTexture = this.rt.get(uniform.getName());
            if (renderTexture != null) {
                material.f(uniform.getName(), renderTexture);
                return;
            }
            return;
        }
        if (uniform.getType() == UniformType.j) {
            RenderTexture renderTexture2 = new RenderTexture(getEngine(), uniform.getWidth(), uniform.getHeight());
            Intrinsics.checkNotNullParameter(renderTexture2, "renderTexture");
            Pass passD = material.d(i);
            if (passD != null) {
                passD.d(renderTexture2);
            }
            this.rt.put(uniform.getName(), renderTexture2);
            return;
        }
        if (uniform.getType() != UniformType.k) {
            if (uniform.getType() == UniformType.e || uniform.getType() == UniformType.d) {
                material.f(uniform.getName(), Float.valueOf(uniform.getX()), Float.valueOf(uniform.getY()), Float.valueOf(uniform.getZ()), Float.valueOf(uniform.getW()));
                return;
            }
            if (uniform.getType() == UniformType.c) {
                material.f(uniform.getName(), Float.valueOf(uniform.getX()), Float.valueOf(uniform.getY()), Float.valueOf(uniform.getZ()));
                return;
            }
            if (uniform.getType() == UniformType.b) {
                material.f(uniform.getName(), Float.valueOf(uniform.getX()), Float.valueOf(uniform.getY()));
                return;
            }
            if (uniform.getType() == UniformType.g) {
                material.f(uniform.getName(), uniform.getValue());
                return;
            }
            if (uniform.getType() == UniformType.h) {
                material.f(uniform.getName(), uniform.getValue());
                return;
            } else if (uniform.getType() == UniformType.f) {
                material.f(uniform.getName(), uniform.getValue());
                return;
            } else {
                if (uniform.getType() == UniformType.l) {
                    material.f(uniform.getName(), uniform.getValue());
                    return;
                }
                return;
            }
        }
        if (uniform.getValue() != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Integer wrapMode2 = uniform.getWrapMode();
            if (wrapMode2 != null && wrapMode2.intValue() == 10497) {
                wrapMode = TexCreateInfo.WrapMode.REPEAT;
            } else if (wrapMode2 != null && wrapMode2.intValue() == 33648) {
                wrapMode = TexCreateInfo.WrapMode.MIRROR;
            } else if (wrapMode2 != null && wrapMode2.intValue() == 33071) {
                wrapMode = TexCreateInfo.WrapMode.CLAMP;
            } else {
                wrapMode = (wrapMode2 != null && wrapMode2.intValue() == 33069) ? TexCreateInfo.WrapMode.BORDER : TexCreateInfo.WrapMode.REPEAT;
            }
            TexCreateInfo.WrapMode wrapMode3 = wrapMode;
            Integer filterMode = uniform.getFilterMode();
            TexCreateInfo.FilterMode filterMode2 = ((filterMode != null && filterMode.intValue() == 9728) || filterMode == null || filterMode.intValue() != 9729) ? TexCreateInfo.FilterMode.NEAREST : TexCreateInfo.FilterMode.LINEAR;
            TexCreateInfo.FilterMode filterMode3 = filterMode2;
            Integer colorMode = uniform.getColorMode();
            if (colorMode != null && colorMode.intValue() == 32856) {
                pixelFormat = TexCreateInfo.PixelFormat.RGBA8Unorm;
            } else if (colorMode != null && colorMode.intValue() == 34842) {
                pixelFormat = TexCreateInfo.PixelFormat.RGBA16SFloat;
            } else {
                pixelFormat = (colorMode != null && colorMode.intValue() == 34836) ? TexCreateInfo.PixelFormat.RGBA32SFloat : TexCreateInfo.PixelFormat.RGBA8Unorm;
            }
            TexCreateInfo.PixelFormat pixelFormat2 = pixelFormat;
            Log.i(this.TAG, "colorMode " + pixelFormat2);
            if (uniform.getValue() instanceof String) {
                String name = uniform.getName();
                Object value = uniform.getValue();
                Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.String");
                material.f(name, createTexture((String) value, wrapMode3, uniform.getFlip(), filterMode3, pixelFormat2));
                d dVar = Im.a;
                C0704ya c0704yaL = AbstractC0510rc.l(this.coeData.getName());
                if (c0704yaL == null || (arrayList2 = c0704yaL.a) == null) {
                    return;
                }
                arrayList2.add(new Ac(-1, (int) (System.currentTimeMillis() - jCurrentTimeMillis), uniform.getName(), uniform.getMediaType()));
                return;
            }
            if (!(uniform.getValue() instanceof ByteBuffer)) {
                Log.e(this.TAG, "texture parse error uniformName:" + uniform.getName());
                return;
            }
            if (this.coeData.getCV() == 1) {
                Object value2 = uniform.getValue();
                Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type java.nio.ByteBuffer");
                byte[] bArrArray = ((ByteBuffer) value2).array();
                Intrinsics.checkNotNullExpressionValue(bArrArray, "array(...)");
                textureCreateTexture = createTexture(new String(bArrArray, Charsets.UTF_8), wrapMode3, uniform.getFlip(), filterMode3, pixelFormat2);
            } else {
                Object value3 = uniform.getValue();
                Intrinsics.checkNotNull(value3, "null cannot be cast to non-null type java.nio.ByteBuffer");
                textureCreateTexture = createTexture((ByteBuffer) value3, wrapMode3, uniform.getFlip(), uniform.getMediaType(), filterMode3, pixelFormat2);
            }
            d dVar2 = Im.a;
            C0704ya c0704yaL2 = AbstractC0510rc.l(this.coeData.getName());
            if (c0704yaL2 != null && (arrayList = c0704yaL2.a) != null) {
                String name2 = uniform.getName();
                Object value4 = uniform.getValue();
                Intrinsics.checkNotNull(value4, "null cannot be cast to non-null type java.nio.ByteBuffer");
                arrayList.add(new Ac(((ByteBuffer) value4).capacity(), (int) (System.currentTimeMillis() - jCurrentTimeMillis), name2, uniform.getMediaType()));
            }
            material.f(uniform.getName(), textureCreateTexture);
        }
    }

    public final Texture createTexture(String base64, TexCreateInfo.WrapMode wrapMode, boolean z, TexCreateInfo.FilterMode filterMode, TexCreateInfo.PixelFormat colorMode) {
        Collection collectionO0;
        Intrinsics.checkNotNullParameter(base64, "base64");
        Intrinsics.checkNotNullParameter(wrapMode, "wrapMode");
        Intrinsics.checkNotNullParameter(filterMode, "filterMode");
        Intrinsics.checkNotNullParameter(colorMode, "colorMode");
        List<String> listSplit = new Regex(",").split(base64, 0);
        if (listSplit.isEmpty()) {
            collectionO0 = EmptyList.b;
        } else {
            ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
            while (listIterator.hasPrevious()) {
                if (listIterator.previous().length() != 0) {
                    collectionO0 = L6.o0(listSplit, listIterator.nextIndex() + 1);
                }
            }
            collectionO0 = EmptyList.b;
        }
        byte[] bArrDecode = Base64.decode(((String[]) collectionO0.toArray(new String[0]))[1], 0);
        Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
        int length = bArrDecode.length;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inPremultiplied = false;
        Unit unit = Unit.a;
        TexCreateInfo texCreateInfo = new TexCreateInfo(BitmapFactory.decodeByteArray(bArrDecode, 0, length, options));
        texCreateInfo.setWrapMode(wrapMode);
        texCreateInfo.setFilterMode(filterMode);
        texCreateInfo.setFlipY(z);
        texCreateInfo.setPixelFormat(colorMode);
        return new Texture(getEngine(), texCreateInfo);
    }

    public final void forceReset(String stateKey) {
        HashMap<String, PassParams[]> params;
        PassParams[] passParamsArr;
        float fFloatValue;
        Intrinsics.checkNotNullParameter(stateKey, "stateKey");
        a animator = getAnimator();
        if ((animator != null ? animator.h : null) == null || (params = getLayer().getParams()) == null || (passParamsArr = params.get(stateKey)) == null) {
            return;
        }
        Intrinsics.checkNotNullParameter(passParamsArr, "<this>");
        com.oplus.systemui.livealert.classic.origin.a iteratorFactory = new com.oplus.systemui.livealert.classic.origin.a(3, passParamsArr);
        Intrinsics.checkNotNullParameter(iteratorFactory, "iteratorFactory");
        C0358m c0358m = new C0358m((Iterator) iteratorFactory.invoke());
        while (((Iterator) c0358m.d).hasNext()) {
            Ec ec = (Ec) c0358m.next();
            int i = ec.a;
            for (UniformValue uniformValue : ((PassParams) ec.b).getUniformPrams()) {
                a animator2 = getAnimator();
                ArrayList arrayList = animator2 != null ? animator2.h : null;
                Intrinsics.checkNotNull(arrayList);
                AbstractC0163f abstractC0163f = (AbstractC0163f) ((Map) arrayList.get(i)).get(uniformValue.getName());
                if (abstractC0163f instanceof Xh) {
                    Object obj = uniformValue.getValues()[0];
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Float");
                    ((Xh) abstractC0163f).b((Float) obj);
                } else if (abstractC0163f instanceof Zh) {
                    Object obj2 = uniformValue.getValues()[0];
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
                    ((Zh) abstractC0163f).b((Integer) obj2);
                } else if (abstractC0163f instanceof Yh) {
                    Yh yh = (Yh) abstractC0163f;
                    Object[] values = uniformValue.getValues();
                    ArrayList arrayList2 = new ArrayList(values.length);
                    for (Object obj3 : values) {
                        if (obj3 instanceof Integer) {
                            fFloatValue = ((Number) obj3).intValue();
                        } else {
                            if (!(obj3 instanceof Float)) {
                                throw new IllegalArgumentException("cannot convert");
                            }
                            fFloatValue = ((Number) obj3).floatValue();
                        }
                        arrayList2.add(Float.valueOf(fFloatValue));
                    }
                    yh.b(L6.q0(arrayList2));
                }
            }
        }
    }

    @Override // com.oplus.vfxsdk.naive.coe.engine.BaseRenderer
    public List<String> getAllTrigerState() {
        Set<String> setKeySet;
        HashMap<String, PassParams[]> params = getLayer().getParams();
        if (params == null || (setKeySet = params.keySet()) == null) {
            return null;
        }
        return L6.r0(setKeySet);
    }

    @Override // com.oplus.vfxsdk.naive.coe.engine.BaseRenderer, com.oplus.vfxsdk.common.d
    public a getAnimator() {
        return this.animator;
    }

    public final InterfaceC0622vc getBuiltinUpdate() {
        return this.builtinUpdate;
    }

    public final boolean getCacheData() {
        return this.cacheData;
    }

    public final COEData getCoeData() {
        return this.coeData;
    }

    public final float getHeight() {
        return this.height;
    }

    @Override // com.oplus.vfxsdk.naive.coe.engine.BaseRenderer, com.oplus.vfxsdk.naive.coe.engine.NativeCallback
    public int getID() {
        return this.layerIndex;
    }

    public final ArrayList<SystemUniform> getIResolution() {
        return this.iResolution;
    }

    public final int getLayerIndex() {
        return this.layerIndex;
    }

    public final ICOEEngineListener getRenderListener() {
        return null;
    }

    public final HashMap<String, RenderTexture> getRt() {
        return this.rt;
    }

    public final HashMap<String, StatusData[]> getStatusAnim() {
        return this.statusAnim;
    }

    public final String getTAG() {
        return this.TAG;
    }

    public final float getWidth() {
        return this.width;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x005b  */
    @Override // com.oplus.vfxsdk.naive.coe.engine.BaseRenderer, com.oplus.vfxsdk.naive.coe.engine.NativeCallback
    public void onAnimEnd(String key) {
        String str;
        Intrinsics.checkNotNullParameter(key, "key");
        D3 d3 = this.animTracker.get(key);
        if (d3 != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            d3.b = jCurrentTimeMillis;
            d3.c = jCurrentTimeMillis - d3.a;
            d dVar = Im.a;
            C0704ya c0704yaL = AbstractC0510rc.l(this.coeData.getName());
            if (c0704yaL != null) {
                D3 d4 = this.animTracker.get(key);
                Intrinsics.checkNotNull(d4);
                long j = d4.a;
                D3 d5 = this.animTracker.get(key);
                Intrinsics.checkNotNull(d5);
                long j2 = d5.b;
                D3 d6 = this.animTracker.get(key);
                Intrinsics.checkNotNull(d6);
                long j3 = d6.c;
                str = key;
                c0704yaL.b.add(new D0(j, j2, str, j3));
            } else {
                str = key;
            }
        } else {
            str = key;
        }
        new Handler(Looper.getMainLooper()).post(new RunnableC0725z3(this, str, 1));
    }

    @Override // com.oplus.vfxsdk.naive.coe.engine.BaseRenderer, com.oplus.vfxsdk.naive.coe.engine.NativeCallback
    public void onAnimStart(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        HashMap<String, D3> map = this.animTracker;
        D3 d3 = new D3();
        d3.a = System.currentTimeMillis();
        map.put(key, d3);
        new Handler(Looper.getMainLooper()).post(new RunnableC0725z3(this, key, 0));
    }

    @Override // com.oplus.vfxsdk.naive.coe.engine.BaseRenderer, com.oplus.vfxsdk.naive.coe.engine.NativeCallback
    public void onAnimUpdate(final String key, final double d, final float... values) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(values, "values");
        super.onAnimUpdate(key, d, Arrays.copyOf(values, values.length));
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.oplus.systemui.plugins.r8.B3
            @Override // java.lang.Runnable
            public final void run() {
                COERenderer.onAnimUpdate$lambda$7(this.b, key, d, values);
            }
        });
    }

    @Override // com.oplus.vfxsdk.naive.coe.engine.BaseRenderer
    public void onDestroy() {
        synchronized (this) {
            try {
                Log.d("VFX:COE_LOGGER", this.TAG + "=>coeRenderer onDestroy");
                super.onDestroy();
                a animator = getAnimator();
                if (animator != null) {
                    animator.h.clear();
                    animator.e.clear();
                    animator.f.clear();
                }
                if (!this.cacheData) {
                    getLayer().setParams(null);
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.oplus.vfxsdk.naive.coe.engine.BaseRenderer
    public void onLayoutChange() {
        initTransform();
    }

    @Override // com.oplus.vfxsdk.naive.coe.engine.NativeCallback
    public void onRenderQuit() {
        super.onRenderQuit();
        Log.d("VFX:COE_LOGGER", this.TAG + "=>onRenderQuit");
    }

    @Override // com.oplus.vfxsdk.naive.coe.engine.NativeCallback
    public void onRenderStart() {
        super.onRenderStart();
        Log.d("VFX:COE_LOGGER", this.TAG + "=>onRenderStart");
    }

    @Override // com.oplus.vfxsdk.naive.coe.engine.BaseRenderer
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        ArrayList<SystemUniform> arrayList = this.iResolution;
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            SystemUniform systemUniform = arrayList.get(i5);
            i5++;
            SystemUniform systemUniform2 = systemUniform;
            Material material = getMaterial();
            if (material != null) {
                systemUniform2.getPassIndex();
                material.f(systemUniform2.getUniform().getName(), Float.valueOf(i), Float.valueOf(i2));
            }
        }
    }

    @Override // com.oplus.vfxsdk.naive.coe.engine.BaseRenderer
    public void onSurfaceChange(float f, float f2) {
        if (f <= 0.0f || f2 <= 0.0f) {
            return;
        }
        this.layoutWidth = f;
        this.layoutHeight = f2;
    }

    @Override // com.oplus.vfxsdk.naive.coe.engine.BaseRenderer
    public void onTriger(final String stateKey, boolean z, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(stateKey, "stateKey");
        synchronized (this) {
            super.setAnimatorStartCb(new Function0<Unit>() { // from class: com.oplus.vfxsdk.naive.parse.COERenderer$onTriger$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Unit invoke() {
                    this.this$0.getEngine().onAnimStart(this.this$0.getLayerIndex(), stateKey);
                    return Unit.a;
                }
            });
            super.setAnimatorEndCb(new Function0<Unit>() { // from class: com.oplus.vfxsdk.naive.parse.COERenderer$onTriger$1$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Unit invoke() {
                    this.this$0.getEngine().onAnimEnd(this.this$0.getLayerIndex(), stateKey);
                    return Unit.a;
                }
            });
            super.onTriger(stateKey, z, function0);
            Unit unit = Unit.a;
        }
    }

    public final void setAnimListenedList(String[] list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.animListenedList = list;
        getEngine().setAnimListenedList(list);
    }

    public final void setAnimListener(E3 e3) {
    }

    @Override // com.oplus.vfxsdk.naive.coe.engine.BaseRenderer
    public void setAnimator(a aVar) {
        this.animator = aVar;
    }

    public final void setRenderListener(ICOEEngineListener iCOEEngineListener) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public COERenderer(final NativeEngine engine, float f, float f2, ICOEEngineListener iCOEEngineListener, COEData coeData, int i, boolean z, InterfaceC0260ic iLinkProxy) {
        Animator animator;
        int i2;
        HashMap map;
        HashMap map2;
        super(engine, i);
        int i3 = 1;
        Intrinsics.checkNotNullParameter(engine, "engine");
        Intrinsics.checkNotNullParameter(coeData, "coeData");
        Intrinsics.checkNotNullParameter(iLinkProxy, "linkProxy");
        this.width = f;
        this.height = f2;
        this.coeData = coeData;
        this.layerIndex = i;
        this.cacheData = z;
        this.TAG = "VFX:COERenderer";
        this.statusAnim = new HashMap<>();
        this.rt = new HashMap<>();
        this.iResolution = new ArrayList<>();
        this.layoutWidth = 1080.0f;
        this.layoutHeight = 2400.0f;
        this.layout = new float[]{0.0f, 0.0f, 1080.0f, 2400.0f};
        int i4 = 3;
        float[] fArr = new float[3];
        int i5 = 0;
        for (int i6 = 0; i6 < 3; i6++) {
            fArr[i6] = 1.0f;
        }
        this.scale = fArr;
        float[] fArr2 = new float[3];
        for (int i7 = 0; i7 < 3; i7++) {
            fArr2[i7] = 0.0f;
        }
        this.rotation = fArr2;
        this.animator = new S0(this.coeData, this.layerIndex);
        this.builtinUpdate = new Wg(i4, this);
        setLayer(this.coeData.getLayers()[this.layerIndex]);
        initRenderPass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        a animator2 = getAnimator();
        if (animator2 != null) {
            animator2.e();
        }
        a animator3 = getAnimator();
        if (animator3 != null && (map2 = animator3.f) != null) {
            for (Map.Entry entry : map2.entrySet()) {
                int iIntValue = ((Number) entry.getKey()).intValue();
                for (Map.Entry entry2 : ((HashMap) entry.getValue()).entrySet()) {
                    C0142e6 c0142e6 = (C0142e6) entry2.getValue();
                    c0142e6.e = new C0555t1(iIntValue, c0142e6, this);
                }
            }
        }
        C0248i0 c0248i0 = new C0248i0(i3, this);
        a animator4 = getAnimator();
        if (animator4 != null) {
            a.d(animator4, c0248i0);
        }
        a animator5 = getAnimator();
        if (animator5 != null) {
            Intrinsics.checkNotNullParameter(iLinkProxy, "iLinkProxy");
            animator5.g = iLinkProxy;
        }
        a animator6 = getAnimator();
        if (animator6 != null) {
            animator6.c(null, null);
        }
        a animator7 = getAnimator();
        if (animator7 != null && (map = animator7.e) != null) {
            final Function2<String, Animator, Unit> function2 = new Function2<String, Animator, Unit>() { // from class: com.oplus.vfxsdk.naive.parse.COERenderer.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Unit invoke(String str, Animator animator8) {
                    final String key = str;
                    Animator anim = animator8;
                    Intrinsics.checkNotNullParameter(key, "key");
                    Intrinsics.checkNotNullParameter(anim, "anim");
                    final COERenderer cOERenderer = COERenderer.this;
                    final NativeEngine nativeEngine = engine;
                    anim.setAnimStartListener(new Function0<Unit>() { // from class: com.oplus.vfxsdk.naive.parse.COERenderer.2.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Unit invoke() {
                            new Handler(Looper.getMainLooper()).post(new C3(cOERenderer, key, nativeEngine, 0));
                            return Unit.a;
                        }
                    });
                    final COERenderer cOERenderer2 = COERenderer.this;
                    final NativeEngine nativeEngine2 = engine;
                    anim.setAnimEndListener(new Function0<Unit>() { // from class: com.oplus.vfxsdk.naive.parse.COERenderer.2.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Unit invoke() {
                            new Handler(Looper.getMainLooper()).post(new C3(cOERenderer2, key, nativeEngine2, 1));
                            return Unit.a;
                        }
                    });
                    return Unit.a;
                }
            };
            map.forEach(new BiConsumer() { // from class: com.oplus.systemui.plugins.r8.A3
                @Override // java.util.function.BiConsumer
                public final void accept(Object obj, Object obj2) {
                    COERenderer._init_$lambda$2(function2, obj, obj2);
                }
            });
        }
        HashMap<String, AnimatorValue> animParams = getLayer().getAnimParams();
        if (animParams != null) {
            a animator8 = getAnimator();
            Intrinsics.checkNotNull(animator8, "null cannot be cast to non-null type com.oplus.vfxsdk.common.AnimatorNative");
            S0 s0 = (S0) animator8;
            InterfaceC0622vc builtinUpdate = this.builtinUpdate;
            s0.getClass();
            Intrinsics.checkNotNullParameter(animParams, "animParams");
            Intrinsics.checkNotNullParameter(builtinUpdate, "update");
            for (Map.Entry<String, AnimatorValue> entry3 : animParams.entrySet()) {
                HashMap map3 = s0.e;
                if (map3 == null || (animator = (Animator) map3.get(entry3.getKey())) == null) {
                    break;
                }
                Intrinsics.checkNotNull(animator);
                AnimLine[] animLines = entry3.getValue().getAnimLines();
                int length = animLines.length;
                int i8 = i5;
                while (i8 < length) {
                    AnimLine animeLine = animLines[i8];
                    Intrinsics.checkNotNullParameter(animator, "animator");
                    Intrinsics.checkNotNullParameter(animeLine, "animeLine");
                    Intrinsics.checkNotNullParameter(builtinUpdate, "builtinUpdate");
                    COEParse.Companion.getClass();
                    String str = (String) COEParse.builtinAnimLineMap.get(animeLine.getKey());
                    if (str == null) {
                        i2 = i3;
                    } else {
                        HashMap map4 = s0.m;
                        C0142e6 c0142e7 = map4.containsKey(str) ? (C0142e6) map4.get(str) : new C0142e6();
                        Intrinsics.checkNotNull(c0142e7);
                        c0142e7.getClass();
                        Intrinsics.checkNotNullParameter(str, "<set-?>");
                        c0142e7.a = str;
                        UniformType type = animeLine.getType();
                        Intrinsics.checkNotNullParameter(type, "<set-?>");
                        c0142e7.b = type;
                        InterfaceC0232hc interfaceC0232hc = (InterfaceC0232hc) F2.R(animeLine.getAnimKeys(), i5);
                        c0142e7.a(animeLine.getIndex(), Float.valueOf(interfaceC0232hc != null ? interfaceC0232hc.getValue() : 0.0f));
                        animeLine.setChannelData(c0142e7);
                        animator.setAnimLineUpdate(animeLine.hashCode(), new C0667x1(1, c0142e7, animeLine));
                        animator.setAnimLinePop(animeLine.hashCode(), new P3(12));
                        map4.put(c0142e7.a, c0142e7);
                        c0142e7.e = builtinUpdate;
                        i2 = 1;
                    }
                    i8 += i2;
                    i3 = i2;
                    i5 = 0;
                }
            }
        }
        initTransform();
        initParticle();
        initPostProcessor();
        Trace.endSection();
        Trace.beginSection("onStart");
        Trace.endSection();
        d dVar = Im.a;
        if (AbstractC0510rc.l(this.coeData.getName()) != null) {
            System.currentTimeMillis();
        }
        Log.i("VFX:COE_LOGGER", this.TAG + "=>onStart time: " + (System.currentTimeMillis() - jCurrentTimeMillis));
        this.animTracker = new HashMap<>();
    }

    public static /* synthetic */ Texture createTexture$default(COERenderer cOERenderer, ByteBuffer byteBuffer, TexCreateInfo.WrapMode wrapMode, boolean z, String str, TexCreateInfo.FilterMode filterMode, TexCreateInfo.PixelFormat pixelFormat, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        boolean z2 = z;
        if ((i & 8) != 0) {
            str = "";
        }
        String str2 = str;
        if ((i & 16) != 0) {
            filterMode = TexCreateInfo.FilterMode.NEAREST;
        }
        TexCreateInfo.FilterMode filterMode2 = filterMode;
        if ((i & 32) != 0) {
            pixelFormat = TexCreateInfo.PixelFormat.RGBA8Unorm;
        }
        return cOERenderer.createTexture(byteBuffer, wrapMode, z2, str2, filterMode2, pixelFormat);
    }

    public final Texture createTexture(ByteBuffer bytes, TexCreateInfo.WrapMode wrapMode, boolean z, String mediaType, TexCreateInfo.FilterMode filterMode, TexCreateInfo.PixelFormat colorMode) {
        TexCreateInfo texCreateInfo;
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        Intrinsics.checkNotNullParameter(wrapMode, "wrapMode");
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        Intrinsics.checkNotNullParameter(filterMode, "filterMode");
        Intrinsics.checkNotNullParameter(colorMode, "colorMode");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Log.i("VFX:COE_LOGGER", this.TAG + "=>createTexture mediaType:" + mediaType);
        if (StringsKt.p(mediaType, "astc")) {
            texCreateInfo = new TexCreateInfo(bytes);
            texCreateInfo.setPixelFormat(TexCreateInfo.PixelFormat.ASTC_6x6_LDR);
        } else {
            byte[] bArrArray = bytes.array();
            int iArrayOffset = bytes.arrayOffset();
            int iCapacity = bytes.capacity();
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inPremultiplied = false;
            Unit unit = Unit.a;
            TexCreateInfo texCreateInfo2 = new TexCreateInfo(BitmapFactory.decodeByteArray(bArrArray, iArrayOffset, iCapacity, options));
            texCreateInfo2.setPixelFormat(colorMode);
            texCreateInfo = texCreateInfo2;
        }
        texCreateInfo.setWrapMode(wrapMode);
        texCreateInfo.setFilterMode(filterMode);
        texCreateInfo.setFlipY(z);
        Texture texture = new Texture(getEngine(), texCreateInfo);
        if (texCreateInfo.getRawBuffer() != null) {
            texCreateInfo.getRawBuffer().clear();
        }
        Log.d("VFX:COE_LOGGER", this.TAG + "=>createTexture mediaType:" + mediaType + " time:" + (System.currentTimeMillis() - jCurrentTimeMillis));
        return texture;
    }
}
