package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public class MotionHelper extends ConstraintHelper implements y {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f934h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f935i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f936j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public View[] f937p;

    public MotionHelper(Context context) {
        super(context);
        this.f934h = false;
        this.f935i = false;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public final void g(AttributeSet attributeSet) {
        super.g(attributeSet);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.MotionHelper);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i9 = 0; i9 < indexCount; i9++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i9);
                if (index == R$styleable.MotionHelper_onShow) {
                    this.f934h = typedArrayObtainStyledAttributes.getBoolean(index, this.f934h);
                } else if (index == R$styleable.MotionHelper_onHide) {
                    this.f935i = typedArrayObtainStyledAttributes.getBoolean(index, this.f935i);
                }
            }
        }
    }

    public float getProgress() {
        return this.f936j;
    }

    public void setProgress(float f3) {
        this.f936j = f3;
        int i9 = 0;
        if (this.f1220b > 0) {
            this.f937p = f((ConstraintLayout) getParent());
            while (i9 < this.f1220b) {
                View view = this.f937p[i9];
                i9++;
            }
            return;
        }
        ViewGroup viewGroup = (ViewGroup) getParent();
        int childCount = viewGroup.getChildCount();
        while (i9 < childCount) {
            boolean z10 = viewGroup.getChildAt(i9) instanceof MotionHelper;
            i9++;
        }
    }

    public MotionHelper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f934h = false;
        this.f935i = false;
        g(attributeSet);
    }

    public MotionHelper(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f934h = false;
        this.f935i = false;
        g(attributeSet);
    }
}
