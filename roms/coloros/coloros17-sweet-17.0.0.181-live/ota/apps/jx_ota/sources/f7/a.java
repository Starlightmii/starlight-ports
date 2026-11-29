package f7;

import androidx.view.e;
import c7.o;
import d7.d;
import d7.f;
import j7.u2;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f8859a = 0;

    static {
        d[] dVarArr = {new d(9, c7.d.class)};
        HashMap map = new HashMap();
        d dVar = dVarArr[0];
        boolean zContainsKey = map.containsKey(dVar.f8486a);
        Class cls = dVar.f8486a;
        if (zContainsKey) {
            throw new IllegalArgumentException(e.j(cls, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
        }
        map.put(cls, dVar);
        Class cls2 = dVarArr[0].f8486a;
        Collections.unmodifiableMap(map);
        int i9 = u2.CONFIG_NAME_FIELD_NUMBER;
        try {
            o.f(new f(8), true);
            o.g(new c());
        } catch (GeneralSecurityException e3) {
            throw new ExceptionInInitializerError(e3);
        }
    }
}
