package androidx.drawerlayout.widget;

import a0.f;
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
import androidx.customview.view.AbsSavedState;
import androidx.drawerlayout.R$attr;
import androidx.drawerlayout.R$dimen;
import androidx.drawerlayout.R$styleable;
import com.google.android.material.datepicker.m;
import i0.f0;
import i0.i1;
import i0.o0;
import java.util.ArrayList;
import java.util.WeakHashMap;
import o0.e;
import p0.c;
import p0.d;
import r7.b;

/* JADX INFO: loaded from: classes.dex */
public class DrawerLayout extends ViewGroup {
    public static final int[] B = {R.attr.colorPrimaryDark};
    public static final int[] C = {R.attr.layout_gravity};
    public final b A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f1344a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1345b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1346c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f1347e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e f1348f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final e f1349g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d f1350h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final d f1351i;
    public int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f1352k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f1353l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f1354m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f1355n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f1356o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f1357p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f1358q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ArrayList f1359r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f1360s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f1361t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Drawable f1362u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public WindowInsets f1363v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f1364w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final ArrayList f1365x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Rect f1366y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Matrix f1367z;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1368a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1369b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1370c;
        public int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f1371e;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f1368a = 0;
            this.f1368a = parcel.readInt();
            this.f1369b = parcel.readInt();
            this.f1370c = parcel.readInt();
            this.d = parcel.readInt();
            this.f1371e = parcel.readInt();
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i7) {
            super.writeToParcel(parcel, i7);
            parcel.writeInt(this.f1368a);
            parcel.writeInt(this.f1369b);
            parcel.writeInt(this.f1370c);
            parcel.writeInt(this.d);
            parcel.writeInt(this.f1371e);
        }
    }

    public DrawerLayout(Context context) {
        this(context, null);
    }

    public static boolean i(View view) {
        return ((c) view.getLayoutParams()).f8104a == 0;
    }

    public static boolean j(View view) {
        if (k(view)) {
            return (((c) view.getLayoutParams()).d & 1) == 1;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    public static boolean k(View view) {
        int i7 = ((c) view.getLayoutParams()).f8104a;
        WeakHashMap weakHashMap = o0.f6329a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i7, view.getLayoutDirection());
        return ((absoluteGravity & 3) == 0 && (absoluteGravity & 5) == 0) ? false : true;
    }

    public final boolean a(View view, int i7) {
        return (h(view) & i7) == i7;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i7, int i10) {
        ArrayList arrayList2;
        if (getDescendantFocusability() == 393216) {
            return;
        }
        int childCount = getChildCount();
        int i11 = 0;
        boolean z10 = false;
        while (true) {
            arrayList2 = this.f1365x;
            if (i11 >= childCount) {
                break;
            }
            View childAt = getChildAt(i11);
            if (!k(childAt)) {
                arrayList2.add(childAt);
            } else if (j(childAt)) {
                childAt.addFocusables(arrayList, i7, i10);
                z10 = true;
            }
            i11++;
        }
        if (!z10) {
            int size = arrayList2.size();
            for (int i12 = 0; i12 < size; i12++) {
                View view = (View) arrayList2.get(i12);
                if (view.getVisibility() == 0) {
                    view.addFocusables(arrayList, i7, i10);
                }
            }
        }
        arrayList2.clear();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i7, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i7, layoutParams);
        if (e() != null || k(view)) {
            WeakHashMap weakHashMap = o0.f6329a;
            view.setImportantForAccessibility(4);
        } else {
            WeakHashMap weakHashMap2 = o0.f6329a;
            view.setImportantForAccessibility(1);
        }
    }

    public final void b(View view) {
        if (!k(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        c cVar = (c) view.getLayoutParams();
        if (this.f1353l) {
            cVar.f8105b = 0.0f;
            cVar.d = 0;
        } else {
            cVar.d |= 4;
            if (a(view, 3)) {
                this.f1348f.u(view, -view.getWidth(), view.getTop());
            } else {
                this.f1349g.u(view, getWidth(), view.getTop());
            }
        }
        invalidate();
    }

    public final void c(boolean z10) {
        int childCount = getChildCount();
        boolean zU = false;
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            c cVar = (c) childAt.getLayoutParams();
            if (k(childAt) && (!z10 || cVar.f8106c)) {
                zU |= a(childAt, 3) ? this.f1348f.u(childAt, -childAt.getWidth(), childAt.getTop()) : this.f1349g.u(childAt, getWidth(), childAt.getTop());
                cVar.f8106c = false;
            }
        }
        d dVar = this.f1350h;
        dVar.d.removeCallbacks(dVar.f8109c);
        d dVar2 = this.f1351i;
        dVar2.d.removeCallbacks(dVar2.f8109c);
        if (zU) {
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
        for (int i7 = 0; i7 < childCount; i7++) {
            fMax = Math.max(fMax, ((c) getChildAt(i7).getLayoutParams()).f8105b);
        }
        this.d = fMax;
        boolean zH = this.f1348f.h();
        boolean zH2 = this.f1349g.h();
        if (zH || zH2) {
            WeakHashMap weakHashMap = o0.f6329a;
            postInvalidateOnAnimation();
        }
    }

    public final View d(int i7) {
        WeakHashMap weakHashMap = o0.f6329a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i7, getLayoutDirection()) & 7;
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
        float x5 = motionEvent.getX();
        float y5 = motionEvent.getY();
        for (int i7 = childCount - 1; i7 >= 0; i7--) {
            View childAt = getChildAt(i7);
            if (this.f1366y == null) {
                this.f1366y = new Rect();
            }
            childAt.getHitRect(this.f1366y);
            if (this.f1366y.contains((int) x5, (int) y5) && !i(childAt)) {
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
                        if (this.f1367z == null) {
                            this.f1367z = new Matrix();
                        }
                        matrix.invert(this.f1367z);
                        motionEventObtain.transform(this.f1367z);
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
    public final boolean drawChild(Canvas canvas, View view, long j) {
        Drawable background;
        int height = getHeight();
        boolean zI = i(view);
        int width = getWidth();
        int iSave = canvas.save();
        int i7 = 0;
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
            i7 = i10;
        }
        boolean zDrawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(iSave);
        float f2 = this.d;
        if (f2 > 0.0f && zI) {
            int i12 = this.f1346c;
            Paint paint = this.f1347e;
            paint.setColor((((int) ((((-16777216) & i12) >>> 24) * f2)) << 24) | (i12 & 16777215));
            canvas.drawRect(i7, 0.0f, width, getHeight(), paint);
        }
        return zDrawChild;
    }

    public final View e() {
        int childCount = getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            if ((((c) childAt.getLayoutParams()).d & 1) == 1) {
                return childAt;
            }
        }
        return null;
    }

    public final View f() {
        int childCount = getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            if (k(childAt)) {
                if (!k(childAt)) {
                    throw new IllegalArgumentException("View " + childAt + " is not a drawer");
                }
                if (((c) childAt.getLayoutParams()).f8105b > 0.0f) {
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
        int i7 = ((c) view.getLayoutParams()).f8104a;
        WeakHashMap weakHashMap = o0.f6329a;
        int layoutDirection = getLayoutDirection();
        if (i7 == 3) {
            int i10 = this.f1354m;
            if (i10 != 3) {
                return i10;
            }
            int i11 = layoutDirection == 0 ? this.f1356o : this.f1357p;
            if (i11 != 3) {
                return i11;
            }
            return 0;
        }
        if (i7 == 5) {
            int i12 = this.f1355n;
            if (i12 != 3) {
                return i12;
            }
            int i13 = layoutDirection == 0 ? this.f1357p : this.f1356o;
            if (i13 != 3) {
                return i13;
            }
            return 0;
        }
        if (i7 == 8388611) {
            int i14 = this.f1356o;
            if (i14 != 3) {
                return i14;
            }
            int i15 = layoutDirection == 0 ? this.f1354m : this.f1355n;
            if (i15 != 3) {
                return i15;
            }
            return 0;
        }
        if (i7 != 8388613) {
            return 0;
        }
        int i16 = this.f1357p;
        if (i16 != 3) {
            return i16;
        }
        int i17 = layoutDirection == 0 ? this.f1355n : this.f1354m;
        if (i17 != 3) {
            return i17;
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        c cVar = new c(-1, -1);
        cVar.f8104a = 0;
        return cVar;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof c) {
            c cVar = (c) layoutParams;
            c cVar2 = new c(cVar);
            cVar2.f8104a = 0;
            cVar2.f8104a = cVar.f8104a;
            return cVar2;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            c cVar3 = new c((ViewGroup.MarginLayoutParams) layoutParams);
            cVar3.f8104a = 0;
            return cVar3;
        }
        c cVar4 = new c(layoutParams);
        cVar4.f8104a = 0;
        return cVar4;
    }

    public float getDrawerElevation() {
        return this.f1344a;
    }

    public Drawable getStatusBarBackgroundDrawable() {
        return this.f1362u;
    }

    public final int h(View view) {
        int i7 = ((c) view.getLayoutParams()).f8104a;
        WeakHashMap weakHashMap = o0.f6329a;
        return Gravity.getAbsoluteGravity(i7, getLayoutDirection());
    }

    public final void l(View view) {
        if (!k(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        c cVar = (c) view.getLayoutParams();
        if (this.f1353l) {
            cVar.f8105b = 1.0f;
            cVar.d = 1;
            p(view, true);
            o(view);
        } else {
            cVar.d |= 2;
            if (a(view, 3)) {
                this.f1348f.u(view, 0, view.getTop());
            } else {
                this.f1349g.u(view, getWidth() - view.getWidth(), view.getTop());
            }
        }
        invalidate();
    }

    public final void m(int i7, int i10) {
        View viewD;
        WeakHashMap weakHashMap = o0.f6329a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i10, getLayoutDirection());
        if (i10 == 3) {
            this.f1354m = i7;
        } else if (i10 == 5) {
            this.f1355n = i7;
        } else if (i10 == 8388611) {
            this.f1356o = i7;
        } else if (i10 == 8388613) {
            this.f1357p = i7;
        }
        if (i7 != 0) {
            (absoluteGravity == 3 ? this.f1348f : this.f1349g).b();
        }
        if (i7 != 1) {
            if (i7 == 2 && (viewD = d(absoluteGravity)) != null) {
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

    public final void n(View view, float f2) {
        int size;
        c cVar = (c) view.getLayoutParams();
        if (f2 == cVar.f8105b) {
            return;
        }
        cVar.f8105b = f2;
        ArrayList arrayList = this.f1359r;
        if (arrayList != null && (size = arrayList.size() - 1) >= 0) {
            throw a0.c.i(this.f1359r, size);
        }
    }

    public final void o(View view) {
        j0.b bVar = j0.b.f6399l;
        o0.g(view, bVar.a());
        if (!j(view) || g(view) == 2) {
            return;
        }
        o0.i(view, bVar, this.A);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f1353l = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f1353l = true;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.f1364w || this.f1362u == null) {
            return;
        }
        WindowInsets windowInsets = this.f1363v;
        int systemWindowInsetTop = windowInsets != null ? windowInsets.getSystemWindowInsetTop() : 0;
        if (systemWindowInsetTop > 0) {
            this.f1362u.setBounds(0, 0, getWidth(), systemWindowInsetTop);
            this.f1362u.draw(canvas);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x005e  */
    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        View viewI;
        int actionMasked = motionEvent.getActionMasked();
        e eVar = this.f1348f;
        boolean zT = eVar.t(motionEvent) | this.f1349g.t(motionEvent);
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                c(true);
                this.f1358q = false;
            } else if (actionMasked == 2) {
                int length = eVar.d.length;
                for (int i7 = 0; i7 < length; i7++) {
                    if ((eVar.f7461k & (1 << i7)) != 0) {
                        float f2 = eVar.f7457f[i7] - eVar.d[i7];
                        float f10 = eVar.f7458g[i7] - eVar.f7456e[i7];
                        float f11 = (f10 * f10) + (f2 * f2);
                        int i10 = eVar.f7454b;
                        if (f11 > i10 * i10) {
                            d dVar = this.f1350h;
                            dVar.d.removeCallbacks(dVar.f8109c);
                            d dVar2 = this.f1351i;
                            dVar2.d.removeCallbacks(dVar2.f8109c);
                            break;
                        }
                    }
                }
            } else if (actionMasked == 3) {
                c(true);
                this.f1358q = false;
            }
            z10 = false;
        } else {
            float x5 = motionEvent.getX();
            float y5 = motionEvent.getY();
            this.f1360s = x5;
            this.f1361t = y5;
            z10 = this.d > 0.0f && (viewI = eVar.i((int) x5, (int) y5)) != null && i(viewI);
            this.f1358q = false;
        }
        if (!zT && !z10) {
            int childCount = getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                if (!((c) getChildAt(i11).getLayoutParams()).f8106c) {
                }
            }
            if (!this.f1358q) {
                return false;
            }
        }
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i7, KeyEvent keyEvent) {
        if (i7 != 4 || f() == null) {
            return super.onKeyDown(i7, keyEvent);
        }
        keyEvent.startTracking();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i7, KeyEvent keyEvent) {
        if (i7 != 4) {
            return super.onKeyUp(i7, keyEvent);
        }
        View viewF = f();
        if (viewF != null && g(viewF) == 0) {
            c(false);
        }
        return viewF != null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i7, int i10, int i11, int i12) {
        float f2;
        int i13;
        boolean z11 = true;
        this.f1352k = true;
        int i14 = i11 - i7;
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
                        i13 = (-measuredWidth) + ((int) (cVar.f8105b * f10));
                        f2 = (measuredWidth + i13) / f10;
                    } else {
                        float f11 = measuredWidth;
                        int i17 = i14 - ((int) (cVar.f8105b * f11));
                        f2 = (i14 - i17) / f11;
                        i13 = i17;
                    }
                    boolean z12 = f2 != cVar.f8105b ? z11 : false;
                    int i18 = cVar.f8104a & 112;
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
                        n(childAt, f2);
                    }
                    int i26 = cVar.f8105b > 0.0f ? 0 : 4;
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
            f fVarH = i1.f(rootWindowInsets, null).f6318a.h();
            e eVar = this.f1348f;
            eVar.f7465o = Math.max(eVar.f7466p, fVarH.f10a);
            e eVar2 = this.f1349g;
            eVar2.f7465o = Math.max(eVar2.f7466p, fVarH.f12c);
        }
        this.f1352k = false;
        this.f1353l = false;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0039  */
    @Override // android.view.View
    public final void onMeasure(int i7, int i10) {
        boolean z10;
        int i11;
        String hexString;
        int i12 = 3;
        int mode = View.MeasureSpec.getMode(i7);
        int mode2 = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i7);
        int size2 = View.MeasureSpec.getSize(i10);
        char c5 = 0;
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
        if (this.f1363v != null) {
            WeakHashMap weakHashMap = o0.f6329a;
            if (getFitsSystemWindows()) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        WeakHashMap weakHashMap2 = o0.f6329a;
        int layoutDirection = getLayoutDirection();
        int childCount = getChildCount();
        int i13 = 0;
        boolean z11 = false;
        boolean z12 = false;
        while (i13 < childCount) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                c cVar = (c) childAt.getLayoutParams();
                if (z10) {
                    int absoluteGravity = Gravity.getAbsoluteGravity(cVar.f8104a, layoutDirection);
                    if (childAt.getFitsSystemWindows()) {
                        WindowInsets windowInsetsReplaceSystemWindowInsets = this.f1363v;
                        if (absoluteGravity == i12) {
                            windowInsetsReplaceSystemWindowInsets = windowInsetsReplaceSystemWindowInsets.replaceSystemWindowInsets(windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetLeft(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop(), 0, windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom());
                        } else if (absoluteGravity == 5) {
                            windowInsetsReplaceSystemWindowInsets = windowInsetsReplaceSystemWindowInsets.replaceSystemWindowInsets(0, windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetRight(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom());
                        }
                        childAt.dispatchApplyWindowInsets(windowInsetsReplaceSystemWindowInsets);
                    } else {
                        WindowInsets windowInsetsReplaceSystemWindowInsets2 = this.f1363v;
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
                        throw new IllegalStateException("Child " + childAt + " at index " + i13 + " does not have a valid layout_gravity - must be Gravity.LEFT, Gravity.RIGHT or Gravity.NO_GRAVITY");
                    }
                    float fI = f0.i(childAt);
                    float f2 = this.f1344a;
                    if (fI != f2) {
                        f0.s(childAt, f2);
                    }
                    int iH = h(childAt);
                    int i14 = iH & 7;
                    boolean z13 = i14 == 3;
                    if ((z13 && z11) || (!z13 && z12)) {
                        StringBuilder sb = new StringBuilder("Child drawer has absolute gravity ");
                        if ((iH & 3) != 3) {
                            hexString = (iH & 5) == 5 ? "RIGHT" : Integer.toHexString(i14);
                        } else {
                            hexString = "LEFT";
                        }
                        throw new IllegalStateException(a0.c.q(sb, hexString, " but this DrawerLayout already has a drawer view along that edge"));
                    }
                    i11 = 3;
                    if (z13) {
                        z11 = true;
                    } else {
                        z12 = true;
                    }
                    childAt.measure(ViewGroup.getChildMeasureSpec(i7, this.f1345b + ((ViewGroup.MarginLayoutParams) cVar).leftMargin + ((ViewGroup.MarginLayoutParams) cVar).rightMargin, ((ViewGroup.MarginLayoutParams) cVar).width), ViewGroup.getChildMeasureSpec(i10, ((ViewGroup.MarginLayoutParams) cVar).topMargin + ((ViewGroup.MarginLayoutParams) cVar).bottomMargin, ((ViewGroup.MarginLayoutParams) cVar).height));
                }
                i13++;
                i12 = i11;
                c5 = 0;
            }
            i11 = 3;
            i13++;
            i12 = i11;
            c5 = 0;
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
        int i7 = savedState.f1368a;
        if (i7 != 0 && (viewD = d(i7)) != null) {
            l(viewD);
        }
        int i10 = savedState.f1369b;
        if (i10 != 3) {
            m(i10, 3);
        }
        int i11 = savedState.f1370c;
        if (i11 != 3) {
            m(i11, 5);
        }
        int i12 = savedState.d;
        if (i12 != 3) {
            m(i12, 8388611);
        }
        int i13 = savedState.f1371e;
        if (i13 != 3) {
            m(i13, 8388613);
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i7) {
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f1368a = 0;
        int childCount = getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            c cVar = (c) getChildAt(i7).getLayoutParams();
            int i10 = cVar.d;
            boolean z10 = i10 == 1;
            boolean z11 = i10 == 2;
            if (z10 || z11) {
                savedState.f1368a = cVar.f8104a;
                break;
            }
        }
        savedState.f1369b = this.f1354m;
        savedState.f1370c = this.f1355n;
        savedState.d = this.f1356o;
        savedState.f1371e = this.f1357p;
        return savedState;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0054  */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        View viewE;
        e eVar = this.f1348f;
        eVar.m(motionEvent);
        this.f1349g.m(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            float x5 = motionEvent.getX();
            float y5 = motionEvent.getY();
            this.f1360s = x5;
            this.f1361t = y5;
            this.f1358q = false;
            return true;
        }
        if (action != 1) {
            if (action != 3) {
                return true;
            }
            c(true);
            this.f1358q = false;
            return true;
        }
        float x7 = motionEvent.getX();
        float y6 = motionEvent.getY();
        View viewI = eVar.i((int) x7, (int) y6);
        if (viewI != null && i(viewI)) {
            float f2 = x7 - this.f1360s;
            float f10 = y6 - this.f1361t;
            int i7 = eVar.f7454b;
            z10 = (f10 * f10) + (f2 * f2) >= ((float) (i7 * i7)) || (viewE = e()) == null || g(viewE) == 2;
        }
        c(z10);
        return true;
    }

    public final void p(View view, boolean z10) {
        int childCount = getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            if ((z10 || k(childAt)) && !(z10 && childAt == view)) {
                WeakHashMap weakHashMap = o0.f6329a;
                childAt.setImportantForAccessibility(4);
            } else {
                WeakHashMap weakHashMap2 = o0.f6329a;
                childAt.setImportantForAccessibility(1);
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
        if (this.f1352k) {
            return;
        }
        super.requestLayout();
    }

    public void setDrawerElevation(float f2) {
        this.f1344a = f2;
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            View childAt = getChildAt(i7);
            if (k(childAt)) {
                float f10 = this.f1344a;
                WeakHashMap weakHashMap = o0.f6329a;
                f0.s(childAt, f10);
            }
        }
    }

    @Deprecated
    public void setDrawerListener(p0.b bVar) {
        if (bVar != null) {
            if (this.f1359r == null) {
                this.f1359r = new ArrayList();
            }
            this.f1359r.add(bVar);
        }
    }

    public void setDrawerLockMode(int i7) {
        m(i7, 3);
        m(i7, 5);
    }

    public void setScrimColor(int i7) {
        this.f1346c = i7;
        invalidate();
    }

    public void setStatusBarBackground(Drawable drawable) {
        this.f1362u = drawable;
        invalidate();
    }

    public void setStatusBarBackgroundColor(int i7) {
        this.f1362u = new ColorDrawable(i7);
        invalidate();
    }

    public DrawerLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.drawerLayoutStyle);
    }

    public DrawerLayout(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        new m(2);
        this.f1346c = -1728053248;
        this.f1347e = new Paint();
        this.f1353l = true;
        this.f1354m = 3;
        this.f1355n = 3;
        this.f1356o = 3;
        this.f1357p = 3;
        this.A = new b(this);
        setDescendantFocusability(262144);
        float f2 = getResources().getDisplayMetrics().density;
        this.f1345b = (int) ((64.0f * f2) + 0.5f);
        float f10 = f2 * 400.0f;
        d dVar = new d(this, 3);
        this.f1350h = dVar;
        d dVar2 = new d(this, 5);
        this.f1351i = dVar2;
        e eVar = new e(getContext(), this, dVar);
        eVar.f7454b = (int) (eVar.f7454b * 1.0f);
        this.f1348f = eVar;
        eVar.f7467q = 1;
        eVar.f7464n = f10;
        dVar.f8108b = eVar;
        e eVar2 = new e(getContext(), this, dVar2);
        eVar2.f7454b = (int) (1.0f * eVar2.f7454b);
        this.f1349g = eVar2;
        eVar2.f7467q = 2;
        eVar2.f7464n = f10;
        dVar2.f8108b = eVar2;
        setFocusableInTouchMode(true);
        WeakHashMap weakHashMap = o0.f6329a;
        setImportantForAccessibility(1);
        o0.j(this, new com.google.android.material.button.e(this));
        setMotionEventSplittingEnabled(false);
        if (getFitsSystemWindows()) {
            setOnApplyWindowInsetsListener(new p0.a());
            setSystemUiVisibility(1280);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(B);
            try {
                this.f1362u = typedArrayObtainStyledAttributes.getDrawable(0);
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, R$styleable.DrawerLayout, i7, 0);
        try {
            int i10 = R$styleable.DrawerLayout_elevation;
            if (typedArrayObtainStyledAttributes2.hasValue(i10)) {
                this.f1344a = typedArrayObtainStyledAttributes2.getDimension(i10, 0.0f);
            } else {
                this.f1344a = getResources().getDimension(R$dimen.def_drawer_elevation);
            }
            typedArrayObtainStyledAttributes2.recycle();
            this.f1365x = new ArrayList();
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes2.recycle();
            throw th2;
        }
    }

    public void setStatusBarBackground(int i7) {
        this.f1362u = i7 != 0 ? y.a.b(getContext(), i7) : null;
        invalidate();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        c cVar = new c(context, attributeSet);
        cVar.f8104a = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C);
        cVar.f8104a = typedArrayObtainStyledAttributes.getInt(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return cVar;
    }
}
