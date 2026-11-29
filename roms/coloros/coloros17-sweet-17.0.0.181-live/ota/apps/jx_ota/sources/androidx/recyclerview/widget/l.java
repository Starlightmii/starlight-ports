package androidx.recyclerview.widget;

import java.io.IOException;
import okio.BufferedSource;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f2149b;
    public Object c;

    public l(BufferedSource source) {
        this.f2148a = 1;
        kotlin.jvm.internal.j.g(source, "source");
        this.c = source;
        this.f2149b = 262144L;
    }

    public void a(int i9) {
        if (i9 < 64) {
            this.f2149b &= ~(1 << i9);
            return;
        }
        l lVar = (l) this.c;
        if (lVar != null) {
            lVar.a(i9 - 64);
        }
    }

    public int b(int i9) {
        l lVar = (l) this.c;
        if (lVar == null) {
            if (i9 >= 64) {
                return Long.bitCount(this.f2149b);
            }
            return Long.bitCount(((1 << i9) - 1) & this.f2149b);
        }
        if (i9 < 64) {
            return Long.bitCount(((1 << i9) - 1) & this.f2149b);
        }
        return Long.bitCount(this.f2149b) + lVar.b(i9 - 64);
    }

    public void c() {
        if (((l) this.c) == null) {
            this.c = new l();
        }
    }

    public boolean d(int i9) {
        if (i9 < 64) {
            return ((1 << i9) & this.f2149b) != 0;
        }
        c();
        return ((l) this.c).d(i9 - 64);
    }

    public void e(int i9, boolean z10) {
        if (i9 >= 64) {
            c();
            ((l) this.c).e(i9 - 64, z10);
            return;
        }
        long j2 = this.f2149b;
        boolean z11 = (Long.MIN_VALUE & j2) != 0;
        long j3 = (1 << i9) - 1;
        this.f2149b = ((j2 & (~j3)) << 1) | (j2 & j3);
        if (z10) {
            i(i9);
        } else {
            a(i9);
        }
        if (z11 || ((l) this.c) != null) {
            c();
            ((l) this.c).e(0, z11);
        }
    }

    public okhttp3.v f() throws IOException {
        sc.c cVar = new sc.c();
        while (true) {
            String utf8LineStrict = ((BufferedSource) this.c).readUtf8LineStrict(this.f2149b);
            this.f2149b -= (long) utf8LineStrict.length();
            if (utf8LineStrict.length() == 0) {
                return cVar.e();
            }
            int iE0 = kotlin.text.o.e0(utf8LineStrict, ':', 1, false, 4);
            if (iE0 != -1) {
                String strSubstring = utf8LineStrict.substring(0, iE0);
                kotlin.jvm.internal.j.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                String strSubstring2 = utf8LineStrict.substring(iE0 + 1);
                kotlin.jvm.internal.j.f(strSubstring2, "this as java.lang.String).substring(startIndex)");
                cVar.c(strSubstring, strSubstring2);
            } else if (utf8LineStrict.charAt(0) == ':') {
                String strSubstring3 = utf8LineStrict.substring(1);
                kotlin.jvm.internal.j.f(strSubstring3, "this as java.lang.String).substring(startIndex)");
                cVar.c("", strSubstring3);
            } else {
                cVar.c("", utf8LineStrict);
            }
        }
    }

    public boolean g(int i9) {
        if (i9 >= 64) {
            c();
            return ((l) this.c).g(i9 - 64);
        }
        long j2 = 1 << i9;
        long j3 = this.f2149b;
        boolean z10 = (j3 & j2) != 0;
        long j4 = j3 & (~j2);
        this.f2149b = j4;
        long j10 = j2 - 1;
        this.f2149b = (j4 & j10) | Long.rotateRight((~j10) & j4, 1);
        l lVar = (l) this.c;
        if (lVar != null) {
            if (lVar.d(0)) {
                i(63);
            }
            ((l) this.c).g(0);
        }
        return z10;
    }

    public void h() {
        this.f2149b = 0L;
        l lVar = (l) this.c;
        if (lVar != null) {
            lVar.h();
        }
    }

    public void i(int i9) {
        if (i9 < 64) {
            this.f2149b |= 1 << i9;
        } else {
            c();
            ((l) this.c).i(i9 - 64);
        }
    }

    public String toString() {
        switch (this.f2148a) {
            case 0:
                if (((l) this.c) == null) {
                    return Long.toBinaryString(this.f2149b);
                }
                return ((l) this.c).toString() + "xx" + Long.toBinaryString(this.f2149b);
            default:
                return super.toString();
        }
    }

    public l() {
        this.f2148a = 0;
        this.f2149b = 0L;
    }
}
