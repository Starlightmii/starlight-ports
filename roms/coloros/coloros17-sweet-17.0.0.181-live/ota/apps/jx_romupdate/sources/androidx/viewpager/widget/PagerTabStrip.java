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
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.ob;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class PagerTabStrip extends PagerTitleStrip {
    public float A;
    public final int B;
    public final int o;
    public final int p;
    public final int q;
    public final int r;
    public final int s;
    public final Paint t;
    public final Rect u;
    public int v;
    public boolean w;
    public final int x;
    public boolean y;
    public float z;

    public PagerTabStrip(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint();
        this.t = paint;
        this.u = new Rect();
        this.v = 255;
        this.w = false;
        int i = this.l;
        this.o = i;
        paint.setColor(i);
        float f = context.getResources().getDisplayMetrics().density;
        this.p = (int) ((3.0f * f) + 0.5f);
        this.q = (int) ((6.0f * f) + 0.5f);
        int i2 = (int) (64.0f * f);
        this.s = (int) ((16.0f * f) + 0.5f);
        this.x = (int) ((1.0f * f) + 0.5f);
        this.r = (int) ((f * 32.0f) + 0.5f);
        this.B = ViewConfiguration.get(context).getScaledTouchSlop();
        setPadding(getPaddingLeft(), getPaddingTop(), getPaddingRight(), getPaddingBottom());
        int i3 = this.g;
        this.g = i3 >= i2 ? i3 : i2;
        requestLayout();
        setWillNotDraw(false);
        this.b.setFocusable(true);
        TextView textView = this.b;
        ob obVar = new ob(0);
        obVar.b = this;
        VarHandle.storeStoreFence();
        textView.setOnClickListener(obVar);
        this.d.setFocusable(true);
        TextView textView2 = this.d;
        ob obVar2 = new ob(1);
        obVar2.b = this;
        VarHandle.storeStoreFence();
        textView2.setOnClickListener(obVar2);
        if (getBackground() == null) {
            this.w = true;
        }
    }

    @Override // androidx.viewpager.widget.PagerTitleStrip
    public final int a() {
        return Math.max(super.a(), this.r);
    }

    @Override // androidx.viewpager.widget.PagerTitleStrip
    public final void d(int i, float f, boolean z) {
        int height = getHeight();
        TextView textView = this.c;
        int left = textView.getLeft();
        int i2 = this.s;
        int right = textView.getRight() + i2;
        int i3 = height - this.p;
        Rect rect = this.u;
        rect.set(left - i2, i3, right, height);
        super.d(i, f, z);
        this.v = (int) (Math.abs(f - 0.5f) * 2.0f * 255.0f);
        rect.union(textView.getLeft() - i2, i3, textView.getRight() + i2, height);
        invalidate(rect);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight();
        TextView textView = this.c;
        int left = textView.getLeft();
        int i = this.s;
        int i2 = left - i;
        int right = textView.getRight() + i;
        int i3 = height - this.p;
        int i4 = this.v << 24;
        int i5 = this.o;
        Paint paint = this.t;
        paint.setColor(i4 | (i5 & 16777215));
        float f = height;
        canvas.drawRect(i2, i3, right, f, paint);
        if (this.w) {
            paint.setColor((-16777216) | (i5 & 16777215));
            canvas.drawRect(getPaddingLeft(), height - this.x, getWidth() - getPaddingRight(), f, paint);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0 && this.y) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (action == 0) {
            this.z = x;
            this.A = y;
            this.y = false;
            return true;
        }
        if (action == 1) {
            TextView textView = this.c;
            int left = textView.getLeft();
            int i = this.s;
            if (x < left - i) {
                ViewPager viewPager = this.a;
                viewPager.getClass();
                viewPager.k(false);
                return true;
            }
            if (x > textView.getRight() + i) {
                ViewPager viewPager2 = this.a;
                viewPager2.getClass();
                viewPager2.k(false);
            }
        } else if (action == 2) {
            float fAbs = Math.abs(x - this.z);
            float f = this.B;
            if (fAbs > f || Math.abs(y - this.A) > f) {
                this.y = true;
                return true;
            }
        }
        return true;
    }

    @Override // android.view.View
    public final void setBackgroundColor(int i) {
        super.setBackgroundColor(i);
        this.w = (i & (-16777216)) == 0;
    }

    @Override // android.view.View
    public final void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        this.w = drawable == null;
    }

    @Override // android.view.View
    public final void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        this.w = i == 0;
    }

    @Override // android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        int i5 = this.q;
        if (i4 < i5) {
            i4 = i5;
        }
        super.setPadding(i, i2, i3, i4);
    }
}
