package androidx.recyclerview.widget;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1836a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1837b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f1838c;
    public int d;

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            int i7 = this.f1836a;
            if (i7 != aVar.f1836a) {
                return false;
            }
            if (i7 != 8 || Math.abs(this.d - this.f1837b) != 1 || this.d != aVar.f1837b || this.f1837b != aVar.d) {
                if (this.d != aVar.d || this.f1837b != aVar.f1837b) {
                    return false;
                }
                Object obj2 = this.f1838c;
                if (obj2 != null) {
                    if (!obj2.equals(aVar.f1838c)) {
                        return false;
                    }
                } else if (aVar.f1838c != null) {
                    return false;
                }
            }
        }
        return true;
    }

    public final int hashCode() {
        return (((this.f1836a * 31) + this.f1837b) * 31) + this.d;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[");
        int i7 = this.f1836a;
        if (i7 == 1) {
            str = "add";
        } else if (i7 == 2) {
            str = "rm";
        } else if (i7 != 4) {
            str = i7 != 8 ? "??" : "mv";
        } else {
            str = "up";
        }
        sb.append(str);
        sb.append(",s:");
        sb.append(this.f1837b);
        sb.append("c:");
        sb.append(this.d);
        sb.append(",p:");
        sb.append(this.f1838c);
        sb.append("]");
        return sb.toString();
    }
}
