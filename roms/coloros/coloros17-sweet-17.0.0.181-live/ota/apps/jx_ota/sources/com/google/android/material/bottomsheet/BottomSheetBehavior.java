package com.google.android.material.bottomsheet;

import a0.c;
import a2.d;
import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.appcompat.app.i;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.e0;
import androidx.core.view.h0;
import androidx.core.view.k0;
import androidx.core.view.t0;
import androidx.customview.view.AbsSavedState;
import androidx.customview.widget.g;
import androidx.view.e;
import androidx.view.f;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$string;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.ViewUtils;
import g4.j;
import i6.h;
import i6.m;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.WeakHashMap;
import p.b;

/* JADX INFO: loaded from: classes.dex */
public class BottomSheetBehavior<V extends View> extends b {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final int f5358b0 = R$style.Widget_Design_BottomSheet_Modal;
    public final int A;
    public int B;
    public int C;
    public final float D;
    public int E;
    public final float F;
    public boolean G;
    public boolean H;
    public final boolean I;
    public int J;
    public g K;
    public boolean L;
    public int M;
    public boolean N;
    public int O;
    public int P;
    public int Q;
    public WeakReference R;
    public WeakReference S;
    public final ArrayList T;
    public VelocityTracker U;
    public int V;
    public int W;
    public boolean X;
    public HashMap Y;
    public int Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5359a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final r5.b f5360a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f5361b;
    public final float c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f5362e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5363f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f5364g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final h f5365h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ColorStateList f5366i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f5367j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f5368k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5369l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f5370m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f5371n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f5372o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f5373p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f5374q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f5375r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f5376s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f5377t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f5378u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f5379v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final m f5380w;
    public boolean x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final j f5381y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final ValueAnimator f5382z;

    public BottomSheetBehavior() {
        this.f5359a = 0;
        this.f5361b = true;
        this.f5367j = -1;
        this.f5368k = -1;
        this.f5381y = new j(this);
        this.D = 0.5f;
        this.F = -1.0f;
        this.I = true;
        this.J = 4;
        this.T = new ArrayList();
        this.Z = -1;
        this.f5360a0 = new r5.b(this);
    }

    public static View d(View view) {
        WeakHashMap weakHashMap = t0.f1408a;
        if (k0.p(view)) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View viewD = d(viewGroup.getChildAt(i9));
            if (viewD != null) {
                return viewD;
            }
        }
        return null;
    }

    public static int e(int i9, int i10, int i11, int i12) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i9, i10, i12);
        if (i11 == -1) {
            return childMeasureSpec;
        }
        int mode = View.MeasureSpec.getMode(childMeasureSpec);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        if (mode == 1073741824) {
            return View.MeasureSpec.makeMeasureSpec(Math.min(size, i11), 1073741824);
        }
        if (size != 0) {
            i11 = Math.min(size, i11);
        }
        return View.MeasureSpec.makeMeasureSpec(i11, Integer.MIN_VALUE);
    }

    public final void a() {
        int iB = b();
        if (this.f5361b) {
            this.E = Math.max(this.Q - iB, this.B);
        } else {
            this.E = this.Q - iB;
        }
    }

    public final int b() {
        int iMin;
        int i9;
        int i10;
        if (this.f5362e) {
            iMin = Math.min(Math.max(this.f5363f, this.Q - ((this.P * 9) / 16)), this.O);
            i9 = this.f5378u;
        } else {
            if (!this.f5370m && !this.f5371n && (i10 = this.f5369l) > 0) {
                return Math.max(this.d, i10 + this.f5364g);
            }
            iMin = this.d;
            i9 = this.f5378u;
        }
        return iMin + i9;
    }

    public final void c(int i9) {
        if (((View) this.R.get()) != null) {
            ArrayList arrayList = this.T;
            if (arrayList.isEmpty()) {
                return;
            }
            int i10 = this.E;
            if (i9 <= i10 && i10 != f()) {
                f();
            }
            if (arrayList.size() <= 0) {
                return;
            }
            e.y(arrayList.get(0));
            throw null;
        }
    }

    public final int f() {
        if (this.f5361b) {
            return this.B;
        }
        return Math.max(this.A, this.f5374q ? 0 : this.f5379v);
    }

    public final int g(int i9) {
        if (i9 == 3) {
            return f();
        }
        if (i9 == 4) {
            return this.E;
        }
        if (i9 == 5) {
            return this.Q;
        }
        if (i9 == 6) {
            return this.C;
        }
        throw new IllegalArgumentException(e.f(i9, "Invalid state to get top offset: "));
    }

    public final void h(int i9) {
        if (i9 == -1) {
            if (this.f5362e) {
                return;
            } else {
                this.f5362e = true;
            }
        } else {
            if (!this.f5362e && this.d == i9) {
                return;
            }
            this.f5362e = false;
            this.d = Math.max(0, i9);
        }
        p();
    }

    public final void i(int i9) {
        if (i9 == 1 || i9 == 2) {
            throw new IllegalArgumentException(e.p(new StringBuilder("STATE_"), i9 == 1 ? "DRAGGING" : "SETTLING", " should not be set externally."));
        }
        if (!this.G && i9 == 5) {
            Log.w("BottomSheetBehavior", "Cannot set state: " + i9);
            return;
        }
        int i10 = (i9 == 6 && this.f5361b && g(i9) <= this.B) ? 3 : i9;
        WeakReference weakReference = this.R;
        if (weakReference == null || weakReference.get() == null) {
            j(i9);
            return;
        }
        View view = (View) this.R.get();
        f fVar = new f(this, view, i10);
        ViewParent parent = view.getParent();
        if (parent != null && parent.isLayoutRequested()) {
            WeakHashMap weakHashMap = t0.f1408a;
            if (h0.b(view)) {
                view.post(fVar);
                return;
            }
        }
        fVar.run();
    }

    public final void j(int i9) {
        if (this.J == i9) {
            return;
        }
        this.J = i9;
        if (i9 != 4 && i9 != 3 && i9 != 6) {
            boolean z10 = this.G;
        }
        WeakReference weakReference = this.R;
        if (weakReference == null || ((View) weakReference.get()) == null) {
            return;
        }
        if (i9 == 3) {
            o(true);
        } else if (i9 == 6 || i9 == 5 || i9 == 4) {
            o(false);
        }
        n(i9);
        ArrayList arrayList = this.T;
        if (arrayList.size() <= 0) {
            m();
        } else {
            arrayList.get(0).getClass();
            throw new ClassCastException();
        }
    }

    public final boolean k(View view, float f3) {
        if (this.H) {
            return true;
        }
        if (view.getTop() < this.E) {
            return false;
        }
        return Math.abs(((f3 * 0.1f) + ((float) view.getTop())) - ((float) this.E)) / ((float) b()) > 0.5f;
    }

    public final void l(View view, int i9, boolean z10) {
        int iG = g(i9);
        g gVar = this.K;
        if (gVar == null || (!z10 ? gVar.s(view, view.getLeft(), iG) : gVar.q(view.getLeft(), iG))) {
            j(i9);
            return;
        }
        j(2);
        n(i9);
        this.f5381y.a(i9);
    }

    public final void m() {
        View view;
        int iA;
        WeakReference weakReference = this.R;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        t0.h(view, 524288);
        t0.e(view, 0);
        t0.h(view, 262144);
        t0.e(view, 0);
        t0.h(view, 1048576);
        t0.e(view, 0);
        int i9 = this.Z;
        if (i9 != -1) {
            t0.h(view, i9);
            t0.e(view, 0);
        }
        if (!this.f5361b && this.J != 6) {
            String string = view.getResources().getString(R$string.bottomsheet_action_expand_halfway);
            i iVar = new i(this, 6);
            ArrayList arrayListD = t0.d(view);
            int i10 = 0;
            while (true) {
                if (i10 >= arrayListD.size()) {
                    int i11 = 0;
                    int i12 = -1;
                    while (true) {
                        int[] iArr = t0.f1409b;
                        if (i11 >= iArr.length || i12 != -1) {
                            break;
                        }
                        int i13 = iArr[i11];
                        boolean z10 = true;
                        for (int i14 = 0; i14 < arrayListD.size(); i14++) {
                            z10 &= ((c) arrayListD.get(i14)).a() != i13;
                        }
                        if (z10) {
                            i12 = i13;
                        }
                        i11++;
                    }
                    iA = i12;
                    break;
                }
                if (TextUtils.equals(string, ((AccessibilityNodeInfo.AccessibilityAction) ((c) arrayListD.get(i10)).f29a).getLabel())) {
                    iA = ((c) arrayListD.get(i10)).a();
                    break;
                }
                i10++;
            }
            if (iA != -1) {
                c cVar = new c(null, iA, string, iVar, null);
                androidx.core.view.c cVarC = t0.c(view);
                if (cVarC == null) {
                    cVarC = new androidx.core.view.c();
                }
                t0.j(view, cVarC);
                t0.h(view, cVar.a());
                t0.d(view).add(cVar);
                t0.e(view, 0);
            }
            this.Z = iA;
        }
        if (this.G && this.J != 5) {
            t0.i(view, c.f25l, new i(this, 5));
        }
        int i15 = this.J;
        if (i15 == 3) {
            t0.i(view, c.f24k, new i(this, this.f5361b ? 4 : 6));
            return;
        }
        if (i15 == 4) {
            t0.i(view, c.f23j, new i(this, this.f5361b ? 3 : 6));
        } else {
            if (i15 != 6) {
                return;
            }
            t0.i(view, c.f24k, new i(this, 4));
            t0.i(view, c.f23j, new i(this, 3));
        }
    }

    public final void n(int i9) {
        ValueAnimator valueAnimator = this.f5382z;
        if (i9 == 2) {
            return;
        }
        boolean z10 = i9 == 3;
        if (this.x != z10) {
            this.x = z10;
            if (this.f5365h == null || valueAnimator == null) {
                return;
            }
            if (valueAnimator.isRunning()) {
                valueAnimator.reverse();
                return;
            }
            float f3 = z10 ? 0.0f : 1.0f;
            valueAnimator.setFloatValues(1.0f - f3, f3);
            valueAnimator.start();
        }
    }

    public final void o(boolean z10) {
        WeakReference weakReference = this.R;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = ((View) weakReference.get()).getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z10) {
                if (this.Y != null) {
                    return;
                } else {
                    this.Y = new HashMap(childCount);
                }
            }
            for (int i9 = 0; i9 < childCount; i9++) {
                View childAt = coordinatorLayout.getChildAt(i9);
                if (childAt != this.R.get() && z10) {
                    this.Y.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                }
            }
            if (z10) {
                return;
            }
            this.Y = null;
        }
    }

    @Override // p.b
    public final void onAttachedToLayoutParams(p.e eVar) {
        super.onAttachedToLayoutParams(eVar);
        this.R = null;
        this.K = null;
    }

    @Override // p.b
    public final void onDetachedFromLayoutParams() {
        super.onDetachedFromLayoutParams();
        this.R = null;
        this.K = null;
    }

    @Override // p.b
    public final boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        g gVar;
        if (!view.isShown() || !this.I) {
            this.L = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.V = -1;
            VelocityTracker velocityTracker = this.U;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.U = null;
            }
        }
        if (this.U == null) {
            this.U = VelocityTracker.obtain();
        }
        this.U.addMovement(motionEvent);
        if (actionMasked == 0) {
            int x = (int) motionEvent.getX();
            this.W = (int) motionEvent.getY();
            if (this.J != 2) {
                WeakReference weakReference = this.S;
                View view2 = weakReference != null ? (View) weakReference.get() : null;
                if (view2 != null && coordinatorLayout.u(view2, x, this.W)) {
                    this.V = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.X = true;
                }
            }
            this.L = this.V == -1 && !coordinatorLayout.u(view, x, this.W);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.X = false;
            this.V = -1;
            if (this.L) {
                this.L = false;
                return false;
            }
        }
        if (!this.L && (gVar = this.K) != null && gVar.r(motionEvent)) {
            return true;
        }
        WeakReference weakReference2 = this.S;
        View view3 = weakReference2 != null ? (View) weakReference2.get() : null;
        return (actionMasked != 2 || view3 == null || this.L || this.J == 1 || coordinatorLayout.u(view3, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.K == null || Math.abs(((float) this.W) - motionEvent.getY()) <= ((float) this.K.f1468b)) ? false : true;
    }

    @Override // p.b
    public final boolean onLayoutChild(CoordinatorLayout coordinatorLayout, View view, int i9) {
        h hVar = this.f5365h;
        WeakHashMap weakHashMap = t0.f1408a;
        if (e0.b(coordinatorLayout) && !e0.b(view)) {
            view.setFitsSystemWindows(true);
        }
        if (this.R == null) {
            this.f5363f = coordinatorLayout.getResources().getDimensionPixelSize(R$dimen.design_bottom_sheet_peek_height_min);
            boolean z10 = (this.f5370m || this.f5362e) ? false : true;
            if (this.f5371n || this.f5372o || this.f5373p || this.f5375r || this.f5376s || this.f5377t || z10) {
                ViewUtils.doOnApplyWindowInsets(view, new r5.a(this, z10));
            }
            this.R = new WeakReference(view);
            if (hVar != null) {
                e0.q(view, hVar);
                float fI = this.F;
                if (fI == -1.0f) {
                    fI = k0.i(view);
                }
                hVar.l(fI);
                boolean z11 = this.J == 3;
                this.x = z11;
                hVar.n(z11 ? 0.0f : 1.0f);
            } else {
                ColorStateList colorStateList = this.f5366i;
                if (colorStateList != null) {
                    k0.q(view, colorStateList);
                }
            }
            m();
            if (e0.c(view) == 0) {
                e0.s(view, 1);
            }
        }
        if (this.K == null) {
            this.K = new g(coordinatorLayout.getContext(), coordinatorLayout, this.f5360a0);
        }
        int top = view.getTop();
        coordinatorLayout.w(view, i9);
        this.P = coordinatorLayout.getWidth();
        this.Q = coordinatorLayout.getHeight();
        int height = view.getHeight();
        this.O = height;
        int i10 = this.Q;
        int i11 = i10 - height;
        int i12 = this.f5379v;
        if (i11 < i12) {
            if (this.f5374q) {
                this.O = i10;
            } else {
                this.O = i10 - i12;
            }
        }
        this.B = Math.max(0, i10 - this.O);
        this.C = (int) ((1.0f - this.D) * this.Q);
        a();
        int i13 = this.J;
        if (i13 == 3) {
            view.offsetTopAndBottom(f());
        } else if (i13 == 6) {
            view.offsetTopAndBottom(this.C);
        } else if (this.G && i13 == 5) {
            view.offsetTopAndBottom(this.Q);
        } else if (i13 == 4) {
            view.offsetTopAndBottom(this.E);
        } else if (i13 == 1 || i13 == 2) {
            view.offsetTopAndBottom(top - view.getTop());
        }
        this.S = new WeakReference(d(view));
        ArrayList arrayList = this.T;
        if (arrayList.size() <= 0) {
            return true;
        }
        arrayList.get(0).getClass();
        throw new ClassCastException();
    }

    @Override // p.b
    public final boolean onMeasureChild(CoordinatorLayout coordinatorLayout, View view, int i9, int i10, int i11, int i12) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(e(i9, coordinatorLayout.getPaddingRight() + coordinatorLayout.getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i10, this.f5367j, marginLayoutParams.width), e(i11, coordinatorLayout.getPaddingBottom() + coordinatorLayout.getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i12, this.f5368k, marginLayoutParams.height));
        return true;
    }

    @Override // p.b
    public final boolean onNestedPreFling(CoordinatorLayout coordinatorLayout, View view, View view2, float f3, float f10) {
        WeakReference weakReference = this.S;
        if (weakReference == null || view2 != weakReference.get()) {
            return false;
        }
        return this.J != 3 || super.onNestedPreFling(coordinatorLayout, view, view2, f3, f10);
    }

    @Override // p.b
    public final void onNestedPreScroll(CoordinatorLayout coordinatorLayout, View view, View view2, int i9, int i10, int[] iArr, int i11) {
        boolean z10 = this.I;
        if (i11 == 1) {
            return;
        }
        WeakReference weakReference = this.S;
        if (view2 != (weakReference != null ? (View) weakReference.get() : null)) {
            return;
        }
        int top = view.getTop();
        int i12 = top - i10;
        if (i10 > 0) {
            if (i12 < f()) {
                int iF = top - f();
                iArr[1] = iF;
                WeakHashMap weakHashMap = t0.f1408a;
                view.offsetTopAndBottom(-iF);
                j(3);
            } else {
                if (!z10) {
                    return;
                }
                iArr[1] = i10;
                WeakHashMap weakHashMap2 = t0.f1408a;
                view.offsetTopAndBottom(-i10);
                j(1);
            }
        } else if (i10 < 0 && !view2.canScrollVertically(-1)) {
            int i13 = this.E;
            if (i12 > i13 && !this.G) {
                int i14 = top - i13;
                iArr[1] = i14;
                WeakHashMap weakHashMap3 = t0.f1408a;
                view.offsetTopAndBottom(-i14);
                j(4);
            } else {
                if (!z10) {
                    return;
                }
                iArr[1] = i10;
                WeakHashMap weakHashMap4 = t0.f1408a;
                view.offsetTopAndBottom(-i10);
                j(1);
            }
        }
        c(view.getTop());
        this.M = i10;
        this.N = true;
    }

    @Override // p.b
    public final void onNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, int i9, int i10, int i11, int i12, int i13, int[] iArr) {
    }

    @Override // p.b
    public final void onRestoreInstanceState(CoordinatorLayout coordinatorLayout, View view, Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(coordinatorLayout, view, savedState.getSuperState());
        int i9 = this.f5359a;
        if (i9 != 0) {
            if (i9 == -1 || (i9 & 1) == 1) {
                this.d = savedState.f5384b;
            }
            if (i9 == -1 || (i9 & 2) == 2) {
                this.f5361b = savedState.c;
            }
            if (i9 == -1 || (i9 & 4) == 4) {
                this.G = savedState.d;
            }
            if (i9 == -1 || (i9 & 8) == 8) {
                this.H = savedState.f5385e;
            }
        }
        int i10 = savedState.f5383a;
        if (i10 == 1 || i10 == 2) {
            this.J = 4;
        } else {
            this.J = i10;
        }
    }

    @Override // p.b
    public final Parcelable onSaveInstanceState(CoordinatorLayout coordinatorLayout, View view) {
        return new SavedState(super.onSaveInstanceState(coordinatorLayout, view), this);
    }

    @Override // p.b
    public final boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i9, int i10) {
        this.M = 0;
        this.N = false;
        return (i9 & 2) != 0;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:32:0x005a  */
    /* JADX WARN: Code duplicated, block: B:34:0x0062  */
    /* JADX WARN: Code duplicated, block: B:37:0x0074  */
    /* JADX WARN: Code duplicated, block: B:39:0x0078  */
    /* JADX WARN: Code duplicated, block: B:42:0x0083  */
    /* JADX WARN: Code duplicated, block: B:45:0x0093  */
    /* JADX WARN: Code duplicated, block: B:47:0x0097  */
    /* JADX WARN: Code duplicated, block: B:48:0x0099  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ae  */
    @Override // p.b
    public final void onStopNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, int i9) {
        int top;
        int top2;
        int i10;
        float yVelocity;
        int i11 = 3;
        if (view.getTop() == f()) {
            j(3);
            return;
        }
        WeakReference weakReference = this.S;
        if (weakReference != null && view2 == weakReference.get() && this.N) {
            if (this.M > 0) {
                if (!this.f5361b && view.getTop() > this.C) {
                    i11 = 6;
                }
            } else if (this.G) {
                VelocityTracker velocityTracker = this.U;
                if (velocityTracker == null) {
                    yVelocity = 0.0f;
                } else {
                    velocityTracker.computeCurrentVelocity(1000, this.c);
                    yVelocity = this.U.getYVelocity(this.V);
                }
                if (k(view, yVelocity)) {
                    i11 = 5;
                } else if (this.M == 0) {
                    top2 = view.getTop();
                    if (this.f5361b) {
                        i10 = this.C;
                        if (top2 < i10) {
                            if (top2 >= Math.abs(top2 - this.E)) {
                            }
                        } else if (Math.abs(top2 - i10) < Math.abs(top2 - this.E)) {
                            i11 = 4;
                        }
                        i11 = 6;
                    } else if (Math.abs(top2 - this.B) >= Math.abs(top2 - this.E)) {
                        i11 = 4;
                    }
                } else {
                    if (!this.f5361b) {
                        top = view.getTop();
                        if (Math.abs(top - this.C) < Math.abs(top - this.E)) {
                            i11 = 6;
                        }
                    }
                    i11 = 4;
                }
            } else if (this.M == 0) {
                top2 = view.getTop();
                if (this.f5361b) {
                    i10 = this.C;
                    if (top2 < i10) {
                        if (top2 >= Math.abs(top2 - this.E)) {
                        }
                    } else if (Math.abs(top2 - i10) < Math.abs(top2 - this.E)) {
                        i11 = 4;
                    }
                    i11 = 6;
                } else if (Math.abs(top2 - this.B) >= Math.abs(top2 - this.E)) {
                    i11 = 4;
                }
            } else {
                if (!this.f5361b) {
                    top = view.getTop();
                    if (Math.abs(top - this.C) < Math.abs(top - this.E)) {
                        i11 = 6;
                    }
                }
                i11 = 4;
            }
            l(view, i11, false);
            this.N = false;
        }
    }

    @Override // p.b
    public final boolean onTouchEvent(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        int i9 = this.J;
        if (i9 == 1 && actionMasked == 0) {
            return true;
        }
        g gVar = this.K;
        if (gVar != null && (this.I || i9 == 1)) {
            gVar.k(motionEvent);
        }
        if (actionMasked == 0) {
            this.V = -1;
            VelocityTracker velocityTracker = this.U;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.U = null;
            }
        }
        if (this.U == null) {
            this.U = VelocityTracker.obtain();
        }
        this.U.addMovement(motionEvent);
        if (this.K != null && ((this.I || this.J == 1) && actionMasked == 2 && !this.L)) {
            float fAbs = Math.abs(this.W - motionEvent.getY());
            g gVar2 = this.K;
            if (fAbs > gVar2.f1468b) {
                gVar2.b(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
        }
        return !this.L;
    }

    public final void p() {
        View view;
        if (this.R != null) {
            a();
            if (this.J != 4 || (view = (View) this.R.get()) == null) {
                return;
            }
            view.requestLayout();
        }
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f5383a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f5384b;
        public final boolean c;
        public final boolean d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f5385e;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f5383a = parcel.readInt();
            this.f5384b = parcel.readInt();
            this.c = parcel.readInt() == 1;
            this.d = parcel.readInt() == 1;
            this.f5385e = parcel.readInt() == 1;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i9) {
            super.writeToParcel(parcel, i9);
            parcel.writeInt(this.f5383a);
            parcel.writeInt(this.f5384b);
            parcel.writeInt(this.c ? 1 : 0);
            parcel.writeInt(this.d ? 1 : 0);
            parcel.writeInt(this.f5385e ? 1 : 0);
        }

        public SavedState(Parcelable parcelable, BottomSheetBehavior bottomSheetBehavior) {
            super(parcelable);
            this.f5383a = bottomSheetBehavior.J;
            this.f5384b = bottomSheetBehavior.d;
            this.c = bottomSheetBehavior.f5361b;
            this.d = bottomSheetBehavior.G;
            this.f5385e = bottomSheetBehavior.H;
        }
    }

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        int i9;
        this.f5359a = 0;
        this.f5361b = true;
        this.f5367j = -1;
        this.f5368k = -1;
        this.f5381y = new j(this);
        this.D = 0.5f;
        this.F = -1.0f;
        this.I = true;
        this.J = 4;
        this.T = new ArrayList();
        this.Z = -1;
        this.f5360a0 = new r5.b(this);
        this.f5364g = context.getResources().getDimensionPixelSize(R$dimen.mtrl_min_touch_target_size);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.BottomSheetBehavior_Layout);
        int i10 = R$styleable.BottomSheetBehavior_Layout_backgroundTint;
        if (typedArrayObtainStyledAttributes.hasValue(i10)) {
            this.f5366i = hg.c.p(context, typedArrayObtainStyledAttributes, i10);
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.BottomSheetBehavior_Layout_shapeAppearance)) {
            this.f5380w = m.b(context, attributeSet, R$attr.bottomSheetStyle, f5358b0).a();
        }
        m mVar = this.f5380w;
        if (mVar != null) {
            h hVar = new h(mVar);
            this.f5365h = hVar;
            hVar.j(context);
            ColorStateList colorStateList = this.f5366i;
            if (colorStateList != null) {
                this.f5365h.m(colorStateList);
            } else {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(R.attr.colorBackground, typedValue, true);
                this.f5365h.setTint(typedValue.data);
            }
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f5382z = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(500L);
        this.f5382z.addUpdateListener(new d(this, 8));
        this.F = typedArrayObtainStyledAttributes.getDimension(R$styleable.BottomSheetBehavior_Layout_android_elevation, -1.0f);
        int i11 = R$styleable.BottomSheetBehavior_Layout_android_maxWidth;
        if (typedArrayObtainStyledAttributes.hasValue(i11)) {
            this.f5367j = typedArrayObtainStyledAttributes.getDimensionPixelSize(i11, -1);
        }
        int i12 = R$styleable.BottomSheetBehavior_Layout_android_maxHeight;
        if (typedArrayObtainStyledAttributes.hasValue(i12)) {
            this.f5368k = typedArrayObtainStyledAttributes.getDimensionPixelSize(i12, -1);
        }
        int i13 = R$styleable.BottomSheetBehavior_Layout_behavior_peekHeight;
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(i13);
        if (typedValuePeekValue != null && (i9 = typedValuePeekValue.data) == -1) {
            h(i9);
        } else {
            h(typedArrayObtainStyledAttributes.getDimensionPixelSize(i13, -1));
        }
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_behavior_hideable, false);
        if (this.G != z10) {
            this.G = z10;
            if (!z10 && this.J == 5) {
                i(4);
            }
            m();
        }
        this.f5370m = typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_gestureInsetBottomIgnored, false);
        boolean z11 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_behavior_fitToContents, true);
        if (this.f5361b != z11) {
            this.f5361b = z11;
            if (this.R != null) {
                a();
            }
            j((this.f5361b && this.J == 6) ? 3 : this.J);
            m();
        }
        this.H = typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_behavior_skipCollapsed, false);
        this.I = typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_behavior_draggable, true);
        this.f5359a = typedArrayObtainStyledAttributes.getInt(R$styleable.BottomSheetBehavior_Layout_behavior_saveFlags, 0);
        float f3 = typedArrayObtainStyledAttributes.getFloat(R$styleable.BottomSheetBehavior_Layout_behavior_halfExpandedRatio, 0.5f);
        if (f3 > 0.0f && f3 < 1.0f) {
            this.D = f3;
            if (this.R != null) {
                this.C = (int) ((1.0f - f3) * this.Q);
            }
            int i14 = R$styleable.BottomSheetBehavior_Layout_behavior_expandedOffset;
            TypedValue typedValuePeekValue2 = typedArrayObtainStyledAttributes.peekValue(i14);
            if (typedValuePeekValue2 != null && typedValuePeekValue2.type == 16) {
                int i15 = typedValuePeekValue2.data;
                if (i15 >= 0) {
                    this.A = i15;
                } else {
                    throw new IllegalArgumentException("offset must be greater than or equal to 0");
                }
            } else {
                int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(i14, 0);
                if (dimensionPixelOffset >= 0) {
                    this.A = dimensionPixelOffset;
                } else {
                    throw new IllegalArgumentException("offset must be greater than or equal to 0");
                }
            }
            this.f5371n = typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_paddingBottomSystemWindowInsets, false);
            this.f5372o = typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_paddingLeftSystemWindowInsets, false);
            this.f5373p = typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_paddingRightSystemWindowInsets, false);
            this.f5374q = typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_paddingTopSystemWindowInsets, true);
            this.f5375r = typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_marginLeftSystemWindowInsets, false);
            this.f5376s = typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_marginRightSystemWindowInsets, false);
            this.f5377t = typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_marginTopSystemWindowInsets, false);
            typedArrayObtainStyledAttributes.recycle();
            this.c = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
            return;
        }
        throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
    }
}
