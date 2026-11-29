package com.oplus.systemui.plugins.r8;

import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import com.oplus.systemui.plugins.R;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class Yp {
    public static WeakHashMap a;
    public static final Np b = new Np();

    public static C0524rq a(View view) {
        if (a == null) {
            a = new WeakHashMap();
        }
        C0524rq c0524rq = (C0524rq) a.get(view);
        if (c0524rq != null) {
            return c0524rq;
        }
        C0524rq c0524rq2 = new C0524rq(view);
        a.put(view, c0524rq2);
        return c0524rq2;
    }

    public static void b(int i, View view) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z = Up.b(view) != null && view.isShown() && view.getWindowVisibility() == 0;
            if (view.getAccessibilityLiveRegion() != 0 || z) {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                accessibilityEventObtain.setEventType(z ? 32 : 2048);
                accessibilityEventObtain.setContentChangeTypes(i);
                if (z) {
                    accessibilityEventObtain.getText().add(Up.b(view));
                    if (view.getImportantForAccessibility() == 0) {
                        view.setImportantForAccessibility(1);
                    }
                }
                view.sendAccessibilityEventUnchecked(accessibilityEventObtain);
                return;
            }
            if (i != 32) {
                if (view.getParent() != null) {
                    try {
                        view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i);
                        return;
                    } catch (AbstractMethodError e) {
                        Log.e("ViewCompat", view.getParent().getClass().getSimpleName().concat(" does not fully implement ViewParent"), e);
                        return;
                    }
                }
                return;
            }
            AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain();
            view.onInitializeAccessibilityEvent(accessibilityEventObtain2);
            accessibilityEventObtain2.setEventType(32);
            accessibilityEventObtain2.setContentChangeTypes(i);
            accessibilityEventObtain2.setSource(view);
            view.onPopulateAccessibilityEvent(accessibilityEventObtain2);
            accessibilityEventObtain2.getText().add(Up.b(view));
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain2);
        }
    }

    public static void c(int i, View view) {
        ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_accessibility_actions);
        if (arrayList == null) {
            arrayList = new ArrayList();
            view.setTag(R.id.tag_accessibility_actions, arrayList);
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (((F) arrayList.get(i2)).a() == i) {
                arrayList.remove(i2);
                return;
            }
        }
    }

    public static void d(View view, F f, U u) {
        E e = null;
        F f2 = new F(null, f.b, u, f.c);
        View.AccessibilityDelegate accessibilityDelegateA = Vp.a(view);
        if (accessibilityDelegateA != null) {
            e = accessibilityDelegateA instanceof D ? ((D) accessibilityDelegateA).a : new E(accessibilityDelegateA);
        }
        if (e == null) {
            e = new E();
        }
        e(view, e);
        c(f2.a(), view);
        ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_accessibility_actions);
        if (arrayList == null) {
            arrayList = new ArrayList();
            view.setTag(R.id.tag_accessibility_actions, arrayList);
        }
        arrayList.add(f2);
        b(0, view);
    }

    public static void e(View view, E e) {
        if (e == null && (Vp.a(view) instanceof D)) {
            e = new E();
        }
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
        view.setAccessibilityDelegate(e == null ? null : e.getBridge());
    }

    public static void f(View view, CharSequence charSequence) {
        new Mp(R.id.tag_accessibility_pane_title, CharSequence.class, 8, 28, 0).f(view, charSequence);
        Np np = b;
        if (charSequence == null) {
            np.b.remove(view);
            view.removeOnAttachStateChangeListener(np);
            view.getViewTreeObserver().removeOnGlobalLayoutListener(np);
        } else {
            np.b.put(view, Boolean.valueOf(view.isShown() && view.getWindowVisibility() == 0));
            view.addOnAttachStateChangeListener(np);
            if (view.isAttachedToWindow()) {
                view.getViewTreeObserver().addOnGlobalLayoutListener(np);
            }
        }
    }
}
