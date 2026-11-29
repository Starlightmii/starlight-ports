package com.oplus.systemui.plugins.shared.template.component.view.progressBar;

import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends a {
    public final boolean d;

    public c(float f, float f2, int i, boolean z) {
        super(i, f, f2);
        this.d = z;
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.view.progressBar.a
    public final boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.systemui.plugins.shared.template.component.view.progressBar.DrawableSegment");
        return this.d == ((c) obj).d;
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.view.progressBar.a
    public final int hashCode() {
        return Objects.hash(Integer.valueOf(super.hashCode()), Boolean.valueOf(this.d));
    }

    public final String toString() {
        return "Segment(start=" + this.a + ", end=" + this.b + ", color=" + this.c + ", faded=" + this.d + ")";
    }
}
