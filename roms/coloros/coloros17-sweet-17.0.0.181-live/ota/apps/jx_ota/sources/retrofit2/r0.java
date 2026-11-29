package retrofit2;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class r0 implements ParameterizedType {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Type f12897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Type f12898b;
    public final Type[] c;

    public r0(Type type, Type type2, Type... typeArr) {
        if (type2 instanceof Class) {
            if ((type == null) != (((Class) type2).getEnclosingClass() == null)) {
                throw new IllegalArgumentException();
            }
        }
        for (Type type3 : typeArr) {
            Objects.requireNonNull(type3, "typeArgument == null");
            o.b(type3);
        }
        this.f12897a = type;
        this.f12898b = type2;
        this.c = (Type[]) typeArr.clone();
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ParameterizedType) && o.c(this, (ParameterizedType) obj);
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type[] getActualTypeArguments() {
        return (Type[]) this.c.clone();
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getOwnerType() {
        return this.f12897a;
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getRawType() {
        return this.f12898b;
    }

    public final int hashCode() {
        int iHashCode = Arrays.hashCode(this.c) ^ this.f12898b.hashCode();
        Type type = this.f12897a;
        return (type != null ? type.hashCode() : 0) ^ iHashCode;
    }

    public final String toString() {
        Type[] typeArr = this.c;
        int length = typeArr.length;
        Type type = this.f12898b;
        if (length == 0) {
            return o.p(type);
        }
        StringBuilder sb2 = new StringBuilder((typeArr.length + 1) * 30);
        sb2.append(o.p(type));
        sb2.append("<");
        sb2.append(o.p(typeArr[0]));
        for (int i9 = 1; i9 < typeArr.length; i9++) {
            sb2.append(", ");
            sb2.append(o.p(typeArr[i9]));
        }
        sb2.append(">");
        return sb2.toString();
    }
}
