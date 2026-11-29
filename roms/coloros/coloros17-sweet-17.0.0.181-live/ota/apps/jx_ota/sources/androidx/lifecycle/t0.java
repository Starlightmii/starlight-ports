package androidx.lifecycle;

import android.os.Bundle;
import androidx.view.ComponentActivity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes.dex */
public final class t0 implements androidx.p001savedstate.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.appcompat.widget.b0 f1853a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1854b;
    public Bundle c;
    public final Lazy d;

    public t0(androidx.appcompat.widget.b0 savedStateRegistry, final ComponentActivity componentActivity) {
        kotlin.jvm.internal.j.g(savedStateRegistry, "savedStateRegistry");
        this.f1853a = savedStateRegistry;
        this.d = LazyKt.lazy(new sf.a() { // from class: androidx.lifecycle.SavedStateHandlesProvider$viewModel$2
            {
                super(0);
            }

            @Override // sf.a
            /* JADX INFO: renamed from: invoke */
            public final u0 mo43invoke() {
                h0.b defaultCreationExtras;
                z0 z0Var = componentActivity;
                kotlin.jvm.internal.j.g(z0Var, "<this>");
                ArrayList arrayList = new ArrayList();
                SavedStateHandleSupport$savedStateHandlesVM$1$1 initializer = new sf.b() { // from class: androidx.lifecycle.SavedStateHandleSupport$savedStateHandlesVM$1$1
                    @Override // sf.b
                    public final u0 invoke(h0.b initializer2) {
                        kotlin.jvm.internal.j.g(initializer2, "$this$initializer");
                        return new u0();
                    }
                };
                kotlin.jvm.internal.e eVarA = kotlin.jvm.internal.l.a(u0.class);
                kotlin.jvm.internal.j.g(initializer, "initializer");
                Class clsA = eVarA.a();
                kotlin.jvm.internal.j.e(clsA, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>");
                arrayList.add(new h0.d(clsA, initializer));
                Object[] array = arrayList.toArray(new h0.d[0]);
                if (array == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                }
                h0.d[] dVarArr = (h0.d[]) array;
                h0.d[] initializers = (h0.d[]) Arrays.copyOf(dVarArr, dVarArr.length);
                kotlin.jvm.internal.j.g(initializers, "initializers");
                y0 y0VarQ = z0Var.Q();
                kotlin.jvm.internal.j.f(y0VarQ, "owner.viewModelStore");
                if (z0Var instanceof o) {
                    defaultCreationExtras = ((o) z0Var).v();
                    kotlin.jvm.internal.j.f(defaultCreationExtras, "{\n        owner.defaultV…ModelCreationExtras\n    }");
                } else {
                    defaultCreationExtras = h0.a.f9362b;
                }
                kotlin.jvm.internal.j.g(defaultCreationExtras, "defaultCreationExtras");
                HashMap map = y0VarQ.f1862a;
                w0 w0Var = (w0) map.get("androidx.lifecycle.internal.SavedStateHandlesVM");
                if (!u0.class.isInstance(w0Var)) {
                    h0.c cVar = new h0.c(defaultCreationExtras);
                    cVar.f9363a.put(x0.f1861b, "androidx.lifecycle.internal.SavedStateHandlesVM");
                    try {
                        w0 w0Var2 = null;
                        for (h0.d dVar : initializers) {
                            if (dVar.f9364a.equals(u0.class)) {
                                Object objInvoke = dVar.f9365b.invoke(cVar);
                                w0Var2 = objInvoke instanceof w0 ? (w0) objInvoke : null;
                            }
                        }
                        if (w0Var2 == null) {
                            throw new IllegalArgumentException("No initializer set for given class ".concat(u0.class.getName()));
                        }
                        w0 w0Var3 = (w0) map.put("androidx.lifecycle.internal.SavedStateHandlesVM", w0Var2);
                        if (w0Var3 != null) {
                            w0Var3.a();
                        }
                        w0Var = w0Var2;
                    } catch (AbstractMethodError unused) {
                        throw new UnsupportedOperationException("Factory.create(String) is unsupported.  This Factory requires `CreationExtras` to be passed into `create` method.");
                    }
                } else if (w0Var == null) {
                    throw new NullPointerException("null cannot be cast to non-null type T of androidx.lifecycle.ViewModelProvider.get");
                }
                return (u0) w0Var;
            }
        });
    }

    @Override // androidx.p001savedstate.b
    public final Bundle a() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        Iterator it = ((u0) this.d.getValue()).c.entrySet().iterator();
        if (!it.hasNext()) {
            this.f1854b = false;
            return bundle;
        }
        Map.Entry entry = (Map.Entry) it.next();
        entry.getValue().getClass();
        throw new ClassCastException();
    }
}
