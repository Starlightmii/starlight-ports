package androidx.transition;

import android.view.ViewGroup;
import i0.o0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f2212a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ThreadLocal f2213b = new ThreadLocal();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ArrayList f2214c = new ArrayList();

    public static void a(ViewGroup viewGroup, u uVar) {
        ArrayList arrayList = f2214c;
        if (arrayList.contains(viewGroup)) {
            return;
        }
        WeakHashMap weakHashMap = o0.f6329a;
        if (viewGroup.isLaidOut()) {
            arrayList.add(viewGroup);
            if (uVar == null) {
                uVar = f2212a;
            }
            u uVarMo0clone = uVar.mo0clone();
            ArrayList arrayList2 = (ArrayList) b().getOrDefault(viewGroup, null);
            if (arrayList2 != null && arrayList2.size() > 0) {
                int size = arrayList2.size();
                int i7 = 0;
                while (i7 < size) {
                    Object obj = arrayList2.get(i7);
                    i7++;
                    ((u) obj).pause(viewGroup);
                }
            }
            if (uVarMo0clone != null) {
                uVarMo0clone.captureValues(viewGroup, true);
            }
            int i10 = R$id.transition_current_scene;
            if (viewGroup.getTag(i10) != null) {
                throw new ClassCastException();
            }
            viewGroup.setTag(i10, null);
            if (uVarMo0clone != null) {
                x xVar = new x();
                xVar.f2210a = uVarMo0clone;
                xVar.f2211b = viewGroup;
                viewGroup.addOnAttachStateChangeListener(xVar);
                viewGroup.getViewTreeObserver().addOnPreDrawListener(xVar);
            }
        }
    }

    public static l.b b() {
        l.b bVar;
        ThreadLocal threadLocal = f2213b;
        WeakReference weakReference = (WeakReference) threadLocal.get();
        if (weakReference != null && (bVar = (l.b) weakReference.get()) != null) {
            return bVar;
        }
        l.b bVar2 = new l.b();
        threadLocal.set(new WeakReference(bVar2));
        return bVar2;
    }
}
