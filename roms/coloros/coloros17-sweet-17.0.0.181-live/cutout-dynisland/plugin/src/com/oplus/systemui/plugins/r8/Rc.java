package com.oplus.systemui.plugins.r8;

/* JADX INFO: loaded from: classes.dex */
public final class Rc extends Pc {
    public static final Rc e = new Rc(1, 0, 1);

    @Override // com.oplus.systemui.plugins.r8.Pc
    public final boolean equals(Object obj) {
        if (!(obj instanceof Rc)) {
            return false;
        }
        if (isEmpty() && ((Rc) obj).isEmpty()) {
            return true;
        }
        Rc rc = (Rc) obj;
        if (this.b == rc.b) {
            return this.c == rc.c;
        }
        return false;
    }

    @Override // com.oplus.systemui.plugins.r8.Pc
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.b * 31) + this.c;
    }

    @Override // com.oplus.systemui.plugins.r8.Pc
    public final boolean isEmpty() {
        return this.b > this.c;
    }

    @Override // com.oplus.systemui.plugins.r8.Pc
    public final String toString() {
        return this.b + ".." + this.c;
    }
}
