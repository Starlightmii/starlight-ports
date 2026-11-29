package defpackage;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.widget.OverScroller;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.drawerlayout.widget.b;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.WeakHashMap;
import org.apache.commons.compress.archivers.tar.TarArchiveEntry;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class pg {
    public static final og w = new og(0);
    public int a;
    public int b;
    public int c;
    public float[] d;
    public float[] e;
    public float[] f;
    public float[] g;
    public int[] h;
    public int[] i;
    public int[] j;
    public int k;
    public VelocityTracker l;
    public float m;
    public float n;
    public int o;
    public int p;
    public OverScroller q;
    public b r;
    public View s;
    public boolean t;
    public DrawerLayout u;
    public w3 v;

    public static pg h(DrawerLayout drawerLayout, b bVar) {
        Context context = drawerLayout.getContext();
        pg pgVar = new pg();
        pgVar.c = -1;
        w3 w3Var = new w3(5);
        w3Var.b = pgVar;
        VarHandle.storeStoreFence();
        pgVar.v = w3Var;
        pgVar.u = drawerLayout;
        pgVar.r = bVar;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        pgVar.o = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        pgVar.b = viewConfiguration.getScaledTouchSlop();
        pgVar.m = viewConfiguration.getScaledMaximumFlingVelocity();
        pgVar.n = viewConfiguration.getScaledMinimumFlingVelocity();
        pgVar.q = new OverScroller(context, w);
        VarHandle.storeStoreFence();
        pgVar.b = (int) (1.0f * pgVar.b);
        return pgVar;
    }

    public final void a() {
        this.c = -1;
        float[] fArr = this.d;
        if (fArr != null) {
            Arrays.fill(fArr, 0.0f);
            Arrays.fill(this.e, 0.0f);
            Arrays.fill(this.f, 0.0f);
            Arrays.fill(this.g, 0.0f);
            Arrays.fill(this.h, 0);
            Arrays.fill(this.i, 0);
            Arrays.fill(this.j, 0);
            this.k = 0;
        }
        VelocityTracker velocityTracker = this.l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.l = null;
        }
    }

    public final void b(View view, int i) {
        ViewParent parent = view.getParent();
        DrawerLayout drawerLayout = this.u;
        if (parent != drawerLayout) {
            k3.u("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (", drawerLayout, ")");
            return;
        }
        this.s = view;
        this.c = i;
        b bVar = this.r;
        bVar.getClass();
        ((DrawerLayout.LayoutParams) view.getLayoutParams()).c = false;
        DrawerLayout drawerLayout2 = bVar.f;
        View viewD = drawerLayout2.d(bVar.c == 3 ? 5 : 3);
        if (viewD != null) {
            drawerLayout2.b(viewD);
        }
        r(1);
    }

    public final boolean c(float f, float f2, int i, int i2) {
        float fAbs = Math.abs(f);
        float fAbs2 = Math.abs(f2);
        if ((this.h[i] & i2) != i2 || (this.p & i2) == 0 || (this.j[i] & i2) == i2 || (this.i[i] & i2) == i2) {
            return false;
        }
        float f3 = this.b;
        if (fAbs <= f3 && fAbs2 <= f3) {
            return false;
        }
        if (fAbs < fAbs2 * 0.5f) {
            this.r.getClass();
        }
        return (this.i[i] & i2) == 0 && fAbs > ((float) this.b);
    }

    public final boolean d(View view, float f) {
        b bVar = this.r;
        if (view != null) {
            bVar.getClass();
            if (((DrawerLayout.i(view) ? view.getWidth() : 0) > 0) && Math.abs(f) > this.b) {
                return true;
            }
        }
        return false;
    }

    public final void e(int i) {
        float[] fArr = this.d;
        if (fArr != null) {
            int i2 = this.k;
            int i3 = 1 << i;
            if ((i2 & i3) != 0) {
                fArr[i] = 0.0f;
                this.e[i] = 0.0f;
                this.f[i] = 0.0f;
                this.g[i] = 0.0f;
                this.h[i] = 0;
                this.i[i] = 0;
                this.j[i] = 0;
                this.k = (~i3) & i2;
            }
        }
    }

    public final int f(int i, int i2, int i3) {
        if (i == 0) {
            return 0;
        }
        int width = this.u.getWidth();
        float f = width / 2;
        float fSin = (((float) Math.sin((Math.min(1.0f, Math.abs(i) / width) - 0.5f) * 0.47123894f)) * f) + f;
        int iAbs = Math.abs(i2);
        return Math.min(iAbs > 0 ? Math.round(Math.abs(fSin / iAbs) * 1000.0f) * 4 : (int) (((Math.abs(i) / i3) + 1.0f) * 256.0f), 600);
    }

    public final boolean g() {
        OverScroller overScroller = this.q;
        if (this.a == 2) {
            boolean zComputeScrollOffset = overScroller.computeScrollOffset();
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int left = currX - this.s.getLeft();
            int top = currY - this.s.getTop();
            if (left != 0) {
                View view = this.s;
                WeakHashMap weakHashMap = ng.a;
                view.offsetLeftAndRight(left);
            }
            if (top != 0) {
                View view2 = this.s;
                WeakHashMap weakHashMap2 = ng.a;
                view2.offsetTopAndBottom(top);
            }
            if (left != 0 || top != 0) {
                this.r.O(this.s, currX);
            }
            if (zComputeScrollOffset && currX == overScroller.getFinalX() && currY == overScroller.getFinalY()) {
                overScroller.abortAnimation();
                zComputeScrollOffset = false;
            }
            if (!zComputeScrollOffset) {
                this.u.post(this.v);
            }
        }
        return this.a == 2;
    }

    public final void i(float f) {
        int i;
        this.t = true;
        b bVar = this.r;
        View view = this.s;
        DrawerLayout drawerLayout = bVar.f;
        int[] iArr = DrawerLayout.z;
        float f2 = ((DrawerLayout.LayoutParams) view.getLayoutParams()).b;
        int width = view.getWidth();
        if (drawerLayout.a(view, 3)) {
            i = (f > 0.0f || (f == 0.0f && f2 > 0.5f)) ? 0 : -width;
        } else {
            int width2 = drawerLayout.getWidth();
            if (f < 0.0f || (f == 0.0f && f2 > 0.5f)) {
                width2 -= width;
            }
            i = width2;
        }
        pg pgVar = bVar.d;
        int top = view.getTop();
        if (!pgVar.t) {
            k3.k("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
            return;
        }
        pgVar.k(i, top, (int) pgVar.l.getXVelocity(pgVar.c), (int) pgVar.l.getYVelocity(pgVar.c));
        drawerLayout.invalidate();
        this.t = false;
        if (this.a == 1) {
            r(0);
        }
    }

    public final View j(int i, int i2) {
        DrawerLayout drawerLayout = this.u;
        for (int childCount = drawerLayout.getChildCount() - 1; childCount >= 0; childCount--) {
            this.r.getClass();
            View childAt = drawerLayout.getChildAt(childCount);
            if (i >= childAt.getLeft() && i < childAt.getRight() && i2 >= childAt.getTop() && i2 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    public final boolean k(int i, int i2, int i3, int i4) {
        int i5;
        float f;
        float f2;
        OverScroller overScroller = this.q;
        int left = this.s.getLeft();
        int top = this.s.getTop();
        int i6 = i - left;
        int i7 = i2 - top;
        if (i6 == 0 && i7 == 0) {
            overScroller.abortAnimation();
            r(0);
            return false;
        }
        View view = this.s;
        b bVar = this.r;
        int i8 = (int) this.n;
        int i9 = (int) this.m;
        int iAbs = Math.abs(i3);
        if (iAbs < i8) {
            i5 = 0;
        } else if (iAbs > i9) {
            i5 = i3 > 0 ? i9 : -i9;
        } else {
            i5 = i3;
        }
        int i10 = (int) this.n;
        int iAbs2 = Math.abs(i4);
        if (iAbs2 < i10) {
            i9 = 0;
        } else if (iAbs2 <= i9) {
            i9 = i4;
        } else if (i4 <= 0) {
            i9 = -i9;
        }
        int iAbs3 = Math.abs(i6);
        int iAbs4 = Math.abs(i7);
        int iAbs5 = Math.abs(i5);
        int iAbs6 = Math.abs(i9);
        int i11 = iAbs5 + iAbs6;
        int i12 = iAbs3 + iAbs4;
        if (i5 != 0) {
            f = iAbs5;
            f2 = i11;
        } else {
            f = iAbs3;
            f2 = i12;
        }
        float f3 = f / f2;
        float f4 = i9 != 0 ? iAbs6 / i11 : iAbs4 / i12;
        bVar.getClass();
        overScroller.startScroll(left, top, i6, i7, (int) ((f(i7, i9, 0) * f4) + (f(i6, i5, DrawerLayout.i(view) ? view.getWidth() : 0) * f3)));
        r(2);
        return true;
    }

    public final boolean l(int i) {
        if ((this.k & (1 << i)) != 0) {
            return true;
        }
        Log.e("ViewDragHelper", "Ignoring pointerId=" + i + " because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.");
        return false;
    }

    public final void m(MotionEvent motionEvent) {
        int i;
        b bVar = this.r;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            a();
        }
        if (this.l == null) {
            this.l = VelocityTracker.obtain();
        }
        this.l.addMovement(motionEvent);
        int i2 = 0;
        if (actionMasked == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View viewJ = j((int) x, (int) y);
            p(x, y, pointerId);
            u(viewJ, pointerId);
            if ((this.p & this.h[pointerId]) != 0) {
                bVar.f.postDelayed(bVar.e, 160L);
                return;
            }
            return;
        }
        if (actionMasked == 1) {
            if (this.a == 1) {
                n();
            }
            a();
            return;
        }
        if (actionMasked == 2) {
            if (this.a != 1) {
                int pointerCount = motionEvent.getPointerCount();
                while (i2 < pointerCount) {
                    int pointerId2 = motionEvent.getPointerId(i2);
                    if (l(pointerId2)) {
                        float x2 = motionEvent.getX(i2);
                        float y2 = motionEvent.getY(i2);
                        float f = x2 - this.d[pointerId2];
                        o(f, y2 - this.e[pointerId2], pointerId2);
                        if (this.a != 1) {
                            View viewJ2 = j((int) x2, (int) y2);
                            if (d(viewJ2, f) && u(viewJ2, pointerId2)) {
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    i2++;
                }
                q(motionEvent);
                return;
            }
            if (l(this.c)) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.c);
                float x3 = motionEvent.getX(iFindPointerIndex);
                float y3 = motionEvent.getY(iFindPointerIndex);
                float[] fArr = this.f;
                int i3 = this.c;
                int i4 = (int) (x3 - fArr[i3]);
                int i5 = (int) (y3 - this.g[i3]);
                int left = this.s.getLeft() + i4;
                this.s.getTop();
                int left2 = this.s.getLeft();
                int top = this.s.getTop();
                if (i4 != 0) {
                    left = bVar.N(this.s, left);
                    WeakHashMap weakHashMap = ng.a;
                    this.s.offsetLeftAndRight(left - left2);
                }
                if (i5 != 0) {
                    View view = this.s;
                    bVar.getClass();
                    int top2 = view.getTop();
                    View view2 = this.s;
                    int i6 = top2 - top;
                    WeakHashMap weakHashMap2 = ng.a;
                    view2.offsetTopAndBottom(i6);
                }
                if (i4 != 0 || i5 != 0) {
                    bVar.O(this.s, left);
                }
                q(motionEvent);
                return;
            }
            return;
        }
        if (actionMasked == 3) {
            if (this.a == 1) {
                i(0.0f);
            }
            a();
            return;
        }
        if (actionMasked != 5) {
            if (actionMasked != 6) {
                return;
            }
            int pointerId3 = motionEvent.getPointerId(actionIndex);
            if (this.a == 1 && pointerId3 == this.c) {
                int pointerCount2 = motionEvent.getPointerCount();
                while (true) {
                    if (i2 >= pointerCount2) {
                        i = -1;
                        break;
                    }
                    int pointerId4 = motionEvent.getPointerId(i2);
                    if (pointerId4 != this.c) {
                        View viewJ3 = j((int) motionEvent.getX(i2), (int) motionEvent.getY(i2));
                        View view3 = this.s;
                        if (viewJ3 == view3 && u(view3, pointerId4)) {
                            i = this.c;
                            break;
                        }
                    }
                    i2++;
                }
                if (i == -1) {
                    n();
                }
            }
            e(pointerId3);
            return;
        }
        int pointerId5 = motionEvent.getPointerId(actionIndex);
        float x4 = motionEvent.getX(actionIndex);
        float y4 = motionEvent.getY(actionIndex);
        p(x4, y4, pointerId5);
        if (this.a == 0) {
            u(j((int) x4, (int) y4), pointerId5);
            if ((this.p & this.h[pointerId5]) != 0) {
                bVar.f.postDelayed(bVar.e, 160L);
                return;
            }
            return;
        }
        int i7 = (int) x4;
        int i8 = (int) y4;
        View view4 = this.s;
        if (view4 != null && i7 >= view4.getLeft() && i7 < view4.getRight() && i8 >= view4.getTop() && i8 < view4.getBottom()) {
            i2 = 1;
        }
        if (i2 != 0) {
            u(this.s, pointerId5);
        }
    }

    public final void n() {
        VelocityTracker velocityTracker = this.l;
        float f = this.m;
        velocityTracker.computeCurrentVelocity(TarArchiveEntry.MILLIS_PER_SECOND, f);
        float xVelocity = this.l.getXVelocity(this.c);
        float f2 = this.n;
        float fAbs = Math.abs(xVelocity);
        if (fAbs < f2) {
            f = 0.0f;
        } else if (fAbs <= f) {
            f = xVelocity;
        } else if (xVelocity <= 0.0f) {
            f = -f;
        }
        Math.abs(this.l.getYVelocity(this.c));
        i(f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r5v2 */
    public final void o(float f, float f2, int i) {
        int i2;
        boolean zC = c(f, f2, i, 1);
        ?? r1 = zC;
        if (c(f2, f, i, 4)) {
            r1 = (zC ? 1 : 0) | 4;
        }
        ?? r2 = r1;
        if (c(f, f2, i, 2)) {
            r2 = (r1 == true ? 1 : 0) | 2;
        }
        ?? r3 = r2;
        if (c(f2, f, i, 8)) {
            i2 = (r2 == true ? 1 : 0) | 8;
        }
        if (r3 == 0) {
            r3 = i2;
            return;
        }
        int[] iArr = this.i;
        iArr[i] = (iArr[i] | r3) == true ? 1 : 0;
        b bVar = this.r;
        int i3 = r3 & 1;
        DrawerLayout drawerLayout = bVar.f;
        View viewD = i3 == 1 ? drawerLayout.d(3) : drawerLayout.d(5);
        if (viewD == null) {
            r3 = i2;
            r3 = i2;
            return;
        }
        r3 = i2;
        if (drawerLayout.f(viewD) != 0) {
            r3 = i2;
            return;
        } else {
            r3 = i2;
            bVar.d.b(viewD, i);
        }
    }

    public final void p(float f, float f2, int i) {
        float[] fArr = this.d;
        if (fArr == null || fArr.length <= i) {
            int i2 = i + 1;
            float[] fArr2 = new float[i2];
            float[] fArr3 = new float[i2];
            float[] fArr4 = new float[i2];
            float[] fArr5 = new float[i2];
            int[] iArr = new int[i2];
            int[] iArr2 = new int[i2];
            int[] iArr3 = new int[i2];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.d = fArr2;
            this.e = fArr3;
            this.f = fArr4;
            this.g = fArr5;
            this.h = iArr;
            this.i = iArr2;
            this.j = iArr3;
        }
        float[] fArr9 = this.d;
        this.f[i] = f;
        fArr9[i] = f;
        float[] fArr10 = this.e;
        this.g[i] = f2;
        fArr10[i] = f2;
        int[] iArr7 = this.h;
        int i3 = (int) f;
        int i4 = (int) f2;
        DrawerLayout drawerLayout = this.u;
        int left = drawerLayout.getLeft();
        int i5 = this.o;
        int i6 = i3 < left + i5 ? 1 : 0;
        if (i4 < drawerLayout.getTop() + i5) {
            i6 |= 4;
        }
        if (i3 > drawerLayout.getRight() - i5) {
            i6 |= 2;
        }
        if (i4 > drawerLayout.getBottom() - i5) {
            i6 |= 8;
        }
        iArr7[i] = i6;
        this.k |= 1 << i;
    }

    public final void q(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i = 0; i < pointerCount; i++) {
            int pointerId = motionEvent.getPointerId(i);
            if (l(pointerId)) {
                float x = motionEvent.getX(i);
                float y = motionEvent.getY(i);
                this.f[pointerId] = x;
                this.g[pointerId] = y;
            }
        }
    }

    public final void r(int i) {
        int i2;
        View rootView;
        this.u.removeCallbacks(this.v);
        if (this.a != i) {
            this.a = i;
            b bVar = this.r;
            DrawerLayout drawerLayout = bVar.f;
            View view = bVar.d.s;
            int i3 = drawerLayout.f.a;
            int i4 = drawerLayout.g.a;
            if (i3 == 1 || i4 == 1) {
                i2 = 1;
            } else {
                i2 = 2;
                if (i3 != 2 && i4 != 2) {
                    i2 = 0;
                }
            }
            if (view != null && i == 0) {
                float f = ((DrawerLayout.LayoutParams) view.getLayoutParams()).b;
                if (f == 0.0f) {
                    DrawerLayout.LayoutParams layoutParams = (DrawerLayout.LayoutParams) view.getLayoutParams();
                    if ((layoutParams.d & 1) == 1) {
                        layoutParams.d = 0;
                        drawerLayout.l(view, false);
                        if (drawerLayout.hasWindowFocus() && (rootView = drawerLayout.getRootView()) != null) {
                            rootView.sendAccessibilityEvent(32);
                        }
                    }
                } else if (f == 1.0f) {
                    DrawerLayout.LayoutParams layoutParams2 = (DrawerLayout.LayoutParams) view.getLayoutParams();
                    if ((layoutParams2.d & 1) == 0) {
                        layoutParams2.d = 1;
                        drawerLayout.l(view, true);
                        if (drawerLayout.hasWindowFocus()) {
                            drawerLayout.sendAccessibilityEvent(32);
                        }
                    }
                }
            }
            if (i2 != drawerLayout.j) {
                drawerLayout.j = i2;
            }
            if (this.a == 0) {
                this.s = null;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f1  */
    public final boolean s(MotionEvent motionEvent) {
        View viewJ;
        b bVar = this.r;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            a();
        }
        if (this.l == null) {
            this.l = VelocityTracker.obtain();
        }
        this.l.addMovement(motionEvent);
        if (actionMasked == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            p(x, y, pointerId);
            View viewJ2 = j((int) x, (int) y);
            if (viewJ2 == this.s && this.a == 2) {
                u(viewJ2, pointerId);
            }
            if ((this.h[pointerId] & this.p) != 0) {
                bVar.f.postDelayed(bVar.e, 160L);
            }
        } else if (actionMasked == 1) {
            a();
        } else if (actionMasked != 2) {
            if (actionMasked == 3) {
                a();
            } else if (actionMasked == 5) {
                int pointerId2 = motionEvent.getPointerId(actionIndex);
                float x2 = motionEvent.getX(actionIndex);
                float y2 = motionEvent.getY(actionIndex);
                p(x2, y2, pointerId2);
                int i = this.a;
                if (i == 0) {
                    if ((this.h[pointerId2] & this.p) != 0) {
                        bVar.f.postDelayed(bVar.e, 160L);
                    }
                } else if (i == 2 && (viewJ = j((int) x2, (int) y2)) == this.s) {
                    u(viewJ, pointerId2);
                }
            } else if (actionMasked == 6) {
                e(motionEvent.getPointerId(actionIndex));
            }
        } else if (this.d != null && this.e != null) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i2 = 0; i2 < pointerCount; i2++) {
                int pointerId3 = motionEvent.getPointerId(i2);
                if (l(pointerId3)) {
                    float x3 = motionEvent.getX(i2);
                    float y3 = motionEvent.getY(i2);
                    float f = x3 - this.d[pointerId3];
                    float f2 = y3 - this.e[pointerId3];
                    View viewJ3 = j((int) x3, (int) y3);
                    boolean z = viewJ3 != null && d(viewJ3, f);
                    if (!z) {
                        o(f, f2, pointerId3);
                        if (this.a != 1) {
                            break;
                        }
                    } else {
                        int left = viewJ3.getLeft();
                        int iN = bVar.N(viewJ3, ((int) f) + left);
                        viewJ3.getTop();
                        viewJ3.getTop();
                        int width = DrawerLayout.i(viewJ3) ? viewJ3.getWidth() : 0;
                        if (width == 0 || (width > 0 && iN == left)) {
                            break;
                        }
                        o(f, f2, pointerId3);
                        if (this.a != 1 || (z && u(viewJ3, pointerId3))) {
                            break;
                        }
                    }
                }
            }
            q(motionEvent);
        }
        return this.a == 1;
    }

    public final boolean t(View view, int i, int i2) {
        this.s = view;
        this.c = -1;
        boolean zK = k(i, i2, 0, 0);
        if (!zK && this.a == 0 && this.s != null) {
            this.s = null;
        }
        return zK;
    }

    public final boolean u(View view, int i) {
        if (view == this.s && this.c == i) {
            return true;
        }
        if (view == null) {
            return false;
        }
        b bVar = this.r;
        DrawerLayout drawerLayout = bVar.f;
        if (!DrawerLayout.i(view) || !drawerLayout.a(view, bVar.c) || drawerLayout.f(view) != 0) {
            return false;
        }
        this.c = i;
        b(view, i);
        return true;
    }
}
