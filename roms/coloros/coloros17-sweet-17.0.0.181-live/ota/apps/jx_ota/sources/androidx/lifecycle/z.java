package androidx.lifecycle;

import androidx.view.ComponentActivity;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.l1;

/* JADX INFO: loaded from: classes.dex */
public abstract class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x0 f1863a = new x0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final x0 f1864b = new x0();
    public static final x0 c = new x0();

    public static final LifecycleCoroutineScopeImpl a(ComponentActivity componentActivity) {
        AtomicReference atomicReference;
        LifecycleCoroutineScopeImpl lifecycleCoroutineScopeImpl;
        xf.d dVar;
        kotlin.jvm.internal.j.g(componentActivity, "<this>");
        b0 lifecycle = componentActivity.d;
        kotlin.jvm.internal.j.f(lifecycle, "lifecycle");
        do {
            atomicReference = lifecycle.f1844a;
            lifecycleCoroutineScopeImpl = (LifecycleCoroutineScopeImpl) atomicReference.get();
            if (lifecycleCoroutineScopeImpl == null) {
                l1 l1Var = new l1(null);
                ag.e eVar = kotlinx.coroutines.g0.f11138a;
                dVar = (xf.d) kotlinx.coroutines.internal.l.f11177a;
                lifecycleCoroutineScopeImpl = new LifecycleCoroutineScopeImpl(lifecycle, kotlin.coroutines.f.c(dVar.f13620f, l1Var));
            }
            return lifecycleCoroutineScopeImpl;
        } while (!atomicReference.compareAndSet(null, lifecycleCoroutineScopeImpl));
        kotlinx.coroutines.a0.p(lifecycleCoroutineScopeImpl, dVar.f13620f, null, new LifecycleCoroutineScopeImpl$register$1(lifecycleCoroutineScopeImpl, null), 2);
        return lifecycleCoroutineScopeImpl;
    }

    public static final Object b(r rVar, Lifecycle$State lifecycle$State, sf.c cVar, SuspendLambda suspendLambda) {
        Object objD;
        if (lifecycle$State == Lifecycle$State.INITIALIZED) {
            throw new IllegalArgumentException("repeatOnLifecycle cannot start work with the INITIALIZED lifecycle state.");
        }
        Lifecycle$State lifecycle$State2 = ((b0) rVar).c;
        Lifecycle$State lifecycle$State3 = Lifecycle$State.DESTROYED;
        kotlin.n nVar = kotlin.n.f10928a;
        return (lifecycle$State2 != lifecycle$State3 && (objD = kotlinx.coroutines.a0.d(new RepeatOnLifecycleKt$repeatOnLifecycle$3(rVar, lifecycle$State, cVar, null), suspendLambda)) == CoroutineSingletons.COROUTINE_SUSPENDED) ? objD : nVar;
    }

    public static final Object c(r rVar, Lifecycle$State lifecycle$State, sf.c cVar, SuspendLambda suspendLambda) {
        ag.e eVar = kotlinx.coroutines.g0.f11138a;
        return kotlinx.coroutines.a0.x(((xf.d) kotlinx.coroutines.internal.l.f11177a).f13620f, new PausingDispatcherKt$whenStateAtLeast$2(rVar, lifecycle$State, cVar, null), suspendLambda);
    }
}
