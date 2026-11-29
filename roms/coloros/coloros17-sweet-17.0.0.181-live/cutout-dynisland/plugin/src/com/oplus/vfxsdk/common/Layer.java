package com.oplus.vfxsdk.common;

import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class Layer {
    private HashMap<String, AnimatorValue> animParams;
    private int blendDfactor;
    private int blendDfactorAlpha;
    private int blendSfactor;
    private int blendSfactorAlpha;
    private boolean enable;
    private boolean enableBlend;
    private final String id;
    private final String name;
    private int order;
    private HashMap<String, PassParams[]> params;
    private PostProcessorData[] postProcessor;
    private RendPass[] render;
    private TransformData transform;
    private final String type;

    public Layer(String id, String name, String type, TransformData transformData, PostProcessorData[] postProcessorDataArr, RendPass[] render, HashMap<String, PassParams[]> map, HashMap<String, AnimatorValue> map2, boolean z, boolean z2, int i, int i2, int i3, int i4, int i5) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(render, "render");
        this.id = id;
        this.name = name;
        this.type = type;
        this.transform = transformData;
        this.postProcessor = postProcessorDataArr;
        this.render = render;
        this.params = map;
        this.animParams = map2;
        this.enableBlend = z;
        this.enable = z2;
        this.blendSfactor = i;
        this.blendDfactor = i2;
        this.blendSfactorAlpha = i3;
        this.blendDfactorAlpha = i4;
        this.order = i5;
    }

    public final String component1() {
        return this.id;
    }

    public final boolean component10() {
        return this.enable;
    }

    public final int component11() {
        return this.blendSfactor;
    }

    public final int component12() {
        return this.blendDfactor;
    }

    public final int component13() {
        return this.blendSfactorAlpha;
    }

    public final int component14() {
        return this.blendDfactorAlpha;
    }

    public final int component15() {
        return this.order;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.type;
    }

    public final TransformData component4() {
        return this.transform;
    }

    public final PostProcessorData[] component5() {
        return this.postProcessor;
    }

    public final RendPass[] component6() {
        return this.render;
    }

    public final HashMap<String, PassParams[]> component7() {
        return this.params;
    }

    public final HashMap<String, AnimatorValue> component8() {
        return this.animParams;
    }

    public final boolean component9() {
        return this.enableBlend;
    }

    public final Layer copy(String id, String name, String type, TransformData transformData, PostProcessorData[] postProcessorDataArr, RendPass[] render, HashMap<String, PassParams[]> map, HashMap<String, AnimatorValue> map2, boolean z, boolean z2, int i, int i2, int i3, int i4, int i5) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(render, "render");
        return new Layer(id, name, type, transformData, postProcessorDataArr, render, map, map2, z, z2, i, i2, i3, i4, i5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Layer)) {
            return false;
        }
        Layer layer = (Layer) obj;
        return Intrinsics.areEqual(this.id, layer.id) && Intrinsics.areEqual(this.name, layer.name) && Intrinsics.areEqual(this.type, layer.type) && Intrinsics.areEqual(this.transform, layer.transform) && Intrinsics.areEqual(this.postProcessor, layer.postProcessor) && Intrinsics.areEqual(this.render, layer.render) && Intrinsics.areEqual(this.params, layer.params) && Intrinsics.areEqual(this.animParams, layer.animParams) && this.enableBlend == layer.enableBlend && this.enable == layer.enable && this.blendSfactor == layer.blendSfactor && this.blendDfactor == layer.blendDfactor && this.blendSfactorAlpha == layer.blendSfactorAlpha && this.blendDfactorAlpha == layer.blendDfactorAlpha && this.order == layer.order;
    }

    public final HashMap<String, AnimatorValue> getAnimParams() {
        return this.animParams;
    }

    public final int getBlendDfactor() {
        return this.blendDfactor;
    }

    public final int getBlendDfactorAlpha() {
        return this.blendDfactorAlpha;
    }

    public final int getBlendSfactor() {
        return this.blendSfactor;
    }

    public final int getBlendSfactorAlpha() {
        return this.blendSfactorAlpha;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final boolean getEnableBlend() {
        return this.enableBlend;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final int getOrder() {
        return this.order;
    }

    public final HashMap<String, PassParams[]> getParams() {
        return this.params;
    }

    public final PostProcessorData[] getPostProcessor() {
        return this.postProcessor;
    }

    public final RendPass[] getRender() {
        return this.render;
    }

    public final TransformData getTransform() {
        return this.transform;
    }

    public final String getType() {
        return this.type;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [int] */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r2v16, types: [int] */
    /* JADX WARN: Type inference failed for: r2v18, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [int] */
    /* JADX WARN: Type inference failed for: r3v4 */
    public int hashCode() {
        int iB = AbstractC0517rj.b(AbstractC0517rj.b(this.id.hashCode() * 31, 31, this.name), 31, this.type);
        TransformData transformData = this.transform;
        int iHashCode = (iB + (transformData == null ? 0 : transformData.hashCode())) * 31;
        PostProcessorData[] postProcessorDataArr = this.postProcessor;
        int iHashCode2 = (Arrays.hashCode(this.render) + ((iHashCode + (postProcessorDataArr == null ? 0 : Arrays.hashCode(postProcessorDataArr))) * 31)) * 31;
        HashMap<String, PassParams[]> map = this.params;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        HashMap<String, AnimatorValue> map2 = this.animParams;
        int iHashCode4 = (iHashCode3 + (map2 != null ? map2.hashCode() : 0)) * 31;
        boolean z = this.enableBlend;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = (iHashCode4 + r0) * 31;
        boolean z2 = this.enable;
        return Integer.hashCode(this.order) + com.heytap.log.a.c(this.blendDfactorAlpha, com.heytap.log.a.c(this.blendSfactorAlpha, com.heytap.log.a.c(this.blendDfactor, com.heytap.log.a.c(this.blendSfactor, (i + (z2 ? 1 : z2)) * 31, 31), 31), 31), 31);
    }

    public final void setAnimParams(HashMap<String, AnimatorValue> map) {
        this.animParams = map;
    }

    public final void setBlendDfactor(int i) {
        this.blendDfactor = i;
    }

    public final void setBlendDfactorAlpha(int i) {
        this.blendDfactorAlpha = i;
    }

    public final void setBlendSfactor(int i) {
        this.blendSfactor = i;
    }

    public final void setBlendSfactorAlpha(int i) {
        this.blendSfactorAlpha = i;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setEnableBlend(boolean z) {
        this.enableBlend = z;
    }

    public final void setOrder(int i) {
        this.order = i;
    }

    public final void setParams(HashMap<String, PassParams[]> map) {
        this.params = map;
    }

    public final void setPostProcessor(PostProcessorData[] postProcessorDataArr) {
        this.postProcessor = postProcessorDataArr;
    }

    public final void setRender(RendPass[] rendPassArr) {
        Intrinsics.checkNotNullParameter(rendPassArr, "<set-?>");
        this.render = rendPassArr;
    }

    public final void setTransform(TransformData transformData) {
        this.transform = transformData;
    }

    public String toString() {
        String str = this.id;
        String str2 = this.name;
        String str3 = this.type;
        TransformData transformData = this.transform;
        String string = Arrays.toString(this.postProcessor);
        String string2 = Arrays.toString(this.render);
        HashMap<String, PassParams[]> map = this.params;
        HashMap<String, AnimatorValue> map2 = this.animParams;
        boolean z = this.enableBlend;
        boolean z2 = this.enable;
        int i = this.blendSfactor;
        int i2 = this.blendDfactor;
        int i3 = this.blendSfactorAlpha;
        int i4 = this.blendDfactorAlpha;
        int i5 = this.order;
        StringBuilder sbM = AbstractC0517rj.m("Layer(id=", str, ", name=", str2, ", type=");
        sbM.append(str3);
        sbM.append(", transform=");
        sbM.append(transformData);
        sbM.append(", postProcessor=");
        com.heytap.log.a.z(sbM, string, ", render=", string2, ", params=");
        sbM.append(map);
        sbM.append(", animParams=");
        sbM.append(map2);
        sbM.append(", enableBlend=");
        com.heytap.log.a.A(sbM, z, ", enable=", z2, ", blendSfactor=");
        com.heytap.log.a.x(sbM, i, ", blendDfactor=", i2, ", blendSfactorAlpha=");
        com.heytap.log.a.x(sbM, i3, ", blendDfactorAlpha=", i4, ", order=");
        return com.heytap.log.a.i(sbM, i5, ")");
    }

    public /* synthetic */ Layer(String str, String str2, String str3, TransformData transformData, PostProcessorData[] postProcessorDataArr, RendPass[] rendPassArr, HashMap map, HashMap map2, boolean z, boolean z2, int i, int i2, int i3, int i4, int i5, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, transformData, postProcessorDataArr, rendPassArr, map, map2, z, (i6 & 512) != 0 ? true : z2, (i6 & 1024) != 0 ? 770 : i, (i6 & 2048) != 0 ? 771 : i2, (i6 & 4096) != 0 ? 770 : i3, (i6 & 8192) != 0 ? 771 : i4, (i6 & 16384) != 0 ? 0 : i5);
    }
}
