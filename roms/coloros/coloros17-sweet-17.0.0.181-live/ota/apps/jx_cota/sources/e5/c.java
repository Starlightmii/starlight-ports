package e5;

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Interpolator;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.AbsListView;
import com.support.scrollbar.R$color;
import com.support.scrollbar.R$dimen;
import i0.o0;
import java.util.Locale;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int[] f5582k = {R.attr.state_pressed};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int[] f5583l = new int[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f5584a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f5585b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f5586c;
    public Drawable d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ViewGroup f5587e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f5588f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b f5589g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f5590h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f5591i = false;
    public final boolean j;

    /* JADX WARN: Multi-variable type inference failed */
    public c(a aVar, int i7, int i10, StateListDrawable stateListDrawable) {
        this.j = false;
        View cOUIScrollableView = aVar.getCOUIScrollableView();
        this.f5584a = cOUIScrollableView;
        cOUIScrollableView.setVerticalScrollBarEnabled(false);
        this.f5584a.setForceDarkAllowed(false);
        Context context = this.f5584a.getContext();
        this.j = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1;
        float f2 = context.getResources().getDisplayMetrics().density;
        this.f5588f = this.f5584a.getContext().getResources().getDimensionPixelSize(R$dimen.coui_scrollbar_min_height);
        this.f5586c = new Rect(0, 0, i7, i10);
        this.d = stateListDrawable;
        this.f5587e = (ViewGroup) aVar;
        ViewConfiguration.get(context);
        this.f5589g = new b(this.f5584a);
        this.f5590h = true;
    }

    public final void a(long j) {
        View view = this.f5584a;
        WeakHashMap weakHashMap = o0.f6329a;
        view.postInvalidateOnAnimation();
        if (this.f5591i) {
            return;
        }
        b bVar = this.f5589g;
        if (bVar.f5581g == 0) {
            j = Math.max(750L, j);
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis() + j;
        bVar.f5580f = jCurrentAnimationTimeMillis;
        bVar.f5581g = 1;
        this.f5584a.removeCallbacks(bVar);
        this.f5584a.postDelayed(bVar, jCurrentAnimationTimeMillis - AnimationUtils.currentAnimationTimeMillis());
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0047  */
    /* JADX WARN: Code duplicated, block: B:23:0x006d  */
    /* JADX WARN: Code duplicated, block: B:25:? A[RETURN, SYNTHETIC] */
    public final void b(Canvas canvas) {
        boolean z10;
        if (!this.f5591i) {
            b bVar = this.f5589g;
            int i7 = bVar.f5581g;
            if (i7 == 0) {
                return;
            }
            if (i7 == 2) {
                z10 = true;
                if (bVar.f5578c == null) {
                    bVar.f5578c = new float[1];
                }
                float[] fArr = bVar.f5578c;
                if (bVar.f5579e.timeToValues(fArr) == Interpolator.Result.FREEZE_END) {
                    bVar.f5581g = 0;
                } else {
                    this.d.setAlpha(Math.round(fArr[0]));
                }
            } else {
                this.d.setAlpha(255);
            }
            if (h(0)) {
                int scrollY = this.f5584a.getScrollY();
                int scrollX = this.f5584a.getScrollX();
                Drawable drawable = this.d;
                Rect rect = this.f5586c;
                drawable.setBounds(rect.left + scrollX, rect.top + scrollY, rect.right + scrollX, rect.bottom + scrollY);
                this.d.draw(canvas);
            }
            if (z10) {
                this.f5584a.invalidate();
            }
        }
        this.d.setAlpha(255);
        z10 = false;
        if (h(0)) {
            int scrollY2 = this.f5584a.getScrollY();
            int scrollX2 = this.f5584a.getScrollX();
            Drawable drawable2 = this.d;
            Rect rect2 = this.f5586c;
            drawable2.setBounds(rect2.left + scrollX2, rect2.top + scrollY2, rect2.right + scrollX2, rect2.bottom + scrollY2);
            this.d.draw(canvas);
        }
        if (z10) {
            this.f5584a.invalidate();
        }
    }

    public final void c() {
        a(((long) this.f5589g.f5576a) * 4);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002b  */
    /* JADX WARN: Code duplicated, block: B:16:0x002f  */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.view.ViewGroup, e5.a] */
    public final boolean d(MotionEvent motionEvent) {
        int iRound;
        int actionMasked = motionEvent.getActionMasked();
        float y5 = motionEvent.getY();
        if (actionMasked == 0) {
            b bVar = this.f5589g;
            if (bVar.f5581g == 0) {
                this.f5591i = false;
                return false;
            }
            if (!this.f5591i) {
                h(0);
                float x5 = motionEvent.getX();
                Rect rect = this.f5586c;
                if (y5 >= rect.top && y5 <= rect.bottom && x5 >= rect.left && x5 <= rect.right) {
                    this.f5591i = true;
                    this.f5585b = y5;
                    ?? r5 = this.f5587e;
                    r5.superOnTouchEvent(motionEvent);
                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                    motionEventObtain.setAction(3);
                    r5.superOnTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                    this.d.setState(f5582k);
                    this.f5584a.invalidate();
                    h(0);
                    this.f5584a.removeCallbacks(bVar);
                }
            }
        } else if (actionMasked == 1) {
            if (this.f5591i) {
                this.d.setState(f5583l);
                this.f5584a.invalidate();
                this.f5591i = false;
                a(2000L);
            }
        } else if (actionMasked != 2) {
            if (actionMasked == 3) {
                if (this.f5591i) {
                    this.d.setState(f5583l);
                    this.f5584a.invalidate();
                    this.f5591i = false;
                    a(2000L);
                }
            }
        } else if (this.f5591i && (iRound = Math.round(y5 - this.f5585b)) != 0) {
            h(iRound);
            this.f5585b = y5;
        }
        if (!this.f5591i) {
            return false;
        }
        this.f5584a.invalidate();
        this.f5584a.getParent().requestDisallowInterceptTouchEvent(true);
        return true;
    }

    public final void e(int i7) {
        if (i7 == 0) {
            View view = this.f5584a;
            WeakHashMap weakHashMap = o0.f6329a;
            if (view.isAttachedToWindow()) {
                c();
            }
        }
    }

    public final void f() {
        Drawable drawable = this.d;
        if (drawable instanceof StateListDrawable) {
            StateListDrawable stateListDrawable = (StateListDrawable) drawable;
            if (stateListDrawable.getStateCount() < 1) {
                return;
            }
            Context context = this.f5584a.getContext();
            int i7 = R$color.coui_scrollbar_color;
            int iA = y.b.a(context, i7);
            Drawable stateDrawable = stateListDrawable.getStateDrawable(0);
            if (stateDrawable instanceof InsetDrawable) {
                Drawable drawable2 = ((InsetDrawable) stateDrawable).getDrawable();
                if (drawable2 instanceof GradientDrawable) {
                    ((GradientDrawable) drawable2).setColor(iA);
                }
            }
            int iA2 = y.b.a(this.f5584a.getContext(), i7);
            Drawable stateDrawable2 = stateListDrawable.getStateDrawable(1);
            if (stateDrawable2 instanceof InsetDrawable) {
                Drawable drawable3 = ((InsetDrawable) stateDrawable2).getDrawable();
                if (drawable3 instanceof GradientDrawable) {
                    ((GradientDrawable) drawable3).setColor(iA2);
                }
            }
        }
    }

    public final void g(Drawable drawable) {
        if (drawable == null) {
            throw new IllegalArgumentException("setThumbDrawable must NOT be NULL");
        }
        this.d = drawable;
        h(0);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [android.view.ViewGroup, e5.a] */
    public final boolean h(int i7) {
        Rect rect = this.f5586c;
        int iWidth = rect.width();
        boolean z10 = this.j;
        int width = z10 ? iWidth : this.f5584a.getWidth();
        rect.right = width;
        rect.left = z10 ? 0 : width - iWidth;
        ?? r5 = this.f5587e;
        int iSuperComputeVerticalScrollRange = r5.superComputeVerticalScrollRange();
        if (iSuperComputeVerticalScrollRange > 0) {
            int iSuperComputeVerticalScrollOffset = r5.superComputeVerticalScrollOffset();
            int iSuperComputeVerticalScrollExtent = r5.superComputeVerticalScrollExtent();
            int i10 = iSuperComputeVerticalScrollRange - iSuperComputeVerticalScrollExtent;
            if (i10 > 0) {
                float f2 = i10;
                float f10 = (iSuperComputeVerticalScrollOffset * 1.0f) / f2;
                float f11 = (iSuperComputeVerticalScrollExtent * 1.0f) / iSuperComputeVerticalScrollRange;
                int height = this.f5584a.getHeight();
                boolean z11 = this.f5590h;
                int iMax = this.f5588f;
                if (z11) {
                    iMax = Math.max(iMax, Math.round(f11 * height));
                }
                rect.bottom = rect.top + iMax;
                int i11 = height - iMax;
                float f12 = i11;
                int iRound = Math.round(f10 * f12);
                rect.offsetTo(rect.left, iRound);
                if (i7 == 0) {
                    return true;
                }
                int i12 = iRound + i7;
                if (i12 <= i11) {
                    i11 = i12 < 0 ? 0 : i12;
                }
                int iRound2 = Math.round(((i11 * 1.0f) / f12) * f2) - iSuperComputeVerticalScrollOffset;
                View view = this.f5584a;
                if (view instanceof AbsListView) {
                    ((AbsListView) view).smoothScrollBy(iRound2, 0);
                    return true;
                }
                view.scrollBy(0, iRound2);
                return true;
            }
        }
        return false;
    }
}
