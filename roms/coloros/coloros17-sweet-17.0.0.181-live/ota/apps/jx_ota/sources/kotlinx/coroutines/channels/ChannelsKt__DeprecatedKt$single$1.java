package kotlinx.coroutines.channels;

import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@nf.c(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", l = {166, 169}, m = "single")
final class ChannelsKt__DeprecatedKt$single$1<E> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;

    public ChannelsKt__DeprecatedKt$single$1(kotlin.coroutines.c<? super ChannelsKt__DeprecatedKt$single$1> cVar) {
        super(cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        u uVar;
        this.result = obj;
        int i9 = this.label | Integer.MIN_VALUE;
        this.label = i9;
        if ((i9 & Integer.MIN_VALUE) != 0) {
            this.label = i9 - Integer.MIN_VALUE;
        } else {
            this = new ChannelsKt__DeprecatedKt$single$1<>(this);
        }
        Object obj2 = this.result;
        Object obj3 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.label;
        u uVar2 = null;
        if (i10 != 0) {
            if (i10 == 1) {
                d dVar = (d) this.L$1;
                u uVar3 = (u) this.L$0;
                try {
                    kotlin.d.b(obj2);
                    if (!((Boolean) obj2).booleanValue()) {
                        throw new NoSuchElementException("ReceiveChannel is empty.");
                    }
                    Object objC = dVar.c();
                    this.L$0 = uVar3;
                    this.L$1 = objC;
                    this.label = 2;
                    Object objA = dVar.a(this);
                    if (objA != obj3) {
                        obj3 = objC;
                        obj2 = objA;
                        uVar = uVar3;
                    }
                    return obj3;
                } catch (Throwable th) {
                    th = th;
                    uVar2 = uVar3;
                }
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj3 = this.L$1;
                uVar = (u) this.L$0;
                try {
                    kotlin.d.b(obj2);
                } catch (Throwable th2) {
                    th = th2;
                    uVar2 = uVar;
                }
            }
            if (((Boolean) obj2).booleanValue()) {
                throw new IllegalArgumentException("ReceiveChannel has more than one element.");
            }
            uVar.b(null);
            return obj3;
        }
        kotlin.d.b(obj2);
        try {
            throw null;
        } catch (Throwable th3) {
            th = th3;
        }
        try {
            throw th;
        } catch (Throwable th4) {
            n.e(uVar2, th);
            throw th4;
        }
    }
}
