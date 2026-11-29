package com.oplus.vfxsdk.common;

import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class Anim {
    private final Float[] bezier;
    private final long duration;
    private final String type;
    private final String uniformName;
    private final Object value;

    public Anim(String uniformName, String type, Float[] bezier, Object value, long j) {
        Intrinsics.checkNotNullParameter(uniformName, "uniformName");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(bezier, "bezier");
        Intrinsics.checkNotNullParameter(value, "value");
        this.uniformName = uniformName;
        this.type = type;
        this.bezier = bezier;
        this.value = value;
        this.duration = j;
    }

    public static /* synthetic */ Anim copy$default(Anim anim, String str, String str2, Float[] fArr, Object obj, long j, int i, Object obj2) {
        if ((i & 1) != 0) {
            str = anim.uniformName;
        }
        if ((i & 2) != 0) {
            str2 = anim.type;
        }
        if ((i & 4) != 0) {
            fArr = anim.bezier;
        }
        if ((i & 8) != 0) {
            obj = anim.value;
        }
        if ((i & 16) != 0) {
            j = anim.duration;
        }
        long j2 = j;
        return anim.copy(str, str2, fArr, obj, j2);
    }

    public final String component1() {
        return this.uniformName;
    }

    public final String component2() {
        return this.type;
    }

    public final Float[] component3() {
        return this.bezier;
    }

    public final Object component4() {
        return this.value;
    }

    public final long component5() {
        return this.duration;
    }

    public final Anim copy(String uniformName, String type, Float[] bezier, Object value, long j) {
        Intrinsics.checkNotNullParameter(uniformName, "uniformName");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(bezier, "bezier");
        Intrinsics.checkNotNullParameter(value, "value");
        return new Anim(uniformName, type, bezier, value, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Anim)) {
            return false;
        }
        Anim anim = (Anim) obj;
        return Intrinsics.areEqual(this.uniformName, anim.uniformName) && Intrinsics.areEqual(this.type, anim.type) && Intrinsics.areEqual(this.bezier, anim.bezier) && Intrinsics.areEqual(this.value, anim.value) && this.duration == anim.duration;
    }

    public final Float[] getBezier() {
        return this.bezier;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final String getType() {
        return this.type;
    }

    public final String getUniformName() {
        return this.uniformName;
    }

    public final Object getValue() {
        return this.value;
    }

    public int hashCode() {
        return Long.hashCode(this.duration) + ((this.value.hashCode() + ((AbstractC0517rj.b(this.uniformName.hashCode() * 31, 31, this.type) + Arrays.hashCode(this.bezier)) * 31)) * 31);
    }

    public String toString() {
        String str = this.uniformName;
        String str2 = this.type;
        String string = Arrays.toString(this.bezier);
        Object obj = this.value;
        long j = this.duration;
        StringBuilder sbM = AbstractC0517rj.m("Anim(uniformName=", str, ", type=", str2, ", bezier=");
        sbM.append(string);
        sbM.append(", value=");
        sbM.append(obj);
        sbM.append(", duration=");
        sbM.append(j);
        sbM.append(")");
        return sbM.toString();
    }
}
