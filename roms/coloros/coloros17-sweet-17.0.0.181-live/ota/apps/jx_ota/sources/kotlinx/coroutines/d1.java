package kotlinx.coroutines;

import java.lang.reflect.InvocationTargetException;
import kotlin.Result;

/* JADX INFO: loaded from: classes2.dex */
public final class d1 extends k1 {
    public final kotlin.coroutines.c d;

    public d1(kotlin.coroutines.i iVar, sf.c cVar) {
        super(iVar, false);
        this.d = v6.a.n(cVar, this, this);
    }

    @Override // kotlinx.coroutines.c1
    public final void W() throws IllegalAccessException, InvocationTargetException {
        try {
            kotlinx.coroutines.internal.a.j(Result.m48constructorimpl(kotlin.n.f10928a), v6.a.A(this.d));
        } catch (Throwable th) {
            resumeWith(Result.m48constructorimpl(kotlin.d.a(th)));
            throw th;
        }
    }
}
