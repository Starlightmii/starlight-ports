package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f12819a;

    @Override // retrofit2.i
    public final j requestBodyConverter(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, n0 n0Var) {
        if (okhttp3.i0.class.isAssignableFrom(o.f(type))) {
            return a.c;
        }
        return null;
    }

    @Override // retrofit2.i
    public final j responseBodyConverter(Type type, Annotation[] annotationArr, n0 n0Var) {
        if (type == okhttp3.m0.class) {
            return o.i(annotationArr, ch.w.class) ? a.d : a.f12811b;
        }
        if (type == Void.class) {
            return a.f12814g;
        }
        if (!this.f12819a || type != kotlin.n.class) {
            return null;
        }
        try {
            return a.f12813f;
        } catch (NoClassDefFoundError unused) {
            this.f12819a = false;
            return null;
        }
    }
}
