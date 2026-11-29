package kotlin.sequences;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.o;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lkotlin/sequences/l;", "Lkotlin/n;", "<anonymous>", "(Lkotlin/sequences/l;)V"}, k = 3, mv = {1, 9, 0})
@nf.c(c = "kotlin.sequences.SequencesKt__SequencesKt$shuffled$1", f = "Sequences.kt", l = {145}, m = "invokeSuspend")
final class SequencesKt__SequencesKt$shuffled$1 extends RestrictedSuspendLambda implements sf.c {
    final /* synthetic */ kotlin.random.c $random;
    final /* synthetic */ j $this_shuffled;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SequencesKt__SequencesKt$shuffled$1(j jVar, kotlin.random.c cVar, kotlin.coroutines.c<? super SequencesKt__SequencesKt$shuffled$1> cVar2) {
        super(2, cVar2);
        this.$this_shuffled = jVar;
        this.$random = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<kotlin.n> create(Object obj, kotlin.coroutines.c<?> cVar) {
        SequencesKt__SequencesKt$shuffled$1 sequencesKt__SequencesKt$shuffled$1 = new SequencesKt__SequencesKt$shuffled$1(this.$this_shuffled, this.$random, cVar);
        sequencesKt__SequencesKt$shuffled$1.L$0 = obj;
        return sequencesKt__SequencesKt$shuffled$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List list;
        l lVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i9 = this.label;
        if (i9 == 0) {
            kotlin.d.b(obj);
            l lVar2 = (l) this.L$0;
            j jVar = this.$this_shuffled;
            kotlin.jvm.internal.j.g(jVar, "<this>");
            ArrayList arrayList = new ArrayList();
            Iterator it = jVar.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
            list = arrayList;
            lVar = lVar2;
        } else {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) this.L$1;
            lVar = (l) this.L$0;
            kotlin.d.b(obj);
        }
        while (!list.isEmpty()) {
            int iNextInt = this.$random.nextInt(list.size());
            if (list.isEmpty()) {
                throw new NoSuchElementException("List is empty.");
            }
            Object objRemove = list.remove(o.r0(list));
            if (iNextInt < list.size()) {
                objRemove = list.set(iNextInt, objRemove);
            }
            this.L$0 = lVar;
            this.L$1 = list;
            this.label = 1;
            if (lVar.c(objRemove, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return kotlin.n.f10928a;
    }

    @Override // sf.c
    public final Object invoke(l lVar, kotlin.coroutines.c<? super kotlin.n> cVar) {
        return ((SequencesKt__SequencesKt$shuffled$1) create(lVar, cVar)).invokeSuspend(kotlin.n.f10928a);
    }
}
