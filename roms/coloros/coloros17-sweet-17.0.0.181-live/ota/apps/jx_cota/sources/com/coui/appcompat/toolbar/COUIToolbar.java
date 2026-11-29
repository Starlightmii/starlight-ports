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
import androidx.appcompat.app.t;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.view.menu.MenuView;
import androidx.appcompat.view.menu.SubMenuBuilder;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.l3;
import androidx.appcompat.widget.r3;
import androidx.appcompat.widget.s3;
import androidx.appcompat.widget.v;
import androidx.appcompat.widget.w3;
import com.coui.appcompat.grid.COUIResponsiveUtils;
import com.support.appcompat.R$drawable;
import com.support.toolbar.R$attr;
import com.support.toolbar.R$dimen;
import com.support.toolbar.R$id;
import com.support.toolbar.R$style;
import i0.o0;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import x4.f0;
import x4.g0;
import x4.n;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"RestrictedApi"})
public class COUIToolbar extends Toolbar implements g0 {
    private static final int DEFAULT_TEXT_MAX = 24;
    private static final int DEFAULT_TEXT_MIN = 16;
    private static final int SHADOW_CLIP_EXPAND_SIZE_PX = 60;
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
    private boolean mIfInBlurWindow;
    boolean mIsInsidePanel;
    private boolean mIsInsideSideNavigationBar;
    private boolean mIsTiny;
    private boolean mIsTitleCenterStyle;
    private ImageView mLogoView;
    private l5.b mMaskRippleDrawable;
    private int mMaxButtonHeight;
    private MenuBuilder.Callback mMenuBuilderCallback;
    private COUIActionMenuView mMenuView;
    private final v mMenuViewItemClickListener;
    private int mMinHeight;
    private ToolbarMaterialEffectDelegate mNavButtonEffectDelegate;
    private ImageButton mNavButtonView;
    private s3 mOnMenuItemClickListener;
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
    private boolean mUseResponsivePadding;
    private Rect mWindowFrame;
    private w3 mWrapper;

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
                toolbarTextTransitionControllerEnsureTextTransitionController.startCrossFade(COUIToolbar.this.getPreparedTitleExitOverlayForAnimation(), COUIToolbar.this.mTitleTextView, new f(1, this));
                return true;
            }
            if (COUIToolbar.this.mTitleTextView != null) {
                COUIToolbar.this.mTitleTextView.setAlpha(0.0f);
            }
            toolbarTextTransitionControllerEnsureTextTransitionController.startCrossFade(null, COUIToolbar.this.mTitleTextView, new f(0, this));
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
            if (COUIToolbar.this.mExpandedActionView instanceof g.c) {
                ((g.c) COUIToolbar.this.mExpandedActionView).onActionViewCollapsed();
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
            if (COUIToolbar.this.mExpandedActionView instanceof g.c) {
                ((g.c) COUIToolbar.this.mExpandedActionView).onActionViewExpanded();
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
                    for (int i7 = 0; i7 < size; i7++) {
                        if (this.mMenu.getItem(i7) == this.mCurrentExpandedItem) {
                            return;
                        }
                    }
                }
                collapseItemActionView(this.mMenu, this.mCurrentExpandedItem);
            }
        }
    }

    public COUIToolbar(Context context) {
        this(context, null);
    }

    public static /* synthetic */ s3 access$000(COUIToolbar cOUIToolbar) {
        cOUIToolbar.getClass();
        return null;
    }

    private void addCustomCenterViews(List<View> list) {
        int childCount = getChildCount();
        WeakHashMap weakHashMap = o0.f6329a;
        int absoluteGravity = Gravity.getAbsoluteGravity(1, getLayoutDirection());
        list.clear();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            if (layoutParams.mViewType == 0 && shouldLayout(childAt) && getChildHorizontalGravity(layoutParams.gravity) == absoluteGravity) {
                list.add(childAt);
            }
        }
    }

    private void addCustomViewsWithGravity(List<View> list, int i7) {
        WeakHashMap weakHashMap = o0.f6329a;
        boolean z10 = getLayoutDirection() == 1;
        int childCount = getChildCount();
        int absoluteGravity = Gravity.getAbsoluteGravity(i7, getLayoutDirection());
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

    public static void attachTitleOverlayForCrossFade(ViewGroup viewGroup, TextView textView, RectF rectF, int i7) {
        WeakHashMap weakHashMap = o0.f6329a;
        textView.setLayoutDirection(viewGroup.getLayoutDirection());
        int iMax = Math.max(Math.round(rectF.width()), 1);
        int iMax2 = Math.max(Math.round(rectF.height()), 1);
        textView.measure(View.MeasureSpec.makeMeasureSpec(iMax, 1073741824), View.MeasureSpec.makeMeasureSpec(iMax2, 1073741824));
        textView.layout(0, 0, iMax, iMax2);
        textView.setX(rectF.left);
        textView.setY(rectF.top);
        textView.setAlpha(1.0f);
        textView.setVisibility(i7);
        viewGroup.getOverlay().remove(textView);
        viewGroup.getOverlay().add(textView);
    }

    private EditModeTitleExitStarter buildEditModeTitleExitStarter(boolean z10) {
        if (z10 && this.mTitleExitOverlayPrepared) {
            return new EditModeTitleExitStarter() { // from class: com.coui.appcompat.toolbar.b
                @Override // com.coui.appcompat.toolbar.COUIToolbar.EditModeTitleExitStarter
                public final void startTitleExit(Runnable runnable) {
                    this.f4045a.lambda$buildEditModeTitleExitStarter$2(runnable);
                }
            };
        }
        return null;
    }

    private Runnable buildRegisterTitleCrossFadePreDrawRunnable(final boolean z10, final CharSequence charSequence, final boolean z11) {
        return new Runnable() { // from class: com.coui.appcompat.toolbar.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f4049a.lambda$buildRegisterTitleCrossFadePreDrawRunnable$3(z10, charSequence, z11);
            }
        };
    }

    private void calculateTitlePosition(int[] iArr) {
        int measuredWidth;
        int measuredWidth2;
        WeakHashMap weakHashMap = o0.f6329a;
        boolean z10 = getLayoutDirection() == 1;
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
            for (int i7 = 1; i7 < this.mMenuView.getChildCount(); i7++) {
                measuredWidth2 += this.mMenuView.getChildAt(i7).getMeasuredWidth() + dimensionPixelSize;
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
        if (this.mIsInsidePanel || q5.a.d(this.mTitleTextView, getMeasuredWidth(), dimensionPixelSize2 * 2) > 1) {
            return;
        }
        iArr[0] = dimensionPixelSize2;
        iArr[1] = getMeasuredWidth() - dimensionPixelSize2;
    }

    private void calculateToolbarPadding(MenuBuilder menuBuilder, int i7, boolean z10) {
        boolean z11 = true;
        boolean z12 = this.mHasCustomViewBeforeTitle || shouldLayout(this.mNavButtonView);
        if (!hasMenuItem(menuBuilder) && !z10) {
            z11 = false;
        }
        boolean zIsMaterialEffectOsSupported = ToolbarMaterialHelper.isMaterialEffectOsSupported();
        if (COUIResponsiveUtils.isSmallScreen(getContext(), View.MeasureSpec.getSize(i7))) {
            if (zIsMaterialEffectOsSupported) {
                this.mToolbarNormalPaddingLeft = getContext().getResources().getDimensionPixelOffset(R$dimen.toolbar_normal_padding_left_compat);
                this.mToolbarNormalPaddingRight = getContext().getResources().getDimensionPixelOffset(R$dimen.toolbar_normal_padding_right_compat);
            } else {
                this.mToolbarNormalPaddingLeft = getContext().getResources().getDimensionPixelOffset(z12 ? R$dimen.toolbar_normal_menu_padding_left_compat : R$dimen.toolbar_normal_padding_left_compat);
                this.mToolbarNormalPaddingRight = z11 ? getContext().getResources().getDimensionPixelOffset(R$dimen.toolbar_normal_menu_padding_right_compat) : getContext().getResources().getDimensionPixelOffset(R$dimen.toolbar_normal_padding_right_compat);
            }
            this.mToolbarCenterTitlePaddingLeft = getContext().getResources().getDimensionPixelOffset(R$dimen.toolbar_center_menu_padding_horizontal_compat);
        } else if (COUIResponsiveUtils.isMediumScreen(getContext(), View.MeasureSpec.getSize(i7), v5.f.h(getContext()))) {
            if (zIsMaterialEffectOsSupported) {
                this.mToolbarNormalPaddingLeft = getContext().getResources().getDimensionPixelOffset(R$dimen.toolbar_normal_padding_left_medium);
                this.mToolbarNormalPaddingRight = getContext().getResources().getDimensionPixelOffset(R$dimen.toolbar_normal_padding_right_medium);
            } else {
                this.mToolbarNormalPaddingLeft = getContext().getResources().getDimensionPixelOffset(z12 ? R$dimen.toolbar_normal_menu_padding_left_medium : R$dimen.toolbar_normal_padding_left_medium);
                this.mToolbarNormalPaddingRight = z11 ? getContext().getResources().getDimensionPixelOffset(R$dimen.toolbar_normal_menu_padding_right_medium) : getContext().getResources().getDimensionPixelOffset(R$dimen.toolbar_normal_padding_right_medium);
            }
            this.mToolbarCenterTitlePaddingLeft = getContext().getResources().getDimensionPixelOffset(R$dimen.toolbar_center_menu_padding_horizontal_medium);
        } else if (COUIResponsiveUtils.isLargeScreen(getContext(), View.MeasureSpec.getSize(i7), v5.f.h(getContext()))) {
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

    private void changeToolbarPadding(MenuBuilder menuBuilder, ImageButton imageButton, boolean z10, int i7, boolean z11) {
        int i10;
        if (menuBuilder == null && imageButton == null && !z11) {
            return;
        }
        calculateToolbarPadding(menuBuilder, i7, z11);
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

    private List<View> collectToolbarActionViewsForEditTransition() {
        ArrayList arrayList = new ArrayList();
        if (shouldLayout(this.mNavButtonView)) {
            arrayList.add(this.mNavButtonView);
        }
        arrayList.addAll(resolveVisibleMenuItemViews());
        return arrayList;
    }

    private void configNavigationButtonBackground() {
        l5.b bVar = new l5.b(getContext());
        this.mMaskRippleDrawable = bVar;
        bVar.i(l5.b.h(getContext(), 0));
        this.mNavButtonView.setBackground(this.mMaskRippleDrawable);
        this.mNavButtonView.setForceDarkAllowed(false);
    }

    private Runnable createStructureSwitchOnceRunnable(Runnable runnable) {
        return new c(new boolean[]{false}, runnable, 0);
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
            cOUIActionMenuView.setIfInBlurWindow(this.mIfInBlurWindow);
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
            LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            layoutParamsGenerateDefaultLayoutParams.gravity = (this.mButtonGravity & 112) | 8388611;
            this.mNavButtonView.setLayoutParams(layoutParamsGenerateDefaultLayoutParams);
            if (ToolbarMaterialHelper.isMaterialEffectOsSupported()) {
                ToolbarMaterialHelper.applyIconButtonSize(this.mNavButtonView);
                this.mNavButtonEffectDelegate = ToolbarMaterialEffectDelegate.forToolbarButton(this.mNavButtonView);
                if (!x1.d.v(getContext())) {
                    this.mNavButtonEffectDelegate.setBlurOn(!this.mIfInBlurWindow);
                    if (this.mIfInBlurWindow) {
                        this.mNavButtonView.setBackgroundColor(-1);
                    } else {
                        this.mNavButtonView.setBackgroundColor(0);
                    }
                }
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
            int i7 = this.mTitleTextAppearance;
            if (i7 != 0) {
                setTitleTextAppearance(context, i7);
            }
            int i10 = this.mTitleTextColor;
            if (i10 != 0) {
                this.mTitleTextView.setTextColor(i10);
            }
            this.mTitleTextView.setTextAlignment(this.mIsTitleCenterStyle ? 4 : 5);
            if (this.mTitleType == 1) {
                this.mTitleTextView.setTextSize(0, q5.a.c(this.mTitleTextView.getTextSize(), getContext().getResources().getConfiguration().fontScale, 2));
            }
        }
    }

    private int getChildHorizontalGravity(int i7) {
        WeakHashMap weakHashMap = o0.f6329a;
        int layoutDirection = getLayoutDirection();
        int absoluteGravity = Gravity.getAbsoluteGravity(i7, layoutDirection) & 7;
        if (absoluteGravity == 1 || absoluteGravity == 3 || absoluteGravity == 5) {
            return absoluteGravity;
        }
        return layoutDirection == 1 ? 5 : 3;
    }

    private int getChildTop(View view, int i7) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i10 = i7 > 0 ? (measuredHeight - i7) / 2 : 0;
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

    private int getChildVerticalGravity(int i7) {
        int i10 = i7 & 112;
        return (i10 == 16 || i10 == 48 || i10 == 80) ? i10 : this.mGravity & 112;
    }

    private int getHorizontalMargins(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginEnd() + marginLayoutParams.getMarginStart();
    }

    private int getMinimumHeightCompat() {
        WeakHashMap weakHashMap = o0.f6329a;
        return getMinimumHeight();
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
        int i7 = iArr[0];
        int i10 = iArr[1];
        int size = list.size();
        int i11 = 0;
        int measuredWidth = 0;
        while (i11 < size) {
            View view = list.get(i11);
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            int i12 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin - i7;
            int i13 = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin - i10;
            int iMax = Math.max(0, i12);
            int iMax2 = Math.max(0, i13);
            int iMax3 = Math.max(0, -i12);
            int iMax4 = Math.max(0, -i13);
            measuredWidth += view.getMeasuredWidth() + iMax + iMax2;
            i11++;
            i10 = iMax4;
            i7 = iMax3;
        }
        return measuredWidth;
    }

    private boolean hasMenuItem(MenuBuilder menuBuilder) {
        if (menuBuilder != null) {
            return (menuBuilder.getNonActionItems().isEmpty() && menuBuilder.getActionItems().isEmpty()) ? false : true;
        }
        return false;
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
            ensureTextTransitionController().startCrossFade(preparedTitleExitOverlayForAnimation, null, new a(this, runnable, 1));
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
        int i7 = iArr[0] - 1;
        iArr[0] = i7;
        if (i7 == 0) {
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$scheduleEditModeButtonGroupSequence$6(Runnable runnable, Runnable runnable2, EditModeTitleExitStarter editModeTitleExitStarter, ToolbarGroupTransitionController toolbarGroupTransitionController) {
        List<View> listCollectToolbarActionViewsForEditTransition = collectToolbarActionViewsForEditTransition();
        androidx.emoji2.text.j jVar = new androidx.emoji2.text.j(this, runnable, runnable2, 1);
        int i7 = !listCollectToolbarActionViewsForEditTransition.isEmpty() ? 1 : 0;
        if (editModeTitleExitStarter != null) {
            i7++;
        }
        if (i7 == 0) {
            jVar.run();
            return;
        }
        t tVar = new t(2, new int[]{i7}, jVar);
        if (!listCollectToolbarActionViewsForEditTransition.isEmpty()) {
            toolbarGroupTransitionController.startTransition(listCollectToolbarActionViewsForEditTransition, false, tVar);
        }
        if (editModeTitleExitStarter != null) {
            editModeTitleExitStarter.startTitleExit(tVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$schedulePhaseInIncomingMenuTransition$8() {
        ensureGroupTransitionController().startTransition(collectToolbarActionViewsForEditTransition(), true, null);
    }

    private int layoutChildLeft(View view, int i7, int i10, int[] iArr, int i11) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int i12 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin - iArr[0];
        int iMax = Math.max(0, i12) + i7;
        iArr[0] = Math.max(0, -i12);
        int childTop = getChildTop(view, i11);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, childTop, Math.min(i10, iMax + measuredWidth), view.getMeasuredHeight() + childTop);
        return measuredWidth + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + iMax;
    }

    private int layoutChildRight(View view, int i7, int i10, int[] iArr, int i11) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int i12 = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin - iArr[1];
        int iMax = i10 - Math.max(0, i12);
        iArr[1] = Math.max(0, -i12);
        int childTop = getChildTop(view, i11);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(Math.max(i7, iMax - measuredWidth), childTop, iMax, view.getMeasuredHeight() + childTop);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin);
    }

    private int measureChildCollapseMargins(View view, int i7, int i10, int i11, int i12, int[] iArr) {
        return measureChildCollapseMargins(view, i7, i10, Integer.MAX_VALUE, i11, i12, iArr);
    }

    private void measureChildConstrained(View view, int i7, int i10, int i11, int i12, int i13) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i7, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i10, marginLayoutParams.width);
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

    private void measureChildMaxWidthConstrained(View view, int i7, int i10, int i11, int i12, int i13) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i7, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i10, marginLayoutParams.width);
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

    private void refreshWidthLimits(int i7) {
        if (COUIResponsiveUtils.isSmallScreen(getContext(), i7)) {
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
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = this.mMenuView.getChildAt(i7);
                if (childAt != null && childAt.getVisibility() == 0) {
                    arrayList.add(childAt);
                }
            }
        }
        return arrayList;
    }

    private void scheduleEditModeButtonGroupSequence(final Runnable runnable, final EditModeTitleExitStarter editModeTitleExitStarter, final Runnable runnable2) {
        final ToolbarGroupTransitionController toolbarGroupTransitionControllerEnsureGroupTransitionController = ensureGroupTransitionController();
        Runnable runnable3 = new Runnable() { // from class: com.coui.appcompat.toolbar.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f4052a.lambda$scheduleEditModeButtonGroupSequence$6(runnable, runnable2, editModeTitleExitStarter, toolbarGroupTransitionControllerEnsureGroupTransitionController);
            }
        };
        if (isAttachedToWindow()) {
            runnable3.run();
        } else {
            post(runnable3);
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
        scheduleGroupTransitionPreDraw(new f(2, this));
    }

    private void schedulePhaseInIncomingMenuTransitionAfterStructure(Runnable runnable) {
        if (isAttachedToWindow()) {
            lambda$schedulePhaseInIncomingMenuTransitionAfterStructure$7(runnable);
        } else {
            post(new a(this, runnable, 0));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setChildVisibilityForExpandedActionView(boolean z10) {
        int childCount = getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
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
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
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
        scheduleEditModeButtonGroupSequence(runnable, editModeTitleExitStarter, runnable2);
    }

    @Override // x4.g0
    public int getBarrierDirection() {
        if (this.mWindowFrame == null) {
            this.mWindowFrame = new Rect();
        }
        getRootView().getGlobalVisibleRect(this.mWindowFrame);
        return this.mWindowFrame.height() <= getContext().getResources().getDimensionPixelSize(com.support.poplist.R$dimen.coui_popup_list_window_min_window_height_to_apply_vertical_barrier) ? -1 : 1;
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

    @Override // x4.g0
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

    @Override // x4.g0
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

    @Override // androidx.appcompat.widget.Toolbar
    public Drawable getOverflowIcon() {
        ensureMenu();
        return this.mMenuView.getOverflowIcon();
    }

    @Override // x4.g0
    public boolean getPopupMenuRuleEnabled() {
        return this.mPopupRuleEnable;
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

    @Override // androidx.appcompat.widget.Toolbar
    public CharSequence getTitle() {
        return this.mTitleText;
    }

    public View getTitleView() {
        return this.mTitleTextView;
    }

    @Override // x4.g0
    public int getType() {
        return 2;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void inflateMenu(int i7) {
        super.inflateMenu(i7);
        this.mResId = i7;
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

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i7, int i10, int i11, int i12) {
        int iLayoutChildRight;
        int[] iArr;
        int i13;
        int iLayoutChildRight2;
        int[] iArr2;
        int i14;
        int iLayoutChildLeft;
        int[] iArr3;
        int i15;
        int iMax;
        int measuredHeight;
        int paddingTop;
        int i16;
        int i17;
        int iMax2;
        int i18;
        int i19;
        int i20;
        int[] iArr4;
        int i21;
        int i22;
        int[] iArr5;
        int i23;
        int i24;
        int i25 = 1;
        WeakHashMap weakHashMap = o0.f6329a;
        boolean z11 = getLayoutDirection() == 1;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int iLayoutChildLeft2 = width - paddingRight;
        int[] iArr6 = this.mTempMargins;
        iArr6[0] = 0;
        iArr6[1] = 0;
        int minimumHeightCompat = getMinimumHeightCompat();
        if (shouldLayout(this.mNavButtonView)) {
            if (z11) {
                iLayoutChildLeft2 = layoutChildRight(this.mNavButtonView, paddingLeft, iLayoutChildLeft2, iArr6, minimumHeightCompat);
            } else {
                paddingLeft = layoutChildLeft(this.mNavButtonView, paddingLeft, iLayoutChildLeft2, iArr6, minimumHeightCompat);
            }
        }
        if (shouldLayout(this.mCollapseButtonView)) {
            if (z11) {
                iLayoutChildLeft2 = layoutChildRight(this.mCollapseButtonView, paddingLeft, iLayoutChildLeft2, iArr6, minimumHeightCompat);
            } else {
                paddingLeft = layoutChildLeft(this.mCollapseButtonView, paddingLeft, iLayoutChildLeft2, iArr6, minimumHeightCompat);
            }
        }
        if (shouldLayout(this.mTextButton)) {
            if (z11) {
                paddingLeft = layoutChildLeft(this.mTextButton, paddingLeft, iLayoutChildLeft2, iArr6, minimumHeightCompat);
                if (shouldLayout(this.mMenuView)) {
                    paddingLeft += this.mGapBetweenTextButtonAndMenuView;
                }
            } else {
                iLayoutChildLeft2 = layoutChildRight(this.mTextButton, paddingLeft, iLayoutChildLeft2, iArr6, minimumHeightCompat);
                if (shouldLayout(this.mMenuView)) {
                    iLayoutChildLeft2 -= this.mGapBetweenTextButtonAndMenuView;
                }
            }
        }
        boolean zIsSmallScreen = COUIResponsiveUtils.isSmallScreen(getContext(), getMeasuredWidth());
        if (shouldLayout(this.mMenuView)) {
            if (z11) {
                paddingLeft = layoutChildLeft(this.mMenuView, paddingLeft, iLayoutChildLeft2, iArr6, minimumHeightCompat);
                if (!zIsSmallScreen) {
                    paddingLeft += this.mGapBeforeMenuView;
                }
            } else {
                iLayoutChildLeft2 = layoutChildRight(this.mMenuView, paddingLeft, iLayoutChildLeft2, iArr6, minimumHeightCompat);
                if (!zIsSmallScreen) {
                    iLayoutChildLeft2 -= this.mGapBeforeMenuView;
                }
            }
        }
        int iLayoutChildLeft3 = paddingLeft;
        if (shouldLayout(this.mSegmentButton) && !this.mIsTitleCenterStyle) {
            int measuredWidth = this.mSegmentButton.getMeasuredWidth();
            int i26 = (width / 2) - (measuredWidth / 2);
            int i27 = measuredWidth + i26;
            if (i26 < iLayoutChildLeft3) {
                i26 = iLayoutChildLeft3;
            } else if (i27 > iLayoutChildLeft2) {
                i26 -= i27 - iLayoutChildLeft2;
            }
            LayoutParams layoutParams = (LayoutParams) this.mSegmentButton.getLayoutParams();
            if (z11) {
                iLayoutChildLeft3 = layoutChildLeft(this.mSegmentButton, i26, iLayoutChildLeft2, iArr6, minimumHeightCompat);
            } else {
                iLayoutChildLeft2 = layoutChildLeft(this.mSegmentButton, i26, iLayoutChildLeft2, iArr6, minimumHeightCompat) - (this.mSegmentButton.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin);
            }
        }
        if (shouldLayout(this.mTitleTextView)) {
            addCustomViewsWithGravity(this.mTempViews, 1);
            int viewListMeasuredWidth = getViewListMeasuredWidth(this.mTempViews, iArr6);
            int iLayoutChildLeft4 = (width / 2) - (viewListMeasuredWidth / 2);
            int i28 = viewListMeasuredWidth + iLayoutChildLeft4;
            if (iLayoutChildLeft4 < iLayoutChildLeft3) {
                iLayoutChildLeft4 = iLayoutChildLeft3;
            } else if (i28 > iLayoutChildLeft2) {
                iLayoutChildLeft4 -= i28 - iLayoutChildLeft2;
            }
            int size = this.mTempViews.size();
            int i29 = 0;
            while (i29 < size) {
                int i30 = i25;
                ViewGroup.LayoutParams layoutParams2 = this.mTempViews.get(i29).getLayoutParams();
                if (layoutParams2 == null || !(layoutParams2 instanceof LayoutParams) || !((LayoutParams) layoutParams2).mTypeSegmentButton) {
                    iLayoutChildLeft4 = layoutChildLeft(this.mTempViews.get(i29), iLayoutChildLeft4, iLayoutChildLeft2, iArr6, minimumHeightCompat);
                }
                i29++;
                i25 = i30;
            }
        }
        int i31 = i25;
        iArr6[0] = Math.max(0, getContentInsetLeft() - iLayoutChildLeft3);
        iArr6[i31] = Math.max(0, getContentInsetRight() - (iLayoutChildLeft2 - iLayoutChildLeft2));
        int iMax3 = Math.max(iLayoutChildLeft3, getContentInsetLeft());
        int iMin = Math.min(iLayoutChildLeft2, width - getContentInsetRight());
        if (shouldLayout(this.mExpandedActionView)) {
            if (z11) {
                iMin = layoutChildRight(this.mExpandedActionView, iMax3, iMin, iArr6, minimumHeightCompat);
            } else {
                iMax3 = layoutChildLeft(this.mExpandedActionView, iMax3, iMin, iArr6, minimumHeightCompat);
            }
        }
        if (!shouldLayout(this.mLogoView)) {
            iLayoutChildRight = iMin;
        } else if (z11) {
            iLayoutChildRight = layoutChildRight(this.mLogoView, iMax3, iMin, iArr6, minimumHeightCompat);
        } else {
            iMax3 = layoutChildLeft(this.mLogoView, iMax3, iMin, iArr6, minimumHeightCompat);
            iLayoutChildRight = iMin;
        }
        addCustomViewsWithGravity(this.mTempViews, 3);
        int size2 = this.mTempViews.size();
        if (this.mHasSearchViewFlag) {
            iLayoutChildLeft = iMax3;
            int i32 = 0;
            while (i32 < size2) {
                ViewGroup.LayoutParams layoutParams3 = this.mTempViews.get(i32).getLayoutParams();
                if (isDummyView(this.mTempViews.get(i32), (LayoutParams) layoutParams3)) {
                    iArr5 = iArr6;
                    i23 = minimumHeightCompat;
                    i24 = iLayoutChildRight;
                } else if (layoutParams3 != null && (layoutParams3 instanceof LayoutParams) && ((LayoutParams) layoutParams3).mTypeSearch) {
                    layoutChildLeft(this.mTempViews.get(i32), 0, width, this.mSearchCollapsingMargins, 0);
                    iArr5 = iArr6;
                    i23 = minimumHeightCompat;
                    i24 = iLayoutChildRight;
                } else {
                    iArr5 = iArr6;
                    i23 = minimumHeightCompat;
                    i24 = iLayoutChildRight;
                    iLayoutChildLeft = layoutChildLeft(this.mTempViews.get(i32), iLayoutChildLeft, i24, iArr5, i23);
                }
                i32++;
                iLayoutChildRight = i24;
                iArr6 = iArr5;
                minimumHeightCompat = i23;
            }
            iLayoutChildRight2 = iLayoutChildRight;
            i14 = minimumHeightCompat;
            iArr2 = iArr6;
        } else {
            iLayoutChildRight2 = iLayoutChildRight;
            int i33 = 0;
            while (i33 < size2) {
                View view = this.mTempViews.get(i33);
                LayoutParams layoutParams4 = (LayoutParams) view.getLayoutParams();
                if (layoutParams4.mTypeTextButton || isDummyView(view, layoutParams4)) {
                    iArr = iArr6;
                    i13 = minimumHeightCompat;
                    iArr = iArr6;
                    i13 = minimumHeightCompat;
                } else {
                    iArr = iArr6;
                    i13 = minimumHeightCompat;
                    iMax3 = layoutChildLeft(view, iMax3, iLayoutChildRight2, iArr, i13);
                }
                i33++;
                iArr = iArr;
                i13 = i13;
            }
            iArr = iArr6;
            i13 = minimumHeightCompat;
            iArr2 = iArr;
            i14 = i13;
            iLayoutChildLeft = iMax3;
        }
        addCustomViewsWithGravity(this.mTempViews, 5);
        int size3 = this.mTempViews.size();
        if (this.mHasSearchViewFlag) {
            int iLayoutChildRight3 = iLayoutChildRight2;
            int i34 = 0;
            while (i34 < size3) {
                ViewGroup.LayoutParams layoutParams5 = this.mTempViews.get(i34).getLayoutParams();
                if (isDummyView(this.mTempViews.get(i34), (LayoutParams) layoutParams5)) {
                    iArr4 = iArr2;
                    i21 = i14;
                    i22 = iLayoutChildLeft;
                } else if (layoutParams5 != null && (layoutParams5 instanceof LayoutParams) && ((LayoutParams) layoutParams5).mTypeSearch) {
                    layoutChildRight(this.mTempViews.get(i34), 0, width, this.mSearchCollapsingMargins, 0);
                    iArr4 = iArr2;
                    i21 = i14;
                    i22 = iLayoutChildLeft;
                } else {
                    iArr4 = iArr2;
                    i21 = i14;
                    i22 = iLayoutChildLeft;
                    iLayoutChildRight3 = layoutChildRight(this.mTempViews.get(i34), i22, iLayoutChildRight3, iArr4, i21);
                }
                i34++;
                iLayoutChildLeft = i22;
                iArr2 = iArr4;
                i14 = i21;
            }
            iLayoutChildRight2 = iLayoutChildRight3;
            iArr3 = iArr2;
            i15 = i14;
            iMax = iLayoutChildLeft;
        } else {
            iArr3 = iArr2;
            i15 = i14;
            int i35 = iLayoutChildLeft;
            if (z11) {
                for (int i36 = size3 - 1; i36 >= 0; i36--) {
                    View view2 = this.mTempViews.get(i36);
                    LayoutParams layoutParams6 = (LayoutParams) view2.getLayoutParams();
                    if (!layoutParams6.mTypeTextButton && !isDummyView(view2, layoutParams6)) {
                        iLayoutChildRight2 = layoutChildRight(view2, i35, iLayoutChildRight2, iArr3, i15);
                    }
                }
            } else {
                int i37 = 0;
                while (i37 < size3) {
                    View view3 = this.mTempViews.get(i37);
                    LayoutParams layoutParams7 = (LayoutParams) view3.getLayoutParams();
                    if (!layoutParams7.mTypeTextButton && !isDummyView(view3, layoutParams7)) {
                        iLayoutChildRight2 = layoutChildRight(view3, i35, iLayoutChildRight2, iArr3, i15);
                    }
                    i37++;
                    i35 = i35;
                }
            }
            iMax = i35;
        }
        if (!shouldLayout(this.mTitleTextView)) {
            addCustomViewsWithGravity(this.mTempViews, i31);
            int viewListMeasuredWidth2 = getViewListMeasuredWidth(this.mTempViews, iArr3);
            int i38 = (width / 2) - (viewListMeasuredWidth2 / 2);
            int i39 = viewListMeasuredWidth2 + i38;
            int i40 = this.mSectionGap;
            if (i38 < iMax + i40) {
                i38 = iMax + i40;
            } else if (i39 > iLayoutChildRight2 - i40) {
                i38 -= i39 - (iLayoutChildRight2 - i40);
            }
            int size4 = this.mTempViews.size();
            int iLayoutChildLeft5 = i38;
            for (int i41 = 0; i41 < size4; i41++) {
                ViewGroup.LayoutParams layoutParams8 = this.mTempViews.get(i41).getLayoutParams();
                if (layoutParams8 == null || !(layoutParams8 instanceof LayoutParams) || !((LayoutParams) layoutParams8).mTypeSegmentButton) {
                    iLayoutChildLeft5 = layoutChildLeft(this.mTempViews.get(i41), iLayoutChildLeft5, iLayoutChildRight2, iArr3, i15);
                }
            }
        }
        this.mTempViews.clear();
        boolean zShouldLayout = shouldLayout(this.mTitleTextView);
        boolean zShouldLayout2 = shouldLayout(this.mSubtitleTextView);
        if (zShouldLayout) {
            LayoutParams layoutParams9 = (LayoutParams) this.mTitleTextView.getLayoutParams();
            measuredHeight = ((ViewGroup.MarginLayoutParams) layoutParams9).bottomMargin + this.mTitleTextView.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams9).topMargin;
        } else {
            measuredHeight = 0;
        }
        if (zShouldLayout2) {
            LayoutParams layoutParams10 = (LayoutParams) this.mSubtitleTextView.getLayoutParams();
            measuredHeight += this.mSubtitleTextView.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams10).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams10).bottomMargin;
        }
        if (zShouldLayout || zShouldLayout2) {
            TextView textView = zShouldLayout ? this.mTitleTextView : this.mSubtitleTextView;
            TextView textView2 = zShouldLayout2 ? this.mSubtitleTextView : this.mTitleTextView;
            LayoutParams layoutParams11 = (LayoutParams) textView.getLayoutParams();
            LayoutParams layoutParams12 = (LayoutParams) textView2.getLayoutParams();
            boolean z12 = (zShouldLayout && this.mTitleTextView.getMeasuredWidth() > 0) || (zShouldLayout2 && this.mSubtitleTextView.getMeasuredWidth() > 0);
            int i42 = this.mGravity & 112;
            if (i42 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) layoutParams11).topMargin + this.mTitleMarginTop;
            } else if (i42 != 80) {
                int iMax4 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                int i43 = ((ViewGroup.MarginLayoutParams) layoutParams11).topMargin;
                int i44 = this.mTitleMarginTop;
                if (iMax4 < i43 + i44) {
                    iMax4 = i43 + i44;
                } else {
                    int i45 = (((height - paddingBottom) - measuredHeight) - iMax4) - paddingTop2;
                    int i46 = ((ViewGroup.MarginLayoutParams) layoutParams11).bottomMargin;
                    int i47 = this.mTitleMarginBottom;
                    if (i45 < i46 + i47) {
                        iMax4 = Math.max(0, iMax4 - ((((ViewGroup.MarginLayoutParams) layoutParams12).bottomMargin + i47) - i45));
                    }
                }
                paddingTop = paddingTop2 + iMax4;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) layoutParams12).bottomMargin) - this.mTitleMarginBottom) - measuredHeight;
            }
            if (this.mIsTitleCenterStyle) {
                int iMax5 = Math.max(zShouldLayout ? this.mTitleTextView.getMeasuredWidth() : 0, zShouldLayout2 != 0 ? this.mSubtitleTextView.getMeasuredWidth() : 0);
                int width2 = getWidth() - (Math.max(this.mTitlePosition[0], getWidth() - this.mTitlePosition[1]) * 2);
                int[] iArr7 = this.mTitlePosition;
                int i48 = iArr7[1] - iArr7[0];
                if (zShouldLayout) {
                    LayoutParams layoutParams13 = (LayoutParams) this.mTitleTextView.getLayoutParams();
                    int measuredWidth2 = this.mTitleTextView.getMeasuredWidth();
                    int width3 = (getWidth() - measuredWidth2) / 2;
                    int i49 = width3 + measuredWidth2;
                    int measuredHeight2 = this.mTitleTextView.getMeasuredHeight() + paddingTop;
                    if (width2 < iMax5) {
                        if (measuredWidth2 >= i48) {
                            int[] iArr8 = this.mTitlePosition;
                            width3 = iArr8[0];
                            i49 = iArr8[1];
                        } else {
                            width3 = this.mTitlePosition[0] + ((i48 - measuredWidth2) / 2);
                            i49 = width3 + measuredWidth2;
                        }
                    }
                    this.mTitleTextView.layout(width3, paddingTop, i49, measuredHeight2);
                    paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) layoutParams13).bottomMargin;
                }
                if (zShouldLayout2) {
                    int i50 = paddingTop + ((ViewGroup.MarginLayoutParams) ((LayoutParams) this.mSubtitleTextView.getLayoutParams())).topMargin;
                    int measuredWidth3 = this.mSubtitleTextView.getMeasuredWidth();
                    int width4 = (getWidth() - measuredWidth3) / 2;
                    int i51 = width4 + measuredWidth3;
                    int measuredHeight3 = this.mSubtitleTextView.getMeasuredHeight() + i50;
                    if (width2 < iMax5) {
                        if (measuredWidth3 >= i48) {
                            int[] iArr9 = this.mTitlePosition;
                            width4 = iArr9[0];
                            i51 = iArr9[1];
                        } else {
                            width4 = this.mTitlePosition[0] + ((i48 - measuredWidth3) / 2);
                            i51 = width4 + measuredWidth3;
                        }
                    }
                    this.mSubtitleTextView.layout(width4, i50, i51, measuredHeight3);
                }
            } else if (z11) {
                int i52 = ((z12 ? this.mTitleMarginStart : 0) - iArr3[1]) + ((this.mHasCustomViewBeforeTitle || shouldLayout(this.mNavButtonView)) ? this.mGapBetweenNavigationAndTitle : 0);
                if (this.mIsTiny) {
                    i18 = 0;
                } else {
                    i18 = 0;
                    iLayoutChildRight2 -= Math.max(0, i52);
                }
                iArr3[1] = Math.max(i18, -i52);
                if (zShouldLayout) {
                    LayoutParams layoutParams14 = (LayoutParams) this.mTitleTextView.getLayoutParams();
                    int iMax6 = Math.max(iMax, iLayoutChildRight2 - this.mTitleTextView.getMeasuredWidth());
                    int measuredHeight4 = this.mTitleTextView.getMeasuredHeight() + paddingTop;
                    this.mTitleTextView.layout(iMax6, paddingTop, iLayoutChildRight2, measuredHeight4);
                    i19 = iMax6 - this.mTitleMarginEnd;
                    paddingTop = measuredHeight4 + ((ViewGroup.MarginLayoutParams) layoutParams14).bottomMargin;
                } else {
                    i19 = iLayoutChildRight2;
                }
                if (zShouldLayout2 != 0) {
                    int i53 = paddingTop + ((ViewGroup.MarginLayoutParams) ((LayoutParams) this.mSubtitleTextView.getLayoutParams())).topMargin;
                    this.mSubtitleTextView.layout(iLayoutChildRight2 - this.mSubtitleTextView.getMeasuredWidth(), i53, iLayoutChildRight2, this.mSubtitleTextView.getMeasuredHeight() + i53);
                    i20 = iLayoutChildRight2 - this.mTitleMarginEnd;
                } else {
                    i20 = iLayoutChildRight2;
                }
                if (z12) {
                    iLayoutChildRight2 = Math.min(i19, i20);
                }
            } else {
                int i54 = ((z12 ? this.mTitleMarginStart : 0) - iArr3[0]) + ((this.mHasCustomViewBeforeTitle || shouldLayout(this.mNavButtonView)) ? this.mGapBetweenNavigationAndTitle : 0);
                if (!this.mIsTiny) {
                    iMax = Math.max(0, i54) + iMax;
                }
                iArr3[0] = Math.max(0, -i54);
                if (zShouldLayout) {
                    LayoutParams layoutParams15 = (LayoutParams) this.mTitleTextView.getLayoutParams();
                    int iMin2 = Math.min(this.mTitleTextView.getMeasuredWidth() + iMax, iLayoutChildRight2);
                    int measuredHeight5 = this.mTitleTextView.getMeasuredHeight() + paddingTop;
                    this.mTitleTextView.layout(iMax, paddingTop, iMin2, measuredHeight5);
                    i16 = iMin2 + this.mTitleMarginEnd;
                    paddingTop = measuredHeight5 + ((ViewGroup.MarginLayoutParams) layoutParams15).bottomMargin;
                } else {
                    i16 = iMax;
                }
                if (zShouldLayout2 != 0) {
                    int i55 = paddingTop + ((ViewGroup.MarginLayoutParams) ((LayoutParams) this.mSubtitleTextView.getLayoutParams())).topMargin;
                    int measuredWidth4 = this.mSubtitleTextView.getMeasuredWidth() + iMax;
                    this.mSubtitleTextView.layout(iMax, i55, measuredWidth4, this.mSubtitleTextView.getMeasuredHeight() + i55);
                    i17 = measuredWidth4 + this.mTitleMarginEnd;
                } else {
                    i17 = iMax;
                }
                if (z12) {
                    iMax2 = Math.max(i16, i17);
                }
            }
            iMax2 = iMax;
        } else {
            iMax2 = iMax;
        }
        if (shouldLayout(this.mDummyView)) {
            if (z11) {
                layoutChildRight(this.mDummyView, iMax2, iLayoutChildRight2, iArr3, i15);
            } else {
                layoutChildLeft(this.mDummyView, iMax2, iLayoutChildRight2, iArr3, i15);
            }
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public void onMeasure(int i7, int i10) {
        char c5;
        char c10;
        int i11;
        int measuredWidth;
        int iMax;
        int iCombineMeasuredStates;
        int iCombineMeasuredStates2;
        int iMax2;
        int iCombineMeasuredStates3;
        int iMax3;
        int measuredWidth2;
        boolean z10;
        MenuBuilder menuBuilder;
        int[] iArr;
        int i12;
        int measuredWidth3;
        int iCombineMeasuredStates4;
        int i13;
        int iMax4;
        int i14;
        int i15;
        int iMax5;
        int measuredHeight;
        int i16;
        int i17;
        int[] iArr2;
        int i18;
        int iMeasureText;
        int i19;
        boolean z11;
        char c11;
        char c12;
        int measuredWidth4;
        int iMax6;
        int iCombineMeasuredStates5;
        int[] iArr3;
        int iMax7;
        int iCombineMeasuredStates6;
        int i20;
        int i21;
        int i22;
        int i23;
        boolean z12 = true;
        int size = View.MeasureSpec.getSize(i7);
        refreshWidthLimits(size);
        WeakHashMap weakHashMap = o0.f6329a;
        boolean z13 = getLayoutDirection() == 1;
        if (this.mIsTitleCenterStyle) {
            int[] iArr4 = this.mTempMargins;
            if (getLayoutDirection() == 1) {
                c12 = 1;
                c11 = 0;
            } else {
                c11 = 1;
                c12 = 0;
            }
            int contentInsetStart = getContentInsetStart();
            int iMax8 = Math.max(contentInsetStart, 0);
            iArr4[c12] = Math.max(0, contentInsetStart);
            if (shouldLayout(this.mMenuView)) {
                changeToolbarPadding((MenuBuilder) this.mMenuView.getMenu(), null, z13, i7, false);
                measureChildConstrained(this.mMenuView, i7, 0, i10, 0, this.mMaxButtonHeight);
                measuredWidth4 = this.mMenuView.getMeasuredWidth() + getHorizontalMargins(this.mMenuView);
                iMax6 = Math.max(0, this.mMenuView.getMeasuredHeight() + getVerticalMargins(this.mMenuView));
                iCombineMeasuredStates5 = View.combineMeasuredStates(0, this.mMenuView.getMeasuredState());
            } else {
                measuredWidth4 = 0;
                iMax6 = 0;
                iCombineMeasuredStates5 = 0;
            }
            int contentInsetEnd = getContentInsetEnd();
            int iMax9 = Math.max(contentInsetEnd, measuredWidth4) + iMax8;
            iArr4[c11] = Math.max(0, contentInsetEnd - measuredWidth4);
            if (shouldLayout(this.mExpandedActionView)) {
                iArr3 = iArr4;
                iMax9 += measureChildCollapseMargins(this.mExpandedActionView, i7, iMax9, i10, 0, iArr3);
                iMax6 = Math.max(iMax6, this.mExpandedActionView.getMeasuredHeight() + getVerticalMargins(this.mExpandedActionView));
                iCombineMeasuredStates5 = View.combineMeasuredStates(iCombineMeasuredStates5, this.mExpandedActionView.getMeasuredState());
            } else {
                iArr3 = iArr4;
            }
            int childCount = getChildCount();
            for (int i24 = 0; i24 < childCount; i24++) {
                View childAt = getChildAt(i24);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.mViewType == 0 && shouldLayout(childAt) && !layoutParams.mTypeSegmentButton) {
                    iMax9 += measureChildCollapseMargins(childAt, i7, iMax9, i10, 0, iArr3);
                    int iMax10 = Math.max(iMax6, childAt.getMeasuredHeight() + getVerticalMargins(childAt));
                    iCombineMeasuredStates5 = View.combineMeasuredStates(iCombineMeasuredStates5, childAt.getMeasuredState());
                    iMax6 = iMax10;
                } else {
                    iMax9 = iMax9;
                }
            }
            int i25 = iMax9;
            int i26 = this.mTitleMarginTop + this.mTitleMarginBottom;
            if (shouldLayout(this.mTitleTextView)) {
                this.mTitleTextView.getLayoutParams().width = -2;
                this.mTitleTextView.setTextSize(0, this.mTitleTextSize);
                measureChildCollapseMargins(this.mTitleTextView, i7, 0, i10, i26, iArr3);
                int measuredWidth5 = this.mTitleTextView.getMeasuredWidth() + getHorizontalMargins(this.mTitleTextView);
                int measuredHeight2 = this.mTitleTextView.getMeasuredHeight() + getVerticalMargins(this.mTitleTextView);
                iMax7 = measuredWidth5;
                iCombineMeasuredStates6 = View.combineMeasuredStates(iCombineMeasuredStates5, this.mTitleTextView.getMeasuredState());
                i20 = measuredHeight2;
            } else {
                iMax7 = 0;
                iCombineMeasuredStates6 = iCombineMeasuredStates5;
                i20 = 0;
            }
            if (shouldLayout(this.mSubtitleTextView)) {
                this.mSubtitleTextView.getLayoutParams().width = -2;
                i22 = i10;
                i21 = i7;
                iMax7 = Math.max(iMax7, measureChildCollapseMargins(this.mSubtitleTextView, i21, 0, i22, i20 + i26, iArr3));
                iCombineMeasuredStates6 = View.combineMeasuredStates(iCombineMeasuredStates6, this.mSubtitleTextView.getMeasuredState());
            } else {
                i21 = i7;
                i22 = i10;
            }
            int iMax11 = Math.max(iMax6, i20);
            int paddingRight = getPaddingRight() + getPaddingLeft() + i25 + iMax7;
            int paddingBottom = getPaddingBottom() + getPaddingTop() + iMax11;
            int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i21, iCombineMeasuredStates6 & (-16777216));
            int iResolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i22, iCombineMeasuredStates6 << 16);
            if (shouldCollapse()) {
                iResolveSizeAndState2 = 0;
            }
            setMeasuredDimension(iResolveSizeAndState, iResolveSizeAndState2);
            calculateTitlePosition(this.mTitlePosition);
            int[] iArr5 = this.mTitlePosition;
            int i27 = iArr5[1] - iArr5[0];
            if (shouldLayout(this.mTitleTextView)) {
                this.mTitleTextView.setMaxWidth(i27);
                i23 = i26;
                measureChildCollapseMargins(this.mTitleTextView, View.MeasureSpec.makeMeasureSpec(i27, Integer.MIN_VALUE), 0, i22, i23, iArr3);
            } else {
                i23 = i26;
            }
            if (shouldLayout(this.mSubtitleTextView)) {
                this.mSubtitleTextView.setMaxWidth(i27);
                measureChildCollapseMargins(this.mSubtitleTextView, View.MeasureSpec.makeMeasureSpec(i27, Integer.MIN_VALUE), 0, i10, i23 + i20, iArr3);
                return;
            }
            return;
        }
        int[] iArr6 = this.mTempMargins;
        if (getLayoutDirection() == 1) {
            c10 = 1;
            c5 = 0;
        } else {
            c5 = 1;
            c10 = 0;
        }
        if (shouldLayout(this.mNavButtonView)) {
            changeToolbarPadding(null, this.mNavButtonView, z13, i7, false);
            i11 = 0;
            measureChildConstrained(this.mNavButtonView, i7, 0, i10, 0, -1);
            measuredWidth = this.mNavButtonView.getMeasuredWidth() + getHorizontalMargins(this.mNavButtonView);
            iMax = Math.max(0, this.mNavButtonView.getMeasuredHeight() + getVerticalMargins(this.mNavButtonView));
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.mNavButtonView.getMeasuredState());
        } else {
            i11 = 0;
            measuredWidth = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (shouldLayout(this.mCollapseButtonView)) {
            measureChildConstrained(this.mCollapseButtonView, i7, i11, i10, 0, this.mMaxButtonHeight);
            measuredWidth = this.mCollapseButtonView.getMeasuredWidth() + getHorizontalMargins(this.mCollapseButtonView);
            iMax2 = Math.max(iMax, this.mCollapseButtonView.getMeasuredHeight() + getVerticalMargins(this.mCollapseButtonView));
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.mCollapseButtonView.getMeasuredState());
        } else {
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            iMax2 = iMax;
        }
        int contentInsetStart2 = getContentInsetStart();
        int iMax12 = Math.max(contentInsetStart2, measuredWidth);
        iArr6[c10] = Math.max(0, contentInsetStart2 - measuredWidth);
        if (shouldLayout(this.mTextButton)) {
            measureChildCollapseMargins(this.mTextButton, i7, iMax12, i10, 0, iArr6);
            int measuredWidth6 = this.mTextButton.getMeasuredWidth() + getHorizontalMargins(this.mTextButton);
            int iMax13 = Math.max(iMax2, this.mTextButton.getMeasuredHeight() + getVerticalMargins(this.mTextButton));
            iCombineMeasuredStates3 = View.combineMeasuredStates(iCombineMeasuredStates2, this.mTextButton.getMeasuredState());
            iMax3 = iMax13;
            measuredWidth2 = measuredWidth6;
        } else {
            iCombineMeasuredStates3 = iCombineMeasuredStates2;
            iMax3 = iMax2;
            measuredWidth2 = 0;
        }
        boolean zIsSmallScreen = COUIResponsiveUtils.isSmallScreen(getContext(), View.MeasureSpec.getSize(i7));
        if (shouldLayout(this.mMenuView)) {
            MenuBuilder menuBuilder2 = (MenuBuilder) this.mMenuView.getMenu();
            changeToolbarPadding(menuBuilder2, this.mNavButtonView, z11, i7, false);
            menuBuilder = menuBuilder2;
            z10 = z11;
            measureChildConstrained(this.mMenuView, i7, iMax12, i10, 0, this.mMaxButtonHeight);
            iMax12 = iMax12;
            measuredWidth2 += this.mMenuView.getMeasuredWidth() + getHorizontalMargins(this.mMenuView);
            iMax3 = Math.max(iMax3, this.mMenuView.getMeasuredHeight() + getVerticalMargins(this.mMenuView));
            iCombineMeasuredStates3 = View.combineMeasuredStates(iCombineMeasuredStates3, this.mMenuView.getMeasuredState());
            if (shouldLayout(this.mTextButton)) {
                z11 = z13;
                measuredWidth2 += this.mGapBetweenTextButtonAndMenuView;
            }
        } else {
            z10 = z13;
            menuBuilder = null;
        }
        if (measuredWidth2 > 0) {
            changeToolbarPadding(null, this.mNavButtonView, z10, i7, true);
            if (!zIsSmallScreen) {
                measuredWidth2 += this.mGapBeforeMenuView;
            }
        }
        addCustomViewsWithGravity(this.mTempViews, 8388611);
        this.mHasCustomViewBeforeTitle = (this.mTempViews.isEmpty() || zIsSmallScreen) ? false : true;
        int size2 = this.mTempViews.size();
        int i28 = 0;
        int iCombineMeasuredStates7 = iCombineMeasuredStates3;
        int iMax14 = iMax3;
        int iMeasureChildCollapseMargins = iMax12;
        while (true) {
            if (i28 >= size2) {
                iArr = iArr6;
                i12 = iCombineMeasuredStates7;
                break;
            }
            View view = this.mTempViews.get(i28);
            LayoutParams layoutParams2 = (LayoutParams) view.getLayoutParams();
            if (layoutParams2.mViewType != 0 || layoutParams2.mTypeTextButton || layoutParams2.mTypeSegmentButton || isDummyView(view, layoutParams2) || !shouldLayout(view)) {
                i19 = i28;
                iArr = iArr6;
                i12 = iCombineMeasuredStates7;
                if (isDummyView(view, layoutParams2) && this.mTempViews.size() == 1) {
                    this.mHasCustomViewBeforeTitle = false;
                    break;
                }
                iCombineMeasuredStates7 = i12;
            } else {
                i19 = i28;
                int[] iArr7 = iArr6;
                iArr = iArr7;
                iMeasureChildCollapseMargins += measureChildCollapseMargins(view, i7, iMeasureChildCollapseMargins + measuredWidth2, i10, 0, iArr7);
                iMax14 = Math.max(iMax14, view.getMeasuredHeight() + getVerticalMargins(view));
                iCombineMeasuredStates7 = View.combineMeasuredStates(iCombineMeasuredStates7, view.getMeasuredState());
            }
            i28 = i19 + 1;
            size2 = size2;
            iArr6 = iArr;
        }
        boolean z14 = z10;
        changeToolbarPadding(menuBuilder, this.mNavButtonView, z14, i7, this.mHasCustomViewBeforeTitle || measuredWidth2 > 0);
        int i29 = this.mTitleMarginTop + this.mTitleMarginBottom;
        int i30 = this.mTitleMarginStart + this.mTitleMarginEnd;
        if (!shouldLayout(this.mSegmentButton) || this.mIsTitleCenterStyle) {
            measuredWidth3 = 0;
            iCombineMeasuredStates4 = i12;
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
            int i31 = (size / 2) - iMeasureChildCollapseMargins;
            if (iMeasureText <= ((i31 - (this.mSegmentButtonMinWidth / 2)) - this.mSectionGap) - getPaddingStart()) {
                int paddingStart = ((i31 - iMeasureText) - this.mSectionGap) - getPaddingStart();
                measureChildMaxWidthConstrained(this.mSegmentButton, i7, iMeasureChildCollapseMargins, zIsSmallScreen ? Math.min(paddingStart * 2, this.mSegmentButtonMaxWidth) : paddingStart * 2, i10, this.mSegmentButtonHeight);
            } else {
                measureChildMaxWidthConstrained(this.mSegmentButton, i7, iMeasureChildCollapseMargins, (((i31 - getPaddingStart()) - this.mSectionGap) / 2) * 2, i10, this.mSegmentButtonHeight);
            }
            measuredWidth3 = this.mSegmentButton.getMeasuredWidth() + getHorizontalMargins(this.mSegmentButton);
            iMax14 = Math.max(iMax14, this.mSegmentButton.getMeasuredHeight() + getVerticalMargins(this.mSegmentButton));
            iCombineMeasuredStates4 = View.combineMeasuredStates(i12, this.mSegmentButton.getMeasuredState());
        }
        int iMax15 = iMeasureChildCollapseMargins == 0 ? this.mSectionGap + measuredWidth2 : iMeasureChildCollapseMargins + measuredWidth2 + (this.mSectionGap * 2);
        if (shouldLayout(this.mTitleTextView)) {
            this.mTitleTextView.getLayoutParams().width = -2;
            this.mTitleTextView.setTextSize(0, this.mTitleTextSize);
            TextPaint paint2 = this.mTitleTextView.getPaint();
            CharSequence charSequence2 = this.mTitleText;
            int iMin = Math.min((int) paint2.measureText(charSequence2, 0, charSequence2.length()), this.mTitleTextMinWidth) + ((this.mHasCustomViewBeforeTitle || shouldLayout(this.mNavButtonView)) ? this.mGapBetweenNavigationAndTitle : 0);
            int i32 = this.mSectionGap;
            i13 = iMin;
            iMax15 = Math.max((iMeasureChildCollapseMargins + iMin + i32) * 2, (i32 + measuredWidth2) * 2);
        } else {
            i13 = 0;
        }
        addCustomCenterViews(this.mTempViews);
        int i33 = iMax14;
        int iMeasureChildCollapseMargins2 = measuredWidth3;
        int i34 = i33;
        int i35 = 0;
        for (int size3 = this.mTempViews.size(); i35 < size3; size3 = size3) {
            View view2 = this.mTempViews.get(i35);
            boolean z15 = z12;
            LayoutParams layoutParams3 = (LayoutParams) view2.getLayoutParams();
            if (layoutParams3.mViewType != 0 || layoutParams3.mTypeSegmentButton || !shouldLayout(view2) || isDummyView(view2, layoutParams3)) {
                iArr2 = iArr;
                i18 = i35;
                i34 = i34;
                iCombineMeasuredStates4 = iCombineMeasuredStates4;
            } else {
                iArr2 = iArr;
                i18 = i35;
                int i36 = iCombineMeasuredStates4;
                iMeasureChildCollapseMargins2 += measureChildCollapseMargins(view2, i7, iMax15, i10, 0, iArr2);
                iMax15 += iMeasureChildCollapseMargins2;
                int iMax16 = Math.max(i34, view2.getMeasuredHeight() + getVerticalMargins(view2));
                iCombineMeasuredStates4 = View.combineMeasuredStates(i36, view2.getMeasuredState());
                i34 = iMax16;
            }
            i35 = i18 + 1;
            iArr = iArr2;
            z12 = z15;
        }
        int iCombineMeasuredStates8 = iCombineMeasuredStates4;
        int[] iArr8 = iArr;
        int iMax17 = i34;
        int i37 = size / 2;
        int i38 = (iMeasureChildCollapseMargins2 / 2) + i37;
        int paddingStart2 = (this.mSectionGap + i38) - getPaddingStart();
        int paddingEnd = (i38 + this.mSectionGap) - getPaddingEnd();
        int contentInsetEnd2 = getContentInsetEnd();
        if (iMeasureChildCollapseMargins2 > 0) {
            if (!z14) {
                paddingStart2 = paddingEnd;
            }
            iMax4 = iMeasureChildCollapseMargins + paddingStart2;
        } else {
            iMax4 = iMeasureChildCollapseMargins + Math.max(contentInsetEnd2, measuredWidth2);
            if (measuredWidth2 > 0) {
                iMax4 += this.mSectionGap;
            }
        }
        iArr8[c5] = Math.max(0, contentInsetEnd2 - measuredWidth2);
        if (shouldLayout(this.mExpandedActionView)) {
            int i39 = iMax4;
            iMax4 = i39 + measureChildCollapseMargins(this.mExpandedActionView, i7, i39, i10, 0, iArr8);
            iMax17 = Math.max(iMax17, this.mExpandedActionView.getMeasuredHeight() + getVerticalMargins(this.mExpandedActionView));
            iCombineMeasuredStates8 = View.combineMeasuredStates(iCombineMeasuredStates8, this.mExpandedActionView.getMeasuredState());
        }
        int iMeasureChildCollapseMargins3 = iMax4;
        if (shouldLayout(this.mLogoView)) {
            iMeasureChildCollapseMargins3 += measureChildCollapseMargins(this.mLogoView, i7, iMeasureChildCollapseMargins3, i10, 0, iArr8);
            iMax17 = Math.max(iMax17, this.mLogoView.getMeasuredHeight() + getVerticalMargins(this.mLogoView));
            iCombineMeasuredStates8 = View.combineMeasuredStates(iCombineMeasuredStates8, this.mLogoView.getMeasuredState());
        }
        addCustomViewsWithGravity(this.mTempViews, 8388613);
        int size4 = this.mTempViews.size();
        int paddingEnd2 = iMeasureChildCollapseMargins2 > 0 ? ((i37 - (((this.mSectionGap * 2) + iMeasureChildCollapseMargins2) / 2)) - getPaddingEnd()) - measuredWidth2 : (((size - iMeasureChildCollapseMargins3) - i13) - getPaddingEnd()) - getPaddingStart();
        int i40 = iMax17;
        int iCombineMeasuredStates9 = iCombineMeasuredStates8;
        int measuredWidth7 = iMeasureChildCollapseMargins3;
        for (int i41 = 0; i41 < size4; i41++) {
            View view3 = this.mTempViews.get(i41);
            LayoutParams layoutParams4 = (LayoutParams) view3.getLayoutParams();
            if (layoutParams4.mViewType == 0 && !layoutParams4.mTypeSegmentButton && !layoutParams4.mTypeTextButton && shouldLayout(view3) && !isDummyView(view3, layoutParams4)) {
                int[] iArr9 = iArr8;
                int iMeasureChildCollapseMargins4 = measureChildCollapseMargins(view3, i7, measuredWidth7 + i13, paddingEnd2, i10, 0, iArr9);
                iArr8 = iArr9;
                if (iMeasureChildCollapseMargins2 == 0) {
                    measuredWidth7 += iMeasureChildCollapseMargins4;
                }
                int iMax18 = Math.max(i40, view3.getMeasuredHeight() + getVerticalMargins(view3));
                iCombineMeasuredStates9 = View.combineMeasuredStates(iCombineMeasuredStates9, view3.getMeasuredState());
                i40 = iMax18;
            }
        }
        if (shouldLayout(this.mDummyView)) {
            int i42 = measuredWidth7;
            measureChildCollapseMargins(this.mDummyView, i7, i42, i10, 0, iArr8);
            measuredWidth7 = this.mDummyView.getMeasuredWidth() + getHorizontalMargins(this.mDummyView) + i42;
        }
        if (shouldLayout(this.mTitleTextView)) {
            this.mTitleTextView.getLayoutParams().width = -1;
            i15 = 0;
            this.mTitleTextView.setTextSize(0, this.mTitleTextSize);
            i14 = i29;
            measureChildCollapseMargins(this.mTitleTextView, i7, ((this.mHasCustomViewBeforeTitle || shouldLayout(this.mNavButtonView)) ? this.mGapBetweenNavigationAndTitle : 0) + measuredWidth7 + i30, i10, i14, iArr8);
            int measuredWidth8 = this.mTitleTextView.getMeasuredWidth() + getHorizontalMargins(this.mTitleTextView);
            int measuredHeight3 = this.mTitleTextView.getMeasuredHeight() + getVerticalMargins(this.mTitleTextView);
            iCombineMeasuredStates9 = View.combineMeasuredStates(iCombineMeasuredStates9, this.mTitleTextView.getMeasuredState());
            iMax5 = measuredWidth8;
            measuredHeight = measuredHeight3;
        } else {
            i14 = i29;
            i15 = 0;
            iMax5 = 0;
            measuredHeight = 0;
        }
        if (shouldLayout(this.mSubtitleTextView)) {
            this.mSubtitleTextView.getLayoutParams().width = -1;
            i16 = i7;
            i17 = i10;
            iMax5 = Math.max(iMax5, measureChildCollapseMargins(this.mSubtitleTextView, i16, measuredWidth7 + i30 + ((this.mHasCustomViewBeforeTitle || shouldLayout(this.mNavButtonView)) ? this.mGapBetweenNavigationAndTitle : i15), i17, i14 + measuredHeight, iArr8));
            measuredHeight += this.mSubtitleTextView.getMeasuredHeight() + getVerticalMargins(this.mSubtitleTextView);
            iCombineMeasuredStates9 = View.combineMeasuredStates(iCombineMeasuredStates9, this.mSubtitleTextView.getMeasuredState());
        } else {
            i16 = i7;
            i17 = i10;
        }
        setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + measuredWidth7 + iMax5, getSuggestedMinimumWidth()), i16, iCombineMeasuredStates9 & (-16777216)), shouldCollapse() ? i15 : View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + Math.max(i40, measuredHeight), getSuggestedMinimumHeight()), i17, iCombineMeasuredStates9 << 16));
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public void onRtlPropertiesChanged(int i7) {
        super.onRtlPropertiesChanged(i7);
        COUIRtlSpacingHelper cOUIRtlSpacingHelper = this.mContentInsets;
        if (cOUIRtlSpacingHelper != null) {
            cOUIRtlSpacingHelper.setDirection(i7 == 1);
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
        int i7;
        int i10;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, R$styleable.ActionBar, androidx.appcompat.R$attr.actionBarStyle, 0);
        setOverflowIcon(getResources().getDrawable(R$drawable.coui_toolbar_menu_icon_more, getContext().getTheme()));
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R$styleable.ActionBar_homeAsUpIndicator);
        if (drawable != null) {
            setNavigationIcon(drawable);
        }
        l5.b bVar = this.mMaskRippleDrawable;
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
            x4.j jVar = cOUIActionMenuView.mOverflowPopup;
            if (jVar != null && jVar.isShowing()) {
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
        if (textView3 != null && (i7 = this.mSubtitleTextColor) != 0) {
            textView3.setTextColor(i7);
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
    public void setContentInsetsAbsolute(int i7, int i10) {
        this.mContentInsets.setAbsolute(i7, i10);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setContentInsetsRelative(int i7, int i10) {
        this.mContentInsets.setRelative(i7, i10);
    }

    @Deprecated
    public void setEnableAddExtraWidth(boolean z10) {
    }

    public void setIfInBlurWindow(boolean z10) {
        if (this.mIfInBlurWindow != z10) {
            this.mIfInBlurWindow = z10;
            COUIActionMenuView cOUIActionMenuView = this.mMenuView;
            if (cOUIActionMenuView != null) {
                cOUIActionMenuView.setIfInBlurWindow(z10);
            }
            if (x1.d.v(getContext())) {
                return;
            }
            ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate = this.mNavButtonEffectDelegate;
            if (toolbarMaterialEffectDelegate != null) {
                toolbarMaterialEffectDelegate.setBlurOn(!this.mIfInBlurWindow);
                if (this.mIfInBlurWindow) {
                    this.mNavButtonView.setBackgroundColor(-1);
                } else {
                    this.mNavButtonView.setBackgroundColor(0);
                }
            }
            ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate2 = this.mTextButtonEffectDelegate;
            if (toolbarMaterialEffectDelegate2 != null) {
                toolbarMaterialEffectDelegate2.setBlurOn(!this.mIfInBlurWindow);
                if (this.mIfInBlurWindow) {
                    this.mTextButton.setBackgroundColor(-1);
                } else {
                    this.mTextButton.setBackgroundColor(0);
                }
            }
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
    public void setLogo(int i7) {
        setLogo(pa.e.n(getContext(), i7));
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setLogoDescription(int i7) {
        setLogoDescription(getContext().getText(i7));
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setMenuCallbacks(MenuPresenter.Callback callback, MenuBuilder.Callback callback2) {
        this.mActionMenuPresenterCallback = callback;
        this.mMenuBuilderCallback = callback2;
    }

    public void setMenuViewColor(int i7) {
        Drawable overflowIcon;
        COUIActionMenuView cOUIActionMenuView = this.mMenuView;
        if (cOUIActionMenuView == null || (overflowIcon = cOUIActionMenuView.getOverflowIcon()) == null || (overflowIcon instanceof e.a)) {
            return;
        }
        b0.a.g(overflowIcon, i7);
        this.mMenuView.setOverflowIcon(overflowIcon);
    }

    public void setMinTitleTextSize(float f2) {
        float f10 = this.mTextMaxSize;
        if (f2 > f10) {
            f2 = f10;
        }
        this.mTextMinSize = f2;
    }

    @Override // android.view.View
    public void setMinimumHeight(int i7) {
        this.mMinHeight = i7;
        super.setMinimumHeight(i7);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationContentDescription(int i7) {
        setNavigationContentDescription(i7 != 0 ? getContext().getText(i7) : null);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(int i7) {
        setNavigationIcon(pa.e.n(getContext(), i7));
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        ensureNavButtonView();
        this.mNavButtonView.setOnClickListener(onClickListener);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setOnMenuItemClickListener(s3 s3Var) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setOverflowIcon(Drawable drawable) {
        ensureMenu();
        this.mMenuView.setOverflowIcon(drawable);
    }

    public void setPopupMenuRuleEnabled(boolean z10) {
        this.mPopupRuleEnable = z10;
    }

    @Override // androidx.appcompat.widget.Toolbar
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

    public void setPopupWindowOnDismissListener(PopupWindow.OnDismissListener onDismissListener) {
        if (this.mMenuView != null) {
            this.mMenuView.setPopupWindowOnDismissListener(onDismissListener);
        }
    }

    public void setRedDot(int i7, int i10) {
        COUIActionMenuView cOUIActionMenuView = this.mMenuView;
        if (cOUIActionMenuView == null) {
            Log.e(TAG, "The COUIActionMenuView is null");
        } else {
            cOUIActionMenuView.setRedDot(i7, i10);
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

    public void setSectionGapMediumLarge(int i7) {
        if (this.mSectionGapMediumLarge != i7) {
            this.mSectionGapMediumLarge = i7;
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
    public void setSubMenuList(ArrayList<f0> arrayList, int i7, n nVar) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(int i7) {
        setSubtitle(getContext().getText(i7));
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitleTextAppearance(Context context, int i7) {
        this.mSubtitleTextAppearance = i7;
        TextView textView = this.mSubtitleTextView;
        if (textView != null) {
            textView.setTextAppearance(context, i7);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitleTextColor(int i7) {
        this.mSubtitleTextColor = i7;
        TextView textView = this.mSubtitleTextView;
        if (textView != null) {
            textView.setTextColor(i7);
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
    public void setTitle(int i7) {
        setTitle(getContext().getText(i7));
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitleMarginStart(int i7) {
        this.mTitleMarginStart = i7;
        requestLayout();
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitleTextAppearance(Context context, int i7) {
        this.mTitleTextAppearance = i7;
        TextView textView = this.mTitleTextView;
        if (textView != null) {
            textView.setTextAppearance(context, i7);
            if (this.mTitleType == 1) {
                this.mTitleTextView.setTextSize(0, q5.a.c(this.mTitleTextView.getTextSize(), getContext().getResources().getConfiguration().fontScale, 2));
            }
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(this.mTitleTextAppearance, new int[]{R.attr.minHeight});
            if (typedArrayObtainStyledAttributes != null) {
                this.mTitleTextView.setMinHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0));
                typedArrayObtainStyledAttributes.recycle();
            }
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(this.mTitleTextAppearance, new int[]{R.attr.lineSpacingMultiplier});
            if (typedArrayObtainStyledAttributes2 != null) {
                float f2 = typedArrayObtainStyledAttributes2.getFloat(0, 1.4f);
                TextView textView2 = this.mTitleTextView;
                textView2.setLineSpacing(textView2.getLineSpacingExtra(), f2);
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
    public void setTitleTextColor(int i7) {
        this.mTitleTextColor = i7;
        TextView textView = this.mTitleTextView;
        if (textView != null) {
            textView.setTextColor(i7);
        }
    }

    public void setTitleTextSize(float f2) {
        TextView textView = this.mTitleTextView;
        if (textView != null) {
            textView.setTextSize(f2);
            this.mTitleTextSize = TypedValue.applyDimension(1, f2, getResources().getDisplayMetrics());
        }
    }

    public void setTitleTextViewTypeface(Typeface typeface) {
        ensureTitleTextView();
        this.mTitleTextView.setTypeface(typeface);
    }

    public void setUseResponsivePadding(boolean z10) {
        this.mUseResponsivePadding = z10;
        requestLayout();
    }

    @Override // androidx.appcompat.widget.Toolbar
    public boolean showOverflowMenu() {
        return (this.mMenuView == null || this.mMenuView.getWindowToken() == null) ? super.showOverflowMenu() : this.mMenuView.showOverflowMenu();
    }

    public void tintNavigationIconDrawable(int i7) {
        Drawable drawable;
        ImageButton imageButton = this.mNavButtonView;
        if (imageButton == null || (drawable = imageButton.getDrawable()) == null || (drawable instanceof e.a)) {
            return;
        }
        b0.a.g(drawable, i7);
    }

    public COUIToolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, androidx.appcompat.R$attr.toolbarStyle);
    }

    private int measureChildCollapseMargins(View view, int i7, int i10, int i11, int i12, int i13, int[] iArr) {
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
            childMeasureSpec = ViewGroup.getChildMeasureSpec(i7, iMax, marginLayoutParams.width);
        } else {
            childMeasureSpec = ViewGroup.getChildMeasureSpec(i7, getPaddingRight() + getPaddingLeft() + iMax + i10, marginLayoutParams.width);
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
            view.measure(ViewGroup.getChildMeasureSpec(i7, iMax, ((view.getMeasuredWidth() - this.mMenuView.getMeasuredWidth()) - (this.mMenuView.getMeasuredWidth() != 0 ? getPaddingEnd() : 0)) - this.mGapBetweenSearchViewAndMenu), childMeasureSpec2);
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
                int i7 = this.mSubtitleTextAppearance;
                if (i7 != 0) {
                    this.mSubtitleTextView.setTextAppearance(context, i7);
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

    public COUIToolbar(Context context, AttributeSet attributeSet, int i7) {
        this(context, attributeSet, i7, R$style.Widget_COUI_Toolbar);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    public COUIToolbar(Context context, AttributeSet attributeSet, int i7, int i10) {
        int i11;
        super(context, attributeSet, i7);
        COUIRtlSpacingHelper cOUIRtlSpacingHelper = new COUIRtlSpacingHelper();
        this.mContentInsets = cOUIRtlSpacingHelper;
        this.mTempViews = new ArrayList<>();
        this.mTempMargins = new int[2];
        this.mMenuViewItemClickListener = new v() { // from class: com.coui.appcompat.toolbar.COUIToolbar.1
            @Override // androidx.appcompat.widget.v
            public boolean onMenuItemClick(MenuItem menuItem) {
                COUIToolbar.access$000(COUIToolbar.this);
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
        this.mIfInBlurWindow = false;
        setClipToPadding(false);
        setClipChildren(false);
        if (attributeSet != null) {
            int styleAttribute = attributeSet.getStyleAttribute();
            this.mStyle = styleAttribute;
            if (styleAttribute == 0) {
                this.mStyle = i7;
            }
        } else {
            this.mStyle = 0;
        }
        l3 l3VarF = l3.f(getContext(), attributeSet, com.support.toolbar.R$styleable.COUIToolbar, R$attr.couiToolbarStyle, i10);
        int i12 = com.support.toolbar.R$styleable.COUIToolbar_titleType;
        TypedArray typedArray = l3VarF.f796b;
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
        this.mCollapseIcon = l3VarF.b(com.support.toolbar.R$styleable.COUIToolbar_supportCollapseIcon);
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
        Drawable drawableB = l3VarF.b(com.support.toolbar.R$styleable.COUIToolbar_supportNavigationIcon);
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
            this.mTextMaxSize = q5.a.c(this.mTextMaxSize, getResources().getConfiguration().fontScale, 2);
            this.mTextMinSize = q5.a.c(this.mTextMinSize, getResources().getConfiguration().fontScale, 2);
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
        setWillNotDraw(false);
        l3VarF.g();
        v5.f.l(this, 60, 60, 60, 60);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public static class LayoutParams extends r3 {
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

        public LayoutParams(int i7, int i10) {
            super(i7, i10);
            this.mViewType = 0;
            this.mTypeSearch = false;
            this.mTypeTitle = false;
            this.mTypeSegmentButton = false;
            this.mTypeTextButton = false;
            this.gravity = 8388627;
        }

        public LayoutParams(int i7, int i10, int i11) {
            super(i7, i10);
            this.mViewType = 0;
            this.mTypeSearch = false;
            this.mTypeTitle = false;
            this.mTypeSegmentButton = false;
            this.mTypeTextButton = false;
            this.gravity = i11;
        }

        public LayoutParams(int i7) {
            this(-2, -1, i7);
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((r3) layoutParams);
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
            if (!x1.d.v(getContext())) {
                this.mTextButtonEffectDelegate.setBlurOn(true ^ this.mIfInBlurWindow);
                if (this.mIfInBlurWindow) {
                    this.mTextButton.setBackgroundColor(-1);
                } else {
                    this.mTextButton.setBackgroundColor(0);
                }
            }
        } else {
            View view2 = this.mTextButton;
            if (view2 instanceof TextView) {
                x1.j.n((TextView) view2);
            }
        }
        addView(view, layoutParams2);
    }
}
