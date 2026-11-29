package androidx.transition;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class x implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public u f2210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ViewGroup f2211b;

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        ViewGroup viewGroup = this.f2211b;
        viewGroup.getViewTreeObserver().removeOnPreDrawListener(this);
        viewGroup.removeOnAttachStateChangeListener(this);
        ArrayList arrayList = y.f2214c;
        ViewGroup viewGroup2 = this.f2211b;
        if (!arrayList.remove(viewGroup2)) {
            return true;
        }
        l.b bVarB = y.b();
        ArrayList arrayList2 = null;
        ArrayList arrayList3 = (ArrayList) bVarB.getOrDefault(viewGroup2, null);
        if (arrayList3 == null) {
            arrayList3 = new ArrayList();
            bVarB.put(viewGroup2, arrayList3);
        } else if (arrayList3.size() > 0) {
            arrayList2 = new ArrayList(arrayList3);
        }
        u uVar = this.f2210a;
        arrayList3.add(uVar);
        uVar.addListener(new w(this, bVarB));
        int i7 = 0;
        uVar.captureValues(viewGroup2, false);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            while (i7 < size) {
                Object obj = arrayList2.get(i7);
                i7++;
                ((u) obj).resume(viewGroup2);
            }
        }
        uVar.playTransition(viewGroup2);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        ViewGroup viewGroup = this.f2211b;
        viewGroup.getViewTreeObserver().removeOnPreDrawListener(this);
        viewGroup.removeOnAttachStateChangeListener(this);
        ArrayList arrayList = y.f2214c;
        ViewGroup viewGroup2 = this.f2211b;
        arrayList.remove(viewGroup2);
        ArrayList arrayList2 = (ArrayList) y.b().getOrDefault(viewGroup2, null);
        if (arrayList2 != null && arrayList2.size() > 0) {
            int size = arrayList2.size();
            int i7 = 0;
            while (i7 < size) {
                Object obj = arrayList2.get(i7);
                i7++;
                ((u) obj).resume(viewGroup2);
            }
        }
        this.f2210a.clearValues(true);
    }
}
