package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@nf.c(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", l = {514}, m = "lastIndexOf")
final class ChannelsKt__DeprecatedKt$lastIndexOf$1<E> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;

    public ChannelsKt__DeprecatedKt$lastIndexOf$1(kotlin.coroutines.c<? super ChannelsKt__DeprecatedKt$lastIndexOf$1> cVar) {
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
            this = new ChannelsKt__DeprecatedKt$lastIndexOf$1<>(this);
        }
        Object objA = this.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.label;
        u uVar = null;
        if (i10 == 0) {
            kotlin.d.b(objA);
            new Ref$IntRef().element = -1;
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
            d dVar = (d) this.L$4;
            u uVar2 = (u) this.L$3;
            Ref$IntRef ref$IntRef = (Ref$IntRef) this.L$2;
            Ref$IntRef ref$IntRef2 = (Ref$IntRef) this.L$1;
            Object obj2 = this.L$0;
            try {
                kotlin.d.b(objA);
                while (((Boolean) objA).booleanValue()) {
                    if (kotlin.jvm.internal.j.b(obj2, dVar.c())) {
                        ref$IntRef2.element = ref$IntRef.element;
                    }
                    ref$IntRef.element++;
                    this.L$0 = obj2;
                    this.L$1 = ref$IntRef2;
                    this.L$2 = ref$IntRef;
                    this.L$3 = uVar2;
                    this.L$4 = dVar;
                    this.label = 1;
                    objA = dVar.a(this);
                    if (objA == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                uVar2.b(null);
                return new Integer(ref$IntRef2.element);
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
