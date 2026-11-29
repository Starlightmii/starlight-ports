package i0;

import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.core.R$id;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static WeakHashMap f6329a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f6330b = {R$id.accessibility_custom_action_0, R$id.accessibility_custom_action_1, R$id.accessibility_custom_action_2, R$id.accessibility_custom_action_3, R$id.accessibility_custom_action_4, R$id.accessibility_custom_action_5, R$id.accessibility_custom_action_6, R$id.accessibility_custom_action_7, R$id.accessibility_custom_action_8, R$id.accessibility_custom_action_9, R$id.accessibility_custom_action_10, R$id.accessibility_custom_action_11, R$id.accessibility_custom_action_12, R$id.accessibility_custom_action_13, R$id.accessibility_custom_action_14, R$id.accessibility_custom_action_15, R$id.accessibility_custom_action_16, R$id.accessibility_custom_action_17, R$id.accessibility_custom_action_18, R$id.accessibility_custom_action_19, R$id.accessibility_custom_action_20, R$id.accessibility_custom_action_21, R$id.accessibility_custom_action_22, R$id.accessibility_custom_action_23, R$id.accessibility_custom_action_24, R$id.accessibility_custom_action_25, R$id.accessibility_custom_action_26, R$id.accessibility_custom_action_27, R$id.accessibility_custom_action_28, R$id.accessibility_custom_action_29, R$id.accessibility_custom_action_30, R$id.accessibility_custom_action_31};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b0 f6331c = new b0();

    public static u0 a(View view) {
        if (f6329a == null) {
            f6329a = new WeakHashMap();
        }
        u0 u0Var = (u0) f6329a.get(view);
        if (u0Var != null) {
            return u0Var;
        }
        u0 u0Var2 = new u0(view);
        f6329a.put(view, u0Var2);
        return u0Var2;
    }

    public static i1 b(View view, i1 i1Var) {
        WindowInsets windowInsetsE = i1Var.e();
        if (windowInsetsE != null) {
            WindowInsets windowInsetsA = d0.a(view, windowInsetsE);
            if (!windowInsetsA.equals(windowInsetsE)) {
                return i1.f(windowInsetsA, view);
            }
        }
        return i1Var;
    }

    public static b c(View view) {
        View.AccessibilityDelegate accessibilityDelegateA = l0.a(view);
        if (accessibilityDelegateA == null) {
            return null;
        }
        return accessibilityDelegateA instanceof a ? ((a) accessibilityDelegateA).f6296a : new b(accessibilityDelegateA);
    }

    public static ArrayList d(View view) {
        int i7 = R$id.tag_accessibility_actions;
        ArrayList arrayList = (ArrayList) view.getTag(i7);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(i7, arrayList2);
        return arrayList2;
    }

    public static void e(View view, int i7) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z10 = k0.b(view) != null && view.isShown() && view.getWindowVisibility() == 0;
            if (view.getAccessibilityLiveRegion() != 0 || z10) {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                accessibilityEventObtain.setEventType(z10 ? 32 : 2048);
                accessibilityEventObtain.setContentChangeTypes(i7);
                if (z10) {
                    accessibilityEventObtain.getText().add(k0.b(view));
                    if (view.getImportantForAccessibility() == 0) {
                        view.setImportantForAccessibility(1);
                    }
                }
                view.sendAccessibilityEventUnchecked(accessibilityEventObtain);
                return;
            }
            if (i7 != 32) {
                if (view.getParent() != null) {
                    try {
                        view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i7);
                        return;
                    } catch (AbstractMethodError e10) {
                        Log.e("ViewCompat", view.getParent().getClass().getSimpleName().concat(" does not fully implement ViewParent"), e10);
                        return;
                    }
                }
                return;
            }
            AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain();
            view.onInitializeAccessibilityEvent(accessibilityEventObtain2);
            accessibilityEventObtain2.setEventType(32);
            accessibilityEventObtain2.setContentChangeTypes(i7);
            accessibilityEventObtain2.setSource(view);
            view.onPopulateAccessibilityEvent(accessibilityEventObtain2);
            accessibilityEventObtain2.getText().add(k0.b(view));
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain2);
        }
    }

    public static i1 f(View view, i1 i1Var) {
        WindowInsets windowInsetsE = i1Var.e();
        if (windowInsetsE != null) {
            WindowInsets windowInsetsB = d0.b(view, windowInsetsE);
            if (!windowInsetsB.equals(windowInsetsE)) {
                return i1.f(windowInsetsB, view);
            }
        }
        return i1Var;
    }

    public static void g(View view, int i7) {
        h(view, i7);
        e(view, 0);
    }

    public static void h(View view, int i7) {
        ArrayList arrayListD = d(view);
        for (int i10 = 0; i10 < arrayListD.size(); i10++) {
            if (((j0.b) arrayListD.get(i10)).a() == i7) {
                arrayListD.remove(i10);
                return;
            }
        }
    }

    public static void i(View view, j0.b bVar, j0.r rVar) {
        if (rVar == null) {
            g(view, bVar.a());
            return;
        }
        j0.b bVar2 = new j0.b(null, bVar.f6404b, null, rVar, bVar.f6405c);
        b bVarC = c(view);
        if (bVarC == null) {
            bVarC = new b();
        }
        j(view, bVarC);
        h(view, bVar2.a());
        d(view).add(bVar2);
        e(view, 0);
    }

    public static void j(View view, b bVar) {
        if (bVar == null && (l0.a(view) instanceof a)) {
            bVar = new b();
        }
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
        view.setAccessibilityDelegate(bVar == null ? null : bVar.getBridge());
    }

    public static void k(View view, CharSequence charSequence) {
        new a0(R$id.tag_accessibility_pane_title, CharSequence.class, 8, 28, 0).f(view, charSequence);
        b0 b0Var = f6331c;
        if (charSequence == null) {
            b0Var.f6298a.remove(view);
            view.removeOnAttachStateChangeListener(b0Var);
            view.getViewTreeObserver().removeOnGlobalLayoutListener(b0Var);
        } else {
            b0Var.f6298a.put(view, Boolean.valueOf(view.isShown() && view.getWindowVisibility() == 0));
            view.addOnAttachStateChangeListener(b0Var);
            if (view.isAttachedToWindow()) {
                view.getViewTreeObserver().addOnGlobalLayoutListener(b0Var);
            }
        }
    }
}
