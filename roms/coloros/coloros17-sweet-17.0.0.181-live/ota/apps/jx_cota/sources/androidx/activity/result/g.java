package androidx.activity.result;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.lifecycle.m;
import androidx.lifecycle.n;
import androidx.lifecycle.o;
import androidx.lifecycle.s;
import androidx.lifecycle.u;
import androidx.lifecycle.w;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;
import org.apache.commons.compress.harmony.unpack200.IcTuple;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Random f270a = new Random();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f271b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f272c = new HashMap();
    public final HashMap d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList f273e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient HashMap f274f = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f275g = new HashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Bundle f276h = new Bundle();

    public final boolean a(int i7, int i10, Intent intent) {
        a aVar;
        String str = (String) this.f271b.get(Integer.valueOf(i7));
        if (str == null) {
            return false;
        }
        e eVar = (e) this.f274f.get(str);
        if (eVar == null || (aVar = eVar.f266a) == null || !this.f273e.contains(str)) {
            this.f275g.remove(str);
            this.f276h.putParcelable(str, new ActivityResult(intent, i10));
            return true;
        }
        aVar.a(eVar.f267b.c(intent, i10));
        this.f273e.remove(str);
        return true;
    }

    public abstract void b(int i7, b.a aVar, Object obj);

    public final c c(final String str, u uVar, final b.a aVar, final a aVar2) {
        o lifecycle = uVar.getLifecycle();
        w wVar = (w) lifecycle;
        if (wVar.d.compareTo(n.d) >= 0) {
            throw new IllegalStateException("LifecycleOwner " + uVar + " is attempting to register while current state is " + wVar.d + ". LifecycleOwners must call register before they are STARTED.");
        }
        e(str);
        HashMap map = this.d;
        f fVar = (f) map.get(str);
        if (fVar == null) {
            fVar = new f(lifecycle);
        }
        s sVar = new s() { // from class: androidx.activity.result.ActivityResultRegistry$1
            @Override // androidx.lifecycle.s
            public final void a(u uVar2, m mVar) {
                boolean zEquals = m.ON_START.equals(mVar);
                String str2 = str;
                g gVar = this.d;
                if (!zEquals) {
                    if (m.ON_STOP.equals(mVar)) {
                        gVar.f274f.remove(str2);
                        return;
                    } else {
                        if (m.ON_DESTROY.equals(mVar)) {
                            gVar.f(str2);
                            return;
                        }
                        return;
                    }
                }
                HashMap map2 = gVar.f274f;
                a aVar3 = aVar2;
                b.a aVar4 = aVar;
                map2.put(str2, new e(aVar4, aVar3));
                HashMap map3 = gVar.f275g;
                if (map3.containsKey(str2)) {
                    Object obj = map3.get(str2);
                    map3.remove(str2);
                    aVar3.a(obj);
                }
                Bundle bundle = gVar.f276h;
                ActivityResult activityResult = (ActivityResult) bundle.getParcelable(str2);
                if (activityResult != null) {
                    bundle.remove(str2);
                    aVar3.a(aVar4.c(activityResult.f256b, activityResult.f255a));
                }
            }
        };
        fVar.f268a.a(sVar);
        fVar.f269b.add(sVar);
        map.put(str, fVar);
        return new c();
    }

    public final d d(String str, b.a aVar, a aVar2) {
        e(str);
        this.f274f.put(str, new e(aVar, aVar2));
        HashMap map = this.f275g;
        if (map.containsKey(str)) {
            Object obj = map.get(str);
            map.remove(str);
            aVar2.a(obj);
        }
        Bundle bundle = this.f276h;
        ActivityResult activityResult = (ActivityResult) bundle.getParcelable(str);
        if (activityResult != null) {
            bundle.remove(str);
            aVar2.a(aVar.c(activityResult.f256b, activityResult.f255a));
        }
        return new d(this, str, aVar);
    }

    public final void e(String str) {
        HashMap map = this.f272c;
        if (((Integer) map.get(str)) != null) {
            return;
        }
        int iNextInt = this.f270a.nextInt(2147418112);
        while (true) {
            int i7 = iNextInt + IcTuple.NESTED_CLASS_FLAG;
            HashMap map2 = this.f271b;
            if (!map2.containsKey(Integer.valueOf(i7))) {
                map2.put(Integer.valueOf(i7), str);
                map.put(str, Integer.valueOf(i7));
                return;
            }
            iNextInt = this.f270a.nextInt(2147418112);
        }
    }

    public final void f(String str) {
        Integer num;
        if (!this.f273e.contains(str) && (num = (Integer) this.f272c.remove(str)) != null) {
            this.f271b.remove(num);
        }
        this.f274f.remove(str);
        HashMap map = this.f275g;
        if (map.containsKey(str)) {
            StringBuilder sbT = a0.c.t("Dropping pending result for request ", str, ": ");
            sbT.append(map.get(str));
            Log.w("ActivityResultRegistry", sbT.toString());
            map.remove(str);
        }
        Bundle bundle = this.f276h;
        if (bundle.containsKey(str)) {
            StringBuilder sbT2 = a0.c.t("Dropping pending result for request ", str, ": ");
            sbT2.append(bundle.getParcelable(str));
            Log.w("ActivityResultRegistry", sbT2.toString());
            bundle.remove(str);
        }
        HashMap map2 = this.d;
        f fVar = (f) map2.get(str);
        if (fVar != null) {
            ArrayList arrayList = fVar.f269b;
            int size = arrayList.size();
            int i7 = 0;
            while (i7 < size) {
                Object obj = arrayList.get(i7);
                i7++;
                fVar.f268a.b((s) obj);
            }
            arrayList.clear();
            map2.remove(str);
        }
    }
}
