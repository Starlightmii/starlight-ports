package retrofit2;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Method f12885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f12886b;

    public n(Method method, ArrayList arrayList) {
        this.f12885a = method;
        this.f12886b = Collections.unmodifiableList(arrayList);
    }

    public final String toString() {
        Method method = this.f12885a;
        return String.format("%s.%s() %s", method.getDeclaringClass().getName(), method.getName(), this.f12886b);
    }
}
