package androidx.lifecycle;

import com.heytap.usercenter.accountsdk.helper.Constants;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/y;", "Lkotlin/n;", "<anonymous>", "(Lkotlinx/coroutines/y;)V"}, k = 3, mv = {1, 6, 0})
@nf.c(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3", f = "RepeatOnLifecycle.kt", l = {84}, m = "invokeSuspend")
final class RepeatOnLifecycleKt$repeatOnLifecycle$3 extends SuspendLambda implements sf.c {
    final /* synthetic */ sf.c $block;
    final /* synthetic */ Lifecycle$State $state;
    final /* synthetic */ r $this_repeatOnLifecycle;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: renamed from: androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/y;", "Lkotlin/n;", "<anonymous>", "(Lkotlinx/coroutines/y;)V"}, k = 3, mv = {1, 6, 0})
    @nf.c(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1", f = "RepeatOnLifecycle.kt", l = {166}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements sf.c {
        final /* synthetic */ kotlinx.coroutines.y $$this$coroutineScope;
        final /* synthetic */ sf.c $block;
        final /* synthetic */ Lifecycle$State $state;
        final /* synthetic */ r $this_repeatOnLifecycle;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(r rVar, Lifecycle$State lifecycle$State, kotlinx.coroutines.y yVar, sf.c cVar, kotlin.coroutines.c<? super AnonymousClass1> cVar2) {
            super(2, cVar2);
            this.$this_repeatOnLifecycle = rVar;
            this.$state = lifecycle$State;
            this.$$this$coroutineScope = yVar;
            this.$block = cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.c<kotlin.n> create(Object obj, kotlin.coroutines.c<?> cVar) {
            return new AnonymousClass1(this.$this_repeatOnLifecycle, this.$state, this.$$this$coroutineScope, this.$block, cVar);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x009f  */
        /* JADX WARN: Code duplicated, block: B:25:0x00a9  */
        /* JADX WARN: Code duplicated, block: B:31:0x00b8  */
        /* JADX WARN: Code duplicated, block: B:34:0x00c2  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r12v0, types: [T, androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1, androidx.lifecycle.x] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Ref$ObjectRef ref$ObjectRef;
            Ref$ObjectRef ref$ObjectRef2;
            kotlinx.coroutines.w0 w0Var;
            w wVar;
            kotlinx.coroutines.w0 w0Var2;
            w wVar2;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i9 = this.label;
            kotlin.n nVar = kotlin.n.f10928a;
            if (i9 != 0) {
                if (i9 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ref$ObjectRef2 = (Ref$ObjectRef) this.L$1;
                ref$ObjectRef = (Ref$ObjectRef) this.L$0;
                try {
                    kotlin.d.b(obj);
                    w0Var2 = (kotlinx.coroutines.w0) ref$ObjectRef.element;
                    if (w0Var2 != null) {
                        w0Var2.b(null);
                    }
                    wVar2 = (w) ref$ObjectRef2.element;
                    if (wVar2 != null) {
                        this.$this_repeatOnLifecycle.b(wVar2);
                    }
                    return nVar;
                } catch (Throwable th) {
                    th = th;
                    w0Var = (kotlinx.coroutines.w0) ref$ObjectRef.element;
                    if (w0Var != null) {
                        w0Var.b(null);
                    }
                    wVar = (w) ref$ObjectRef2.element;
                    if (wVar != null) {
                        this.$this_repeatOnLifecycle.b(wVar);
                    }
                    throw th;
                }
            }
            kotlin.d.b(obj);
            if (((b0) this.$this_repeatOnLifecycle).c == Lifecycle$State.DESTROYED) {
                return nVar;
            }
            final Ref$ObjectRef ref$ObjectRef3 = new Ref$ObjectRef();
            Ref$ObjectRef ref$ObjectRef4 = new Ref$ObjectRef();
            try {
                Lifecycle$State lifecycle$State = this.$state;
                r rVar = this.$this_repeatOnLifecycle;
                final kotlinx.coroutines.y yVar = this.$$this$coroutineScope;
                final sf.c cVar = this.$block;
                this.L$0 = ref$ObjectRef3;
                this.L$1 = ref$ObjectRef4;
                this.L$2 = lifecycle$State;
                this.L$3 = rVar;
                this.L$4 = yVar;
                this.L$5 = cVar;
                this.label = 1;
                final kotlinx.coroutines.i iVar = new kotlinx.coroutines.i(1, v6.a.A(this));
                iVar.v();
                final Lifecycle$Event lifecycle$EventUpTo = Lifecycle$Event.upTo(lifecycle$State);
                final Lifecycle$Event lifecycle$EventDownFrom = Lifecycle$Event.downFrom(lifecycle$State);
                final kotlinx.coroutines.sync.e eVar = new kotlinx.coroutines.sync.e(false);
                ?? r12 = new w() { // from class: androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1

                    /* JADX INFO: renamed from: androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1, reason: invalid class name */
                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/y;", "Lkotlin/n;", "<anonymous>", "(Lkotlinx/coroutines/y;)V"}, k = 3, mv = {1, 6, 0})
                    @nf.c(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1", f = "RepeatOnLifecycle.kt", l = {Constants.REQUESTCODE_USERCENTER_BINDINFO, 110}, m = "invokeSuspend")
                    final class AnonymousClass1 extends SuspendLambda implements sf.c {
                        final /* synthetic */ sf.c $block;
                        final /* synthetic */ kotlinx.coroutines.sync.a $mutex;
                        Object L$0;
                        Object L$1;
                        int label;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(kotlinx.coroutines.sync.a aVar, sf.c cVar, kotlin.coroutines.c<? super AnonymousClass1> cVar2) {
                            super(2, cVar2);
                            this.$mutex = aVar;
                            this.$block = cVar;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final kotlin.coroutines.c<kotlin.n> create(Object obj, kotlin.coroutines.c<?> cVar) {
                            return new AnonymousClass1(this.$mutex, this.$block, cVar);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) throws Throwable {
                            sf.c cVar;
                            kotlinx.coroutines.sync.e eVar;
                            kotlinx.coroutines.sync.a aVar;
                            Throwable th;
                            kotlinx.coroutines.sync.a aVar2;
                            kotlinx.coroutines.sync.a aVar3;
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                            int i9 = this.label;
                            try {
                                if (i9 == 0) {
                                    kotlin.d.b(obj);
                                    kotlinx.coroutines.sync.a aVar4 = this.$mutex;
                                    cVar = this.$block;
                                    this.L$0 = aVar4;
                                    this.L$1 = cVar;
                                    this.label = 1;
                                    eVar = (kotlinx.coroutines.sync.e) aVar4;
                                    if (eVar.c(this) == coroutineSingletons) {
                                        aVar = eVar;
                                        return coroutineSingletons;
                                    }
                                } else {
                                    if (i9 != 1) {
                                        if (i9 != 2) {
                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        }
                                        aVar2 = (kotlinx.coroutines.sync.a) this.L$0;
                                        try {
                                            kotlin.d.b(obj);
                                            aVar3 = aVar2;
                                            ((kotlinx.coroutines.sync.e) aVar3).d(null);
                                            return kotlin.n.f10928a;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            ((kotlinx.coroutines.sync.e) aVar2).d(null);
                                            throw th;
                                        }
                                    }
                                    cVar = (sf.c) this.L$1;
                                    kotlinx.coroutines.sync.a aVar5 = (kotlinx.coroutines.sync.a) this.L$0;
                                    kotlin.d.b(obj);
                                    aVar = aVar5;
                                }
                                aVar = eVar;
                                RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1 repeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1 = new RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1(cVar, null);
                                this.L$0 = aVar;
                                this.L$1 = null;
                                this.label = 2;
                                if (kotlinx.coroutines.a0.d(repeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1, this) == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                                aVar3 = aVar;
                                ((kotlinx.coroutines.sync.e) aVar3).d(null);
                                return kotlin.n.f10928a;
                            } catch (Throwable th3) {
                                kotlinx.coroutines.sync.a aVar6 = aVar;
                                th = th3;
                                aVar2 = aVar6;
                                ((kotlinx.coroutines.sync.e) aVar2).d(null);
                                throw th;
                            }
                        }

                        @Override // sf.c
                        public final Object invoke(kotlinx.coroutines.y yVar, kotlin.coroutines.c<? super kotlin.n> cVar) {
                            return ((AnonymousClass1) create(yVar, cVar)).invokeSuspend(kotlin.n.f10928a);
                        }
                    }

                    /* JADX WARN: Type inference failed for: r3v3, types: [T, kotlinx.coroutines.k1] */
                    @Override // androidx.lifecycle.w
                    public final void onStateChanged(y yVar2, Lifecycle$Event lifecycle$Event) {
                        Ref$ObjectRef ref$ObjectRef5 = ref$ObjectRef3;
                        if (lifecycle$Event == lifecycle$EventUpTo) {
                            ref$ObjectRef5.element = kotlinx.coroutines.a0.p(yVar, null, null, new AnonymousClass1(eVar, cVar, null), 3);
                            return;
                        }
                        if (lifecycle$Event == lifecycle$EventDownFrom) {
                            kotlinx.coroutines.w0 w0Var3 = (kotlinx.coroutines.w0) ref$ObjectRef5.element;
                            if (w0Var3 != null) {
                                w0Var3.b(null);
                            }
                            ref$ObjectRef5.element = null;
                        }
                        if (lifecycle$Event == Lifecycle$Event.ON_DESTROY) {
                            iVar.resumeWith(Result.m48constructorimpl(kotlin.n.f10928a));
                        }
                    }
                };
                ref$ObjectRef4.element = r12;
                rVar.a(r12);
                if (iVar.u() == coroutineSingletons) {
                    return coroutineSingletons;
                }
                ref$ObjectRef = ref$ObjectRef3;
                ref$ObjectRef2 = ref$ObjectRef4;
                w0Var2 = (kotlinx.coroutines.w0) ref$ObjectRef.element;
                if (w0Var2 != null) {
                    w0Var2.b(null);
                }
                wVar2 = (w) ref$ObjectRef2.element;
                if (wVar2 != null) {
                    this.$this_repeatOnLifecycle.b(wVar2);
                }
                return nVar;
            } catch (Throwable th2) {
                th = th2;
                ref$ObjectRef = ref$ObjectRef3;
                ref$ObjectRef2 = ref$ObjectRef4;
                w0Var = (kotlinx.coroutines.w0) ref$ObjectRef.element;
                if (w0Var != null) {
                    w0Var.b(null);
                }
                wVar = (w) ref$ObjectRef2.element;
                if (wVar != null) {
                    this.$this_repeatOnLifecycle.b(wVar);
                }
                throw th;
            }
        }

        @Override // sf.c
        public final Object invoke(kotlinx.coroutines.y yVar, kotlin.coroutines.c<? super kotlin.n> cVar) {
            return ((AnonymousClass1) create(yVar, cVar)).invokeSuspend(kotlin.n.f10928a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RepeatOnLifecycleKt$repeatOnLifecycle$3(r rVar, Lifecycle$State lifecycle$State, sf.c cVar, kotlin.coroutines.c<? super RepeatOnLifecycleKt$repeatOnLifecycle$3> cVar2) {
        super(2, cVar2);
        this.$this_repeatOnLifecycle = rVar;
        this.$state = lifecycle$State;
        this.$block = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<kotlin.n> create(Object obj, kotlin.coroutines.c<?> cVar) {
        RepeatOnLifecycleKt$repeatOnLifecycle$3 repeatOnLifecycleKt$repeatOnLifecycle$3 = new RepeatOnLifecycleKt$repeatOnLifecycle$3(this.$this_repeatOnLifecycle, this.$state, this.$block, cVar);
        repeatOnLifecycleKt$repeatOnLifecycle$3.L$0 = obj;
        return repeatOnLifecycleKt$repeatOnLifecycle$3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i9 = this.label;
        if (i9 == 0) {
            kotlin.d.b(obj);
            kotlinx.coroutines.y yVar = (kotlinx.coroutines.y) this.L$0;
            ag.e eVar = kotlinx.coroutines.g0.f11138a;
            xf.d dVar = ((xf.d) kotlinx.coroutines.internal.l.f11177a).f13620f;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_repeatOnLifecycle, this.$state, yVar, this.$block, null);
            this.label = 1;
            if (kotlinx.coroutines.a0.x(dVar, anonymousClass1, this) == coroutineSingletons) {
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
    public final Object invoke(kotlinx.coroutines.y yVar, kotlin.coroutines.c<? super kotlin.n> cVar) {
        return ((RepeatOnLifecycleKt$repeatOnLifecycle$3) create(yVar, cVar)).invokeSuspend(kotlin.n.f10928a);
    }
}
