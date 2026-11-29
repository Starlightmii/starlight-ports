package kotlinx.coroutines.internal;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceConfigurationError;
import kotlinx.coroutines.e1;

/* JADX INFO: loaded from: classes2.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e1 f11177a;

    static {
        String property;
        int i9 = s.f11181a;
        Object next = null;
        try {
            property = System.getProperty("kotlinx.coroutines.fast.service.loader");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null) {
            Boolean.parseBoolean(property);
        }
        try {
            Iterator it = Arrays.asList(new xf.a()).iterator();
            kotlin.jvm.internal.j.g(it, "<this>");
            List listC0 = kotlin.sequences.n.c0(new kotlin.sequences.a(new kotlin.collections.u(it, 3)));
            Iterator it2 = listC0.iterator();
            if (it2.hasNext()) {
                next = it2.next();
                if (it2.hasNext()) {
                    int iB = ((xf.a) next).b();
                    do {
                        Object next2 = it2.next();
                        int iB2 = ((xf.a) next2).b();
                        if (iB < iB2) {
                            next = next2;
                            iB = iB2;
                        }
                    } while (it2.hasNext());
                }
            }
            xf.a aVar = (xf.a) next;
            if (aVar != null) {
                try {
                    e1 e1VarA = aVar.a(listC0);
                    if (e1VarA != null) {
                        f11177a = e1VarA;
                        return;
                    }
                } catch (Throwable th) {
                    aVar.c();
                    throw th;
                }
            }
            throw new IllegalStateException("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
        } catch (Throwable th2) {
            throw new ServiceConfigurationError(th2.getMessage(), th2);
        }
    }
}
