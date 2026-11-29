package androidx.transition;

import android.view.ViewGroup;
import androidx.core.view.h0;
import androidx.core.view.t0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f2324a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ThreadLocal f2325b = new ThreadLocal();
    public static final ArrayList c = new ArrayList();

    public static void a(ViewGroup viewGroup, p pVar) {
        ArrayList arrayList = c;
        if (arrayList.contains(viewGroup)) {
            return;
        }
        WeakHashMap weakHashMap = t0.f1408a;
        if (h0.c(viewGroup)) {
            arrayList.add(viewGroup);
            if (pVar == null) {
                pVar = f2324a;
            }
            p pVarMo1clone = pVar.mo1clone();
            ArrayList arrayList2 = (ArrayList) b().getOrDefault(viewGroup, null);
            if (arrayList2 != null && arrayList2.size() > 0) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((p) it.next()).pause(viewGroup);
                }
            }
            if (pVarMo1clone != null) {
                pVarMo1clone.captureValues(viewGroup, true);
            }
            int i9 = R$id.transition_current_scene;
            if (viewGroup.getTag(i9) != null) {
                throw new ClassCastException();
            }
            viewGroup.setTag(i9, null);
            if (pVarMo1clone != null) {
                s sVar = new s();
                sVar.f2322a = pVarMo1clone;
                sVar.f2323b = viewGroup;
                viewGroup.addOnAttachStateChangeListener(sVar);
                viewGroup.getViewTreeObserver().addOnPreDrawListener(sVar);
            }
        }
    }

    public static k.b b() {
        k.b bVar;
        ThreadLocal threadLocal = f2325b;
        WeakReference weakReference = (WeakReference) threadLocal.get();
        if (weakReference != null && (bVar = (k.b) weakReference.get()) != null) {
            return bVar;
        }
        k.b bVar2 = new k.b();
        threadLocal.set(new WeakReference(bVar2));
        return bVar2;
    }
}
