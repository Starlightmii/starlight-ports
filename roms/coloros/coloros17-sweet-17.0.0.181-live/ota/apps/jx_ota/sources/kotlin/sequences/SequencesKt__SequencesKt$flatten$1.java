package kotlin.sequences;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010(\n\u0002\b\u0003\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lkotlin/sequences/j;", "it", "", "invoke", "(Lkotlin/sequences/j;)Ljava/util/Iterator;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
final class SequencesKt__SequencesKt$flatten$1 extends Lambda implements sf.b {
    public static final SequencesKt__SequencesKt$flatten$1 INSTANCE = new SequencesKt__SequencesKt$flatten$1();

    public SequencesKt__SequencesKt$flatten$1() {
        super(1);
    }

    @Override // sf.b
    public final Iterator<Object> invoke(j it) {
        kotlin.jvm.internal.j.g(it, "it");
        return it.iterator();
    }
}
