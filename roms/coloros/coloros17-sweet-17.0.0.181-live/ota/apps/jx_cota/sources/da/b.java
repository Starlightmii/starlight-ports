package da;

import java.io.Serializable;
import ka.i;
import x9.e;

/* JADX INFO: loaded from: classes.dex */
public final class b extends e implements a, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Enum[] f5507a;

    public b(Enum[] enumArr) {
        this.f5507a = enumArr;
    }

    private final Object writeReplace() {
        return new c(this.f5507a);
    }

    @Override // x9.a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (!(obj instanceof Enum)) {
            return false;
        }
        Enum r5 = (Enum) obj;
        i.e(r5, "element");
        Enum[] enumArr = this.f5507a;
        int iOrdinal = r5.ordinal();
        return ((iOrdinal < 0 || iOrdinal > enumArr.length - 1) ? null : enumArr[iOrdinal]) == r5;
    }

    @Override // java.util.List
    public final Object get(int i7) {
        x9.b bVar = e.Companion;
        Enum[] enumArr = this.f5507a;
        int length = enumArr.length;
        bVar.getClass();
        x9.b.a(i7, length);
        return enumArr[i7];
    }

    @Override // x9.a
    public final int getSize() {
        return this.f5507a.length;
    }

    @Override // x9.e, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r5 = (Enum) obj;
        i.e(r5, "element");
        int iOrdinal = r5.ordinal();
        Enum[] enumArr = this.f5507a;
        if (((iOrdinal < 0 || iOrdinal > enumArr.length + (-1)) ? null : enumArr[iOrdinal]) == r5) {
            return iOrdinal;
        }
        return -1;
    }

    @Override // x9.e, java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r5 = (Enum) obj;
        i.e(r5, "element");
        return indexOf(r5);
    }
}
