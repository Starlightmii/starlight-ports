package defpackage;

import android.os.Handler;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class la extends j6 {
    public int n;
    public int o;
    public ma p;
    public da q;

    @Override // defpackage.j6, android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        y9 y9Var;
        int headersCount;
        g0 g0Var;
        g0 g0Var2;
        int iPointToPosition;
        int i;
        if (this.p != null) {
            ListAdapter adapter = getAdapter();
            int i2 = 0;
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                headersCount = headerViewListAdapter.getHeadersCount();
                y9Var = (y9) headerViewListAdapter.getWrappedAdapter();
            } else {
                y9Var = (y9) adapter;
                headersCount = 0;
            }
            da daVarB = (motionEvent.getAction() == 10 || (iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i = iPointToPosition - headersCount) < 0 || i >= y9Var.getCount()) ? null : y9Var.getItem(i);
            da daVar = this.q;
            if (daVar != daVarB) {
                ba baVar = y9Var.a;
                if (daVar != null && (g0Var2 = this.p.z) != null) {
                    ((t4) g0Var2.b).f.removeCallbacksAndMessages(baVar);
                }
                this.q = daVarB;
                if (daVarB != null && (g0Var = this.p.z) != null) {
                    t4 t4Var = (t4) g0Var.b;
                    Handler handler = t4Var.f;
                    handler.removeCallbacksAndMessages(null);
                    ArrayList arrayList = t4Var.h;
                    int size = arrayList.size();
                    while (true) {
                        if (i2 >= size) {
                            i2 = -1;
                            break;
                        }
                        if (baVar == ((s4) arrayList.get(i2)).b) {
                            break;
                        }
                        i2++;
                    }
                    if (i2 != -1) {
                        int i3 = i2 + 1;
                        s4 s4Var = i3 < arrayList.size() ? (s4) arrayList.get(i3) : null;
                        r4 r4Var = new r4();
                        r4Var.d = g0Var;
                        r4Var.a = s4Var;
                        r4Var.b = daVarB;
                        r4Var.c = baVar;
                        VarHandle.storeStoreFence();
                        handler.postAtTime(r4Var, baVar, SystemClock.uptimeMillis() + 200);
                    }
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
        if (listMenuItemView != null && i == this.n) {
            if (listMenuItemView.isEnabled() && listMenuItemView.a.hasSubMenu()) {
                performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
            }
            return true;
        }
        if (listMenuItemView == null || i != this.o) {
            return super.onKeyDown(i, keyEvent);
        }
        setSelection(-1);
        ((y9) getAdapter()).a.c(false);
        return true;
    }
}
