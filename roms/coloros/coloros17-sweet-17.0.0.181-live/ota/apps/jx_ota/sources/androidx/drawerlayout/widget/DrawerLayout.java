package androidx.drawerlayout.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import androidx.core.view.e0;
import androidx.core.view.f0;
import androidx.core.view.k0;
import androidx.core.view.n1;
import androidx.core.view.t0;
import androidx.customview.view.AbsSavedState;
import androidx.customview.widget.g;
import androidx.drawerlayout.R$attr;
import androidx.drawerlayout.R$dimen;
import androidx.drawerlayout.R$styleable;
import androidx.preference.a0;
import androidx.view.e;
import com.google.android.material.datepicker.l;
import e0.c;
import e0.d;
import j8.b;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class DrawerLayout extends ViewGroup {
    public static final int[] H = {R.attr.colorPrimaryDark};
    public static final int[] I = {R.attr.layout_gravity};
    public Drawable A;
    public WindowInsets B;
    public boolean C;
    public final ArrayList D;
    public Rect E;
    public Matrix F;
    public final b G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f1488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1489b;
    public int c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f1490e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g f1491f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final g f1492g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d f1493h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final d f1494i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1495j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f1496p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f1497r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f1498s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f1499t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f1500u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f1501v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f1502w;
    public ArrayList x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f1503y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public float f1504z;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1505a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1506b;
        public int c;
        public int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f1507e;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f1505a = 0;
            this.f1505a = parcel.readInt();
            this.f1506b = parcel.readInt();
            this.c = parcel.readInt();
            this.d = parcel.readInt();
            this.f1507e = parcel.readInt();
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i9) {
            super.writeToParcel(parcel, i9);
            parcel.writeInt(this.f1505a);
            parcel.writeInt(this.f1506b);
            parcel.writeInt(this.c);
            parcel.writeInt(this.d);
            parcel.writeInt(this.f1507e);
        }
    }

    public DrawerLayout(Context context) {
        this(context, null);
    }

    public static boolean i(View view) {
        return ((c) view.getLayoutParams()).f8612a == 0;
    }

    public static boolean j(View view) {
        if (k(view)) {
            return (((c) view.getLayoutParams()).d & 1) == 1;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    public static boolean k(View view) {
        int i9 = ((c) view.getLayoutParams()).f8612a;
        WeakHashMap weakHashMap = t0.f1408a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i9, f0.d(view));
        return ((absoluteGravity & 3) == 0 && (absoluteGravity & 5) == 0) ? false : true;
    }

    public final boolean a(View view, int i9) {
        return (h(view) & i9) == i9;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i9, int i10) {
        ArrayList arrayList2;
        if (getDescendantFocusability() == 393216) {
            return;
        }
        int childCount = getChildCount();
        int i11 = 0;
        boolean z10 = false;
        while (true) {
            arrayList2 = this.D;
            if (i11 >= childCount) {
                break;
            }
            View childAt = getChildAt(i11);
            if (!k(childAt)) {
                arrayList2.add(childAt);
            } else if (j(childAt)) {
                childAt.addFocusables(arrayList, i9, i10);
                z10 = true;
            }
            i11++;
        }
        if (!z10) {
            int size = arrayList2.size();
            for (int i12 = 0; i12 < size; i12++) {
                View view = (View) arrayList2.get(i12);
                if (view.getVisibility() == 0) {
                    view.addFocusables(arrayList, i9, i10);
                }
            }
        }
        arrayList2.clear();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i9, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i9, layoutParams);
        if (e() != null || k(view)) {
            WeakHashMap weakHashMap = t0.f1408a;
            e0.s(view, 4);
        } else {
            WeakHashMap weakHashMap2 = t0.f1408a;
            e0.s(view, 1);
        }
    }

    public final void b(View view) {
        if (!k(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        c cVar = (c) view.getLayoutParams();
        if (this.f1497r) {
            cVar.f8613b = 0.0f;
            cVar.d = 0;
        } else {
            cVar.d |= 4;
            if (a(view, 3)) {
                this.f1491f.s(view, -view.getWidth(), view.getTop());
            } else {
                this.f1492g.s(view, getWidth(), view.getTop());
            }
        }
        invalidate();
    }

    public final void c(boolean z10) {
        int childCount = getChildCount();
        boolean zS = false;
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            c cVar = (c) childAt.getLayoutParams();
            if (k(childAt) && (!z10 || cVar.c)) {
                zS |= a(childAt, 3) ? this.f1491f.s(childAt, -childAt.getWidth(), childAt.getTop()) : this.f1492g.s(childAt, getWidth(), childAt.getTop());
                cVar.c = false;
            }
        }
        d dVar = this.f1493h;
        dVar.d.removeCallbacks(dVar.c);
        d dVar2 = this.f1494i;
        dVar2.d.removeCallbacks(dVar2.c);
        if (zS) {
            invalidate();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof c) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public final void computeScroll() {
        int childCount = getChildCount();
        float fMax = 0.0f;
        for (int i9 = 0; i9 < childCount; i9++) {
            fMax = Math.max(fMax, ((c) getChildAt(i9).getLayoutParams()).f8613b);
        }
        this.d = fMax;
        boolean zG = this.f1491f.g();
        boolean zG2 = this.f1492g.g();
        if (zG || zG2) {
            WeakHashMap weakHashMap = t0.f1408a;
            e0.k(this);
        }
    }

    public final View d(int i9) {
        WeakHashMap weakHashMap = t0.f1408a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i9, f0.d(this)) & 7;
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if ((h(childAt) & 7) == absoluteGravity) {
                return childAt;
            }
        }
        return null;
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        boolean zDispatchGenericMotionEvent;
        if ((motionEvent.getSource() & 2) == 0 || motionEvent.getAction() == 10 || this.d <= 0.0f) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        int childCount = getChildCount();
        if (childCount == 0) {
            return false;
        }
        float x = motionEvent.getX();
        float y6 = motionEvent.getY();
        for (int i9 = childCount - 1; i9 >= 0; i9--) {
            View childAt = getChildAt(i9);
            if (this.E == null) {
                this.E = new Rect();
            }
            childAt.getHitRect(this.E);
            if (this.E.contains((int) x, (int) y6) && !i(childAt)) {
                if (childAt.getMatrix().isIdentity()) {
                    float scrollX = getScrollX() - childAt.getLeft();
                    float scrollY = getScrollY() - childAt.getTop();
                    motionEvent.offsetLocation(scrollX, scrollY);
                    zDispatchGenericMotionEvent = childAt.dispatchGenericMotionEvent(motionEvent);
                    motionEvent.offsetLocation(-scrollX, -scrollY);
                } else {
                    float scrollX2 = getScrollX() - childAt.getLeft();
                    float scrollY2 = getScrollY() - childAt.getTop();
                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                    motionEventObtain.offsetLocation(scrollX2, scrollY2);
                    Matrix matrix = childAt.getMatrix();
                    if (!matrix.isIdentity()) {
                        if (this.F == null) {
                            this.F = new Matrix();
                        }
                        matrix.invert(this.F);
                        motionEventObtain.transform(this.F);
                    }
                    zDispatchGenericMotionEvent = childAt.dispatchGenericMotionEvent(motionEventObtain);
                    motionEventObtain.recycle();
                }
                if (zDispatchGenericMotionEvent) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j2) {
        Drawable background;
        int height = getHeight();
        boolean zI = i(view);
        int width = getWidth();
        int iSave = canvas.save();
        int i9 = 0;
        if (zI) {
            int childCount = getChildCount();
            int i10 = 0;
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                if (childAt != view && childAt.getVisibility() == 0 && (background = childAt.getBackground()) != null && background.getOpacity() == -1 && k(childAt) && childAt.getHeight() >= height) {
                    if (a(childAt, 3)) {
                        int right = childAt.getRight();
                        if (right > i10) {
                            i10 = right;
                        }
                    } else {
                        int left = childAt.getLeft();
                        if (left < width) {
                            width = left;
                        }
                    }
                }
            }
            canvas.clipRect(i10, 0, width, getHeight());
            i9 = i10;
        }
        boolean zDrawChild = super.drawChild(canvas, view, j2);
        canvas.restoreToCount(iSave);
        float f3 = this.d;
        if (f3 > 0.0f && zI) {
            int i12 = this.c;
            Paint paint = this.f1490e;
            paint.setColor((((int) ((((-16777216) & i12) >>> 24) * f3)) << 24) | (i12 & 16777215));
            canvas.drawRect(i9, 0.0f, width, getHeight(), paint);
        }
        return zDrawChild;
    }

    public final View e() {
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if ((((c) childAt.getLayoutParams()).d & 1) == 1) {
                return childAt;
            }
        }
        return null;
    }

    public final View f() {
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (k(childAt)) {
                if (!k(childAt)) {
                    throw new IllegalArgumentException("View " + childAt + " is not a drawer");
                }
                if (((c) childAt.getLayoutParams()).f8613b > 0.0f) {
                    return childAt;
                }
            }
        }
        return null;
    }

    public final int g(View view) {
        if (!k(view)) {
            throw new IllegalArgumentException("View " + view + " is not a drawer");
        }
        int i9 = ((c) view.getLayoutParams()).f8612a;
        WeakHashMap weakHashMap = t0.f1408a;
        int iD = f0.d(this);
        if (i9 == 3) {
            int i10 = this.f1498s;
            if (i10 != 3) {
                return i10;
            }
            int i11 = iD == 0 ? this.f1500u : this.f1501v;
            if (i11 != 3) {
                return i11;
            }
        } else if (i9 == 5) {
            int i12 = this.f1499t;
            if (i12 != 3) {
                return i12;
            }
            int i13 = iD == 0 ? this.f1501v : this.f1500u;
            if (i13 != 3) {
                return i13;
            }
        } else if (i9 == 8388611) {
            int i14 = this.f1500u;
            if (i14 != 3) {
                return i14;
            }
            int i15 = iD == 0 ? this.f1498s : this.f1499t;
            if (i15 != 3) {
                return i15;
            }
        } else if (i9 == 8388613) {
            int i16 = this.f1501v;
            if (i16 != 3) {
                return i16;
            }
            int i17 = iD == 0 ? this.f1499t : this.f1498s;
            if (i17 != 3) {
                return i17;
            }
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        c cVar = new c(-1, -1);
        cVar.f8612a = 0;
        return cVar;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof c) {
            c cVar = (c) layoutParams;
            c cVar2 = new c(cVar);
            cVar2.f8612a = 0;
            cVar2.f8612a = cVar.f8612a;
            return cVar2;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            c cVar3 = new c((ViewGroup.MarginLayoutParams) layoutParams);
            cVar3.f8612a = 0;
            return cVar3;
        }
        c cVar4 = new c(layoutParams);
        cVar4.f8612a = 0;
        return cVar4;
    }

    public float getDrawerElevation() {
        return this.f1488a;
    }

    public Drawable getStatusBarBackgroundDrawable() {
        return this.A;
    }

    public final int h(View view) {
        int i9 = ((c) view.getLayoutParams()).f8612a;
        WeakHashMap weakHashMap = t0.f1408a;
        return Gravity.getAbsoluteGravity(i9, f0.d(this));
    }

    public final void l(View view) {
        if (!k(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        c cVar = (c) view.getLayoutParams();
        if (this.f1497r) {
            cVar.f8613b = 1.0f;
            cVar.d = 1;
            p(view, true);
            o(view);
        } else {
            cVar.d |= 2;
            if (a(view, 3)) {
                this.f1491f.s(view, 0, view.getTop());
            } else {
                this.f1492g.s(view, getWidth() - view.getWidth(), view.getTop());
            }
        }
        invalidate();
    }

    public final void m(int i9, int i10) {
        View viewD;
        WeakHashMap weakHashMap = t0.f1408a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i10, f0.d(this));
        if (i10 == 3) {
            this.f1498s = i9;
        } else if (i10 == 5) {
            this.f1499t = i9;
        } else if (i10 == 8388611) {
            this.f1500u = i9;
        } else if (i10 == 8388613) {
            this.f1501v = i9;
        }
        if (i9 != 0) {
            (absoluteGravity == 3 ? this.f1491f : this.f1492g).a();
        }
        if (i9 != 1) {
            if (i9 == 2 && (viewD = d(absoluteGravity)) != null) {
                l(viewD);
                return;
            }
            return;
        }
        View viewD2 = d(absoluteGravity);
        if (viewD2 != null) {
            b(viewD2);
        }
    }

    public final void n(View view, float f3) {
        int size;
        c cVar = (c) view.getLayoutParams();
        if (f3 == cVar.f8613b) {
            return;
        }
        cVar.f8613b = f3;
        ArrayList arrayList = this.x;
        if (arrayList == null || (size = arrayList.size() - 1) < 0) {
            return;
        }
        this.x.get(size).getClass();
        throw new ClassCastException();
    }

    public final void o(View view) {
        a0.c cVar = a0.c.f25l;
        t0.g(view, cVar.a());
        if (!j(view) || g(view) == 2) {
            return;
        }
        t0.i(view, cVar, this.G);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f1497r = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f1497r = true;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.C || this.A == null) {
            return;
        }
        WindowInsets windowInsets = this.B;
        int systemWindowInsetTop = windowInsets != null ? windowInsets.getSystemWindowInsetTop() : 0;
        if (systemWindowInsetTop > 0) {
            this.A.setBounds(0, 0, getWidth(), systemWindowInsetTop);
            this.A.draw(canvas);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x005e  */
    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        View viewH;
        int actionMasked = motionEvent.getActionMasked();
        g gVar = this.f1491f;
        boolean zR = gVar.r(motionEvent) | this.f1492g.r(motionEvent);
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                c(true);
                this.f1502w = false;
            } else if (actionMasked == 2) {
                int length = gVar.d.length;
                for (int i9 = 0; i9 < length; i9++) {
                    if ((gVar.f1475k & (1 << i9)) != 0) {
                        float f3 = gVar.f1470f[i9] - gVar.d[i9];
                        float f10 = gVar.f1471g[i9] - gVar.f1469e[i9];
                        float f11 = (f10 * f10) + (f3 * f3);
                        int i10 = gVar.f1468b;
                        if (f11 > i10 * i10) {
                            d dVar = this.f1493h;
                            dVar.d.removeCallbacks(dVar.c);
                            d dVar2 = this.f1494i;
                            dVar2.d.removeCallbacks(dVar2.c);
                            break;
                        }
                    }
                }
            } else if (actionMasked == 3) {
                c(true);
                this.f1502w = false;
            }
            z10 = false;
        } else {
            float x = motionEvent.getX();
            float y6 = motionEvent.getY();
            this.f1503y = x;
            this.f1504z = y6;
            z10 = this.d > 0.0f && (viewH = gVar.h((int) x, (int) y6)) != null && i(viewH);
            this.f1502w = false;
        }
        if (zR || z10) {
            return true;
        }
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            if (((c) getChildAt(i11).getLayoutParams()).c) {
                return true;
            }
        }
        return this.f1502w;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i9, KeyEvent keyEvent) {
        if (i9 != 4 || f() == null) {
            return super.onKeyDown(i9, keyEvent);
        }
        keyEvent.startTracking();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i9, KeyEvent keyEvent) {
        if (i9 != 4) {
            return super.onKeyUp(i9, keyEvent);
        }
        View viewF = f();
        if (viewF != null && g(viewF) == 0) {
            c(false);
        }
        return viewF != null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i9, int i10, int i11, int i12) {
        float f3;
        int i13;
        boolean z11 = true;
        this.f1496p = true;
        int i14 = i11 - i9;
        int childCount = getChildCount();
        int i15 = 0;
        while (i15 < childCount) {
            View childAt = getChildAt(i15);
            if (childAt.getVisibility() != 8) {
                c cVar = (c) childAt.getLayoutParams();
                if (i(childAt)) {
                    int i16 = ((ViewGroup.MarginLayoutParams) cVar).leftMargin;
                    childAt.layout(i16, ((ViewGroup.MarginLayoutParams) cVar).topMargin, childAt.getMeasuredWidth() + i16, childAt.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) cVar).topMargin);
                } else {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (a(childAt, 3)) {
                        float f10 = measuredWidth;
                        i13 = (-measuredWidth) + ((int) (cVar.f8613b * f10));
                        f3 = (measuredWidth + i13) / f10;
                    } else {
                        float f11 = measuredWidth;
                        int i17 = i14 - ((int) (cVar.f8613b * f11));
                        f3 = (i14 - i17) / f11;
                        i13 = i17;
                    }
                    boolean z12 = f3 != cVar.f8613b ? z11 : false;
                    int i18 = cVar.f8612a & 112;
                    if (i18 == 16) {
                        int i19 = i12 - i10;
                        int i20 = (i19 - measuredHeight) / 2;
                        int i21 = ((ViewGroup.MarginLayoutParams) cVar).topMargin;
                        if (i20 < i21) {
                            i20 = i21;
                        } else {
                            int i22 = i20 + measuredHeight;
                            int i23 = i19 - ((ViewGroup.MarginLayoutParams) cVar).bottomMargin;
                            if (i22 > i23) {
                                i20 = i23 - measuredHeight;
                            }
                        }
                        childAt.layout(i13, i20, measuredWidth + i13, measuredHeight + i20);
                    } else if (i18 != 80) {
                        int i24 = ((ViewGroup.MarginLayoutParams) cVar).topMargin;
                        childAt.layout(i13, i24, measuredWidth + i13, measuredHeight + i24);
                    } else {
                        int i25 = i12 - i10;
                        childAt.layout(i13, (i25 - ((ViewGroup.MarginLayoutParams) cVar).bottomMargin) - childAt.getMeasuredHeight(), measuredWidth + i13, i25 - ((ViewGroup.MarginLayoutParams) cVar).bottomMargin);
                    }
                    if (z12) {
                        n(childAt, f3);
                    }
                    int i26 = cVar.f8613b > 0.0f ? 0 : 4;
                    if (childAt.getVisibility() != i26) {
                        childAt.setVisibility(i26);
                    }
                }
            }
            i15++;
            z11 = true;
        }
        WindowInsets rootWindowInsets = getRootWindowInsets();
        if (rootWindowInsets != null) {
            u.c cVarH = n1.f(rootWindowInsets, null).f1401a.h();
            g gVar = this.f1491f;
            gVar.f1479o = Math.max(gVar.f1480p, cVarH.f13208a);
            g gVar2 = this.f1492g;
            gVar2.f1479o = Math.max(gVar2.f1480p, cVarH.c);
        }
        this.f1496p = false;
        this.f1497r = false;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0039  */
    @Override // android.view.View
    public final void onMeasure(int i9, int i10) {
        boolean z10;
        String hexString;
        int i11 = 3;
        int mode = View.MeasureSpec.getMode(i9);
        int mode2 = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i9);
        int size2 = View.MeasureSpec.getSize(i10);
        char c = 0;
        if (mode != 1073741824 || mode2 != 1073741824) {
            if (!isInEditMode()) {
                throw new IllegalArgumentException("DrawerLayout must be measured with MeasureSpec.EXACTLY.");
            }
            if (mode == 0) {
                size = 300;
            }
            if (mode2 == 0) {
                size2 = 300;
            }
        }
        setMeasuredDimension(size, size2);
        if (this.B != null) {
            WeakHashMap weakHashMap = t0.f1408a;
            if (e0.b(this)) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        WeakHashMap weakHashMap2 = t0.f1408a;
        int iD = f0.d(this);
        int childCount = getChildCount();
        int i12 = 0;
        boolean z11 = false;
        boolean z12 = false;
        while (i12 < childCount) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8) {
                c cVar = (c) childAt.getLayoutParams();
                if (z10) {
                    int absoluteGravity = Gravity.getAbsoluteGravity(cVar.f8612a, iD);
                    if (e0.b(childAt)) {
                        WindowInsets windowInsetsReplaceSystemWindowInsets = this.B;
                        if (absoluteGravity == i11) {
                            windowInsetsReplaceSystemWindowInsets = windowInsetsReplaceSystemWindowInsets.replaceSystemWindowInsets(windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetLeft(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop(), 0, windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom());
                        } else if (absoluteGravity == 5) {
                            windowInsetsReplaceSystemWindowInsets = windowInsetsReplaceSystemWindowInsets.replaceSystemWindowInsets(0, windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetRight(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom());
                        }
                        childAt.dispatchApplyWindowInsets(windowInsetsReplaceSystemWindowInsets);
                    } else {
                        WindowInsets windowInsetsReplaceSystemWindowInsets2 = this.B;
                        if (absoluteGravity == 3) {
                            windowInsetsReplaceSystemWindowInsets2 = windowInsetsReplaceSystemWindowInsets2.replaceSystemWindowInsets(windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetLeft(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop(), 0, windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom());
                        } else if (absoluteGravity == 5) {
                            windowInsetsReplaceSystemWindowInsets2 = windowInsetsReplaceSystemWindowInsets2.replaceSystemWindowInsets(0, windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetRight(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom());
                        }
                        ((ViewGroup.MarginLayoutParams) cVar).leftMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetLeft();
                        ((ViewGroup.MarginLayoutParams) cVar).topMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop();
                        ((ViewGroup.MarginLayoutParams) cVar).rightMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetRight();
                        ((ViewGroup.MarginLayoutParams) cVar).bottomMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom();
                    }
                }
                if (i(childAt)) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec((size - ((ViewGroup.MarginLayoutParams) cVar).leftMargin) - ((ViewGroup.MarginLayoutParams) cVar).rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec((size2 - ((ViewGroup.MarginLayoutParams) cVar).topMargin) - ((ViewGroup.MarginLayoutParams) cVar).bottomMargin, 1073741824));
                } else {
                    if (!k(childAt)) {
                        throw new IllegalStateException("Child " + childAt + " at index " + i12 + " does not have a valid layout_gravity - must be Gravity.LEFT, Gravity.RIGHT or Gravity.NO_GRAVITY");
                    }
                    float fI = k0.i(childAt);
                    float f3 = this.f1488a;
                    if (fI != f3) {
                        k0.s(childAt, f3);
                    }
                    int iH = h(childAt);
                    int i13 = iH & 7;
                    boolean z13 = i13 == 3;
                    if ((z13 && z11) || (!z13 && z12)) {
                        StringBuilder sb2 = new StringBuilder("Child drawer has absolute gravity ");
                        if ((iH & 3) != 3) {
                            hexString = (iH & 5) == 5 ? "RIGHT" : Integer.toHexString(i13);
                        } else {
                            hexString = "LEFT";
                        }
                        throw new IllegalStateException(e.p(sb2, hexString, " but this DrawerLayout already has a drawer view along that edge"));
                    }
                    if (z13) {
                        z11 = true;
                    } else {
                        z12 = true;
                    }
                    childAt.measure(ViewGroup.getChildMeasureSpec(i9, this.f1489b + ((ViewGroup.MarginLayoutParams) cVar).leftMargin + ((ViewGroup.MarginLayoutParams) cVar).rightMargin, ((ViewGroup.MarginLayoutParams) cVar).width), ViewGroup.getChildMeasureSpec(i10, ((ViewGroup.MarginLayoutParams) cVar).topMargin + ((ViewGroup.MarginLayoutParams) cVar).bottomMargin, ((ViewGroup.MarginLayoutParams) cVar).height));
                }
                i12++;
                i11 = 3;
                c = 0;
            }
            i12++;
            i11 = 3;
            c = 0;
        }
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        View viewD;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        int i9 = savedState.f1505a;
        if (i9 != 0 && (viewD = d(i9)) != null) {
            l(viewD);
        }
        int i10 = savedState.f1506b;
        if (i10 != 3) {
            m(i10, 3);
        }
        int i11 = savedState.c;
        if (i11 != 3) {
            m(i11, 5);
        }
        int i12 = savedState.d;
        if (i12 != 3) {
            m(i12, 8388611);
        }
        int i13 = savedState.f1507e;
        if (i13 != 3) {
            m(i13, 8388613);
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i9) {
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f1505a = 0;
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            c cVar = (c) getChildAt(i9).getLayoutParams();
            int i10 = cVar.d;
            boolean z10 = i10 == 1;
            boolean z11 = i10 == 2;
            if (z10 || z11) {
                savedState.f1505a = cVar.f8612a;
                break;
            }
        }
        savedState.f1506b = this.f1498s;
        savedState.c = this.f1499t;
        savedState.d = this.f1500u;
        savedState.f1507e = this.f1501v;
        return savedState;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0054  */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        View viewE;
        g gVar = this.f1491f;
        gVar.k(motionEvent);
        this.f1492g.k(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            float x = motionEvent.getX();
            float y6 = motionEvent.getY();
            this.f1503y = x;
            this.f1504z = y6;
            this.f1502w = false;
        } else if (action == 1) {
            float x2 = motionEvent.getX();
            float y9 = motionEvent.getY();
            View viewH = gVar.h((int) x2, (int) y9);
            if (viewH != null && i(viewH)) {
                float f3 = x2 - this.f1503y;
                float f10 = y9 - this.f1504z;
                int i9 = gVar.f1468b;
                z10 = (f10 * f10) + (f3 * f3) >= ((float) (i9 * i9)) || (viewE = e()) == null || g(viewE) == 2;
            }
            c(z10);
        } else if (action == 3) {
            c(true);
            this.f1502w = false;
        }
        return true;
    }

    public final void p(View view, boolean z10) {
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if ((z10 || k(childAt)) && !(z10 && childAt == view)) {
                WeakHashMap weakHashMap = t0.f1408a;
                e0.s(childAt, 4);
            } else {
                WeakHashMap weakHashMap2 = t0.f1408a;
                e0.s(childAt, 1);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z10) {
        super.requestDisallowInterceptTouchEvent(z10);
        if (z10) {
            c(true);
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.f1496p) {
            return;
        }
        super.requestLayout();
    }

    public void setDrawerElevation(float f3) {
        this.f1488a = f3;
        for (int i9 = 0; i9 < getChildCount(); i9++) {
            View childAt = getChildAt(i9);
            if (k(childAt)) {
                float f10 = this.f1488a;
                WeakHashMap weakHashMap = t0.f1408a;
                k0.s(childAt, f10);
            }
        }
    }

    @Deprecated
    public void setDrawerListener(e0.b bVar) {
        if (bVar != null) {
            if (this.x == null) {
                this.x = new ArrayList();
            }
            this.x.add(bVar);
        }
    }

    public void setDrawerLockMode(int i9) {
        m(i9, 3);
        m(i9, 5);
    }

    public void setScrimColor(int i9) {
        this.c = i9;
        invalidate();
    }

    public void setStatusBarBackground(Drawable drawable) {
        this.A = drawable;
        invalidate();
    }

    public void setStatusBarBackgroundColor(int i9) {
        this.A = new ColorDrawable(i9);
        invalidate();
    }

    public DrawerLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.drawerLayoutStyle);
    }

    public DrawerLayout(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        new l(2);
        this.c = -1728053248;
        this.f1490e = new Paint();
        this.f1497r = true;
        this.f1498s = 3;
        this.f1499t = 3;
        this.f1500u = 3;
        this.f1501v = 3;
        this.G = new b(this, 7);
        setDescendantFocusability(262144);
        float f3 = getResources().getDisplayMetrics().density;
        this.f1489b = (int) ((64.0f * f3) + 0.5f);
        float f10 = f3 * 400.0f;
        d dVar = new d(this, 3);
        this.f1493h = dVar;
        d dVar2 = new d(this, 5);
        this.f1494i = dVar2;
        g gVar = new g(getContext(), this, dVar);
        gVar.f1468b = (int) (gVar.f1468b * 1.0f);
        this.f1491f = gVar;
        gVar.f1481q = 1;
        gVar.f1478n = f10;
        dVar.f8615b = gVar;
        g gVar2 = new g(getContext(), this, dVar2);
        gVar2.f1468b = (int) (1.0f * gVar2.f1468b);
        this.f1492g = gVar2;
        gVar2.f1481q = 2;
        gVar2.f1478n = f10;
        dVar2.f8615b = gVar2;
        setFocusableInTouchMode(true);
        WeakHashMap weakHashMap = t0.f1408a;
        e0.s(this, 1);
        t0.j(this, new a0(this));
        setMotionEventSplittingEnabled(false);
        if (e0.b(this)) {
            setOnApplyWindowInsetsListener(new e0.a());
            setSystemUiVisibility(1280);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(H);
            try {
                this.A = typedArrayObtainStyledAttributes.getDrawable(0);
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, R$styleable.DrawerLayout, i9, 0);
        try {
            int i10 = R$styleable.DrawerLayout_elevation;
            if (typedArrayObtainStyledAttributes2.hasValue(i10)) {
                this.f1488a = typedArrayObtainStyledAttributes2.getDimension(i10, 0.0f);
            } else {
                this.f1488a = getResources().getDimension(R$dimen.def_drawer_elevation);
            }
            typedArrayObtainStyledAttributes2.recycle();
            this.D = new ArrayList();
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes2.recycle();
            throw th2;
        }
    }

    public void setStatusBarBackground(int i9) {
        this.A = i9 != 0 ? r.c.b(getContext(), i9) : null;
        invalidate();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        c cVar = new c(context, attributeSet);
        cVar.f8612a = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, I);
        cVar.f8612a = typedArrayObtainStyledAttributes.getInt(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return cVar;
    }
}
