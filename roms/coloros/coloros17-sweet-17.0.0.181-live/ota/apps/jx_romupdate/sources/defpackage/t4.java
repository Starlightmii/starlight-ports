package defpackage;

import android.content.Context;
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
import com.oplus.romupdate.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class t4 extends ia implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public Context b;
    public int c;
    public int d;
    public boolean e;
    public Handler f;
    public ArrayList g;
    public ArrayList h;
    public e1 i;
    public q4 j;
    public g0 k;
    public int l;
    public int m;
    public View n;
    public View o;
    public int p;
    public boolean q;
    public boolean r;
    public int s;
    public int t;
    public boolean u;
    public boolean v;
    public na w;
    public ViewTreeObserver x;
    public PopupWindow.OnDismissListener y;
    public boolean z;

    @Override // defpackage.oa
    public final void a(ba baVar, boolean z) {
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (baVar == ((s4) arrayList.get(i)).b) {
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
            ((s4) arrayList.get(i2)).b.c(false);
        }
        s4 s4Var = (s4) arrayList.remove(i);
        ba baVar2 = s4Var.b;
        ma maVar = s4Var.a;
        PopupWindow popupWindow = maVar.y;
        baVar2.r(this);
        if (this.z) {
            popupWindow.setExitTransition(null);
            popupWindow.setAnimationStyle(0);
        }
        maVar.dismiss();
        int size2 = arrayList.size();
        if (size2 > 0) {
            this.p = ((s4) arrayList.get(size2 - 1)).c;
        } else {
            View view = this.n;
            WeakHashMap weakHashMap = ng.a;
            this.p = view.getLayoutDirection() == 1 ? 0 : 1;
        }
        if (size2 != 0) {
            if (z) {
                ((s4) arrayList.get(0)).b.c(false);
                return;
            }
            return;
        }
        dismiss();
        na naVar = this.w;
        if (naVar != null) {
            naVar.a(baVar, true);
        }
        ViewTreeObserver viewTreeObserver = this.x;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.x.removeGlobalOnLayoutListener(this.i);
            }
            this.x = null;
        }
        this.o.removeOnAttachStateChangeListener(this.j);
        this.y.onDismiss();
    }

    @Override // defpackage.xd
    public final boolean b() {
        ArrayList arrayList = this.h;
        return arrayList.size() > 0 && ((s4) arrayList.get(0)).a.y.isShowing();
    }

    @Override // defpackage.xd
    public final void d() {
        ArrayList arrayList = this.g;
        if (b()) {
            return;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            u((ba) obj);
        }
        arrayList.clear();
        View view = this.n;
        this.o = view;
        if (view != null) {
            boolean z = this.x == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.x = viewTreeObserver;
            if (z) {
                viewTreeObserver.addOnGlobalLayoutListener(this.i);
            }
            this.o.addOnAttachStateChangeListener(this.j);
        }
    }

    @Override // defpackage.xd
    public final void dismiss() {
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        if (size > 0) {
            s4[] s4VarArr = (s4[]) arrayList.toArray(new s4[size]);
            for (int i = size - 1; i >= 0; i--) {
                s4 s4Var = s4VarArr[i];
                if (s4Var.a.y.isShowing()) {
                    s4Var.a.dismiss();
                }
            }
        }
    }

    @Override // defpackage.oa
    public final void e(na naVar) {
        this.w = naVar;
    }

    @Override // defpackage.oa
    public final void g() {
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ListAdapter adapter = ((s4) obj).a.c.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((y9) adapter).notifyDataSetChanged();
        }
    }

    @Override // defpackage.xd
    public final j6 h() {
        ArrayList arrayList = this.h;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((s4) arrayList.get(arrayList.size() - 1)).a.c;
    }

    @Override // defpackage.oa
    public final boolean j(ie ieVar) {
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            s4 s4Var = (s4) obj;
            if (ieVar == s4Var.b) {
                s4Var.a.c.requestFocus();
                return true;
            }
        }
        if (!ieVar.hasVisibleItems()) {
            return false;
        }
        l(ieVar);
        na naVar = this.w;
        if (naVar != null) {
            naVar.e(ieVar);
        }
        return true;
    }

    @Override // defpackage.oa
    public final boolean k() {
        return false;
    }

    @Override // defpackage.ia
    public final void l(ba baVar) {
        baVar.b(this, this.b);
        if (b()) {
            u(baVar);
        } else {
            this.g.add(baVar);
        }
    }

    @Override // defpackage.ia
    public final void n(View view) {
        if (this.n != view) {
            this.n = view;
            int i = this.l;
            WeakHashMap weakHashMap = ng.a;
            this.m = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override // defpackage.ia
    public final void o(boolean z) {
        this.u = z;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        s4 s4Var;
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                s4Var = null;
                break;
            }
            s4Var = (s4) arrayList.get(i);
            if (!s4Var.a.y.isShowing()) {
                break;
            } else {
                i++;
            }
        }
        if (s4Var != null) {
            s4Var.b.c(false);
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

    @Override // defpackage.ia
    public final void p(int i) {
        if (this.l != i) {
            this.l = i;
            View view = this.n;
            WeakHashMap weakHashMap = ng.a;
            this.m = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override // defpackage.ia
    public final void q(int i) {
        this.q = true;
        this.s = i;
    }

    @Override // defpackage.ia
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.y = onDismissListener;
    }

    @Override // defpackage.ia
    public final void s(boolean z) {
        this.v = z;
    }

    @Override // defpackage.ia
    public final void t(int i) {
        this.r = true;
        this.t = i;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x010a  */
    /* JADX WARN: Code duplicated, block: B:58:0x0138  */
    /* JADX WARN: Code duplicated, block: B:60:0x0146  */
    /* JADX WARN: Code duplicated, block: B:62:0x014a  */
    /* JADX WARN: Code duplicated, block: B:63:0x014c  */
    /* JADX WARN: Code duplicated, block: B:66:0x0154  */
    /* JADX WARN: Code duplicated, block: B:68:0x0158  */
    /* JADX WARN: Code duplicated, block: B:69:0x015a  */
    /* JADX WARN: Code duplicated, block: B:72:0x0165 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x0167  */
    /* JADX WARN: Code duplicated, block: B:74:0x0169  */
    /* JADX WARN: Code duplicated, block: B:75:0x0171  */
    /* JADX WARN: Code duplicated, block: B:77:0x0174  */
    /* JADX WARN: Code duplicated, block: B:78:0x0179  */
    /* JADX WARN: Code duplicated, block: B:80:0x0186  */
    /* JADX WARN: Code duplicated, block: B:82:0x018a  */
    /* JADX WARN: Code duplicated, block: B:85:0x0192  */
    /* JADX WARN: Code duplicated, block: B:88:0x019b  */
    /* JADX WARN: Code duplicated, block: B:89:0x01a1  */
    public final void u(ba baVar) {
        boolean z;
        int i;
        s4 s4Var;
        View childAt;
        Rect rect;
        Rect rect2;
        j6 j6Var;
        int[] iArr;
        Rect rect3;
        int i2;
        boolean z2;
        int i3;
        MenuItem item;
        y9 y9Var;
        int headersCount;
        int firstVisiblePosition;
        ArrayList arrayList = this.h;
        Context context = this.b;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        y9 y9Var2 = new y9(baVar, layoutInflaterFrom, this.e, R.layout.abc_cascading_menu_item_layout);
        int i4 = 1;
        if (!b() && this.u) {
            y9Var2.c = true;
        } else if (b()) {
            int size = baVar.f.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size) {
                    z = false;
                    break;
                }
                MenuItem item2 = baVar.getItem(i5);
                if (item2.isVisible() && item2.getIcon() != null) {
                    z = true;
                    break;
                }
                i5++;
            }
            y9Var2.c = z;
        }
        int iM = ia.m(y9Var2, context, this.c);
        ma maVar = new ma(context, null, this.d, 0);
        maVar.z = this.k;
        maVar.p = this;
        PopupWindow popupWindow = maVar.y;
        popupWindow.setOnDismissListener(this);
        maVar.o = this.n;
        maVar.l = this.m;
        maVar.x = true;
        popupWindow.setFocusable(true);
        popupWindow.setInputMethodMode(2);
        maVar.o(y9Var2);
        maVar.p(iM);
        maVar.l = this.m;
        if (arrayList.size() > 0) {
            s4Var = (s4) arrayList.get(arrayList.size() - 1);
            ba baVar2 = s4Var.b;
            int size2 = baVar2.f.size();
            int i6 = 0;
            while (true) {
                if (i6 >= size2) {
                    i = i4;
                    item = null;
                    break;
                }
                item = baVar2.getItem(i6);
                if (item.hasSubMenu()) {
                    i = i4;
                    if (baVar == item.getSubMenu()) {
                        break;
                    }
                } else {
                    i = i4;
                }
                i6++;
                i4 = i;
            }
            if (item == null) {
                childAt = null;
            } else {
                j6 j6Var2 = s4Var.a.c;
                ListAdapter adapter = j6Var2.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    headersCount = headerViewListAdapter.getHeadersCount();
                    y9Var = (y9) headerViewListAdapter.getWrappedAdapter();
                } else {
                    y9Var = (y9) adapter;
                    headersCount = 0;
                }
                int count = y9Var.getCount();
                int i7 = 0;
                while (true) {
                    if (i7 >= count) {
                        i7 = -1;
                        break;
                    } else if (item == y9Var.getItem(i7)) {
                        break;
                    } else {
                        i7++;
                    }
                }
                if (i7 != -1 && (firstVisiblePosition = (i7 + headersCount) - j6Var2.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < j6Var2.getChildCount()) {
                    childAt = j6Var2.getChildAt(firstVisiblePosition);
                }
            }
            if (childAt != null) {
                popupWindow.setTouchModal(false);
                popupWindow.setEnterTransition(null);
                j6Var = ((s4) arrayList.get(arrayList.size() - 1)).a.c;
                iArr = new int[2];
                j6Var.getLocationOnScreen(iArr);
                rect3 = new Rect();
                this.o.getWindowVisibleDisplayFrame(rect3);
                if (this.p == i) {
                    if (j6Var.getWidth() + iArr[0] + iM > rect3.right) {
                        i2 = 0;
                    } else {
                        i2 = 1;
                    }
                } else if (iArr[0] - iM < 0) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                if (i2 == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.p = i2;
                maVar.o = childAt;
                if ((this.m & 5) == 5) {
                    i3 = 0;
                    if (z2) {
                        iM = childAt.getWidth();
                    } else {
                        iM = 0 - iM;
                    }
                } else if (z2) {
                    i3 = 0;
                } else {
                    i3 = 0;
                    iM = 0 - childAt.getWidth();
                }
                maVar.f = iM;
                maVar.k = true;
                maVar.j = true;
                maVar.i(i3);
            } else {
                if (this.q) {
                    maVar.f = this.s;
                }
                if (this.r) {
                    maVar.i(this.t);
                }
                rect = this.a;
                if (rect != null) {
                    rect2 = new Rect(rect);
                } else {
                    rect2 = null;
                }
                maVar.w = rect2;
            }
            int i8 = this.p;
            s4 s4Var2 = new s4();
            s4Var2.a = maVar;
            s4Var2.b = baVar;
            s4Var2.c = i8;
            VarHandle.storeStoreFence();
            arrayList.add(s4Var2);
            maVar.d();
            j6 j6Var3 = maVar.c;
            j6Var3.setOnKeyListener(this);
            if (s4Var == null || !this.v || baVar.m == null) {
                return;
            }
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) j6Var3, false);
            TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(baVar.m);
            j6Var3.addHeaderView(frameLayout, null, false);
            maVar.d();
            return;
        }
        i = 1;
        s4Var = null;
        childAt = null;
        if (childAt != null) {
            popupWindow.setTouchModal(false);
            popupWindow.setEnterTransition(null);
            j6Var = ((s4) arrayList.get(arrayList.size() - 1)).a.c;
            iArr = new int[2];
            j6Var.getLocationOnScreen(iArr);
            rect3 = new Rect();
            this.o.getWindowVisibleDisplayFrame(rect3);
            if (this.p == i) {
                if (j6Var.getWidth() + iArr[0] + iM > rect3.right) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
            } else if (iArr[0] - iM < 0) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            if (i2 == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.p = i2;
            maVar.o = childAt;
            if ((this.m & 5) == 5) {
                i3 = 0;
                if (z2) {
                    iM = childAt.getWidth();
                } else {
                    iM = 0 - iM;
                }
            } else if (z2) {
                i3 = 0;
            } else {
                i3 = 0;
                iM = 0 - childAt.getWidth();
            }
            maVar.f = iM;
            maVar.k = true;
            maVar.j = true;
            maVar.i(i3);
        } else {
            if (this.q) {
                maVar.f = this.s;
            }
            if (this.r) {
                maVar.i(this.t);
            }
            rect = this.a;
            if (rect != null) {
                rect2 = new Rect(rect);
            } else {
                rect2 = null;
            }
            maVar.w = rect2;
        }
        int i9 = this.p;
        s4 s4Var3 = new s4();
        s4Var3.a = maVar;
        s4Var3.b = baVar;
        s4Var3.c = i9;
        VarHandle.storeStoreFence();
        arrayList.add(s4Var3);
        maVar.d();
        j6 j6Var4 = maVar.c;
        j6Var4.setOnKeyListener(this);
        if (s4Var == null) {
        }
    }
}
