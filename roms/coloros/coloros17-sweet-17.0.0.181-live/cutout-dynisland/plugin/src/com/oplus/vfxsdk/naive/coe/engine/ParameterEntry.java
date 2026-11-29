package com.oplus.vfxsdk.naive.coe.engine;

import com.heytap.log.a;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class ParameterEntry<T> {
    private final boolean fromAnimator;
    private final int layerIndex;
    private final String paraName;
    private final int passIndex;
    private final T[] values;

    public ParameterEntry(int i, String paraName, boolean z, int i2, T[] values) {
        Intrinsics.checkNotNullParameter(paraName, "paraName");
        Intrinsics.checkNotNullParameter(values, "values");
        this.passIndex = i;
        this.paraName = paraName;
        this.fromAnimator = z;
        this.layerIndex = i2;
        this.values = values;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ParameterEntry copy$default(ParameterEntry parameterEntry, int i, String str, boolean z, int i2, Object[] objArr, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = parameterEntry.passIndex;
        }
        if ((i3 & 2) != 0) {
            str = parameterEntry.paraName;
        }
        if ((i3 & 4) != 0) {
            z = parameterEntry.fromAnimator;
        }
        if ((i3 & 8) != 0) {
            i2 = parameterEntry.layerIndex;
        }
        if ((i3 & 16) != 0) {
            objArr = parameterEntry.values;
        }
        Object[] objArr2 = objArr;
        boolean z2 = z;
        return parameterEntry.copy(i, str, z2, i2, objArr2);
    }

    public final int component1() {
        return this.passIndex;
    }

    public final String component2() {
        return this.paraName;
    }

    public final boolean component3() {
        return this.fromAnimator;
    }

    public final int component4() {
        return this.layerIndex;
    }

    public final T[] component5() {
        return this.values;
    }

    public final ParameterEntry<T> copy(int i, String paraName, boolean z, int i2, T[] values) {
        Intrinsics.checkNotNullParameter(paraName, "paraName");
        Intrinsics.checkNotNullParameter(values, "values");
        return new ParameterEntry<>(i, paraName, z, i2, values);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ParameterEntry)) {
            return false;
        }
        ParameterEntry parameterEntry = (ParameterEntry) obj;
        return this.passIndex == parameterEntry.passIndex && Intrinsics.areEqual(this.paraName, parameterEntry.paraName) && this.fromAnimator == parameterEntry.fromAnimator && this.layerIndex == parameterEntry.layerIndex && Intrinsics.areEqual(this.values, parameterEntry.values);
    }

    public final boolean getFromAnimator() {
        return this.fromAnimator;
    }

    public final int getLayerIndex() {
        return this.layerIndex;
    }

    public final String getParaName() {
        return this.paraName;
    }

    public final int getPassIndex() {
        return this.passIndex;
    }

    public final T[] getValues() {
        return this.values;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2, types: [int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    public int hashCode() {
        int iB = AbstractC0517rj.b(Integer.hashCode(this.passIndex) * 31, 31, this.paraName);
        boolean z = this.fromAnimator;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        return Arrays.hashCode(this.values) + a.c(this.layerIndex, (iB + r2) * 31, 31);
    }

    public String toString() {
        int i = this.passIndex;
        String str = this.paraName;
        boolean z = this.fromAnimator;
        int i2 = this.layerIndex;
        String string = Arrays.toString(this.values);
        StringBuilder sb = new StringBuilder("ParameterEntry(passIndex=");
        sb.append(i);
        sb.append(", paraName=");
        sb.append(str);
        sb.append(", fromAnimator=");
        sb.append(z);
        sb.append(", layerIndex=");
        sb.append(i2);
        sb.append(", values=");
        return a.j(sb, string, ")");
    }

    public /* synthetic */ ParameterEntry(int i, String str, boolean z, int i2, Object[] objArr, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, (i3 & 4) != 0 ? false : z, (i3 & 8) != 0 ? 0 : i2, objArr);
    }
}
