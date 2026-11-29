package androidx.window.core;

import ja.l;
import ka.i;

/* JADX INFO: loaded from: classes.dex */
final class ValidSpecification<T> extends SpecificationComputer<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f2333b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f2334c;
    public final SpecificationComputer.VerificationMode d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Logger f2335e;

    public ValidSpecification(Object obj, String str, SpecificationComputer.VerificationMode verificationMode, Logger logger) {
        i.e(obj, "value");
        i.e(str, "tag");
        this.f2333b = obj;
        this.f2334c = str;
        this.d = verificationMode;
        this.f2335e = logger;
    }

    @Override // androidx.window.core.SpecificationComputer
    public final Object a() {
        return this.f2333b;
    }

    @Override // androidx.window.core.SpecificationComputer
    public final SpecificationComputer c(String str, l lVar) {
        i.e(lVar, "condition");
        Object obj = this.f2333b;
        return ((Boolean) lVar.invoke(obj)).booleanValue() ? this : new FailedSpecification(obj, this.f2334c, str, this.f2335e, this.d);
    }
}
