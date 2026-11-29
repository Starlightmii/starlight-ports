package com.oplus.systemui.plugins.shared.template.component.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class x implements C {
    public final List a;
    public final CharSequence b;
    public final int c;

    public x(List textVariants, CharSequence label, int i) {
        Intrinsics.checkNotNullParameter(textVariants, "textVariants");
        Intrinsics.checkNotNullParameter(label, "label");
        this.a = textVariants;
        this.b = label;
        this.c = i;
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.model.C
    public final CharSequence a() {
        return this.b;
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.model.C
    public final Integer b() {
        return Integer.valueOf(this.c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return Intrinsics.areEqual(this.a, xVar.a) && Intrinsics.areEqual(this.b, xVar.b) && this.c == xVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Text(textVariants=");
        sb.append(this.a);
        sb.append(", label=");
        sb.append((Object) this.b);
        sb.append(", semanticStyle=");
        return com.heytap.log.a.i(sb, this.c, ")");
    }
}
