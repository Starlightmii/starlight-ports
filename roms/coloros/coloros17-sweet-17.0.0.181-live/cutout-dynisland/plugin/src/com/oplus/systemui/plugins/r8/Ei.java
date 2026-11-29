package com.oplus.systemui.plugins.r8;

/* JADX INFO: loaded from: classes.dex */
public final class Ei implements Comparable {
    public C0131dm b;
    public final /* synthetic */ Fi c;

    public Ei(Fi fi) {
        this.c = fi;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.b.b - ((C0131dm) obj).b;
    }

    public final String toString() {
        String string = "[ ";
        if (this.b != null) {
            for (int i = 0; i < 9; i++) {
                StringBuilder sbM = com.heytap.log.a.m(string);
                sbM.append(this.b.h[i]);
                sbM.append(" ");
                string = sbM.toString();
            }
        }
        return string + "] " + this.b;
    }
}
