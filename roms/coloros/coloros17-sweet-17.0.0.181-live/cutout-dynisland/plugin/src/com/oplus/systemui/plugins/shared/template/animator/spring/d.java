package com.oplus.systemui.plugins.shared.template.animator.spring;

/* JADX INFO: loaded from: classes.dex */
public final class d {
    public final float a;
    public final float b;
    public final float c;

    public /* synthetic */ d(float f, float f2) {
        this(f, f2, 0.001f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Float.compare(this.a, dVar.a) == 0 && Float.compare(this.b, dVar.b) == 0 && Float.compare(this.c, dVar.c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + com.heytap.log.a.b(this.b, Float.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return "SpringConfig(response=" + this.a + ", bounce=" + this.b + ", minimumVisibleChange=" + this.c + ")";
    }

    public d(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
    }
}
