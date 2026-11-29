package n8;

import ka.i;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f7344a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f7345b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return i.a(this.f7344a, bVar.f7344a) && i.a(this.f7345b, bVar.f7345b);
    }

    public final int hashCode() {
        String str = this.f7344a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f7345b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return "EncryptedData(cipher=" + this.f7344a + ", iv=" + this.f7345b + ')';
    }
}
