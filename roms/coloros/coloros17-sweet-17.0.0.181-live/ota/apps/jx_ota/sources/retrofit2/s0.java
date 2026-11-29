package retrofit2;

import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;

/* JADX INFO: loaded from: classes2.dex */
public final class s0 implements WildcardType {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Type f12905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Type f12906b;

    public s0(Type[] typeArr, Type[] typeArr2) {
        if (typeArr2.length > 1) {
            throw new IllegalArgumentException();
        }
        if (typeArr.length != 1) {
            throw new IllegalArgumentException();
        }
        if (typeArr2.length != 1) {
            typeArr[0].getClass();
            o.b(typeArr[0]);
            this.f12906b = null;
            this.f12905a = typeArr[0];
            return;
        }
        typeArr2[0].getClass();
        o.b(typeArr2[0]);
        if (typeArr[0] != Object.class) {
            throw new IllegalArgumentException();
        }
        this.f12906b = typeArr2[0];
        this.f12905a = Object.class;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof WildcardType) && o.c(this, (WildcardType) obj);
    }

    @Override // java.lang.reflect.WildcardType
    public final Type[] getLowerBounds() {
        Type type = this.f12906b;
        return type != null ? new Type[]{type} : o.f12891a;
    }

    @Override // java.lang.reflect.WildcardType
    public final Type[] getUpperBounds() {
        return new Type[]{this.f12905a};
    }

    public final int hashCode() {
        Type type = this.f12906b;
        return (this.f12905a.hashCode() + 31) ^ (type != null ? type.hashCode() + 31 : 1);
    }

    public final String toString() {
        Type type = this.f12906b;
        if (type != null) {
            return "? super " + o.p(type);
        }
        Type type2 = this.f12905a;
        if (type2 == Object.class) {
            return "?";
        }
        return "? extends " + o.p(type2);
    }
}
