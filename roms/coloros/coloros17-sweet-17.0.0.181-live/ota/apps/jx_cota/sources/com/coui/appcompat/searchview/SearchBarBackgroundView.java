package com.coui.appcompat.searchview;

import android.R;
import android.animation.ArgbEvaluator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import b4.u;
import b4.y;
import com.oplus.view.material.OplusMaterialBaseParams;
import com.oplus.view.material.OplusMaterialCornerParams;
import com.support.appcompat.R$attr;
import com.support.toolbar.R$color;
import com.support.toolbar.R$dimen;
import com.support.toolbar.R$id;
import com.support.toolbar.R$style;
import i0.o0;
import java.util.WeakHashMap;
import z.n;

/* JADX INFO: loaded from: classes.dex */
public class SearchBarBackgroundView extends ViewGroup {
    public static final ArgbEvaluator W = new ArgbEvaluator();
    public final int A;
    public final int B;
    public final int C;
    public final int D;
    public int E;
    public boolean F;
    public int G;
    public float H;
    public boolean I;
    public l5.a J;
    public int K;
    public int L;
    public int M;
    public final u N;
    public int O;
    public int P;
    public int Q;
    public boolean R;
    public boolean S;
    public int T;
    public boolean U;
    public int V;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f3866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f3867b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RectF f3868c;
    public final Path d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f3869e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Rect f3870f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final k5.d f3871g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ColorDrawable f3872h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final RectF f3873i;
    public final RectF j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Rect f3874k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Rect f3875l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final f5.h f3876m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public OplusMaterialCornerParams f3877n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public OplusMaterialBaseParams f3878o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f3879p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final AppCompatEditText f3880q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public COUIHintAnimationLayout f3881r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public TextView f3882s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public ImageView f3883t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ImageView f3884u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ImageView f3885v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ImageView f3886w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f3887x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f3888y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f3889z;

    public SearchBarBackgroundView(Context context) {
        this(context, null);
    }

    public static int a(int i7, int i10, int i11) {
        return ((i10 - i11) / 2) + i7;
    }

    public static boolean d(View view, float f2, float f10) {
        if (view == null || view.getVisibility() == 8) {
            return false;
        }
        if (f2 < view.getTranslationX() + view.getLeft()) {
            return false;
        }
        if (f2 > view.getTranslationX() + view.getRight()) {
            return false;
        }
        if (f10 >= view.getTranslationY() + view.getTop()) {
            return f10 <= view.getTranslationY() + ((float) view.getBottom());
        }
        return false;
    }

    public static boolean h(View view) {
        if (view == null) {
            return false;
        }
        if (view instanceof ImageView) {
            return (((ImageView) view).getDrawable() == null || view.getVisibility() == 8) ? false : true;
        }
        return view.getVisibility() != 8;
    }

    public static void i(View view, boolean z10) {
        if (view != null) {
            view.setVisibility(z10 ? 0 : 8);
        }
    }

    private void setCornerRadius(float f2) {
        if (t2.d.k(getContext())) {
            if (this.f3877n == null) {
                this.f3877n = new OplusMaterialCornerParams(60.0f, 1.0f);
            }
            this.f3877n.setRadius(f2);
            u3.e.b(this, this.f3877n);
        }
    }

    public final ImageView b(Drawable drawable, boolean z10, boolean z11, int i7) {
        ImageView imageView = new ImageView(getContext());
        if (!z11) {
            imageView.setClickable(false);
            imageView.setFocusable(false);
        }
        if (z10 && z11) {
            t2.d.t(imageView, i7);
        }
        addView(imageView);
        return imageView;
    }

    public final boolean c(float f2, float f10) {
        return this.I ? this.f3868c.contains((int) f2, (int) f10) : this.f3873i.contains((int) f2, (int) f10);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (t2.d.k(getContext())) {
            Path path = this.d;
            if (!path.isEmpty()) {
                canvas.clipPath(path);
                super.dispatchDraw(canvas);
                return;
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        if (this.S) {
            this.J.f7001a.j(R.attr.state_hovered, false);
            return super.dispatchHoverEvent(motionEvent);
        }
        if (isEnabled() && motionEvent.getActionMasked() == 9) {
            this.J.f7001a.j(R.attr.state_hovered, true);
        }
        if (motionEvent.getActionMasked() == 10) {
            this.J.f7001a.j(R.attr.state_hovered, false);
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float x5 = motionEvent.getX();
        float y5 = motionEvent.getY();
        int actionMasked = motionEvent.getActionMasked();
        if (!isEnabled()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (actionMasked == 0) {
            this.U = (!c(x5, y5) || d(this.f3884u, x5, y5) || d(this.f3885v, x5, y5) || (this.f3879p == 1 && c(x5, y5) && d(this.f3882s, x5, y5))) ? false : true;
        }
        if (this.U) {
            requestDisallowInterceptTouchEvent(true);
            this.N.m(motionEvent);
            this.f3871g.b(motionEvent);
            if (actionMasked == 1 || actionMasked == 3) {
                this.U = false;
            }
        }
        if (actionMasked != 0 || c(x5, y5)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        boolean zE = e();
        RectF rectF = this.j;
        RectF rectF2 = this.f3873i;
        if (zE) {
            rectF.set(getWidth() - rectF2.width(), getHeight() - rectF2.height(), getWidth(), getHeight());
        } else {
            rectF.set(0.0f, 0.0f, rectF2.width(), rectF2.height());
        }
        k();
        if (this.R) {
            canvas.drawPath(this.d, this.f3867b);
        }
        super.draw(canvas);
    }

    public final boolean e() {
        WeakHashMap weakHashMap = o0.f6329a;
        return getLayoutDirection() == 1;
    }

    public final void f(int i7) {
        Rect rect = this.f3874k;
        int iA = a(rect.top, rect.height(), getSearchEditOrAnimationLayout().getMeasuredHeight());
        if (e()) {
            int left = h(this.f3883t) ? this.f3883t.getLeft() : rect.right;
            getSearchEditOrAnimationLayout().layout(left - i7, iA, left, getSearchEditOrAnimationLayout().getMeasuredHeight() + iA);
        } else {
            int right = h(this.f3883t) ? this.f3883t.getRight() : rect.left;
            getSearchEditOrAnimationLayout().layout(right, iA, i7 + right, getSearchEditOrAnimationLayout().getMeasuredHeight() + iA);
        }
    }

    public final int g(int i7) {
        int measuredWidth;
        if (h(this.f3884u)) {
            ImageView imageView = this.f3884u;
            imageView.measure(View.MeasureSpec.makeMeasureSpec(this.A, 1073741824), View.MeasureSpec.makeMeasureSpec(this.A, 1073741824));
            measuredWidth = i7 - imageView.getMeasuredWidth();
        } else {
            measuredWidth = i7;
        }
        if (h(this.f3885v)) {
            ImageView imageView2 = this.f3885v;
            imageView2.measure(View.MeasureSpec.makeMeasureSpec(this.A, 1073741824), View.MeasureSpec.makeMeasureSpec(this.A, 1073741824));
            measuredWidth -= imageView2.getMeasuredWidth();
        }
        if (h(this.f3886w)) {
            ImageView imageView3 = this.f3886w;
            imageView3.measure(View.MeasureSpec.makeMeasureSpec(this.A, 1073741824), View.MeasureSpec.makeMeasureSpec(this.A, 1073741824));
            measuredWidth -= imageView3.getMeasuredWidth();
        }
        return measuredWidth != i7 ? measuredWidth - this.f3888y : measuredWidth;
    }

    public int getCurrentBackgroundColor() {
        return this.K;
    }

    public COUIHintAnimationLayout getHintAnimationLayout() {
        if (this.f3881r == null) {
            this.f3881r = new COUIHintAnimationLayout(getContext());
            removeView(this.f3880q);
            this.f3881r.setSearchEditText(this.f3880q);
            addView(this.f3881r);
        }
        return this.f3881r;
    }

    public COUIHintAnimationLayout getHintLayoutMayBeNull() {
        return this.f3881r;
    }

    public ImageView getInnerPrimaryButton() {
        return this.f3884u;
    }

    public ImageView getInnerSecondaryButton() {
        return this.f3885v;
    }

    public ImageView getQuickDeleteButton() {
        return this.f3886w;
    }

    public View getSearchEditOrAnimationLayout() {
        COUIHintAnimationLayout cOUIHintAnimationLayout = this.f3881r;
        return cOUIHintAnimationLayout != null ? cOUIHintAnimationLayout : this.f3880q;
    }

    public EditText getSearchEditText() {
        return this.f3880q;
    }

    public ImageView getSearchIconView() {
        return this.f3883t;
    }

    public final void j(SearchBarBackgroundView searchBarBackgroundView, Rect rect) {
        if (t2.d.k(getContext())) {
            if (this.f3878o == null) {
                this.f3878o = new OplusMaterialBaseParams(0, (Rect) null);
            }
            this.f3878o.setInnerBounds(rect);
            u3.e.a(searchBarBackgroundView, this.f3878o);
        }
    }

    public final void k() {
        float fHeight;
        Path path = this.d;
        path.reset();
        boolean z10 = this.I;
        RectF rectF = this.f3869e;
        Rect rect = this.f3874k;
        if (z10) {
            RectF rectF2 = this.f3868c;
            rect.set((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
            rectF.set(rectF2);
            fHeight = rectF2.height();
        } else {
            RectF rectF3 = this.j;
            rect.set(Math.round(rectF3.left), Math.round(rectF3.top), Math.round(rectF3.right), Math.round(rectF3.bottom));
            rectF.set(rectF3.left, rectF3.top, rectF3.right, rectF3.bottom);
            fHeight = rectF3.height();
        }
        float f2 = fHeight / 2.0f;
        f5.h hVar = this.f3876m;
        if (hVar.f5680a == 1) {
            hVar.f5681b.addSmoothRoundRect(rectF, f2, f2, 1.0f, Path.Direction.CCW);
        } else {
            path.addRoundRect(rectF, f2, f2, Path.Direction.CW);
        }
        invalidateOutline();
        j(this, rect);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f3871g.setCallback(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        k5.d dVar = this.f3871g;
        dVar.setCallback(null);
        dVar.a();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Rect rect = this.f3875l;
        if (!rect.isEmpty()) {
            Paint paint = this.f3866a;
            paint.setColor(((Integer) W.evaluate(this.H, 0, Integer.valueOf(this.G))).intValue());
            canvas.drawRect(rect, paint);
        }
        k5.d dVar = this.f3871g;
        if (dVar.f6576e) {
            canvas.save();
            canvas.clipPath(this.d);
            dVar.draw(canvas);
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z10, int i7, Rect rect) {
        super.onFocusChanged(z10, i7, rect);
        if (z10) {
            this.J.f7001a.j(R.attr.state_focused, true);
        } else {
            this.J.f7001a.j(R.attr.state_focused, false);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        float x5 = motionEvent.getX();
        float y5 = motionEvent.getY();
        if ((this.f3879p == 1 && c(x5, y5) && d(this.f3882s, x5, y5)) || d(this.f3884u, x5, y5) || d(this.f3885v, x5, y5)) {
            return false;
        }
        if (this.T == 0 && c(x5, y5)) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i7, int i10, int i11, int i12) {
        int right;
        int iWidth;
        int i13;
        boolean zE = e();
        Rect rect = this.f3874k;
        if (zE) {
            rect.set(0, 0, Math.max(getMeasuredWidth(), getWidth()), getMeasuredHeight());
        } else {
            rect.set(0, 0, getMeasuredWidth(), getMeasuredHeight());
        }
        if (h(this.f3883t)) {
            int iA = a(rect.top, rect.height(), this.f3883t.getMeasuredHeight());
            if (e()) {
                int i14 = rect.right - this.B;
                ImageView imageView = this.f3883t;
                imageView.layout(i14 - imageView.getMeasuredWidth(), iA, i14, this.f3883t.getMeasuredHeight() + iA);
            } else {
                int i15 = rect.left + this.B;
                ImageView imageView2 = this.f3883t;
                imageView2.layout(i15, iA, imageView2.getMeasuredWidth() + i15, this.f3883t.getMeasuredHeight() + iA);
            }
        }
        int iA2 = a(rect.top, rect.height(), getSearchEditOrAnimationLayout().getMeasuredHeight());
        if (e()) {
            int left = h(this.f3883t) ? this.f3883t.getLeft() : rect.right;
            getSearchEditOrAnimationLayout().layout(left - getSearchEditOrAnimationLayout().getMeasuredWidth(), iA2, left, getSearchEditOrAnimationLayout().getMeasuredHeight() + iA2);
        } else {
            int right2 = h(this.f3883t) ? this.f3883t.getRight() : rect.left;
            getSearchEditOrAnimationLayout().layout(right2, iA2, getSearchEditOrAnimationLayout().getMeasuredWidth() + right2, getSearchEditOrAnimationLayout().getMeasuredHeight() + iA2);
        }
        if (e()) {
            right = getSearchEditOrAnimationLayout().getLeft() - this.f3887x;
            if (h(this.f3886w)) {
                int iA3 = a(rect.top, rect.height(), this.f3886w.getMeasuredHeight());
                ImageView imageView3 = this.f3886w;
                imageView3.layout(right - imageView3.getMeasuredWidth(), iA3, right, this.f3886w.getMeasuredHeight() + iA3);
                right -= this.f3886w.getMeasuredWidth();
            }
            if (h(this.f3884u)) {
                int iA4 = a(rect.top, rect.height(), this.f3884u.getMeasuredHeight());
                ImageView imageView4 = this.f3884u;
                imageView4.layout(right - imageView4.getMeasuredWidth(), iA4, right, this.f3884u.getMeasuredHeight() + iA4);
                right -= this.f3884u.getMeasuredWidth();
            }
            if (h(this.f3885v)) {
                int iA5 = a(rect.top, rect.height(), this.f3885v.getMeasuredHeight());
                ImageView imageView5 = this.f3885v;
                imageView5.layout(right - imageView5.getMeasuredWidth(), iA5, right, this.f3885v.getMeasuredHeight() + iA5);
                right -= this.f3885v.getMeasuredWidth();
            }
            if (right != getSearchEditOrAnimationLayout().getLeft()) {
                right -= this.f3888y;
            }
        } else {
            right = getSearchEditOrAnimationLayout().getRight() + this.f3887x;
            if (h(this.f3886w)) {
                int iA6 = a(rect.top, rect.height(), this.f3886w.getMeasuredHeight());
                ImageView imageView6 = this.f3886w;
                imageView6.layout(right, iA6, imageView6.getMeasuredWidth() + right, this.f3886w.getMeasuredHeight() + iA6);
                right += this.f3886w.getMeasuredWidth();
            }
            if (h(this.f3884u)) {
                int iA7 = a(rect.top, rect.height(), this.f3884u.getMeasuredHeight());
                ImageView imageView7 = this.f3884u;
                imageView7.layout(right, iA7, imageView7.getMeasuredWidth() + right, this.f3884u.getMeasuredHeight() + iA7);
                right += this.f3884u.getMeasuredWidth();
            }
            if (h(this.f3885v)) {
                int iA8 = a(rect.top, rect.height(), this.f3885v.getMeasuredHeight());
                ImageView imageView8 = this.f3885v;
                imageView8.layout(right, iA8, imageView8.getMeasuredWidth() + right, this.f3885v.getMeasuredHeight() + iA8);
                right = this.f3885v.getMeasuredWidth() + right;
            }
            if (right != getSearchEditOrAnimationLayout().getRight()) {
                right += this.f3888y;
            }
        }
        if (this.f3879p == 1) {
            int i16 = rect.top;
            int iHeight = rect.height();
            Rect rect2 = this.f3875l;
            int iA9 = a(i16, iHeight, rect2.height());
            int iHeight2 = rect2.height() + iA9;
            if (e()) {
                int iWidth2 = right - rect2.width();
                i13 = right - this.f3888y;
                iWidth = right;
                right = iWidth2;
            } else {
                iWidth = rect2.width() + right;
                i13 = this.f3888y + right;
            }
            int iWidth3 = rect2.width() + i13;
            rect2.set(right, iA9, iWidth, iHeight2);
            if (h(this.f3882s)) {
                int iA10 = a(rect.top, rect.height(), this.f3882s.getMeasuredHeight());
                if (e()) {
                    TextView textView = this.f3882s;
                    textView.layout(iWidth3 - textView.getMeasuredWidth(), iA10, iWidth3, this.f3882s.getMeasuredHeight() + iA10);
                } else {
                    TextView textView2 = this.f3882s;
                    textView2.layout(iWidth3, iA10, textView2.getMeasuredWidth() + iWidth3, this.f3882s.getMeasuredHeight() + iA10);
                }
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i7, int i10) {
        setMeasuredDimension(View.MeasureSpec.getSize(i7), View.MeasureSpec.getSize(i10));
        int size = View.MeasureSpec.getSize(i7);
        if (h(this.f3883t)) {
            ImageView imageView = this.f3883t;
            imageView.measure(View.MeasureSpec.makeMeasureSpec(this.A, 1073741824), View.MeasureSpec.makeMeasureSpec(this.A, 1073741824));
            int measuredWidth = size - imageView.getMeasuredWidth();
            size = measuredWidth != size ? measuredWidth - this.B : measuredWidth;
        }
        int i11 = this.f3879p;
        if (i11 == 0) {
            size = g(size);
        } else if (i11 == 1) {
            if (h(this.f3882s)) {
                size -= this.f3882s.getMeasuredWidth() + this.f3888y;
                if (this.f3879p == 1) {
                    int i12 = this.C;
                    int i13 = this.D;
                    Rect rect = this.f3875l;
                    if (rect != null) {
                        rect.set(0, 0, i12, i13);
                    }
                    size = (size - this.f3888y) - this.C;
                }
            }
            size = g(size);
        }
        int i14 = size - this.f3887x;
        int i15 = this.Q;
        if (i15 > 0) {
            i14 = i15;
        }
        View searchEditOrAnimationLayout = getSearchEditOrAnimationLayout();
        searchEditOrAnimationLayout.measure(View.MeasureSpec.makeMeasureSpec(i14, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f3889z, Integer.MIN_VALUE));
        searchEditOrAnimationLayout.getMeasuredWidth();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i7, int i10, int i11, int i12) {
        super.onSizeChanged(i7, i10, i11, i12);
        this.N.n(i7, i10);
        this.f3871g.setBounds(0, 0, i7, i10);
        setCornerRadius(getMeasuredHeight() / 2.0f);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public final void setBackgroundColorTransparent(boolean z10) {
        if (this.J == null) {
            l5.a aVar = new l5.a(getContext(), 1);
            this.J = aVar;
            aVar.f6964p = this.d;
        }
        l5.a aVar2 = this.J;
        Drawable[] drawableArr = {aVar2};
        if (!z10) {
            drawableArr = new Drawable[]{this.f3872h, aVar2};
        }
        setBackground(new l5.c(drawableArr));
    }

    public final void setBlurEffectEnable(boolean z10) {
        if (z10) {
            u3.e.c(this, u3.c.f9573b);
        } else {
            u3.e.c(this, u3.c.f9572a);
        }
        setSpotLightEnabled(isEnabled() && z10);
        setBackgroundColorTransparent(z10);
        setClipToOutline(!z10);
        setCornerRadius(getMeasuredHeight() / 2.0f);
    }

    public void setButtonDividerColor(int i7) {
        this.G = i7;
        invalidate();
    }

    public void setCurrentBackgroundColor(int i7) {
        this.K = i7;
        this.f3872h.setColor(i7);
        Paint paint = this.f3867b;
        paint.setColor(i7);
        this.V = paint.getAlpha();
        invalidate();
    }

    public void setDividerAlpha(float f2) {
        this.H = f2;
        invalidate();
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        if (getSearchIconView() != null) {
            getSearchIconView().setEnabled(z10);
        }
        if (getQuickDeleteButton() != null) {
            getQuickDeleteButton().setEnabled(z10);
        }
        if (getInnerPrimaryButton() != null) {
            getInnerPrimaryButton().setEnabled(z10);
        }
        if (getInnerSecondaryButton() != null) {
            getInnerSecondaryButton().setEnabled(z10);
        }
        this.f3871g.c(z10);
    }

    public void setIconExpandClip(boolean z10) {
        this.I = z10;
    }

    public void setInnerPrimaryButton(ImageView imageView) {
        this.f3884u = imageView;
    }

    public void setInnerSecondaryButton(ImageView imageView) {
        this.f3885v = imageView;
    }

    public void setNoMaterialInContent(boolean z10) {
        this.R = z10;
        invalidate();
    }

    public void setSearchAnimateType(int i7) {
        this.f3879p = i7;
    }

    public void setSpotLightEnabled(boolean z10) {
        this.f3871g.c(z10);
    }

    public void setState(int i7) {
        this.T = i7;
    }

    public final void setStrokeEffectEnable(boolean z10) {
        if (z10) {
            u3.e.d(this, u3.j.f9613b);
        } else {
            u3.e.d(this, u3.j.f9612a);
        }
    }

    public void setTouchAnimationEnable(boolean z10) {
        u uVar = this.N;
        uVar.p(z10);
        uVar.r(z10);
        uVar.q(z10);
    }

    public void setTouchAnimationReset(boolean z10) {
        this.N.o(z10);
    }

    public SearchBarBackgroundView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SearchBarBackgroundView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7, 0);
        this.f3866a = new Paint(1);
        Paint paint = new Paint(1);
        this.f3867b = paint;
        this.f3868c = new RectF();
        Path path = new Path();
        this.d = path;
        this.f3869e = new RectF();
        this.f3870f = new Rect();
        k5.d dVar = new k5.d();
        this.f3871g = dVar;
        Context context2 = getContext();
        int i10 = R$attr.couiColorBar;
        ColorDrawable colorDrawable = new ColorDrawable(x1.j.d(context2, i10));
        this.f3872h = colorDrawable;
        this.f3873i = new RectF();
        this.j = new RectF();
        this.f3874k = new Rect();
        this.f3875l = new Rect();
        this.f3877n = null;
        this.f3878o = null;
        this.f3879p = 0;
        this.E = -1;
        this.F = false;
        this.H = 0.0f;
        this.I = false;
        this.O = -1;
        this.P = -1;
        this.Q = -1;
        this.R = false;
        this.T = 0;
        this.U = false;
        this.f3887x = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_edittext_end_gap);
        this.f3888y = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_non_instant_search_inner_gap);
        this.f3889z = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_normal_background_height);
        this.A = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_inner_search_icon_size);
        this.B = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_inner_search_icon_start_gap);
        this.C = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_functional_button_divider_width);
        this.D = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_functional_button_divider_height);
        AppCompatEditText appCompatEditText = new AppCompatEditText(new ContextThemeWrapper(getContext(), R$style.Widget_COUI_EditText_SearchViewStyle), null);
        this.f3880q = appCompatEditText;
        appCompatEditText.setVerticalScrollBarEnabled(false);
        this.f3880q.setMaxLines(1);
        this.f3880q.setInputType(1);
        this.f3880q.setEllipsize(TextUtils.TruncateAt.END);
        this.f3880q.setImeOptions(3);
        this.f3880q.setId(R$id.search_src_text);
        this.f3880q.setImportantForAccessibility(2);
        this.f3880q.setImportantForAutofill(2);
        this.f3880q.addTextChangedListener(new com.google.android.material.textfield.a(3, this));
        addView(this.f3880q);
        setWillNotDraw(false);
        setOutlineProvider(new com.coui.appcompat.progressbar.j(this, 1));
        setClipToOutline(!t2.d.k(getContext()));
        v5.f.m(this);
        if (u3.f.d()) {
            this.K = x1.j.e(getContext(), i10, 0);
        } else {
            Resources resources = getContext().getResources();
            int i11 = R$color.coui_search_view_selector_color_normal;
            Resources.Theme theme = getContext().getTheme();
            ThreadLocal threadLocal = n.f10869a;
            this.K = z.i.a(resources, i11, theme);
        }
        colorDrawable.setColor(this.K);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(this.K);
        this.V = paint.getAlpha();
        this.N = new u(getContext(), this);
        setTouchAnimationEnable(true);
        u uVar = this.N;
        y yVar = new y();
        yVar.f2620c = 2000.0f;
        yVar.f2619b = 0.25f;
        yVar.f2618a = 64 | 32;
        uVar.i(yVar);
        dVar.e(context, k5.b.f6545b);
        setFocusable(true);
        setClickable(true);
        this.f3876m = new f5.h(path);
    }
}
