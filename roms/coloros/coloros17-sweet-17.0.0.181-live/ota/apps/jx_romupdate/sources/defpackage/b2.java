package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ViewStubCompat;
import com.oplus.romupdate.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class b2 extends xg {
    public /* synthetic */ h2 b;

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return this.b.n(keyEvent) || this.a.dispatchKeyEvent(keyEvent);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003b  */
    /* JADX WARN: Code duplicated, block: B:18:0x003d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0052  */
    /* JADX WARN: Code duplicated, block: B:27:0x0056  */
    @Override // android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        g2 g2Var;
        boolean z;
        boolean zW;
        ba baVar;
        boolean zPerformShortcut;
        if (!this.a.dispatchKeyShortcutEvent(keyEvent)) {
            h2 h2Var = this.b;
            int keyCode = keyEvent.getKeyCode();
            h2Var.t();
            ah ahVar = h2Var.g;
            if (ahVar == null) {
                g2Var = h2Var.F;
                if (g2Var == null && h2Var.w(g2Var, keyEvent.getKeyCode(), keyEvent)) {
                    g2 g2Var2 = h2Var.F;
                    if (g2Var2 != null) {
                        g2Var2.l = true;
                    }
                } else {
                    if (h2Var.F == null) {
                        g2 g2VarS = h2Var.s(0);
                        h2Var.x(g2VarS, keyEvent);
                        zW = h2Var.w(g2VarS, keyEvent.getKeyCode(), keyEvent);
                        g2VarS.k = false;
                        if (zW) {
                        }
                    }
                    z = false;
                }
                z = true;
            } else {
                zg zgVar = ahVar.i;
                if (zgVar == null || (baVar = zgVar.d) == null) {
                    zPerformShortcut = false;
                } else {
                    baVar.setQwertyMode(KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1);
                    zPerformShortcut = baVar.performShortcut(keyCode, keyEvent, 0);
                }
                if (zPerformShortcut) {
                    z = true;
                } else {
                    g2Var = h2Var.F;
                    if (g2Var == null) {
                        if (h2Var.F == null) {
                            g2 g2VarS2 = h2Var.s(0);
                            h2Var.x(g2VarS2, keyEvent);
                            zW = h2Var.w(g2VarS2, keyEvent.getKeyCode(), keyEvent);
                            g2VarS2.k = false;
                            if (zW) {
                                z = true;
                            }
                        }
                        z = false;
                    } else {
                        if (h2Var.F == null) {
                            g2 g2VarS3 = h2Var.s(0);
                            h2Var.x(g2VarS3, keyEvent);
                            zW = h2Var.w(g2VarS3, keyEvent.getKeyCode(), keyEvent);
                            g2VarS3.k = false;
                            if (zW) {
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
    public final void onContentChanged() {
    }

    @Override // android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        if (i != 0 || (menu instanceof ba)) {
            return this.a.onCreatePanelMenu(i, menu);
        }
        return false;
    }

    @Override // defpackage.xg, android.view.Window.Callback
    public final boolean onMenuOpened(int i, Menu menu) {
        super.onMenuOpened(i, menu);
        h2 h2Var = this.b;
        if (i == 108) {
            h2Var.t();
            ah ahVar = h2Var.g;
            if (ahVar != null) {
                ArrayList arrayList = ahVar.m;
                if (true != ahVar.l) {
                    ahVar.l = true;
                    if (arrayList.size() > 0) {
                        arrayList.get(0).getClass();
                        throw new ClassCastException();
                    }
                }
            }
        }
        return true;
    }

    @Override // defpackage.xg, android.view.Window.Callback
    public final void onPanelClosed(int i, Menu menu) {
        super.onPanelClosed(i, menu);
        h2 h2Var = this.b;
        if (i != 108) {
            if (i == 0) {
                g2 g2VarS = h2Var.s(i);
                if (g2VarS.m) {
                    h2Var.m(g2VarS, false);
                    return;
                }
                return;
            }
            return;
        }
        h2Var.t();
        ah ahVar = h2Var.g;
        if (ahVar != null) {
            ArrayList arrayList = ahVar.m;
            if (ahVar.l) {
                ahVar.l = false;
                if (arrayList.size() <= 0) {
                    return;
                }
                arrayList.get(0).getClass();
                throw new ClassCastException();
            }
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        ba baVar = menu instanceof ba ? (ba) menu : null;
        if (i == 0 && baVar == null) {
            return false;
        }
        if (baVar != null) {
            baVar.x = true;
        }
        boolean zOnPreparePanel = this.a.onPreparePanel(i, view, menu);
        if (baVar != null) {
            baVar.x = false;
        }
        return zOnPreparePanel;
    }

    @Override // defpackage.xg, android.view.Window.Callback
    public final void onProvideKeyboardShortcuts(List list, Menu menu, int i) {
        ba baVar = this.b.s(0).h;
        if (baVar != null) {
            super.onProvideKeyboardShortcuts(list, baVar, i);
        } else {
            super.onProvideKeyboardShortcuts(list, menu, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:64:0x01ca  */
    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i) {
        boolean z;
        ViewGroup viewGroup;
        h2 h2Var = this.b;
        Context context = h2Var.d;
        if (!h2Var.r || i != 0) {
            return this.a.onWindowStartingActionMode(callback, i);
        }
        je jeVar = new je();
        jeVar.b = context;
        jeVar.a = callback;
        jeVar.c = new ArrayList();
        jeVar.d = new yd();
        VarHandle.storeStoreFence();
        b1 b1Var = h2Var.m;
        if (b1Var != null) {
            b1Var.a();
        }
        n2 n2Var = new n2();
        n2Var.b = h2Var;
        n2Var.a = jeVar;
        VarHandle.storeStoreFence();
        h2Var.t();
        ah ahVar = h2Var.g;
        int i2 = 1;
        if (ahVar != null) {
            zg zgVar = ahVar.i;
            if (zgVar != null) {
                zgVar.a();
            }
            ahVar.c.l(false);
            ActionBarContextView actionBarContextView = ahVar.f;
            actionBarContextView.removeAllViews();
            actionBarContextView.l = null;
            actionBarContextView.c = null;
            Context context2 = ahVar.f.getContext();
            zg zgVar2 = new zg();
            zgVar2.g = ahVar;
            zgVar2.c = context2;
            zgVar2.e = n2Var;
            ba baVar = new ba(context2);
            baVar.l = 1;
            zgVar2.d = baVar;
            baVar.e = zgVar2;
            VarHandle.storeStoreFence();
            baVar.w();
            try {
                boolean zC = ((je) zgVar2.e.a).c(zgVar2, baVar);
                baVar.v();
                if (zC) {
                    ahVar.i = zgVar2;
                    zgVar2.i();
                    ahVar.f.f(zgVar2);
                    ahVar.a(true);
                    ahVar.f.sendAccessibilityEvent(32);
                } else {
                    zgVar2 = null;
                }
                h2Var.m = zgVar2;
            } catch (Throwable th) {
                baVar.v();
                throw th;
            }
        }
        if (h2Var.m == null) {
            tg tgVar = h2Var.q;
            if (tgVar != null) {
                tgVar.b();
            }
            b1 b1Var2 = h2Var.m;
            if (b1Var2 != null) {
                b1Var2.a();
            }
            if (h2Var.n == null) {
                if (h2Var.B) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = context.getTheme();
                    theme.resolveAttribute(R.attr.actionBarTheme, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme themeNewTheme = context.getResources().newTheme();
                        themeNewTheme.setTo(theme);
                        themeNewTheme.applyStyle(typedValue.resourceId, true);
                        n5 n5Var = new n5(context, 0);
                        n5Var.getTheme().setTo(themeNewTheme);
                        context = n5Var;
                    }
                    h2Var.n = new ActionBarContextView(context, null);
                    PopupWindow popupWindow = new PopupWindow(context, (AttributeSet) null, R.attr.actionModePopupWindowStyle);
                    h2Var.o = popupWindow;
                    popupWindow.setWindowLayoutType(2);
                    h2Var.o.setContentView(h2Var.n);
                    h2Var.o.setWidth(-1);
                    context.getTheme().resolveAttribute(R.attr.actionBarSize, typedValue, true);
                    h2Var.n.e = TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics());
                    h2Var.o.setHeight(-2);
                    y1 y1Var = new y1(i2);
                    y1Var.b = h2Var;
                    VarHandle.storeStoreFence();
                    h2Var.p = y1Var;
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) h2Var.t.findViewById(R.id.action_mode_bar_stub);
                    if (viewStubCompat != null) {
                        h2Var.t();
                        ah ahVar2 = h2Var.g;
                        Context contextB = ahVar2 != null ? ahVar2.b() : null;
                        if (contextB != null) {
                            context = contextB;
                        }
                        viewStubCompat.d = LayoutInflater.from(context);
                        h2Var.n = (ActionBarContextView) viewStubCompat.a();
                    }
                }
            }
            if (h2Var.n != null) {
                tg tgVar2 = h2Var.q;
                if (tgVar2 != null) {
                    tgVar2.b();
                }
                ActionBarContextView actionBarContextView2 = h2Var.n;
                actionBarContextView2.removeAllViews();
                actionBarContextView2.l = null;
                actionBarContextView2.c = null;
                Context context3 = h2Var.n.getContext();
                ActionBarContextView actionBarContextView3 = h2Var.n;
                de deVar = new de();
                deVar.c = context3;
                deVar.d = actionBarContextView3;
                deVar.e = n2Var;
                ba baVar2 = new ba(actionBarContextView3.getContext());
                baVar2.l = 1;
                deVar.h = baVar2;
                baVar2.e = deVar;
                if (((je) n2Var.a).c(deVar, baVar2)) {
                    deVar.i();
                    h2Var.n.f(deVar);
                    h2Var.m = deVar;
                    if (!h2Var.s || (viewGroup = h2Var.t) == null) {
                        z = false;
                    } else {
                        WeakHashMap weakHashMap = ng.a;
                        if (viewGroup.isLaidOut()) {
                            z = true;
                        } else {
                            z = false;
                        }
                    }
                    ActionBarContextView actionBarContextView4 = h2Var.n;
                    if (z) {
                        actionBarContextView4.setAlpha(0.0f);
                        tg tgVarA = ng.a(h2Var.n);
                        tgVarA.a(1.0f);
                        h2Var.q = tgVarA;
                        a2 a2Var = new a2(i2);
                        a2Var.e = h2Var;
                        VarHandle.storeStoreFence();
                        tgVarA.d(a2Var);
                    } else {
                        actionBarContextView4.setAlpha(1.0f);
                        h2Var.n.setVisibility(0);
                        h2Var.n.sendAccessibilityEvent(32);
                        if (h2Var.n.getParent() instanceof View) {
                            View view = (View) h2Var.n.getParent();
                            WeakHashMap weakHashMap2 = ng.a;
                            view.requestApplyInsets();
                        }
                    }
                    if (h2Var.o != null) {
                        h2Var.e.getDecorView().post(h2Var.p);
                    }
                } else {
                    h2Var.m = null;
                }
            }
            h2Var.m = h2Var.m;
        }
        b1 b1Var3 = h2Var.m;
        if (b1Var3 != null) {
            return jeVar.a(b1Var3);
        }
        return null;
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        return null;
    }
}
