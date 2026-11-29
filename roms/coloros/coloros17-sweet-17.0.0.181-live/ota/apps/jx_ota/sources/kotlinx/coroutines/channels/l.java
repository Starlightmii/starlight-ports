package kotlinx.coroutines.channels;

/* JADX INFO: loaded from: classes2.dex */
public final class l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final k f11048b = new k();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f11049a;

    public static final Throwable a(Object obj) {
        j jVar = obj instanceof j ? (j) obj : null;
        if (jVar != null) {
            return jVar.f11047a;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l) {
            return kotlin.jvm.internal.j.b(this.f11049a, ((l) obj).f11049a);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f11049a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.f11049a;
        if (obj instanceof j) {
            return ((j) obj).toString();
        }
        return "Value(" + obj + ')';
    }
}
