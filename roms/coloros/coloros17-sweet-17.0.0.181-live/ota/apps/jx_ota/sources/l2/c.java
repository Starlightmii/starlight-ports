package l2;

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
import androidx.core.view.e0;
import androidx.core.view.h0;
import androidx.core.view.t0;
import com.support.scrollbar.R$color;
import com.support.scrollbar.R$dimen;
import java.util.Locale;
import java.util.WeakHashMap;
import r.d;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int[] f11318k = {R.attr.state_pressed};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int[] f11319l = new int[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f11320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f11321b;
    public final Rect c;
    public Drawable d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ViewGroup f11322e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f11323f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b f11324g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f11325h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f11326i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f11327j;

    /* JADX WARN: Multi-variable type inference failed */
    public c(a aVar, int i9, int i10, StateListDrawable stateListDrawable) {
        this.f11327j = false;
        View cOUIScrollableView = aVar.getCOUIScrollableView();
        this.f11320a = cOUIScrollableView;
        cOUIScrollableView.setVerticalScrollBarEnabled(false);
        this.f11320a.setForceDarkAllowed(false);
        Context context = this.f11320a.getContext();
        this.f11327j = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1;
        float f3 = context.getResources().getDisplayMetrics().density;
        this.f11323f = this.f11320a.getContext().getResources().getDimensionPixelSize(R$dimen.coui_scrollbar_min_height);
        this.c = new Rect(0, 0, i9, i10);
        this.d = stateListDrawable;
        this.f11322e = (ViewGroup) aVar;
        ViewConfiguration.get(context);
        this.f11324g = new b(this.f11320a);
        this.f11325h = true;
    }

    public final void a(long j2) {
        View view = this.f11320a;
        WeakHashMap weakHashMap = t0.f1408a;
        e0.k(view);
        if (this.f11326i) {
            return;
        }
        b bVar = this.f11324g;
        if (bVar.f11317g == 0) {
            j2 = Math.max(750L, j2);
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis() + j2;
        bVar.f11316f = jCurrentAnimationTimeMillis;
        bVar.f11317g = 1;
        this.f11320a.removeCallbacks(bVar);
        this.f11320a.postDelayed(bVar, jCurrentAnimationTimeMillis - AnimationUtils.currentAnimationTimeMillis());
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0047  */
    /* JADX WARN: Code duplicated, block: B:23:0x006d  */
    /* JADX WARN: Code duplicated, block: B:25:? A[RETURN, SYNTHETIC] */
    public final void b(Canvas canvas) {
        boolean z10;
        if (!this.f11326i) {
            b bVar = this.f11324g;
            int i9 = bVar.f11317g;
            if (i9 == 0) {
                return;
            }
            if (i9 == 2) {
                z10 = true;
                if (bVar.c == null) {
                    bVar.c = new float[1];
                }
                float[] fArr = bVar.c;
                if (bVar.f11315e.timeToValues(fArr) == Interpolator.Result.FREEZE_END) {
                    bVar.f11317g = 0;
                } else {
                    this.d.setAlpha(Math.round(fArr[0]));
                }
            } else {
                this.d.setAlpha(255);
            }
            if (h(0)) {
                int scrollY = this.f11320a.getScrollY();
                int scrollX = this.f11320a.getScrollX();
                Drawable drawable = this.d;
                Rect rect = this.c;
                drawable.setBounds(rect.left + scrollX, rect.top + scrollY, rect.right + scrollX, rect.bottom + scrollY);
                this.d.draw(canvas);
            }
            if (z10) {
                this.f11320a.invalidate();
            }
        }
        this.d.setAlpha(255);
        z10 = false;
        if (h(0)) {
            int scrollY2 = this.f11320a.getScrollY();
            int scrollX2 = this.f11320a.getScrollX();
            Drawable drawable2 = this.d;
            Rect rect2 = this.c;
            drawable2.setBounds(rect2.left + scrollX2, rect2.top + scrollY2, rect2.right + scrollX2, rect2.bottom + scrollY2);
            this.d.draw(canvas);
        }
        if (z10) {
            this.f11320a.invalidate();
        }
    }

    public final void c() {
        a(((long) this.f11324g.f11313a) * 4);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002b  */
    /* JADX WARN: Code duplicated, block: B:16:0x002f  */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.view.ViewGroup, l2.a] */
    public final boolean d(MotionEvent motionEvent) {
        int iRound;
        int actionMasked = motionEvent.getActionMasked();
        float y6 = motionEvent.getY();
        if (actionMasked == 0) {
            b bVar = this.f11324g;
            if (bVar.f11317g == 0) {
                this.f11326i = false;
                return false;
            }
            if (!this.f11326i) {
                h(0);
                float x = motionEvent.getX();
                Rect rect = this.c;
                if (y6 >= rect.top && y6 <= rect.bottom && x >= rect.left && x <= rect.right) {
                    this.f11326i = true;
                    this.f11321b = y6;
                    ?? r1 = this.f11322e;
                    r1.superOnTouchEvent(motionEvent);
                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                    motionEventObtain.setAction(3);
                    r1.superOnTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                    this.d.setState(f11318k);
                    this.f11320a.invalidate();
                    h(0);
                    this.f11320a.removeCallbacks(bVar);
                }
            }
        } else if (actionMasked == 1) {
            if (this.f11326i) {
                this.d.setState(f11319l);
                this.f11320a.invalidate();
                this.f11326i = false;
                a(2000L);
            }
        } else if (actionMasked != 2) {
            if (actionMasked == 3) {
                if (this.f11326i) {
                    this.d.setState(f11319l);
                    this.f11320a.invalidate();
                    this.f11326i = false;
                    a(2000L);
                }
            }
        } else if (this.f11326i && (iRound = Math.round(y6 - this.f11321b)) != 0) {
            h(iRound);
            this.f11321b = y6;
        }
        if (!this.f11326i) {
            return false;
        }
        this.f11320a.invalidate();
        this.f11320a.getParent().requestDisallowInterceptTouchEvent(true);
        return true;
    }

    public final void e(int i9) {
        if (i9 == 0) {
            View view = this.f11320a;
            WeakHashMap weakHashMap = t0.f1408a;
            if (h0.b(view)) {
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
            Context context = this.f11320a.getContext();
            int i9 = R$color.coui_scrollbar_color;
            int iA = d.a(context, i9);
            Drawable stateDrawable = stateListDrawable.getStateDrawable(0);
            if (stateDrawable instanceof InsetDrawable) {
                Drawable drawable2 = ((InsetDrawable) stateDrawable).getDrawable();
                if (drawable2 instanceof GradientDrawable) {
                    ((GradientDrawable) drawable2).setColor(iA);
                }
            }
            int iA2 = d.a(this.f11320a.getContext(), i9);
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

    /* JADX WARN: Type inference failed for: r1v1, types: [android.view.ViewGroup, l2.a] */
    public final boolean h(int i9) {
        Rect rect = this.c;
        int iWidth = rect.width();
        boolean z10 = this.f11327j;
        int width = z10 ? iWidth : this.f11320a.getWidth();
        rect.right = width;
        rect.left = z10 ? 0 : width - iWidth;
        ?? r1 = this.f11322e;
        int iSuperComputeVerticalScrollRange = r1.superComputeVerticalScrollRange();
        if (iSuperComputeVerticalScrollRange <= 0) {
            return false;
        }
        int iSuperComputeVerticalScrollOffset = r1.superComputeVerticalScrollOffset();
        int iSuperComputeVerticalScrollExtent = r1.superComputeVerticalScrollExtent();
        int i10 = iSuperComputeVerticalScrollRange - iSuperComputeVerticalScrollExtent;
        if (i10 <= 0) {
            return false;
        }
        float f3 = i10;
        float f10 = (iSuperComputeVerticalScrollOffset * 1.0f) / f3;
        float f11 = (iSuperComputeVerticalScrollExtent * 1.0f) / iSuperComputeVerticalScrollRange;
        int height = this.f11320a.getHeight();
        boolean z11 = this.f11325h;
        int iMax = this.f11323f;
        if (z11) {
            iMax = Math.max(iMax, Math.round(f11 * height));
        }
        rect.bottom = rect.top + iMax;
        int i11 = height - iMax;
        float f12 = i11;
        int iRound = Math.round(f10 * f12);
        rect.offsetTo(rect.left, iRound);
        if (i9 == 0) {
            return true;
        }
        int i12 = iRound + i9;
        if (i12 <= i11) {
            i11 = i12 < 0 ? 0 : i12;
        }
        int iRound2 = Math.round(((i11 * 1.0f) / f12) * f3) - iSuperComputeVerticalScrollOffset;
        View view = this.f11320a;
        if (view instanceof AbsListView) {
            ((AbsListView) view).smoothScrollBy(iRound2, 0);
            return true;
        }
        view.scrollBy(0, iRound2);
        return true;
    }
}
