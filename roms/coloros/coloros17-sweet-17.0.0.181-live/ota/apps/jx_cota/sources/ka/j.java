package ka;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public abstract class j implements g, Serializable {
    private final int arity;

    public j(int i7) {
        this.arity = i7;
    }

    @Override // ka.g
    public int getArity() {
        return this.arity;
    }

    public String toString() {
        p.f6749a.getClass();
        String strA = q.a(this);
        i.d(strA, "renderLambdaToString(...)");
        return strA;
    }
}
