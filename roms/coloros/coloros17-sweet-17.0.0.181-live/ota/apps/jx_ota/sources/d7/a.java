package d7;

import c7.o;
import j7.u2;
import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;
import java.util.Collections;
import java.util.HashMap;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    static {
        d[] dVarArr = {new d(0, c7.a.class)};
        HashMap map = new HashMap();
        for (int i9 = 0; i9 < 1; i9++) {
            d dVar = dVarArr[i9];
            boolean zContainsKey = map.containsKey(dVar.f8486a);
            Class cls = dVar.f8486a;
            if (zContainsKey) {
                throw new IllegalArgumentException(androidx.view.e.j(cls, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
            }
            map.put(cls, dVar);
        }
        Class cls2 = dVarArr[0].f8486a;
        Collections.unmodifiableMap(map);
        d[] dVarArr2 = {new d(3, c7.a.class)};
        HashMap map2 = new HashMap();
        d dVar2 = dVarArr2[0];
        boolean zContainsKey2 = map2.containsKey(dVar2.f8486a);
        Class cls3 = dVar2.f8486a;
        if (zContainsKey2) {
            throw new IllegalArgumentException(androidx.view.e.j(cls3, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
        }
        map2.put(cls3, dVar2);
        Class cls4 = dVarArr2[0].f8486a;
        Collections.unmodifiableMap(map2);
        d[] dVarArr3 = {new d(4, c7.a.class)};
        HashMap map3 = new HashMap();
        d dVar3 = dVarArr3[0];
        boolean zContainsKey3 = map3.containsKey(dVar3.f8486a);
        Class cls5 = dVar3.f8486a;
        if (zContainsKey3) {
            throw new IllegalArgumentException(androidx.view.e.j(cls5, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
        }
        map3.put(cls5, dVar3);
        Class cls6 = dVarArr3[0].f8486a;
        Collections.unmodifiableMap(map3);
        d[] dVarArr4 = {new d(2, c7.a.class)};
        HashMap map4 = new HashMap();
        d dVar4 = dVarArr4[0];
        boolean zContainsKey4 = map4.containsKey(dVar4.f8486a);
        Class cls7 = dVar4.f8486a;
        if (zContainsKey4) {
            throw new IllegalArgumentException(androidx.view.e.j(cls7, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
        }
        map4.put(cls7, dVar4);
        Class cls8 = dVarArr4[0].f8486a;
        Collections.unmodifiableMap(map4);
        d[] dVarArr5 = {new d(6, c7.a.class)};
        HashMap map5 = new HashMap();
        d dVar5 = dVarArr5[0];
        boolean zContainsKey5 = map5.containsKey(dVar5.f8486a);
        Class cls9 = dVar5.f8486a;
        if (zContainsKey5) {
            throw new IllegalArgumentException(androidx.view.e.j(cls9, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
        }
        map5.put(cls9, dVar5);
        Class cls10 = dVarArr5[0].f8486a;
        Collections.unmodifiableMap(map5);
        d[] dVarArr6 = {new d(7, c7.a.class)};
        HashMap map6 = new HashMap();
        d dVar6 = dVarArr6[0];
        boolean zContainsKey6 = map6.containsKey(dVar6.f8486a);
        Class cls11 = dVar6.f8486a;
        if (zContainsKey6) {
            throw new IllegalArgumentException(androidx.view.e.j(cls11, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
        }
        map6.put(cls11, dVar6);
        Class cls12 = dVarArr6[0].f8486a;
        Collections.unmodifiableMap(map6);
        d[] dVarArr7 = {new d(5, c7.a.class)};
        HashMap map7 = new HashMap();
        d dVar7 = dVarArr7[0];
        boolean zContainsKey7 = map7.containsKey(dVar7.f8486a);
        Class cls13 = dVar7.f8486a;
        if (zContainsKey7) {
            throw new IllegalArgumentException(androidx.view.e.j(cls13, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
        }
        map7.put(cls13, dVar7);
        Class cls14 = dVarArr7[0].f8486a;
        Collections.unmodifiableMap(map7);
        d[] dVarArr8 = {new d(8, c7.a.class)};
        HashMap map8 = new HashMap();
        d dVar8 = dVarArr8[0];
        boolean zContainsKey8 = map8.containsKey(dVar8.f8486a);
        Class cls15 = dVar8.f8486a;
        if (zContainsKey8) {
            throw new IllegalArgumentException(androidx.view.e.j(cls15, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
        }
        map8.put(cls15, dVar8);
        Class cls16 = dVarArr8[0].f8486a;
        Collections.unmodifiableMap(map8);
        int i10 = u2.CONFIG_NAME_FIELD_NUMBER;
        try {
            a();
        } catch (GeneralSecurityException e3) {
            throw new ExceptionInInitializerError(e3);
        }
    }

    public static void a() {
        h7.c.a();
        o.f(new f(0), true);
        o.f(new f(1), true);
        o.f(new f(2), true);
        try {
            Cipher.getInstance("AES/GCM-SIV/NoPadding");
            o.f(new f(3), true);
        } catch (NoSuchAlgorithmException | NoSuchPaddingException unused) {
        }
        o.f(new f(4), true);
        o.f(new f(5), true);
        o.f(new f(6), true);
        o.f(new f(7), true);
        o.g(new c());
    }
}
