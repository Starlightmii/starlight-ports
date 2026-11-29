package org.apache.commons.io.function;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q implements IOPredicate, IOFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7764a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7765b;

    public /* synthetic */ q(int i7, Object obj) {
        this.f7764a = i7;
        this.f7765b = obj;
    }

    @Override // org.apache.commons.io.function.IOFunction
    public Object apply(Object obj) {
        return ((IOBaseStream) this.f7765b).onClose((IORunnable) obj);
    }

    @Override // org.apache.commons.io.function.IOPredicate
    public boolean test(Object obj) {
        int i7 = this.f7764a;
        Object obj2 = this.f7765b;
        switch (i7) {
            case 0:
                return ((IOPredicate) obj2).lambda$negate$3(obj);
            default:
                return obj2.equals(obj);
        }
    }
}
