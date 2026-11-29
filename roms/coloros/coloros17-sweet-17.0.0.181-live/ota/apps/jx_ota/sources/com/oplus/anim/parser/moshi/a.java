package com.oplus.anim.parser.moshi;

import java.io.Closeable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements Closeable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String[] f7328e = new String[128];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7329a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f7330b;
    public String[] c;
    public int[] d;

    static {
        for (int i9 = 0; i9 <= 31; i9++) {
            f7328e[i9] = String.format("\\u%04x", Integer.valueOf(i9));
        }
        String[] strArr = f7328e;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
    }

    public abstract void a();

    public abstract void b();

    public abstract void c();

    public abstract void d();

    public final String e() {
        int i9 = this.f7329a;
        int[] iArr = this.f7330b;
        String[] strArr = this.c;
        int[] iArr2 = this.d;
        StringBuilder sb2 = new StringBuilder("$");
        for (int i10 = 0; i10 < i9; i10++) {
            int i11 = iArr[i10];
            if (i11 == 1 || i11 == 2) {
                sb2.append('[');
                sb2.append(iArr2[i10]);
                sb2.append(']');
            } else if (i11 == 3 || i11 == 4 || i11 == 5) {
                sb2.append('.');
                String str = strArr[i10];
                if (str != null) {
                    sb2.append(str);
                }
            }
        }
        return sb2.toString();
    }

    public abstract boolean f();

    public abstract boolean g();

    public abstract double h();

    public abstract int i();

    public abstract String j();

    public abstract JsonReader$Token k();

    public final void l(int i9) {
        int i10 = this.f7329a;
        int[] iArr = this.f7330b;
        if (i10 == iArr.length) {
            if (i10 == 256) {
                throw new JsonDataException("Nesting too deep at " + e());
            }
            this.f7330b = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.c;
            this.c = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
            int[] iArr2 = this.d;
            this.d = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.f7330b;
        int i11 = this.f7329a;
        this.f7329a = i11 + 1;
        iArr3[i11] = i9;
    }

    public abstract int m(a8.d dVar);

    public abstract void n();

    public abstract void o();

    public final void p(String str) throws JsonEncodingException {
        StringBuilder sbU = androidx.view.e.u(str, " at path ");
        sbU.append(e());
        throw new JsonEncodingException(sbU.toString());
    }
}
