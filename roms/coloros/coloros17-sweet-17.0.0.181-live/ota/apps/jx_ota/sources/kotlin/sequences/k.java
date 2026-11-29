package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Result;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;

/* JADX INFO: loaded from: classes2.dex */
public final class k extends l implements Iterator, kotlin.coroutines.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f10957b;
    public Iterator c;
    public kotlin.coroutines.c d;

    @Override // kotlin.sequences.l
    public final CoroutineSingletons c(Object obj, kotlin.coroutines.c frame) {
        this.f10957b = obj;
        this.f10956a = 3;
        this.d = frame;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.jvm.internal.j.g(frame, "frame");
        return coroutineSingletons;
    }

    @Override // kotlin.sequences.l
    public final Object d(Iterator it, RestrictedSuspendLambda restrictedSuspendLambda) {
        if (!it.hasNext()) {
            return kotlin.n.f10928a;
        }
        this.c = it;
        this.f10956a = 2;
        this.d = restrictedSuspendLambda;
        return CoroutineSingletons.COROUTINE_SUSPENDED;
    }

    public final RuntimeException e() {
        int i9 = this.f10956a;
        if (i9 == 4) {
            return new NoSuchElementException();
        }
        if (i9 == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.f10956a);
    }

    @Override // kotlin.coroutines.c
    public final kotlin.coroutines.i getContext() {
        return EmptyCoroutineContext.INSTANCE;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        while (true) {
            int i9 = this.f10956a;
            if (i9 != 0) {
                if (i9 != 1) {
                    if (i9 == 2 || i9 == 3) {
                        return true;
                    }
                    if (i9 == 4) {
                        return false;
                    }
                    throw e();
                }
                Iterator it = this.c;
                kotlin.jvm.internal.j.d(it);
                if (it.hasNext()) {
                    this.f10956a = 2;
                    return true;
                }
                this.c = null;
            }
            this.f10956a = 5;
            kotlin.coroutines.c cVar = this.d;
            kotlin.jvm.internal.j.d(cVar);
            this.d = null;
            cVar.resumeWith(Result.m48constructorimpl(kotlin.n.f10928a));
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i9 = this.f10956a;
        if (i9 == 0 || i9 == 1) {
            if (hasNext()) {
                return next();
            }
            throw new NoSuchElementException();
        }
        if (i9 == 2) {
            this.f10956a = 1;
            Iterator it = this.c;
            kotlin.jvm.internal.j.d(it);
            return it.next();
        }
        if (i9 != 3) {
            throw e();
        }
        this.f10956a = 0;
        Object obj = this.f10957b;
        this.f10957b = null;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // kotlin.coroutines.c
    public final void resumeWith(Object obj) {
        kotlin.d.b(obj);
        this.f10956a = 4;
    }
}
