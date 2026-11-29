package androidx.coordinatorlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.R$attr;
import androidx.coordinatorlayout.R$style;
import androidx.coordinatorlayout.R$styleable;
import androidx.customview.view.AbsSavedState;
import androidx.emoji2.text.t;
import h0.d;
import i0.d0;
import i0.f0;
import i0.i1;
import i0.o0;
import i0.r;
import i0.s;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;
import l.l;
import n6.k;
import r8.n0;
import v.b;
import v.c;
import v.e;
import v.f;

/* JADX INFO: loaded from: classes.dex */
public class CoordinatorLayout extends ViewGroup implements r, s {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final String f1232u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final Class[] f1233v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final ThreadLocal f1234w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final androidx.viewpager2.widget.a f1235x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final d f1236y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f1237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t f1238b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f1239c;
    public final ArrayList d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Paint f1240e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f1241f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f1242g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1243h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f1244i;
    public final int[] j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public View f1245k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public View f1246l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public k f1247m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f1248n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public i1 f1249o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f1250p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Drawable f1251q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ViewGroup.OnHierarchyChangeListener f1252r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public n0 f1253s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final i0.t f1254t;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public SparseArray f1255a;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            int i7 = parcel.readInt();
            int[] iArr = new int[i7];
            parcel.readIntArray(iArr);
            Parcelable[] parcelableArray = parcel.readParcelableArray(classLoader);
            this.f1255a = new SparseArray(i7);
            for (int i10 = 0; i10 < i7; i10++) {
                this.f1255a.append(iArr[i10], parcelableArray[i10]);
            }
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i7) {
            super.writeToParcel(parcel, i7);
            SparseArray sparseArray = this.f1255a;
            int size = sparseArray != null ? sparseArray.size() : 0;
            parcel.writeInt(size);
            int[] iArr = new int[size];
            Parcelable[] parcelableArr = new Parcelable[size];
            for (int i10 = 0; i10 < size; i10++) {
                iArr[i10] = this.f1255a.keyAt(i10);
                parcelableArr[i10] = (Parcelable) this.f1255a.valueAt(i10);
            }
            parcel.writeIntArray(iArr);
            parcel.writeParcelableArray(parcelableArr, i7);
        }
    }

    static {
        Package r5 = CoordinatorLayout.class.getPackage();
        f1232u = r5 != null ? r5.getName() : null;
        f1235x = new androidx.viewpager2.widget.a(6);
        f1233v = new Class[]{Context.class, AttributeSet.class};
        f1234w = new ThreadLocal();
        f1236y = new d(12);
    }

    public CoordinatorLayout(Context context) {
        this(context, null);
    }

    public static void B(View view, int i7) {
        e eVar = (e) view.getLayoutParams();
        int i10 = eVar.f9697i;
        if (i10 != i7) {
            WeakHashMap weakHashMap = o0.f6329a;
            view.offsetLeftAndRight(i7 - i10);
            eVar.f9697i = i7;
        }
    }

    public static void C(View view, int i7) {
        e eVar = (e) view.getLayoutParams();
        int i10 = eVar.j;
        if (i10 != i7) {
            WeakHashMap weakHashMap = o0.f6329a;
            view.offsetTopAndBottom(i7 - i10);
            eVar.j = i7;
        }
    }

    public static Rect k() {
        Rect rect = (Rect) f1236y.a();
        return rect == null ? new Rect() : rect;
    }

    public static void r(int i7, Rect rect, Rect rect2, e eVar, int i10, int i11) {
        int iWidth;
        int iHeight;
        int i12 = eVar.f9692c;
        if (i12 == 0) {
            i12 = 17;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(i12, i7);
        int i13 = eVar.d;
        if ((i13 & 7) == 0) {
            i13 |= 8388611;
        }
        if ((i13 & 112) == 0) {
            i13 |= 48;
        }
        int absoluteGravity2 = Gravity.getAbsoluteGravity(i13, i7);
        int i14 = absoluteGravity & 7;
        int i15 = absoluteGravity & 112;
        int i16 = absoluteGravity2 & 7;
        int i17 = absoluteGravity2 & 112;
        if (i16 != 1) {
            iWidth = i16 != 5 ? rect.left : rect.right;
        } else {
            iWidth = rect.left + (rect.width() / 2);
        }
        if (i17 != 16) {
            iHeight = i17 != 80 ? rect.top : rect.bottom;
        } else {
            iHeight = rect.top + (rect.height() / 2);
        }
        if (i14 == 1) {
            iWidth -= i10 / 2;
        } else if (i14 != 5) {
            iWidth -= i10;
        }
        if (i15 == 16) {
            iHeight -= i11 / 2;
        } else if (i15 != 80) {
            iHeight -= i11;
        }
        rect2.set(iWidth, iHeight, i10 + iWidth, i11 + iHeight);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static e t(View view) {
        e eVar = (e) view.getLayoutParams();
        if (!eVar.f9691b) {
            if (view instanceof v.a) {
                b behavior = ((v.a) view).getBehavior();
                if (behavior == null) {
                    Log.e("CoordinatorLayout", "Attached behavior class is null");
                }
                b bVar = eVar.f9690a;
                if (bVar != behavior) {
                    if (bVar != null) {
                        bVar.onDetachedFromLayoutParams();
                    }
                    eVar.f9690a = behavior;
                    eVar.f9705r = null;
                    eVar.f9691b = true;
                    if (behavior != null) {
                        behavior.onAttachedToLayoutParams(eVar);
                    }
                }
                eVar.f9691b = true;
                return eVar;
            }
            c cVar = null;
            for (Class<?> superclass = view.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
                cVar = (c) superclass.getAnnotation(c.class);
                if (cVar != null) {
                    break;
                }
            }
            if (cVar != null) {
                try {
                    b bVar2 = (b) cVar.value().getDeclaredConstructor(null).newInstance(null);
                    b bVar3 = eVar.f9690a;
                    if (bVar3 != bVar2) {
                        if (bVar3 != null) {
                            bVar3.onDetachedFromLayoutParams();
                        }
                        eVar.f9690a = bVar2;
                        eVar.f9705r = null;
                        eVar.f9691b = true;
                        if (bVar2 != null) {
                            bVar2.onAttachedToLayoutParams(eVar);
                        }
                    }
                } catch (Exception e10) {
                    Log.e("CoordinatorLayout", "Default behavior class " + cVar.value().getName() + " could not be instantiated. Did you forget a default constructor?", e10);
                }
            }
            eVar.f9691b = true;
        }
        return eVar;
    }

    public final void A(boolean z10) {
        int childCount = getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            b bVar = ((e) childAt.getLayoutParams()).f9690a;
            if (bVar != null) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                if (z10) {
                    bVar.onInterceptTouchEvent(this, childAt, motionEventObtain);
                } else {
                    bVar.onTouchEvent(this, childAt, motionEventObtain);
                }
                motionEventObtain.recycle();
            }
        }
        for (int i10 = 0; i10 < childCount; i10++) {
            ((e) getChildAt(i10).getLayoutParams()).f9700m = false;
        }
        this.f1245k = null;
        this.f1243h = false;
    }

    public final void D() {
        WeakHashMap weakHashMap = o0.f6329a;
        if (!getFitsSystemWindows()) {
            f0.u(this, null);
            return;
        }
        if (this.f1253s == null) {
            this.f1253s = new n0(this);
        }
        f0.u(this, this.f1253s);
        setSystemUiVisibility(1280);
    }

    @Override // i0.r
    public final void a(View view, View view2, int i7, int i10) {
        b bVar;
        CoordinatorLayout coordinatorLayout;
        View view3;
        View view4;
        int i11;
        int i12;
        i0.t tVar = this.f1254t;
        if (i10 == 1) {
            tVar.f6337b = i7;
        } else {
            tVar.f6336a = i7;
        }
        this.f1246l = view2;
        int childCount = getChildCount();
        int i13 = 0;
        while (i13 < childCount) {
            View childAt = this.getChildAt(i13);
            e eVar = (e) childAt.getLayoutParams();
            if (eVar.a(i10) && (bVar = eVar.f9690a) != null) {
                coordinatorLayout = this;
                view3 = view;
                view4 = view2;
                i11 = i7;
                i12 = i10;
                bVar.onNestedScrollAccepted(coordinatorLayout, childAt, view3, view4, i11, i12);
            } else {
                coordinatorLayout = this;
                view3 = view;
                view4 = view2;
                i11 = i7;
                i12 = i10;
            }
            i13++;
            this = coordinatorLayout;
            view = view3;
            view2 = view4;
            i7 = i11;
            i10 = i12;
        }
    }

    @Override // i0.r
    public final void b(View view, int i7) {
        i0.t tVar = this.f1254t;
        if (i7 == 1) {
            tVar.f6337b = 0;
        } else {
            tVar.f6336a = 0;
        }
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            e eVar = (e) childAt.getLayoutParams();
            if (eVar.a(i7)) {
                b bVar = eVar.f9690a;
                if (bVar != null) {
                    bVar.onStopNestedScroll(this, childAt, view, i7);
                }
                if (i7 == 0) {
                    eVar.f9701n = false;
                } else if (i7 == 1) {
                    eVar.f9702o = false;
                }
                eVar.f9703p = false;
            }
        }
        this.f1246l = null;
    }

    @Override // i0.r
    public final void c(View view, int i7, int i10, int[] iArr, int i11) {
        b bVar;
        int childCount = getChildCount();
        boolean z10 = false;
        int iMax = 0;
        int iMax2 = 0;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                if (eVar.a(i11) && (bVar = eVar.f9690a) != null) {
                    int[] iArr2 = this.f1241f;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    bVar.onNestedPreScroll(this, childAt, view, i7, i10, iArr2, i11);
                    int[] iArr3 = this.f1241f;
                    iMax = i7 > 0 ? Math.max(iMax, iArr3[0]) : Math.min(iMax, iArr3[0]);
                    iMax2 = i10 > 0 ? Math.max(iMax2, iArr3[1]) : Math.min(iMax2, iArr3[1]);
                    z10 = true;
                }
            }
        }
        iArr[0] = iMax;
        iArr[1] = iMax2;
        if (z10) {
            v(1);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof e) && super.checkLayoutParams(layoutParams);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0091  */
    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        e eVar = (e) view.getLayoutParams();
        b bVar = eVar.f9690a;
        if (bVar != null) {
            float scrimOpacity = bVar.getScrimOpacity(this, view);
            if (scrimOpacity > 0.0f) {
                if (this.f1240e == null) {
                    this.f1240e = new Paint();
                }
                this.f1240e.setColor(eVar.f9690a.getScrimColor(this, view));
                Paint paint = this.f1240e;
                int iRound = Math.round(scrimOpacity * 255.0f);
                if (iRound < 0) {
                    iRound = 0;
                } else if (iRound > 255) {
                    iRound = 255;
                }
                paint.setAlpha(iRound);
                int iSave = canvas.save();
                if (view.isOpaque()) {
                    canvas.clipRect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), Region.Op.DIFFERENCE);
                }
                canvas.drawRect(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom(), this.f1240e);
                canvas.restoreToCount(iSave);
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f1251q;
        if ((drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState)) {
            invalidate();
        }
    }

    @Override // i0.s
    public final void g(View view, int i7, int i10, int i11, int i12, int i13, int[] iArr) {
        b bVar;
        int childCount = getChildCount();
        boolean z10 = false;
        int iMax = 0;
        int iMax2 = 0;
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                if (eVar.a(i13) && (bVar = eVar.f9690a) != null) {
                    int[] iArr2 = this.f1241f;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    bVar.onNestedScroll(this, childAt, view, i7, i10, i11, i12, i13, iArr2);
                    int[] iArr3 = this.f1241f;
                    iMax = i11 > 0 ? Math.max(iMax, iArr3[0]) : Math.min(iMax, iArr3[0]);
                    iMax2 = i12 > 0 ? Math.max(iMax2, iArr3[1]) : Math.min(iMax2, iArr3[1]);
                    z10 = true;
                }
            }
        }
        iArr[0] = iArr[0] + iMax;
        iArr[1] = iArr[1] + iMax2;
        if (z10) {
            v(1);
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new e();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new e(getContext(), attributeSet);
    }

    public final List<View> getDependencySortedChildren() {
        z();
        return Collections.unmodifiableList(this.f1237a);
    }

    public final i1 getLastWindowInsets() {
        return this.f1249o;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        i0.t tVar = this.f1254t;
        return tVar.f6337b | tVar.f6336a;
    }

    public Drawable getStatusBarBackground() {
        return this.f1251q;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingBottom() + getPaddingTop());
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingRight() + getPaddingLeft());
    }

    @Override // i0.r
    public final void i(View view, int i7, int i10, int i11, int i12, int i13) {
        g(view, i7, i10, i11, i12, 0, this.f1242g);
    }

    @Override // i0.r
    public final boolean j(View view, View view2, int i7, int i10) {
        int childCount = getChildCount();
        boolean z10 = false;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                b bVar = eVar.f9690a;
                if (bVar != null) {
                    boolean zOnStartNestedScroll = bVar.onStartNestedScroll(this, childAt, view, view2, i7, i10);
                    z10 |= zOnStartNestedScroll;
                    if (i10 == 0) {
                        eVar.f9701n = zOnStartNestedScroll;
                    } else if (i10 == 1) {
                        eVar.f9702o = zOnStartNestedScroll;
                    }
                } else if (i10 == 0) {
                    eVar.f9701n = false;
                } else if (i10 == 1) {
                    eVar.f9702o = false;
                }
            }
        }
        return z10;
    }

    public final void l(e eVar, Rect rect, int i7, int i10) {
        int width = getWidth();
        int height = getHeight();
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) eVar).leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i7) - ((ViewGroup.MarginLayoutParams) eVar).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) eVar).topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i10) - ((ViewGroup.MarginLayoutParams) eVar).bottomMargin));
        rect.set(iMax, iMax2, i7 + iMax, i10 + iMax2);
    }

    public final void m(View view) {
        List list = (List) ((l) this.f1238b.f1414c).getOrDefault(view, null);
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i7 = 0; i7 < list.size(); i7++) {
            View view2 = (View) list.get(i7);
            b bVar = ((e) view2.getLayoutParams()).f9690a;
            if (bVar != null) {
                bVar.onDependentViewChanged(this, view2, view);
            }
        }
    }

    public final void n(View view, Rect rect, boolean z10) {
        if (view.isLayoutRequested() || view.getVisibility() == 8) {
            rect.setEmpty();
        } else if (z10) {
            q(view, rect);
        } else {
            rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
    }

    public final ArrayList o(View view) {
        l lVar = (l) this.f1238b.f1414c;
        int i7 = lVar.f6872c;
        ArrayList arrayList = null;
        for (int i10 = 0; i10 < i7; i10++) {
            ArrayList arrayList2 = (ArrayList) lVar.l(i10);
            if (arrayList2 != null && arrayList2.contains(view)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(lVar.h(i10));
            }
        }
        ArrayList arrayList3 = this.d;
        arrayList3.clear();
        if (arrayList != null) {
            arrayList3.addAll(arrayList);
        }
        return arrayList3;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        A(false);
        if (this.f1248n) {
            if (this.f1247m == null) {
                this.f1247m = new k(2, this);
            }
            getViewTreeObserver().addOnPreDrawListener(this.f1247m);
        }
        if (this.f1249o == null) {
            WeakHashMap weakHashMap = o0.f6329a;
            if (getFitsSystemWindows()) {
                d0.c(this);
            }
        }
        this.f1244i = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        A(false);
        if (this.f1248n && this.f1247m != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f1247m);
        }
        View view = this.f1246l;
        if (view != null) {
            b(view, 0);
        }
        this.f1244i = false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.f1250p || this.f1251q == null) {
            return;
        }
        i1 i1Var = this.f1249o;
        int iD = i1Var != null ? i1Var.d() : 0;
        if (iD > 0) {
            this.f1251q.setBounds(0, 0, getWidth(), iD);
            this.f1251q.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            A(true);
        }
        boolean zY = y(motionEvent, 0);
        if (actionMasked != 1 && actionMasked != 3) {
            return zY;
        }
        A(true);
        return zY;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i7, int i10, int i11, int i12) {
        b bVar;
        WeakHashMap weakHashMap = o0.f6329a;
        int layoutDirection = getLayoutDirection();
        ArrayList arrayList = this.f1237a;
        int size = arrayList.size();
        for (int i13 = 0; i13 < size; i13++) {
            View view = (View) arrayList.get(i13);
            if (view.getVisibility() != 8 && ((bVar = ((e) view.getLayoutParams()).f9690a) == null || !bVar.onLayoutChild(this, view, layoutDirection))) {
                w(view, layoutDirection);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:71:0x0157  */
    /* JADX WARN: Code duplicated, block: B:74:0x015f  */
    /* JADX WARN: Code duplicated, block: B:77:0x018a  */
    /* JADX WARN: Code duplicated, block: B:78:0x018d  */
    @Override // android.view.View
    public final void onMeasure(int i7, int i10) {
        boolean z10;
        int i11;
        int i12;
        int iMax;
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        b bVar;
        int i13;
        View view;
        int i14;
        int i15;
        int i16;
        int i17;
        boolean z11;
        ArrayList arrayList;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        boolean zOnMeasureChild;
        CoordinatorLayout coordinatorLayout = this;
        boolean z12 = true;
        coordinatorLayout.z();
        int childCount = coordinatorLayout.getChildCount();
        int i23 = 0;
        loop0: while (true) {
            if (i23 >= childCount) {
                z10 = false;
                break;
            }
            View childAt = coordinatorLayout.getChildAt(i23);
            l lVar = (l) coordinatorLayout.f1238b.f1414c;
            int i24 = lVar.f6872c;
            for (int i25 = 0; i25 < i24; i25++) {
                ArrayList arrayList2 = (ArrayList) lVar.l(i25);
                if (arrayList2 != null && arrayList2.contains(childAt)) {
                    z10 = true;
                    break loop0;
                }
            }
            i23++;
        }
        if (z10 != coordinatorLayout.f1248n) {
            if (z10) {
                if (coordinatorLayout.f1244i) {
                    if (coordinatorLayout.f1247m == null) {
                        coordinatorLayout.f1247m = new k(2, coordinatorLayout);
                    }
                    coordinatorLayout.getViewTreeObserver().addOnPreDrawListener(coordinatorLayout.f1247m);
                }
                coordinatorLayout.f1248n = true;
            } else {
                if (coordinatorLayout.f1244i && coordinatorLayout.f1247m != null) {
                    coordinatorLayout.getViewTreeObserver().removeOnPreDrawListener(coordinatorLayout.f1247m);
                }
                coordinatorLayout.f1248n = false;
            }
        }
        int paddingLeft = coordinatorLayout.getPaddingLeft();
        int paddingTop = coordinatorLayout.getPaddingTop();
        int paddingRight = coordinatorLayout.getPaddingRight();
        int paddingBottom = coordinatorLayout.getPaddingBottom();
        WeakHashMap weakHashMap = o0.f6329a;
        int layoutDirection = coordinatorLayout.getLayoutDirection();
        boolean z13 = layoutDirection == 1;
        int mode = View.MeasureSpec.getMode(i7);
        int size = View.MeasureSpec.getSize(i7);
        int mode2 = View.MeasureSpec.getMode(i10);
        int size2 = View.MeasureSpec.getSize(i10);
        int i26 = paddingLeft + paddingRight;
        int i27 = paddingTop + paddingBottom;
        int suggestedMinimumWidth = coordinatorLayout.getSuggestedMinimumWidth();
        int suggestedMinimumHeight = coordinatorLayout.getSuggestedMinimumHeight();
        boolean z14 = coordinatorLayout.f1249o != null && coordinatorLayout.getFitsSystemWindows();
        ArrayList arrayList3 = coordinatorLayout.f1237a;
        int size3 = arrayList3.size();
        int i28 = 0;
        int iCombineMeasuredStates = 0;
        while (i28 < size3) {
            View view2 = (View) arrayList3.get(i28);
            boolean z15 = z12;
            if (view2.getVisibility() == 8) {
                arrayList = arrayList3;
                i14 = size3;
                i22 = i28;
                i15 = paddingLeft;
                i16 = paddingRight;
                z11 = false;
            } else {
                e eVar = (e) view2.getLayoutParams();
                int i29 = eVar.f9693e;
                if (i29 < 0 || mode == 0) {
                    i11 = suggestedMinimumWidth;
                    i12 = suggestedMinimumHeight;
                } else {
                    int iS = coordinatorLayout.s(i29);
                    i11 = suggestedMinimumWidth;
                    int i30 = eVar.f9692c;
                    if (i30 == 0) {
                        i30 = 8388661;
                    }
                    int absoluteGravity = Gravity.getAbsoluteGravity(i30, layoutDirection) & 7;
                    i12 = suggestedMinimumHeight;
                    if ((absoluteGravity == 3 && !z13) || (absoluteGravity == 5 && z13)) {
                        iMax = Math.max(0, (size - paddingRight) - iS);
                    } else if ((absoluteGravity == 5 && !z13) || (absoluteGravity == 3 && z13)) {
                        iMax = Math.max(0, iS - paddingLeft);
                    }
                    if (z14 || view2.getFitsSystemWindows()) {
                        iMakeMeasureSpec = i7;
                        iMakeMeasureSpec2 = i10;
                    } else {
                        int iC = coordinatorLayout.f1249o.c() + coordinatorLayout.f1249o.b();
                        int iA = coordinatorLayout.f1249o.a() + coordinatorLayout.f1249o.d();
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size - iC, mode);
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size2 - iA, mode2);
                    }
                    bVar = eVar.f9690a;
                    if (bVar != null) {
                        int i31 = size3;
                        int i32 = iMax;
                        i14 = i31;
                        i15 = paddingLeft;
                        i18 = iCombineMeasuredStates;
                        z11 = false;
                        i16 = paddingRight;
                        i17 = i12;
                        arrayList = arrayList3;
                        int i33 = iMakeMeasureSpec;
                        i21 = i11;
                        i22 = i28;
                        int i34 = iMakeMeasureSpec2;
                        zOnMeasureChild = bVar.onMeasureChild(this, view2, i33, i32, i34, 0);
                        view = view2;
                        i20 = i33;
                        i19 = i32;
                        i13 = i34;
                        if (!zOnMeasureChild) {
                            coordinatorLayout = this;
                        }
                        int iMax2 = Math.max(i21, view.getMeasuredWidth() + i26 + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin);
                        int iMax3 = Math.max(i17, view.getMeasuredHeight() + i27 + ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
                        iCombineMeasuredStates = View.combineMeasuredStates(i18, view.getMeasuredState());
                        suggestedMinimumWidth = iMax2;
                        suggestedMinimumHeight = iMax3;
                    } else {
                        int i35 = size3;
                        i13 = iMakeMeasureSpec2;
                        view = view2;
                        i14 = i35;
                        i15 = paddingLeft;
                        i16 = paddingRight;
                        i17 = i12;
                        z11 = false;
                        arrayList = arrayList3;
                        i18 = iCombineMeasuredStates;
                        i19 = iMax;
                        i20 = iMakeMeasureSpec;
                        i21 = i11;
                        i22 = i28;
                    }
                    coordinatorLayout = this;
                    coordinatorLayout.measureChildWithMargins(view, i20, i19, i13, 0);
                    int iMax4 = Math.max(i21, view.getMeasuredWidth() + i26 + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin);
                    int iMax5 = Math.max(i17, view.getMeasuredHeight() + i27 + ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
                    iCombineMeasuredStates = View.combineMeasuredStates(i18, view.getMeasuredState());
                    suggestedMinimumWidth = iMax4;
                    suggestedMinimumHeight = iMax5;
                }
                iMax = 0;
                if (z14) {
                    iMakeMeasureSpec = i7;
                    iMakeMeasureSpec2 = i10;
                } else {
                    iMakeMeasureSpec = i7;
                    iMakeMeasureSpec2 = i10;
                }
                bVar = eVar.f9690a;
                if (bVar != null) {
                    int i36 = size3;
                    int i37 = iMax;
                    i14 = i36;
                    i15 = paddingLeft;
                    i18 = iCombineMeasuredStates;
                    z11 = false;
                    i16 = paddingRight;
                    i17 = i12;
                    arrayList = arrayList3;
                    int i38 = iMakeMeasureSpec;
                    i21 = i11;
                    i22 = i28;
                    int i39 = iMakeMeasureSpec2;
                    zOnMeasureChild = bVar.onMeasureChild(this, view2, i38, i37, i39, 0);
                    view = view2;
                    i20 = i38;
                    i19 = i37;
                    i13 = i39;
                    if (!zOnMeasureChild) {
                        coordinatorLayout = this;
                    }
                    int iMax6 = Math.max(i21, view.getMeasuredWidth() + i26 + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin);
                    int iMax7 = Math.max(i17, view.getMeasuredHeight() + i27 + ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
                    iCombineMeasuredStates = View.combineMeasuredStates(i18, view.getMeasuredState());
                    suggestedMinimumWidth = iMax6;
                    suggestedMinimumHeight = iMax7;
                } else {
                    int i310 = size3;
                    i13 = iMakeMeasureSpec2;
                    view = view2;
                    i14 = i310;
                    i15 = paddingLeft;
                    i16 = paddingRight;
                    i17 = i12;
                    z11 = false;
                    arrayList = arrayList3;
                    i18 = iCombineMeasuredStates;
                    i19 = iMax;
                    i20 = iMakeMeasureSpec;
                    i21 = i11;
                    i22 = i28;
                }
                coordinatorLayout = this;
                coordinatorLayout.measureChildWithMargins(view, i20, i19, i13, 0);
                int iMax8 = Math.max(i21, view.getMeasuredWidth() + i26 + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin);
                int iMax9 = Math.max(i17, view.getMeasuredHeight() + i27 + ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
                iCombineMeasuredStates = View.combineMeasuredStates(i18, view.getMeasuredState());
                suggestedMinimumWidth = iMax8;
                suggestedMinimumHeight = iMax9;
            }
            i28 = i22 + 1;
            size3 = i14;
            z12 = z15;
            arrayList3 = arrayList;
            paddingLeft = i15;
            paddingRight = i16;
        }
        int i40 = iCombineMeasuredStates;
        coordinatorLayout.setMeasuredDimension(View.resolveSizeAndState(suggestedMinimumWidth, i7, (-16777216) & i40), View.resolveSizeAndState(suggestedMinimumHeight, i10, i40 << 16));
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0015  */
    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f2, float f10, boolean z10) {
        b bVar;
        CoordinatorLayout coordinatorLayout;
        View view2;
        float f11;
        float f12;
        boolean z11;
        int childCount = getChildCount();
        int i7 = 0;
        boolean zOnNestedFling = false;
        while (i7 < childCount) {
            View childAt = this.getChildAt(i7);
            if (childAt.getVisibility() == 8) {
                coordinatorLayout = this;
                view2 = view;
                f11 = f2;
                f12 = f10;
                z11 = z10;
            } else {
                e eVar = (e) childAt.getLayoutParams();
                if (eVar.a(0) && (bVar = eVar.f9690a) != null) {
                    coordinatorLayout = this;
                    view2 = view;
                    f11 = f2;
                    f12 = f10;
                    z11 = z10;
                    zOnNestedFling |= bVar.onNestedFling(coordinatorLayout, childAt, view2, f11, f12, z11);
                } else {
                    coordinatorLayout = this;
                    view2 = view;
                    f11 = f2;
                    f12 = f10;
                    z11 = z10;
                }
            }
            i7++;
            this = coordinatorLayout;
            view = view2;
            f2 = f11;
            f10 = f12;
            z10 = z11;
        }
        CoordinatorLayout coordinatorLayout2 = this;
        if (zOnNestedFling) {
            coordinatorLayout2.v(1);
        }
        return zOnNestedFling;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0015  */
    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f2, float f10) {
        b bVar;
        CoordinatorLayout coordinatorLayout;
        View view2;
        float f11;
        float f12;
        int childCount = getChildCount();
        int i7 = 0;
        boolean zOnNestedPreFling = false;
        while (i7 < childCount) {
            View childAt = this.getChildAt(i7);
            if (childAt.getVisibility() == 8) {
                coordinatorLayout = this;
                view2 = view;
                f11 = f2;
                f12 = f10;
            } else {
                e eVar = (e) childAt.getLayoutParams();
                if (eVar.a(0) && (bVar = eVar.f9690a) != null) {
                    coordinatorLayout = this;
                    view2 = view;
                    f11 = f2;
                    f12 = f10;
                    zOnNestedPreFling |= bVar.onNestedPreFling(coordinatorLayout, childAt, view2, f11, f12);
                } else {
                    coordinatorLayout = this;
                    view2 = view;
                    f11 = f2;
                    f12 = f10;
                }
            }
            i7++;
            this = coordinatorLayout;
            view = view2;
            f2 = f11;
            f10 = f12;
        }
        return zOnNestedPreFling;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i7, int i10, int[] iArr) {
        c(view, i7, i10, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i7, int i10, int i11, int i12) {
        i(view, i7, i10, i11, i12, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i7) {
        a(view, view2, i7, 0);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        SparseArray sparseArray = savedState.f1255a;
        int childCount = getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            int id = childAt.getId();
            b bVar = t(childAt).f9690a;
            if (id != -1 && bVar != null && (parcelable2 = (Parcelable) sparseArray.get(id)) != null) {
                bVar.onRestoreInstanceState(this, childAt, parcelable2);
            }
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        SparseArray sparseArray = new SparseArray();
        int childCount = getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            int id = childAt.getId();
            b bVar = ((e) childAt.getLayoutParams()).f9690a;
            if (id != -1 && bVar != null && (parcelableOnSaveInstanceState = bVar.onSaveInstanceState(this, childAt)) != null) {
                sparseArray.append(id, parcelableOnSaveInstanceState);
            }
        }
        savedState.f1255a = sparseArray;
        return savedState;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i7) {
        return j(view, view2, i7, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        b(view, 0);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002f  */
    /* JADX WARN: Code duplicated, block: B:15:0x0035 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:16:0x0037  */
    /* JADX WARN: Code duplicated, block: B:18:0x004a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015 A[PHI: r3
      0x0015: PHI (r3v4 boolean) = (r3v2 boolean), (r3v5 boolean) binds: [B:10:0x0022, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zY;
        boolean zOnTouchEvent;
        MotionEvent motionEventObtain;
        int actionMasked = motionEvent.getActionMasked();
        if (this.f1245k == null) {
            zY = y(motionEvent, 1);
            if (!zY) {
                zOnTouchEvent = false;
            }
            motionEventObtain = null;
            if (this.f1245k == null) {
                zOnTouchEvent |= super.onTouchEvent(motionEvent);
            } else if (zY) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                super.onTouchEvent(motionEventObtain);
            }
            if (motionEventObtain != null) {
                motionEventObtain.recycle();
            }
            if (actionMasked == 1 && actionMasked != 3) {
                return zOnTouchEvent;
            }
            A(false);
            return zOnTouchEvent;
        }
        zY = false;
        b bVar = ((e) this.f1245k.getLayoutParams()).f9690a;
        if (bVar != null) {
            zOnTouchEvent = bVar.onTouchEvent(this, this.f1245k, motionEvent);
        } else {
            zOnTouchEvent = false;
        }
        motionEventObtain = null;
        if (this.f1245k == null) {
            zOnTouchEvent |= super.onTouchEvent(motionEvent);
        } else if (zY) {
            long jUptimeMillis2 = SystemClock.uptimeMillis();
            motionEventObtain = MotionEvent.obtain(jUptimeMillis2, jUptimeMillis2, 3, 0.0f, 0.0f, 0);
            super.onTouchEvent(motionEventObtain);
        }
        if (motionEventObtain != null) {
            motionEventObtain.recycle();
        }
        if (actionMasked == 1) {
        }
        A(false);
        return zOnTouchEvent;
    }

    public final ArrayList p(ViewGroup viewGroup) {
        List list = (List) ((l) this.f1238b.f1414c).getOrDefault(viewGroup, null);
        ArrayList arrayList = this.d;
        arrayList.clear();
        if (list != null) {
            arrayList.addAll(list);
        }
        return arrayList;
    }

    public final void q(View view, Rect rect) {
        ThreadLocal threadLocal = f.f9706a;
        rect.set(0, 0, view.getWidth(), view.getHeight());
        ThreadLocal threadLocal2 = f.f9706a;
        Matrix matrix = (Matrix) threadLocal2.get();
        if (matrix == null) {
            matrix = new Matrix();
            threadLocal2.set(matrix);
        } else {
            matrix.reset();
        }
        f.a(this, view, matrix);
        ThreadLocal threadLocal3 = f.f9707b;
        RectF rectF = (RectF) threadLocal3.get();
        if (rectF == null) {
            rectF = new RectF();
            threadLocal3.set(rectF);
        }
        rectF.set(rect);
        matrix.mapRect(rectF);
        rect.set((int) (rectF.left + 0.5f), (int) (rectF.top + 0.5f), (int) (rectF.right + 0.5f), (int) (rectF.bottom + 0.5f));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z10) {
        b bVar = ((e) view.getLayoutParams()).f9690a;
        if (bVar == null || !bVar.onRequestChildRectangleOnScreen(this, view, rect, z10)) {
            return super.requestChildRectangleOnScreen(view, rect, z10);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z10) {
        super.requestDisallowInterceptTouchEvent(z10);
        if (!z10 || this.f1243h) {
            return;
        }
        A(false);
        this.f1243h = true;
    }

    public final int s(int i7) {
        int[] iArr = this.j;
        if (iArr == null) {
            Log.e("CoordinatorLayout", "No keylines defined for " + this + " - attempted index lookup " + i7);
            return 0;
        }
        if (i7 >= 0 && i7 < iArr.length) {
            return iArr[i7];
        }
        Log.e("CoordinatorLayout", "Keyline index " + i7 + " out of range for " + this);
        return 0;
    }

    @Override // android.view.View
    public void setFitsSystemWindows(boolean z10) {
        super.setFitsSystemWindows(z10);
        D();
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f1252r = onHierarchyChangeListener;
    }

    public void setStatusBarBackground(Drawable drawable) {
        Drawable drawable2 = this.f1251q;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f1251q = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.f1251q.setState(getDrawableState());
                }
                Drawable drawable3 = this.f1251q;
                WeakHashMap weakHashMap = o0.f6329a;
                b0.b.b(drawable3, getLayoutDirection());
                this.f1251q.setVisible(getVisibility() == 0, false);
                this.f1251q.setCallback(this);
            }
            WeakHashMap weakHashMap2 = o0.f6329a;
            postInvalidateOnAnimation();
        }
    }

    public void setStatusBarBackgroundColor(int i7) {
        setStatusBarBackground(new ColorDrawable(i7));
    }

    public void setStatusBarBackgroundResource(int i7) {
        setStatusBarBackground(i7 != 0 ? y.a.b(getContext(), i7) : null);
    }

    @Override // android.view.View
    public void setVisibility(int i7) {
        super.setVisibility(i7);
        boolean z10 = i7 == 0;
        Drawable drawable = this.f1251q;
        if (drawable == null || drawable.isVisible() == z10) {
            return;
        }
        this.f1251q.setVisible(z10, false);
    }

    public final boolean u(View view, int i7, int i10) {
        d dVar = f1236y;
        Rect rectK = k();
        q(view, rectK);
        try {
            return rectK.contains(i7, i10);
        } finally {
            rectK.setEmpty();
            dVar.c(rectK);
        }
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0271  */
    /* JADX WARN: Code duplicated, block: B:33:0x00df  */
    public final void v(int i7) {
        Rect rect;
        int i10;
        Rect rect2;
        int i11;
        ArrayList arrayList;
        int i12;
        boolean zOnDependentViewChanged;
        boolean z10;
        boolean z11;
        int width;
        int i13;
        int i14;
        int i15;
        int height;
        int i16;
        int i17;
        int i18;
        Rect rect3;
        d dVar;
        b bVar;
        WeakHashMap weakHashMap = o0.f6329a;
        int layoutDirection = getLayoutDirection();
        ArrayList arrayList2 = this.f1237a;
        int size = arrayList2.size();
        Rect rectK = k();
        Rect rectK2 = k();
        Rect rectK3 = k();
        int i19 = 0;
        while (true) {
            d dVar2 = f1236y;
            if (i19 >= size) {
                Rect rect4 = rectK2;
                Rect rect5 = rectK3;
                rectK.setEmpty();
                dVar2.c(rectK);
                rect4.setEmpty();
                dVar2.c(rect4);
                rect5.setEmpty();
                dVar2.c(rect5);
                return;
            }
            View view = (View) arrayList2.get(i19);
            e eVar = (e) view.getLayoutParams();
            if (i7 != 0 || view.getVisibility() != 8) {
                int i20 = 0;
                while (i20 < i19) {
                    if (eVar.f9699l == ((View) arrayList2.get(i20))) {
                        e eVar2 = (e) view.getLayoutParams();
                        if (eVar2.f9698k != null) {
                            Rect rectK4 = k();
                            Rect rectK5 = k();
                            Rect rect6 = rectK3;
                            Rect rectK6 = k();
                            q(eVar2.f9698k, rectK4);
                            n(view, rectK5, false);
                            int measuredWidth = view.getMeasuredWidth();
                            d dVar3 = dVar2;
                            int measuredHeight = view.getMeasuredHeight();
                            dVar = dVar3;
                            r(layoutDirection, rectK4, rectK6, eVar2, measuredWidth, measuredHeight);
                            rect3 = rect6;
                            boolean z12 = (rectK6.left == rectK5.left && rectK6.top == rectK5.top) ? false : true;
                            l(eVar2, rectK6, measuredWidth, measuredHeight);
                            int i21 = rectK6.left - rectK5.left;
                            int i22 = rectK6.top - rectK5.top;
                            if (i21 != 0) {
                                WeakHashMap weakHashMap2 = o0.f6329a;
                                view.offsetLeftAndRight(i21);
                            }
                            if (i22 != 0) {
                                WeakHashMap weakHashMap3 = o0.f6329a;
                                view.offsetTopAndBottom(i22);
                            }
                            if (z12 && (bVar = eVar2.f9690a) != null) {
                                bVar.onDependentViewChanged(this, view, eVar2.f9698k);
                            }
                            rectK4.setEmpty();
                            dVar.c(rectK4);
                            rectK5.setEmpty();
                            dVar.c(rectK5);
                            rectK6.setEmpty();
                            dVar.c(rectK6);
                        } else {
                            rect3 = rectK3;
                            dVar = dVar2;
                        }
                    } else {
                        rect3 = rectK3;
                        dVar = dVar2;
                    }
                    dVar2 = dVar;
                    i20++;
                    rectK2 = rectK2;
                    i19 = i19;
                    arrayList2 = arrayList2;
                    size = size;
                    rectK3 = rect3;
                }
                ArrayList arrayList3 = arrayList2;
                rect = rectK2;
                Rect rect7 = rectK3;
                i10 = i19;
                h0.c cVar = dVar2;
                int i23 = size;
                n(view, rect, true);
                if (eVar.f9695g != 0 && !rect.isEmpty()) {
                    int absoluteGravity = Gravity.getAbsoluteGravity(eVar.f9695g, layoutDirection);
                    int i24 = absoluteGravity & 112;
                    if (i24 == 48) {
                        rectK.top = Math.max(rectK.top, rect.bottom);
                    } else if (i24 == 80) {
                        rectK.bottom = Math.max(rectK.bottom, getHeight() - rect.top);
                    }
                    int i25 = absoluteGravity & 7;
                    if (i25 == 3) {
                        rectK.left = Math.max(rectK.left, rect.right);
                    } else if (i25 == 5) {
                        rectK.right = Math.max(rectK.right, getWidth() - rect.left);
                    }
                }
                if (eVar.f9696h != 0 && view.getVisibility() == 0) {
                    WeakHashMap weakHashMap4 = o0.f6329a;
                    if (view.isLaidOut() && view.getWidth() > 0 && view.getHeight() > 0) {
                        e eVar3 = (e) view.getLayoutParams();
                        b bVar2 = eVar3.f9690a;
                        Rect rectK7 = k();
                        Rect rectK8 = k();
                        rectK8.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
                        if (bVar2 == null || !bVar2.getInsetDodgeRect(this, view, rectK7)) {
                            rectK7.set(rectK8);
                        } else if (!rectK8.contains(rectK7)) {
                            throw new IllegalArgumentException("Rect should be within the child's bounds. Rect:" + rectK7.toShortString() + " | Bounds:" + rectK8.toShortString());
                        }
                        rectK8.setEmpty();
                        cVar.c(rectK8);
                        if (rectK7.isEmpty()) {
                            rectK7.setEmpty();
                            cVar.c(rectK7);
                        } else {
                            int absoluteGravity2 = Gravity.getAbsoluteGravity(eVar3.f9696h, layoutDirection);
                            if ((absoluteGravity2 & 48) != 48 || (i17 = (rectK7.top - ((ViewGroup.MarginLayoutParams) eVar3).topMargin) - eVar3.j) >= (i18 = rectK.top)) {
                                z10 = false;
                            } else {
                                C(view, i18 - i17);
                                z10 = true;
                            }
                            if ((absoluteGravity2 & 80) == 80 && (height = ((getHeight() - rectK7.bottom) - ((ViewGroup.MarginLayoutParams) eVar3).bottomMargin) + eVar3.j) < (i16 = rectK.bottom)) {
                                C(view, height - i16);
                                z10 = true;
                            }
                            if (!z10) {
                                C(view, 0);
                            }
                            if ((absoluteGravity2 & 3) != 3 || (i14 = (rectK7.left - ((ViewGroup.MarginLayoutParams) eVar3).leftMargin) - eVar3.f9697i) >= (i15 = rectK.left)) {
                                z11 = false;
                            } else {
                                B(view, i15 - i14);
                                z11 = true;
                            }
                            if ((absoluteGravity2 & 5) == 5 && (width = ((getWidth() - rectK7.right) - ((ViewGroup.MarginLayoutParams) eVar3).rightMargin) + eVar3.f9697i) < (i13 = rectK.right)) {
                                B(view, width - i13);
                                z11 = true;
                            }
                            if (!z11) {
                                B(view, 0);
                            }
                            rectK7.setEmpty();
                            cVar.c(rectK7);
                        }
                    }
                }
                if (i7 != 2) {
                    rect2 = rect7;
                    rect2.set(((e) view.getLayoutParams()).f9704q);
                    if (rect2.equals(rect)) {
                        arrayList = arrayList3;
                        i11 = i23;
                    } else {
                        ((e) view.getLayoutParams()).f9704q.set(rect);
                    }
                } else {
                    rect2 = rect7;
                }
                int i26 = i10 + 1;
                i11 = i23;
                while (true) {
                    arrayList = arrayList3;
                    if (i26 >= i11) {
                        break;
                    }
                    View view2 = (View) arrayList.get(i26);
                    e eVar4 = (e) view2.getLayoutParams();
                    b bVar3 = eVar4.f9690a;
                    if (bVar3 == null || !bVar3.layoutDependsOn(this, view2, view)) {
                        i12 = 1;
                    } else if (i7 == 0 && eVar4.f9703p) {
                        eVar4.f9703p = false;
                        i12 = 1;
                    } else {
                        if (i7 != 2) {
                            zOnDependentViewChanged = bVar3.onDependentViewChanged(this, view2, view);
                        } else {
                            bVar3.onDependentViewRemoved(this, view2, view);
                            zOnDependentViewChanged = true;
                        }
                        i12 = 1;
                        if (i7 == 1) {
                            eVar4.f9703p = zOnDependentViewChanged;
                        }
                    }
                    i26 += i12;
                    arrayList3 = arrayList;
                }
            } else {
                int i27 = size;
                arrayList = arrayList2;
                i11 = i27;
                rect = rectK2;
                rect2 = rectK3;
                i10 = i19;
            }
            i19 = i10 + 1;
            ArrayList arrayList4 = arrayList;
            size = i11;
            arrayList2 = arrayList4;
            rectK3 = rect2;
            rectK2 = rect;
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f1251q;
    }

    public final void w(View view, int i7) {
        int i10;
        e eVar = (e) view.getLayoutParams();
        View view2 = eVar.f9698k;
        if (view2 == null && eVar.f9694f != -1) {
            throw new IllegalStateException("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
        }
        d dVar = f1236y;
        if (view2 != null) {
            Rect rectK = k();
            Rect rectK2 = k();
            try {
                q(view2, rectK);
                e eVar2 = (e) view.getLayoutParams();
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                r(i7, rectK, rectK2, eVar2, measuredWidth, measuredHeight);
                l(eVar2, rectK2, measuredWidth, measuredHeight);
                view.layout(rectK2.left, rectK2.top, rectK2.right, rectK2.bottom);
                return;
            } finally {
                rectK.setEmpty();
                dVar.c(rectK);
                rectK2.setEmpty();
                dVar.c(rectK2);
            }
        }
        int i11 = eVar.f9693e;
        if (i11 < 0) {
            e eVar3 = (e) view.getLayoutParams();
            Rect rectK3 = k();
            rectK3.set(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) eVar3).leftMargin, getPaddingTop() + ((ViewGroup.MarginLayoutParams) eVar3).topMargin, (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) eVar3).rightMargin, (getHeight() - getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) eVar3).bottomMargin);
            if (this.f1249o != null) {
                WeakHashMap weakHashMap = o0.f6329a;
                if (getFitsSystemWindows() && !view.getFitsSystemWindows()) {
                    rectK3.left = this.f1249o.b() + rectK3.left;
                    rectK3.top = this.f1249o.d() + rectK3.top;
                    rectK3.right -= this.f1249o.c();
                    rectK3.bottom -= this.f1249o.a();
                }
            }
            Rect rectK4 = k();
            int i12 = eVar3.f9692c;
            if ((i12 & 7) == 0) {
                i12 |= 8388611;
            }
            if ((i12 & 112) == 0) {
                i12 |= 48;
            }
            Gravity.apply(i12, view.getMeasuredWidth(), view.getMeasuredHeight(), rectK3, rectK4, i7);
            view.layout(rectK4.left, rectK4.top, rectK4.right, rectK4.bottom);
            rectK3.setEmpty();
            dVar.c(rectK3);
            rectK4.setEmpty();
            dVar.c(rectK4);
            return;
        }
        e eVar4 = (e) view.getLayoutParams();
        int i13 = eVar4.f9692c;
        if (i13 == 0) {
            i13 = 8388661;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(i13, i7);
        int i14 = absoluteGravity & 7;
        int i15 = absoluteGravity & 112;
        int width = getWidth();
        int height = getHeight();
        int measuredWidth2 = view.getMeasuredWidth();
        int measuredHeight2 = view.getMeasuredHeight();
        if (i7 == 1) {
            i11 = width - i11;
        }
        int iS = s(i11) - measuredWidth2;
        if (i14 == 1) {
            iS += measuredWidth2 / 2;
        } else if (i14 == 5) {
            iS += measuredWidth2;
        }
        if (i15 != 16) {
            i10 = i15 != 80 ? 0 : measuredHeight2;
        } else {
            i10 = measuredHeight2 / 2;
        }
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) eVar4).leftMargin, Math.min(iS, ((width - getPaddingRight()) - measuredWidth2) - ((ViewGroup.MarginLayoutParams) eVar4).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) eVar4).topMargin, Math.min(i10, ((height - getPaddingBottom()) - measuredHeight2) - ((ViewGroup.MarginLayoutParams) eVar4).bottomMargin));
        view.layout(iMax, iMax2, measuredWidth2 + iMax, measuredHeight2 + iMax2);
    }

    public final void x(View view, int i7, int i10, int i11, int i12) {
        measureChildWithMargins(view, i7, i10, i11, i12);
    }

    public final boolean y(MotionEvent motionEvent, int i7) {
        boolean zBlocksInteractionBelow;
        int actionMasked = motionEvent.getActionMasked();
        ArrayList arrayList = this.f1239c;
        arrayList.clear();
        boolean zIsChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
        int childCount = getChildCount();
        for (int i10 = childCount - 1; i10 >= 0; i10--) {
            arrayList.add(getChildAt(zIsChildrenDrawingOrderEnabled ? getChildDrawingOrder(childCount, i10) : i10));
        }
        androidx.viewpager2.widget.a aVar = f1235x;
        if (aVar != null) {
            Collections.sort(arrayList, aVar);
        }
        int size = arrayList.size();
        MotionEvent motionEventObtain = null;
        boolean zOnInterceptTouchEvent = false;
        boolean z10 = false;
        for (int i11 = 0; i11 < size; i11++) {
            View view = (View) arrayList.get(i11);
            e eVar = (e) view.getLayoutParams();
            b bVar = eVar.f9690a;
            if (!(zOnInterceptTouchEvent || z10) || actionMasked == 0) {
                if (!zOnInterceptTouchEvent && bVar != null) {
                    if (i7 == 0) {
                        zOnInterceptTouchEvent = bVar.onInterceptTouchEvent(this, view, motionEvent);
                    } else if (i7 == 1) {
                        zOnInterceptTouchEvent = bVar.onTouchEvent(this, view, motionEvent);
                    }
                    if (zOnInterceptTouchEvent) {
                        this.f1245k = view;
                    }
                }
                b bVar2 = eVar.f9690a;
                if (bVar2 == null) {
                    eVar.f9700m = false;
                }
                boolean z11 = eVar.f9700m;
                if (z11) {
                    zBlocksInteractionBelow = true;
                } else {
                    zBlocksInteractionBelow = (bVar2 != null ? bVar2.blocksInteractionBelow(this, view) : false) | z11;
                    eVar.f9700m = zBlocksInteractionBelow;
                }
                boolean z12 = zBlocksInteractionBelow && !z11;
                if (zBlocksInteractionBelow && !z12) {
                    break;
                }
                z10 = z12;
            } else if (bVar != null) {
                if (motionEventObtain == null) {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                }
                if (i7 == 0) {
                    bVar.onInterceptTouchEvent(this, view, motionEventObtain);
                } else if (i7 == 1) {
                    bVar.onTouchEvent(this, view, motionEventObtain);
                }
            }
        }
        arrayList.clear();
        return zOnInterceptTouchEvent;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0089 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x007c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x007e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0084  */
    /* JADX WARN: Code duplicated, block: B:39:0x0091  */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:40:0x0095
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public final void z() {
        /*
            Method dump skipped, instruction units count: 402
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.z():void");
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.coordinatorLayoutStyle);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof e) {
            return new e((e) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new e((ViewGroup.MarginLayoutParams) layoutParams) : new e(layoutParams);
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet, int i7) {
        TypedArray typedArrayObtainStyledAttributes;
        CoordinatorLayout coordinatorLayout;
        Context context2;
        super(context, attributeSet, i7);
        this.f1237a = new ArrayList();
        this.f1238b = new t(7);
        this.f1239c = new ArrayList();
        this.d = new ArrayList();
        this.f1241f = new int[2];
        this.f1242g = new int[2];
        this.f1254t = new i0.t();
        if (i7 == 0) {
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.CoordinatorLayout, 0, R$style.Widget_Support_CoordinatorLayout);
        } else {
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.CoordinatorLayout, i7, 0);
        }
        TypedArray typedArray = typedArrayObtainStyledAttributes;
        if (i7 == 0) {
            coordinatorLayout = this;
            context2 = context;
            coordinatorLayout.saveAttributeDataForStyleable(context2, R$styleable.CoordinatorLayout, attributeSet, typedArray, 0, R$style.Widget_Support_CoordinatorLayout);
        } else {
            coordinatorLayout = this;
            context2 = context;
            coordinatorLayout.saveAttributeDataForStyleable(context2, R$styleable.CoordinatorLayout, attributeSet, typedArray, i7, 0);
        }
        int resourceId = typedArray.getResourceId(R$styleable.CoordinatorLayout_keylines, 0);
        if (resourceId != 0) {
            Resources resources = context2.getResources();
            int[] intArray = resources.getIntArray(resourceId);
            coordinatorLayout.j = intArray;
            float f2 = resources.getDisplayMetrics().density;
            int length = intArray.length;
            for (int i10 = 0; i10 < length; i10++) {
                int[] iArr = coordinatorLayout.j;
                iArr[i10] = (int) (iArr[i10] * f2);
            }
        }
        coordinatorLayout.f1251q = typedArray.getDrawable(R$styleable.CoordinatorLayout_statusBarBackground);
        typedArray.recycle();
        coordinatorLayout.D();
        super.setOnHierarchyChangeListener(new v.d(coordinatorLayout));
        WeakHashMap weakHashMap = o0.f6329a;
        if (coordinatorLayout.getImportantForAccessibility() == 0) {
            coordinatorLayout.setImportantForAccessibility(1);
        }
    }
}
