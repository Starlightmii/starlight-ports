package kotlinx.coroutines.flow;

import com.oplus.systemui.plugins.r8.A;
import com.oplus.systemui.plugins.r8.AbstractC0423o8;
import com.oplus.systemui.plugins.r8.B;
import com.oplus.systemui.plugins.r8.C0198g6;
import com.oplus.systemui.plugins.r8.C0248i0;
import com.oplus.systemui.plugins.r8.C5;
import com.oplus.systemui.plugins.r8.InterfaceC0733zb;
import com.oplus.systemui.plugins.r8.Lg;
import com.oplus.systemui.plugins.r8.Mm;
import com.oplus.systemui.plugins.r8.Qa;
import com.oplus.systemui.plugins.r8.fr;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.Volatile;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: loaded from: classes.dex */
public final class p extends A implements Lg, Qa, InterfaceC0733zb {
    public static final AtomicReferenceFieldUpdater g = AtomicReferenceFieldUpdater.newUpdater(p.class, Object.class, "_state");

    @Volatile
    private volatile Object _state;
    public int f;

    public p(Object obj) {
        this._state = obj;
    }

    @Override // com.oplus.systemui.plugins.r8.Ra
    public final Object a(Object obj, Continuation continuation) {
        g(obj);
        return Unit.a;
    }

    @Override // com.oplus.systemui.plugins.r8.A
    public final B c() {
        return new Mm();
    }

    @Override // com.oplus.systemui.plugins.r8.A
    public final B[] d() {
        return new Mm[2];
    }

    public final void g(Object obj) {
        int i;
        B[] bArr;
        C0248i0 c0248i0;
        if (obj == null) {
            obj = fr.p;
        }
        synchronized (this) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
            if (Intrinsics.areEqual(atomicReferenceFieldUpdater.get(this), obj)) {
                return;
            }
            atomicReferenceFieldUpdater.set(this, obj);
            int i2 = this.f;
            if ((i2 & 1) != 0) {
                this.f = i2 + 2;
                return;
            }
            int i3 = i2 + 1;
            this.f = i3;
            B[] bArr2 = this.b;
            Unit unit = Unit.a;
            while (true) {
                Mm[] mmArr = (Mm[]) bArr2;
                if (mmArr != null) {
                    for (Mm mm : mmArr) {
                        if (mm != null) {
                            while (true) {
                                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = Mm.a;
                                Object obj2 = atomicReferenceFieldUpdater2.get(mm);
                                if (obj2 == null || obj2 == (c0248i0 = AbstractC0423o8.T0)) {
                                    break;
                                }
                                C0248i0 c0248i1 = AbstractC0423o8.S0;
                                if (obj2 != c0248i1) {
                                    if (atomicReferenceFieldUpdater2.compareAndSet(mm, obj2, c0248i1)) {
                                        ((C5) obj2).resumeWith(Unit.a);
                                        break;
                                    }
                                } else {
                                    if (atomicReferenceFieldUpdater2.compareAndSet(mm, obj2, c0248i0)) {
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
                synchronized (this) {
                    i = this.f;
                    if (i == i3) {
                        this.f = i3 + 1;
                        return;
                    } else {
                        bArr = this.b;
                        Unit unit2 = Unit.a;
                    }
                }
                bArr2 = bArr;
                i3 = i;
            }
        }
    }

    @Override // com.oplus.systemui.plugins.r8.Lm
    public final Object getValue() {
        C0248i0 c0248i0 = fr.p;
        Object obj = g.get(this);
        if (obj == c0248i0) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x009d A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:14:0x003e, B:31:0x0095, B:33:0x009d, B:36:0x00a4, B:37:0x00aa, B:39:0x00ad, B:49:0x00ce, B:52:0x00e1, B:54:0x00ff, B:55:0x0104, B:57:0x010e, B:58:0x0111, B:61:0x0118, B:41:0x00b3, B:45:0x00ba, B:21:0x005f), top: B:66:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00ad A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:14:0x003e, B:31:0x0095, B:33:0x009d, B:36:0x00a4, B:37:0x00aa, B:39:0x00ad, B:49:0x00ce, B:52:0x00e1, B:54:0x00ff, B:55:0x0104, B:57:0x010e, B:58:0x0111, B:61:0x0118, B:41:0x00b3, B:45:0x00ba, B:21:0x005f), top: B:66:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:47:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:48:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e1 A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:14:0x003e, B:31:0x0095, B:33:0x009d, B:36:0x00a4, B:37:0x00aa, B:39:0x00ad, B:49:0x00ce, B:52:0x00e1, B:54:0x00ff, B:55:0x0104, B:57:0x010e, B:58:0x0111, B:61:0x0118, B:41:0x00b3, B:45:0x00ba, B:21:0x005f), top: B:66:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00ff A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:14:0x003e, B:31:0x0095, B:33:0x009d, B:36:0x00a4, B:37:0x00aa, B:39:0x00ad, B:49:0x00ce, B:52:0x00e1, B:54:0x00ff, B:55:0x0104, B:57:0x010e, B:58:0x0111, B:61:0x0118, B:41:0x00b3, B:45:0x00ba, B:21:0x005f), top: B:66:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x010e A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:14:0x003e, B:31:0x0095, B:33:0x009d, B:36:0x00a4, B:37:0x00aa, B:39:0x00ad, B:49:0x00ce, B:52:0x00e1, B:54:0x00ff, B:55:0x0104, B:57:0x010e, B:58:0x0111, B:61:0x0118, B:41:0x00b3, B:45:0x00ba, B:21:0x005f), top: B:66:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0117  */
    /* JADX WARN: Code duplicated, block: B:61:0x0118 A[Catch: all -> 0x0042, TRY_LEAVE, TryCatch #0 {all -> 0x0042, blocks: (B:14:0x003e, B:31:0x0095, B:33:0x009d, B:36:0x00a4, B:37:0x00aa, B:39:0x00ad, B:49:0x00ce, B:52:0x00e1, B:54:0x00ff, B:55:0x0104, B:57:0x010e, B:58:0x0111, B:61:0x0118, B:41:0x00b3, B:45:0x00ba, B:21:0x005f), top: B:66:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v13, types: [com.oplus.systemui.plugins.r8.Mm] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.oplus.systemui.plugins.r8.B] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v9, types: [com.oplus.systemui.plugins.r8.Mm] */
    /* JADX WARN: Type inference failed for: r8v1, types: [com.oplus.systemui.plugins.r8.A] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v9, types: [kotlinx.coroutines.flow.p] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x00e0 -> B:31:0x0095). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    @Override // com.oplus.systemui.plugins.r8.Qa
    public final java.lang.Object l(com.oplus.systemui.plugins.r8.Ra r13, kotlin.coroutines.Continuation r14) {
        /*
            Method dump skipped, instruction units count: 289
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.p.l(com.oplus.systemui.plugins.r8.Ra, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.oplus.systemui.plugins.r8.Kg
    public final void n() {
        throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
    }

    @Override // com.oplus.systemui.plugins.r8.Kg
    public final boolean o(Object obj) {
        g(obj);
        return true;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0733zb
    public final Qa v(CoroutineContext coroutineContext, int i, BufferOverflow bufferOverflow) {
        return ((((i < 0 || i >= 2) && i != -2) || bufferOverflow != BufferOverflow.c) && !((i == 0 || i == -3) && bufferOverflow == BufferOverflow.b)) ? new C0198g6(this, coroutineContext, i, bufferOverflow) : this;
    }
}
