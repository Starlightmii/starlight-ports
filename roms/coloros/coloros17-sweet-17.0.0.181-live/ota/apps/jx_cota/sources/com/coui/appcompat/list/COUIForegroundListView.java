package com.coui.appcompat.list;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.HeaderViewListAdapter;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.appcompat.view.menu.MenuAdapter;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.widget.e2;
import x4.f0;
import x4.u;

/* JADX INFO: loaded from: classes.dex */
public class COUIForegroundListView extends ListView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3380b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e2 f3381c;
    public MenuItemImpl d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f3382e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f3383f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Path f3384g;

    public COUIForegroundListView(Context context) {
        super(context);
        new Paint();
        this.f3383f = 0.0f;
        a(context);
    }

    public final void a(Context context) {
        if (1 == context.getResources().getConfiguration().getLayoutDirection()) {
            this.f3379a = 21;
            this.f3380b = 22;
        } else {
            this.f3379a = 22;
            this.f3380b = 21;
        }
    }

    @Override // android.view.View
    public final boolean isInTouchMode() {
        return this.f3382e || super.isInTouchMode();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f3383f > 0.0f) {
            canvas.clipPath(this.f3384g);
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        MenuAdapter menuAdapter;
        int headersCount;
        int iPointToPosition;
        int i7;
        if (this.f3381c != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                headersCount = headerViewListAdapter.getHeadersCount();
                menuAdapter = (MenuAdapter) headerViewListAdapter.getWrappedAdapter();
            } else {
                menuAdapter = (MenuAdapter) adapter;
                headersCount = 0;
            }
            MenuItemImpl item = (motionEvent.getAction() == 10 || (iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i7 = iPointToPosition - headersCount) < 0 || i7 >= menuAdapter.getCount()) ? null : menuAdapter.getItem(i7);
            MenuItemImpl menuItemImpl = this.d;
            if (menuItemImpl != item) {
                MenuBuilder adapterMenu = menuAdapter.getAdapterMenu();
                if (menuItemImpl != null) {
                    this.f3381c.onItemHoverExit(adapterMenu, menuItemImpl);
                }
                this.d = item;
                if (item != null) {
                    this.f3381c.onItemHoverEnter(adapterMenu, item);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i7, KeyEvent keyEvent) {
        View selectedView = getSelectedView();
        if (!(selectedView instanceof LinearLayout)) {
            return super.onKeyDown(i7, keyEvent);
        }
        LinearLayout linearLayout = (LinearLayout) selectedView;
        ListAdapter adapter = getAdapter();
        if (linearLayout != null && i7 == this.f3379a && (adapter instanceof u)) {
            if (linearLayout.isEnabled() && ((f0) ((u) adapter).getItem(getSelectedItemPosition())).a()) {
                performItemClick(linearLayout, getSelectedItemPosition(), getSelectedItemId());
            }
            return true;
        }
        if (linearLayout == null || i7 != this.f3380b) {
            return super.onKeyDown(i7, keyEvent);
        }
        setSelection(-1);
        return true;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View
    public final void onSizeChanged(int i7, int i10, int i11, int i12) {
        super.onSizeChanged(i7, i10, i11, i12);
        Path path = this.f3384g;
        if (path == null) {
            this.f3384g = new Path();
        } else {
            path.reset();
        }
        new RectF(0.0f, 0.0f, getWidth(), getHeight());
        Path path2 = this.f3384g;
        RectF rectF = new RectF(0.0f, 0.0f, getWidth(), getHeight());
        float f2 = this.f3383f;
        path2.addRoundRect(rectF, new float[]{f2, f2, f2, f2, f2, f2, f2, f2}, Path.Direction.CW);
    }

    public void setHoverListener(e2 e2Var) {
        this.f3381c = e2Var;
    }

    public void setListSelectionHidden(boolean z10) {
        this.f3382e = z10;
    }

    public void setRadius(float f2) {
        this.f3383f = f2;
    }

    public int superComputeVerticalScrollExtent() {
        return getHeight();
    }

    public COUIForegroundListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        new Paint();
        this.f3383f = 0.0f;
        a(context);
    }

    public COUIForegroundListView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        new Paint();
        this.f3383f = 0.0f;
        a(context);
    }
}
