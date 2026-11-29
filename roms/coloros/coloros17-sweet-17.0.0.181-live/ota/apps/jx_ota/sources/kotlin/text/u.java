package kotlin.text;

/* JADX INFO: loaded from: classes2.dex */
public abstract class u extends t {
    public static Double K(String str) {
        kotlin.jvm.internal.j.g(str, "<this>");
        try {
            if (n.f10976a.matches(str)) {
                return Double.valueOf(Double.parseDouble(str));
            }
            return null;
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static Float L(String str) {
        kotlin.jvm.internal.j.g(str, "<this>");
        try {
            if (n.f10976a.matches(str)) {
                return Float.valueOf(Float.parseFloat(str));
            }
            return null;
        } catch (NumberFormatException unused) {
            return null;
        }
    }
}
