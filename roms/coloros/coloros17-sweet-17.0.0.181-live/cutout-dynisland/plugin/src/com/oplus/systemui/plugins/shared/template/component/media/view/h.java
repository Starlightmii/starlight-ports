package com.oplus.systemui.plugins.shared.template.component.media.view;

/* JADX INFO: loaded from: classes.dex */
public final class h {
    public int a;
    public int b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.a == hVar.a && this.b == hVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "AnimationState(oldPosition=" + this.a + ", newPosition=" + this.b + ")";
    }
}
