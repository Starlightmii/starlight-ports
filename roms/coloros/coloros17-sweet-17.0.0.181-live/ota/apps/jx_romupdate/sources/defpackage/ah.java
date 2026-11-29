package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.j;
import com.oplus.romupdate.R;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class ah extends p0 {
    public static final AccelerateInterpolator y = new AccelerateInterpolator();
    public static final DecelerateInterpolator z = new DecelerateInterpolator();
    public Context a;
    public Context b;
    public ActionBarOverlayLayout c;
    public ActionBarContainer d;
    public a6 e;
    public ActionBarContextView f;
    public View g;
    public boolean h;
    public zg i;
    public zg j;
    public n2 k;
    public boolean l;
    public ArrayList m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public ug s;
    public boolean t;
    public boolean u;
    public yg v;
    public yg w;
    public g0 x;

    public final void a(boolean z2) {
        tg tgVarE;
        tg tgVarE2;
        boolean z3 = this.q;
        if (z2) {
            if (!z3) {
                this.q = true;
                e(false);
            }
        } else if (z3) {
            this.q = false;
            e(false);
        }
        ActionBarContainer actionBarContainer = this.d;
        WeakHashMap weakHashMap = ng.a;
        boolean zIsLaidOut = actionBarContainer.isLaidOut();
        a6 a6Var = this.e;
        if (!zIsLaidOut) {
            if (z2) {
                ((j) a6Var).a.setVisibility(4);
                this.f.setVisibility(0);
                return;
            } else {
                ((j) a6Var).a.setVisibility(0);
                this.f.setVisibility(8);
                return;
            }
        }
        if (z2) {
            tgVarE = ((j) a6Var).b(4, 100L);
            tgVarE2 = this.f.e(0, 200L);
        } else {
            tg tgVarB = ((j) a6Var).b(0, 200L);
            tgVarE = this.f.e(8, 100L);
            tgVarE2 = tgVarB;
        }
        ug ugVar = new ug();
        ArrayList arrayList = ugVar.a;
        arrayList.add(tgVarE);
        View view = (View) tgVarE.a.get();
        long duration = view != null ? view.animate().getDuration() : 0L;
        View view2 = (View) tgVarE2.a.get();
        if (view2 != null) {
            view2.animate().setStartDelay(duration);
        }
        arrayList.add(tgVarE2);
        ugVar.b();
    }

    public final Context b() {
        if (this.b == null) {
            TypedValue typedValue = new TypedValue();
            this.a.getTheme().resolveAttribute(R.attr.actionBarWidgetTheme, typedValue, true);
            int i = typedValue.resourceId;
            if (i != 0) {
                this.b = new ContextThemeWrapper(this.a, i);
            } else {
                this.b = this.a;
            }
        }
        return this.b;
    }

    public final void c(View view) {
        a6 a6VarM;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(R.id.decor_content_parent);
        this.c = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.t = this;
            if (actionBarOverlayLayout.getWindowToken() != null) {
                actionBarOverlayLayout.t.n = actionBarOverlayLayout.b;
                int i = actionBarOverlayLayout.l;
                if (i != 0) {
                    actionBarOverlayLayout.onWindowSystemUiVisibilityChanged(i);
                    WeakHashMap weakHashMap = ng.a;
                    actionBarOverlayLayout.requestApplyInsets();
                }
            }
        }
        KeyEvent.Callback callbackFindViewById = view.findViewById(R.id.action_bar);
        if (callbackFindViewById instanceof a6) {
            a6VarM = (a6) callbackFindViewById;
        } else {
            if (!(callbackFindViewById instanceof Toolbar)) {
                throw new IllegalStateException("Can't make a decor toolbar out of ".concat(callbackFindViewById != null ? callbackFindViewById.getClass().getSimpleName() : "null"));
            }
            a6VarM = ((Toolbar) callbackFindViewById).m();
        }
        this.e = a6VarM;
        this.f = (ActionBarContextView) view.findViewById(R.id.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(R.id.action_bar_container);
        this.d = actionBarContainer;
        a6 a6Var = this.e;
        if (a6Var == null || this.f == null || actionBarContainer == null) {
            k3.k(ah.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
            return;
        }
        Context context = ((j) a6Var).a.getContext();
        this.a = context;
        if ((((j) this.e).b & 4) != 0) {
            this.h = true;
        }
        int i2 = context.getApplicationInfo().targetSdkVersion;
        this.e.getClass();
        if (context.getResources().getBoolean(R.bool.abc_action_bar_embed_tabs)) {
            this.d.getClass();
            ((j) this.e).getClass();
        } else {
            ((j) this.e).getClass();
            this.d.getClass();
        }
        this.e.getClass();
        ((j) this.e).a.requestLayout();
        this.c.getClass();
        TypedArray typedArrayObtainStyledAttributes = this.a.obtainStyledAttributes(null, ac.a, R.attr.actionBarStyle, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(14, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.c;
            if (!actionBarOverlayLayout2.h) {
                k3.k("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
                return;
            } else {
                this.u = true;
                actionBarOverlayLayout2.l(true);
            }
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, 0);
        if (dimensionPixelSize != 0) {
            ActionBarContainer actionBarContainer2 = this.d;
            WeakHashMap weakHashMap2 = ng.a;
            actionBarContainer2.setElevation(dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void d(boolean z2) {
        if (this.h) {
            return;
        }
        int i = z2 ? 4 : 0;
        j jVar = (j) this.e;
        int i2 = jVar.b;
        this.h = true;
        jVar.a((i & 4) | (i2 & (-5)));
    }

    public final void e(boolean z2) {
        g0 g0Var = this.x;
        View view = this.g;
        boolean z3 = this.q || !this.p;
        boolean z4 = this.r;
        if (!z3) {
            if (z4) {
                this.r = false;
                yg ygVar = this.v;
                ug ugVar = this.s;
                if (ugVar != null) {
                    ugVar.a();
                }
                if (this.n != 0 || (!this.t && !z2)) {
                    ygVar.a();
                    return;
                }
                this.d.setAlpha(1.0f);
                ActionBarContainer actionBarContainer = this.d;
                actionBarContainer.a = true;
                actionBarContainer.setDescendantFocusability(393216);
                ug ugVar2 = new ug();
                float f = -this.d.getHeight();
                if (z2) {
                    int[] iArr = {0, 0};
                    this.d.getLocationInWindow(iArr);
                    f -= iArr[1];
                }
                tg tgVarA = ng.a(this.d);
                tgVarA.f(f);
                tgVarA.e(g0Var);
                boolean z5 = ugVar2.e;
                ArrayList arrayList = ugVar2.a;
                if (!z5) {
                    arrayList.add(tgVarA);
                }
                if (this.o && view != null) {
                    tg tgVarA2 = ng.a(view);
                    tgVarA2.f(f);
                    if (!ugVar2.e) {
                        arrayList.add(tgVarA2);
                    }
                }
                boolean z6 = ugVar2.e;
                if (!z6) {
                    ugVar2.c = y;
                }
                if (!z6) {
                    ugVar2.b = 250L;
                }
                if (!z6) {
                    ugVar2.d = ygVar;
                }
                this.s = ugVar2;
                ugVar2.b();
                return;
            }
            return;
        }
        if (z4) {
            return;
        }
        this.r = true;
        yg ygVar2 = this.w;
        ug ugVar3 = this.s;
        if (ugVar3 != null) {
            ugVar3.a();
        }
        this.d.setVisibility(0);
        if (this.n == 0 && (this.t || z2)) {
            this.d.setTranslationY(0.0f);
            float f2 = -this.d.getHeight();
            if (z2) {
                int[] iArr2 = {0, 0};
                this.d.getLocationInWindow(iArr2);
                f2 -= iArr2[1];
            }
            this.d.setTranslationY(f2);
            ug ugVar4 = new ug();
            tg tgVarA3 = ng.a(this.d);
            tgVarA3.f(0.0f);
            tgVarA3.e(g0Var);
            boolean z7 = ugVar4.e;
            ArrayList arrayList2 = ugVar4.a;
            if (!z7) {
                arrayList2.add(tgVarA3);
            }
            if (this.o && view != null) {
                view.setTranslationY(f2);
                tg tgVarA4 = ng.a(view);
                tgVarA4.f(0.0f);
                if (!ugVar4.e) {
                    arrayList2.add(tgVarA4);
                }
            }
            boolean z8 = ugVar4.e;
            if (!z8) {
                ugVar4.c = z;
            }
            if (!z8) {
                ugVar4.b = 250L;
            }
            if (!z8) {
                ugVar4.d = ygVar2;
            }
            this.s = ugVar4;
            ugVar4.b();
        } else {
            this.d.setAlpha(1.0f);
            this.d.setTranslationY(0.0f);
            if (this.o && view != null) {
                view.setTranslationY(0.0f);
            }
            ygVar2.a();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.c;
        if (actionBarOverlayLayout != null) {
            WeakHashMap weakHashMap = ng.a;
            actionBarOverlayLayout.requestApplyInsets();
        }
    }
}
