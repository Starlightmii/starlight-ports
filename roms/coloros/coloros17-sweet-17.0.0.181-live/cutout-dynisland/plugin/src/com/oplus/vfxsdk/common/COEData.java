package com.oplus.vfxsdk.common;

import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.C0641w3;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class COEData {
    private HashMap<String, AnimatorValue> animParams;
    private long cT;
    private long cV;
    private C0641w3 expressions;
    private Layer[] layers;
    private int mV;
    private String name;
    private int v;

    public COEData(String name, int i, int i2, long j, long j2, Layer[] layers, C0641w3 expressions, HashMap<String, AnimatorValue> map) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(layers, "layers");
        Intrinsics.checkNotNullParameter(expressions, "expressions");
        this.name = name;
        this.v = i;
        this.mV = i2;
        this.cT = j;
        this.cV = j2;
        this.layers = layers;
        this.expressions = expressions;
        this.animParams = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ COEData copy$default(COEData cOEData, String str, int i, int i2, long j, long j2, Layer[] layerArr, C0641w3 c0641w3, HashMap map, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = cOEData.name;
        }
        if ((i3 & 2) != 0) {
            i = cOEData.v;
        }
        if ((i3 & 4) != 0) {
            i2 = cOEData.mV;
        }
        if ((i3 & 8) != 0) {
            j = cOEData.cT;
        }
        if ((i3 & 16) != 0) {
            j2 = cOEData.cV;
        }
        if ((i3 & 32) != 0) {
            layerArr = cOEData.layers;
        }
        if ((i3 & 64) != 0) {
            c0641w3 = cOEData.expressions;
        }
        if ((i3 & 128) != 0) {
            map = cOEData.animParams;
        }
        HashMap map2 = map;
        Layer[] layerArr2 = layerArr;
        long j3 = j2;
        long j4 = j;
        int i4 = i2;
        return cOEData.copy(str, i, i4, j4, j3, layerArr2, c0641w3, map2);
    }

    public final String component1() {
        return this.name;
    }

    public final int component2() {
        return this.v;
    }

    public final int component3() {
        return this.mV;
    }

    public final long component4() {
        return this.cT;
    }

    public final long component5() {
        return this.cV;
    }

    public final Layer[] component6() {
        return this.layers;
    }

    public final C0641w3 component7() {
        return this.expressions;
    }

    public final HashMap<String, AnimatorValue> component8() {
        return this.animParams;
    }

    public final COEData copy(String name, int i, int i2, long j, long j2, Layer[] layers, C0641w3 expressions, HashMap<String, AnimatorValue> map) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(layers, "layers");
        Intrinsics.checkNotNullParameter(expressions, "expressions");
        return new COEData(name, i, i2, j, j2, layers, expressions, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof COEData)) {
            return false;
        }
        COEData cOEData = (COEData) obj;
        return Intrinsics.areEqual(this.name, cOEData.name) && this.v == cOEData.v && this.mV == cOEData.mV && this.cT == cOEData.cT && this.cV == cOEData.cV && Intrinsics.areEqual(this.layers, cOEData.layers) && Intrinsics.areEqual(this.expressions, cOEData.expressions) && Intrinsics.areEqual(this.animParams, cOEData.animParams);
    }

    public final HashMap<String, AnimatorValue> getAnimParams() {
        return this.animParams;
    }

    public final long getCT() {
        return this.cT;
    }

    public final long getCV() {
        return this.cV;
    }

    public final C0641w3 getExpressions() {
        return this.expressions;
    }

    public final Layer[] getLayers() {
        return this.layers;
    }

    public final int getMV() {
        return this.mV;
    }

    public final String getName() {
        return this.name;
    }

    public final int getV() {
        return this.v;
    }

    public int hashCode() {
        int iHashCode = (this.expressions.hashCode() + ((Arrays.hashCode(this.layers) + AbstractC0517rj.c(this.cV, AbstractC0517rj.c(this.cT, com.heytap.log.a.c(this.mV, com.heytap.log.a.c(this.v, this.name.hashCode() * 31, 31), 31), 31), 31)) * 31)) * 31;
        HashMap<String, AnimatorValue> map = this.animParams;
        return iHashCode + (map == null ? 0 : map.hashCode());
    }

    public final void setAnimParams(HashMap<String, AnimatorValue> map) {
        this.animParams = map;
    }

    public final void setCT(long j) {
        this.cT = j;
    }

    public final void setCV(long j) {
        this.cV = j;
    }

    public final void setExpressions(C0641w3 c0641w3) {
        Intrinsics.checkNotNullParameter(c0641w3, "<set-?>");
        this.expressions = c0641w3;
    }

    public final void setLayers(Layer[] layerArr) {
        Intrinsics.checkNotNullParameter(layerArr, "<set-?>");
        this.layers = layerArr;
    }

    public final void setMV(int i) {
        this.mV = i;
    }

    public final void setName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public final void setV(int i) {
        this.v = i;
    }

    public String toString() {
        String str = this.name;
        int i = this.v;
        int i2 = this.mV;
        long j = this.cT;
        long j2 = this.cV;
        String string = Arrays.toString(this.layers);
        C0641w3 c0641w3 = this.expressions;
        HashMap<String, AnimatorValue> map = this.animParams;
        StringBuilder sbL = com.heytap.log.a.l(i, "COEData(name=", str, ", v=", ", mV=");
        sbL.append(i2);
        sbL.append(", cT=");
        sbL.append(j);
        sbL.append(", cV=");
        sbL.append(j2);
        sbL.append(", layers=");
        sbL.append(string);
        sbL.append(", expressions=");
        sbL.append(c0641w3);
        sbL.append(", animParams=");
        sbL.append(map);
        sbL.append(")");
        return sbL.toString();
    }

    public /* synthetic */ COEData(String str, int i, int i2, long j, long j2, Layer[] layerArr, C0641w3 c0641w3, HashMap map, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? 0 : i, (i3 & 4) != 0 ? 0 : i2, (i3 & 8) != 0 ? 0L : j, (i3 & 16) != 0 ? 1L : j2, layerArr, c0641w3, map);
    }
}
