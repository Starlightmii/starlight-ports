package x4;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import androidx.appcompat.R$attr;
import androidx.recyclerview.widget.s1;
import com.coui.appcompat.poplist.COUIPopupMenuRootView;
import com.coui.appcompat.poplist.COUITouchListView;
import com.coui.appcompat.poplist.COUITouchRecyclerView;
import com.coui.appcompat.poplist.RoundFrameLayout;
import com.coui.component.responsiveui.ResponsiveUIModel;
import com.coui.component.responsiveui.layoutgrid.MarginType;
import com.support.poplist.R$dimen;
import com.support.poplist.R$drawable;
import com.support.poplist.R$id;
import com.support.poplist.R$layout;
import com.support.poplist.R$style;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class j extends m {
    public static final boolean W;
    public int A;
    public int B;
    public int C;
    public int D;
    public final int E;
    public final int F;
    public int G;
    public int H;
    public int I;
    public float J;
    public final boolean K;
    public boolean L;
    public boolean M;
    public final boolean N;
    public PopupWindow.OnDismissListener O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public final boolean S;
    public View T;
    public int U;
    public int V;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b7.a f10550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f10551b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f10552c;
    public final a8.m d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f10553e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public u f10554f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public u f10555g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public List f10556h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public View f10557i;
    public View j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final RoundFrameLayout f10558k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final RoundFrameLayout f10559l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ListView f10560m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ListView f10561n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ListView f10562o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final COUITouchRecyclerView f10563p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final COUITouchRecyclerView f10564q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public d0 f10565r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public d0 f10566s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public i f10567t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public i f10568u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f10569v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final COUIPopupMenuRootView f10570w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final q0 f10571x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public AdapterView.OnItemClickListener f10572y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public AdapterView.OnItemClickListener f10573z;

    static {
        W = w4.a.f10032b || Log.isLoggable("COUIPopupListWindow", 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Context context) {
        super(context, null, R$attr.popupWindowStyle, R$style.Widget_COUI_PopupWindow);
        int i7 = 2;
        new HashMap();
        Resources.Theme theme = context.getTheme();
        int i10 = com.support.poplist.R$attr.couiPopupWindowBackground;
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(new int[]{i10});
        typedArrayObtainStyledAttributes.getDrawable(0);
        setBackgroundDrawable(context.getResources().getDrawable(R$drawable.coui_free_bottom_alert_poplist_background));
        typedArrayObtainStyledAttributes.recycle();
        setClippingEnabled(false);
        setElevation(0.0f);
        setExitTransition(null);
        setEnterTransition(null);
        int i11 = R$style.Animation_COUI_PopupListWindow;
        setAnimationStyle(i11);
        this.f10550a = new b7.a(i7, this);
        this.f10551b = new g(0, this);
        this.f10552c = new g(1, this);
        this.d = new a8.m(20, this);
        this.j = null;
        this.f10569v = false;
        this.E = -1;
        this.F = -1;
        this.G = Integer.MIN_VALUE;
        this.H = Integer.MIN_VALUE;
        this.I = -1;
        this.J = 0.0f;
        this.K = true;
        this.L = false;
        this.M = false;
        this.N = true;
        this.P = false;
        this.Q = false;
        this.R = false;
        this.S = true;
        this.f10553e = context;
        setClippingEnabled(false);
        setTouchModal(false);
        setFocusable(true);
        setOutsideTouchable(true);
        setExitTransition(null);
        setEnterTransition(null);
        setAnimationStyle(i11);
        ListView listView = new ListView(context);
        this.f10562o = listView;
        listView.setDivider(null);
        listView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.f10556h = new ArrayList();
        COUIPopupMenuRootView cOUIPopupMenuRootView = new COUIPopupMenuRootView(context);
        cOUIPopupMenuRootView.setOnClickListener(new f5.n(i7, this));
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        int i12 = R$layout.coui_popup_list_window_layout;
        this.f10558k = (RoundFrameLayout) layoutInflaterFrom.inflate(i12, (ViewGroup) cOUIPopupMenuRootView, false);
        this.f10559l = (RoundFrameLayout) LayoutInflater.from(context).inflate(i12, (ViewGroup) cOUIPopupMenuRootView, false);
        RoundFrameLayout roundFrameLayout = this.f10558k;
        int i13 = R$id.coui_popup_list_view;
        View viewFindViewById = roundFrameLayout.findViewById(i13);
        View viewFindViewById2 = this.f10559l.findViewById(i13);
        if (viewFindViewById instanceof COUITouchRecyclerView) {
            this.f10563p = (COUITouchRecyclerView) viewFindViewById;
            this.f10569v = true;
        } else if (viewFindViewById instanceof ListView) {
            this.f10560m = (ListView) viewFindViewById;
        }
        if (viewFindViewById2 instanceof COUITouchRecyclerView) {
            this.f10564q = (COUITouchRecyclerView) viewFindViewById2;
        } else if (viewFindViewById2 instanceof ListView) {
            this.f10561n = (ListView) viewFindViewById2;
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.getTheme().obtainStyledAttributes(new int[]{i10});
        Drawable drawable = typedArrayObtainStyledAttributes2.getDrawable(0);
        if (drawable == null) {
            Resources resources = context.getResources();
            int i14 = R$drawable.coui_popup_window_background;
            Resources.Theme theme2 = context.getTheme();
            ThreadLocal threadLocal = z.n.f10869a;
            drawable = z.h.a(resources, i14, theme2);
        }
        if (drawable != null) {
            this.f10558k.setBackground(drawable.getConstantState().newDrawable());
            this.f10559l.setBackground(drawable.getConstantState().newDrawable());
        }
        typedArrayObtainStyledAttributes2.recycle();
        cOUIPopupMenuRootView.setOnSubMenuStateChangedListener(new r7.b(this));
        this.f10570w = cOUIPopupMenuRootView;
        setContentView(cOUIPopupMenuRootView);
        this.f10571x = new q0(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(j jVar, AdapterView adapterView, View view, int i7, long j) {
        if (jVar.f10571x.c()) {
            i7--;
        }
        int i10 = i7;
        if (i10 >= 0) {
            AdapterView.OnItemClickListener onItemClickListener = jVar.f10573z;
            if (onItemClickListener != 0) {
                if (adapterView == null) {
                    adapterView = jVar.f10562o;
                }
                onItemClickListener.onItemClick(adapterView, view, i10, j);
                return;
            }
            return;
        }
        COUIPopupMenuRootView cOUIPopupMenuRootView = jVar.f10570w;
        View.OnClickListener onClickListener = cOUIPopupMenuRootView.f3404g;
        if (onClickListener == null) {
            return;
        }
        if (view == null) {
            view = cOUIPopupMenuRootView.f3407k;
        }
        if (view == null) {
            return;
        }
        onClickListener.onClick(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void b(j jVar, AdapterView adapterView, View view, int i7, long j) {
        View view2;
        int i10;
        List list;
        f0 f0Var;
        ArrayList arrayList;
        ViewParent parent = jVar.f10559l.getParent();
        COUIPopupMenuRootView cOUIPopupMenuRootView = jVar.f10570w;
        if (parent != null && cOUIPopupMenuRootView != null) {
            cOUIPopupMenuRootView.c(true);
        }
        AdapterView.OnItemClickListener onItemClickListener = jVar.f10572y;
        if (onItemClickListener != 0) {
            if (adapterView == null) {
                adapterView = jVar.f10562o;
            }
            view2 = view;
            i10 = i7;
            onItemClickListener.onItemClick(adapterView, view2, i10, j);
        } else {
            view2 = view;
            i10 = i7;
        }
        if (i10 < 0 || (list = jVar.f10556h) == null || i10 >= list.size() || (f0Var = (f0) jVar.f10556h.get(i10)) == null || !f0Var.j || (arrayList = f0Var.f10536k) == null || arrayList.isEmpty() || !f(f0Var.f10536k)) {
            return;
        }
        if (jVar.f10559l.getParent() == null || jVar.I == i10) {
            jVar.r(view2, i10);
        } else {
            cOUIPopupMenuRootView.c(false);
            cOUIPopupMenuRootView.f3400b = new d(jVar, view2, i10, 0);
        }
    }

    public static void d(j jVar, boolean z10) {
        COUITouchRecyclerView cOUITouchRecyclerView;
        l5.a sharedMaskDrawable;
        boolean z11 = jVar.f10569v;
        q0 q0Var = jVar.f10571x;
        if (!z11) {
            if (jVar.f10555g == null) {
                return;
            }
            if (q0Var.c()) {
                int i7 = z10 ? 2 : 0;
                Object item = jVar.f10555g.getItem(0);
                if (item instanceof f0) {
                    ((f0) item).d = i7;
                    jVar.f10555g.notifyDataSetChanged();
                    return;
                }
                return;
            }
            int i10 = jVar.I;
            if (i10 != -1) {
                u uVar = jVar.f10554f;
                int[] iArr = u.f10632t;
                Object item2 = uVar.getItem(i10 * 2);
                if (item2 instanceof f0) {
                    ((f0) item2).d = z10 ? 1 : 0;
                    jVar.f10554f.notifyDataSetChanged();
                }
            }
            View view = jVar.j;
            if (view == null || !(view.getBackground() instanceof x)) {
                return;
            }
            ((x) jVar.j.getBackground()).c(R.attr.state_hovered, z10, z10, true);
            return;
        }
        boolean zC = q0Var.c();
        f0 f0Var = null;
        if (zC) {
            int i11 = z10 ? 2 : 0;
            int i12 = jVar.I;
            if (i12 >= 0 && i12 < jVar.f10556h.size()) {
                f0Var = (f0) jVar.f10556h.get(jVar.I);
            }
            if (f0Var != null) {
                f0Var.d = i11;
                d0 d0Var = jVar.f10566s;
                if (d0Var != null) {
                    d0Var.notifyDataSetChanged();
                    return;
                }
                return;
            }
            return;
        }
        int i13 = jVar.I;
        if (i13 != -1) {
            if (i13 >= 0 && i13 < jVar.f10556h.size()) {
                f0Var = (f0) jVar.f10556h.get(jVar.I);
            }
            if (f0Var != null) {
                f0Var.d = z10 ? 1 : 0;
                d0 d0Var2 = jVar.f10565r;
                if (d0Var2 != null) {
                    d0Var2.notifyDataSetChanged();
                }
            }
        }
        if (jVar.j == null || (cOUITouchRecyclerView = jVar.f10563p) == null || (sharedMaskDrawable = cOUITouchRecyclerView.getSharedMaskDrawable()) == null) {
            return;
        }
        sharedMaskDrawable.c(R.attr.state_hovered, z10, z10, true);
    }

    public static boolean f(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                return false;
            }
        }
        return true;
    }

    public static void m(View view, boolean z10) {
        if (view != null && (view instanceof v4.d)) {
            if (view.getBackground() instanceof l5.f) {
                ((l5.f) view.getBackground()).c(R.attr.state_hovered, z10, z10, true);
            }
            if (view.getBackground() instanceof l5.c) {
                ((l5.c) view.getBackground()).d(R.attr.state_hovered, z10, z10, true);
            }
        }
    }

    @Override // android.widget.PopupWindow
    public final void dismiss() {
        boolean z10;
        b bVar;
        b bVar2;
        a8.m mVar;
        COUIPopupMenuRootView cOUIPopupMenuRootView = this.f10570w;
        if (cOUIPopupMenuRootView != null && !cOUIPopupMenuRootView.isAttachedToWindow()) {
            g();
        }
        if (isTouchable()) {
            setTouchable(false);
            this.P = true;
            z10 = true;
        } else {
            z10 = false;
        }
        if (isFocusable()) {
            setFocusable(false);
            this.Q = true;
            z10 = true;
        }
        if (z10) {
            update();
        }
        if (!isShowing() || this.M) {
            return;
        }
        f0 f0Var = null;
        if (cOUIPopupMenuRootView != null && (mVar = cOUIPopupMenuRootView.f3401c) != null) {
            cOUIPopupMenuRootView.removeCallbacks(mVar);
            cOUIPopupMenuRootView.f3401c = null;
        }
        if (this.R) {
            this.M = true;
            if (cOUIPopupMenuRootView != null) {
                a8.m mVar2 = cOUIPopupMenuRootView.f3401c;
                if (mVar2 != null) {
                    cOUIPopupMenuRootView.removeCallbacks(mVar2);
                    cOUIPopupMenuRootView.f3401c = null;
                }
                a8.m mVar3 = this.d;
                cOUIPopupMenuRootView.f3401c = mVar3;
                if (mVar3 != null) {
                    cOUIPopupMenuRootView.postDelayed(mVar3, 350L);
                }
            }
        } else {
            View view = this.f10557i;
            if (view != null && view.getRootView() != null) {
                this.f10557i.getRootView().removeOnLayoutChangeListener(this.f10550a);
            }
            if (this.f10569v) {
                if (this.I != -1) {
                    w4.a.a("COUIPopupListWindow", "LastClickedMainMenuItemPosition = " + this.I);
                    int i7 = this.I;
                    if (i7 >= 0 && i7 < this.f10556h.size()) {
                        f0Var = (f0) this.f10556h.get(this.I);
                    }
                    if (f0Var != null) {
                        f0Var.d = 0;
                        d0 d0Var = this.f10565r;
                        if (d0Var != null) {
                            d0Var.notifyDataSetChanged();
                        }
                    }
                }
                l();
                if (cOUIPopupMenuRootView != null && (bVar = cOUIPopupMenuRootView.f3412p) != null) {
                    bVar.g();
                }
            } else {
                if (this.I != -1 && this.f10554f != null) {
                    w4.a.a("COUIPopupListWindow", "LastClickedMainMenuItemPosition = " + this.I);
                    u uVar = this.f10554f;
                    int i10 = this.I;
                    int[] iArr = u.f10632t;
                    Object item = uVar.getItem(i10 * 2);
                    if (item instanceof f0) {
                        ((f0) item).d = 0;
                    }
                }
                if (cOUIPopupMenuRootView != null && (bVar2 = cOUIPopupMenuRootView.f3412p) != null) {
                    bVar2.g();
                }
            }
            m(this.f10557i, false);
        }
        PopupWindow.OnDismissListener onDismissListener = this.O;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public final void e() {
        COUIPopupMenuRootView cOUIPopupMenuRootView = this.f10570w;
        if (cOUIPopupMenuRootView == null) {
            return;
        }
        if (!this.f10569v) {
            cOUIPopupMenuRootView.setRegionBasedLongPressDetector(null);
            return;
        }
        if (!this.S) {
            cOUIPopupMenuRootView.setRegionBasedLongPressDetector(null);
            return;
        }
        u0 u0Var = new u0(cOUIPopupMenuRootView, new e(this));
        u0Var.f10660i = 650L;
        u0Var.f10658g = new r7.c(this);
        u0Var.f10659h = new e(this);
        u0Var.f10657f = new e(this);
        cOUIPopupMenuRootView.setRegionBasedLongPressDetector(u0Var);
    }

    public final void g() {
        a8.m mVar;
        if (super.isShowing()) {
            COUIPopupMenuRootView cOUIPopupMenuRootView = this.f10570w;
            if (cOUIPopupMenuRootView != null && (mVar = cOUIPopupMenuRootView.f3401c) != null) {
                cOUIPopupMenuRootView.removeCallbacks(mVar);
                cOUIPopupMenuRootView.f3401c = null;
            }
            View view = this.f10557i;
            if (view != null && view.getRootView() != null) {
                this.f10557i.getRootView().removeOnLayoutChangeListener(this.f10550a);
            }
            if (this.f10569v) {
                if (this.I != -1) {
                    w4.a.a("COUIPopupListWindow", "LastClickedMainMenuItemPosition = " + this.I);
                    int i7 = this.I;
                    f0 f0Var = (i7 < 0 || i7 >= this.f10556h.size()) ? null : (f0) this.f10556h.get(this.I);
                    if (f0Var != null) {
                        f0Var.d = 0;
                        d0 d0Var = this.f10565r;
                        if (d0Var != null) {
                            d0Var.notifyDataSetChanged();
                        }
                    }
                }
                l();
            } else if (this.I != -1 && this.f10554f != null) {
                w4.a.a("COUIPopupListWindow", "LastClickedMainMenuItemPosition = " + this.I);
                u uVar = this.f10554f;
                int i10 = this.I;
                int[] iArr = u.f10632t;
                Object item = uVar.getItem(i10 * 2);
                if (item instanceof f0) {
                    ((f0) item).d = 0;
                }
            }
            this.j = null;
            m(this.f10557i, false);
            this.M = false;
            this.A = 0;
            this.B = 0;
            super.dismiss();
            PopupWindow.OnDismissListener onDismissListener = this.O;
            if (onDismissListener != null && !this.R) {
                onDismissListener.onDismiss();
            }
            this.R = false;
        }
    }

    public final int h() {
        int i7 = this.E;
        if (i7 >= 0) {
            if (W) {
                Log.i("COUIPopupListWindow", "Use custom menu width = " + i7);
            }
            return i7;
        }
        int i10 = i();
        int i11 = this.F;
        if (i11 >= i10) {
            return i11;
        }
        Log.w("COUIPopupListWindow", "Illegal max width! Custom menu max width smaller than min width!");
        boolean z10 = this.f10569v;
        boolean z11 = false;
        if (!z10 ? this.f10554f != null : this.f10565r != null) {
            Log.w("COUIPopupListWindow", "Get main menu max width fail! Adapter is NULL!");
            return 0;
        }
        if (z10) {
            List list = this.f10556h;
            if (list != null && !list.isEmpty()) {
                for (f0 f0Var : this.f10556h) {
                    if (f0Var != null && f0Var.a()) {
                        z11 = true;
                    }
                }
            }
        } else {
            u uVar = this.f10554f;
            if (uVar != null) {
                z11 = (uVar.f10645l & 16) != 0;
                uVar.getClass();
            }
        }
        Context context = this.f10553e;
        return z11 ? context.getResources().getDimensionPixelOffset(R$dimen.coui_popup_list_window_max_width) : context.getResources().getDimensionPixelOffset(R$dimen.coui_popup_list_window_max_width);
    }

    public final int i() {
        int i7 = this.E;
        if (i7 >= 0) {
            return i7;
        }
        boolean z10 = this.f10569v;
        boolean z11 = false;
        if (!z10 ? this.f10554f != null : this.f10565r != null) {
            Log.w("COUIPopupListWindow", "Get main menu min width fail! Adapter is NULL!");
            return 0;
        }
        if (z10) {
            List list = this.f10556h;
            if (list != null && !list.isEmpty()) {
                for (f0 f0Var : this.f10556h) {
                    if (f0Var != null && f0Var.a()) {
                        z11 = true;
                    }
                }
            }
        } else {
            u uVar = this.f10554f;
            if (uVar != null) {
                z11 = (uVar.f10645l & 16) != 0;
                uVar.getClass();
            }
        }
        Context context = this.f10553e;
        return z11 ? context.getResources().getDimensionPixelOffset(R$dimen.coui_popup_list_window_width_with_icon) : context.getResources().getDimensionPixelOffset(R$dimen.coui_popup_list_window_min_width);
    }

    @Override // android.widget.PopupWindow
    public final boolean isShowing() {
        return super.isShowing() && !this.M;
    }

    public final void j(u uVar) {
        boolean z10;
        int i7;
        View view;
        int i10;
        boolean z11 = true;
        boolean z12 = uVar == this.f10554f;
        q0 q0Var = this.f10571x;
        int iQ = z12 ? q0Var.f10595b.q() : q0Var.b();
        ArrayList arrayList = new ArrayList();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(h(), Integer.MIN_VALUE);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        int count = uVar.getCount();
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        View view2 = null;
        while (i11 < count) {
            if (i11 % 2 == 0) {
                int itemViewType = uVar.getItemViewType(i11);
                ListView listView = this.f10562o;
                z10 = z12;
                if (itemViewType == 3) {
                    view = uVar.getView(i11, null, listView);
                } else {
                    view2 = uVar.getView(i11, view2, listView);
                    view = view2;
                }
                if (view != null) {
                    if ((view.getLayoutParams() instanceof AbsListView.LayoutParams) && (i10 = ((AbsListView.LayoutParams) view.getLayoutParams()).height) != -2) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i10, 1073741824);
                    }
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    int measuredWidth = view.getMeasuredWidth();
                    int measuredHeight = view.getMeasuredHeight();
                    if (measuredWidth > i13) {
                        i13 = measuredWidth;
                    }
                    if (z11 && i12 + measuredHeight > iQ) {
                        i12 -= i15;
                        z11 = false;
                    }
                    if (z11) {
                        i12 += measuredHeight;
                    }
                    i14 += measuredHeight;
                    if (i11 == 0 || arrayList.isEmpty()) {
                        arrayList.add(Integer.valueOf(measuredHeight));
                    } else {
                        arrayList.add(Integer.valueOf(((Integer) arrayList.get(i11 - 1)).intValue() + measuredHeight));
                    }
                }
            } else {
                z10 = z12;
                HashSet hashSet = uVar.f10649p;
                if (hashSet != null && hashSet.contains(Integer.valueOf((i11 + 1) / 2))) {
                    uVar.e(i11);
                    i7 = uVar.d;
                } else {
                    i7 = uVar.f10638c;
                }
                i15 = i7;
                if (z11) {
                    i12 += i15;
                }
                i14 += i15;
                if (i11 == 0 || arrayList.isEmpty()) {
                    arrayList.add(Integer.valueOf(i15));
                } else {
                    arrayList.add(Integer.valueOf(((Integer) arrayList.get(i11 - 1)).intValue() + i15));
                }
            }
            i11++;
            z12 = z10;
        }
        boolean z13 = z12;
        if (i12 != 0) {
            iQ = i12;
        }
        if (z13) {
            this.A = Math.max(i13, i());
            this.B = iQ;
            ListView listView2 = this.f10560m;
            if (listView2 instanceof COUITouchListView) {
                COUITouchListView cOUITouchListView = (COUITouchListView) listView2;
                cOUITouchListView.f3426o = arrayList;
                cOUITouchListView.f3429r = i14;
                return;
            }
            return;
        }
        this.C = this.A;
        this.D = iQ;
        ListView listView3 = this.f10561n;
        if (listView3 instanceof COUITouchListView) {
            COUITouchListView cOUITouchListView2 = (COUITouchListView) listView3;
            cOUITouchListView2.f3426o = arrayList;
            cOUITouchListView2.f3429r = i14;
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x007c  */
    public final void k(d0 d0Var, List list, boolean z10) {
        int i7;
        int i10;
        int i11;
        int i12;
        d0 d0Var2 = d0Var;
        if (d0Var2 == null || d0Var2.getItemCount() == 0) {
            Log.w("COUIPopupListWindow", "measurePopupWindowForRecyclerView: adapter is null or empty");
            return;
        }
        if (list == null || list.isEmpty()) {
            Log.w("COUIPopupListWindow", "measurePopupWindowForRecyclerView: itemList is null or empty");
            return;
        }
        int dimensionPixelSize = this.f10553e.getResources().getDimensionPixelSize(R$dimen.coui_popup_list_padding_vertical) * 2;
        q0 q0Var = this.f10571x;
        int iQ = z10 ? q0Var.f10595b.q() : q0Var.b();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(h(), Integer.MIN_VALUE);
        int i13 = 0;
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        ListView listView = this.f10562o;
        int itemCount = d0Var2.getItemCount();
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = dimensionPixelSize <= iQ;
        int i17 = dimensionPixelSize;
        while (i16 < itemCount) {
            int i18 = dimensionPixelSize;
            int itemViewType = d0Var2.getItemViewType(i16);
            int i19 = itemCount;
            if (itemViewType == 4 || itemViewType == 3) {
                if (!z11 || z12) {
                    i10 = i18;
                } else {
                    if (z13 && i18 + i14 > iQ) {
                        z13 = false;
                    }
                    i10 = i18 + i14;
                    i17 += i14;
                    z12 = true;
                }
                i11 = d0Var2.f10502i;
                if (z13 && i10 + i11 > iQ) {
                    z13 = false;
                }
                dimensionPixelSize = i10 + i11;
            } else {
                if (d0Var2.d(i16) == null) {
                    dimensionPixelSize = i18;
                } else {
                    s1 s1VarOnCreateViewHolder = d0Var2.onCreateViewHolder(listView, itemViewType);
                    d0Var2.onBindViewHolder(s1VarOnCreateViewHolder, i16);
                    View view = s1VarOnCreateViewHolder.itemView;
                    if (view == null) {
                        dimensionPixelSize = i18;
                    } else {
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        int measuredWidth = view.getMeasuredWidth();
                        int measuredHeight = view.getMeasuredHeight();
                        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                            measuredWidth = marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + measuredWidth;
                            measuredHeight = marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + measuredHeight;
                        }
                        int i20 = measuredWidth;
                        i11 = measuredHeight;
                        if (itemViewType == 0) {
                            i13 += i20;
                            if (i11 > i14) {
                                i14 = i11;
                            }
                            dimensionPixelSize = i18;
                            z11 = true;
                        } else {
                            if (i20 > i15) {
                                i15 = i20;
                            }
                            if (!z11 || z12) {
                                i12 = i18;
                            } else {
                                if (z13 && i18 + i14 > iQ) {
                                    z13 = false;
                                }
                                i12 = i18 + i14;
                                i17 += i14;
                                z12 = true;
                            }
                            int i21 = i12;
                            if (z13 && i21 + i11 > iQ) {
                                z13 = false;
                            }
                            dimensionPixelSize = z13 ? i21 + i11 : i21;
                        }
                    }
                }
                i16++;
                d0Var2 = d0Var;
                itemCount = i19;
            }
            i17 += i11;
            i16++;
            d0Var2 = d0Var;
            itemCount = i19;
        }
        int i22 = dimensionPixelSize;
        if (!z11 || z12) {
            i7 = i22;
        } else {
            i7 = i22 + i14;
            i17 += i14;
        }
        if (i7 != 0) {
            iQ = i7;
        }
        int iMax = Math.max(i13, i15);
        int i23 = i();
        int iH = h();
        int iMax2 = Math.max(iMax, i23);
        if (iH > 0 && iH >= i23) {
            iMax2 = Math.min(iMax2, iH);
        }
        if (z10) {
            this.A = iMax2;
            this.B = iQ;
            return;
        }
        this.C = this.A;
        this.D = iQ;
        COUITouchRecyclerView cOUITouchRecyclerView = this.f10564q;
        if (cOUITouchRecyclerView != null) {
            if (i17 <= iQ) {
                cOUITouchRecyclerView.setOverScrollMode(2);
            } else {
                cOUITouchRecyclerView.setOverScrollMode(0);
            }
        }
    }

    public final void l() {
        COUITouchRecyclerView cOUITouchRecyclerView;
        l5.a aVar;
        if (!this.f10569v || (cOUITouchRecyclerView = this.f10563p) == null || (aVar = cOUITouchRecyclerView.f3448o) == null) {
            return;
        }
        aVar.c(R.attr.state_hovered, false, false, false);
        cOUITouchRecyclerView.f3448o.c(1, false, false, false);
    }

    public final void n(List list, u uVar) {
        HashSet hashSet;
        if (list.size() >= 3) {
            hashSet = new HashSet();
            int i7 = ((f0) list.get(0)).f10529b;
            for (int i10 = 1; i10 < list.size(); i10++) {
                int i11 = ((f0) list.get(i10)).f10529b;
                if (i11 != i7) {
                    hashSet.add(Integer.valueOf(i10));
                    i7 = i11;
                }
            }
        } else {
            hashSet = null;
        }
        if (hashSet != null) {
            uVar.f10649p = hashSet;
        }
        uVar.getClass();
        uVar.f10646m = this.L;
        uVar.f10648o = list;
        if (list == null) {
            return;
        }
        f0 f0Var = (f0) list.get(0);
        uVar.f10647n = (f0Var == null || f0Var.d == 0) ? false : true;
        uVar.f10645l = 0;
        for (f0 f0Var2 : uVar.f10648o) {
            if (f0Var2 != null) {
                if (f0Var2.f10533g != null) {
                    uVar.f10645l |= 1;
                }
                if (!TextUtils.isEmpty(null)) {
                    uVar.f10645l |= 2;
                }
                if (f0Var2.f10530c != -1) {
                    uVar.f10645l |= 4;
                }
                if (f0Var2.a()) {
                    uVar.f10645l |= 16;
                }
            }
        }
    }

    public final void o(List list, d0 d0Var) {
        HashSet hashSet;
        f0 f0Var;
        int iMax = 3;
        if (list.size() >= 3) {
            hashSet = new HashSet();
            int i7 = ((f0) list.get(0)).f10529b;
            for (int i10 = 1; i10 < list.size(); i10++) {
                int i11 = ((f0) list.get(i10)).f10529b;
                if (i11 != i7) {
                    hashSet.add(Integer.valueOf(i10));
                    i7 = i11;
                }
            }
        } else {
            hashSet = null;
        }
        if (hashSet != null) {
            d0Var.f10515w = hashSet;
        }
        d0Var.getClass();
        d0Var.f10510r = this.L;
        ArrayList arrayList = new ArrayList(list);
        int size = arrayList.size();
        int i12 = 0;
        while (i12 < size) {
            Object obj = arrayList.get(i12);
            i12++;
        }
        d0Var.f10497c = arrayList;
        d0Var.f10509q = false;
        d0Var.f10514v = 0;
        for (int i13 = 0; i13 < d0Var.f10497c.size(); i13++) {
            f0 f0Var2 = (f0) d0Var.f10497c.get(i13);
            if (f0Var2 == null) {
                Log.w("MixedPopupListAdapter", "setItemList: index=" + i13 + ", item is null");
            } else {
                if (f0Var2.f10533g != null) {
                    d0Var.f10514v |= 1;
                }
                if (!TextUtils.isEmpty(null)) {
                    d0Var.f10514v |= 2;
                }
                if (f0Var2.f10530c != -1) {
                    d0Var.f10514v |= 4;
                }
                if (f0Var2.a()) {
                    d0Var.f10514v |= 16;
                }
            }
        }
        d0Var.notifyDataSetChanged();
        d0 d0Var2 = this.f10565r;
        if (d0Var == d0Var2) {
            d0Var.d = new c(this, 1);
        } else {
            d0Var.d = new c(this, 0);
        }
        boolean z10 = d0Var == d0Var2;
        int itemCount = d0Var.getItemCount();
        ArrayList arrayList2 = d0Var.f10497c;
        int i14 = 0;
        boolean z11 = false;
        for (int i15 = 0; i15 < itemCount; i15++) {
            if (d0Var.getItemViewType(i15) == 0) {
                i14++;
                int iG = !d0Var.f(i15) ? -1 : d0Var.g(i15);
                if (arrayList2 != null && iG >= 0 && iG < arrayList2.size() && (f0Var = (f0) arrayList2.get(iG)) != null && !TextUtils.isEmpty(f0Var.f10534h)) {
                    z11 = true;
                }
            }
        }
        if (i14 <= 0) {
            iMax = 1;
        } else if (!z11) {
            iMax = Math.max(3, Math.min(5, i14));
        }
        if (W) {
            StringBuilder sb = new StringBuilder("createAutoConfiguredPopupMenuGridLayoutManager: horizontalItemCount=");
            sb.append(i14);
            sb.append(", hasText=");
            sb.append(z11);
            sb.append(", spanCount=");
            a0.c.y(sb, iMax, "COUIPopupListWindow");
        }
        i iVar = new i(iMax);
        h hVar = new h(itemCount, iMax, d0Var);
        hVar.f1841c = true;
        iVar.K = hVar;
        if (z10) {
            this.f10567t = iVar;
            this.f10569v = true;
            COUITouchRecyclerView cOUITouchRecyclerView = this.f10563p;
            if (cOUITouchRecyclerView != null) {
                cOUITouchRecyclerView.setLayoutManager(iVar);
                return;
            } else {
                Log.w("COUIPopupListWindow", "configureGridLayoutManager: mMainRecyclerView is null");
                return;
            }
        }
        this.f10568u = iVar;
        this.f10569v = true;
        COUITouchRecyclerView cOUITouchRecyclerView2 = this.f10564q;
        if (cOUITouchRecyclerView2 != null) {
            cOUITouchRecyclerView2.setLayoutManager(iVar);
        } else {
            Log.w("COUIPopupListWindow", "configureGridLayoutManager: mSubRecyclerView is null");
        }
    }

    /* JADX WARN: Code duplicated, block: B:155:0x040b  */
    /* JADX WARN: Code duplicated, block: B:159:0x0416  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void p(View view, int i7, int i10) {
        int[] iArr;
        d0 d0Var;
        int i11;
        Context context = this.f10553e;
        if (context == null) {
            Log.e("COUIPopupListWindow", " The context of COUIPopupListWindow is null ");
            return;
        }
        if ((context instanceof Activity) && ((Activity) context).isFinishing()) {
            Log.e("COUIPopupListWindow", " The context of COUIPopupListWindow is Finish ");
            return;
        }
        if (view == 0 || view.getContext() == null || view.getWindowToken() == null) {
            Log.e("COUIPopupListWindow", " COUIPopupListWindow's anchor state is wrong ");
            return;
        }
        boolean z10 = this.f10569v;
        if (z10) {
            if (this.f10565r == null) {
                Log.e("COUIPopupListWindow", "The MainMenuRecyclerAdapter is null");
                return;
            }
        } else if (this.f10554f == null) {
            Log.e("COUIPopupListWindow", "The MainMenuAdapter is null");
            return;
        }
        if (z10) {
            l();
        }
        boolean z11 = this.M && this.f10557i == view;
        this.f10557i = view;
        int i12 = this.A;
        if (i12 != 0 && (i11 = this.B) != 0) {
            if (this.f10569v) {
                d0 d0Var2 = this.f10565r;
                if (d0Var2 != null) {
                    k(d0Var2, this.f10556h, true);
                } else {
                    Log.w("COUIPopupListWindow", "measurePopupWindow: main RecyclerView adapter is null");
                }
            } else {
                j(this.f10554f);
            }
            z11 &= i12 == this.A && i11 == this.B;
        }
        boolean z12 = z11 & (this.N || (this.G == i7 && this.H == i10)) & (!this.R);
        COUIPopupMenuRootView cOUIPopupMenuRootView = this.f10570w;
        q0 q0Var = this.f10571x;
        if (z12) {
            if (this.f10569v) {
                d0 d0Var3 = this.f10565r;
                if (d0Var3 != null) {
                    d0Var3.notifyDataSetChanged();
                }
                d0 d0Var4 = this.f10566s;
                if (d0Var4 != null) {
                    d0Var4.notifyDataSetChanged();
                }
            } else {
                u uVar = this.f10554f;
                if (uVar != null) {
                    uVar.notifyDataSetChanged();
                }
                u uVar2 = this.f10555g;
                if (uVar2 != null) {
                    uVar2.notifyDataSetChanged();
                }
            }
            int i13 = this.A;
            int i14 = this.B;
            cOUIPopupMenuRootView.f3408l = i13;
            cOUIPopupMenuRootView.f3409m = i14;
            this.f10571x.d(i13, i14);
            if (!this.f10569v) {
                q0 q0Var2 = this.f10571x;
                int i15 = q0Var2.f10617z;
                int i16 = q0Var2.A;
                if (i15 != this.A || i16 != this.B) {
                    this.A = i15;
                    this.B = i16;
                    COUIPopupMenuRootView cOUIPopupMenuRootView2 = this.f10570w;
                    cOUIPopupMenuRootView2.f3408l = i15;
                    cOUIPopupMenuRootView2.f3409m = i16;
                }
            }
            setWidth(q0Var.f10594a.width());
            setHeight(q0Var.f10594a.height());
            b bVar = cOUIPopupMenuRootView.f3412p;
            if (bVar != null) {
                bVar.f();
                if (cOUIPopupMenuRootView.f3407k != null) {
                    cOUIPopupMenuRootView.c(true);
                }
            }
        } else {
            if (super.isShowing()) {
                g();
            }
            this.G = i7;
            this.H = i10;
            if (this.f10569v) {
                this.I = -1;
                COUITouchRecyclerView cOUITouchRecyclerView = this.f10563p;
                if (cOUITouchRecyclerView == null || this.f10565r == null) {
                    Log.w("COUIPopupListWindow", "configMainRecyclerView: mMainRecyclerView or mMainRecyclerAdapter is null");
                } else {
                    int dimensionPixelSize = this.f10553e.getResources().getDimensionPixelSize(R$dimen.coui_popup_list_padding_vertical);
                    cOUITouchRecyclerView.setPadding(cOUITouchRecyclerView.getPaddingLeft(), dimensionPixelSize, cOUITouchRecyclerView.getPaddingRight(), dimensionPixelSize);
                    cOUITouchRecyclerView.setClipToPadding(false);
                    i iVar = this.f10567t;
                    if (iVar != null) {
                        this.f10563p.setLayoutManager(iVar);
                    } else {
                        Log.w("COUIPopupListWindow", "configMainRecyclerView: mMainGridLayoutManager is null!");
                    }
                    if (this.f10572y != null && (d0Var = this.f10565r) != null) {
                        d0Var.d = new c(this, 1);
                    }
                    this.f10563p.setAdapter(this.f10565r);
                    e();
                }
            } else {
                this.I = -1;
                this.f10560m.setAdapter((ListAdapter) this.f10554f);
                if (this.f10572y != null) {
                    this.f10560m.setOnItemClickListener(this.f10551b);
                }
            }
            q0Var.getClass();
            View rootView = view.getRootView();
            int[] iArr2 = q0Var.f10601i;
            rootView.getLocationOnScreen(iArr2);
            Rect rect = q0Var.f10594a;
            rootView.getGlobalVisibleRect(rect);
            Rect rect2 = q0Var.d;
            rootView.getWindowVisibleDisplayFrame(rect2);
            boolean z13 = q0.O;
            boolean z14 = q0Var.K;
            if (z13) {
                iArr = iArr2;
                StringBuilder sb = new StringBuilder("limited window = ");
                sb.append(rootView);
                sb.append(" anchor = ");
                sb.append(view);
                sb.append(" window location = (");
                sb.append(iArr[0]);
                sb.append(", ");
                sb.append(iArr[1]);
                sb.append(") anchor location = (");
                int[] iArr3 = q0Var.j;
                sb.append(iArr3[0]);
                sb.append(", ");
                okio.a.t(sb, iArr3[1], ") final offset = (", i7, ", ");
                sb.append(i10);
                sb.append(") use window barrier = ");
                sb.append(z14);
                sb.append(" center align = false mApplicationWindow [left ");
                sb.append(rect.left);
                sb.append(" top ");
                sb.append(rect.top);
                sb.append(" right ");
                sb.append(rect.right);
                sb.append(" bottom ");
                sb.append(rect.bottom);
                sb.append("]");
                Log.d("PopupMenuLocateHelper", sb.toString());
            } else {
                iArr = iArr2;
            }
            Rect rect3 = q0Var.f10597e;
            view.getGlobalVisibleRect(rect3);
            int[] iArr4 = q0Var.f10602k;
            view.getLocationInWindow(iArr4);
            rect3.offset(iArr4[0] - rect3.left, iArr4[1] - rect3.top);
            int iWidth = rect3.left;
            int iHeight = rect3.top;
            if (view.getWidth() != 0 && view.getScaleX() != 0.0f) {
                float pivotX = view.getPivotX() / view.getWidth();
                iWidth = (int) (((rect3.width() * pivotX) + rect3.left) - ((rect3.width() * pivotX) / view.getScaleX()));
            }
            if (view.getHeight() != 0 && view.getScaleY() != 0.0f) {
                float pivotY = view.getPivotY() / view.getHeight();
                iHeight = (int) (((rect3.height() * pivotY) + rect3.top) - ((rect3.height() * pivotY) / view.getScaleY()));
            }
            rect3.set(iWidth, iHeight, view.getWidth() + iWidth, view.getHeight() + iHeight);
            if (z13) {
                Log.d("PopupMenuLocateHelper", "bounds with scale transform = " + rect3 + ",mAnchorLocationInWindow:" + Arrays.toString(iArr4) + " origin width = " + view.getWidth() + " origin height = " + view.getHeight() + " offset x = " + iWidth + " offset y = " + iHeight + " bounds = " + rect3);
            }
            if (i7 != Integer.MIN_VALUE && i10 != Integer.MIN_VALUE) {
                int i17 = rect3.left + i7;
                int i18 = rect3.top + i10;
                rect3.set(i17, i18, i17, i18);
            }
            rect2.offset(-iArr[0], -iArr[1]);
            rect2.bottom = Math.min(rect2.bottom, rect.bottom);
            ResponsiveUIModel responsiveUIModel = q0Var.D;
            if (responsiveUIModel == null) {
                ResponsiveUIModel responsiveUIModel2 = new ResponsiveUIModel(view.getContext(), Math.abs(rect.width()), Math.abs(rect.height()));
                q0Var.D = responsiveUIModel2;
                responsiveUIModel2.chooseMargin(MarginType.MARGIN_SMALL);
            } else {
                responsiveUIModel.rebuild(Math.abs(rect.width()), Math.abs(rect.height()));
            }
            if (!view.getRootView().isAttachedToWindow()) {
                Log.d("PopupMenuLocateHelper", "Detected an unattached anchor, could be a dummy anchor");
                q0Var.L = true;
            }
            if (view.getRootWindowInsets() != null) {
                q0Var.M = view.getRootWindowInsets().getDisplayCutout();
            }
            StringBuilder sb2 = new StringBuilder();
            r8.y yVar = q0Var.f10596c;
            yVar.f8692c = sb2;
            i0 i0Var = q0Var.f10595b;
            i0Var.f10542b.setEmpty();
            i0Var.f10543c.setEmpty();
            i0Var.d.setEmpty();
            i0Var.f10545f.setEmpty();
            i0Var.f10546g.setEmpty();
            i0Var.f10548i.setEmpty();
            i0Var.j.setEmpty();
            i0Var.f10544e.setEmpty();
            i0Var.f10547h.setEmpty();
            yVar.e(q0Var.f10603l, i0Var);
            if (!q0Var.L && z14) {
                yVar.e(q0Var.f10604m, i0Var);
                yVar.e(q0Var.f10606o, i0Var);
                yVar.e(q0Var.f10605n, i0Var);
                yVar.e(q0Var.f10607p, i0Var);
                yVar.e(q0Var.f10608q, i0Var);
            }
            if (view instanceof g0) {
                g0 g0Var = (g0) view;
                if (g0Var.getType() == 1) {
                    yVar.e(g0Var, i0Var);
                } else if (i7 != Integer.MIN_VALUE || i10 == Integer.MIN_VALUE) {
                    yVar.e(q0Var.f10610s, i0Var);
                } else {
                    yVar.e(q0Var.f10609r, i0Var);
                }
            } else if (i7 != Integer.MIN_VALUE) {
                yVar.e(q0Var.f10610s, i0Var);
            } else {
                yVar.e(q0Var.f10610s, i0Var);
            }
            q0Var.a(view.getRootView());
            cOUIPopupMenuRootView.setDomain(i0Var);
            RoundFrameLayout roundFrameLayout = this.f10558k;
            RoundFrameLayout roundFrameLayout2 = cOUIPopupMenuRootView.j;
            if (roundFrameLayout2 != null) {
                cOUIPopupMenuRootView.removeView(roundFrameLayout2);
            }
            if (cOUIPopupMenuRootView.f3407k != null) {
                cOUIPopupMenuRootView.c(false);
            }
            cOUIPopupMenuRootView.j = roundFrameLayout;
            cOUIPopupMenuRootView.addView(roundFrameLayout, new ViewGroup.LayoutParams(-2, -2));
            COUIPopupMenuRootView.b(cOUIPopupMenuRootView.j, true);
            cOUIPopupMenuRootView.f3412p.d(roundFrameLayout);
            b bVar2 = cOUIPopupMenuRootView.f3412p;
            bVar2.f10471n = cOUIPopupMenuRootView;
            bVar2.f10474q = cOUIPopupMenuRootView.f3406i;
            bVar2.f10460a.n(cOUIPopupMenuRootView.f3408l, cOUIPopupMenuRootView.f3409m);
            if (this.A == 0 || this.B == 0) {
                if (this.f10569v) {
                    d0 d0Var5 = this.f10565r;
                    if (d0Var5 != null) {
                        k(d0Var5, this.f10556h, true);
                    } else {
                        Log.w("COUIPopupListWindow", "measurePopupWindow: main RecyclerView adapter is null");
                    }
                } else {
                    j(this.f10554f);
                }
            }
            int i19 = this.A;
            int i20 = this.B;
            cOUIPopupMenuRootView.f3408l = i19;
            cOUIPopupMenuRootView.f3409m = i20;
            this.f10571x.d(i19, i20);
            if (!this.f10569v) {
                q0 q0Var3 = this.f10571x;
                int i21 = q0Var3.f10617z;
                int i22 = q0Var3.A;
                if (i21 != this.A || i22 != this.B) {
                    this.A = i21;
                    this.B = i22;
                    COUIPopupMenuRootView cOUIPopupMenuRootView3 = this.f10570w;
                    cOUIPopupMenuRootView3.f3408l = i21;
                    cOUIPopupMenuRootView3.f3409m = i22;
                }
            }
            setWidth(rect.width());
            setHeight(rect.height());
            showAtLocation(view.getRootView(), 0, 0, 0);
        }
        view.getRootView().addOnLayoutChangeListener(this.f10550a);
        m(view, true);
    }

    public final void q() {
        super.dismiss();
    }

    /* JADX WARN: Code duplicated, block: B:112:0x0294  */
    public final void r(View view, int i7) {
        f0 f0Var;
        ArrayList arrayList;
        boolean z10;
        ArrayList arrayList2;
        f0 f0Var2;
        ListView listView = this.f10561n;
        RoundFrameLayout roundFrameLayout = this.f10559l;
        Context context = this.f10553e;
        COUITouchRecyclerView cOUITouchRecyclerView = this.f10563p;
        COUITouchRecyclerView cOUITouchRecyclerView2 = this.f10564q;
        if (this.f10569v && cOUITouchRecyclerView != null) {
            this.J = cOUITouchRecyclerView.getSharedMaskPressProgress();
            cOUITouchRecyclerView.x(true);
        } else if (view == null || !(view.getBackground() instanceof x)) {
            this.J = 0.0f;
        } else {
            x xVar = (x) view.getBackground();
            this.J = xVar.f6954e.f6996e / 10000.0f;
            xVar.e();
        }
        this.I = i7;
        if (this.f10556h.isEmpty() || this.f10556h.size() <= i7 || (f0Var = (f0) this.f10556h.get(i7)) == null || !f0Var.j || (arrayList = f0Var.f10536k) == null || arrayList.isEmpty() || !f(f0Var.f10536k)) {
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        q0 q0Var = this.f10571x;
        if (q0Var.c()) {
            arrayList3.add(f0Var);
        }
        i0 i0Var = q0Var.f10595b;
        i0Var.getClass();
        arrayList3.addAll(f0Var.f10536k);
        if (view == null) {
            Log.w("COUIPopupListWindow", "triggerShowSubMenu: view is null (ListView path)");
            return;
        }
        if (this.f10569v) {
            if (this.f10566s == null) {
                this.f10566s = new d0(context);
            }
            o(arrayList3, this.f10566s);
        } else {
            if (this.f10555g == null) {
                this.f10555g = new u(context);
            }
            n(arrayList3, this.f10555g);
            if (view.getBackground() instanceof x) {
                this.f10555g.f10652s = (x) view.getBackground();
            }
        }
        this.j = view;
        ViewParent parent = roundFrameLayout.getParent();
        COUIPopupMenuRootView cOUIPopupMenuRootView = this.f10570w;
        if (parent != null && i7 == this.I) {
            cOUIPopupMenuRootView.f3412p.h();
            return;
        }
        if (this.f10569v) {
            if (cOUITouchRecyclerView2 != null && this.f10566s != null) {
                int dimensionPixelSize = context.getResources().getDimensionPixelSize(R$dimen.coui_popup_list_padding_vertical);
                cOUITouchRecyclerView2.setPadding(cOUITouchRecyclerView2.getPaddingLeft(), dimensionPixelSize, cOUITouchRecyclerView2.getPaddingRight(), dimensionPixelSize);
                cOUITouchRecyclerView2.setClipToPadding(false);
                cOUITouchRecyclerView2.setAdapter(this.f10566s);
                i iVar = this.f10568u;
                if (iVar != null) {
                    cOUITouchRecyclerView2.setLayoutManager(iVar);
                }
                if (cOUITouchRecyclerView2 != null) {
                    float f2 = this.J;
                    if (f2 > 0.0f) {
                        w7.e eVar = new w7.e(cOUITouchRecyclerView2, f2, 2);
                        if (cOUITouchRecyclerView2.f3448o != null) {
                            cOUITouchRecyclerView2.J = 0;
                            cOUITouchRecyclerView2.K = eVar;
                            if (cOUITouchRecyclerView2.I == null) {
                                cOUITouchRecyclerView2.I = new n6.k(3, cOUITouchRecyclerView2);
                                cOUITouchRecyclerView2.getViewTreeObserver().addOnPreDrawListener(cOUITouchRecyclerView2.I);
                            }
                        } else {
                            eVar.run();
                        }
                        if (W) {
                            Log.d("COUIPopupListWindow", "configSubRecyclerView: bounds via pre-draw, then handoff animate " + f2 + " -> 0f");
                        }
                    }
                }
                this.J = 0.0f;
            }
            if (this.f10566s != null) {
                int i10 = this.I;
                if (i10 < 0 || i10 >= this.f10556h.size() || (f0Var2 = (f0) this.f10556h.get(this.I)) == null || f0Var2.f10536k == null) {
                    arrayList2 = null;
                } else {
                    arrayList2 = new ArrayList();
                    if (q0Var.c()) {
                        arrayList2.add(f0Var2);
                    }
                    arrayList2.addAll(f0Var2.f10536k);
                }
                if (arrayList2 == null || arrayList2.isEmpty()) {
                    Log.w("COUIPopupListWindow", "showSub: Sub menu item list is null or empty, using default measurement");
                    this.C = this.A;
                    this.D = q0Var.b();
                } else {
                    k(this.f10566s, arrayList2, false);
                }
            } else {
                Log.w("COUIPopupListWindow", "showSub: Sub menu RecyclerView adapter is null, using default measurement");
                this.C = this.A;
                this.D = q0Var.b();
            }
        } else {
            listView.setAdapter((ListAdapter) this.f10555g);
            listView.setOnItemClickListener(this.f10552c);
            j(this.f10555g);
        }
        int i11 = this.C;
        int i12 = this.D;
        cOUIPopupMenuRootView.f3410n = i11;
        cOUIPopupMenuRootView.f3411o = i12;
        RoundFrameLayout roundFrameLayout2 = this.f10558k;
        WeakHashMap weakHashMap = i0.o0.f6329a;
        boolean z11 = view.getLayoutDirection() == 1;
        q0Var.N = roundFrameLayout2;
        q0Var.J = z11;
        boolean zC = q0Var.c();
        i0Var.f10549k = view;
        View view2 = q0Var.N;
        Rect rect = q0Var.f10599g;
        if (view2 != null) {
            View view3 = view;
            int left = 0;
            int top = 0;
            while (view3 != q0Var.N) {
                left += view3.getLeft();
                top += view3.getTop();
                if (!(view3.getParent() instanceof View)) {
                    break;
                }
                view3 = (View) view3.getParent();
                left -= view3.getScrollX();
                top -= view3.getScrollY();
            }
            if (view3 == q0Var.N) {
                Rect rect2 = i0Var.d;
                int i13 = rect2.left + left;
                z10 = zC;
                rect.set(i13, rect2.top + top, view.getWidth() + i13, view.getHeight() + rect2.top + top);
                if (q0.O) {
                    Rect rect3 = new Rect();
                    view.getGlobalVisibleRect(rect3);
                    StringBuilder sb = new StringBuilder("setSubmenuAnchor: pure layout bounds=");
                    sb.append(rect);
                    sb.append(", transformed bounds=");
                    sb.append(rect3);
                    sb.append(", relativeLeft=");
                    okio.a.t(sb, left, ", relativeTop=", top, ", mainMenu=");
                    sb.append(rect2);
                    sb.append(", mainMenuTY=");
                    sb.append(q0Var.N.getTranslationY());
                    sb.append(", mainMenuSY=");
                    sb.append(q0Var.N.getScaleY());
                    Log.d("PopupMenuLocateHelper", sb.toString());
                }
            } else {
                z10 = zC;
                view.getGlobalVisibleRect(rect);
            }
        } else {
            z10 = zC;
            view.getGlobalVisibleRect(rect);
        }
        Rect rect4 = q0Var.f10598f;
        q0Var.B = Math.min(i11, Math.abs(rect4.width()));
        q0Var.C = Math.min(i12, Math.abs(rect4.height()) - (z10 ? q0Var.G : 0));
        m0 m0Var = q0Var.f10611t;
        r8.y yVar = q0Var.f10596c;
        yVar.e(m0Var, i0Var);
        yVar.e(q0Var.f10615x, i0Var);
        yVar.e(q0Var.f10616y, i0Var);
        i0Var.n();
        if (!this.f10569v) {
            int i14 = q0Var.B;
            int i15 = q0Var.C;
            if (i14 != this.C || i15 != this.D) {
                this.C = i14;
                this.D = i15;
                cOUIPopupMenuRootView.f3410n = i14;
                cOUIPopupMenuRootView.f3411o = i15;
            }
        }
        RoundFrameLayout roundFrameLayout3 = cOUIPopupMenuRootView.f3407k;
        if (roundFrameLayout3 != null) {
            cOUIPopupMenuRootView.removeView(roundFrameLayout3);
        }
        cOUIPopupMenuRootView.f3407k = roundFrameLayout;
        roundFrameLayout.setTranslationZ(1.0f);
        cOUIPopupMenuRootView.addView(cOUIPopupMenuRootView.f3407k, new ViewGroup.LayoutParams(-2, -2));
        COUIPopupMenuRootView.b(cOUIPopupMenuRootView.f3407k, true);
        cOUIPopupMenuRootView.f3412p.e(roundFrameLayout);
        cOUIPopupMenuRootView.f3412p.h();
        cOUIPopupMenuRootView.f3412p.f10461b.n(cOUIPopupMenuRootView.f3410n, cOUIPopupMenuRootView.f3411o);
    }

    @Override // android.widget.PopupWindow
    public final void setOnDismissListener(PopupWindow.OnDismissListener onDismissListener) {
        this.O = onDismissListener;
    }

    @Override // android.widget.PopupWindow
    public final void showAsDropDown(View view, int i7, int i10, int i11) {
    }
}
