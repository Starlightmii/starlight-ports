package androidx.lifecycle;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.runtime.R$id;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final w0 f1729a = new w0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final w0 f1730b = new w0();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final w0 f1731c = new w0();

    public static final void a(v0 v0Var, z0.d dVar, o oVar) {
        Object obj;
        ka.i.e(dVar, "registry");
        ka.i.e(oVar, "lifecycle");
        HashMap map = v0Var.f1746a;
        if (map == null) {
            obj = null;
        } else {
            synchronized (map) {
                obj = v0Var.f1746a.get("androidx.lifecycle.savedstate.vm.tag");
            }
        }
        SavedStateHandleController savedStateHandleController = (SavedStateHandleController) obj;
        if (savedStateHandleController == null || savedStateHandleController.f1674c) {
            return;
        }
        savedStateHandleController.b(oVar, dVar);
        n nVar = ((w) oVar).d;
        if (nVar == n.f1716b || nVar.compareTo(n.d) >= 0) {
            dVar.d();
        } else {
            oVar.a(new LegacySavedStateHandleController$tryToAddRecreator$1(oVar, dVar));
        }
    }

    public static o0 b(Bundle bundle, Bundle bundle2) {
        if (bundle == null) {
            if (bundle2 == null) {
                return new o0();
            }
            HashMap map = new HashMap();
            for (String str : bundle2.keySet()) {
                ka.i.d(str, "key");
                map.put(str, bundle2.get(str));
            }
            return new o0(map);
        }
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("keys");
        ArrayList parcelableArrayList2 = bundle.getParcelableArrayList("values");
        if (parcelableArrayList == null || parcelableArrayList2 == null || parcelableArrayList.size() != parcelableArrayList2.size()) {
            throw new IllegalStateException("Invalid bundle passed as restored state");
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = parcelableArrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            Object obj = parcelableArrayList.get(i7);
            ka.i.c(obj, "null cannot be cast to non-null type kotlin.String");
            linkedHashMap.put((String) obj, parcelableArrayList2.get(i7));
        }
        return new o0(linkedHashMap);
    }

    public static final o0 c(w0.c cVar) {
        w0 w0Var = f1729a;
        LinkedHashMap linkedHashMap = cVar.f9893a;
        z0.f fVar = (z0.f) linkedHashMap.get(w0Var);
        if (fVar == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        }
        a1 a1Var = (a1) linkedHashMap.get(f1730b);
        if (a1Var == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        Bundle bundle = (Bundle) linkedHashMap.get(f1731c);
        String str = (String) linkedHashMap.get(w0.f1757b);
        if (str == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
        }
        z0.c cVarB = fVar.getSavedStateRegistry().b();
        r0 r0Var = cVarB instanceof r0 ? (r0) cVarB : null;
        if (r0Var == null) {
            throw new IllegalStateException("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
        }
        LinkedHashMap linkedHashMap2 = e(a1Var).d;
        o0 o0Var = (o0) linkedHashMap2.get(str);
        if (o0Var != null) {
            return o0Var;
        }
        Class[] clsArr = o0.f1722f;
        r0Var.b();
        Bundle bundle2 = r0Var.f1737c;
        Bundle bundle3 = bundle2 != null ? bundle2.getBundle(str) : null;
        Bundle bundle4 = r0Var.f1737c;
        if (bundle4 != null) {
            bundle4.remove(str);
        }
        Bundle bundle5 = r0Var.f1737c;
        if (bundle5 != null && bundle5.isEmpty()) {
            r0Var.f1737c = null;
        }
        o0 o0VarB = b(bundle3, bundle);
        linkedHashMap2.put(str, o0VarB);
        return o0VarB;
    }

    public static final void d(z0.f fVar) {
        n nVar = ((w) fVar.getLifecycle()).d;
        if (nVar != n.f1716b && nVar != n.f1717c) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (fVar.getSavedStateRegistry().b() == null) {
            r0 r0Var = new r0(fVar.getSavedStateRegistry(), (a1) fVar);
            fVar.getSavedStateRegistry().c("androidx.lifecycle.internal.SavedStateHandlesProvider", r0Var);
            fVar.getLifecycle().a(new SavedStateHandleAttacher(r0Var));
        }
    }

    public static final s0 e(a1 a1Var) {
        ArrayList arrayList = new ArrayList();
        Class clsA = ka.p.a(s0.class).a();
        ka.i.c(clsA, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>");
        arrayList.add(new w0.d(clsA));
        w0.d[] dVarArr = (w0.d[]) arrayList.toArray(new w0.d[0]);
        return (s0) new t8.a(a1Var.getViewModelStore(), new com.coui.appcompat.progressbar.q((w0.d[]) Arrays.copyOf(dVarArr, dVarArr.length)), a1Var instanceof i ? ((i) a1Var).getDefaultViewModelCreationExtras() : w0.a.f9892b).k(s0.class, "androidx.lifecycle.internal.SavedStateHandlesVM");
    }

    public static final void f(View view, u uVar) {
        ka.i.e(view, "<this>");
        view.setTag(R$id.view_tree_lifecycle_owner, uVar);
    }
}
