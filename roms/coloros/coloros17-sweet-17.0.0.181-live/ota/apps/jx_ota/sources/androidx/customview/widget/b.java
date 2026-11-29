package androidx.customview.widget;

import a0.i;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.view.e0;
import androidx.core.view.f0;
import androidx.core.view.t0;
import com.allawn.cryptography.util.cbor.CborTagType;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;
import k.k;

/* JADX INFO: loaded from: classes.dex */
public abstract class b extends androidx.core.view.c {
    private static final String DEFAULT_CLASS_NAME = "android.view.View";
    public static final int HOST_ID = -1;
    public static final int INVALID_ID = Integer.MIN_VALUE;
    private static final Rect INVALID_PARENT_BOUNDS = new Rect(CborTagType.MAX_VALUE, CborTagType.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
    private static final c NODE_ADAPTER = new k9.a(1);
    private static final d SPARSE_VALUES_ADAPTER = new te.a(1);
    private final View mHost;
    private final AccessibilityManager mManager;
    private a mNodeProvider;
    private final Rect mTempScreenRect = new Rect();
    private final Rect mTempParentRect = new Rect();
    private final Rect mTempVisibleRect = new Rect();
    private final int[] mTempGlobalRect = new int[2];
    int mAccessibilityFocusedVirtualViewId = Integer.MIN_VALUE;
    int mKeyboardFocusedVirtualViewId = Integer.MIN_VALUE;
    private int mHoveredVirtualViewId = Integer.MIN_VALUE;

    public b(View view) {
        if (view == null) {
            throw new IllegalArgumentException("View may not be null");
        }
        this.mHost = view;
        this.mManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        view.setFocusable(true);
        WeakHashMap weakHashMap = t0.f1408a;
        if (e0.c(view) == 0) {
            e0.s(view, 1);
        }
    }

    public final AccessibilityEvent a(int i9, int i10) {
        if (i9 == -1) {
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i10);
            this.mHost.onInitializeAccessibilityEvent(accessibilityEventObtain);
            return accessibilityEventObtain;
        }
        AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain(i10);
        a0.e eVarObtainAccessibilityNodeInfo = obtainAccessibilityNodeInfo(i9);
        accessibilityEventObtain2.getText().add(eVarObtainAccessibilityNodeInfo.e());
        AccessibilityNodeInfo accessibilityNodeInfo = eVarObtainAccessibilityNodeInfo.f32a;
        accessibilityEventObtain2.setContentDescription(accessibilityNodeInfo.getContentDescription());
        accessibilityEventObtain2.setScrollable(accessibilityNodeInfo.isScrollable());
        accessibilityEventObtain2.setPassword(accessibilityNodeInfo.isPassword());
        accessibilityEventObtain2.setEnabled(accessibilityNodeInfo.isEnabled());
        accessibilityEventObtain2.setChecked(accessibilityNodeInfo.isChecked());
        onPopulateEventForVirtualView(i9, accessibilityEventObtain2);
        if (accessibilityEventObtain2.getText().isEmpty() && accessibilityEventObtain2.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
        }
        accessibilityEventObtain2.setClassName(accessibilityNodeInfo.getClassName());
        i.a(accessibilityEventObtain2, this.mHost, i9);
        accessibilityEventObtain2.setPackageName(this.mHost.getContext().getPackageName());
        return accessibilityEventObtain2;
    }

    public final a0.e b(int i9) {
        AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain();
        a0.e eVar = new a0.e(accessibilityNodeInfoObtain);
        accessibilityNodeInfoObtain.setEnabled(true);
        accessibilityNodeInfoObtain.setFocusable(true);
        eVar.h(DEFAULT_CLASS_NAME);
        Rect rect = INVALID_PARENT_BOUNDS;
        eVar.g(rect);
        accessibilityNodeInfoObtain.setBoundsInScreen(rect);
        accessibilityNodeInfoObtain.setParent(this.mHost);
        onPopulateNodeForVirtualView(i9, eVar);
        if (eVar.e() == null && accessibilityNodeInfoObtain.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        eVar.d(this.mTempParentRect);
        if (this.mTempParentRect.equals(rect)) {
            throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        }
        int actions = accessibilityNodeInfoObtain.getActions();
        if ((actions & 64) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        if ((actions & 128) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        accessibilityNodeInfoObtain.setPackageName(this.mHost.getContext().getPackageName());
        View view = this.mHost;
        eVar.f33b = i9;
        accessibilityNodeInfoObtain.setSource(view, i9);
        if (this.mAccessibilityFocusedVirtualViewId == i9) {
            accessibilityNodeInfoObtain.setAccessibilityFocused(true);
            eVar.a(128);
        } else {
            accessibilityNodeInfoObtain.setAccessibilityFocused(false);
            eVar.a(64);
        }
        boolean z10 = this.mKeyboardFocusedVirtualViewId == i9;
        if (z10) {
            eVar.a(2);
        } else if (accessibilityNodeInfoObtain.isFocusable()) {
            eVar.a(1);
        }
        accessibilityNodeInfoObtain.setFocused(z10);
        this.mHost.getLocationOnScreen(this.mTempGlobalRect);
        accessibilityNodeInfoObtain.getBoundsInScreen(this.mTempScreenRect);
        if (this.mTempScreenRect.equals(rect)) {
            eVar.d(this.mTempScreenRect);
            this.mTempScreenRect.offset(this.mTempGlobalRect[0] - this.mHost.getScrollX(), this.mTempGlobalRect[1] - this.mHost.getScrollY());
        }
        if (this.mHost.getLocalVisibleRect(this.mTempVisibleRect)) {
            this.mTempVisibleRect.offset(this.mTempGlobalRect[0] - this.mHost.getScrollX(), this.mTempGlobalRect[1] - this.mHost.getScrollY());
            if (this.mTempScreenRect.intersect(this.mTempVisibleRect)) {
                accessibilityNodeInfoObtain.setBoundsInScreen(this.mTempScreenRect);
                Rect rect2 = this.mTempScreenRect;
                if (rect2 != null && !rect2.isEmpty() && this.mHost.getWindowVisibility() == 0) {
                    Object parent = this.mHost.getParent();
                    while (parent instanceof View) {
                        View view2 = (View) parent;
                        if (view2.getAlpha() > 0.0f && view2.getVisibility() == 0) {
                            parent = view2.getParent();
                        }
                    }
                    if (parent != null) {
                        eVar.f32a.setVisibleToUser(true);
                    }
                }
            }
        }
        return eVar;
    }

    /* JADX WARN: Code duplicated, block: B:67:0x0143  */
    /* JADX WARN: Code duplicated, block: B:87:0x0199  */
    public final boolean c(int i9, Rect rect) {
        Object obj;
        a0.e eVar;
        int i10;
        ArrayList arrayList = new ArrayList();
        getVisibleVirtualViews(arrayList);
        k kVar = new k();
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            kVar.d(((Integer) arrayList.get(i11)).intValue(), b(((Integer) arrayList.get(i11)).intValue()));
        }
        int i12 = this.mKeyboardFocusedVirtualViewId;
        a0.e eVar2 = i12 == Integer.MIN_VALUE ? null : (a0.e) kVar.c(i12, null);
        int i13 = -1;
        if (i9 == 1 || i9 == 2) {
            View view = this.mHost;
            WeakHashMap weakHashMap = t0.f1408a;
            boolean z10 = f0.d(view) == 1;
            d dVar = SPARSE_VALUES_ADAPTER;
            c cVar = NODE_ADAPTER;
            ((te.a) dVar).getClass();
            int i14 = kVar.c;
            ArrayList arrayList2 = new ArrayList(i14);
            for (int i15 = 0; i15 < i14; i15++) {
                arrayList2.add((a0.e) kVar.f10578b[i15]);
            }
            Collections.sort(arrayList2, new e(z10, cVar));
            if (i9 == 1) {
                int size = arrayList2.size();
                if (eVar2 != null) {
                    size = arrayList2.indexOf(eVar2);
                }
                int i16 = size - 1;
                if (i16 >= 0) {
                    obj = arrayList2.get(i16);
                } else {
                    obj = null;
                }
            } else {
                if (i9 != 2) {
                    throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD}.");
                }
                int size2 = arrayList2.size();
                int iLastIndexOf = (eVar2 == null ? -1 : arrayList2.lastIndexOf(eVar2)) + 1;
                if (iLastIndexOf < size2) {
                    obj = arrayList2.get(iLastIndexOf);
                } else {
                    obj = null;
                }
            }
            eVar = (a0.e) obj;
        } else {
            if (i9 != 17 && i9 != 33 && i9 != 66 && i9 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            Rect rect2 = new Rect();
            int i17 = this.mKeyboardFocusedVirtualViewId;
            if (i17 != Integer.MIN_VALUE) {
                obtainAccessibilityNodeInfo(i17).d(rect2);
            } else if (rect != null) {
                rect2.set(rect);
            } else {
                View view2 = this.mHost;
                int width = view2.getWidth();
                int height = view2.getHeight();
                if (i9 == 17) {
                    rect2.set(width, 0, width, height);
                } else if (i9 == 33) {
                    rect2.set(0, height, width, height);
                } else if (i9 == 66) {
                    rect2.set(-1, 0, -1, height);
                } else {
                    if (i9 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                    rect2.set(0, -1, width, -1);
                }
            }
            d dVar2 = SPARSE_VALUES_ADAPTER;
            c cVar2 = NODE_ADAPTER;
            Rect rect3 = new Rect(rect2);
            if (i9 == 17) {
                rect3.offset(rect2.width() + 1, 0);
            } else if (i9 == 33) {
                rect3.offset(0, rect2.height() + 1);
            } else if (i9 == 66) {
                rect3.offset(-(rect2.width() + 1), 0);
            } else {
                if (i9 != 130) {
                    throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                }
                rect3.offset(0, -(rect2.height() + 1));
            }
            ((te.a) dVar2).getClass();
            int i18 = kVar.c;
            Rect rect4 = new Rect();
            eVar = null;
            for (int i19 = 0; i19 < i18; i19++) {
                a0.e eVar3 = (a0.e) kVar.f10578b[i19];
                if (eVar3 != eVar2) {
                    ((k9.a) cVar2).getClass();
                    eVar3.d(rect4);
                    if (e9.a.H(i9, rect2, rect4)) {
                        if (!e9.a.H(i9, rect2, rect3) || e9.a.b(i9, rect2, rect4, rect3)) {
                            rect3.set(rect4);
                            eVar = eVar3;
                        } else if (!e9.a.b(i9, rect2, rect3, rect4)) {
                            int iM = e9.a.M(i9, rect2, rect4);
                            int iO = e9.a.O(i9, rect2, rect4);
                            int i20 = (iO * iO) + (iM * 13 * iM);
                            int iM2 = e9.a.M(i9, rect2, rect3);
                            int iO2 = e9.a.O(i9, rect2, rect3);
                            if (i20 < (iO2 * iO2) + (iM2 * 13 * iM2)) {
                                rect3.set(rect4);
                                eVar = eVar3;
                            }
                        }
                    }
                }
            }
        }
        a0.e eVar4 = eVar;
        if (eVar4 == null) {
            i10 = Integer.MIN_VALUE;
        } else {
            for (int i21 = 0; i21 < kVar.c; i21++) {
                if (kVar.f10578b[i21] == eVar4) {
                    i13 = i21;
                    break;
                }
            }
            i10 = kVar.f10577a[i13];
        }
        return requestKeyboardFocusForVirtualView(i10);
    }

    public final boolean clearKeyboardFocusForVirtualView(int i9) {
        if (this.mKeyboardFocusedVirtualViewId != i9) {
            return false;
        }
        this.mKeyboardFocusedVirtualViewId = Integer.MIN_VALUE;
        onVirtualViewKeyboardFocusChanged(i9, false);
        sendEventForVirtualView(i9, 8);
        return true;
    }

    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        int i9;
        if (!this.mManager.isEnabled() || !this.mManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 7 || action == 9) {
            int virtualViewAt = getVirtualViewAt(motionEvent.getX(), motionEvent.getY());
            int i10 = this.mHoveredVirtualViewId;
            if (i10 != virtualViewAt) {
                this.mHoveredVirtualViewId = virtualViewAt;
                sendEventForVirtualView(virtualViewAt, 128);
                sendEventForVirtualView(i10, 256);
            }
            return virtualViewAt != Integer.MIN_VALUE;
        }
        if (action != 10 || (i9 = this.mHoveredVirtualViewId) == Integer.MIN_VALUE) {
            return false;
        }
        if (i9 != Integer.MIN_VALUE) {
            this.mHoveredVirtualViewId = Integer.MIN_VALUE;
            sendEventForVirtualView(Integer.MIN_VALUE, 128);
            sendEventForVirtualView(i9, 256);
        }
        return true;
    }

    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int i9 = 0;
        if (keyEvent.getAction() == 1) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 61) {
            if (keyEvent.hasNoModifiers()) {
                return c(2, null);
            }
            if (keyEvent.hasModifiers(1)) {
                return c(1, null);
            }
            return false;
        }
        int i10 = 66;
        if (keyCode != 66) {
            switch (keyCode) {
                case 19:
                case 20:
                case 21:
                case 22:
                    if (!keyEvent.hasNoModifiers()) {
                        return false;
                    }
                    if (keyCode == 19) {
                        i10 = 33;
                    } else if (keyCode == 21) {
                        i10 = 17;
                    } else if (keyCode != 22) {
                        i10 = 130;
                    }
                    int repeatCount = keyEvent.getRepeatCount() + 1;
                    boolean z10 = false;
                    while (i9 < repeatCount && c(i10, null)) {
                        i9++;
                        z10 = true;
                    }
                    return z10;
                case 23:
                    break;
                default:
                    return false;
            }
        }
        if (!keyEvent.hasNoModifiers() || keyEvent.getRepeatCount() != 0) {
            return false;
        }
        int i11 = this.mKeyboardFocusedVirtualViewId;
        if (i11 != Integer.MIN_VALUE) {
            onPerformActionForVirtualView(i11, 16, null);
        }
        return true;
    }

    public final int getAccessibilityFocusedVirtualViewId() {
        return this.mAccessibilityFocusedVirtualViewId;
    }

    @Override // androidx.core.view.c
    public a0.g getAccessibilityNodeProvider(View view) {
        if (this.mNodeProvider == null) {
            this.mNodeProvider = new a(this);
        }
        return this.mNodeProvider;
    }

    @Deprecated
    public int getFocusedVirtualView() {
        return getAccessibilityFocusedVirtualViewId();
    }

    public final int getKeyboardFocusedVirtualViewId() {
        return this.mKeyboardFocusedVirtualViewId;
    }

    public abstract int getVirtualViewAt(float f3, float f10);

    public abstract void getVisibleVirtualViews(List list);

    public final void invalidateRoot() {
        invalidateVirtualView(-1, 1);
    }

    public final void invalidateVirtualView(int i9) {
        invalidateVirtualView(i9, 0);
    }

    public a0.e obtainAccessibilityNodeInfo(int i9) {
        if (i9 != -1) {
            return b(i9);
        }
        AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(this.mHost);
        a0.e eVar = new a0.e(accessibilityNodeInfoObtain);
        View view = this.mHost;
        WeakHashMap weakHashMap = t0.f1408a;
        view.onInitializeAccessibilityNodeInfo(accessibilityNodeInfoObtain);
        ArrayList arrayList = new ArrayList();
        getVisibleVirtualViews(arrayList);
        if (accessibilityNodeInfoObtain.getChildCount() > 0 && arrayList.size() > 0) {
            throw new RuntimeException("Views cannot have both real and virtual children");
        }
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            eVar.f32a.addChild(this.mHost, ((Integer) arrayList.get(i10)).intValue());
        }
        return eVar;
    }

    public final void onFocusChanged(boolean z10, int i9, Rect rect) {
        int i10 = this.mKeyboardFocusedVirtualViewId;
        if (i10 != Integer.MIN_VALUE) {
            clearKeyboardFocusForVirtualView(i10);
        }
        if (z10) {
            c(i9, rect);
        }
    }

    @Override // androidx.core.view.c
    public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(view, accessibilityEvent);
        onPopulateEventForHost(accessibilityEvent);
    }

    @Override // androidx.core.view.c
    public void onInitializeAccessibilityNodeInfo(View view, a0.e eVar) {
        super.onInitializeAccessibilityNodeInfo(view, eVar);
        onPopulateNodeForHost(eVar);
    }

    public abstract boolean onPerformActionForVirtualView(int i9, int i10, Bundle bundle);

    public void onPopulateEventForHost(AccessibilityEvent accessibilityEvent) {
    }

    public void onPopulateEventForVirtualView(int i9, AccessibilityEvent accessibilityEvent) {
    }

    public void onPopulateNodeForHost(a0.e eVar) {
    }

    public abstract void onPopulateNodeForVirtualView(int i9, a0.e eVar);

    public void onVirtualViewKeyboardFocusChanged(int i9, boolean z10) {
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002a  */
    public boolean performAction(int i9, int i10, Bundle bundle) {
        int i11;
        if (i9 == -1) {
            View view = this.mHost;
            WeakHashMap weakHashMap = t0.f1408a;
            return e0.j(view, i10, bundle);
        }
        boolean z10 = true;
        if (i10 == 1) {
            return requestKeyboardFocusForVirtualView(i9);
        }
        if (i10 == 2) {
            return clearKeyboardFocusForVirtualView(i9);
        }
        if (i10 != 64) {
            if (i10 != 128) {
                return onPerformActionForVirtualView(i9, i10, bundle);
            }
            if (this.mAccessibilityFocusedVirtualViewId == i9) {
                this.mAccessibilityFocusedVirtualViewId = Integer.MIN_VALUE;
                this.mHost.invalidate();
                sendEventForVirtualView(i9, 65536);
            } else {
                z10 = false;
            }
        } else if (this.mManager.isEnabled() && this.mManager.isTouchExplorationEnabled() && (i11 = this.mAccessibilityFocusedVirtualViewId) != i9) {
            if (i11 != Integer.MIN_VALUE) {
                this.mAccessibilityFocusedVirtualViewId = Integer.MIN_VALUE;
                this.mHost.invalidate();
                sendEventForVirtualView(i11, 65536);
            }
            this.mAccessibilityFocusedVirtualViewId = i9;
            this.mHost.invalidate();
            sendEventForVirtualView(i9, 32768);
        } else {
            z10 = false;
        }
        return z10;
    }

    public final boolean requestKeyboardFocusForVirtualView(int i9) {
        int i10;
        if ((!this.mHost.isFocused() && !this.mHost.requestFocus()) || (i10 = this.mKeyboardFocusedVirtualViewId) == i9) {
            return false;
        }
        if (i10 != Integer.MIN_VALUE) {
            clearKeyboardFocusForVirtualView(i10);
        }
        if (i9 == Integer.MIN_VALUE) {
            return false;
        }
        this.mKeyboardFocusedVirtualViewId = i9;
        onVirtualViewKeyboardFocusChanged(i9, true);
        sendEventForVirtualView(i9, 8);
        return true;
    }

    public final boolean sendEventForVirtualView(int i9, int i10) {
        ViewParent parent;
        if (i9 == Integer.MIN_VALUE || !this.mManager.isEnabled() || (parent = this.mHost.getParent()) == null) {
            return false;
        }
        return parent.requestSendAccessibilityEvent(this.mHost, a(i9, i10));
    }

    public final void invalidateVirtualView(int i9, int i10) {
        ViewParent parent;
        if (i9 == Integer.MIN_VALUE || !this.mManager.isEnabled() || (parent = this.mHost.getParent()) == null) {
            return;
        }
        AccessibilityEvent accessibilityEventA = a(i9, 2048);
        a0.b.b(accessibilityEventA, i10);
        parent.requestSendAccessibilityEvent(this.mHost, accessibilityEventA);
    }
}
