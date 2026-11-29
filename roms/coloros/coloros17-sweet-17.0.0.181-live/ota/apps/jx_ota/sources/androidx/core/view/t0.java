package androidx.core.view;

import android.util.Log;
import android.view.View;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.core.R$id;
import java.util.ArrayList;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public abstract class t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static WeakHashMap f1408a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f1409b;
    public static final b0 c;

    static {
        new AtomicInteger(1);
        f1408a = null;
        f1409b = new int[]{R$id.accessibility_custom_action_0, R$id.accessibility_custom_action_1, R$id.accessibility_custom_action_2, R$id.accessibility_custom_action_3, R$id.accessibility_custom_action_4, R$id.accessibility_custom_action_5, R$id.accessibility_custom_action_6, R$id.accessibility_custom_action_7, R$id.accessibility_custom_action_8, R$id.accessibility_custom_action_9, R$id.accessibility_custom_action_10, R$id.accessibility_custom_action_11, R$id.accessibility_custom_action_12, R$id.accessibility_custom_action_13, R$id.accessibility_custom_action_14, R$id.accessibility_custom_action_15, R$id.accessibility_custom_action_16, R$id.accessibility_custom_action_17, R$id.accessibility_custom_action_18, R$id.accessibility_custom_action_19, R$id.accessibility_custom_action_20, R$id.accessibility_custom_action_21, R$id.accessibility_custom_action_22, R$id.accessibility_custom_action_23, R$id.accessibility_custom_action_24, R$id.accessibility_custom_action_25, R$id.accessibility_custom_action_26, R$id.accessibility_custom_action_27, R$id.accessibility_custom_action_28, R$id.accessibility_custom_action_29, R$id.accessibility_custom_action_30, R$id.accessibility_custom_action_31};
        c = new b0();
    }

    public static z0 a(View view) {
        if (f1408a == null) {
            f1408a = new WeakHashMap();
        }
        z0 z0Var = (z0) f1408a.get(view);
        if (z0Var != null) {
            return z0Var;
        }
        z0 z0Var2 = new z0(view);
        f1408a.put(view, z0Var2);
        return z0Var2;
    }

    public static n1 b(View view, n1 n1Var) {
        WindowInsets windowInsetsE = n1Var.e();
        if (windowInsetsE != null) {
            WindowInsets windowInsetsA = i0.a(view, windowInsetsE);
            if (!windowInsetsA.equals(windowInsetsE)) {
                return n1.f(windowInsetsA, view);
            }
        }
        return n1Var;
    }

    public static c c(View view) {
        View.AccessibilityDelegate accessibilityDelegateA = q0.a(view);
        if (accessibilityDelegateA == null) {
            return null;
        }
        return accessibilityDelegateA instanceof a ? ((a) accessibilityDelegateA).f1378a : new c(accessibilityDelegateA);
    }

    public static ArrayList d(View view) {
        int i9 = R$id.tag_accessibility_actions;
        ArrayList arrayList = (ArrayList) view.getTag(i9);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(i9, arrayList2);
        return arrayList2;
    }

    public static void e(View view, int i9) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z10 = p0.b(view) != null && view.isShown() && view.getWindowVisibility() == 0;
            if (h0.a(view) != 0 || z10) {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                accessibilityEventObtain.setEventType(z10 ? 32 : 2048);
                h0.g(accessibilityEventObtain, i9);
                if (z10) {
                    accessibilityEventObtain.getText().add(p0.b(view));
                    if (e0.c(view) == 0) {
                        e0.s(view, 1);
                    }
                    for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                        if (e0.c((View) parent) == 4) {
                            e0.s(view, 2);
                            break;
                        }
                    }
                }
                view.sendAccessibilityEventUnchecked(accessibilityEventObtain);
                return;
            }
            if (i9 != 32) {
                if (view.getParent() != null) {
                    try {
                        h0.e(view.getParent(), view, view, i9);
                        return;
                    } catch (AbstractMethodError e3) {
                        Log.e("ViewCompat", view.getParent().getClass().getSimpleName().concat(" does not fully implement ViewParent"), e3);
                        return;
                    }
                }
                return;
            }
            AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain();
            view.onInitializeAccessibilityEvent(accessibilityEventObtain2);
            accessibilityEventObtain2.setEventType(32);
            h0.g(accessibilityEventObtain2, i9);
            accessibilityEventObtain2.setSource(view);
            view.onPopulateAccessibilityEvent(accessibilityEventObtain2);
            accessibilityEventObtain2.getText().add(p0.b(view));
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain2);
        }
    }

    public static n1 f(View view, n1 n1Var) {
        WindowInsets windowInsetsE = n1Var.e();
        if (windowInsetsE != null) {
            WindowInsets windowInsetsB = i0.b(view, windowInsetsE);
            if (!windowInsetsB.equals(windowInsetsE)) {
                return n1.f(windowInsetsB, view);
            }
        }
        return n1Var;
    }

    public static void g(View view, int i9) {
        h(view, i9);
        e(view, 0);
    }

    public static void h(View view, int i9) {
        ArrayList arrayListD = d(view);
        for (int i10 = 0; i10 < arrayListD.size(); i10++) {
            if (((a0.c) arrayListD.get(i10)).a() == i9) {
                arrayListD.remove(i10);
                return;
            }
        }
    }

    public static void i(View view, a0.c cVar, a0.r rVar) {
        if (rVar == null) {
            g(view, cVar.a());
            return;
        }
        a0.c cVar2 = new a0.c(null, cVar.f30b, null, rVar, cVar.c);
        c cVarC = c(view);
        if (cVarC == null) {
            cVarC = new c();
        }
        j(view, cVarC);
        h(view, cVar2.a());
        d(view).add(cVar2);
        e(view, 0);
    }

    public static void j(View view, c cVar) {
        if (cVar == null && (q0.a(view) instanceof a)) {
            cVar = new c();
        }
        view.setAccessibilityDelegate(cVar == null ? null : cVar.getBridge());
    }

    public static void k(View view, CharSequence charSequence) {
        new a0(R$id.tag_accessibility_pane_title, CharSequence.class, 8, 28, 0).g(view, charSequence);
        b0 b0Var = c;
        if (charSequence == null) {
            b0Var.f1380a.remove(view);
            view.removeOnAttachStateChangeListener(b0Var);
            e0.o(view.getViewTreeObserver(), b0Var);
        } else {
            b0Var.f1380a.put(view, Boolean.valueOf(view.isShown() && view.getWindowVisibility() == 0));
            view.addOnAttachStateChangeListener(b0Var);
            if (h0.b(view)) {
                view.getViewTreeObserver().addOnGlobalLayoutListener(b0Var);
            }
        }
    }
}
