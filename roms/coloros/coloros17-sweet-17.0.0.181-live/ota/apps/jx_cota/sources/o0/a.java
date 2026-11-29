package o0;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import i0.o0;
import j0.g;
import j0.i;
import java.util.WeakHashMap;
import org.apache.commons.compress.harmony.unpack200.IcTuple;

/* JADX INFO: loaded from: classes.dex */
public final class a extends i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f7437b;

    public a(b bVar) {
        this.f7437b = bVar;
    }

    @Override // j0.i
    public final g a(int i7) {
        return new g(AccessibilityNodeInfo.obtain(this.f7437b.i(i7).f6407a));
    }

    @Override // j0.i
    public final g b(int i7) {
        b bVar = this.f7437b;
        int i10 = i7 == 2 ? bVar.f7447h : bVar.f7448i;
        if (i10 == Integer.MIN_VALUE) {
            return null;
        }
        return a(i10);
    }

    @Override // j0.i
    public final boolean c(int i7, int i10, Bundle bundle) {
        int i11;
        b bVar = this.f7437b;
        View view = bVar.f7445f;
        if (i7 == -1) {
            WeakHashMap weakHashMap = o0.f6329a;
            return view.performAccessibilityAction(i10, bundle);
        }
        if (i10 == 1) {
            return bVar.o(i7);
        }
        if (i10 == 2) {
            return bVar.a(i7);
        }
        if (i10 != 64) {
            if (i10 != 128) {
                return bVar.j(i7, i10, bundle);
            }
            if (bVar.f7447h != i7) {
                return false;
            }
            bVar.f7447h = Integer.MIN_VALUE;
            view.invalidate();
            bVar.p(i7, IcTuple.NESTED_CLASS_FLAG);
            return true;
        }
        AccessibilityManager accessibilityManager = bVar.f7444e;
        if (!accessibilityManager.isEnabled() || !accessibilityManager.isTouchExplorationEnabled() || (i11 = bVar.f7447h) == i7) {
            return false;
        }
        if (i11 != Integer.MIN_VALUE) {
            bVar.f7447h = Integer.MIN_VALUE;
            view.invalidate();
            bVar.p(i11, IcTuple.NESTED_CLASS_FLAG);
        }
        bVar.f7447h = i7;
        view.invalidate();
        bVar.p(i7, 32768);
        return true;
    }
}
