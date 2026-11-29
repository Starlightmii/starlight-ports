package androidx.view.result;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.fragment.app.h0;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.b0;
import androidx.lifecycle.r;
import androidx.lifecycle.w;
import androidx.lifecycle.y;
import androidx.view.e;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;
import re.c;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Random f361a = new Random();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f362b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList f363e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient HashMap f364f = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f365g = new HashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Bundle f366h = new Bundle();

    public final boolean a(int i9, int i10, Intent intent) {
        String str = (String) this.f362b.get(Integer.valueOf(i9));
        if (str == null) {
            return false;
        }
        d dVar = (d) this.f364f.get(str);
        if (dVar != null) {
            a aVar = dVar.f357a;
            if (this.f363e.contains(str)) {
                aVar.onActivityResult(dVar.f358b.N(intent, i10));
                this.f363e.remove(str);
                return true;
            }
        }
        this.f365g.remove(str);
        this.f366h.putParcelable(str, new ActivityResult(intent, i10));
        return true;
    }

    public abstract void b(int i9, c cVar, Intent intent);

    public final c c(final String str, y yVar, final h0 h0Var, final a aVar) {
        r lifecycle = yVar.getLifecycle();
        b0 b0Var = (b0) lifecycle;
        if (b0Var.c.isAtLeast(Lifecycle$State.STARTED)) {
            throw new IllegalStateException("LifecycleOwner " + yVar + " is attempting to register while current state is " + b0Var.c + ". LifecycleOwners must call register before they are STARTED.");
        }
        e(str);
        HashMap map = this.d;
        e eVar = (e) map.get(str);
        if (eVar == null) {
            eVar = new e(lifecycle);
        }
        w wVar = new w() { // from class: androidx.activity.result.ActivityResultRegistry$1
            @Override // androidx.lifecycle.w
            public final void onStateChanged(y yVar2, Lifecycle$Event lifecycle$Event) {
                boolean zEquals = Lifecycle$Event.ON_START.equals(lifecycle$Event);
                String str2 = str;
                f fVar = this.d;
                if (!zEquals) {
                    if (Lifecycle$Event.ON_STOP.equals(lifecycle$Event)) {
                        fVar.f364f.remove(str2);
                        return;
                    } else {
                        if (Lifecycle$Event.ON_DESTROY.equals(lifecycle$Event)) {
                            fVar.f(str2);
                            return;
                        }
                        return;
                    }
                }
                HashMap map2 = fVar.f364f;
                a aVar2 = aVar;
                map2.put(str2, new d(aVar2, h0Var));
                HashMap map3 = fVar.f365g;
                if (map3.containsKey(str2)) {
                    Object obj = map3.get(str2);
                    map3.remove(str2);
                    aVar2.onActivityResult(obj);
                }
                Bundle bundle = fVar.f366h;
                ActivityResult activityResult = (ActivityResult) bundle.getParcelable(str2);
                if (activityResult != null) {
                    bundle.remove(str2);
                    aVar2.onActivityResult(new ActivityResult(activityResult.f350b, activityResult.f349a));
                }
            }
        };
        eVar.f359a.a(wVar);
        eVar.f360b.add(wVar);
        map.put(str, eVar);
        return new c(this, str, h0Var, 0);
    }

    public final c d(String str, c cVar, a aVar) {
        e(str);
        this.f364f.put(str, new d(aVar, cVar));
        HashMap map = this.f365g;
        if (map.containsKey(str)) {
            Object obj = map.get(str);
            map.remove(str);
            aVar.onActivityResult(obj);
        }
        Bundle bundle = this.f366h;
        ActivityResult activityResult = (ActivityResult) bundle.getParcelable(str);
        if (activityResult != null) {
            bundle.remove(str);
            aVar.onActivityResult(cVar.N(activityResult.f350b, activityResult.f349a));
        }
        return new c(this, str, cVar, 1);
    }

    public final void e(String str) {
        HashMap map = this.c;
        if (((Integer) map.get(str)) != null) {
            return;
        }
        int iNextInt = this.f361a.nextInt(2147418112);
        while (true) {
            int i9 = iNextInt + 65536;
            HashMap map2 = this.f362b;
            if (!map2.containsKey(Integer.valueOf(i9))) {
                map2.put(Integer.valueOf(i9), str);
                map.put(str, Integer.valueOf(i9));
                return;
            }
            iNextInt = this.f361a.nextInt(2147418112);
        }
    }

    public final void f(String str) {
        Integer num;
        if (!this.f363e.contains(str) && (num = (Integer) this.c.remove(str)) != null) {
            this.f362b.remove(num);
        }
        this.f364f.remove(str);
        HashMap map = this.f365g;
        if (map.containsKey(str)) {
            StringBuilder sbV = e.v("Dropping pending result for request ", str, ": ");
            sbV.append(map.get(str));
            Log.w("ActivityResultRegistry", sbV.toString());
            map.remove(str);
        }
        Bundle bundle = this.f366h;
        if (bundle.containsKey(str)) {
            StringBuilder sbV2 = e.v("Dropping pending result for request ", str, ": ");
            sbV2.append(bundle.getParcelable(str));
            Log.w("ActivityResultRegistry", sbV2.toString());
            bundle.remove(str);
        }
        HashMap map2 = this.d;
        e eVar = (e) map2.get(str);
        if (eVar != null) {
            ArrayList arrayList = eVar.f360b;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                eVar.f359a.b((w) it.next());
            }
            arrayList.clear();
            map2.remove(str);
        }
    }
}
