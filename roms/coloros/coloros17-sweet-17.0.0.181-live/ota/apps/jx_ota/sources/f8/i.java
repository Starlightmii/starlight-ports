package f8;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f8887b;
    public String c;

    public static String a(String str, boolean z10) {
        if (!"VisibleUsingXml".equals(str) && !"Visible".equals(str) && !"Invisible".equals(str)) {
            throw new IllegalStateException(androidx.view.e.D("Illegal visibility state: ", str));
        }
        if (z10 && "Invisible".equals(str)) {
            return "Invisible_to_Visible";
        }
        if (z10) {
            return str;
        }
        if ("VisibleUsingXml".equals(str)) {
            return "VisibleUsingXml_to_Invisible";
        }
        return "Visible".equals(str) ? "Visible_to_Invisible" : str;
    }

    public boolean equals(Object obj) {
        switch (this.f8886a) {
            case 0:
                if (!(obj instanceof androidx.core.util.c)) {
                    return false;
                }
                androidx.core.util.c cVar = (androidx.core.util.c) obj;
                Object obj2 = cVar.f1374a;
                String str = this.f8887b;
                if (obj2 != str && (obj2 == null || !obj2.equals(str))) {
                    return false;
                }
                String str2 = this.c;
                Object obj3 = cVar.f1375b;
                return obj3 == str2 || (obj3 != null && obj3.equals(str2));
            default:
                return super.equals(obj);
        }
    }

    public int hashCode() {
        switch (this.f8886a) {
            case 0:
                String str = this.f8887b;
                int iHashCode = str == null ? 0 : str.hashCode();
                String str2 = this.c;
                return iHashCode ^ (str2 != null ? str2.hashCode() : 0);
            default:
                return super.hashCode();
        }
    }

    public String toString() {
        switch (this.f8886a) {
            case 0:
                return "Pair{" + ((Object) this.f8887b) + " " + ((Object) this.c) + "}";
            default:
                return super.toString();
        }
    }
}
