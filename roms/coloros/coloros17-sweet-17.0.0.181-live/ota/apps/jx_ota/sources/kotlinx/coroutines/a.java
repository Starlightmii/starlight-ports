package kotlinx.coroutines;

import java.lang.reflect.InvocationTargetException;
import kotlin.Result;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a extends c1 implements kotlin.coroutines.c, y {
    public final kotlin.coroutines.i c;

    public a(kotlin.coroutines.i iVar, boolean z10) {
        super(z10);
        O((w0) iVar.get(v.f11258b));
        this.c = iVar.plus(this);
    }

    @Override // kotlinx.coroutines.c1
    public final String D() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // kotlinx.coroutines.c1
    public final void N(CompletionHandlerException completionHandlerException) {
        a0.m(this.c, completionHandlerException);
    }

    @Override // kotlinx.coroutines.c1
    public final void V(Object obj) {
        if (!(obj instanceof q)) {
            d0(obj);
            return;
        }
        q qVar = (q) obj;
        Throwable th = qVar.f11206a;
        qVar.getClass();
        c0(th, q.f11205b.get(qVar) != 0);
    }

    public void c0(Throwable th, boolean z10) {
    }

    public void d0(Object obj) {
    }

    @Override // kotlinx.coroutines.y
    public final kotlin.coroutines.i g() {
        return this.c;
    }

    @Override // kotlin.coroutines.c
    public final kotlin.coroutines.i getContext() {
        return this.c;
    }

    @Override // kotlin.coroutines.c
    public final void resumeWith(Object obj) throws IllegalAccessException, InvocationTargetException {
        Throwable thM51exceptionOrNullimpl = Result.m51exceptionOrNullimpl(obj);
        if (thM51exceptionOrNullimpl != null) {
            obj = new q(thM51exceptionOrNullimpl, false);
        }
        Object objR = R(obj);
        if (objR == a0.f10988e) {
            return;
        }
        z(objR);
    }
}
