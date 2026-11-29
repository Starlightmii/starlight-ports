package kotlinx.coroutines.flow.internal;

import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/y;", "Lkotlin/n;", "<anonymous>", "(Lkotlinx/coroutines/y;)V"}, k = 3, mv = {2, 0, 0})
@nf.c(c = "kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1", f = "Combine.kt", l = {123}, m = "invokeSuspend")
final class CombineKt$zipImpl$1$1 extends SuspendLambda implements sf.c {
    final /* synthetic */ kotlinx.coroutines.flow.f $flow;
    final /* synthetic */ kotlinx.coroutines.flow.f $flow2;
    final /* synthetic */ kotlinx.coroutines.flow.g $this_unsafeFlow;
    final /* synthetic */ sf.d $transform;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlin/n;", "it", "<anonymous>", "(V)V"}, k = 3, mv = {2, 0, 0})
    @nf.c(c = "kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2", f = "Combine.kt", l = {124}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends SuspendLambda implements sf.c {
        final /* synthetic */ Object $cnt;
        final /* synthetic */ kotlinx.coroutines.o $collectJob;
        final /* synthetic */ kotlinx.coroutines.flow.f $flow;
        final /* synthetic */ kotlin.coroutines.i $scopeContext;
        final /* synthetic */ kotlinx.coroutines.channels.u $second;
        final /* synthetic */ kotlinx.coroutines.flow.g $this_unsafeFlow;
        final /* synthetic */ sf.d $transform;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(kotlinx.coroutines.flow.f fVar, kotlin.coroutines.i iVar, Object obj, kotlinx.coroutines.channels.u uVar, kotlinx.coroutines.flow.g gVar, sf.d dVar, kotlinx.coroutines.o oVar, kotlin.coroutines.c<? super AnonymousClass2> cVar) {
            super(2, cVar);
            this.$flow = fVar;
            this.$scopeContext = iVar;
            this.$cnt = obj;
            this.$second = uVar;
            this.$this_unsafeFlow = gVar;
            this.$transform = dVar;
            this.$collectJob = oVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.c<kotlin.n> create(Object obj, kotlin.coroutines.c<?> cVar) {
            return new AnonymousClass2(this.$flow, this.$scopeContext, this.$cnt, this.$second, this.$this_unsafeFlow, this.$transform, this.$collectJob, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i9 = this.label;
            if (i9 == 0) {
                kotlin.d.b(obj);
                kotlinx.coroutines.flow.f fVar = this.$flow;
                k kVar = new k(this.$scopeContext, this.$cnt, this.$second, this.$this_unsafeFlow, this.$transform, this.$collectJob);
                this.label = 1;
                if (fVar.collect(kVar, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i9 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.d.b(obj);
            }
            return kotlin.n.f10928a;
        }

        @Override // sf.c
        public final Object invoke(kotlin.n nVar, kotlin.coroutines.c<? super kotlin.n> cVar) {
            return ((AnonymousClass2) create(nVar, cVar)).invokeSuspend(kotlin.n.f10928a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CombineKt$zipImpl$1$1(kotlinx.coroutines.flow.f fVar, kotlinx.coroutines.flow.f fVar2, kotlinx.coroutines.flow.g gVar, sf.d dVar, kotlin.coroutines.c<? super CombineKt$zipImpl$1$1> cVar) {
        super(2, cVar);
        this.$flow2 = fVar;
        this.$flow = fVar2;
        this.$this_unsafeFlow = gVar;
        this.$transform = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<kotlin.n> create(Object obj, kotlin.coroutines.c<?> cVar) {
        CombineKt$zipImpl$1$1 combineKt$zipImpl$1$1 = new CombineKt$zipImpl$1$1(this.$flow2, this.$flow, this.$this_unsafeFlow, this.$transform, cVar);
        combineKt$zipImpl$1$1.L$0 = obj;
        return combineKt$zipImpl$1$1;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x008f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0091 A[Catch: all -> 0x001b, TRY_LEAVE, TryCatch #2 {all -> 0x001b, blocks: (B:6:0x0017, B:26:0x008b, B:30:0x0091), top: B:33:0x0017 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        kotlinx.coroutines.channels.u uVar;
        kotlinx.coroutines.o oVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i9 = this.label;
        kotlin.n nVar = kotlin.n.f10928a;
        if (i9 == 0) {
            kotlin.d.b(obj);
            y yVar = (y) this.L$0;
            kotlinx.coroutines.channels.r rVarF = kotlinx.coroutines.channels.n.f(yVar, 0, new CombineKt$zipImpl$1$1$second$1(this.$flow2, null), 3);
            x0 x0Var = new x0(null);
            rVarF.w(new kotlinx.coroutines.channels.q(x0Var, 1));
            try {
                kotlin.coroutines.i f1799b = yVar.getF1799b();
                Object objM = kotlinx.coroutines.internal.a.m(f1799b);
                kotlin.coroutines.i iVarPlus = yVar.getF1799b().plus(x0Var);
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$flow, f1799b, objM, rVarF, this.$this_unsafeFlow, this.$transform, x0Var, null);
                this.L$0 = rVarF;
                this.L$1 = x0Var;
                this.label = 1;
                if (b.c(iVarPlus, nVar, kotlinx.coroutines.internal.a.m(iVarPlus), anonymousClass2, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                uVar = rVarF;
            } catch (AbortFlowException e3) {
                e = e3;
                uVar = rVarF;
                oVar = x0Var;
                if (e.owner == oVar) {
                    throw e;
                }
            } catch (Throwable th) {
                th = th;
                uVar = rVarF;
                uVar.b(null);
                throw th;
            }
        } else {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            oVar = (kotlinx.coroutines.o) this.L$1;
            uVar = (kotlinx.coroutines.channels.u) this.L$0;
            try {
                try {
                    kotlin.d.b(obj);
                } catch (AbortFlowException e10) {
                    e = e10;
                    if (e.owner == oVar) {
                        throw e;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                uVar.b(null);
                throw th;
            }
        }
        uVar.b(null);
        return nVar;
    }

    @Override // sf.c
    public final Object invoke(y yVar, kotlin.coroutines.c<? super kotlin.n> cVar) {
        return ((CombineKt$zipImpl$1$1) create(yVar, cVar)).invokeSuspend(kotlin.n.f10928a);
    }
}
