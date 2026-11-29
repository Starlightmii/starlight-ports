package kotlinx.coroutines.channels;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.builders.ListBuilder;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@nf.c(c = "kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt", f = "Channels.common.kt", l = {209}, m = "toList")
final class ChannelsKt__Channels_commonKt$toList$1<E> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;

    public ChannelsKt__Channels_commonKt$toList$1(kotlin.coroutines.c<? super ChannelsKt__Channels_commonKt$toList$1> cVar) {
        super(cVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        int i9 = (this.label | Integer.MIN_VALUE) - Integer.MIN_VALUE;
        this.label = i9;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        u uVar = null;
        if (i9 == 0) {
            kotlin.d.b(obj);
            new ListBuilder(0, 1, null);
            try {
                throw null;
            } catch (Throwable th) {
                th = th;
            }
        } else {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            d dVar = (d) this.L$3;
            u uVar2 = (u) this.L$2;
            List list = (List) this.L$1;
            List builder = (List) this.L$0;
            try {
                kotlin.d.b(obj);
                while (((Boolean) obj).booleanValue()) {
                    list.add(dVar.c());
                    this.L$0 = builder;
                    this.L$1 = list;
                    this.L$2 = uVar2;
                    this.L$3 = dVar;
                    this.label = 1;
                    obj = dVar.a(this);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                uVar2.b(null);
                kotlin.jvm.internal.j.g(builder, "builder");
                return ((ListBuilder) builder).build();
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
