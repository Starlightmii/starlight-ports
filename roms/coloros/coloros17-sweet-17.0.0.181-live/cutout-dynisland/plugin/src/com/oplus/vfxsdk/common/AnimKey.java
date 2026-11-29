package com.oplus.vfxsdk.common;

import android.animation.TimeInterpolator;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.InterfaceC0232hc;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class AnimKey implements InterfaceC0232hc {
    private final float[] bezier;
    private float cacheValue;
    private String expr;
    private TimeInterpolator interpolator;
    private final String ipol;
    private final float[] spring;
    private final float time;
    private final String type;
    private float value;

    public AnimKey(float f, float f2, String type, float f3, String ipol, float[] bezier, float[] spring, String str, TimeInterpolator timeInterpolator) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(ipol, "ipol");
        Intrinsics.checkNotNullParameter(bezier, "bezier");
        Intrinsics.checkNotNullParameter(spring, "spring");
        this.time = f;
        this.value = f2;
        this.type = type;
        this.cacheValue = f3;
        this.ipol = ipol;
        this.bezier = bezier;
        this.spring = spring;
        this.expr = str;
        this.interpolator = timeInterpolator;
    }

    public static /* synthetic */ AnimKey copy$default(AnimKey animKey, float f, float f2, String str, float f3, String str2, float[] fArr, float[] fArr2, String str3, TimeInterpolator timeInterpolator, int i, Object obj) {
        if ((i & 1) != 0) {
            f = animKey.time;
        }
        if ((i & 2) != 0) {
            f2 = animKey.value;
        }
        if ((i & 4) != 0) {
            str = animKey.type;
        }
        if ((i & 8) != 0) {
            f3 = animKey.cacheValue;
        }
        if ((i & 16) != 0) {
            str2 = animKey.ipol;
        }
        if ((i & 32) != 0) {
            fArr = animKey.bezier;
        }
        if ((i & 64) != 0) {
            fArr2 = animKey.spring;
        }
        if ((i & 128) != 0) {
            str3 = animKey.expr;
        }
        if ((i & 256) != 0) {
            timeInterpolator = animKey.interpolator;
        }
        String str4 = str3;
        TimeInterpolator timeInterpolator2 = timeInterpolator;
        float[] fArr3 = fArr;
        float[] fArr4 = fArr2;
        String str5 = str2;
        String str6 = str;
        return animKey.copy(f, f2, str6, f3, str5, fArr3, fArr4, str4, timeInterpolator2);
    }

    public final float component1() {
        return this.time;
    }

    public final float component2() {
        return this.value;
    }

    public final String component3() {
        return this.type;
    }

    public final float component4() {
        return this.cacheValue;
    }

    public final String component5() {
        return this.ipol;
    }

    public final float[] component6() {
        return this.bezier;
    }

    public final float[] component7() {
        return this.spring;
    }

    public final String component8() {
        return this.expr;
    }

    public final TimeInterpolator component9() {
        return this.interpolator;
    }

    public final AnimKey copy(float f, float f2, String type, float f3, String ipol, float[] bezier, float[] spring, String str, TimeInterpolator timeInterpolator) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(ipol, "ipol");
        Intrinsics.checkNotNullParameter(bezier, "bezier");
        Intrinsics.checkNotNullParameter(spring, "spring");
        return new AnimKey(f, f2, type, f3, ipol, bezier, spring, str, timeInterpolator);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnimKey)) {
            return false;
        }
        AnimKey animKey = (AnimKey) obj;
        return Float.compare(this.time, animKey.time) == 0 && Float.compare(this.value, animKey.value) == 0 && Intrinsics.areEqual(this.type, animKey.type) && Float.compare(this.cacheValue, animKey.cacheValue) == 0 && Intrinsics.areEqual(this.ipol, animKey.ipol) && Intrinsics.areEqual(this.bezier, animKey.bezier) && Intrinsics.areEqual(this.spring, animKey.spring) && Intrinsics.areEqual(this.expr, animKey.expr) && Intrinsics.areEqual(this.interpolator, animKey.interpolator);
    }

    public final float[] getBezier() {
        return this.bezier;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0232hc
    public float getCacheValue() {
        return this.cacheValue;
    }

    public final String getExpr() {
        return this.expr;
    }

    public final TimeInterpolator getInterpolator() {
        return this.interpolator;
    }

    public final String getIpol() {
        return this.ipol;
    }

    public final float[] getSpring() {
        return this.spring;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0232hc
    public float getTime() {
        return this.time;
    }

    public String getType() {
        return this.type;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0232hc
    public float getValue() {
        return this.value;
    }

    public int hashCode() {
        int iHashCode = (Arrays.hashCode(this.spring) + ((Arrays.hashCode(this.bezier) + AbstractC0517rj.b(com.heytap.log.a.b(this.cacheValue, AbstractC0517rj.b(com.heytap.log.a.b(this.value, Float.hashCode(this.time) * 31, 31), 31, this.type), 31), 31, this.ipol)) * 31)) * 31;
        String str = this.expr;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        TimeInterpolator timeInterpolator = this.interpolator;
        return iHashCode2 + (timeInterpolator != null ? timeInterpolator.hashCode() : 0);
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0232hc
    public void setCacheValue(float f) {
        this.cacheValue = f;
    }

    public final void setExpr(String str) {
        this.expr = str;
    }

    public final void setInterpolator(TimeInterpolator timeInterpolator) {
        this.interpolator = timeInterpolator;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0232hc
    public void setValue(float f) {
        this.value = f;
    }

    public String toString() {
        float f = this.time;
        float f2 = this.value;
        String str = this.type;
        float f3 = this.cacheValue;
        String str2 = this.ipol;
        String string = Arrays.toString(this.bezier);
        String string2 = Arrays.toString(this.spring);
        String str3 = this.expr;
        TimeInterpolator timeInterpolator = this.interpolator;
        StringBuilder sb = new StringBuilder("AnimKey(time=");
        sb.append(f);
        sb.append(", value=");
        sb.append(f2);
        sb.append(", type=");
        sb.append(str);
        sb.append(", cacheValue=");
        sb.append(f3);
        sb.append(", ipol=");
        com.heytap.log.a.z(sb, str2, ", bezier=", string, ", spring=");
        com.heytap.log.a.z(sb, string2, ", expr=", str3, ", interpolator=");
        sb.append(timeInterpolator);
        sb.append(")");
        return sb.toString();
    }

    public /* synthetic */ AnimKey(float f, float f2, String str, float f3, String str2, float[] fArr, float[] fArr2, String str3, TimeInterpolator timeInterpolator, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(f, f2, str, f3, str2, fArr, fArr2, (i & 128) != 0 ? null : str3, (i & 256) != 0 ? null : timeInterpolator);
    }
}
