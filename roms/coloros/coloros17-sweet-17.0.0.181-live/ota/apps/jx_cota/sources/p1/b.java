package p1;

import java.io.Closeable;
import java.util.Arrays;
import n.f;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements Closeable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String[] f8110e = new String[128];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f8111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f8112b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String[] f8113c;
    public int[] d;

    static {
        for (int i7 = 0; i7 <= 31; i7++) {
            f8110e[i7] = String.format("\\u%04x", Integer.valueOf(i7));
        }
        String[] strArr = f8110e;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
    }

    public final String D() {
        int i7 = this.f8111a;
        int[] iArr = this.f8112b;
        String[] strArr = this.f8113c;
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
        int i10 = this.f8111a;
        int[] iArr = this.f8112b;
        if (i10 == iArr.length) {
            if (i10 == 256) {
                throw new a1.c("Nesting too deep at " + D());
            }
            this.f8112b = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.f8113c;
            this.f8113c = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
            int[] iArr2 = this.d;
            this.d = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.f8112b;
        int i11 = this.f8111a;
        this.f8111a = i11 + 1;
        iArr3[i11] = i7;
    }

    public abstract int L(q8.b bVar);

    public abstract void M();

    public abstract void N();

    public final void O(String str) throws a {
        StringBuilder sbB = f.b(str, " at path ");
        sbB.append(D());
        throw new a(sbB.toString());
    }

    public abstract void b();

    public abstract void j();

    public abstract void n();

    public abstract void o();
}
