package androidx.lifecycle;

import android.app.Application;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import java.lang.reflect.Constructor;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class t0 implements y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Application f1738a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x0 f1739b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Bundle f1740c;
    public final o d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final z0.d f1741e;

    public t0(Application application, Fragment fragment, Bundle bundle) {
        x0 x0Var;
        this.f1741e = fragment.getSavedStateRegistry();
        this.d = fragment.getLifecycle();
        this.f1740c = bundle;
        this.f1738a = application;
        if (application != null) {
            if (x0.f1761e == null) {
                x0.f1761e = new x0(application);
            }
            x0Var = x0.f1761e;
            ka.i.b(x0Var);
        } else {
            x0Var = new x0(null);
        }
        this.f1739b = x0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final v0 a(Class cls, String str) {
        Object obj;
        Application application;
        o oVar = this.d;
        if (oVar == null) {
            throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        boolean zIsAssignableFrom = a.class.isAssignableFrom(cls);
        Constructor constructorA = (!zIsAssignableFrom || this.f1738a == null) ? u0.a(cls, u0.f1743b) : u0.a(cls, u0.f1742a);
        if (constructorA == null) {
            if (this.f1738a != null) {
                return this.f1739b.f(cls);
            }
            if (w0.f1758c == null) {
                w0.f1758c = new w0();
            }
            w0 w0Var = w0.f1758c;
            ka.i.b(w0Var);
            return w0Var.f(cls);
        }
        z0.d dVar = this.f1741e;
        ka.i.b(dVar);
        Bundle bundle = this.f1740c;
        Bundle bundleA = dVar.a(str);
        Class[] clsArr = o0.f1722f;
        o0 o0VarB = p0.b(bundleA, bundle);
        SavedStateHandleController savedStateHandleController = new SavedStateHandleController(str, o0VarB);
        savedStateHandleController.b(oVar, dVar);
        n nVar = ((w) oVar).d;
        if (nVar == n.f1716b || nVar.compareTo(n.d) >= 0) {
            dVar.d();
        } else {
            oVar.a(new LegacySavedStateHandleController$tryToAddRecreator$1(oVar, dVar));
        }
        v0 v0VarB = (!zIsAssignableFrom || (application = this.f1738a) == null) ? u0.b(cls, constructorA, o0VarB) : u0.b(cls, constructorA, application, o0VarB);
        synchronized (v0VarB.f1746a) {
            try {
                obj = v0VarB.f1746a.get("androidx.lifecycle.savedstate.vm.tag");
                if (obj == null) {
                    v0VarB.f1746a.put("androidx.lifecycle.savedstate.vm.tag", savedStateHandleController);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (obj != null) {
            savedStateHandleController = obj;
        }
        if (v0VarB.f1748c) {
            v0.a(savedStateHandleController);
        }
        return v0VarB;
    }

    @Override // androidx.lifecycle.y0
    public final v0 f(Class cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return a(cls, canonicalName);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @Override // androidx.lifecycle.y0
    public final v0 o(Class cls, w0.c cVar) {
        w0 w0Var = w0.f1757b;
        LinkedHashMap linkedHashMap = cVar.f9893a;
        String str = (String) linkedHashMap.get(w0Var);
        if (str == null) {
            throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        }
        if (linkedHashMap.get(p0.f1729a) == null || linkedHashMap.get(p0.f1730b) == null) {
            if (this.d != null) {
                return a(cls, str);
            }
            throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
        }
        Application application = (Application) linkedHashMap.get(w0.f1756a);
        boolean zIsAssignableFrom = a.class.isAssignableFrom(cls);
        Constructor constructorA = (!zIsAssignableFrom || application == null) ? u0.a(cls, u0.f1743b) : u0.a(cls, u0.f1742a);
        if (constructorA == null) {
            return this.f1739b.o(cls, cVar);
        }
        return (!zIsAssignableFrom || application == null) ? u0.b(cls, constructorA, p0.c(cVar)) : u0.b(cls, constructorA, application, p0.c(cVar));
    }
}
