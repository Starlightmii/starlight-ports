package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.h0;
import androidx.core.view.t0;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p.b;
import y5.a;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class ExpandableBehavior extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5918a = 0;

    public ExpandableBehavior() {
    }

    public abstract void a(View view, View view2, boolean z10, boolean z11);

    @Override // p.b
    public abstract boolean layoutDependsOn(CoordinatorLayout coordinatorLayout, View view, View view2);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p.b
    public final boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout, View view, View view2) {
        Object obj = (a) view2;
        boolean z10 = ((FloatingActionButton) obj).f5579t.f3977b;
        if (z10) {
            int i9 = this.f5918a;
            if (i9 != 0 && i9 != 2) {
                return false;
            }
        } else if (this.f5918a != 1) {
            return false;
        }
        this.f5918a = z10 ? 1 : 2;
        a((View) obj, view, z10, true);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p.b
    public final boolean onLayoutChild(CoordinatorLayout coordinatorLayout, View view, int i9) {
        a aVar;
        boolean z10;
        int i10;
        WeakHashMap weakHashMap = t0.f1408a;
        if (!h0.c(view)) {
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
            if (aVar != null && (!(z10 = ((FloatingActionButton) aVar).f5579t.f3977b) ? this.f5918a == 1 : !((i10 = this.f5918a) != 0 && i10 != 2))) {
                int i12 = z10 ? 1 : 2;
                this.f5918a = i12;
                view.getViewTreeObserver().addOnPreDrawListener(new o6.a(this, view, i12, aVar));
            }
        }
        return false;
    }

    public ExpandableBehavior(Context context, AttributeSet attributeSet) {
    }
}
