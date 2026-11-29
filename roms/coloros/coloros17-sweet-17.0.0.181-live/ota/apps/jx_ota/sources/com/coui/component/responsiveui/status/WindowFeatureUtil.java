package com.coui.component.responsiveui.status;

import ag.e;
import android.util.Log;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.LifecycleCoroutineScopeImpl;
import androidx.lifecycle.b0;
import androidx.lifecycle.z;
import androidx.view.ComponentActivity;
import androidx.window.layout.FoldingFeature;
import androidx.window.layout.WindowInfoTracker;
import androidx.window.layout.WindowLayoutInfo;
import com.coui.component.responsiveui.ResponsiveUILog;
import com.opos.process.bridge.provider.BuildConfig;
import java.util.ArrayList;
import java.util.function.Consumer;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d;
import kotlin.jvm.internal.j;
import kotlin.n;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.flow.f;
import kotlinx.coroutines.flow.g;
import kotlinx.coroutines.g0;
import kotlinx.coroutines.internal.l;
import kotlinx.coroutines.y;
import nf.c;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0007\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\tJ%\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/coui/component/responsiveui/status/WindowFeatureUtil;", "", "Landroidx/window/layout/FoldingFeature;", "foldingFeature", "", "isTableTopPosture", "(Landroidx/window/layout/FoldingFeature;)Z", "isBookPosture", "isSupportWindowFeature", "()Z", "Landroidx/activity/ComponentActivity;", "activity", "Ljava/util/function/Consumer;", "Lcom/coui/component/responsiveui/status/WindowFeature;", "action", "Lkotlin/n;", "trackWindowFeature", "(Landroidx/activity/ComponentActivity;Ljava/util/function/Consumer;)V", "coui-support-responsiveui_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class WindowFeatureUtil {
    public static final WindowFeatureUtil INSTANCE = new WindowFeatureUtil();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f4881a;

    /* JADX INFO: renamed from: com.coui.component.responsiveui.status.WindowFeatureUtil$trackWindowFeature$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/y;", "Lkotlin/n;", "<anonymous>", "(Lkotlinx/coroutines/y;)V"}, k = 3, mv = {1, 9, 0})
    @c(c = "com.coui.component.responsiveui.status.WindowFeatureUtil$trackWindowFeature$1", f = "WindowFeatureUtil.kt", l = {47}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements sf.c {
        final /* synthetic */ Consumer<WindowFeature> $action;
        final /* synthetic */ ComponentActivity $activity;
        int label;

        /* JADX INFO: renamed from: com.coui.component.responsiveui.status.WindowFeatureUtil$trackWindowFeature$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/y;", "Lkotlin/n;", "<anonymous>", "(Lkotlinx/coroutines/y;)V"}, k = 3, mv = {1, 9, 0})
        @c(c = "com.coui.component.responsiveui.status.WindowFeatureUtil$trackWindowFeature$1$1", f = "WindowFeatureUtil.kt", l = {55}, m = "invokeSuspend")
        public static final class C00061 extends SuspendLambda implements sf.c {
            final /* synthetic */ Consumer<WindowFeature> $action;
            final /* synthetic */ ComponentActivity $activity;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00061(ComponentActivity componentActivity, Consumer<WindowFeature> consumer, kotlin.coroutines.c<? super C00061> cVar) {
                super(2, cVar);
                this.$activity = componentActivity;
                this.$action = consumer;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.c<n> create(Object obj, kotlin.coroutines.c<?> cVar) {
                return new C00061(this.$activity, this.$action, cVar);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i9 = this.label;
                if (i9 == 0) {
                    d.b(obj);
                    WindowInfoTracker.Companion companion = WindowInfoTracker.f2524a;
                    ComponentActivity componentActivity = this.$activity;
                    companion.getClass();
                    final f fVarA = WindowInfoTracker.Companion.a(componentActivity).a(this.$activity);
                    f fVar = new f() { // from class: com.coui.component.responsiveui.status.WindowFeatureUtil$trackWindowFeature$1$1$invokeSuspend$$inlined$map$1

                        /* JADX INFO: renamed from: com.coui.component.responsiveui.status.WindowFeatureUtil$trackWindowFeature$1$1$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                        @Metadata(d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0007\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"T", "R", "value", "Lkotlin/n;", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/c;)Ljava/lang/Object;", "kotlinx/coroutines/flow/o1", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                        public static final class AnonymousClass2<T> implements g {

                            /* JADX INFO: renamed from: a, reason: collision with root package name */
                            public final /* synthetic */ g f4884a;

                            /* JADX INFO: renamed from: com.coui.component.responsiveui.status.WindowFeatureUtil$trackWindowFeature$1$1$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
                            @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
                            @c(c = "com.coui.component.responsiveui.status.WindowFeatureUtil$trackWindowFeature$1$1$invokeSuspend$$inlined$map$1$2", f = "WindowFeatureUtil.kt", l = {BuildConfig.SDK_VER_CODE}, m = "emit")
                            public static final class AnonymousClass1 extends ContinuationImpl {
                                Object L$0;
                                int label;
                                /* synthetic */ Object result;

                                public AnonymousClass1(kotlin.coroutines.c cVar) {
                                    super(cVar);
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object obj) {
                                    this.result = obj;
                                    this.label |= Integer.MIN_VALUE;
                                    return AnonymousClass2.this.emit(null, this);
                                }
                            }

                            public AnonymousClass2(g gVar) {
                                this.f4884a = gVar;
                            }

                            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                            /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Object, java.util.List] */
                            @Override // kotlinx.coroutines.flow.g
                            public final Object emit(Object obj, kotlin.coroutines.c cVar) {
                                AnonymousClass1 anonymousClass1;
                                if (cVar instanceof AnonymousClass1) {
                                    anonymousClass1 = (AnonymousClass1) cVar;
                                    int i9 = anonymousClass1.label;
                                    if ((i9 & Integer.MIN_VALUE) != 0) {
                                        anonymousClass1.label = i9 - Integer.MIN_VALUE;
                                    } else {
                                        anonymousClass1 = new AnonymousClass1(cVar);
                                    }
                                } else {
                                    anonymousClass1 = new AnonymousClass1(cVar);
                                }
                                Object obj2 = anonymousClass1.result;
                                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                                int i10 = anonymousClass1.label;
                                if (i10 == 0) {
                                    d.b(obj2);
                                    ?? r10 = ((WindowLayoutInfo) obj).f2528a;
                                    ArrayList arrayList = new ArrayList();
                                    for (T t4 : (Iterable) r10) {
                                        if (t4 instanceof FoldingFeature) {
                                            arrayList.add(t4);
                                        }
                                    }
                                    WindowFeature windowFeature = new WindowFeature(r10, arrayList);
                                    anonymousClass1.label = 1;
                                    if (this.f4884a.emit(windowFeature, anonymousClass1) == coroutineSingletons) {
                                        return coroutineSingletons;
                                    }
                                } else {
                                    if (i10 != 1) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    d.b(obj2);
                                }
                                return n.f10928a;
                            }
                        }

                        @Override // kotlinx.coroutines.flow.f
                        public Object collect(g gVar, kotlin.coroutines.c cVar) {
                            Object objCollect = fVarA.collect(new AnonymousClass2(gVar), cVar);
                            return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : n.f10928a;
                        }
                    };
                    final Consumer<WindowFeature> consumer = this.$action;
                    g gVar = new g() { // from class: com.coui.component.responsiveui.status.WindowFeatureUtil.trackWindowFeature.1.1.2
                        @Override // kotlinx.coroutines.flow.g
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, kotlin.coroutines.c cVar) {
                            return emit((WindowFeature) obj2, (kotlin.coroutines.c<? super n>) cVar);
                        }

                        public final Object emit(WindowFeature windowFeature, kotlin.coroutines.c<? super n> cVar) {
                            consumer.accept(windowFeature);
                            if (WindowFeatureUtil.f4881a) {
                                Log.d("WindowFeatureUtil", "[trackWindowFeature] windowFeature = " + windowFeature);
                            }
                            return n.f10928a;
                        }
                    };
                    this.label = 1;
                    if (fVar.collect(gVar, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    d.b(obj);
                }
                return n.f10928a;
            }

            @Override // sf.c
            public final Object invoke(y yVar, kotlin.coroutines.c<? super n> cVar) {
                return ((C00061) create(yVar, cVar)).invokeSuspend(n.f10928a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ComponentActivity componentActivity, Consumer<WindowFeature> consumer, kotlin.coroutines.c<? super AnonymousClass1> cVar) {
            super(2, cVar);
            this.$activity = componentActivity;
            this.$action = consumer;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.c<n> create(Object obj, kotlin.coroutines.c<?> cVar) {
            return new AnonymousClass1(this.$activity, this.$action, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i9 = this.label;
            if (i9 == 0) {
                d.b(obj);
                b0 b0Var = this.$activity.d;
                j.f(b0Var, "getLifecycle(...)");
                Lifecycle$State lifecycle$State = Lifecycle$State.STARTED;
                C00061 c00061 = new C00061(this.$activity, this.$action, null);
                this.label = 1;
                if (z.b(b0Var, lifecycle$State, c00061, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i9 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                d.b(obj);
            }
            return n.f10928a;
        }

        @Override // sf.c
        public final Object invoke(y yVar, kotlin.coroutines.c<? super n> cVar) {
            return ((AnonymousClass1) create(yVar, cVar)).invokeSuspend(n.f10928a);
        }
    }

    static {
        ResponsiveUILog responsiveUILog = ResponsiveUILog.INSTANCE;
        f4881a = responsiveUILog.getLOG_DEBUG() || responsiveUILog.isLoggable("WindowFeatureUtil", 3);
    }

    public static final boolean isBookPosture(FoldingFeature foldingFeature) {
        j.g(foldingFeature, "foldingFeature");
        if (f4881a) {
            Log.d("WindowFeatureUtil", "[isBookPosture] state: " + foldingFeature.getC() + ", orientation: " + foldingFeature.a());
        }
        return j.b(foldingFeature.getC(), FoldingFeature.State.c) && j.b(foldingFeature.a(), FoldingFeature.Orientation.f2514b);
    }

    public static final boolean isSupportWindowFeature() {
        try {
            Class<?> cls = Class.forName("com.oplus.content.OplusFeatureConfigManager");
            Object objInvoke = cls.getDeclaredMethod("getInstance", null).invoke(null, null);
            if (objInvoke == null) {
                return false;
            }
            Object objInvoke2 = cls.getDeclaredMethod("hasFeature", String.class).invoke(objInvoke, "oplus.software.display.google_extension_layout");
            j.e(objInvoke2, "null cannot be cast to non-null type kotlin.Boolean");
            if (f4881a) {
                Log.d("WindowFeatureUtil", "[isSupportWindowFeature] " + objInvoke2);
            }
            return ((Boolean) objInvoke2).booleanValue();
        } catch (Exception e3) {
            Log.e("WindowFeatureUtil", "[isSupportWindowFeature] " + e3);
            return false;
        }
    }

    public static final boolean isTableTopPosture(FoldingFeature foldingFeature) {
        j.g(foldingFeature, "foldingFeature");
        if (f4881a) {
            Log.d("WindowFeatureUtil", "[isTableTopPosture] state: " + foldingFeature.getC() + ", orientation: " + foldingFeature.a());
        }
        return j.b(foldingFeature.getC(), FoldingFeature.State.c) && j.b(foldingFeature.a(), FoldingFeature.Orientation.c);
    }

    public final void trackWindowFeature(ComponentActivity activity, Consumer<WindowFeature> action) {
        j.g(activity, "activity");
        j.g(action, "action");
        LifecycleCoroutineScopeImpl lifecycleCoroutineScopeImplA = z.a(activity);
        e eVar = g0.f11138a;
        a0.p(lifecycleCoroutineScopeImplA, l.f11177a, null, new AnonymousClass1(activity, action, null), 2);
    }
}
