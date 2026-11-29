package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class Placeholder extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f1086b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1087c;

    public Placeholder(Context context) {
        super(context);
        this.f1085a = -1;
        this.f1086b = null;
        this.f1087c = 4;
        a(null);
    }

    public final void a(AttributeSet attributeSet) {
        super.setVisibility(this.f1087c);
        this.f1085a = -1;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.ConstraintLayout_placeholder);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i7 = 0; i7 < indexCount; i7++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i7);
                if (index == R$styleable.ConstraintLayout_placeholder_content) {
                    this.f1085a = typedArrayObtainStyledAttributes.getResourceId(index, this.f1085a);
                } else if (index == R$styleable.ConstraintLayout_placeholder_placeholder_emptyVisibility) {
                    this.f1087c = typedArrayObtainStyledAttributes.getInt(index, this.f1087c);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public View getContent() {
        return this.f1086b;
    }

    public int getEmptyVisibility() {
        return this.f1087c;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (isInEditMode()) {
            canvas.drawRGB(223, 223, 223);
            Paint paint = new Paint();
            paint.setARGB(255, 210, 210, 210);
            paint.setTextAlign(Paint.Align.CENTER);
            paint.setTypeface(Typeface.create(Typeface.DEFAULT, 0));
            Rect rect = new Rect();
            canvas.getClipBounds(rect);
            paint.setTextSize(rect.height());
            int iHeight = rect.height();
            int iWidth = rect.width();
            paint.setTextAlign(Paint.Align.LEFT);
            paint.getTextBounds("?", 0, 1, rect);
            canvas.drawText("?", ((iWidth / 2.0f) - (rect.width() / 2.0f)) - rect.left, ((rect.height() / 2.0f) + (iHeight / 2.0f)) - rect.bottom, paint);
        }
    }

    public void setContentId(int i7) {
        View viewFindViewById;
        if (this.f1085a == i7) {
            return;
        }
        View view = this.f1086b;
        if (view != null) {
            view.setVisibility(0);
            ((c) this.f1086b.getLayoutParams()).isInPlaceholder = false;
            this.f1086b = null;
        }
        this.f1085a = i7;
        if (i7 == -1 || (viewFindViewById = ((View) getParent()).findViewById(i7)) == null) {
            return;
        }
        viewFindViewById.setVisibility(8);
    }

    public void setEmptyVisibility(int i7) {
        this.f1087c = i7;
    }

    public Placeholder(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1085a = -1;
        this.f1086b = null;
        this.f1087c = 4;
        a(attributeSet);
    }

    public Placeholder(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f1085a = -1;
        this.f1086b = null;
        this.f1087c = 4;
        a(attributeSet);
    }
}
