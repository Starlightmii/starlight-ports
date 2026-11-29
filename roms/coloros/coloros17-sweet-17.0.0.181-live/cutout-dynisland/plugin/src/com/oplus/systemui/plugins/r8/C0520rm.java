package com.oplus.systemui.plugins.r8;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.rm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0520rm {
    public C0390n3 a;
    public C0390n3 b;
    public final defpackage.c c;
    public float d;
    public float e;

    public C0520rm() {
        defpackage.c cVar = new defpackage.c();
        this.c = cVar;
        cVar.b = 0.0f;
        cVar.c = 0.0f;
        this.d = 6.0f;
        this.e = 0.8f;
    }

    public final String toString() {
        return "SpringDef{target=" + this.c + ", frequencyHz=" + this.d + ", dampingRatio=" + this.e + "}@" + hashCode();
    }
}
