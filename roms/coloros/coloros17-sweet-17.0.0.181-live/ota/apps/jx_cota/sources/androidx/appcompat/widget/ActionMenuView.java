package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.view.menu.MenuView;

/* JADX INFO: loaded from: classes.dex */
public class ActionMenuView extends LinearLayoutCompat implements MenuBuilder.ItemInvoker, MenuView {
    static final int GENERATED_ITEM_PADDING = 4;
    static final int MIN_CELL_SIZE = 56;
    private static final String TAG = "ActionMenuView";
    private MenuPresenter.Callback mActionMenuPresenterCallback;
    private boolean mFormatItems;
    private int mFormatItemsWidth;
    private int mGeneratedItemPadding;
    private MenuBuilder mMenu;
    MenuBuilder.Callback mMenuBuilderCallback;
    private int mMinCellSize;
    v mOnMenuItemClickListener;
    private Context mPopupContext;
    private int mPopupTheme;
    private q mPresenter;
    private boolean mReserveOverflow;

    public ActionMenuView(Context context) {
        this(context, null);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004c  */
    public static int measureChildForCells(View view, int i7, int i10, int i11, int i12) {
        int i13;
        t tVar = (t) view.getLayoutParams();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i11) - i12, View.MeasureSpec.getMode(i11));
        ActionMenuItemView actionMenuItemView = view instanceof ActionMenuItemView ? (ActionMenuItemView) view : null;
        boolean z10 = actionMenuItemView != null && actionMenuItemView.hasText();
        if (i10 > 0) {
            i13 = 2;
            if (!z10 || i10 >= 2) {
                view.measure(View.MeasureSpec.makeMeasureSpec(i10 * i7, Integer.MIN_VALUE), iMakeMeasureSpec);
                int measuredWidth = view.getMeasuredWidth();
                int i14 = measuredWidth / i7;
                if (measuredWidth % i7 != 0) {
                    i14++;
                }
                if (!z10 || i14 >= 2) {
                    i13 = i14;
                }
            } else {
                i13 = 0;
            }
        } else {
            i13 = 0;
        }
        tVar.d = !tVar.f860a && z10;
        tVar.f861b = i13;
        view.measure(View.MeasureSpec.makeMeasureSpec(i7 * i13, 1073741824), iMakeMeasureSpec);
        return i13;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof t;
    }

    public void dismissPopupMenus() {
        q qVar = this.mPresenter;
        if (qVar != null) {
            qVar.h();
            i iVar = qVar.f831l;
            if (iVar != null) {
                iVar.dismiss();
            }
        }
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    public t generateOverflowButtonLayoutParams() {
        t tVarGenerateDefaultLayoutParams = generateDefaultLayoutParams();
        tVarGenerateDefaultLayoutParams.f860a = true;
        return tVarGenerateDefaultLayoutParams;
    }

    public Menu getMenu() {
        if (this.mMenu == null) {
            Context context = getContext();
            MenuBuilder menuBuilder = new MenuBuilder(context);
            this.mMenu = menuBuilder;
            menuBuilder.setCallback(new u(this));
            q qVar = new q(context);
            this.mPresenter = qVar;
            qVar.d = true;
            qVar.f825e = true;
            MenuPresenter.Callback sVar = this.mActionMenuPresenterCallback;
            if (sVar == null) {
                sVar = new s();
            }
            qVar.setCallback(sVar);
            this.mMenu.addMenuPresenter(this.mPresenter, this.mPopupContext);
            this.mPresenter.l(this);
        }
        return this.mMenu;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        q qVar = this.mPresenter;
        m mVar = qVar.f822a;
        if (mVar != null) {
            return mVar.getDrawable();
        }
        if (qVar.f824c) {
            return qVar.f823b;
        }
        return null;
    }

    public int getPopupTheme() {
        return this.mPopupTheme;
    }

    @Override // androidx.appcompat.view.menu.MenuView
    public int getWindowAnimations() {
        return 0;
    }

    public boolean hasSupportDividerBeforeChildAt(int i7) {
        boolean zNeedsDividerAfter = false;
        if (i7 == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i7 - 1);
        KeyEvent.Callback childAt2 = getChildAt(i7);
        if (i7 < getChildCount() && (childAt instanceof r)) {
            zNeedsDividerAfter = ((r) childAt).needsDividerAfter();
        }
        return (i7 <= 0 || !(childAt2 instanceof r)) ? zNeedsDividerAfter : ((r) childAt2).needsDividerBefore() | zNeedsDividerAfter;
    }

    public boolean hideOverflowMenu() {
        q qVar = this.mPresenter;
        return qVar != null && qVar.h();
    }

    @Override // androidx.appcompat.view.menu.MenuView
    public void initialize(MenuBuilder menuBuilder) {
        this.mMenu = menuBuilder;
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder.ItemInvoker
    public boolean invokeItem(MenuItemImpl menuItemImpl) {
        return this.mMenu.performItemAction(menuItemImpl, 0);
    }

    public boolean isOverflowMenuShowPending() {
        q qVar = this.mPresenter;
        if (qVar != null) {
            return qVar.f832m != null || qVar.i();
        }
        return false;
    }

    public boolean isOverflowMenuShowing() {
        q qVar = this.mPresenter;
        return qVar != null && qVar.i();
    }

    public boolean isOverflowReserved() {
        return this.mReserveOverflow;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        q qVar = this.mPresenter;
        if (qVar != null) {
            qVar.updateMenuView(false);
            if (this.mPresenter.i()) {
                this.mPresenter.h();
                this.mPresenter.m();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        dismissPopupMenus();
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i7, int i10, int i11, int i12) {
        int width;
        int paddingLeft;
        if (!this.mFormatItems) {
            super.onLayout(z10, i7, i10, i11, i12);
            return;
        }
        int childCount = getChildCount();
        int i13 = (i12 - i10) / 2;
        int dividerWidth = getDividerWidth();
        int i14 = i11 - i7;
        int paddingRight = (i14 - getPaddingRight()) - getPaddingLeft();
        boolean z11 = getLayoutDirection() == 1;
        int i15 = 0;
        int i16 = 0;
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = getChildAt(i17);
            if (childAt.getVisibility() != 8) {
                t tVar = (t) childAt.getLayoutParams();
                if (tVar.f860a) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (hasSupportDividerBeforeChildAt(i17)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (z11) {
                        paddingLeft = getPaddingLeft() + ((LinearLayout.LayoutParams) tVar).leftMargin;
                        width = paddingLeft + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((LinearLayout.LayoutParams) tVar).rightMargin;
                        paddingLeft = width - measuredWidth;
                    }
                    int i18 = i13 - (measuredHeight / 2);
                    childAt.layout(paddingLeft, i18, width, measuredHeight + i18);
                    paddingRight -= measuredWidth;
                    i15 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((LinearLayout.LayoutParams) tVar).leftMargin) + ((LinearLayout.LayoutParams) tVar).rightMargin;
                    hasSupportDividerBeforeChildAt(i17);
                    i16++;
                }
            }
        }
        if (childCount == 1 && i15 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i19 = (i14 / 2) - (measuredWidth2 / 2);
            int i20 = i13 - (measuredHeight2 / 2);
            childAt2.layout(i19, i20, measuredWidth2 + i19, measuredHeight2 + i20);
            return;
        }
        int i21 = i16 - (i15 ^ 1);
        int iMax = Math.max(0, i21 > 0 ? paddingRight / i21 : 0);
        if (z11) {
            int width2 = getWidth() - getPaddingRight();
            for (int i22 = 0; i22 < childCount; i22++) {
                View childAt3 = getChildAt(i22);
                t tVar2 = (t) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !tVar2.f860a) {
                    int i23 = width2 - ((LinearLayout.LayoutParams) tVar2).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i24 = i13 - (measuredHeight3 / 2);
                    childAt3.layout(i23 - measuredWidth3, i24, i23, measuredHeight3 + i24);
                    width2 = i23 - ((measuredWidth3 + ((LinearLayout.LayoutParams) tVar2).leftMargin) + iMax);
                }
            }
            return;
        }
        int paddingLeft2 = getPaddingLeft();
        for (int i25 = 0; i25 < childCount; i25++) {
            View childAt4 = getChildAt(i25);
            t tVar3 = (t) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !tVar3.f860a) {
                int i26 = paddingLeft2 + ((LinearLayout.LayoutParams) tVar3).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i27 = i13 - (measuredHeight4 / 2);
                childAt4.layout(i26, i27, i26 + measuredWidth4, measuredHeight4 + i27);
                paddingLeft2 = measuredWidth4 + ((LinearLayout.LayoutParams) tVar3).rightMargin + iMax + i26;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r3v47 */
    /* JADX WARN: Type inference failed for: r3v48, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v62 */
    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    public void onMeasure(int i7, int i10) {
        boolean z10;
        ?? r5;
        MenuBuilder menuBuilder;
        boolean z11 = this.mFormatItems;
        boolean z12 = View.MeasureSpec.getMode(i7) == 1073741824;
        this.mFormatItems = z12;
        if (z11 != z12) {
            this.mFormatItemsWidth = 0;
        }
        int size = View.MeasureSpec.getSize(i7);
        if (this.mFormatItems && (menuBuilder = this.mMenu) != null && size != this.mFormatItemsWidth) {
            this.mFormatItemsWidth = size;
            menuBuilder.onItemsChanged(true);
        }
        int childCount = getChildCount();
        if (!this.mFormatItems || childCount <= 0) {
            for (int i11 = 0; i11 < childCount; i11++) {
                t tVar = (t) getChildAt(i11).getLayoutParams();
                ((LinearLayout.LayoutParams) tVar).rightMargin = 0;
                ((LinearLayout.LayoutParams) tVar).leftMargin = 0;
            }
            super.onMeasure(i7, i10);
            return;
        }
        int mode = View.MeasureSpec.getMode(i10);
        int size2 = View.MeasureSpec.getSize(i7);
        int size3 = View.MeasureSpec.getSize(i10);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i10, paddingBottom, -2);
        int i12 = size2 - paddingRight;
        int i13 = this.mMinCellSize;
        int i14 = i12 / i13;
        int i15 = i12 % i13;
        if (i14 == 0) {
            setMeasuredDimension(i12, 0);
            return;
        }
        int i16 = (i15 / i14) + i13;
        int childCount2 = getChildCount();
        int iMax = 0;
        int i17 = 0;
        int iMax2 = 0;
        int i18 = 0;
        boolean z13 = false;
        int i19 = 0;
        long j = 0;
        while (i18 < childCount2) {
            View childAt = getChildAt(i18);
            int i20 = size3;
            if (childAt.getVisibility() != 8) {
                boolean z14 = childAt instanceof ActionMenuItemView;
                i17++;
                if (z14) {
                    int i21 = this.mGeneratedItemPadding;
                    r5 = 0;
                    childAt.setPadding(i21, 0, i21, 0);
                } else {
                    r5 = 0;
                }
                t tVar2 = (t) childAt.getLayoutParams();
                tVar2.f864f = r5;
                tVar2.f862c = r5;
                tVar2.f861b = r5;
                tVar2.d = r5;
                ((LinearLayout.LayoutParams) tVar2).leftMargin = r5;
                ((LinearLayout.LayoutParams) tVar2).rightMargin = r5;
                tVar2.f863e = z14 && ((ActionMenuItemView) childAt).hasText();
                int iMeasureChildForCells = measureChildForCells(childAt, i16, tVar2.f860a ? 1 : i14, childMeasureSpec, paddingBottom);
                iMax2 = Math.max(iMax2, iMeasureChildForCells);
                if (tVar2.d) {
                    i19++;
                }
                if (tVar2.f860a) {
                    z13 = true;
                }
                i14 -= iMeasureChildForCells;
                iMax = Math.max(iMax, childAt.getMeasuredHeight());
                if (iMeasureChildForCells == 1) {
                    j |= (long) (1 << i18);
                }
            }
            i18++;
            size3 = i20;
        }
        int i22 = size3;
        char c5 = 2;
        boolean z15 = z13 && i17 == 2;
        boolean z16 = false;
        while (true) {
            if (i19 <= 0 || i14 <= 0) {
                break;
            }
            int i23 = Integer.MAX_VALUE;
            long j3 = 0;
            char c10 = c5;
            int i24 = 0;
            int i25 = 0;
            while (i24 < childCount2) {
                int i26 = i24;
                t tVar3 = (t) getChildAt(i24).getLayoutParams();
                boolean z17 = z15;
                if (tVar3.d) {
                    int i27 = tVar3.f861b;
                    if (i27 < i23) {
                        j3 = 1 << i26;
                        i23 = i27;
                        i25 = 1;
                    } else if (i27 == i23) {
                        j3 |= 1 << i26;
                        i25++;
                    }
                }
                i24 = i26 + 1;
                z15 = z17;
            }
            boolean z18 = z15;
            j |= j3;
            if (i25 > i14) {
                break;
            }
            int i28 = i23 + 1;
            int i29 = 0;
            while (i29 < childCount2) {
                View childAt2 = getChildAt(i29);
                t tVar4 = (t) childAt2.getLayoutParams();
                boolean z19 = z13;
                long j4 = 1 << i29;
                if ((j3 & j4) == 0) {
                    if (tVar4.f861b == i28) {
                        j |= j4;
                    }
                    i29 = i29;
                } else {
                    if (!z18 || !tVar4.f863e) {
                        z10 = true;
                    } else if (i14 == 1) {
                        int i30 = this.mGeneratedItemPadding;
                        z10 = true;
                        childAt2.setPadding(i30 + i16, 0, i30, 0);
                    } else {
                        z10 = true;
                    }
                    tVar4.f861b++;
                    tVar4.f864f = z10;
                    i14--;
                }
                i29++;
                z13 = z19;
            }
            c5 = c10;
            z15 = z18;
            z16 = true;
        }
        boolean z20 = !z13 && i17 == 1;
        if (i14 > 0 && j != 0 && (i14 < i17 - 1 || z20 || iMax2 > 1)) {
            float fBitCount = Long.bitCount(j);
            if (!z20) {
                if ((j & 1) != 0 && !((t) getChildAt(0).getLayoutParams()).f863e) {
                    fBitCount -= 0.5f;
                }
                int i31 = childCount2 - 1;
                if ((j & ((long) (1 << i31))) != 0 && !((t) getChildAt(i31).getLayoutParams()).f863e) {
                    fBitCount -= 0.5f;
                }
            }
            int i32 = fBitCount > 0.0f ? (int) ((i14 * i16) / fBitCount) : 0;
            for (int i33 = 0; i33 < childCount2; i33++) {
                if ((j & ((long) (1 << i33))) != 0) {
                    View childAt3 = getChildAt(i33);
                    t tVar5 = (t) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        tVar5.f862c = i32;
                        tVar5.f864f = true;
                        if (i33 == 0 && !tVar5.f863e) {
                            ((LinearLayout.LayoutParams) tVar5).leftMargin = (-i32) / 2;
                        }
                        z16 = true;
                    } else if (tVar5.f860a) {
                        tVar5.f862c = i32;
                        tVar5.f864f = true;
                        ((LinearLayout.LayoutParams) tVar5).rightMargin = (-i32) / 2;
                        z16 = true;
                    } else {
                        if (i33 != 0) {
                            ((LinearLayout.LayoutParams) tVar5).leftMargin = i32 / 2;
                        }
                        if (i33 != childCount2 - 1) {
                            ((LinearLayout.LayoutParams) tVar5).rightMargin = i32 / 2;
                        }
                    }
                }
            }
        }
        if (z16) {
            for (int i34 = 0; i34 < childCount2; i34++) {
                View childAt4 = getChildAt(i34);
                t tVar6 = (t) childAt4.getLayoutParams();
                if (tVar6.f864f) {
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((tVar6.f861b * i16) + tVar6.f862c, 1073741824), childMeasureSpec);
                }
            }
        }
        setMeasuredDimension(i12, mode != 1073741824 ? iMax : i22);
    }

    public MenuBuilder peekMenu() {
        return this.mMenu;
    }

    public void setExpandedActionViewsExclusive(boolean z10) {
        this.mPresenter.f829i = z10;
    }

    public void setMenuCallbacks(MenuPresenter.Callback callback, MenuBuilder.Callback callback2) {
        this.mActionMenuPresenterCallback = callback;
        this.mMenuBuilderCallback = callback2;
    }

    public void setOnMenuItemClickListener(v vVar) {
        this.mOnMenuItemClickListener = vVar;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        q qVar = this.mPresenter;
        m mVar = qVar.f822a;
        if (mVar != null) {
            mVar.setImageDrawable(drawable);
        } else {
            qVar.f824c = true;
            qVar.f823b = drawable;
        }
    }

    public void setOverflowReserved(boolean z10) {
        this.mReserveOverflow = z10;
    }

    public void setPopupTheme(int i7) {
        if (this.mPopupTheme != i7) {
            this.mPopupTheme = i7;
            if (i7 == 0) {
                this.mPopupContext = getContext();
            } else {
                this.mPopupContext = new ContextThemeWrapper(getContext(), i7);
            }
        }
    }

    public void setPresenter(q qVar) {
        this.mPresenter = qVar;
        qVar.l(this);
    }

    public boolean showOverflowMenu() {
        q qVar = this.mPresenter;
        return qVar != null && qVar.m();
    }

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBaselineAligned(false);
        float f2 = context.getResources().getDisplayMetrics().density;
        this.mMinCellSize = (int) (56.0f * f2);
        this.mGeneratedItemPadding = (int) (f2 * 4.0f);
        this.mPopupContext = context;
        this.mPopupTheme = 0;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public t generateDefaultLayoutParams() {
        t tVar = new t(-2, -2);
        tVar.f860a = false;
        ((LinearLayout.LayoutParams) tVar).gravity = 16;
        return tVar;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public t generateLayoutParams(AttributeSet attributeSet) {
        return new t(getContext(), attributeSet);
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public t generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        t tVar;
        if (layoutParams != null) {
            if (layoutParams instanceof t) {
                t tVar2 = (t) layoutParams;
                tVar = new t(tVar2);
                tVar.f860a = tVar2.f860a;
            } else {
                tVar = new t(layoutParams);
            }
            if (((LinearLayout.LayoutParams) tVar).gravity <= 0) {
                ((LinearLayout.LayoutParams) tVar).gravity = 16;
            }
            return tVar;
        }
        return generateDefaultLayoutParams();
    }
}
