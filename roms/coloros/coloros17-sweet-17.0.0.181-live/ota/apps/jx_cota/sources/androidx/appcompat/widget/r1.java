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
    public final Rect f847a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f848b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f849c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f850e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f851f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p1 f852g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f853h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f854i;
    public boolean j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public androidx.core.widget.h f855k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public q1 f856l;

    public r1(Context context, boolean z10) {
        super(context, null, R$attr.dropDownListViewStyle);
        this.f847a = new Rect();
        this.f848b = 0;
        this.f849c = 0;
        this.d = 0;
        this.f850e = 0;
        this.f854i = z10;
        setCacheColorHint(0);
    }

    public final int a(int i7, int i10) {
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
            view.measure(i7, i13 > 0 ? View.MeasureSpec.makeMeasureSpec(i13, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0));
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

    /* JADX WARN: Code duplicated, block: B:63:0x0120  */
    /* JADX WARN: Code duplicated, block: B:65:0x0135  */
    /* JADX WARN: Code duplicated, block: B:67:0x013a  */
    /* JADX WARN: Code duplicated, block: B:69:0x013e  */
    /* JADX WARN: Code duplicated, block: B:72:0x0150  */
    /* JADX WARN: Code duplicated, block: B:74:0x0154  */
    /* JADX WARN: Code duplicated, block: B:76:0x0158  */
    /* JADX WARN: Code duplicated, block: B:9:0x0016  */
    public final boolean b(MotionEvent motionEvent, int i7) {
        boolean z10;
        View childAt;
        View childAt2;
        androidx.core.widget.h hVar;
        int actionMasked = motionEvent.getActionMasked();
        boolean z11 = true;
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                z10 = true;
            } else if (actionMasked != 3) {
                z10 = true;
                z11 = false;
            } else {
                z11 = false;
                z10 = false;
            }
            if (z10 || z11) {
                this.j = false;
                setPressed(false);
                drawableStateChanged();
                childAt2 = getChildAt(this.f851f - getFirstVisiblePosition());
                if (childAt2 != null) {
                    childAt2.setPressed(false);
                }
            }
            if (z10) {
                hVar = this.f855k;
                if (hVar != null) {
                    if (hVar.f1331p) {
                        hVar.d();
                    }
                    hVar.f1331p = false;
                }
                return z10;
            }
            if (this.f855k == null) {
                this.f855k = new androidx.core.widget.h(this);
            }
            androidx.core.widget.h hVar2 = this.f855k;
            boolean z12 = hVar2.f1331p;
            hVar2.f1331p = true;
            hVar2.onTouch(this, motionEvent);
            return z10;
        }
        z10 = false;
        int iFindPointerIndex = motionEvent.findPointerIndex(i7);
        if (iFindPointerIndex < 0) {
            z11 = false;
            z10 = false;
        } else {
            int x5 = (int) motionEvent.getX(iFindPointerIndex);
            int y5 = (int) motionEvent.getY(iFindPointerIndex);
            int iPointToPosition = pointToPosition(x5, y5);
            if (iPointToPosition != -1) {
                View childAt3 = getChildAt(iPointToPosition - getFirstVisiblePosition());
                float f2 = x5;
                float f10 = y5;
                this.j = true;
                m1.a(this, f2, f10);
                if (!isPressed()) {
                    setPressed(true);
                }
                layoutChildren();
                int i10 = this.f851f;
                if (i10 != -1 && (childAt = getChildAt(i10 - getFirstVisiblePosition())) != null && childAt != childAt3 && childAt.isPressed()) {
                    childAt.setPressed(false);
                }
                this.f851f = iPointToPosition;
                m1.a(childAt3, f2 - childAt3.getLeft(), f10 - childAt3.getTop());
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
                Rect rect = this.f847a;
                rect.set(left, top, right, bottom);
                rect.left -= this.f848b;
                rect.top -= this.f849c;
                rect.right += this.d;
                rect.bottom += this.f850e;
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
                    b0.a.e(selector, fExactCenterX, fExactCenterY);
                }
                Drawable selector2 = getSelector();
                if (selector2 != null && iPointToPosition != -1) {
                    b0.a.e(selector2, f2, f10);
                }
                p1 p1Var = this.f852g;
                if (p1Var != null) {
                    p1Var.f820b = false;
                }
                refreshDrawableState();
                if (actionMasked == 1) {
                    performItemClick(childAt3, iPointToPosition, getItemIdAtPosition(iPointToPosition));
                }
                z11 = false;
                z10 = true;
            }
        }
        if (z10) {
            this.j = false;
            setPressed(false);
            drawableStateChanged();
            childAt2 = getChildAt(this.f851f - getFirstVisiblePosition());
            if (childAt2 != null) {
                childAt2.setPressed(false);
            }
        } else {
            this.j = false;
            setPressed(false);
            drawableStateChanged();
            childAt2 = getChildAt(this.f851f - getFirstVisiblePosition());
            if (childAt2 != null) {
                childAt2.setPressed(false);
            }
        }
        if (z10) {
            hVar = this.f855k;
            if (hVar != null) {
                if (hVar.f1331p) {
                    hVar.d();
                }
                hVar.f1331p = false;
            }
            return z10;
        }
        if (this.f855k == null) {
            this.f855k = new androidx.core.widget.h(this);
        }
        androidx.core.widget.h hVar3 = this.f855k;
        boolean z14 = hVar3.f1331p;
        hVar3.f1331p = true;
        hVar3.onTouch(this, motionEvent);
        return z10;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Drawable selector;
        Rect rect = this.f847a;
        if (!rect.isEmpty() && (selector = getSelector()) != null) {
            selector.setBounds(rect);
            selector.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        if (this.f856l != null) {
            return;
        }
        super.drawableStateChanged();
        p1 p1Var = this.f852g;
        if (p1Var != null) {
            p1Var.f820b = true;
        }
        Drawable selector = getSelector();
        if (selector != null && this.j && isPressed()) {
            selector.setState(getDrawableState());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean hasFocus() {
        return this.f854i || super.hasFocus();
    }

    @Override // android.view.View
    public final boolean hasWindowFocus() {
        return this.f854i || super.hasWindowFocus();
    }

    @Override // android.view.View
    public final boolean isFocused() {
        return this.f854i || super.isFocused();
    }

    @Override // android.view.View
    public final boolean isInTouchMode() {
        return (this.f854i && this.f853h) || super.isInTouchMode();
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.f856l = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.f856l == null) {
            q1 q1Var = new q1(this, 0);
            this.f856l = q1Var;
            post(q1Var);
        }
        boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
        if (actionMasked != 9 && actionMasked != 7) {
            setSelection(-1);
            return zOnHoverEvent;
        }
        int iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        if (iPointToPosition != -1 && iPointToPosition != getSelectedItemPosition()) {
            View childAt = getChildAt(iPointToPosition - getFirstVisiblePosition());
            if (childAt.isEnabled()) {
                requestFocus();
                if (n1.d) {
                    try {
                        n1.f804a.invoke(this, Integer.valueOf(iPointToPosition), childAt, Boolean.FALSE, -1, -1);
                        n1.f805b.invoke(this, Integer.valueOf(iPointToPosition));
                        n1.f806c.invoke(this, Integer.valueOf(iPointToPosition));
                    } catch (IllegalAccessException e10) {
                        e10.printStackTrace();
                    } catch (InvocationTargetException e11) {
                        e11.printStackTrace();
                    }
                } else {
                    setSelectionFromTop(iPointToPosition, childAt.getTop() - getTop());
                }
            }
            Drawable selector = getSelector();
            if (selector != null && this.j && isPressed()) {
                selector.setState(getDrawableState());
            }
        }
        return zOnHoverEvent;
    }

    @Override // android.widget.AbsListView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f851f = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        q1 q1Var = this.f856l;
        if (q1Var != null) {
            r1 r1Var = (r1) q1Var.f839b;
            r1Var.f856l = null;
            r1Var.removeCallbacks(q1Var);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setListSelectionHidden(boolean z10) {
        this.f853h = z10;
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        p1 p1Var = null;
        if (drawable != null) {
            p1 p1Var2 = new p1();
            Drawable drawable2 = p1Var2.f819a;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            p1Var2.f819a = drawable;
            drawable.setCallback(p1Var2);
            p1Var2.f820b = true;
            p1Var = p1Var2;
        }
        this.f852g = p1Var;
        super.setSelector(p1Var);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.f848b = rect.left;
        this.f849c = rect.top;
        this.d = rect.right;
        this.f850e = rect.bottom;
    }
}
