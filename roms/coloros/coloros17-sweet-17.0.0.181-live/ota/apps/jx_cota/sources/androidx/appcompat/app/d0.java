package androidx.appcompat.app;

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
import androidx.appcompat.R$attr;
import androidx.appcompat.R$id;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ViewStubCompat;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class d0 implements Window.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Window.Callback f288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f289b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f290c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l0 f291e;

    public d0(l0 l0Var, Window.Callback callback) {
        this.f291e = l0Var;
        if (callback == null) {
            throw new IllegalArgumentException("Window callback may not be null");
        }
        this.f288a = callback;
    }

    public final void a(Window.Callback callback) {
        try {
            this.f289b = true;
            callback.onContentChanged();
        } finally {
            this.f289b = false;
        }
    }

    public final boolean b(int i7, Menu menu) {
        return this.f288a.onMenuOpened(i7, menu);
    }

    public final void c(int i7, Menu menu) {
        this.f288a.onPanelClosed(i7, menu);
    }

    public final void d(List list, Menu menu, int i7) {
        g.l.a(this.f288a, list, menu, i7);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        return this.f288a.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean z10 = this.f290c;
        Window.Callback callback = this.f288a;
        if (z10) {
            return callback.dispatchKeyEvent(keyEvent);
        }
        return this.f291e.q(keyEvent) || callback.dispatchKeyEvent(keyEvent);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003b  */
    /* JADX WARN: Code duplicated, block: B:18:0x003d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0052  */
    /* JADX WARN: Code duplicated, block: B:27:0x0056  */
    @Override // android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        j0 j0Var;
        boolean z10;
        boolean zB;
        MenuBuilder menuBuilder;
        boolean zPerformShortcut;
        if (!this.f288a.dispatchKeyShortcutEvent(keyEvent)) {
            int keyCode = keyEvent.getKeyCode();
            l0 l0Var = this.f291e;
            l0Var.w();
            w0 w0Var = l0Var.f386m;
            if (w0Var == null) {
                j0Var = l0Var.K;
                if (j0Var == null && l0Var.B(j0Var, keyEvent.getKeyCode(), keyEvent)) {
                    j0 j0Var2 = l0Var.K;
                    if (j0Var2 != null) {
                        j0Var2.f345l = true;
                    }
                } else {
                    if (l0Var.K == null) {
                        j0 j0VarV = l0Var.v(0);
                        l0Var.C(j0VarV, keyEvent);
                        zB = l0Var.B(j0VarV, keyEvent.getKeyCode(), keyEvent);
                        j0VarV.f344k = false;
                        if (zB) {
                        }
                    }
                    z10 = false;
                }
                z10 = true;
            } else {
                v0 v0Var = w0Var.f441i;
                if (v0Var == null || (menuBuilder = v0Var.d) == null) {
                    zPerformShortcut = false;
                } else {
                    menuBuilder.setQwertyMode(KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1);
                    zPerformShortcut = menuBuilder.performShortcut(keyCode, keyEvent, 0);
                }
                if (zPerformShortcut) {
                    z10 = true;
                } else {
                    j0Var = l0Var.K;
                    if (j0Var == null) {
                        if (l0Var.K == null) {
                            j0 j0VarV2 = l0Var.v(0);
                            l0Var.C(j0VarV2, keyEvent);
                            zB = l0Var.B(j0VarV2, keyEvent.getKeyCode(), keyEvent);
                            j0VarV2.f344k = false;
                            if (zB) {
                                z10 = true;
                            }
                        }
                        z10 = false;
                    } else {
                        if (l0Var.K == null) {
                            j0 j0VarV3 = l0Var.v(0);
                            l0Var.C(j0VarV3, keyEvent);
                            zB = l0Var.B(j0VarV3, keyEvent.getKeyCode(), keyEvent);
                            j0VarV3.f344k = false;
                            if (zB) {
                                z10 = true;
                            }
                        }
                        z10 = false;
                    }
                }
            }
            if (!z10) {
                return false;
            }
        }
        return true;
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return this.f288a.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.f288a.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        return this.f288a.dispatchTrackballEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeFinished(ActionMode actionMode) {
        this.f288a.onActionModeFinished(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeStarted(ActionMode actionMode) {
        this.f288a.onActionModeStarted(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onAttachedToWindow() {
        this.f288a.onAttachedToWindow();
    }

    @Override // android.view.Window.Callback
    public final void onContentChanged() {
        if (this.f289b) {
            this.f288a.onContentChanged();
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i7, Menu menu) {
        if (i7 != 0 || (menu instanceof MenuBuilder)) {
            return this.f288a.onCreatePanelMenu(i7, menu);
        }
        return false;
    }

    @Override // android.view.Window.Callback
    public final View onCreatePanelView(int i7) {
        return this.f288a.onCreatePanelView(i7);
    }

    @Override // android.view.Window.Callback
    public final void onDetachedFromWindow() {
        this.f288a.onDetachedFromWindow();
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuItemSelected(int i7, MenuItem menuItem) {
        return this.f288a.onMenuItemSelected(i7, menuItem);
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuOpened(int i7, Menu menu) {
        b(i7, menu);
        l0 l0Var = this.f291e;
        if (i7 != 108) {
            l0Var.getClass();
            return true;
        }
        l0Var.w();
        w0 w0Var = l0Var.f386m;
        if (w0Var != null && true != w0Var.f443l) {
            w0Var.f443l = true;
            ArrayList arrayList = w0Var.f444m;
            if (arrayList.size() > 0) {
                throw a0.c.i(arrayList, 0);
            }
        }
        return true;
    }

    @Override // android.view.Window.Callback
    public final void onPanelClosed(int i7, Menu menu) {
        if (this.d) {
            this.f288a.onPanelClosed(i7, menu);
            return;
        }
        c(i7, menu);
        l0 l0Var = this.f291e;
        if (i7 != 108) {
            if (i7 != 0) {
                l0Var.getClass();
                return;
            }
            j0 j0VarV = l0Var.v(i7);
            if (j0VarV.f346m) {
                l0Var.o(j0VarV, false);
                return;
            }
            return;
        }
        l0Var.w();
        w0 w0Var = l0Var.f386m;
        if (w0Var == null || !w0Var.f443l) {
            return;
        }
        w0Var.f443l = false;
        ArrayList arrayList = w0Var.f444m;
        if (arrayList.size() > 0) {
            throw a0.c.i(arrayList, 0);
        }
    }

    @Override // android.view.Window.Callback
    public final void onPointerCaptureChanged(boolean z10) {
        g.m.a(this.f288a, z10);
    }

    @Override // android.view.Window.Callback
    public final boolean onPreparePanel(int i7, View view, Menu menu) {
        MenuBuilder menuBuilder = menu instanceof MenuBuilder ? (MenuBuilder) menu : null;
        if (i7 == 0 && menuBuilder == null) {
            return false;
        }
        if (menuBuilder != null) {
            menuBuilder.setOverrideVisibleItems(true);
        }
        boolean zOnPreparePanel = this.f288a.onPreparePanel(i7, view, menu);
        if (menuBuilder != null) {
            menuBuilder.setOverrideVisibleItems(false);
        }
        return zOnPreparePanel;
    }

    @Override // android.view.Window.Callback
    public final void onProvideKeyboardShortcuts(List list, Menu menu, int i7) {
        MenuBuilder menuBuilder = this.f291e.v(0).f342h;
        if (menuBuilder != null) {
            d(list, menuBuilder, i7);
        } else {
            d(list, menu, i7);
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested(SearchEvent searchEvent) {
        return g.k.a(this.f288a, searchEvent);
    }

    @Override // android.view.Window.Callback
    public final void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        this.f288a.onWindowAttributesChanged(layoutParams);
    }

    @Override // android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z10) {
        this.f288a.onWindowFocusChanged(z10);
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested() {
        return this.f288a.onSearchRequested();
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [androidx.appcompat.app.p, java.lang.Object] */
    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i7) {
        g.b bVarOnWindowStartingSupportActionMode;
        ViewGroup viewGroup;
        int i10 = 1;
        l0 l0Var = this.f291e;
        l0Var.getClass();
        if (i7 != 0) {
            return g.k.b(this.f288a, callback, i7);
        }
        androidx.emoji2.text.t tVar = new androidx.emoji2.text.t(l0Var.f383i, callback);
        g.b bVar = l0Var.f392s;
        if (bVar != null) {
            bVar.a();
        }
        r8.y yVar = new r8.y(i10, l0Var, tVar);
        l0Var.w();
        w0 w0Var = l0Var.f386m;
        ?? r5 = l0Var.f385l;
        if (w0Var != null) {
            v0 v0Var = w0Var.f441i;
            if (v0Var != null) {
                v0Var.a();
            }
            w0Var.f436c.setHideOnContentScrollEnabled(false);
            w0Var.f438f.e();
            v0 v0Var2 = new v0(w0Var, w0Var.f438f.getContext(), yVar);
            MenuBuilder menuBuilder = v0Var2.d;
            menuBuilder.stopDispatchingItemsChanged();
            try {
                boolean zD = ((androidx.emoji2.text.t) v0Var2.f424e.f8691b).d(v0Var2, menuBuilder);
                menuBuilder.startDispatchingItemsChanged();
                if (zD) {
                    w0Var.f441i = v0Var2;
                    v0Var2.g();
                    w0Var.f438f.c(v0Var2);
                    w0Var.a(true);
                } else {
                    v0Var2 = null;
                }
                l0Var.f392s = v0Var2;
                if (v0Var2 != null) {
                    r5.onSupportActionModeStarted(v0Var2);
                }
            } catch (Throwable th) {
                menuBuilder.startDispatchingItemsChanged();
                throw th;
            }
        }
        if (l0Var.f392s == null) {
            i0.u0 u0Var = l0Var.f396w;
            if (u0Var != null) {
                u0Var.b();
            }
            g.b bVar2 = l0Var.f392s;
            if (bVar2 != null) {
                bVar2.a();
            }
            if (l0Var.O) {
                bVarOnWindowStartingSupportActionMode = null;
            } else {
                try {
                    bVarOnWindowStartingSupportActionMode = r5.onWindowStartingSupportActionMode(yVar);
                } catch (AbstractMethodError unused) {
                    bVarOnWindowStartingSupportActionMode = null;
                }
            }
            if (bVarOnWindowStartingSupportActionMode != null) {
                l0Var.f392s = bVarOnWindowStartingSupportActionMode;
            } else {
                if (l0Var.f393t == null) {
                    boolean z10 = l0Var.G;
                    Context context = l0Var.f383i;
                    if (z10) {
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
                        l0Var.f393t = new ActionBarContextView(context);
                        PopupWindow popupWindow = new PopupWindow(context, (AttributeSet) null, R$attr.actionModePopupWindowStyle);
                        l0Var.f394u = popupWindow;
                        androidx.core.widget.m.d(popupWindow, 2);
                        l0Var.f394u.setContentView(l0Var.f393t);
                        l0Var.f394u.setWidth(-1);
                        context.getTheme().resolveAttribute(R$attr.actionBarSize, typedValue, true);
                        l0Var.f393t.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics()));
                        l0Var.f394u.setHeight(-2);
                        l0Var.f395v = new x(l0Var, i10);
                    } else {
                        ViewStubCompat viewStubCompat = (ViewStubCompat) l0Var.f398y.findViewById(R$id.action_mode_bar_stub);
                        if (viewStubCompat != null) {
                            l0Var.w();
                            w0 w0Var2 = l0Var.f386m;
                            Context contextB = w0Var2 != null ? w0Var2.b() : null;
                            if (contextB != null) {
                                context = contextB;
                            }
                            viewStubCompat.setLayoutInflater(LayoutInflater.from(context));
                            l0Var.f393t = (ActionBarContextView) viewStubCompat.a();
                        }
                    }
                }
                if (l0Var.f393t != null) {
                    i0.u0 u0Var2 = l0Var.f396w;
                    if (u0Var2 != null) {
                        u0Var2.b();
                    }
                    l0Var.f393t.e();
                    Context context2 = l0Var.f393t.getContext();
                    ActionBarContextView actionBarContextView = l0Var.f393t;
                    g.e eVar = new g.e();
                    eVar.f5795c = context2;
                    eVar.d = actionBarContextView;
                    eVar.f5796e = yVar;
                    MenuBuilder defaultShowAsAction = new MenuBuilder(actionBarContextView.getContext()).setDefaultShowAsAction(1);
                    eVar.f5799h = defaultShowAsAction;
                    defaultShowAsAction.setCallback(eVar);
                    if (((androidx.emoji2.text.t) yVar.f8691b).d(eVar, defaultShowAsAction)) {
                        eVar.g();
                        l0Var.f393t.c(eVar);
                        l0Var.f392s = eVar;
                        if (l0Var.f397x && (viewGroup = l0Var.f398y) != null && viewGroup.isLaidOut()) {
                            l0Var.f393t.setAlpha(0.0f);
                            i0.u0 u0VarA = i0.o0.a(l0Var.f393t);
                            u0VarA.a(1.0f);
                            l0Var.f396w = u0VarA;
                            u0VarA.d(new y(i10, l0Var));
                        } else {
                            l0Var.f393t.setAlpha(1.0f);
                            l0Var.f393t.setVisibility(0);
                            if (l0Var.f393t.getParent() instanceof View) {
                                View view = (View) l0Var.f393t.getParent();
                                WeakHashMap weakHashMap = i0.o0.f6329a;
                                i0.d0.c(view);
                            }
                        }
                        if (l0Var.f394u != null) {
                            l0Var.j.getDecorView().post(l0Var.f395v);
                        }
                    } else {
                        l0Var.f392s = null;
                    }
                }
            }
            g.b bVar3 = l0Var.f392s;
            if (bVar3 != null) {
                r5.onSupportActionModeStarted(bVar3);
            }
            l0Var.E();
            l0Var.f392s = l0Var.f392s;
        }
        l0Var.E();
        g.b bVar4 = l0Var.f392s;
        if (bVar4 != null) {
            return tVar.b(bVar4);
        }
        return null;
    }
}
