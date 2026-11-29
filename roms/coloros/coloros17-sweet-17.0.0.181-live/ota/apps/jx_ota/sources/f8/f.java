package f8;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class f {
    public static final f c = new f("COMPOSITION");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f8882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public g f8883b;

    public f(String... strArr) {
        this.f8882a = Arrays.asList(strArr);
    }

    public final boolean a(int i9, String str) {
        List list = this.f8882a;
        if (i9 >= list.size()) {
            return false;
        }
        boolean z10 = i9 == list.size() - 1;
        String str2 = (String) list.get(i9);
        if (!str2.equals("**")) {
            return (z10 || (i9 == list.size() + (-2) && ((String) list.get(list.size() - 1)).equals("**"))) && (str2.equals(str) || str2.equals("*"));
        }
        if (!z10 && ((String) list.get(i9 + 1)).equals(str)) {
            return i9 == list.size() + (-2) || (i9 == list.size() + (-3) && ((String) list.get(list.size() - 1)).equals("**"));
        }
        if (z10) {
            return true;
        }
        int i10 = i9 + 1;
        if (i10 < list.size() - 1) {
            return false;
        }
        return ((String) list.get(i10)).equals(str);
    }

    public final int b(int i9, String str) {
        if ("__container".equals(str)) {
            return 0;
        }
        List list = this.f8882a;
        if (((String) list.get(i9)).equals("**")) {
            return (i9 != list.size() - 1 && ((String) list.get(i9 + 1)).equals(str)) ? 2 : 0;
        }
        return 1;
    }

    public final boolean c(int i9, String str) {
        if ("__container".equals(str)) {
            return true;
        }
        List list = this.f8882a;
        if (i9 >= list.size()) {
            return false;
        }
        return ((String) list.get(i9)).equals(str) || ((String) list.get(i9)).equals("**") || ((String) list.get(i9)).equals("*");
    }

    public final boolean d(int i9, String str) {
        if ("__container".equals(str)) {
            return true;
        }
        List list = this.f8882a;
        return i9 < list.size() - 1 || ((String) list.get(i9)).equals("**");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f.class != obj.getClass()) {
            return false;
        }
        f fVar = (f) obj;
        if (!this.f8882a.equals(fVar.f8882a)) {
            return false;
        }
        g gVar = this.f8883b;
        if (gVar != null) {
            return gVar.equals(fVar.f8883b);
        }
        return fVar.f8883b == null;
    }

    public final int hashCode() {
        int iHashCode = this.f8882a.hashCode() * 31;
        g gVar = this.f8883b;
        return iHashCode + (gVar != null ? gVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("KeyPath{keys=");
        sb2.append(this.f8882a);
        sb2.append(",resolved=");
        sb2.append(this.f8883b != null);
        sb2.append('}');
        return sb2.toString();
    }

    public f(f fVar) {
        this.f8882a = new ArrayList(fVar.f8882a);
        this.f8883b = fVar.f8883b;
    }
}
