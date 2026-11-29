package kotlin.sequences;

import com.allawn.cryptography.entity.CertParameters;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.o;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00020\u0003H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", CertParameters.COUNTRY, "R", "Lkotlin/sequences/l;", "Lkotlin/n;", "<anonymous>", "(Lkotlin/sequences/l;)V"}, k = 3, mv = {1, 9, 0})
@nf.c(c = "kotlin.sequences.SequencesKt__SequencesKt$flatMapIndexed$1", f = "Sequences.kt", l = {350}, m = "invokeSuspend")
final class SequencesKt__SequencesKt$flatMapIndexed$1 extends RestrictedSuspendLambda implements sf.c {
    final /* synthetic */ sf.b $iterator;
    final /* synthetic */ j $source;
    final /* synthetic */ sf.c $transform;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SequencesKt__SequencesKt$flatMapIndexed$1(j jVar, sf.c cVar, sf.b bVar, kotlin.coroutines.c<? super SequencesKt__SequencesKt$flatMapIndexed$1> cVar2) {
        super(2, cVar2);
        this.$source = jVar;
        this.$transform = cVar;
        this.$iterator = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<kotlin.n> create(Object obj, kotlin.coroutines.c<?> cVar) {
        SequencesKt__SequencesKt$flatMapIndexed$1 sequencesKt__SequencesKt$flatMapIndexed$1 = new SequencesKt__SequencesKt$flatMapIndexed$1(this.$source, this.$transform, this.$iterator, cVar);
        sequencesKt__SequencesKt$flatMapIndexed$1.L$0 = obj;
        return sequencesKt__SequencesKt$flatMapIndexed$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        l lVar;
        int i9;
        Iterator it;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 == 0) {
            kotlin.d.b(obj);
            lVar = (l) this.L$0;
            i9 = 0;
            it = this.$source.iterator();
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i11 = this.I$0;
            it = (Iterator) this.L$1;
            lVar = (l) this.L$0;
            kotlin.d.b(obj);
            i9 = i11;
        }
        while (it.hasNext()) {
            Object next = it.next();
            sf.c cVar = this.$transform;
            int i12 = i9 + 1;
            if (i9 < 0) {
                o.t0();
                throw null;
            }
            Iterator it2 = (Iterator) this.$iterator.invoke(cVar.invoke(new Integer(i9), next));
            this.L$0 = lVar;
            this.L$1 = it;
            this.I$0 = i12;
            this.label = 1;
            if (lVar.d(it2, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            i9 = i12;
        }
        return kotlin.n.f10928a;
    }

    @Override // sf.c
    public final Object invoke(l lVar, kotlin.coroutines.c<? super kotlin.n> cVar) {
        return ((SequencesKt__SequencesKt$flatMapIndexed$1) create(lVar, cVar)).invokeSuspend(kotlin.n.f10928a);
    }
}
