package kotlinx.coroutines.internal;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ServiceConfigurationError;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Collection f11158a;

    static {
        try {
            Iterator it = Arrays.asList(new xf.b()).iterator();
            kotlin.jvm.internal.j.g(it, "<this>");
            f11158a = kotlin.sequences.n.c0(new kotlin.sequences.a(new kotlin.collections.u(it, 3)));
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }
}
