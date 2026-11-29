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
import y.b;

/* JADX INFO: loaded from: classes.dex */
public class PagerTabStrip extends PagerTitleStrip {
    public final int A;
    public boolean B;
    public float C;
    public float D;
    public final int E;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f2216p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f2217q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f2218r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f2219s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f2220t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f2221u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Paint f2222v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Rect f2223w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f2224x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f2225y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f2226z;

    public PagerTabStrip(Context context) {
        this(context, null);
    }

    @Override // androidx.viewpager.widget.PagerTitleStrip
    public final void c(int i7, float f2, boolean z10) {
        int height = getHeight();
        TextView textView = this.f2231c;
        int left = textView.getLeft();
        int i10 = this.f2221u;
        int right = textView.getRight() + i10;
        int i11 = height - this.f2217q;
        Rect rect = this.f2223w;
        rect.set(left - i10, i11, right, height);
        super.c(i7, f2, z10);
        this.f2224x = (int) (Math.abs(f2 - 0.5f) * 2.0f * 255.0f);
        rect.union(textView.getLeft() - i10, i11, textView.getRight() + i10, height);
        invalidate(rect);
    }

    public boolean getDrawFullUnderline() {
        return this.f2225y;
    }

    @Override // androidx.viewpager.widget.PagerTitleStrip
    public int getMinHeight() {
        return Math.max(super.getMinHeight(), this.f2220t);
    }

    public int getTabIndicatorColor() {
        return this.f2216p;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight();
        TextView textView = this.f2231c;
        int left = textView.getLeft();
        int i7 = this.f2221u;
        int i10 = left - i7;
        int right = textView.getRight() + i7;
        int i11 = height - this.f2217q;
        Paint paint = this.f2222v;
        paint.setColor((this.f2224x << 24) | (this.f2216p & 16777215));
        float f2 = height;
        canvas.drawRect(i10, i11, right, f2, paint);
        if (this.f2225y) {
            paint.setColor((this.f2216p & 16777215) | (-16777216));
            canvas.drawRect(getPaddingLeft(), height - this.A, getWidth() - getPaddingRight(), f2, paint);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0 && this.B) {
            return false;
        }
        float x5 = motionEvent.getX();
        float y5 = motionEvent.getY();
        if (action == 0) {
            this.C = x5;
            this.D = y5;
            this.B = false;
            return true;
        }
        if (action == 1) {
            TextView textView = this.f2231c;
            int left = textView.getLeft();
            int i7 = this.f2221u;
            if (x5 < left - i7) {
                ViewPager viewPager = this.f2229a;
                viewPager.setCurrentItem(viewPager.getCurrentItem() - 1);
                return true;
            }
            if (x5 > textView.getRight() + i7) {
                ViewPager viewPager2 = this.f2229a;
                viewPager2.setCurrentItem(viewPager2.getCurrentItem() + 1);
            }
        } else if (action == 2) {
            float fAbs = Math.abs(x5 - this.C);
            float f2 = this.E;
            if (fAbs > f2 || Math.abs(y5 - this.D) > f2) {
                this.B = true;
                return true;
            }
        }
        return true;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i7) {
        super.setBackgroundColor(i7);
        if (this.f2226z) {
            return;
        }
        this.f2225y = (i7 & (-16777216)) == 0;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        if (this.f2226z) {
            return;
        }
        this.f2225y = drawable == null;
    }

    @Override // android.view.View
    public void setBackgroundResource(int i7) {
        super.setBackgroundResource(i7);
        if (this.f2226z) {
            return;
        }
        this.f2225y = i7 == 0;
    }

    public void setDrawFullUnderline(boolean z10) {
        this.f2225y = z10;
        this.f2226z = true;
        invalidate();
    }

    @Override // android.view.View
    public final void setPadding(int i7, int i10, int i11, int i12) {
        int i13 = this.f2218r;
        if (i12 < i13) {
            i12 = i13;
        }
        super.setPadding(i7, i10, i11, i12);
    }

    public void setTabIndicatorColor(int i7) {
        this.f2216p = i7;
        this.f2222v.setColor(i7);
        invalidate();
    }

    public void setTabIndicatorColorResource(int i7) {
        setTabIndicatorColor(b.a(getContext(), i7));
    }

    @Override // androidx.viewpager.widget.PagerTitleStrip
    public void setTextSpacing(int i7) {
        int i10 = this.f2219s;
        if (i7 < i10) {
            i7 = i10;
        }
        super.setTextSpacing(i7);
    }

    public PagerTabStrip(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint();
        this.f2222v = paint;
        this.f2223w = new Rect();
        this.f2224x = 255;
        this.f2225y = false;
        this.f2226z = false;
        int i7 = this.f2239m;
        this.f2216p = i7;
        paint.setColor(i7);
        float f2 = context.getResources().getDisplayMetrics().density;
        this.f2217q = (int) ((3.0f * f2) + 0.5f);
        this.f2218r = (int) ((6.0f * f2) + 0.5f);
        this.f2219s = (int) (64.0f * f2);
        this.f2221u = (int) ((16.0f * f2) + 0.5f);
        this.A = (int) ((1.0f * f2) + 0.5f);
        this.f2220t = (int) ((f2 * 32.0f) + 0.5f);
        this.E = ViewConfiguration.get(context).getScaledTouchSlop();
        setPadding(getPaddingLeft(), getPaddingTop(), getPaddingRight(), getPaddingBottom());
        setTextSpacing(getTextSpacing());
        setWillNotDraw(false);
        this.f2230b.setFocusable(true);
        this.f2230b.setOnClickListener(new e1.b(this, 0));
        this.d.setFocusable(true);
        this.d.setOnClickListener(new e1.b(this, 1));
        if (getBackground() == null) {
            this.f2225y = true;
        }
    }
}
