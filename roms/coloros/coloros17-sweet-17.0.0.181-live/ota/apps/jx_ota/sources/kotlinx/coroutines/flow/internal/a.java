package kotlinx.coroutines.flow.internal;

import java.util.Arrays;
import kotlin.Result;
import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c[] f11089a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11090b;
    public int c;
    public w d;

    public final c d() {
        c cVarE;
        w wVar;
        synchronized (this) {
            try {
                c[] cVarArrF = this.f11089a;
                if (cVarArrF == null) {
                    cVarArrF = f();
                    this.f11089a = cVarArrF;
                } else if (this.f11090b >= cVarArrF.length) {
                    Object[] objArrCopyOf = Arrays.copyOf(cVarArrF, cVarArrF.length * 2);
                    kotlin.jvm.internal.j.f(objArrCopyOf, "copyOf(...)");
                    this.f11089a = (c[]) objArrCopyOf;
                    cVarArrF = (c[]) objArrCopyOf;
                }
                int i9 = this.c;
                do {
                    cVarE = cVarArrF[i9];
                    if (cVarE == null) {
                        cVarE = e();
                        cVarArrF[i9] = cVarE;
                    }
                    i9++;
                    if (i9 >= cVarArrF.length) {
                        i9 = 0;
                    }
                } while (!cVarE.a(this));
                this.c = i9;
                this.f11090b++;
                wVar = this.d;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (wVar != null) {
            wVar.v(1);
        }
        return cVarE;
    }

    public abstract c e();

    public abstract c[] f();

    public final void g(c cVar) {
        w wVar;
        int i9;
        kotlin.coroutines.c[] cVarArrB;
        synchronized (this) {
            try {
                int i10 = this.f11090b - 1;
                this.f11090b = i10;
                wVar = this.d;
                if (i10 == 0) {
                    this.c = 0;
                }
                kotlin.jvm.internal.j.e(cVar, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                cVarArrB = cVar.b(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        for (kotlin.coroutines.c cVar2 : cVarArrB) {
            if (cVar2 != null) {
                cVar2.resumeWith(Result.m48constructorimpl(kotlin.n.f10928a));
            }
        }
        if (wVar != null) {
            wVar.v(-1);
        }
    }

    public final w h() {
        w wVar;
        synchronized (this) {
            wVar = this.d;
            if (wVar == null) {
                int i9 = this.f11090b;
                wVar = new w(BufferOverflow.DROP_OLDEST);
                wVar.c(Integer.valueOf(i9));
                this.d = wVar;
            }
        }
        return wVar;
    }
}
