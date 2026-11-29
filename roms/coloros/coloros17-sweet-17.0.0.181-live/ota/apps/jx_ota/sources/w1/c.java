package w1;

import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityManager;

/* JADX INFO: loaded from: classes.dex */
public final class c implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13476b;

    public /* synthetic */ c(Object obj, int i9) {
        this.f13475a = i9;
        this.f13476b = obj;
    }

    private final void a(View view) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [android.view.accessibility.AccessibilityManager$AccessibilityStateChangeListener, w1.a] */
    /* JADX WARN: Type inference failed for: r0v4, types: [android.view.accessibility.AccessibilityManager$TouchExplorationStateChangeListener, w1.b] */
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        switch (this.f13475a) {
            case 0:
                e eVar = (e) this.f13476b;
                if (eVar.f13479f == null) {
                    eVar.f13479f = (AccessibilityManager) eVar.c.getContext().getSystemService("accessibility");
                }
                e.k(eVar, eVar.c);
                ?? r0 = new AccessibilityManager.AccessibilityStateChangeListener() { // from class: w1.a
                    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
                    public final void onAccessibilityStateChanged(boolean z10) {
                        e eVar2 = (e) this.f13473a.f13476b;
                        e.k(eVar2, eVar2.c);
                    }
                };
                eVar.d = r0;
                eVar.f13479f.addAccessibilityStateChangeListener(r0);
                ?? r1 = new AccessibilityManager.TouchExplorationStateChangeListener() { // from class: w1.b
                    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
                    public final void onTouchExplorationStateChanged(boolean z10) {
                        e eVar2 = (e) this.f13474a.f13476b;
                        e.k(eVar2, eVar2.c);
                    }
                };
                eVar.f13478e = r1;
                eVar.f13479f.addTouchExplorationStateChangeListener(r1);
                break;
            case 1:
                e eVar2 = (e) this.f13476b;
                ((androidx.appcompat.app.e) eVar2.f477b).f399a.registerComponentCallbacks(eVar2.V);
                try {
                    e.l(eVar2, view);
                } catch (Exception e3) {
                    Log.e("COUIAlertDialogBuilder", "operateBlur error message:" + e3.getMessage());
                    return;
                }
                break;
            default:
                view.removeOnAttachStateChangeListener(this);
                ((com.coui.appcompat.anim.ability.i) this.f13476b).run();
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        switch (this.f13475a) {
            case 0:
                e eVar = (e) this.f13476b;
                eVar.f13480g = false;
                AccessibilityManager accessibilityManager = eVar.f13479f;
                if (accessibilityManager != null) {
                    a aVar = eVar.d;
                    if (aVar != null) {
                        accessibilityManager.removeAccessibilityStateChangeListener(aVar);
                        eVar.d = null;
                    }
                    b bVar = eVar.f13478e;
                    if (bVar != null) {
                        eVar.f13479f.removeTouchExplorationStateChangeListener(bVar);
                        eVar.f13478e = null;
                    }
                    eVar.f13479f = null;
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            case 1:
                e eVar2 = (e) this.f13476b;
                eVar2.f13481h = false;
                d dVar = eVar2.V;
                if (dVar != null) {
                    ((androidx.appcompat.app.e) eVar2.f477b).f399a.unregisterComponentCallbacks(dVar);
                }
                eVar2.S.b();
                view.removeOnAttachStateChangeListener(this);
                break;
        }
    }
}
