package com.oplus.systemui.plugins.shared.template.component.view.progressBar;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class e {
    public final ArrayList a;
    public final List b;
    public final float c;

    public e(ArrayList progressDrawableParts, List finalDrawableParts, float f) {
        Intrinsics.checkNotNullParameter(progressDrawableParts, "progressDrawableParts");
        Intrinsics.checkNotNullParameter(finalDrawableParts, "finalDrawableParts");
        this.a = progressDrawableParts;
        this.b = finalDrawableParts;
        this.c = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.areEqual(this.a, eVar.a) && Intrinsics.areEqual(this.b, eVar.b) && Float.compare(this.c, eVar.c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "PartsLayoutResult(progressDrawableParts=" + this.a + ", finalDrawableParts=" + this.b + ", trackerTransX=" + this.c + ")";
    }
}
