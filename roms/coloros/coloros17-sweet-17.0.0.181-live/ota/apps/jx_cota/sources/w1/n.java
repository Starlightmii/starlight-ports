package w1;

import java.io.Closeable;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class n implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f9916a = new n();

    @Override // w1.r
    public final Object b(v1.b bVar, Type type, Object obj) {
        if (!(type instanceof GenericArrayType)) {
            return (!(type instanceof Class) || type == Object.class || type == Serializable.class || type == Cloneable.class || type == Closeable.class || type == Comparable.class) ? bVar.I(obj) : bVar.M(null, type);
        }
        Type genericComponentType = ((GenericArrayType) type).getGenericComponentType();
        if (genericComponentType instanceof TypeVariable) {
            genericComponentType = ((TypeVariable) genericComponentType).getBounds()[0];
        }
        ArrayList arrayList = new ArrayList();
        bVar.K(genericComponentType, arrayList, null);
        Object[] objArr = (Object[]) Array.newInstance((Class<?>) b2.q.M(genericComponentType), arrayList.size());
        arrayList.toArray(objArr);
        return objArr;
    }

    @Override // w1.r
    public final int d() {
        return 12;
    }
}
