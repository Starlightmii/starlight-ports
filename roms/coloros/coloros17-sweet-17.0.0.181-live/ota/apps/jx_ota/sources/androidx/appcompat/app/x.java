package androidx.appcompat.app;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ActionMode;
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
import androidx.appcompat.R$attr;
import androidx.appcompat.R$id;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.core.view.z0;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class x implements Window.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Window.Callback f534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ra.a f535b;
    public boolean c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f536e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f0 f537f;

    public x(f0 f0Var, Window.Callback callback) {
        this.f537f = f0Var;
        if (callback == null) {
            throw new IllegalArgumentException("Window callback may not be null");
        }
        this.f534a = callback;
    }

    public final void a(Window.Callback callback) {
        try {
            this.c = true;
            callback.onContentChanged();
        } finally {
            this.c = false;
        }
    }

    public final boolean b(int i9, Menu menu) {
        return this.f534a.onMenuOpened(i9, menu);
    }

    public final void c(int i9, Menu menu) {
        this.f534a.onPanelClosed(i9, menu);
    }

    public final void d(List list, Menu menu, int i9) {
        g.l.a(this.f534a, list, menu, i9);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        return this.f534a.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean z10 = this.d;
        Window.Callback callback = this.f534a;
        if (z10) {
            return callback.dispatchKeyEvent(keyEvent);
        }
        return this.f537f.r(keyEvent) || callback.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        if (this.f534a.dispatchKeyShortcutEvent(keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        f0 f0Var = this.f537f;
        f0Var.x();
        o9.e eVar = f0Var.f443s;
        if (eVar != null && eVar.I(keyCode, keyEvent)) {
            return true;
        }
        d0 d0Var = f0Var.Q;
        if (d0Var != null && f0Var.C(d0Var, keyEvent.getKeyCode(), keyEvent)) {
            d0 d0Var2 = f0Var.Q;
            if (d0Var2 == null) {
                return true;
            }
            d0Var2.f394l = true;
            return true;
        }
        if (f0Var.Q == null) {
            d0 d0VarW = f0Var.w(0);
            f0Var.D(d0VarW, keyEvent);
            boolean zC = f0Var.C(d0VarW, keyEvent.getKeyCode(), keyEvent);
            d0VarW.f393k = false;
            if (zC) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return this.f534a.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.f534a.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        return this.f534a.dispatchTrackballEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeFinished(ActionMode actionMode) {
        this.f534a.onActionModeFinished(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeStarted(ActionMode actionMode) {
        this.f534a.onActionModeStarted(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onAttachedToWindow() {
        this.f534a.onAttachedToWindow();
    }

    @Override // android.view.Window.Callback
    public final void onContentChanged() {
        if (this.c) {
            this.f534a.onContentChanged();
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i9, Menu menu) {
        if (i9 != 0 || (menu instanceof MenuBuilder)) {
            return this.f534a.onCreatePanelMenu(i9, menu);
        }
        return false;
    }

    @Override // android.view.Window.Callback
    public final View onCreatePanelView(int i9) {
        ra.a aVar = this.f535b;
        if (aVar != null) {
            View view = i9 == 0 ? new View(((q0) aVar.f12797a).f498n.f899a.getContext()) : null;
            if (view != null) {
                return view;
            }
        }
        return this.f534a.onCreatePanelView(i9);
    }

    @Override // android.view.Window.Callback
    public final void onDetachedFromWindow() {
        this.f534a.onDetachedFromWindow();
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuItemSelected(int i9, MenuItem menuItem) {
        return this.f534a.onMenuItemSelected(i9, menuItem);
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuOpened(int i9, Menu menu) {
        b(i9, menu);
        f0 f0Var = this.f537f;
        if (i9 == 108) {
            f0Var.x();
            o9.e eVar = f0Var.f443s;
            if (eVar != null) {
                eVar.l(true);
            }
        } else {
            f0Var.getClass();
        }
        return true;
    }

    @Override // android.view.Window.Callback
    public final void onPanelClosed(int i9, Menu menu) {
        if (this.f536e) {
            this.f534a.onPanelClosed(i9, menu);
            return;
        }
        c(i9, menu);
        f0 f0Var = this.f537f;
        if (i9 == 108) {
            f0Var.x();
            o9.e eVar = f0Var.f443s;
            if (eVar != null) {
                eVar.l(false);
                return;
            }
            return;
        }
        if (i9 != 0) {
            f0Var.getClass();
            return;
        }
        d0 d0VarW = f0Var.w(i9);
        if (d0VarW.f395m) {
            f0Var.p(d0VarW, false);
        }
    }

    @Override // android.view.Window.Callback
    public final void onPointerCaptureChanged(boolean z10) {
        g.m.a(this.f534a, z10);
    }

    @Override // android.view.Window.Callback
    public final boolean onPreparePanel(int i9, View view, Menu menu) {
        MenuBuilder menuBuilder = menu instanceof MenuBuilder ? (MenuBuilder) menu : null;
        if (i9 == 0 && menuBuilder == null) {
            return false;
        }
        if (menuBuilder != null) {
            menuBuilder.setOverrideVisibleItems(true);
        }
        ra.a aVar = this.f535b;
        if (aVar != null && i9 == 0) {
            q0 q0Var = (q0) aVar.f12797a;
            if (!q0Var.f501q) {
                q0Var.f498n.f908l = true;
                q0Var.f501q = true;
            }
        }
        boolean zOnPreparePanel = this.f534a.onPreparePanel(i9, view, menu);
        if (menuBuilder != null) {
            menuBuilder.setOverrideVisibleItems(false);
        }
        return zOnPreparePanel;
    }

    @Override // android.view.Window.Callback
    public final void onProvideKeyboardShortcuts(List list, Menu menu, int i9) {
        MenuBuilder menuBuilder = this.f537f.w(0).f390h;
        if (menuBuilder != null) {
            d(list, menuBuilder, i9);
        } else {
            d(list, menu, i9);
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested(SearchEvent searchEvent) {
        return g.k.a(this.f534a, searchEvent);
    }

    @Override // android.view.Window.Callback
    public final void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        this.f534a.onWindowAttributesChanged(layoutParams);
    }

    @Override // android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z10) {
        this.f534a.onWindowFocusChanged(z10);
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested() {
        return this.f534a.onSearchRequested();
    }

    /* JADX WARN: Code duplicated, block: B:52:0x014e  */
    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i9) {
        boolean z10;
        ViewGroup viewGroup;
        int i10 = 1;
        f0 f0Var = this.f537f;
        f0Var.getClass();
        if (i9 != 0) {
            return g.k.b(this.f534a, callback, i9);
        }
        cb.a aVar = new cb.a(f0Var.f436i, callback);
        g.a aVar2 = f0Var.f448y;
        if (aVar2 != null) {
            aVar2.a();
        }
        aa.g gVar = new aa.g(i10, f0Var, aVar);
        f0Var.x();
        o9.e eVar = f0Var.f443s;
        if (eVar != null) {
            f0Var.f448y = eVar.j0(gVar);
        }
        if (f0Var.f448y == null) {
            z0 z0Var = f0Var.C;
            if (z0Var != null) {
                z0Var.b();
            }
            g.a aVar3 = f0Var.f448y;
            if (aVar3 != null) {
                aVar3.a();
            }
            if (f0Var.f449z == null) {
                boolean z11 = f0Var.M;
                Context context = f0Var.f436i;
                if (z11) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = context.getTheme();
                    theme.resolveAttribute(R$attr.actionBarTheme, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme themeNewTheme = context.getResources().newTheme();
                        themeNewTheme.setTo(theme);
                        themeNewTheme.applyStyle(typedValue.resourceId, true);
                        g.d dVar = new g.d(context, 0);
                        dVar.getTheme().setTo(themeNewTheme);
                        context = dVar;
                    }
                    f0Var.f449z = new ActionBarContextView(context);
                    PopupWindow popupWindow = new PopupWindow(context, (AttributeSet) null, R$attr.actionModePopupWindowStyle);
                    f0Var.A = popupWindow;
                    androidx.core.widget.o.d(popupWindow, 2);
                    f0Var.A.setContentView(f0Var.f449z);
                    f0Var.A.setWidth(-1);
                    context.getTheme().resolveAttribute(R$attr.actionBarSize, typedValue, true);
                    f0Var.f449z.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics()));
                    f0Var.A.setHeight(-2);
                    f0Var.B = new r(f0Var, i10);
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) f0Var.E.findViewById(R$id.action_mode_bar_stub);
                    if (viewStubCompat != null) {
                        f0Var.x();
                        o9.e eVar2 = f0Var.f443s;
                        Context contextV = eVar2 != null ? eVar2.v() : null;
                        if (contextV != null) {
                            context = contextV;
                        }
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(context));
                        f0Var.f449z = (ActionBarContextView) viewStubCompat.a();
                    }
                }
            }
            if (f0Var.f449z != null) {
                z0 z0Var2 = f0Var.C;
                if (z0Var2 != null) {
                    z0Var2.b();
                }
                f0Var.f449z.e();
                Context context2 = f0Var.f449z.getContext();
                ActionBarContextView actionBarContextView = f0Var.f449z;
                g.e eVar3 = new g.e();
                eVar3.c = context2;
                eVar3.d = actionBarContextView;
                eVar3.f8977e = gVar;
                MenuBuilder defaultShowAsAction = new MenuBuilder(actionBarContextView.getContext()).setDefaultShowAsAction(1);
                eVar3.f8980h = defaultShowAsAction;
                defaultShowAsAction.setCallback(eVar3);
                if (((cb.a) gVar.f195b).g(eVar3, defaultShowAsAction)) {
                    eVar3.g();
                    f0Var.f449z.c(eVar3);
                    f0Var.f448y = eVar3;
                    if (!f0Var.D || (viewGroup = f0Var.E) == null) {
                        z10 = false;
                    } else {
                        WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
                        if (androidx.core.view.h0.c(viewGroup)) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                    }
                    if (z10) {
                        f0Var.f449z.setAlpha(0.0f);
                        z0 z0VarA = androidx.core.view.t0.a(f0Var.f449z);
                        z0VarA.a(1.0f);
                        f0Var.C = z0VarA;
                        z0VarA.d(new s(f0Var, i10));
                    } else {
                        f0Var.f449z.setAlpha(1.0f);
                        f0Var.f449z.setVisibility(0);
                        if (f0Var.f449z.getParent() instanceof View) {
                            View view = (View) f0Var.f449z.getParent();
                            WeakHashMap weakHashMap2 = androidx.core.view.t0.f1408a;
                            androidx.core.view.i0.c(view);
                        }
                    }
                    if (f0Var.A != null) {
                        f0Var.f438j.getDecorView().post(f0Var.B);
                    }
                } else {
                    f0Var.f448y = null;
                }
            }
            f0Var.F();
            f0Var.f448y = f0Var.f448y;
        }
        f0Var.F();
        g.a aVar4 = f0Var.f448y;
        if (aVar4 != null) {
            return aVar.d(aVar4);
        }
        return null;
    }
}
