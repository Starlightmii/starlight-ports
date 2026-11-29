package com.coui.appcompat.toolbar;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.R$string;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.t;
import androidx.appcompat.widget.x3;
import com.support.appcompat.R$style;
import com.support.appcompat.R$styleable;
import com.support.poplist.R$attr;
import com.support.poplist.R$drawable;
import com.support.reddot.R$plurals;
import com.support.toolbar.R$dimen;
import i0.o0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.WeakHashMap;
import x4.d0;
import x4.e0;
import x4.f0;
import x4.u;
import z.n;

/* JADX INFO: loaded from: classes.dex */
public class COUIActionMenuView extends ActionMenuView {
    private static final String EMPTY_TITLE = "";
    private static final int HUNDRED = 100;
    private static final int MAX_TEXT_MENU_ITEM_LINE = 2;
    private static final String OVER_FLOW_MENU_CLASS = "androidx.appcompat.widget.ActionMenuPresenter$OverflowMenuButton";
    private static final String TAG = "COUIActionMenuView";
    private static final int TEN = 10;
    private v5.a mBlurMinAnimLevel;
    private int mEdgeIconItemMargin;
    private int mEdgeTextItemMargin;
    private boolean mEnableAddExtraWidth;
    private z4.a mHintRedDotHelper;
    private int mIconItemHorOffset;
    private boolean mIfInBlurWindow;
    private boolean mIsFixTitleFontSize;
    private boolean mIsSameSide;
    private int mItemSpacing;
    private l.b mItemSpecialColorMap;
    private int mItemVerOffset;
    private l5.b mMaskRippleDrawable;
    private boolean mMaterialEffectOsSupported;
    private MenuBuilder mMenu;
    private int mMenuIconBgRadius;
    private int mMenuIconTopPadding;
    private MenuItemImpl mMenuItem;
    private int mMenuViewPadding;
    private int mNonActionRedDotCount;
    private int mNonActionRedDotSum;
    private PopupWindow.OnDismissListener mOnDismissListener;
    private AdapterView.OnItemClickListener mOnSubMenuItemClickListener;
    private final OpenOverflowRunnable mOpenOverflowRunnable;
    private String mOverFlowButtonDescription;
    private int mOverFlowHorPadding;
    private View mOverFlowMenuButton;
    private int mOverFlowMinWidth;
    private ToolbarMaterialEffectDelegate mOverflowEffectDelegate;
    private ArrayList<f0> mOverflowItems;
    private OverflowMenuListener mOverflowMenuListener;
    public x4.j mOverflowPopup;
    private List<Class<?>> mPresenterClasses;
    private String mRedDotDescription;
    private int mRedDotHorizontalOffset;
    private HashMap<Integer, Integer> mRedDotMap;
    private int mRedDotVerticalOffset;
    private int mRedDotWithBigNumberHorizontalOffset;
    private int mRedDotWithNumberDescriptionId;
    private int mRedDotWithNumberHorizontalOffset;
    private int mRedDotWithNumberVerticalOffset;
    private int mRedDotWithSmallNumberHorizontalOffset;
    private l.b mSubItemSpecialColorMap;
    private ArrayList<f0> mSubMenuList;
    private int mSubPosition;
    private int mTextExtarPadding;
    private int mTextMenuItemHorizontalPadding;
    private int mTextMenuItemMaxWidth;
    private int mToolbarTitleMinWidth;
    private boolean mUseBackgroundBlur;

    public class OpenOverflowRunnable implements Runnable {
        private OpenOverflowRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
            x4.j jVar;
            if (COUIActionMenuView.this.mMenu != null) {
                COUIActionMenuView.this.mMenu.changeMenuMode();
            }
            if (COUIActionMenuView.this.getWindowToken() == null || (jVar = COUIActionMenuView.this.mOverflowPopup) == null || jVar.isShowing()) {
                return;
            }
            COUIActionMenuView cOUIActionMenuView = COUIActionMenuView.this;
            cOUIActionMenuView.mOverflowPopup.p(cOUIActionMenuView.mOverFlowMenuButton, COUIActionMenuView.this.mOverFlowMenuButton.getWidth() / 2, COUIActionMenuView.this.mOverFlowMenuButton.getHeight());
        }
    }

    public interface OverflowMenuListener {
        void onOverflowMenuPreShow(x4.j jVar);
    }

    public COUIActionMenuView(Context context) {
        this(context, null);
    }

    private void configOverflowIconBackground() {
        l5.b bVar = new l5.b(getContext());
        this.mMaskRippleDrawable = bVar;
        bVar.i(l5.b.h(getContext(), 0));
        this.mOverFlowMenuButton.setBackground(this.mMaskRippleDrawable);
        this.mOverFlowMenuButton.setForceDarkAllowed(false);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0034  */
    /* JADX WARN: Code duplicated, block: B:22:0x0039  */
    /* JADX WARN: Code duplicated, block: B:30:0x004b  */
    /* JADX WARN: Code duplicated, block: B:31:0x004e  */
    private void drawRedDot(View view, int i7, Canvas canvas) {
        int i10;
        int iD;
        int i11;
        int i12;
        float x5;
        float f2;
        float f10;
        float f11;
        float x7;
        float x10;
        int i13 = 0;
        if (i7 != -1) {
            i10 = i7 != 0 ? 2 : 1;
        } else {
            i10 = 0;
        }
        if (view != null) {
            z4.a aVar = this.mHintRedDotHelper;
            aVar.getClass();
            if (i10 == 1) {
                iD = aVar.j;
            } else if (i10 == 2) {
                iD = aVar.d(i7);
            } else if (i10 != 3) {
                if (i10 == 4) {
                    iD = aVar.j;
                } else if (i10 != 5) {
                    iD = 0;
                } else {
                    iD = aVar.d(i7);
                }
            } else if (i7 < 10) {
                iD = aVar.f11060g;
            } else {
                iD = i7 < 100 ? aVar.d : aVar.f11058e;
            }
            z4.a aVar2 = this.mHintRedDotHelper;
            aVar2.getClass();
            if (i10 == 1) {
                i13 = aVar2.j;
            } else if (i10 == 2 || i10 == 3) {
                i13 = aVar2.f11061h;
            } else if (i10 == 4) {
                i13 = aVar2.j;
            } else if (i10 == 5) {
                i13 = aVar2.f11061h;
            }
            if (i10 == 1) {
                i11 = this.mRedDotHorizontalOffset;
                i12 = this.mRedDotVerticalOffset;
            } else if (i7 < 10) {
                i11 = this.mRedDotWithSmallNumberHorizontalOffset;
                i12 = this.mRedDotWithNumberVerticalOffset;
            } else if (i7 < 100) {
                i11 = this.mRedDotWithNumberHorizontalOffset;
                i12 = this.mRedDotWithNumberVerticalOffset;
            } else {
                i11 = this.mRedDotWithBigNumberHorizontalOffset;
                i12 = this.mRedDotWithNumberVerticalOffset;
            }
            RectF rectF = new RectF();
            if ((view instanceof ActionMenuItemView) && ((ActionMenuItemView) view).getItemData().getIcon() == null) {
                if (isLayoutRTL()) {
                    x7 = (view.getX() + i11) - this.mMenuViewPadding;
                    x10 = x7 - iD;
                } else {
                    x10 = ((view.getX() + view.getWidth()) - i11) + this.mMenuViewPadding;
                    x7 = iD + x10;
                }
                f11 = (this.mMenuIconTopPadding - i12) + this.mItemVerOffset;
                f10 = i13 + f11;
            } else {
                if (isLayoutRTL()) {
                    x5 = (view.getX() + ((view.getWidth() - this.mMenuIconBgRadius) / 2)) - i11;
                    f2 = iD + x5;
                } else {
                    float x11 = ((view.getX() + view.getWidth()) - ((view.getWidth() - this.mMenuIconBgRadius) / 2)) + i11;
                    x5 = x11 - iD;
                    f2 = x11;
                }
                float y5 = (view.getY() + ((view.getHeight() - this.mMenuIconBgRadius) / 2)) - i12;
                f10 = y5 + i13;
                float f12 = f2;
                f11 = y5;
                x7 = f12;
                x10 = x5;
            }
            rectF.left = x10;
            rectF.top = f11;
            rectF.right = x7;
            rectF.bottom = f10;
            this.mHintRedDotHelper.b(canvas, i10, Integer.valueOf(i7), rectF);
        }
    }

    private void ensureOverflowMenu() {
        if (this.mOverflowPopup == null) {
            Context context = getContext();
            boolean z10 = false;
            if (context != null) {
                TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(R$styleable.COUITheme);
                z10 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUITheme_isCOUITheme, false);
                typedArrayObtainStyledAttributes.recycle();
            }
            if (!z10) {
                Configuration configuration = getContext().getResources().getConfiguration();
                configuration.densityDpi = getContext().getResources().getDisplayMetrics().densityDpi;
                context = new ContextThemeWrapper(getContext().createConfigurationContext(configuration), R$style.Theme_COUI);
            }
            x4.j jVar = new x4.j(context);
            this.mOverflowPopup = jVar;
            boolean z11 = this.mUseBackgroundBlur;
            v5.a aVar = this.mBlurMinAnimLevel;
            jVar.f10559l.f3471n.g(z11, aVar);
            jVar.f10558k.f3471n.g(z11, aVar);
            this.mOverflowPopup.setInputMethodMode(2);
            this.mOverflowPopup.O = this.mOnDismissListener;
            this.mOverflowItems = new ArrayList<>();
        }
    }

    private boolean isLayoutRTL() {
        WeakHashMap weakHashMap = o0.f6329a;
        return getLayoutDirection() == 1;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00d6  */
    private int measureChild(int i7, int i10) {
        int i11;
        COUIActionMenuView cOUIActionMenuView = this;
        if (!cOUIActionMenuView.shouldUseStrictTextMeasure()) {
            int iMeasureChildCollapseMargins = 0;
            for (int i12 = 0; i12 < cOUIActionMenuView.getChildCount(); i12++) {
                iMeasureChildCollapseMargins += cOUIActionMenuView.measureChildCollapseMargins(cOUIActionMenuView.getChildAt(i12), i7, iMeasureChildCollapseMargins, i10, 0);
            }
            return iMeasureChildCollapseMargins;
        }
        int size = View.MeasureSpec.getSize(i7);
        int iMeasureChildCollapseMargins2 = cOUIActionMenuView.mToolbarTitleMinWidth;
        int i13 = 0;
        while (i13 < cOUIActionMenuView.getChildCount()) {
            View childAt = cOUIActionMenuView.getChildAt(i13);
            if (childAt instanceof COUIActionMenuItemView) {
                COUIActionMenuItemView cOUIActionMenuItemView = (COUIActionMenuItemView) childAt;
                if (cOUIActionMenuItemView.isTextMenuItem()) {
                    TextView textView = (TextView) childAt;
                    int iD = q5.a.d(textView, cOUIActionMenuView.mTextMenuItemMaxWidth, cOUIActionMenuView.mTextMenuItemHorizontalPadding * 2);
                    if (i13 == 0) {
                        if (iD <= 2) {
                            cOUIActionMenuItemView.setMaxWidth(cOUIActionMenuView.mTextMenuItemMaxWidth);
                        } else {
                            cOUIActionMenuItemView.setMaxWidth((size - iMeasureChildCollapseMargins2) / 2);
                        }
                        iMeasureChildCollapseMargins2 += cOUIActionMenuView.measureChildCollapseMargins(childAt, i7, ((size - iMeasureChildCollapseMargins2) / 2) + iMeasureChildCollapseMargins2, i10, 0);
                    } else {
                        if (iD <= 2) {
                            cOUIActionMenuItemView.setMaxWidth(cOUIActionMenuView.mTextMenuItemMaxWidth);
                        } else {
                            int i14 = cOUIActionMenuView.mTextMenuItemMaxWidth;
                            int i15 = size - iMeasureChildCollapseMargins2;
                            int i16 = cOUIActionMenuView.mTextMenuItemHorizontalPadding * 2;
                            if (i14 < 0 || i15 < 0) {
                                w4.a.b("COUIChangeTextUtil", "Width should be greater than 0!");
                            } else if (i14 > i15) {
                                w4.a.b("COUIChangeTextUtil", "Max width should be greater than min width!");
                            } else if (i16 < 0) {
                                w4.a.b("COUIChangeTextUtil", "Padding should be greater than 0!");
                            } else {
                                int i17 = i14 - i16;
                                int i18 = i15 - i16;
                                if (i17 < 0) {
                                    w4.a.b("COUIChangeTextUtil", "Min width should be greater than horizontal padding!");
                                } else {
                                    int i19 = (i17 + i18) / 2;
                                    while (i17 <= i18) {
                                        i19 = (i17 + i18) / 2;
                                        int iD2 = q5.a.d(textView, i19, 0);
                                        int i20 = i19 - 1;
                                        int iD3 = q5.a.d(textView, i20, 0);
                                        if (iD2 <= 2 && iD3 > 2) {
                                            break;
                                        }
                                        if (iD3 <= 2) {
                                            i18 = i20;
                                        } else {
                                            i17 = i19 + 1;
                                        }
                                    }
                                    i11 = i19 + i16;
                                }
                                cOUIActionMenuItemView.setMaxWidth(i11);
                            }
                            i11 = 0;
                            cOUIActionMenuItemView.setMaxWidth(i11);
                        }
                        int i21 = iMeasureChildCollapseMargins2;
                        iMeasureChildCollapseMargins2 = i21 + cOUIActionMenuView.measureChildCollapseMargins(childAt, i7, i21, i10, 0);
                    }
                } else {
                    iMeasureChildCollapseMargins2 = iMeasureChildCollapseMargins2;
                }
            } else {
                iMeasureChildCollapseMargins2 = iMeasureChildCollapseMargins2;
            }
            i13++;
            cOUIActionMenuView = this;
        }
        return iMeasureChildCollapseMargins2;
    }

    private int measureChildCollapseMargins(View view, int i7, int i10, int i11, int i12) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i13 = marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
        view.measure(ViewGroup.getChildMeasureSpec(i7, getPaddingRight() + getPaddingLeft() + i13 + i10, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i11, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i12, marginLayoutParams.height));
        return view.getMeasuredWidth() + i13;
    }

    private void resetItemMargin() {
        int i7 = -1;
        int i10 = -1;
        int i11 = 0;
        for (int i12 = 0; i12 < getChildCount(); i12++) {
            if (getChildAt(i12).getVisibility() != 8) {
                i11++;
                if (i11 == 1) {
                    i7 = i12;
                    i10 = i7;
                } else {
                    i10 = i12;
                }
            }
        }
        if (i7 != -1 && !this.mIsSameSide && i11 > 1) {
            View childAt = getChildAt(i7);
            if (childAt instanceof ActionMenuItemView) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
                if (((ActionMenuItemView) childAt).getItemData().getIcon() == null) {
                    if (isLayoutRTL()) {
                        marginLayoutParams.rightMargin = this.mEdgeTextItemMargin;
                    } else {
                        marginLayoutParams.leftMargin = this.mEdgeTextItemMargin;
                    }
                } else if (isLayoutRTL()) {
                    marginLayoutParams.rightMargin = this.mEdgeIconItemMargin;
                } else {
                    marginLayoutParams.leftMargin = this.mEdgeIconItemMargin;
                }
            }
        }
        if (i10 != -1) {
            View childAt2 = getChildAt(i10);
            if (childAt2 instanceof ActionMenuItemView) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) childAt2.getLayoutParams();
                if (((ActionMenuItemView) childAt2).getItemData().getIcon() == null) {
                    if (isLayoutRTL()) {
                        marginLayoutParams2.leftMargin = this.mEdgeTextItemMargin;
                        return;
                    } else {
                        marginLayoutParams2.rightMargin = this.mEdgeTextItemMargin;
                        return;
                    }
                }
                if (isLayoutRTL()) {
                    marginLayoutParams2.leftMargin = this.mEdgeIconItemMargin;
                } else {
                    marginLayoutParams2.rightMargin = this.mEdgeIconItemMargin;
                }
            }
        }
    }

    private String setRedDotDescription(int i7) {
        if (i7 != -1) {
            return i7 != 0 ? getResources().getQuantityString(this.mRedDotWithNumberDescriptionId, i7, Integer.valueOf(i7)) : this.mRedDotDescription;
        }
        return "";
    }

    private boolean shouldUseStrictTextMeasure() {
        if (getChildCount() != 2 || this.mIsSameSide) {
            return false;
        }
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            View childAt = getChildAt(i7);
            if (!(childAt instanceof COUIActionMenuItemView) || !((COUIActionMenuItemView) childAt).isTextMenuItem()) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tryBuildOverflowMenu() {
        d0 d0Var;
        d0 d0Var2;
        ArrayList arrayList;
        Integer num;
        ensureOverflowMenu();
        this.mOverflowItems.clear();
        if (this.mMenu != null) {
            e0 e0Var = new e0();
            e0Var.f10517a = -1;
            boolean z10 = false;
            e0Var.f10518b = 0;
            e0Var.f10519c = -1;
            e0Var.d = -1;
            e0Var.f10520e = true;
            e0Var.f10521f = false;
            e0Var.f10522g = null;
            e0Var.f10524i = null;
            for (int i7 = 0; i7 < this.mMenu.getNonActionItems().size(); i7++) {
                MenuItemImpl menuItemImpl = this.mMenu.getNonActionItems().get(i7);
                this.mMenuItem = menuItemImpl;
                if (menuItemImpl.hasSubMenu()) {
                    arrayList = new ArrayList();
                    SubMenu subMenu = this.mMenuItem.getSubMenu();
                    for (int i10 = 0; i10 < subMenu.size(); i10++) {
                        MenuItem item = subMenu.getItem(i10);
                        e0Var.b();
                        e0Var.f10517a = item.getItemId();
                        e0Var.f10522g = item.getIcon();
                        e0Var.f10523h = item.getTitle() != null ? item.getTitle().toString() : "";
                        e0Var.f10518b = item.getGroupId();
                        e0Var.f10520e = item.isEnabled();
                        arrayList.add(e0Var.a());
                    }
                } else {
                    arrayList = null;
                }
                int iIntValue = (!this.mRedDotMap.containsKey(Integer.valueOf(this.mMenuItem.getItemId())) || (num = this.mRedDotMap.get(Integer.valueOf(this.mMenuItem.getItemId()))) == null) ? -1 : num.intValue();
                e0Var.b();
                e0Var.f10517a = this.mMenuItem.getItemId();
                e0Var.f10522g = this.mMenuItem.getIcon();
                e0Var.f10523h = this.mMenuItem.getTitle() != null ? this.mMenuItem.getTitle().toString() : "";
                e0Var.f10521f = this.mMenuItem.isChecked();
                e0Var.f10518b = this.mMenuItem.getGroupId();
                e0Var.f10519c = iIntValue;
                e0Var.d = iIntValue == -1 ? -1 : 0;
                e0Var.f10524i = arrayList;
                e0Var.f10520e = this.mMenuItem.isEnabled();
                this.mOverflowItems.add(e0Var.a());
            }
            x4.j jVar = this.mOverflowPopup;
            ArrayList<f0> arrayList2 = this.mOverflowItems;
            jVar.getClass();
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                z10 = true;
            }
            if (z10 && x4.j.f(arrayList2)) {
                jVar.f10556h = arrayList2;
                boolean z11 = jVar.f10569v;
                Context context = jVar.f10553e;
                if (z11) {
                    if (jVar.f10565r == null) {
                        jVar.f10565r = new d0(context);
                    }
                    jVar.o(jVar.f10556h, jVar.f10565r);
                } else {
                    if (jVar.f10554f == null) {
                        jVar.f10554f = new u(context);
                    }
                    jVar.n(jVar.f10556h, jVar.f10554f);
                }
            } else {
                Log.e("COUIPopupListWindow", "Error! Item list must not be empty or null!");
            }
            x4.j jVar2 = this.mOverflowPopup;
            boolean z12 = this.mIsFixTitleFontSize;
            jVar2.L = z12;
            u uVar = jVar2.f10554f;
            if (uVar != null) {
                uVar.f10646m = z12;
            }
            u uVar2 = jVar2.f10555g;
            if (uVar2 != null) {
                uVar2.f10646m = z12;
            }
            d0 d0Var3 = jVar2.f10565r;
            if (d0Var3 != null) {
                d0Var3.f10510r = z12;
            }
            d0 d0Var4 = jVar2.f10566s;
            if (d0Var4 != null) {
                d0Var4.f10510r = z12;
            }
            jVar2.f10572y = new AdapterView.OnItemClickListener() { // from class: com.coui.appcompat.toolbar.COUIActionMenuView.2
                @Override // android.widget.AdapterView.OnItemClickListener
                public void onItemClick(AdapterView<?> adapterView, View view, int i11, long j) {
                    if (i11 >= COUIActionMenuView.this.mMenu.getNonActionItems().size()) {
                        StringBuilder sbS = a0.c.s("IndexOutOfBoundsException! position = ", i11, " non action items size = ");
                        sbS.append(COUIActionMenuView.this.mMenu.getNonActionItems().size());
                        sbS.append("popup menu size = ");
                        sbS.append(COUIActionMenuView.this.mOverflowPopup.f10556h.size());
                        w4.a.b(COUIActionMenuView.TAG, sbS.toString());
                        return;
                    }
                    if (((f0) COUIActionMenuView.this.mOverflowItems.get(i11)).f10536k != null) {
                        COUIActionMenuView.this.mMenu.performItemAction(COUIActionMenuView.this.mMenu.getNonActionItems().get(i11), 4);
                        return;
                    }
                    if (COUIActionMenuView.this.mMenu.getNonActionItems().get(i11).getIntent() != null) {
                        COUIActionMenuView.this.mOverflowPopup.R = true;
                    }
                    COUIActionMenuView.this.mMenu.performItemAction(COUIActionMenuView.this.mMenu.getNonActionItems().get(i11), 0);
                    COUIActionMenuView.this.mOverflowPopup.dismiss();
                }
            };
            if (jVar2.f10569v && (d0Var2 = jVar2.f10565r) != null) {
                d0Var2.d = new x4.c(jVar2, 1);
                jVar2.e();
            }
            x4.j jVar3 = this.mOverflowPopup;
            AdapterView.OnItemClickListener onItemClickListener = this.mOnSubMenuItemClickListener;
            if (onItemClickListener == null) {
                jVar3.getClass();
                w4.a.e("COUIPopupListWindow", "set sub menu item click listener = null. caller = " + Log.getStackTraceString(new Throwable()));
            }
            jVar3.f10573z = onItemClickListener;
            if (jVar3.f10569v && (d0Var = jVar3.f10566s) != null) {
                d0Var.d = new x4.c(jVar3, 0);
            }
            OverflowMenuListener overflowMenuListener = this.mOverflowMenuListener;
            if (overflowMenuListener != null) {
                overflowMenuListener.onOverflowMenuPreShow(this.mOverflowPopup);
            }
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i7, ViewGroup.LayoutParams layoutParams) {
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate;
        view.setHapticFeedbackEnabled(false);
        x3.a(view, "");
        if (((t) layoutParams).f860a) {
            this.mOverFlowMenuButton = view;
            if (this.mMaterialEffectOsSupported) {
                ToolbarMaterialHelper.applyIconButtonSize(view);
                this.mOverflowEffectDelegate = ToolbarMaterialEffectDelegate.forToolbarButton(this.mOverFlowMenuButton);
            } else {
                configOverflowIconBackground();
                layoutParams.height = -1;
                this.mOverFlowMenuButton.setMinimumWidth(this.mOverFlowMinWidth);
                View view2 = this.mOverFlowMenuButton;
                view2.setPadding(this.mOverFlowHorPadding, view2.getPaddingTop(), this.mOverFlowHorPadding, this.mOverFlowMenuButton.getPaddingBottom());
                this.mOverFlowMenuButton.setOnTouchListener(null);
            }
            this.mOverFlowMenuButton.setLongClickable(false);
            view.setOnClickListener(new View.OnClickListener() { // from class: com.coui.appcompat.toolbar.COUIActionMenuView.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view3) {
                    COUIActionMenuView.this.tryBuildOverflowMenu();
                    COUIActionMenuView cOUIActionMenuView = COUIActionMenuView.this;
                    cOUIActionMenuView.post(cOUIActionMenuView.mOpenOverflowRunnable);
                }
            });
            if (!x1.d.v(getContext()) && (toolbarMaterialEffectDelegate = this.mOverflowEffectDelegate) != null) {
                toolbarMaterialEffectDelegate.setBlurOn(!this.mIfInBlurWindow);
                if (this.mIfInBlurWindow) {
                    this.mOverFlowMenuButton.setBackgroundColor(-1);
                } else {
                    this.mOverFlowMenuButton.setBackgroundColor(0);
                }
            }
        }
        if (view instanceof COUIActionMenuItemView) {
            ((COUIActionMenuItemView) view).setIfInBlurWindow(this.mIfInBlurWindow);
        }
        super.addView(view, i7, layoutParams);
        if (this.mMaterialEffectOsSupported) {
            return;
        }
        configMenuItemViewAlignment();
    }

    public void clearRedDotInfo() {
        this.mNonActionRedDotSum = 0;
        this.mNonActionRedDotCount = 0;
        this.mRedDotMap.clear();
        postInvalidate();
    }

    public void configMenuItemViewAlignment() {
        if (getParent() instanceof COUIToolbar) {
            this.mIsSameSide = !((COUIToolbar) getParent()).getIsTitleCenterStyle();
        } else {
            this.mIsSameSide = true;
        }
        if (!this.mIsSameSide) {
            View view = null;
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = getChildAt(childCount);
                if (childAt instanceof ActionMenuItemView) {
                    if (view != null) {
                        childAt.setTextAlignment(5);
                        view.setTextAlignment(6);
                    } else {
                        childAt.setTextAlignment(6);
                    }
                    view = childAt;
                }
            }
            return;
        }
        int i7 = 0;
        for (int childCount2 = getChildCount() - 1; childCount2 >= 0; childCount2--) {
            View childAt2 = getChildAt(childCount2);
            if (childAt2 instanceof ActionMenuItemView) {
                i7++;
                childAt2.setTextAlignment(4);
            }
        }
        if (i7 == 1 && (getChildAt(0) instanceof COUIActionMenuItemView)) {
            COUIActionMenuItemView cOUIActionMenuItemView = (COUIActionMenuItemView) getChildAt(0);
            if (cOUIActionMenuItemView.isTextMenuItem()) {
                cOUIActionMenuItemView.setTextAlignment(6);
            }
        }
    }

    @Override // androidx.appcompat.widget.ActionMenuView
    public void dismissPopupMenus() {
        x4.j jVar = this.mOverflowPopup;
        if (jVar != null) {
            jVar.dismiss();
        }
        super.dismissPopupMenus();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            View childAt = getChildAt(i7);
            if (this.mRedDotMap.containsKey(Integer.valueOf(childAt.getId()))) {
                Integer num = this.mRedDotMap.get(Integer.valueOf(childAt.getId()));
                drawRedDot(childAt, num == null ? 0 : num.intValue(), canvas);
            }
            if (((t) childAt.getLayoutParams()).f860a && this.mRedDotMap.size() > 0) {
                int i10 = this.mNonActionRedDotCount == 0 ? -1 : this.mNonActionRedDotSum;
                drawRedDot(childAt, i10, canvas);
                childAt.setContentDescription(TextUtils.isEmpty(setRedDotDescription(i10)) ? this.mOverFlowButtonDescription : this.mOverFlowButtonDescription + "," + setRedDotDescription(i10));
            }
        }
    }

    @Override // androidx.appcompat.widget.ActionMenuView
    public Menu getMenu() {
        MenuBuilder menuBuilder = (MenuBuilder) super.getMenu();
        this.mMenu = menuBuilder;
        return menuBuilder;
    }

    public View getOverFlowMenuButton() {
        return this.mOverFlowMenuButton;
    }

    public x4.j getOverflowPopupWindow() {
        return this.mOverflowPopup;
    }

    @Override // androidx.appcompat.widget.ActionMenuView, androidx.appcompat.view.menu.MenuView
    public void initialize(MenuBuilder menuBuilder) {
        this.mMenu = menuBuilder;
        super.initialize(menuBuilder);
    }

    @Override // androidx.appcompat.widget.ActionMenuView, androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i7, int i10, int i11, int i12) {
        int childCount = getChildCount();
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 0; i15 < childCount; i15++) {
            if (getChildAt(i15).getVisibility() != 8) {
                i14++;
            }
        }
        boolean z11 = getLayoutDirection() == 1;
        int i16 = (i12 - i10) / 2;
        if (this.mIsSameSide) {
            if (z11) {
                int width = getWidth() - getPaddingRight();
                while (i13 < childCount) {
                    View childAt = getChildAt(i13);
                    t tVar = (t) childAt.getLayoutParams();
                    if (childAt.getVisibility() != 8) {
                        int i17 = width - ((LinearLayout.LayoutParams) tVar).rightMargin;
                        int measuredWidth = childAt.getMeasuredWidth();
                        int measuredHeight = childAt.getMeasuredHeight();
                        int i18 = i16 - (measuredHeight / 2);
                        childAt.layout(i17 - measuredWidth, i18, i17, measuredHeight + i18);
                        width = i17 - ((measuredWidth + ((LinearLayout.LayoutParams) tVar).leftMargin) + this.mItemSpacing);
                    }
                    i13++;
                }
                return;
            }
            int paddingLeft = getPaddingLeft();
            while (i13 < childCount) {
                View childAt2 = getChildAt(i13);
                t tVar2 = (t) childAt2.getLayoutParams();
                if (childAt2.getVisibility() != 8) {
                    int i19 = paddingLeft + ((LinearLayout.LayoutParams) tVar2).leftMargin;
                    int measuredWidth2 = childAt2.getMeasuredWidth();
                    int measuredHeight2 = childAt2.getMeasuredHeight();
                    int i20 = i16 - (measuredHeight2 / 2);
                    childAt2.layout(i19, i20, i19 + measuredWidth2, measuredHeight2 + i20);
                    paddingLeft = measuredWidth2 + ((LinearLayout.LayoutParams) tVar2).rightMargin + this.mItemSpacing + i19;
                }
                i13++;
            }
            return;
        }
        if (z11) {
            int paddingLeft2 = getPaddingLeft();
            boolean z12 = true;
            for (int i21 = childCount - 1; i21 >= 0; i21--) {
                View childAt3 = getChildAt(i21);
                t tVar3 = (t) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8) {
                    paddingLeft2 += ((LinearLayout.LayoutParams) tVar3).leftMargin;
                    if (z12) {
                        if ((childAt3 instanceof TextView) && !TextUtils.isEmpty(((TextView) childAt3).getText())) {
                            paddingLeft2 += this.mTextExtarPadding;
                        }
                        z12 = false;
                    }
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i22 = i16 - (measuredHeight3 / 2);
                    if (i21 != 0 || i14 <= 1) {
                        childAt3.layout(paddingLeft2, i22, paddingLeft2 + measuredWidth3, measuredHeight3 + i22);
                        paddingLeft2 = measuredWidth3 + ((LinearLayout.LayoutParams) tVar3).rightMargin + this.mItemSpacing + paddingLeft2;
                    } else {
                        int width2 = ((getWidth() - getPaddingRight()) - ((LinearLayout.LayoutParams) tVar3).rightMargin) - measuredWidth3;
                        if ((childAt3 instanceof TextView) && !TextUtils.isEmpty(((TextView) childAt3).getText())) {
                            width2 -= this.mMenuViewPadding;
                        }
                        childAt3.layout(width2, i22, measuredWidth3 + width2, measuredHeight3 + i22);
                    }
                }
            }
            return;
        }
        int width3 = getWidth() - getPaddingRight();
        boolean z13 = true;
        for (int i23 = childCount - 1; i23 >= 0; i23--) {
            View childAt4 = getChildAt(i23);
            t tVar4 = (t) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8) {
                width3 -= ((LinearLayout.LayoutParams) tVar4).rightMargin;
                if (z13) {
                    if ((childAt4 instanceof TextView) && !TextUtils.isEmpty(((TextView) childAt4).getText())) {
                        width3 -= this.mTextExtarPadding;
                    }
                    z13 = false;
                }
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i24 = i16 - (measuredHeight4 / 2);
                if (i23 != 0 || i14 <= 1) {
                    childAt4.layout(width3 - measuredWidth4, i24, width3, measuredHeight4 + i24);
                    width3 -= (measuredWidth4 + ((LinearLayout.LayoutParams) tVar4).leftMargin) + this.mItemSpacing;
                } else {
                    int paddingLeft3 = getPaddingLeft() + ((LinearLayout.LayoutParams) tVar4).leftMargin;
                    if ((childAt4 instanceof TextView) && !TextUtils.isEmpty(((TextView) childAt4).getText())) {
                        paddingLeft3 += this.mMenuViewPadding;
                    }
                    childAt4.layout(paddingLeft3, i24, measuredWidth4 + paddingLeft3, measuredHeight4 + i24);
                }
            }
        }
    }

    @Override // androidx.appcompat.widget.ActionMenuView, androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    public void onMeasure(int i7, int i10) {
        if (this.mMenu == null) {
            super.onMeasure(i7, i10);
            return;
        }
        this.mIsSameSide = true;
        if ((getParent() instanceof COUIToolbar) && ((COUIToolbar) getParent()).getIsTitleCenterStyle()) {
            this.mIsSameSide = false;
        }
        setPadding(0, getPaddingTop(), 0, getPaddingBottom());
        WeakHashMap weakHashMap = o0.f6329a;
        boolean z10 = getLayoutDirection() == 1;
        int size = View.MeasureSpec.getSize(i7);
        View.MeasureSpec.getSize(i10);
        resetItemMargin();
        int iMeasureChild = measureChild(i7, i10);
        int measuredHeight = 0;
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getMeasuredHeight() > measuredHeight) {
                measuredHeight = childAt.getMeasuredHeight();
            }
        }
        if (this.mIsSameSide) {
            int childCount = getChildCount();
            if (childCount > 0) {
                int i12 = 0;
                int i13 = -1;
                for (int i14 = 0; i14 < childCount; i14++) {
                    if (getChildAt(i14).getVisibility() != 8) {
                        i12++;
                        i13 = i14;
                    }
                }
                int i15 = ((i12 - 1) * this.mItemSpacing) + iMeasureChild;
                if (i13 != -1) {
                    View childAt2 = getChildAt(i13);
                    if ((childAt2 instanceof TextView) && !TextUtils.isEmpty(((TextView) childAt2).getText())) {
                        i15 += this.mTextExtarPadding;
                    }
                }
                size = i15;
            } else {
                size = 0;
            }
            if (z10) {
                setPadding(getPaddingLeft(), getPaddingTop(), 0, getPaddingBottom());
            }
        }
        setMeasuredDimension(size, measuredHeight);
    }

    public void refresh() {
        x4.j jVar = this.mOverflowPopup;
        if (jVar != null) {
            Context context = jVar.f10553e;
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R$attr.couiPopupWindowBackground});
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
            typedArrayObtainStyledAttributes.recycle();
            if (drawable == null) {
                Resources resources = context.getResources();
                int i7 = R$drawable.coui_popup_window_background;
                Resources.Theme theme = context.getTheme();
                ThreadLocal threadLocal = n.f10869a;
                drawable = z.h.a(resources, i7, theme);
            }
            if (drawable != null) {
                jVar.f10558k.setBackground(drawable.getConstantState().newDrawable());
                jVar.f10559l.setBackground(drawable.getConstantState().newDrawable());
            }
        }
        l5.b bVar = this.mMaskRippleDrawable;
        if (bVar != null) {
            bVar.a(getContext());
        }
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate = this.mOverflowEffectDelegate;
        if (toolbarMaterialEffectDelegate != null) {
            toolbarMaterialEffectDelegate.refreshRipple(getContext());
        }
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (childAt instanceof COUIActionMenuItemView) {
                ((COUIActionMenuItemView) childAt).refresh();
            }
        }
    }

    public void setBlurMinAnimLevel(v5.a aVar) {
        this.mBlurMinAnimLevel = aVar;
    }

    public void setDismissMenuWithWindowAnimation(boolean z10) {
        ensureOverflowMenu();
        this.mOverflowPopup.R = z10;
    }

    @Deprecated
    public void setEnableAddExtraWidth(boolean z10) {
    }

    public void setIfInBlurWindow(boolean z10) {
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate;
        if (this.mIfInBlurWindow != z10) {
            this.mIfInBlurWindow = z10;
            if (getChildCount() > 0) {
                for (int i7 = 0; i7 < getChildCount(); i7++) {
                    View childAt = getChildAt(i7);
                    if (childAt instanceof COUIActionMenuItemView) {
                        ((COUIActionMenuItemView) childAt).setIfInBlurWindow(this.mIfInBlurWindow);
                    }
                }
            }
            if (x1.d.v(getContext()) || (toolbarMaterialEffectDelegate = this.mOverflowEffectDelegate) == null) {
                return;
            }
            toolbarMaterialEffectDelegate.setBlurOn(!this.mIfInBlurWindow);
            if (this.mIfInBlurWindow) {
                this.mOverFlowMenuButton.setBackgroundColor(-1);
            } else {
                this.mOverFlowMenuButton.setBackgroundColor(0);
            }
        }
    }

    @Deprecated
    public void setIsFixTitleFontSize(boolean z10) {
        this.mIsFixTitleFontSize = z10;
    }

    @Deprecated
    public void setItemSpecialColor(int i7, int i10) {
    }

    public void setMenuItemGap(boolean z10) {
        int childCount = getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            if (childAt instanceof COUIActionMenuItemView) {
                ((COUIActionMenuItemView) childAt).setItemWithGap(z10);
            }
        }
    }

    public void setOnSubMenuItemClickListener(AdapterView.OnItemClickListener onItemClickListener) {
        this.mOnSubMenuItemClickListener = onItemClickListener;
    }

    public void setOverflowMenuListener(OverflowMenuListener overflowMenuListener) {
        this.mOverflowMenuListener = overflowMenuListener;
    }

    @Override // androidx.appcompat.widget.ActionMenuView
    public void setOverflowReserved(boolean z10) {
        super.setOverflowReserved(z10);
        x4.j jVar = this.mOverflowPopup;
        if (jVar == null || !jVar.isShowing()) {
            return;
        }
        if (this.mMenu.getNonActionItems().isEmpty()) {
            this.mOverflowPopup.dismiss();
        } else {
            tryBuildOverflowMenu();
        }
    }

    public void setPopupWindowOnDismissListener(PopupWindow.OnDismissListener onDismissListener) {
        this.mOnDismissListener = onDismissListener;
    }

    public void setRedDot(int i7, int i10) {
        MenuBuilder menuBuilder = this.mMenu;
        if (menuBuilder == null) {
            Log.e(TAG, "The MenuBuilder is null");
            return;
        }
        menuBuilder.flagActionItems();
        MenuItemImpl menuItemImpl = (MenuItemImpl) this.mMenu.findItem(i7);
        if (menuItemImpl == null) {
            return;
        }
        if (i10 != -1) {
            if (!menuItemImpl.isActionButton()) {
                if (this.mRedDotMap.containsKey(Integer.valueOf(i7))) {
                    Integer num = this.mRedDotMap.get(Integer.valueOf(i7));
                    this.mNonActionRedDotSum = (this.mNonActionRedDotSum + i10) - (num != null ? num.intValue() : 0);
                } else {
                    this.mNonActionRedDotCount++;
                    this.mNonActionRedDotSum += i10;
                }
            }
            this.mRedDotMap.put(Integer.valueOf(i7), Integer.valueOf(i10));
        } else if (this.mRedDotMap.containsKey(Integer.valueOf(i7))) {
            if (!menuItemImpl.isActionButton()) {
                int i11 = this.mNonActionRedDotCount;
                this.mNonActionRedDotCount = i11 - (i11 == 0 ? 0 : 1);
                Integer num2 = this.mRedDotMap.get(Integer.valueOf(i7));
                this.mNonActionRedDotSum -= num2 != null ? num2.intValue() : 0;
            }
            this.mRedDotMap.remove(Integer.valueOf(i7));
        }
        CharSequence title = menuItemImpl.getTitle();
        if (i10 != -1) {
            title = ((Object) title) + "," + setRedDotDescription(i10);
        }
        menuItemImpl.setContentDescription(title);
        postInvalidate();
    }

    @Deprecated
    public void setSubItemSpecialColor(int i7, int i10) {
    }

    @Deprecated
    public void setSubMenuClickListener(x4.n nVar) {
        this.mOnSubMenuItemClickListener = nVar;
    }

    @Deprecated
    public void setSubMenuList(ArrayList<f0> arrayList, int i7) {
    }

    public void setUseBackgroundBlur(boolean z10) {
        this.mUseBackgroundBlur = z10;
    }

    @Override // androidx.appcompat.widget.ActionMenuView
    public boolean showOverflowMenu() {
        View view;
        Activity activityD = v5.f.d(getContext());
        if ((activityD != null && (activityD.isFinishing() || activityD.isDestroyed())) || this.mOverflowPopup == null || (view = this.mOverFlowMenuButton) == null || view.getParent() == null) {
            return false;
        }
        tryBuildOverflowMenu();
        post(this.mOpenOverflowRunnable);
        return true;
    }

    public COUIActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mOpenOverflowRunnable = new OpenOverflowRunnable();
        this.mMenu = null;
        this.mPresenterClasses = new ArrayList();
        this.mIsSameSide = true;
        this.mMenuViewPadding = 0;
        this.mSubMenuList = null;
        this.mSubPosition = -1;
        this.mEnableAddExtraWidth = true;
        this.mOverflowMenuListener = null;
        this.mUseBackgroundBlur = false;
        this.mBlurMinAnimLevel = v5.a.MID_END;
        this.mIfInBlurWindow = false;
        this.mMaterialEffectOsSupported = false;
        this.mOverFlowMinWidth = getResources().getDimensionPixelSize(R$dimen.coui_action_menu_item_min_width);
        this.mOverFlowHorPadding = getResources().getDimensionPixelSize(R$dimen.overflow_button_padding_horizontal);
        this.mEdgeIconItemMargin = getResources().getDimensionPixelSize(R$dimen.toolbar_edge_icon_menu_item_margin);
        this.mIconItemHorOffset = getResources().getDimensionPixelSize(R$dimen.toolbar_icon_item_horizontal_offset);
        this.mItemVerOffset = getResources().getDimensionPixelSize(R$dimen.toolbar_item_vertical_offset);
        this.mItemSpacing = getResources().getDimensionPixelSize(R$dimen.coui_actionbar_menuitemview_item_spacing);
        this.mRedDotMap = new HashMap<>();
        this.mRedDotHorizontalOffset = getResources().getDimensionPixelSize(R$dimen.coui_toolbar_menu_red_dot_horizontal_offset);
        this.mRedDotVerticalOffset = getResources().getDimensionPixelSize(R$dimen.coui_toolbar_menu_red_dot_vertical_offset);
        this.mRedDotWithNumberVerticalOffset = getResources().getDimensionPixelSize(R$dimen.coui_toolbar_menu_red_dot_with_number_vertical_offset);
        this.mRedDotWithNumberHorizontalOffset = getResources().getDimensionPixelSize(R$dimen.coui_toolbar_menu_red_dot_with_number_horizontal_offset);
        this.mRedDotWithSmallNumberHorizontalOffset = getResources().getDimensionPixelSize(R$dimen.coui_toolbar_menu_red_dot_with_small_number_horizontal_offset);
        this.mRedDotWithBigNumberHorizontalOffset = getResources().getDimensionPixelSize(R$dimen.coui_toolbar_menu_red_dot_with_big_number_horizontal_offset);
        this.mMenuIconTopPadding = getResources().getDimensionPixelSize(R$dimen.coui_toolbar_menu_icon_top_padding);
        this.mHintRedDotHelper = new z4.a(getContext(), null, com.support.reddot.R$styleable.COUIHintRedDot, 0, com.support.reddot.R$style.Widget_COUI_COUIHintRedDot_Small);
        this.mOverFlowButtonDescription = getResources().getString(R$string.abc_action_menu_overflow_description);
        this.mRedDotDescription = getResources().getString(com.support.reddot.R$string.red_dot_description);
        this.mRedDotWithNumberDescriptionId = R$plurals.red_dot_with_number_description;
        this.mMenuIconBgRadius = getResources().getDimensionPixelSize(R$dimen.coui_toolbar_menu_bg_radius);
        this.mTextMenuItemMaxWidth = context.getResources().getDimensionPixelSize(R$dimen.coui_action_bar_text_menu_item_max_width);
        this.mToolbarTitleMinWidth = context.getResources().getDimensionPixelSize(R$dimen.coui_toolbar_title_min_width);
        this.mTextMenuItemHorizontalPadding = context.getResources().getDimensionPixelSize(R$dimen.coui_toolbar_text_menu_bg_padding_horizontal);
        this.mMaterialEffectOsSupported = ToolbarMaterialHelper.isMaterialEffectOsSupported();
    }

    public void dismissPopupMenus(boolean z10) {
        x4.j jVar = this.mOverflowPopup;
        if (jVar != null) {
            if (z10) {
                jVar.dismiss();
            } else {
                jVar.q();
            }
        }
    }
}
