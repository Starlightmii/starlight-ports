package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.appcompat.R$attr;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public class r1 extends ListView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f860b;
    public int c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f861e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f862f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p1 f863g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f864h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f865i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f866j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public androidx.core.widget.h f867p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public q1 f868r;

    public r1(Context context, boolean z10) {
        super(context, null, R$attr.dropDownListViewStyle);
        this.f859a = new Rect();
        this.f860b = 0;
        this.c = 0;
        this.d = 0;
        this.f861e = 0;
        this.f865i = z10;
        setCacheColorHint(0);
    }

    public final int a(int i9, int i10) {
        int listPaddingTop = getListPaddingTop();
        int listPaddingBottom = getListPaddingBottom();
        int dividerHeight = getDividerHeight();
        Drawable divider = getDivider();
        ListAdapter adapter = getAdapter();
        if (adapter == null) {
            return listPaddingTop + listPaddingBottom;
        }
        int measuredHeight = listPaddingTop + listPaddingBottom;
        if (dividerHeight <= 0 || divider == null) {
            dividerHeight = 0;
        }
        int count = adapter.getCount();
        int i11 = 0;
        View view = null;
        for (int i12 = 0; i12 < count; i12++) {
            int itemViewType = adapter.getItemViewType(i12);
            if (itemViewType != i11) {
                view = null;
                i11 = itemViewType;
            }
            view = adapter.getView(i12, view, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            int i13 = layoutParams.height;
            view.measure(i9, i13 > 0 ? View.MeasureSpec.makeMeasureSpec(i13, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0));
            view.forceLayout();
            if (i12 > 0) {
                measuredHeight += dividerHeight;
            }
            measuredHeight += view.getMeasuredHeight();
            if (measuredHeight >= i10) {
                return i10;
            }
        }
        return measuredHeight;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x011c  */
    /* JADX WARN: Code duplicated, block: B:66:0x0132  */
    /* JADX WARN: Code duplicated, block: B:68:0x0137  */
    /* JADX WARN: Code duplicated, block: B:70:0x013b  */
    /* JADX WARN: Code duplicated, block: B:72:0x014c  */
    /* JADX WARN: Code duplicated, block: B:74:0x0150  */
    /* JADX WARN: Code duplicated, block: B:76:0x0154  */
    /* JADX WARN: Code duplicated, block: B:9:0x0015  */
    public final boolean b(MotionEvent motionEvent, int i9) {
        boolean z10;
        View childAt;
        View childAt2;
        androidx.core.widget.h hVar;
        int actionMasked = motionEvent.getActionMasked();
        boolean z11 = false;
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                z10 = true;
            } else if (actionMasked != 3) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10 || z11) {
                this.f866j = false;
                setPressed(false);
                drawableStateChanged();
                childAt2 = getChildAt(this.f862f - getFirstVisiblePosition());
                if (childAt2 != null) {
                    childAt2.setPressed(false);
                }
            }
            if (z10) {
                if (this.f867p == null) {
                    this.f867p = new androidx.core.widget.h(this);
                }
                androidx.core.widget.h hVar2 = this.f867p;
                boolean z12 = hVar2.f1460v;
                hVar2.f1460v = true;
                hVar2.onTouch(this, motionEvent);
            } else {
                hVar = this.f867p;
                if (hVar != null) {
                    if (hVar.f1460v) {
                        hVar.d();
                    }
                    hVar.f1460v = false;
                }
            }
            return z10;
        }
        z10 = false;
        int iFindPointerIndex = motionEvent.findPointerIndex(i9);
        if (iFindPointerIndex < 0) {
            z10 = false;
        } else {
            int x = (int) motionEvent.getX(iFindPointerIndex);
            int y6 = (int) motionEvent.getY(iFindPointerIndex);
            int iPointToPosition = pointToPosition(x, y6);
            if (iPointToPosition == -1) {
                z11 = true;
            } else {
                View childAt3 = getChildAt(iPointToPosition - getFirstVisiblePosition());
                float f3 = x;
                float f10 = y6;
                this.f866j = true;
                m1.a(this, f3, f10);
                if (!isPressed()) {
                    setPressed(true);
                }
                layoutChildren();
                int i10 = this.f862f;
                if (i10 != -1 && (childAt = getChildAt(i10 - getFirstVisiblePosition())) != null && childAt != childAt3 && childAt.isPressed()) {
                    childAt.setPressed(false);
                }
                this.f862f = iPointToPosition;
                m1.a(childAt3, f3 - childAt3.getLeft(), f10 - childAt3.getTop());
                if (!childAt3.isPressed()) {
                    childAt3.setPressed(true);
                }
                Drawable selector = getSelector();
                boolean z13 = (selector == null || iPointToPosition == -1) ? false : true;
                if (z13) {
                    selector.setVisible(false, false);
                }
                int left = childAt3.getLeft();
                int top = childAt3.getTop();
                int right = childAt3.getRight();
                int bottom = childAt3.getBottom();
                Rect rect = this.f859a;
                rect.set(left, top, right, bottom);
                rect.left -= this.f860b;
                rect.top -= this.c;
                rect.right += this.d;
                rect.bottom += this.f861e;
                boolean zA = o1.a(this);
                if (childAt3.isEnabled() != zA) {
                    o1.b(this, !zA);
                    if (iPointToPosition != -1) {
                        refreshDrawableState();
                    }
                }
                if (z13) {
                    float fExactCenterX = rect.exactCenterX();
                    float fExactCenterY = rect.exactCenterY();
                    selector.setVisible(getVisibility() == 0, false);
                    v.b.e(selector, fExactCenterX, fExactCenterY);
                }
                Drawable selector2 = getSelector();
                if (selector2 != null && iPointToPosition != -1) {
                    v.b.e(selector2, f3, f10);
                }
                p1 p1Var = this.f863g;
                if (p1Var != null) {
                    p1Var.f843b = false;
                }
                refreshDrawableState();
                if (actionMasked == 1) {
                    performItemClick(childAt3, iPointToPosition, getItemIdAtPosition(iPointToPosition));
                }
                z10 = true;
                z11 = false;
            }
        }
        if (z10) {
            this.f866j = false;
            setPressed(false);
            drawableStateChanged();
            childAt2 = getChildAt(this.f862f - getFirstVisiblePosition());
            if (childAt2 != null) {
                childAt2.setPressed(false);
            }
        } else {
            this.f866j = false;
            setPressed(false);
            drawableStateChanged();
            childAt2 = getChildAt(this.f862f - getFirstVisiblePosition());
            if (childAt2 != null) {
                childAt2.setPressed(false);
            }
        }
        if (z10) {
            if (this.f867p == null) {
                this.f867p = new androidx.core.widget.h(this);
            }
            androidx.core.widget.h hVar3 = this.f867p;
            boolean z14 = hVar3.f1460v;
            hVar3.f1460v = true;
            hVar3.onTouch(this, motionEvent);
        } else {
            hVar = this.f867p;
            if (hVar != null) {
                if (hVar.f1460v) {
                    hVar.d();
                }
                hVar.f1460v = false;
            }
        }
        return z10;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Drawable selector;
        Rect rect = this.f859a;
        if (!rect.isEmpty() && (selector = getSelector()) != null) {
            selector.setBounds(rect);
            selector.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        if (this.f868r != null) {
            return;
        }
        super.drawableStateChanged();
        p1 p1Var = this.f863g;
        if (p1Var != null) {
            p1Var.f843b = true;
        }
        Drawable selector = getSelector();
        if (selector != null && this.f866j && isPressed()) {
            selector.setState(getDrawableState());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean hasFocus() {
        return this.f865i || super.hasFocus();
    }

    @Override // android.view.View
    public final boolean hasWindowFocus() {
        return this.f865i || super.hasWindowFocus();
    }

    @Override // android.view.View
    public final boolean isFocused() {
        return this.f865i || super.isFocused();
    }

    @Override // android.view.View
    public final boolean isInTouchMode() {
        return (this.f865i && this.f864h) || super.isInTouchMode();
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.f868r = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.f868r == null) {
            q1 q1Var = new q1(this, 0);
            this.f868r = q1Var;
            post(q1Var);
        }
        boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
        if (actionMasked == 9 || actionMasked == 7) {
            int iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
            if (iPointToPosition != -1 && iPointToPosition != getSelectedItemPosition()) {
                View childAt = getChildAt(iPointToPosition - getFirstVisiblePosition());
                if (childAt.isEnabled()) {
                    requestFocus();
                    if (n1.d) {
                        try {
                            n1.f816a.invoke(this, Integer.valueOf(iPointToPosition), childAt, Boolean.FALSE, -1, -1);
                            n1.f817b.invoke(this, Integer.valueOf(iPointToPosition));
                            n1.c.invoke(this, Integer.valueOf(iPointToPosition));
                        } catch (IllegalAccessException e3) {
                            e3.printStackTrace();
                        } catch (InvocationTargetException e10) {
                            e10.printStackTrace();
                        }
                    } else {
                        setSelectionFromTop(iPointToPosition, childAt.getTop() - getTop());
                    }
                }
                Drawable selector = getSelector();
                if (selector != null && this.f866j && isPressed()) {
                    selector.setState(getDrawableState());
                }
            }
        } else {
            setSelection(-1);
        }
        return zOnHoverEvent;
    }

    @Override // android.widget.AbsListView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f862f = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        q1 q1Var = this.f868r;
        if (q1Var != null) {
            r1 r1Var = (r1) q1Var.f850b;
            r1Var.f868r = null;
            r1Var.removeCallbacks(q1Var);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setListSelectionHidden(boolean z10) {
        this.f864h = z10;
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        p1 p1Var = null;
        if (drawable != null) {
            p1 p1Var2 = new p1();
            Drawable drawable2 = p1Var2.f842a;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            p1Var2.f842a = drawable;
            drawable.setCallback(p1Var2);
            p1Var2.f843b = true;
            p1Var = p1Var2;
        }
        this.f863g = p1Var;
        super.setSelector(p1Var);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.f860b = rect.left;
        this.c = rect.top;
        this.d = rect.right;
        this.f861e = rect.bottom;
    }
}
