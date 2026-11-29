package kotlin.sequences;

import kotlin.Metadata;
import kotlin.collections.w;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lkotlin/collections/w;", "it", "", "invoke", "(Lkotlin/collections/w;)Ljava/lang/Boolean;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
final class SequencesKt___SequencesKt$filterIndexed$1 extends Lambda implements sf.b {
    final /* synthetic */ sf.c $predicate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SequencesKt___SequencesKt$filterIndexed$1(sf.c cVar) {
        super(1);
        this.$predicate = cVar;
    }

    @Override // sf.b
    public final Boolean invoke(w it) {
        kotlin.jvm.internal.j.g(it, "it");
        return (Boolean) this.$predicate.invoke(Integer.valueOf(it.f10878a), it.f10879b);
    }
}
