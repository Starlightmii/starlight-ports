package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class Constraints extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public o f1224a;

    public Constraints(Context context) {
        super(context);
        super.setVisibility(8);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new p();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        p pVar = new p(context, attributeSet);
        pVar.f1312a = 1.0f;
        pVar.f1313b = false;
        pVar.c = 0.0f;
        pVar.d = 0.0f;
        pVar.f1314e = 0.0f;
        pVar.f1315f = 0.0f;
        pVar.f1316g = 1.0f;
        pVar.f1317h = 1.0f;
        pVar.f1318i = 0.0f;
        pVar.f1319j = 0.0f;
        pVar.f1320k = 0.0f;
        pVar.f1321l = 0.0f;
        pVar.f1322m = 0.0f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ConstraintSet);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i9 = 0; i9 < indexCount; i9++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i9);
            if (index == R$styleable.ConstraintSet_android_alpha) {
                pVar.f1312a = typedArrayObtainStyledAttributes.getFloat(index, pVar.f1312a);
            } else if (index == R$styleable.ConstraintSet_android_elevation) {
                pVar.c = typedArrayObtainStyledAttributes.getFloat(index, pVar.c);
                pVar.f1313b = true;
            } else if (index == R$styleable.ConstraintSet_android_rotationX) {
                pVar.f1314e = typedArrayObtainStyledAttributes.getFloat(index, pVar.f1314e);
            } else if (index == R$styleable.ConstraintSet_android_rotationY) {
                pVar.f1315f = typedArrayObtainStyledAttributes.getFloat(index, pVar.f1315f);
            } else if (index == R$styleable.ConstraintSet_android_rotation) {
                pVar.d = typedArrayObtainStyledAttributes.getFloat(index, pVar.d);
            } else if (index == R$styleable.ConstraintSet_android_scaleX) {
                pVar.f1316g = typedArrayObtainStyledAttributes.getFloat(index, pVar.f1316g);
            } else if (index == R$styleable.ConstraintSet_android_scaleY) {
                pVar.f1317h = typedArrayObtainStyledAttributes.getFloat(index, pVar.f1317h);
            } else if (index == R$styleable.ConstraintSet_android_transformPivotX) {
                pVar.f1318i = typedArrayObtainStyledAttributes.getFloat(index, pVar.f1318i);
            } else if (index == R$styleable.ConstraintSet_android_transformPivotY) {
                pVar.f1319j = typedArrayObtainStyledAttributes.getFloat(index, pVar.f1319j);
            } else if (index == R$styleable.ConstraintSet_android_translationX) {
                pVar.f1320k = typedArrayObtainStyledAttributes.getFloat(index, pVar.f1320k);
            } else if (index == R$styleable.ConstraintSet_android_translationY) {
                pVar.f1321l = typedArrayObtainStyledAttributes.getFloat(index, pVar.f1321l);
            } else if (index == R$styleable.ConstraintSet_android_translationZ) {
                pVar.f1322m = typedArrayObtainStyledAttributes.getFloat(index, pVar.f1322m);
            }
        }
        return pVar;
    }

    public o getConstraintSet() {
        if (this.f1224a == null) {
            this.f1224a = new o();
        }
        o oVar = this.f1224a;
        oVar.getClass();
        int childCount = getChildCount();
        HashMap map = oVar.c;
        map.clear();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            p pVar = (p) childAt.getLayoutParams();
            int id2 = childAt.getId();
            if (oVar.f1311b && id2 == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!map.containsKey(Integer.valueOf(id2))) {
                map.put(Integer.valueOf(id2), new j());
            }
            j jVar = (j) map.get(Integer.valueOf(id2));
            if (childAt instanceof ConstraintHelper) {
                ConstraintHelper constraintHelper = (ConstraintHelper) childAt;
                jVar.c(id2, pVar);
                if (constraintHelper instanceof Barrier) {
                    k kVar = jVar.d;
                    kVar.d0 = 1;
                    Barrier barrier = (Barrier) constraintHelper;
                    kVar.f1259b0 = barrier.getType();
                    kVar.f1262e0 = barrier.getReferencedIds();
                    kVar.f1260c0 = barrier.getMargin();
                }
            }
            jVar.c(id2, pVar);
        }
        return this.f1224a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i9, int i10, int i11, int i12) {
    }

    public Constraints(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Log.v("Constraints", " ################# init");
        super.setVisibility(8);
    }

    public Constraints(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        Log.v("Constraints", " ################# init");
        super.setVisibility(8);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new e(layoutParams);
    }
}
