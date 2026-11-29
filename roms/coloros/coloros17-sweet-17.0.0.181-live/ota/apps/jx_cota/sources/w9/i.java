package w9;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class i implements c, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ka.j f10210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Object f10211b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f10212c;

    /* JADX WARN: Multi-variable type inference failed */
    public i(ja.a aVar) {
        ka.i.e(aVar, "initializer");
        this.f10210a = (ka.j) aVar;
        this.f10211b = j.f10213a;
        this.f10212c = this;
    }

    private final Object writeReplace() {
        return new b(getValue());
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [ja.a, java.lang.Object, ka.j] */
    @Override // w9.c
    public final Object getValue() {
        Object objInvoke;
        Object obj = this.f10211b;
        j jVar = j.f10213a;
        if (obj != jVar) {
            return obj;
        }
        synchronized (this.f10212c) {
            objInvoke = this.f10211b;
            if (objInvoke == jVar) {
                ?? r5 = this.f10210a;
                ka.i.b(r5);
                objInvoke = r5.invoke();
                this.f10211b = objInvoke;
                this.f10210a = null;
            }
        }
        return objInvoke;
    }

    public final String toString() {
        return this.f10211b != j.f10213a ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
