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
import androidx.appcompat.widget.c4;
import androidx.appcompat.widget.r;
import androidx.appcompat.widget.z3;
import androidx.core.view.f0;
import androidx.core.view.t0;
import com.coui.appcompat.poplist.a0;
import com.coui.appcompat.poplist.m0;
import com.coui.appcompat.poplist.n0;
import com.coui.appcompat.poplist.o0;
import com.coui.appcompat.poplist.q;
import com.coui.appcompat.uiutil.AnimLevel;
import com.support.appcompat.R$style;
import com.support.appcompat.R$styleable;
import com.support.poplist.R$attr;
import com.support.poplist.R$drawable;
import com.support.reddot.R$plurals;
import com.support.toolbar.R$dimen;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class COUIActionMenuView extends ActionMenuView {
    private static final String EMPTY_TITLE = "";
    private static final int FULL_ALPHA = 255;
    private static final int HUNDRED = 100;
    private static final int MAX_TEXT_MENU_ITEM_LINE = 2;
    private static final String OVER_FLOW_MENU_CLASS = "androidx.appcompat.widget.ActionMenuPresenter$OverflowMenuButton";
    private static final String TAG = "COUIActionMenuView";
    private static final int TEN = 10;
    private AnimLevel mBlurMinAnimLevel;
    private int mEdgeIconItemMargin;
    private int mEdgeTextItemMargin;
    private boolean mEnableAddExtraWidth;
    private g2.a mHintRedDotHelper;
    private int mIconItemHorOffset;
    private boolean mIsFixTitleFontSize;
    private boolean mIsSameSide;
    private int mItemSpacing;
    private k.b mItemSpecialColorMap;
    private int mItemVerOffset;
    private s2.b mMaskRippleDrawable;
    private boolean mMaterialEffectOsSupported;
    private int mMaterialType;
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
    private ArrayList<o0> mOverflowItems;
    private OverflowMenuListener mOverflowMenuListener;
    public com.coui.appcompat.poplist.m mOverflowPopup;
    private com.coui.appcompat.a mPendingItemBlurParams;
    private boolean mPendingItemIsDrawableMaterialEffect;
    private int mPendingItemNonBlurFallbackColor;
    private List<Class<?>> mPresenterClasses;
    private String mRedDotDescription;
    private boolean mRedDotDirty;
    private int mRedDotHorizontalOffset;
    private HashMap<Integer, Integer> mRedDotMap;
    private int mRedDotVerticalOffset;
    private int mRedDotWithBigNumberHorizontalOffset;
    private int mRedDotWithNumberDescriptionId;
    private int mRedDotWithNumberHorizontalOffset;
    private int mRedDotWithNumberVerticalOffset;
    private int mRedDotWithSmallNumberHorizontalOffset;
    private k.b mSubItemSpecialColorMap;
    private ArrayList<o0> mSubMenuList;
    private int mSubPosition;
    private int mTextExtarPadding;
    private int mTextMenuItemHorizontalPadding;
    private int mTextMenuItemMaxWidth;
    private int mToolbarTitleMinWidth;
    private boolean mUseBackgroundBlur;
    private int mUseMaterialEffectAttr;

    public class OpenOverflowRunnable implements Runnable {
        private OpenOverflowRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
            com.coui.appcompat.poplist.m mVar;
            if (COUIActionMenuView.this.mMenu != null) {
                COUIActionMenuView.this.mMenu.changeMenuMode();
            }
            if (COUIActionMenuView.this.getWindowToken() == null || (mVar = COUIActionMenuView.this.mOverflowPopup) == null || mVar.isShowing()) {
                return;
            }
            COUIActionMenuView cOUIActionMenuView = COUIActionMenuView.this;
            cOUIActionMenuView.mOverflowPopup.v(cOUIActionMenuView.mOverFlowMenuButton, Integer.MIN_VALUE, Integer.MIN_VALUE);
        }
    }

    public interface OverflowMenuListener {
        void onOverflowMenuPreShow(com.coui.appcompat.poplist.m mVar);
    }

    public COUIActionMenuView(Context context) {
        this(context, null);
    }

    private void configOverflowIconBackground() {
        s2.b bVar = new s2.b(getContext());
        this.mMaskRippleDrawable = bVar;
        bVar.j(s2.b.i(0, getContext()));
        this.mOverFlowMenuButton.setBackground(this.mMaskRippleDrawable);
        this.mOverFlowMenuButton.setForceDarkAllowed(false);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003c  */
    /* JADX WARN: Code duplicated, block: B:22:0x0041  */
    /* JADX WARN: Code duplicated, block: B:30:0x0054  */
    /* JADX WARN: Code duplicated, block: B:31:0x0057  */
    private void drawRedDot(View view, int i9, Canvas canvas) {
        int i10;
        int iD;
        int i11;
        int i12;
        int i13;
        float x;
        float f3;
        float y6;
        float f10;
        float x2;
        if (i9 != -1) {
            i10 = i9 != 0 ? 2 : 1;
        } else {
            i10 = 0;
        }
        if (view != null) {
            g2.a aVar = this.mHintRedDotHelper;
            aVar.getClass();
            if (i10 == 1) {
                iD = aVar.f9071j;
            } else if (i10 == 2) {
                iD = aVar.d(i9);
            } else if (i10 != 3) {
                if (i10 == 4) {
                    iD = aVar.f9071j;
                } else if (i10 != 5) {
                    iD = 0;
                } else {
                    iD = aVar.d(i9);
                }
            } else if (i9 < 10) {
                iD = aVar.f9068g;
            } else {
                iD = i9 < 100 ? aVar.d : aVar.f9066e;
            }
            g2.a aVar2 = this.mHintRedDotHelper;
            aVar2.getClass();
            if (i10 == 1) {
                i11 = aVar2.f9071j;
            } else if (i10 == 2 || i10 == 3) {
                i11 = aVar2.f9069h;
            } else if (i10 == 4) {
                i11 = aVar2.f9071j;
            } else if (i10 != 5) {
                i11 = 0;
            } else {
                i11 = aVar2.f9069h;
            }
            if (i10 == 1) {
                i12 = this.mRedDotHorizontalOffset;
                i13 = this.mRedDotVerticalOffset;
            } else if (i9 < 10) {
                i12 = this.mRedDotWithSmallNumberHorizontalOffset;
                i13 = this.mRedDotWithNumberVerticalOffset;
            } else if (i9 < 100) {
                i12 = this.mRedDotWithNumberHorizontalOffset;
                i13 = this.mRedDotWithNumberVerticalOffset;
            } else {
                i12 = this.mRedDotWithBigNumberHorizontalOffset;
                i13 = this.mRedDotWithNumberVerticalOffset;
            }
            RectF rectF = new RectF();
            if ((view instanceof ActionMenuItemView) && ((ActionMenuItemView) view).getItemData().getIcon() == null) {
                if (isLayoutRTL()) {
                    x2 = (view.getX() + i12) - this.mMenuViewPadding;
                    f3 = x2 - iD;
                } else {
                    float x4 = ((view.getX() + view.getWidth()) - i12) + this.mMenuViewPadding;
                    x2 = iD + x4;
                    f3 = x4;
                }
                y6 = (this.mMenuIconTopPadding - i13) + this.mItemVerOffset;
                f10 = i11 + y6;
            } else {
                if (isLayoutRTL()) {
                    float x10 = (view.getX() + ((view.getWidth() - this.mMenuIconBgRadius) / 2)) - i12;
                    x = iD + x10;
                    f3 = x10;
                } else {
                    x = ((view.getX() + view.getWidth()) - ((view.getWidth() - this.mMenuIconBgRadius) / 2)) + i12;
                    f3 = x - iD;
                }
                y6 = (view.getY() + ((view.getHeight() - this.mMenuIconBgRadius) / 2)) - i13;
                f10 = y6 + i11;
                x2 = x;
            }
            rectF.left = f3;
            rectF.top = y6;
            rectF.right = x2;
            rectF.bottom = f10;
            this.mRedDotDirty = false;
            if (view.getAlpha() == 1.0f && view.getScaleX() == 1.0f && view.getScaleY() == 1.0f) {
                this.mHintRedDotHelper.b(canvas, i10, Integer.valueOf(i9), rectF);
                return;
            }
            float fWidth = rectF.width();
            float fHeight = rectF.height();
            canvas.saveLayerAlpha(-fWidth, -fHeight, getWidth() + fWidth, getHeight() + fHeight, (int) (view.getAlpha() * 255.0f));
            canvas.scale(view.getScaleX(), view.getScaleY(), (view.getWidth() / 2.0f) + view.getLeft(), (view.getHeight() / 2.0f) + view.getTop());
            this.mHintRedDotHelper.b(canvas, i10, Integer.valueOf(i9), rectF);
            canvas.restore();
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
            com.coui.appcompat.poplist.m mVar = new com.coui.appcompat.poplist.m(context);
            this.mOverflowPopup = mVar;
            boolean z11 = this.mUseBackgroundBlur;
            AnimLevel animLevel = this.mBlurMinAnimLevel;
            mVar.f4053n.f3887t.d(z11, animLevel);
            mVar.f4052m.f3887t.d(z11, animLevel);
            this.mOverflowPopup.setInputMethodMode(2);
            this.mOverflowPopup.Q = this.mOnDismissListener;
            this.mOverflowItems = new ArrayList<>();
        }
    }

    private boolean isLayoutRTL() {
        WeakHashMap weakHashMap = t0.f1408a;
        return f0.d(this) == 1;
    }

    private int measureChild(int i9, int i10) {
        int i11;
        int iMeasureChildCollapseMargins;
        if (!shouldUseStrictTextMeasure()) {
            int iMeasureChildCollapseMargins2 = 0;
            for (int i12 = 0; i12 < getChildCount(); i12++) {
                iMeasureChildCollapseMargins2 += measureChildCollapseMargins(getChildAt(i12), i9, iMeasureChildCollapseMargins2, i10, 0);
            }
            return iMeasureChildCollapseMargins2;
        }
        int size = View.MeasureSpec.getSize(i9);
        int i13 = this.mToolbarTitleMinWidth;
        for (int i14 = 0; i14 < getChildCount(); i14++) {
            View childAt = getChildAt(i14);
            if (childAt instanceof COUIActionMenuItemView) {
                COUIActionMenuItemView cOUIActionMenuItemView = (COUIActionMenuItemView) childAt;
                if (cOUIActionMenuItemView.isTextMenuItem()) {
                    TextView textView = (TextView) childAt;
                    int iD = v2.a.d(textView, this.mTextMenuItemMaxWidth, this.mTextMenuItemHorizontalPadding * 2);
                    if (i14 == 0) {
                        if (iD <= 2) {
                            cOUIActionMenuItemView.setMaxWidth(this.mTextMenuItemMaxWidth);
                        } else {
                            cOUIActionMenuItemView.setMaxWidth((size - i13) / 2);
                        }
                        iMeasureChildCollapseMargins = measureChildCollapseMargins(childAt, i9, ((size - i13) / 2) + i13, i10, 0);
                    } else {
                        if (iD <= 2) {
                            cOUIActionMenuItemView.setMaxWidth(this.mTextMenuItemMaxWidth);
                        } else {
                            int i15 = this.mTextMenuItemMaxWidth;
                            int i16 = size - i13;
                            int i17 = this.mTextMenuItemHorizontalPadding * 2;
                            if (i15 < 0 || i16 < 0) {
                                e2.a.c("COUIChangeTextUtil", "Width should be greater than 0!");
                            } else if (i15 > i16) {
                                e2.a.c("COUIChangeTextUtil", "Max width should be greater than min width!");
                            } else if (i17 < 0) {
                                e2.a.c("COUIChangeTextUtil", "Padding should be greater than 0!");
                            } else {
                                int i18 = i15 - i17;
                                int i19 = i16 - i17;
                                if (i18 < 0) {
                                    e2.a.c("COUIChangeTextUtil", "Min width should be greater than horizontal padding!");
                                } else {
                                    int i20 = (i18 + i19) / 2;
                                    while (i18 <= i19) {
                                        i20 = (i18 + i19) / 2;
                                        int iD2 = v2.a.d(textView, i20, 0);
                                        int i21 = i20 - 1;
                                        int iD3 = v2.a.d(textView, i21, 0);
                                        if (iD2 <= 2 && iD3 > 2) {
                                            break;
                                        }
                                        if (iD3 <= 2) {
                                            i19 = i21;
                                        } else {
                                            i18 = i20 + 1;
                                        }
                                    }
                                    i11 = i20 + i17;
                                }
                                cOUIActionMenuItemView.setMaxWidth(i11);
                            }
                            i11 = 0;
                            cOUIActionMenuItemView.setMaxWidth(i11);
                        }
                        iMeasureChildCollapseMargins = measureChildCollapseMargins(childAt, i9, i13, i10, 0);
                    }
                    i13 += iMeasureChildCollapseMargins;
                }
            }
        }
        return i13;
    }

    private int measureChildCollapseMargins(View view, int i9, int i10, int i11, int i12) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i13 = marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
        view.measure(ViewGroup.getChildMeasureSpec(i9, getPaddingRight() + getPaddingLeft() + i13 + i10, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i11, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i12, marginLayoutParams.height));
        return view.getMeasuredWidth() + i13;
    }

    private void resetItemMargin() {
        int i9 = -1;
        int i10 = -1;
        int i11 = 0;
        for (int i12 = 0; i12 < getChildCount(); i12++) {
            if (getChildAt(i12).getVisibility() != 8) {
                i11++;
                if (i11 == 1) {
                    i9 = i12;
                    i10 = i9;
                } else {
                    i10 = i12;
                }
            }
        }
        if (i9 != -1 && !this.mIsSameSide && i11 > 1) {
            View childAt = getChildAt(i9);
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

    private String setRedDotDescription(int i9) {
        if (i9 != -1) {
            return i9 != 0 ? getResources().getQuantityString(this.mRedDotWithNumberDescriptionId, i9, Integer.valueOf(i9)) : this.mRedDotDescription;
        }
        return "";
    }

    private boolean shouldUseStrictTextMeasure() {
        if (getChildCount() != 2 || this.mIsSameSide) {
            return false;
        }
        for (int i9 = 0; i9 < getChildCount(); i9++) {
            View childAt = getChildAt(i9);
            if (!(childAt instanceof COUIActionMenuItemView) || !((COUIActionMenuItemView) childAt).isTextMenuItem()) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tryBuildOverflowMenu() {
        m0 m0Var;
        ArrayList arrayList;
        Integer num;
        ensureOverflowMenu();
        this.mOverflowItems.clear();
        if (this.mMenu != null) {
            n0 n0Var = new n0();
            n0Var.f4090a = -1;
            n0Var.f4091b = 0;
            n0Var.c = -1;
            n0Var.d = -1;
            n0Var.f4092e = true;
            n0Var.f4093f = false;
            n0Var.f4094g = null;
            n0Var.f4096i = null;
            for (int i9 = 0; i9 < this.mMenu.getNonActionItems().size(); i9++) {
                MenuItemImpl menuItemImpl = this.mMenu.getNonActionItems().get(i9);
                this.mMenuItem = menuItemImpl;
                if (menuItemImpl.hasSubMenu()) {
                    arrayList = new ArrayList();
                    SubMenu subMenu = this.mMenuItem.getSubMenu();
                    for (int i10 = 0; i10 < subMenu.size(); i10++) {
                        MenuItem item = subMenu.getItem(i10);
                        n0Var.b();
                        n0Var.f4090a = item.getItemId();
                        n0Var.f4094g = item.getIcon();
                        n0Var.f4095h = item.getTitle() != null ? item.getTitle().toString() : "";
                        n0Var.f4091b = item.getGroupId();
                        n0Var.f4092e = item.isEnabled();
                        arrayList.add(n0Var.a());
                    }
                } else {
                    arrayList = null;
                }
                int i11 = -1;
                int iIntValue = (!this.mRedDotMap.containsKey(Integer.valueOf(this.mMenuItem.getItemId())) || (num = this.mRedDotMap.get(Integer.valueOf(this.mMenuItem.getItemId()))) == null) ? -1 : num.intValue();
                n0Var.b();
                n0Var.f4090a = this.mMenuItem.getItemId();
                n0Var.f4094g = this.mMenuItem.getIcon();
                n0Var.f4095h = this.mMenuItem.getTitle() != null ? this.mMenuItem.getTitle().toString() : "";
                n0Var.f4093f = this.mMenuItem.isChecked();
                n0Var.f4091b = this.mMenuItem.getGroupId();
                n0Var.c = iIntValue;
                if (iIntValue != -1) {
                    i11 = 0;
                }
                n0Var.d = i11;
                n0Var.f4096i = arrayList;
                n0Var.f4092e = this.mMenuItem.isEnabled();
                this.mOverflowItems.add(n0Var.a());
            }
            this.mOverflowPopup.r(this.mOverflowItems);
            com.coui.appcompat.poplist.m mVar = this.mOverflowPopup;
            boolean z10 = this.mIsFixTitleFontSize;
            mVar.N = z10;
            a0 a0Var = mVar.f4047h;
            if (a0Var != null) {
                a0Var.f3908s = z10;
            }
            a0 a0Var2 = mVar.f4048i;
            if (a0Var2 != null) {
                a0Var2.f3908s = z10;
            }
            m0 m0Var2 = mVar.f4059t;
            if (m0Var2 != null) {
                m0Var2.f4082r = z10;
            }
            m0 m0Var3 = mVar.f4060u;
            if (m0Var3 != null) {
                m0Var3.f4082r = z10;
            }
            mVar.u(new AdapterView.OnItemClickListener() { // from class: com.coui.appcompat.toolbar.COUIActionMenuView.2
                @Override // android.widget.AdapterView.OnItemClickListener
                public void onItemClick(AdapterView<?> adapterView, View view, int i12, long j2) {
                    if (i12 >= COUIActionMenuView.this.mMenu.getNonActionItems().size()) {
                        StringBuilder sbR = androidx.view.e.r(i12, "IndexOutOfBoundsException! position = ", " non action items size = ");
                        sbR.append(COUIActionMenuView.this.mMenu.getNonActionItems().size());
                        sbR.append("popup menu size = ");
                        sbR.append(COUIActionMenuView.this.mOverflowPopup.f4049j.size());
                        e2.a.c(COUIActionMenuView.TAG, sbR.toString());
                        return;
                    }
                    if (((o0) COUIActionMenuView.this.mOverflowItems.get(i12)).f4106l != null) {
                        COUIActionMenuView.this.mMenu.performItemAction(COUIActionMenuView.this.mMenu.getNonActionItems().get(i12), 4);
                        return;
                    }
                    MenuItemImpl menuItemImpl2 = COUIActionMenuView.this.mMenu.getNonActionItems().get(i12);
                    boolean z11 = ((o0) COUIActionMenuView.this.mOverflowItems.get(i12)).f4104j;
                    boolean z12 = menuItemImpl2.getIntent() != null;
                    COUIActionMenuView.this.mMenu.performItemAction(menuItemImpl2, 0);
                    if (z11) {
                        if (z12) {
                            COUIActionMenuView.this.mOverflowPopup.T = true;
                        }
                        COUIActionMenuView.this.mOverflowPopup.dismiss();
                    }
                }
            });
            com.coui.appcompat.poplist.m mVar2 = this.mOverflowPopup;
            AdapterView.OnItemClickListener onItemClickListener = this.mOnSubMenuItemClickListener;
            if (onItemClickListener == null) {
                mVar2.getClass();
                e2.a.f("COUIPopupListWindow", "set sub menu item click listener = null. caller = " + Log.getStackTraceString(new Throwable()));
            }
            mVar2.B = onItemClickListener;
            if (mVar2.x && (m0Var = mVar2.f4060u) != null) {
                m0Var.d = new com.coui.appcompat.poplist.e(mVar2, 0);
            }
            OverflowMenuListener overflowMenuListener = this.mOverflowMenuListener;
            if (overflowMenuListener != null) {
                overflowMenuListener.onOverflowMenuPreShow(this.mOverflowPopup);
            }
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i9, ViewGroup.LayoutParams layoutParams) {
        view.setHapticFeedbackEnabled(false);
        z3.a(view, "");
        if (((r) layoutParams).f853a) {
            this.mOverFlowMenuButton = view;
            if (this.mMaterialEffectOsSupported) {
                ToolbarMaterialHelper.applyIconButtonSize(view);
                this.mOverflowEffectDelegate = ToolbarMaterialEffectDelegate.forMenuOverflowButton(this.mOverFlowMenuButton);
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
            if (this.mOverflowEffectDelegate != null) {
                if (this.mUseMaterialEffectAttr != COUIToolbar.MaterialEffectState.FOLLOW_SYSTEM.getValue()) {
                    this.mOverflowEffectDelegate.setUseMaterialEffectAttr(this.mUseMaterialEffectAttr);
                }
                if (this.mPendingItemIsDrawableMaterialEffect) {
                    this.mOverflowEffectDelegate.setIsDrawableMaterialEffect(true);
                }
                com.coui.appcompat.a aVar = this.mPendingItemBlurParams;
                if (aVar != null) {
                    this.mOverflowEffectDelegate.setCustomBlurParams(aVar);
                }
                int i10 = this.mPendingItemNonBlurFallbackColor;
                if (i10 != 0) {
                    this.mOverflowEffectDelegate.setCustomNonBlurFallbackColor(i10);
                }
                this.mOverflowEffectDelegate.setMaterialEffectType(this.mMaterialType);
            }
        }
        if (view instanceof COUIActionMenuItemView) {
            if (this.mUseMaterialEffectAttr != COUIToolbar.MaterialEffectState.FOLLOW_SYSTEM.getValue()) {
                ((COUIActionMenuItemView) view).setItemUseMaterialEffectAttr(this.mUseMaterialEffectAttr);
            }
            if (this.mPendingItemIsDrawableMaterialEffect) {
                ((COUIActionMenuItemView) view).setItemIsDrawableMaterialEffect(true);
            }
            com.coui.appcompat.a aVar2 = this.mPendingItemBlurParams;
            if (aVar2 != null) {
                ((COUIActionMenuItemView) view).setItemBlurParams(aVar2);
            }
            int i11 = this.mPendingItemNonBlurFallbackColor;
            if (i11 != 0) {
                ((COUIActionMenuItemView) view).setItemNonBlurFallbackColor(i11);
            }
            ((COUIActionMenuItemView) view).setItemMaterialEffectType(this.mMaterialType);
        }
        super.addView(view, i9, layoutParams);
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
        int i9 = 0;
        for (int childCount2 = getChildCount() - 1; childCount2 >= 0; childCount2--) {
            View childAt2 = getChildAt(childCount2);
            if (childAt2 instanceof ActionMenuItemView) {
                i9++;
                childAt2.setTextAlignment(4);
            }
        }
        if (i9 == 1 && (getChildAt(0) instanceof COUIActionMenuItemView)) {
            COUIActionMenuItemView cOUIActionMenuItemView = (COUIActionMenuItemView) getChildAt(0);
            if (cOUIActionMenuItemView.isTextMenuItem()) {
                cOUIActionMenuItemView.setTextAlignment(6);
            }
        }
    }

    @Override // androidx.appcompat.widget.ActionMenuView
    public void dismissPopupMenus() {
        com.coui.appcompat.poplist.m mVar = this.mOverflowPopup;
        if (mVar != null) {
            mVar.dismiss();
        }
        super.dismissPopupMenus();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        for (int i9 = 0; i9 < getChildCount(); i9++) {
            View childAt = getChildAt(i9);
            if (this.mRedDotMap.containsKey(Integer.valueOf(childAt.getId()))) {
                Integer num = this.mRedDotMap.get(Integer.valueOf(childAt.getId()));
                drawRedDot(childAt, num == null ? 0 : num.intValue(), canvas);
            }
            if (((r) childAt.getLayoutParams()).f853a && this.mRedDotMap.size() > 0) {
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

    public ToolbarMaterialEffectDelegate getOverflowButtonEffectDelegate() {
        return this.mOverflowEffectDelegate;
    }

    public com.coui.appcompat.poplist.m getOverflowPopupWindow() {
        return this.mOverflowPopup;
    }

    @Override // androidx.appcompat.widget.ActionMenuView, androidx.appcompat.view.menu.MenuView
    public void initialize(MenuBuilder menuBuilder) {
        this.mMenu = menuBuilder;
        super.initialize(menuBuilder);
    }

    public boolean isMenuItemHasRedDot(View view) {
        if (this.mRedDotMap.containsKey(Integer.valueOf(view.getId()))) {
            return true;
        }
        if (view.getLayoutParams() instanceof r) {
            return ((r) view.getLayoutParams()).f853a && this.mNonActionRedDotCount > 0;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onDescendantInvalidated(View view, View view2) {
        super.onDescendantInvalidated(view, view2);
        if (this.mRedDotDirty || !isMenuItemHasRedDot(view)) {
            return;
        }
        this.mRedDotDirty = true;
        invalidate();
    }

    @Override // androidx.appcompat.widget.ActionMenuView, androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i9, int i10, int i11, int i12) {
        int childCount = getChildCount();
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 0; i15 < childCount; i15++) {
            if (getChildAt(i15).getVisibility() != 8) {
                i14++;
            }
        }
        boolean zA = c4.a(this);
        int i16 = (i12 - i10) / 2;
        if (this.mIsSameSide) {
            if (zA) {
                int width = getWidth() - getPaddingRight();
                while (i13 < childCount) {
                    View childAt = getChildAt(i13);
                    r rVar = (r) childAt.getLayoutParams();
                    if (childAt.getVisibility() != 8) {
                        int i17 = width - ((LinearLayout.LayoutParams) rVar).rightMargin;
                        int measuredWidth = childAt.getMeasuredWidth();
                        int measuredHeight = childAt.getMeasuredHeight();
                        int i18 = i16 - (measuredHeight / 2);
                        childAt.layout(i17 - measuredWidth, i18, i17, measuredHeight + i18);
                        width = i17 - ((measuredWidth + ((LinearLayout.LayoutParams) rVar).leftMargin) + this.mItemSpacing);
                    }
                    i13++;
                }
                return;
            }
            int paddingLeft = getPaddingLeft();
            while (i13 < childCount) {
                View childAt2 = getChildAt(i13);
                r rVar2 = (r) childAt2.getLayoutParams();
                if (childAt2.getVisibility() != 8) {
                    int i19 = paddingLeft + ((LinearLayout.LayoutParams) rVar2).leftMargin;
                    int measuredWidth2 = childAt2.getMeasuredWidth();
                    int measuredHeight2 = childAt2.getMeasuredHeight();
                    int i20 = i16 - (measuredHeight2 / 2);
                    childAt2.layout(i19, i20, i19 + measuredWidth2, measuredHeight2 + i20);
                    paddingLeft = measuredWidth2 + ((LinearLayout.LayoutParams) rVar2).rightMargin + this.mItemSpacing + i19;
                }
                i13++;
            }
            return;
        }
        if (zA) {
            int paddingLeft2 = getPaddingLeft();
            boolean z11 = true;
            for (int i21 = childCount - 1; i21 >= 0; i21--) {
                View childAt3 = getChildAt(i21);
                r rVar3 = (r) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8) {
                    paddingLeft2 += ((LinearLayout.LayoutParams) rVar3).leftMargin;
                    if (z11) {
                        if ((childAt3 instanceof TextView) && !TextUtils.isEmpty(((TextView) childAt3).getText())) {
                            paddingLeft2 += this.mTextExtarPadding;
                        }
                        z11 = false;
                    }
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i22 = i16 - (measuredHeight3 / 2);
                    if (i21 != 0 || i14 <= 1) {
                        childAt3.layout(paddingLeft2, i22, paddingLeft2 + measuredWidth3, measuredHeight3 + i22);
                        paddingLeft2 = measuredWidth3 + ((LinearLayout.LayoutParams) rVar3).rightMargin + this.mItemSpacing + paddingLeft2;
                    } else {
                        int width2 = ((getWidth() - getPaddingRight()) - ((LinearLayout.LayoutParams) rVar3).rightMargin) - measuredWidth3;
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
        boolean z12 = true;
        for (int i23 = childCount - 1; i23 >= 0; i23--) {
            View childAt4 = getChildAt(i23);
            r rVar4 = (r) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8) {
                width3 -= ((LinearLayout.LayoutParams) rVar4).rightMargin;
                if (z12) {
                    if ((childAt4 instanceof TextView) && !TextUtils.isEmpty(((TextView) childAt4).getText())) {
                        width3 -= this.mTextExtarPadding;
                    }
                    z12 = false;
                }
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i24 = i16 - (measuredHeight4 / 2);
                if (i23 != 0 || i14 <= 1) {
                    childAt4.layout(width3 - measuredWidth4, i24, width3, measuredHeight4 + i24);
                    width3 -= (measuredWidth4 + ((LinearLayout.LayoutParams) rVar4).leftMargin) + this.mItemSpacing;
                } else {
                    int paddingLeft3 = getPaddingLeft() + ((LinearLayout.LayoutParams) rVar4).leftMargin;
                    if ((childAt4 instanceof TextView) && !TextUtils.isEmpty(((TextView) childAt4).getText())) {
                        paddingLeft3 += this.mMenuViewPadding;
                    }
                    childAt4.layout(paddingLeft3, i24, measuredWidth4 + paddingLeft3, measuredHeight4 + i24);
                }
            }
        }
    }

    @Override // androidx.appcompat.widget.ActionMenuView, androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    public void onMeasure(int i9, int i10) {
        if (this.mMenu == null) {
            super.onMeasure(i9, i10);
            return;
        }
        this.mIsSameSide = true;
        if ((getParent() instanceof COUIToolbar) && ((COUIToolbar) getParent()).getIsTitleCenterStyle()) {
            this.mIsSameSide = false;
        }
        setPadding(0, getPaddingTop(), 0, getPaddingBottom());
        WeakHashMap weakHashMap = t0.f1408a;
        boolean z10 = f0.d(this) == 1;
        int size = View.MeasureSpec.getSize(i9);
        View.MeasureSpec.getSize(i10);
        resetItemMargin();
        int iMeasureChild = measureChild(i9, i10);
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
        com.coui.appcompat.poplist.m mVar = this.mOverflowPopup;
        if (mVar != null) {
            Context context = mVar.f4046g;
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R$attr.couiPopupWindowBackground});
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
            typedArrayObtainStyledAttributes.recycle();
            if (drawable == null) {
                Resources resources = context.getResources();
                int i9 = R$drawable.coui_popup_window_background;
                Resources.Theme theme = context.getTheme();
                ThreadLocal threadLocal = t.m.f13107a;
                drawable = t.h.a(resources, i9, theme);
            }
            if (drawable != null) {
                mVar.f4052m.setBackground(drawable.getConstantState().newDrawable());
                mVar.f4053n.setBackground(drawable.getConstantState().newDrawable());
            }
        }
        s2.b bVar = this.mMaskRippleDrawable;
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

    public void setBlurMinAnimLevel(AnimLevel animLevel) {
        this.mBlurMinAnimLevel = animLevel;
    }

    public void setDismissMenuWithWindowAnimation(boolean z10) {
        ensureOverflowMenu();
        this.mOverflowPopup.T = z10;
    }

    @Deprecated
    public void setEnableAddExtraWidth(boolean z10) {
    }

    @Deprecated
    public void setIfInBlurWindow(boolean z10) {
        setMenuItemIsDrawableMaterialEffect(true);
        setMenuItemUseMaterialEffectAttr(z10 ? COUIToolbar.MaterialEffectState.FORCE_ENABLE.getValue() : COUIToolbar.MaterialEffectState.FORCE_DISABLE.getValue());
    }

    @Deprecated
    public void setIsFixTitleFontSize(boolean z10) {
        this.mIsFixTitleFontSize = z10;
    }

    @Deprecated
    public void setItemSpecialColor(int i9, int i10) {
    }

    public void setMenuItemBlurParams(com.coui.appcompat.a aVar) {
        this.mPendingItemBlurParams = aVar;
        for (int i9 = 0; i9 < getChildCount(); i9++) {
            View childAt = getChildAt(i9);
            if (childAt instanceof COUIActionMenuItemView) {
                ((COUIActionMenuItemView) childAt).setItemBlurParams(aVar);
            }
        }
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate = this.mOverflowEffectDelegate;
        if (toolbarMaterialEffectDelegate != null) {
            toolbarMaterialEffectDelegate.setCustomBlurParams(aVar);
        }
    }

    public void setMenuItemGap(boolean z10) {
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt instanceof COUIActionMenuItemView) {
                ((COUIActionMenuItemView) childAt).setItemWithGap(z10);
            }
        }
    }

    public void setMenuItemIsDrawableMaterialEffect(boolean z10) {
        this.mPendingItemIsDrawableMaterialEffect = z10;
        for (int i9 = 0; i9 < getChildCount(); i9++) {
            View childAt = getChildAt(i9);
            if (childAt instanceof COUIActionMenuItemView) {
                ((COUIActionMenuItemView) childAt).setItemIsDrawableMaterialEffect(z10);
            }
        }
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate = this.mOverflowEffectDelegate;
        if (toolbarMaterialEffectDelegate != null) {
            toolbarMaterialEffectDelegate.setIsDrawableMaterialEffect(z10);
        }
    }

    public void setMenuItemMaterialEffectType(int i9) {
        if (this.mMaterialType == i9) {
            return;
        }
        this.mMaterialType = i9;
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (childAt instanceof COUIActionMenuItemView) {
                ((COUIActionMenuItemView) childAt).setItemMaterialEffectType(i9);
            }
        }
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate = this.mOverflowEffectDelegate;
        if (toolbarMaterialEffectDelegate != null) {
            toolbarMaterialEffectDelegate.setMaterialEffectType(i9);
        }
    }

    public void setMenuItemNonBlurFallbackColor(int i9) {
        if (this.mPendingItemNonBlurFallbackColor == i9) {
            return;
        }
        this.mPendingItemNonBlurFallbackColor = i9;
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (childAt instanceof COUIActionMenuItemView) {
                ((COUIActionMenuItemView) childAt).setItemNonBlurFallbackColor(i9);
            }
        }
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate = this.mOverflowEffectDelegate;
        if (toolbarMaterialEffectDelegate != null) {
            toolbarMaterialEffectDelegate.setCustomNonBlurFallbackColor(i9);
        }
    }

    public void setMenuItemUseMaterialEffectAttr(int i9) {
        if (this.mUseMaterialEffectAttr == i9) {
            return;
        }
        this.mUseMaterialEffectAttr = i9;
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt instanceof COUIActionMenuItemView) {
                ((COUIActionMenuItemView) childAt).setItemUseMaterialEffectAttr(this.mUseMaterialEffectAttr);
            }
        }
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate = this.mOverflowEffectDelegate;
        if (toolbarMaterialEffectDelegate != null) {
            toolbarMaterialEffectDelegate.setUseMaterialEffectAttr(this.mUseMaterialEffectAttr);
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
        com.coui.appcompat.poplist.m mVar = this.mOverflowPopup;
        if (mVar == null || !mVar.isShowing()) {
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

    public void setRedDot(int i9, int i10) {
        MenuBuilder menuBuilder = this.mMenu;
        if (menuBuilder == null) {
            Log.e(TAG, "The MenuBuilder is null");
            return;
        }
        menuBuilder.flagActionItems();
        MenuItemImpl menuItemImpl = (MenuItemImpl) this.mMenu.findItem(i9);
        if (menuItemImpl == null) {
            return;
        }
        if (i10 != -1) {
            if (!menuItemImpl.isActionButton()) {
                if (this.mRedDotMap.containsKey(Integer.valueOf(i9))) {
                    Integer num = this.mRedDotMap.get(Integer.valueOf(i9));
                    this.mNonActionRedDotSum = (this.mNonActionRedDotSum + i10) - (num != null ? num.intValue() : 0);
                } else {
                    this.mNonActionRedDotCount++;
                    this.mNonActionRedDotSum += i10;
                }
            }
            this.mRedDotMap.put(Integer.valueOf(i9), Integer.valueOf(i10));
        } else if (this.mRedDotMap.containsKey(Integer.valueOf(i9))) {
            if (!menuItemImpl.isActionButton()) {
                int i11 = this.mNonActionRedDotCount;
                this.mNonActionRedDotCount = i11 - (i11 == 0 ? 0 : 1);
                Integer num2 = this.mRedDotMap.get(Integer.valueOf(i9));
                this.mNonActionRedDotSum -= num2 != null ? num2.intValue() : 0;
            }
            this.mRedDotMap.remove(Integer.valueOf(i9));
        }
        CharSequence title = menuItemImpl.getTitle();
        if (i10 != -1) {
            title = ((Object) title) + "," + setRedDotDescription(i10);
        }
        menuItemImpl.setContentDescription(title);
        postInvalidate();
    }

    @Deprecated
    public void setSubItemSpecialColor(int i9, int i10) {
    }

    @Deprecated
    public void setSubMenuClickListener(q qVar) {
        this.mOnSubMenuItemClickListener = qVar;
    }

    @Deprecated
    public void setSubMenuList(ArrayList<o0> arrayList, int i9) {
    }

    public void setUseBackgroundBlur(boolean z10) {
        this.mUseBackgroundBlur = z10;
    }

    @Override // androidx.appcompat.widget.ActionMenuView
    public boolean showOverflowMenu() {
        View view;
        Activity activityC = b3.d.c(getContext());
        if ((activityC != null && (activityC.isFinishing() || activityC.isDestroyed())) || this.mOverflowPopup == null || (view = this.mOverFlowMenuButton) == null || view.getParent() == null) {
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
        this.mBlurMinAnimLevel = b3.d.f2616a;
        this.mUseMaterialEffectAttr = COUIToolbar.MaterialEffectState.FOLLOW_SYSTEM.getValue();
        this.mRedDotDirty = false;
        this.mMaterialEffectOsSupported = false;
        this.mPendingItemNonBlurFallbackColor = 0;
        this.mPendingItemIsDrawableMaterialEffect = false;
        this.mMaterialType = 0;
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
        this.mHintRedDotHelper = new g2.a(getContext(), null, com.support.reddot.R$styleable.COUIHintRedDot, 0, com.support.reddot.R$style.Widget_COUI_COUIHintRedDot_Small);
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
        com.coui.appcompat.poplist.m mVar = this.mOverflowPopup;
        if (mVar != null) {
            if (z10) {
                mVar.dismiss();
            } else {
                mVar.w();
            }
        }
    }
}
