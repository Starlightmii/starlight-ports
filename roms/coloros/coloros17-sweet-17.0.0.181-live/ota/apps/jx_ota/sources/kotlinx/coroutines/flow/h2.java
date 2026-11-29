package kotlinx.coroutines.flow;

import com.allawn.cryptography.util.cbor.CborTagType;
import java.util.Arrays;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: loaded from: classes2.dex */
public abstract class h2 extends kotlinx.coroutines.flow.internal.a implements b2, f, kotlinx.coroutines.flow.internal.o {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final BufferOverflow f11081e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object[] f11082f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f11083g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f11084h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f11085i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f11086j;

    public h2(BufferOverflow bufferOverflow) {
        this.f11081e = bufferOverflow;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0098 A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:15:0x0039, B:32:0x0090, B:34:0x0098, B:38:0x00ab, B:41:0x00b2, B:42:0x00b6, B:43:0x00b7, B:22:0x005b), top: B:50:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00ab A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:15:0x0039, B:32:0x0090, B:34:0x0098, B:38:0x00ab, B:41:0x00b2, B:42:0x00b6, B:43:0x00b7, B:22:0x005b), top: B:50:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00c7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:56:0x00a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object, kotlinx.coroutines.flow.g] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r5v1, types: [kotlinx.coroutines.flow.internal.a] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.Object, kotlinx.coroutines.flow.h2] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r9v0, types: [kotlinx.coroutines.flow.g] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v2, types: [kotlinx.coroutines.flow.internal.c] */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.lang.Object, kotlinx.coroutines.flow.i2] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v9, types: [kotlinx.coroutines.flow.i2] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00c5 -> B:16:0x003c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:56:0x00a9
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static kotlin.coroutines.intrinsics.CoroutineSingletons k(kotlinx.coroutines.flow.h2 r8, kotlinx.coroutines.flow.g r9, kotlin.coroutines.c r10) {
        /*
            Method dump skipped, instruction units count: 207
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.h2.k(kotlinx.coroutines.flow.h2, kotlinx.coroutines.flow.g, kotlin.coroutines.c):kotlin.coroutines.intrinsics.CoroutineSingletons");
    }

    @Override // kotlinx.coroutines.flow.internal.o
    public final f a(kotlin.coroutines.i iVar, int i9, BufferOverflow bufferOverflow) {
        return ((i9 == 0 || i9 == -3) && bufferOverflow == BufferOverflow.SUSPEND) ? this : new kotlinx.coroutines.flow.internal.g(this, iVar, i9, bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.b2
    public final void b() {
        synchronized (this) {
            t(o() + ((long) this.f11085i), this.f11084h, o() + ((long) this.f11085i), o() + ((long) this.f11085i) + ((long) this.f11086j));
        }
    }

    @Override // kotlinx.coroutines.flow.b2
    public final boolean c(Object obj) {
        int i9;
        boolean z10;
        kotlin.coroutines.c[] cVarArrN = kotlinx.coroutines.flow.internal.b.f11091a;
        synchronized (this) {
            if (q(obj)) {
                cVarArrN = n(cVarArrN);
                z10 = true;
            } else {
                z10 = false;
            }
        }
        for (kotlin.coroutines.c cVar : cVarArrN) {
            if (cVar != null) {
                cVar.resumeWith(Result.m48constructorimpl(kotlin.n.f10928a));
            }
        }
        return z10;
    }

    @Override // kotlinx.coroutines.flow.f
    public final Object collect(g gVar, kotlin.coroutines.c cVar) {
        return k(this, gVar, cVar);
    }

    @Override // kotlinx.coroutines.flow.internal.a
    public final kotlinx.coroutines.flow.internal.c e() {
        i2 i2Var = new i2();
        i2Var.f11087a = -1L;
        return i2Var;
    }

    @Override // kotlinx.coroutines.flow.g
    public final Object emit(Object obj, kotlin.coroutines.c cVar) {
        f2 f2Var;
        if (c(obj)) {
            return kotlin.n.f10928a;
        }
        kotlinx.coroutines.i iVar = new kotlinx.coroutines.i(1, v6.a.A(cVar));
        iVar.v();
        kotlin.coroutines.c[] cVarArrN = kotlinx.coroutines.flow.internal.b.f11091a;
        synchronized (this) {
            try {
                if (q(obj)) {
                    iVar.resumeWith(Result.m48constructorimpl(kotlin.n.f10928a));
                    cVarArrN = n(cVarArrN);
                    f2Var = null;
                } else {
                    f2 f2Var2 = new f2(this, ((long) (this.f11085i + this.f11086j)) + o(), obj, iVar);
                    m(f2Var2);
                    this.f11086j++;
                    f2Var = f2Var2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (f2Var != null) {
            iVar.y(new kotlinx.coroutines.e(f2Var, 1));
        }
        for (kotlin.coroutines.c cVar2 : cVarArrN) {
            if (cVar2 != null) {
                cVar2.resumeWith(Result.m48constructorimpl(kotlin.n.f10928a));
            }
        }
        Object objU = iVar.u();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (objU != coroutineSingletons) {
            objU = kotlin.n.f10928a;
        }
        return objU == coroutineSingletons ? objU : kotlin.n.f10928a;
    }

    @Override // kotlinx.coroutines.flow.internal.a
    public final kotlinx.coroutines.flow.internal.c[] f() {
        return new i2[2];
    }

    public final Object i(i2 i2Var, kotlin.coroutines.c cVar) {
        kotlinx.coroutines.i iVar = new kotlinx.coroutines.i(1, v6.a.A(cVar));
        iVar.v();
        synchronized (this) {
            if (r(i2Var) < 0) {
                i2Var.f11088b = iVar;
            } else {
                iVar.resumeWith(Result.m48constructorimpl(kotlin.n.f10928a));
            }
        }
        Object objU = iVar.u();
        return objU == CoroutineSingletons.COROUTINE_SUSPENDED ? objU : kotlin.n.f10928a;
    }

    public final void j() {
        Object[] objArr = this.f11082f;
        kotlin.jvm.internal.j.d(objArr);
        while (this.f11086j > 0) {
            long jO = o();
            int i9 = this.f11085i;
            int i10 = this.f11086j;
            if (objArr[((int) ((jO + ((long) (i9 + i10))) - 1)) & (objArr.length - 1)] != h.f11079a) {
                return;
            }
            this.f11086j = i10 - 1;
            h.a(objArr, o() + ((long) (this.f11085i + this.f11086j)), null);
        }
    }

    public final void l() {
        kotlinx.coroutines.flow.internal.c[] cVarArr;
        Object[] objArr = this.f11082f;
        kotlin.jvm.internal.j.d(objArr);
        h.a(objArr, o(), null);
        this.f11085i--;
        long jO = o() + 1;
        if (this.f11083g < jO) {
            this.f11083g = jO;
        }
        if (this.f11084h < jO) {
            if (this.f11090b != 0 && (cVarArr = this.f11089a) != null) {
                for (kotlinx.coroutines.flow.internal.c cVar : cVarArr) {
                    if (cVar != null) {
                        i2 i2Var = (i2) cVar;
                        long j2 = i2Var.f11087a;
                        if (j2 >= 0 && j2 < jO) {
                            i2Var.f11087a = jO;
                        }
                    }
                }
            }
            this.f11084h = jO;
        }
    }

    public final void m(Object obj) {
        int i9 = this.f11085i + this.f11086j;
        Object[] objArrP = this.f11082f;
        if (objArrP == null) {
            objArrP = p(null, 0, 2);
        } else if (i9 >= objArrP.length) {
            objArrP = p(objArrP, i9, objArrP.length * 2);
        }
        h.a(objArrP, o() + ((long) i9), obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [kotlin.coroutines.c[]] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r6v3 */
    public final kotlin.coroutines.c[] n(kotlin.coroutines.c[] cVarArr) {
        kotlinx.coroutines.flow.internal.c[] cVarArr2;
        i2 i2Var;
        kotlinx.coroutines.i iVar;
        int length = cVarArr.length;
        if (this.f11090b != 0 && (cVarArr2 = this.f11089a) != null) {
            int length2 = cVarArr2.length;
            int i9 = 0;
            while (i9 < length2) {
                kotlinx.coroutines.flow.internal.c cVar = cVarArr2[i9];
                if (cVar == null || (iVar = (i2Var = (i2) cVar).f11088b) == null || r(i2Var) < 0) {
                    cVarArr = cVarArr;
                } else {
                    if (length >= cVarArr.length) {
                        cVarArr = cVarArr;
                        cVarArr = cVarArr;
                        Object[] objArrCopyOf = Arrays.copyOf((Object[]) cVarArr, Math.max(2, cVarArr.length * 2));
                        kotlin.jvm.internal.j.f(objArrCopyOf, "copyOf(...)");
                        cVarArr = objArrCopyOf;
                    }
                    cVarArr = cVarArr;
                    cVarArr = cVarArr;
                    ((kotlin.coroutines.c[]) cVarArr)[length] = iVar;
                    i2Var.f11088b = null;
                    length++;
                }
                i9++;
                cVarArr = cVarArr;
            }
            cVarArr = cVarArr;
        }
        return (kotlin.coroutines.c[]) cVarArr;
    }

    public final long o() {
        return Math.min(this.f11084h, this.f11083g);
    }

    public final Object[] p(Object[] objArr, int i9, int i10) {
        if (i10 <= 0) {
            throw new IllegalStateException("Buffer size overflow");
        }
        Object[] objArr2 = new Object[i10];
        this.f11082f = objArr2;
        if (objArr == null) {
            return objArr2;
        }
        long jO = o();
        for (int i11 = 0; i11 < i9; i11++) {
            long j2 = ((long) i11) + jO;
            h.a(objArr2, j2, objArr[((int) j2) & (objArr.length - 1)]);
        }
        return objArr2;
    }

    public final boolean q(Object obj) {
        if (this.f11090b == 0) {
            m(obj);
            int i9 = this.f11085i + 1;
            this.f11085i = i9;
            if (i9 > 1) {
                l();
            }
            this.f11084h = o() + ((long) this.f11085i);
            return true;
        }
        if (this.f11085i >= Integer.MAX_VALUE && this.f11084h <= this.f11083g) {
            int i10 = g2.$EnumSwitchMapping$0[this.f11081e.ordinal()];
            if (i10 == 1) {
                return false;
            }
            if (i10 == 2) {
                return true;
            }
            if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
        }
        m(obj);
        int i11 = this.f11085i + 1;
        this.f11085i = i11;
        if (i11 > Integer.MAX_VALUE) {
            l();
        }
        long jO = o() + ((long) this.f11085i);
        long j2 = this.f11083g;
        if (((int) (jO - j2)) > 1) {
            t(1 + j2, this.f11084h, o() + ((long) this.f11085i), o() + ((long) this.f11085i) + ((long) this.f11086j));
        }
        return true;
    }

    public final long r(i2 i2Var) {
        long j2 = i2Var.f11087a;
        if (j2 < o() + ((long) this.f11085i)) {
            return j2;
        }
        return -1L;
    }

    public final Object s(i2 i2Var) {
        Object obj;
        kotlin.coroutines.c[] cVarArrU = kotlinx.coroutines.flow.internal.b.f11091a;
        synchronized (this) {
            try {
                long jR = r(i2Var);
                if (jR < 0) {
                    obj = h.f11079a;
                } else {
                    long j2 = i2Var.f11087a;
                    Object[] objArr = this.f11082f;
                    kotlin.jvm.internal.j.d(objArr);
                    Object obj2 = objArr[((int) jR) & (objArr.length - 1)];
                    if (obj2 instanceof f2) {
                        obj2 = ((f2) obj2).c;
                    }
                    i2Var.f11087a = jR + 1;
                    Object obj3 = obj2;
                    cVarArrU = u(j2);
                    obj = obj3;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        for (kotlin.coroutines.c cVar : cVarArrU) {
            if (cVar != null) {
                cVar.resumeWith(Result.m48constructorimpl(kotlin.n.f10928a));
            }
        }
        return obj;
    }

    public final void t(long j2, long j3, long j4, long j10) {
        long jMin = Math.min(j3, j2);
        for (long jO = o(); jO < jMin; jO++) {
            Object[] objArr = this.f11082f;
            kotlin.jvm.internal.j.d(objArr);
            h.a(objArr, jO, null);
        }
        this.f11083g = j2;
        this.f11084h = j3;
        this.f11085i = (int) (j4 - jMin);
        this.f11086j = (int) (j10 - j4);
    }

    public final kotlin.coroutines.c[] u(long j2) {
        long j3;
        kotlin.coroutines.c[] cVarArr;
        long j4;
        kotlinx.coroutines.flow.internal.c[] cVarArr2;
        long j10 = this.f11084h;
        kotlin.coroutines.c[] cVarArr3 = kotlinx.coroutines.flow.internal.b.f11091a;
        if (j2 > j10) {
            return cVarArr3;
        }
        long jO = o();
        long j11 = ((long) this.f11085i) + jO;
        int i9 = 0;
        if (this.f11090b != 0 && (cVarArr2 = this.f11089a) != null) {
            for (kotlinx.coroutines.flow.internal.c cVar : cVarArr2) {
                if (cVar != null) {
                    long j12 = ((i2) cVar).f11087a;
                    if (j12 >= 0 && j12 < j11) {
                        j11 = j12;
                    }
                }
            }
        }
        if (j11 <= this.f11084h) {
            return cVarArr3;
        }
        long jO2 = o() + ((long) this.f11085i);
        int iMin = this.f11090b > 0 ? Math.min(this.f11086j, CborTagType.MAX_VALUE - ((int) (jO2 - j11))) : this.f11086j;
        long j13 = ((long) this.f11086j) + jO2;
        com.google.gson.internal.b bVar = h.f11079a;
        int i10 = 1;
        if (iMin > 0) {
            kotlin.coroutines.c[] cVarArr4 = new kotlin.coroutines.c[iMin];
            Object[] objArr = this.f11082f;
            kotlin.jvm.internal.j.d(objArr);
            long j14 = jO2;
            while (true) {
                j3 = j11;
                if (jO2 >= j13) {
                    j4 = j14;
                    cVarArr = cVarArr4;
                    break;
                }
                Object obj = objArr[((int) jO2) & (objArr.length - i10)];
                if (obj != bVar) {
                    kotlin.jvm.internal.j.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlowImpl.Emitter");
                    f2 f2Var = (f2) obj;
                    int i11 = i9 + 1;
                    cVarArr4[i9] = f2Var.d;
                    h.a(objArr, jO2, bVar);
                    long j15 = j14;
                    h.a(objArr, j15, f2Var.c);
                    j14 = j15 + 1;
                    if (i11 >= iMin) {
                        cVarArr = cVarArr4;
                        j4 = j14;
                        break;
                    }
                    i9 = i11;
                }
                jO2++;
                j11 = j3;
                bVar = bVar;
                i10 = 1;
            }
        } else {
            j3 = j11;
            cVarArr = cVarArr3;
            j4 = jO2;
        }
        t(Math.max(this.f11083g, j4 - ((long) Math.min(1, (int) (j4 - jO)))), this.f11090b == 0 ? j4 : j3, j4, j13);
        j();
        return cVarArr.length == 0 ? cVarArr : n(cVarArr);
    }
}
