package a5;

import android.os.Bundle;
import androidx.core.view.m;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.b0;
import androidx.lifecycle.r;
import androidx.p001savedstate.Recreator;
import com.google.gson.ReflectionAccessFilter$FilterResult;
import com.google.gson.internal.l;
import com.oplus.ota.shelf.s;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f149b;
    public boolean c;
    public Object d;

    public g() {
        this.f148a = 0;
        this.f149b = new Object();
    }

    public static String a(Class cls) {
        int modifiers = cls.getModifiers();
        if (Modifier.isInterface(modifiers)) {
            return "Interfaces can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Interface name: ".concat(cls.getName());
        }
        if (Modifier.isAbstract(modifiers)) {
            return "Abstract classes can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Class name: ".concat(cls.getName());
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00b5  */
    public com.google.gson.internal.i b(r7.a aVar) {
        com.google.gson.internal.i aVar2;
        com.google.gson.internal.i aVar3;
        String str;
        int i9 = 6;
        int i10 = 8;
        int i11 = 7;
        Type type = aVar.f12770b;
        Map map = (Map) this.f149b;
        if (map.get(type) != null) {
            throw new ClassCastException();
        }
        Class cls = aVar.f12769a;
        if (map.get(cls) != null) {
            throw new ClassCastException();
        }
        com.google.gson.internal.i eVar = null;
        if (EnumSet.class.isAssignableFrom(cls)) {
            aVar2 = new com.google.gson.internal.c(type);
        } else {
            aVar2 = cls == EnumMap.class ? new ra.a(type) : null;
        }
        if (aVar2 != null) {
            return aVar2;
        }
        ReflectionAccessFilter$FilterResult reflectionAccessFilter$FilterResultE = com.google.gson.internal.a.e((List) this.d);
        if (Modifier.isAbstract(cls.getModifiers())) {
            aVar3 = null;
        } else {
            try {
                Constructor declaredConstructor = cls.getDeclaredConstructor(null);
                ReflectionAccessFilter$FilterResult reflectionAccessFilter$FilterResult = ReflectionAccessFilter$FilterResult.ALLOW;
                if (reflectionAccessFilter$FilterResultE != reflectionAccessFilter$FilterResult && (!l.f7080a.a(null, declaredConstructor) || (reflectionAccessFilter$FilterResultE == ReflectionAccessFilter$FilterResult.BLOCK_ALL && !Modifier.isPublic(declaredConstructor.getModifiers())))) {
                    aVar3 = new sc.c("Unable to invoke no-args constructor of " + cls + "; constructor is not accessible and ReflectionAccessFilter does not permit making it accessible. Register an InstanceCreator or a TypeAdapter for this type, change the visibility of the constructor or adjust the access filter.");
                } else if (reflectionAccessFilter$FilterResultE == reflectionAccessFilter$FilterResult) {
                    v6.a aVar4 = q7.c.f12646a;
                    try {
                        declaredConstructor.setAccessible(true);
                        str = null;
                    } catch (Exception e3) {
                        str = "Failed making constructor '" + q7.c.b(declaredConstructor) + "' accessible; either increase its visibility or write a custom InstanceCreator or TypeAdapter for its declaring type: " + e3.getMessage();
                    }
                    if (str != null) {
                        aVar3 = new androidx.core.view.h(str);
                    } else {
                        aVar3 = new w9.a(declaredConstructor);
                    }
                } else {
                    aVar3 = new w9.a(declaredConstructor);
                }
            } catch (NoSuchMethodException unused) {
                aVar3 = null;
            }
        }
        if (aVar3 != null) {
            return aVar3;
        }
        if (Collection.class.isAssignableFrom(cls)) {
            if (SortedSet.class.isAssignableFrom(cls)) {
                eVar = new k9.a(i9);
            } else if (Set.class.isAssignableFrom(cls)) {
                eVar = new te.a(i9);
            } else {
                eVar = Queue.class.isAssignableFrom(cls) ? new i6.e(i11) : new k9.a(i11);
            }
        } else if (Map.class.isAssignableFrom(cls)) {
            if (ConcurrentNavigableMap.class.isAssignableFrom(cls)) {
                eVar = new te.a(i11);
            } else if (ConcurrentMap.class.isAssignableFrom(cls)) {
                eVar = new i6.e(i10);
            } else if (SortedMap.class.isAssignableFrom(cls)) {
                eVar = new k9.a(i10);
            } else {
                eVar = (!(type instanceof ParameterizedType) || String.class.isAssignableFrom(new r7.a(((ParameterizedType) type).getActualTypeArguments()[0]).f12769a)) ? new i6.e(9) : new te.a(i10);
            }
        }
        if (eVar != null) {
            return eVar;
        }
        String strA = a(cls);
        if (strA != null) {
            return new j8.b(strA, 5);
        }
        if (reflectionAccessFilter$FilterResultE != ReflectionAccessFilter$FilterResult.ALLOW) {
            return new j8.c("Unable to create instance of " + cls + "; ReflectionAccessFilter does not permit using reflection or Unsafe. Register an InstanceCreator or a TypeAdapter for this type or adjust the access filter to allow using reflection.");
        }
        if (this.c) {
            return new s(cls);
        }
        return new com.google.gson.internal.b("Unable to create instance of " + cls + "; usage of JDK Unsafe is disabled. Registering an InstanceCreator or a TypeAdapter for this type, adding a no-args constructor, or enabling usage of JDK Unsafe may fix this problem.", 0);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.lifecycle.y, androidx.savedstate.c, java.lang.Object] */
    public void c() {
        ?? r0 = this.f149b;
        r lifecycle = r0.getLifecycle();
        j.f(lifecycle, "owner.lifecycle");
        if (((b0) lifecycle).c != Lifecycle$State.INITIALIZED) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
        }
        lifecycle.a(new Recreator(r0));
        androidx.appcompat.widget.b0 b0Var = (androidx.appcompat.widget.b0) this.d;
        b0Var.getClass();
        if (b0Var.c) {
            throw new IllegalStateException("SavedStateRegistry was already attached.");
        }
        lifecycle.a(new m(b0Var, 1));
        b0Var.c = true;
        this.c = true;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.y, java.lang.Object] */
    public void d(Bundle bundle) {
        if (!this.c) {
            c();
        }
        r lifecycle = this.f149b.getLifecycle();
        j.f(lifecycle, "owner.lifecycle");
        b0 b0Var = (b0) lifecycle;
        if (b0Var.c.isAtLeast(Lifecycle$State.STARTED)) {
            throw new IllegalStateException(("performRestore cannot be called when owner is " + b0Var.c).toString());
        }
        androidx.appcompat.widget.b0 b0Var2 = (androidx.appcompat.widget.b0) this.d;
        if (!b0Var2.c) {
            throw new IllegalStateException("You must call performAttach() before calling performRestore(Bundle).");
        }
        if (b0Var2.d) {
            throw new IllegalStateException("SavedStateRegistry was already restored.");
        }
        b0Var2.f698a = bundle != null ? bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key") : null;
        b0Var2.d = true;
    }

    public void e(Bundle outBundle) {
        j.g(outBundle, "outBundle");
        androidx.appcompat.widget.b0 b0Var = (androidx.appcompat.widget.b0) this.d;
        b0Var.getClass();
        Bundle bundle = new Bundle();
        Bundle bundle2 = (Bundle) b0Var.f698a;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        i.f fVar = (i.f) b0Var.f701f;
        fVar.getClass();
        i.d dVar = new i.d(fVar);
        fVar.c.put(dVar, Boolean.FALSE);
        while (dVar.hasNext()) {
            Map.Entry entry = (Map.Entry) dVar.next();
            bundle.putBundle((String) entry.getKey(), ((androidx.p001savedstate.b) entry.getValue()).a());
        }
        if (bundle.isEmpty()) {
            return;
        }
        outBundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle);
    }

    public void f(f fVar) {
        synchronized (this.f149b) {
            try {
                if (((ArrayDeque) this.d) == null) {
                    this.d = new ArrayDeque();
                }
                ((ArrayDeque) this.d).add(fVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void g(b bVar) {
        f fVar;
        synchronized (this.f149b) {
            if (((ArrayDeque) this.d) != null && !this.c) {
                this.c = true;
                while (true) {
                    synchronized (this.f149b) {
                        try {
                            fVar = (f) ((ArrayDeque) this.d).poll();
                            if (fVar == null) {
                                this.c = false;
                                return;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    synchronized (fVar.f147b) {
                    }
                    fVar.f146a.execute(new e(0, fVar, bVar));
                }
            }
        }
    }

    public String toString() {
        switch (this.f148a) {
            case 2:
                return ((Map) this.f149b).toString();
            default:
                return super.toString();
        }
    }

    public g(androidx.p001savedstate.c cVar) {
        this.f148a = 1;
        this.f149b = cVar;
        this.d = new androidx.appcompat.widget.b0();
    }

    public g(Map map, boolean z10, List list) {
        this.f148a = 2;
        this.f149b = map;
        this.c = z10;
        this.d = list;
    }
}
