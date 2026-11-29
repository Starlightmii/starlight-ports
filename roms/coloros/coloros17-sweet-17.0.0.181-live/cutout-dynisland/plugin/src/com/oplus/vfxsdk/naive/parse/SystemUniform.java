package com.oplus.vfxsdk.naive.parse;

import com.oplus.vfxsdk.common.Uniform;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class SystemUniform {
    private final int passIndex;
    private final Uniform uniform;

    public SystemUniform(int i, Uniform uniform) {
        Intrinsics.checkNotNullParameter(uniform, "uniform");
        this.passIndex = i;
        this.uniform = uniform;
    }

    public static /* synthetic */ SystemUniform copy$default(SystemUniform systemUniform, int i, Uniform uniform, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = systemUniform.passIndex;
        }
        if ((i2 & 2) != 0) {
            uniform = systemUniform.uniform;
        }
        return systemUniform.copy(i, uniform);
    }

    public final int component1() {
        return this.passIndex;
    }

    public final Uniform component2() {
        return this.uniform;
    }

    public final SystemUniform copy(int i, Uniform uniform) {
        Intrinsics.checkNotNullParameter(uniform, "uniform");
        return new SystemUniform(i, uniform);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SystemUniform)) {
            return false;
        }
        SystemUniform systemUniform = (SystemUniform) obj;
        return this.passIndex == systemUniform.passIndex && Intrinsics.areEqual(this.uniform, systemUniform.uniform);
    }

    public final int getPassIndex() {
        return this.passIndex;
    }

    public final Uniform getUniform() {
        return this.uniform;
    }

    public int hashCode() {
        return this.uniform.hashCode() + (Integer.hashCode(this.passIndex) * 31);
    }

    public String toString() {
        return "SystemUniform(passIndex=" + this.passIndex + ", uniform=" + this.uniform + ")";
    }
}
