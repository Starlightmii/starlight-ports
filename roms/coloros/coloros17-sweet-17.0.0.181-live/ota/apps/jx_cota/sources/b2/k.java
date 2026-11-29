package b2;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class k implements ParameterizedType {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Type[] f2491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Type f2492b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Type f2493c;

    public k(Type[] typeArr, Type type, Type type2) {
        this.f2491a = typeArr;
        this.f2492b = type;
        this.f2493c = type2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && k.class == obj.getClass()) {
            k kVar = (k) obj;
            if (!Arrays.equals(this.f2491a, kVar.f2491a)) {
                return false;
            }
            Type type = kVar.f2492b;
            Type type2 = this.f2492b;
            if (type2 == null ? type != null : !type2.equals(type)) {
                return false;
            }
            Type type3 = kVar.f2493c;
            Type type4 = this.f2493c;
            if (type4 != null) {
                return type4.equals(type3);
            }
            if (type3 == null) {
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type[] getActualTypeArguments() {
        return this.f2491a;
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getOwnerType() {
        return this.f2492b;
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getRawType() {
        return this.f2493c;
    }

    public final int hashCode() {
        Type[] typeArr = this.f2491a;
        int iHashCode = (typeArr != null ? Arrays.hashCode(typeArr) : 0) * 31;
        Type type = this.f2492b;
        int iHashCode2 = (iHashCode + (type != null ? type.hashCode() : 0)) * 31;
        Type type2 = this.f2493c;
        return iHashCode2 + (type2 != null ? type2.hashCode() : 0);
    }
}
