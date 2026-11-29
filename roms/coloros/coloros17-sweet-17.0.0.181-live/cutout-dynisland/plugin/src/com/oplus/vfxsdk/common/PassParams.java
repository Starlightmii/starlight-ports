package com.oplus.vfxsdk.common;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class PassParams {
    private final UniformValue[] uniformPrams;

    public PassParams(UniformValue[] uniformPrams) {
        Intrinsics.checkNotNullParameter(uniformPrams, "uniformPrams");
        this.uniformPrams = uniformPrams;
    }

    public static /* synthetic */ PassParams copy$default(PassParams passParams, UniformValue[] uniformValueArr, int i, Object obj) {
        if ((i & 1) != 0) {
            uniformValueArr = passParams.uniformPrams;
        }
        return passParams.copy(uniformValueArr);
    }

    public final UniformValue[] component1() {
        return this.uniformPrams;
    }

    public final PassParams copy(UniformValue[] uniformPrams) {
        Intrinsics.checkNotNullParameter(uniformPrams, "uniformPrams");
        return new PassParams(uniformPrams);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PassParams) && Intrinsics.areEqual(this.uniformPrams, ((PassParams) obj).uniformPrams);
    }

    public final UniformValue[] getUniformPrams() {
        return this.uniformPrams;
    }

    public int hashCode() {
        return Arrays.hashCode(this.uniformPrams);
    }

    public String toString() {
        return com.heytap.log.a.C("PassParams(uniformPrams=", Arrays.toString(this.uniformPrams), ")");
    }
}
