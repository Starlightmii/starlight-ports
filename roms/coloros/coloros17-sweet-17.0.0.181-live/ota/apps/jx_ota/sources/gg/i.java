package gg;

import java.io.IOException;
import kotlin.jvm.internal.Ref$ObjectRef;
import okhttp3.internal.http2.ErrorCode;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends dg.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f9264e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f9265f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f9266g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i(String str, Object obj, Object obj2, int i9) {
        super(str, true);
        this.f9264e = i9;
        this.f9265f = obj;
        this.f9266g = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [T, gg.c0] */
    @Override // dg.a
    public final long a() {
        long jA;
        y[] yVarArr;
        int i9 = 0;
        switch (this.f9264e) {
            case 0:
                q qVar = (q) this.f9265f;
                qVar.f9287a.a(qVar, (c0) ((Ref$ObjectRef) this.f9266g).element);
                return -1L;
            case 1:
                try {
                    ((q) this.f9265f).f9287a.b((y) this.f9266g);
                    break;
                } catch (IOException e3) {
                    hg.m mVar = hg.m.f9729a;
                    hg.m mVar2 = hg.m.f9729a;
                    String str = "Http2Connection.Listener failure for " + ((q) this.f9265f).c;
                    mVar2.getClass();
                    hg.m.f(4, str, e3);
                    try {
                        ((y) this.f9266g).c(ErrorCode.PROTOCOL_ERROR, e3);
                        break;
                    } catch (IOException unused) {
                    }
                }
                return -1L;
            default:
                k kVar = (k) this.f9265f;
                c0 c0Var = (c0) this.f9266g;
                kVar.getClass();
                Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                q qVar2 = kVar.f9271b;
                synchronized (qVar2.D) {
                    synchronized (qVar2) {
                        try {
                            c0 c0Var2 = qVar2.x;
                            ?? c0Var3 = new c0();
                            c0Var3.b(c0Var2);
                            c0Var3.b(c0Var);
                            ref$ObjectRef.element = c0Var3;
                            jA = ((long) c0Var3.a()) - ((long) c0Var2.a());
                            yVarArr = (jA == 0 || qVar2.f9288b.isEmpty()) ? null : (y[]) qVar2.f9288b.values().toArray(new y[0]);
                            c0 c0Var4 = (c0) ref$ObjectRef.element;
                            kotlin.jvm.internal.j.g(c0Var4, "<set-?>");
                            qVar2.x = c0Var4;
                            qVar2.f9294j.b(new i(qVar2.c + " onSettings", qVar2, ref$ObjectRef, i9), 0L);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    try {
                        qVar2.D.a((c0) ref$ObjectRef.element);
                    } catch (IOException e10) {
                        qVar2.b(e10);
                    }
                    break;
                }
                if (yVarArr != null) {
                    int length = yVarArr.length;
                    while (i9 < length) {
                        y yVar = yVarArr[i9];
                        synchronized (yVar) {
                            yVar.f9326f += jA;
                            if (jA > 0) {
                                yVar.notifyAll();
                            }
                            break;
                        }
                        i9++;
                    }
                }
                return -1L;
        }
    }
}
