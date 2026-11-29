package com.oplus.systemui.plugins.r8;

import android.graphics.PorterDuff;
import android.util.Log;
import com.oplus.vfxsdk.common.COEData;
import com.oplus.vfxsdk.common.Layer;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.dk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0129dk extends com.oplus.vfxsdk.common.a {
    public final C0156ek l;
    public final String m;
    public final HashMap n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC0129dk(COEData coeData, C0156ek options) {
        super(coeData, 0);
        Intrinsics.checkNotNullParameter(coeData, "coeData");
        Intrinsics.checkNotNullParameter(options, "options");
        this.l = options;
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        this.m = simpleName;
        this.n = new HashMap();
    }

    public static PorterDuff.Mode i(AbstractC0129dk abstractC0129dk) {
        COEData cOEData = abstractC0129dk.b;
        Layer layer = (Layer) F2.R(cOEData.getLayers(), 0);
        Integer numValueOf = layer != null ? Integer.valueOf(layer.getBlendSfactor()) : null;
        Layer layer2 = (Layer) F2.R(cOEData.getLayers(), 0);
        Integer numValueOf2 = layer2 != null ? Integer.valueOf(layer2.getBlendDfactor()) : null;
        String str = abstractC0129dk.m;
        Log.d(str, "getPorterDuffMode srcFactor:" + numValueOf + ", dstFactor:" + numValueOf2);
        if (numValueOf == null || numValueOf2 == null) {
            return PorterDuff.Mode.SRC_OVER;
        }
        String str2 = numValueOf + "+" + numValueOf2;
        Object orDefault = abstractC0129dk.n.getOrDefault(str2, PorterDuff.Mode.SRC_OVER);
        Intrinsics.checkNotNullExpressionValue(orDefault, "getOrDefault(...)");
        PorterDuff.Mode mode = (PorterDuff.Mode) orDefault;
        Log.d(str, "getPorterDuffMode, key: " + str2 + " mode:" + mode.name());
        return mode;
    }

    public final void j(String str, Object... value) {
        C0142e6 c0142e6B;
        Intrinsics.checkNotNullParameter(value, "value");
        if (str == null || (c0142e6B = b(str)) == null) {
            return;
        }
        c0142e6B.d = true;
        int length = value.length;
        if (length != 0) {
            int i = 0;
            if (length == 1) {
                Object obj = value[0];
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Any");
                c0142e6B.d(obj);
                return;
            }
            Object obj2 = value[0];
            if (obj2 instanceof Integer) {
                int[] values = new int[value.length];
                int length2 = value.length;
                while (i < length2) {
                    Object obj3 = value[i];
                    Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Int");
                    values[i] = ((Integer) obj3).intValue();
                    i++;
                }
                Intrinsics.checkNotNullParameter(values, "values");
                c0142e6B.c = values;
                return;
            }
            if (obj2 instanceof Float) {
                float[] values2 = new float[value.length];
                int length3 = value.length;
                while (i < length3) {
                    Object obj4 = value[i];
                    Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.Float");
                    values2[i] = ((Float) obj4).floatValue();
                    i++;
                }
                Intrinsics.checkNotNullParameter(values2, "values");
                c0142e6B.c = values2;
            }
        }
    }

    public final void k(Object value, int i, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        C0142e6 c0142e6B = b(key);
        if (c0142e6B == null) {
            return;
        }
        c0142e6B.d = true;
        Object obj = c0142e6B.c;
        if (obj != null) {
            if (obj instanceof float[]) {
                ((float[]) obj)[i] = ((Float) value).floatValue();
            } else {
                c0142e6B.d(value);
            }
        }
    }
}
