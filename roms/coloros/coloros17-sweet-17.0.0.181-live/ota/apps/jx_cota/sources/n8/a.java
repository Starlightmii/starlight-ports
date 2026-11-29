package n8;

import ka.i;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m8.a f7342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Integer f7343b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return i.a(this.f7342a, aVar.f7342a) && i.a(this.f7343b, aVar.f7343b);
    }

    public final int hashCode() {
        m8.a aVar = this.f7342a;
        int iHashCode = (aVar == null ? 0 : aVar.hashCode()) * 31;
        Integer num = this.f7343b;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "ComponentCheckResult(component=" + this.f7342a + ", checkResult=" + this.f7343b + ')';
    }
}
