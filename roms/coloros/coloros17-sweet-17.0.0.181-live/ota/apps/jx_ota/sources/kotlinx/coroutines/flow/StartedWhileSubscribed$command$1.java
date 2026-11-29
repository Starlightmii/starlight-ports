package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlinx/coroutines/flow/g;", "Lkotlinx/coroutines/flow/SharingCommand;", "", "count", "Lkotlin/n;", "<anonymous>", "(Lkotlinx/coroutines/flow/g;I)V"}, k = 3, mv = {2, 0, 0})
@nf.c(c = "kotlinx.coroutines.flow.StartedWhileSubscribed$command$1", f = "SharingStarted.kt", l = {174, 176, 178, 179, 181}, m = "invokeSuspend")
final class StartedWhileSubscribed$command$1 extends SuspendLambda implements sf.d {
    /* synthetic */ int I$0;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ n2 this$0;

    public StartedWhileSubscribed$command$1(n2 n2Var, kotlin.coroutines.c<? super StartedWhileSubscribed$command$1> cVar) {
        super(3, cVar);
    }

    @Override // sf.d
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((g) obj, ((Number) obj2).intValue(), (kotlin.coroutines.c<? super kotlin.n>) obj3);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i9 = this.label;
        if (i9 == 0) {
            kotlin.d.b(obj);
            g gVar = (g) this.L$0;
            if (this.I$0 <= 0) {
                throw null;
            }
            SharingCommand sharingCommand = SharingCommand.START;
            this.label = 1;
            if (gVar.emit(sharingCommand, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i9 == 1) {
            kotlin.d.b(obj);
        } else {
            if (i9 == 2) {
                kotlin.d.b(obj);
                throw null;
            }
            if (i9 == 3) {
                kotlin.d.b(obj);
                throw null;
            }
            if (i9 != 4) {
                if (i9 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.d.b(obj);
            } else {
                g gVar2 = (g) this.L$0;
                kotlin.d.b(obj);
                SharingCommand sharingCommand2 = SharingCommand.STOP_AND_RESET_REPLAY_CACHE;
                this.L$0 = null;
                this.label = 5;
                if (gVar2.emit(sharingCommand2, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        }
        return kotlin.n.f10928a;
    }

    public final Object invoke(g gVar, int i9, kotlin.coroutines.c<? super kotlin.n> cVar) {
        StartedWhileSubscribed$command$1 startedWhileSubscribed$command$1 = new StartedWhileSubscribed$command$1(null, cVar);
        startedWhileSubscribed$command$1.L$0 = gVar;
        startedWhileSubscribed$command$1.I$0 = i9;
        return startedWhileSubscribed$command$1.invokeSuspend(kotlin.n.f10928a);
    }
}
