package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes2.dex */
public final class h implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f10952a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10953b = -2;
    public final /* synthetic */ i c;

    public h(i iVar) {
        this.c = iVar;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [kotlin.jvm.internal.FunctionReferenceImpl, sf.b] */
    /* JADX WARN: Type inference failed for: r0v8, types: [kotlin.jvm.internal.Lambda, sf.a] */
    public final void a() {
        Object objInvoke;
        int i9 = this.f10953b;
        i iVar = this.c;
        if (i9 == -2) {
            objInvoke = iVar.f10955b.mo43invoke();
        } else {
            ?? r0 = (FunctionReferenceImpl) iVar.c;
            Object obj = this.f10952a;
            kotlin.jvm.internal.j.d(obj);
            objInvoke = r0.invoke(obj);
        }
        this.f10952a = objInvoke;
        this.f10953b = objInvoke == null ? 0 : 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f10953b < 0) {
            a();
        }
        return this.f10953b == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f10953b < 0) {
            a();
        }
        if (this.f10953b == 0) {
            throw new NoSuchElementException();
        }
        Object obj = this.f10952a;
        kotlin.jvm.internal.j.e(obj, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
        this.f10953b = -1;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
