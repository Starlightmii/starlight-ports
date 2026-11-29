package kotlinx.coroutines.channels;

import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@nf.c(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", l = {514}, m = "toMap")
final class ChannelsKt__DeprecatedKt$toMap$2<K, V, M extends Map<? super K, ? super V>> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;

    public ChannelsKt__DeprecatedKt$toMap$2(kotlin.coroutines.c<? super ChannelsKt__DeprecatedKt$toMap$2> cVar) {
        super(cVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        int i9 = this.label | Integer.MIN_VALUE;
        this.label = i9;
        if ((i9 & Integer.MIN_VALUE) != 0) {
            this.label = i9 - Integer.MIN_VALUE;
        } else {
            this = new ChannelsKt__DeprecatedKt$toMap$2<>(this);
        }
        Object objA = this.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.label;
        u uVar = null;
        if (i10 == 0) {
            kotlin.d.b(objA);
            try {
                throw null;
            } catch (Throwable th) {
                th = th;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            d dVar = (d) this.L$2;
            u uVar2 = (u) this.L$1;
            Map map = (Map) this.L$0;
            try {
                kotlin.d.b(objA);
                while (((Boolean) objA).booleanValue()) {
                    Pair pair = (Pair) dVar.c();
                    map.put(pair.getFirst(), pair.getSecond());
                    this.L$0 = map;
                    this.L$1 = uVar2;
                    this.L$2 = dVar;
                    this.label = 1;
                    objA = dVar.a(this);
                    if (objA == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                uVar2.b(null);
                return map;
            } catch (Throwable th2) {
                th = th2;
                uVar = uVar2;
            }
        }
        try {
            throw th;
        } catch (Throwable th3) {
            n.e(uVar, th);
            throw th3;
        }
    }
}
