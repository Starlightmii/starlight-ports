package com.coui.appcompat.poplist;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import androidx.appcompat.R$attr;
import androidx.recyclerview.widget.k1;
import androidx.recyclerview.widget.w1;
import com.coui.component.responsiveui.ResponsiveUIModel;
import com.coui.component.responsiveui.layoutgrid.MarginType;
import com.support.poplist.R$dimen;
import com.support.poplist.R$drawable;
import com.support.poplist.R$id;
import com.support.poplist.R$layout;
import com.support.poplist.R$style;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class m extends p {
    public static final boolean Y;
    public AdapterView.OnItemClickListener A;
    public AdapterView.OnItemClickListener B;
    public int C;
    public int D;
    public int E;
    public int F;
    public final int G;
    public final int H;
    public int I;
    public int J;
    public int K;
    public float L;
    public final boolean M;
    public boolean N;
    public boolean O;
    public boolean P;
    public PopupWindow.OnDismissListener Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public final boolean U;
    public View V;
    public int W;
    public int X;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f4042a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f4043b;
    public final i c;
    public final j d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j f4044e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a2.k f4045f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Context f4046g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public a0 f4047h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public a0 f4048i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public List f4049j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public View f4050k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public View f4051l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final RoundFrameLayout f4052m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final RoundFrameLayout f4053n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ListView f4054o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final ListView f4055p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final ListView f4056q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final COUITouchRecyclerView f4057r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final COUITouchRecyclerView f4058s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public m0 f4059t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public m0 f4060u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public l f4061v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public l f4062w;
    public boolean x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final COUIPopupMenuRootView f4063y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final a1 f4064z;

    static {
        Y = e2.a.f8630b || Log.isLoggable("COUIPopupListWindow", 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(Context context) {
        super(context, null, R$attr.popupWindowStyle, R$style.Widget_COUI_PopupWindow);
        int i9 = 1;
        int i10 = 0;
        new HashMap();
        Resources.Theme theme = context.getTheme();
        int i11 = com.support.poplist.R$attr.couiPopupWindowBackground;
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(new int[]{i11});
        typedArrayObtainStyledAttributes.getDrawable(0);
        setBackgroundDrawable(context.getResources().getDrawable(R$drawable.coui_free_bottom_alert_poplist_background));
        typedArrayObtainStyledAttributes.recycle();
        setClippingEnabled(false);
        setElevation(0.0f);
        setExitTransition(null);
        setEnterTransition(null);
        int i12 = R$style.Animation_COUI_PopupListWindow;
        setAnimationStyle(i12);
        this.f4042a = new h(this, i10);
        this.f4043b = new i(this, i10);
        this.c = new i(this, i9);
        this.d = new j(this, i10);
        this.f4044e = new j(this, i9);
        this.f4045f = new a2.k(this, 14);
        this.f4051l = null;
        this.x = false;
        this.G = -1;
        this.H = -1;
        this.I = Integer.MIN_VALUE;
        this.J = Integer.MIN_VALUE;
        this.K = -1;
        this.L = 0.0f;
        this.M = true;
        this.N = false;
        this.O = false;
        this.P = true;
        this.R = false;
        this.S = false;
        this.T = false;
        this.U = true;
        this.f4046g = context;
        setClippingEnabled(false);
        setTouchModal(false);
        setFocusable(true);
        setOutsideTouchable(true);
        setExitTransition(null);
        setEnterTransition(null);
        setAnimationStyle(i12);
        ListView listView = new ListView(context);
        this.f4056q = listView;
        listView.setDivider(null);
        listView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.f4049j = new ArrayList();
        COUIPopupMenuRootView cOUIPopupMenuRootView = new COUIPopupMenuRootView(context);
        cOUIPopupMenuRootView.setOnClickListener(new c2.b(this, i9));
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        int i13 = R$layout.coui_popup_list_window_layout;
        this.f4052m = (RoundFrameLayout) layoutInflaterFrom.inflate(i13, (ViewGroup) cOUIPopupMenuRootView, false);
        this.f4053n = (RoundFrameLayout) LayoutInflater.from(context).inflate(i13, (ViewGroup) cOUIPopupMenuRootView, false);
        RoundFrameLayout roundFrameLayout = this.f4052m;
        int i14 = R$id.coui_popup_list_view;
        View viewFindViewById = roundFrameLayout.findViewById(i14);
        View viewFindViewById2 = this.f4053n.findViewById(i14);
        if (viewFindViewById instanceof COUITouchRecyclerView) {
            this.f4057r = (COUITouchRecyclerView) viewFindViewById;
            this.x = true;
        } else if (viewFindViewById instanceof ListView) {
            this.f4054o = (ListView) viewFindViewById;
        }
        if (viewFindViewById2 instanceof COUITouchRecyclerView) {
            this.f4058s = (COUITouchRecyclerView) viewFindViewById2;
        } else if (viewFindViewById2 instanceof ListView) {
            this.f4055p = (ListView) viewFindViewById2;
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.getTheme().obtainStyledAttributes(new int[]{i11});
        Drawable drawable = typedArrayObtainStyledAttributes2.getDrawable(0);
        if (drawable == null) {
            Resources resources = context.getResources();
            int i15 = R$drawable.coui_popup_window_background;
            Resources.Theme theme2 = context.getTheme();
            ThreadLocal threadLocal = t.m.f13107a;
            drawable = t.h.a(resources, i15, theme2);
        }
        if (drawable != null) {
            this.f4052m.setBackground(drawable.getConstantState().newDrawable());
            this.f4053n.setBackground(drawable.getConstantState().newDrawable());
        }
        typedArrayObtainStyledAttributes2.recycle();
        cOUIPopupMenuRootView.setOnSubMenuStateChangedListener(new sc.c(this));
        this.f4063y = cOUIPopupMenuRootView;
        setContentView(cOUIPopupMenuRootView);
        this.f4064z = new a1(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(m mVar, AdapterView adapterView, View view, int i9, long j2) {
        if (mVar.f4064z.d()) {
            i9--;
        }
        int i10 = i9;
        if (i10 >= 0) {
            AdapterView.OnItemClickListener onItemClickListener = mVar.B;
            if (onItemClickListener != 0) {
                if (adapterView == null) {
                    adapterView = mVar.f4056q;
                }
                onItemClickListener.onItemClick(adapterView, view, i10, j2);
                return;
            }
            return;
        }
        COUIPopupMenuRootView cOUIPopupMenuRootView = mVar.f4063y;
        View.OnClickListener onClickListener = cOUIPopupMenuRootView.f3839u;
        if (onClickListener == null) {
            return;
        }
        if (view == null) {
            view = cOUIPopupMenuRootView.f3842y;
        }
        if (view == null) {
            return;
        }
        onClickListener.onClick(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void b(m mVar, AdapterView adapterView, View view, int i9, long j2) {
        List list;
        o0 o0Var;
        ArrayList arrayList;
        ViewParent parent = mVar.f4053n.getParent();
        COUIPopupMenuRootView cOUIPopupMenuRootView = mVar.f4063y;
        if (parent != null && cOUIPopupMenuRootView != null) {
            cOUIPopupMenuRootView.d(true);
        }
        AdapterView.OnItemClickListener onItemClickListener = mVar.A;
        if (onItemClickListener != 0) {
            if (adapterView == null) {
                adapterView = mVar.f4056q;
            }
            onItemClickListener.onItemClick(adapterView, view, i9, j2);
        }
        if (i9 < 0 || (list = mVar.f4049j) == null || i9 >= list.size() || (o0Var = (o0) mVar.f4049j.get(i9)) == null || !o0Var.f4104j || (arrayList = o0Var.f4106l) == null || arrayList.isEmpty() || !g(o0Var.f4106l)) {
            return;
        }
        if (mVar.f4053n.getParent() == null || mVar.K == i9) {
            mVar.x(view, i9);
        } else {
            cOUIPopupMenuRootView.d(false);
            cOUIPopupMenuRootView.f3828b = new f(mVar, view, i9, 0);
        }
    }

    public static void c(m mVar, boolean z10) {
        COUITouchRecyclerView cOUITouchRecyclerView;
        s2.a sharedMaskDrawable;
        boolean z11 = mVar.x;
        a1 a1Var = mVar.f4064z;
        if (!z11) {
            if (mVar.f4048i == null) {
                return;
            }
            if (a1Var.d()) {
                int i9 = z10 ? 2 : 0;
                Object item = mVar.f4048i.getItem(0);
                if (item instanceof o0) {
                    ((o0) item).d = i9;
                    mVar.f4048i.notifyDataSetChanged();
                    return;
                }
                return;
            }
            int i10 = mVar.K;
            if (i10 != -1) {
                a0 a0Var = mVar.f4047h;
                int[] iArr = a0.f3897z;
                Object item2 = a0Var.getItem(i10 * 2);
                if (item2 instanceof o0) {
                    ((o0) item2).d = z10 ? 1 : 0;
                    mVar.f4047h.notifyDataSetChanged();
                }
            }
            View view = mVar.f4051l;
            if (view == null || !(view.getBackground() instanceof d0)) {
                return;
            }
            ((d0) mVar.f4051l.getBackground()).c(R.attr.state_hovered, z10, z10, true);
            return;
        }
        boolean zD = a1Var.d();
        o0 o0Var = null;
        if (zD) {
            int i11 = z10 ? 2 : 0;
            int i12 = mVar.K;
            if (i12 >= 0 && i12 < mVar.f4049j.size()) {
                o0Var = (o0) mVar.f4049j.get(mVar.K);
            }
            if (o0Var != null) {
                o0Var.d = i11;
                m0 m0Var = mVar.f4060u;
                if (m0Var != null) {
                    m0Var.notifyDataSetChanged();
                    return;
                }
                return;
            }
            return;
        }
        int i13 = mVar.K;
        if (i13 != -1) {
            if (i13 >= 0 && i13 < mVar.f4049j.size()) {
                o0Var = (o0) mVar.f4049j.get(mVar.K);
            }
            if (o0Var != null) {
                o0Var.d = z10 ? 1 : 0;
                m0 m0Var2 = mVar.f4059t;
                if (m0Var2 != null) {
                    m0Var2.notifyDataSetChanged();
                }
            }
        }
        if (mVar.f4051l == null || (cOUITouchRecyclerView = mVar.f4057r) == null || (sharedMaskDrawable = cOUITouchRecyclerView.getSharedMaskDrawable()) == null) {
            return;
        }
        sharedMaskDrawable.c(R.attr.state_hovered, z10, z10, true);
    }

    public static boolean g(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                return false;
            }
        }
        return true;
    }

    public static void q(View view, boolean z10) {
        if (view != null && (view instanceof d2.d)) {
            if (view.getBackground() instanceof s2.f) {
                ((s2.f) view.getBackground()).c(R.attr.state_hovered, z10, z10, true);
            }
            if (view.getBackground() instanceof s2.c) {
                ((s2.c) view.getBackground()).c(R.attr.state_hovered, z10, z10, true);
            }
        }
    }

    @Override // android.widget.PopupWindow
    public final void dismiss() {
        boolean z10;
        b bVar;
        b bVar2;
        a2.k kVar;
        COUIPopupMenuRootView cOUIPopupMenuRootView = this.f4063y;
        if (cOUIPopupMenuRootView != null && !cOUIPopupMenuRootView.isAttachedToWindow()) {
            i();
        }
        if (isTouchable()) {
            setTouchable(false);
            this.R = true;
            z10 = true;
        } else {
            z10 = false;
        }
        if (isFocusable()) {
            setFocusable(false);
            this.S = true;
            z10 = true;
        }
        if (z10) {
            update();
        }
        if (!isShowing() || this.O) {
            return;
        }
        o0 o0Var = null;
        if (cOUIPopupMenuRootView != null && (kVar = cOUIPopupMenuRootView.c) != null) {
            cOUIPopupMenuRootView.removeCallbacks(kVar);
            cOUIPopupMenuRootView.c = null;
        }
        if (this.T) {
            this.O = true;
            if (cOUIPopupMenuRootView != null) {
                a2.k kVar2 = cOUIPopupMenuRootView.c;
                if (kVar2 != null) {
                    cOUIPopupMenuRootView.removeCallbacks(kVar2);
                    cOUIPopupMenuRootView.c = null;
                }
                a2.k kVar3 = this.f4045f;
                cOUIPopupMenuRootView.c = kVar3;
                if (kVar3 != null) {
                    cOUIPopupMenuRootView.postDelayed(kVar3, 350L);
                }
            }
        } else {
            View view = this.f4050k;
            if (view != null && view.getRootView() != null) {
                this.f4050k.getRootView().removeOnLayoutChangeListener(this.f4042a);
            }
            if (this.x) {
                if (this.K != -1) {
                    e2.a.a("COUIPopupListWindow", "LastClickedMainMenuItemPosition = " + this.K);
                    int i9 = this.K;
                    if (i9 >= 0 && i9 < this.f4049j.size()) {
                        o0Var = (o0) this.f4049j.get(this.K);
                    }
                    if (o0Var != null) {
                        o0Var.d = 0;
                        m0 m0Var = this.f4059t;
                        if (m0Var != null) {
                            m0Var.notifyDataSetChanged();
                        }
                    }
                }
                p();
                if (cOUIPopupMenuRootView != null && (bVar = cOUIPopupMenuRootView.D) != null) {
                    bVar.s();
                }
            } else {
                if (this.K != -1 && this.f4047h != null) {
                    e2.a.a("COUIPopupListWindow", "LastClickedMainMenuItemPosition = " + this.K);
                    a0 a0Var = this.f4047h;
                    int i10 = this.K;
                    int[] iArr = a0.f3897z;
                    Object item = a0Var.getItem(i10 * 2);
                    if (item instanceof o0) {
                        ((o0) item).d = 0;
                    }
                }
                if (cOUIPopupMenuRootView != null && (bVar2 = cOUIPopupMenuRootView.D) != null) {
                    bVar2.s();
                }
            }
            q(this.f4050k, false);
        }
        PopupWindow.OnDismissListener onDismissListener = this.Q;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public final void f() {
        COUIPopupMenuRootView cOUIPopupMenuRootView = this.f4063y;
        if (cOUIPopupMenuRootView == null) {
            return;
        }
        if (!this.x) {
            cOUIPopupMenuRootView.setRegionBasedLongPressDetector(null);
            return;
        }
        if (!this.U) {
            cOUIPopupMenuRootView.setRegionBasedLongPressDetector(null);
            return;
        }
        f1 f1Var = new f1(cOUIPopupMenuRootView, new g(this));
        f1Var.f3988i = 650L;
        f1Var.f3986g = new androidx.core.view.h(this);
        f1Var.f3987h = new g(this);
        f1Var.f3985f = new g(this);
        cOUIPopupMenuRootView.setRegionBasedLongPressDetector(f1Var);
    }

    public final boolean h(View view, int i9) {
        ArrayList arrayList;
        o0 o0VarK = k(i9);
        if (o0VarK == null || !o0VarK.f4104j || (arrayList = o0VarK.f4106l) == null || arrayList.isEmpty() || !g(o0VarK.f4106l)) {
            return false;
        }
        if (this.f4053n.getParent() == null) {
            x(view, i9);
            return true;
        }
        int i10 = this.K;
        COUIPopupMenuRootView cOUIPopupMenuRootView = this.f4063y;
        if (i10 == i9) {
            cOUIPopupMenuRootView.d(true);
        } else {
            cOUIPopupMenuRootView.d(false);
            cOUIPopupMenuRootView.f3828b = new f(this, view, i9, 1);
        }
        return true;
    }

    public final void i() {
        a2.k kVar;
        b bVar;
        COUIPopupMenuRootView cOUIPopupMenuRootView = this.f4063y;
        if (super.isShowing()) {
            if (cOUIPopupMenuRootView != null && cOUIPopupMenuRootView.isAttachedToWindow() && (bVar = cOUIPopupMenuRootView.D) != null) {
                bVar.v();
            }
            this.f4064z.getClass();
            if (cOUIPopupMenuRootView != null && (kVar = cOUIPopupMenuRootView.c) != null) {
                cOUIPopupMenuRootView.removeCallbacks(kVar);
                cOUIPopupMenuRootView.c = null;
            }
            View view = this.f4050k;
            if (view != null && view.getRootView() != null) {
                this.f4050k.getRootView().removeOnLayoutChangeListener(this.f4042a);
            }
            if (this.x) {
                if (this.K != -1) {
                    e2.a.a("COUIPopupListWindow", "LastClickedMainMenuItemPosition = " + this.K);
                    int i9 = this.K;
                    o0 o0Var = (i9 < 0 || i9 >= this.f4049j.size()) ? null : (o0) this.f4049j.get(this.K);
                    if (o0Var != null) {
                        o0Var.d = 0;
                        m0 m0Var = this.f4059t;
                        if (m0Var != null) {
                            m0Var.notifyDataSetChanged();
                        }
                    }
                }
                p();
            } else if (this.K != -1 && this.f4047h != null) {
                e2.a.a("COUIPopupListWindow", "LastClickedMainMenuItemPosition = " + this.K);
                a0 a0Var = this.f4047h;
                int i10 = this.K;
                int[] iArr = a0.f3897z;
                Object item = a0Var.getItem(i10 * 2);
                if (item instanceof o0) {
                    ((o0) item).d = 0;
                }
            }
            this.f4051l = null;
            q(this.f4050k, false);
            this.O = false;
            this.C = 0;
            this.D = 0;
            super.dismiss();
            PopupWindow.OnDismissListener onDismissListener = this.Q;
            if (onDismissListener != null && !this.T) {
                onDismissListener.onDismiss();
            }
            this.T = false;
        }
    }

    @Override // android.widget.PopupWindow
    public final boolean isShowing() {
        return super.isShowing() && !this.O;
    }

    public final o0 j(int i9) {
        List listEmptyList;
        o0 o0VarK = k(this.K);
        if (o0VarK == null || (listEmptyList = o0VarK.f4106l) == null) {
            listEmptyList = Collections.emptyList();
        }
        if (i9 < 0 || i9 >= listEmptyList.size()) {
            return null;
        }
        return (o0) listEmptyList.get(i9);
    }

    public final o0 k(int i9) {
        List list = this.f4049j;
        if (list == null || i9 < 0 || i9 >= list.size()) {
            return null;
        }
        return (o0) this.f4049j.get(i9);
    }

    public final int l() {
        int i9 = this.G;
        if (i9 >= 0) {
            if (Y) {
                Log.i("COUIPopupListWindow", "Use custom menu width = " + i9);
            }
            return i9;
        }
        int iM = m();
        int i10 = this.H;
        if (i10 >= iM) {
            return i10;
        }
        Log.w("COUIPopupListWindow", "Illegal max width! Custom menu max width smaller than min width!");
        boolean z10 = this.x;
        boolean z11 = false;
        if (!z10 ? this.f4047h != null : this.f4059t != null) {
            Log.w("COUIPopupListWindow", "Get main menu max width fail! Adapter is NULL!");
            return 0;
        }
        if (z10) {
            List list = this.f4049j;
            if (list != null && !list.isEmpty()) {
                for (o0 o0Var : this.f4049j) {
                    if (o0Var != null && o0Var.a()) {
                        z11 = true;
                    }
                }
            }
        } else {
            a0 a0Var = this.f4047h;
            if (a0Var != null) {
                z11 = (a0Var.f3907r & 16) != 0;
                a0Var.getClass();
            }
        }
        Context context = this.f4046g;
        return z11 ? context.getResources().getDimensionPixelOffset(R$dimen.coui_popup_list_window_max_width) : context.getResources().getDimensionPixelOffset(R$dimen.coui_popup_list_window_max_width);
    }

    public final int m() {
        int i9 = this.G;
        if (i9 >= 0) {
            return i9;
        }
        boolean z10 = this.x;
        boolean z11 = false;
        if (!z10 ? this.f4047h != null : this.f4059t != null) {
            Log.w("COUIPopupListWindow", "Get main menu min width fail! Adapter is NULL!");
            return 0;
        }
        if (z10) {
            List list = this.f4049j;
            if (list != null && !list.isEmpty()) {
                for (o0 o0Var : this.f4049j) {
                    if (o0Var != null && o0Var.a()) {
                        z11 = true;
                    }
                }
            }
        } else {
            a0 a0Var = this.f4047h;
            if (a0Var != null) {
                z11 = (a0Var.f3907r & 16) != 0;
                a0Var.getClass();
            }
        }
        Context context = this.f4046g;
        return z11 ? context.getResources().getDimensionPixelOffset(R$dimen.coui_popup_list_window_width_with_icon) : context.getResources().getDimensionPixelOffset(R$dimen.coui_popup_list_window_min_width);
    }

    public final void n(a0 a0Var) {
        int i9;
        int i10;
        View view;
        int i11;
        boolean z10 = true;
        boolean z11 = a0Var == this.f4047h;
        a1 a1Var = this.f4064z;
        int iA0 = z11 ? a1Var.c.a0() : a1Var.b();
        ArrayList arrayList = new ArrayList();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(l(), Integer.MIN_VALUE);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        int count = a0Var.getCount();
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        View view2 = null;
        for (int i16 = 0; i16 < count; i16++) {
            if (a0.e(i16)) {
                int itemViewType = a0Var.getItemViewType(i16);
                ListView listView = this.f4056q;
                i9 = iMakeMeasureSpec2;
                if (itemViewType == 3) {
                    view = a0Var.getView(i16, null, listView);
                } else {
                    view2 = a0Var.getView(i16, view2, listView);
                    view = view2;
                }
                if (view != null) {
                    int iMakeMeasureSpec3 = (!(view.getLayoutParams() instanceof AbsListView.LayoutParams) || (i11 = ((AbsListView.LayoutParams) view.getLayoutParams()).height) == -2) ? i9 : View.MeasureSpec.makeMeasureSpec(i11, 1073741824);
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec3);
                    int measuredWidth = view.getMeasuredWidth();
                    int measuredHeight = view.getMeasuredHeight();
                    if (measuredWidth > i13) {
                        i13 = measuredWidth;
                    }
                    if (z10 && i12 + measuredHeight > iA0) {
                        i12 -= i15;
                        z10 = false;
                    }
                    if (z10) {
                        i12 += measuredHeight;
                    }
                    i14 += measuredHeight;
                    if (i16 == 0 || arrayList.isEmpty()) {
                        arrayList.add(Integer.valueOf(measuredHeight));
                    } else {
                        arrayList.add(Integer.valueOf(((Integer) arrayList.get(i16 - 1)).intValue() + measuredHeight));
                    }
                    iMakeMeasureSpec2 = iMakeMeasureSpec3;
                }
            } else {
                i9 = iMakeMeasureSpec2;
                HashSet hashSet = a0Var.f3911v;
                if (hashSet != null && hashSet.contains(Integer.valueOf((i16 + 1) / 2))) {
                    a0Var.f(i16);
                    i10 = a0Var.d;
                } else {
                    i10 = a0Var.c;
                }
                i15 = i10;
                if (z10) {
                    i12 += i15;
                }
                i14 += i15;
                if (i16 == 0 || arrayList.isEmpty()) {
                    arrayList.add(Integer.valueOf(i15));
                } else {
                    arrayList.add(Integer.valueOf(((Integer) arrayList.get(i16 - 1)).intValue() + i15));
                }
            }
            iMakeMeasureSpec2 = i9;
        }
        if (i12 != 0) {
            iA0 = i12;
        }
        if (z11) {
            this.C = Math.max(i13, m());
            this.D = iA0;
            ListView listView2 = this.f4054o;
            if (listView2 instanceof COUITouchListView) {
                COUITouchListView cOUITouchListView = (COUITouchListView) listView2;
                cOUITouchListView.f3852u = arrayList;
                cOUITouchListView.x = i14;
                return;
            }
            return;
        }
        this.E = this.C;
        this.F = iA0;
        ListView listView3 = this.f4055p;
        if (listView3 instanceof COUITouchListView) {
            COUITouchListView cOUITouchListView2 = (COUITouchListView) listView3;
            cOUITouchListView2.f3852u = arrayList;
            cOUITouchListView2.x = i14;
        }
    }

    public final void o(m0 m0Var, List list, boolean z10) {
        int i9;
        int i10;
        ListView listView;
        int iMax;
        if (m0Var == null || m0Var.getItemCount() == 0) {
            Log.w("COUIPopupListWindow", "measurePopupWindowForRecyclerView: adapter is null or empty");
            return;
        }
        if (list == null || list.isEmpty()) {
            Log.w("COUIPopupListWindow", "measurePopupWindowForRecyclerView: itemList is null or empty");
            return;
        }
        Context context = this.f4046g;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R$dimen.coui_popup_list_padding_vertical) * 2;
        a1 a1Var = this.f4064z;
        int iA0 = z10 ? a1Var.c.a0() : a1Var.b();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(l(), Integer.MIN_VALUE);
        int i11 = 0;
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        ListView listView2 = this.f4056q;
        COUITouchRecyclerView cOUITouchRecyclerView = z10 ? this.f4057r : this.f4058s;
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R$dimen.coui_popup_list_window_item_min_height);
        if (cOUITouchRecyclerView != null && (iMax = Math.max(1, ((Math.max(0, iA0 - dimensionPixelSize) + dimensionPixelSize2) - 1) / dimensionPixelSize2)) > 5) {
            k1 k1VarA = cOUITouchRecyclerView.getRecycledViewPool().a(1);
            k1VarA.f2147b = iMax;
            ArrayList arrayList = k1VarA.f2146a;
            while (arrayList.size() > iMax) {
                arrayList.remove(arrayList.size() - 1);
            }
        }
        int itemCount = m0Var.getItemCount();
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = dimensionPixelSize <= iA0;
        int i15 = dimensionPixelSize;
        while (i14 < itemCount) {
            int i16 = itemCount;
            int itemViewType = m0Var.getItemViewType(i14);
            if (itemViewType == 4 || itemViewType == 3) {
                i9 = iMakeMeasureSpec;
                i10 = iMakeMeasureSpec2;
                listView = listView2;
                cOUITouchRecyclerView = cOUITouchRecyclerView;
                if (z11 && !z12) {
                    if (z13 && dimensionPixelSize + i12 > iA0) {
                        z13 = false;
                    }
                    dimensionPixelSize += i12;
                    i15 += i12;
                    z12 = true;
                }
                int i17 = m0Var.f4073i;
                if (z13 && dimensionPixelSize + i17 > iA0) {
                    z13 = false;
                }
                dimensionPixelSize += i17;
                i15 += i17;
            } else {
                if (m0Var.e(i14) == null) {
                    listView = listView2;
                } else {
                    w1 w1VarCreateViewHolder = m0Var.createViewHolder(listView2, itemViewType);
                    m0Var.onBindViewHolder(w1VarCreateViewHolder, i14);
                    listView = listView2;
                    View view = w1VarCreateViewHolder.itemView;
                    if (view != null) {
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        i9 = iMakeMeasureSpec;
                        if (itemViewType != 4 && itemViewType != 3 && cOUITouchRecyclerView != null && w1VarCreateViewHolder.itemView != null) {
                            cOUITouchRecyclerView.getRecycledViewPool().b(w1VarCreateViewHolder);
                        }
                        int measuredWidth = view.getMeasuredWidth();
                        int measuredHeight = view.getMeasuredHeight();
                        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                        i10 = iMakeMeasureSpec2;
                        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                            measuredWidth += marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
                            measuredHeight += marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                        }
                        if (itemViewType == 0) {
                            i11 += measuredWidth;
                            if (measuredHeight > i12) {
                                i12 = measuredHeight;
                            }
                            z11 = true;
                        } else {
                            if (measuredWidth > i13) {
                                i13 = measuredWidth;
                            }
                            if (z11 && !z12) {
                                if (z13 && dimensionPixelSize + i12 > iA0) {
                                    z13 = false;
                                }
                                dimensionPixelSize += i12;
                                i15 += i12;
                                z12 = true;
                            }
                            if (z13 && dimensionPixelSize + measuredHeight > iA0) {
                                z13 = false;
                            }
                            if (z13) {
                                dimensionPixelSize += measuredHeight;
                            }
                            i15 += measuredHeight;
                        }
                    }
                }
                i9 = iMakeMeasureSpec;
                i10 = iMakeMeasureSpec2;
                cOUITouchRecyclerView = cOUITouchRecyclerView;
            }
            i14++;
            itemCount = i16;
            iMakeMeasureSpec2 = i10;
            cOUITouchRecyclerView = cOUITouchRecyclerView;
            listView2 = listView;
            iMakeMeasureSpec = i9;
        }
        if (z11 && !z12) {
            dimensionPixelSize += i12;
            i15 += i12;
        }
        if (dimensionPixelSize != 0) {
            iA0 = dimensionPixelSize;
        }
        int iMax2 = Math.max(i11, i13);
        int iM = m();
        int iL = l();
        int iMax3 = Math.max(iMax2, iM);
        if (iL > 0 && iL >= iM) {
            iMax3 = Math.min(iMax3, iL);
        }
        if (z10) {
            this.C = iMax3;
            this.D = iA0;
            return;
        }
        this.E = this.C;
        this.F = iA0;
        COUITouchRecyclerView cOUITouchRecyclerView2 = this.f4058s;
        if (cOUITouchRecyclerView2 != null) {
            if (i15 <= iA0) {
                cOUITouchRecyclerView2.setOverScrollMode(2);
            } else {
                cOUITouchRecyclerView2.setOverScrollMode(0);
            }
        }
    }

    public final void p() {
        COUITouchRecyclerView cOUITouchRecyclerView;
        s2.a aVar;
        if (!this.x || (cOUITouchRecyclerView = this.f4057r) == null || (aVar = cOUITouchRecyclerView.f3869u) == null) {
            return;
        }
        aVar.c(R.attr.state_hovered, false, false, false);
        cOUITouchRecyclerView.f3869u.c(1, false, false, false);
    }

    public final void r(List list) {
        if (list == null || list.isEmpty() || !g(list)) {
            Log.e("COUIPopupListWindow", "Error! Item list must not be empty or null!");
            return;
        }
        this.f4049j = list;
        boolean z10 = this.x;
        Context context = this.f4046g;
        if (z10) {
            if (this.f4059t == null) {
                this.f4059t = new m0(context);
            }
            t(this.f4049j, this.f4059t);
        } else {
            if (this.f4047h == null) {
                this.f4047h = new a0(context);
            }
            s(this.f4049j, this.f4047h);
        }
    }

    public final void s(List list, a0 a0Var) {
        HashSet hashSet;
        if (list.size() >= 3) {
            hashSet = new HashSet();
            int i9 = ((o0) list.get(0)).f4098b;
            for (int i10 = 1; i10 < list.size(); i10++) {
                int i11 = ((o0) list.get(i10)).f4098b;
                if (i11 != i9) {
                    hashSet.add(Integer.valueOf(i10));
                    i9 = i11;
                }
            }
        } else {
            hashSet = null;
        }
        if (hashSet != null) {
            a0Var.f3911v = hashSet;
        }
        a0Var.getClass();
        a0Var.f3908s = this.N;
        a0Var.f3910u = list;
        if (list == null) {
            return;
        }
        o0 o0Var = (o0) list.get(0);
        a0Var.f3909t = (o0Var == null || o0Var.d == 0) ? false : true;
        a0Var.f3907r = 0;
        for (o0 o0Var2 : a0Var.f3910u) {
            if (o0Var2 != null) {
                if (o0Var2.f4101g != null) {
                    a0Var.f3907r |= 1;
                }
                if (!TextUtils.isEmpty(null)) {
                    a0Var.f3907r |= 2;
                }
                if (o0Var2.c != -1) {
                    a0Var.f3907r |= 4;
                }
                if (o0Var2.a()) {
                    a0Var.f3907r |= 16;
                }
            }
        }
    }

    @Override // android.widget.PopupWindow
    public final void setOnDismissListener(PopupWindow.OnDismissListener onDismissListener) {
        this.Q = onDismissListener;
    }

    @Override // android.widget.PopupWindow
    public final void showAsDropDown(View view, int i9, int i10, int i11) {
    }

    public final void t(List list, m0 m0Var) {
        HashSet hashSet;
        o0 o0Var;
        int iMax = 3;
        if (list.size() >= 3) {
            hashSet = new HashSet();
            int i9 = ((o0) list.get(0)).f4098b;
            for (int i10 = 1; i10 < list.size(); i10++) {
                int i11 = ((o0) list.get(i10)).f4098b;
                if (i11 != i9) {
                    hashSet.add(Integer.valueOf(i10));
                    i9 = i11;
                }
            }
        } else {
            hashSet = null;
        }
        if (hashSet != null) {
            m0Var.f4087w = hashSet;
        }
        m0Var.getClass();
        m0Var.f4082r = this.N;
        ArrayList<o0> arrayList = new ArrayList(list);
        for (o0 o0Var2 : arrayList) {
        }
        m0Var.c = arrayList;
        m0Var.f4081q = false;
        m0Var.f4086v = 0;
        for (int i12 = 0; i12 < m0Var.c.size(); i12++) {
            o0 o0Var3 = (o0) m0Var.c.get(i12);
            if (o0Var3 == null) {
                Log.w("MixedPopupListAdapter", "setItemList: index=" + i12 + ", item is null");
            } else {
                if (o0Var3.f4101g != null) {
                    m0Var.f4086v |= 1;
                }
                if (!TextUtils.isEmpty(null)) {
                    m0Var.f4086v |= 2;
                }
                if (o0Var3.c != -1) {
                    m0Var.f4086v |= 4;
                }
                if (o0Var3.a()) {
                    m0Var.f4086v |= 16;
                }
            }
        }
        m0Var.notifyDataSetChanged();
        m0 m0Var2 = this.f4059t;
        if (m0Var == m0Var2) {
            m0Var.d = new e(this, 1);
        } else {
            m0Var.d = new e(this, 0);
        }
        boolean z10 = m0Var == m0Var2;
        int itemCount = m0Var.getItemCount();
        ArrayList arrayList2 = m0Var.c;
        int i13 = 0;
        boolean z11 = false;
        for (int i14 = 0; i14 < itemCount; i14++) {
            if (m0Var.getItemViewType(i14) == 0) {
                i13++;
                int iD = m0Var.d(i14);
                if (arrayList2 != null && iD >= 0 && iD < arrayList2.size() && (o0Var = (o0) arrayList2.get(iD)) != null && !TextUtils.isEmpty(o0Var.f4102h)) {
                    z11 = true;
                }
            }
        }
        if (i13 <= 0) {
            iMax = 1;
        } else if (!z11) {
            iMax = Math.max(3, Math.min(5, i13));
        }
        if (Y) {
            Log.d("COUIPopupListWindow", "createAutoConfiguredPopupMenuGridLayoutManager: horizontalItemCount=" + i13 + ", hasText=" + z11 + ", spanCount=" + iMax);
        }
        l lVar = new l(iMax);
        k kVar = new k(itemCount, iMax, m0Var);
        kVar.f2078a = true;
        lVar.K = kVar;
        if (z10) {
            this.f4061v = lVar;
            this.x = true;
            COUITouchRecyclerView cOUITouchRecyclerView = this.f4057r;
            if (cOUITouchRecyclerView != null) {
                cOUITouchRecyclerView.setLayoutManager(lVar);
                return;
            } else {
                Log.w("COUIPopupListWindow", "configureGridLayoutManager: mMainRecyclerView is null");
                return;
            }
        }
        this.f4062w = lVar;
        this.x = true;
        COUITouchRecyclerView cOUITouchRecyclerView2 = this.f4058s;
        if (cOUITouchRecyclerView2 != null) {
            cOUITouchRecyclerView2.setLayoutManager(lVar);
        } else {
            Log.w("COUIPopupListWindow", "configureGridLayoutManager: mSubRecyclerView is null");
        }
    }

    public final void u(AdapterView.OnItemClickListener onItemClickListener) {
        m0 m0Var;
        if (onItemClickListener == null) {
            e2.a.f("COUIPopupListWindow", "set main menu item click listener = null. caller = " + Log.getStackTraceString(new Throwable()));
        }
        this.A = onItemClickListener;
        if (!this.x || (m0Var = this.f4059t) == null) {
            return;
        }
        m0Var.d = new e(this, 1);
        f();
    }

    /* JADX WARN: Code duplicated, block: B:159:0x03da  */
    /* JADX WARN: Code duplicated, block: B:172:0x0480  */
    /* JADX WARN: Code duplicated, block: B:176:0x048b  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void v(View view, int i9, int i10) {
        int iHeight;
        boolean z10;
        m mVar;
        m0 m0Var;
        int i11;
        Context context = this.f4046g;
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
        boolean z11 = this.x;
        if (z11) {
            if (this.f4059t == null) {
                Log.e("COUIPopupListWindow", "The MainMenuRecyclerAdapter is null");
                return;
            }
        } else if (this.f4047h == null) {
            Log.e("COUIPopupListWindow", "The MainMenuAdapter is null");
            return;
        }
        if (z11) {
            p();
        }
        boolean z12 = this.O && this.f4050k == view;
        this.f4050k = view;
        int i12 = this.C;
        if (i12 != 0 && (i11 = this.D) != 0) {
            if (this.x) {
                m0 m0Var2 = this.f4059t;
                if (m0Var2 != null) {
                    o(m0Var2, this.f4049j, true);
                } else {
                    Log.w("COUIPopupListWindow", "measurePopupWindow: main RecyclerView adapter is null");
                }
            } else {
                n(this.f4047h);
            }
            z12 &= i12 == this.C && i11 == this.D;
        }
        boolean z13 = z12 & (this.P || (this.I == i9 && this.J == i10)) & (!this.T);
        COUIPopupMenuRootView cOUIPopupMenuRootView = this.f4063y;
        a1 a1Var = this.f4064z;
        if (z13) {
            if (this.x) {
                m0 m0Var3 = this.f4059t;
                if (m0Var3 != null) {
                    m0Var3.notifyDataSetChanged();
                }
                m0 m0Var4 = this.f4060u;
                if (m0Var4 != null) {
                    m0Var4.notifyDataSetChanged();
                }
            } else {
                a0 a0Var = this.f4047h;
                if (a0Var != null) {
                    a0Var.notifyDataSetChanged();
                }
                a0 a0Var2 = this.f4048i;
                if (a0Var2 != null) {
                    a0Var2.notifyDataSetChanged();
                }
            }
            int i13 = this.C;
            int i14 = this.D;
            cOUIPopupMenuRootView.f3843z = i13;
            cOUIPopupMenuRootView.A = i14;
            this.f4064z.e(i13, i14);
            if (!this.x) {
                a1 a1Var2 = this.f4064z;
                int i15 = a1Var2.A;
                int i16 = a1Var2.B;
                if (i15 != this.C || i16 != this.D) {
                    this.C = i15;
                    this.D = i16;
                    COUIPopupMenuRootView cOUIPopupMenuRootView2 = this.f4063y;
                    cOUIPopupMenuRootView2.f3843z = i15;
                    cOUIPopupMenuRootView2.A = i16;
                }
            }
            setWidth(a1Var.f3915b.width());
            setHeight(a1Var.f3915b.height());
            b bVar = cOUIPopupMenuRootView.D;
            if (bVar != null) {
                bVar.r();
                if (cOUIPopupMenuRootView.f3842y != null) {
                    cOUIPopupMenuRootView.d(true);
                }
            }
            mVar = this;
        } else {
            if (super.isShowing()) {
                i();
            }
            this.I = i9;
            this.J = i10;
            if (this.x) {
                this.K = -1;
                COUITouchRecyclerView cOUITouchRecyclerView = this.f4057r;
                if (cOUITouchRecyclerView == null || this.f4059t == null) {
                    Log.w("COUIPopupListWindow", "configMainRecyclerView: mMainRecyclerView or mMainRecyclerAdapter is null");
                } else {
                    int dimensionPixelSize = this.f4046g.getResources().getDimensionPixelSize(R$dimen.coui_popup_list_padding_vertical);
                    cOUITouchRecyclerView.setPadding(cOUITouchRecyclerView.getPaddingLeft(), dimensionPixelSize, cOUITouchRecyclerView.getPaddingRight(), dimensionPixelSize);
                    cOUITouchRecyclerView.setClipToPadding(false);
                    l lVar = this.f4061v;
                    if (lVar != null) {
                        this.f4057r.setLayoutManager(lVar);
                    } else {
                        Log.w("COUIPopupListWindow", "configMainRecyclerView: mMainGridLayoutManager is null!");
                    }
                    if (this.A != null && (m0Var = this.f4059t) != null) {
                        m0Var.d = new e(this, 1);
                    }
                    this.f4057r.setAdapter(this.f4059t);
                    f();
                }
            } else {
                this.K = -1;
                this.f4054o.setAdapter((ListAdapter) this.f4047h);
                if (this.A != null) {
                    this.f4054o.setOnItemClickListener(this.f4043b);
                }
                this.f4054o.setOnItemLongClickListener(this.d);
            }
            a1Var.getClass();
            View rootView = view.getRootView();
            int[] iArr = a1Var.f3921j;
            rootView.getLocationOnScreen(iArr);
            Rect rect = a1Var.f3915b;
            rootView.getGlobalVisibleRect(rect);
            Rect rect2 = a1Var.f3916e;
            rootView.getWindowVisibleDisplayFrame(rect2);
            boolean z14 = a1.R;
            boolean z15 = a1Var.L;
            if (z14) {
                StringBuilder sb2 = new StringBuilder("limited window = ");
                sb2.append(rootView);
                sb2.append(" anchor = ");
                sb2.append(view);
                sb2.append(" window location = (");
                sb2.append(iArr[0]);
                sb2.append(", ");
                sb2.append(iArr[1]);
                sb2.append(") anchor location = (");
                int[] iArr2 = a1Var.f3922k;
                sb2.append(iArr2[0]);
                sb2.append(", ");
                androidx.view.e.A(sb2, iArr2[1], ") final offset = (", i9, ", ");
                sb2.append(i10);
                sb2.append(") use window barrier = ");
                sb2.append(z15);
                sb2.append(" center align = false mApplicationWindow [left ");
                sb2.append(rect.left);
                sb2.append(" top ");
                sb2.append(rect.top);
                sb2.append(" right ");
                sb2.append(rect.right);
                sb2.append(" bottom ");
                sb2.append(rect.bottom);
                sb2.append("]");
                Log.d("PopupMenuLocateHelper", sb2.toString());
            }
            Rect rect3 = a1Var.f3917f;
            view.getGlobalVisibleRect(rect3);
            int[] iArr3 = a1Var.f3923l;
            view.getLocationInWindow(iArr3);
            rect3.offset(iArr3[0] - rect3.left, iArr3[1] - rect3.top);
            int iWidth = rect3.left;
            int i17 = rect3.top;
            if (view.getWidth() != 0 && view.getScaleX() != 0.0f) {
                float pivotX = view.getPivotX() / view.getWidth();
                iWidth = (int) (((rect3.width() * pivotX) + rect3.left) - ((rect3.width() * pivotX) / view.getScaleX()));
            }
            if (view.getHeight() == 0 || view.getScaleY() == 0.0f) {
                iHeight = i17;
            } else {
                float pivotY = view.getPivotY() / view.getHeight();
                iHeight = (int) (((rect3.height() * pivotY) + rect3.top) - ((rect3.height() * pivotY) / view.getScaleY()));
            }
            rect3.set(iWidth, iHeight, view.getWidth() + iWidth, view.getHeight() + iHeight);
            if (z14) {
                Log.d("PopupMenuLocateHelper", "bounds with scale transform = " + rect3 + ",mAnchorLocationInWindow:" + Arrays.toString(iArr3) + " origin width = " + view.getWidth() + " origin height = " + view.getHeight() + " offset x = " + iWidth + " offset y = " + iHeight + " bounds = " + rect3);
            }
            if (i9 != Integer.MIN_VALUE && i10 != Integer.MIN_VALUE) {
                int i18 = rect3.left + i9;
                int i19 = rect3.top + i10;
                rect3.set(i18, i19, i18, i19);
            }
            rect2.offset(-iArr[0], -iArr[1]);
            rect2.bottom = Math.min(rect2.bottom, rect.bottom);
            ResponsiveUIModel responsiveUIModel = a1Var.E;
            if (responsiveUIModel == null) {
                ResponsiveUIModel responsiveUIModel2 = new ResponsiveUIModel(view.getContext(), Math.abs(rect.width()), Math.abs(rect.height()));
                a1Var.E = responsiveUIModel2;
                responsiveUIModel2.chooseMargin(MarginType.MARGIN_SMALL);
            } else {
                responsiveUIModel.rebuild(Math.abs(rect.width()), Math.abs(rect.height()));
            }
            if (!view.getRootView().isAttachedToWindow()) {
                Log.d("PopupMenuLocateHelper", "Detected an unattached anchor, could be a dummy anchor");
                a1Var.M = true;
            }
            if (view.getRootWindowInsets() != null) {
                a1Var.P = view.getRootWindowInsets().getDisplayCutout();
            }
            boolean z16 = a1Var.c(view) > 0;
            a1Var.N = z16;
            if (z16) {
                z10 = false;
            } else {
                int i20 = b3.d.g(view.getContext()).x;
                Context context2 = view.getContext();
                DisplayMetrics displayMetrics = new DisplayMetrics();
                ((WindowManager) context2.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
                if (i20 > displayMetrics.widthPixels) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            }
            a1Var.O = z10;
            if (z14) {
                Log.d("PopupMenuLocateHelper", "ignore left cutout mIgnoreLeftCutoutBarrier = " + a1Var.N + " mIgnoreRightCutoutBarrier = " + a1Var.O + " getWindowLeft() = " + a1Var.c(view) + " displayCutout = " + a1Var.P);
            }
            StringBuilder sb3 = new StringBuilder();
            aa.g gVar = a1Var.d;
            gVar.c = sb3;
            s0 s0Var = a1Var.c;
            s0Var.f4112h.setEmpty();
            s0Var.f4113i.setEmpty();
            s0Var.f4114j.setEmpty();
            s0Var.f4116l.setEmpty();
            s0Var.f4117m.setEmpty();
            s0Var.f4119o.setEmpty();
            s0Var.f4120p.setEmpty();
            s0Var.f4115k.setEmpty();
            s0Var.f4118n.setEmpty();
            gVar.e(a1Var.f3924m, s0Var);
            if (!a1Var.M && z15) {
                gVar.e(a1Var.f3925n, s0Var);
                gVar.e(a1Var.f3927p, s0Var);
                gVar.e(a1Var.f3926o, s0Var);
                gVar.e(a1Var.f3928q, s0Var);
                gVar.e(a1Var.f3929r, s0Var);
            }
            if (view instanceof p0) {
                p0 p0Var = (p0) view;
                if (p0Var.getType() == 1) {
                    gVar.e(p0Var, s0Var);
                } else if (i9 != Integer.MIN_VALUE || i10 == Integer.MIN_VALUE) {
                    gVar.e(a1Var.f3931t, s0Var);
                } else {
                    gVar.e(a1Var.f3930s, s0Var);
                }
            } else if (i9 != Integer.MIN_VALUE) {
                gVar.e(a1Var.f3931t, s0Var);
            } else {
                gVar.e(a1Var.f3931t, s0Var);
            }
            a1Var.a(view.getRootView());
            cOUIPopupMenuRootView.setDomain(s0Var);
            mVar = this;
            RoundFrameLayout roundFrameLayout = mVar.f4052m;
            RoundFrameLayout roundFrameLayout2 = cOUIPopupMenuRootView.x;
            if (roundFrameLayout2 != null) {
                cOUIPopupMenuRootView.removeView(roundFrameLayout2);
            }
            if (cOUIPopupMenuRootView.f3842y != null) {
                cOUIPopupMenuRootView.d(false);
            }
            cOUIPopupMenuRootView.x = roundFrameLayout;
            cOUIPopupMenuRootView.addView(roundFrameLayout, new ViewGroup.LayoutParams(-2, -2));
            COUIPopupMenuRootView.b(cOUIPopupMenuRootView.x, true);
            cOUIPopupMenuRootView.D.m(roundFrameLayout);
            b bVar2 = cOUIPopupMenuRootView.D;
            bVar2.f3949o = cOUIPopupMenuRootView;
            com.coui.appcompat.anim.ability.b bVar3 = bVar2.f3937a;
            if (bVar3 != null) {
                RoundFrameLayout roundFrameLayout3 = bVar2.f3950p;
                com.coui.appcompat.anim.ability.p pVar = bVar3.B;
                pVar.c = roundFrameLayout3;
                pVar.d = cOUIPopupMenuRootView;
            }
            bVar2.f3948n = cOUIPopupMenuRootView.f3841w;
            bVar2.l(cOUIPopupMenuRootView.f3843z, cOUIPopupMenuRootView.A);
            if (mVar.C == 0 || mVar.D == 0) {
                if (mVar.x) {
                    m0 m0Var5 = mVar.f4059t;
                    if (m0Var5 != null) {
                        mVar.o(m0Var5, mVar.f4049j, true);
                    } else {
                        Log.w("COUIPopupListWindow", "measurePopupWindow: main RecyclerView adapter is null");
                    }
                } else {
                    mVar.n(mVar.f4047h);
                }
            }
            int i21 = mVar.C;
            int i22 = mVar.D;
            cOUIPopupMenuRootView.f3843z = i21;
            cOUIPopupMenuRootView.A = i22;
            mVar.f4064z.e(i21, i22);
            if (!mVar.x) {
                a1 a1Var3 = mVar.f4064z;
                int i23 = a1Var3.A;
                int i24 = a1Var3.B;
                if (i23 != mVar.C || i24 != mVar.D) {
                    mVar.C = i23;
                    mVar.D = i24;
                    COUIPopupMenuRootView cOUIPopupMenuRootView3 = mVar.f4063y;
                    cOUIPopupMenuRootView3.f3843z = i23;
                    cOUIPopupMenuRootView3.A = i24;
                }
            }
            mVar.setWidth(rect.width());
            mVar.setHeight(rect.height());
            mVar.showAtLocation(view.getRootView(), 0, 0, 0);
        }
        view.getRootView().addOnLayoutChangeListener(mVar.f4042a);
        q(view, true);
    }

    public final void w() {
        super.dismiss();
    }

    /* JADX WARN: Code duplicated, block: B:111:0x0298  */
    public final void x(View view, int i9) {
        o0 o0Var;
        ArrayList arrayList;
        RoundFrameLayout roundFrameLayout;
        ArrayList arrayList2;
        o0 o0Var2;
        int i10 = 0;
        RoundFrameLayout roundFrameLayout2 = this.f4053n;
        Context context = this.f4046g;
        COUITouchRecyclerView cOUITouchRecyclerView = this.f4057r;
        ListView listView = this.f4055p;
        COUITouchRecyclerView cOUITouchRecyclerView2 = this.f4058s;
        int i11 = 1;
        if (this.x && cOUITouchRecyclerView != null) {
            this.L = cOUITouchRecyclerView.getSharedMaskPressProgress();
            cOUITouchRecyclerView.y(true);
        } else if (view == null || !(view.getBackground() instanceof d0)) {
            this.L = 0.0f;
        } else {
            d0 d0Var = (d0) view.getBackground();
            this.L = d0Var.f12922e.f12962e / 10000.0f;
            d0Var.e();
        }
        this.K = i9;
        if (this.f4049j.isEmpty() || this.f4049j.size() <= i9 || (o0Var = (o0) this.f4049j.get(i9)) == null || !o0Var.f4104j || (arrayList = o0Var.f4106l) == null || arrayList.isEmpty() || !g(o0Var.f4106l)) {
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        a1 a1Var = this.f4064z;
        if (a1Var.d()) {
            arrayList3.add(o0Var);
        }
        s0 s0Var = a1Var.c;
        s0Var.getClass();
        arrayList3.addAll(o0Var.f4106l);
        if (view == null) {
            Log.w("COUIPopupListWindow", "triggerShowSubMenu: view is null (ListView path)");
            return;
        }
        if (this.x) {
            if (this.f4060u == null) {
                this.f4060u = new m0(context);
            }
            t(arrayList3, this.f4060u);
        } else {
            if (this.f4048i == null) {
                this.f4048i = new a0(context);
            }
            s(arrayList3, this.f4048i);
            if (view.getBackground() instanceof d0) {
                this.f4048i.f3913y = (d0) view.getBackground();
            }
        }
        this.f4051l = view;
        ViewParent parent = roundFrameLayout2.getParent();
        COUIPopupMenuRootView cOUIPopupMenuRootView = this.f4063y;
        if (parent != null && i9 == this.K) {
            cOUIPopupMenuRootView.D.t();
            return;
        }
        if (this.x) {
            if (cOUITouchRecyclerView2 != null && this.f4060u != null) {
                int dimensionPixelSize = context.getResources().getDimensionPixelSize(R$dimen.coui_popup_list_padding_vertical);
                cOUITouchRecyclerView2.setPadding(cOUITouchRecyclerView2.getPaddingLeft(), dimensionPixelSize, cOUITouchRecyclerView2.getPaddingRight(), dimensionPixelSize);
                cOUITouchRecyclerView2.setClipToPadding(false);
                cOUITouchRecyclerView2.setAdapter(this.f4060u);
                l lVar = this.f4062w;
                if (lVar != null) {
                    cOUITouchRecyclerView2.setLayoutManager(lVar);
                }
                if (cOUITouchRecyclerView2 != null) {
                    float f3 = this.L;
                    if (f3 > 0.0f) {
                        com.coui.appcompat.anim.ability.i iVar = new com.coui.appcompat.anim.ability.i(cOUITouchRecyclerView2, f3, i11);
                        if (cOUITouchRecyclerView2.f3869u != null) {
                            cOUITouchRecyclerView2.R = 0;
                            cOUITouchRecyclerView2.S = iVar;
                            if (cOUITouchRecyclerView2.Q == null) {
                                cOUITouchRecyclerView2.Q = new v(cOUITouchRecyclerView2, i10);
                                cOUITouchRecyclerView2.getViewTreeObserver().addOnPreDrawListener(cOUITouchRecyclerView2.Q);
                            }
                        } else {
                            iVar.run();
                        }
                        if (Y) {
                            Log.d("COUIPopupListWindow", "configSubRecyclerView: bounds via pre-draw, then handoff animate " + f3 + " -> 0f");
                        }
                    }
                }
                this.L = 0.0f;
            }
            if (this.f4060u != null) {
                int i12 = this.K;
                if (i12 < 0 || i12 >= this.f4049j.size() || (o0Var2 = (o0) this.f4049j.get(this.K)) == null || o0Var2.f4106l == null) {
                    arrayList2 = null;
                } else {
                    arrayList2 = new ArrayList();
                    if (a1Var.d()) {
                        arrayList2.add(o0Var2);
                    }
                    arrayList2.addAll(o0Var2.f4106l);
                }
                if (arrayList2 == null || arrayList2.isEmpty()) {
                    Log.w("COUIPopupListWindow", "showSub: Sub menu item list is null or empty, using default measurement");
                    this.E = this.C;
                    this.F = a1Var.b();
                } else {
                    o(this.f4060u, arrayList2, false);
                }
            } else {
                Log.w("COUIPopupListWindow", "showSub: Sub menu RecyclerView adapter is null, using default measurement");
                this.E = this.C;
                this.F = a1Var.b();
            }
        } else {
            listView.setAdapter((ListAdapter) this.f4048i);
            listView.setOnItemClickListener(this.c);
            listView.setOnItemLongClickListener(this.f4044e);
            n(this.f4048i);
        }
        int i13 = this.E;
        int i14 = this.F;
        cOUIPopupMenuRootView.B = i13;
        cOUIPopupMenuRootView.C = i14;
        RoundFrameLayout roundFrameLayout3 = this.f4052m;
        WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
        boolean z10 = androidx.core.view.f0.d(view) == 1;
        a1Var.Q = roundFrameLayout3;
        a1Var.K = z10;
        boolean zD = a1Var.d();
        s0Var.f4121q = view;
        View view2 = a1Var.Q;
        Rect rect = a1Var.f3919h;
        if (view2 != null) {
            View view3 = view;
            int left = 0;
            int top = 0;
            while (view3 != a1Var.Q) {
                left += view3.getLeft();
                top += view3.getTop();
                if (!(view3.getParent() instanceof View)) {
                    break;
                }
                view3 = (View) view3.getParent();
                left -= view3.getScrollX();
                top -= view3.getScrollY();
            }
            if (view3 == a1Var.Q) {
                Rect rect2 = s0Var.f4114j;
                int i15 = rect2.left + left;
                roundFrameLayout = roundFrameLayout2;
                rect.set(i15, rect2.top + top, view.getWidth() + i15, view.getHeight() + rect2.top + top);
                if (a1.R) {
                    Rect rect3 = new Rect();
                    view.getGlobalVisibleRect(rect3);
                    StringBuilder sb2 = new StringBuilder("setSubmenuAnchor: pure layout bounds=");
                    sb2.append(rect);
                    sb2.append(", transformed bounds=");
                    sb2.append(rect3);
                    sb2.append(", relativeLeft=");
                    androidx.view.e.A(sb2, left, ", relativeTop=", top, ", mainMenu=");
                    sb2.append(rect2);
                    sb2.append(", mainMenuTY=");
                    sb2.append(a1Var.Q.getTranslationY());
                    sb2.append(", mainMenuSY=");
                    sb2.append(a1Var.Q.getScaleY());
                    Log.d("PopupMenuLocateHelper", sb2.toString());
                }
            } else {
                roundFrameLayout = roundFrameLayout2;
                view.getGlobalVisibleRect(rect);
            }
        } else {
            roundFrameLayout = roundFrameLayout2;
            view.getGlobalVisibleRect(rect);
        }
        Rect rect4 = a1Var.f3918g;
        a1Var.C = Math.min(i13, Math.abs(rect4.width()));
        a1Var.D = Math.min(i14, Math.abs(rect4.height()) - (zD ? a1Var.H : 0));
        w0 w0Var = a1Var.f3932u;
        aa.g gVar = a1Var.d;
        gVar.e(w0Var, s0Var);
        gVar.e(a1Var.f3935y, s0Var);
        gVar.e(a1Var.f3936z, s0Var);
        s0Var.X();
        if (!this.x) {
            int i16 = a1Var.C;
            int i17 = a1Var.D;
            if (i16 != this.E || i17 != this.F) {
                this.E = i16;
                this.F = i17;
                cOUIPopupMenuRootView.B = i16;
                cOUIPopupMenuRootView.C = i17;
            }
        }
        RoundFrameLayout roundFrameLayout4 = cOUIPopupMenuRootView.f3842y;
        if (roundFrameLayout4 != null) {
            cOUIPopupMenuRootView.removeView(roundFrameLayout4);
        }
        RoundFrameLayout roundFrameLayout5 = roundFrameLayout;
        cOUIPopupMenuRootView.f3842y = roundFrameLayout5;
        roundFrameLayout5.setTranslationZ(1.0f);
        cOUIPopupMenuRootView.addView(cOUIPopupMenuRootView.f3842y, new ViewGroup.LayoutParams(-2, -2));
        COUIPopupMenuRootView.b(cOUIPopupMenuRootView.f3842y, true);
        cOUIPopupMenuRootView.D.p(roundFrameLayout5);
        cOUIPopupMenuRootView.D.t();
        cOUIPopupMenuRootView.D.o(cOUIPopupMenuRootView.B, cOUIPopupMenuRootView.C);
    }
}
