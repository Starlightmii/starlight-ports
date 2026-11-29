package j1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f6432c = new e("COMPOSITION");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f6433a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public f f6434b;

    public e(String... strArr) {
        this.f6433a = Arrays.asList(strArr);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x007e A[RETURN] */
    public final boolean a(int i7, String str) {
        List list = this.f6433a;
        if (i7 < list.size()) {
            boolean z10 = i7 == list.size() - 1;
            String str2 = (String) list.get(i7);
            if (!str2.equals("**")) {
                boolean z11 = str2.equals(str) || str2.equals("*");
                if ((z10 || (i7 == list.size() - 2 && ((String) a0.c.j(list, 1)).equals("**"))) && z11) {
                    return true;
                }
            } else {
                if (z10 || !((String) list.get(i7 + 1)).equals(str)) {
                    if (!z10) {
                        int i10 = i7 + 1;
                        if (i10 >= list.size() - 1) {
                            return ((String) list.get(i10)).equals(str);
                        }
                    }
                    return true;
                }
                if (i7 == list.size() - 2 || (i7 == list.size() - 3 && ((String) a0.c.j(list, 1)).equals("**"))) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int b(int i7, String str) {
        if ("__container".equals(str)) {
            return 0;
        }
        List list = this.f6433a;
        if (((String) list.get(i7)).equals("**")) {
            return (i7 != list.size() - 1 && ((String) list.get(i7 + 1)).equals(str)) ? 2 : 0;
        }
        return 1;
    }

    public final boolean c(int i7, String str) {
        if ("__container".equals(str)) {
            return true;
        }
        List list = this.f6433a;
        if (i7 >= list.size()) {
            return false;
        }
        return ((String) list.get(i7)).equals(str) || ((String) list.get(i7)).equals("**") || ((String) list.get(i7)).equals("*");
    }

    public final boolean d(int i7, String str) {
        if ("__container".equals(str)) {
            return true;
        }
        List list = this.f6433a;
        return i7 < list.size() - 1 || ((String) list.get(i7)).equals("**");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && e.class == obj.getClass()) {
            e eVar = (e) obj;
            if (!this.f6433a.equals(eVar.f6433a)) {
                return false;
            }
            f fVar = this.f6434b;
            if (fVar != null) {
                return fVar.equals(eVar.f6434b);
            }
            if (eVar.f6434b == null) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f6433a.hashCode() * 31;
        f fVar = this.f6434b;
        return iHashCode + (fVar != null ? fVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("KeyPath{keys=");
        sb.append(this.f6433a);
        sb.append(",resolved=");
        sb.append(this.f6434b != null);
        sb.append('}');
        return sb.toString();
    }

    public e(e eVar) {
        this.f6433a = new ArrayList(eVar.f6433a);
        this.f6434b = eVar.f6434b;
    }
}
