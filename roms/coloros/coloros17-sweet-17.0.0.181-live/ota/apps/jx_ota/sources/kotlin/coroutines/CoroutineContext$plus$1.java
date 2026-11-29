package kotlin.coroutines;

import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/coroutines/i;", "acc", "Lkotlin/coroutines/g;", "element", "invoke", "(Lkotlin/coroutines/i;Lkotlin/coroutines/g;)Lkotlin/coroutines/i;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
final class CoroutineContext$plus$1 extends Lambda implements sf.c {
    public static final CoroutineContext$plus$1 INSTANCE = new CoroutineContext$plus$1();

    public CoroutineContext$plus$1() {
        super(2);
    }

    @Override // sf.c
    public final i invoke(i acc, g element) {
        CombinedContext combinedContext;
        j.g(acc, "acc");
        j.g(element, "element");
        i iVarMinusKey = acc.minusKey(element.getKey());
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
        if (iVarMinusKey == emptyCoroutineContext) {
            return element;
        }
        d dVar = d.f10886a;
        e eVar = (e) iVarMinusKey.get(dVar);
        if (eVar == null) {
            combinedContext = new CombinedContext(iVarMinusKey, element);
        } else {
            i iVarMinusKey2 = iVarMinusKey.minusKey(dVar);
            if (iVarMinusKey2 == emptyCoroutineContext) {
                return new CombinedContext(element, eVar);
            }
            combinedContext = new CombinedContext(new CombinedContext(iVarMinusKey2, element), eVar);
        }
        return combinedContext;
    }
}
