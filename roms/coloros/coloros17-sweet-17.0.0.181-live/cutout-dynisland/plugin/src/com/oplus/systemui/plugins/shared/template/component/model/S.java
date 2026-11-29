package com.oplus.systemui.plugins.shared.template.component.model;

import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class S {
    public final LinkedHashMap a;
    public final LinkedHashMap b;

    public S(LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2) {
        this.a = linkedHashMap;
        this.b = linkedHashMap2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof S)) {
            return false;
        }
        S s = (S) obj;
        return Intrinsics.areEqual(this.a, s.a) && Intrinsics.areEqual(this.b, s.b);
    }

    public final int hashCode() {
        LinkedHashMap linkedHashMap = this.a;
        int iHashCode = (linkedHashMap == null ? 0 : linkedHashMap.hashCode()) * 31;
        LinkedHashMap linkedHashMap2 = this.b;
        return iHashCode + (linkedHashMap2 != null ? linkedHashMap2.hashCode() : 0);
    }

    public final String toString() {
        return "SwitchModel(thumbTint=" + this.a + ", trackTint=" + this.b + ")";
    }
}
