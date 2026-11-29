package kotlin.io.path;

import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.j;
import kotlin.collections.o;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.n;
import kotlin.sequences.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlin/sequences/l;", "Ljava/nio/file/Path;", "Lkotlin/n;", "<anonymous>", "(Lkotlin/sequences/l;)V"}, k = 3, mv = {1, 9, 0})
@nf.c(c = "kotlin.io.path.PathTreeWalk$dfsIterator$1", f = "PathTreeWalk.kt", l = {192, 198, 211, 217}, m = "invokeSuspend")
final class PathTreeWalk$dfsIterator$1 extends RestrictedSuspendLambda implements sf.c {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    final /* synthetic */ h this$0;

    public PathTreeWalk$dfsIterator$1(h hVar, kotlin.coroutines.c<? super PathTreeWalk$dfsIterator$1> cVar) {
        super(2, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<n> create(Object obj, kotlin.coroutines.c<?> cVar) {
        PathTreeWalk$dfsIterator$1 pathTreeWalk$dfsIterator$1 = new PathTreeWalk$dfsIterator$1(null, cVar);
        pathTreeWalk$dfsIterator$1.L$0 = obj;
        return pathTreeWalk$dfsIterator$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i9 = this.label;
        if (i9 == 0) {
            kotlin.d.b(obj);
            new j();
            throw null;
        }
        if (i9 == 1) {
            if (this.L$4 != null) {
                throw new ClassCastException();
            }
            kotlin.d.b(obj);
            throw null;
        }
        if (i9 != 2) {
            if (i9 == 3) {
                if (this.L$4 != null) {
                    throw new ClassCastException();
                }
                kotlin.d.b(obj);
                throw null;
            }
            if (i9 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
        j jVar = (j) this.L$1;
        kotlin.d.b(obj);
        if (jVar.isEmpty()) {
            return n.f10928a;
        }
        if (jVar.isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        ((f) jVar.f10872b[jVar.k(o.r0(jVar) + jVar.f10871a)]).getClass();
        kotlin.jvm.internal.j.d(null);
        throw null;
    }

    @Override // sf.c
    public final Object invoke(l lVar, kotlin.coroutines.c<? super n> cVar) {
        return ((PathTreeWalk$dfsIterator$1) create(lVar, cVar)).invokeSuspend(n.f10928a);
    }
}
