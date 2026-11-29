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
import com.coui.appcompat.poplist.a0;
import com.coui.appcompat.poplist.o0;

/* JADX INFO: loaded from: classes.dex */
public class COUIForegroundListView extends ListView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3817b;
    public e2 c;
    public MenuItemImpl d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f3818e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f3819f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Path f3820g;

    public COUIForegroundListView(Context context) {
        super(context);
        new Paint();
        this.f3819f = 0.0f;
        a(context);
    }

    public final void a(Context context) {
        if (1 == context.getResources().getConfiguration().getLayoutDirection()) {
            this.f3816a = 21;
            this.f3817b = 22;
        } else {
            this.f3816a = 22;
            this.f3817b = 21;
        }
    }

    @Override // android.view.View
    public final boolean isInTouchMode() {
        return this.f3818e || super.isInTouchMode();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f3819f > 0.0f) {
            canvas.clipPath(this.f3820g);
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        MenuAdapter menuAdapter;
        int headersCount;
        int iPointToPosition;
        int i9;
        if (this.c != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                headersCount = headerViewListAdapter.getHeadersCount();
                menuAdapter = (MenuAdapter) headerViewListAdapter.getWrappedAdapter();
            } else {
                menuAdapter = (MenuAdapter) adapter;
                headersCount = 0;
            }
            MenuItemImpl item = (motionEvent.getAction() == 10 || (iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i9 = iPointToPosition - headersCount) < 0 || i9 >= menuAdapter.getCount()) ? null : menuAdapter.getItem(i9);
            MenuItemImpl menuItemImpl = this.d;
            if (menuItemImpl != item) {
                MenuBuilder adapterMenu = menuAdapter.getAdapterMenu();
                if (menuItemImpl != null) {
                    this.c.onItemHoverExit(adapterMenu, menuItemImpl);
                }
                this.d = item;
                if (item != null) {
                    this.c.onItemHoverEnter(adapterMenu, item);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i9, KeyEvent keyEvent) {
        View selectedView = getSelectedView();
        if (!(selectedView instanceof LinearLayout)) {
            return super.onKeyDown(i9, keyEvent);
        }
        LinearLayout linearLayout = (LinearLayout) selectedView;
        ListAdapter adapter = getAdapter();
        if (linearLayout != null && i9 == this.f3816a && (adapter instanceof a0)) {
            if (linearLayout.isEnabled() && ((o0) ((a0) adapter).getItem(getSelectedItemPosition())).a()) {
                performItemClick(linearLayout, getSelectedItemPosition(), getSelectedItemId());
            }
            return true;
        }
        if (linearLayout == null || i9 != this.f3817b) {
            return super.onKeyDown(i9, keyEvent);
        }
        setSelection(-1);
        return true;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View
    public final void onSizeChanged(int i9, int i10, int i11, int i12) {
        super.onSizeChanged(i9, i10, i11, i12);
        Path path = this.f3820g;
        if (path == null) {
            this.f3820g = new Path();
        } else {
            path.reset();
        }
        new RectF(0.0f, 0.0f, getWidth(), getHeight());
        Path path2 = this.f3820g;
        RectF rectF = new RectF(0.0f, 0.0f, getWidth(), getHeight());
        float f3 = this.f3819f;
        path2.addRoundRect(rectF, new float[]{f3, f3, f3, f3, f3, f3, f3, f3}, Path.Direction.CW);
    }

    public void setHoverListener(e2 e2Var) {
        this.c = e2Var;
    }

    public void setListSelectionHidden(boolean z10) {
        this.f3818e = z10;
    }

    public void setRadius(float f3) {
        this.f3819f = f3;
    }

    public int superComputeVerticalScrollExtent() {
        return getHeight();
    }

    public COUIForegroundListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        new Paint();
        this.f3819f = 0.0f;
        a(context);
    }

    public COUIForegroundListView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        new Paint();
        this.f3819f = 0.0f;
        a(context);
    }
}
