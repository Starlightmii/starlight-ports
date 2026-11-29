package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@nf.c(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", l = {514}, m = "indexOf")
final class ChannelsKt__DeprecatedKt$indexOf$1<E> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;

    public ChannelsKt__DeprecatedKt$indexOf$1(kotlin.coroutines.c<? super ChannelsKt__DeprecatedKt$indexOf$1> cVar) {
        super(cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        int i9 = this.label | Integer.MIN_VALUE;
        this.label = i9;
        if ((i9 & Integer.MIN_VALUE) != 0) {
            this.label = i9 - Integer.MIN_VALUE;
        } else {
            this = new ChannelsKt__DeprecatedKt$indexOf$1<>(this);
        }
        Object objA = this.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.label;
        u uVar = null;
        if (i10 == 0) {
            kotlin.d.b(objA);
            new Ref$IntRef();
            try {
                throw null;
            } catch (Throwable th) {
                th = th;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            d dVar = (d) this.L$3;
            u uVar2 = (u) this.L$2;
            Ref$IntRef ref$IntRef = (Ref$IntRef) this.L$1;
            Object obj2 = this.L$0;
            try {
                kotlin.d.b(objA);
                while (((Boolean) objA).booleanValue()) {
                    if (kotlin.jvm.internal.j.b(obj2, dVar.c())) {
                        Integer num = new Integer(ref$IntRef.element);
                        uVar2.b(null);
                        return num;
                    }
                    ref$IntRef.element++;
                    this.L$0 = obj2;
                    this.L$1 = ref$IntRef;
                    this.L$2 = uVar2;
                    this.L$3 = dVar;
                    this.label = 1;
                    objA = dVar.a(this);
                    if (objA == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                uVar2.b(null);
                return new Integer(-1);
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
