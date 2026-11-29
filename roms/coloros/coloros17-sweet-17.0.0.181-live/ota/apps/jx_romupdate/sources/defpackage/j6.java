package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.widget.AbsListView;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.oplus.romupdate.R;
import java.lang.invoke.VarHandle;
import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class j6 extends ListView {
    public final Rect a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public final Field g;
    public i6 h;
    public boolean i;
    public final boolean j;
    public boolean k;
    public n9 l;
    public w3 m;

    public j6(Context context, boolean z) {
        super(context, null, R.attr.dropDownListViewStyle);
        this.a = new Rect();
        this.b = 0;
        this.c = 0;
        this.d = 0;
        this.e = 0;
        this.j = z;
        setCacheColorHint(0);
        try {
            Field declaredField = AbsListView.class.getDeclaredField("mIsChildViewEnabled");
            this.g = declaredField;
            declaredField.setAccessible(true);
        } catch (NoSuchFieldException e) {
            e.printStackTrace();
        }
    }

    public final int a(int i, int i2) {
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
        int i3 = 0;
        View view = null;
        for (int i4 = 0; i4 < count; i4++) {
            int itemViewType = adapter.getItemViewType(i4);
            if (itemViewType != i3) {
                view = null;
                i3 = itemViewType;
            }
            view = adapter.getView(i4, view, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            int i5 = layoutParams.height;
            view.measure(i, i5 > 0 ? View.MeasureSpec.makeMeasureSpec(i5, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0));
            view.forceLayout();
            if (i4 > 0) {
                measuredHeight += dividerHeight;
            }
            measuredHeight += view.getMeasuredHeight();
            if (measuredHeight >= i2) {
                return i2;
            }
        }
        return measuredHeight;
    }

    /* JADX WARN: Code duplicated, block: B:67:0x012d  */
    /* JADX WARN: Code duplicated, block: B:69:0x0143  */
    /* JADX WARN: Code duplicated, block: B:72:0x014a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x014c  */
    /* JADX WARN: Code duplicated, block: B:75:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:76:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:78:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:8:0x0015  */
    public final boolean b(MotionEvent motionEvent, int i) {
        boolean z;
        View childAt;
        View childAt2;
        n9 n9Var;
        int actionMasked = motionEvent.getActionMasked();
        boolean z2 = false;
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                z = true;
            } else if (actionMasked != 3) {
                z = true;
            } else {
                z = false;
            }
            if (z || z2) {
                this.k = false;
                setPressed(false);
                drawableStateChanged();
                childAt2 = getChildAt(this.f - getFirstVisiblePosition());
                if (childAt2 != null) {
                    childAt2.setPressed(false);
                }
            }
            n9Var = this.l;
            if (z) {
                if (n9Var == null) {
                    n9 n9Var2 = new n9();
                    v3 v3Var = new v3();
                    v3Var.e = Long.MIN_VALUE;
                    v3Var.g = -1L;
                    v3Var.f = 0L;
                    n9Var2.a = v3Var;
                    n9Var2.b = new AccelerateInterpolator();
                    float[] fArr = {0.0f, 0.0f};
                    n9Var2.e = fArr;
                    float[] fArr2 = {Float.MAX_VALUE, Float.MAX_VALUE};
                    n9Var2.f = fArr2;
                    float[] fArr3 = {0.0f, 0.0f};
                    n9Var2.i = fArr3;
                    float[] fArr4 = {0.0f, 0.0f};
                    n9Var2.j = fArr4;
                    float[] fArr5 = {Float.MAX_VALUE, Float.MAX_VALUE};
                    n9Var2.k = fArr5;
                    n9Var2.c = this;
                    float f = Resources.getSystem().getDisplayMetrics().density;
                    float f2 = ((int) ((1575.0f * f) + 0.5f)) / 1000.0f;
                    fArr5[0] = f2;
                    fArr5[1] = f2;
                    float f3 = ((int) ((f * 315.0f) + 0.5f)) / 1000.0f;
                    fArr4[0] = f3;
                    fArr4[1] = f3;
                    n9Var2.g = 1;
                    fArr2[0] = Float.MAX_VALUE;
                    fArr2[1] = Float.MAX_VALUE;
                    fArr[0] = 0.2f;
                    fArr[1] = 0.2f;
                    fArr3[0] = 0.001f;
                    fArr3[1] = 0.001f;
                    n9Var2.h = n9.r;
                    v3Var.a = 500;
                    v3Var.b = 500;
                    n9Var2.q = this;
                    VarHandle.storeStoreFence();
                    this.l = n9Var2;
                }
                n9 n9Var3 = this.l;
                boolean z3 = n9Var3.p;
                n9Var3.p = true;
                n9Var3.onTouch(this, motionEvent);
            } else if (n9Var != null) {
                if (n9Var.p) {
                    n9Var.d();
                }
                n9Var.p = false;
            }
            return z;
        }
        z = false;
        int iFindPointerIndex = motionEvent.findPointerIndex(i);
        if (iFindPointerIndex < 0) {
            z = false;
        } else {
            int x = (int) motionEvent.getX(iFindPointerIndex);
            int y = (int) motionEvent.getY(iFindPointerIndex);
            int iPointToPosition = pointToPosition(x, y);
            if (iPointToPosition == -1) {
                z2 = true;
            } else {
                View childAt3 = getChildAt(iPointToPosition - getFirstVisiblePosition());
                float f4 = x;
                float f5 = y;
                this.k = true;
                drawableHotspotChanged(f4, f5);
                if (!isPressed()) {
                    setPressed(true);
                }
                layoutChildren();
                int i2 = this.f;
                if (i2 != -1 && (childAt = getChildAt(i2 - getFirstVisiblePosition())) != null && childAt != childAt3 && childAt.isPressed()) {
                    childAt.setPressed(false);
                }
                this.f = iPointToPosition;
                childAt3.drawableHotspotChanged(f4 - childAt3.getLeft(), f5 - childAt3.getTop());
                if (!childAt3.isPressed()) {
                    childAt3.setPressed(true);
                }
                Drawable selector = getSelector();
                boolean z4 = (selector == null || iPointToPosition == -1) ? false : true;
                if (z4) {
                    selector.setVisible(false, false);
                }
                Field field = this.g;
                int left = childAt3.getLeft();
                int top = childAt3.getTop();
                int right = childAt3.getRight();
                int bottom = childAt3.getBottom();
                Rect rect = this.a;
                rect.set(left, top, right, bottom);
                rect.left -= this.b;
                rect.top -= this.c;
                rect.right += this.d;
                rect.bottom += this.e;
                try {
                    boolean z5 = field.getBoolean(this);
                    if (childAt3.isEnabled() != z5) {
                        field.set(this, Boolean.valueOf(!z5));
                        if (iPointToPosition != -1) {
                            refreshDrawableState();
                        }
                    }
                } catch (IllegalAccessException e) {
                    e.printStackTrace();
                }
                if (z4) {
                    float fExactCenterX = rect.exactCenterX();
                    float fExactCenterY = rect.exactCenterY();
                    selector.setVisible(getVisibility() == 0, false);
                    selector.setHotspot(fExactCenterX, fExactCenterY);
                }
                Drawable selector2 = getSelector();
                if (selector2 != null && iPointToPosition != -1) {
                    selector2.setHotspot(f4, f5);
                }
                i6 i6Var = this.h;
                if (i6Var != null) {
                    i6Var.b = false;
                }
                refreshDrawableState();
                if (actionMasked == 1) {
                    performItemClick(childAt3, iPointToPosition, getItemIdAtPosition(iPointToPosition));
                }
                z = true;
                z2 = false;
            }
        }
        if (z) {
            this.k = false;
            setPressed(false);
            drawableStateChanged();
            childAt2 = getChildAt(this.f - getFirstVisiblePosition());
            if (childAt2 != null) {
                childAt2.setPressed(false);
            }
        } else {
            this.k = false;
            setPressed(false);
            drawableStateChanged();
            childAt2 = getChildAt(this.f - getFirstVisiblePosition());
            if (childAt2 != null) {
                childAt2.setPressed(false);
            }
        }
        n9Var = this.l;
        if (z) {
            if (n9Var == null) {
                n9 n9Var4 = new n9();
                v3 v3Var2 = new v3();
                v3Var2.e = Long.MIN_VALUE;
                v3Var2.g = -1L;
                v3Var2.f = 0L;
                n9Var4.a = v3Var2;
                n9Var4.b = new AccelerateInterpolator();
                float[] fArr6 = {0.0f, 0.0f};
                n9Var4.e = fArr6;
                float[] fArr7 = {Float.MAX_VALUE, Float.MAX_VALUE};
                n9Var4.f = fArr7;
                float[] fArr8 = {0.0f, 0.0f};
                n9Var4.i = fArr8;
                float[] fArr9 = {0.0f, 0.0f};
                n9Var4.j = fArr9;
                float[] fArr10 = {Float.MAX_VALUE, Float.MAX_VALUE};
                n9Var4.k = fArr10;
                n9Var4.c = this;
                float f6 = Resources.getSystem().getDisplayMetrics().density;
                float f7 = ((int) ((1575.0f * f6) + 0.5f)) / 1000.0f;
                fArr10[0] = f7;
                fArr10[1] = f7;
                float f8 = ((int) ((f6 * 315.0f) + 0.5f)) / 1000.0f;
                fArr9[0] = f8;
                fArr9[1] = f8;
                n9Var4.g = 1;
                fArr7[0] = Float.MAX_VALUE;
                fArr7[1] = Float.MAX_VALUE;
                fArr6[0] = 0.2f;
                fArr6[1] = 0.2f;
                fArr8[0] = 0.001f;
                fArr8[1] = 0.001f;
                n9Var4.h = n9.r;
                v3Var2.a = 500;
                v3Var2.b = 500;
                n9Var4.q = this;
                VarHandle.storeStoreFence();
                this.l = n9Var4;
            }
            n9 n9Var5 = this.l;
            boolean z6 = n9Var5.p;
            n9Var5.p = true;
            n9Var5.onTouch(this, motionEvent);
        } else if (n9Var != null) {
            if (n9Var.p) {
                n9Var.d();
            }
            n9Var.p = false;
        }
        return z;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Drawable selector;
        Rect rect = this.a;
        if (!rect.isEmpty() && (selector = getSelector()) != null) {
            selector.setBounds(rect);
            selector.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        if (this.m != null) {
            return;
        }
        super.drawableStateChanged();
        i6 i6Var = this.h;
        if (i6Var != null) {
            i6Var.b = true;
        }
        Drawable selector = getSelector();
        if (selector != null && this.k && isPressed()) {
            selector.setState(getDrawableState());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean hasFocus() {
        return this.j || super.hasFocus();
    }

    @Override // android.view.View
    public final boolean hasWindowFocus() {
        return this.j || super.hasWindowFocus();
    }

    @Override // android.view.View
    public final boolean isFocused() {
        return this.j || super.isFocused();
    }

    @Override // android.view.View
    public final boolean isInTouchMode() {
        return (this.j && this.i) || super.isInTouchMode();
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.m = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.m == null) {
            w3 w3Var = new w3(2);
            w3Var.b = this;
            VarHandle.storeStoreFence();
            this.m = w3Var;
            post(w3Var);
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
                setSelectionFromTop(iPointToPosition, childAt.getTop() - getTop());
            }
            Drawable selector = getSelector();
            if (selector != null && this.k && isPressed()) {
                selector.setState(getDrawableState());
            }
        }
        return zOnHoverEvent;
    }

    @Override // android.widget.AbsListView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        w3 w3Var = this.m;
        if (w3Var != null) {
            j6 j6Var = (j6) w3Var.b;
            j6Var.m = null;
            j6Var.removeCallbacks(w3Var);
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.AbsListView
    public final void setSelector(Drawable drawable) {
        i6 i6Var = null;
        if (drawable != null) {
            i6 i6Var2 = new i6();
            Drawable drawable2 = i6Var2.a;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            i6Var2.a = drawable;
            drawable.setCallback(i6Var2);
            i6Var2.b = true;
            i6Var = i6Var2;
        }
        this.h = i6Var;
        super.setSelector(i6Var);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.b = rect.left;
        this.c = rect.top;
        this.d = rect.right;
        this.e = rect.bottom;
    }
}
