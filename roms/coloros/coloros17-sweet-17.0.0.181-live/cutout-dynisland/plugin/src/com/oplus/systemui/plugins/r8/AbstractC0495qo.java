package com.oplus.systemui.plugins.r8;

import android.view.ViewGroup;
import com.oplus.systemui.plugins.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.qo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0495qo {
    public static final ThreadLocal a;
    public static final ArrayList b;

    static {
        new N2();
        a = new ThreadLocal();
        b = new ArrayList();
    }

    public static void a(ViewGroup viewGroup, N2 n2) {
        ArrayList arrayList = b;
        if (arrayList.contains(viewGroup) || !viewGroup.isLaidOut()) {
            return;
        }
        arrayList.add(viewGroup);
        AbstractC0383mo abstractC0383moClone = n2.clone();
        ArrayList arrayList2 = (ArrayList) b().get(viewGroup);
        if (arrayList2 != null && arrayList2.size() > 0) {
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                ((AbstractC0383mo) obj).x(viewGroup);
            }
        }
        abstractC0383moClone.g(viewGroup, true);
        if (viewGroup.getTag(R.id.transition_current_scene) != null) {
            throw new ClassCastException();
        }
        viewGroup.setTag(R.id.transition_current_scene, null);
        ViewTreeObserverOnPreDrawListenerC0467po viewTreeObserverOnPreDrawListenerC0467po = new ViewTreeObserverOnPreDrawListenerC0467po();
        viewTreeObserverOnPreDrawListenerC0467po.b = abstractC0383moClone;
        viewTreeObserverOnPreDrawListenerC0467po.c = viewGroup;
        viewGroup.addOnAttachStateChangeListener(viewTreeObserverOnPreDrawListenerC0467po);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC0467po);
    }

    public static C0668x2 b() {
        C0668x2 c0668x2;
        ThreadLocal threadLocal = a;
        WeakReference weakReference = (WeakReference) threadLocal.get();
        if (weakReference != null && (c0668x2 = (C0668x2) weakReference.get()) != null) {
            return c0668x2;
        }
        C0668x2 c0668x3 = new C0668x2(0);
        threadLocal.set(new WeakReference(c0668x3));
        return c0668x3;
    }
}
