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
    public n f1083a;

    public Constraints(Context context) {
        super(context);
        super.setVisibility(8);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new o();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        o oVar = new o(context, attributeSet);
        oVar.f1213a = 1.0f;
        oVar.f1214b = false;
        oVar.f1215c = 0.0f;
        oVar.d = 0.0f;
        oVar.f1216e = 0.0f;
        oVar.f1217f = 0.0f;
        oVar.f1218g = 1.0f;
        oVar.f1219h = 1.0f;
        oVar.f1220i = 0.0f;
        oVar.j = 0.0f;
        oVar.f1221k = 0.0f;
        oVar.f1222l = 0.0f;
        oVar.f1223m = 0.0f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ConstraintSet);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i7 = 0; i7 < indexCount; i7++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i7);
            if (index == R$styleable.ConstraintSet_android_alpha) {
                oVar.f1213a = typedArrayObtainStyledAttributes.getFloat(index, oVar.f1213a);
            } else if (index == R$styleable.ConstraintSet_android_elevation) {
                oVar.f1215c = typedArrayObtainStyledAttributes.getFloat(index, oVar.f1215c);
                oVar.f1214b = true;
            } else if (index == R$styleable.ConstraintSet_android_rotationX) {
                oVar.f1216e = typedArrayObtainStyledAttributes.getFloat(index, oVar.f1216e);
            } else if (index == R$styleable.ConstraintSet_android_rotationY) {
                oVar.f1217f = typedArrayObtainStyledAttributes.getFloat(index, oVar.f1217f);
            } else if (index == R$styleable.ConstraintSet_android_rotation) {
                oVar.d = typedArrayObtainStyledAttributes.getFloat(index, oVar.d);
            } else if (index == R$styleable.ConstraintSet_android_scaleX) {
                oVar.f1218g = typedArrayObtainStyledAttributes.getFloat(index, oVar.f1218g);
            } else if (index == R$styleable.ConstraintSet_android_scaleY) {
                oVar.f1219h = typedArrayObtainStyledAttributes.getFloat(index, oVar.f1219h);
            } else if (index == R$styleable.ConstraintSet_android_transformPivotX) {
                oVar.f1220i = typedArrayObtainStyledAttributes.getFloat(index, oVar.f1220i);
            } else if (index == R$styleable.ConstraintSet_android_transformPivotY) {
                oVar.j = typedArrayObtainStyledAttributes.getFloat(index, oVar.j);
            } else if (index == R$styleable.ConstraintSet_android_translationX) {
                oVar.f1221k = typedArrayObtainStyledAttributes.getFloat(index, oVar.f1221k);
            } else if (index == R$styleable.ConstraintSet_android_translationY) {
                oVar.f1222l = typedArrayObtainStyledAttributes.getFloat(index, oVar.f1222l);
            } else if (index == R$styleable.ConstraintSet_android_translationZ) {
                oVar.f1223m = typedArrayObtainStyledAttributes.getFloat(index, oVar.f1223m);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        return oVar;
    }

    public n getConstraintSet() {
        if (this.f1083a == null) {
            this.f1083a = new n();
        }
        n nVar = this.f1083a;
        nVar.getClass();
        int childCount = getChildCount();
        HashMap map = nVar.f1212f;
        map.clear();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            o oVar = (o) childAt.getLayoutParams();
            int id = childAt.getId();
            if (nVar.f1211e && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!map.containsKey(Integer.valueOf(id))) {
                map.put(Integer.valueOf(id), new i());
            }
            i iVar = (i) map.get(Integer.valueOf(id));
            if (iVar != null) {
                if (childAt instanceof ConstraintHelper) {
                    ConstraintHelper constraintHelper = (ConstraintHelper) childAt;
                    iVar.d(id, oVar);
                    if (constraintHelper instanceof Barrier) {
                        j jVar = iVar.f1132e;
                        jVar.f1152i0 = 1;
                        Barrier barrier = (Barrier) constraintHelper;
                        jVar.f1148g0 = barrier.getType();
                        jVar.f1153j0 = barrier.getReferencedIds();
                        jVar.f1150h0 = barrier.getMargin();
                    }
                }
                iVar.d(id, oVar);
            }
        }
        return this.f1083a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i7, int i10, int i11, int i12) {
    }

    public Constraints(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Log.v("Constraints", " ################# init");
        super.setVisibility(8);
    }

    public Constraints(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        Log.v("Constraints", " ################# init");
        super.setVisibility(8);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new c(layoutParams);
    }
}
