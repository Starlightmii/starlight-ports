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
    public final Paint f1200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f1201b;
    public final Paint c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1202e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f1203f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Rect f1204g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1205h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1206i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1207j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f1208p;

    public MockView(Context context) {
        super(context);
        this.f1200a = new Paint();
        this.f1201b = new Paint();
        this.c = new Paint();
        this.d = true;
        this.f1202e = true;
        this.f1203f = null;
        this.f1204g = new Rect();
        this.f1205h = Color.argb(255, 0, 0, 0);
        this.f1206i = Color.argb(255, 200, 200, 200);
        this.f1207j = Color.argb(255, 50, 50, 50);
        this.f1208p = 4;
        a(context, null);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.MockView);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i9 = 0; i9 < indexCount; i9++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i9);
                if (index == R$styleable.MockView_mock_label) {
                    this.f1203f = typedArrayObtainStyledAttributes.getString(index);
                } else if (index == R$styleable.MockView_mock_showDiagonals) {
                    this.d = typedArrayObtainStyledAttributes.getBoolean(index, this.d);
                } else if (index == R$styleable.MockView_mock_diagonalsColor) {
                    this.f1205h = typedArrayObtainStyledAttributes.getColor(index, this.f1205h);
                } else if (index == R$styleable.MockView_mock_labelBackgroundColor) {
                    this.f1207j = typedArrayObtainStyledAttributes.getColor(index, this.f1207j);
                } else if (index == R$styleable.MockView_mock_labelColor) {
                    this.f1206i = typedArrayObtainStyledAttributes.getColor(index, this.f1206i);
                } else if (index == R$styleable.MockView_mock_showLabel) {
                    this.f1202e = typedArrayObtainStyledAttributes.getBoolean(index, this.f1202e);
                }
            }
        }
        if (this.f1203f == null) {
            try {
                this.f1203f = context.getResources().getResourceEntryName(getId());
            } catch (Exception unused) {
            }
        }
        int i10 = this.f1205h;
        Paint paint = this.f1200a;
        paint.setColor(i10);
        paint.setAntiAlias(true);
        int i11 = this.f1206i;
        Paint paint2 = this.f1201b;
        paint2.setColor(i11);
        paint2.setAntiAlias(true);
        this.c.setColor(this.f1207j);
        this.f1208p = Math.round((getResources().getDisplayMetrics().xdpi / 160.0f) * this.f1208p);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.d) {
            width--;
            height--;
            float f3 = width;
            float f10 = height;
            canvas.drawLine(0.0f, 0.0f, f3, f10, this.f1200a);
            canvas.drawLine(0.0f, f10, f3, 0.0f, this.f1200a);
            canvas.drawLine(0.0f, 0.0f, f3, 0.0f, this.f1200a);
            canvas.drawLine(f3, 0.0f, f3, f10, this.f1200a);
            canvas.drawLine(f3, f10, 0.0f, f10, this.f1200a);
            canvas.drawLine(0.0f, f10, 0.0f, 0.0f, this.f1200a);
        }
        String str = this.f1203f;
        if (str == null || !this.f1202e) {
            return;
        }
        int length = str.length();
        Paint paint = this.f1201b;
        Rect rect = this.f1204g;
        paint.getTextBounds(str, 0, length, rect);
        float fWidth = (width - rect.width()) / 2.0f;
        float fHeight = ((height - rect.height()) / 2.0f) + rect.height();
        rect.offset((int) fWidth, (int) fHeight);
        int i9 = rect.left;
        int i10 = this.f1208p;
        rect.set(i9 - i10, rect.top - i10, rect.right + i10, rect.bottom + i10);
        canvas.drawRect(rect, this.c);
        canvas.drawText(this.f1203f, fWidth, fHeight, paint);
    }

    public MockView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1200a = new Paint();
        this.f1201b = new Paint();
        this.c = new Paint();
        this.d = true;
        this.f1202e = true;
        this.f1203f = null;
        this.f1204g = new Rect();
        this.f1205h = Color.argb(255, 0, 0, 0);
        this.f1206i = Color.argb(255, 200, 200, 200);
        this.f1207j = Color.argb(255, 50, 50, 50);
        this.f1208p = 4;
        a(context, attributeSet);
    }

    public MockView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f1200a = new Paint();
        this.f1201b = new Paint();
        this.c = new Paint();
        this.d = true;
        this.f1202e = true;
        this.f1203f = null;
        this.f1204g = new Rect();
        this.f1205h = Color.argb(255, 0, 0, 0);
        this.f1206i = Color.argb(255, 200, 200, 200);
        this.f1207j = Color.argb(255, 50, 50, 50);
        this.f1208p = 4;
        a(context, attributeSet);
    }
}
