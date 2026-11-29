package kotlinx.coroutines;

/* JADX INFO: loaded from: classes2.dex */
public final class x extends kotlin.coroutines.a {
    public static final v c = new v();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f11262b;

    public x(String str) {
        super(c);
        this.f11262b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof x) && kotlin.jvm.internal.j.b(this.f11262b, ((x) obj).f11262b);
    }

    public final int hashCode() {
        return this.f11262b.hashCode();
    }

    public final String toString() {
        return androidx.view.e.o(new StringBuilder("CoroutineName("), this.f11262b, ')');
    }
}
