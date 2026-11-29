package t7;

import a1.c;
import java.io.Closeable;
import java.util.Arrays;
import n.f;
import x1.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements Closeable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String[] f9409e = new String[128];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f9411b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String[] f9412c;
    public int[] d;

    static {
        for (int i7 = 0; i7 <= 31; i7++) {
            f9409e[i7] = String.format("\\u%04x", Integer.valueOf(i7));
        }
        String[] strArr = f9409e;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
    }

    public final String D() {
        int i7 = this.f9410a;
        int[] iArr = this.f9411b;
        String[] strArr = this.f9412c;
        int[] iArr2 = this.d;
        StringBuilder sb = new StringBuilder("$");
        for (int i10 = 0; i10 < i7; i10++) {
            int i11 = iArr[i10];
            if (i11 == 1 || i11 == 2) {
                sb.append('[');
                sb.append(iArr2[i10]);
                sb.append(']');
            } else if (i11 == 3 || i11 == 4 || i11 == 5) {
                sb.append('.');
                String str = strArr[i10];
                if (str != null) {
                    sb.append(str);
                }
            }
        }
        return sb.toString();
    }

    public abstract boolean E();

    public abstract boolean F();

    public abstract double G();

    public abstract int H();

    public abstract String I();

    public abstract int J();

    public final void K(int i7) {
        int i10 = this.f9410a;
        int[] iArr = this.f9411b;
        if (i10 == iArr.length) {
            if (i10 == 256) {
                throw new c("Nesting too deep at " + D());
            }
            this.f9411b = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.f9412c;
            this.f9412c = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
            int[] iArr2 = this.d;
            this.d = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.f9411b;
        int i11 = this.f9410a;
        this.f9410a = i11 + 1;
        iArr3[i11] = i7;
    }

    public abstract int L(i iVar);

    public abstract void M();

    public abstract void N();

    public final void O(String str) throws p1.a {
        StringBuilder sbB = f.b(str, " at path ");
        sbB.append(D());
        throw new p1.a(sbB.toString());
    }

    public abstract void b();

    public abstract void j();

    public abstract void n();

    public abstract void o();
}
