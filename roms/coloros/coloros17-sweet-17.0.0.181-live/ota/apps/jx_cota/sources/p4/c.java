package p4;

import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityManager;

/* JADX INFO: loaded from: classes.dex */
public final class c implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f8133b;

    public /* synthetic */ c(e eVar, int i7) {
        this.f8132a = i7;
        this.f8133b = eVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [android.view.accessibility.AccessibilityManager$AccessibilityStateChangeListener, p4.a] */
    /* JADX WARN: Type inference failed for: r0v4, types: [android.view.accessibility.AccessibilityManager$TouchExplorationStateChangeListener, p4.b] */
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        switch (this.f8132a) {
            case 0:
                e eVar = this.f8133b;
                if (eVar.d == null) {
                    eVar.d = (AccessibilityManager) eVar.f8135a.getContext().getSystemService("accessibility");
                }
                e.a(eVar, eVar.f8135a);
                ?? r5 = new AccessibilityManager.AccessibilityStateChangeListener() { // from class: p4.a
                    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
                    public final void onAccessibilityStateChanged(boolean z10) {
                        e eVar2 = this.f8130a.f8133b;
                        e.a(eVar2, eVar2.f8135a);
                    }
                };
                eVar.f8136b = r5;
                eVar.d.addAccessibilityStateChangeListener(r5);
                ?? r10 = new AccessibilityManager.TouchExplorationStateChangeListener() { // from class: p4.b
                    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
                    public final void onTouchExplorationStateChanged(boolean z10) {
                        e eVar2 = this.f8131a.f8133b;
                        e.a(eVar2, eVar2.f8135a);
                    }
                };
                eVar.f8137c = r10;
                eVar.d.addTouchExplorationStateChangeListener(r10);
                break;
            default:
                e eVar2 = this.f8133b;
                eVar2.getContext().registerComponentCallbacks(eVar2.F);
                try {
                    e.b(eVar2, view);
                } catch (Exception e10) {
                    Log.e("COUIAlertDialogBuilder", "operateBlur error message:" + e10.getMessage());
                }
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        switch (this.f8132a) {
            case 0:
                e eVar = this.f8133b;
                AccessibilityManager accessibilityManager = eVar.d;
                if (accessibilityManager != null) {
                    a aVar = eVar.f8136b;
                    if (aVar != null) {
                        accessibilityManager.removeAccessibilityStateChangeListener(aVar);
                        eVar.f8136b = null;
                    }
                    b bVar = eVar.f8137c;
                    if (bVar != null) {
                        eVar.d.removeTouchExplorationStateChangeListener(bVar);
                        eVar.f8137c = null;
                    }
                    eVar.d = null;
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            default:
                e eVar2 = this.f8133b;
                d dVar = eVar2.F;
                if (dVar != null) {
                    eVar2.getContext().unregisterComponentCallbacks(dVar);
                }
                eVar2.E.e();
                view.removeOnAttachStateChangeListener(this);
                break;
        }
    }
}
