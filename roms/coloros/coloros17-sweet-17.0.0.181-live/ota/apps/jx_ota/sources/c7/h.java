package c7;

import com.google.crypto.tink.proto.KeyData$KeyMaterialType;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.w0;
import java.lang.reflect.Array;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f2750a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f2751b;
    public Object c;

    public h(int i9) {
        this.f2751b = new float[i9 * 2];
        this.c = new int[i9];
    }

    public static boolean k(Set set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                return set.size() == set2.size() && set.containsAll(set2);
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    public abstract void a();

    public abstract void b();

    public abstract Object c(int i9, int i10);

    public abstract Map d();

    public abstract int e();

    public abstract int f(Object obj);

    public abstract int g(Object obj);

    public abstract void h(Object obj, Object obj2);

    public abstract void i(int i9);

    public abstract Object j(int i9, Object obj);

    public abstract String l();

    public Object m(w0 w0Var, Class cls) {
        d7.d dVar = (d7.d) ((Map) this.c).get(cls);
        if (dVar != null) {
            return dVar.a(w0Var);
        }
        throw new IllegalArgumentException("Requested primitive class " + cls.getCanonicalName() + " not supported.");
    }

    public abstract void n();

    public abstract g o();

    public abstract KeyData$KeyMaterialType p();

    public abstract w0 q(ByteString byteString);

    public abstract void r(e6.c cVar);

    public abstract void s();

    public abstract void t();

    public Object[] u(int i9, Object[] objArr) {
        int iE = e();
        if (objArr.length < iE) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), iE);
        }
        for (int i10 = 0; i10 < iE; i10++) {
            objArr[i10] = c(i10, i9);
        }
        if (objArr.length > iE) {
            objArr[iE] = null;
        }
        return objArr;
    }

    public abstract void v();

    public abstract void w(w0 w0Var);

    public h(Class cls, d7.d... dVarArr) {
        this.f2750a = cls;
        HashMap map = new HashMap();
        for (d7.d dVar : dVarArr) {
            boolean zContainsKey = map.containsKey(dVar.f8486a);
            Class cls2 = dVar.f8486a;
            if (!zContainsKey) {
                map.put(cls2, dVar);
            } else {
                throw new IllegalArgumentException(androidx.view.e.j(cls2, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
            }
        }
        if (dVarArr.length > 0) {
            this.f2751b = dVarArr[0].f8486a;
        } else {
            this.f2751b = Void.class;
        }
        this.c = Collections.unmodifiableMap(map);
    }
}
