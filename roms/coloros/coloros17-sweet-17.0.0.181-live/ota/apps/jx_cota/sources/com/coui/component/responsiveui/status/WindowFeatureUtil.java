package com.coui.component.responsiveui.status;

import aa.f;
import android.util.Log;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.LifecycleCoroutineScopeImpl;
import androidx.lifecycle.k0;
import androidx.lifecycle.n;
import androidx.lifecycle.w;
import androidx.window.layout.FoldingFeature;
import androidx.window.layout.WindowInfoTracker;
import androidx.window.layout.WindowLayoutInfo;
import ba.a;
import ca.c;
import ca.e;
import ca.i;
import com.coui.component.responsiveui.ResponsiveUILog;
import ja.p;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import n1.d;
import ta.a0;
import ta.b1;
import ta.r;
import ta.t;
import w9.k;

/* JADX INFO: loaded from: classes.dex */
public final class WindowFeatureUtil {
    public static final WindowFeatureUtil INSTANCE = new WindowFeatureUtil();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f4160a;

    /* JADX INFO: renamed from: com.coui.component.responsiveui.status.WindowFeatureUtil$trackWindowFeature$1, reason: invalid class name */
    @e(c = "com.coui.component.responsiveui.status.WindowFeatureUtil$trackWindowFeature$1", f = "WindowFeatureUtil.kt", l = {47}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends i implements p {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f4161b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ ComponentActivity f4162c;
        public final /* synthetic */ Consumer d;

        /* JADX INFO: renamed from: com.coui.component.responsiveui.status.WindowFeatureUtil$trackWindowFeature$1$1, reason: invalid class name and collision with other inner class name */
        @e(c = "com.coui.component.responsiveui.status.WindowFeatureUtil$trackWindowFeature$1$1", f = "WindowFeatureUtil.kt", l = {55}, m = "invokeSuspend")
        public static final class C00001 extends i implements p {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f4163b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ ComponentActivity f4164c;
            public final /* synthetic */ Consumer d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00001(ComponentActivity componentActivity, Consumer consumer, f fVar) {
                super(fVar);
                this.f4164c = componentActivity;
                this.d = consumer;
            }

            @Override // ca.a
            public final f create(Object obj, f fVar) {
                return new C00001(this.f4164c, this.d, fVar);
            }

            @Override // ca.a
            public final Object invokeSuspend(Object obj) throws Throwable {
                a aVar = a.f2642a;
                int i7 = this.f4163b;
                if (i7 == 0) {
                    ra.i.n(obj);
                    WindowInfoTracker.Companion companion = WindowInfoTracker.f2422a;
                    ComponentActivity componentActivity = this.f4164c;
                    companion.getClass();
                    final d dVarA = WindowInfoTracker.Companion.a(componentActivity).a(componentActivity);
                    wa.e eVar = new wa.e() { // from class: com.coui.component.responsiveui.status.WindowFeatureUtil$trackWindowFeature$1$1$invokeSuspend$$inlined$map$1

                        /* JADX INFO: renamed from: com.coui.component.responsiveui.status.WindowFeatureUtil$trackWindowFeature$1$1$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                        public static final class AnonymousClass2<T> implements wa.f {

                            /* JADX INFO: renamed from: a, reason: collision with root package name */
                            public final /* synthetic */ wa.f f4167a;

                            /* JADX INFO: renamed from: com.coui.component.responsiveui.status.WindowFeatureUtil$trackWindowFeature$1$1$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
                            @e(c = "com.coui.component.responsiveui.status.WindowFeatureUtil$trackWindowFeature$1$1$invokeSuspend$$inlined$map$1$2", f = "WindowFeatureUtil.kt", l = {223}, m = "emit")
                            public static final class AnonymousClass1 extends c {

                                /* JADX INFO: renamed from: a, reason: collision with root package name */
                                public /* synthetic */ Object f4168a;

                                /* JADX INFO: renamed from: b, reason: collision with root package name */
                                public int f4169b;

                                public AnonymousClass1(f fVar) {
                                    super(fVar);
                                }

                                @Override // ca.a
                                public final Object invokeSuspend(Object obj) {
                                    this.f4168a = obj;
                                    this.f4169b |= Integer.MIN_VALUE;
                                    return AnonymousClass2.this.emit(null, this);
                                }
                            }

                            public AnonymousClass2(wa.f fVar) {
                                this.f4167a = fVar;
                            }

                            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                            /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Iterable, java.lang.Object, java.util.List] */
                            @Override // wa.f
                            public final Object emit(Object obj, f fVar) throws Throwable {
                                AnonymousClass1 anonymousClass1;
                                if (fVar instanceof AnonymousClass1) {
                                    anonymousClass1 = (AnonymousClass1) fVar;
                                    int i7 = anonymousClass1.f4169b;
                                    if ((i7 & Integer.MIN_VALUE) != 0) {
                                        anonymousClass1.f4169b = i7 - Integer.MIN_VALUE;
                                    } else {
                                        anonymousClass1 = new AnonymousClass1(fVar);
                                    }
                                } else {
                                    anonymousClass1 = new AnonymousClass1(fVar);
                                }
                                Object obj2 = anonymousClass1.f4168a;
                                a aVar = a.f2642a;
                                int i10 = anonymousClass1.f4169b;
                                if (i10 == 0) {
                                    ra.i.n(obj2);
                                    ?? r10 = ((WindowLayoutInfo) obj).f2433a;
                                    ArrayList arrayList = new ArrayList();
                                    for (Object obj3 : r10) {
                                        if (obj3 instanceof FoldingFeature) {
                                            arrayList.add(obj3);
                                        }
                                    }
                                    WindowFeature windowFeature = new WindowFeature(r10, arrayList);
                                    anonymousClass1.f4169b = 1;
                                    if (this.f4167a.emit(windowFeature, anonymousClass1) == aVar) {
                                        return aVar;
                                    }
                                } else {
                                    if (i10 != 1) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    ra.i.n(obj2);
                                }
                                return k.f10214a;
                            }
                        }

                        @Override // wa.e
                        public Object collect(wa.f fVar, f fVar2) {
                            Object objCollect = dVarA.collect(new AnonymousClass2(fVar), fVar2);
                            return objCollect == a.f2642a ? objCollect : k.f10214a;
                        }
                    };
                    final Consumer consumer = this.d;
                    wa.f fVar = new wa.f() { // from class: com.coui.component.responsiveui.status.WindowFeatureUtil.trackWindowFeature.1.1.2
                        @Override // wa.f
                        public final Object emit(WindowFeature windowFeature, f fVar2) {
                            consumer.accept(windowFeature);
                            if (WindowFeatureUtil.f4160a) {
                                Log.d("WindowFeatureUtil", "[trackWindowFeature] windowFeature = " + windowFeature);
                            }
                            return k.f10214a;
                        }
                    };
                    this.f4163b = 1;
                    if (eVar.collect(fVar, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i7 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ra.i.n(obj);
                }
                return k.f10214a;
            }

            @Override // ja.p
            public final Object invoke(r rVar, f fVar) {
                return ((C00001) create(rVar, fVar)).invokeSuspend(k.f10214a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ComponentActivity componentActivity, Consumer consumer, f fVar) {
            super(fVar);
            this.f4162c = componentActivity;
            this.d = consumer;
        }

        @Override // ca.a
        public final f create(Object obj, f fVar) {
            return new AnonymousClass1(this.f4162c, this.d, fVar);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0033  */
        @Override // ca.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objU;
            a aVar = a.f2642a;
            int i7 = this.f4161b;
            k kVar = k.f10214a;
            if (i7 != 0) {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ra.i.n(obj);
                return kVar;
            }
            ra.i.n(obj);
            ComponentActivity componentActivity = this.f4162c;
            w wVar = componentActivity.d;
            ka.i.d(wVar, "getLifecycle(...)");
            C00001 c00001 = new C00001(componentActivity, this.d, null);
            this.f4161b = 1;
            if (wVar.d == n.f1715a) {
                objU = kVar;
            } else {
                k0 k0Var = new k0(wVar, c00001, null);
                kotlinx.coroutines.internal.r rVar = new kotlinx.coroutines.internal.r(getContext(), this);
                objU = com.bumptech.glide.c.u(rVar, rVar, k0Var);
                if (objU != aVar) {
                    objU = kVar;
                }
            }
            return objU == aVar ? aVar : kVar;
        }

        @Override // ja.p
        public final Object invoke(r rVar, f fVar) {
            return ((AnonymousClass1) create(rVar, fVar)).invokeSuspend(k.f10214a);
        }
    }

    static {
        ResponsiveUILog responsiveUILog = ResponsiveUILog.INSTANCE;
        f4160a = responsiveUILog.getLOG_DEBUG() || responsiveUILog.isLoggable("WindowFeatureUtil", 3);
    }

    public static final boolean isBookPosture(FoldingFeature foldingFeature) {
        ka.i.e(foldingFeature, "foldingFeature");
        if (f4160a) {
            Log.d("WindowFeatureUtil", "[isBookPosture] state: " + foldingFeature.getState() + ", orientation: " + foldingFeature.a());
        }
        return ka.i.a(foldingFeature.getState(), FoldingFeature.State.f2376c) && ka.i.a(foldingFeature.a(), FoldingFeature.Orientation.f2372b);
    }

    public static final boolean isSupportWindowFeature() {
        try {
            Class<?> cls = Class.forName("com.oplus.content.OplusFeatureConfigManager");
            Object objInvoke = cls.getDeclaredMethod("getInstance", null).invoke(null, null);
            if (objInvoke == null) {
                return false;
            }
            Object objInvoke2 = cls.getDeclaredMethod("hasFeature", String.class).invoke(objInvoke, "oplus.software.display.google_extension_layout");
            ka.i.c(objInvoke2, "null cannot be cast to non-null type kotlin.Boolean");
            if (f4160a) {
                Log.d("WindowFeatureUtil", "[isSupportWindowFeature] " + objInvoke2);
            }
            return ((Boolean) objInvoke2).booleanValue();
        } catch (Exception e10) {
            Log.e("WindowFeatureUtil", "[isSupportWindowFeature] " + e10);
            return false;
        }
    }

    public static final boolean isTableTopPosture(FoldingFeature foldingFeature) {
        ka.i.e(foldingFeature, "foldingFeature");
        if (f4160a) {
            Log.d("WindowFeatureUtil", "[isTableTopPosture] state: " + foldingFeature.getState() + ", orientation: " + foldingFeature.a());
        }
        return ka.i.a(foldingFeature.getState(), FoldingFeature.State.f2376c) && ka.i.a(foldingFeature.a(), FoldingFeature.Orientation.f2373c);
    }

    public final void trackWindowFeature(ComponentActivity componentActivity, Consumer<WindowFeature> consumer) {
        AtomicReference atomicReference;
        LifecycleCoroutineScopeImpl lifecycleCoroutineScopeImpl;
        ua.c cVar;
        ka.i.e(componentActivity, "activity");
        ka.i.e(consumer, "action");
        w wVar = componentActivity.d;
        ka.i.e(wVar, "<this>");
        do {
            atomicReference = wVar.f1721a;
            lifecycleCoroutineScopeImpl = (LifecycleCoroutineScopeImpl) atomicReference.get();
            if (lifecycleCoroutineScopeImpl == null) {
                b1 b1Var = new b1();
                kotlinx.coroutines.scheduling.d dVar = a0.f9427a;
                cVar = kotlinx.coroutines.internal.n.f6778a;
                lifecycleCoroutineScopeImpl = new LifecycleCoroutineScopeImpl(wVar, x1.d.y(b1Var, cVar.f9688e));
            }
            kotlinx.coroutines.scheduling.d dVar2 = a0.f9427a;
            t.i(lifecycleCoroutineScopeImpl, kotlinx.coroutines.internal.n.f6778a, new AnonymousClass1(componentActivity, consumer, null), 2);
        } while (!atomicReference.compareAndSet(null, lifecycleCoroutineScopeImpl));
        t.i(lifecycleCoroutineScopeImpl, cVar.f9688e, new androidx.lifecycle.p(lifecycleCoroutineScopeImpl, null), 2);
        kotlinx.coroutines.scheduling.d dVar3 = a0.f9427a;
        t.i(lifecycleCoroutineScopeImpl, kotlinx.coroutines.internal.n.f6778a, new AnonymousClass1(componentActivity, consumer, null), 2);
    }
}
