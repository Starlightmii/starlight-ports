package androidx.customview.widget;

import a2.k;
import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.OverScroller;
import androidx.core.view.t0;
import com.heytap.msp.okipc.Constants;
import java.util.Arrays;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class g {
    public static final f x = new f(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1468b;
    public float[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float[] f1469e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float[] f1470f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float[] f1471g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int[] f1472h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[] f1473i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int[] f1474j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f1475k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public VelocityTracker f1476l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f1477m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f1478n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f1479o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f1480p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f1481q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final OverScroller f1482r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final hg.c f1483s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public View f1484t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f1485u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final ViewGroup f1486v;
    public int c = -1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final k f1487w = new k(this, 7);

    public g(Context context, ViewGroup viewGroup, hg.c cVar) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        }
        if (cVar == null) {
            throw new IllegalArgumentException("Callback may not be null");
        }
        this.f1486v = viewGroup;
        this.f1483s = cVar;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        int i9 = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.f1480p = i9;
        this.f1479o = i9;
        this.f1468b = viewConfiguration.getScaledTouchSlop();
        this.f1477m = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f1478n = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f1482r = new OverScroller(context, x);
    }

    public final void a() {
        this.c = -1;
        float[] fArr = this.d;
        if (fArr != null) {
            Arrays.fill(fArr, 0.0f);
            Arrays.fill(this.f1469e, 0.0f);
            Arrays.fill(this.f1470f, 0.0f);
            Arrays.fill(this.f1471g, 0.0f);
            Arrays.fill(this.f1472h, 0);
            Arrays.fill(this.f1473i, 0);
            Arrays.fill(this.f1474j, 0);
            this.f1475k = 0;
        }
        VelocityTracker velocityTracker = this.f1476l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f1476l = null;
        }
    }

    public final void b(View view, int i9) {
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = this.f1486v;
        if (parent != viewGroup) {
            throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + viewGroup + ")");
        }
        this.f1484t = view;
        this.c = i9;
        this.f1483s.L(view, i9);
        p(1);
    }

    public final boolean c(float f3, float f10, int i9, int i10) {
        float fAbs = Math.abs(f3);
        float fAbs2 = Math.abs(f10);
        if ((this.f1472h[i9] & i10) != i10 || (this.f1481q & i10) == 0 || (this.f1474j[i9] & i10) == i10 || (this.f1473i[i9] & i10) == i10) {
            return false;
        }
        float f11 = this.f1468b;
        if (fAbs <= f11 && fAbs2 <= f11) {
            return false;
        }
        if (fAbs < fAbs2 * 0.5f) {
            this.f1483s.getClass();
        }
        return (this.f1473i[i9] & i10) == 0 && fAbs > ((float) this.f1468b);
    }

    public final boolean d(View view, float f3, float f10) {
        if (view == null) {
            return false;
        }
        hg.c cVar = this.f1483s;
        boolean z10 = cVar.x(view) > 0;
        boolean z11 = cVar.y() > 0;
        if (z10 && z11) {
            float f11 = (f10 * f10) + (f3 * f3);
            int i9 = this.f1468b;
            return f11 > ((float) (i9 * i9));
        }
        if (z10) {
            return Math.abs(f3) > ((float) this.f1468b);
        }
        return z11 && Math.abs(f10) > ((float) this.f1468b);
    }

    public final void e(int i9) {
        float[] fArr = this.d;
        if (fArr != null) {
            int i10 = this.f1475k;
            int i11 = 1 << i9;
            if ((i10 & i11) != 0) {
                fArr[i9] = 0.0f;
                this.f1469e[i9] = 0.0f;
                this.f1470f[i9] = 0.0f;
                this.f1471g[i9] = 0.0f;
                this.f1472h[i9] = 0;
                this.f1473i[i9] = 0;
                this.f1474j[i9] = 0;
                this.f1475k = (~i11) & i10;
            }
        }
    }

    public final int f(int i9, int i10, int i11) {
        if (i9 == 0) {
            return 0;
        }
        int width = this.f1486v.getWidth();
        float f3 = width / 2;
        float fSin = (((float) Math.sin((Math.min(1.0f, Math.abs(i9) / width) - 0.5f) * 0.47123894f)) * f3) + f3;
        int iAbs = Math.abs(i10);
        return Math.min(iAbs > 0 ? Math.round(Math.abs(fSin / iAbs) * 1000.0f) * 4 : (int) (((Math.abs(i9) / i11) + 1.0f) * 256.0f), Constants.STATUS_EMPTY_RESPONSE);
    }

    public final boolean g() {
        if (this.f1467a == 2) {
            OverScroller overScroller = this.f1482r;
            boolean zComputeScrollOffset = overScroller.computeScrollOffset();
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int left = currX - this.f1484t.getLeft();
            int top = currY - this.f1484t.getTop();
            if (left != 0) {
                View view = this.f1484t;
                WeakHashMap weakHashMap = t0.f1408a;
                view.offsetLeftAndRight(left);
            }
            if (top != 0) {
                View view2 = this.f1484t;
                WeakHashMap weakHashMap2 = t0.f1408a;
                view2.offsetTopAndBottom(top);
            }
            if (left != 0 || top != 0) {
                this.f1483s.N(this.f1484t, currX, currY);
            }
            if (zComputeScrollOffset && currX == overScroller.getFinalX() && currY == overScroller.getFinalY()) {
                overScroller.abortAnimation();
                zComputeScrollOffset = false;
            }
            if (!zComputeScrollOffset) {
                this.f1486v.post(this.f1487w);
            }
        }
        return this.f1467a == 2;
    }

    public final View h(int i9, int i10) {
        ViewGroup viewGroup = this.f1486v;
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            this.f1483s.getClass();
            View childAt = viewGroup.getChildAt(childCount);
            if (i9 >= childAt.getLeft() && i9 < childAt.getRight() && i10 >= childAt.getTop() && i10 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    public final boolean i(int i9, int i10, int i11, int i12) {
        float f3;
        float f10;
        float f11;
        float f12;
        int left = this.f1484t.getLeft();
        int top = this.f1484t.getTop();
        int i13 = i9 - left;
        int i14 = i10 - top;
        OverScroller overScroller = this.f1482r;
        int i15 = 0;
        if (i13 == 0 && i14 == 0) {
            overScroller.abortAnimation();
            p(0);
            return false;
        }
        View view = this.f1484t;
        int i16 = (int) this.f1478n;
        int i17 = (int) this.f1477m;
        int iAbs = Math.abs(i11);
        if (iAbs < i16) {
            i11 = 0;
        } else if (iAbs > i17) {
            i11 = i11 > 0 ? i17 : -i17;
        }
        int i18 = (int) this.f1478n;
        int iAbs2 = Math.abs(i12);
        if (iAbs2 < i18) {
            i12 = i15;
        } else if (iAbs2 > i17) {
            if (i12 > 0) {
                i12 = i17;
            } else {
                i15 = -i17;
                i12 = i15;
            }
        }
        int iAbs3 = Math.abs(i13);
        int iAbs4 = Math.abs(i14);
        int iAbs5 = Math.abs(i11);
        int iAbs6 = Math.abs(i12);
        int i19 = iAbs5 + iAbs6;
        int i20 = iAbs3 + iAbs4;
        if (i11 != 0) {
            f3 = iAbs5;
            f10 = i19;
        } else {
            f3 = iAbs3;
            f10 = i20;
        }
        float f13 = f3 / f10;
        if (i12 != 0) {
            f11 = iAbs6;
            f12 = i19;
        } else {
            f11 = iAbs4;
            f12 = i20;
        }
        float f14 = f11 / f12;
        hg.c cVar = this.f1483s;
        overScroller.startScroll(left, top, i13, i14, (int) ((f(i14, i12, cVar.y()) * f14) + (f(i13, i11, cVar.x(view)) * f13)));
        p(2);
        return true;
    }

    public final boolean j(int i9) {
        if ((this.f1475k & (1 << i9)) != 0) {
            return true;
        }
        Log.e("ViewDragHelper", "Ignoring pointerId=" + i9 + " because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.");
        return false;
    }

    public final void k(MotionEvent motionEvent) {
        int i9;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            a();
        }
        if (this.f1476l == null) {
            this.f1476l = VelocityTracker.obtain();
        }
        this.f1476l.addMovement(motionEvent);
        int i10 = 0;
        hg.c cVar = this.f1483s;
        if (actionMasked == 0) {
            float x2 = motionEvent.getX();
            float y6 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View viewH = h((int) x2, (int) y6);
            n(x2, y6, pointerId);
            t(viewH, pointerId);
            if ((this.f1481q & this.f1472h[pointerId]) != 0) {
                cVar.I();
                return;
            }
            return;
        }
        if (actionMasked == 1) {
            if (this.f1467a == 1) {
                l();
            }
            a();
            return;
        }
        if (actionMasked == 2) {
            if (this.f1467a != 1) {
                int pointerCount = motionEvent.getPointerCount();
                while (i10 < pointerCount) {
                    int pointerId2 = motionEvent.getPointerId(i10);
                    if (j(pointerId2)) {
                        float x4 = motionEvent.getX(i10);
                        float y9 = motionEvent.getY(i10);
                        float f3 = x4 - this.d[pointerId2];
                        float f10 = y9 - this.f1469e[pointerId2];
                        m(f3, f10, pointerId2);
                        if (this.f1467a != 1) {
                            View viewH2 = h((int) x4, (int) y9);
                            if (d(viewH2, f3, f10) && t(viewH2, pointerId2)) {
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    i10++;
                }
                o(motionEvent);
                return;
            }
            if (j(this.c)) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.c);
                float x10 = motionEvent.getX(iFindPointerIndex);
                float y10 = motionEvent.getY(iFindPointerIndex);
                float[] fArr = this.f1470f;
                int i11 = this.c;
                int i12 = (int) (x10 - fArr[i11]);
                int i13 = (int) (y10 - this.f1471g[i11]);
                int left = this.f1484t.getLeft() + i12;
                int top = this.f1484t.getTop() + i13;
                int left2 = this.f1484t.getLeft();
                int top2 = this.f1484t.getTop();
                if (i12 != 0) {
                    left = cVar.e(this.f1484t, left);
                    WeakHashMap weakHashMap = t0.f1408a;
                    this.f1484t.offsetLeftAndRight(left - left2);
                }
                if (i13 != 0) {
                    top = cVar.f(this.f1484t, top);
                    WeakHashMap weakHashMap2 = t0.f1408a;
                    this.f1484t.offsetTopAndBottom(top - top2);
                }
                if (i12 != 0 || i13 != 0) {
                    cVar.N(this.f1484t, left, top);
                }
                o(motionEvent);
                return;
            }
            return;
        }
        if (actionMasked == 3) {
            if (this.f1467a == 1) {
                this.f1485u = true;
                cVar.O(this.f1484t, 0.0f, 0.0f);
                this.f1485u = false;
                if (this.f1467a == 1) {
                    p(0);
                }
            }
            a();
            return;
        }
        if (actionMasked == 5) {
            int pointerId3 = motionEvent.getPointerId(actionIndex);
            float x11 = motionEvent.getX(actionIndex);
            float y11 = motionEvent.getY(actionIndex);
            n(x11, y11, pointerId3);
            if (this.f1467a == 0) {
                t(h((int) x11, (int) y11), pointerId3);
                if ((this.f1481q & this.f1472h[pointerId3]) != 0) {
                    cVar.I();
                    return;
                }
                return;
            }
            int i14 = (int) x11;
            int i15 = (int) y11;
            View view = this.f1484t;
            if (view != null) {
                i10 = (i14 < view.getLeft() || i14 >= view.getRight() || i15 < view.getTop() || i15 >= view.getBottom()) ? 0 : 1;
            }
            if (i10 != 0) {
                t(this.f1484t, pointerId3);
                return;
            }
            return;
        }
        if (actionMasked != 6) {
            return;
        }
        int pointerId4 = motionEvent.getPointerId(actionIndex);
        if (this.f1467a == 1 && pointerId4 == this.c) {
            int pointerCount2 = motionEvent.getPointerCount();
            while (true) {
                if (i10 >= pointerCount2) {
                    i9 = -1;
                    break;
                }
                int pointerId5 = motionEvent.getPointerId(i10);
                if (pointerId5 != this.c) {
                    View viewH3 = h((int) motionEvent.getX(i10), (int) motionEvent.getY(i10));
                    View view2 = this.f1484t;
                    if (viewH3 == view2 && t(view2, pointerId5)) {
                        i9 = this.c;
                        break;
                    }
                }
                i10++;
            }
            if (i9 == -1) {
                l();
            }
        }
        e(pointerId4);
    }

    public final void l() {
        VelocityTracker velocityTracker = this.f1476l;
        float f3 = this.f1477m;
        velocityTracker.computeCurrentVelocity(1000, f3);
        float xVelocity = this.f1476l.getXVelocity(this.c);
        float f10 = this.f1478n;
        float fAbs = Math.abs(xVelocity);
        float f11 = 0.0f;
        if (fAbs < f10) {
            xVelocity = 0.0f;
        } else if (fAbs > f3) {
            xVelocity = xVelocity > 0.0f ? f3 : -f3;
        }
        float yVelocity = this.f1476l.getYVelocity(this.c);
        float f12 = this.f1478n;
        float fAbs2 = Math.abs(yVelocity);
        if (fAbs2 >= f12) {
            if (fAbs2 > f3) {
                if (yVelocity <= 0.0f) {
                    f3 = -f3;
                }
                f11 = f3;
            } else {
                f11 = yVelocity;
            }
        }
        this.f1485u = true;
        this.f1483s.O(this.f1484t, xVelocity, f11);
        this.f1485u = false;
        if (this.f1467a == 1) {
            p(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [hg.c] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void m(float f3, float f10, int i9) {
        int i10;
        boolean zC = c(f3, f10, i9, 1);
        ?? r0 = zC;
        if (c(f10, f3, i9, 4)) {
            r0 = (zC ? 1 : 0) | 4;
        }
        ?? r1 = r0;
        if (c(f3, f10, i9, 2)) {
            r1 = (r0 == true ? 1 : 0) | 2;
        }
        ?? r6 = r1;
        if (c(f10, f3, i9, 8)) {
            i10 = (r1 == true ? 1 : 0) | 8;
        }
        if (r6 == 0) {
            r6 = i10;
            return;
        }
        r6 = i10;
        int[] iArr = this.f1473i;
        iArr[i9] = (iArr[i9] | r6) == true ? 1 : 0;
        this.f1483s.H(r6, i9);
    }

    public final void n(float f3, float f10, int i9) {
        float[] fArr = this.d;
        if (fArr == null || fArr.length <= i9) {
            int i10 = i9 + 1;
            float[] fArr2 = new float[i10];
            float[] fArr3 = new float[i10];
            float[] fArr4 = new float[i10];
            float[] fArr5 = new float[i10];
            int[] iArr = new int[i10];
            int[] iArr2 = new int[i10];
            int[] iArr3 = new int[i10];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.f1469e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f1470f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f1471g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f1472h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f1473i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f1474j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.d = fArr2;
            this.f1469e = fArr3;
            this.f1470f = fArr4;
            this.f1471g = fArr5;
            this.f1472h = iArr;
            this.f1473i = iArr2;
            this.f1474j = iArr3;
        }
        float[] fArr9 = this.d;
        this.f1470f[i9] = f3;
        fArr9[i9] = f3;
        float[] fArr10 = this.f1469e;
        this.f1471g[i9] = f10;
        fArr10[i9] = f10;
        int[] iArr7 = this.f1472h;
        int i11 = (int) f3;
        int i12 = (int) f10;
        ViewGroup viewGroup = this.f1486v;
        int i13 = i11 < viewGroup.getLeft() + this.f1479o ? 1 : 0;
        if (i12 < viewGroup.getTop() + this.f1479o) {
            i13 |= 4;
        }
        if (i11 > viewGroup.getRight() - this.f1479o) {
            i13 |= 2;
        }
        if (i12 > viewGroup.getBottom() - this.f1479o) {
            i13 |= 8;
        }
        iArr7[i9] = i13;
        this.f1475k |= 1 << i9;
    }

    public final void o(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i9 = 0; i9 < pointerCount; i9++) {
            int pointerId = motionEvent.getPointerId(i9);
            if (j(pointerId)) {
                float x2 = motionEvent.getX(i9);
                float y6 = motionEvent.getY(i9);
                this.f1470f[pointerId] = x2;
                this.f1471g[pointerId] = y6;
            }
        }
    }

    public final void p(int i9) {
        this.f1486v.removeCallbacks(this.f1487w);
        if (this.f1467a != i9) {
            this.f1467a = i9;
            this.f1483s.M(i9);
            if (this.f1467a == 0) {
                this.f1484t = null;
            }
        }
    }

    public final boolean q(int i9, int i10) {
        if (this.f1485u) {
            return i(i9, i10, (int) this.f1476l.getXVelocity(this.c), (int) this.f1476l.getYVelocity(this.c));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f5  */
    public final boolean r(MotionEvent motionEvent) {
        View viewH;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            a();
        }
        if (this.f1476l == null) {
            this.f1476l = VelocityTracker.obtain();
        }
        this.f1476l.addMovement(motionEvent);
        hg.c cVar = this.f1483s;
        if (actionMasked == 0) {
            float x2 = motionEvent.getX();
            float y6 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            n(x2, y6, pointerId);
            View viewH2 = h((int) x2, (int) y6);
            if (viewH2 == this.f1484t && this.f1467a == 2) {
                t(viewH2, pointerId);
            }
            if ((this.f1472h[pointerId] & this.f1481q) != 0) {
                cVar.I();
            }
        } else if (actionMasked == 1) {
            a();
        } else if (actionMasked != 2) {
            if (actionMasked == 3) {
                a();
            } else if (actionMasked == 5) {
                int pointerId2 = motionEvent.getPointerId(actionIndex);
                float x4 = motionEvent.getX(actionIndex);
                float y9 = motionEvent.getY(actionIndex);
                n(x4, y9, pointerId2);
                int i9 = this.f1467a;
                if (i9 == 0) {
                    if ((this.f1472h[pointerId2] & this.f1481q) != 0) {
                        cVar.I();
                    }
                } else if (i9 == 2 && (viewH = h((int) x4, (int) y9)) == this.f1484t) {
                    t(viewH, pointerId2);
                }
            } else if (actionMasked == 6) {
                e(motionEvent.getPointerId(actionIndex));
            }
        } else if (this.d != null && this.f1469e != null) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i10 = 0; i10 < pointerCount; i10++) {
                int pointerId3 = motionEvent.getPointerId(i10);
                if (j(pointerId3)) {
                    float x10 = motionEvent.getX(i10);
                    float y10 = motionEvent.getY(i10);
                    float f3 = x10 - this.d[pointerId3];
                    float f10 = y10 - this.f1469e[pointerId3];
                    View viewH3 = h((int) x10, (int) y10);
                    boolean z10 = viewH3 != null && d(viewH3, f3, f10);
                    if (!z10) {
                        m(f3, f10, pointerId3);
                        if (this.f1467a != 1) {
                            break;
                        }
                    } else {
                        int left = viewH3.getLeft();
                        int iE = cVar.e(viewH3, ((int) f3) + left);
                        int top = viewH3.getTop();
                        int iF = cVar.f(viewH3, ((int) f10) + top);
                        int iX = cVar.x(viewH3);
                        int iY = cVar.y();
                        if ((iX == 0 || (iX > 0 && iE == left)) && (iY == 0 || (iY > 0 && iF == top))) {
                            break;
                        }
                        m(f3, f10, pointerId3);
                        if (this.f1467a != 1 || (z10 && t(viewH3, pointerId3))) {
                            break;
                        }
                    }
                }
            }
            o(motionEvent);
        }
        return this.f1467a == 1;
    }

    public final boolean s(View view, int i9, int i10) {
        this.f1484t = view;
        this.c = -1;
        boolean zI = i(i9, i10, 0, 0);
        if (!zI && this.f1467a == 0 && this.f1484t != null) {
            this.f1484t = null;
        }
        return zI;
    }

    public final boolean t(View view, int i9) {
        if (view == this.f1484t && this.c == i9) {
            return true;
        }
        if (view == null || !this.f1483s.V(view, i9)) {
            return false;
        }
        this.c = i9;
        b(view, i9);
        return true;
    }
}
