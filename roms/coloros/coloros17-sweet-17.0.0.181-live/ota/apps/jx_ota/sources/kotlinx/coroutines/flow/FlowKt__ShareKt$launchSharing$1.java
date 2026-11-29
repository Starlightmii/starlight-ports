package kotlinx.coroutines.flow;

import com.opos.process.bridge.provider.BuildConfig;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/y;", "Lkotlin/n;", "<anonymous>", "(Lkotlinx/coroutines/y;)V"}, k = 3, mv = {2, 0, 0})
@nf.c(c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1", f = "Share.kt", l = {210, 214, 215, 221}, m = "invokeSuspend")
final class FlowKt__ShareKt$launchSharing$1 extends SuspendLambda implements sf.c {
    final /* synthetic */ Object $initialValue;
    final /* synthetic */ b2 $shared;
    final /* synthetic */ k2 $started;
    final /* synthetic */ f $upstream;
    int label;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @nf.c(c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$1", f = "Share.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements sf.c {
        /* synthetic */ int I$0;
        int label;

        public AnonymousClass1(kotlin.coroutines.c<? super AnonymousClass1> cVar) {
            super(2, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.c<kotlin.n> create(Object obj, kotlin.coroutines.c<?> cVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(cVar);
            anonymousClass1.I$0 = ((Number) obj).intValue();
            return anonymousClass1;
        }

        public final Object invoke(int i9, kotlin.coroutines.c<? super Boolean> cVar) {
            return ((AnonymousClass1) create(Integer.valueOf(i9), cVar)).invokeSuspend(kotlin.n.f10928a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.d.b(obj);
            return Boolean.valueOf(this.I$0 > 0);
        }

        @Override // sf.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke(((Number) obj).intValue(), (kotlin.coroutines.c<? super Boolean>) obj2);
        }
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/flow/SharingCommand;", "it", "Lkotlin/n;", "<anonymous>", "(Lkotlinx/coroutines/flow/SharingCommand;)V"}, k = 3, mv = {2, 0, 0})
    @nf.c(c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$2", f = "Share.kt", l = {BuildConfig.SDK_VER_CODE}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends SuspendLambda implements sf.c {
        final /* synthetic */ Object $initialValue;
        final /* synthetic */ b2 $shared;
        final /* synthetic */ f $upstream;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(f fVar, b2 b2Var, Object obj, kotlin.coroutines.c<? super AnonymousClass2> cVar) {
            super(2, cVar);
            this.$upstream = fVar;
            this.$shared = b2Var;
            this.$initialValue = obj;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.c<kotlin.n> create(Object obj, kotlin.coroutines.c<?> cVar) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$upstream, this.$shared, this.$initialValue, cVar);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i9 = this.label;
            if (i9 == 0) {
                kotlin.d.b(obj);
                int i10 = c1.$EnumSwitchMapping$0[((SharingCommand) this.L$0).ordinal()];
                if (i10 == 1) {
                    f fVar = this.$upstream;
                    b2 b2Var = this.$shared;
                    this.label = 1;
                    if (fVar.collect(b2Var, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else if (i10 != 2) {
                    if (i10 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    Object obj2 = this.$initialValue;
                    if (obj2 == h.f11079a) {
                        this.$shared.b();
                    } else {
                        this.$shared.c(obj2);
                    }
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
        public final Object invoke(SharingCommand sharingCommand, kotlin.coroutines.c<? super kotlin.n> cVar) {
            return ((AnonymousClass2) create(sharingCommand, cVar)).invokeSuspend(kotlin.n.f10928a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowKt__ShareKt$launchSharing$1(k2 k2Var, f fVar, b2 b2Var, Object obj, kotlin.coroutines.c<? super FlowKt__ShareKt$launchSharing$1> cVar) {
        super(2, cVar);
        this.$started = k2Var;
        this.$upstream = fVar;
        this.$shared = b2Var;
        this.$initialValue = obj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<kotlin.n> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new FlowKt__ShareKt$launchSharing$1(this.$started, this.$upstream, this.$shared, this.$initialValue, cVar);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0063 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        f fVar;
        b2 b2Var;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i9 = this.label;
        kotlin.n nVar = kotlin.n.f10928a;
        if (i9 != 0) {
            if (i9 != 1) {
                if (i9 == 2) {
                    kotlin.d.b(obj);
                    fVar = this.$upstream;
                    b2Var = this.$shared;
                    this.label = 3;
                    if (fVar.collect(b2Var, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else if (i9 != 3 && i9 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
            kotlin.d.b(obj);
        } else {
            kotlin.d.b(obj);
            k2 k2Var = this.$started;
            if (k2Var == j2.f11117a) {
                f fVar2 = this.$upstream;
                b2 b2Var2 = this.$shared;
                this.label = 1;
                if (fVar2.collect(b2Var2, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else if (k2Var == j2.f11118b) {
                kotlinx.coroutines.flow.internal.w wVarH = ((kotlinx.coroutines.flow.internal.a) this.$shared).h();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(null);
                this.label = 2;
                if (h.e(wVarH, anonymousClass1, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                fVar = this.$upstream;
                b2Var = this.$shared;
                this.label = 3;
                if (fVar.collect(b2Var, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                f fVarA = k2Var.a(((kotlinx.coroutines.flow.internal.a) this.$shared).h());
                if (!(fVarA instanceof o2)) {
                    if (fVarA instanceof e) {
                    } else {
                        fVarA = new e(fVarA);
                    }
                }
                f fVar3 = fVarA;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$upstream, this.$shared, this.$initialValue, null);
                this.label = 4;
                int i10 = t0.f11130a;
                Object objCollect = h.b(new kotlinx.coroutines.flow.internal.i(new FlowKt__MergeKt$mapLatest$1(anonymousClass2, null), fVar3, EmptyCoroutineContext.INSTANCE, -2, BufferOverflow.SUSPEND)).collect(kotlinx.coroutines.flow.internal.q.f11109a, this);
                if (objCollect != coroutineSingletons) {
                    objCollect = nVar;
                }
                if (objCollect != coroutineSingletons) {
                    objCollect = nVar;
                }
                if (objCollect == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        }
        return nVar;
    }

    @Override // sf.c
    public final Object invoke(kotlinx.coroutines.y yVar, kotlin.coroutines.c<? super kotlin.n> cVar) {
        return ((FlowKt__ShareKt$launchSharing$1) create(yVar, cVar)).invokeSuspend(kotlin.n.f10928a);
    }
}
