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
import com.allawn.cryptography.util.cbor.CborTagType;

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
    t mOnMenuItemClickListener;
    private Context mPopupContext;
    private int mPopupTheme;
    private o mPresenter;
    private boolean mReserveOverflow;

    public ActionMenuView(Context context) {
        this(context, null);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004c  */
    public static int measureChildForCells(View view, int i9, int i10, int i11, int i12) {
        int i13;
        r rVar = (r) view.getLayoutParams();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i11) - i12, View.MeasureSpec.getMode(i11));
        ActionMenuItemView actionMenuItemView = view instanceof ActionMenuItemView ? (ActionMenuItemView) view : null;
        boolean z10 = actionMenuItemView != null && actionMenuItemView.hasText();
        if (i10 > 0) {
            i13 = 2;
            if (!z10 || i10 >= 2) {
                view.measure(View.MeasureSpec.makeMeasureSpec(i10 * i9, Integer.MIN_VALUE), iMakeMeasureSpec);
                int measuredWidth = view.getMeasuredWidth();
                int i14 = measuredWidth / i9;
                if (measuredWidth % i9 != 0) {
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
        rVar.d = !rVar.f853a && z10;
        rVar.f854b = i13;
        view.measure(View.MeasureSpec.makeMeasureSpec(i9 * i13, 1073741824), iMakeMeasureSpec);
        return i13;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof r;
    }

    public void dismissPopupMenus() {
        o oVar = this.mPresenter;
        if (oVar != null) {
            oVar.h();
            g gVar = oVar.f830r;
            if (gVar != null) {
                gVar.dismiss();
            }
        }
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    public r generateOverflowButtonLayoutParams() {
        r rVarGenerateDefaultLayoutParams = generateDefaultLayoutParams();
        rVarGenerateDefaultLayoutParams.f853a = true;
        return rVarGenerateDefaultLayoutParams;
    }

    public Menu getMenu() {
        if (this.mMenu == null) {
            Context context = getContext();
            MenuBuilder menuBuilder = new MenuBuilder(context);
            this.mMenu = menuBuilder;
            menuBuilder.setCallback(new s(this));
            o oVar = new o(context);
            this.mPresenter = oVar;
            oVar.d = true;
            oVar.f823e = true;
            MenuPresenter.Callback qVar = this.mActionMenuPresenterCallback;
            if (qVar == null) {
                qVar = new q();
            }
            oVar.setCallback(qVar);
            this.mMenu.addMenuPresenter(this.mPresenter, this.mPopupContext);
            this.mPresenter.l(this);
        }
        return this.mMenu;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        o oVar = this.mPresenter;
        k kVar = oVar.f821a;
        if (kVar != null) {
            return kVar.getDrawable();
        }
        if (oVar.c) {
            return oVar.f822b;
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

    public boolean hasSupportDividerBeforeChildAt(int i9) {
        boolean zNeedsDividerAfter = false;
        if (i9 == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i9 - 1);
        KeyEvent.Callback childAt2 = getChildAt(i9);
        if (i9 < getChildCount() && (childAt instanceof p)) {
            zNeedsDividerAfter = ((p) childAt).needsDividerAfter();
        }
        return (i9 <= 0 || !(childAt2 instanceof p)) ? zNeedsDividerAfter : zNeedsDividerAfter | ((p) childAt2).needsDividerBefore();
    }

    public boolean hideOverflowMenu() {
        o oVar = this.mPresenter;
        return oVar != null && oVar.h();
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
        o oVar = this.mPresenter;
        return oVar != null && (oVar.f831s != null || oVar.i());
    }

    public boolean isOverflowMenuShowing() {
        o oVar = this.mPresenter;
        return oVar != null && oVar.i();
    }

    public boolean isOverflowReserved() {
        return this.mReserveOverflow;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        o oVar = this.mPresenter;
        if (oVar != null) {
            oVar.updateMenuView(false);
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
    public void onLayout(boolean z10, int i9, int i10, int i11, int i12) {
        int width;
        int paddingLeft;
        if (!this.mFormatItems) {
            super.onLayout(z10, i9, i10, i11, i12);
            return;
        }
        int childCount = getChildCount();
        int i13 = (i12 - i10) / 2;
        int dividerWidth = getDividerWidth();
        int i14 = i11 - i9;
        int paddingRight = (i14 - getPaddingRight()) - getPaddingLeft();
        boolean zA = c4.a(this);
        int i15 = 0;
        int i16 = 0;
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = getChildAt(i17);
            if (childAt.getVisibility() != 8) {
                r rVar = (r) childAt.getLayoutParams();
                if (rVar.f853a) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (hasSupportDividerBeforeChildAt(i17)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (zA) {
                        paddingLeft = getPaddingLeft() + ((LinearLayout.LayoutParams) rVar).leftMargin;
                        width = paddingLeft + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((LinearLayout.LayoutParams) rVar).rightMargin;
                        paddingLeft = width - measuredWidth;
                    }
                    int i18 = i13 - (measuredHeight / 2);
                    childAt.layout(paddingLeft, i18, width, measuredHeight + i18);
                    paddingRight -= measuredWidth;
                    i15 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((LinearLayout.LayoutParams) rVar).leftMargin) + ((LinearLayout.LayoutParams) rVar).rightMargin;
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
        if (zA) {
            int width2 = getWidth() - getPaddingRight();
            for (int i22 = 0; i22 < childCount; i22++) {
                View childAt3 = getChildAt(i22);
                r rVar2 = (r) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !rVar2.f853a) {
                    int i23 = width2 - ((LinearLayout.LayoutParams) rVar2).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i24 = i13 - (measuredHeight3 / 2);
                    childAt3.layout(i23 - measuredWidth3, i24, i23, measuredHeight3 + i24);
                    width2 = i23 - ((measuredWidth3 + ((LinearLayout.LayoutParams) rVar2).leftMargin) + iMax);
                }
            }
            return;
        }
        int paddingLeft2 = getPaddingLeft();
        for (int i25 = 0; i25 < childCount; i25++) {
            View childAt4 = getChildAt(i25);
            r rVar3 = (r) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !rVar3.f853a) {
                int i26 = paddingLeft2 + ((LinearLayout.LayoutParams) rVar3).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i27 = i13 - (measuredHeight4 / 2);
                childAt4.layout(i26, i27, i26 + measuredWidth4, measuredHeight4 + i27);
                paddingLeft2 = measuredWidth4 + ((LinearLayout.LayoutParams) rVar3).rightMargin + iMax + i26;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v28 */
    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    public void onMeasure(int i9, int i10) {
        int i11;
        boolean z10;
        boolean z11;
        ?? r6;
        MenuBuilder menuBuilder;
        boolean z12 = this.mFormatItems;
        boolean z13 = View.MeasureSpec.getMode(i9) == 1073741824;
        this.mFormatItems = z13;
        if (z12 != z13) {
            this.mFormatItemsWidth = 0;
        }
        int size = View.MeasureSpec.getSize(i9);
        if (this.mFormatItems && (menuBuilder = this.mMenu) != null && size != this.mFormatItemsWidth) {
            this.mFormatItemsWidth = size;
            menuBuilder.onItemsChanged(true);
        }
        int childCount = getChildCount();
        if (!this.mFormatItems || childCount <= 0) {
            for (int i12 = 0; i12 < childCount; i12++) {
                r rVar = (r) getChildAt(i12).getLayoutParams();
                ((LinearLayout.LayoutParams) rVar).rightMargin = 0;
                ((LinearLayout.LayoutParams) rVar).leftMargin = 0;
            }
            super.onMeasure(i9, i10);
            return;
        }
        int mode = View.MeasureSpec.getMode(i10);
        int size2 = View.MeasureSpec.getSize(i9);
        int size3 = View.MeasureSpec.getSize(i10);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i10, paddingBottom, -2);
        int i13 = size2 - paddingRight;
        int i14 = this.mMinCellSize;
        int i15 = i13 / i14;
        int i16 = i13 % i14;
        if (i15 == 0) {
            setMeasuredDimension(i13, 0);
            return;
        }
        int i17 = (i16 / i15) + i14;
        int childCount2 = getChildCount();
        int iMax = 0;
        int i18 = 0;
        int iMax2 = 0;
        int i19 = 0;
        int i20 = 0;
        boolean z14 = false;
        long j2 = 0;
        while (i20 < childCount2) {
            View childAt = getChildAt(i20);
            int i21 = size3;
            int i22 = i13;
            if (childAt.getVisibility() != 8) {
                boolean z15 = childAt instanceof ActionMenuItemView;
                int i23 = i18 + 1;
                if (z15) {
                    int i24 = this.mGeneratedItemPadding;
                    r6 = 0;
                    childAt.setPadding(i24, 0, i24, 0);
                } else {
                    r6 = 0;
                }
                r rVar2 = (r) childAt.getLayoutParams();
                rVar2.f856f = r6;
                rVar2.c = r6;
                rVar2.f854b = r6;
                rVar2.d = r6;
                ((LinearLayout.LayoutParams) rVar2).leftMargin = r6;
                ((LinearLayout.LayoutParams) rVar2).rightMargin = r6;
                rVar2.f855e = z15 && ((ActionMenuItemView) childAt).hasText();
                int iMeasureChildForCells = measureChildForCells(childAt, i17, rVar2.f853a ? 1 : i15, childMeasureSpec, paddingBottom);
                iMax2 = Math.max(iMax2, iMeasureChildForCells);
                if (rVar2.d) {
                    i19++;
                }
                if (rVar2.f853a) {
                    z14 = true;
                }
                i15 -= iMeasureChildForCells;
                iMax = Math.max(iMax, childAt.getMeasuredHeight());
                if (iMeasureChildForCells == 1) {
                    j2 |= (long) (1 << i20);
                }
                i18 = i23;
            }
            i20++;
            size3 = i21;
            i13 = i22;
        }
        int i25 = i13;
        int i26 = size3;
        boolean z16 = z14 && i18 == 2;
        boolean z17 = false;
        while (true) {
            if (i19 <= 0 || i15 <= 0) {
                i11 = iMax;
                z10 = z17;
                break;
            }
            int i27 = CborTagType.MAX_VALUE;
            int i28 = 0;
            int i29 = 0;
            long j3 = 0;
            while (i28 < childCount2) {
                int i30 = iMax;
                r rVar3 = (r) getChildAt(i28).getLayoutParams();
                boolean z18 = z17;
                if (rVar3.d) {
                    int i31 = rVar3.f854b;
                    if (i31 < i27) {
                        j3 = 1 << i28;
                        i27 = i31;
                        i29 = 1;
                    } else if (i31 == i27) {
                        j3 |= 1 << i28;
                        i29++;
                    }
                }
                i28++;
                z17 = z18;
                iMax = i30;
            }
            i11 = iMax;
            z10 = z17;
            j2 |= j3;
            if (i29 > i15) {
                break;
            }
            int i32 = i27 + 1;
            int i33 = 0;
            while (i33 < childCount2) {
                View childAt2 = getChildAt(i33);
                r rVar4 = (r) childAt2.getLayoutParams();
                int i34 = i19;
                long j4 = 1 << i33;
                if ((j3 & j4) == 0) {
                    if (rVar4.f854b == i32) {
                        j2 |= j4;
                    }
                    z16 = z16;
                } else {
                    if (z16 && rVar4.f855e && i15 == 1) {
                        int i35 = this.mGeneratedItemPadding;
                        childAt2.setPadding(i35 + i17, 0, i35, 0);
                    }
                    rVar4.f854b++;
                    rVar4.f856f = true;
                    i15--;
                }
                i33++;
                i19 = i34;
                z16 = z16;
            }
            iMax = i11;
            z17 = true;
        }
        boolean z19 = !z14 && i18 == 1;
        if (i15 <= 0 || j2 == 0 || (i15 >= i18 - 1 && !z19 && iMax2 <= 1)) {
            z11 = z10;
        } else {
            float fBitCount = Long.bitCount(j2);
            if (!z19) {
                if ((j2 & 1) != 0 && !((r) getChildAt(0).getLayoutParams()).f855e) {
                    fBitCount -= 0.5f;
                }
                int i36 = childCount2 - 1;
                if ((j2 & ((long) (1 << i36))) != 0 && !((r) getChildAt(i36).getLayoutParams()).f855e) {
                    fBitCount -= 0.5f;
                }
            }
            int i37 = fBitCount > 0.0f ? (int) ((i15 * i17) / fBitCount) : 0;
            boolean z20 = z10;
            for (int i38 = 0; i38 < childCount2; i38++) {
                if ((j2 & ((long) (1 << i38))) != 0) {
                    View childAt3 = getChildAt(i38);
                    r rVar5 = (r) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        rVar5.c = i37;
                        rVar5.f856f = true;
                        if (i38 == 0 && !rVar5.f855e) {
                            ((LinearLayout.LayoutParams) rVar5).leftMargin = (-i37) / 2;
                        }
                        z20 = true;
                    } else if (rVar5.f853a) {
                        rVar5.c = i37;
                        rVar5.f856f = true;
                        ((LinearLayout.LayoutParams) rVar5).rightMargin = (-i37) / 2;
                        z20 = true;
                    } else {
                        if (i38 != 0) {
                            ((LinearLayout.LayoutParams) rVar5).leftMargin = i37 / 2;
                        }
                        if (i38 != childCount2 - 1) {
                            ((LinearLayout.LayoutParams) rVar5).rightMargin = i37 / 2;
                        }
                    }
                }
            }
            z11 = z20;
        }
        if (z11) {
            for (int i39 = 0; i39 < childCount2; i39++) {
                View childAt4 = getChildAt(i39);
                r rVar6 = (r) childAt4.getLayoutParams();
                if (rVar6.f856f) {
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((rVar6.f854b * i17) + rVar6.c, 1073741824), childMeasureSpec);
                }
            }
        }
        setMeasuredDimension(i25, mode != 1073741824 ? i11 : i26);
    }

    public MenuBuilder peekMenu() {
        return this.mMenu;
    }

    public void setExpandedActionViewsExclusive(boolean z10) {
        this.mPresenter.f827i = z10;
    }

    public void setMenuCallbacks(MenuPresenter.Callback callback, MenuBuilder.Callback callback2) {
        this.mActionMenuPresenterCallback = callback;
        this.mMenuBuilderCallback = callback2;
    }

    public void setOnMenuItemClickListener(t tVar) {
        this.mOnMenuItemClickListener = tVar;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        o oVar = this.mPresenter;
        k kVar = oVar.f821a;
        if (kVar != null) {
            kVar.setImageDrawable(drawable);
        } else {
            oVar.c = true;
            oVar.f822b = drawable;
        }
    }

    public void setOverflowReserved(boolean z10) {
        this.mReserveOverflow = z10;
    }

    public void setPopupTheme(int i9) {
        if (this.mPopupTheme != i9) {
            this.mPopupTheme = i9;
            if (i9 == 0) {
                this.mPopupContext = getContext();
            } else {
                this.mPopupContext = new ContextThemeWrapper(getContext(), i9);
            }
        }
    }

    public void setPresenter(o oVar) {
        this.mPresenter = oVar;
        oVar.l(this);
    }

    public boolean showOverflowMenu() {
        o oVar = this.mPresenter;
        return oVar != null && oVar.m();
    }

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBaselineAligned(false);
        float f3 = context.getResources().getDisplayMetrics().density;
        this.mMinCellSize = (int) (56.0f * f3);
        this.mGeneratedItemPadding = (int) (f3 * 4.0f);
        this.mPopupContext = context;
        this.mPopupTheme = 0;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public r generateDefaultLayoutParams() {
        r rVar = new r(-2, -2);
        rVar.f853a = false;
        ((LinearLayout.LayoutParams) rVar).gravity = 16;
        return rVar;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public r generateLayoutParams(AttributeSet attributeSet) {
        return new r(getContext(), attributeSet);
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public r generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        r rVar;
        if (layoutParams != null) {
            if (layoutParams instanceof r) {
                r rVar2 = (r) layoutParams;
                rVar = new r(rVar2);
                rVar.f853a = rVar2.f853a;
            } else {
                rVar = new r(layoutParams);
            }
            if (((LinearLayout.LayoutParams) rVar).gravity <= 0) {
                ((LinearLayout.LayoutParams) rVar).gravity = 16;
            }
            return rVar;
        }
        return generateDefaultLayoutParams();
    }
}
