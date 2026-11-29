package retrofit2;

import java.lang.invoke.MethodHandles;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes2.dex */
public final class l0 implements InvocationHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g0 f12877a = g0.f12828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f12878b = new Object[0];
    public final /* synthetic */ Class c;
    public final /* synthetic */ n0 d;

    public l0(n0 n0Var, Class cls) {
        this.d = n0Var;
        this.c = cls;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) throws NoSuchMethodException {
        m mVarA;
        if (method.getDeclaringClass() == Object.class) {
            return method.invoke(this, objArr);
        }
        this.f12877a.getClass();
        if (method.isDefault()) {
            Constructor declaredConstructor = MethodHandles.Lookup.class.getDeclaredConstructor(Class.class, Integer.TYPE);
            declaredConstructor.setAccessible(true);
            Class<?> cls = this.c;
            return ((MethodHandles.Lookup) declaredConstructor.newInstance(cls, -1)).unreflectSpecial(method, cls).bindTo(obj).invokeWithArguments(objArr);
        }
        n0 n0Var = this.d;
        m mVar = (m) n0Var.f12887a.get(method);
        if (mVar == null) {
            synchronized (n0Var.f12887a) {
                try {
                    mVarA = (m) n0Var.f12887a.get(method);
                    if (mVarA == null) {
                        mVarA = m.a(n0Var, method);
                        n0Var.f12887a.put(method, mVarA);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            mVar = mVarA;
        }
        if (objArr == null) {
            objArr = this.f12878b;
        }
        s sVar = new s(mVar.f12879a, objArr, mVar.f12880b, mVar.c);
        switch (mVar.d) {
            case 0:
                final c cVar = (c) mVar.f12881e.adapt(sVar);
                kotlin.coroutines.c cVar2 = (kotlin.coroutines.c) objArr[objArr.length - 1];
                try {
                    kotlinx.coroutines.i iVar = new kotlinx.coroutines.i(1, v6.a.A(cVar2));
                    iVar.k(new sf.b() { // from class: retrofit2.KotlinExtensions$await$$inlined$suspendCancellableCoroutine$lambda$1
                        {
                            super(1);
                        }

                        @Override // sf.b
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            invoke((Throwable) obj2);
                            return kotlin.n.f10928a;
                        }

                        public final void invoke(Throwable th2) {
                            cVar.cancel();
                        }
                    });
                    cVar.k(new ra.a(iVar));
                    Object objU = iVar.u();
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    return objU;
                } catch (Exception e3) {
                    return o.n(e3, cVar2);
                }
            case 1:
                final c cVar3 = (c) mVar.f12881e.adapt(sVar);
                kotlin.coroutines.c cVar4 = (kotlin.coroutines.c) objArr[objArr.length - 1];
                try {
                    kotlinx.coroutines.i iVar2 = new kotlinx.coroutines.i(1, v6.a.A(cVar4));
                    iVar2.k(new sf.b() { // from class: retrofit2.KotlinExtensions$awaitResponse$$inlined$suspendCancellableCoroutine$lambda$1
                        {
                            super(1);
                        }

                        @Override // sf.b
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            invoke((Throwable) obj2);
                            return kotlin.n.f10928a;
                        }

                        public final void invoke(Throwable th2) {
                            cVar3.cancel();
                        }
                    });
                    cVar3.k(new sc.c(iVar2));
                    Object objU2 = iVar2.u();
                    CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    return objU2;
                } catch (Exception e10) {
                    return o.n(e10, cVar4);
                }
            default:
                return mVar.f12881e.adapt(sVar);
        }
    }
}
