package androidx.window.core;

import kotlin.Metadata;
import kotlin.jvm.internal.j;
import sf.b;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003¨\u0006\u0004"}, d2 = {"Landroidx/window/core/ValidSpecification;", "", "T", "Landroidx/window/core/SpecificationComputer;", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class ValidSpecification<T> extends SpecificationComputer<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f2459b;
    public final String c;
    public final VerificationMode d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Logger f2460e;

    public ValidSpecification(Object value, String tag, VerificationMode verificationMode, Logger logger) {
        j.g(value, "value");
        j.g(tag, "tag");
        this.f2459b = value;
        this.c = tag;
        this.d = verificationMode;
        this.f2460e = logger;
    }

    @Override // androidx.window.core.SpecificationComputer
    /* JADX INFO: renamed from: a, reason: from getter */
    public final Object getF2459b() {
        return this.f2459b;
    }

    @Override // androidx.window.core.SpecificationComputer
    public final SpecificationComputer c(String str, b condition) {
        j.g(condition, "condition");
        return ((Boolean) condition.invoke(this.f2459b)).booleanValue() ? this : new FailedSpecification(this.f2459b, this.c, str, this.f2460e, this.d);
    }
}
