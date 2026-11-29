package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@nf.c(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", l = {68}, m = "elementAt")
final class ChannelsKt__DeprecatedKt$elementAt$1<E> extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;

    public ChannelsKt__DeprecatedKt$elementAt$1(kotlin.coroutines.c<? super ChannelsKt__DeprecatedKt$elementAt$1> cVar) {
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
            this = new ChannelsKt__DeprecatedKt$elementAt$1<>(this);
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
            int i11 = this.I$1;
            int i12 = this.I$0;
            d dVar = (d) this.L$1;
            u uVar2 = (u) this.L$0;
            try {
                kotlin.d.b(objA);
                while (((Boolean) objA).booleanValue()) {
                    Object objC = dVar.c();
                    int i13 = i11 + 1;
                    if (i12 == i11) {
                        uVar2.b(null);
                        return objC;
                    }
                    this.L$0 = uVar2;
                    this.L$1 = dVar;
                    this.I$0 = i12;
                    this.I$1 = i13;
                    this.label = 1;
                    objA = dVar.a(this);
                    if (objA == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    i11 = i13;
                }
                throw new IndexOutOfBoundsException("ReceiveChannel doesn't contain element at index " + i12 + '.');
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
