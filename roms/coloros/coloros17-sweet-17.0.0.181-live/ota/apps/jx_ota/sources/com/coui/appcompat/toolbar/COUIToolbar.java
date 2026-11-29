package com.coui.appcompat.toolbar;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.R$styleable;
import androidx.appcompat.app.l0;
import androidx.appcompat.app.q0;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.view.menu.MenuView;
import androidx.appcompat.view.menu.SubMenuBuilder;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.c4;
import androidx.appcompat.widget.n3;
import androidx.appcompat.widget.t;
import androidx.appcompat.widget.t3;
import androidx.appcompat.widget.u3;
import androidx.appcompat.widget.y3;
import androidx.core.view.e0;
import androidx.core.view.f0;
import androidx.core.view.t0;
import com.allawn.cryptography.util.cbor.CborTagType;
import com.coui.appcompat.grid.COUIResponsiveUtils;
import com.coui.appcompat.poplist.o0;
import com.coui.appcompat.poplist.p0;
import com.coui.appcompat.poplist.q;
import com.coui.appcompat.searchview.COUISearchBar;
import com.support.appcompat.R$drawable;
import com.support.toolbar.R$attr;
import com.support.toolbar.R$dimen;
import com.support.toolbar.R$id;
import com.support.toolbar.R$style;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"RestrictedApi"})
public class COUIToolbar extends Toolbar implements p0 {
    private static final int DEFAULT_TEXT_MAX = 24;
    private static final int DEFAULT_TEXT_MIN = 16;
    private static final int SHADOW_CLIP_EXPAND_SIZE_PX = 120;
    private static final String TAG = "Toolbar";
    public static final int TITLE_TYPE_HEAD = 0;
    public static final int TITLE_TYPE_SECONDARY = 1;
    private static final Rect TOOLBAR_OUTSETS = new Rect();
    private MenuPresenter.Callback mActionMenuPresenterCallback;
    private int mButtonGravity;
    private ImageButton mCollapseButtonView;
    private CharSequence mCollapseDescription;
    private Drawable mCollapseIcon;
    private boolean mCollapsible;
    private final COUIRtlSpacingHelper mContentInsets;
    private int mCustomNonBlurFallbackColor;
    private Rect mDisplayFrame;
    private View mDummyView;
    private boolean mEatingHover;
    private boolean mEatingTouch;
    private View mExpandedActionView;
    private ExpandedActionViewMenuPresenter mExpandedMenuPresenter;
    private final int mGapBeforeMenuView;
    private int mGapBetweenNavigationAndTitle;
    private int mGapBetweenSearchViewAndMenu;
    private final int mGapBetweenTextButtonAndMenuView;
    private int mGravity;
    private ToolbarGroupTransitionController mGroupTransitionController;
    private ViewTreeObserver.OnPreDrawListener mGroupTransitionPreDraw;
    private boolean mHasCustomViewBeforeTitle;
    private boolean mHasSearchViewFlag;
    private boolean mIsDrawableMaterialEffect;
    boolean mIsInsidePanel;
    private boolean mIsInsideSideNavigationBar;
    private boolean mIsTiny;
    private boolean mIsTitleCenterStyle;
    private ImageView mLogoView;
    private s2.b mMaskRippleDrawable;
    private int mMaterialType;
    private int mMaxButtonHeight;
    private MenuBuilder.Callback mMenuBuilderCallback;
    private COUIActionMenuView mMenuView;
    private final t mMenuViewItemClickListener;
    private int mMinHeight;
    private ToolbarMaterialEffectDelegate mNavButtonEffectDelegate;
    private ImageButton mNavButtonView;
    private u3 mOnMenuItemClickListener;
    private Context mPopupContext;
    private boolean mPopupRuleEnable;
    private int mPopupTheme;
    private int mResId;
    private final int[] mSearchCollapsingMargins;
    private boolean mSearchFullWidthFlag;
    private int mSectionGap;
    private int mSectionGapMediumLarge;
    private final int mSectionGapSmall;
    private View mSegmentButton;
    private final int mSegmentButtonHeight;
    private final int mSegmentButtonMaxWidth;
    private final int mSegmentButtonMinWidth;
    private final Runnable mShowOverflowMenuRunnable;
    private int mStyle;
    private CharSequence mSubtitleText;
    private int mSubtitleTextAppearance;
    private int mSubtitleTextColor;
    private TextView mSubtitleTextView;
    private final int[] mTempMargins;
    private final ArrayList<View> mTempViews;
    private View mTextButton;
    private ToolbarMaterialEffectDelegate mTextButtonEffectDelegate;
    private float mTextMaxSize;
    private float mTextMinSize;
    private ToolbarTextTransitionController mTextTransitionController;
    private ViewTreeObserver.OnPreDrawListener mTextTransitionPreDraw;
    private final RectF mTitleExitOverlayOldRect;
    private CharSequence mTitleExitOverlayOldTitle;
    private boolean mTitleExitOverlayPrepared;
    private TextView mTitleExitOverlayView;
    private int mTitleMarginBottom;
    private int mTitleMarginEnd;
    private int mTitleMarginStart;
    private int mTitleMarginTop;
    private int mTitleMinWidth;
    private int mTitlePaddingBottom;
    private int mTitlePaddingTop;
    private int[] mTitlePosition;
    private CharSequence mTitleText;
    private int mTitleTextAppearance;
    private int mTitleTextColor;
    private final int mTitleTextMinWidth;
    private float mTitleTextSize;
    private TextView mTitleTextView;
    private int mTitleType;
    private int mToolbarCenterTitlePaddingLeft;
    private int mToolbarCenterTitlePaddingRight;
    private int mToolbarHeight;
    private int mToolbarNormalPaddingLeft;
    private int mToolbarNormalPaddingRight;
    private int mToolbarOverFlowPadding;
    private int mUseMaterialEffectAttr;
    private boolean mUseResponsivePadding;
    private Rect mWindowFrame;
    private y3 mWrapper;

    /* JADX INFO: renamed from: com.coui.appcompat.toolbar.COUIToolbar$4, reason: invalid class name */
    public class AnonymousClass4 implements ViewTreeObserver.OnPreDrawListener {
        final /* synthetic */ boolean val$enterOnlyAfterParallelTitleExit;
        final /* synthetic */ CharSequence val$targetTitle;

        public AnonymousClass4(CharSequence charSequence, boolean z10) {
            this.val$targetTitle = charSequence;
            this.val$enterOnlyAfterParallelTitleExit = z10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onPreDraw$0() {
            COUIToolbar.this.resetTitleExitOverlayState();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onPreDraw$1() {
            COUIToolbar.this.resetTitleExitOverlayState();
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            ViewTreeObserver viewTreeObserver = COUIToolbar.this.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this);
            }
            COUIToolbar.this.mTextTransitionPreDraw = null;
            CharSequence charSequence = this.val$targetTitle;
            if (charSequence != null) {
                COUIToolbar.this.setTitle(charSequence);
            }
            ToolbarTextTransitionController toolbarTextTransitionControllerEnsureTextTransitionController = COUIToolbar.this.ensureTextTransitionController();
            if (!this.val$enterOnlyAfterParallelTitleExit) {
                toolbarTextTransitionControllerEnsureTextTransitionController.startCrossFade(COUIToolbar.this.getPreparedTitleExitOverlayForAnimation(), COUIToolbar.this.mTitleTextView, new h(this, 1));
                return true;
            }
            if (COUIToolbar.this.mTitleTextView != null) {
                COUIToolbar.this.mTitleTextView.setAlpha(0.0f);
            }
            toolbarTextTransitionControllerEnsureTextTransitionController.startCrossFade(null, COUIToolbar.this.mTitleTextView, new h(this, 0));
            return true;
        }
    }

    @FunctionalInterface
    public interface EditModeTitleExitStarter {
        void startTitleExit(Runnable runnable);
    }

    public class ExpandedActionViewMenuPresenter implements MenuPresenter {
        MenuItemImpl mCurrentExpandedItem;
        MenuBuilder mMenu;

        private ExpandedActionViewMenuPresenter() {
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        public boolean collapseItemActionView(MenuBuilder menuBuilder, MenuItemImpl menuItemImpl) {
            if (COUIToolbar.this.mExpandedActionView instanceof g.b) {
                ((g.b) COUIToolbar.this.mExpandedActionView).onActionViewCollapsed();
            }
            COUIToolbar cOUIToolbar = COUIToolbar.this;
            cOUIToolbar.removeView(cOUIToolbar.mExpandedActionView);
            COUIToolbar cOUIToolbar2 = COUIToolbar.this;
            cOUIToolbar2.removeView(cOUIToolbar2.mCollapseButtonView);
            COUIToolbar.this.mExpandedActionView = null;
            COUIToolbar.this.setChildVisibilityForExpandedActionView(false);
            this.mCurrentExpandedItem = null;
            COUIToolbar.this.requestLayout();
            menuItemImpl.setActionViewExpanded(false);
            return true;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        public boolean expandItemActionView(MenuBuilder menuBuilder, MenuItemImpl menuItemImpl) {
            COUIToolbar.this.ensureCollapseButtonView();
            ViewParent parent = COUIToolbar.this.mCollapseButtonView.getParent();
            COUIToolbar cOUIToolbar = COUIToolbar.this;
            if (parent != cOUIToolbar) {
                cOUIToolbar.addView(cOUIToolbar.mCollapseButtonView);
            }
            COUIToolbar.this.mExpandedActionView = menuItemImpl.getActionView();
            this.mCurrentExpandedItem = menuItemImpl;
            ViewParent parent2 = COUIToolbar.this.mExpandedActionView.getParent();
            COUIToolbar cOUIToolbar2 = COUIToolbar.this;
            if (parent2 != cOUIToolbar2) {
                LayoutParams layoutParamsGenerateDefaultLayoutParams = cOUIToolbar2.generateDefaultLayoutParams();
                layoutParamsGenerateDefaultLayoutParams.gravity = (COUIToolbar.this.mButtonGravity & 112) | 8388611;
                layoutParamsGenerateDefaultLayoutParams.mViewType = 2;
                COUIToolbar.this.mExpandedActionView.setLayoutParams(layoutParamsGenerateDefaultLayoutParams);
                COUIToolbar cOUIToolbar3 = COUIToolbar.this;
                cOUIToolbar3.addView(cOUIToolbar3.mExpandedActionView);
            }
            COUIToolbar.this.setChildVisibilityForExpandedActionView(true);
            COUIToolbar.this.requestLayout();
            menuItemImpl.setActionViewExpanded(true);
            if (COUIToolbar.this.mExpandedActionView instanceof g.b) {
                ((g.b) COUIToolbar.this.mExpandedActionView).onActionViewExpanded();
            }
            return true;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        public boolean flagActionItems() {
            return false;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        public int getId() {
            return 0;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        public MenuView getMenuView(ViewGroup viewGroup) {
            return null;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        public void initForMenu(Context context, MenuBuilder menuBuilder) {
            MenuItemImpl menuItemImpl;
            MenuBuilder menuBuilder2 = this.mMenu;
            if (menuBuilder2 != null && (menuItemImpl = this.mCurrentExpandedItem) != null) {
                menuBuilder2.collapseItemActionView(menuItemImpl);
            }
            this.mMenu = menuBuilder;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        public void onCloseMenu(MenuBuilder menuBuilder, boolean z10) {
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        public void onRestoreInstanceState(Parcelable parcelable) {
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        public Parcelable onSaveInstanceState() {
            return null;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        public boolean onSubMenuSelected(SubMenuBuilder subMenuBuilder) {
            return subMenuBuilder != null && subMenuBuilder.size() > 0;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        public void setCallback(MenuPresenter.Callback callback) {
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        public void updateMenuView(boolean z10) {
            if (this.mCurrentExpandedItem != null) {
                MenuBuilder menuBuilder = this.mMenu;
                if (menuBuilder != null) {
                    int size = menuBuilder.size();
                    for (int i9 = 0; i9 < size; i9++) {
                        if (this.mMenu.getItem(i9) == this.mCurrentExpandedItem) {
                            return;
                        }
                    }
                }
                collapseItemActionView(this.mMenu, this.mCurrentExpandedItem);
            }
        }
    }

    public enum MaterialEffectState {
        FORCE_ENABLE(1),
        FORCE_DISABLE(-1),
        FOLLOW_SYSTEM(0);

        private final int mValue;

        MaterialEffectState(int i9) {
            this.mValue = i9;
        }

        public int getValue() {
            return this.mValue;
        }
    }

    public COUIToolbar(Context context) {
        this(context, null);
    }

    private void addCustomCenterViews(List<View> list) {
        int childCount = getChildCount();
        WeakHashMap weakHashMap = t0.f1408a;
        int absoluteGravity = Gravity.getAbsoluteGravity(1, f0.d(this));
        list.clear();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            if (layoutParams.mViewType == 0 && shouldLayout(childAt) && getChildHorizontalGravity(layoutParams.gravity) == absoluteGravity) {
                list.add(childAt);
            }
        }
    }

    private void addCustomViewsWithGravity(List<View> list, int i9) {
        WeakHashMap weakHashMap = t0.f1408a;
        boolean z10 = f0.d(this) == 1;
        int childCount = getChildCount();
        int absoluteGravity = Gravity.getAbsoluteGravity(i9, f0.d(this));
        list.clear();
        if (!z10) {
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = getChildAt(i10);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.mViewType == 0 && shouldLayout(childAt) && getChildHorizontalGravity(layoutParams.gravity) == absoluteGravity) {
                    list.add(childAt);
                }
            }
            return;
        }
        for (int i11 = childCount - 1; i11 >= 0; i11--) {
            View childAt2 = getChildAt(i11);
            LayoutParams layoutParams2 = (LayoutParams) childAt2.getLayoutParams();
            if (layoutParams2.mViewType == 0 && shouldLayout(childAt2) && getChildHorizontalGravity(layoutParams2.gravity) == absoluteGravity) {
                list.add(childAt2);
            }
        }
    }

    private void addSystemView(View view) {
        LayoutParams layoutParamsGenerateLayoutParams;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParamsGenerateLayoutParams = generateDefaultLayoutParams();
        } else {
            layoutParamsGenerateLayoutParams = !checkLayoutParams(layoutParams) ? generateLayoutParams(layoutParams) : (LayoutParams) layoutParams;
        }
        layoutParamsGenerateLayoutParams.mViewType = 1;
        addView(view, layoutParamsGenerateLayoutParams);
    }

    public static void attachTitleOverlayForCrossFade(ViewGroup viewGroup, View view, RectF rectF, int i9) {
        WeakHashMap weakHashMap = t0.f1408a;
        f0.j(view, f0.d(viewGroup));
        int iMax = Math.max(Math.round(rectF.width()), 1);
        int iMax2 = Math.max(Math.round(rectF.height()), 1);
        view.measure(View.MeasureSpec.makeMeasureSpec(iMax, 1073741824), View.MeasureSpec.makeMeasureSpec(iMax2, 1073741824));
        view.layout(0, 0, iMax, iMax2);
        view.setX(rectF.left);
        view.setY(rectF.top);
        view.setAlpha(1.0f);
        view.setVisibility(i9);
        viewGroup.getOverlay().remove(view);
        viewGroup.getOverlay().add(view);
    }

    private EditModeTitleExitStarter buildEditModeTitleExitStarter(boolean z10) {
        if (z10 && this.mTitleExitOverlayPrepared) {
            return new EditModeTitleExitStarter() { // from class: com.coui.appcompat.toolbar.e
                @Override // com.coui.appcompat.toolbar.COUIToolbar.EditModeTitleExitStarter
                public final void startTitleExit(Runnable runnable) {
                    this.f4789a.lambda$buildEditModeTitleExitStarter$2(runnable);
                }
            };
        }
        return null;
    }

    private Runnable buildRegisterTitleCrossFadePreDrawRunnable(boolean z10, CharSequence charSequence, boolean z11) {
        return new g(this, z10, charSequence, z11);
    }

    private void calculateTitlePosition(int[] iArr) {
        int measuredWidth;
        int measuredWidth2;
        WeakHashMap weakHashMap = t0.f1408a;
        boolean z10 = f0.d(this) == 1;
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.coui_actionbar_menuitemview_item_spacing);
        iArr[0] = Math.max(this.mContentInsets.getLeft(), getPaddingLeft());
        iArr[1] = getMeasuredWidth() - Math.max(this.mContentInsets.getRight(), getPaddingRight());
        if (!shouldLayout(this.mMenuView) || this.mMenuView.getChildCount() == 0) {
            return;
        }
        if (this.mMenuView.getChildCount() == 1) {
            measuredWidth2 = this.mMenuView.getChildAt(0).getMeasuredWidth() + dimensionPixelSize;
            measuredWidth = 0;
        } else {
            measuredWidth = this.mMenuView.getChildAt(0).getMeasuredWidth() + dimensionPixelSize;
            measuredWidth2 = 0;
            for (int i9 = 1; i9 < this.mMenuView.getChildCount(); i9++) {
                measuredWidth2 += this.mMenuView.getChildAt(i9).getMeasuredWidth() + dimensionPixelSize;
            }
        }
        if (z10) {
            iArr[0] = iArr[0] + measuredWidth2;
            iArr[1] = iArr[1] - measuredWidth;
        } else {
            iArr[0] = iArr[0] + measuredWidth;
            iArr[1] = iArr[1] - measuredWidth2;
        }
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R$dimen.coui_toolbar_action_menu_inner_padding) + Math.max(iArr[0], getMeasuredWidth() - iArr[1]);
        if (this.mIsInsidePanel || v2.a.d(this.mTitleTextView, getMeasuredWidth(), dimensionPixelSize2 * 2) > 1) {
            return;
        }
        iArr[0] = dimensionPixelSize2;
        iArr[1] = getMeasuredWidth() - dimensionPixelSize2;
    }

    private void calculateToolbarPadding(MenuBuilder menuBuilder, int i9, boolean z10) {
        boolean z11 = true;
        boolean z12 = this.mHasCustomViewBeforeTitle || shouldLayout(this.mNavButtonView);
        if (!hasMenuItem(menuBuilder) && !z10) {
            z11 = false;
        }
        boolean zIsMaterialEffectOsSupported = ToolbarMaterialHelper.isMaterialEffectOsSupported();
        if (COUIResponsiveUtils.isSmallScreen(getContext(), View.MeasureSpec.getSize(i9))) {
            if (zIsMaterialEffectOsSupported) {
                this.mToolbarNormalPaddingLeft = getContext().getResources().getDimensionPixelOffset(R$dimen.toolbar_normal_padding_left_compat);
                this.mToolbarNormalPaddingRight = getContext().getResources().getDimensionPixelOffset(R$dimen.toolbar_normal_padding_right_compat);
            } else {
                this.mToolbarNormalPaddingLeft = getContext().getResources().getDimensionPixelOffset(z12 ? R$dimen.toolbar_normal_menu_padding_left_compat : R$dimen.toolbar_normal_padding_left_compat);
                this.mToolbarNormalPaddingRight = z11 ? getContext().getResources().getDimensionPixelOffset(R$dimen.toolbar_normal_menu_padding_right_compat) : getContext().getResources().getDimensionPixelOffset(R$dimen.toolbar_normal_padding_right_compat);
            }
            this.mToolbarCenterTitlePaddingLeft = getContext().getResources().getDimensionPixelOffset(R$dimen.toolbar_center_menu_padding_horizontal_compat);
        } else if (COUIResponsiveUtils.isMediumScreen(getContext(), View.MeasureSpec.getSize(i9), b3.d.f(getContext()))) {
            if (zIsMaterialEffectOsSupported) {
                this.mToolbarNormalPaddingLeft = getContext().getResources().getDimensionPixelOffset(R$dimen.toolbar_normal_padding_left_medium);
                this.mToolbarNormalPaddingRight = getContext().getResources().getDimensionPixelOffset(R$dimen.toolbar_normal_padding_right_medium);
            } else {
                this.mToolbarNormalPaddingLeft = getContext().getResources().getDimensionPixelOffset(z12 ? R$dimen.toolbar_normal_menu_padding_left_medium : R$dimen.toolbar_normal_padding_left_medium);
                this.mToolbarNormalPaddingRight = z11 ? getContext().getResources().getDimensionPixelOffset(R$dimen.toolbar_normal_menu_padding_right_medium) : getContext().getResources().getDimensionPixelOffset(R$dimen.toolbar_normal_padding_right_medium);
            }
            this.mToolbarCenterTitlePaddingLeft = getContext().getResources().getDimensionPixelOffset(R$dimen.toolbar_center_menu_padding_horizontal_medium);
        } else if (COUIResponsiveUtils.isLargeScreen(getContext(), View.MeasureSpec.getSize(i9), b3.d.f(getContext()))) {
            if (zIsMaterialEffectOsSupported) {
                this.mToolbarNormalPaddingLeft = getContext().getResources().getDimensionPixelOffset(R$dimen.toolbar_normal_padding_left_expanded);
                this.mToolbarNormalPaddingRight = getContext().getResources().getDimensionPixelOffset(R$dimen.toolbar_normal_padding_right_expanded);
            } else {
                this.mToolbarNormalPaddingLeft = getContext().getResources().getDimensionPixelOffset(z12 ? R$dimen.toolbar_normal_menu_padding_left_expanded : R$dimen.toolbar_normal_padding_left_expanded);
                this.mToolbarNormalPaddingRight = z11 ? getContext().getResources().getDimensionPixelOffset(R$dimen.toolbar_normal_menu_padding_right_expanded) : getContext().getResources().getDimensionPixelOffset(R$dimen.toolbar_normal_padding_right_expanded);
            }
            this.mToolbarCenterTitlePaddingLeft = getContext().getResources().getDimensionPixelOffset(R$dimen.toolbar_center_menu_padding_horizontal_expanded);
        }
        if (this.mIsInsideSideNavigationBar) {
            this.mToolbarCenterTitlePaddingLeft = getContext().getResources().getDimensionPixelOffset(R$dimen.toolbar_center_menu_padding_horizontal_medium);
        }
        this.mToolbarCenterTitlePaddingRight = this.mToolbarCenterTitlePaddingLeft;
        if (this.mIsTiny) {
            this.mToolbarNormalPaddingLeft = z12 ? 0 : getContext().getResources().getDimensionPixelOffset(R$dimen.toolbar_normal_menu_padding_tiny_left);
            this.mToolbarNormalPaddingRight = getContext().getResources().getDimensionPixelOffset(R$dimen.toolbar_normal_menu_padding_tiny_right);
        }
    }

    private void captureTitleExitOldPosition() {
        TextView textView = this.mTitleTextView;
        if (textView == null) {
            this.mTitleExitOverlayOldRect.setEmpty();
            return;
        }
        this.mTitleExitOverlayOldTitle = textView.getText();
        int left = this.mTitleTextView.getLeft();
        int top = this.mTitleTextView.getTop();
        this.mTitleExitOverlayOldRect.set(left, top, left + Math.max(this.mTitleTextView.getWidth(), 1), top + Math.max(this.mTitleTextView.getHeight(), 1));
    }

    private void changeBackViewParams() {
        ImageButton imageButton = this.mNavButtonView;
        if (imageButton == null || !this.mIsTiny) {
            return;
        }
        LayoutParams layoutParams = (LayoutParams) imageButton.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) layoutParams).width = getContext().getResources().getDimensionPixelOffset(R$dimen.coui_toolbar_back_view_tiny_width);
        this.mNavButtonView.setLayoutParams(layoutParams);
        this.mNavButtonView.setPadding(0, 0, 0, 0);
    }

    private void changeToolbarPadding(MenuBuilder menuBuilder, ImageButton imageButton, boolean z10, int i9, boolean z11) {
        int i10;
        if (menuBuilder == null && imageButton == null && !z11) {
            return;
        }
        calculateToolbarPadding(menuBuilder, i9, z11);
        if (this.mUseResponsivePadding) {
            boolean z12 = hasMenuItem(menuBuilder) || z11;
            boolean z13 = this.mIsTitleCenterStyle;
            int i11 = z13 ? this.mToolbarCenterTitlePaddingLeft : this.mToolbarNormalPaddingLeft;
            if (z12) {
                i10 = z13 ? this.mToolbarCenterTitlePaddingLeft : this.mToolbarNormalPaddingLeft;
            } else {
                i10 = useTextMenuItemPaddingEnd() ? this.mToolbarCenterTitlePaddingRight : this.mToolbarNormalPaddingRight;
            }
            if (z10) {
                setPadding(i10, getPaddingTop(), i11, getPaddingBottom());
            } else {
                setPadding(i11, getPaddingTop(), i10, getPaddingBottom());
            }
        }
    }

    private void clampTitleWidthIfNeeded(TextView textView, int i9) {
        if (textView == null || i9 < 0 || textView.getMeasuredWidth() <= i9) {
            return;
        }
        textView.measure(View.MeasureSpec.makeMeasureSpec(i9, 1073741824), View.MeasureSpec.makeMeasureSpec(textView.getMeasuredHeight(), 1073741824));
    }

    private List<View> collectToolbarActionViewsForEditTransition() {
        ArrayList arrayList = new ArrayList();
        if (shouldLayout(this.mNavButtonView)) {
            arrayList.add(this.mNavButtonView);
        }
        arrayList.addAll(resolveVisibleMenuItemViews());
        return arrayList;
    }

    private void configNavigationButtonBackground() {
        s2.b bVar = new s2.b(getContext());
        this.mMaskRippleDrawable = bVar;
        bVar.j(s2.b.i(0, getContext()));
        this.mNavButtonView.setBackground(this.mMaskRippleDrawable);
    }

    private Runnable createStructureSwitchOnceRunnable(Runnable runnable) {
        return new f(new boolean[]{false}, runnable, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ensureCollapseButtonView() {
        if (this.mCollapseButtonView == null) {
            ImageButton imageButton = new ImageButton(getContext(), null, R$attr.couiToolbarNavigationButtonStyle, R$style.Widget_COUI_Toolbar_Button_Navigation);
            this.mCollapseButtonView = imageButton;
            imageButton.setImageDrawable(this.mCollapseIcon);
            this.mCollapseButtonView.setContentDescription(this.mCollapseDescription);
            LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            layoutParamsGenerateDefaultLayoutParams.gravity = (this.mButtonGravity & 112) | 8388611;
            layoutParamsGenerateDefaultLayoutParams.mViewType = 2;
            this.mCollapseButtonView.setLayoutParams(layoutParamsGenerateDefaultLayoutParams);
            this.mCollapseButtonView.setOnClickListener(new View.OnClickListener() { // from class: com.coui.appcompat.toolbar.COUIToolbar.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    COUIToolbar.this.collapseActionView();
                }
            });
        }
    }

    private ToolbarGroupTransitionController ensureGroupTransitionController() {
        if (this.mGroupTransitionController == null) {
            this.mGroupTransitionController = new ToolbarGroupTransitionController();
        }
        return this.mGroupTransitionController;
    }

    private void ensureLogoView() {
        if (this.mLogoView == null) {
            this.mLogoView = new ImageView(getContext());
        }
    }

    private void ensureMenu() {
        ensureMenuView();
        if (this.mMenuView.peekMenu() == null) {
            MenuBuilder menuBuilder = (MenuBuilder) this.mMenuView.getMenu();
            if (this.mExpandedMenuPresenter == null) {
                this.mExpandedMenuPresenter = new ExpandedActionViewMenuPresenter();
            }
            this.mMenuView.setExpandedActionViewsExclusive(true);
            menuBuilder.addMenuPresenter(this.mExpandedMenuPresenter, this.mPopupContext);
        }
    }

    private void ensureMenuView() {
        if (this.mMenuView == null) {
            COUIActionMenuView cOUIActionMenuView = new COUIActionMenuView(getContext());
            this.mMenuView = cOUIActionMenuView;
            cOUIActionMenuView.setMenuItemUseMaterialEffectAttr(this.mUseMaterialEffectAttr);
            if (this.mIsDrawableMaterialEffect) {
                this.mMenuView.setMenuItemIsDrawableMaterialEffect(true);
            }
            int i9 = this.mCustomNonBlurFallbackColor;
            if (i9 != 0) {
                this.mMenuView.setMenuItemNonBlurFallbackColor(i9);
            }
            this.mMenuView.setMenuItemMaterialEffectType(this.mMaterialType);
            this.mMenuView.setId(R$id.coui_toolbar_more_view);
            this.mMenuView.setPopupTheme(this.mPopupTheme);
            this.mMenuView.setOnMenuItemClickListener(this.mMenuViewItemClickListener);
            this.mMenuView.setMenuCallbacks(this.mActionMenuPresenterCallback, this.mMenuBuilderCallback);
            LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            if (this.mIsTitleCenterStyle) {
                ((ViewGroup.MarginLayoutParams) layoutParamsGenerateDefaultLayoutParams).width = -1;
            } else {
                ((ViewGroup.MarginLayoutParams) layoutParamsGenerateDefaultLayoutParams).width = -2;
            }
            layoutParamsGenerateDefaultLayoutParams.gravity = (this.mButtonGravity & 112) | 8388613;
            this.mMenuView.setLayoutParams(layoutParamsGenerateDefaultLayoutParams);
            addSystemView(this.mMenuView);
        }
    }

    private void ensureNavButtonView() {
        if (this.mNavButtonView == null) {
            ImageButton imageButton = new ImageButton(getContext(), null, R$attr.couiToolbarNavigationButtonStyle, R$style.Widget_COUI_Toolbar_Button_Navigation);
            this.mNavButtonView = imageButton;
            imageButton.setId(R$id.coui_toolbar_back_view);
            this.mNavButtonView.setForceDarkAllowed(false);
            LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            layoutParamsGenerateDefaultLayoutParams.gravity = (this.mButtonGravity & 112) | 8388611;
            this.mNavButtonView.setLayoutParams(layoutParamsGenerateDefaultLayoutParams);
            if (ToolbarMaterialHelper.isMaterialEffectOsSupported()) {
                ToolbarMaterialHelper.applyIconButtonSize(this.mNavButtonView);
                this.mNavButtonEffectDelegate = ToolbarMaterialEffectDelegate.forToolbarButton(this.mNavButtonView);
                if (this.mUseMaterialEffectAttr != MaterialEffectState.FOLLOW_SYSTEM.getValue()) {
                    this.mNavButtonEffectDelegate.setUseMaterialEffectAttr(this.mUseMaterialEffectAttr);
                }
                if (this.mIsDrawableMaterialEffect) {
                    this.mNavButtonEffectDelegate.setIsDrawableMaterialEffect(true);
                }
                int i9 = this.mCustomNonBlurFallbackColor;
                if (i9 != 0) {
                    this.mNavButtonEffectDelegate.setCustomNonBlurFallbackColor(i9);
                }
                this.mNavButtonEffectDelegate.setMaterialEffectType(this.mMaterialType);
            } else {
                configNavigationButtonBackground();
            }
            changeBackViewParams();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ToolbarTextTransitionController ensureTextTransitionController() {
        if (this.mTextTransitionController == null) {
            this.mTextTransitionController = new ToolbarTextTransitionController();
        }
        return this.mTextTransitionController;
    }

    private void ensureTitleExitOverlayView() {
        if (this.mTitleExitOverlayView == null) {
            TextView textView = new TextView(getContext());
            this.mTitleExitOverlayView = textView;
            textView.setSingleLine();
            this.mTitleExitOverlayView.setEllipsize(TextUtils.TruncateAt.END);
            this.mTitleExitOverlayView.setVisibility(8);
            this.mTitleExitOverlayView.setIncludeFontPadding(false);
            this.mTitleExitOverlayView.setImportantForAccessibility(2);
        }
    }

    private void ensureTitleTextView() {
        if (this.mTitleTextView == null) {
            Context context = getContext();
            TextView textView = new TextView(context);
            this.mTitleTextView = textView;
            textView.setPaddingRelative(0, this.mTitlePaddingTop, 0, this.mTitlePaddingBottom);
            LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            layoutParamsGenerateDefaultLayoutParams.mTypeTitle = true;
            ((ViewGroup.MarginLayoutParams) layoutParamsGenerateDefaultLayoutParams).bottomMargin = this.mIsTiny ? 0 : this.mTitleMarginBottom;
            layoutParamsGenerateDefaultLayoutParams.gravity = (this.mButtonGravity & 112) | 8388613;
            this.mTitleTextView.setLayoutParams(layoutParamsGenerateDefaultLayoutParams);
            this.mTitleTextView.setSingleLine();
            this.mTitleTextView.setEllipsize(TextUtils.TruncateAt.END);
            int i9 = this.mTitleTextAppearance;
            if (i9 != 0) {
                setTitleTextAppearance(context, i9);
            }
            int i10 = this.mTitleTextColor;
            if (i10 != 0) {
                this.mTitleTextView.setTextColor(i10);
            }
            this.mTitleTextView.setTextAlignment(this.mIsTitleCenterStyle ? 4 : 5);
            if (this.mTitleType == 1) {
                this.mTitleTextView.setTextSize(0, v2.a.c(this.mTitleTextView.getTextSize(), getContext().getResources().getConfiguration().fontScale, 2));
            }
        }
    }

    private int getChildHorizontalGravity(int i9) {
        WeakHashMap weakHashMap = t0.f1408a;
        int iD = f0.d(this);
        int absoluteGravity = Gravity.getAbsoluteGravity(i9, iD) & 7;
        if (absoluteGravity == 1 || absoluteGravity == 3 || absoluteGravity == 5) {
            return absoluteGravity;
        }
        return iD == 1 ? 5 : 3;
    }

    private int getChildTop(View view, int i9) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i10 = i9 > 0 ? (measuredHeight - i9) / 2 : 0;
        int childVerticalGravity = getChildVerticalGravity(layoutParams.gravity);
        if (childVerticalGravity == 48) {
            return getPaddingTop() - i10;
        }
        if (childVerticalGravity == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin) - i10;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i11 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
        if (iMax < i11) {
            iMax = i11;
        } else {
            int i12 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i13 = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
            if (i12 < i13) {
                iMax = Math.max(0, iMax - (i13 - i12));
            }
        }
        return paddingTop + iMax;
    }

    private int getChildVerticalGravity(int i9) {
        int i10 = i9 & 112;
        return (i10 == 16 || i10 == 48 || i10 == 80) ? i10 : this.mGravity & 112;
    }

    private int getHorizontalMargins(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return androidx.core.view.k.b(marginLayoutParams) + androidx.core.view.k.c(marginLayoutParams);
    }

    private int getMinimumHeightCompat() {
        WeakHashMap weakHashMap = t0.f1408a;
        return e0.d(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public View getPreparedTitleExitOverlayForAnimation() {
        if (!this.mTitleExitOverlayPrepared || this.mTitleExitOverlayView == null || this.mTitleExitOverlayOldRect.isEmpty()) {
            return null;
        }
        attachTitleOverlayForCrossFade(this, this.mTitleExitOverlayView, this.mTitleExitOverlayOldRect, 0);
        TextView textView = this.mTitleTextView;
        if (textView != null) {
            textView.setAlpha(0.0f);
        }
        return this.mTitleExitOverlayView;
    }

    private int getVerticalMargins(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    private int getViewListMeasuredWidth(List<View> list, int[] iArr) {
        int i9 = iArr[0];
        int i10 = iArr[1];
        int size = list.size();
        int i11 = 0;
        int measuredWidth = 0;
        while (i11 < size) {
            View view = list.get(i11);
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            int i12 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin - i9;
            int i13 = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin - i10;
            int iMax = Math.max(0, i12);
            int iMax2 = Math.max(0, i13);
            int iMax3 = Math.max(0, -i12);
            int iMax4 = Math.max(0, -i13);
            measuredWidth += view.getMeasuredWidth() + iMax + iMax2;
            i11++;
            i10 = iMax4;
            i9 = iMax3;
        }
        return measuredWidth;
    }

    private boolean hasMenuItem(MenuBuilder menuBuilder) {
        return (menuBuilder == null || (menuBuilder.getNonActionItems().isEmpty() && menuBuilder.getActionItems().isEmpty())) ? false : true;
    }

    private boolean isDummyView(View view, LayoutParams layoutParams) {
        if (view == null || view.getClass() != View.class) {
            return false;
        }
        this.mDummyView = view;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$buildEditModeTitleExitStarter$1(Runnable runnable) {
        resetTitleExitOverlayState();
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$buildEditModeTitleExitStarter$2(Runnable runnable) {
        View preparedTitleExitOverlayForAnimation = getPreparedTitleExitOverlayForAnimation();
        if (preparedTitleExitOverlayForAnimation == null) {
            runnable.run();
        } else {
            ensureTextTransitionController().startCrossFade(preparedTitleExitOverlayForAnimation, null, new d(this, runnable, 1));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$buildRegisterTitleCrossFadePreDrawRunnable$3(boolean z10, CharSequence charSequence, boolean z11) {
        if (z10) {
            removeTextTransitionPreDraw();
            this.mTextTransitionPreDraw = new AnonymousClass4(charSequence, z11);
            getViewTreeObserver().addOnPreDrawListener(this.mTextTransitionPreDraw);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$createStructureSwitchOnceRunnable$0(boolean[] zArr, Runnable runnable) {
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        if (runnable != null) {
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$scheduleEditModeButtonGroupSequence$4(Runnable runnable, Runnable runnable2) {
        if (runnable != null) {
            runnable.run();
        }
        schedulePhaseInIncomingMenuTransitionAfterStructure(runnable2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$scheduleEditModeButtonGroupSequence$5(int[] iArr, Runnable runnable) {
        int i9 = iArr[0] - 1;
        iArr[0] = i9;
        if (i9 == 0) {
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$scheduleEditModeButtonGroupSequence$6(Runnable runnable, Runnable runnable2, EditModeTitleExitStarter editModeTitleExitStarter, ToolbarGroupTransitionController toolbarGroupTransitionController) {
        List<View> listCollectToolbarActionViewsForEditTransition = collectToolbarActionViewsForEditTransition();
        androidx.emoji2.text.k kVar = new androidx.emoji2.text.k(this, 2, runnable, runnable2);
        int i9 = !listCollectToolbarActionViewsForEditTransition.isEmpty() ? 1 : 0;
        if (editModeTitleExitStarter != null) {
            i9++;
        }
        if (i9 == 0) {
            kVar.run();
            return;
        }
        l0 l0Var = new l0(10, new int[]{i9}, kVar);
        if (!listCollectToolbarActionViewsForEditTransition.isEmpty()) {
            toolbarGroupTransitionController.startTransition(listCollectToolbarActionViewsForEditTransition, false, l0Var);
        }
        if (editModeTitleExitStarter != null) {
            editModeTitleExitStarter.startTitleExit(l0Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$schedulePhaseInIncomingMenuTransition$8() {
        ensureGroupTransitionController().startTransition(collectToolbarActionViewsForEditTransition(), true, null);
    }

    private int layoutChildLeft(View view, int i9, int i10, int[] iArr, int i11) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int i12 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin - iArr[0];
        int iMax = Math.max(0, i12) + i9;
        iArr[0] = Math.max(0, -i12);
        int childTop = getChildTop(view, i11);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, childTop, Math.min(i10, iMax + measuredWidth), view.getMeasuredHeight() + childTop);
        return measuredWidth + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + iMax;
    }

    private int layoutChildRight(View view, int i9, int i10, int[] iArr, int i11) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int i12 = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin - iArr[1];
        int iMax = i10 - Math.max(0, i12);
        iArr[1] = Math.max(0, -i12);
        int childTop = getChildTop(view, i11);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(Math.max(i9, iMax - measuredWidth), childTop, iMax, view.getMeasuredHeight() + childTop);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin);
    }

    private int measureChildCollapseMargins(View view, int i9, int i10, int i11, int i12, int[] iArr) {
        return measureChildCollapseMargins(view, i9, i10, CborTagType.MAX_VALUE, i11, i12, iArr);
    }

    private void measureChildConstrained(View view, int i9, int i10, int i11, int i12, int i13) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i9, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i10, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i11, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i12, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i13 >= 0) {
            if (mode != 0) {
                i13 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i13);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i13, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    private void measureChildMaxWidthConstrained(View view, int i9, int i10, int i11, int i12, int i13) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i9, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i10, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i12, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i13 >= 0) {
            if (mode != 0) {
                i13 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i13);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i13, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
        if (i11 <= 0 || view.getMeasuredWidth() <= i11) {
            return;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec(i11, 1073741824), childMeasureSpec2);
    }

    private void prepareAttachedSearchBarForStructureChange() {
        for (int i9 = 0; i9 < getChildCount(); i9++) {
            View childAt = getChildAt(i9);
            if (childAt instanceof COUISearchBar) {
                ((COUISearchBar) childAt).getClass();
                return;
            }
        }
    }

    private void prepareExitOverlayBeforeStructureSwitch() {
        this.mTitleExitOverlayPrepared = false;
        if (TextUtils.isEmpty(this.mTitleExitOverlayOldTitle) || this.mTitleTextView == null || this.mTitleExitOverlayOldRect.isEmpty()) {
            return;
        }
        ensureTitleExitOverlayView();
        TextView textView = this.mTitleExitOverlayView;
        if (textView == null) {
            return;
        }
        textView.setText(this.mTitleExitOverlayOldTitle);
        copyTitleAppearance(this.mTitleExitOverlayView, this.mTitleTextView);
        attachTitleOverlayForCrossFade(this, this.mTitleExitOverlayView, this.mTitleExitOverlayOldRect, 4);
        this.mTitleExitOverlayPrepared = true;
    }

    private void prepareTitleExitOverlayForEditTransitionIfNeeded(boolean z10) {
        if (z10) {
            captureTitleExitOldPosition();
            prepareExitOverlayBeforeStructureSwitch();
        }
    }

    private void refreshWidthLimits(int i9) {
        if (COUIResponsiveUtils.isSmallScreen(getContext(), i9)) {
            this.mSectionGap = this.mSectionGapSmall;
        } else {
            this.mSectionGap = this.mSectionGapMediumLarge;
        }
    }

    private void releaseTransitionControllers() {
        ToolbarTextTransitionController toolbarTextTransitionController = this.mTextTransitionController;
        if (toolbarTextTransitionController != null) {
            toolbarTextTransitionController.release();
            this.mTextTransitionController = null;
        }
        ToolbarGroupTransitionController toolbarGroupTransitionController = this.mGroupTransitionController;
        if (toolbarGroupTransitionController != null) {
            toolbarGroupTransitionController.release();
            this.mGroupTransitionController = null;
        }
    }

    private void removeGroupTransitionPreDraw() {
        if (this.mGroupTransitionPreDraw != null) {
            ViewTreeObserver viewTreeObserver = getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.mGroupTransitionPreDraw);
            }
            this.mGroupTransitionPreDraw = null;
        }
    }

    private void removeTextTransitionPreDraw() {
        if (this.mTextTransitionPreDraw != null) {
            ViewTreeObserver viewTreeObserver = getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.mTextTransitionPreDraw);
            }
            this.mTextTransitionPreDraw = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resetTitleExitOverlayState() {
        this.mTitleExitOverlayOldTitle = null;
        this.mTitleExitOverlayPrepared = false;
        this.mTitleExitOverlayOldRect.setEmpty();
        if (this.mTitleExitOverlayView != null) {
            getOverlay().remove(this.mTitleExitOverlayView);
            this.mTitleExitOverlayView.setVisibility(8);
            this.mTitleExitOverlayView.setAlpha(1.0f);
        }
    }

    private List<View> resolveVisibleMenuItemViews() {
        ArrayList arrayList = new ArrayList();
        COUIActionMenuView cOUIActionMenuView = this.mMenuView;
        if (cOUIActionMenuView != null && cOUIActionMenuView.getVisibility() == 0) {
            int childCount = this.mMenuView.getChildCount();
            for (int i9 = 0; i9 < childCount; i9++) {
                View childAt = this.mMenuView.getChildAt(i9);
                if (childAt != null && childAt.getVisibility() == 0) {
                    arrayList.add(childAt);
                }
            }
        }
        return arrayList;
    }

    private void scheduleEditModeButtonGroupSequence(Runnable runnable, EditModeTitleExitStarter editModeTitleExitStarter, Runnable runnable2) {
        af.b bVar = new af.b(this, runnable, runnable2, editModeTitleExitStarter, ensureGroupTransitionController(), 1);
        if (isAttachedToWindow()) {
            bVar.run();
        } else {
            post(bVar);
        }
    }

    private void scheduleGroupTransitionPreDraw(final Runnable runnable) {
        removeGroupTransitionPreDraw();
        this.mGroupTransitionPreDraw = new ViewTreeObserver.OnPreDrawListener() { // from class: com.coui.appcompat.toolbar.COUIToolbar.5
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                ViewTreeObserver viewTreeObserver = COUIToolbar.this.getViewTreeObserver();
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnPreDrawListener(this);
                }
                COUIToolbar.this.mGroupTransitionPreDraw = null;
                runnable.run();
                return true;
            }
        };
        getViewTreeObserver().addOnPreDrawListener(this.mGroupTransitionPreDraw);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: schedulePhaseInIncomingMenuTransition, reason: merged with bridge method [inline-methods] */
    public void lambda$schedulePhaseInIncomingMenuTransitionAfterStructure$7(Runnable runnable) {
        if (runnable != null) {
            runnable.run();
        }
        scheduleGroupTransitionPreDraw(new h(this, 2));
    }

    private void schedulePhaseInIncomingMenuTransitionAfterStructure(Runnable runnable) {
        if (isAttachedToWindow()) {
            lambda$schedulePhaseInIncomingMenuTransitionAfterStructure$7(runnable);
        } else {
            post(new d(this, runnable, 0));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setChildVisibilityForExpandedActionView(boolean z10) {
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (((LayoutParams) childAt.getLayoutParams()).mViewType != 2 && childAt != this.mMenuView) {
                childAt.setVisibility(z10 ? 8 : 0);
            }
        }
    }

    private boolean shouldCollapse() {
        if (!this.mCollapsible) {
            return false;
        }
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (shouldLayout(childAt) && childAt.getMeasuredWidth() > 0 && childAt.getMeasuredHeight() > 0) {
                return false;
            }
        }
        return true;
    }

    private boolean shouldLayout(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    private void softCancelTitleContentTransition() {
        removeTextTransitionPreDraw();
        resetTitleExitOverlayState();
        ToolbarTextTransitionController toolbarTextTransitionController = this.mTextTransitionController;
        if (toolbarTextTransitionController != null) {
            toolbarTextTransitionController.cancelAll();
        }
    }

    private void updateChildVisibilityForExpandedActionView(View view) {
        if (((LayoutParams) view.getLayoutParams()).mViewType == 2 || view == this.mMenuView) {
            return;
        }
        view.setVisibility(this.mExpandedActionView != null ? 8 : 0);
    }

    private boolean useTextMenuItemPaddingEnd() {
        COUIActionMenuView cOUIActionMenuView = this.mMenuView;
        return this.mIsTitleCenterStyle || ((cOUIActionMenuView == null || cOUIActionMenuView.getChildCount() != 1 || !(this.mMenuView.getChildAt(0) instanceof COUIActionMenuItemView)) ? false : ((COUIActionMenuItemView) this.mMenuView.getChildAt(0)).isTextMenuItem());
    }

    public void cancelTransition() {
        softCancelTitleContentTransition();
        removeGroupTransitionPreDraw();
        ToolbarGroupTransitionController toolbarGroupTransitionController = this.mGroupTransitionController;
        if (toolbarGroupTransitionController != null) {
            toolbarGroupTransitionController.cancelAll();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof LayoutParams);
    }

    public void clearMenu() {
        this.mResId = 0;
        getMenu().clear();
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void collapseActionView() {
        ExpandedActionViewMenuPresenter expandedActionViewMenuPresenter = this.mExpandedMenuPresenter;
        MenuItemImpl menuItemImpl = expandedActionViewMenuPresenter == null ? null : expandedActionViewMenuPresenter.mCurrentExpandedItem;
        if (menuItemImpl != null) {
            menuItemImpl.collapseActionView();
        }
    }

    public void copyTitleAppearance(TextView textView, TextView textView2) {
        if (textView2 == null) {
            return;
        }
        textView.setTextSize(0, textView2.getTextSize());
        textView.setTypeface(textView2.getTypeface());
        textView.setTextColor(textView2.getCurrentTextColor());
        textView.setGravity(textView2.getGravity());
        textView.setIncludeFontPadding(textView2.getIncludeFontPadding());
        textView.setPadding(textView2.getPaddingLeft(), textView2.getPaddingTop(), textView2.getPaddingRight(), textView2.getPaddingBottom());
        textView.setTextAlignment(textView2.getTextAlignment());
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void dismissPopupMenus() {
        COUIActionMenuView cOUIActionMenuView = this.mMenuView;
        if (cOUIActionMenuView != null) {
            cOUIActionMenuView.dismissPopupMenus();
        }
    }

    public void editModeGroupTransition(Runnable runnable, EditModeTitleExitStarter editModeTitleExitStarter, Runnable runnable2) {
        prepareAttachedSearchBarForStructureChange();
        scheduleEditModeButtonGroupSequence(runnable, editModeTitleExitStarter, runnable2);
    }

    @Override // com.coui.appcompat.poplist.p0
    public int getBarrierDirection() {
        if (getDisplayFrame().isEmpty()) {
            return -1;
        }
        if (this.mWindowFrame == null) {
            this.mWindowFrame = new Rect();
        }
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(com.support.poplist.R$dimen.coui_popup_list_window_min_window_height_to_apply_vertical_barrier);
        getRootView().getGlobalVisibleRect(this.mWindowFrame);
        return (this.mWindowFrame.height() > dimensionPixelSize && this.mWindowFrame.bottom - this.mDisplayFrame.bottom > dimensionPixelSize) ? 1 : -1;
    }

    public TextView getCOUITitleTextView() {
        ensureTitleTextView();
        return this.mTitleTextView;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public int getContentInsetEnd() {
        return this.mContentInsets.getEnd();
    }

    @Override // androidx.appcompat.widget.Toolbar
    public int getContentInsetLeft() {
        return this.mContentInsets.getLeft();
    }

    @Override // androidx.appcompat.widget.Toolbar
    public int getContentInsetRight() {
        return this.mContentInsets.getRight();
    }

    @Override // androidx.appcompat.widget.Toolbar
    public int getContentInsetStart() {
        return this.mContentInsets.getStart();
    }

    @Override // com.coui.appcompat.poplist.p0
    public Rect getDisplayFrame() {
        if (this.mDisplayFrame == null) {
            this.mDisplayFrame = new Rect();
        }
        getGlobalVisibleRect(this.mDisplayFrame);
        return this.mDisplayFrame;
    }

    public boolean getIsTitleCenterStyle() {
        return this.mIsTitleCenterStyle;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public Drawable getLogo() {
        ImageView imageView = this.mLogoView;
        if (imageView != null) {
            return imageView.getDrawable();
        }
        return null;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public CharSequence getLogoDescription() {
        ImageView imageView = this.mLogoView;
        if (imageView != null) {
            return imageView.getContentDescription();
        }
        return null;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public Menu getMenu() {
        ensureMenu();
        return this.mMenuView.getMenu();
    }

    public COUIActionMenuView getMenuView() {
        ensureMenuView();
        return this.mMenuView;
    }

    public ToolbarMaterialEffectDelegate getNavButtonEffectDelegate() {
        return this.mNavButtonEffectDelegate;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public CharSequence getNavigationContentDescription() {
        ImageButton imageButton = this.mNavButtonView;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public Drawable getNavigationIcon() {
        ImageButton imageButton = this.mNavButtonView;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    @Override // com.coui.appcompat.poplist.p0
    public Rect getOutsets() {
        return TOOLBAR_OUTSETS;
    }

    public View getOverFlowMenuButton() {
        COUIActionMenuView cOUIActionMenuView = this.mMenuView;
        if (cOUIActionMenuView != null) {
            return cOUIActionMenuView.getOverFlowMenuButton();
        }
        return null;
    }

    public ToolbarMaterialEffectDelegate getOverflowButtonEffectDelegate() {
        COUIActionMenuView cOUIActionMenuView = this.mMenuView;
        if (cOUIActionMenuView != null) {
            return cOUIActionMenuView.getOverflowButtonEffectDelegate();
        }
        return null;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public Drawable getOverflowIcon() {
        ensureMenu();
        return this.mMenuView.getOverflowIcon();
    }

    @Override // com.coui.appcompat.poplist.p0
    public boolean getPopupMenuRuleEnabled() {
        return this.mPopupRuleEnable;
    }

    @Override // com.coui.appcompat.poplist.p0
    public /* bridge */ /* synthetic */ boolean getPopupMenuVerticalRuleEnabled() {
        return true;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public int getPopupTheme() {
        return this.mPopupTheme;
    }

    public int getSectionGapMediumLarge() {
        return this.mSectionGapMediumLarge;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public CharSequence getSubtitle() {
        return this.mSubtitleText;
    }

    public ToolbarMaterialEffectDelegate getTextButtonEffectDelegate() {
        return this.mTextButtonEffectDelegate;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public CharSequence getTitle() {
        return this.mTitleText;
    }

    public View getTitleView() {
        return this.mTitleTextView;
    }

    @Override // com.coui.appcompat.poplist.p0
    public int getType() {
        return 2;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void inflateMenu(int i9) {
        super.inflateMenu(i9);
        this.mResId = i9;
        if (this.mMenuView != null) {
            this.mMenuView.clearRedDotInfo();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.mShowOverflowMenuRunnable);
        releaseTransitionControllers();
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.mEatingHover = false;
        }
        if (!this.mEatingHover) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.mEatingHover = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.mEatingHover = false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02df  */
    /* JADX WARN: Code duplicated, block: B:103:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:105:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:107:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:113:0x0320  */
    /* JADX WARN: Code duplicated, block: B:115:0x0325  */
    /* JADX WARN: Code duplicated, block: B:117:0x0342  */
    /* JADX WARN: Code duplicated, block: B:118:0x0345  */
    /* JADX WARN: Code duplicated, block: B:119:0x0347  */
    /* JADX WARN: Code duplicated, block: B:124:0x036a  */
    /* JADX WARN: Code duplicated, block: B:127:0x0389  */
    /* JADX WARN: Code duplicated, block: B:129:0x038d  */
    /* JADX WARN: Code duplicated, block: B:131:0x0394  */
    /* JADX WARN: Code duplicated, block: B:133:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:139:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:141:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:143:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:145:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:150:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:152:0x040e  */
    /* JADX WARN: Code duplicated, block: B:153:0x0411  */
    /* JADX WARN: Code duplicated, block: B:155:0x0415  */
    /* JADX WARN: Code duplicated, block: B:158:0x0423  */
    /* JADX WARN: Code duplicated, block: B:15:0x006e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:160:0x0431  */
    /* JADX WARN: Code duplicated, block: B:165:0x043e  */
    /* JADX WARN: Code duplicated, block: B:169:0x046a  */
    /* JADX WARN: Code duplicated, block: B:16:0x0070  */
    /* JADX WARN: Code duplicated, block: B:170:0x047f  */
    /* JADX WARN: Code duplicated, block: B:172:0x0482  */
    /* JADX WARN: Code duplicated, block: B:174:0x0499 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:177:0x04a2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:178:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:179:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:17:0x0082  */
    /* JADX WARN: Code duplicated, block: B:181:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:182:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:185:0x04be  */
    /* JADX WARN: Code duplicated, block: B:187:0x04c6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:194:0x04db  */
    /* JADX WARN: Code duplicated, block: B:196:0x04df  */
    /* JADX WARN: Code duplicated, block: B:198:0x04f1  */
    /* JADX WARN: Code duplicated, block: B:199:0x04f4  */
    /* JADX WARN: Code duplicated, block: B:201:0x04ff  */
    /* JADX WARN: Code duplicated, block: B:203:0x050b  */
    /* JADX WARN: Code duplicated, block: B:204:0x0519  */
    /* JADX WARN: Code duplicated, block: B:207:0x052c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:208:0x052e  */
    /* JADX WARN: Code duplicated, block: B:209:0x0535  */
    /* JADX WARN: Code duplicated, block: B:20:0x009a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:211:0x0538  */
    /* JADX WARN: Code duplicated, block: B:212:0x053f  */
    /* JADX WARN: Code duplicated, block: B:215:0x0567  */
    /* JADX WARN: Code duplicated, block: B:217:0x0587 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:218:0x0589  */
    /* JADX WARN: Code duplicated, block: B:219:0x0594  */
    /* JADX WARN: Code duplicated, block: B:21:0x009c  */
    /* JADX WARN: Code duplicated, block: B:222:0x05ac  */
    /* JADX WARN: Code duplicated, block: B:224:0x05cf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:225:0x05d1  */
    /* JADX WARN: Code duplicated, block: B:226:0x05da  */
    /* JADX WARN: Code duplicated, block: B:229:0x05f0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:230:0x05f2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:231:0x05f4  */
    /* JADX WARN: Code duplicated, block: B:233:0x05f8  */
    /* JADX WARN: Code duplicated, block: B:236:0x0601  */
    /* JADX WARN: Code duplicated, block: B:23:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:240:0x060c  */
    /* JADX WARN: Code duplicated, block: B:243:0x0613  */
    /* JADX WARN: Code duplicated, block: B:244:0x061b  */
    /* JADX WARN: Code duplicated, block: B:247:0x0628  */
    /* JADX WARN: Code duplicated, block: B:248:0x065d  */
    /* JADX WARN: Code duplicated, block: B:250:0x0662  */
    /* JADX WARN: Code duplicated, block: B:251:0x0692  */
    /* JADX WARN: Code duplicated, block: B:253:0x0695  */
    /* JADX WARN: Code duplicated, block: B:255:0x069d  */
    /* JADX WARN: Code duplicated, block: B:257:0x06a1  */
    /* JADX WARN: Code duplicated, block: B:259:0x06a5  */
    /* JADX WARN: Code duplicated, block: B:25:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:262:0x06ae  */
    /* JADX WARN: Code duplicated, block: B:266:0x06b9  */
    /* JADX WARN: Code duplicated, block: B:269:0x06c0  */
    /* JADX WARN: Code duplicated, block: B:270:0x06c8  */
    /* JADX WARN: Code duplicated, block: B:273:0x06d3  */
    /* JADX WARN: Code duplicated, block: B:274:0x0707  */
    /* JADX WARN: Code duplicated, block: B:276:0x070c  */
    /* JADX WARN: Code duplicated, block: B:277:0x073a  */
    /* JADX WARN: Code duplicated, block: B:279:0x073d  */
    /* JADX WARN: Code duplicated, block: B:27:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:282:0x074a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:283:0x074c  */
    /* JADX WARN: Code duplicated, block: B:284:0x075c  */
    /* JADX WARN: Code duplicated, block: B:302:0x03b8 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:310:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x00e8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:34:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:35:0x00fe A[PHI: r12
      0x00fe: PHI (r12v5 int) = (r12v4 int), (r12v40 int), (r12v41 int) binds: [B:30:0x00e6, B:33:0x00f9, B:34:0x00fb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:36:0x0102  */
    /* JADX WARN: Code duplicated, block: B:38:0x0113  */
    /* JADX WARN: Code duplicated, block: B:55:0x0176  */
    /* JADX WARN: Code duplicated, block: B:58:0x0181  */
    /* JADX WARN: Code duplicated, block: B:60:0x0196  */
    /* JADX WARN: Code duplicated, block: B:61:0x0198 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x019a  */
    /* JADX WARN: Code duplicated, block: B:65:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:67:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:72:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:77:0x0223 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x0225  */
    /* JADX WARN: Code duplicated, block: B:79:0x0234  */
    /* JADX WARN: Code duplicated, block: B:82:0x024a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x024c  */
    /* JADX WARN: Code duplicated, block: B:84:0x025a  */
    /* JADX WARN: Code duplicated, block: B:87:0x0277  */
    /* JADX WARN: Code duplicated, block: B:89:0x027c  */
    /* JADX WARN: Code duplicated, block: B:91:0x0299  */
    /* JADX WARN: Code duplicated, block: B:92:0x029c  */
    /* JADX WARN: Code duplicated, block: B:93:0x029e  */
    /* JADX WARN: Code duplicated, block: B:98:0x02c1  */
    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i9, int i10, int i11, int i12) {
        int[] iArr;
        int iLayoutChildRight;
        boolean zIsSmallScreen;
        int i13;
        int iLayoutChildLeft;
        int i14;
        int iLayoutChildLeft2;
        int[] iArr2;
        int iMax;
        int iMin;
        int size;
        int i15;
        int i16;
        LayoutParams layoutParams;
        int size2;
        int i17;
        int iLayoutChildRight2;
        int i18;
        LayoutParams layoutParams2;
        int i19;
        int i20;
        LayoutParams layoutParams3;
        boolean zShouldLayout;
        boolean zShouldLayout2;
        int measuredHeight;
        TextView textView;
        TextView textView2;
        LayoutParams layoutParams4;
        LayoutParams layoutParams5;
        boolean z11;
        int i21;
        int paddingTop;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int iMax2;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int iMin2;
        int i34;
        int i35;
        int i36;
        int measuredWidth;
        int measuredWidth2;
        int iMax3;
        int width;
        int i37;
        int measuredWidth3;
        int width2;
        int i38;
        int measuredWidth4;
        int width3;
        int i39;
        int iMax4;
        int i40;
        int i41;
        int i42;
        int i43;
        int i44;
        int i45;
        int i46;
        int i47;
        int size3;
        int iLayoutChildLeft3;
        int i48;
        ViewGroup.LayoutParams layoutParams6;
        int iLayoutChildRight3;
        int i49;
        ViewGroup.LayoutParams layoutParams7;
        int iLayoutChildLeft4;
        int i50;
        ViewGroup.LayoutParams layoutParams8;
        int[] iArr3;
        int i51;
        int i52;
        int size4;
        int iLayoutChildLeft5;
        int i53;
        ViewGroup.LayoutParams layoutParams9;
        int i54;
        int iLayoutChildRight4;
        int iLayoutChildRight5;
        int iLayoutChildLeft6;
        WeakHashMap weakHashMap = t0.f1408a;
        boolean z12 = f0.d(this) == 1;
        int width4 = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i55 = width4 - paddingRight;
        int[] iArr4 = this.mTempMargins;
        iArr4[0] = 0;
        iArr4[1] = 0;
        int minimumHeightCompat = getMinimumHeightCompat();
        if (shouldLayout(this.mNavButtonView)) {
            if (z12) {
                iArr = iArr4;
                iLayoutChildRight = layoutChildRight(this.mNavButtonView, paddingLeft, i55, iArr4, minimumHeightCompat);
            } else {
                iArr = iArr4;
                paddingLeft = layoutChildLeft(this.mNavButtonView, paddingLeft, i55, iArr, minimumHeightCompat);
            }
            if (shouldLayout(this.mCollapseButtonView)) {
                if (z12) {
                    iLayoutChildRight = layoutChildRight(this.mCollapseButtonView, paddingLeft, iLayoutChildRight, iArr, minimumHeightCompat);
                } else {
                    paddingLeft = layoutChildLeft(this.mCollapseButtonView, paddingLeft, iLayoutChildRight, iArr, minimumHeightCompat);
                }
            }
            if (shouldLayout(this.mTextButton)) {
                if (z12) {
                    iLayoutChildLeft6 = layoutChildLeft(this.mTextButton, paddingLeft, iLayoutChildRight, iArr, minimumHeightCompat);
                    if (shouldLayout(this.mMenuView)) {
                        iLayoutChildLeft6 += this.mGapBetweenTextButtonAndMenuView;
                    }
                    paddingLeft = iLayoutChildLeft6;
                } else {
                    iLayoutChildRight5 = layoutChildRight(this.mTextButton, paddingLeft, iLayoutChildRight, iArr, minimumHeightCompat);
                    if (shouldLayout(this.mMenuView)) {
                        iLayoutChildRight5 -= this.mGapBetweenTextButtonAndMenuView;
                    }
                    iLayoutChildRight = iLayoutChildRight5;
                }
            }
            zIsSmallScreen = COUIResponsiveUtils.isSmallScreen(getContext(), getMeasuredWidth());
            if (!shouldLayout(this.mMenuView)) {
                i13 = paddingLeft;
                iLayoutChildLeft = iLayoutChildRight;
            } else if (z12) {
                paddingLeft = layoutChildLeft(this.mMenuView, paddingLeft, iLayoutChildRight, iArr, minimumHeightCompat);
                if (!zIsSmallScreen) {
                    paddingLeft += this.mGapBeforeMenuView;
                }
                i13 = paddingLeft;
                iLayoutChildLeft = iLayoutChildRight;
            } else {
                iLayoutChildRight4 = layoutChildRight(this.mMenuView, paddingLeft, iLayoutChildRight, iArr, minimumHeightCompat);
                if (!zIsSmallScreen) {
                    iLayoutChildRight4 -= this.mGapBeforeMenuView;
                }
                i13 = paddingLeft;
                iLayoutChildLeft = iLayoutChildRight4;
            }
            if (shouldLayout(this.mSegmentButton) && !this.mIsTitleCenterStyle) {
                int measuredWidth5 = this.mSegmentButton.getMeasuredWidth();
                int i56 = (width4 / 2) - (measuredWidth5 / 2);
                int i57 = measuredWidth5 + i56;
                if (i56 < i13) {
                    i54 = i13;
                } else {
                    if (i57 > iLayoutChildLeft) {
                        i56 -= i57 - iLayoutChildLeft;
                    }
                    i54 = i56;
                }
                LayoutParams layoutParams10 = (LayoutParams) this.mSegmentButton.getLayoutParams();
                if (z12) {
                    int i58 = iLayoutChildLeft;
                    iLayoutChildLeft2 = layoutChildLeft(this.mSegmentButton, i54, iLayoutChildLeft, iArr, minimumHeightCompat);
                    i14 = i58;
                } else {
                    iLayoutChildLeft = layoutChildLeft(this.mSegmentButton, i54, iLayoutChildLeft, iArr, minimumHeightCompat) - (this.mSegmentButton.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams10).rightMargin);
                }
                if (shouldLayout(this.mTitleTextView)) {
                    addCustomViewsWithGravity(this.mTempViews, 1);
                    iArr3 = iArr;
                    int viewListMeasuredWidth = getViewListMeasuredWidth(this.mTempViews, iArr3);
                    i51 = (width4 / 2) - (viewListMeasuredWidth / 2);
                    i52 = viewListMeasuredWidth + i51;
                    if (i51 < iLayoutChildLeft2) {
                        i51 = iLayoutChildLeft2;
                    } else if (i52 > i14) {
                        i51 -= i52 - i14;
                    }
                    size4 = this.mTempViews.size();
                    iLayoutChildLeft5 = i51;
                    i53 = 0;
                    while (i53 < size4) {
                        layoutParams9 = this.mTempViews.get(i53).getLayoutParams();
                        if (layoutParams9 != null || !(layoutParams9 instanceof LayoutParams) || !((LayoutParams) layoutParams9).mTypeSegmentButton) {
                            iLayoutChildLeft5 = layoutChildLeft(this.mTempViews.get(i53), iLayoutChildLeft5, i14, iArr3, minimumHeightCompat);
                        }
                        i53++;
                        iArr3 = iArr3;
                        size4 = size4;
                        i14 = i14;
                    }
                    iArr = iArr3;
                }
                int i59 = i14;
                iArr2 = iArr;
                iArr2[0] = Math.max(0, getContentInsetLeft() - iLayoutChildLeft2);
                iArr2[1] = Math.max(0, getContentInsetRight() - (i55 - i59));
                iMax = Math.max(iLayoutChildLeft2, getContentInsetLeft());
                iMin = Math.min(i59, width4 - getContentInsetRight());
                if (shouldLayout(this.mExpandedActionView)) {
                    if (z12) {
                        iMin = layoutChildRight(this.mExpandedActionView, iMax, iMin, iArr2, minimumHeightCompat);
                    } else {
                        iMax = layoutChildLeft(this.mExpandedActionView, iMax, iMin, iArr2, minimumHeightCompat);
                    }
                }
                if (shouldLayout(this.mLogoView)) {
                    if (z12) {
                        iMin = layoutChildRight(this.mLogoView, iMax, iMin, iArr2, minimumHeightCompat);
                    } else {
                        iMax = layoutChildLeft(this.mLogoView, iMax, iMin, iArr2, minimumHeightCompat);
                    }
                }
                addCustomViewsWithGravity(this.mTempViews, 3);
                size = this.mTempViews.size();
                if (this.mHasSearchViewFlag) {
                    iLayoutChildLeft4 = iMax;
                    i50 = 0;
                    while (i50 < size) {
                        layoutParams8 = this.mTempViews.get(i50).getLayoutParams();
                        if (!isDummyView(this.mTempViews.get(i50), (LayoutParams) layoutParams8)) {
                            if (layoutParams8 == null && (layoutParams8 instanceof LayoutParams) && ((LayoutParams) layoutParams8).mTypeSearch) {
                                layoutChildLeft(this.mTempViews.get(i50), 0, width4, this.mSearchCollapsingMargins, 0);
                            } else {
                                iLayoutChildLeft4 = layoutChildLeft(this.mTempViews.get(i50), iLayoutChildLeft4, iMin, iArr2, minimumHeightCompat);
                            }
                        }
                        i50++;
                        size = size;
                    }
                    i16 = iLayoutChildLeft4;
                } else {
                    int iLayoutChildLeft7 = iMax;
                    i15 = 0;
                    while (i15 < size) {
                        View view = this.mTempViews.get(i15);
                        layoutParams = (LayoutParams) view.getLayoutParams();
                        if (layoutParams.mTypeTextButton && !isDummyView(view, layoutParams)) {
                            iLayoutChildLeft7 = layoutChildLeft(view, iLayoutChildLeft7, iMin, iArr2, minimumHeightCompat);
                        }
                        i15++;
                        size = size;
                    }
                    i16 = iLayoutChildLeft7;
                }
                addCustomViewsWithGravity(this.mTempViews, 5);
                size2 = this.mTempViews.size();
                if (this.mHasSearchViewFlag) {
                    iLayoutChildRight3 = iMin;
                    i49 = 0;
                    while (i49 < size2) {
                        layoutParams7 = this.mTempViews.get(i49).getLayoutParams();
                        if (!isDummyView(this.mTempViews.get(i49), (LayoutParams) layoutParams7)) {
                            if (layoutParams7 == null && (layoutParams7 instanceof LayoutParams) && ((LayoutParams) layoutParams7).mTypeSearch) {
                                layoutChildRight(this.mTempViews.get(i49), 0, width4, this.mSearchCollapsingMargins, 0);
                            } else {
                                iLayoutChildRight3 = layoutChildRight(this.mTempViews.get(i49), i16, iLayoutChildRight3, iArr2, minimumHeightCompat);
                            }
                        }
                        i49++;
                        size2 = size2;
                    }
                    i19 = iLayoutChildRight3;
                } else {
                    if (z12) {
                        iLayoutChildRight2 = iMin;
                        for (i20 = size2 - 1; i20 >= 0; i20--) {
                            View view2 = this.mTempViews.get(i20);
                            layoutParams3 = (LayoutParams) view2.getLayoutParams();
                            if (layoutParams3.mTypeTextButton && !isDummyView(view2, layoutParams3)) {
                                iLayoutChildRight2 = layoutChildRight(view2, i16, iLayoutChildRight2, iArr2, minimumHeightCompat);
                            }
                        }
                    } else {
                        iLayoutChildRight2 = iMin;
                        i18 = 0;
                        while (i18 < i17) {
                            View view3 = this.mTempViews.get(i18);
                            layoutParams2 = (LayoutParams) view3.getLayoutParams();
                            if (layoutParams2.mTypeTextButton && !isDummyView(view3, layoutParams2)) {
                                iLayoutChildRight2 = layoutChildRight(view3, i16, iLayoutChildRight2, iArr2, minimumHeightCompat);
                            }
                            i18++;
                        }
                    }
                    i19 = iLayoutChildRight2;
                }
                if (!shouldLayout(this.mTitleTextView)) {
                    addCustomViewsWithGravity(this.mTempViews, 1);
                    int viewListMeasuredWidth2 = getViewListMeasuredWidth(this.mTempViews, iArr2);
                    i45 = (width4 / 2) - (viewListMeasuredWidth2 / 2);
                    i46 = viewListMeasuredWidth2 + i45;
                    i47 = this.mSectionGap;
                    if (i45 < i16 + i47) {
                        i45 = i16 + i47;
                    } else if (i46 > i19 - i47) {
                        i45 -= i46 - (i19 - i47);
                    }
                    iLayoutChildLeft3 = i45;
                    i48 = 0;
                    for (size3 = this.mTempViews.size(); i48 < size3; size3 = size3) {
                        layoutParams6 = this.mTempViews.get(i48).getLayoutParams();
                        if (layoutParams6 != null || !(layoutParams6 instanceof LayoutParams) || !((LayoutParams) layoutParams6).mTypeSegmentButton) {
                            iLayoutChildLeft3 = layoutChildLeft(this.mTempViews.get(i48), iLayoutChildLeft3, i19, iArr2, minimumHeightCompat);
                        }
                        i48++;
                    }
                }
                this.mTempViews.clear();
                zShouldLayout = shouldLayout(this.mTitleTextView);
                zShouldLayout2 = shouldLayout(this.mSubtitleTextView);
                if (zShouldLayout) {
                    LayoutParams layoutParams11 = (LayoutParams) this.mTitleTextView.getLayoutParams();
                    measuredHeight = ((ViewGroup.MarginLayoutParams) layoutParams11).bottomMargin + this.mTitleTextView.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams11).topMargin;
                } else {
                    measuredHeight = 0;
                }
                if (zShouldLayout2) {
                    LayoutParams layoutParams12 = (LayoutParams) this.mSubtitleTextView.getLayoutParams();
                    measuredHeight += this.mSubtitleTextView.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams12).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams12).bottomMargin;
                }
                if (!zShouldLayout || zShouldLayout2) {
                    if (zShouldLayout) {
                        textView = this.mTitleTextView;
                    } else {
                        textView = this.mSubtitleTextView;
                    }
                    if (zShouldLayout2) {
                        textView2 = this.mSubtitleTextView;
                    } else {
                        textView2 = this.mTitleTextView;
                    }
                    layoutParams4 = (LayoutParams) textView.getLayoutParams();
                    layoutParams5 = (LayoutParams) textView2.getLayoutParams();
                    z11 = (!zShouldLayout && this.mTitleTextView.getMeasuredWidth() > 0) || (zShouldLayout2 && this.mSubtitleTextView.getMeasuredWidth() > 0);
                    i21 = this.mGravity & 112;
                    if (i21 == 48) {
                        paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin + this.mTitleMarginTop;
                    } else if (i21 != 80) {
                        iMax4 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                        i40 = ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin;
                        i41 = this.mTitleMarginTop;
                        if (iMax4 < i40 + i41) {
                            iMax4 = i40 + i41;
                        } else {
                            i42 = (((height - paddingBottom) - measuredHeight) - iMax4) - paddingTop2;
                            i43 = ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin;
                            i44 = this.mTitleMarginBottom;
                            if (i42 < i43 + i44) {
                                iMax4 = Math.max(0, iMax4 - ((((ViewGroup.MarginLayoutParams) layoutParams5).bottomMargin + i44) - i42));
                            }
                        }
                        paddingTop = paddingTop2 + iMax4;
                    } else {
                        paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) layoutParams5).bottomMargin) - this.mTitleMarginBottom) - measuredHeight;
                    }
                    if (this.mIsTitleCenterStyle) {
                        if (zShouldLayout) {
                            measuredWidth = this.mTitleTextView.getMeasuredWidth();
                        } else {
                            measuredWidth = 0;
                        }
                        if (zShouldLayout2) {
                            measuredWidth2 = this.mSubtitleTextView.getMeasuredWidth();
                        } else {
                            measuredWidth2 = 0;
                        }
                        iMax3 = Math.max(measuredWidth, measuredWidth2);
                        width = getWidth() - (Math.max(this.mTitlePosition[0], getWidth() - this.mTitlePosition[1]) * 2);
                        int[] iArr5 = this.mTitlePosition;
                        i37 = iArr5[1] - iArr5[0];
                        if (zShouldLayout) {
                            LayoutParams layoutParams13 = (LayoutParams) this.mTitleTextView.getLayoutParams();
                            measuredWidth4 = this.mTitleTextView.getMeasuredWidth();
                            width3 = (getWidth() - measuredWidth4) / 2;
                            i39 = width3 + measuredWidth4;
                            int measuredHeight2 = this.mTitleTextView.getMeasuredHeight() + paddingTop;
                            if (width < iMax3) {
                                if (measuredWidth4 >= i37) {
                                    int[] iArr6 = this.mTitlePosition;
                                    width3 = iArr6[0];
                                    i39 = iArr6[1];
                                } else {
                                    width3 = this.mTitlePosition[0] + ((i37 - measuredWidth4) / 2);
                                    i39 = width3 + measuredWidth4;
                                }
                            }
                            this.mTitleTextView.layout(width3, paddingTop, i39, measuredHeight2);
                            paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) layoutParams13).bottomMargin;
                        }
                        if (zShouldLayout2) {
                            int i60 = paddingTop + ((ViewGroup.MarginLayoutParams) ((LayoutParams) this.mSubtitleTextView.getLayoutParams())).topMargin;
                            measuredWidth3 = this.mSubtitleTextView.getMeasuredWidth();
                            width2 = (getWidth() - measuredWidth3) / 2;
                            i38 = width2 + measuredWidth3;
                            int measuredHeight3 = this.mSubtitleTextView.getMeasuredHeight() + i60;
                            if (width < iMax3) {
                                if (measuredWidth3 >= i37) {
                                    int[] iArr7 = this.mTitlePosition;
                                    width2 = iArr7[0];
                                    i38 = iArr7[1];
                                } else {
                                    width2 = this.mTitlePosition[0] + ((i37 - measuredWidth3) / 2);
                                    i38 = width2 + measuredWidth3;
                                }
                            }
                            this.mSubtitleTextView.layout(width2, i60, i38, measuredHeight3);
                        }
                    } else if (z12) {
                        if (z11) {
                            i30 = this.mTitleMarginStart;
                        } else {
                            i30 = 0;
                        }
                        int i61 = i30 - iArr2[1];
                        if (!this.mHasCustomViewBeforeTitle || shouldLayout(this.mNavButtonView)) {
                            i31 = this.mGapBetweenNavigationAndTitle;
                        } else {
                            i31 = 0;
                        }
                        i32 = i61 + i31;
                        if (this.mIsTiny) {
                            i33 = 0;
                            iMin2 = i19;
                        } else {
                            i33 = 0;
                            iMin2 = i19 - Math.max(0, i32);
                        }
                        iArr2[1] = Math.max(i33, -i32);
                        if (zShouldLayout) {
                            LayoutParams layoutParams14 = (LayoutParams) this.mTitleTextView.getLayoutParams();
                            clampTitleWidthIfNeeded(this.mTitleTextView, Math.max(i33, iMin2 - i16));
                            i34 = i16;
                            int iMax5 = Math.max(i34, iMin2 - this.mTitleTextView.getMeasuredWidth());
                            int measuredHeight4 = this.mTitleTextView.getMeasuredHeight() + paddingTop;
                            this.mTitleTextView.layout(iMax5, paddingTop, iMin2, measuredHeight4);
                            i35 = iMax5 - this.mTitleMarginEnd;
                            paddingTop = measuredHeight4 + ((ViewGroup.MarginLayoutParams) layoutParams14).bottomMargin;
                        } else {
                            i34 = i16;
                            i35 = iMin2;
                        }
                        if (zShouldLayout2) {
                            int i62 = paddingTop + ((ViewGroup.MarginLayoutParams) ((LayoutParams) this.mSubtitleTextView.getLayoutParams())).topMargin;
                            clampTitleWidthIfNeeded(this.mSubtitleTextView, Math.max(0, iMin2 - i34));
                            this.mSubtitleTextView.layout(iMin2 - this.mSubtitleTextView.getMeasuredWidth(), i62, iMin2, this.mSubtitleTextView.getMeasuredHeight() + i62);
                            i36 = iMin2 - this.mTitleMarginEnd;
                        } else {
                            i36 = iMin2;
                        }
                        if (z11) {
                            iMin2 = Math.min(i35, i36);
                        }
                        iMax2 = i34;
                        i27 = iMin2;
                    } else {
                        i22 = i16;
                        if (z11) {
                            i23 = this.mTitleMarginStart;
                        } else {
                            i23 = 0;
                        }
                        int i63 = i23 - iArr2[0];
                        if (!this.mHasCustomViewBeforeTitle || shouldLayout(this.mNavButtonView)) {
                            i24 = this.mGapBetweenNavigationAndTitle;
                        } else {
                            i24 = 0;
                        }
                        i25 = i63 + i24;
                        if (this.mIsTiny) {
                            i26 = 0;
                            iMax2 = i22;
                        } else {
                            i26 = 0;
                            iMax2 = Math.max(0, i25) + i22;
                        }
                        iArr2[i26] = Math.max(i26, -i25);
                        if (zShouldLayout) {
                            LayoutParams layoutParams15 = (LayoutParams) this.mTitleTextView.getLayoutParams();
                            clampTitleWidthIfNeeded(this.mTitleTextView, Math.max(i26, i19 - iMax2));
                            i27 = i19;
                            int iMin3 = Math.min(this.mTitleTextView.getMeasuredWidth() + iMax2, i27);
                            int measuredHeight5 = this.mTitleTextView.getMeasuredHeight() + paddingTop;
                            this.mTitleTextView.layout(iMax2, paddingTop, iMin3, measuredHeight5);
                            i28 = iMin3 + this.mTitleMarginEnd;
                            paddingTop = measuredHeight5 + ((ViewGroup.MarginLayoutParams) layoutParams15).bottomMargin;
                        } else {
                            i27 = i19;
                            i28 = iMax2;
                        }
                        if (zShouldLayout2) {
                            int i64 = paddingTop + ((ViewGroup.MarginLayoutParams) ((LayoutParams) this.mSubtitleTextView.getLayoutParams())).topMargin;
                            clampTitleWidthIfNeeded(this.mSubtitleTextView, Math.max(0, i27 - iMax2));
                            int measuredWidth6 = this.mSubtitleTextView.getMeasuredWidth() + iMax2;
                            this.mSubtitleTextView.layout(iMax2, i64, measuredWidth6, this.mSubtitleTextView.getMeasuredHeight() + i64);
                            i29 = measuredWidth6 + this.mTitleMarginEnd;
                        } else {
                            i29 = iMax2;
                        }
                        if (z11) {
                            iMax2 = Math.max(i28, i29);
                        }
                    }
                    if (shouldLayout(this.mDummyView)) {
                        if (z12) {
                            layoutChildRight(this.mDummyView, iMax2, i27, iArr2, minimumHeightCompat);
                        } else {
                            layoutChildLeft(this.mDummyView, iMax2, i27, iArr2, minimumHeightCompat);
                        }
                    }
                }
                i16 = i16;
                i19 = i19;
                iMax2 = i16;
                i27 = i19;
                if (shouldLayout(this.mDummyView)) {
                    if (z12) {
                        layoutChildRight(this.mDummyView, iMax2, i27, iArr2, minimumHeightCompat);
                    } else {
                        layoutChildLeft(this.mDummyView, iMax2, i27, iArr2, minimumHeightCompat);
                    }
                }
            }
            i14 = iLayoutChildLeft;
            iLayoutChildLeft2 = i13;
            if (shouldLayout(this.mTitleTextView)) {
                addCustomViewsWithGravity(this.mTempViews, 1);
                iArr3 = iArr;
                int viewListMeasuredWidth3 = getViewListMeasuredWidth(this.mTempViews, iArr3);
                i51 = (width4 / 2) - (viewListMeasuredWidth3 / 2);
                i52 = viewListMeasuredWidth3 + i51;
                if (i51 < iLayoutChildLeft2) {
                    i51 = iLayoutChildLeft2;
                } else if (i52 > i14) {
                    i51 -= i52 - i14;
                }
                size4 = this.mTempViews.size();
                iLayoutChildLeft5 = i51;
                i53 = 0;
                while (i53 < size4) {
                    layoutParams9 = this.mTempViews.get(i53).getLayoutParams();
                    if (layoutParams9 != null) {
                        iLayoutChildLeft5 = layoutChildLeft(this.mTempViews.get(i53), iLayoutChildLeft5, i14, iArr3, minimumHeightCompat);
                    } else {
                        iLayoutChildLeft5 = layoutChildLeft(this.mTempViews.get(i53), iLayoutChildLeft5, i14, iArr3, minimumHeightCompat);
                    }
                    i53++;
                    iArr3 = iArr3;
                    size4 = size4;
                    i14 = i14;
                }
                iArr = iArr3;
            }
            int i510 = i14;
            iArr2 = iArr;
            iArr2[0] = Math.max(0, getContentInsetLeft() - iLayoutChildLeft2);
            iArr2[1] = Math.max(0, getContentInsetRight() - (i55 - i510));
            iMax = Math.max(iLayoutChildLeft2, getContentInsetLeft());
            iMin = Math.min(i510, width4 - getContentInsetRight());
            if (shouldLayout(this.mExpandedActionView)) {
                if (z12) {
                    iMin = layoutChildRight(this.mExpandedActionView, iMax, iMin, iArr2, minimumHeightCompat);
                } else {
                    iMax = layoutChildLeft(this.mExpandedActionView, iMax, iMin, iArr2, minimumHeightCompat);
                }
            }
            if (shouldLayout(this.mLogoView)) {
                if (z12) {
                    iMin = layoutChildRight(this.mLogoView, iMax, iMin, iArr2, minimumHeightCompat);
                } else {
                    iMax = layoutChildLeft(this.mLogoView, iMax, iMin, iArr2, minimumHeightCompat);
                }
            }
            addCustomViewsWithGravity(this.mTempViews, 3);
            size = this.mTempViews.size();
            if (this.mHasSearchViewFlag) {
                iLayoutChildLeft4 = iMax;
                i50 = 0;
                while (i50 < size) {
                    layoutParams8 = this.mTempViews.get(i50).getLayoutParams();
                    if (!isDummyView(this.mTempViews.get(i50), (LayoutParams) layoutParams8)) {
                        if (layoutParams8 == null) {
                            iLayoutChildLeft4 = layoutChildLeft(this.mTempViews.get(i50), iLayoutChildLeft4, iMin, iArr2, minimumHeightCompat);
                        } else {
                            iLayoutChildLeft4 = layoutChildLeft(this.mTempViews.get(i50), iLayoutChildLeft4, iMin, iArr2, minimumHeightCompat);
                        }
                    }
                    i50++;
                    size = size;
                }
                i16 = iLayoutChildLeft4;
            } else {
                int iLayoutChildLeft8 = iMax;
                i15 = 0;
                while (i15 < size) {
                    View view4 = this.mTempViews.get(i15);
                    layoutParams = (LayoutParams) view4.getLayoutParams();
                    if (layoutParams.mTypeTextButton) {
                    }
                    i15++;
                    size = size;
                }
                i16 = iLayoutChildLeft8;
            }
            addCustomViewsWithGravity(this.mTempViews, 5);
            size2 = this.mTempViews.size();
            if (this.mHasSearchViewFlag) {
                iLayoutChildRight3 = iMin;
                i49 = 0;
                while (i49 < size2) {
                    layoutParams7 = this.mTempViews.get(i49).getLayoutParams();
                    if (!isDummyView(this.mTempViews.get(i49), (LayoutParams) layoutParams7)) {
                        if (layoutParams7 == null) {
                            iLayoutChildRight3 = layoutChildRight(this.mTempViews.get(i49), i16, iLayoutChildRight3, iArr2, minimumHeightCompat);
                        } else {
                            iLayoutChildRight3 = layoutChildRight(this.mTempViews.get(i49), i16, iLayoutChildRight3, iArr2, minimumHeightCompat);
                        }
                    }
                    i49++;
                    size2 = size2;
                }
                i19 = iLayoutChildRight3;
            } else {
                if (z12) {
                    iLayoutChildRight2 = iMin;
                    while (i20 >= 0) {
                        View view5 = this.mTempViews.get(i20);
                        layoutParams3 = (LayoutParams) view5.getLayoutParams();
                        if (layoutParams3.mTypeTextButton) {
                        }
                    }
                } else {
                    iLayoutChildRight2 = iMin;
                    i18 = 0;
                    for (i17 = size2; i18 < i17; i17 = i17) {
                        View view6 = this.mTempViews.get(i18);
                        layoutParams2 = (LayoutParams) view6.getLayoutParams();
                        if (layoutParams2.mTypeTextButton) {
                        }
                        i18++;
                    }
                }
                i19 = iLayoutChildRight2;
            }
            if (!shouldLayout(this.mTitleTextView)) {
                addCustomViewsWithGravity(this.mTempViews, 1);
                int viewListMeasuredWidth4 = getViewListMeasuredWidth(this.mTempViews, iArr2);
                i45 = (width4 / 2) - (viewListMeasuredWidth4 / 2);
                i46 = viewListMeasuredWidth4 + i45;
                i47 = this.mSectionGap;
                if (i45 < i16 + i47) {
                    i45 = i16 + i47;
                } else if (i46 > i19 - i47) {
                    i45 -= i46 - (i19 - i47);
                }
                iLayoutChildLeft3 = i45;
                i48 = 0;
                while (i48 < size3) {
                    layoutParams6 = this.mTempViews.get(i48).getLayoutParams();
                    if (layoutParams6 != null) {
                        iLayoutChildLeft3 = layoutChildLeft(this.mTempViews.get(i48), iLayoutChildLeft3, i19, iArr2, minimumHeightCompat);
                    } else {
                        iLayoutChildLeft3 = layoutChildLeft(this.mTempViews.get(i48), iLayoutChildLeft3, i19, iArr2, minimumHeightCompat);
                    }
                    i48++;
                }
            }
            this.mTempViews.clear();
            zShouldLayout = shouldLayout(this.mTitleTextView);
            zShouldLayout2 = shouldLayout(this.mSubtitleTextView);
            if (zShouldLayout) {
                LayoutParams layoutParams16 = (LayoutParams) this.mTitleTextView.getLayoutParams();
                measuredHeight = ((ViewGroup.MarginLayoutParams) layoutParams16).bottomMargin + this.mTitleTextView.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams16).topMargin;
            } else {
                measuredHeight = 0;
            }
            if (zShouldLayout2) {
                LayoutParams layoutParams17 = (LayoutParams) this.mSubtitleTextView.getLayoutParams();
                measuredHeight += this.mSubtitleTextView.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams17).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams17).bottomMargin;
            }
            if (zShouldLayout) {
                if (zShouldLayout) {
                    textView = this.mTitleTextView;
                } else {
                    textView = this.mSubtitleTextView;
                }
                if (zShouldLayout2) {
                    textView2 = this.mSubtitleTextView;
                } else {
                    textView2 = this.mTitleTextView;
                }
                layoutParams4 = (LayoutParams) textView.getLayoutParams();
                layoutParams5 = (LayoutParams) textView2.getLayoutParams();
                if (zShouldLayout) {
                }
                i21 = this.mGravity & 112;
                if (i21 == 48) {
                    paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin + this.mTitleMarginTop;
                } else if (i21 != 80) {
                    iMax4 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                    i40 = ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin;
                    i41 = this.mTitleMarginTop;
                    if (iMax4 < i40 + i41) {
                        iMax4 = i40 + i41;
                    } else {
                        i42 = (((height - paddingBottom) - measuredHeight) - iMax4) - paddingTop2;
                        i43 = ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin;
                        i44 = this.mTitleMarginBottom;
                        if (i42 < i43 + i44) {
                            iMax4 = Math.max(0, iMax4 - ((((ViewGroup.MarginLayoutParams) layoutParams5).bottomMargin + i44) - i42));
                        }
                    }
                    paddingTop = paddingTop2 + iMax4;
                } else {
                    paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) layoutParams5).bottomMargin) - this.mTitleMarginBottom) - measuredHeight;
                }
                if (this.mIsTitleCenterStyle) {
                    if (zShouldLayout) {
                        measuredWidth = this.mTitleTextView.getMeasuredWidth();
                    } else {
                        measuredWidth = 0;
                    }
                    if (zShouldLayout2) {
                        measuredWidth2 = this.mSubtitleTextView.getMeasuredWidth();
                    } else {
                        measuredWidth2 = 0;
                    }
                    iMax3 = Math.max(measuredWidth, measuredWidth2);
                    width = getWidth() - (Math.max(this.mTitlePosition[0], getWidth() - this.mTitlePosition[1]) * 2);
                    int[] iArr8 = this.mTitlePosition;
                    i37 = iArr8[1] - iArr8[0];
                    if (zShouldLayout) {
                        LayoutParams layoutParams18 = (LayoutParams) this.mTitleTextView.getLayoutParams();
                        measuredWidth4 = this.mTitleTextView.getMeasuredWidth();
                        width3 = (getWidth() - measuredWidth4) / 2;
                        i39 = width3 + measuredWidth4;
                        int measuredHeight6 = this.mTitleTextView.getMeasuredHeight() + paddingTop;
                        if (width < iMax3) {
                            if (measuredWidth4 >= i37) {
                                int[] iArr9 = this.mTitlePosition;
                                width3 = iArr9[0];
                                i39 = iArr9[1];
                            } else {
                                width3 = this.mTitlePosition[0] + ((i37 - measuredWidth4) / 2);
                                i39 = width3 + measuredWidth4;
                            }
                        }
                        this.mTitleTextView.layout(width3, paddingTop, i39, measuredHeight6);
                        paddingTop = measuredHeight6 + ((ViewGroup.MarginLayoutParams) layoutParams18).bottomMargin;
                    }
                    if (zShouldLayout2) {
                        int i65 = paddingTop + ((ViewGroup.MarginLayoutParams) ((LayoutParams) this.mSubtitleTextView.getLayoutParams())).topMargin;
                        measuredWidth3 = this.mSubtitleTextView.getMeasuredWidth();
                        width2 = (getWidth() - measuredWidth3) / 2;
                        i38 = width2 + measuredWidth3;
                        int measuredHeight7 = this.mSubtitleTextView.getMeasuredHeight() + i65;
                        if (width < iMax3) {
                            if (measuredWidth3 >= i37) {
                                int[] iArr10 = this.mTitlePosition;
                                width2 = iArr10[0];
                                i38 = iArr10[1];
                            } else {
                                width2 = this.mTitlePosition[0] + ((i37 - measuredWidth3) / 2);
                                i38 = width2 + measuredWidth3;
                            }
                        }
                        this.mSubtitleTextView.layout(width2, i65, i38, measuredHeight7);
                    }
                    iMax2 = i16;
                    i27 = i19;
                } else if (z12) {
                    if (z11) {
                        i30 = this.mTitleMarginStart;
                    } else {
                        i30 = 0;
                    }
                    int i66 = i30 - iArr2[1];
                    if (this.mHasCustomViewBeforeTitle) {
                        i31 = this.mGapBetweenNavigationAndTitle;
                    } else {
                        i31 = this.mGapBetweenNavigationAndTitle;
                    }
                    i32 = i66 + i31;
                    if (this.mIsTiny) {
                        i33 = 0;
                        iMin2 = i19 - Math.max(0, i32);
                    } else {
                        i33 = 0;
                        iMin2 = i19;
                    }
                    iArr2[1] = Math.max(i33, -i32);
                    if (zShouldLayout) {
                        LayoutParams layoutParams19 = (LayoutParams) this.mTitleTextView.getLayoutParams();
                        clampTitleWidthIfNeeded(this.mTitleTextView, Math.max(i33, iMin2 - i16));
                        i34 = i16;
                        int iMax6 = Math.max(i34, iMin2 - this.mTitleTextView.getMeasuredWidth());
                        int measuredHeight8 = this.mTitleTextView.getMeasuredHeight() + paddingTop;
                        this.mTitleTextView.layout(iMax6, paddingTop, iMin2, measuredHeight8);
                        i35 = iMax6 - this.mTitleMarginEnd;
                        paddingTop = measuredHeight8 + ((ViewGroup.MarginLayoutParams) layoutParams19).bottomMargin;
                    } else {
                        i34 = i16;
                        i35 = iMin2;
                    }
                    if (zShouldLayout2) {
                        int i67 = paddingTop + ((ViewGroup.MarginLayoutParams) ((LayoutParams) this.mSubtitleTextView.getLayoutParams())).topMargin;
                        clampTitleWidthIfNeeded(this.mSubtitleTextView, Math.max(0, iMin2 - i34));
                        this.mSubtitleTextView.layout(iMin2 - this.mSubtitleTextView.getMeasuredWidth(), i67, iMin2, this.mSubtitleTextView.getMeasuredHeight() + i67);
                        i36 = iMin2 - this.mTitleMarginEnd;
                    } else {
                        i36 = iMin2;
                    }
                    if (z11) {
                        iMin2 = Math.min(i35, i36);
                    }
                    iMax2 = i34;
                    i27 = iMin2;
                } else {
                    i22 = i16;
                    if (z11) {
                        i23 = this.mTitleMarginStart;
                    } else {
                        i23 = 0;
                    }
                    int i68 = i23 - iArr2[0];
                    if (this.mHasCustomViewBeforeTitle) {
                        i24 = this.mGapBetweenNavigationAndTitle;
                    } else {
                        i24 = this.mGapBetweenNavigationAndTitle;
                    }
                    i25 = i68 + i24;
                    if (this.mIsTiny) {
                        i26 = 0;
                        iMax2 = Math.max(0, i25) + i22;
                    } else {
                        i26 = 0;
                        iMax2 = i22;
                    }
                    iArr2[i26] = Math.max(i26, -i25);
                    if (zShouldLayout) {
                        LayoutParams layoutParams110 = (LayoutParams) this.mTitleTextView.getLayoutParams();
                        clampTitleWidthIfNeeded(this.mTitleTextView, Math.max(i26, i19 - iMax2));
                        i27 = i19;
                        int iMin4 = Math.min(this.mTitleTextView.getMeasuredWidth() + iMax2, i27);
                        int measuredHeight9 = this.mTitleTextView.getMeasuredHeight() + paddingTop;
                        this.mTitleTextView.layout(iMax2, paddingTop, iMin4, measuredHeight9);
                        i28 = iMin4 + this.mTitleMarginEnd;
                        paddingTop = measuredHeight9 + ((ViewGroup.MarginLayoutParams) layoutParams110).bottomMargin;
                    } else {
                        i27 = i19;
                        i28 = iMax2;
                    }
                    if (zShouldLayout2) {
                        int i69 = paddingTop + ((ViewGroup.MarginLayoutParams) ((LayoutParams) this.mSubtitleTextView.getLayoutParams())).topMargin;
                        clampTitleWidthIfNeeded(this.mSubtitleTextView, Math.max(0, i27 - iMax2));
                        int measuredWidth7 = this.mSubtitleTextView.getMeasuredWidth() + iMax2;
                        this.mSubtitleTextView.layout(iMax2, i69, measuredWidth7, this.mSubtitleTextView.getMeasuredHeight() + i69);
                        i29 = measuredWidth7 + this.mTitleMarginEnd;
                    } else {
                        i29 = iMax2;
                    }
                    if (z11) {
                        iMax2 = Math.max(i28, i29);
                    }
                }
            } else {
                if (zShouldLayout) {
                    textView = this.mTitleTextView;
                } else {
                    textView = this.mSubtitleTextView;
                }
                if (zShouldLayout2) {
                    textView2 = this.mSubtitleTextView;
                } else {
                    textView2 = this.mTitleTextView;
                }
                layoutParams4 = (LayoutParams) textView.getLayoutParams();
                layoutParams5 = (LayoutParams) textView2.getLayoutParams();
                if (zShouldLayout) {
                }
                i21 = this.mGravity & 112;
                if (i21 == 48) {
                    paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin + this.mTitleMarginTop;
                } else if (i21 != 80) {
                    iMax4 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                    i40 = ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin;
                    i41 = this.mTitleMarginTop;
                    if (iMax4 < i40 + i41) {
                        iMax4 = i40 + i41;
                    } else {
                        i42 = (((height - paddingBottom) - measuredHeight) - iMax4) - paddingTop2;
                        i43 = ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin;
                        i44 = this.mTitleMarginBottom;
                        if (i42 < i43 + i44) {
                            iMax4 = Math.max(0, iMax4 - ((((ViewGroup.MarginLayoutParams) layoutParams5).bottomMargin + i44) - i42));
                        }
                    }
                    paddingTop = paddingTop2 + iMax4;
                } else {
                    paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) layoutParams5).bottomMargin) - this.mTitleMarginBottom) - measuredHeight;
                }
                if (this.mIsTitleCenterStyle) {
                    if (zShouldLayout) {
                        measuredWidth = this.mTitleTextView.getMeasuredWidth();
                    } else {
                        measuredWidth = 0;
                    }
                    if (zShouldLayout2) {
                        measuredWidth2 = this.mSubtitleTextView.getMeasuredWidth();
                    } else {
                        measuredWidth2 = 0;
                    }
                    iMax3 = Math.max(measuredWidth, measuredWidth2);
                    width = getWidth() - (Math.max(this.mTitlePosition[0], getWidth() - this.mTitlePosition[1]) * 2);
                    int[] iArr11 = this.mTitlePosition;
                    i37 = iArr11[1] - iArr11[0];
                    if (zShouldLayout) {
                        LayoutParams layoutParams111 = (LayoutParams) this.mTitleTextView.getLayoutParams();
                        measuredWidth4 = this.mTitleTextView.getMeasuredWidth();
                        width3 = (getWidth() - measuredWidth4) / 2;
                        i39 = width3 + measuredWidth4;
                        int measuredHeight10 = this.mTitleTextView.getMeasuredHeight() + paddingTop;
                        if (width < iMax3) {
                            if (measuredWidth4 >= i37) {
                                int[] iArr12 = this.mTitlePosition;
                                width3 = iArr12[0];
                                i39 = iArr12[1];
                            } else {
                                width3 = this.mTitlePosition[0] + ((i37 - measuredWidth4) / 2);
                                i39 = width3 + measuredWidth4;
                            }
                        }
                        this.mTitleTextView.layout(width3, paddingTop, i39, measuredHeight10);
                        paddingTop = measuredHeight10 + ((ViewGroup.MarginLayoutParams) layoutParams111).bottomMargin;
                    }
                    if (zShouldLayout2) {
                        int i610 = paddingTop + ((ViewGroup.MarginLayoutParams) ((LayoutParams) this.mSubtitleTextView.getLayoutParams())).topMargin;
                        measuredWidth3 = this.mSubtitleTextView.getMeasuredWidth();
                        width2 = (getWidth() - measuredWidth3) / 2;
                        i38 = width2 + measuredWidth3;
                        int measuredHeight11 = this.mSubtitleTextView.getMeasuredHeight() + i610;
                        if (width < iMax3) {
                            if (measuredWidth3 >= i37) {
                                int[] iArr13 = this.mTitlePosition;
                                width2 = iArr13[0];
                                i38 = iArr13[1];
                            } else {
                                width2 = this.mTitlePosition[0] + ((i37 - measuredWidth3) / 2);
                                i38 = width2 + measuredWidth3;
                            }
                        }
                        this.mSubtitleTextView.layout(width2, i610, i38, measuredHeight11);
                    }
                    iMax2 = i16;
                    i27 = i19;
                } else if (z12) {
                    if (z11) {
                        i30 = this.mTitleMarginStart;
                    } else {
                        i30 = 0;
                    }
                    int i611 = i30 - iArr2[1];
                    if (this.mHasCustomViewBeforeTitle) {
                        i31 = this.mGapBetweenNavigationAndTitle;
                    } else {
                        i31 = this.mGapBetweenNavigationAndTitle;
                    }
                    i32 = i611 + i31;
                    if (this.mIsTiny) {
                        i33 = 0;
                        iMin2 = i19 - Math.max(0, i32);
                    } else {
                        i33 = 0;
                        iMin2 = i19;
                    }
                    iArr2[1] = Math.max(i33, -i32);
                    if (zShouldLayout) {
                        LayoutParams layoutParams112 = (LayoutParams) this.mTitleTextView.getLayoutParams();
                        clampTitleWidthIfNeeded(this.mTitleTextView, Math.max(i33, iMin2 - i16));
                        i34 = i16;
                        int iMax7 = Math.max(i34, iMin2 - this.mTitleTextView.getMeasuredWidth());
                        int measuredHeight12 = this.mTitleTextView.getMeasuredHeight() + paddingTop;
                        this.mTitleTextView.layout(iMax7, paddingTop, iMin2, measuredHeight12);
                        i35 = iMax7 - this.mTitleMarginEnd;
                        paddingTop = measuredHeight12 + ((ViewGroup.MarginLayoutParams) layoutParams112).bottomMargin;
                    } else {
                        i34 = i16;
                        i35 = iMin2;
                    }
                    if (zShouldLayout2) {
                        int i612 = paddingTop + ((ViewGroup.MarginLayoutParams) ((LayoutParams) this.mSubtitleTextView.getLayoutParams())).topMargin;
                        clampTitleWidthIfNeeded(this.mSubtitleTextView, Math.max(0, iMin2 - i34));
                        this.mSubtitleTextView.layout(iMin2 - this.mSubtitleTextView.getMeasuredWidth(), i612, iMin2, this.mSubtitleTextView.getMeasuredHeight() + i612);
                        i36 = iMin2 - this.mTitleMarginEnd;
                    } else {
                        i36 = iMin2;
                    }
                    if (z11) {
                        iMin2 = Math.min(i35, i36);
                    }
                    iMax2 = i34;
                    i27 = iMin2;
                } else {
                    i22 = i16;
                    if (z11) {
                        i23 = this.mTitleMarginStart;
                    } else {
                        i23 = 0;
                    }
                    int i613 = i23 - iArr2[0];
                    if (this.mHasCustomViewBeforeTitle) {
                        i24 = this.mGapBetweenNavigationAndTitle;
                    } else {
                        i24 = this.mGapBetweenNavigationAndTitle;
                    }
                    i25 = i613 + i24;
                    if (this.mIsTiny) {
                        i26 = 0;
                        iMax2 = Math.max(0, i25) + i22;
                    } else {
                        i26 = 0;
                        iMax2 = i22;
                    }
                    iArr2[i26] = Math.max(i26, -i25);
                    if (zShouldLayout) {
                        LayoutParams layoutParams113 = (LayoutParams) this.mTitleTextView.getLayoutParams();
                        clampTitleWidthIfNeeded(this.mTitleTextView, Math.max(i26, i19 - iMax2));
                        i27 = i19;
                        int iMin5 = Math.min(this.mTitleTextView.getMeasuredWidth() + iMax2, i27);
                        int measuredHeight13 = this.mTitleTextView.getMeasuredHeight() + paddingTop;
                        this.mTitleTextView.layout(iMax2, paddingTop, iMin5, measuredHeight13);
                        i28 = iMin5 + this.mTitleMarginEnd;
                        paddingTop = measuredHeight13 + ((ViewGroup.MarginLayoutParams) layoutParams113).bottomMargin;
                    } else {
                        i27 = i19;
                        i28 = iMax2;
                    }
                    if (zShouldLayout2) {
                        int i614 = paddingTop + ((ViewGroup.MarginLayoutParams) ((LayoutParams) this.mSubtitleTextView.getLayoutParams())).topMargin;
                        clampTitleWidthIfNeeded(this.mSubtitleTextView, Math.max(0, i27 - iMax2));
                        int measuredWidth8 = this.mSubtitleTextView.getMeasuredWidth() + iMax2;
                        this.mSubtitleTextView.layout(iMax2, i614, measuredWidth8, this.mSubtitleTextView.getMeasuredHeight() + i614);
                        i29 = measuredWidth8 + this.mTitleMarginEnd;
                    } else {
                        i29 = iMax2;
                    }
                    if (z11) {
                        iMax2 = Math.max(i28, i29);
                    }
                }
            }
            if (shouldLayout(this.mDummyView)) {
                if (z12) {
                    layoutChildRight(this.mDummyView, iMax2, i27, iArr2, minimumHeightCompat);
                } else {
                    layoutChildLeft(this.mDummyView, iMax2, i27, iArr2, minimumHeightCompat);
                }
            }
        }
        iArr = iArr4;
        iLayoutChildRight = i55;
        if (shouldLayout(this.mCollapseButtonView)) {
            if (z12) {
                iLayoutChildRight = layoutChildRight(this.mCollapseButtonView, paddingLeft, iLayoutChildRight, iArr, minimumHeightCompat);
            } else {
                paddingLeft = layoutChildLeft(this.mCollapseButtonView, paddingLeft, iLayoutChildRight, iArr, minimumHeightCompat);
            }
        }
        if (shouldLayout(this.mTextButton)) {
            if (z12) {
                iLayoutChildLeft6 = layoutChildLeft(this.mTextButton, paddingLeft, iLayoutChildRight, iArr, minimumHeightCompat);
                if (shouldLayout(this.mMenuView)) {
                    iLayoutChildLeft6 += this.mGapBetweenTextButtonAndMenuView;
                }
                paddingLeft = iLayoutChildLeft6;
            } else {
                iLayoutChildRight5 = layoutChildRight(this.mTextButton, paddingLeft, iLayoutChildRight, iArr, minimumHeightCompat);
                if (shouldLayout(this.mMenuView)) {
                    iLayoutChildRight5 -= this.mGapBetweenTextButtonAndMenuView;
                }
                iLayoutChildRight = iLayoutChildRight5;
            }
        }
        zIsSmallScreen = COUIResponsiveUtils.isSmallScreen(getContext(), getMeasuredWidth());
        if (!shouldLayout(this.mMenuView)) {
            i13 = paddingLeft;
            iLayoutChildLeft = iLayoutChildRight;
        } else if (z12) {
            paddingLeft = layoutChildLeft(this.mMenuView, paddingLeft, iLayoutChildRight, iArr, minimumHeightCompat);
            if (!zIsSmallScreen) {
                paddingLeft += this.mGapBeforeMenuView;
            }
            i13 = paddingLeft;
            iLayoutChildLeft = iLayoutChildRight;
        } else {
            iLayoutChildRight4 = layoutChildRight(this.mMenuView, paddingLeft, iLayoutChildRight, iArr, minimumHeightCompat);
            if (!zIsSmallScreen) {
                iLayoutChildRight4 -= this.mGapBeforeMenuView;
            }
            i13 = paddingLeft;
            iLayoutChildLeft = iLayoutChildRight4;
        }
        if (shouldLayout(this.mSegmentButton)) {
            i14 = iLayoutChildLeft;
            iLayoutChildLeft2 = i13;
        } else {
            i14 = iLayoutChildLeft;
            iLayoutChildLeft2 = i13;
        }
        if (shouldLayout(this.mTitleTextView)) {
            addCustomViewsWithGravity(this.mTempViews, 1);
            iArr3 = iArr;
            int viewListMeasuredWidth5 = getViewListMeasuredWidth(this.mTempViews, iArr3);
            i51 = (width4 / 2) - (viewListMeasuredWidth5 / 2);
            i52 = viewListMeasuredWidth5 + i51;
            if (i51 < iLayoutChildLeft2) {
                i51 = iLayoutChildLeft2;
            } else if (i52 > i14) {
                i51 -= i52 - i14;
            }
            size4 = this.mTempViews.size();
            iLayoutChildLeft5 = i51;
            i53 = 0;
            while (i53 < size4) {
                layoutParams9 = this.mTempViews.get(i53).getLayoutParams();
                if (layoutParams9 != null) {
                    iLayoutChildLeft5 = layoutChildLeft(this.mTempViews.get(i53), iLayoutChildLeft5, i14, iArr3, minimumHeightCompat);
                } else {
                    iLayoutChildLeft5 = layoutChildLeft(this.mTempViews.get(i53), iLayoutChildLeft5, i14, iArr3, minimumHeightCompat);
                }
                i53++;
                iArr3 = iArr3;
                size4 = size4;
                i14 = i14;
            }
            iArr = iArr3;
        }
        int i511 = i14;
        iArr2 = iArr;
        iArr2[0] = Math.max(0, getContentInsetLeft() - iLayoutChildLeft2);
        iArr2[1] = Math.max(0, getContentInsetRight() - (i55 - i511));
        iMax = Math.max(iLayoutChildLeft2, getContentInsetLeft());
        iMin = Math.min(i511, width4 - getContentInsetRight());
        if (shouldLayout(this.mExpandedActionView)) {
            if (z12) {
                iMin = layoutChildRight(this.mExpandedActionView, iMax, iMin, iArr2, minimumHeightCompat);
            } else {
                iMax = layoutChildLeft(this.mExpandedActionView, iMax, iMin, iArr2, minimumHeightCompat);
            }
        }
        if (shouldLayout(this.mLogoView)) {
            if (z12) {
                iMin = layoutChildRight(this.mLogoView, iMax, iMin, iArr2, minimumHeightCompat);
            } else {
                iMax = layoutChildLeft(this.mLogoView, iMax, iMin, iArr2, minimumHeightCompat);
            }
        }
        addCustomViewsWithGravity(this.mTempViews, 3);
        size = this.mTempViews.size();
        if (this.mHasSearchViewFlag) {
            iLayoutChildLeft4 = iMax;
            i50 = 0;
            while (i50 < size) {
                layoutParams8 = this.mTempViews.get(i50).getLayoutParams();
                if (!isDummyView(this.mTempViews.get(i50), (LayoutParams) layoutParams8)) {
                    if (layoutParams8 == null) {
                        iLayoutChildLeft4 = layoutChildLeft(this.mTempViews.get(i50), iLayoutChildLeft4, iMin, iArr2, minimumHeightCompat);
                    } else {
                        iLayoutChildLeft4 = layoutChildLeft(this.mTempViews.get(i50), iLayoutChildLeft4, iMin, iArr2, minimumHeightCompat);
                    }
                }
                i50++;
                size = size;
            }
            i16 = iLayoutChildLeft4;
        } else {
            int iLayoutChildLeft9 = iMax;
            i15 = 0;
            while (i15 < size) {
                View view7 = this.mTempViews.get(i15);
                layoutParams = (LayoutParams) view7.getLayoutParams();
                if (layoutParams.mTypeTextButton) {
                }
                i15++;
                size = size;
            }
            i16 = iLayoutChildLeft9;
        }
        addCustomViewsWithGravity(this.mTempViews, 5);
        size2 = this.mTempViews.size();
        if (this.mHasSearchViewFlag) {
            iLayoutChildRight3 = iMin;
            i49 = 0;
            while (i49 < size2) {
                layoutParams7 = this.mTempViews.get(i49).getLayoutParams();
                if (!isDummyView(this.mTempViews.get(i49), (LayoutParams) layoutParams7)) {
                    if (layoutParams7 == null) {
                        iLayoutChildRight3 = layoutChildRight(this.mTempViews.get(i49), i16, iLayoutChildRight3, iArr2, minimumHeightCompat);
                    } else {
                        iLayoutChildRight3 = layoutChildRight(this.mTempViews.get(i49), i16, iLayoutChildRight3, iArr2, minimumHeightCompat);
                    }
                }
                i49++;
                size2 = size2;
            }
            i19 = iLayoutChildRight3;
        } else {
            if (z12) {
                iLayoutChildRight2 = iMin;
                while (i20 >= 0) {
                    View view8 = this.mTempViews.get(i20);
                    layoutParams3 = (LayoutParams) view8.getLayoutParams();
                    if (layoutParams3.mTypeTextButton) {
                    }
                }
            } else {
                iLayoutChildRight2 = iMin;
                i18 = 0;
                while (i18 < i17) {
                    View view9 = this.mTempViews.get(i18);
                    layoutParams2 = (LayoutParams) view9.getLayoutParams();
                    if (layoutParams2.mTypeTextButton) {
                    }
                    i18++;
                }
            }
            i19 = iLayoutChildRight2;
        }
        if (!shouldLayout(this.mTitleTextView)) {
            addCustomViewsWithGravity(this.mTempViews, 1);
            int viewListMeasuredWidth6 = getViewListMeasuredWidth(this.mTempViews, iArr2);
            i45 = (width4 / 2) - (viewListMeasuredWidth6 / 2);
            i46 = viewListMeasuredWidth6 + i45;
            i47 = this.mSectionGap;
            if (i45 < i16 + i47) {
                i45 = i16 + i47;
            } else if (i46 > i19 - i47) {
                i45 -= i46 - (i19 - i47);
            }
            iLayoutChildLeft3 = i45;
            i48 = 0;
            while (i48 < size3) {
                layoutParams6 = this.mTempViews.get(i48).getLayoutParams();
                if (layoutParams6 != null) {
                    iLayoutChildLeft3 = layoutChildLeft(this.mTempViews.get(i48), iLayoutChildLeft3, i19, iArr2, minimumHeightCompat);
                } else {
                    iLayoutChildLeft3 = layoutChildLeft(this.mTempViews.get(i48), iLayoutChildLeft3, i19, iArr2, minimumHeightCompat);
                }
                i48++;
            }
        }
        this.mTempViews.clear();
        zShouldLayout = shouldLayout(this.mTitleTextView);
        zShouldLayout2 = shouldLayout(this.mSubtitleTextView);
        if (zShouldLayout) {
            LayoutParams layoutParams114 = (LayoutParams) this.mTitleTextView.getLayoutParams();
            measuredHeight = ((ViewGroup.MarginLayoutParams) layoutParams114).bottomMargin + this.mTitleTextView.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams114).topMargin;
        } else {
            measuredHeight = 0;
        }
        if (zShouldLayout2) {
            LayoutParams layoutParams115 = (LayoutParams) this.mSubtitleTextView.getLayoutParams();
            measuredHeight += this.mSubtitleTextView.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams115).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams115).bottomMargin;
        }
        if (zShouldLayout) {
            if (zShouldLayout) {
                textView = this.mTitleTextView;
            } else {
                textView = this.mSubtitleTextView;
            }
            if (zShouldLayout2) {
                textView2 = this.mSubtitleTextView;
            } else {
                textView2 = this.mTitleTextView;
            }
            layoutParams4 = (LayoutParams) textView.getLayoutParams();
            layoutParams5 = (LayoutParams) textView2.getLayoutParams();
            if (zShouldLayout) {
            }
            i21 = this.mGravity & 112;
            if (i21 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin + this.mTitleMarginTop;
            } else if (i21 != 80) {
                iMax4 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                i40 = ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin;
                i41 = this.mTitleMarginTop;
                if (iMax4 < i40 + i41) {
                    iMax4 = i40 + i41;
                } else {
                    i42 = (((height - paddingBottom) - measuredHeight) - iMax4) - paddingTop2;
                    i43 = ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin;
                    i44 = this.mTitleMarginBottom;
                    if (i42 < i43 + i44) {
                        iMax4 = Math.max(0, iMax4 - ((((ViewGroup.MarginLayoutParams) layoutParams5).bottomMargin + i44) - i42));
                    }
                }
                paddingTop = paddingTop2 + iMax4;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) layoutParams5).bottomMargin) - this.mTitleMarginBottom) - measuredHeight;
            }
            if (this.mIsTitleCenterStyle) {
                if (zShouldLayout) {
                    measuredWidth = this.mTitleTextView.getMeasuredWidth();
                } else {
                    measuredWidth = 0;
                }
                if (zShouldLayout2) {
                    measuredWidth2 = this.mSubtitleTextView.getMeasuredWidth();
                } else {
                    measuredWidth2 = 0;
                }
                iMax3 = Math.max(measuredWidth, measuredWidth2);
                width = getWidth() - (Math.max(this.mTitlePosition[0], getWidth() - this.mTitlePosition[1]) * 2);
                int[] iArr14 = this.mTitlePosition;
                i37 = iArr14[1] - iArr14[0];
                if (zShouldLayout) {
                    LayoutParams layoutParams116 = (LayoutParams) this.mTitleTextView.getLayoutParams();
                    measuredWidth4 = this.mTitleTextView.getMeasuredWidth();
                    width3 = (getWidth() - measuredWidth4) / 2;
                    i39 = width3 + measuredWidth4;
                    int measuredHeight14 = this.mTitleTextView.getMeasuredHeight() + paddingTop;
                    if (width < iMax3) {
                        if (measuredWidth4 >= i37) {
                            int[] iArr15 = this.mTitlePosition;
                            width3 = iArr15[0];
                            i39 = iArr15[1];
                        } else {
                            width3 = this.mTitlePosition[0] + ((i37 - measuredWidth4) / 2);
                            i39 = width3 + measuredWidth4;
                        }
                    }
                    this.mTitleTextView.layout(width3, paddingTop, i39, measuredHeight14);
                    paddingTop = measuredHeight14 + ((ViewGroup.MarginLayoutParams) layoutParams116).bottomMargin;
                }
                if (zShouldLayout2) {
                    int i615 = paddingTop + ((ViewGroup.MarginLayoutParams) ((LayoutParams) this.mSubtitleTextView.getLayoutParams())).topMargin;
                    measuredWidth3 = this.mSubtitleTextView.getMeasuredWidth();
                    width2 = (getWidth() - measuredWidth3) / 2;
                    i38 = width2 + measuredWidth3;
                    int measuredHeight15 = this.mSubtitleTextView.getMeasuredHeight() + i615;
                    if (width < iMax3) {
                        if (measuredWidth3 >= i37) {
                            int[] iArr16 = this.mTitlePosition;
                            width2 = iArr16[0];
                            i38 = iArr16[1];
                        } else {
                            width2 = this.mTitlePosition[0] + ((i37 - measuredWidth3) / 2);
                            i38 = width2 + measuredWidth3;
                        }
                    }
                    this.mSubtitleTextView.layout(width2, i615, i38, measuredHeight15);
                }
                iMax2 = i16;
                i27 = i19;
            } else if (z12) {
                if (z11) {
                    i30 = this.mTitleMarginStart;
                } else {
                    i30 = 0;
                }
                int i616 = i30 - iArr2[1];
                if (this.mHasCustomViewBeforeTitle) {
                    i31 = this.mGapBetweenNavigationAndTitle;
                } else {
                    i31 = this.mGapBetweenNavigationAndTitle;
                }
                i32 = i616 + i31;
                if (this.mIsTiny) {
                    i33 = 0;
                    iMin2 = i19 - Math.max(0, i32);
                } else {
                    i33 = 0;
                    iMin2 = i19;
                }
                iArr2[1] = Math.max(i33, -i32);
                if (zShouldLayout) {
                    LayoutParams layoutParams117 = (LayoutParams) this.mTitleTextView.getLayoutParams();
                    clampTitleWidthIfNeeded(this.mTitleTextView, Math.max(i33, iMin2 - i16));
                    i34 = i16;
                    int iMax8 = Math.max(i34, iMin2 - this.mTitleTextView.getMeasuredWidth());
                    int measuredHeight16 = this.mTitleTextView.getMeasuredHeight() + paddingTop;
                    this.mTitleTextView.layout(iMax8, paddingTop, iMin2, measuredHeight16);
                    i35 = iMax8 - this.mTitleMarginEnd;
                    paddingTop = measuredHeight16 + ((ViewGroup.MarginLayoutParams) layoutParams117).bottomMargin;
                } else {
                    i34 = i16;
                    i35 = iMin2;
                }
                if (zShouldLayout2) {
                    int i617 = paddingTop + ((ViewGroup.MarginLayoutParams) ((LayoutParams) this.mSubtitleTextView.getLayoutParams())).topMargin;
                    clampTitleWidthIfNeeded(this.mSubtitleTextView, Math.max(0, iMin2 - i34));
                    this.mSubtitleTextView.layout(iMin2 - this.mSubtitleTextView.getMeasuredWidth(), i617, iMin2, this.mSubtitleTextView.getMeasuredHeight() + i617);
                    i36 = iMin2 - this.mTitleMarginEnd;
                } else {
                    i36 = iMin2;
                }
                if (z11) {
                    iMin2 = Math.min(i35, i36);
                }
                iMax2 = i34;
                i27 = iMin2;
            } else {
                i22 = i16;
                if (z11) {
                    i23 = this.mTitleMarginStart;
                } else {
                    i23 = 0;
                }
                int i618 = i23 - iArr2[0];
                if (this.mHasCustomViewBeforeTitle) {
                    i24 = this.mGapBetweenNavigationAndTitle;
                } else {
                    i24 = this.mGapBetweenNavigationAndTitle;
                }
                i25 = i618 + i24;
                if (this.mIsTiny) {
                    i26 = 0;
                    iMax2 = Math.max(0, i25) + i22;
                } else {
                    i26 = 0;
                    iMax2 = i22;
                }
                iArr2[i26] = Math.max(i26, -i25);
                if (zShouldLayout) {
                    LayoutParams layoutParams118 = (LayoutParams) this.mTitleTextView.getLayoutParams();
                    clampTitleWidthIfNeeded(this.mTitleTextView, Math.max(i26, i19 - iMax2));
                    i27 = i19;
                    int iMin6 = Math.min(this.mTitleTextView.getMeasuredWidth() + iMax2, i27);
                    int measuredHeight17 = this.mTitleTextView.getMeasuredHeight() + paddingTop;
                    this.mTitleTextView.layout(iMax2, paddingTop, iMin6, measuredHeight17);
                    i28 = iMin6 + this.mTitleMarginEnd;
                    paddingTop = measuredHeight17 + ((ViewGroup.MarginLayoutParams) layoutParams118).bottomMargin;
                } else {
                    i27 = i19;
                    i28 = iMax2;
                }
                if (zShouldLayout2) {
                    int i619 = paddingTop + ((ViewGroup.MarginLayoutParams) ((LayoutParams) this.mSubtitleTextView.getLayoutParams())).topMargin;
                    clampTitleWidthIfNeeded(this.mSubtitleTextView, Math.max(0, i27 - iMax2));
                    int measuredWidth9 = this.mSubtitleTextView.getMeasuredWidth() + iMax2;
                    this.mSubtitleTextView.layout(iMax2, i619, measuredWidth9, this.mSubtitleTextView.getMeasuredHeight() + i619);
                    i29 = measuredWidth9 + this.mTitleMarginEnd;
                } else {
                    i29 = iMax2;
                }
                if (z11) {
                    iMax2 = Math.max(i28, i29);
                }
            }
        } else {
            if (zShouldLayout) {
                textView = this.mTitleTextView;
            } else {
                textView = this.mSubtitleTextView;
            }
            if (zShouldLayout2) {
                textView2 = this.mSubtitleTextView;
            } else {
                textView2 = this.mTitleTextView;
            }
            layoutParams4 = (LayoutParams) textView.getLayoutParams();
            layoutParams5 = (LayoutParams) textView2.getLayoutParams();
            if (zShouldLayout) {
            }
            i21 = this.mGravity & 112;
            if (i21 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin + this.mTitleMarginTop;
            } else if (i21 != 80) {
                iMax4 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                i40 = ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin;
                i41 = this.mTitleMarginTop;
                if (iMax4 < i40 + i41) {
                    iMax4 = i40 + i41;
                } else {
                    i42 = (((height - paddingBottom) - measuredHeight) - iMax4) - paddingTop2;
                    i43 = ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin;
                    i44 = this.mTitleMarginBottom;
                    if (i42 < i43 + i44) {
                        iMax4 = Math.max(0, iMax4 - ((((ViewGroup.MarginLayoutParams) layoutParams5).bottomMargin + i44) - i42));
                    }
                }
                paddingTop = paddingTop2 + iMax4;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) layoutParams5).bottomMargin) - this.mTitleMarginBottom) - measuredHeight;
            }
            if (this.mIsTitleCenterStyle) {
                if (zShouldLayout) {
                    measuredWidth = this.mTitleTextView.getMeasuredWidth();
                } else {
                    measuredWidth = 0;
                }
                if (zShouldLayout2) {
                    measuredWidth2 = this.mSubtitleTextView.getMeasuredWidth();
                } else {
                    measuredWidth2 = 0;
                }
                iMax3 = Math.max(measuredWidth, measuredWidth2);
                width = getWidth() - (Math.max(this.mTitlePosition[0], getWidth() - this.mTitlePosition[1]) * 2);
                int[] iArr17 = this.mTitlePosition;
                i37 = iArr17[1] - iArr17[0];
                if (zShouldLayout) {
                    LayoutParams layoutParams119 = (LayoutParams) this.mTitleTextView.getLayoutParams();
                    measuredWidth4 = this.mTitleTextView.getMeasuredWidth();
                    width3 = (getWidth() - measuredWidth4) / 2;
                    i39 = width3 + measuredWidth4;
                    int measuredHeight18 = this.mTitleTextView.getMeasuredHeight() + paddingTop;
                    if (width < iMax3) {
                        if (measuredWidth4 >= i37) {
                            int[] iArr18 = this.mTitlePosition;
                            width3 = iArr18[0];
                            i39 = iArr18[1];
                        } else {
                            width3 = this.mTitlePosition[0] + ((i37 - measuredWidth4) / 2);
                            i39 = width3 + measuredWidth4;
                        }
                    }
                    this.mTitleTextView.layout(width3, paddingTop, i39, measuredHeight18);
                    paddingTop = measuredHeight18 + ((ViewGroup.MarginLayoutParams) layoutParams119).bottomMargin;
                }
                if (zShouldLayout2) {
                    int i6110 = paddingTop + ((ViewGroup.MarginLayoutParams) ((LayoutParams) this.mSubtitleTextView.getLayoutParams())).topMargin;
                    measuredWidth3 = this.mSubtitleTextView.getMeasuredWidth();
                    width2 = (getWidth() - measuredWidth3) / 2;
                    i38 = width2 + measuredWidth3;
                    int measuredHeight19 = this.mSubtitleTextView.getMeasuredHeight() + i6110;
                    if (width < iMax3) {
                        if (measuredWidth3 >= i37) {
                            int[] iArr19 = this.mTitlePosition;
                            width2 = iArr19[0];
                            i38 = iArr19[1];
                        } else {
                            width2 = this.mTitlePosition[0] + ((i37 - measuredWidth3) / 2);
                            i38 = width2 + measuredWidth3;
                        }
                    }
                    this.mSubtitleTextView.layout(width2, i6110, i38, measuredHeight19);
                }
                iMax2 = i16;
                i27 = i19;
            } else if (z12) {
                if (z11) {
                    i30 = this.mTitleMarginStart;
                } else {
                    i30 = 0;
                }
                int i6111 = i30 - iArr2[1];
                if (this.mHasCustomViewBeforeTitle) {
                    i31 = this.mGapBetweenNavigationAndTitle;
                } else {
                    i31 = this.mGapBetweenNavigationAndTitle;
                }
                i32 = i6111 + i31;
                if (this.mIsTiny) {
                    i33 = 0;
                    iMin2 = i19 - Math.max(0, i32);
                } else {
                    i33 = 0;
                    iMin2 = i19;
                }
                iArr2[1] = Math.max(i33, -i32);
                if (zShouldLayout) {
                    LayoutParams layoutParams1110 = (LayoutParams) this.mTitleTextView.getLayoutParams();
                    clampTitleWidthIfNeeded(this.mTitleTextView, Math.max(i33, iMin2 - i16));
                    i34 = i16;
                    int iMax9 = Math.max(i34, iMin2 - this.mTitleTextView.getMeasuredWidth());
                    int measuredHeight110 = this.mTitleTextView.getMeasuredHeight() + paddingTop;
                    this.mTitleTextView.layout(iMax9, paddingTop, iMin2, measuredHeight110);
                    i35 = iMax9 - this.mTitleMarginEnd;
                    paddingTop = measuredHeight110 + ((ViewGroup.MarginLayoutParams) layoutParams1110).bottomMargin;
                } else {
                    i34 = i16;
                    i35 = iMin2;
                }
                if (zShouldLayout2) {
                    int i6112 = paddingTop + ((ViewGroup.MarginLayoutParams) ((LayoutParams) this.mSubtitleTextView.getLayoutParams())).topMargin;
                    clampTitleWidthIfNeeded(this.mSubtitleTextView, Math.max(0, iMin2 - i34));
                    this.mSubtitleTextView.layout(iMin2 - this.mSubtitleTextView.getMeasuredWidth(), i6112, iMin2, this.mSubtitleTextView.getMeasuredHeight() + i6112);
                    i36 = iMin2 - this.mTitleMarginEnd;
                } else {
                    i36 = iMin2;
                }
                if (z11) {
                    iMin2 = Math.min(i35, i36);
                }
                iMax2 = i34;
                i27 = iMin2;
            } else {
                i22 = i16;
                if (z11) {
                    i23 = this.mTitleMarginStart;
                } else {
                    i23 = 0;
                }
                int i6113 = i23 - iArr2[0];
                if (this.mHasCustomViewBeforeTitle) {
                    i24 = this.mGapBetweenNavigationAndTitle;
                } else {
                    i24 = this.mGapBetweenNavigationAndTitle;
                }
                i25 = i6113 + i24;
                if (this.mIsTiny) {
                    i26 = 0;
                    iMax2 = Math.max(0, i25) + i22;
                } else {
                    i26 = 0;
                    iMax2 = i22;
                }
                iArr2[i26] = Math.max(i26, -i25);
                if (zShouldLayout) {
                    LayoutParams layoutParams1111 = (LayoutParams) this.mTitleTextView.getLayoutParams();
                    clampTitleWidthIfNeeded(this.mTitleTextView, Math.max(i26, i19 - iMax2));
                    i27 = i19;
                    int iMin7 = Math.min(this.mTitleTextView.getMeasuredWidth() + iMax2, i27);
                    int measuredHeight111 = this.mTitleTextView.getMeasuredHeight() + paddingTop;
                    this.mTitleTextView.layout(iMax2, paddingTop, iMin7, measuredHeight111);
                    i28 = iMin7 + this.mTitleMarginEnd;
                    paddingTop = measuredHeight111 + ((ViewGroup.MarginLayoutParams) layoutParams1111).bottomMargin;
                } else {
                    i27 = i19;
                    i28 = iMax2;
                }
                if (zShouldLayout2) {
                    int i6114 = paddingTop + ((ViewGroup.MarginLayoutParams) ((LayoutParams) this.mSubtitleTextView.getLayoutParams())).topMargin;
                    clampTitleWidthIfNeeded(this.mSubtitleTextView, Math.max(0, i27 - iMax2));
                    int measuredWidth10 = this.mSubtitleTextView.getMeasuredWidth() + iMax2;
                    this.mSubtitleTextView.layout(iMax2, i6114, measuredWidth10, this.mSubtitleTextView.getMeasuredHeight() + i6114);
                    i29 = measuredWidth10 + this.mTitleMarginEnd;
                } else {
                    i29 = iMax2;
                }
                if (z11) {
                    iMax2 = Math.max(i28, i29);
                }
            }
        }
        if (shouldLayout(this.mDummyView)) {
            if (z12) {
                layoutChildRight(this.mDummyView, iMax2, i27, iArr2, minimumHeightCompat);
            } else {
                layoutChildLeft(this.mDummyView, iMax2, i27, iArr2, minimumHeightCompat);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r26v0 */
    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public void onMeasure(int i9, int i10) {
        int measuredWidth;
        int iCombineMeasuredStates;
        int iMax;
        int measuredWidth2;
        MenuBuilder menuBuilder;
        int measuredWidth3;
        int i11;
        int iMax2;
        int measuredHeight;
        int iCombineMeasuredStates2;
        int iMax3;
        boolean z10;
        int iMeasureText;
        int i12;
        int i13;
        int measuredWidth4;
        int iCombineMeasuredStates3;
        int iMax4;
        int i14;
        int iMax5;
        int size = View.MeasureSpec.getSize(i9);
        refreshWidthLimits(size);
        WeakHashMap weakHashMap = t0.f1408a;
        boolean z11 = f0.d(this) == 1;
        if (this.mIsTitleCenterStyle) {
            int[] iArr = this.mTempMargins;
            boolean zA = c4.a(this);
            int i15 = !zA ? 1 : 0;
            int contentInsetStart = getContentInsetStart();
            int iMax6 = Math.max(contentInsetStart, 0);
            iArr[zA ? 1 : 0] = Math.max(0, contentInsetStart);
            if (shouldLayout(this.mMenuView)) {
                changeToolbarPadding((MenuBuilder) this.mMenuView.getMenu(), null, z11, i9, false);
                measureChildConstrained(this.mMenuView, i9, 0, i10, 0, this.mMaxButtonHeight);
                measuredWidth4 = this.mMenuView.getMeasuredWidth() + getHorizontalMargins(this.mMenuView);
                iMax4 = Math.max(0, this.mMenuView.getMeasuredHeight() + getVerticalMargins(this.mMenuView));
                iCombineMeasuredStates3 = View.combineMeasuredStates(0, this.mMenuView.getMeasuredState());
            } else {
                measuredWidth4 = 0;
                iCombineMeasuredStates3 = 0;
                iMax4 = 0;
            }
            int contentInsetEnd = getContentInsetEnd();
            int iMax7 = Math.max(contentInsetEnd, measuredWidth4) + iMax6;
            iArr[i15] = Math.max(0, contentInsetEnd - measuredWidth4);
            if (shouldLayout(this.mExpandedActionView)) {
                iMax7 += measureChildCollapseMargins(this.mExpandedActionView, i9, iMax7, i10, 0, iArr);
                iMax4 = Math.max(iMax4, this.mExpandedActionView.getMeasuredHeight() + getVerticalMargins(this.mExpandedActionView));
                iCombineMeasuredStates3 = View.combineMeasuredStates(iCombineMeasuredStates3, this.mExpandedActionView.getMeasuredState());
            }
            int childCount = getChildCount();
            int i16 = iMax4;
            int iCombineMeasuredStates4 = iCombineMeasuredStates3;
            int iMax8 = i16;
            for (int i17 = 0; i17 < childCount; i17++) {
                View childAt = getChildAt(i17);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.mViewType == 0 && shouldLayout(childAt) && !layoutParams.mTypeSegmentButton) {
                    iMax7 += measureChildCollapseMargins(childAt, i9, iMax7, i10, 0, iArr);
                    iMax8 = Math.max(iMax8, childAt.getMeasuredHeight() + getVerticalMargins(childAt));
                    iCombineMeasuredStates4 = View.combineMeasuredStates(iCombineMeasuredStates4, childAt.getMeasuredState());
                } else {
                    iMax8 = iMax8;
                }
            }
            int i18 = iMax8;
            int i19 = this.mTitleMarginTop + this.mTitleMarginBottom;
            if (shouldLayout(this.mTitleTextView)) {
                this.mTitleTextView.getLayoutParams().width = -2;
                this.mTitleTextView.setTextSize(0, this.mTitleTextSize);
                measureChildCollapseMargins(this.mTitleTextView, i9, 0, i10, i19, iArr);
                int measuredWidth5 = this.mTitleTextView.getMeasuredWidth() + getHorizontalMargins(this.mTitleTextView);
                int measuredHeight2 = this.mTitleTextView.getMeasuredHeight() + getVerticalMargins(this.mTitleTextView);
                iCombineMeasuredStates4 = View.combineMeasuredStates(iCombineMeasuredStates4, this.mTitleTextView.getMeasuredState());
                iMax5 = measuredWidth5;
                i14 = measuredHeight2;
            } else {
                i14 = 0;
                iMax5 = 0;
            }
            if (shouldLayout(this.mSubtitleTextView)) {
                this.mSubtitleTextView.getLayoutParams().width = -2;
                iMax5 = Math.max(iMax5, measureChildCollapseMargins(this.mSubtitleTextView, i9, 0, i10, i14 + i19, iArr));
                iCombineMeasuredStates4 = View.combineMeasuredStates(iCombineMeasuredStates4, this.mSubtitleTextView.getMeasuredState());
            }
            int iMax9 = Math.max(i18, i14);
            int paddingRight = getPaddingRight() + getPaddingLeft();
            int paddingBottom = getPaddingBottom() + getPaddingTop() + iMax9;
            int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingRight + iMax7 + iMax5, getSuggestedMinimumWidth()), i9, (-16777216) & iCombineMeasuredStates4);
            int iResolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i10, iCombineMeasuredStates4 << 16);
            if (shouldCollapse()) {
                iResolveSizeAndState2 = 0;
            }
            setMeasuredDimension(iResolveSizeAndState, iResolveSizeAndState2);
            calculateTitlePosition(this.mTitlePosition);
            int[] iArr2 = this.mTitlePosition;
            int i20 = iArr2[1] - iArr2[0];
            if (shouldLayout(this.mTitleTextView)) {
                this.mTitleTextView.setMaxWidth(i20);
                measureChildCollapseMargins(this.mTitleTextView, View.MeasureSpec.makeMeasureSpec(i20, Integer.MIN_VALUE), 0, i10, i19, iArr);
            }
            if (shouldLayout(this.mSubtitleTextView)) {
                this.mSubtitleTextView.setMaxWidth(i20);
                measureChildCollapseMargins(this.mSubtitleTextView, View.MeasureSpec.makeMeasureSpec(i20, Integer.MIN_VALUE), 0, i10, i14 + i19, iArr);
                return;
            }
            return;
        }
        int[] iArr3 = this.mTempMargins;
        boolean zA2 = c4.a(this);
        boolean z12 = !zA2 ? 1 : 0;
        if (shouldLayout(this.mNavButtonView)) {
            changeToolbarPadding(null, this.mNavButtonView, z11, i9, false);
            measureChildConstrained(this.mNavButtonView, i9, 0, i10, 0, -1);
            measuredWidth = this.mNavButtonView.getMeasuredWidth() + getHorizontalMargins(this.mNavButtonView);
            iMax = Math.max(0, this.mNavButtonView.getMeasuredHeight() + getVerticalMargins(this.mNavButtonView));
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.mNavButtonView.getMeasuredState());
        } else {
            measuredWidth = 0;
            iCombineMeasuredStates = 0;
            iMax = 0;
        }
        if (shouldLayout(this.mCollapseButtonView)) {
            measureChildConstrained(this.mCollapseButtonView, i9, 0, i10, 0, this.mMaxButtonHeight);
            measuredWidth = this.mCollapseButtonView.getMeasuredWidth() + getHorizontalMargins(this.mCollapseButtonView);
            iMax = Math.max(iMax, this.mCollapseButtonView.getMeasuredHeight() + getVerticalMargins(this.mCollapseButtonView));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.mCollapseButtonView.getMeasuredState());
        }
        int iCombineMeasuredStates5 = iCombineMeasuredStates;
        int iMax10 = iMax;
        int contentInsetStart2 = getContentInsetStart();
        int iMax11 = Math.max(contentInsetStart2, measuredWidth);
        iArr3[zA2 ? 1 : 0] = Math.max(0, contentInsetStart2 - measuredWidth);
        if (shouldLayout(this.mTextButton)) {
            measureChildCollapseMargins(this.mTextButton, i9, iMax11, i10, 0, iArr3);
            int measuredWidth6 = this.mTextButton.getMeasuredWidth() + getHorizontalMargins(this.mTextButton);
            iMax10 = Math.max(iMax10, this.mTextButton.getMeasuredHeight() + getVerticalMargins(this.mTextButton));
            iCombineMeasuredStates5 = View.combineMeasuredStates(iCombineMeasuredStates5, this.mTextButton.getMeasuredState());
            measuredWidth2 = measuredWidth6;
        } else {
            measuredWidth2 = 0;
        }
        boolean zIsSmallScreen = COUIResponsiveUtils.isSmallScreen(getContext(), View.MeasureSpec.getSize(i9));
        if (shouldLayout(this.mMenuView)) {
            menuBuilder = (MenuBuilder) this.mMenuView.getMenu();
            changeToolbarPadding(menuBuilder, this.mNavButtonView, z11, i9, false);
            measureChildConstrained(this.mMenuView, i9, iMax11, i10, 0, this.mMaxButtonHeight);
            measuredWidth2 += this.mMenuView.getMeasuredWidth() + getHorizontalMargins(this.mMenuView);
            iMax10 = Math.max(iMax10, this.mMenuView.getMeasuredHeight() + getVerticalMargins(this.mMenuView));
            iCombineMeasuredStates5 = View.combineMeasuredStates(iCombineMeasuredStates5, this.mMenuView.getMeasuredState());
            if (shouldLayout(this.mTextButton)) {
                measuredWidth2 += this.mGapBetweenTextButtonAndMenuView;
            }
        } else {
            menuBuilder = null;
        }
        if (measuredWidth2 > 0) {
            changeToolbarPadding(null, this.mNavButtonView, z11, i9, true);
            if (!zIsSmallScreen) {
                measuredWidth2 += this.mGapBeforeMenuView;
            }
        }
        addCustomViewsWithGravity(this.mTempViews, 8388611);
        this.mHasCustomViewBeforeTitle = (this.mTempViews.isEmpty() || zIsSmallScreen) ? false : true;
        int i21 = 0;
        for (int size2 = this.mTempViews.size(); i21 < size2; size2 = i13) {
            View view = this.mTempViews.get(i21);
            LayoutParams layoutParams2 = (LayoutParams) view.getLayoutParams();
            if (layoutParams2.mViewType != 0 || layoutParams2.mTypeTextButton || layoutParams2.mTypeSegmentButton || isDummyView(view, layoutParams2) || !shouldLayout(view)) {
                i12 = i21;
                i13 = size2;
                if (isDummyView(view, layoutParams2)) {
                    if (this.mTempViews.size() == 1) {
                        this.mHasCustomViewBeforeTitle = false;
                        break;
                    }
                }
                i21 = i12 + 1;
            } else {
                i12 = i21;
                i13 = size2;
                iMax11 += measureChildCollapseMargins(view, i9, iMax11 + measuredWidth2, i10, 0, iArr3);
                iMax10 = Math.max(iMax10, view.getMeasuredHeight() + getVerticalMargins(view));
                iCombineMeasuredStates5 = View.combineMeasuredStates(iCombineMeasuredStates5, view.getMeasuredState());
            }
            i21 = i12 + 1;
        }
        changeToolbarPadding(menuBuilder, this.mNavButtonView, z11, i9, this.mHasCustomViewBeforeTitle || measuredWidth2 > 0);
        int i22 = this.mTitleMarginTop + this.mTitleMarginBottom;
        int i23 = this.mTitleMarginStart + this.mTitleMarginEnd;
        if (!shouldLayout(this.mSegmentButton) || this.mIsTitleCenterStyle) {
            measuredWidth3 = 0;
        } else {
            if (shouldLayout(this.mTitleTextView)) {
                this.mTitleTextView.getLayoutParams().width = -2;
                this.mTitleTextView.setTextSize(0, this.mTitleTextSize);
                TextPaint paint = this.mTitleTextView.getPaint();
                CharSequence charSequence = this.mTitleText;
                iMeasureText = (int) paint.measureText(charSequence, 0, charSequence.length());
            } else {
                iMeasureText = 0;
            }
            int i24 = (size / 2) - iMax11;
            if (iMeasureText <= ((i24 - (this.mSegmentButtonMinWidth / 2)) - this.mSectionGap) - getPaddingStart()) {
                int paddingStart = (((i24 - iMeasureText) - this.mSectionGap) - getPaddingStart()) * 2;
                measureChildMaxWidthConstrained(this.mSegmentButton, i9, iMax11, zIsSmallScreen ? Math.min(paddingStart, this.mSegmentButtonMaxWidth) : paddingStart, i10, this.mSegmentButtonHeight);
            } else {
                measureChildMaxWidthConstrained(this.mSegmentButton, i9, iMax11, (((i24 - getPaddingStart()) - this.mSectionGap) / 2) * 2, i10, this.mSegmentButtonHeight);
            }
            measuredWidth3 = this.mSegmentButton.getMeasuredWidth() + getHorizontalMargins(this.mSegmentButton);
            iMax10 = Math.max(iMax10, this.mSegmentButton.getMeasuredHeight() + getVerticalMargins(this.mSegmentButton));
            iCombineMeasuredStates5 = View.combineMeasuredStates(iCombineMeasuredStates5, this.mSegmentButton.getMeasuredState());
        }
        int iMax12 = iMax11 == 0 ? this.mSectionGap + measuredWidth2 : iMax11 + measuredWidth2 + (this.mSectionGap * 2);
        if (shouldLayout(this.mTitleTextView)) {
            this.mTitleTextView.getLayoutParams().width = -2;
            this.mTitleTextView.setTextSize(0, this.mTitleTextSize);
            TextPaint paint2 = this.mTitleTextView.getPaint();
            CharSequence charSequence2 = this.mTitleText;
            int iMin = Math.min((int) paint2.measureText(charSequence2, 0, charSequence2.length()), this.mTitleTextMinWidth) + ((this.mHasCustomViewBeforeTitle || shouldLayout(this.mNavButtonView)) ? this.mGapBetweenNavigationAndTitle : 0);
            int i25 = this.mSectionGap;
            i11 = iMin;
            iMax12 = Math.max((iMax11 + iMin + i25) * 2, (i25 + measuredWidth2) * 2);
        } else {
            i11 = 0;
        }
        addCustomCenterViews(this.mTempViews);
        int size3 = this.mTempViews.size();
        int iMax13 = iMax10;
        int iCombineMeasuredStates6 = iCombineMeasuredStates5;
        int i26 = 0;
        int iMeasureChildCollapseMargins = measuredWidth3;
        int i27 = iMax12;
        boolean z13 = z12;
        while (i26 < size3) {
            View view2 = this.mTempViews.get(i26);
            LayoutParams layoutParams3 = (LayoutParams) view2.getLayoutParams();
            if (layoutParams3.mViewType != 0 || layoutParams3.mTypeSegmentButton || !shouldLayout(view2) || isDummyView(view2, layoutParams3)) {
                iCombineMeasuredStates6 = iCombineMeasuredStates6;
                iMax13 = iMax13;
            } else {
                iMeasureChildCollapseMargins += measureChildCollapseMargins(view2, i9, i27, i10, 0, iArr3);
                i27 += iMeasureChildCollapseMargins;
                iMax13 = Math.max(iMax13, view2.getMeasuredHeight() + getVerticalMargins(view2));
                iCombineMeasuredStates6 = View.combineMeasuredStates(iCombineMeasuredStates6, view2.getMeasuredState());
            }
            i26++;
            size3 = size3;
            z13 = z13;
        }
        int iCombineMeasuredStates7 = iCombineMeasuredStates6;
        ?? r26 = z13;
        int iMax14 = iMax13;
        int i28 = size / 2;
        int i29 = (iMeasureChildCollapseMargins / 2) + i28;
        int paddingStart2 = (this.mSectionGap + i29) - getPaddingStart();
        int paddingEnd = (i29 + this.mSectionGap) - getPaddingEnd();
        int contentInsetEnd2 = getContentInsetEnd();
        boolean z14 = measuredWidth2 > 0 || shouldLayout(this.mExpandedActionView) || shouldLayout(this.mLogoView);
        if (iMeasureChildCollapseMargins > 0) {
            if (!z11) {
                paddingStart2 = paddingEnd;
            }
            iMax2 = iMax11 + paddingStart2;
        } else {
            iMax2 = Math.max(contentInsetEnd2, measuredWidth2) + iMax11;
        }
        iArr3[r26] = Math.max(0, contentInsetEnd2 - measuredWidth2);
        if (shouldLayout(this.mExpandedActionView)) {
            iMax2 += measureChildCollapseMargins(this.mExpandedActionView, i9, iMax2, i10, 0, iArr3);
            int iMax15 = Math.max(iMax14, this.mExpandedActionView.getMeasuredHeight() + getVerticalMargins(this.mExpandedActionView));
            iCombineMeasuredStates7 = View.combineMeasuredStates(iCombineMeasuredStates7, this.mExpandedActionView.getMeasuredState());
            iMax14 = iMax15;
        }
        if (shouldLayout(this.mLogoView)) {
            iMax2 += measureChildCollapseMargins(this.mLogoView, i9, iMax2, i10, 0, iArr3);
            iMax14 = Math.max(iMax14, this.mLogoView.getMeasuredHeight() + getVerticalMargins(this.mLogoView));
            iCombineMeasuredStates7 = View.combineMeasuredStates(iCombineMeasuredStates7, this.mLogoView.getMeasuredState());
        }
        addCustomViewsWithGravity(this.mTempViews, 8388613);
        int paddingEnd2 = iMeasureChildCollapseMargins > 0 ? ((i28 - (((this.mSectionGap * 2) + iMeasureChildCollapseMargins) / 2)) - getPaddingEnd()) - measuredWidth2 : (((size - iMax2) - i11) - getPaddingEnd()) - getPaddingStart();
        int iCombineMeasuredStates8 = iCombineMeasuredStates7;
        int i30 = 0;
        for (int size4 = this.mTempViews.size(); i30 < size4; size4 = size4) {
            View view3 = this.mTempViews.get(i30);
            LayoutParams layoutParams4 = (LayoutParams) view3.getLayoutParams();
            if (layoutParams4.mViewType == 0 && !layoutParams4.mTypeSegmentButton && !layoutParams4.mTypeTextButton && shouldLayout(view3) && !isDummyView(view3, layoutParams4)) {
                int iMeasureChildCollapseMargins2 = measureChildCollapseMargins(view3, i9, iMax2 + i11, paddingEnd2, i10, 0, iArr3);
                if (iMeasureChildCollapseMargins == 0) {
                    iMax2 += iMeasureChildCollapseMargins2;
                    z10 = true;
                } else {
                    z10 = z14;
                }
                iMax14 = Math.max(iMax14, view3.getMeasuredHeight() + getVerticalMargins(view3));
                z14 = z10;
                iCombineMeasuredStates8 = View.combineMeasuredStates(iCombineMeasuredStates8, view3.getMeasuredState());
            }
            i30++;
        }
        if (shouldLayout(this.mDummyView)) {
            measureChildCollapseMargins(this.mDummyView, i9, iMax2, i10, 0, iArr3);
            iMax2 = this.mDummyView.getMeasuredWidth() + getHorizontalMargins(this.mDummyView) + iMax2;
        }
        if (iMeasureChildCollapseMargins == 0 && z14) {
            iMax2 += this.mSectionGap;
        }
        int i31 = (this.mHasCustomViewBeforeTitle || shouldLayout(this.mNavButtonView)) ? this.mGapBetweenNavigationAndTitle : 0;
        int iMax16 = Math.max(0, ((((size - getPaddingLeft()) - getPaddingRight()) - iMax2) - i23) - i31);
        if (shouldLayout(this.mTitleTextView)) {
            this.mTitleTextView.getLayoutParams().width = -1;
            this.mTitleTextView.setTextSize(0, this.mTitleTextSize);
            this.mTitleTextView.setMaxWidth(iMax16);
            measureChildCollapseMargins(this.mTitleTextView, i9, iMax2 + i23 + i31, i10, i22, iArr3);
            int measuredWidth7 = this.mTitleTextView.getMeasuredWidth() + getHorizontalMargins(this.mTitleTextView);
            measuredHeight = this.mTitleTextView.getMeasuredHeight() + getVerticalMargins(this.mTitleTextView);
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates8, this.mTitleTextView.getMeasuredState());
            iMax3 = measuredWidth7;
        } else {
            measuredHeight = 0;
            iCombineMeasuredStates2 = iCombineMeasuredStates8;
            iMax3 = 0;
        }
        if (shouldLayout(this.mSubtitleTextView)) {
            this.mSubtitleTextView.getLayoutParams().width = -1;
            this.mSubtitleTextView.setMaxWidth(iMax16);
            iMax3 = Math.max(iMax3, measureChildCollapseMargins(this.mSubtitleTextView, i9, iMax2 + i23 + i31, i10, measuredHeight + i22, iArr3));
            measuredHeight += this.mSubtitleTextView.getMeasuredHeight() + getVerticalMargins(this.mSubtitleTextView);
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.mSubtitleTextView.getMeasuredState());
        }
        setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + iMax2 + iMax3, getSuggestedMinimumWidth()), i9, (-16777216) & iCombineMeasuredStates2), shouldCollapse() ? 0 : View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + Math.max(iMax14, measuredHeight), getSuggestedMinimumHeight()), i10, iCombineMeasuredStates2 << 16));
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public void onRtlPropertiesChanged(int i9) {
        super.onRtlPropertiesChanged(i9);
        COUIRtlSpacingHelper cOUIRtlSpacingHelper = this.mContentInsets;
        if (cOUIRtlSpacingHelper != null) {
            cOUIRtlSpacingHelper.setDirection(i9 == 1);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.mEatingTouch = false;
        }
        if (!this.mEatingTouch) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.mEatingTouch = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.mEatingTouch = false;
        }
        return true;
    }

    public void performEditModeTransition(CharSequence charSequence, Runnable runnable) {
        cancelTransition();
        boolean zShouldLayout = shouldLayout(this.mTitleTextView);
        Runnable runnableCreateStructureSwitchOnceRunnable = createStructureSwitchOnceRunnable(runnable);
        prepareTitleExitOverlayForEditTransitionIfNeeded(zShouldLayout);
        EditModeTitleExitStarter editModeTitleExitStarterBuildEditModeTitleExitStarter = buildEditModeTitleExitStarter(zShouldLayout);
        editModeGroupTransition(runnableCreateStructureSwitchOnceRunnable, editModeTitleExitStarterBuildEditModeTitleExitStarter, buildRegisterTitleCrossFadePreDrawRunnable(zShouldLayout, charSequence, editModeTitleExitStarterBuildEditModeTitleExitStarter != null));
    }

    public void refresh() {
        int i9;
        int i10;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, R$styleable.ActionBar, androidx.appcompat.R$attr.actionBarStyle, 0);
        setOverflowIcon(getResources().getDrawable(R$drawable.coui_toolbar_menu_icon_more, getContext().getTheme()));
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R$styleable.ActionBar_homeAsUpIndicator);
        if (drawable != null) {
            setNavigationIcon(drawable);
        }
        s2.b bVar = this.mMaskRippleDrawable;
        if (bVar != null) {
            bVar.a(getContext());
        }
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate = this.mNavButtonEffectDelegate;
        if (toolbarMaterialEffectDelegate != null) {
            toolbarMaterialEffectDelegate.refreshRipple(getContext());
        }
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate2 = this.mTextButtonEffectDelegate;
        if (toolbarMaterialEffectDelegate2 != null) {
            toolbarMaterialEffectDelegate2.refreshRipple(getContext());
        }
        if (this.mMenuView != null) {
            COUIActionMenuView cOUIActionMenuView = this.mMenuView;
            cOUIActionMenuView.refresh();
            com.coui.appcompat.poplist.m mVar = cOUIActionMenuView.mOverflowPopup;
            if (mVar != null && mVar.isShowing()) {
                cOUIActionMenuView.mOverflowPopup.dismiss();
            }
            cOUIActionMenuView.mOverflowPopup = null;
        }
        if (this.mTitleTextView != null && this.mTitleTextAppearance != 0) {
            setTitleTextAppearance(getContext(), this.mTitleTextAppearance);
        }
        TextView textView = this.mTitleTextView;
        if (textView != null && (i10 = this.mTitleTextColor) != 0) {
            textView.setTextColor(i10);
        }
        TextView textView2 = this.mSubtitleTextView;
        if (textView2 != null && this.mSubtitleTextAppearance != 0) {
            textView2.setTextAppearance(getContext(), this.mSubtitleTextAppearance);
        }
        TextView textView3 = this.mSubtitleTextView;
        if (textView3 != null && (i9 = this.mSubtitleTextColor) != 0) {
            textView3.setTextColor(i9);
        }
        if (this.mResId != 0) {
            getMenu().clear();
            inflateMenu(this.mResId);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setCollapsible(boolean z10) {
        this.mCollapsible = z10;
        requestLayout();
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setContentInsetsAbsolute(int i9, int i10) {
        this.mContentInsets.setAbsolute(i9, i10);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setContentInsetsRelative(int i9, int i10) {
        this.mContentInsets.setRelative(i9, i10);
    }

    public void setCustomNonBlurFallbackColor(int i9) {
        if (this.mCustomNonBlurFallbackColor == i9) {
            return;
        }
        this.mCustomNonBlurFallbackColor = i9;
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate = this.mNavButtonEffectDelegate;
        if (toolbarMaterialEffectDelegate != null) {
            toolbarMaterialEffectDelegate.setCustomNonBlurFallbackColor(i9);
        }
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate2 = this.mTextButtonEffectDelegate;
        if (toolbarMaterialEffectDelegate2 != null) {
            toolbarMaterialEffectDelegate2.setCustomNonBlurFallbackColor(i9);
        }
        COUIActionMenuView cOUIActionMenuView = this.mMenuView;
        if (cOUIActionMenuView != null) {
            cOUIActionMenuView.setMenuItemNonBlurFallbackColor(i9);
        }
    }

    @Deprecated
    public void setEnableAddExtraWidth(boolean z10) {
    }

    @Deprecated
    public void setIfInBlurWindow(boolean z10) {
        setIsDrawableMaterialEffect(true);
        setUseMaterialEffectAttr(z10 ? MaterialEffectState.FORCE_ENABLE : MaterialEffectState.FORCE_DISABLE);
    }

    public void setIsDrawableMaterialEffect(boolean z10) {
        if (this.mIsDrawableMaterialEffect == z10) {
            return;
        }
        this.mIsDrawableMaterialEffect = z10;
        COUIActionMenuView cOUIActionMenuView = this.mMenuView;
        if (cOUIActionMenuView != null) {
            cOUIActionMenuView.setMenuItemIsDrawableMaterialEffect(z10);
        }
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate = this.mNavButtonEffectDelegate;
        if (toolbarMaterialEffectDelegate != null) {
            toolbarMaterialEffectDelegate.setIsDrawableMaterialEffect(z10);
        }
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate2 = this.mTextButtonEffectDelegate;
        if (toolbarMaterialEffectDelegate2 != null) {
            toolbarMaterialEffectDelegate2.setIsDrawableMaterialEffect(z10);
        }
    }

    @Deprecated
    public void setIsFixTitleFontSize(boolean z10) {
        COUIActionMenuView cOUIActionMenuView = this.mMenuView;
        if (cOUIActionMenuView != null) {
            cOUIActionMenuView.setIsFixTitleFontSize(z10);
        } else {
            Log.e(TAG, "setIsFixTitleFontSize when mMenuView is null");
        }
    }

    public void setIsInsideSideNavigationBar(boolean z10) {
        if (this.mIsInsideSideNavigationBar != z10) {
            this.mIsInsideSideNavigationBar = z10;
            requestLayout();
        }
    }

    public void setIsTitleCenterStyle(boolean z10) {
        ensureMenuView();
        this.mIsTitleCenterStyle = z10;
        LayoutParams layoutParams = (LayoutParams) this.mMenuView.getLayoutParams();
        boolean z11 = this.mIsTitleCenterStyle;
        if (z11) {
            ((ViewGroup.MarginLayoutParams) layoutParams).width = -1;
        } else {
            ((ViewGroup.MarginLayoutParams) layoutParams).width = -2;
        }
        TextView textView = this.mTitleTextView;
        if (textView != null) {
            textView.setTextAlignment(z11 ? 4 : 5);
        }
        this.mMenuView.setLayoutParams(layoutParams);
        requestLayout();
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setLogo(int i9) {
        setLogo(hg.c.s(getContext(), i9));
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setLogoDescription(int i9) {
        setLogoDescription(getContext().getText(i9));
    }

    public void setMaterialEffectType(int i9) {
        this.mMaterialType = i9;
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate = this.mNavButtonEffectDelegate;
        if (toolbarMaterialEffectDelegate != null) {
            toolbarMaterialEffectDelegate.setMaterialEffectType(i9);
        }
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate2 = this.mTextButtonEffectDelegate;
        if (toolbarMaterialEffectDelegate2 != null) {
            toolbarMaterialEffectDelegate2.setMaterialEffectType(i9);
        }
        COUIActionMenuView cOUIActionMenuView = this.mMenuView;
        if (cOUIActionMenuView != null) {
            cOUIActionMenuView.setMenuItemMaterialEffectType(i9);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setMenuCallbacks(MenuPresenter.Callback callback, MenuBuilder.Callback callback2) {
        this.mActionMenuPresenterCallback = callback;
        this.mMenuBuilderCallback = callback2;
    }

    public void setMenuItemBlurParams(com.coui.appcompat.a aVar) {
        if (this.mMenuView == null || !ToolbarMaterialHelper.isMaterialEffectOsSupported()) {
            return;
        }
        this.mMenuView.setMenuItemBlurParams(aVar);
    }

    public void setMenuViewColor(int i9) {
        Drawable overflowIcon;
        COUIActionMenuView cOUIActionMenuView = this.mMenuView;
        if (cOUIActionMenuView == null || (overflowIcon = cOUIActionMenuView.getOverflowIcon()) == null || (overflowIcon instanceof e.a)) {
            return;
        }
        v.b.g(overflowIcon, i9);
        this.mMenuView.setOverflowIcon(overflowIcon);
    }

    public void setMinTitleTextSize(float f3) {
        float f10 = this.mTextMaxSize;
        if (f3 > f10) {
            f3 = f10;
        }
        this.mTextMinSize = f3;
    }

    @Override // android.view.View
    public void setMinimumHeight(int i9) {
        this.mMinHeight = i9;
        super.setMinimumHeight(i9);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationContentDescription(int i9) {
        setNavigationContentDescription(i9 != 0 ? getContext().getText(i9) : null);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(int i9) {
        setNavigationIcon(hg.c.s(getContext(), i9));
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        ensureNavButtonView();
        this.mNavButtonView.setOnClickListener(onClickListener);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setOnMenuItemClickListener(u3 u3Var) {
        this.mOnMenuItemClickListener = u3Var;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setOverflowIcon(Drawable drawable) {
        ensureMenu();
        this.mMenuView.setOverflowIcon(drawable);
    }

    public void setPopupMenuRuleEnabled(boolean z10) {
        this.mPopupRuleEnable = z10;
    }

    public /* bridge */ /* synthetic */ void setPopupMenuVerticalRuleEnabled(boolean z10) {
    }

    @Override // androidx.appcompat.widget.Toolbar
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

    public void setPopupWindowOnDismissListener(PopupWindow.OnDismissListener onDismissListener) {
        if (this.mMenuView != null) {
            this.mMenuView.setPopupWindowOnDismissListener(onDismissListener);
        }
    }

    public void setRedDot(int i9, int i10) {
        COUIActionMenuView cOUIActionMenuView = this.mMenuView;
        if (cOUIActionMenuView == null) {
            Log.e(TAG, "The COUIActionMenuView is null");
        } else {
            cOUIActionMenuView.setRedDot(i9, i10);
        }
    }

    public void setSearchFullWidthFlag(boolean z10) {
        this.mSearchFullWidthFlag = z10;
    }

    public void setSearchView(View view) {
        LayoutParams layoutParams;
        if (view != null) {
            layoutParams = view.getLayoutParams() == null ? new LayoutParams(new LayoutParams(-1, this.mToolbarHeight)) : new LayoutParams(view.getLayoutParams());
        } else {
            layoutParams = null;
        }
        setSearchView(view, layoutParams);
    }

    public void setSectionGapMediumLarge(int i9) {
        if (this.mSectionGapMediumLarge != i9) {
            this.mSectionGapMediumLarge = i9;
            requestLayout();
        }
    }

    public void setSegmentButtons(View view) {
        View view2 = this.mSegmentButton;
        if (view2 != null) {
            removeView(view2);
        }
        if (view != null) {
            setSegmentButtons(view, view.getLayoutParams() == null ? new LayoutParams(new LayoutParams(-2, this.mSegmentButtonHeight)) : new LayoutParams(view.getLayoutParams()));
        } else {
            this.mSegmentButton = null;
        }
    }

    @Deprecated
    public void setSubMenuList(ArrayList<o0> arrayList, int i9, q qVar) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(int i9) {
        setSubtitle(getContext().getText(i9));
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitleTextAppearance(Context context, int i9) {
        this.mSubtitleTextAppearance = i9;
        TextView textView = this.mSubtitleTextView;
        if (textView != null) {
            textView.setTextAppearance(context, i9);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitleTextColor(int i9) {
        this.mSubtitleTextColor = i9;
        TextView textView = this.mSubtitleTextView;
        if (textView != null) {
            textView.setTextColor(i9);
        }
    }

    public void setTextButton(View view) {
        View view2 = this.mTextButton;
        if (view2 != null) {
            removeView(view2);
            ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate = this.mTextButtonEffectDelegate;
            if (toolbarMaterialEffectDelegate != null) {
                toolbarMaterialEffectDelegate.detach();
                this.mTextButtonEffectDelegate = null;
            }
        }
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view);
            }
            setTextButton(view, view.getLayoutParams() == null ? new LayoutParams(new LayoutParams(-2, -2)) : new LayoutParams(view.getLayoutParams()));
            return;
        }
        this.mTextButton = null;
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate2 = this.mTextButtonEffectDelegate;
        if (toolbarMaterialEffectDelegate2 != null) {
            toolbarMaterialEffectDelegate2.detach();
            this.mTextButtonEffectDelegate = null;
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(int i9) {
        setTitle(getContext().getText(i9));
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitleMarginStart(int i9) {
        this.mTitleMarginStart = i9;
        requestLayout();
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitleTextAppearance(Context context, int i9) {
        this.mTitleTextAppearance = i9;
        TextView textView = this.mTitleTextView;
        if (textView != null) {
            textView.setTextAppearance(context, i9);
            if (this.mTitleType == 1) {
                this.mTitleTextView.setTextSize(0, v2.a.c(this.mTitleTextView.getTextSize(), getContext().getResources().getConfiguration().fontScale, 2));
            }
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(this.mTitleTextAppearance, new int[]{R.attr.minHeight});
            if (typedArrayObtainStyledAttributes != null) {
                this.mTitleTextView.setMinHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0));
                typedArrayObtainStyledAttributes.recycle();
            }
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(this.mTitleTextAppearance, new int[]{R.attr.lineSpacingMultiplier});
            if (typedArrayObtainStyledAttributes2 != null) {
                float f3 = typedArrayObtainStyledAttributes2.getFloat(0, 1.4f);
                TextView textView2 = this.mTitleTextView;
                textView2.setLineSpacing(textView2.getLineSpacingExtra(), f3);
                typedArrayObtainStyledAttributes2.recycle();
            }
            TypedArray typedArrayObtainStyledAttributes3 = context.obtainStyledAttributes(this.mTitleTextAppearance, new int[]{R.attr.textAlignment});
            if (typedArrayObtainStyledAttributes3 != null) {
                int integer = typedArrayObtainStyledAttributes3.getInteger(0, 5);
                if (integer >= 0) {
                    this.mTitleTextView.setTextAlignment(integer);
                }
                typedArrayObtainStyledAttributes3.recycle();
            }
            TypedArray typedArrayObtainStyledAttributes4 = context.obtainStyledAttributes(this.mTitleTextAppearance, new int[]{R.attr.maxLines});
            if (typedArrayObtainStyledAttributes4 != null) {
                int integer2 = typedArrayObtainStyledAttributes4.getInteger(0, 1);
                if (integer2 >= 1) {
                    this.mTitleTextView.setSingleLine(false);
                    this.mTitleTextView.setMaxLines(integer2);
                }
                typedArrayObtainStyledAttributes4.recycle();
            }
            this.mTextMaxSize = this.mTitleTextView.getTextSize();
            this.mTitleTextSize = this.mTitleTextView.getTextSize();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitleTextColor(int i9) {
        this.mTitleTextColor = i9;
        TextView textView = this.mTitleTextView;
        if (textView != null) {
            textView.setTextColor(i9);
        }
    }

    public void setTitleTextSize(float f3) {
        TextView textView = this.mTitleTextView;
        if (textView != null) {
            textView.setTextSize(f3);
            this.mTitleTextSize = TypedValue.applyDimension(1, f3, getResources().getDisplayMetrics());
        }
    }

    public void setTitleTextViewTypeface(Typeface typeface) {
        ensureTitleTextView();
        this.mTitleTextView.setTypeface(typeface);
    }

    public void setUseMaterialEffectAttr(MaterialEffectState materialEffectState) {
        int value = materialEffectState.getValue();
        if (this.mUseMaterialEffectAttr == value) {
            return;
        }
        this.mUseMaterialEffectAttr = value;
        COUIActionMenuView cOUIActionMenuView = this.mMenuView;
        if (cOUIActionMenuView != null) {
            cOUIActionMenuView.setMenuItemUseMaterialEffectAttr(value);
        }
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate = this.mNavButtonEffectDelegate;
        if (toolbarMaterialEffectDelegate != null) {
            toolbarMaterialEffectDelegate.setUseMaterialEffectAttr(value);
        }
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate2 = this.mTextButtonEffectDelegate;
        if (toolbarMaterialEffectDelegate2 != null) {
            toolbarMaterialEffectDelegate2.setUseMaterialEffectAttr(value);
        }
    }

    public void setUseResponsivePadding(boolean z10) {
        this.mUseResponsivePadding = z10;
        requestLayout();
    }

    @Override // androidx.appcompat.widget.Toolbar
    public boolean showOverflowMenu() {
        return (this.mMenuView == null || this.mMenuView.getWindowToken() == null) ? super.showOverflowMenu() : this.mMenuView.showOverflowMenu();
    }

    public void tintNavigationIconDrawable(int i9) {
        Drawable drawable;
        ImageButton imageButton = this.mNavButtonView;
        if (imageButton == null || (drawable = imageButton.getDrawable()) == null || (drawable instanceof e.a)) {
            return;
        }
        v.b.g(drawable, i9);
    }

    public COUIToolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, androidx.appcompat.R$attr.toolbarStyle);
    }

    private int measureChildCollapseMargins(View view, int i9, int i10, int i11, int i12, int i13, int[] iArr) {
        boolean z10;
        int childMeasureSpec;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i14 = marginLayoutParams.leftMargin - iArr[0];
        boolean z11 = true;
        int i15 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i15) + Math.max(0, i14);
        iArr[0] = Math.max(0, -i14);
        iArr[1] = Math.max(0, -i15);
        if (marginLayoutParams instanceof LayoutParams) {
            LayoutParams layoutParams = (LayoutParams) marginLayoutParams;
            z10 = layoutParams.mTypeSearch && this.mHasSearchViewFlag;
            if (!layoutParams.mTypeTitle || !this.mIsTitleCenterStyle) {
                z11 = false;
            }
        } else {
            z10 = false;
            z11 = false;
        }
        if (z10 || z11) {
            childMeasureSpec = ViewGroup.getChildMeasureSpec(i9, iMax, marginLayoutParams.width);
        } else {
            childMeasureSpec = ViewGroup.getChildMeasureSpec(i9, getPaddingRight() + getPaddingLeft() + iMax + i10, marginLayoutParams.width);
        }
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i12, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i13, marginLayoutParams.height);
        int minimumWidth = marginLayoutParams.width;
        if (minimumWidth <= 0) {
            minimumWidth = -1;
        }
        int i16 = marginLayoutParams.height;
        int minimumHeight = i16 > 0 ? i16 : -1;
        if (minimumWidth <= 0 && minimumHeight <= 0 && view.getMinimumWidth() > 0 && view.getMinimumHeight() > 0 && (marginLayoutParams.width == -2 || marginLayoutParams.height == -2)) {
            minimumWidth = view.getMinimumWidth();
            minimumHeight = view.getMinimumHeight();
        }
        if (minimumWidth <= 0 || minimumHeight <= 0) {
            view.measure(childMeasureSpec, childMeasureSpec2);
        } else {
            view.measure(View.MeasureSpec.makeMeasureSpec(minimumWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(minimumHeight, 1073741824));
        }
        if (!z10) {
            if (view.getMeasuredWidth() > i11) {
                view.measure(View.MeasureSpec.makeMeasureSpec(Math.max(i11, 0), 1073741824), childMeasureSpec2);
            }
            return view.getMeasuredWidth() + iMax;
        }
        COUIActionMenuView cOUIActionMenuView = this.mMenuView;
        if (cOUIActionMenuView != null && cOUIActionMenuView.getVisibility() != 8 && !this.mSearchFullWidthFlag) {
            view.measure(ViewGroup.getChildMeasureSpec(i9, iMax, ((view.getMeasuredWidth() - this.mMenuView.getMeasuredWidth()) - (this.mMenuView.getMeasuredWidth() != 0 ? getPaddingEnd() : 0)) - this.mGapBetweenSearchViewAndMenu), childMeasureSpec2);
        }
        return iMax;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            ensureLogoView();
            if (this.mLogoView.getParent() == null) {
                addSystemView(this.mLogoView);
                updateChildVisibilityForExpandedActionView(this.mLogoView);
            }
        } else {
            ImageView imageView = this.mLogoView;
            if (imageView != null && imageView.getParent() != null) {
                removeView(this.mLogoView);
            }
        }
        ImageView imageView2 = this.mLogoView;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            ensureLogoView();
        }
        ImageView imageView = this.mLogoView;
        if (imageView != null) {
            imageView.setContentDescription(charSequence);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            ensureNavButtonView();
        }
        ImageButton imageButton = this.mNavButtonView;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            ensureNavButtonView();
            if (this.mNavButtonView.getParent() == null) {
                addSystemView(this.mNavButtonView);
                updateChildVisibilityForExpandedActionView(this.mNavButtonView);
            }
        } else {
            ImageButton imageButton = this.mNavButtonView;
            if (imageButton != null && imageButton.getParent() != null) {
                removeView(this.mNavButtonView);
            }
        }
        ImageButton imageButton2 = this.mNavButtonView;
        if (imageButton2 != null) {
            imageButton2.setImageDrawable(drawable);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.mSubtitleTextView;
            if (textView != null && textView.getParent() != null) {
                removeView(this.mSubtitleTextView);
            }
        } else {
            if (this.mSubtitleTextView == null) {
                Context context = getContext();
                this.mSubtitleTextView = new TextView(context);
                LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
                layoutParamsGenerateDefaultLayoutParams.mTypeTitle = true;
                this.mSubtitleTextView.setLayoutParams(layoutParamsGenerateDefaultLayoutParams);
                this.mSubtitleTextView.setSingleLine();
                this.mSubtitleTextView.setEllipsize(TextUtils.TruncateAt.END);
                int i9 = this.mSubtitleTextAppearance;
                if (i9 != 0) {
                    this.mSubtitleTextView.setTextAppearance(context, i9);
                }
                int i10 = this.mSubtitleTextColor;
                if (i10 != 0) {
                    this.mSubtitleTextView.setTextColor(i10);
                }
            }
            if (this.mSubtitleTextView.getParent() == null) {
                addSystemView(this.mSubtitleTextView);
                updateChildVisibilityForExpandedActionView(this.mSubtitleTextView);
            }
        }
        TextView textView2 = this.mSubtitleTextView;
        if (textView2 != null) {
            textView2.setTextAlignment(5);
            this.mSubtitleTextView.setText(charSequence);
        }
        this.mSubtitleText = charSequence;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.mTitleTextView;
            if (textView != null && textView.getParent() != null) {
                removeView(this.mTitleTextView);
            }
        } else {
            ensureTitleTextView();
            if (this.mTitleTextView.getParent() == null) {
                addSystemView(this.mTitleTextView);
                updateChildVisibilityForExpandedActionView(this.mTitleTextView);
            }
        }
        TextView textView2 = this.mTitleTextView;
        if (textView2 != null) {
            textView2.setText(charSequence);
            this.mTitleTextSize = this.mTitleTextView.getTextSize();
        }
        this.mTitleText = charSequence;
    }

    public COUIToolbar(Context context, AttributeSet attributeSet, int i9) {
        this(context, attributeSet, i9, R$style.Widget_COUI_Toolbar);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    public COUIToolbar(Context context, AttributeSet attributeSet, int i9, int i10) {
        int i11;
        super(context, attributeSet, i9);
        COUIRtlSpacingHelper cOUIRtlSpacingHelper = new COUIRtlSpacingHelper();
        this.mContentInsets = cOUIRtlSpacingHelper;
        this.mTempViews = new ArrayList<>();
        this.mTempMargins = new int[2];
        this.mMenuViewItemClickListener = new t() { // from class: com.coui.appcompat.toolbar.COUIToolbar.1
            @Override // androidx.appcompat.widget.t
            public boolean onMenuItemClick(MenuItem menuItem) {
                if (COUIToolbar.this.mOnMenuItemClickListener != null) {
                    return ((q0) ((nd.b) COUIToolbar.this.mOnMenuItemClickListener).f11912a).f499o.f534a.onMenuItemSelected(0, menuItem);
                }
                return false;
            }
        };
        this.mSearchCollapsingMargins = new int[2];
        this.mShowOverflowMenuRunnable = new Runnable() { // from class: com.coui.appcompat.toolbar.COUIToolbar.2
            @Override // java.lang.Runnable
            public void run() {
                COUIToolbar.this.showOverflowMenu();
            }
        };
        this.mTitleExitOverlayOldRect = new RectF();
        this.mTitleExitOverlayPrepared = false;
        this.mDisplayFrame = null;
        this.mWindowFrame = null;
        this.mHasCustomViewBeforeTitle = false;
        this.mGravity = 8388627;
        this.mIsTitleCenterStyle = false;
        this.mTitlePosition = new int[2];
        this.mTitleTextSize = 0.0f;
        this.mHasSearchViewFlag = false;
        this.mSearchFullWidthFlag = false;
        this.mIsInsideSideNavigationBar = false;
        this.mPopupRuleEnable = true;
        this.mUseResponsivePadding = true;
        this.mDummyView = null;
        this.mUseMaterialEffectAttr = MaterialEffectState.FOLLOW_SYSTEM.getValue();
        this.mIsDrawableMaterialEffect = false;
        this.mCustomNonBlurFallbackColor = 0;
        this.mMaterialType = 0;
        setClipToPadding(false);
        setClipChildren(false);
        if (attributeSet != null) {
            int styleAttribute = attributeSet.getStyleAttribute();
            this.mStyle = styleAttribute;
            if (styleAttribute == 0) {
                this.mStyle = i9;
            }
        } else {
            this.mStyle = 0;
        }
        n3 n3VarF = n3.f(getContext(), attributeSet, com.support.toolbar.R$styleable.COUIToolbar, R$attr.couiToolbarStyle, i10);
        int i12 = com.support.toolbar.R$styleable.COUIToolbar_titleType;
        TypedArray typedArray = n3VarF.f820b;
        if (typedArray.hasValue(i12)) {
            this.mTitleType = typedArray.getInt(i12, 0);
        }
        this.mTitleTextAppearance = typedArray.getResourceId(com.support.toolbar.R$styleable.COUIToolbar_supportTitleTextAppearance, 0);
        this.mSubtitleTextAppearance = typedArray.getResourceId(com.support.toolbar.R$styleable.COUIToolbar_supportSubtitleTextAppearance, 0);
        this.mGravity = typedArray.getInteger(com.support.toolbar.R$styleable.COUIToolbar_android_gravity, this.mGravity);
        this.mButtonGravity = typedArray.getInteger(com.support.toolbar.R$styleable.COUIToolbar_supportButtonGravity, 48);
        this.mTitleMarginStart = typedArray.getDimensionPixelOffset(com.support.toolbar.R$styleable.COUIToolbar_supportTitleMargins, 0);
        this.mIsTiny = typedArray.getBoolean(com.support.toolbar.R$styleable.COUIToolbar_supportIsTiny, false);
        this.mIsInsidePanel = typedArray.getBoolean(com.support.toolbar.R$styleable.COUIToolbar_supportPanelStyle, false);
        int i13 = this.mTitleMarginStart;
        this.mTitleMarginEnd = i13;
        this.mTitleMarginTop = i13;
        this.mTitleMarginBottom = i13;
        int dimensionPixelOffset = typedArray.getDimensionPixelOffset(com.support.toolbar.R$styleable.COUIToolbar_supportTitleMarginStart, getContext().getResources().getDimensionPixelSize(R$dimen.coui_toolbar_support_margin_start));
        if (dimensionPixelOffset >= 0) {
            this.mTitleMarginStart = dimensionPixelOffset;
        }
        int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(com.support.toolbar.R$styleable.COUIToolbar_supportTitleMarginEnd, -1);
        if (dimensionPixelOffset2 >= 0) {
            this.mTitleMarginEnd = dimensionPixelOffset2;
        }
        int dimensionPixelOffset3 = typedArray.getDimensionPixelOffset(com.support.toolbar.R$styleable.COUIToolbar_supportTitleMarginTop, -1);
        if (dimensionPixelOffset3 >= 0) {
            this.mTitleMarginTop = dimensionPixelOffset3;
        }
        int dimensionPixelOffset4 = typedArray.getDimensionPixelOffset(com.support.toolbar.R$styleable.COUIToolbar_supportTitleMarginBottom, -1);
        if (dimensionPixelOffset4 >= 0) {
            this.mTitleMarginBottom = dimensionPixelOffset4;
        }
        this.mTitlePaddingTop = typedArray.getDimensionPixelSize(com.support.toolbar.R$styleable.COUIToolbar_supportTitlePaddingTop, 0);
        this.mTitlePaddingBottom = typedArray.getDimensionPixelSize(com.support.toolbar.R$styleable.COUIToolbar_supportTitlePaddingBottom, 0);
        this.mMaxButtonHeight = typedArray.getDimensionPixelSize(com.support.toolbar.R$styleable.COUIToolbar_supportMaxButtonHeight, -1);
        int dimensionPixelOffset5 = typedArray.getDimensionPixelOffset(com.support.toolbar.R$styleable.COUIToolbar_supportContentInsetStart, Integer.MIN_VALUE);
        int dimensionPixelOffset6 = typedArray.getDimensionPixelOffset(com.support.toolbar.R$styleable.COUIToolbar_supportContentInsetEnd, Integer.MIN_VALUE);
        cOUIRtlSpacingHelper.setAbsolute(typedArray.getDimensionPixelSize(com.support.toolbar.R$styleable.COUIToolbar_supportContentInsetLeft, 0), typedArray.getDimensionPixelSize(com.support.toolbar.R$styleable.COUIToolbar_supportContentInsetRight, 0));
        if (dimensionPixelOffset5 != Integer.MIN_VALUE || dimensionPixelOffset6 != Integer.MIN_VALUE) {
            cOUIRtlSpacingHelper.setRelative(dimensionPixelOffset5, dimensionPixelOffset6);
        }
        this.mCollapseIcon = n3VarF.b(com.support.toolbar.R$styleable.COUIToolbar_supportCollapseIcon);
        this.mCollapseDescription = typedArray.getText(com.support.toolbar.R$styleable.COUIToolbar_supportCollapseContentDescription);
        CharSequence text = typedArray.getText(com.support.toolbar.R$styleable.COUIToolbar_supportTitle);
        if (!TextUtils.isEmpty(text)) {
            setTitle(text);
        }
        CharSequence text2 = typedArray.getText(com.support.toolbar.R$styleable.COUIToolbar_supportSubtitle);
        if (!TextUtils.isEmpty(text2)) {
            setSubtitle(text2);
        }
        this.mPopupContext = getContext();
        setPopupTheme(typedArray.getResourceId(com.support.toolbar.R$styleable.COUIToolbar_supportPopupTheme, 0));
        Drawable drawableB = n3VarF.b(com.support.toolbar.R$styleable.COUIToolbar_supportNavigationIcon);
        if (drawableB != null) {
            setNavigationIcon(drawableB);
        }
        CharSequence text3 = typedArray.getText(com.support.toolbar.R$styleable.COUIToolbar_supportNavigationContentDescription);
        if (!TextUtils.isEmpty(text3)) {
            setNavigationContentDescription(text3);
        }
        this.mMinHeight = typedArray.getDimensionPixelSize(R$styleable.Toolbar_android_minHeight, 0);
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        int i14 = com.support.toolbar.R$styleable.COUIToolbar_minTitleTextSize;
        if (typedArray.hasValue(i14)) {
            this.mTextMinSize = typedArray.getDimensionPixelSize(i14, (int) (displayMetrics.scaledDensity * 16.0f));
        } else {
            this.mTextMinSize = displayMetrics.scaledDensity * 16.0f;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(this.mTitleTextAppearance, new int[]{R.attr.textSize});
        if (typedArrayObtainStyledAttributes != null) {
            this.mTextMaxSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, (int) (displayMetrics.scaledDensity * 24.0f));
            typedArrayObtainStyledAttributes.recycle();
        }
        if (this.mTitleType == 1) {
            this.mTextMaxSize = v2.a.c(this.mTextMaxSize, getResources().getConfiguration().fontScale, 2);
            this.mTextMinSize = v2.a.c(this.mTextMinSize, getResources().getConfiguration().fontScale, 2);
        }
        this.mSegmentButtonMaxWidth = getContext().getResources().getDimensionPixelSize(R$dimen.coui_toolbar_segment_button_max_width);
        this.mSegmentButtonMinWidth = getContext().getResources().getDimensionPixelSize(R$dimen.coui_toolbar_segment_button_min_width);
        this.mSectionGapMediumLarge = getContext().getResources().getDimensionPixelSize(R$dimen.coui_toolbar_section_gap);
        this.mSectionGapSmall = getContext().getResources().getDimensionPixelSize(R$dimen.coui_toolbar_section_gap_small);
        this.mTitleTextMinWidth = getContext().getResources().getDimensionPixelSize(R$dimen.coui_toolbar_title_text_min_width);
        this.mToolbarHeight = getContext().getResources().getDimensionPixelSize(R$dimen.toolbar_min_height);
        this.mSegmentButtonHeight = getContext().getResources().getDimensionPixelSize(R$dimen.segment_button_height);
        this.mToolbarNormalPaddingLeft = getContext().getResources().getDimensionPixelOffset(R$dimen.toolbar_normal_menu_padding_left);
        this.mGapBeforeMenuView = getContext().getResources().getDimensionPixelSize(R$dimen.coui_toolbar_gap_before_menu);
        this.mGapBetweenTextButtonAndMenuView = getContext().getResources().getDimensionPixelSize(R$dimen.coui_actionbar_menuitemview_item_spacing);
        if (this.mIsTiny) {
            this.mToolbarNormalPaddingRight = getContext().getResources().getDimensionPixelOffset(R$dimen.toolbar_normal_menu_padding_tiny_right);
            changeBackViewParams();
        } else {
            this.mToolbarNormalPaddingRight = getContext().getResources().getDimensionPixelOffset(R$dimen.toolbar_normal_menu_padding_right);
        }
        this.mToolbarCenterTitlePaddingLeft = getContext().getResources().getDimensionPixelOffset(R$dimen.toolbar_center_title_padding_left);
        this.mToolbarCenterTitlePaddingRight = getContext().getResources().getDimensionPixelOffset(R$dimen.toolbar_center_title_padding_right);
        this.mToolbarOverFlowPadding = getContext().getResources().getDimensionPixelOffset(R$dimen.toolbar_overflow_menu_padding);
        this.mTitleMinWidth = getContext().getResources().getDimensionPixelOffset(R$dimen.coui_toolbar_title_min_width);
        this.mGapBetweenSearchViewAndMenu = getContext().getResources().getDimensionPixelOffset(R$dimen.coui_toolbar_gap_between_search_and_menu);
        this.mGapBetweenNavigationAndTitle = getContext().getResources().getDimensionPixelOffset(R$dimen.coui_toolbar_gap_between_navigation_and_title);
        int i15 = com.support.toolbar.R$styleable.COUIToolbar_titleCenter;
        if (typedArray.hasValue(i15)) {
            this.mIsTitleCenterStyle = typedArray.getBoolean(i15, false);
        }
        TextView textView = this.mSubtitleTextView;
        if (textView != null && (i11 = this.mSubtitleTextAppearance) != 0) {
            textView.setTextAppearance(context, i11);
        }
        int i16 = com.support.toolbar.R$styleable.COUIToolbar_supportMaterialType;
        if (typedArray.hasValue(i16)) {
            int integer = typedArray.getInteger(i16, 0);
            this.mMaterialType = integer;
            setMaterialEffectType(integer);
        }
        setWillNotDraw(false);
        n3VarF.g();
        b3.d.i(this, 120, 120, 120, 120);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public static class LayoutParams extends t3 {
        static final int CUSTOM = 0;
        static final int EXPANDED = 2;
        static final int SYSTEM = 1;
        boolean mTypeSearch;
        boolean mTypeSegmentButton;
        boolean mTypeTextButton;
        boolean mTypeTitle;
        int mViewType;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.mViewType = 0;
            this.mTypeSearch = false;
            this.mTypeTitle = false;
            this.mTypeSegmentButton = false;
            this.mTypeTextButton = false;
        }

        public void copyMarginsFromCompat(ViewGroup.MarginLayoutParams marginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) this).leftMargin = marginLayoutParams.leftMargin;
            ((ViewGroup.MarginLayoutParams) this).topMargin = marginLayoutParams.topMargin;
            ((ViewGroup.MarginLayoutParams) this).rightMargin = marginLayoutParams.rightMargin;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = marginLayoutParams.bottomMargin;
        }

        public LayoutParams(int i9, int i10) {
            super(i9, i10);
            this.mViewType = 0;
            this.mTypeSearch = false;
            this.mTypeTitle = false;
            this.mTypeSegmentButton = false;
            this.mTypeTextButton = false;
            this.gravity = 8388627;
        }

        public LayoutParams(int i9, int i10, int i11) {
            super(i9, i10);
            this.mViewType = 0;
            this.mTypeSearch = false;
            this.mTypeTitle = false;
            this.mTypeSegmentButton = false;
            this.mTypeTextButton = false;
            this.gravity = i11;
        }

        public LayoutParams(int i9) {
            this(-2, -1, i9);
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((t3) layoutParams);
            this.mViewType = 0;
            this.mTypeSearch = false;
            this.mTypeTitle = false;
            this.mTypeSegmentButton = false;
            this.mTypeTextButton = false;
            this.mViewType = layoutParams.mViewType;
        }

        public LayoutParams(androidx.appcompat.app.a aVar) {
            super(aVar);
            this.mViewType = 0;
            this.mTypeSearch = false;
            this.mTypeTitle = false;
            this.mTypeSegmentButton = false;
            this.mTypeTextButton = false;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.mViewType = 0;
            this.mTypeSearch = false;
            this.mTypeTitle = false;
            this.mTypeSegmentButton = false;
            this.mTypeTextButton = false;
            copyMarginsFromCompat(marginLayoutParams);
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.mViewType = 0;
            this.mTypeSearch = false;
            this.mTypeTitle = false;
            this.mTypeSegmentButton = false;
            this.mTypeTextButton = false;
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup
    public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LayoutParams) {
            return new LayoutParams((LayoutParams) layoutParams);
        }
        if (layoutParams instanceof androidx.appcompat.app.a) {
            return new LayoutParams((androidx.appcompat.app.a) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new LayoutParams(layoutParams);
    }

    public void setSearchView(View view, LayoutParams layoutParams) {
        if (view == null) {
            this.mHasSearchViewFlag = false;
            return;
        }
        this.mHasSearchViewFlag = true;
        LayoutParams layoutParams2 = new LayoutParams(layoutParams);
        layoutParams2.mTypeSearch = true;
        layoutParams2.mViewType = 0;
        addView(view, 0, layoutParams2);
    }

    private void setSegmentButtons(View view, LayoutParams layoutParams) {
        this.mSegmentButton = view;
        LayoutParams layoutParams2 = new LayoutParams(layoutParams);
        layoutParams2.mViewType = 0;
        layoutParams2.mTypeSegmentButton = true;
        layoutParams2.gravity = 1;
        addView(view, 0, layoutParams2);
    }

    private void setTextButton(View view, LayoutParams layoutParams) {
        this.mTextButton = view;
        LayoutParams layoutParams2 = new LayoutParams(layoutParams);
        layoutParams2.mViewType = 0;
        layoutParams2.mTypeTextButton = true;
        layoutParams2.gravity = 8388613;
        if (ToolbarMaterialHelper.isMaterialEffectOsSupported()) {
            ((ViewGroup.MarginLayoutParams) layoutParams2).width = -2;
            ((ViewGroup.MarginLayoutParams) layoutParams2).height = -2;
            if (view instanceof TextView) {
                ((TextView) this.mTextButton).setGravity(17);
            }
            ToolbarMaterialHelper.applyTextButtonSize(view);
            this.mTextButtonEffectDelegate = ToolbarMaterialEffectDelegate.forToolbarButton(view);
            if (this.mUseMaterialEffectAttr != MaterialEffectState.FOLLOW_SYSTEM.getValue()) {
                this.mTextButtonEffectDelegate.setUseMaterialEffectAttr(this.mUseMaterialEffectAttr);
            }
            if (this.mIsDrawableMaterialEffect) {
                this.mTextButtonEffectDelegate.setIsDrawableMaterialEffect(true);
            }
            int i9 = this.mCustomNonBlurFallbackColor;
            if (i9 != 0) {
                this.mTextButtonEffectDelegate.setCustomNonBlurFallbackColor(i9);
            }
            this.mTextButtonEffectDelegate.setMaterialEffectType(this.mMaterialType);
        } else {
            View view2 = this.mTextButton;
            if (view2 instanceof TextView) {
                re.c.h0((TextView) view2);
            }
        }
        addView(view, layoutParams2);
    }
}
