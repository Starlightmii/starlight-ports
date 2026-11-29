package androidx.lifecycle;

import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@"}, d2 = {"T", "Lkotlinx/coroutines/y;", "<anonymous>"}, k = 3, mv = {1, 6, 0})
@nf.c(c = "androidx.lifecycle.PausingDispatcherKt$whenStateAtLeast$2", f = "PausingDispatcher.kt", l = {162}, m = "invokeSuspend")
final class PausingDispatcherKt$whenStateAtLeast$2 extends SuspendLambda implements sf.c {
    final /* synthetic */ sf.c $block;
    final /* synthetic */ Lifecycle$State $minState;
    final /* synthetic */ r $this_whenStateAtLeast;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PausingDispatcherKt$whenStateAtLeast$2(r rVar, Lifecycle$State lifecycle$State, sf.c cVar, kotlin.coroutines.c<? super PausingDispatcherKt$whenStateAtLeast$2> cVar2) {
        super(2, cVar2);
        this.$this_whenStateAtLeast = rVar;
        this.$minState = lifecycle$State;
        this.$block = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<kotlin.n> create(Object obj, kotlin.coroutines.c<?> cVar) {
        PausingDispatcherKt$whenStateAtLeast$2 pausingDispatcherKt$whenStateAtLeast$2 = new PausingDispatcherKt$whenStateAtLeast$2(this.$this_whenStateAtLeast, this.$minState, this.$block, cVar);
        pausingDispatcherKt$whenStateAtLeast$2.L$0 = obj;
        return pausingDispatcherKt$whenStateAtLeast$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        s sVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i9 = this.label;
        if (i9 != 0) {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            sVar = (s) this.L$0;
            try {
                kotlin.d.b(obj);
                sVar.a();
                return obj;
            } catch (Throwable th) {
                th = th;
                sVar.a();
                throw th;
            }
        }
        kotlin.d.b(obj);
        kotlinx.coroutines.w0 w0Var = (kotlinx.coroutines.w0) ((kotlinx.coroutines.y) this.L$0).getF1799b().get(kotlinx.coroutines.v.f11258b);
        if (w0Var == null) {
            throw new IllegalStateException("when[State] methods should have a parent job");
        }
        o0 o0Var = new o0();
        s sVar2 = new s(this.$this_whenStateAtLeast, this.$minState, o0Var.c, w0Var);
        try {
            sf.c cVar = this.$block;
            this.L$0 = sVar2;
            this.label = 1;
            obj = kotlinx.coroutines.a0.x(o0Var, cVar, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
            sVar = sVar2;
            sVar.a();
            return obj;
        } catch (Throwable th2) {
            th = th2;
            sVar = sVar2;
            sVar.a();
            throw th;
        }
    }

    @Override // sf.c
    public final Object invoke(kotlinx.coroutines.y yVar, kotlin.coroutines.c<Object> cVar) {
        return ((PausingDispatcherKt$whenStateAtLeast$2) create(yVar, cVar)).invokeSuspend(kotlin.n.f10928a);
    }
}
