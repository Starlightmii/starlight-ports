package com.oplus.vfxsdk.common;

import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.fr;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class UniformValue {
    private final float[] bezier;
    private final int delay;
    private final long duration;
    private final String ipol;
    private final String name;
    private final float[] spring;
    private final UniformType type;
    private Object[] values;

    public UniformValue(String name, UniformType type, Object[] values, int i, long j, String ipol, float[] bezier, float[] spring) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(values, "values");
        Intrinsics.checkNotNullParameter(ipol, "ipol");
        Intrinsics.checkNotNullParameter(bezier, "bezier");
        Intrinsics.checkNotNullParameter(spring, "spring");
        this.name = name;
        this.type = type;
        this.values = values;
        this.delay = i;
        this.duration = j;
        this.ipol = ipol;
        this.bezier = bezier;
        this.spring = spring;
    }

    public static /* synthetic */ UniformValue copy$default(UniformValue uniformValue, String str, UniformType uniformType, Object[] objArr, int i, long j, String str2, float[] fArr, float[] fArr2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = uniformValue.name;
        }
        if ((i2 & 2) != 0) {
            uniformType = uniformValue.type;
        }
        if ((i2 & 4) != 0) {
            objArr = uniformValue.values;
        }
        if ((i2 & 8) != 0) {
            i = uniformValue.delay;
        }
        if ((i2 & 16) != 0) {
            j = uniformValue.duration;
        }
        if ((i2 & 32) != 0) {
            str2 = uniformValue.ipol;
        }
        if ((i2 & 64) != 0) {
            fArr = uniformValue.bezier;
        }
        if ((i2 & 128) != 0) {
            fArr2 = uniformValue.spring;
        }
        float[] fArr3 = fArr2;
        String str3 = str2;
        long j2 = j;
        Object[] objArr2 = objArr;
        int i3 = i;
        return uniformValue.copy(str, uniformType, objArr2, i3, j2, str3, fArr, fArr3);
    }

    public final String component1() {
        return this.name;
    }

    public final UniformType component2() {
        return this.type;
    }

    public final Object[] component3() {
        return this.values;
    }

    public final int component4() {
        return this.delay;
    }

    public final long component5() {
        return this.duration;
    }

    public final String component6() {
        return this.ipol;
    }

    public final float[] component7() {
        return this.bezier;
    }

    public final float[] component8() {
        return this.spring;
    }

    public final UniformValue copy(String name, UniformType type, Object[] values, int i, long j, String ipol, float[] bezier, float[] spring) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(values, "values");
        Intrinsics.checkNotNullParameter(ipol, "ipol");
        Intrinsics.checkNotNullParameter(bezier, "bezier");
        Intrinsics.checkNotNullParameter(spring, "spring");
        return new UniformValue(name, type, values, i, j, ipol, bezier, spring);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UniformValue)) {
            return false;
        }
        UniformValue uniformValue = (UniformValue) obj;
        return Intrinsics.areEqual(this.name, uniformValue.name) && this.type == uniformValue.type && Intrinsics.areEqual(this.values, uniformValue.values) && this.delay == uniformValue.delay && this.duration == uniformValue.duration && Intrinsics.areEqual(this.ipol, uniformValue.ipol) && Intrinsics.areEqual(this.bezier, uniformValue.bezier) && Intrinsics.areEqual(this.spring, uniformValue.spring);
    }

    public final float[] getBezier() {
        return this.bezier;
    }

    public final int getDelay() {
        return this.delay;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final String getIpol() {
        return this.ipol;
    }

    public final String getName() {
        return this.name;
    }

    public final float[] getSpring() {
        return this.spring;
    }

    public final UniformType getType() {
        return this.type;
    }

    public final Object[] getValues() {
        return this.values;
    }

    public int hashCode() {
        return Arrays.hashCode(this.spring) + ((Arrays.hashCode(this.bezier) + AbstractC0517rj.b(AbstractC0517rj.c(this.duration, com.heytap.log.a.c(this.delay, (Arrays.hashCode(this.values) + ((this.type.hashCode() + (this.name.hashCode() * 31)) * 31)) * 31, 31), 31), 31, this.ipol)) * 31);
    }

    public final void setValues(Object[] objArr) {
        Intrinsics.checkNotNullParameter(objArr, "<set-?>");
        this.values = objArr;
    }

    public String toString() {
        String str = this.name;
        UniformType uniformType = this.type;
        String string = Arrays.toString(this.values);
        int i = this.delay;
        long j = this.duration;
        String str2 = this.ipol;
        String string2 = Arrays.toString(this.bezier);
        String string3 = Arrays.toString(this.spring);
        StringBuilder sb = new StringBuilder("UniformValue(name=");
        sb.append(str);
        sb.append(", type=");
        sb.append(uniformType);
        sb.append(", values=");
        com.heytap.log.a.y(sb, string, ", delay=", i, ", duration=");
        sb.append(j);
        sb.append(", ipol=");
        sb.append(str2);
        com.heytap.log.a.z(sb, ", bezier=", string2, ", spring=", string3);
        sb.append(")");
        return sb.toString();
    }

    public /* synthetic */ UniformValue(String str, UniformType uniformType, Object[] objArr, int i, long j, String str2, float[] fArr, float[] fArr2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, uniformType, objArr, (i2 & 8) != 0 ? 0 : i, (i2 & 16) != 0 ? 400L : j, str2, (i2 & 64) != 0 ? fr.b : fArr, (i2 & 128) != 0 ? fr.a : fArr2);
    }
}
