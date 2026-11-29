package ca;

import ka.p;
import ka.q;

/* JADX INFO: loaded from: classes.dex */
public abstract class h extends g implements ka.g {
    private final int arity;

    public h(aa.f fVar) {
        super(fVar);
        this.arity = 2;
    }

    @Override // ka.g
    public int getArity() {
        return this.arity;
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
