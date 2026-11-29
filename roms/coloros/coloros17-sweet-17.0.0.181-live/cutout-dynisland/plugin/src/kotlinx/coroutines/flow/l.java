package kotlinx.coroutines.flow;

import com.oplus.systemui.plugins.r8.A;
import com.oplus.systemui.plugins.r8.AbstractC0324kl;
import com.oplus.systemui.plugins.r8.AbstractC0423o8;
import com.oplus.systemui.plugins.r8.B;
import com.oplus.systemui.plugins.r8.C0198g6;
import com.oplus.systemui.plugins.r8.C0248i0;
import com.oplus.systemui.plugins.r8.C5;
import com.oplus.systemui.plugins.r8.InterfaceC0733zb;
import com.oplus.systemui.plugins.r8.Kg;
import com.oplus.systemui.plugins.r8.Qa;
import com.oplus.systemui.plugins.r8.Ql;
import com.oplus.systemui.plugins.r8.Ra;
import com.oplus.systemui.plugins.r8.Rl;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: loaded from: classes.dex */
public abstract class l extends A implements Kg, Qa, InterfaceC0733zb {
    public Object[] f;
    public long g;
    public long h;
    public int i;
    public int j;

    /* JADX WARN: Code duplicated, block: B:34:0x009a A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:15:0x003b, B:32:0x0092, B:34:0x009a, B:38:0x00ad, B:41:0x00b4, B:42:0x00ba, B:43:0x00bb, B:22:0x005d), top: B:50:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00ad A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:15:0x003b, B:32:0x0092, B:34:0x009a, B:38:0x00ad, B:41:0x00b4, B:42:0x00ba, B:43:0x00bb, B:22:0x005d), top: B:50:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00c9, code lost:
    
        if (r10 == r1) goto L45;
     */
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
    /* JADX WARN: Type inference failed for: r2v4, types: [com.oplus.systemui.plugins.r8.Ra, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r5v1, types: [com.oplus.systemui.plugins.r8.A] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.Object, kotlinx.coroutines.flow.l] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r9v0, types: [com.oplus.systemui.plugins.r8.Ra] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v2, types: [com.oplus.systemui.plugins.r8.B] */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [com.oplus.systemui.plugins.r8.Rl, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v9, types: [com.oplus.systemui.plugins.r8.Rl] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00c9 -> B:16:0x003e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object h(kotlinx.coroutines.flow.l r8, com.oplus.systemui.plugins.r8.Ra r9, kotlin.coroutines.Continuation r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 211
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.l.h(kotlinx.coroutines.flow.l, com.oplus.systemui.plugins.r8.Ra, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.oplus.systemui.plugins.r8.Ra
    public final Object a(Object obj, Continuation continuation) {
        o(obj);
        return Unit.a;
    }

    @Override // com.oplus.systemui.plugins.r8.A
    public final B c() {
        Rl rl = new Rl();
        rl.a = -1L;
        return rl;
    }

    @Override // com.oplus.systemui.plugins.r8.A
    public final B[] d() {
        return new Rl[2];
    }

    public final Object g(Rl rl, Continuation continuation) {
        C5 c5 = new C5(1, IntrinsicsKt.intercepted(continuation));
        c5.o();
        synchronized (this) {
            if (r(rl) < 0) {
                rl.b = c5;
            } else {
                c5.resumeWith(Unit.a);
            }
            Unit unit = Unit.a;
        }
        Object objN = c5.n();
        if (objN == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objN == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objN : Unit.a;
    }

    public final void i() {
        B[] bArr;
        Object[] objArr = this.f;
        Intrinsics.checkNotNull(objArr);
        AbstractC0324kl.e(objArr, m(), null);
        this.i--;
        long jM = m() + 1;
        if (this.g < jM) {
            this.g = jM;
        }
        if (this.h < jM) {
            if (this.c != 0 && (bArr = this.b) != null) {
                for (B b : bArr) {
                    if (b != null) {
                        Rl rl = (Rl) b;
                        long j = rl.a;
                        if (j >= 0 && j < jM) {
                            rl.a = jM;
                        }
                    }
                }
            }
            this.h = jM;
        }
    }

    public final void j(Object obj) {
        int i = this.i + this.j;
        Object[] objArrP = this.f;
        if (objArrP == null) {
            objArrP = p(null, 0, 2);
        } else if (i >= objArrP.length) {
            objArrP = p(objArrP, i, objArrP.length * 2);
        }
        AbstractC0324kl.e(objArrP, m() + ((long) i), obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [kotlin.coroutines.Continuation[]] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r6v3 */
    public final Continuation[] k(Continuation[] continuationArr) {
        B[] bArr;
        Rl rl;
        C5 c5;
        int length = continuationArr.length;
        if (this.c != 0 && (bArr = this.b) != null) {
            int length2 = bArr.length;
            int i = 0;
            while (i < length2) {
                B b = bArr[i];
                if (b == null || (c5 = (rl = (Rl) b).b) == null || r(rl) < 0) {
                    continuationArr = continuationArr;
                } else {
                    if (length >= continuationArr.length) {
                        continuationArr = continuationArr;
                        continuationArr = continuationArr;
                        Object[] objArrCopyOf = Arrays.copyOf((Object[]) continuationArr, Math.max(2, continuationArr.length * 2));
                        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
                        continuationArr = objArrCopyOf;
                    }
                    continuationArr = continuationArr;
                    continuationArr = continuationArr;
                    ((Continuation[]) continuationArr)[length] = c5;
                    rl.b = null;
                    length++;
                }
                i++;
                continuationArr = continuationArr;
            }
            continuationArr = continuationArr;
        }
        return (Continuation[]) continuationArr;
    }

    @Override // com.oplus.systemui.plugins.r8.Qa
    public final Object l(Ra ra, Continuation continuation) {
        return h(this, ra, continuation);
    }

    public final long m() {
        return Math.min(this.h, this.g);
    }

    @Override // com.oplus.systemui.plugins.r8.Kg
    public final void n() throws Throwable {
        l lVar;
        synchronized (this) {
            try {
                lVar = this;
                try {
                    lVar.t(m() + ((long) this.i), this.h, m() + ((long) this.i), m() + ((long) this.i) + ((long) this.j));
                    Unit unit = Unit.a;
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
                lVar = this;
            }
        }
    }

    @Override // com.oplus.systemui.plugins.r8.Kg
    public final boolean o(Object obj) {
        Continuation[] continuationArrK;
        Continuation[] continuationArr = AbstractC0423o8.a;
        synchronized (this) {
            q(obj);
            continuationArrK = k(continuationArr);
        }
        for (Continuation continuation : continuationArrK) {
            if (continuation != null) {
                continuation.resumeWith(Unit.a);
            }
        }
        return true;
    }

    public final Object[] p(Object[] objArr, int i, int i2) {
        if (i2 <= 0) {
            throw new IllegalStateException("Buffer size overflow");
        }
        Object[] objArr2 = new Object[i2];
        this.f = objArr2;
        if (objArr != null) {
            long jM = m();
            for (int i3 = 0; i3 < i; i3++) {
                long j = ((long) i3) + jM;
                AbstractC0324kl.e(objArr2, j, objArr[((int) j) & (objArr.length - 1)]);
            }
        }
        return objArr2;
    }

    public final boolean q(Object obj) {
        if (this.c == 0) {
            j(obj);
            int i = this.i + 1;
            this.i = i;
            if (i > 1) {
                i();
            }
            this.h = m() + ((long) this.i);
            return true;
        }
        j(obj);
        int i2 = this.i + 1;
        this.i = i2;
        if (i2 > Integer.MAX_VALUE) {
            i();
        }
        long jM = m() + ((long) this.i);
        long j = this.g;
        if (((int) (jM - j)) > 1) {
            t(1 + j, this.h, m() + ((long) this.i), m() + ((long) this.i) + ((long) this.j));
        }
        return true;
    }

    public final long r(Rl rl) {
        long j = rl.a;
        if (j < m() + ((long) this.i)) {
            return j;
        }
        return -1L;
    }

    public final Object s(Rl rl) {
        Object obj;
        Continuation[] continuationArrU = AbstractC0423o8.a;
        synchronized (this) {
            try {
                long jR = r(rl);
                if (jR < 0) {
                    obj = AbstractC0324kl.s;
                } else {
                    long j = rl.a;
                    Object[] objArr = this.f;
                    Intrinsics.checkNotNull(objArr);
                    Object objD = AbstractC0324kl.d(objArr, jR);
                    if (objD instanceof Ql) {
                        ((Ql) objD).getClass();
                        objD = null;
                    }
                    rl.a = jR + 1;
                    Object obj2 = objD;
                    continuationArrU = u(j);
                    obj = obj2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        for (Continuation continuation : continuationArrU) {
            if (continuation != null) {
                continuation.resumeWith(Unit.a);
            }
        }
        return obj;
    }

    public final void t(long j, long j2, long j3, long j4) {
        long jMin = Math.min(j2, j);
        for (long jM = m(); jM < jMin; jM++) {
            Object[] objArr = this.f;
            Intrinsics.checkNotNull(objArr);
            AbstractC0324kl.e(objArr, jM, null);
        }
        this.g = j;
        this.h = j2;
        this.i = (int) (j3 - jMin);
        this.j = (int) (j4 - j3);
    }

    public final Continuation[] u(long j) {
        long j2;
        Continuation[] continuationArr;
        long j3;
        Continuation[] continuationArr2;
        B[] bArr;
        long j4 = this.h;
        Continuation[] continuationArr3 = AbstractC0423o8.a;
        if (j <= j4) {
            long jM = m();
            long j5 = ((long) this.i) + jM;
            int i = 0;
            if (this.c != 0 && (bArr = this.b) != null) {
                for (B b : bArr) {
                    if (b != null) {
                        long j6 = ((Rl) b).a;
                        if (j6 >= 0 && j6 < j5) {
                            j5 = j6;
                        }
                    }
                }
            }
            if (j5 > this.h) {
                long jM2 = m() + ((long) this.i);
                int iMin = this.c > 0 ? Math.min(this.j, IntCompanionObject.MAX_VALUE - ((int) (jM2 - j5))) : this.j;
                long j7 = ((long) this.j) + jM2;
                C0248i0 c0248i0 = AbstractC0324kl.s;
                if (iMin > 0) {
                    Continuation[] continuationArr4 = new Continuation[iMin];
                    Object[] objArr = this.f;
                    Intrinsics.checkNotNull(objArr);
                    long j8 = jM2;
                    while (true) {
                        if (jM2 >= j7) {
                            continuationArr2 = continuationArr4;
                            j2 = jM;
                            break;
                        }
                        continuationArr2 = continuationArr4;
                        Object objD = AbstractC0324kl.d(objArr, jM2);
                        j2 = jM;
                        if (objD != c0248i0) {
                            Intrinsics.checkNotNull(objD, "null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlowImpl.Emitter");
                            int i2 = i + 1;
                            ((Ql) objD).getClass();
                            continuationArr2[i] = null;
                            AbstractC0324kl.e(objArr, jM2, c0248i0);
                            AbstractC0324kl.e(objArr, j8, null);
                            j8++;
                            if (i2 >= iMin) {
                                break;
                            }
                            i = i2;
                        }
                        jM2++;
                        jM = j2;
                        continuationArr4 = continuationArr2;
                    }
                    j3 = j8;
                    continuationArr = continuationArr2;
                } else {
                    j2 = jM;
                    continuationArr = continuationArr3;
                    j3 = jM2;
                }
                int i3 = (int) (j3 - j2);
                if (this.c == 0) {
                    j5 = j3;
                }
                t(Math.max(this.g, j3 - ((long) Math.min(1, i3))), j5, j3, j7);
                Object[] objArr2 = this.f;
                Intrinsics.checkNotNull(objArr2);
                while (this.j > 0 && AbstractC0324kl.d(objArr2, (m() + ((long) (this.i + this.j))) - 1) == AbstractC0324kl.s) {
                    this.j--;
                    AbstractC0324kl.e(objArr2, m() + ((long) (this.i + this.j)), null);
                }
                return continuationArr.length == 0 ? continuationArr : k(continuationArr);
            }
        }
        return continuationArr3;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0733zb
    public final Qa v(CoroutineContext coroutineContext, int i, BufferOverflow bufferOverflow) {
        return ((i == 0 || i == -3) && bufferOverflow == BufferOverflow.b) ? this : new C0198g6(this, coroutineContext, i, bufferOverflow);
    }
}
