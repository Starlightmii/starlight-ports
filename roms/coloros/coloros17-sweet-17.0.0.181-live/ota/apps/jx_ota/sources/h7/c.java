package h7;

import c7.j;
import c7.o;
import d7.f;
import j7.u2;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    static {
        d7.d[] dVarArr = {new d7.d(11, j.class)};
        HashMap map = new HashMap();
        d7.d dVar = dVarArr[0];
        boolean zContainsKey = map.containsKey(dVar.f8486a);
        Class cls = dVar.f8486a;
        if (zContainsKey) {
            throw new IllegalArgumentException(androidx.view.e.j(cls, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
        }
        map.put(cls, dVar);
        Class cls2 = dVarArr[0].f8486a;
        Collections.unmodifiableMap(map);
        int i9 = u2.CONFIG_NAME_FIELD_NUMBER;
        try {
            a();
        } catch (GeneralSecurityException e3) {
            throw new ExceptionInInitializerError(e3);
        }
    }

    public static void a() {
        o.f(new f(10), true);
        o.f(new f(j7.c.class, new d7.d[]{new d7.d(10, j.class)}), true);
        o.g(new e());
    }
}
