package com.oplus.systemui.plugins.r8;

/* JADX INFO: loaded from: classes.dex */
public final class Lo {
    public float a = 0.0f;
    public float b = 0.0f;
    public final defpackage.c c = new defpackage.c();
    public final defpackage.c d = new defpackage.c();
    public final defpackage.c e = new defpackage.c(5, 1.0f, 1.0f);
    public final defpackage.c f = new defpackage.c();
    public final defpackage.c g;

    public Lo() {
        defpackage.c cVar = new defpackage.c(4);
        cVar.b = 0.0f;
        cVar.c = 0.0f;
        this.g = cVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("UIItem{mTarget=null, size=( ");
        sb.append(this.a);
        sb.append(",");
        sb.append(this.b);
        sb.append("), startPos =:");
        sb.append(this.d);
        sb.append(", startVel =:");
        defpackage.c cVar = this.f;
        sb.append(cVar);
        sb.append(", mMoveTarget =:");
        sb.append(this.c);
        sb.append(", mStartScale =:");
        sb.append(this.e);
        sb.append(", mStartVelocity =:");
        sb.append(cVar);
        sb.append(", mTransform =:");
        sb.append(this.g);
        sb.append("}@");
        sb.append(hashCode());
        return sb.toString();
    }
}
