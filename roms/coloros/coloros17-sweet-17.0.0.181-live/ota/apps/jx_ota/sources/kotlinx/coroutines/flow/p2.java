package kotlinx.coroutines.flow;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: loaded from: classes2.dex */
public final class p2 extends kotlinx.coroutines.flow.internal.a implements c2, f, kotlinx.coroutines.flow.internal.o {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f11125f = AtomicReferenceFieldUpdater.newUpdater(p2.class, Object.class, "_state$volatile");
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11126e;

    public p2(Object obj) {
        this._state$volatile = obj;
    }

    @Override // kotlinx.coroutines.flow.internal.o
    public final f a(kotlin.coroutines.i iVar, int i9, BufferOverflow bufferOverflow) {
        if (((i9 < 0 || i9 >= 2) && i9 != -2) || bufferOverflow != BufferOverflow.DROP_OLDEST) {
            return ((i9 == 0 || i9 == -3) && bufferOverflow == BufferOverflow.SUSPEND) ? this : new kotlinx.coroutines.flow.internal.g(this, iVar, i9, bufferOverflow);
        }
        return this;
    }

    @Override // kotlinx.coroutines.flow.b2
    public final void b() {
        throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
    }

    @Override // kotlinx.coroutines.flow.b2
    public final boolean c(Object obj) {
        i(obj);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x009b A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:14:0x003c, B:31:0x0093, B:33:0x009b, B:36:0x00a2, B:37:0x00a6, B:39:0x00a9, B:49:0x00ca, B:52:0x00da, B:54:0x00fc, B:55:0x0103, B:41:0x00af, B:45:0x00b6, B:21:0x005d), top: B:62:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00a9 A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:14:0x003c, B:31:0x0093, B:33:0x009b, B:36:0x00a2, B:37:0x00a6, B:39:0x00a9, B:49:0x00ca, B:52:0x00da, B:54:0x00fc, B:55:0x0103, B:41:0x00af, B:45:0x00b6, B:21:0x005d), top: B:62:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00af A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:14:0x003c, B:31:0x0093, B:33:0x009b, B:36:0x00a2, B:37:0x00a6, B:39:0x00a9, B:49:0x00ca, B:52:0x00da, B:54:0x00fc, B:55:0x0103, B:41:0x00af, B:45:0x00b6, B:21:0x005d), top: B:62:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:48:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:52:0x00da A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:14:0x003c, B:31:0x0093, B:33:0x009b, B:36:0x00a2, B:37:0x00a6, B:39:0x00a9, B:49:0x00ca, B:52:0x00da, B:54:0x00fc, B:55:0x0103, B:41:0x00af, B:45:0x00b6, B:21:0x005d), top: B:62:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00fc A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:14:0x003c, B:31:0x0093, B:33:0x009b, B:36:0x00a2, B:37:0x00a6, B:39:0x00a9, B:49:0x00ca, B:52:0x00da, B:54:0x00fc, B:55:0x0103, B:41:0x00af, B:45:0x00b6, B:21:0x005d), top: B:62:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x010b  */
    /* JADX WARN: Code duplicated, block: B:58:0x010c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x010e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v13, types: [kotlinx.coroutines.flow.q2] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v2, types: [kotlinx.coroutines.flow.internal.c] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Object, kotlinx.coroutines.flow.q2] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v9, types: [kotlinx.coroutines.flow.q2] */
    /* JADX WARN: Type inference failed for: r8v1, types: [kotlinx.coroutines.flow.internal.a] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v9, types: [kotlinx.coroutines.flow.p2] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x00d9 -> B:31:0x0093). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:44:0x00b5
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlinx.coroutines.flow.f
    public final java.lang.Object collect(kotlinx.coroutines.flow.g r12, kotlin.coroutines.c r13) {
        /*
            Method dump skipped, instruction units count: 275
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.p2.collect(kotlinx.coroutines.flow.g, kotlin.coroutines.c):java.lang.Object");
    }

    @Override // kotlinx.coroutines.flow.internal.a
    public final kotlinx.coroutines.flow.internal.c e() {
        return new q2();
    }

    @Override // kotlinx.coroutines.flow.g
    public final Object emit(Object obj, kotlin.coroutines.c cVar) {
        i(obj);
        return kotlin.n.f10928a;
    }

    @Override // kotlinx.coroutines.flow.internal.a
    public final kotlinx.coroutines.flow.internal.c[] f() {
        return new q2[2];
    }

    @Override // kotlinx.coroutines.flow.o2
    public final Object getValue() {
        com.google.gson.internal.b bVar = kotlinx.coroutines.flow.internal.b.f11092b;
        Object obj = f11125f.get(this);
        if (obj == bVar) {
            return null;
        }
        return obj;
    }

    public final void i(Object obj) {
        int i9;
        kotlinx.coroutines.flow.internal.c[] cVarArr;
        com.google.gson.internal.b bVar;
        if (obj == null) {
            obj = kotlinx.coroutines.flow.internal.b.f11092b;
        }
        synchronized (this) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f11125f;
            if (kotlin.jvm.internal.j.b(atomicReferenceFieldUpdater.get(this), obj)) {
                return;
            }
            atomicReferenceFieldUpdater.set(this, obj);
            int i10 = this.f11126e;
            if ((i10 & 1) != 0) {
                this.f11126e = i10 + 2;
                return;
            }
            int i11 = i10 + 1;
            this.f11126e = i11;
            kotlinx.coroutines.flow.internal.c[] cVarArr2 = this.f11089a;
            while (true) {
                q2[] q2VarArr = (q2[]) cVarArr2;
                if (q2VarArr != null) {
                    for (q2 q2Var : q2VarArr) {
                        if (q2Var != null) {
                            AtomicReference atomicReference = q2Var.f11127a;
                            while (true) {
                                Object obj2 = atomicReference.get();
                                if (obj2 == null || obj2 == (bVar = h.c)) {
                                    break;
                                }
                                com.google.gson.internal.b bVar2 = h.f11080b;
                                if (obj2 != bVar2) {
                                    if (atomicReference.compareAndSet(obj2, bVar2)) {
                                        ((kotlinx.coroutines.i) obj2).resumeWith(Result.m48constructorimpl(kotlin.n.f10928a));
                                        break;
                                    }
                                } else {
                                    if (atomicReference.compareAndSet(obj2, bVar)) {
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
                synchronized (this) {
                    i9 = this.f11126e;
                    if (i9 == i11) {
                        this.f11126e = i11 + 1;
                        return;
                    }
                    cVarArr = this.f11089a;
                }
                cVarArr2 = cVarArr;
                i11 = i9;
            }
        }
    }
}
