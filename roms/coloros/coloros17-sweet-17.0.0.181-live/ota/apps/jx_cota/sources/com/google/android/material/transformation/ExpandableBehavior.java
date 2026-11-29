package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import i0.o0;
import java.util.ArrayList;
import java.util.WeakHashMap;
import m6.a;
import v.b;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class ExpandableBehavior extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4935a = 0;

    public ExpandableBehavior() {
    }

    public abstract void a(View view, View view2, boolean z10, boolean z11);

    @Override // v.b
    public abstract boolean layoutDependsOn(CoordinatorLayout coordinatorLayout, View view, View view2);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // v.b
    public final boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout, View view, View view2) {
        Object obj = (a) view2;
        boolean z10 = ((FloatingActionButton) obj).f4542n.f640a;
        if (z10) {
            int i7 = this.f4935a;
            if (i7 != 0 && i7 != 2) {
                return false;
            }
        } else if (this.f4935a != 1) {
            return false;
        }
        this.f4935a = z10 ? 1 : 2;
        a((View) obj, view, z10, true);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // v.b
    public final boolean onLayoutChild(CoordinatorLayout coordinatorLayout, View view, int i7) {
        a aVar;
        boolean z10;
        int i10;
        WeakHashMap weakHashMap = o0.f6329a;
        if (!view.isLaidOut()) {
            ArrayList arrayListO = coordinatorLayout.o(view);
            int size = arrayListO.size();
            int i11 = 0;
            while (true) {
                if (i11 >= size) {
                    aVar = null;
                    break;
                }
                View view2 = (View) arrayListO.get(i11);
                if (layoutDependsOn(coordinatorLayout, view, view2)) {
                    aVar = (a) view2;
                    break;
                }
                i11++;
            }
            if (aVar != null && (!(z10 = ((FloatingActionButton) aVar).f4542n.f640a) ? this.f4935a == 1 : !((i10 = this.f4935a) != 0 && i10 != 2))) {
                int i12 = z10 ? 1 : 2;
                this.f4935a = i12;
                view.getViewTreeObserver().addOnPreDrawListener(new c7.a(this, view, i12, aVar));
            }
        }
        return false;
    }

    public ExpandableBehavior(Context context, AttributeSet attributeSet) {
    }
}
