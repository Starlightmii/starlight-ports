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
import androidx.constraintlayout.motion.widget.d;
import androidx.coordinatorlayout.R$attr;
import androidx.coordinatorlayout.R$style;
import androidx.coordinatorlayout.R$styleable;
import androidx.core.util.f;
import androidx.core.view.e0;
import androidx.core.view.f0;
import androidx.core.view.h;
import androidx.core.view.h0;
import androidx.core.view.i;
import androidx.core.view.i0;
import androidx.core.view.k0;
import androidx.core.view.n1;
import androidx.core.view.t;
import androidx.core.view.t0;
import androidx.core.view.u;
import androidx.customview.view.AbsSavedState;
import com.coui.appcompat.poplist.v;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;
import k.j;
import p.b;
import p.c;
import p.e;

/* JADX INFO: loaded from: classes.dex */
public class CoordinatorLayout extends ViewGroup implements t, u {
    public static final String A;
    public static final Class[] B;
    public static final ThreadLocal C;
    public static final d D;
    public static final f E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f1328a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final cb.a f1329b;
    public final ArrayList c;
    public final ArrayList d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Paint f1330e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f1331f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f1332g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1333h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f1334i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int[] f1335j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public View f1336p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public View f1337r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public v f1338s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f1339t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public n1 f1340u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f1341v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Drawable f1342w;
    public ViewGroup.OnHierarchyChangeListener x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public h f1343y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final androidx.core.view.v f1344z;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public SparseArray f1345a;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            int i9 = parcel.readInt();
            int[] iArr = new int[i9];
            parcel.readIntArray(iArr);
            Parcelable[] parcelableArray = parcel.readParcelableArray(classLoader);
            this.f1345a = new SparseArray(i9);
            for (int i10 = 0; i10 < i9; i10++) {
                this.f1345a.append(iArr[i10], parcelableArray[i10]);
            }
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i9) {
            super.writeToParcel(parcel, i9);
            SparseArray sparseArray = this.f1345a;
            int size = sparseArray != null ? sparseArray.size() : 0;
            parcel.writeInt(size);
            int[] iArr = new int[size];
            Parcelable[] parcelableArr = new Parcelable[size];
            for (int i10 = 0; i10 < size; i10++) {
                iArr[i10] = this.f1345a.keyAt(i10);
                parcelableArr[i10] = (Parcelable) this.f1345a.valueAt(i10);
            }
            parcel.writeIntArray(iArr);
            parcel.writeParcelableArray(parcelableArr, i9);
        }
    }

    static {
        Package r0 = CoordinatorLayout.class.getPackage();
        A = r0 != null ? r0.getName() : null;
        D = new d(8);
        B = new Class[]{Context.class, AttributeSet.class};
        C = new ThreadLocal();
        E = new f(12);
    }

    public CoordinatorLayout(Context context) {
        this(context, null);
    }

    public static void B(View view, int i9) {
        e eVar = (e) view.getLayoutParams();
        int i10 = eVar.f12480i;
        if (i10 != i9) {
            WeakHashMap weakHashMap = t0.f1408a;
            view.offsetLeftAndRight(i9 - i10);
            eVar.f12480i = i9;
        }
    }

    public static void C(View view, int i9) {
        e eVar = (e) view.getLayoutParams();
        int i10 = eVar.f12481j;
        if (i10 != i9) {
            WeakHashMap weakHashMap = t0.f1408a;
            view.offsetTopAndBottom(i9 - i10);
            eVar.f12481j = i9;
        }
    }

    public static Rect k() {
        Rect rect = (Rect) E.b();
        return rect == null ? new Rect() : rect;
    }

    public static void r(int i9, Rect rect, Rect rect2, e eVar, int i10, int i11) {
        int iWidth;
        int iHeight;
        int i12 = eVar.c;
        if (i12 == 0) {
            i12 = 17;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(i12, i9);
        int i13 = eVar.d;
        if ((i13 & 7) == 0) {
            i13 |= 8388611;
        }
        if ((i13 & 112) == 0) {
            i13 |= 48;
        }
        int absoluteGravity2 = Gravity.getAbsoluteGravity(i13, i9);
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
        if (!eVar.f12475b) {
            if (view instanceof p.a) {
                b behavior = ((p.a) view).getBehavior();
                if (behavior == null) {
                    Log.e("CoordinatorLayout", "Attached behavior class is null");
                }
                b bVar = eVar.f12474a;
                if (bVar != behavior) {
                    if (bVar != null) {
                        bVar.onDetachedFromLayoutParams();
                    }
                    eVar.f12474a = behavior;
                    eVar.f12489r = null;
                    eVar.f12475b = true;
                    if (behavior != null) {
                        behavior.onAttachedToLayoutParams(eVar);
                    }
                }
                eVar.f12475b = true;
            } else {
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
                        b bVar3 = eVar.f12474a;
                        if (bVar3 != bVar2) {
                            if (bVar3 != null) {
                                bVar3.onDetachedFromLayoutParams();
                            }
                            eVar.f12474a = bVar2;
                            eVar.f12489r = null;
                            eVar.f12475b = true;
                            if (bVar2 != null) {
                                bVar2.onAttachedToLayoutParams(eVar);
                            }
                        }
                    } catch (Exception e3) {
                        Log.e("CoordinatorLayout", "Default behavior class " + cVar.value().getName() + " could not be instantiated. Did you forget a default constructor?", e3);
                    }
                }
                eVar.f12475b = true;
            }
        }
        return eVar;
    }

    public final void A(boolean z10) {
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            b bVar = ((e) childAt.getLayoutParams()).f12474a;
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
            ((e) getChildAt(i10).getLayoutParams()).f12484m = false;
        }
        this.f1336p = null;
        this.f1333h = false;
    }

    public final void D() {
        WeakHashMap weakHashMap = t0.f1408a;
        if (!e0.b(this)) {
            k0.u(this, null);
            return;
        }
        if (this.f1343y == null) {
            this.f1343y = new h(this);
        }
        k0.u(this, this.f1343y);
        setSystemUiVisibility(1280);
    }

    @Override // androidx.core.view.t
    public final void a(View view, View view2, int i9, int i10) {
        b bVar;
        androidx.core.view.v vVar = this.f1344z;
        if (i10 == 1) {
            vVar.c = i9;
        } else {
            vVar.f1411b = i9;
        }
        this.f1337r = view2;
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            e eVar = (e) childAt.getLayoutParams();
            if (eVar.a(i10) && (bVar = eVar.f12474a) != null) {
                bVar.onNestedScrollAccepted(this, childAt, view, view2, i9, i10);
            }
        }
    }

    @Override // androidx.core.view.t
    public final void b(View view, int i9) {
        androidx.core.view.v vVar = this.f1344z;
        if (i9 == 1) {
            vVar.c = 0;
        } else {
            vVar.f1411b = 0;
        }
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            e eVar = (e) childAt.getLayoutParams();
            if (eVar.a(i9)) {
                b bVar = eVar.f12474a;
                if (bVar != null) {
                    bVar.onStopNestedScroll(this, childAt, view, i9);
                }
                if (i9 == 0) {
                    eVar.f12485n = false;
                } else if (i9 == 1) {
                    eVar.f12486o = false;
                }
                eVar.f12487p = false;
            }
        }
        this.f1337r = null;
    }

    @Override // androidx.core.view.t
    public final void c(View view, int i9, int i10, int[] iArr, int i11) {
        b bVar;
        int childCount = getChildCount();
        boolean z10 = false;
        int iMax = 0;
        int iMax2 = 0;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                if (eVar.a(i11) && (bVar = eVar.f12474a) != null) {
                    int[] iArr2 = this.f1331f;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    bVar.onNestedPreScroll(this, childAt, view, i9, i10, iArr2, i11);
                    int[] iArr3 = this.f1331f;
                    iMax = i9 > 0 ? Math.max(iMax, iArr3[0]) : Math.min(iMax, iArr3[0]);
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

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j2) {
        e eVar = (e) view.getLayoutParams();
        b bVar = eVar.f12474a;
        if (bVar != null) {
            float scrimOpacity = bVar.getScrimOpacity(this, view);
            if (scrimOpacity > 0.0f) {
                if (this.f1330e == null) {
                    this.f1330e = new Paint();
                }
                this.f1330e.setColor(eVar.f12474a.getScrimColor(this, view));
                Paint paint = this.f1330e;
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
                canvas.drawRect(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom(), this.f1330e);
                canvas.restoreToCount(iSave);
            }
        }
        return super.drawChild(canvas, view, j2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f1342w;
        if ((drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState)) {
            invalidate();
        }
    }

    @Override // androidx.core.view.u
    public final void g(View view, int i9, int i10, int i11, int i12, int i13, int[] iArr) {
        b bVar;
        int childCount = getChildCount();
        boolean z10 = false;
        int iMax = 0;
        int iMax2 = 0;
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                if (eVar.a(i13) && (bVar = eVar.f12474a) != null) {
                    int[] iArr2 = this.f1331f;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    bVar.onNestedScroll(this, childAt, view, i9, i10, i11, i12, i13, iArr2);
                    int[] iArr3 = this.f1331f;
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
        return Collections.unmodifiableList(this.f1328a);
    }

    public final n1 getLastWindowInsets() {
        return this.f1340u;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        androidx.core.view.v vVar = this.f1344z;
        return vVar.c | vVar.f1411b;
    }

    public Drawable getStatusBarBackground() {
        return this.f1342w;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingBottom() + getPaddingTop());
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingRight() + getPaddingLeft());
    }

    @Override // androidx.core.view.t
    public final void i(View view, int i9, int i10, int i11, int i12, int i13) {
        g(view, i9, i10, i11, i12, 0, this.f1332g);
    }

    @Override // androidx.core.view.t
    public final boolean j(View view, View view2, int i9, int i10) {
        int childCount = getChildCount();
        boolean z10 = false;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                b bVar = eVar.f12474a;
                if (bVar != null) {
                    boolean zOnStartNestedScroll = bVar.onStartNestedScroll(this, childAt, view, view2, i9, i10);
                    z10 |= zOnStartNestedScroll;
                    if (i10 == 0) {
                        eVar.f12485n = zOnStartNestedScroll;
                    } else if (i10 == 1) {
                        eVar.f12486o = zOnStartNestedScroll;
                    }
                } else if (i10 == 0) {
                    eVar.f12485n = false;
                } else if (i10 == 1) {
                    eVar.f12486o = false;
                }
            }
        }
        return z10;
    }

    public final void l(e eVar, Rect rect, int i9, int i10) {
        int width = getWidth();
        int height = getHeight();
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) eVar).leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i9) - ((ViewGroup.MarginLayoutParams) eVar).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) eVar).topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i10) - ((ViewGroup.MarginLayoutParams) eVar).bottomMargin));
        rect.set(iMax, iMax2, i9 + iMax, i10 + iMax2);
    }

    public final void m(View view) {
        List list = (List) ((j) this.f1329b.f2887b).getOrDefault(view, null);
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i9 = 0; i9 < list.size(); i9++) {
            View view2 = (View) list.get(i9);
            b bVar = ((e) view2.getLayoutParams()).f12474a;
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
        j jVar = (j) this.f1329b.f2887b;
        int i9 = jVar.c;
        ArrayList arrayList = null;
        for (int i10 = 0; i10 < i9; i10++) {
            ArrayList arrayList2 = (ArrayList) jVar.j(i10);
            if (arrayList2 != null && arrayList2.contains(view)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(jVar.h(i10));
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
        if (this.f1339t) {
            if (this.f1338s == null) {
                this.f1338s = new v(this, 2);
            }
            getViewTreeObserver().addOnPreDrawListener(this.f1338s);
        }
        if (this.f1340u == null) {
            WeakHashMap weakHashMap = t0.f1408a;
            if (e0.b(this)) {
                i0.c(this);
            }
        }
        this.f1334i = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        A(false);
        if (this.f1339t && this.f1338s != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f1338s);
        }
        View view = this.f1337r;
        if (view != null) {
            b(view, 0);
        }
        this.f1334i = false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.f1341v || this.f1342w == null) {
            return;
        }
        n1 n1Var = this.f1340u;
        int iD = n1Var != null ? n1Var.d() : 0;
        if (iD > 0) {
            this.f1342w.setBounds(0, 0, getWidth(), iD);
            this.f1342w.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            A(true);
        }
        boolean zY = y(motionEvent, 0);
        if (actionMasked == 1 || actionMasked == 3) {
            A(true);
        }
        return zY;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i9, int i10, int i11, int i12) {
        b bVar;
        WeakHashMap weakHashMap = t0.f1408a;
        int iD = f0.d(this);
        ArrayList arrayList = this.f1328a;
        int size = arrayList.size();
        for (int i13 = 0; i13 < size; i13++) {
            View view = (View) arrayList.get(i13);
            if (view.getVisibility() != 8 && ((bVar = ((e) view.getLayoutParams()).f12474a) == null || !bVar.onLayoutChild(this, view, iD))) {
                w(view, iD);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:69:0x0123  */
    /* JADX WARN: Code duplicated, block: B:72:0x0156  */
    /* JADX WARN: Code duplicated, block: B:75:0x0160  */
    /* JADX WARN: Code duplicated, block: B:78:0x0186  */
    @Override // android.view.View
    public final void onMeasure(int i9, int i10) {
        boolean z10;
        int i11;
        int i12;
        int i13;
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        b bVar;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        boolean z11;
        int i19;
        ArrayList arrayList;
        boolean z12;
        int iMax;
        z();
        int childCount = getChildCount();
        int i20 = 0;
        loop0: while (true) {
            if (i20 >= childCount) {
                z10 = false;
                break;
            }
            View childAt = getChildAt(i20);
            j jVar = (j) this.f1329b.f2887b;
            int i21 = jVar.c;
            for (int i22 = 0; i22 < i21; i22++) {
                ArrayList arrayList2 = (ArrayList) jVar.j(i22);
                if (arrayList2 != null && arrayList2.contains(childAt)) {
                    z10 = true;
                    break loop0;
                }
            }
            i20++;
        }
        if (z10 != this.f1339t) {
            if (z10) {
                if (this.f1334i) {
                    if (this.f1338s == null) {
                        this.f1338s = new v(this, 2);
                    }
                    getViewTreeObserver().addOnPreDrawListener(this.f1338s);
                }
                this.f1339t = true;
            } else {
                if (this.f1334i && this.f1338s != null) {
                    getViewTreeObserver().removeOnPreDrawListener(this.f1338s);
                }
                this.f1339t = false;
            }
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        WeakHashMap weakHashMap = t0.f1408a;
        int iD = f0.d(this);
        boolean z13 = iD == 1;
        int mode = View.MeasureSpec.getMode(i9);
        int size = View.MeasureSpec.getSize(i9);
        int mode2 = View.MeasureSpec.getMode(i10);
        int size2 = View.MeasureSpec.getSize(i10);
        int i23 = paddingLeft + paddingRight;
        int i24 = paddingTop + paddingBottom;
        int suggestedMinimumWidth = getSuggestedMinimumWidth();
        int suggestedMinimumHeight = getSuggestedMinimumHeight();
        boolean z14 = this.f1340u != null && e0.b(this);
        ArrayList arrayList3 = this.f1328a;
        int size3 = arrayList3.size();
        int i25 = suggestedMinimumWidth;
        int i26 = suggestedMinimumHeight;
        int iCombineMeasuredStates = 0;
        int i27 = 0;
        while (i27 < size3) {
            View view = (View) arrayList3.get(i27);
            if (view.getVisibility() == 8) {
                i17 = i27;
                i19 = size3;
                arrayList = arrayList3;
                i15 = mode2;
                z12 = true;
                z11 = false;
            } else {
                e eVar = (e) view.getLayoutParams();
                int i28 = eVar.f12476e;
                if (i28 < 0 || mode == 0) {
                    i11 = iCombineMeasuredStates;
                    i12 = i27;
                } else {
                    int iS = s(i28);
                    i11 = iCombineMeasuredStates;
                    int i29 = eVar.c;
                    if (i29 == 0) {
                        i29 = 8388661;
                    }
                    int absoluteGravity = Gravity.getAbsoluteGravity(i29, iD) & 7;
                    i12 = i27;
                    if ((absoluteGravity != 3 || z13) && !(absoluteGravity == 5 && z13)) {
                        if ((absoluteGravity == 5 && !z13) || (absoluteGravity == 3 && z13)) {
                            iMax = Math.max(0, iS - paddingLeft);
                        }
                        if (z14 || e0.b(view)) {
                            iMakeMeasureSpec = i9;
                            iMakeMeasureSpec2 = i10;
                        } else {
                            int iC = this.f1340u.c() + this.f1340u.b();
                            int iA = this.f1340u.a() + this.f1340u.d();
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size - iC, mode);
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size2 - iA, mode2);
                        }
                        bVar = eVar.f12474a;
                        if (bVar != null) {
                            int i30 = i11;
                            i17 = i12;
                            z11 = false;
                            i16 = i30;
                            i18 = i26;
                            i14 = i25;
                            i19 = size3;
                            arrayList = arrayList3;
                            i15 = mode2;
                            if (!bVar.onMeasureChild(this, view, iMakeMeasureSpec, i13, iMakeMeasureSpec2, 0)) {
                            }
                            int iMax2 = Math.max(i14, view.getMeasuredWidth() + i23 + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin);
                            int iMax3 = Math.max(i18, view.getMeasuredHeight() + i24 + ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
                            i25 = iMax2;
                            iCombineMeasuredStates = View.combineMeasuredStates(i16, view.getMeasuredState());
                            z12 = true;
                            i26 = iMax3;
                        } else {
                            i14 = i25;
                            i15 = mode2;
                            i16 = i11;
                            i17 = i12;
                            i18 = i26;
                            z11 = false;
                            i19 = size3;
                            arrayList = arrayList3;
                        }
                        measureChildWithMargins(view, iMakeMeasureSpec, i13, iMakeMeasureSpec2, 0);
                        int iMax4 = Math.max(i14, view.getMeasuredWidth() + i23 + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin);
                        int iMax5 = Math.max(i18, view.getMeasuredHeight() + i24 + ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
                        i25 = iMax4;
                        iCombineMeasuredStates = View.combineMeasuredStates(i16, view.getMeasuredState());
                        z12 = true;
                        i26 = iMax5;
                    } else {
                        iMax = Math.max(0, (size - paddingRight) - iS);
                    }
                    i13 = iMax;
                    if (z14) {
                        iMakeMeasureSpec = i9;
                        iMakeMeasureSpec2 = i10;
                    } else {
                        iMakeMeasureSpec = i9;
                        iMakeMeasureSpec2 = i10;
                    }
                    bVar = eVar.f12474a;
                    if (bVar != null) {
                        int i31 = i11;
                        i17 = i12;
                        z11 = false;
                        i16 = i31;
                        i18 = i26;
                        i14 = i25;
                        i19 = size3;
                        arrayList = arrayList3;
                        i15 = mode2;
                        if (!bVar.onMeasureChild(this, view, iMakeMeasureSpec, i13, iMakeMeasureSpec2, 0)) {
                        }
                        int iMax6 = Math.max(i14, view.getMeasuredWidth() + i23 + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin);
                        int iMax7 = Math.max(i18, view.getMeasuredHeight() + i24 + ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
                        i25 = iMax6;
                        iCombineMeasuredStates = View.combineMeasuredStates(i16, view.getMeasuredState());
                        z12 = true;
                        i26 = iMax7;
                    } else {
                        i14 = i25;
                        i15 = mode2;
                        i16 = i11;
                        i17 = i12;
                        i18 = i26;
                        z11 = false;
                        i19 = size3;
                        arrayList = arrayList3;
                    }
                    measureChildWithMargins(view, iMakeMeasureSpec, i13, iMakeMeasureSpec2, 0);
                    int iMax8 = Math.max(i14, view.getMeasuredWidth() + i23 + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin);
                    int iMax9 = Math.max(i18, view.getMeasuredHeight() + i24 + ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
                    i25 = iMax8;
                    iCombineMeasuredStates = View.combineMeasuredStates(i16, view.getMeasuredState());
                    z12 = true;
                    i26 = iMax9;
                }
                i13 = 0;
                if (z14) {
                    iMakeMeasureSpec = i9;
                    iMakeMeasureSpec2 = i10;
                } else {
                    iMakeMeasureSpec = i9;
                    iMakeMeasureSpec2 = i10;
                }
                bVar = eVar.f12474a;
                if (bVar != null) {
                    int i32 = i11;
                    i17 = i12;
                    z11 = false;
                    i16 = i32;
                    i18 = i26;
                    i14 = i25;
                    i19 = size3;
                    arrayList = arrayList3;
                    i15 = mode2;
                    if (!bVar.onMeasureChild(this, view, iMakeMeasureSpec, i13, iMakeMeasureSpec2, 0)) {
                    }
                    int iMax10 = Math.max(i14, view.getMeasuredWidth() + i23 + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin);
                    int iMax11 = Math.max(i18, view.getMeasuredHeight() + i24 + ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
                    i25 = iMax10;
                    iCombineMeasuredStates = View.combineMeasuredStates(i16, view.getMeasuredState());
                    z12 = true;
                    i26 = iMax11;
                } else {
                    i14 = i25;
                    i15 = mode2;
                    i16 = i11;
                    i17 = i12;
                    i18 = i26;
                    z11 = false;
                    i19 = size3;
                    arrayList = arrayList3;
                }
                measureChildWithMargins(view, iMakeMeasureSpec, i13, iMakeMeasureSpec2, 0);
                int iMax12 = Math.max(i14, view.getMeasuredWidth() + i23 + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin);
                int iMax13 = Math.max(i18, view.getMeasuredHeight() + i24 + ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
                i25 = iMax12;
                iCombineMeasuredStates = View.combineMeasuredStates(i16, view.getMeasuredState());
                z12 = true;
                i26 = iMax13;
            }
            i27 = i17 + 1;
            size3 = i19;
            arrayList3 = arrayList;
            mode2 = i15;
        }
        int i33 = iCombineMeasuredStates;
        setMeasuredDimension(View.resolveSizeAndState(i25, i9, (-16777216) & i33), View.resolveSizeAndState(i26, i10, i33 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f3, float f10, boolean z10) {
        b bVar;
        int childCount = getChildCount();
        boolean zOnNestedFling = false;
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                if (eVar.a(0) && (bVar = eVar.f12474a) != null) {
                    zOnNestedFling |= bVar.onNestedFling(this, childAt, view, f3, f10, z10);
                }
            }
        }
        if (zOnNestedFling) {
            v(1);
        }
        return zOnNestedFling;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f3, float f10) {
        b bVar;
        int childCount = getChildCount();
        boolean zOnNestedPreFling = false;
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                if (eVar.a(0) && (bVar = eVar.f12474a) != null) {
                    zOnNestedPreFling |= bVar.onNestedPreFling(this, childAt, view, f3, f10);
                }
            }
        }
        return zOnNestedPreFling;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i9, int i10, int[] iArr) {
        c(view, i9, i10, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i9, int i10, int i11, int i12) {
        i(view, i9, i10, i11, i12, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i9) {
        a(view, view2, i9, 0);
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
        SparseArray sparseArray = savedState.f1345a;
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            int id2 = childAt.getId();
            b bVar = t(childAt).f12474a;
            if (id2 != -1 && bVar != null && (parcelable2 = (Parcelable) sparseArray.get(id2)) != null) {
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
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            int id2 = childAt.getId();
            b bVar = ((e) childAt.getLayoutParams()).f12474a;
            if (id2 != -1 && bVar != null && (parcelableOnSaveInstanceState = bVar.onSaveInstanceState(this, childAt)) != null) {
                sparseArray.append(id2, parcelableOnSaveInstanceState);
            }
        }
        savedState.f1345a = sparseArray;
        return savedState;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i9) {
        return j(view, view2, i9, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        b(view, 0);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002f  */
    /* JADX WARN: Code duplicated, block: B:15:0x0035 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:16:0x0037  */
    /* JADX WARN: Code duplicated, block: B:18:0x004a  */
    /* JADX WARN: Code duplicated, block: B:22:0x0052  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015 A[PHI: r3
      0x0015: PHI (r3v4 boolean) = (r3v2 boolean), (r3v5 boolean) binds: [B:10:0x0022, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zY;
        boolean zOnTouchEvent;
        MotionEvent motionEventObtain;
        int actionMasked = motionEvent.getActionMasked();
        if (this.f1336p == null) {
            zY = y(motionEvent, 1);
            if (!zY) {
                zOnTouchEvent = false;
            }
            motionEventObtain = null;
            if (this.f1336p == null) {
                zOnTouchEvent |= super.onTouchEvent(motionEvent);
            } else if (zY) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                super.onTouchEvent(motionEventObtain);
            }
            if (motionEventObtain != null) {
                motionEventObtain.recycle();
            }
            if (actionMasked != 1 || actionMasked == 3) {
                A(false);
            }
            return zOnTouchEvent;
        }
        zY = false;
        b bVar = ((e) this.f1336p.getLayoutParams()).f12474a;
        if (bVar != null) {
            zOnTouchEvent = bVar.onTouchEvent(this, this.f1336p, motionEvent);
        } else {
            zOnTouchEvent = false;
        }
        motionEventObtain = null;
        if (this.f1336p == null) {
            zOnTouchEvent |= super.onTouchEvent(motionEvent);
        } else if (zY) {
            long jUptimeMillis2 = SystemClock.uptimeMillis();
            motionEventObtain = MotionEvent.obtain(jUptimeMillis2, jUptimeMillis2, 3, 0.0f, 0.0f, 0);
            super.onTouchEvent(motionEventObtain);
        }
        if (motionEventObtain != null) {
            motionEventObtain.recycle();
        }
        if (actionMasked != 1) {
            A(false);
        } else {
            A(false);
        }
        return zOnTouchEvent;
    }

    public final ArrayList p(ViewGroup viewGroup) {
        List list = (List) ((j) this.f1329b.f2887b).getOrDefault(viewGroup, null);
        ArrayList arrayList = this.d;
        arrayList.clear();
        if (list != null) {
            arrayList.addAll(list);
        }
        return arrayList;
    }

    public final void q(View view, Rect rect) {
        ThreadLocal threadLocal = p.f.f12490a;
        rect.set(0, 0, view.getWidth(), view.getHeight());
        ThreadLocal threadLocal2 = p.f.f12490a;
        Matrix matrix = (Matrix) threadLocal2.get();
        if (matrix == null) {
            matrix = new Matrix();
            threadLocal2.set(matrix);
        } else {
            matrix.reset();
        }
        p.f.a(this, view, matrix);
        ThreadLocal threadLocal3 = p.f.f12491b;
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
        b bVar = ((e) view.getLayoutParams()).f12474a;
        if (bVar == null || !bVar.onRequestChildRectangleOnScreen(this, view, rect, z10)) {
            return super.requestChildRectangleOnScreen(view, rect, z10);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z10) {
        super.requestDisallowInterceptTouchEvent(z10);
        if (!z10 || this.f1333h) {
            return;
        }
        A(false);
        this.f1333h = true;
    }

    public final int s(int i9) {
        int[] iArr = this.f1335j;
        if (iArr == null) {
            Log.e("CoordinatorLayout", "No keylines defined for " + this + " - attempted index lookup " + i9);
            return 0;
        }
        if (i9 >= 0 && i9 < iArr.length) {
            return iArr[i9];
        }
        Log.e("CoordinatorLayout", "Keyline index " + i9 + " out of range for " + this);
        return 0;
    }

    @Override // android.view.View
    public void setFitsSystemWindows(boolean z10) {
        super.setFitsSystemWindows(z10);
        D();
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.x = onHierarchyChangeListener;
    }

    public void setStatusBarBackground(Drawable drawable) {
        Drawable drawable2 = this.f1342w;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f1342w = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.f1342w.setState(getDrawableState());
                }
                Drawable drawable3 = this.f1342w;
                WeakHashMap weakHashMap = t0.f1408a;
                v.c.b(drawable3, f0.d(this));
                this.f1342w.setVisible(getVisibility() == 0, false);
                this.f1342w.setCallback(this);
            }
            WeakHashMap weakHashMap2 = t0.f1408a;
            e0.k(this);
        }
    }

    public void setStatusBarBackgroundColor(int i9) {
        setStatusBarBackground(new ColorDrawable(i9));
    }

    public void setStatusBarBackgroundResource(int i9) {
        setStatusBarBackground(i9 != 0 ? r.c.b(getContext(), i9) : null);
    }

    @Override // android.view.View
    public void setVisibility(int i9) {
        super.setVisibility(i9);
        boolean z10 = i9 == 0;
        Drawable drawable = this.f1342w;
        if (drawable == null || drawable.isVisible() == z10) {
            return;
        }
        this.f1342w.setVisible(z10, false);
    }

    public final boolean u(View view, int i9, int i10) {
        f fVar = E;
        Rect rectK = k();
        q(view, rectK);
        try {
            return rectK.contains(i9, i10);
        } finally {
            rectK.setEmpty();
            fVar.a(rectK);
        }
    }

    /* JADX WARN: Code duplicated, block: B:112:0x029b  */
    /* JADX WARN: Code duplicated, block: B:35:0x00e5  */
    public final void v(int i9) {
        int i10;
        Rect rect;
        int i11;
        Rect rect2;
        boolean z10;
        int i12;
        Rect rect3;
        ArrayList arrayList;
        int i13;
        boolean zOnDependentViewChanged;
        boolean z11;
        boolean z12;
        int width;
        int i14;
        int i15;
        int i16;
        int height;
        int i17;
        int i18;
        int i19;
        f fVar;
        b bVar;
        int i20 = i9;
        WeakHashMap weakHashMap = t0.f1408a;
        int iD = f0.d(this);
        ArrayList arrayList2 = this.f1328a;
        int size = arrayList2.size();
        Rect rectK = k();
        Rect rectK2 = k();
        Rect rectK3 = k();
        int i21 = 0;
        while (true) {
            f fVar2 = E;
            if (i21 >= size) {
                Rect rect4 = rectK3;
                Rect rect5 = rectK2;
                Rect rect6 = rectK;
                rect6.setEmpty();
                fVar2.a(rect6);
                rect5.setEmpty();
                fVar2.a(rect5);
                rect4.setEmpty();
                fVar2.a(rect4);
                return;
            }
            View view = (View) arrayList2.get(i21);
            e eVar = (e) view.getLayoutParams();
            if (i20 != 0 || view.getVisibility() != 8) {
                int i22 = 0;
                while (i22 < i21) {
                    if (eVar.f12483l == ((View) arrayList2.get(i22))) {
                        e eVar2 = (e) view.getLayoutParams();
                        if (eVar2.f12482k != null) {
                            Rect rectK4 = k();
                            Rect rectK5 = k();
                            Rect rectK6 = k();
                            q(eVar2.f12482k, rectK4);
                            n(view, rectK5, false);
                            int measuredWidth = view.getMeasuredWidth();
                            int measuredHeight = view.getMeasuredHeight();
                            fVar = fVar2;
                            r(iD, rectK4, rectK6, eVar2, measuredWidth, measuredHeight);
                            boolean z13 = (rectK6.left == rectK5.left && rectK6.top == rectK5.top) ? false : true;
                            l(eVar2, rectK6, measuredWidth, measuredHeight);
                            int i23 = rectK6.left - rectK5.left;
                            int i24 = rectK6.top - rectK5.top;
                            if (i23 != 0) {
                                WeakHashMap weakHashMap2 = t0.f1408a;
                                view.offsetLeftAndRight(i23);
                            }
                            if (i24 != 0) {
                                WeakHashMap weakHashMap3 = t0.f1408a;
                                view.offsetTopAndBottom(i24);
                            }
                            if (z13 && (bVar = eVar2.f12474a) != null) {
                                bVar.onDependentViewChanged(this, view, eVar2.f12482k);
                            }
                            rectK4.setEmpty();
                            fVar.a(rectK4);
                            rectK5.setEmpty();
                            fVar.a(rectK5);
                            rectK6.setEmpty();
                            fVar.a(rectK6);
                        } else {
                            fVar = fVar2;
                        }
                    } else {
                        fVar = fVar2;
                    }
                    i22++;
                    fVar2 = fVar;
                    size = size;
                    arrayList2 = arrayList2;
                    iD = iD;
                    eVar = eVar;
                    i21 = i21;
                    rectK3 = rectK3;
                    rectK2 = rectK2;
                    rectK = rectK;
                }
                e eVar3 = eVar;
                int i25 = iD;
                androidx.core.util.d dVar = fVar2;
                i10 = i21;
                Rect rect7 = rectK3;
                rect = rectK2;
                Rect rect8 = rectK;
                ArrayList arrayList3 = arrayList2;
                int i26 = size;
                n(view, rect, true);
                if (eVar3.f12478g == 0 || rect.isEmpty()) {
                    i11 = i25;
                    rect2 = rect8;
                } else {
                    i11 = i25;
                    int absoluteGravity = Gravity.getAbsoluteGravity(eVar3.f12478g, i11);
                    int i27 = absoluteGravity & 112;
                    if (i27 == 48) {
                        rect2 = rect8;
                        rect2.top = Math.max(rect2.top, rect.bottom);
                    } else if (i27 != 80) {
                        rect2 = rect8;
                    } else {
                        rect2 = rect8;
                        rect2.bottom = Math.max(rect2.bottom, getHeight() - rect.top);
                    }
                    int i28 = absoluteGravity & 7;
                    if (i28 == 3) {
                        rect2.left = Math.max(rect2.left, rect.right);
                    } else if (i28 == 5) {
                        rect2.right = Math.max(rect2.right, getWidth() - rect.left);
                    }
                }
                if (eVar3.f12479h == 0 || view.getVisibility() != 0) {
                    z10 = false;
                } else {
                    WeakHashMap weakHashMap4 = t0.f1408a;
                    if (h0.c(view) && view.getWidth() > 0 && view.getHeight() > 0) {
                        e eVar4 = (e) view.getLayoutParams();
                        b bVar2 = eVar4.f12474a;
                        Rect rectK7 = k();
                        Rect rectK8 = k();
                        rectK8.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
                        if (bVar2 == null || !bVar2.getInsetDodgeRect(this, view, rectK7)) {
                            rectK7.set(rectK8);
                        } else if (!rectK8.contains(rectK7)) {
                            throw new IllegalArgumentException("Rect should be within the child's bounds. Rect:" + rectK7.toShortString() + " | Bounds:" + rectK8.toShortString());
                        }
                        rectK8.setEmpty();
                        dVar.a(rectK8);
                        if (rectK7.isEmpty()) {
                            rectK7.setEmpty();
                            dVar.a(rectK7);
                            z10 = false;
                        } else {
                            int absoluteGravity2 = Gravity.getAbsoluteGravity(eVar4.f12479h, i11);
                            if ((absoluteGravity2 & 48) != 48 || (i18 = (rectK7.top - ((ViewGroup.MarginLayoutParams) eVar4).topMargin) - eVar4.f12481j) >= (i19 = rect2.top)) {
                                z11 = false;
                            } else {
                                C(view, i19 - i18);
                                z11 = true;
                            }
                            if ((absoluteGravity2 & 80) == 80 && (height = ((getHeight() - rectK7.bottom) - ((ViewGroup.MarginLayoutParams) eVar4).bottomMargin) + eVar4.f12481j) < (i17 = rect2.bottom)) {
                                C(view, height - i17);
                                z11 = true;
                            }
                            if (z11) {
                                z10 = false;
                            } else {
                                z10 = false;
                                C(view, 0);
                            }
                            if ((absoluteGravity2 & 3) != 3 || (i15 = (rectK7.left - ((ViewGroup.MarginLayoutParams) eVar4).leftMargin) - eVar4.f12480i) >= (i16 = rect2.left)) {
                                z12 = z10 ? 1 : 0;
                            } else {
                                B(view, i16 - i15);
                                z12 = true;
                            }
                            boolean z14 = z12;
                            if ((absoluteGravity2 & 5) == 5 && (width = ((getWidth() - rectK7.right) - ((ViewGroup.MarginLayoutParams) eVar4).rightMargin) + eVar4.f12480i) < (i14 = rect2.right)) {
                                z14 = z12;
                                B(view, width - i14);
                                z14 = true;
                            }
                            if (!z14) {
                                B(view, z10 ? 1 : 0);
                            }
                            rectK7.setEmpty();
                            dVar.a(rectK7);
                        }
                    } else {
                        z10 = false;
                    }
                }
                i12 = i9;
                if (i12 != 2) {
                    rect3 = rect7;
                    rect3.set(((e) view.getLayoutParams()).f12488q);
                    if (rect3.equals(rect)) {
                        size = i26;
                        arrayList = arrayList3;
                    } else {
                        ((e) view.getLayoutParams()).f12488q.set(rect);
                    }
                } else {
                    rect3 = rect7;
                }
                int i29 = i10 + 1;
                size = i26;
                while (true) {
                    arrayList = arrayList3;
                    if (i29 >= size) {
                        break;
                    }
                    View view2 = (View) arrayList.get(i29);
                    e eVar5 = (e) view2.getLayoutParams();
                    b bVar3 = eVar5.f12474a;
                    if (bVar3 == null || !bVar3.layoutDependsOn(this, view2, view)) {
                        i13 = 1;
                    } else if (i12 == 0 && eVar5.f12487p) {
                        eVar5.f12487p = z10;
                        i13 = 1;
                    } else {
                        if (i12 != 2) {
                            zOnDependentViewChanged = bVar3.onDependentViewChanged(this, view2, view);
                        } else {
                            bVar3.onDependentViewRemoved(this, view2, view);
                            zOnDependentViewChanged = true;
                        }
                        i13 = 1;
                        if (i12 == 1) {
                            eVar5.f12487p = zOnDependentViewChanged;
                        }
                    }
                    i29 += i13;
                    arrayList3 = arrayList;
                }
            } else {
                i12 = i20;
                i11 = iD;
                i10 = i21;
                rect3 = rectK3;
                rect = rectK2;
                rect2 = rectK;
                arrayList = arrayList2;
            }
            i21 = i10 + 1;
            arrayList2 = arrayList;
            rectK2 = rect;
            i20 = i12;
            rectK = rect2;
            rectK3 = rect3;
            iD = i11;
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f1342w;
    }

    public final void w(View view, int i9) {
        int i10;
        e eVar = (e) view.getLayoutParams();
        View view2 = eVar.f12482k;
        if (view2 == null && eVar.f12477f != -1) {
            throw new IllegalStateException("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
        }
        f fVar = E;
        if (view2 != null) {
            Rect rectK = k();
            Rect rectK2 = k();
            try {
                q(view2, rectK);
                e eVar2 = (e) view.getLayoutParams();
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                r(i9, rectK, rectK2, eVar2, measuredWidth, measuredHeight);
                l(eVar2, rectK2, measuredWidth, measuredHeight);
                view.layout(rectK2.left, rectK2.top, rectK2.right, rectK2.bottom);
                return;
            } finally {
                rectK.setEmpty();
                fVar.a(rectK);
                rectK2.setEmpty();
                fVar.a(rectK2);
            }
        }
        int i11 = eVar.f12476e;
        if (i11 < 0) {
            e eVar3 = (e) view.getLayoutParams();
            Rect rectK3 = k();
            rectK3.set(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) eVar3).leftMargin, getPaddingTop() + ((ViewGroup.MarginLayoutParams) eVar3).topMargin, (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) eVar3).rightMargin, (getHeight() - getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) eVar3).bottomMargin);
            if (this.f1340u != null) {
                WeakHashMap weakHashMap = t0.f1408a;
                if (e0.b(this) && !e0.b(view)) {
                    rectK3.left = this.f1340u.b() + rectK3.left;
                    rectK3.top = this.f1340u.d() + rectK3.top;
                    rectK3.right -= this.f1340u.c();
                    rectK3.bottom -= this.f1340u.a();
                }
            }
            Rect rectK4 = k();
            int i12 = eVar3.c;
            if ((i12 & 7) == 0) {
                i12 |= 8388611;
            }
            if ((i12 & 112) == 0) {
                i12 |= 48;
            }
            i.b(i12, view.getMeasuredWidth(), view.getMeasuredHeight(), rectK3, rectK4, i9);
            view.layout(rectK4.left, rectK4.top, rectK4.right, rectK4.bottom);
            rectK3.setEmpty();
            fVar.a(rectK3);
            rectK4.setEmpty();
            fVar.a(rectK4);
            return;
        }
        e eVar4 = (e) view.getLayoutParams();
        int i13 = eVar4.c;
        if (i13 == 0) {
            i13 = 8388661;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(i13, i9);
        int i14 = absoluteGravity & 7;
        int i15 = absoluteGravity & 112;
        int width = getWidth();
        int height = getHeight();
        int measuredWidth2 = view.getMeasuredWidth();
        int measuredHeight2 = view.getMeasuredHeight();
        if (i9 == 1) {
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

    public final void x(View view, int i9, int i10, int i11, int i12) {
        measureChildWithMargins(view, i9, i10, i11, i12);
    }

    public final boolean y(MotionEvent motionEvent, int i9) {
        boolean zBlocksInteractionBelow;
        int actionMasked = motionEvent.getActionMasked();
        ArrayList arrayList = this.c;
        arrayList.clear();
        boolean zIsChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
        int childCount = getChildCount();
        for (int i10 = childCount - 1; i10 >= 0; i10--) {
            arrayList.add(getChildAt(zIsChildrenDrawingOrderEnabled ? getChildDrawingOrder(childCount, i10) : i10));
        }
        d dVar = D;
        if (dVar != null) {
            Collections.sort(arrayList, dVar);
        }
        int size = arrayList.size();
        MotionEvent motionEventObtain = null;
        boolean zOnInterceptTouchEvent = false;
        boolean z10 = false;
        for (int i11 = 0; i11 < size; i11++) {
            View view = (View) arrayList.get(i11);
            e eVar = (e) view.getLayoutParams();
            b bVar = eVar.f12474a;
            if (!(zOnInterceptTouchEvent || z10) || actionMasked == 0) {
                if (!zOnInterceptTouchEvent && bVar != null) {
                    if (i9 == 0) {
                        zOnInterceptTouchEvent = bVar.onInterceptTouchEvent(this, view, motionEvent);
                    } else if (i9 == 1) {
                        zOnInterceptTouchEvent = bVar.onTouchEvent(this, view, motionEvent);
                    }
                    if (zOnInterceptTouchEvent) {
                        this.f1336p = view;
                    }
                }
                b bVar2 = eVar.f12474a;
                if (bVar2 == null) {
                    eVar.f12484m = false;
                }
                boolean z11 = eVar.f12484m;
                if (z11) {
                    zBlocksInteractionBelow = true;
                } else {
                    zBlocksInteractionBelow = (bVar2 != null ? bVar2.blocksInteractionBelow(this, view) : false) | z11;
                    eVar.f12484m = zBlocksInteractionBelow;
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
                if (i9 == 0) {
                    bVar.onInterceptTouchEvent(this, view, motionEventObtain);
                } else if (i9 == 1) {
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

    public CoordinatorLayout(Context context, AttributeSet attributeSet, int i9) {
        TypedArray typedArrayObtainStyledAttributes;
        super(context, attributeSet, i9);
        this.f1328a = new ArrayList();
        this.f1329b = new cb.a(5);
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.f1331f = new int[2];
        this.f1332g = new int[2];
        this.f1344z = new androidx.core.view.v();
        if (i9 == 0) {
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.CoordinatorLayout, 0, R$style.Widget_Support_CoordinatorLayout);
        } else {
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.CoordinatorLayout, i9, 0);
        }
        if (i9 == 0) {
            saveAttributeDataForStyleable(context, R$styleable.CoordinatorLayout, attributeSet, typedArrayObtainStyledAttributes, 0, R$style.Widget_Support_CoordinatorLayout);
        } else {
            saveAttributeDataForStyleable(context, R$styleable.CoordinatorLayout, attributeSet, typedArrayObtainStyledAttributes, i9, 0);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.CoordinatorLayout_keylines, 0);
        if (resourceId != 0) {
            Resources resources = context.getResources();
            int[] intArray = resources.getIntArray(resourceId);
            this.f1335j = intArray;
            float f3 = resources.getDisplayMetrics().density;
            int length = intArray.length;
            for (int i10 = 0; i10 < length; i10++) {
                int[] iArr = this.f1335j;
                iArr[i10] = (int) (iArr[i10] * f3);
            }
        }
        this.f1342w = typedArrayObtainStyledAttributes.getDrawable(R$styleable.CoordinatorLayout_statusBarBackground);
        typedArrayObtainStyledAttributes.recycle();
        D();
        super.setOnHierarchyChangeListener(new p.d(this));
        WeakHashMap weakHashMap = t0.f1408a;
        if (e0.c(this) == 0) {
            e0.s(this, 1);
        }
    }
}
