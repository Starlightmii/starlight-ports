package kotlin.sequences;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.o;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00010\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "R", "Lkotlin/sequences/l;", "Lkotlin/n;", "<anonymous>", "(Lkotlin/sequences/l;)V"}, k = 3, mv = {1, 9, 0})
@nf.c(c = "kotlin.sequences.SequencesKt___SequencesKt$runningFoldIndexed$1", f = "_Sequences.kt", l = {2339, 2344}, m = "invokeSuspend")
final class SequencesKt___SequencesKt$runningFoldIndexed$1 extends RestrictedSuspendLambda implements sf.c {
    final /* synthetic */ Object $initial;
    final /* synthetic */ sf.d $operation;
    final /* synthetic */ j $this_runningFoldIndexed;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SequencesKt___SequencesKt$runningFoldIndexed$1(Object obj, j jVar, sf.d dVar, kotlin.coroutines.c<? super SequencesKt___SequencesKt$runningFoldIndexed$1> cVar) {
        super(2, cVar);
        this.$initial = obj;
        this.$this_runningFoldIndexed = jVar;
        this.$operation = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<kotlin.n> create(Object obj, kotlin.coroutines.c<?> cVar) {
        SequencesKt___SequencesKt$runningFoldIndexed$1 sequencesKt___SequencesKt$runningFoldIndexed$1 = new SequencesKt___SequencesKt$runningFoldIndexed$1(this.$initial, this.$this_runningFoldIndexed, this.$operation, cVar);
        sequencesKt___SequencesKt$runningFoldIndexed$1.L$0 = obj;
        return sequencesKt___SequencesKt$runningFoldIndexed$1;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0053  */
    /* JADX WARN: Code duplicated, block: B:18:0x005d  */
    /* JADX WARN: Code duplicated, block: B:21:0x0077 A[LOOP:0: B:14:0x004d->B:21:0x0077, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x007a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:27:0x0076 A[SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        l lVar;
        Object obj2;
        Iterator it;
        int i9;
        l lVar2;
        Object next;
        sf.d dVar;
        int i10;
        Object objInvoke;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = this.label;
        if (i11 != 0) {
            if (i11 == 1) {
                lVar = (l) this.L$0;
                kotlin.d.b(obj);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i12 = this.I$0;
                it = (Iterator) this.L$2;
                Object obj3 = this.L$1;
                lVar2 = (l) this.L$0;
                kotlin.d.b(obj);
                obj2 = obj3;
                i9 = i12;
            }
            while (it.hasNext()) {
                next = it.next();
                dVar = this.$operation;
                i10 = i9 + 1;
                if (i9 >= 0) {
                    o.t0();
                    throw null;
                }
                objInvoke = dVar.invoke(new Integer(i9), obj2, next);
                this.L$0 = lVar2;
                this.L$1 = objInvoke;
                this.L$2 = it;
                this.I$0 = i10;
                this.label = 2;
                if (lVar2.c(objInvoke, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                obj2 = objInvoke;
                i9 = i10;
            }
            return kotlin.n.f10928a;
        }
        kotlin.d.b(obj);
        lVar = (l) this.L$0;
        Object obj4 = this.$initial;
        this.L$0 = lVar;
        this.label = 1;
        if (lVar.c(obj4, this) == coroutineSingletons) {
            return coroutineSingletons;
        }
        obj2 = this.$initial;
        it = this.$this_runningFoldIndexed.iterator();
        i9 = 0;
        lVar2 = lVar;
        while (it.hasNext()) {
            next = it.next();
            dVar = this.$operation;
            i10 = i9 + 1;
            if (i9 >= 0) {
                o.t0();
                throw null;
            }
            objInvoke = dVar.invoke(new Integer(i9), obj2, next);
            this.L$0 = lVar2;
            this.L$1 = objInvoke;
            this.L$2 = it;
            this.I$0 = i10;
            this.label = 2;
            if (lVar2.c(objInvoke, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            obj2 = objInvoke;
            i9 = i10;
        }
        return kotlin.n.f10928a;
    }

    @Override // sf.c
    public final Object invoke(l lVar, kotlin.coroutines.c<? super kotlin.n> cVar) {
        return ((SequencesKt___SequencesKt$runningFoldIndexed$1) create(lVar, cVar)).invokeSuspend(kotlin.n.f10928a);
    }
}
