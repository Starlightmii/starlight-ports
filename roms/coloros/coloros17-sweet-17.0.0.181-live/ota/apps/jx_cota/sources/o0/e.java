package o0;

import a8.m;
import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.OverScroller;
import i0.o0;
import java.util.Arrays;
import java.util.WeakHashMap;
import org.apache.commons.compress.archivers.tar.TarArchiveEntry;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final d5.d f7452x = new d5.d(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7453a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7454b;
    public float[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float[] f7456e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float[] f7457f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float[] f7458g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int[] f7459h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[] f7460i;
    public int[] j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f7461k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public VelocityTracker f7462l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f7463m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f7464n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f7465o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f7466p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f7467q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final OverScroller f7468r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final d f7469s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public View f7470t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f7471u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final ViewGroup f7472v;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f7455c = -1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final m f7473w = new m(12, this);

    public e(Context context, ViewGroup viewGroup, d dVar) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        }
        if (dVar == null) {
            throw new IllegalArgumentException("Callback may not be null");
        }
        this.f7472v = viewGroup;
        this.f7469s = dVar;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        int i7 = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.f7466p = i7;
        this.f7465o = i7;
        this.f7454b = viewConfiguration.getScaledTouchSlop();
        this.f7463m = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f7464n = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f7468r = new OverScroller(context, f7452x);
    }

    public static boolean l(View view, int i7, int i10) {
        return view != null && i7 >= view.getLeft() && i7 < view.getRight() && i10 >= view.getTop() && i10 < view.getBottom();
    }

    public final void a() {
        b();
        if (this.f7453a == 2) {
            OverScroller overScroller = this.f7468r;
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            overScroller.abortAnimation();
            int currX2 = overScroller.getCurrX();
            int currY2 = overScroller.getCurrY();
            this.f7469s.onViewPositionChanged(this.f7470t, currX2, currY2, currX2 - currX, currY2 - currY);
        }
        r(0);
    }

    public final void b() {
        this.f7455c = -1;
        float[] fArr = this.d;
        if (fArr != null) {
            Arrays.fill(fArr, 0.0f);
            Arrays.fill(this.f7456e, 0.0f);
            Arrays.fill(this.f7457f, 0.0f);
            Arrays.fill(this.f7458g, 0.0f);
            Arrays.fill(this.f7459h, 0);
            Arrays.fill(this.f7460i, 0);
            Arrays.fill(this.j, 0);
            this.f7461k = 0;
        }
        VelocityTracker velocityTracker = this.f7462l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f7462l = null;
        }
    }

    public final void c(View view, int i7) {
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = this.f7472v;
        if (parent != viewGroup) {
            throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + viewGroup + ")");
        }
        this.f7470t = view;
        this.f7455c = i7;
        this.f7469s.onViewCaptured(view, i7);
        r(1);
    }

    public final boolean d(float f2, float f10, int i7, int i10) {
        float fAbs = Math.abs(f2);
        float fAbs2 = Math.abs(f10);
        if ((this.f7459h[i7] & i10) == i10 && (this.f7467q & i10) != 0 && (this.j[i7] & i10) != i10 && (this.f7460i[i7] & i10) != i10) {
            float f11 = this.f7454b;
            if (fAbs > f11 || fAbs2 > f11) {
                if (fAbs < fAbs2 * 0.5f && this.f7469s.onEdgeLock(i10)) {
                    int[] iArr = this.j;
                    iArr[i7] = iArr[i7] | i10;
                    return false;
                }
                if ((this.f7460i[i7] & i10) == 0 && fAbs > this.f7454b) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean e(View view, float f2, float f10) {
        if (view == null) {
            return false;
        }
        d dVar = this.f7469s;
        boolean z10 = dVar.getViewHorizontalDragRange(view) > 0;
        boolean z11 = dVar.getViewVerticalDragRange(view) > 0;
        if (z10 && z11) {
            float f11 = (f10 * f10) + (f2 * f2);
            int i7 = this.f7454b;
            return f11 > ((float) (i7 * i7));
        }
        if (z10) {
            return Math.abs(f2) > ((float) this.f7454b);
        }
        return z11 && Math.abs(f10) > ((float) this.f7454b);
    }

    public final void f(int i7) {
        float[] fArr = this.d;
        if (fArr != null) {
            int i10 = this.f7461k;
            int i11 = 1 << i7;
            if ((i10 & i11) != 0) {
                fArr[i7] = 0.0f;
                this.f7456e[i7] = 0.0f;
                this.f7457f[i7] = 0.0f;
                this.f7458g[i7] = 0.0f;
                this.f7459h[i7] = 0;
                this.f7460i[i7] = 0;
                this.j[i7] = 0;
                this.f7461k = (~i11) & i10;
            }
        }
    }

    public final int g(int i7, int i10, int i11) {
        if (i7 == 0) {
            return 0;
        }
        int width = this.f7472v.getWidth();
        float f2 = width / 2;
        float fSin = (((float) Math.sin((Math.min(1.0f, Math.abs(i7) / width) - 0.5f) * 0.47123894f)) * f2) + f2;
        int iAbs = Math.abs(i10);
        return Math.min(iAbs > 0 ? Math.round(Math.abs(fSin / iAbs) * 1000.0f) * 4 : (int) (((Math.abs(i7) / i11) + 1.0f) * 256.0f), 600);
    }

    public final boolean h() {
        if (this.f7453a == 2) {
            OverScroller overScroller = this.f7468r;
            boolean zComputeScrollOffset = overScroller.computeScrollOffset();
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int left = currX - this.f7470t.getLeft();
            int top = currY - this.f7470t.getTop();
            if (left != 0) {
                View view = this.f7470t;
                WeakHashMap weakHashMap = o0.f6329a;
                view.offsetLeftAndRight(left);
            }
            if (top != 0) {
                View view2 = this.f7470t;
                WeakHashMap weakHashMap2 = o0.f6329a;
                view2.offsetTopAndBottom(top);
            }
            if (left != 0 || top != 0) {
                this.f7469s.onViewPositionChanged(this.f7470t, currX, currY, left, top);
            }
            if (zComputeScrollOffset && currX == overScroller.getFinalX() && currY == overScroller.getFinalY()) {
                overScroller.abortAnimation();
                zComputeScrollOffset = false;
            }
            if (!zComputeScrollOffset) {
                this.f7472v.post(this.f7473w);
            }
        }
        return this.f7453a == 2;
    }

    public final View i(int i7, int i10) {
        ViewGroup viewGroup = this.f7472v;
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = viewGroup.getChildAt(this.f7469s.getOrderedChildIndex(childCount));
            if (i7 >= childAt.getLeft() && i7 < childAt.getRight() && i10 >= childAt.getTop() && i10 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    public final boolean j(int i7, int i10, int i11, int i12) {
        float f2;
        float f10;
        float f11;
        float f12;
        int left = this.f7470t.getLeft();
        int top = this.f7470t.getTop();
        int i13 = i7 - left;
        int i14 = i10 - top;
        OverScroller overScroller = this.f7468r;
        if (i13 == 0 && i14 == 0) {
            overScroller.abortAnimation();
            r(0);
            return false;
        }
        View view = this.f7470t;
        int i15 = (int) this.f7464n;
        int i16 = (int) this.f7463m;
        int iAbs = Math.abs(i11);
        if (iAbs < i15) {
            i11 = 0;
        } else if (iAbs > i16) {
            i11 = i11 > 0 ? i16 : -i16;
        }
        int i17 = (int) this.f7464n;
        int iAbs2 = Math.abs(i12);
        if (iAbs2 < i17) {
            i12 = 0;
        } else if (iAbs2 > i16) {
            i12 = i12 > 0 ? i16 : -i16;
        }
        int iAbs3 = Math.abs(i13);
        int iAbs4 = Math.abs(i14);
        int iAbs5 = Math.abs(i11);
        int iAbs6 = Math.abs(i12);
        int i18 = iAbs5 + iAbs6;
        int i19 = iAbs3 + iAbs4;
        if (i11 != 0) {
            f2 = iAbs5;
            f10 = i18;
        } else {
            f2 = iAbs3;
            f10 = i19;
        }
        float f13 = f2 / f10;
        if (i12 != 0) {
            f11 = iAbs6;
            f12 = i18;
        } else {
            f11 = iAbs4;
            f12 = i19;
        }
        float f14 = f11 / f12;
        d dVar = this.f7469s;
        overScroller.startScroll(left, top, i13, i14, (int) ((g(i14, i12, dVar.getViewVerticalDragRange(view)) * f14) + (g(i13, i11, dVar.getViewHorizontalDragRange(view)) * f13)));
        r(2);
        return true;
    }

    public final boolean k(int i7) {
        if ((this.f7461k & (1 << i7)) != 0) {
            return true;
        }
        Log.e("ViewDragHelper", "Ignoring pointerId=" + i7 + " because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.");
        return false;
    }

    public final void m(MotionEvent motionEvent) {
        int i7;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            b();
        }
        if (this.f7462l == null) {
            this.f7462l = VelocityTracker.obtain();
        }
        this.f7462l.addMovement(motionEvent);
        int i10 = 0;
        d dVar = this.f7469s;
        if (actionMasked == 0) {
            float x5 = motionEvent.getX();
            float y5 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View viewI = i((int) x5, (int) y5);
            p(x5, y5, pointerId);
            v(viewI, pointerId);
            int i11 = this.f7467q & this.f7459h[pointerId];
            if (i11 != 0) {
                dVar.onEdgeTouched(i11, pointerId);
                return;
            }
            return;
        }
        if (actionMasked == 1) {
            if (this.f7453a == 1) {
                n();
            }
            b();
            return;
        }
        if (actionMasked == 2) {
            if (this.f7453a != 1) {
                int pointerCount = motionEvent.getPointerCount();
                while (i10 < pointerCount) {
                    int pointerId2 = motionEvent.getPointerId(i10);
                    if (k(pointerId2)) {
                        float x7 = motionEvent.getX(i10);
                        float y6 = motionEvent.getY(i10);
                        float f2 = x7 - this.d[pointerId2];
                        float f10 = y6 - this.f7456e[pointerId2];
                        o(f2, f10, pointerId2);
                        if (this.f7453a != 1) {
                            View viewI2 = i((int) x7, (int) y6);
                            if (e(viewI2, f2, f10) && v(viewI2, pointerId2)) {
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    i10++;
                }
                q(motionEvent);
                return;
            }
            if (k(this.f7455c)) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f7455c);
                float x10 = motionEvent.getX(iFindPointerIndex);
                float y10 = motionEvent.getY(iFindPointerIndex);
                float[] fArr = this.f7457f;
                int i12 = this.f7455c;
                int i13 = (int) (x10 - fArr[i12]);
                int i14 = (int) (y10 - this.f7458g[i12]);
                int left = this.f7470t.getLeft() + i13;
                int top = this.f7470t.getTop() + i14;
                int left2 = this.f7470t.getLeft();
                int top2 = this.f7470t.getTop();
                if (i13 != 0) {
                    left = dVar.clampViewPositionHorizontal(this.f7470t, left, i13);
                    WeakHashMap weakHashMap = o0.f6329a;
                    this.f7470t.offsetLeftAndRight(left - left2);
                }
                int i15 = left;
                if (i14 != 0) {
                    top = dVar.clampViewPositionVertical(this.f7470t, top, i14);
                    WeakHashMap weakHashMap2 = o0.f6329a;
                    this.f7470t.offsetTopAndBottom(top - top2);
                }
                int i16 = top;
                if (i13 != 0 || i14 != 0) {
                    this.f7469s.onViewPositionChanged(this.f7470t, i15, i16, i15 - left2, i16 - top2);
                }
                q(motionEvent);
                return;
            }
            return;
        }
        if (actionMasked == 3) {
            if (this.f7453a == 1) {
                this.f7471u = true;
                dVar.onViewReleased(this.f7470t, 0.0f, 0.0f);
                this.f7471u = false;
                if (this.f7453a == 1) {
                    r(0);
                }
            }
            b();
            return;
        }
        if (actionMasked == 5) {
            int pointerId3 = motionEvent.getPointerId(actionIndex);
            float x11 = motionEvent.getX(actionIndex);
            float y11 = motionEvent.getY(actionIndex);
            p(x11, y11, pointerId3);
            if (this.f7453a != 0) {
                if (l(this.f7470t, (int) x11, (int) y11)) {
                    v(this.f7470t, pointerId3);
                    return;
                }
                return;
            }
            v(i((int) x11, (int) y11), pointerId3);
            int i17 = this.f7467q & this.f7459h[pointerId3];
            if (i17 != 0) {
                dVar.onEdgeTouched(i17, pointerId3);
                return;
            }
            return;
        }
        if (actionMasked != 6) {
            return;
        }
        int pointerId4 = motionEvent.getPointerId(actionIndex);
        if (this.f7453a == 1 && pointerId4 == this.f7455c) {
            int pointerCount2 = motionEvent.getPointerCount();
            while (true) {
                if (i10 >= pointerCount2) {
                    i7 = -1;
                    break;
                }
                int pointerId5 = motionEvent.getPointerId(i10);
                if (pointerId5 != this.f7455c) {
                    View viewI3 = i((int) motionEvent.getX(i10), (int) motionEvent.getY(i10));
                    View view = this.f7470t;
                    if (viewI3 == view && v(view, pointerId5)) {
                        i7 = this.f7455c;
                        break;
                    }
                }
                i10++;
            }
            if (i7 == -1) {
                n();
            }
        }
        f(pointerId4);
    }

    public final void n() {
        VelocityTracker velocityTracker = this.f7462l;
        float f2 = this.f7463m;
        velocityTracker.computeCurrentVelocity(TarArchiveEntry.MILLIS_PER_SECOND, f2);
        float xVelocity = this.f7462l.getXVelocity(this.f7455c);
        float f10 = this.f7464n;
        float fAbs = Math.abs(xVelocity);
        if (fAbs < f10) {
            xVelocity = 0.0f;
        } else if (fAbs > f2) {
            xVelocity = xVelocity > 0.0f ? f2 : -f2;
        }
        float yVelocity = this.f7462l.getYVelocity(this.f7455c);
        float f11 = this.f7464n;
        float fAbs2 = Math.abs(yVelocity);
        if (fAbs2 < f11) {
            f2 = 0.0f;
        } else if (fAbs2 <= f2) {
            f2 = yVelocity;
        } else if (yVelocity <= 0.0f) {
            f2 = -f2;
        }
        this.f7471u = true;
        this.f7469s.onViewReleased(this.f7470t, xVelocity, f2);
        this.f7471u = false;
        if (this.f7453a == 1) {
            r(0);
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
    /* JADX WARN: Type inference failed for: r2v1, types: [o0.d] */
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
    public final void o(float f2, float f10, int i7) {
        int i10;
        boolean zD = d(f2, f10, i7, 1);
        ?? r5 = zD;
        if (d(f10, f2, i7, 4)) {
            r5 = (zD ? 1 : 0) | 4;
        }
        ?? r10 = r5;
        if (d(f2, f10, i7, 2)) {
            r10 = (r5 == true ? 1 : 0) | 2;
        }
        ?? r11 = r10;
        if (d(f10, f2, i7, 8)) {
            i10 = (r10 == true ? 1 : 0) | 8;
        }
        if (r11 == 0) {
            r11 = i10;
            return;
        }
        r11 = i10;
        int[] iArr = this.f7460i;
        iArr[i7] = (iArr[i7] | r11) == true ? 1 : 0;
        this.f7469s.onEdgeDragStarted(r11, i7);
    }

    public final void p(float f2, float f10, int i7) {
        float[] fArr = this.d;
        if (fArr == null || fArr.length <= i7) {
            int i10 = i7 + 1;
            float[] fArr2 = new float[i10];
            float[] fArr3 = new float[i10];
            float[] fArr4 = new float[i10];
            float[] fArr5 = new float[i10];
            int[] iArr = new int[i10];
            int[] iArr2 = new int[i10];
            int[] iArr3 = new int[i10];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.f7456e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f7457f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f7458g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f7459h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f7460i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.d = fArr2;
            this.f7456e = fArr3;
            this.f7457f = fArr4;
            this.f7458g = fArr5;
            this.f7459h = iArr;
            this.f7460i = iArr2;
            this.j = iArr3;
        }
        float[] fArr9 = this.d;
        this.f7457f[i7] = f2;
        fArr9[i7] = f2;
        float[] fArr10 = this.f7456e;
        this.f7458g[i7] = f10;
        fArr10[i7] = f10;
        int[] iArr7 = this.f7459h;
        int i11 = (int) f2;
        int i12 = (int) f10;
        ViewGroup viewGroup = this.f7472v;
        int i13 = i11 < viewGroup.getLeft() + this.f7465o ? 1 : 0;
        if (i12 < viewGroup.getTop() + this.f7465o) {
            i13 |= 4;
        }
        if (i11 > viewGroup.getRight() - this.f7465o) {
            i13 |= 2;
        }
        if (i12 > viewGroup.getBottom() - this.f7465o) {
            i13 |= 8;
        }
        iArr7[i7] = i13;
        this.f7461k |= 1 << i7;
    }

    public final void q(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i7 = 0; i7 < pointerCount; i7++) {
            int pointerId = motionEvent.getPointerId(i7);
            if (k(pointerId)) {
                float x5 = motionEvent.getX(i7);
                float y5 = motionEvent.getY(i7);
                this.f7457f[pointerId] = x5;
                this.f7458g[pointerId] = y5;
            }
        }
    }

    public final void r(int i7) {
        this.f7472v.removeCallbacks(this.f7473w);
        if (this.f7453a != i7) {
            this.f7453a = i7;
            this.f7469s.onViewDragStateChanged(i7);
            if (this.f7453a == 0) {
                this.f7470t = null;
            }
        }
    }

    public final boolean s(int i7, int i10) {
        if (this.f7471u) {
            return j(i7, i10, (int) this.f7462l.getXVelocity(this.f7455c), (int) this.f7462l.getYVelocity(this.f7455c));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00de  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f6  */
    public final boolean t(MotionEvent motionEvent) {
        View viewI;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            b();
        }
        if (this.f7462l == null) {
            this.f7462l = VelocityTracker.obtain();
        }
        this.f7462l.addMovement(motionEvent);
        d dVar = this.f7469s;
        if (actionMasked == 0) {
            float x5 = motionEvent.getX();
            float y5 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            p(x5, y5, pointerId);
            View viewI2 = i((int) x5, (int) y5);
            if (viewI2 == this.f7470t && this.f7453a == 2) {
                v(viewI2, pointerId);
            }
            int i7 = this.f7459h[pointerId] & this.f7467q;
            if (i7 != 0) {
                dVar.onEdgeTouched(i7, pointerId);
            }
        } else if (actionMasked == 1) {
            b();
        } else if (actionMasked != 2) {
            if (actionMasked == 3) {
                b();
            } else if (actionMasked == 5) {
                int pointerId2 = motionEvent.getPointerId(actionIndex);
                float x7 = motionEvent.getX(actionIndex);
                float y6 = motionEvent.getY(actionIndex);
                p(x7, y6, pointerId2);
                int i10 = this.f7453a;
                if (i10 == 0) {
                    int i11 = this.f7459h[pointerId2] & this.f7467q;
                    if (i11 != 0) {
                        dVar.onEdgeTouched(i11, pointerId2);
                    }
                } else if (i10 == 2 && (viewI = i((int) x7, (int) y6)) == this.f7470t) {
                    v(viewI, pointerId2);
                }
            } else if (actionMasked == 6) {
                f(motionEvent.getPointerId(actionIndex));
            }
        } else if (this.d != null && this.f7456e != null) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i12 = 0; i12 < pointerCount; i12++) {
                int pointerId3 = motionEvent.getPointerId(i12);
                if (k(pointerId3)) {
                    float x10 = motionEvent.getX(i12);
                    float y10 = motionEvent.getY(i12);
                    float f2 = x10 - this.d[pointerId3];
                    float f10 = y10 - this.f7456e[pointerId3];
                    View viewI3 = i((int) x10, (int) y10);
                    boolean z10 = viewI3 != null && e(viewI3, f2, f10);
                    if (!z10) {
                        o(f2, f10, pointerId3);
                        if (this.f7453a != 1) {
                            break;
                        }
                    } else {
                        int left = viewI3.getLeft();
                        int i13 = (int) f2;
                        int iClampViewPositionHorizontal = dVar.clampViewPositionHorizontal(viewI3, left + i13, i13);
                        int top = viewI3.getTop();
                        int i14 = (int) f10;
                        int iClampViewPositionVertical = dVar.clampViewPositionVertical(viewI3, top + i14, i14);
                        int viewHorizontalDragRange = dVar.getViewHorizontalDragRange(viewI3);
                        int viewVerticalDragRange = dVar.getViewVerticalDragRange(viewI3);
                        if ((viewHorizontalDragRange == 0 || (viewHorizontalDragRange > 0 && iClampViewPositionHorizontal == left)) && (viewVerticalDragRange == 0 || (viewVerticalDragRange > 0 && iClampViewPositionVertical == top))) {
                            break;
                        }
                        o(f2, f10, pointerId3);
                        if (this.f7453a != 1 || (z10 && v(viewI3, pointerId3))) {
                            break;
                        }
                    }
                }
            }
            q(motionEvent);
        }
        return this.f7453a == 1;
    }

    public final boolean u(View view, int i7, int i10) {
        this.f7470t = view;
        this.f7455c = -1;
        boolean zJ = j(i7, i10, 0, 0);
        if (!zJ && this.f7453a == 0 && this.f7470t != null) {
            this.f7470t = null;
        }
        return zJ;
    }

    public final boolean v(View view, int i7) {
        if (view == this.f7470t && this.f7455c == i7) {
            return true;
        }
        if (view == null || !this.f7469s.tryCaptureView(view, i7)) {
            return false;
        }
        this.f7455c = i7;
        c(view, i7);
        return true;
    }
}
