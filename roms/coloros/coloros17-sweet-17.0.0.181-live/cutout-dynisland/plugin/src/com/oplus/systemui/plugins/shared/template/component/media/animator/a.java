package com.oplus.systemui.plugins.shared.template.component.media.animator;

/* JADX INFO: loaded from: classes2.dex */
public final class a {
    public final float a;

    public a(float f) {
        this.a = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && Float.compare(this.a, ((a) obj).a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return "Translation(x=" + this.a + ")";
    }
}
