package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import com.opos.process.bridge.provider.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public class Placeholder extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f1226b;
    public int c;

    public Placeholder(Context context) {
        super(context);
        this.f1225a = -1;
        this.f1226b = null;
        this.c = 4;
        a(null);
    }

    public final void a(AttributeSet attributeSet) {
        super.setVisibility(this.c);
        this.f1225a = -1;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.ConstraintLayout_placeholder);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i9 = 0; i9 < indexCount; i9++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i9);
                if (index == R$styleable.ConstraintLayout_placeholder_content) {
                    this.f1225a = typedArrayObtainStyledAttributes.getResourceId(index, this.f1225a);
                } else if (index == R$styleable.ConstraintLayout_placeholder_placeholder_emptyVisibility) {
                    this.c = typedArrayObtainStyledAttributes.getInt(index, this.c);
                }
            }
        }
    }

    public View getContent() {
        return this.f1226b;
    }

    public int getEmptyVisibility() {
        return this.c;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (isInEditMode()) {
            canvas.drawRGB(BuildConfig.SDK_VER_CODE, BuildConfig.SDK_VER_CODE, BuildConfig.SDK_VER_CODE);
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

    public void setContentId(int i9) {
        View viewFindViewById;
        if (this.f1225a == i9) {
            return;
        }
        View view = this.f1226b;
        if (view != null) {
            view.setVisibility(0);
            ((e) this.f1226b.getLayoutParams()).isInPlaceholder = false;
            this.f1226b = null;
        }
        this.f1225a = i9;
        if (i9 == -1 || (viewFindViewById = ((View) getParent()).findViewById(i9)) == null) {
            return;
        }
        viewFindViewById.setVisibility(8);
    }

    public void setEmptyVisibility(int i9) {
        this.c = i9;
    }

    public Placeholder(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1225a = -1;
        this.f1226b = null;
        this.c = 4;
        a(attributeSet);
    }

    public Placeholder(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f1225a = -1;
        this.f1226b = null;
        this.c = 4;
        a(attributeSet);
    }
}
