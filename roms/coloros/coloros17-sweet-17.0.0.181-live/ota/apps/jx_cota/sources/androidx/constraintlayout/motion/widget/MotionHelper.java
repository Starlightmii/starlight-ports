package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.R$styleable;
import java.util.HashMap;
import t.v;

/* JADX INFO: loaded from: classes.dex */
public class MotionHelper extends ConstraintHelper implements v {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f960i;
    public boolean j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f961k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public View[] f962l;

    public MotionHelper(Context context) {
        super(context);
        this.f960i = false;
        this.j = false;
    }

    public void a(int i7) {
    }

    public float getProgress() {
        return this.f961k;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public final void k(AttributeSet attributeSet) {
        super.k(attributeSet);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.MotionHelper);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i7 = 0; i7 < indexCount; i7++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i7);
                if (index == R$styleable.MotionHelper_onShow) {
                    this.f960i = typedArrayObtainStyledAttributes.getBoolean(index, this.f960i);
                } else if (index == R$styleable.MotionHelper_onHide) {
                    this.j = typedArrayObtainStyledAttributes.getBoolean(index, this.j);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void r(MotionLayout motionLayout, HashMap map) {
    }

    public void setProgress(float f2) {
        this.f961k = f2;
        int i7 = 0;
        if (this.f1077b > 0) {
            this.f962l = j((ConstraintLayout) getParent());
            while (i7 < this.f1077b) {
                View view = this.f962l[i7];
                i7++;
            }
            return;
        }
        ViewGroup viewGroup = (ViewGroup) getParent();
        int childCount = viewGroup.getChildCount();
        while (i7 < childCount) {
            boolean z10 = viewGroup.getChildAt(i7) instanceof MotionHelper;
            i7++;
        }
    }

    public MotionHelper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f960i = false;
        this.j = false;
        k(attributeSet);
    }

    public MotionHelper(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f960i = false;
        this.j = false;
        k(attributeSet);
    }
}
