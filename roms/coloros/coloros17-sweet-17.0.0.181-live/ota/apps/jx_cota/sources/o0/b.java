package o0;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import i0.o0;
import j0.g;
import j0.i;
import java.util.ArrayList;
import java.util.Collections;
import java.util.WeakHashMap;
import l.m;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: loaded from: classes.dex */
public abstract class b extends i0.b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Rect f7438k = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final r2.b f7439l = new r2.b(21);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final w6.e f7440m = new w6.e(21);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AccessibilityManager f7444e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final View f7445f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public a f7446g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f7441a = new Rect();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rect f7442b = new Rect();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f7443c = new Rect();
    public final int[] d = new int[2];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f7447h = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f7448i = Integer.MIN_VALUE;
    public int j = Integer.MIN_VALUE;

    public b(View view) {
        this.f7445f = view;
        this.f7444e = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        view.setFocusable(true);
        WeakHashMap weakHashMap = o0.f6329a;
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
    }

    public final boolean a(int i7) {
        if (this.f7448i != i7) {
            return false;
        }
        this.f7448i = Integer.MIN_VALUE;
        n(i7, false);
        p(i7, 8);
        return true;
    }

    public final AccessibilityEvent b(int i7, int i10) {
        View view = this.f7445f;
        if (i7 == -1) {
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i10);
            view.onInitializeAccessibilityEvent(accessibilityEventObtain);
            return accessibilityEventObtain;
        }
        AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain(i10);
        g gVarI = i(i7);
        accessibilityEventObtain2.getText().add(gVarI.f());
        AccessibilityNodeInfo accessibilityNodeInfo = gVarI.f6407a;
        accessibilityEventObtain2.setContentDescription(accessibilityNodeInfo.getContentDescription());
        accessibilityEventObtain2.setScrollable(accessibilityNodeInfo.isScrollable());
        accessibilityEventObtain2.setPassword(accessibilityNodeInfo.isPassword());
        accessibilityEventObtain2.setEnabled(accessibilityNodeInfo.isEnabled());
        accessibilityEventObtain2.setChecked(accessibilityNodeInfo.isChecked());
        k(i7, accessibilityEventObtain2);
        if (accessibilityEventObtain2.getText().isEmpty() && accessibilityEventObtain2.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
        }
        accessibilityEventObtain2.setClassName(accessibilityNodeInfo.getClassName());
        accessibilityEventObtain2.setSource(view, i7);
        accessibilityEventObtain2.setPackageName(view.getContext().getPackageName());
        return accessibilityEventObtain2;
    }

    public final g c(int i7) {
        AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain();
        g gVar = new g(accessibilityNodeInfoObtain);
        accessibilityNodeInfoObtain.setEnabled(true);
        accessibilityNodeInfoObtain.setFocusable(true);
        gVar.i("android.view.View");
        Rect rect = f7438k;
        gVar.h(rect);
        accessibilityNodeInfoObtain.setBoundsInScreen(rect);
        View view = this.f7445f;
        accessibilityNodeInfoObtain.setParent(view);
        m(i7, gVar);
        if (gVar.f() == null && accessibilityNodeInfoObtain.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        Rect rect2 = this.f7442b;
        gVar.e(rect2);
        if (rect2.equals(rect)) {
            throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        }
        int actions = accessibilityNodeInfoObtain.getActions();
        if ((actions & 64) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        if ((actions & 128) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        accessibilityNodeInfoObtain.setPackageName(view.getContext().getPackageName());
        gVar.f6408b = i7;
        accessibilityNodeInfoObtain.setSource(view, i7);
        if (this.f7447h == i7) {
            accessibilityNodeInfoObtain.setAccessibilityFocused(true);
            gVar.a(128);
        } else {
            accessibilityNodeInfoObtain.setAccessibilityFocused(false);
            gVar.a(64);
        }
        boolean z10 = this.f7448i == i7;
        if (z10) {
            gVar.a(2);
        } else if (accessibilityNodeInfoObtain.isFocusable()) {
            gVar.a(1);
        }
        accessibilityNodeInfoObtain.setFocused(z10);
        int[] iArr = this.d;
        view.getLocationOnScreen(iArr);
        Rect rect3 = this.f7441a;
        accessibilityNodeInfoObtain.getBoundsInScreen(rect3);
        if (rect3.equals(rect)) {
            gVar.e(rect3);
            rect3.offset(iArr[0] - view.getScrollX(), iArr[1] - view.getScrollY());
        }
        Rect rect4 = this.f7443c;
        if (view.getLocalVisibleRect(rect4)) {
            rect4.offset(iArr[0] - view.getScrollX(), iArr[1] - view.getScrollY());
            if (rect3.intersect(rect4)) {
                accessibilityNodeInfoObtain.setBoundsInScreen(rect3);
                if (!rect3.isEmpty() && view.getWindowVisibility() == 0) {
                    Object parent = view.getParent();
                    while (parent instanceof View) {
                        View view2 = (View) parent;
                        if (view2.getAlpha() > 0.0f && view2.getVisibility() == 0) {
                            parent = view2.getParent();
                        }
                    }
                    if (parent != null) {
                        gVar.f6407a.setVisibleToUser(true);
                    }
                }
            }
        }
        return gVar;
    }

    public final boolean d(MotionEvent motionEvent) {
        int i7;
        AccessibilityManager accessibilityManager = this.f7444e;
        if (!accessibilityManager.isEnabled() || !accessibilityManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 7 || action == 9) {
            int iE = e(motionEvent.getX(), motionEvent.getY());
            int i10 = this.j;
            if (i10 != iE) {
                this.j = iE;
                p(iE, 128);
                p(i10, CpioConstants.C_IRUSR);
            }
            if (iE == Integer.MIN_VALUE) {
                return false;
            }
        } else {
            if (action != 10 || (i7 = this.j) == Integer.MIN_VALUE) {
                return false;
            }
            if (i7 != Integer.MIN_VALUE) {
                this.j = Integer.MIN_VALUE;
                p(i7, CpioConstants.C_IRUSR);
                return true;
            }
        }
        return true;
    }

    public abstract int e(float f2, float f10);

    public abstract void f(ArrayList arrayList);

    public final void g(int i7, int i10) {
        View view;
        ViewParent parent;
        if (i7 == Integer.MIN_VALUE || !this.f7444e.isEnabled() || (parent = (view = this.f7445f).getParent()) == null) {
            return;
        }
        AccessibilityEvent accessibilityEventB = b(i7, 2048);
        accessibilityEventB.setContentChangeTypes(i10);
        parent.requestSendAccessibilityEvent(view, accessibilityEventB);
    }

    @Override // i0.b
    public final i getAccessibilityNodeProvider(View view) {
        if (this.f7446g == null) {
            this.f7446g = new a(this);
        }
        return this.f7446g;
    }

    /* JADX WARN: Code duplicated, block: B:116:0x0158 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:0x0158 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x0158 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x0158 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x00c2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x00c4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x00c6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:46:0x00da  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:51:0x010a  */
    /* JADX WARN: Code duplicated, block: B:54:0x0113  */
    /* JADX WARN: Code duplicated, block: B:57:0x0120  */
    /* JADX WARN: Code duplicated, block: B:66:0x0135  */
    /* JADX WARN: Code duplicated, block: B:68:0x0153  */
    /* JADX WARN: Code duplicated, block: B:89:0x01ae  */
    public final boolean h(int i7, Rect rect) {
        int i10;
        int i11;
        Object obj;
        Object obj2;
        g gVar;
        int i12;
        Rect rect2;
        int i13;
        Rect rect3;
        int i14;
        g gVar2;
        int i15;
        int iO;
        int iP;
        ArrayList arrayList = new ArrayList();
        f(arrayList);
        m mVar = new m();
        for (int i16 = 0; i16 < arrayList.size(); i16++) {
            mVar.c(((Integer) arrayList.get(i16)).intValue(), c(((Integer) arrayList.get(i16)).intValue()));
        }
        int i17 = this.f7448i;
        int i18 = Integer.MIN_VALUE;
        g gVar3 = i17 == Integer.MIN_VALUE ? null : (g) mVar.b(null, i17);
        r2.b bVar = f7439l;
        w6.e eVar = f7440m;
        View view = this.f7445f;
        if (i7 == 1 || i7 == 2) {
            i10 = 0;
            i11 = -1;
            WeakHashMap weakHashMap = o0.f6329a;
            boolean z10 = view.getLayoutDirection() == 1;
            eVar.getClass();
            int i19 = mVar.f6875c;
            ArrayList arrayList2 = new ArrayList(i19);
            for (int i20 = 0; i20 < i19; i20++) {
                arrayList2.add((g) mVar.f6874b[i20]);
            }
            Collections.sort(arrayList2, new c(z10, bVar));
            if (i7 == 1) {
                int size = arrayList2.size();
                if (gVar3 != null) {
                    size = arrayList2.indexOf(gVar3);
                }
                int i21 = size - 1;
                if (i21 >= 0) {
                    obj = arrayList2.get(i21);
                    obj2 = obj;
                } else {
                    obj2 = null;
                }
            } else {
                if (i7 != 2) {
                    throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD}.");
                }
                int size2 = arrayList2.size();
                int iLastIndexOf = (gVar3 == null ? -1 : arrayList2.lastIndexOf(gVar3)) + 1;
                if (iLastIndexOf < size2) {
                    obj = arrayList2.get(iLastIndexOf);
                    obj2 = obj;
                } else {
                    obj2 = null;
                }
            }
            gVar = (g) obj2;
        } else {
            if (i7 != 17 && i7 != 33 && i7 != 66 && i7 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            Rect rect4 = new Rect();
            int i22 = this.f7448i;
            if (i22 != Integer.MIN_VALUE) {
                i(i22).e(rect4);
            } else {
                if (rect != null) {
                    rect4.set(rect);
                } else {
                    int width = view.getWidth();
                    int height = view.getHeight();
                    if (i7 == 17) {
                        i11 = -1;
                        rect4.set(width, 0, width, height);
                    } else if (i7 == 33) {
                        i11 = -1;
                        rect4.set(0, height, width, height);
                    } else if (i7 == 66) {
                        rect4.set(-1, 0, -1, height);
                        i11 = -1;
                    } else {
                        if (i7 != 130) {
                            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                        }
                        rect4.set(0, -1, width, -1);
                        i11 = -1;
                    }
                }
                rect2 = new Rect(rect4);
                if (i7 != 17) {
                    i10 = 0;
                    rect2.offset(rect4.width() + 1, 0);
                } else if (i7 != 33) {
                    i10 = 0;
                    rect2.offset(0, rect4.height() + 1);
                } else if (i7 != 66) {
                    i10 = 0;
                    rect2.offset(-(rect4.width() + 1), 0);
                } else {
                    if (i7 == 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                    i10 = 0;
                    rect2.offset(0, -(rect4.height() + 1));
                }
                eVar.getClass();
                i13 = mVar.f6875c;
                rect3 = new Rect();
                gVar = null;
                for (i14 = i10; i14 < i13; i14++) {
                    gVar2 = (g) mVar.f6874b[i14];
                    if (gVar2 == gVar3) {
                        bVar.getClass();
                        gVar2.e(rect3);
                        if (t2.d.l(i7, rect4, rect3)) {
                            if (t2.d.l(i7, rect4, rect2) || t2.d.b(i7, rect4, rect3, rect2)) {
                                rect2.set(rect3);
                                gVar = gVar2;
                            } else if (t2.d.b(i7, rect4, rect2, rect3)) {
                                int iO2 = t2.d.o(i7, rect4, rect3);
                                int iP2 = t2.d.p(i7, rect4, rect3);
                                i15 = (iP2 * iP2) + (iO2 * 13 * iO2);
                                iO = t2.d.o(i7, rect4, rect2);
                                iP = t2.d.p(i7, rect4, rect2);
                                if (i15 < (iP * iP) + (iO * 13 * iO)) {
                                    rect2.set(rect3);
                                    gVar = gVar2;
                                }
                            }
                        }
                    }
                }
            }
            i11 = -1;
            rect2 = new Rect(rect4);
            if (i7 != 17) {
                i10 = 0;
                rect2.offset(rect4.width() + 1, 0);
            } else if (i7 != 33) {
                i10 = 0;
                rect2.offset(0, rect4.height() + 1);
            } else if (i7 != 66) {
                i10 = 0;
                rect2.offset(-(rect4.width() + 1), 0);
            } else {
                if (i7 == 130) {
                    throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                }
                i10 = 0;
                rect2.offset(0, -(rect4.height() + 1));
            }
            eVar.getClass();
            i13 = mVar.f6875c;
            rect3 = new Rect();
            gVar = null;
            while (i14 < i13) {
                gVar2 = (g) mVar.f6874b[i14];
                if (gVar2 == gVar3) {
                    bVar.getClass();
                    gVar2.e(rect3);
                    if (t2.d.l(i7, rect4, rect3)) {
                        if (t2.d.l(i7, rect4, rect2)) {
                            rect2.set(rect3);
                            gVar = gVar2;
                        } else if (t2.d.b(i7, rect4, rect2, rect3)) {
                            int iO3 = t2.d.o(i7, rect4, rect3);
                            int iP3 = t2.d.p(i7, rect4, rect3);
                            i15 = (iP3 * iP3) + (iO3 * 13 * iO3);
                            iO = t2.d.o(i7, rect4, rect2);
                            iP = t2.d.p(i7, rect4, rect2);
                            if (i15 < (iP * iP) + (iO * 13 * iO)) {
                                rect2.set(rect3);
                                gVar = gVar2;
                            }
                        }
                    }
                }
            }
        }
        g gVar4 = gVar;
        if (gVar4 != null) {
            int i23 = i10;
            while (true) {
                if (i23 >= mVar.f6875c) {
                    i12 = i11;
                    break;
                }
                if (mVar.f6874b[i23] == gVar4) {
                    i12 = i23;
                    break;
                }
                i23++;
            }
            i18 = mVar.f6873a[i12];
        }
        return o(i18);
    }

    public final g i(int i7) {
        if (i7 != -1) {
            return c(i7);
        }
        View view = this.f7445f;
        AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(view);
        g gVar = new g(accessibilityNodeInfoObtain);
        WeakHashMap weakHashMap = o0.f6329a;
        view.onInitializeAccessibilityNodeInfo(accessibilityNodeInfoObtain);
        ArrayList arrayList = new ArrayList();
        f(arrayList);
        if (accessibilityNodeInfoObtain.getChildCount() > 0 && arrayList.size() > 0) {
            throw new RuntimeException("Views cannot have both real and virtual children");
        }
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            gVar.f6407a.addChild(view, ((Integer) arrayList.get(i10)).intValue());
        }
        return gVar;
    }

    public abstract boolean j(int i7, int i10, Bundle bundle);

    public void k(int i7, AccessibilityEvent accessibilityEvent) {
    }

    public void l(g gVar) {
    }

    public abstract void m(int i7, g gVar);

    public void n(int i7, boolean z10) {
    }

    public final boolean o(int i7) {
        int i10;
        View view = this.f7445f;
        if ((!view.isFocused() && !view.requestFocus()) || (i10 = this.f7448i) == i7) {
            return false;
        }
        if (i10 != Integer.MIN_VALUE) {
            a(i10);
        }
        if (i7 == Integer.MIN_VALUE) {
            return false;
        }
        this.f7448i = i7;
        n(i7, true);
        p(i7, 8);
        return true;
    }

    @Override // i0.b
    public final void onInitializeAccessibilityNodeInfo(View view, g gVar) {
        super.onInitializeAccessibilityNodeInfo(view, gVar);
        l(gVar);
    }

    public final void p(int i7, int i10) {
        View view;
        ViewParent parent;
        if (i7 == Integer.MIN_VALUE || !this.f7444e.isEnabled() || (parent = (view = this.f7445f).getParent()) == null) {
            return;
        }
        parent.requestSendAccessibilityEvent(view, b(i7, i10));
    }
}
