package com.coui.appcompat.searchview;

import android.R;
import android.animation.ArgbEvaluator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.core.view.f0;
import androidx.core.view.h0;
import androidx.core.view.t0;
import com.coui.appcompat.COUIMaterialBlurEffect$BlurEffectType;
import com.coui.appcompat.COUIMaterialStrokeEffect$StrokeEffectType;
import com.coui.appcompat.shadowedge.IShadowEdgeEffect$EdgeStyle;
import com.coui.appcompat.shadowedge.IShadowEdgeEffect$ShadowStyle;
import com.coui.appcompat.spotlight.COUISpotLightEffect$SpotLightType;
import com.coui.appcompat.toolbar.ToolbarMaterialEffectResolver;
import com.oplus.graphics.OplusPathAdapter;
import com.oplus.view.material.OplusMaterialBaseParams;
import com.oplus.view.material.OplusMaterialCornerParams;
import com.oplus.view.material.OplusMaterialUtil;
import com.support.appcompat.R$attr;
import com.support.toolbar.R$color;
import com.support.toolbar.R$dimen;
import com.support.toolbar.R$id;
import com.support.toolbar.R$style;
import j1.p;
import java.util.WeakHashMap;
import t.m;

/* JADX INFO: loaded from: classes.dex */
public class SearchBarBackgroundView extends ViewGroup {

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final ArgbEvaluator f4662o0 = new ArgbEvaluator();
    public ImageView A;
    public ImageView B;
    public final int C;
    public final int D;
    public final int E;
    public final int F;
    public final int G;
    public final int H;
    public final int I;
    public int J;
    public boolean K;
    public int L;
    public float M;
    public boolean N;
    public boolean O;
    public s2.a P;
    public int Q;
    public int R;
    public int S;
    public final p T;
    public ColorStateList U;
    public int V;
    public int W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f4663a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f4664a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RectF f4665b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f4666b0;
    public final Path c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f4667c0;
    public final RectF d;
    public boolean d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Rect f4668e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public boolean f4669e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final r2.d f4670f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f4671f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ColorDrawable f4672g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f4673g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final RectF f4674h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public o2.a f4675h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final RectF f4676i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public int f4677i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Rect f4678j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f4679j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public int f4680k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public boolean f4681l0;
    public COUIMaterialStrokeEffect$StrokeEffectType m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final COUISpotLightEffect$SpotLightType f4682n0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Rect f4683p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final androidx.appcompat.app.i f4684r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public OplusMaterialCornerParams f4685s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public OplusMaterialBaseParams f4686t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f4687u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final AppCompatEditText f4688v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public COUIHintAnimationLayout f4689w;
    public TextView x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ImageView f4690y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public ImageView f4691z;

    public SearchBarBackgroundView(Context context) {
        this(context, null);
    }

    public static int a(int i9, int i10, int i11) {
        return ((i10 - i11) / 2) + i9;
    }

    public static boolean d(View view, float f3, float f10) {
        if (view == null || view.getVisibility() == 8) {
            return false;
        }
        if (f3 < view.getTranslationX() + view.getLeft()) {
            return false;
        }
        if (f3 > view.getTranslationX() + view.getRight()) {
            return false;
        }
        if (f10 >= view.getTranslationY() + view.getTop()) {
            return f10 <= view.getTranslationY() + ((float) view.getBottom());
        }
        return false;
    }

    public static boolean k(View view) {
        if (view == null) {
            return false;
        }
        if (view instanceof ImageView) {
            return (((ImageView) view).getDrawable() == null || view.getVisibility() == 8) ? false : true;
        }
        return view.getVisibility() != 8;
    }

    private void setCornerRadius(float f3) {
        if (this.f4669e0) {
            if (this.f4685s == null) {
                this.f4685s = new OplusMaterialCornerParams(60.0f, 1.0f);
            }
            this.f4685s.setRadius(f3);
            if (this.f4666b0) {
                return;
            }
            com.coui.appcompat.e.e(this, this.f4685s);
        }
    }

    public final ImageView b(Drawable drawable, boolean z10, boolean z11, int i9) {
        ImageView imageView = new ImageView(getContext());
        if (!z11) {
            imageView.setClickable(false);
            imageView.setFocusable(false);
        }
        if (z10 && z11) {
            v6.a.c0(imageView, i9);
        }
        addView(imageView);
        return imageView;
    }

    public final boolean c(float f3, float f10) {
        return this.N ? this.f4665b.contains((int) f3, (int) f10) : this.f4674h.contains((int) f3, (int) f10);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.f4669e0) {
            Path path = this.c;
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
        if (this.f4679j0) {
            this.P.f12967a.k(R.attr.state_hovered, false);
            return super.dispatchHoverEvent(motionEvent);
        }
        if (isEnabled() && motionEvent.getActionMasked() == 9) {
            this.P.f12967a.k(R.attr.state_hovered, true);
        }
        if (motionEvent.getActionMasked() == 10) {
            this.P.f12967a.k(R.attr.state_hovered, false);
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y6 = motionEvent.getY();
        int actionMasked = motionEvent.getActionMasked();
        if (!isEnabled()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (actionMasked == 0) {
            this.f4681l0 = (!c(x, y6) || d(this.f4691z, x, y6) || d(this.A, x, y6) || (this.f4687u == 1 && c(x, y6) && d(this.x, x, y6))) ? false : true;
        }
        if (this.f4681l0) {
            requestDisallowInterceptTouchEvent(true);
            this.T.k(motionEvent);
            this.f4670f.b(motionEvent);
            if (actionMasked == 1 || actionMasked == 3) {
                this.f4681l0 = false;
            }
        }
        if (actionMasked != 0 || c(x, y6)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        float fHeight;
        String message;
        String message2;
        boolean zE = e();
        RectF rectF = this.f4676i;
        RectF rectF2 = this.f4674h;
        if (zE) {
            rectF.set(getWidth() - rectF2.width(), getHeight() - rectF2.height(), getWidth(), getHeight());
        } else {
            rectF.set(0.0f, 0.0f, rectF2.width(), rectF2.height());
        }
        Path path = this.c;
        path.reset();
        boolean z10 = this.N;
        RectF rectF3 = this.d;
        Rect rect = this.f4678j;
        if (z10) {
            RectF rectF4 = this.f4665b;
            rect.set((int) rectF4.left, (int) rectF4.top, (int) rectF4.right, (int) rectF4.bottom);
            rectF3.set(rectF4);
            fHeight = rectF4.height();
        } else {
            rect.set(Math.round(rectF.left), Math.round(rectF.top), Math.round(rectF.right), Math.round(rectF.bottom));
            rectF3.set(rectF.left, rectF.top, rectF.right, rectF.bottom);
            fHeight = rectF.height();
        }
        float f3 = fHeight / 2.0f;
        androidx.appcompat.app.i iVar = this.f4684r;
        if (iVar.f476a == 1) {
            ((OplusPathAdapter) iVar.f477b).addSmoothRoundRect(rectF3, f3, f3, 1.0f, Path.Direction.CCW);
        } else {
            path.addRoundRect(rectF3, f3, f3, Path.Direction.CW);
        }
        invalidateOutline();
        if (this.f4669e0) {
            if (this.f4686t == null) {
                this.f4686t = new OplusMaterialBaseParams(0, (Rect) null);
            }
            this.f4686t.setInnerBounds(rect);
            if (!this.f4666b0) {
                OplusMaterialBaseParams oplusMaterialBaseParams = this.f4686t;
                boolean z11 = com.coui.appcompat.e.f3513a;
                boolean zE2 = com.coui.appcompat.j.e();
                boolean z12 = com.coui.appcompat.e.f3513a;
                if (zE2) {
                    try {
                        OplusMaterialUtil.setBaseParams(this, oplusMaterialBaseParams);
                    } catch (NoClassDefFoundError e3) {
                        if (z12 && (message2 = e3.getMessage()) != null) {
                            Log.e("COUIMaterialEffect", message2);
                        }
                    } catch (NoSuchMethodError e10) {
                        if (z12 && (message = e10.getMessage()) != null) {
                            Log.e("COUIMaterialEffect", message);
                        }
                    }
                } else if (z12) {
                    Log.w("COUIMaterialEffect", "Material version check failed!");
                }
            }
        }
        super.draw(canvas);
    }

    public final boolean e() {
        WeakHashMap weakHashMap = t0.f1408a;
        return f0.d(this) == 1;
    }

    public final void f() {
        int right;
        int iWidth;
        int i9;
        boolean zE = e();
        Rect rect = this.f4678j;
        if (zE) {
            rect.set(0, 0, Math.max(getMeasuredWidth(), getWidth()), getMeasuredHeight());
        } else {
            rect.set(0, 0, getMeasuredWidth(), getMeasuredHeight());
        }
        if (k(this.f4690y)) {
            int iA = a(rect.top, rect.height(), this.f4690y.getMeasuredHeight());
            if (e()) {
                int i10 = rect.right - this.G;
                ImageView imageView = this.f4690y;
                imageView.layout(i10 - imageView.getMeasuredWidth(), iA, i10, this.f4690y.getMeasuredHeight() + iA);
            } else {
                int i11 = rect.left + this.G;
                ImageView imageView2 = this.f4690y;
                imageView2.layout(i11, iA, imageView2.getMeasuredWidth() + i11, this.f4690y.getMeasuredHeight() + iA);
            }
        }
        int iA2 = a(rect.top, rect.height(), getSearchEditOrAnimationLayout().getMeasuredHeight());
        if (e()) {
            int left = k(this.f4690y) ? this.f4690y.getLeft() : rect.right;
            getSearchEditOrAnimationLayout().layout(left - getSearchEditOrAnimationLayout().getMeasuredWidth(), iA2, left, getSearchEditOrAnimationLayout().getMeasuredHeight() + iA2);
        } else {
            int right2 = k(this.f4690y) ? this.f4690y.getRight() : rect.left;
            getSearchEditOrAnimationLayout().layout(right2, iA2, getSearchEditOrAnimationLayout().getMeasuredWidth() + right2, getSearchEditOrAnimationLayout().getMeasuredHeight() + iA2);
        }
        if (e()) {
            right = getSearchEditOrAnimationLayout().getLeft() - this.C;
            if (k(this.B)) {
                int iA3 = a(rect.top, rect.height(), this.B.getMeasuredHeight());
                ImageView imageView3 = this.B;
                imageView3.layout(right - imageView3.getMeasuredWidth(), iA3, right, this.B.getMeasuredHeight() + iA3);
                right -= this.B.getMeasuredWidth();
            }
            if (k(this.f4691z)) {
                int iA4 = a(rect.top, rect.height(), this.f4691z.getMeasuredHeight());
                ImageView imageView4 = this.f4691z;
                imageView4.layout(right - imageView4.getMeasuredWidth(), iA4, right, this.f4691z.getMeasuredHeight() + iA4);
                right -= this.f4691z.getMeasuredWidth();
            }
            if (k(this.A)) {
                int iA5 = a(rect.top, rect.height(), this.A.getMeasuredHeight());
                ImageView imageView5 = this.A;
                imageView5.layout(right - imageView5.getMeasuredWidth(), iA5, right, this.A.getMeasuredHeight() + iA5);
                right -= this.A.getMeasuredWidth();
            }
            if (right != getSearchEditOrAnimationLayout().getLeft()) {
                right -= this.D;
            }
        } else {
            right = getSearchEditOrAnimationLayout().getRight() + this.C;
            if (k(this.B)) {
                int iA6 = a(rect.top, rect.height(), this.B.getMeasuredHeight());
                ImageView imageView6 = this.B;
                imageView6.layout(right, iA6, imageView6.getMeasuredWidth() + right, this.B.getMeasuredHeight() + iA6);
                right += this.B.getMeasuredWidth();
            }
            if (k(this.f4691z)) {
                int iA7 = a(rect.top, rect.height(), this.f4691z.getMeasuredHeight());
                ImageView imageView7 = this.f4691z;
                imageView7.layout(right, iA7, imageView7.getMeasuredWidth() + right, this.f4691z.getMeasuredHeight() + iA7);
                right += this.f4691z.getMeasuredWidth();
            }
            if (k(this.A)) {
                int iA8 = a(rect.top, rect.height(), this.A.getMeasuredHeight());
                ImageView imageView8 = this.A;
                imageView8.layout(right, iA8, imageView8.getMeasuredWidth() + right, this.A.getMeasuredHeight() + iA8);
                right = this.A.getMeasuredWidth() + right;
            }
            if (right != getSearchEditOrAnimationLayout().getRight()) {
                right += this.D;
            }
        }
        if (this.f4687u == 1) {
            int i12 = rect.top;
            int iHeight = rect.height();
            Rect rect2 = this.f4683p;
            int iA9 = a(i12, iHeight, rect2.height());
            int iHeight2 = rect2.height() + iA9;
            if (e()) {
                int iWidth2 = right - rect2.width();
                i9 = right - this.D;
                iWidth = right;
                right = iWidth2;
            } else {
                iWidth = rect2.width() + right;
                i9 = this.D + right;
            }
            int iWidth3 = rect2.width() + i9;
            rect2.set(right, iA9, iWidth, iHeight2);
            if (k(this.x)) {
                int iA10 = a(rect.top, rect.height(), this.x.getMeasuredHeight());
                if (e()) {
                    TextView textView = this.x;
                    textView.layout(iWidth3 - textView.getMeasuredWidth(), iA10, iWidth3, this.x.getMeasuredHeight() + iA10);
                } else {
                    TextView textView2 = this.x;
                    textView2.layout(iWidth3, iA10, textView2.getMeasuredWidth() + iWidth3, this.x.getMeasuredHeight() + iA10);
                }
            }
        }
    }

    public final void g(int i9) {
        Rect rect = this.f4678j;
        int iA = a(rect.top, rect.height(), getSearchEditOrAnimationLayout().getMeasuredHeight());
        if (e()) {
            int left = k(this.f4690y) ? this.f4690y.getLeft() : rect.right;
            getSearchEditOrAnimationLayout().layout(left - i9, iA, left, getSearchEditOrAnimationLayout().getMeasuredHeight() + iA);
        } else {
            int right = k(this.f4690y) ? this.f4690y.getRight() : rect.left;
            getSearchEditOrAnimationLayout().layout(right, iA, i9 + right, getSearchEditOrAnimationLayout().getMeasuredHeight() + iA);
        }
    }

    public int getCurrentBackgroundColor() {
        return this.Q;
    }

    public COUIHintAnimationLayout getHintAnimationLayout() {
        if (this.f4689w == null) {
            this.f4689w = new COUIHintAnimationLayout(getContext());
            removeView(this.f4688v);
            this.f4689w.setSearchEditText(this.f4688v);
            addView(this.f4689w);
            ColorStateList colorStateList = this.U;
            if (colorStateList != null) {
                this.f4689w.setHintTextColor(colorStateList);
            }
        }
        return this.f4689w;
    }

    public COUIHintAnimationLayout getHintLayoutMayBeNull() {
        return this.f4689w;
    }

    public ImageView getInnerPrimaryButton() {
        return this.f4691z;
    }

    public ImageView getInnerSecondaryButton() {
        return this.A;
    }

    public ImageView getQuickDeleteButton() {
        return this.B;
    }

    public View getSearchEditOrAnimationLayout() {
        COUIHintAnimationLayout cOUIHintAnimationLayout = this.f4689w;
        return cOUIHintAnimationLayout != null ? cOUIHintAnimationLayout : this.f4688v;
    }

    public EditText getSearchEditText() {
        return this.f4688v;
    }

    public ImageView getSearchIconView() {
        return this.f4690y;
    }

    public final int h(int i9) {
        int measuredWidth;
        int i10;
        if (k(this.f4691z)) {
            ImageView imageView = this.f4691z;
            imageView.measure(View.MeasureSpec.makeMeasureSpec(this.F, 1073741824), View.MeasureSpec.makeMeasureSpec(this.F, 1073741824));
            measuredWidth = i9 - imageView.getMeasuredWidth();
        } else {
            measuredWidth = i9;
        }
        if (k(this.A)) {
            ImageView imageView2 = this.A;
            imageView2.measure(View.MeasureSpec.makeMeasureSpec(this.F, 1073741824), View.MeasureSpec.makeMeasureSpec(this.F, 1073741824));
            measuredWidth -= imageView2.getMeasuredWidth();
        }
        if (k(this.B)) {
            ImageView imageView3 = this.B;
            imageView3.measure(View.MeasureSpec.makeMeasureSpec(this.F, 1073741824), View.MeasureSpec.makeMeasureSpec(this.F, 1073741824));
            measuredWidth -= imageView3.getMeasuredWidth();
        }
        if (measuredWidth != i9) {
            i10 = this.D;
        } else {
            if (this.f4687u != 1 || !k(this.x)) {
                return measuredWidth;
            }
            i10 = this.D;
        }
        return measuredWidth - i10;
    }

    public final void i(int i9) {
        if (k(this.f4690y)) {
            ImageView imageView = this.f4690y;
            imageView.measure(View.MeasureSpec.makeMeasureSpec(this.F, 1073741824), View.MeasureSpec.makeMeasureSpec(this.F, 1073741824));
            int measuredWidth = i9 - imageView.getMeasuredWidth();
            i9 = measuredWidth != i9 ? measuredWidth - this.G : measuredWidth;
        }
        int i10 = this.f4687u;
        if (i10 == 0) {
            i9 = h(i9);
        } else if (i10 == 1) {
            if (k(this.x)) {
                i9 -= this.x.getMeasuredWidth() + this.D;
                if (this.f4687u == 1) {
                    int i11 = this.H;
                    int i12 = this.I;
                    Rect rect = this.f4683p;
                    if (rect != null) {
                        rect.set(0, 0, i11, i12);
                    }
                    i9 = (i9 - this.D) - this.H;
                }
            }
            i9 = h(i9);
        }
        int i13 = i9 - this.C;
        int i14 = this.f4664a0;
        if (i14 > 0) {
            i13 = i14;
        }
        View searchEditOrAnimationLayout = getSearchEditOrAnimationLayout();
        searchEditOrAnimationLayout.measure(View.MeasureSpec.makeMeasureSpec(i13, 1073741824), View.MeasureSpec.makeMeasureSpec(this.E, Integer.MIN_VALUE));
        searchEditOrAnimationLayout.getMeasuredWidth();
    }

    public final void j() {
        if (!this.f4666b0) {
            if (this.f4669e0) {
                com.coui.appcompat.e.h(this, ToolbarMaterialEffectResolver.getBlurEffectType(this.f4677i0));
            } else {
                com.coui.appcompat.e.h(this, COUIMaterialBlurEffect$BlurEffectType.TYPE_NO_EFFECT);
            }
            if (this.f4671f0) {
                com.coui.appcompat.e.i(this, ToolbarMaterialEffectResolver.getCapsuleStrokeEffectType(this.f4677i0));
            } else {
                com.coui.appcompat.e.i(this, COUIMaterialStrokeEffect$StrokeEffectType.TYPE_NO_EFFECT);
            }
            setBackgroundColorTransparent(this.f4669e0);
            setClipToOutline(!this.f4669e0);
            setCornerRadius(getMeasuredHeight() / 2.0f);
            return;
        }
        com.coui.appcompat.e.h(this, COUIMaterialBlurEffect$BlurEffectType.TYPE_NO_EFFECT);
        com.coui.appcompat.e.i(this, COUIMaterialStrokeEffect$StrokeEffectType.TYPE_NO_EFFECT);
        this.f4672g.setColor(this.f4667c0);
        setBackgroundColorTransparent(false);
        setClipToOutline(true);
        setCornerRadius(getMeasuredHeight() / 2.0f);
        if (com.coui.appcompat.g.f() && this.f4671f0) {
            if (this.f4675h0 == null) {
                o2.a aVar = new o2.a();
                this.f4675h0 = aVar;
                aVar.setCallback(this);
                o2.a aVar2 = this.f4675h0;
                aVar2.d(true);
                aVar2.m(true);
                aVar2.e(IShadowEdgeEffect$EdgeStyle.EDGE_STYLE_0);
                aVar2.n(IShadowEdgeEffect$ShadowStyle.SHADOW_STYLE_0);
                aVar2.b();
                aVar2.o(1.0f);
                aVar2.h(this.d0 || a8.e.F(getContext()));
                this.f4675h0.l(BlendMode.SRC_OVER);
            }
            if (this.f4675h0 != null) {
                COUIMaterialStrokeEffect$StrokeEffectType cOUIMaterialStrokeEffect$StrokeEffectType = this.m0;
                if (cOUIMaterialStrokeEffect$StrokeEffectType == null) {
                    this.m0 = ToolbarMaterialEffectResolver.getCapsuleStrokeEffectTypeInWindow(this.f4677i0);
                } else {
                    this.m0 = cOUIMaterialStrokeEffect$StrokeEffectType;
                }
                Context context = getContext();
                if (this.f4675h0 != null && context != null) {
                    com.coui.appcompat.h hVarC = com.coui.appcompat.e.c(context, this.m0);
                    this.f4675h0.i(hVarC.f3623b);
                    this.f4675h0.k(hVarC.a(context));
                    this.f4675h0.j();
                    this.f4675h0.f(hVarC.d, hVarC.f3624e);
                    this.f4675h0.g(hVarC.f3625f);
                    this.f4675h0.c(true);
                }
            }
        } else {
            o2.a aVar3 = this.f4675h0;
            if (aVar3 != null) {
                aVar3.setCallback(null);
                this.f4675h0 = null;
            }
        }
        invalidate();
    }

    public final void l(ImageView imageView, boolean z10) {
        if (imageView == null) {
            return;
        }
        int i9 = z10 ? 0 : 8;
        if (imageView.getVisibility() == i9) {
            return;
        }
        imageView.setVisibility(i9);
        if ((this.N || this.O) && imageView == this.B) {
            WeakHashMap weakHashMap = t0.f1408a;
            if (!h0.c(this) || getMeasuredWidth() <= 0) {
                return;
            }
            i(getMeasuredWidth());
            f();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f4670f.setCallback(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        r2.d dVar = this.f4670f;
        dVar.setCallback(null);
        dVar.a();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        o2.a aVar;
        super.onDraw(canvas);
        Rect rect = this.f4683p;
        if (!rect.isEmpty()) {
            Paint paint = this.f4663a;
            paint.setColor(((Integer) f4662o0.evaluate(this.M, 0, Integer.valueOf(this.L))).intValue());
            canvas.drawRect(rect, paint);
        }
        r2.d dVar = this.f4670f;
        boolean z10 = dVar.f12736e;
        Path path = this.c;
        if (z10) {
            canvas.save();
            canvas.clipPath(path);
            dVar.draw(canvas);
            canvas.restore();
        }
        if (this.f4666b0 && (aVar = this.f4675h0) != null && aVar.d) {
            RectF rectF = this.N ? this.f4665b : this.f4676i;
            float fWidth = rectF.width();
            float fHeight = rectF.height();
            if (fWidth <= 0.0f || fHeight <= 0.0f || path.isEmpty()) {
                return;
            }
            this.f4675h0.setBounds(Math.round(rectF.left), Math.round(rectF.top), Math.round(rectF.left + fWidth), Math.round(rectF.top + fHeight));
            this.f4675h0.a(fHeight / 2.0f);
            this.f4675h0.draw(canvas);
        }
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z10, int i9, Rect rect) {
        super.onFocusChanged(z10, i9, rect);
        if (z10) {
            this.P.f12967a.k(R.attr.state_focused, true);
        } else {
            this.P.f12967a.k(R.attr.state_focused, false);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y6 = motionEvent.getY();
        if ((this.f4687u == 1 && c(x, y6) && d(this.x, x, y6)) || d(this.f4691z, x, y6) || d(this.A, x, y6)) {
            return false;
        }
        if (this.f4680k0 == 0 && c(x, y6)) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i9, int i10, int i11, int i12) {
        f();
    }

    @Override // android.view.View
    public final void onMeasure(int i9, int i10) {
        setMeasuredDimension(View.MeasureSpec.getSize(i9), View.MeasureSpec.getSize(i10));
        i(View.MeasureSpec.getSize(i9));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i9, int i10, int i11, int i12) {
        super.onSizeChanged(i9, i10, i11, i12);
        this.T.m(i9, i10);
        this.f4670f.setBounds(0, 0, i9, i10);
        setCornerRadius(getMeasuredHeight() / 2.0f);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public final void setBackgroundColorTransparent(boolean z10) {
        if (this.P == null) {
            s2.a aVar = new s2.a(getContext(), 1);
            this.P = aVar;
            aVar.f12933v = this.c;
        }
        s2.a aVar2 = this.P;
        Drawable[] drawableArr = {aVar2};
        if (!z10) {
            drawableArr = new Drawable[]{this.f4672g, aVar2};
        }
        setBackground(new s2.c(drawableArr));
    }

    public final void setBlurEffectEnable(boolean z10) {
        this.f4669e0 = z10;
        j();
    }

    public void setButtonDividerColor(int i9) {
        this.L = i9;
        invalidate();
    }

    public void setCurrentBackgroundColor(int i9) {
        this.Q = i9;
        this.f4672g.setColor(i9);
        invalidate();
    }

    public void setDividerAlpha(float f3) {
        this.M = f3;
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
        AppCompatEditText appCompatEditText = this.f4688v;
        if (appCompatEditText != null) {
            appCompatEditText.setEnabled(z10);
        }
        COUIHintAnimationLayout cOUIHintAnimationLayout = this.f4689w;
        if (cOUIHintAnimationLayout != null) {
            cOUIHintAnimationLayout.setEnabled(z10);
        }
        setSpotLightEnabled(this.f4673g0);
    }

    public void setIconExpandClip(boolean z10) {
        this.N = z10;
    }

    public void setInnerPrimaryButton(ImageView imageView) {
        this.f4691z = imageView;
    }

    public void setInnerSecondaryButton(ImageView imageView) {
        this.A = imageView;
    }

    public final void setMaterialEffectType(int i9) {
        if (this.f4677i0 == i9) {
            return;
        }
        this.f4677i0 = i9;
        setCurrentBackgroundColor(ToolbarMaterialEffectResolver.getToolbarBackgroundColor(getContext(), this.f4677i0));
        j();
    }

    public void setSearchAnimateType(int i9) {
        this.f4687u = i9;
    }

    public void setSpotLightEnabled(boolean z10) {
        this.f4673g0 = z10;
        boolean z11 = z10 && isEnabled();
        r2.d dVar = this.f4670f;
        dVar.f12736e = z11;
        if (z11) {
            return;
        }
        dVar.a();
    }

    public void setState(int i9) {
        this.f4680k0 = i9;
    }

    public final void setStrokeEffectEnable(boolean z10) {
        this.f4671f0 = z10;
        j();
    }

    public void setToolbarFadeAnimating(boolean z10) {
        this.O = z10;
    }

    public void setTouchAnimationEnable(boolean z10) {
        p pVar = this.T;
        pVar.p(z10);
        pVar.s(z10);
        pVar.q(z10);
    }

    public void setTouchAnimationReset(boolean z10) {
        this.T.o(z10);
    }

    public SearchBarBackgroundView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SearchBarBackgroundView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9, 0);
        this.f4663a = new Paint(1);
        this.f4665b = new RectF();
        Path path = new Path();
        this.c = path;
        this.d = new RectF();
        this.f4668e = new Rect();
        r2.d dVar = new r2.d();
        this.f4670f = dVar;
        ColorDrawable colorDrawable = new ColorDrawable(a8.e.v(R$attr.couiColorBar, getContext()));
        this.f4672g = colorDrawable;
        this.f4674h = new RectF();
        this.f4676i = new RectF();
        this.f4678j = new Rect();
        this.f4683p = new Rect();
        this.f4685s = null;
        this.f4686t = null;
        this.f4687u = 0;
        this.J = -1;
        this.K = false;
        this.M = 0.0f;
        this.N = false;
        this.O = false;
        this.V = -1;
        this.W = -1;
        this.f4664a0 = -1;
        this.f4666b0 = false;
        this.f4667c0 = 0;
        this.f4669e0 = false;
        this.f4671f0 = false;
        this.f4673g0 = false;
        this.f4677i0 = 0;
        this.f4680k0 = 0;
        this.f4681l0 = false;
        this.m0 = null;
        this.f4682n0 = null;
        this.C = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_edittext_end_gap);
        this.D = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_non_instant_search_inner_gap);
        this.E = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_normal_background_height);
        this.F = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_inner_search_icon_size);
        this.G = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_inner_search_icon_start_gap);
        this.H = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_functional_button_divider_width);
        this.I = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_functional_button_divider_height);
        AppCompatEditText appCompatEditText = new AppCompatEditText(new ContextThemeWrapper(getContext(), R$style.Widget_COUI_EditText_SearchViewStyle), null);
        this.f4688v = appCompatEditText;
        appCompatEditText.setVerticalScrollBarEnabled(false);
        this.f4688v.setMaxLines(1);
        this.f4688v.setInputType(1);
        this.f4688v.setEllipsize(TextUtils.TruncateAt.END);
        this.f4688v.setImeOptions(3);
        this.f4688v.setId(R$id.search_src_text);
        this.f4688v.setImportantForAccessibility(2);
        this.f4688v.setImportantForAutofill(2);
        this.f4688v.addTextChangedListener(new a2.h(this, 8));
        addView(this.f4688v);
        setWillNotDraw(false);
        setOutlineProvider(new c2.a(this, 5));
        setClipToOutline(!this.f4669e0);
        b3.d.j(this);
        if (com.coui.appcompat.g.f()) {
            this.Q = ToolbarMaterialEffectResolver.getToolbarBackgroundColor(context, this.f4677i0);
        } else {
            Resources resources = getContext().getResources();
            int i10 = R$color.coui_search_view_selector_color_normal;
            Resources.Theme theme = getContext().getTheme();
            ThreadLocal threadLocal = m.f13107a;
            this.Q = t.i.a(resources, i10, theme);
        }
        colorDrawable.setColor(this.Q);
        this.T = new p(getContext(), this);
        setTouchAnimationEnable(true);
        this.T.h(new c2.e());
        COUISpotLightEffect$SpotLightType cOUISpotLightEffect$SpotLightType = this.f4682n0;
        if (cOUISpotLightEffect$SpotLightType == null) {
            this.f4682n0 = COUISpotLightEffect$SpotLightType.TYPE_OPAQUE_MEDIUM_2;
        } else {
            this.f4682n0 = cOUISpotLightEffect$SpotLightType;
        }
        dVar.e(context, this.f4682n0);
        setFocusable(true);
        setClickable(true);
        this.f4684r = new androidx.appcompat.app.i(path);
    }
}
