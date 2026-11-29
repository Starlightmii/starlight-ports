package retrofit2;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes2.dex */
public final class q0 implements GenericArrayType {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Type f12895a;

    public q0(Type type) {
        this.f12895a = type;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof GenericArrayType) && o.c(this, (GenericArrayType) obj);
    }

    @Override // java.lang.reflect.GenericArrayType
    public final Type getGenericComponentType() {
        return this.f12895a;
    }

    public final int hashCode() {
        return this.f12895a.hashCode();
    }

    public final String toString() {
        return o.p(this.f12895a) + "[]";
    }
}
