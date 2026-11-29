package d3;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5386a;

    public l(String str) {
        this.f5386a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l) {
            return this.f5386a.equals(((l) obj).f5386a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f5386a.hashCode();
    }

    public final String toString() {
        return a0.c.q(new StringBuilder("StringHeaderFactory{value='"), this.f5386a, "'}");
    }
}
