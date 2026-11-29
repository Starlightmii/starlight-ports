package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Handler;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.oplus.systemui.plugins.R;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class T5 extends AbstractC0319kg implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public boolean A;
    public final Context c;
    public final int d;
    public final int e;
    public final boolean f;
    public final Handler g;
    public View o;
    public View p;
    public int q;
    public boolean r;
    public boolean s;
    public int t;
    public int u;
    public boolean w;
    public InterfaceC0570tg x;
    public ViewTreeObserver y;
    public C0347lg z;
    public final ArrayList h = new ArrayList();
    public final ArrayList i = new ArrayList();
    public final D1 j = new D1(2, this);
    public final F3 k = new F3(1, this);
    public final C0248i0 l = new C0248i0(4, this);
    public int m = 0;
    public int n = 0;
    public boolean v = false;

    public T5(Context context, View view, int i, boolean z) {
        this.c = context;
        this.o = view;
        this.e = i;
        this.f = z;
        WeakHashMap weakHashMap = Yp.a;
        this.q = view.getLayoutDirection() == 1 ? 0 : 1;
        Resources resources = context.getResources();
        this.d = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.g = new Handler();
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0598ug
    public final void a(MenuC0069bg menuC0069bg, boolean z) {
        ArrayList arrayList = this.i;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (menuC0069bg == ((S5) arrayList.get(i)).b) {
                break;
            } else {
                i++;
            }
        }
        if (i < 0) {
            return;
        }
        int i2 = i + 1;
        if (i2 < arrayList.size()) {
            ((S5) arrayList.get(i2)).b.c(false);
        }
        S5 s5 = (S5) arrayList.remove(i);
        s5.b.r(this);
        boolean z2 = this.A;
        C0542sg c0542sg = s5.a;
        if (z2) {
            AbstractC0431og.b(c0542sg.z, null);
            c0542sg.z.setAnimationStyle(0);
        }
        c0542sg.dismiss();
        int size2 = arrayList.size();
        if (size2 > 0) {
            this.q = ((S5) arrayList.get(size2 - 1)).c;
        } else {
            View view = this.o;
            WeakHashMap weakHashMap = Yp.a;
            this.q = view.getLayoutDirection() == 1 ? 0 : 1;
        }
        if (size2 != 0) {
            if (z) {
                ((S5) arrayList.get(0)).b.c(false);
                return;
            }
            return;
        }
        dismiss();
        InterfaceC0570tg interfaceC0570tg = this.x;
        if (interfaceC0570tg != null) {
            interfaceC0570tg.a(menuC0069bg, true);
        }
        ViewTreeObserver viewTreeObserver = this.y;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.y.removeGlobalOnLayoutListener(this.j);
            }
            this.y = null;
        }
        this.p.removeOnAttachStateChangeListener(this.k);
        this.z.onDismiss();
    }

    @Override // com.oplus.systemui.plugins.r8.Wl
    public final boolean b() {
        ArrayList arrayList = this.i;
        return arrayList.size() > 0 && ((S5) arrayList.get(0)).a.z.isShowing();
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0598ug
    public final void c() {
        ArrayList arrayList = this.i;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ListAdapter adapter = ((S5) obj).a.d.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((Yf) adapter).notifyDataSetChanged();
        }
    }

    @Override // com.oplus.systemui.plugins.r8.Wl
    public final void d() {
        if (b()) {
            return;
        }
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            v((MenuC0069bg) obj);
        }
        arrayList.clear();
        View view = this.o;
        this.p = view;
        if (view != null) {
            boolean z = this.y == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.y = viewTreeObserver;
            if (z) {
                viewTreeObserver.addOnGlobalLayoutListener(this.j);
            }
            this.p.addOnAttachStateChangeListener(this.k);
        }
    }

    @Override // com.oplus.systemui.plugins.r8.Wl
    public final void dismiss() {
        ArrayList arrayList = this.i;
        int size = arrayList.size();
        if (size > 0) {
            S5[] s5Arr = (S5[]) arrayList.toArray(new S5[size]);
            for (int i = size - 1; i >= 0; i--) {
                S5 s5 = s5Arr[i];
                if (s5.a.z.isShowing()) {
                    s5.a.dismiss();
                }
            }
        }
    }

    @Override // com.oplus.systemui.plugins.r8.Wl
    public final C0340l9 f() {
        ArrayList arrayList = this.i;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((S5) arrayList.get(arrayList.size() - 1)).a.d;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0598ug
    public final boolean g(Qm qm) {
        ArrayList arrayList = this.i;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            S5 s5 = (S5) obj;
            if (qm == s5.b) {
                s5.a.d.requestFocus();
                return true;
            }
        }
        if (!qm.hasVisibleItems()) {
            return false;
        }
        l(qm);
        InterfaceC0570tg interfaceC0570tg = this.x;
        if (interfaceC0570tg != null) {
            interfaceC0570tg.e(qm);
        }
        return true;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0598ug
    public final boolean h() {
        return false;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0598ug
    public final void i(InterfaceC0570tg interfaceC0570tg) {
        this.x = interfaceC0570tg;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0319kg
    public final void l(MenuC0069bg menuC0069bg) {
        menuC0069bg.b(this, this.c);
        if (b()) {
            v(menuC0069bg);
        } else {
            this.h.add(menuC0069bg);
        }
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0319kg
    public final void n(View view) {
        if (this.o != view) {
            this.o = view;
            int i = this.m;
            WeakHashMap weakHashMap = Yp.a;
            this.n = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0319kg
    public final void o(boolean z) {
        this.v = z;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        S5 s5;
        ArrayList arrayList = this.i;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                s5 = null;
                break;
            }
            s5 = (S5) arrayList.get(i);
            if (!s5.a.z.isShowing()) {
                break;
            } else {
                i++;
            }
        }
        if (s5 != null) {
            s5.b.c(false);
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0319kg
    public final void p(int i) {
        if (this.m != i) {
            this.m = i;
            View view = this.o;
            WeakHashMap weakHashMap = Yp.a;
            this.n = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0319kg
    public final void q(int i) {
        this.r = true;
        this.t = i;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0319kg
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.z = (C0347lg) onDismissListener;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0319kg
    public final void s(boolean z) {
        this.w = z;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0319kg
    public final void t(int i) {
        this.s = true;
        this.u = i;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:48:0x0120  */
    /* JADX WARN: Code duplicated, block: B:50:0x012c  */
    /* JADX WARN: Code duplicated, block: B:51:0x012f  */
    /* JADX WARN: Code duplicated, block: B:52:0x0132  */
    /* JADX WARN: Code duplicated, block: B:56:0x013a  */
    /* JADX WARN: Code duplicated, block: B:57:0x013c  */
    /* JADX WARN: Code duplicated, block: B:60:0x0147 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x014a  */
    /* JADX WARN: Code duplicated, block: B:63:0x0151 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x0153  */
    /* JADX WARN: Code duplicated, block: B:65:0x0158  */
    /* JADX WARN: Code duplicated, block: B:67:0x0165  */
    /* JADX WARN: Code duplicated, block: B:69:0x0169  */
    /* JADX WARN: Code duplicated, block: B:72:0x0171  */
    /* JADX WARN: Code duplicated, block: B:75:0x017a  */
    /* JADX WARN: Code duplicated, block: B:76:0x0180  */
    public final void v(MenuC0069bg menuC0069bg) {
        int i;
        S5 s5;
        View childAt;
        Rect rect;
        Rect rect2;
        C0340l9 c0340l9;
        int[] iArr;
        Rect rect3;
        int i2;
        int i3;
        boolean z;
        MenuItem item;
        Yf yf;
        int headersCount;
        int firstVisiblePosition;
        Context context = this.c;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Yf yf2 = new Yf(menuC0069bg, layoutInflaterFrom, this.f, R.layout.abc_cascading_menu_item_layout);
        if (!b() && this.v) {
            yf2.d = true;
        } else if (b()) {
            yf2.d = AbstractC0319kg.u(menuC0069bg);
        }
        int iM = AbstractC0319kg.m(yf2, context, this.d);
        C0542sg c0542sg = new C0542sg(context, null, this.e);
        c0542sg.A = this.l;
        c0542sg.q = this;
        c0542sg.z.setOnDismissListener(this);
        c0542sg.p = this.o;
        c0542sg.m = this.n;
        c0542sg.y = true;
        c0542sg.z.setFocusable(true);
        c0542sg.z.setInputMethodMode(2);
        c0542sg.q(yf2);
        c0542sg.r(iM);
        c0542sg.m = this.n;
        ArrayList arrayList = this.i;
        if (arrayList.size() > 0) {
            s5 = (S5) arrayList.get(arrayList.size() - 1);
            MenuC0069bg menuC0069bg2 = s5.b;
            int size = menuC0069bg2.f.size();
            int i4 = 0;
            while (true) {
                if (i4 >= size) {
                    item = null;
                    break;
                }
                item = menuC0069bg2.getItem(i4);
                if (item.hasSubMenu() && menuC0069bg == item.getSubMenu()) {
                    break;
                } else {
                    i4++;
                }
            }
            if (item == null) {
                i = 1;
                childAt = null;
            } else {
                C0340l9 c0340l10 = s5.a.d;
                ListAdapter adapter = c0340l10.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    headersCount = headerViewListAdapter.getHeadersCount();
                    yf = (Yf) headerViewListAdapter.getWrappedAdapter();
                } else {
                    yf = (Yf) adapter;
                    headersCount = 0;
                }
                int count = yf.getCount();
                i = 1;
                int i5 = 0;
                while (true) {
                    if (i5 >= count) {
                        i5 = -1;
                        break;
                    } else if (item == yf.getItem(i5)) {
                        break;
                    } else {
                        i5++;
                    }
                }
                if (i5 != -1 && (firstVisiblePosition = (i5 + headersCount) - c0340l10.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < c0340l10.getChildCount()) {
                    childAt = c0340l10.getChildAt(firstVisiblePosition);
                }
            }
            if (childAt != null) {
                AbstractC0459pg.a(c0542sg.z, false);
                AbstractC0431og.a(c0542sg.z, null);
                c0340l9 = ((S5) arrayList.get(arrayList.size() - 1)).a.d;
                iArr = new int[2];
                c0340l9.getLocationOnScreen(iArr);
                rect3 = new Rect();
                this.p.getWindowVisibleDisplayFrame(rect3);
                if (this.q == i) {
                    if (c0340l9.getWidth() + iArr[0] + iM > rect3.right) {
                        i3 = 0;
                        i2 = 1;
                    } else {
                        i2 = 1;
                        i3 = 1;
                    }
                } else if (iArr[0] - iM < 0) {
                    i2 = 1;
                    i3 = 1;
                } else {
                    i3 = 0;
                    i2 = 1;
                }
                if (i3 == i2) {
                    z = true;
                } else {
                    z = false;
                }
                this.q = i3;
                c0542sg.p = childAt;
                if ((this.n & 5) == 5) {
                    if (!z) {
                        iM = 0 - childAt.getWidth();
                    }
                } else if (z) {
                    iM = childAt.getWidth();
                } else {
                    iM = 0 - iM;
                }
                c0542sg.g = iM;
                c0542sg.l = true;
                c0542sg.k = true;
                c0542sg.i(0);
            } else {
                if (this.r) {
                    c0542sg.g = this.t;
                }
                if (this.s) {
                    c0542sg.i(this.u);
                }
                rect = this.b;
                if (rect != null) {
                    rect2 = new Rect(rect);
                } else {
                    rect2 = null;
                }
                c0542sg.x = rect2;
            }
            arrayList.add(new S5(c0542sg, menuC0069bg, this.q));
            c0542sg.d();
            C0340l9 c0340l11 = c0542sg.d;
            c0340l11.setOnKeyListener(this);
            if (s5 == null || !this.w || menuC0069bg.m == null) {
                return;
            }
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) c0340l11, false);
            TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(menuC0069bg.m);
            c0340l11.addHeaderView(frameLayout, null, false);
            c0542sg.d();
            return;
        }
        i = 1;
        s5 = null;
        childAt = null;
        if (childAt != null) {
            AbstractC0459pg.a(c0542sg.z, false);
            AbstractC0431og.a(c0542sg.z, null);
            c0340l9 = ((S5) arrayList.get(arrayList.size() - 1)).a.d;
            iArr = new int[2];
            c0340l9.getLocationOnScreen(iArr);
            rect3 = new Rect();
            this.p.getWindowVisibleDisplayFrame(rect3);
            if (this.q == i) {
                if (c0340l9.getWidth() + iArr[0] + iM > rect3.right) {
                    i3 = 0;
                    i2 = 1;
                } else {
                    i2 = 1;
                    i3 = 1;
                }
            } else if (iArr[0] - iM < 0) {
                i2 = 1;
                i3 = 1;
            } else {
                i3 = 0;
                i2 = 1;
            }
            if (i3 == i2) {
                z = true;
            } else {
                z = false;
            }
            this.q = i3;
            c0542sg.p = childAt;
            if ((this.n & 5) == 5) {
                if (!z) {
                    iM = 0 - childAt.getWidth();
                }
            } else if (z) {
                iM = childAt.getWidth();
            } else {
                iM = 0 - iM;
            }
            c0542sg.g = iM;
            c0542sg.l = true;
            c0542sg.k = true;
            c0542sg.i(0);
        } else {
            if (this.r) {
                c0542sg.g = this.t;
            }
            if (this.s) {
                c0542sg.i(this.u);
            }
            rect = this.b;
            if (rect != null) {
                rect2 = new Rect(rect);
            } else {
                rect2 = null;
            }
            c0542sg.x = rect2;
        }
        arrayList.add(new S5(c0542sg, menuC0069bg, this.q));
        c0542sg.d();
        C0340l9 c0340l12 = c0542sg.d;
        c0340l12.setOnKeyListener(this);
        if (s5 == null) {
        }
    }
}
