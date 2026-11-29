package androidx.viewpager.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.TextView;
import p0.b;
import r.d;

/* JADX INFO: loaded from: classes.dex */
public class PagerTabStrip extends PagerTitleStrip {
    public final int A;
    public final Paint B;
    public final Rect C;
    public int D;
    public boolean E;
    public boolean F;
    public final int G;
    public boolean H;
    public float I;
    public float J;
    public final int K;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f2335v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f2336w;
    public final int x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f2337y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f2338z;

    public PagerTabStrip(Context context) {
        this(context, null);
    }

    @Override // androidx.viewpager.widget.PagerTitleStrip
    public final void c(int i9, float f3, boolean z10) {
        int height = getHeight();
        TextView textView = this.c;
        int left = textView.getLeft();
        int i10 = this.A;
        int right = textView.getRight() + i10;
        int i11 = height - this.f2336w;
        Rect rect = this.C;
        rect.set(left - i10, i11, right, height);
        super.c(i9, f3, z10);
        this.D = (int) (Math.abs(f3 - 0.5f) * 2.0f * 255.0f);
        rect.union(textView.getLeft() - i10, i11, textView.getRight() + i10, height);
        invalidate(rect);
    }

    public boolean getDrawFullUnderline() {
        return this.E;
    }

    @Override // androidx.viewpager.widget.PagerTitleStrip
    public int getMinHeight() {
        return Math.max(super.getMinHeight(), this.f2338z);
    }

    public int getTabIndicatorColor() {
        return this.f2335v;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight();
        TextView textView = this.c;
        int left = textView.getLeft();
        int i9 = this.A;
        int i10 = left - i9;
        int right = textView.getRight() + i9;
        int i11 = height - this.f2336w;
        Paint paint = this.B;
        paint.setColor((this.D << 24) | (this.f2335v & 16777215));
        float f3 = right;
        float f10 = height;
        canvas.drawRect(i10, i11, f3, f10, paint);
        if (this.E) {
            paint.setColor((this.f2335v & 16777215) | (-16777216));
            canvas.drawRect(getPaddingLeft(), height - this.G, getWidth() - getPaddingRight(), f10, paint);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0 && this.H) {
            return false;
        }
        float x = motionEvent.getX();
        float y6 = motionEvent.getY();
        if (action == 0) {
            this.I = x;
            this.J = y6;
            this.H = false;
        } else if (action == 1) {
            TextView textView = this.c;
            int left = textView.getLeft();
            int i9 = this.A;
            if (x < left - i9) {
                ViewPager viewPager = this.f2341a;
                viewPager.setCurrentItem(viewPager.getCurrentItem() - 1);
            } else if (x > textView.getRight() + i9) {
                ViewPager viewPager2 = this.f2341a;
                viewPager2.setCurrentItem(viewPager2.getCurrentItem() + 1);
            }
        } else if (action == 2) {
            float fAbs = Math.abs(x - this.I);
            float f3 = this.K;
            if (fAbs > f3 || Math.abs(y6 - this.J) > f3) {
                this.H = true;
            }
        }
        return true;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i9) {
        super.setBackgroundColor(i9);
        if (this.F) {
            return;
        }
        this.E = (i9 & (-16777216)) == 0;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        if (this.F) {
            return;
        }
        this.E = drawable == null;
    }

    @Override // android.view.View
    public void setBackgroundResource(int i9) {
        super.setBackgroundResource(i9);
        if (this.F) {
            return;
        }
        this.E = i9 == 0;
    }

    public void setDrawFullUnderline(boolean z10) {
        this.E = z10;
        this.F = true;
        invalidate();
    }

    @Override // android.view.View
    public final void setPadding(int i9, int i10, int i11, int i12) {
        int i13 = this.x;
        if (i12 < i13) {
            i12 = i13;
        }
        super.setPadding(i9, i10, i11, i12);
    }

    public void setTabIndicatorColor(int i9) {
        this.f2335v = i9;
        this.B.setColor(i9);
        invalidate();
    }

    public void setTabIndicatorColorResource(int i9) {
        setTabIndicatorColor(d.a(getContext(), i9));
    }

    @Override // androidx.viewpager.widget.PagerTitleStrip
    public void setTextSpacing(int i9) {
        int i10 = this.f2337y;
        if (i9 < i10) {
            i9 = i10;
        }
        super.setTextSpacing(i9);
    }

    public PagerTabStrip(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint();
        this.B = paint;
        this.C = new Rect();
        this.D = 255;
        this.E = false;
        this.F = false;
        int i9 = this.f2351s;
        this.f2335v = i9;
        paint.setColor(i9);
        float f3 = context.getResources().getDisplayMetrics().density;
        this.f2336w = (int) ((3.0f * f3) + 0.5f);
        this.x = (int) ((6.0f * f3) + 0.5f);
        this.f2337y = (int) (64.0f * f3);
        this.A = (int) ((16.0f * f3) + 0.5f);
        this.G = (int) ((1.0f * f3) + 0.5f);
        this.f2338z = (int) ((f3 * 32.0f) + 0.5f);
        this.K = ViewConfiguration.get(context).getScaledTouchSlop();
        setPadding(getPaddingLeft(), getPaddingTop(), getPaddingRight(), getPaddingBottom());
        setTextSpacing(getTextSpacing());
        setWillNotDraw(false);
        this.f2342b.setFocusable(true);
        this.f2342b.setOnClickListener(new b(this, 0));
        this.d.setFocusable(true);
        this.d.setOnClickListener(new b(this, 1));
        if (getBackground() == null) {
            this.E = true;
        }
    }
}
