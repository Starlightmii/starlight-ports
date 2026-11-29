package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.ViewOutlineProvider;
import androidx.appcompat.widget.AppCompatButton;
import androidx.constraintlayout.widget.R$styleable;
import u.d;

/* JADX INFO: loaded from: classes.dex */
public class MotionButton extends AppCompatButton {
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f1039e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Path f1040f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ViewOutlineProvider f1041g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public RectF f1042h;

    public MotionButton(Context context) {
        super(context);
        this.d = 0.0f;
        this.f1039e = Float.NaN;
        setPadding(0, 0, 0, 0);
    }

    public final void a(AttributeSet attributeSet) {
        setPadding(0, 0, 0, 0);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.ImageFilterView);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i7 = 0; i7 < indexCount; i7++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i7);
                if (index == R$styleable.ImageFilterView_round) {
                    setRound(typedArrayObtainStyledAttributes.getDimension(index, 0.0f));
                } else if (index == R$styleable.ImageFilterView_roundPercent) {
                    setRoundPercent(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public float getRound() {
        return this.f1039e;
    }

    public float getRoundPercent() {
        return this.d;
    }

    public void setRound(float f2) {
        if (Float.isNaN(f2)) {
            this.f1039e = f2;
            float f10 = this.d;
            this.d = -1.0f;
            setRoundPercent(f10);
            return;
        }
        boolean z10 = this.f1039e != f2;
        this.f1039e = f2;
        if (f2 != 0.0f) {
            if (this.f1040f == null) {
                this.f1040f = new Path();
            }
            if (this.f1042h == null) {
                this.f1042h = new RectF();
            }
            if (this.f1041g == null) {
                d dVar = new d(this, 1);
                this.f1041g = dVar;
                setOutlineProvider(dVar);
            }
            setClipToOutline(true);
            this.f1042h.set(0.0f, 0.0f, getWidth(), getHeight());
            this.f1040f.reset();
            Path path = this.f1040f;
            RectF rectF = this.f1042h;
            float f11 = this.f1039e;
            path.addRoundRect(rectF, f11, f11, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z10) {
            invalidateOutline();
        }
    }

    public void setRoundPercent(float f2) {
        boolean z10 = this.d != f2;
        this.d = f2;
        if (f2 != 0.0f) {
            if (this.f1040f == null) {
                this.f1040f = new Path();
            }
            if (this.f1042h == null) {
                this.f1042h = new RectF();
            }
            if (this.f1041g == null) {
                d dVar = new d(this, 0);
                this.f1041g = dVar;
                setOutlineProvider(dVar);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float fMin = (Math.min(width, height) * this.d) / 2.0f;
            this.f1042h.set(0.0f, 0.0f, width, height);
            this.f1040f.reset();
            this.f1040f.addRoundRect(this.f1042h, fMin, fMin, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z10) {
            invalidateOutline();
        }
    }

    public MotionButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = 0.0f;
        this.f1039e = Float.NaN;
        a(attributeSet);
    }

    public MotionButton(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.d = 0.0f;
        this.f1039e = Float.NaN;
        a(attributeSet);
    }
}
