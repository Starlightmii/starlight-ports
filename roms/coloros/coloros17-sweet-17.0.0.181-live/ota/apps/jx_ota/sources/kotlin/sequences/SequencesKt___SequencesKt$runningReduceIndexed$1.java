package kotlin.sequences;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.o;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0001*\u00028\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"S", "T", "Lkotlin/sequences/l;", "Lkotlin/n;", "<anonymous>", "(Lkotlin/sequences/l;)V"}, k = 3, mv = {1, 9, 0})
@nf.c(c = "kotlin.sequences.SequencesKt___SequencesKt$runningReduceIndexed$1", f = "_Sequences.kt", l = {2397, 2401}, m = "invokeSuspend")
final class SequencesKt___SequencesKt$runningReduceIndexed$1 extends RestrictedSuspendLambda implements sf.c {
    final /* synthetic */ sf.d $operation;
    final /* synthetic */ j $this_runningReduceIndexed;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SequencesKt___SequencesKt$runningReduceIndexed$1(j jVar, sf.d dVar, kotlin.coroutines.c<? super SequencesKt___SequencesKt$runningReduceIndexed$1> cVar) {
        super(2, cVar);
        this.$this_runningReduceIndexed = jVar;
        this.$operation = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<kotlin.n> create(Object obj, kotlin.coroutines.c<?> cVar) {
        SequencesKt___SequencesKt$runningReduceIndexed$1 sequencesKt___SequencesKt$runningReduceIndexed$1 = new SequencesKt___SequencesKt$runningReduceIndexed$1(this.$this_runningReduceIndexed, this.$operation, cVar);
        sequencesKt___SequencesKt$runningReduceIndexed$1.L$0 = obj;
        return sequencesKt___SequencesKt$runningReduceIndexed$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        l lVar;
        Iterator it;
        Object next;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i9 = this.label;
        int i10 = 1;
        if (i9 == 0) {
            kotlin.d.b(obj);
            lVar = (l) this.L$0;
            it = this.$this_runningReduceIndexed.iterator();
            if (it.hasNext()) {
                next = it.next();
                this.L$0 = lVar;
                this.L$1 = it;
                this.L$2 = next;
                this.label = 1;
                if (lVar.c(next, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return kotlin.n.f10928a;
        }
        if (i9 == 1) {
            next = this.L$2;
            it = (Iterator) this.L$1;
            lVar = (l) this.L$0;
            kotlin.d.b(obj);
        } else {
            if (i9 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i11 = this.I$0;
            Object obj2 = this.L$2;
            it = (Iterator) this.L$1;
            lVar = (l) this.L$0;
            kotlin.d.b(obj);
            i10 = i11;
            next = obj2;
        }
        while (it.hasNext()) {
            sf.d dVar = this.$operation;
            int i12 = i10 + 1;
            if (i10 < 0) {
                o.t0();
                throw null;
            }
            Object objInvoke = dVar.invoke(new Integer(i10), next, it.next());
            this.L$0 = lVar;
            this.L$1 = it;
            this.L$2 = objInvoke;
            this.I$0 = i12;
            this.label = 2;
            if (lVar.c(objInvoke, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            next = objInvoke;
            i10 = i12;
        }
        return kotlin.n.f10928a;
    }

    @Override // sf.c
    public final Object invoke(l lVar, kotlin.coroutines.c<? super kotlin.n> cVar) {
        return ((SequencesKt___SequencesKt$runningReduceIndexed$1) create(lVar, cVar)).invokeSuspend(kotlin.n.f10928a);
    }
}
