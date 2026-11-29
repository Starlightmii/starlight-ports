package com.oplus.systemui.plugins.shared.template.component.view;

import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public abstract class i {
    public float a;
    public float b;
    public final int c;

    public i(int i, float f, float f2) {
        this.a = f;
        this.b = f2;
        this.c = i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && Intrinsics.areEqual(getClass(), obj.getClass())) {
            i iVar = (i) obj;
            if (Float.compare(this.a, iVar.a) == 0 && Float.compare(this.b, iVar.b) == 0 && this.c == iVar.c) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(Float.valueOf(this.a), Float.valueOf(this.b), Integer.valueOf(this.c));
    }
}
