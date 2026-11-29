package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public class MockView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f1030a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f1031b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f1032c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1033e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f1034f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Rect f1035g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1036h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1037i;
    public int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f1038k;

    public MockView(Context context) {
        super(context);
        this.f1030a = new Paint();
        this.f1031b = new Paint();
        this.f1032c = new Paint();
        this.d = true;
        this.f1033e = true;
        this.f1034f = null;
        this.f1035g = new Rect();
        this.f1036h = Color.argb(255, 0, 0, 0);
        this.f1037i = Color.argb(255, 200, 200, 200);
        this.j = Color.argb(255, 50, 50, 50);
        this.f1038k = 4;
        a(context, null);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.MockView);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i7 = 0; i7 < indexCount; i7++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i7);
                if (index == R$styleable.MockView_mock_label) {
                    this.f1034f = typedArrayObtainStyledAttributes.getString(index);
                } else if (index == R$styleable.MockView_mock_showDiagonals) {
                    this.d = typedArrayObtainStyledAttributes.getBoolean(index, this.d);
                } else if (index == R$styleable.MockView_mock_diagonalsColor) {
                    this.f1036h = typedArrayObtainStyledAttributes.getColor(index, this.f1036h);
                } else if (index == R$styleable.MockView_mock_labelBackgroundColor) {
                    this.j = typedArrayObtainStyledAttributes.getColor(index, this.j);
                } else if (index == R$styleable.MockView_mock_labelColor) {
                    this.f1037i = typedArrayObtainStyledAttributes.getColor(index, this.f1037i);
                } else if (index == R$styleable.MockView_mock_showLabel) {
                    this.f1033e = typedArrayObtainStyledAttributes.getBoolean(index, this.f1033e);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        if (this.f1034f == null) {
            try {
                this.f1034f = context.getResources().getResourceEntryName(getId());
            } catch (Exception unused) {
            }
        }
        int i10 = this.f1036h;
        Paint paint = this.f1030a;
        paint.setColor(i10);
        paint.setAntiAlias(true);
        int i11 = this.f1037i;
        Paint paint2 = this.f1031b;
        paint2.setColor(i11);
        paint2.setAntiAlias(true);
        this.f1032c.setColor(this.j);
        this.f1038k = Math.round((getResources().getDisplayMetrics().xdpi / 160.0f) * this.f1038k);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.d) {
            width--;
            height--;
            float f2 = width;
            float f10 = height;
            canvas2 = canvas;
            canvas2.drawLine(0.0f, 0.0f, f2, f10, this.f1030a);
            canvas2.drawLine(0.0f, f10, f2, 0.0f, this.f1030a);
            canvas2.drawLine(0.0f, 0.0f, f2, 0.0f, this.f1030a);
            canvas2.drawLine(f2, 0.0f, f2, f10, this.f1030a);
            canvas2.drawLine(f2, f10, 0.0f, f10, this.f1030a);
            canvas2.drawLine(0.0f, f10, 0.0f, 0.0f, this.f1030a);
        } else {
            canvas2 = canvas;
        }
        String str = this.f1034f;
        if (str == null || !this.f1033e) {
            return;
        }
        int length = str.length();
        Paint paint = this.f1031b;
        Rect rect = this.f1035g;
        paint.getTextBounds(str, 0, length, rect);
        float fWidth = (width - rect.width()) / 2.0f;
        float fHeight = ((height - rect.height()) / 2.0f) + rect.height();
        rect.offset((int) fWidth, (int) fHeight);
        int i7 = rect.left;
        int i10 = this.f1038k;
        rect.set(i7 - i10, rect.top - i10, rect.right + i10, rect.bottom + i10);
        canvas2.drawRect(rect, this.f1032c);
        canvas2.drawText(this.f1034f, fWidth, fHeight, paint);
    }

    public MockView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1030a = new Paint();
        this.f1031b = new Paint();
        this.f1032c = new Paint();
        this.d = true;
        this.f1033e = true;
        this.f1034f = null;
        this.f1035g = new Rect();
        this.f1036h = Color.argb(255, 0, 0, 0);
        this.f1037i = Color.argb(255, 200, 200, 200);
        this.j = Color.argb(255, 50, 50, 50);
        this.f1038k = 4;
        a(context, attributeSet);
    }

    public MockView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f1030a = new Paint();
        this.f1031b = new Paint();
        this.f1032c = new Paint();
        this.d = true;
        this.f1033e = true;
        this.f1034f = null;
        this.f1035g = new Rect();
        this.f1036h = Color.argb(255, 0, 0, 0);
        this.f1037i = Color.argb(255, 200, 200, 200);
        this.j = Color.argb(255, 50, 50, 50);
        this.f1038k = 4;
        a(context, attributeSet);
    }
}
