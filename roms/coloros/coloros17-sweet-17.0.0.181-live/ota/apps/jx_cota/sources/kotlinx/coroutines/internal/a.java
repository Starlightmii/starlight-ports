package kotlinx.coroutines.internal;

import java.util.concurrent.CancellationException;
import ta.c1;
import ta.d1;
import ta.f0;
import ta.f1;
import ta.m0;
import ta.u0;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n1.c f6751b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final n1.c f6752c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n1.c f6750a = new n1.c(9, "NO_DECISION");
    public static final n1.c d = new n1.c(9, "CONDITION_FALSE");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final n1.c f6753e = new n1.c(9, "NO_THREAD_ELEMENTS");

    static {
        int i7 = 9;
        f6751b = new n1.c(i7, "UNDEFINED");
        f6752c = new n1.c(i7, "REUSABLE_CLAIMED");
    }

    public static final void a(aa.k kVar, Object obj) {
        if (obj == f6753e) {
            return;
        }
        if (!(obj instanceof u)) {
            Object objJ = kVar.j(null, t.f6783c);
            if (objJ == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
            }
            a0.c.v(objJ);
            throw null;
        }
        u uVar = (u) obj;
        c1[] c1VarArr = uVar.f6786b;
        int length = c1VarArr.length - 1;
        if (length < 0) {
            return;
        }
        c1 c1Var = c1VarArr[length];
        ka.i.b(null);
        Object obj2 = uVar.f6785a[length];
        throw null;
    }

    public static final void b(aa.f fVar, Object obj) {
        if (!(fVar instanceof e)) {
            fVar.resumeWith(obj);
            return;
        }
        e eVar = (e) fVar;
        Throwable thA = w9.h.a(obj);
        Object jVar = thA == null ? obj : new ta.j(thA, false);
        ca.c cVar = eVar.f6758e;
        cVar.getContext();
        ta.o oVar = eVar.d;
        if (oVar.F()) {
            eVar.f6759f = jVar;
            eVar.f9488c = 1;
            oVar.E(cVar.getContext(), eVar);
            return;
        }
        f0 f0VarA = d1.a();
        if (f0VarA.f9441c >= 4294967296L) {
            eVar.f6759f = jVar;
            eVar.f9488c = 1;
            f0VarA.H(eVar);
            return;
        }
        f0VarA.J(true);
        try {
            m0 m0Var = (m0) cVar.getContext().o(ta.p.f9465b);
            if (m0Var == null || m0Var.b()) {
                Object obj2 = eVar.f6760g;
                aa.k context = cVar.getContext();
                Object objF = f(context, obj2);
                f1 f1VarM = objF != f6753e ? ta.t.m(cVar, context, objF) : null;
                try {
                    cVar.resumeWith(obj);
                    if (f1VarM == null || f1VarM.I()) {
                        a(context, objF);
                    }
                } catch (Throwable th) {
                    if (f1VarM == null || f1VarM.I()) {
                        a(context, objF);
                    }
                    throw th;
                }
            } else {
                CancellationException cancellationExceptionP = ((u0) m0Var).p();
                eVar.a(jVar, cancellationExceptionP);
                eVar.resumeWith(ra.i.a(cancellationExceptionP));
            }
            while (f0VarA.K()) {
            }
        } catch (Throwable th2) {
            try {
                eVar.e(th2, null);
            } finally {
                f0VarA.G();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0051  */
    /* JADX WARN: Code duplicated, block: B:27:0x005e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0062  */
    /* JADX WARN: Code duplicated, block: B:31:0x0066  */
    /* JADX WARN: Code duplicated, block: B:34:0x0072  */
    /* JADX WARN: Code duplicated, block: B:38:0x0081 A[LOOP:0: B:23:0x004f->B:38:0x0081, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:41:0x0090  */
    /* JADX WARN: Code duplicated, block: B:55:0x007f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x007f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x0089 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x007f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x007f A[SYNTHETIC] */
    public static final long d(long j, long j3, long j4, String str) {
        String property;
        Long lValueOf;
        int i7;
        boolean z10;
        long j6;
        long j7;
        boolean z11;
        int iDigit;
        long j10;
        long j11;
        int i10 = s.f6781a;
        try {
            property = System.getProperty(str);
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            return j;
        }
        com.bumptech.glide.c.c(10);
        int length = property.length();
        if (length != 0) {
            int i11 = 0;
            char cCharAt = property.charAt(0);
            long j12 = -9223372036854775807L;
            if (ka.i.f(cCharAt, 48) < 0) {
                if (length != 1) {
                    if (cCharAt != '-') {
                        if (cCharAt == '+') {
                            i7 = 0;
                            i11 = 1;
                            z10 = true;
                            j6 = 0;
                            j7 = -256204778801521550L;
                            while (true) {
                                if (i11 >= length) {
                                    if (i7 == 0) {
                                        j6 = -j6;
                                    }
                                    lValueOf = Long.valueOf(j6);
                                    break;
                                }
                                z11 = z10;
                                iDigit = Character.digit((int) property.charAt(i11), 10);
                                if (iDigit >= 0) {
                                    if (j6 < j7) {
                                        if (j7 == -256204778801521550L) {
                                            j7 = j12 / ((long) 10);
                                            if (j6 < j7) {
                                            }
                                        }
                                    }
                                    j10 = j6 * ((long) 10);
                                    j11 = iDigit;
                                    if (j10 >= j12 + j11) {
                                        j6 = j10 - j11;
                                        i11++;
                                        z10 = z11;
                                        length = length;
                                    }
                                }
                            }
                        }
                    } else {
                        j12 = Long.MIN_VALUE;
                        i11 = 1;
                        i7 = i11;
                        z10 = true;
                        j6 = 0;
                        j7 = -256204778801521550L;
                        while (true) {
                            if (i11 >= length) {
                                if (i7 == 0) {
                                    j6 = -j6;
                                }
                                lValueOf = Long.valueOf(j6);
                                break;
                            }
                            z11 = z10;
                            iDigit = Character.digit((int) property.charAt(i11), 10);
                            if (iDigit >= 0) {
                                if (j6 < j7) {
                                    if (j7 == -256204778801521550L) {
                                        j7 = j12 / ((long) 10);
                                        if (j6 < j7) {
                                        }
                                    }
                                }
                                j10 = j6 * ((long) 10);
                                j11 = iDigit;
                                if (j10 >= j12 + j11) {
                                    j6 = j10 - j11;
                                    i11++;
                                    z10 = z11;
                                    length = length;
                                }
                            }
                        }
                    }
                }
            } else {
                i7 = i11;
                z10 = true;
                j6 = 0;
                j7 = -256204778801521550L;
                while (true) {
                    if (i11 >= length) {
                        if (i7 == 0) {
                            j6 = -j6;
                        }
                        lValueOf = Long.valueOf(j6);
                        break;
                    }
                    z11 = z10;
                    iDigit = Character.digit((int) property.charAt(i11), 10);
                    if (iDigit >= 0) {
                        if (j6 < j7) {
                            if (j7 == -256204778801521550L) {
                                j7 = j12 / ((long) 10);
                                if (j6 < j7) {
                                }
                            }
                        }
                        j10 = j6 * ((long) 10);
                        j11 = iDigit;
                        if (j10 >= j12 + j11) {
                            j6 = j10 - j11;
                            i11++;
                            z10 = z11;
                            length = length;
                        }
                    }
                }
            }
            lValueOf = null;
            break;
        } else {
            lValueOf = null;
            break;
        }
        if (lValueOf == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + property + '\'').toString());
        }
        long jLongValue = lValueOf.longValue();
        if (j3 <= jLongValue && jLongValue <= j4) {
            return jLongValue;
        }
        throw new IllegalStateException(("System property '" + str + "' should be in range " + j3 + ".." + j4 + ", but is '" + jLongValue + '\'').toString());
    }

    public static int e(String str, int i7, int i10) {
        return (int) d(i7, 1, (i10 & 8) != 0 ? Integer.MAX_VALUE : 2097150, str);
    }

    public static final Object f(aa.k kVar, Object obj) {
        if (obj == null) {
            obj = kVar.j(0, t.f6782b);
            ka.i.b(obj);
        }
        if (obj == 0) {
            return f6753e;
        }
        if (obj instanceof Integer) {
            return kVar.j(new u(kVar, ((Number) obj).intValue()), t.d);
        }
        a0.c.v(obj);
        throw null;
    }
}
