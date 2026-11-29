package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.rg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0514rg extends C0340l9 {
    public final int n;
    public final int o;
    public InterfaceC0152eg p;
    public C0180fg q;

    public C0514rg(Context context, boolean z) {
        super(context, z);
        if (1 == AbstractC0487qg.a(context.getResources().getConfiguration())) {
            this.n = 21;
            this.o = 22;
        } else {
            this.n = 22;
            this.o = 21;
        }
    }

    @Override // com.oplus.systemui.plugins.r8.C0340l9, android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        Yf yf;
        int headersCount;
        int iPointToPosition;
        int i;
        if (this.p != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                headersCount = headerViewListAdapter.getHeadersCount();
                yf = (Yf) headerViewListAdapter.getWrappedAdapter();
            } else {
                yf = (Yf) adapter;
                headersCount = 0;
            }
            C0180fg c0180fgB = (motionEvent.getAction() == 10 || (iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i = iPointToPosition - headersCount) < 0 || i >= yf.getCount()) ? null : yf.getItem(i);
            C0180fg c0180fg = this.q;
            if (c0180fg != c0180fgB) {
                MenuC0069bg menuC0069bg = yf.b;
                if (c0180fg != null) {
                    this.p.o(menuC0069bg, c0180fg);
                }
                this.q = c0180fgB;
                if (c0180fgB != null) {
                    this.p.n(menuC0069bg, c0180fgB);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
        if (listMenuItemView != null && i == this.n) {
            if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
            }
            return true;
        }
        if (listMenuItemView == null || i != this.o) {
            return super.onKeyDown(i, keyEvent);
        }
        setSelection(-1);
        ListAdapter adapter = getAdapter();
        (adapter instanceof HeaderViewListAdapter ? (Yf) ((HeaderViewListAdapter) adapter).getWrappedAdapter() : (Yf) adapter).b.c(false);
        return true;
    }

    public void setHoverListener(InterfaceC0152eg interfaceC0152eg) {
        this.p = interfaceC0152eg;
    }

    @Override // com.oplus.systemui.plugins.r8.C0340l9, android.widget.AbsListView
    public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
