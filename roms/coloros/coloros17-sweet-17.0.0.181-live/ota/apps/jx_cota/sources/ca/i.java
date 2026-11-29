package ca;

import ka.p;
import ka.q;

/* JADX INFO: loaded from: classes.dex */
public abstract class i extends c implements ka.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2738a;

    public i(aa.f fVar) {
        super(fVar);
        this.f2738a = 2;
    }

    @Override // ka.g
    public int getArity() {
        return this.f2738a;
    }

    @Override // ca.a
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        p.f6749a.getClass();
        String strA = q.a(this);
        ka.i.d(strA, "renderLambdaToString(...)");
        return strA;
    }
}
