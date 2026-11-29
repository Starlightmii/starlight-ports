package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.widget.PopupWindow;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ViewStubCompat;
import com.oplus.systemui.plugins.R;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.g1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class WindowCallbackC0193g1 implements Window.Callback {
    public final Window.Callback b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final /* synthetic */ LayoutInflaterFactory2C0332l1 f;

    public WindowCallbackC0193g1(LayoutInflaterFactory2C0332l1 layoutInflaterFactory2C0332l1, Window.Callback callback) {
        this.f = layoutInflaterFactory2C0332l1;
        if (callback == null) {
            throw new IllegalArgumentException("Window callback may not be null");
        }
        this.b = callback;
    }

    public final void a(Window.Callback callback) {
        try {
            this.c = true;
            callback.onContentChanged();
        } finally {
            this.c = false;
        }
    }

    public final boolean b(int i, Menu menu) {
        return this.b.onMenuOpened(i, menu);
    }

    public final void c(int i, Menu menu) {
        this.b.onPanelClosed(i, menu);
    }

    public final void d(List list, Menu menu, int i) {
        Hq.a(this.b, list, menu, i);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        return this.b.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean z = this.d;
        Window.Callback callback = this.b;
        if (z) {
            return callback.dispatchKeyEvent(keyEvent);
        }
        return this.f.k(keyEvent) || callback.dispatchKeyEvent(keyEvent);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003a  */
    /* JADX WARN: Code duplicated, block: B:18:0x003c  */
    /* JADX WARN: Code duplicated, block: B:25:0x0051  */
    /* JADX WARN: Code duplicated, block: B:27:0x0055  */
    @Override // android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        C0304k1 c0304k1;
        boolean z;
        boolean zV;
        MenuC0069bg menuC0069bg;
        boolean zPerformShortcut;
        if (!this.b.dispatchKeyShortcutEvent(keyEvent)) {
            int keyCode = keyEvent.getKeyCode();
            LayoutInflaterFactory2C0332l1 layoutInflaterFactory2C0332l1 = this.f;
            Lq lqR = layoutInflaterFactory2C0332l1.r();
            if (lqR == null) {
                c0304k1 = layoutInflaterFactory2C0332l1.G;
                if (c0304k1 == null && layoutInflaterFactory2C0332l1.v(c0304k1, keyEvent.getKeyCode(), keyEvent)) {
                    C0304k1 c0304k2 = layoutInflaterFactory2C0332l1.G;
                    if (c0304k2 != null) {
                        c0304k2.l = true;
                    }
                } else {
                    if (layoutInflaterFactory2C0332l1.G == null) {
                        C0304k1 c0304k1Q = layoutInflaterFactory2C0332l1.q(0);
                        layoutInflaterFactory2C0332l1.w(c0304k1Q, keyEvent);
                        zV = layoutInflaterFactory2C0332l1.v(c0304k1Q, keyEvent.getKeyCode(), keyEvent);
                        c0304k1Q.k = false;
                        if (zV) {
                        }
                    }
                    z = false;
                }
                z = true;
            } else {
                Kq kq = lqR.i1;
                if (kq == null || (menuC0069bg = kq.e) == null) {
                    zPerformShortcut = false;
                } else {
                    menuC0069bg.setQwertyMode(KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1);
                    zPerformShortcut = menuC0069bg.performShortcut(keyCode, keyEvent, 0);
                }
                if (zPerformShortcut) {
                    z = true;
                } else {
                    c0304k1 = layoutInflaterFactory2C0332l1.G;
                    if (c0304k1 == null) {
                        if (layoutInflaterFactory2C0332l1.G == null) {
                            C0304k1 c0304k1Q2 = layoutInflaterFactory2C0332l1.q(0);
                            layoutInflaterFactory2C0332l1.w(c0304k1Q2, keyEvent);
                            zV = layoutInflaterFactory2C0332l1.v(c0304k1Q2, keyEvent.getKeyCode(), keyEvent);
                            c0304k1Q2.k = false;
                            if (zV) {
                                z = true;
                            }
                        }
                        z = false;
                    } else {
                        if (layoutInflaterFactory2C0332l1.G == null) {
                            C0304k1 c0304k1Q3 = layoutInflaterFactory2C0332l1.q(0);
                            layoutInflaterFactory2C0332l1.w(c0304k1Q3, keyEvent);
                            zV = layoutInflaterFactory2C0332l1.v(c0304k1Q3, keyEvent.getKeyCode(), keyEvent);
                            c0304k1Q3.k = false;
                            if (zV) {
                                z = true;
                            }
                        }
                        z = false;
                    }
                }
            }
            if (!z) {
                return false;
            }
        }
        return true;
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return this.b.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.b.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        return this.b.dispatchTrackballEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeFinished(ActionMode actionMode) {
        this.b.onActionModeFinished(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeStarted(ActionMode actionMode) {
        this.b.onActionModeStarted(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onAttachedToWindow() {
        this.b.onAttachedToWindow();
    }

    @Override // android.view.Window.Callback
    public final void onContentChanged() {
        if (this.c) {
            this.b.onContentChanged();
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        if (i != 0 || (menu instanceof MenuC0069bg)) {
            return this.b.onCreatePanelMenu(i, menu);
        }
        return false;
    }

    @Override // android.view.Window.Callback
    public final View onCreatePanelView(int i) {
        return this.b.onCreatePanelView(i);
    }

    @Override // android.view.Window.Callback
    public final void onDetachedFromWindow() {
        this.b.onDetachedFromWindow();
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        return this.b.onMenuItemSelected(i, menuItem);
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuOpened(int i, Menu menu) {
        b(i, menu);
        LayoutInflaterFactory2C0332l1 layoutInflaterFactory2C0332l1 = this.f;
        if (i != 108) {
            layoutInflaterFactory2C0332l1.getClass();
            return true;
        }
        Lq lqR = layoutInflaterFactory2C0332l1.r();
        if (lqR != null && true != lqR.l1) {
            lqR.l1 = true;
            ArrayList arrayList = lqR.m1;
            if (arrayList.size() > 0) {
                arrayList.get(0).getClass();
                throw new ClassCastException();
            }
        }
        return true;
    }

    @Override // android.view.Window.Callback
    public final void onPanelClosed(int i, Menu menu) {
        if (this.e) {
            this.b.onPanelClosed(i, menu);
            return;
        }
        c(i, menu);
        LayoutInflaterFactory2C0332l1 layoutInflaterFactory2C0332l1 = this.f;
        if (i != 108) {
            if (i != 0) {
                layoutInflaterFactory2C0332l1.getClass();
                return;
            }
            C0304k1 c0304k1Q = layoutInflaterFactory2C0332l1.q(i);
            if (c0304k1Q.m) {
                layoutInflaterFactory2C0332l1.j(c0304k1Q, false);
                return;
            }
            return;
        }
        Lq lqR = layoutInflaterFactory2C0332l1.r();
        if (lqR == null || !lqR.l1) {
            return;
        }
        lqR.l1 = false;
        ArrayList arrayList = lqR.m1;
        if (arrayList.size() <= 0) {
            return;
        }
        arrayList.get(0).getClass();
        throw new ClassCastException();
    }

    @Override // android.view.Window.Callback
    public final void onPointerCaptureChanged(boolean z) {
        Iq.a(this.b, z);
    }

    @Override // android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        MenuC0069bg menuC0069bg = menu instanceof MenuC0069bg ? (MenuC0069bg) menu : null;
        if (i == 0 && menuC0069bg == null) {
            return false;
        }
        if (menuC0069bg != null) {
            menuC0069bg.y = true;
        }
        boolean zOnPreparePanel = this.b.onPreparePanel(i, view, menu);
        if (menuC0069bg != null) {
            menuC0069bg.y = false;
        }
        return zOnPreparePanel;
    }

    @Override // android.view.Window.Callback
    public final void onProvideKeyboardShortcuts(List list, Menu menu, int i) {
        MenuC0069bg menuC0069bg = this.f.q(0).h;
        if (menuC0069bg != null) {
            d(list, menuC0069bg, i);
        } else {
            d(list, menu, i);
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested(SearchEvent searchEvent) {
        return Gq.a(this.b, searchEvent);
    }

    @Override // android.view.Window.Callback
    public final void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        this.b.onWindowAttributesChanged(layoutParams);
    }

    @Override // android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        this.b.onWindowFocusChanged(z);
    }

    /* JADX WARN: Code duplicated, block: B:57:0x018c  */
    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i) {
        boolean z;
        ViewGroup viewGroup;
        LayoutInflaterFactory2C0332l1 layoutInflaterFactory2C0332l1 = this.f;
        if (!layoutInflaterFactory2C0332l1.s || i != 0) {
            return Gq.b(this.b, callback, i);
        }
        Context context = layoutInflaterFactory2C0332l1.f;
        R7 r7 = new R7();
        r7.a = context;
        r7.b = callback;
        r7.c = new ArrayList();
        r7.d = new Xl(0);
        AbstractC0387n0 abstractC0387n0 = layoutInflaterFactory2C0332l1.n;
        if (abstractC0387n0 != null) {
            abstractC0387n0.a();
        }
        C0667x1 c0667x1 = new C0667x1(layoutInflaterFactory2C0332l1, r7);
        Lq lqR = layoutInflaterFactory2C0332l1.r();
        if (lqR != null) {
            Kq kq = lqR.i1;
            if (kq != null) {
                kq.a();
            }
            lqR.c1.setHideOnContentScrollEnabled(false);
            lqR.f1.e();
            Kq kq2 = new Kq(lqR, lqR.f1.getContext(), c0667x1);
            MenuC0069bg menuC0069bg = kq2.e;
            menuC0069bg.w();
            try {
                boolean zL = ((R7) kq2.f.c).l(kq2, menuC0069bg);
                menuC0069bg.v();
                if (zL) {
                    lqR.i1 = kq2;
                    kq2.i();
                    lqR.f1.c(kq2);
                    lqR.O(true);
                } else {
                    kq2 = null;
                }
                layoutInflaterFactory2C0332l1.n = kq2;
            } catch (Throwable th) {
                menuC0069bg.v();
                throw th;
            }
        }
        if (layoutInflaterFactory2C0332l1.n == null) {
            C0524rq c0524rq = layoutInflaterFactory2C0332l1.r;
            if (c0524rq != null) {
                c0524rq.b();
            }
            AbstractC0387n0 abstractC0387n1 = layoutInflaterFactory2C0332l1.n;
            if (abstractC0387n1 != null) {
                abstractC0387n1.a();
            }
            if (layoutInflaterFactory2C0332l1.o == null) {
                if (layoutInflaterFactory2C0332l1.C) {
                    TypedValue typedValue = new TypedValue();
                    Context context2 = layoutInflaterFactory2C0332l1.f;
                    Resources.Theme theme = context2.getTheme();
                    theme.resolveAttribute(R.attr.actionBarTheme, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme themeNewTheme = context2.getResources().newTheme();
                        themeNewTheme.setTo(theme);
                        themeNewTheme.applyStyle(typedValue.resourceId, true);
                        X7 x7 = new X7(context2, 0);
                        x7.getTheme().setTo(themeNewTheme);
                        context2 = x7;
                    }
                    layoutInflaterFactory2C0332l1.o = new ActionBarContextView(context2, null);
                    PopupWindow popupWindow = new PopupWindow(context2, (AttributeSet) null, R.attr.actionModePopupWindowStyle);
                    layoutInflaterFactory2C0332l1.p = popupWindow;
                    AbstractC0572ti.d(popupWindow, 2);
                    layoutInflaterFactory2C0332l1.p.setContentView(layoutInflaterFactory2C0332l1.o);
                    layoutInflaterFactory2C0332l1.p.setWidth(-1);
                    context2.getTheme().resolveAttribute(R.attr.actionBarSize, typedValue, true);
                    layoutInflaterFactory2C0332l1.o.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, context2.getResources().getDisplayMetrics()));
                    layoutInflaterFactory2C0332l1.p.setHeight(-2);
                    layoutInflaterFactory2C0332l1.q = new RunnableC0026a1(layoutInflaterFactory2C0332l1, 1);
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) layoutInflaterFactory2C0332l1.u.findViewById(R.id.action_mode_bar_stub);
                    if (viewStubCompat != null) {
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(layoutInflaterFactory2C0332l1.o()));
                        layoutInflaterFactory2C0332l1.o = (ActionBarContextView) viewStubCompat.a();
                    }
                }
            }
            if (layoutInflaterFactory2C0332l1.o != null) {
                C0524rq c0524rq2 = layoutInflaterFactory2C0332l1.r;
                if (c0524rq2 != null) {
                    c0524rq2.b();
                }
                layoutInflaterFactory2C0332l1.o.e();
                Context context3 = layoutInflaterFactory2C0332l1.o.getContext();
                ActionBarContextView actionBarContextView = layoutInflaterFactory2C0332l1.o;
                Bm bm = new Bm();
                bm.d = context3;
                bm.e = actionBarContextView;
                bm.f = c0667x1;
                MenuC0069bg menuC0069bg2 = new MenuC0069bg(actionBarContextView.getContext());
                menuC0069bg2.l = 1;
                bm.i = menuC0069bg2;
                menuC0069bg2.e = bm;
                if (r7.l(bm, menuC0069bg2)) {
                    bm.i();
                    layoutInflaterFactory2C0332l1.o.c(bm);
                    layoutInflaterFactory2C0332l1.n = bm;
                    if (!layoutInflaterFactory2C0332l1.t || (viewGroup = layoutInflaterFactory2C0332l1.u) == null) {
                        z = false;
                    } else {
                        WeakHashMap weakHashMap = Yp.a;
                        if (viewGroup.isLaidOut()) {
                            z = true;
                        } else {
                            z = false;
                        }
                    }
                    if (z) {
                        layoutInflaterFactory2C0332l1.o.setAlpha(0.0f);
                        C0524rq c0524rqA = Yp.a(layoutInflaterFactory2C0332l1.o);
                        c0524rqA.a(1.0f);
                        layoutInflaterFactory2C0332l1.r = c0524rqA;
                        c0524rqA.d(new C0082c1(1, layoutInflaterFactory2C0332l1));
                    } else {
                        layoutInflaterFactory2C0332l1.o.setAlpha(1.0f);
                        layoutInflaterFactory2C0332l1.o.setVisibility(0);
                        if (layoutInflaterFactory2C0332l1.o.getParent() instanceof View) {
                            View view = (View) layoutInflaterFactory2C0332l1.o.getParent();
                            WeakHashMap weakHashMap2 = Yp.a;
                            Op.c(view);
                        }
                    }
                    if (layoutInflaterFactory2C0332l1.p != null) {
                        layoutInflaterFactory2C0332l1.g.getDecorView().post(layoutInflaterFactory2C0332l1.q);
                    }
                } else {
                    layoutInflaterFactory2C0332l1.n = null;
                }
            }
            layoutInflaterFactory2C0332l1.y();
            layoutInflaterFactory2C0332l1.n = layoutInflaterFactory2C0332l1.n;
        }
        layoutInflaterFactory2C0332l1.y();
        AbstractC0387n0 abstractC0387n2 = layoutInflaterFactory2C0332l1.n;
        if (abstractC0387n2 != null) {
            return r7.e(abstractC0387n2);
        }
        return null;
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested() {
        return this.b.onSearchRequested();
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        return null;
    }
}
