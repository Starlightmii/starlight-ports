package androidx.recyclerview.widget;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2024a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2025b;
    public Object c;
    public int d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        int i9 = this.f2024a;
        if (i9 != aVar.f2024a) {
            return false;
        }
        if (i9 == 8 && Math.abs(this.d - this.f2025b) == 1 && this.d == aVar.f2025b && this.f2025b == aVar.d) {
            return true;
        }
        if (this.d != aVar.d || this.f2025b != aVar.f2025b) {
            return false;
        }
        Object obj2 = this.c;
        if (obj2 != null) {
            if (!obj2.equals(aVar.c)) {
                return false;
            }
        } else if (aVar.c != null) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return (((this.f2024a * 31) + this.f2025b) * 31) + this.d;
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("[");
        int i9 = this.f2024a;
        if (i9 == 1) {
            str = "add";
        } else if (i9 == 2) {
            str = "rm";
        } else if (i9 != 4) {
            str = i9 != 8 ? "??" : "mv";
        } else {
            str = "up";
        }
        sb2.append(str);
        sb2.append(",s:");
        sb2.append(this.f2025b);
        sb2.append("c:");
        sb2.append(this.d);
        sb2.append(",p:");
        sb2.append(this.c);
        sb2.append("]");
        return sb2.toString();
    }
}
