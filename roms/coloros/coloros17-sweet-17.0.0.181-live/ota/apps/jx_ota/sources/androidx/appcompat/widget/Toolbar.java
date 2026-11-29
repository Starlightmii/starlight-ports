package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Layout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$styleable;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.customview.view.AbsSavedState;
import androidx.lifecycle.Lifecycle$State;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class Toolbar extends ViewGroup {
    private static final String TAG = "Toolbar";
    private MenuPresenter.Callback mActionMenuPresenterCallback;
    private OnBackInvokedCallback mBackInvokedCallback;
    private boolean mBackInvokedCallbackEnabled;
    private OnBackInvokedDispatcher mBackInvokedDispatcher;
    int mButtonGravity;
    ImageButton mCollapseButtonView;
    private CharSequence mCollapseDescription;
    private Drawable mCollapseIcon;
    private boolean mCollapsible;
    private int mContentInsetEndWithActions;
    private int mContentInsetStartWithNavigation;
    private m2 mContentInsets;
    private boolean mEatingHover;
    private boolean mEatingTouch;
    View mExpandedActionView;
    private s3 mExpandedMenuPresenter;
    private int mGravity;
    private final ArrayList<View> mHiddenViews;
    private ImageView mLogoView;
    private int mMaxButtonHeight;
    MenuBuilder.Callback mMenuBuilderCallback;
    final androidx.core.view.o mMenuHostHelper;
    ActionMenuView mMenuView;
    private final t mMenuViewItemClickListener;
    private ImageButton mNavButtonView;
    u3 mOnMenuItemClickListener;
    private o mOuterActionMenuPresenter;
    private Context mPopupContext;
    private int mPopupTheme;
    private ArrayList<MenuItem> mProvidedMenuItems;
    private final Runnable mShowOverflowMenuRunnable;
    private CharSequence mSubtitleText;
    private int mSubtitleTextAppearance;
    private ColorStateList mSubtitleTextColor;
    private TextView mSubtitleTextView;
    private final int[] mTempMargins;
    private final ArrayList<View> mTempViews;
    private int mTitleMarginBottom;
    private int mTitleMarginEnd;
    private int mTitleMarginStart;
    private int mTitleMarginTop;
    private CharSequence mTitleText;
    private int mTitleTextAppearance;
    private ColorStateList mTitleTextColor;
    private TextView mTitleTextView;
    private y3 mWrapper;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new v3();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f683a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f684b;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f683a = parcel.readInt();
            this.f684b = parcel.readInt() != 0;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i9) {
            super.writeToParcel(parcel, i9);
            parcel.writeInt(this.f683a);
            parcel.writeInt(this.f684b ? 1 : 0);
        }
    }

    public Toolbar(Context context) {
        this(context, null);
    }

    public static int d(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return androidx.core.view.k.b(marginLayoutParams) + androidx.core.view.k.c(marginLayoutParams);
    }

    public static int e(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i9 = 0; i9 < menu.size(); i9++) {
            arrayList.add(menu.getItem(i9));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new g.i(getContext());
    }

    public void addChildrenForExpandedActionView() {
        for (int size = this.mHiddenViews.size() - 1; size >= 0; size--) {
            addView(this.mHiddenViews.get(size));
        }
        this.mHiddenViews.clear();
    }

    public final void addCustomViewsWithGravity(List list, int i9) {
        WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
        boolean z10 = androidx.core.view.f0.d(this) == 1;
        int childCount = getChildCount();
        int absoluteGravity = Gravity.getAbsoluteGravity(i9, androidx.core.view.f0.d(this));
        list.clear();
        if (!z10) {
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = getChildAt(i10);
                t3 t3Var = (t3) childAt.getLayoutParams();
                if (t3Var.mViewType == 0 && shouldLayout(childAt) && getChildHorizontalGravity(t3Var.gravity) == absoluteGravity) {
                    list.add(childAt);
                }
            }
            return;
        }
        for (int i11 = childCount - 1; i11 >= 0; i11--) {
            View childAt2 = getChildAt(i11);
            t3 t3Var2 = (t3) childAt2.getLayoutParams();
            if (t3Var2.mViewType == 0 && shouldLayout(childAt2) && getChildHorizontalGravity(t3Var2.gravity) == absoluteGravity) {
                list.add(childAt2);
            }
        }
    }

    public void addMenuProvider(androidx.core.view.q qVar) {
        androidx.core.view.o oVar = this.mMenuHostHelper;
        oVar.f1403b.add(null);
        oVar.f1402a.run();
    }

    public final void b(View view, boolean z10) {
        t3 t3VarGenerateLayoutParams;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            t3VarGenerateLayoutParams = generateDefaultLayoutParams();
        } else {
            t3VarGenerateLayoutParams = !checkLayoutParams(layoutParams) ? generateLayoutParams(layoutParams) : (t3) layoutParams;
        }
        t3VarGenerateLayoutParams.mViewType = 1;
        if (!z10 || this.mExpandedActionView == null) {
            addView(view, t3VarGenerateLayoutParams);
        } else {
            view.setLayoutParams(t3VarGenerateLayoutParams);
            this.mHiddenViews.add(view);
        }
    }

    public final void c() {
        if (this.mContentInsets == null) {
            m2 m2Var = new m2();
            m2Var.f810a = 0;
            m2Var.f811b = 0;
            m2Var.c = Integer.MIN_VALUE;
            m2Var.d = Integer.MIN_VALUE;
            m2Var.f812e = 0;
            m2Var.f813f = 0;
            m2Var.f814g = false;
            m2Var.f815h = false;
            this.mContentInsets = m2Var;
        }
    }

    public boolean canShowOverflowMenu() {
        ActionMenuView actionMenuView;
        return getVisibility() == 0 && (actionMenuView = this.mMenuView) != null && actionMenuView.isOverflowReserved();
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof t3);
    }

    public void collapseActionView() {
        s3 s3Var = this.mExpandedMenuPresenter;
        MenuItemImpl menuItemImpl = s3Var == null ? null : s3Var.f874b;
        if (menuItemImpl != null) {
            menuItemImpl.collapseActionView();
        }
    }

    public void dismissPopupMenus() {
        ActionMenuView actionMenuView = this.mMenuView;
        if (actionMenuView != null) {
            actionMenuView.dismissPopupMenus();
        }
    }

    public void ensureCollapseButtonView() {
        if (this.mCollapseButtonView == null) {
            AppCompatImageButton appCompatImageButton = new AppCompatImageButton(getContext(), null, R$attr.toolbarNavigationButtonStyle);
            this.mCollapseButtonView = appCompatImageButton;
            appCompatImageButton.setImageDrawable(this.mCollapseIcon);
            this.mCollapseButtonView.setContentDescription(this.mCollapseDescription);
            t3 t3VarGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            t3VarGenerateDefaultLayoutParams.gravity = (this.mButtonGravity & 112) | 8388611;
            t3VarGenerateDefaultLayoutParams.mViewType = 2;
            this.mCollapseButtonView.setLayoutParams(t3VarGenerateDefaultLayoutParams);
            this.mCollapseButtonView.setOnClickListener(new c(this, 1));
        }
    }

    public final void ensureMenu() {
        ensureMenuView();
        if (this.mMenuView.peekMenu() == null) {
            MenuBuilder menuBuilder = (MenuBuilder) this.mMenuView.getMenu();
            if (this.mExpandedMenuPresenter == null) {
                this.mExpandedMenuPresenter = new s3(this);
            }
            this.mMenuView.setExpandedActionViewsExclusive(true);
            menuBuilder.addMenuPresenter(this.mExpandedMenuPresenter, this.mPopupContext);
            updateBackInvokedCallbackState();
        }
    }

    public final void ensureMenuView() {
        if (this.mMenuView == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext());
            this.mMenuView = actionMenuView;
            actionMenuView.setPopupTheme(this.mPopupTheme);
            this.mMenuView.setOnMenuItemClickListener(this.mMenuViewItemClickListener);
            this.mMenuView.setMenuCallbacks(this.mActionMenuPresenterCallback, new q3(this));
            t3 t3VarGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            t3VarGenerateDefaultLayoutParams.gravity = (this.mButtonGravity & 112) | 8388613;
            this.mMenuView.setLayoutParams(t3VarGenerateDefaultLayoutParams);
            b(this.mMenuView, false);
        }
    }

    public final void ensureNavButtonView() {
        if (this.mNavButtonView == null) {
            this.mNavButtonView = new AppCompatImageButton(getContext(), null, R$attr.toolbarNavigationButtonStyle);
            t3 t3VarGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            t3VarGenerateDefaultLayoutParams.gravity = (this.mButtonGravity & 112) | 8388611;
            this.mNavButtonView.setLayoutParams(t3VarGenerateDefaultLayoutParams);
        }
    }

    public final boolean f(View view) {
        return view.getParent() == this || this.mHiddenViews.contains(view);
    }

    public final int g(View view, int i9, int i10, int[] iArr) {
        t3 t3Var = (t3) view.getLayoutParams();
        int i11 = ((ViewGroup.MarginLayoutParams) t3Var).leftMargin - iArr[0];
        int iMax = Math.max(0, i11) + i9;
        iArr[0] = Math.max(0, -i11);
        int childTop = getChildTop(view, i10);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, childTop, iMax + measuredWidth, view.getMeasuredHeight() + childTop);
        return measuredWidth + ((ViewGroup.MarginLayoutParams) t3Var).rightMargin + iMax;
    }

    public final int getChildHorizontalGravity(int i9) {
        WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
        int iD = androidx.core.view.f0.d(this);
        int absoluteGravity = Gravity.getAbsoluteGravity(i9, iD) & 7;
        if (absoluteGravity == 1 || absoluteGravity == 3 || absoluteGravity == 5) {
            return absoluteGravity;
        }
        return iD == 1 ? 5 : 3;
    }

    public final int getChildTop(View view, int i9) {
        t3 t3Var = (t3) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i10 = i9 > 0 ? (measuredHeight - i9) / 2 : 0;
        int i11 = t3Var.gravity & 112;
        if (i11 != 16 && i11 != 48 && i11 != 80) {
            i11 = this.mGravity & 112;
        }
        if (i11 == 48) {
            return getPaddingTop() - i10;
        }
        if (i11 == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) t3Var).bottomMargin) - i10;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i12 = ((ViewGroup.MarginLayoutParams) t3Var).topMargin;
        if (iMax < i12) {
            iMax = i12;
        } else {
            int i13 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i14 = ((ViewGroup.MarginLayoutParams) t3Var).bottomMargin;
            if (i13 < i14) {
                iMax = Math.max(0, iMax - (i14 - i13));
            }
        }
        return paddingTop + iMax;
    }

    public CharSequence getCollapseContentDescription() {
        ImageButton imageButton = this.mCollapseButtonView;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        ImageButton imageButton = this.mCollapseButtonView;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        m2 m2Var = this.mContentInsets;
        if (m2Var != null) {
            return m2Var.f814g ? m2Var.f810a : m2Var.f811b;
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i9 = this.mContentInsetEndWithActions;
        return i9 != Integer.MIN_VALUE ? i9 : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        m2 m2Var = this.mContentInsets;
        if (m2Var != null) {
            return m2Var.f810a;
        }
        return 0;
    }

    public int getContentInsetRight() {
        m2 m2Var = this.mContentInsets;
        if (m2Var != null) {
            return m2Var.f811b;
        }
        return 0;
    }

    public int getContentInsetStart() {
        m2 m2Var = this.mContentInsets;
        if (m2Var != null) {
            return m2Var.f814g ? m2Var.f811b : m2Var.f810a;
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i9 = this.mContentInsetStartWithNavigation;
        return i9 != Integer.MIN_VALUE ? i9 : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        MenuBuilder menuBuilderPeekMenu;
        ActionMenuView actionMenuView = this.mMenuView;
        return (actionMenuView == null || (menuBuilderPeekMenu = actionMenuView.peekMenu()) == null || !menuBuilderPeekMenu.hasVisibleItems()) ? getContentInsetEnd() : Math.max(getContentInsetEnd(), Math.max(this.mContentInsetEndWithActions, 0));
    }

    public int getCurrentContentInsetLeft() {
        WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
        return androidx.core.view.f0.d(this) == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
        return androidx.core.view.f0.d(this) == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.mContentInsetStartWithNavigation, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        ImageView imageView = this.mLogoView;
        if (imageView != null) {
            return imageView.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        ImageView imageView = this.mLogoView;
        if (imageView != null) {
            return imageView.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        ensureMenu();
        return this.mMenuView.getMenu();
    }

    public View getNavButtonView() {
        return this.mNavButtonView;
    }

    public CharSequence getNavigationContentDescription() {
        ImageButton imageButton = this.mNavButtonView;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        ImageButton imageButton = this.mNavButtonView;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public o getOuterActionMenuPresenter() {
        return this.mOuterActionMenuPresenter;
    }

    public Drawable getOverflowIcon() {
        ensureMenu();
        return this.mMenuView.getOverflowIcon();
    }

    public Context getPopupContext() {
        return this.mPopupContext;
    }

    public int getPopupTheme() {
        return this.mPopupTheme;
    }

    public CharSequence getSubtitle() {
        return this.mSubtitleText;
    }

    public final TextView getSubtitleTextView() {
        return this.mSubtitleTextView;
    }

    public CharSequence getTitle() {
        return this.mTitleText;
    }

    public int getTitleMarginBottom() {
        return this.mTitleMarginBottom;
    }

    public int getTitleMarginEnd() {
        return this.mTitleMarginEnd;
    }

    public int getTitleMarginStart() {
        return this.mTitleMarginStart;
    }

    public int getTitleMarginTop() {
        return this.mTitleMarginTop;
    }

    public final TextView getTitleTextView() {
        return this.mTitleTextView;
    }

    public j1 getWrapper() {
        if (this.mWrapper == null) {
            this.mWrapper = new y3(this, true);
        }
        return this.mWrapper;
    }

    public final int h(View view, int i9, int i10, int[] iArr) {
        t3 t3Var = (t3) view.getLayoutParams();
        int i11 = ((ViewGroup.MarginLayoutParams) t3Var).rightMargin - iArr[1];
        int iMax = i9 - Math.max(0, i11);
        iArr[1] = Math.max(0, -i11);
        int childTop = getChildTop(view, i10);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, childTop, iMax, view.getMeasuredHeight() + childTop);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) t3Var).leftMargin);
    }

    public boolean hasExpandedActionView() {
        s3 s3Var = this.mExpandedMenuPresenter;
        return (s3Var == null || s3Var.f874b == null) ? false : true;
    }

    public boolean hideOverflowMenu() {
        ActionMenuView actionMenuView = this.mMenuView;
        return actionMenuView != null && actionMenuView.hideOverflowMenu();
    }

    public final void i(View view, int i9, int i10, int i11, int i12) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i9, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i10, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i11, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i12 >= 0) {
            if (mode != 0) {
                i12 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i12);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i12, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    public void inflateMenu(int i9) {
        getMenuInflater().inflate(i9, getMenu());
    }

    public void invalidateMenu() {
        Iterator<MenuItem> it = this.mProvidedMenuItems.iterator();
        while (it.hasNext()) {
            getMenu().removeItem(it.next().getItemId());
        }
        getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        androidx.core.view.o oVar = this.mMenuHostHelper;
        getMenuInflater();
        Iterator it2 = oVar.f1403b.iterator();
        if (it2.hasNext()) {
            throw androidx.view.e.e(it2);
        }
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.mProvidedMenuItems = currentMenuItems2;
    }

    public boolean isBackInvokedCallbackEnabled() {
        return this.mBackInvokedCallbackEnabled;
    }

    public boolean isOverflowMenuShowPending() {
        ActionMenuView actionMenuView = this.mMenuView;
        return actionMenuView != null && actionMenuView.isOverflowMenuShowPending();
    }

    public boolean isOverflowMenuShowing() {
        ActionMenuView actionMenuView = this.mMenuView;
        return actionMenuView != null && actionMenuView.isOverflowMenuShowing();
    }

    public boolean isTitleTruncated() {
        Layout layout;
        TextView textView = this.mTitleTextView;
        if (textView == null || (layout = textView.getLayout()) == null) {
            return false;
        }
        int lineCount = layout.getLineCount();
        for (int i9 = 0; i9 < lineCount; i9++) {
            if (layout.getEllipsisCount(i9) > 0) {
                return true;
            }
        }
        return false;
    }

    public final int measureChildCollapseMargins(View view, int i9, int i10, int i11, int i12, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i13 = marginLayoutParams.leftMargin - iArr[0];
        int i14 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i14) + Math.max(0, i13);
        iArr[0] = Math.max(0, -i13);
        iArr[1] = Math.max(0, -i14);
        view.measure(ViewGroup.getChildMeasureSpec(i9, getPaddingRight() + getPaddingLeft() + iMax + i10, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i11, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i12, marginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        updateBackInvokedCallbackState();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.mShowOverflowMenuRunnable);
        updateBackInvokedCallbackState();
    }

    @Override // android.view.View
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

    /* JADX WARN: Code duplicated, block: B:100:0x026a  */
    /* JADX WARN: Code duplicated, block: B:101:0x028c  */
    /* JADX WARN: Code duplicated, block: B:103:0x028f  */
    /* JADX WARN: Code duplicated, block: B:104:0x0294  */
    /* JADX WARN: Code duplicated, block: B:107:0x02a5 A[LOOP:0: B:106:0x02a3->B:107:0x02a5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:110:0x02c7 A[LOOP:1: B:109:0x02c5->B:110:0x02c7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:113:0x02ed A[LOOP:2: B:112:0x02eb->B:113:0x02ed, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:117:0x032e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:118:0x0330  */
    /* JADX WARN: Code duplicated, block: B:119:0x0334  */
    /* JADX WARN: Code duplicated, block: B:122:0x033f A[LOOP:3: B:121:0x033d->B:122:0x033f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:19:0x0062 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x0064  */
    /* JADX WARN: Code duplicated, block: B:21:0x006b  */
    /* JADX WARN: Code duplicated, block: B:24:0x0079 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x007b  */
    /* JADX WARN: Code duplicated, block: B:26:0x0082  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:31:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:34:0x00cd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:40:0x0101  */
    /* JADX WARN: Code duplicated, block: B:42:0x0106  */
    /* JADX WARN: Code duplicated, block: B:43:0x011e  */
    /* JADX WARN: Code duplicated, block: B:48:0x012b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x012d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0130  */
    /* JADX WARN: Code duplicated, block: B:52:0x0134  */
    /* JADX WARN: Code duplicated, block: B:53:0x0137  */
    /* JADX WARN: Code duplicated, block: B:56:0x0147  */
    /* JADX WARN: Code duplicated, block: B:58:0x014f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:65:0x016a  */
    /* JADX WARN: Code duplicated, block: B:67:0x016e  */
    /* JADX WARN: Code duplicated, block: B:69:0x0180  */
    /* JADX WARN: Code duplicated, block: B:70:0x0183  */
    /* JADX WARN: Code duplicated, block: B:72:0x018e  */
    /* JADX WARN: Code duplicated, block: B:74:0x019a  */
    /* JADX WARN: Code duplicated, block: B:75:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:77:0x01b9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:80:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:83:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:84:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:86:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:87:0x021e  */
    /* JADX WARN: Code duplicated, block: B:89:0x0221  */
    /* JADX WARN: Code duplicated, block: B:91:0x022a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x022c  */
    /* JADX WARN: Code duplicated, block: B:94:0x0230  */
    /* JADX WARN: Code duplicated, block: B:97:0x0244  */
    /* JADX WARN: Code duplicated, block: B:98:0x0267  */
    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i9, int i10, int i11, int i12) {
        int iG;
        int iH;
        int iMax;
        int iMin;
        boolean zShouldLayout;
        boolean zShouldLayout2;
        int measuredHeight;
        TextView textView;
        TextView textView2;
        t3 t3Var;
        t3 t3Var2;
        boolean z11;
        int i13;
        int i14;
        int paddingTop;
        int i15;
        int iMax2;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int iMax3;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int size;
        int iG2;
        int i26;
        int i27;
        int size2;
        int i28;
        ArrayList<View> arrayList;
        int size3;
        int i29;
        int i30;
        int i31;
        int measuredWidth;
        int i32;
        int i33;
        int size4;
        int iG3;
        int i34;
        WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
        boolean z12 = androidx.core.view.f0.d(this) == 1;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i35 = width - paddingRight;
        int[] iArr = this.mTempMargins;
        iArr[1] = 0;
        iArr[0] = 0;
        int iD = androidx.core.view.e0.d(this);
        int iMin2 = iD >= 0 ? Math.min(iD, i12 - i10) : 0;
        if (shouldLayout(this.mNavButtonView)) {
            if (z12) {
                iH = h(this.mNavButtonView, i35, iMin2, iArr);
                iG = paddingLeft;
            } else {
                iG = g(this.mNavButtonView, paddingLeft, iMin2, iArr);
            }
            if (shouldLayout(this.mCollapseButtonView)) {
                if (z12) {
                    iH = h(this.mCollapseButtonView, iH, iMin2, iArr);
                } else {
                    iG = g(this.mCollapseButtonView, iG, iMin2, iArr);
                }
            }
            if (shouldLayout(this.mMenuView)) {
                if (z12) {
                    iG = g(this.mMenuView, iG, iMin2, iArr);
                } else {
                    iH = h(this.mMenuView, iH, iMin2, iArr);
                }
            }
            int currentContentInsetLeft = getCurrentContentInsetLeft();
            int currentContentInsetRight = getCurrentContentInsetRight();
            iArr[0] = Math.max(0, currentContentInsetLeft - iG);
            iArr[1] = Math.max(0, currentContentInsetRight - (i35 - iH));
            iMax = Math.max(iG, currentContentInsetLeft);
            iMin = Math.min(iH, i35 - currentContentInsetRight);
            if (shouldLayout(this.mExpandedActionView)) {
                if (z12) {
                    iMin = h(this.mExpandedActionView, iMin, iMin2, iArr);
                } else {
                    iMax = g(this.mExpandedActionView, iMax, iMin2, iArr);
                }
            }
            if (shouldLayout(this.mLogoView)) {
                if (z12) {
                    iMin = h(this.mLogoView, iMin, iMin2, iArr);
                } else {
                    iMax = g(this.mLogoView, iMax, iMin2, iArr);
                }
            }
            zShouldLayout = shouldLayout(this.mTitleTextView);
            zShouldLayout2 = shouldLayout(this.mSubtitleTextView);
            if (zShouldLayout) {
                t3 t3Var3 = (t3) this.mTitleTextView.getLayoutParams();
                measuredHeight = ((ViewGroup.MarginLayoutParams) t3Var3).bottomMargin + this.mTitleTextView.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) t3Var3).topMargin;
            } else {
                measuredHeight = 0;
            }
            if (zShouldLayout2) {
                t3 t3Var4 = (t3) this.mSubtitleTextView.getLayoutParams();
                measuredHeight += this.mSubtitleTextView.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) t3Var4).topMargin + ((ViewGroup.MarginLayoutParams) t3Var4).bottomMargin;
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
                t3Var = (t3) textView.getLayoutParams();
                t3Var2 = (t3) textView2.getLayoutParams();
                z11 = (!zShouldLayout && this.mTitleTextView.getMeasuredWidth() > 0) || (zShouldLayout2 && this.mSubtitleTextView.getMeasuredWidth() > 0);
                i13 = this.mGravity & 112;
                i14 = iMin2;
                if (i13 == 48) {
                    paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) t3Var).topMargin + this.mTitleMarginTop;
                } else if (i13 != 80) {
                    iMax3 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                    i21 = ((ViewGroup.MarginLayoutParams) t3Var).topMargin;
                    i22 = this.mTitleMarginTop;
                    if (iMax3 < i21 + i22) {
                        iMax3 = i21 + i22;
                    } else {
                        i23 = (((height - paddingBottom) - measuredHeight) - iMax3) - paddingTop2;
                        i24 = ((ViewGroup.MarginLayoutParams) t3Var).bottomMargin;
                        i25 = this.mTitleMarginBottom;
                        if (i23 < i24 + i25) {
                            iMax3 = Math.max(0, iMax3 - ((((ViewGroup.MarginLayoutParams) t3Var2).bottomMargin + i25) - i23));
                        }
                    }
                    paddingTop = paddingTop2 + iMax3;
                } else {
                    paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) t3Var2).bottomMargin) - this.mTitleMarginBottom) - measuredHeight;
                }
                if (z12) {
                    if (z11) {
                        i18 = this.mTitleMarginStart;
                    } else {
                        i18 = 0;
                    }
                    int i36 = i18 - iArr[1];
                    iMin -= Math.max(0, i36);
                    iArr[1] = Math.max(0, -i36);
                    if (zShouldLayout) {
                        t3 t3Var5 = (t3) this.mTitleTextView.getLayoutParams();
                        int measuredWidth2 = iMin - this.mTitleTextView.getMeasuredWidth();
                        int measuredHeight2 = this.mTitleTextView.getMeasuredHeight() + paddingTop;
                        this.mTitleTextView.layout(measuredWidth2, paddingTop, iMin, measuredHeight2);
                        i19 = measuredWidth2 - this.mTitleMarginEnd;
                        paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) t3Var5).bottomMargin;
                    } else {
                        i19 = iMin;
                    }
                    if (zShouldLayout2) {
                        int i37 = paddingTop + ((ViewGroup.MarginLayoutParams) ((t3) this.mSubtitleTextView.getLayoutParams())).topMargin;
                        this.mSubtitleTextView.layout(iMin - this.mSubtitleTextView.getMeasuredWidth(), i37, iMin, this.mSubtitleTextView.getMeasuredHeight() + i37);
                        i20 = iMin - this.mTitleMarginEnd;
                    } else {
                        i20 = iMin;
                    }
                    if (z11) {
                        iMin = Math.min(i19, i20);
                    }
                    iMax = iMax;
                } else {
                    if (z11) {
                        i15 = this.mTitleMarginStart;
                    } else {
                        i15 = 0;
                    }
                    int i38 = i15 - iArr[0];
                    iMax2 = Math.max(0, i38) + iMax;
                    iArr[0] = Math.max(0, -i38);
                    if (zShouldLayout) {
                        t3 t3Var6 = (t3) this.mTitleTextView.getLayoutParams();
                        int measuredWidth3 = this.mTitleTextView.getMeasuredWidth() + iMax2;
                        int measuredHeight3 = this.mTitleTextView.getMeasuredHeight() + paddingTop;
                        this.mTitleTextView.layout(iMax2, paddingTop, measuredWidth3, measuredHeight3);
                        i16 = measuredWidth3 + this.mTitleMarginEnd;
                        paddingTop = measuredHeight3 + ((ViewGroup.MarginLayoutParams) t3Var6).bottomMargin;
                    } else {
                        i16 = iMax2;
                    }
                    if (zShouldLayout2 != 0) {
                        int i39 = paddingTop + ((ViewGroup.MarginLayoutParams) ((t3) this.mSubtitleTextView.getLayoutParams())).topMargin;
                        int measuredWidth4 = this.mSubtitleTextView.getMeasuredWidth() + iMax2;
                        this.mSubtitleTextView.layout(iMax2, i39, measuredWidth4, this.mSubtitleTextView.getMeasuredHeight() + i39);
                        i17 = measuredWidth4 + this.mTitleMarginEnd;
                    } else {
                        i17 = iMax2;
                    }
                    if (z11) {
                        iMax = Math.max(i16, i17);
                    } else {
                        iMax = iMax2;
                    }
                }
            } else {
                paddingLeft = paddingLeft;
                i14 = iMin2;
            }
            addCustomViewsWithGravity(this.mTempViews, 3);
            size = this.mTempViews.size();
            iG2 = iMax;
            for (i26 = 0; i26 < size; i26++) {
                iG2 = g(this.mTempViews.get(i26), iG2, i14, iArr);
            }
            i27 = i14;
            addCustomViewsWithGravity(this.mTempViews, 5);
            size2 = this.mTempViews.size();
            for (i28 = 0; i28 < size2; i28++) {
                iMin = h(this.mTempViews.get(i28), iMin, i27, iArr);
            }
            addCustomViewsWithGravity(this.mTempViews, 1);
            arrayList = this.mTempViews;
            int i40 = iArr[0];
            int i41 = iArr[1];
            size3 = arrayList.size();
            i29 = i41;
            i30 = i40;
            i31 = 0;
            measuredWidth = 0;
            while (i31 < size3) {
                View view = arrayList.get(i31);
                t3 t3Var7 = (t3) view.getLayoutParams();
                int i42 = ((ViewGroup.MarginLayoutParams) t3Var7).leftMargin - i30;
                int i43 = ((ViewGroup.MarginLayoutParams) t3Var7).rightMargin - i29;
                int iMax4 = Math.max(0, i42);
                int iMax5 = Math.max(0, i43);
                int iMax6 = Math.max(0, -i42);
                int iMax7 = Math.max(0, -i43);
                measuredWidth += view.getMeasuredWidth() + iMax4 + iMax5;
                i31++;
                i29 = iMax7;
                i30 = iMax6;
            }
            i32 = ((((width - paddingLeft) - paddingRight) / 2) + paddingLeft) - (measuredWidth / 2);
            i33 = measuredWidth + i32;
            if (i32 >= iG2) {
                if (i33 > iMin) {
                    iG2 = i32 - (i33 - iMin);
                } else {
                    iG2 = i32;
                }
            }
            size4 = this.mTempViews.size();
            iG3 = iG2;
            for (i34 = 0; i34 < size4; i34++) {
                iG3 = g(this.mTempViews.get(i34), iG3, i27, iArr);
            }
            this.mTempViews.clear();
        }
        iG = paddingLeft;
        iH = i35;
        if (shouldLayout(this.mCollapseButtonView)) {
            if (z12) {
                iH = h(this.mCollapseButtonView, iH, iMin2, iArr);
            } else {
                iG = g(this.mCollapseButtonView, iG, iMin2, iArr);
            }
        }
        if (shouldLayout(this.mMenuView)) {
            if (z12) {
                iG = g(this.mMenuView, iG, iMin2, iArr);
            } else {
                iH = h(this.mMenuView, iH, iMin2, iArr);
            }
        }
        int currentContentInsetLeft2 = getCurrentContentInsetLeft();
        int currentContentInsetRight2 = getCurrentContentInsetRight();
        iArr[0] = Math.max(0, currentContentInsetLeft2 - iG);
        iArr[1] = Math.max(0, currentContentInsetRight2 - (i35 - iH));
        iMax = Math.max(iG, currentContentInsetLeft2);
        iMin = Math.min(iH, i35 - currentContentInsetRight2);
        if (shouldLayout(this.mExpandedActionView)) {
            if (z12) {
                iMin = h(this.mExpandedActionView, iMin, iMin2, iArr);
            } else {
                iMax = g(this.mExpandedActionView, iMax, iMin2, iArr);
            }
        }
        if (shouldLayout(this.mLogoView)) {
            if (z12) {
                iMin = h(this.mLogoView, iMin, iMin2, iArr);
            } else {
                iMax = g(this.mLogoView, iMax, iMin2, iArr);
            }
        }
        zShouldLayout = shouldLayout(this.mTitleTextView);
        zShouldLayout2 = shouldLayout(this.mSubtitleTextView);
        if (zShouldLayout) {
            t3 t3Var8 = (t3) this.mTitleTextView.getLayoutParams();
            measuredHeight = ((ViewGroup.MarginLayoutParams) t3Var8).bottomMargin + this.mTitleTextView.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) t3Var8).topMargin;
        } else {
            measuredHeight = 0;
        }
        if (zShouldLayout2) {
            t3 t3Var9 = (t3) this.mSubtitleTextView.getLayoutParams();
            measuredHeight += this.mSubtitleTextView.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) t3Var9).topMargin + ((ViewGroup.MarginLayoutParams) t3Var9).bottomMargin;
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
            t3Var = (t3) textView.getLayoutParams();
            t3Var2 = (t3) textView2.getLayoutParams();
            if (zShouldLayout) {
            }
            i13 = this.mGravity & 112;
            i14 = iMin2;
            if (i13 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) t3Var).topMargin + this.mTitleMarginTop;
            } else if (i13 != 80) {
                iMax3 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                i21 = ((ViewGroup.MarginLayoutParams) t3Var).topMargin;
                i22 = this.mTitleMarginTop;
                if (iMax3 < i21 + i22) {
                    iMax3 = i21 + i22;
                } else {
                    i23 = (((height - paddingBottom) - measuredHeight) - iMax3) - paddingTop2;
                    i24 = ((ViewGroup.MarginLayoutParams) t3Var).bottomMargin;
                    i25 = this.mTitleMarginBottom;
                    if (i23 < i24 + i25) {
                        iMax3 = Math.max(0, iMax3 - ((((ViewGroup.MarginLayoutParams) t3Var2).bottomMargin + i25) - i23));
                    }
                }
                paddingTop = paddingTop2 + iMax3;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) t3Var2).bottomMargin) - this.mTitleMarginBottom) - measuredHeight;
            }
            if (z12) {
                if (z11) {
                    i18 = this.mTitleMarginStart;
                } else {
                    i18 = 0;
                }
                int i310 = i18 - iArr[1];
                iMin -= Math.max(0, i310);
                iArr[1] = Math.max(0, -i310);
                if (zShouldLayout) {
                    t3 t3Var10 = (t3) this.mTitleTextView.getLayoutParams();
                    int measuredWidth5 = iMin - this.mTitleTextView.getMeasuredWidth();
                    int measuredHeight4 = this.mTitleTextView.getMeasuredHeight() + paddingTop;
                    this.mTitleTextView.layout(measuredWidth5, paddingTop, iMin, measuredHeight4);
                    i19 = measuredWidth5 - this.mTitleMarginEnd;
                    paddingTop = measuredHeight4 + ((ViewGroup.MarginLayoutParams) t3Var10).bottomMargin;
                } else {
                    i19 = iMin;
                }
                if (zShouldLayout2) {
                    int i311 = paddingTop + ((ViewGroup.MarginLayoutParams) ((t3) this.mSubtitleTextView.getLayoutParams())).topMargin;
                    this.mSubtitleTextView.layout(iMin - this.mSubtitleTextView.getMeasuredWidth(), i311, iMin, this.mSubtitleTextView.getMeasuredHeight() + i311);
                    i20 = iMin - this.mTitleMarginEnd;
                } else {
                    i20 = iMin;
                }
                if (z11) {
                    iMin = Math.min(i19, i20);
                }
                iMax = iMax;
            } else {
                if (z11) {
                    i15 = this.mTitleMarginStart;
                } else {
                    i15 = 0;
                }
                int i312 = i15 - iArr[0];
                iMax2 = Math.max(0, i312) + iMax;
                iArr[0] = Math.max(0, -i312);
                if (zShouldLayout) {
                    t3 t3Var11 = (t3) this.mTitleTextView.getLayoutParams();
                    int measuredWidth6 = this.mTitleTextView.getMeasuredWidth() + iMax2;
                    int measuredHeight5 = this.mTitleTextView.getMeasuredHeight() + paddingTop;
                    this.mTitleTextView.layout(iMax2, paddingTop, measuredWidth6, measuredHeight5);
                    i16 = measuredWidth6 + this.mTitleMarginEnd;
                    paddingTop = measuredHeight5 + ((ViewGroup.MarginLayoutParams) t3Var11).bottomMargin;
                } else {
                    i16 = iMax2;
                }
                if (zShouldLayout2 != 0) {
                    int i313 = paddingTop + ((ViewGroup.MarginLayoutParams) ((t3) this.mSubtitleTextView.getLayoutParams())).topMargin;
                    int measuredWidth7 = this.mSubtitleTextView.getMeasuredWidth() + iMax2;
                    this.mSubtitleTextView.layout(iMax2, i313, measuredWidth7, this.mSubtitleTextView.getMeasuredHeight() + i313);
                    i17 = measuredWidth7 + this.mTitleMarginEnd;
                } else {
                    i17 = iMax2;
                }
                if (z11) {
                    iMax = Math.max(i16, i17);
                } else {
                    iMax = iMax2;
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
            t3Var = (t3) textView.getLayoutParams();
            t3Var2 = (t3) textView2.getLayoutParams();
            if (zShouldLayout) {
            }
            i13 = this.mGravity & 112;
            i14 = iMin2;
            if (i13 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) t3Var).topMargin + this.mTitleMarginTop;
            } else if (i13 != 80) {
                iMax3 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                i21 = ((ViewGroup.MarginLayoutParams) t3Var).topMargin;
                i22 = this.mTitleMarginTop;
                if (iMax3 < i21 + i22) {
                    iMax3 = i21 + i22;
                } else {
                    i23 = (((height - paddingBottom) - measuredHeight) - iMax3) - paddingTop2;
                    i24 = ((ViewGroup.MarginLayoutParams) t3Var).bottomMargin;
                    i25 = this.mTitleMarginBottom;
                    if (i23 < i24 + i25) {
                        iMax3 = Math.max(0, iMax3 - ((((ViewGroup.MarginLayoutParams) t3Var2).bottomMargin + i25) - i23));
                    }
                }
                paddingTop = paddingTop2 + iMax3;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) t3Var2).bottomMargin) - this.mTitleMarginBottom) - measuredHeight;
            }
            if (z12) {
                if (z11) {
                    i18 = this.mTitleMarginStart;
                } else {
                    i18 = 0;
                }
                int i314 = i18 - iArr[1];
                iMin -= Math.max(0, i314);
                iArr[1] = Math.max(0, -i314);
                if (zShouldLayout) {
                    t3 t3Var12 = (t3) this.mTitleTextView.getLayoutParams();
                    int measuredWidth8 = iMin - this.mTitleTextView.getMeasuredWidth();
                    int measuredHeight6 = this.mTitleTextView.getMeasuredHeight() + paddingTop;
                    this.mTitleTextView.layout(measuredWidth8, paddingTop, iMin, measuredHeight6);
                    i19 = measuredWidth8 - this.mTitleMarginEnd;
                    paddingTop = measuredHeight6 + ((ViewGroup.MarginLayoutParams) t3Var12).bottomMargin;
                } else {
                    i19 = iMin;
                }
                if (zShouldLayout2) {
                    int i315 = paddingTop + ((ViewGroup.MarginLayoutParams) ((t3) this.mSubtitleTextView.getLayoutParams())).topMargin;
                    this.mSubtitleTextView.layout(iMin - this.mSubtitleTextView.getMeasuredWidth(), i315, iMin, this.mSubtitleTextView.getMeasuredHeight() + i315);
                    i20 = iMin - this.mTitleMarginEnd;
                } else {
                    i20 = iMin;
                }
                if (z11) {
                    iMin = Math.min(i19, i20);
                }
                iMax = iMax;
            } else {
                if (z11) {
                    i15 = this.mTitleMarginStart;
                } else {
                    i15 = 0;
                }
                int i316 = i15 - iArr[0];
                iMax2 = Math.max(0, i316) + iMax;
                iArr[0] = Math.max(0, -i316);
                if (zShouldLayout) {
                    t3 t3Var13 = (t3) this.mTitleTextView.getLayoutParams();
                    int measuredWidth9 = this.mTitleTextView.getMeasuredWidth() + iMax2;
                    int measuredHeight7 = this.mTitleTextView.getMeasuredHeight() + paddingTop;
                    this.mTitleTextView.layout(iMax2, paddingTop, measuredWidth9, measuredHeight7);
                    i16 = measuredWidth9 + this.mTitleMarginEnd;
                    paddingTop = measuredHeight7 + ((ViewGroup.MarginLayoutParams) t3Var13).bottomMargin;
                } else {
                    i16 = iMax2;
                }
                if (zShouldLayout2 != 0) {
                    int i317 = paddingTop + ((ViewGroup.MarginLayoutParams) ((t3) this.mSubtitleTextView.getLayoutParams())).topMargin;
                    int measuredWidth10 = this.mSubtitleTextView.getMeasuredWidth() + iMax2;
                    this.mSubtitleTextView.layout(iMax2, i317, measuredWidth10, this.mSubtitleTextView.getMeasuredHeight() + i317);
                    i17 = measuredWidth10 + this.mTitleMarginEnd;
                } else {
                    i17 = iMax2;
                }
                if (z11) {
                    iMax = Math.max(i16, i17);
                } else {
                    iMax = iMax2;
                }
            }
        }
        addCustomViewsWithGravity(this.mTempViews, 3);
        size = this.mTempViews.size();
        iG2 = iMax;
        while (i26 < size) {
            iG2 = g(this.mTempViews.get(i26), iG2, i14, iArr);
        }
        i27 = i14;
        addCustomViewsWithGravity(this.mTempViews, 5);
        size2 = this.mTempViews.size();
        while (i28 < size2) {
            iMin = h(this.mTempViews.get(i28), iMin, i27, iArr);
        }
        addCustomViewsWithGravity(this.mTempViews, 1);
        arrayList = this.mTempViews;
        int i44 = iArr[0];
        int i45 = iArr[1];
        size3 = arrayList.size();
        i29 = i45;
        i30 = i44;
        i31 = 0;
        measuredWidth = 0;
        while (i31 < size3) {
            View view2 = arrayList.get(i31);
            t3 t3Var14 = (t3) view2.getLayoutParams();
            int i46 = ((ViewGroup.MarginLayoutParams) t3Var14).leftMargin - i30;
            int i47 = ((ViewGroup.MarginLayoutParams) t3Var14).rightMargin - i29;
            int iMax8 = Math.max(0, i46);
            int iMax9 = Math.max(0, i47);
            int iMax10 = Math.max(0, -i46);
            int iMax11 = Math.max(0, -i47);
            measuredWidth += view2.getMeasuredWidth() + iMax8 + iMax9;
            i31++;
            i29 = iMax11;
            i30 = iMax10;
        }
        i32 = ((((width - paddingLeft) - paddingRight) / 2) + paddingLeft) - (measuredWidth / 2);
        i33 = measuredWidth + i32;
        if (i32 >= iG2) {
            if (i33 > iMin) {
                iG2 = i32 - (i33 - iMin);
            } else {
                iG2 = i32;
            }
        }
        size4 = this.mTempViews.size();
        iG3 = iG2;
        while (i34 < size4) {
            iG3 = g(this.mTempViews.get(i34), iG3, i27, iArr);
        }
        this.mTempViews.clear();
    }

    @Override // android.view.View
    public void onMeasure(int i9, int i10) {
        int iD;
        int iMax;
        int iCombineMeasuredStates;
        int iD2;
        int iE;
        int iCombineMeasuredStates2;
        int iMax2;
        int[] iArr = this.mTempMargins;
        boolean zA = c4.a(this);
        int i11 = !zA ? 1 : 0;
        int i12 = 0;
        if (shouldLayout(this.mNavButtonView)) {
            i(this.mNavButtonView, i9, 0, i10, this.mMaxButtonHeight);
            iD = d(this.mNavButtonView) + this.mNavButtonView.getMeasuredWidth();
            iMax = Math.max(0, e(this.mNavButtonView) + this.mNavButtonView.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.mNavButtonView.getMeasuredState());
        } else {
            iD = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (shouldLayout(this.mCollapseButtonView)) {
            i(this.mCollapseButtonView, i9, 0, i10, this.mMaxButtonHeight);
            iD = d(this.mCollapseButtonView) + this.mCollapseButtonView.getMeasuredWidth();
            iMax = Math.max(iMax, e(this.mCollapseButtonView) + this.mCollapseButtonView.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.mCollapseButtonView.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int iMax3 = Math.max(currentContentInsetStart, iD);
        iArr[zA ? 1 : 0] = Math.max(0, currentContentInsetStart - iD);
        if (shouldLayout(this.mMenuView)) {
            i(this.mMenuView, i9, iMax3, i10, this.mMaxButtonHeight);
            iD2 = d(this.mMenuView) + this.mMenuView.getMeasuredWidth();
            iMax = Math.max(iMax, e(this.mMenuView) + this.mMenuView.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.mMenuView.getMeasuredState());
        } else {
            iD2 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int iMax4 = iMax3 + Math.max(currentContentInsetEnd, iD2);
        iArr[i11] = Math.max(0, currentContentInsetEnd - iD2);
        if (shouldLayout(this.mExpandedActionView)) {
            iMax4 += measureChildCollapseMargins(this.mExpandedActionView, i9, iMax4, i10, 0, iArr);
            iMax = Math.max(iMax, e(this.mExpandedActionView) + this.mExpandedActionView.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.mExpandedActionView.getMeasuredState());
        }
        if (shouldLayout(this.mLogoView)) {
            iMax4 += measureChildCollapseMargins(this.mLogoView, i9, iMax4, i10, 0, iArr);
            iMax = Math.max(iMax, e(this.mLogoView) + this.mLogoView.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.mLogoView.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (((t3) childAt.getLayoutParams()).mViewType == 0 && shouldLayout(childAt)) {
                iMax4 += measureChildCollapseMargins(childAt, i9, iMax4, i10, 0, iArr);
                iMax = Math.max(iMax, e(childAt) + childAt.getMeasuredHeight());
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
            }
        }
        int i14 = this.mTitleMarginTop + this.mTitleMarginBottom;
        int i15 = this.mTitleMarginStart + this.mTitleMarginEnd;
        if (shouldLayout(this.mTitleTextView)) {
            measureChildCollapseMargins(this.mTitleTextView, i9, iMax4 + i15, i10, i14, iArr);
            int iD3 = d(this.mTitleTextView) + this.mTitleTextView.getMeasuredWidth();
            iE = e(this.mTitleTextView) + this.mTitleTextView.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.mTitleTextView.getMeasuredState());
            iMax2 = iD3;
        } else {
            iE = 0;
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            iMax2 = 0;
        }
        if (shouldLayout(this.mSubtitleTextView)) {
            iMax2 = Math.max(iMax2, measureChildCollapseMargins(this.mSubtitleTextView, i9, iMax4 + i15, i10, iE + i14, iArr));
            iE += e(this.mSubtitleTextView) + this.mSubtitleTextView.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.mSubtitleTextView.getMeasuredState());
        }
        int iMax5 = Math.max(iMax, iE);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop() + iMax5;
        int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingRight + iMax4 + iMax2, getSuggestedMinimumWidth()), i9, (-16777216) & iCombineMeasuredStates2);
        int iResolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i10, iCombineMeasuredStates2 << 16);
        if (!this.mCollapsible) {
            i12 = iResolveSizeAndState2;
            break;
        }
        int childCount2 = getChildCount();
        for (int i16 = 0; i16 < childCount2; i16++) {
            View childAt2 = getChildAt(i16);
            if (shouldLayout(childAt2) && childAt2.getMeasuredWidth() > 0 && childAt2.getMeasuredHeight() > 0) {
                i12 = iResolveSizeAndState2;
                break;
            }
        }
        setMeasuredDimension(iResolveSizeAndState, i12);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        ActionMenuView actionMenuView = this.mMenuView;
        MenuBuilder menuBuilderPeekMenu = actionMenuView != null ? actionMenuView.peekMenu() : null;
        int i9 = savedState.f683a;
        if (i9 != 0 && this.mExpandedMenuPresenter != null && menuBuilderPeekMenu != null && (menuItemFindItem = menuBuilderPeekMenu.findItem(i9)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (savedState.f684b) {
            removeCallbacks(this.mShowOverflowMenuRunnable);
            post(this.mShowOverflowMenuRunnable);
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i9) {
        super.onRtlPropertiesChanged(i9);
        c();
        m2 m2Var = this.mContentInsets;
        boolean z10 = i9 == 1;
        if (z10 == m2Var.f814g) {
            return;
        }
        m2Var.f814g = z10;
        if (!m2Var.f815h) {
            m2Var.f810a = m2Var.f812e;
            m2Var.f811b = m2Var.f813f;
            return;
        }
        if (z10) {
            int i10 = m2Var.d;
            if (i10 == Integer.MIN_VALUE) {
                i10 = m2Var.f812e;
            }
            m2Var.f810a = i10;
            int i11 = m2Var.c;
            if (i11 == Integer.MIN_VALUE) {
                i11 = m2Var.f813f;
            }
            m2Var.f811b = i11;
            return;
        }
        int i12 = m2Var.c;
        if (i12 == Integer.MIN_VALUE) {
            i12 = m2Var.f812e;
        }
        m2Var.f810a = i12;
        int i13 = m2Var.d;
        if (i13 == Integer.MIN_VALUE) {
            i13 = m2Var.f813f;
        }
        m2Var.f811b = i13;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        MenuItemImpl menuItemImpl;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        s3 s3Var = this.mExpandedMenuPresenter;
        if (s3Var != null && (menuItemImpl = s3Var.f874b) != null) {
            savedState.f683a = menuItemImpl.getItemId();
        }
        savedState.f684b = isOverflowMenuShowing();
        return savedState;
    }

    @Override // android.view.View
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

    public void removeChildrenForExpandedActionView() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (((t3) childAt.getLayoutParams()).mViewType != 2 && childAt != this.mMenuView) {
                removeViewAt(childCount);
                this.mHiddenViews.add(childAt);
            }
        }
    }

    public void removeMenuProvider(androidx.core.view.q qVar) {
        this.mMenuHostHelper.a();
    }

    public void setBackInvokedCallbackEnabled(boolean z10) {
        if (this.mBackInvokedCallbackEnabled != z10) {
            this.mBackInvokedCallbackEnabled = z10;
            updateBackInvokedCallbackState();
        }
    }

    public void setCollapseContentDescription(int i9) {
        setCollapseContentDescription(i9 != 0 ? getContext().getText(i9) : null);
    }

    public void setCollapseIcon(int i9) {
        setCollapseIcon(hg.c.s(getContext(), i9));
    }

    public void setCollapsible(boolean z10) {
        this.mCollapsible = z10;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i9) {
        if (i9 < 0) {
            i9 = Integer.MIN_VALUE;
        }
        if (i9 != this.mContentInsetEndWithActions) {
            this.mContentInsetEndWithActions = i9;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i9) {
        if (i9 < 0) {
            i9 = Integer.MIN_VALUE;
        }
        if (i9 != this.mContentInsetStartWithNavigation) {
            this.mContentInsetStartWithNavigation = i9;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetsAbsolute(int i9, int i10) {
        c();
        m2 m2Var = this.mContentInsets;
        m2Var.f815h = false;
        if (i9 != Integer.MIN_VALUE) {
            m2Var.f812e = i9;
            m2Var.f810a = i9;
        }
        if (i10 != Integer.MIN_VALUE) {
            m2Var.f813f = i10;
            m2Var.f811b = i10;
        }
    }

    public void setContentInsetsRelative(int i9, int i10) {
        c();
        this.mContentInsets.a(i9, i10);
    }

    public void setLogo(int i9) {
        setLogo(hg.c.s(getContext(), i9));
    }

    public void setLogoDescription(int i9) {
        setLogoDescription(getContext().getText(i9));
    }

    public void setMenu(MenuBuilder menuBuilder, o oVar) {
        if (menuBuilder == null && this.mMenuView == null) {
            return;
        }
        ensureMenuView();
        MenuBuilder menuBuilderPeekMenu = this.mMenuView.peekMenu();
        if (menuBuilderPeekMenu == menuBuilder) {
            return;
        }
        if (menuBuilderPeekMenu != null) {
            menuBuilderPeekMenu.removeMenuPresenter(this.mOuterActionMenuPresenter);
            menuBuilderPeekMenu.removeMenuPresenter(this.mExpandedMenuPresenter);
        }
        if (this.mExpandedMenuPresenter == null) {
            this.mExpandedMenuPresenter = new s3(this);
        }
        oVar.f827i = true;
        if (menuBuilder != null) {
            menuBuilder.addMenuPresenter(oVar, this.mPopupContext);
            menuBuilder.addMenuPresenter(this.mExpandedMenuPresenter, this.mPopupContext);
        } else {
            oVar.initForMenu(this.mPopupContext, null);
            this.mExpandedMenuPresenter.initForMenu(this.mPopupContext, null);
            oVar.updateMenuView(true);
            this.mExpandedMenuPresenter.updateMenuView(true);
        }
        this.mMenuView.setPopupTheme(this.mPopupTheme);
        this.mMenuView.setPresenter(oVar);
        this.mOuterActionMenuPresenter = oVar;
        updateBackInvokedCallbackState();
    }

    public void setMenuCallbacks(MenuPresenter.Callback callback, MenuBuilder.Callback callback2) {
        this.mActionMenuPresenterCallback = callback;
        this.mMenuBuilderCallback = callback2;
        ActionMenuView actionMenuView = this.mMenuView;
        if (actionMenuView != null) {
            actionMenuView.setMenuCallbacks(callback, callback2);
        }
    }

    public void setNavigationContentDescription(int i9) {
        setNavigationContentDescription(i9 != 0 ? getContext().getText(i9) : null);
    }

    public void setNavigationIcon(int i9) {
        setNavigationIcon(hg.c.s(getContext(), i9));
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        ensureNavButtonView();
        this.mNavButtonView.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(u3 u3Var) {
        this.mOnMenuItemClickListener = u3Var;
    }

    public void setOverflowIcon(Drawable drawable) {
        ensureMenu();
        this.mMenuView.setOverflowIcon(drawable);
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

    public void setSubtitle(int i9) {
        setSubtitle(getContext().getText(i9));
    }

    public void setSubtitleTextAppearance(Context context, int i9) {
        this.mSubtitleTextAppearance = i9;
        TextView textView = this.mSubtitleTextView;
        if (textView != null) {
            textView.setTextAppearance(context, i9);
        }
    }

    public void setSubtitleTextColor(int i9) {
        setSubtitleTextColor(ColorStateList.valueOf(i9));
    }

    public void setTitle(int i9) {
        setTitle(getContext().getText(i9));
    }

    public void setTitleMargin(int i9, int i10, int i11, int i12) {
        this.mTitleMarginStart = i9;
        this.mTitleMarginTop = i10;
        this.mTitleMarginEnd = i11;
        this.mTitleMarginBottom = i12;
        requestLayout();
    }

    public void setTitleMarginBottom(int i9) {
        this.mTitleMarginBottom = i9;
        requestLayout();
    }

    public void setTitleMarginEnd(int i9) {
        this.mTitleMarginEnd = i9;
        requestLayout();
    }

    public void setTitleMarginStart(int i9) {
        this.mTitleMarginStart = i9;
        requestLayout();
    }

    public void setTitleMarginTop(int i9) {
        this.mTitleMarginTop = i9;
        requestLayout();
    }

    public void setTitleTextAppearance(Context context, int i9) {
        this.mTitleTextAppearance = i9;
        TextView textView = this.mTitleTextView;
        if (textView != null) {
            textView.setTextAppearance(context, i9);
        }
    }

    public void setTitleTextColor(int i9) {
        setTitleTextColor(ColorStateList.valueOf(i9));
    }

    public final boolean shouldLayout(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    public boolean showOverflowMenu() {
        ActionMenuView actionMenuView = this.mMenuView;
        return actionMenuView != null && actionMenuView.showOverflowMenu();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001b  */
    public void updateBackInvokedCallbackState() {
        boolean z10;
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        OnBackInvokedDispatcher onBackInvokedDispatcherA = r3.a(this);
        if (!hasExpandedActionView() || onBackInvokedDispatcherA == null) {
            z10 = false;
        } else {
            WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
            if (androidx.core.view.h0.b(this) && this.mBackInvokedCallbackEnabled) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        if (z10 && this.mBackInvokedDispatcher == null) {
            if (this.mBackInvokedCallback == null) {
                this.mBackInvokedCallback = r3.b(new o3(this, 0));
            }
            r3.c(onBackInvokedDispatcherA, this.mBackInvokedCallback);
            this.mBackInvokedDispatcher = onBackInvokedDispatcherA;
            return;
        }
        if (z10 || (onBackInvokedDispatcher = this.mBackInvokedDispatcher) == null) {
            return;
        }
        r3.d(onBackInvokedDispatcher, this.mBackInvokedCallback);
        this.mBackInvokedDispatcher = null;
    }

    public Toolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.toolbarStyle);
    }

    @Override // android.view.ViewGroup
    public t3 generateDefaultLayoutParams() {
        return new t3(-2, -2);
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            ensureCollapseButtonView();
        }
        ImageButton imageButton = this.mCollapseButtonView;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            ensureCollapseButtonView();
            this.mCollapseButtonView.setImageDrawable(drawable);
        } else {
            ImageButton imageButton = this.mCollapseButtonView;
            if (imageButton != null) {
                imageButton.setImageDrawable(this.mCollapseIcon);
            }
        }
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            if (this.mLogoView == null) {
                this.mLogoView = new AppCompatImageView(getContext());
            }
            if (!f(this.mLogoView)) {
                b(this.mLogoView, true);
            }
        } else {
            ImageView imageView = this.mLogoView;
            if (imageView != null && f(imageView)) {
                removeView(this.mLogoView);
                this.mHiddenViews.remove(this.mLogoView);
            }
        }
        ImageView imageView2 = this.mLogoView;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence) && this.mLogoView == null) {
            this.mLogoView = new AppCompatImageView(getContext());
        }
        ImageView imageView = this.mLogoView;
        if (imageView != null) {
            imageView.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            ensureNavButtonView();
        }
        ImageButton imageButton = this.mNavButtonView;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
            z3.a(this.mNavButtonView, charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            ensureNavButtonView();
            if (!f(this.mNavButtonView)) {
                b(this.mNavButtonView, true);
            }
        } else {
            ImageButton imageButton = this.mNavButtonView;
            if (imageButton != null && f(imageButton)) {
                removeView(this.mNavButtonView);
                this.mHiddenViews.remove(this.mNavButtonView);
            }
        }
        ImageButton imageButton2 = this.mNavButtonView;
        if (imageButton2 != null) {
            imageButton2.setImageDrawable(drawable);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.mSubtitleTextView;
            if (textView != null && f(textView)) {
                removeView(this.mSubtitleTextView);
                this.mHiddenViews.remove(this.mSubtitleTextView);
            }
        } else {
            if (this.mSubtitleTextView == null) {
                Context context = getContext();
                AppCompatTextView appCompatTextView = new AppCompatTextView(context);
                this.mSubtitleTextView = appCompatTextView;
                appCompatTextView.setSingleLine();
                this.mSubtitleTextView.setEllipsize(TextUtils.TruncateAt.END);
                int i9 = this.mSubtitleTextAppearance;
                if (i9 != 0) {
                    this.mSubtitleTextView.setTextAppearance(context, i9);
                }
                ColorStateList colorStateList = this.mSubtitleTextColor;
                if (colorStateList != null) {
                    this.mSubtitleTextView.setTextColor(colorStateList);
                }
            }
            if (!f(this.mSubtitleTextView)) {
                b(this.mSubtitleTextView, true);
            }
        }
        TextView textView2 = this.mSubtitleTextView;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.mSubtitleText = charSequence;
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.mSubtitleTextColor = colorStateList;
        TextView textView = this.mSubtitleTextView;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.mTitleTextView;
            if (textView != null && f(textView)) {
                removeView(this.mTitleTextView);
                this.mHiddenViews.remove(this.mTitleTextView);
            }
        } else {
            if (this.mTitleTextView == null) {
                Context context = getContext();
                AppCompatTextView appCompatTextView = new AppCompatTextView(context);
                this.mTitleTextView = appCompatTextView;
                appCompatTextView.setSingleLine();
                this.mTitleTextView.setEllipsize(TextUtils.TruncateAt.END);
                int i9 = this.mTitleTextAppearance;
                if (i9 != 0) {
                    this.mTitleTextView.setTextAppearance(context, i9);
                }
                ColorStateList colorStateList = this.mTitleTextColor;
                if (colorStateList != null) {
                    this.mTitleTextView.setTextColor(colorStateList);
                }
            }
            if (!f(this.mTitleTextView)) {
                b(this.mTitleTextView, true);
            }
        }
        TextView textView2 = this.mTitleTextView;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.mTitleText = charSequence;
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.mTitleTextColor = colorStateList;
        TextView textView = this.mTitleTextView;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public Toolbar(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.mGravity = 8388627;
        this.mTempViews = new ArrayList<>();
        this.mHiddenViews = new ArrayList<>();
        this.mTempMargins = new int[2];
        this.mMenuHostHelper = new androidx.core.view.o(new o3(this, 1));
        this.mProvidedMenuItems = new ArrayList<>();
        this.mMenuViewItemClickListener = new p3(this);
        this.mShowOverflowMenuRunnable = new q1(this, 1);
        Context context2 = getContext();
        int[] iArr = R$styleable.Toolbar;
        n3 n3VarF = n3.f(context2, attributeSet, iArr, i9, 0);
        WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
        androidx.core.view.q0.c(this, context, iArr, attributeSet, n3VarF.f820b, i9, 0);
        int i10 = R$styleable.Toolbar_titleTextAppearance;
        TypedArray typedArray = n3VarF.f820b;
        this.mTitleTextAppearance = typedArray.getResourceId(i10, 0);
        this.mSubtitleTextAppearance = typedArray.getResourceId(R$styleable.Toolbar_subtitleTextAppearance, 0);
        this.mGravity = typedArray.getInteger(R$styleable.Toolbar_android_gravity, this.mGravity);
        this.mButtonGravity = typedArray.getInteger(R$styleable.Toolbar_buttonGravity, 48);
        int dimensionPixelOffset = typedArray.getDimensionPixelOffset(R$styleable.Toolbar_titleMargin, 0);
        int i11 = R$styleable.Toolbar_titleMargins;
        dimensionPixelOffset = typedArray.hasValue(i11) ? typedArray.getDimensionPixelOffset(i11, dimensionPixelOffset) : dimensionPixelOffset;
        this.mTitleMarginBottom = dimensionPixelOffset;
        this.mTitleMarginTop = dimensionPixelOffset;
        this.mTitleMarginEnd = dimensionPixelOffset;
        this.mTitleMarginStart = dimensionPixelOffset;
        int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(R$styleable.Toolbar_titleMarginStart, -1);
        if (dimensionPixelOffset2 >= 0) {
            this.mTitleMarginStart = dimensionPixelOffset2;
        }
        int dimensionPixelOffset3 = typedArray.getDimensionPixelOffset(R$styleable.Toolbar_titleMarginEnd, -1);
        if (dimensionPixelOffset3 >= 0) {
            this.mTitleMarginEnd = dimensionPixelOffset3;
        }
        int dimensionPixelOffset4 = typedArray.getDimensionPixelOffset(R$styleable.Toolbar_titleMarginTop, -1);
        if (dimensionPixelOffset4 >= 0) {
            this.mTitleMarginTop = dimensionPixelOffset4;
        }
        int dimensionPixelOffset5 = typedArray.getDimensionPixelOffset(R$styleable.Toolbar_titleMarginBottom, -1);
        if (dimensionPixelOffset5 >= 0) {
            this.mTitleMarginBottom = dimensionPixelOffset5;
        }
        this.mMaxButtonHeight = typedArray.getDimensionPixelSize(R$styleable.Toolbar_maxButtonHeight, -1);
        int dimensionPixelOffset6 = typedArray.getDimensionPixelOffset(R$styleable.Toolbar_contentInsetStart, Integer.MIN_VALUE);
        int dimensionPixelOffset7 = typedArray.getDimensionPixelOffset(R$styleable.Toolbar_contentInsetEnd, Integer.MIN_VALUE);
        int dimensionPixelSize = typedArray.getDimensionPixelSize(R$styleable.Toolbar_contentInsetLeft, 0);
        int dimensionPixelSize2 = typedArray.getDimensionPixelSize(R$styleable.Toolbar_contentInsetRight, 0);
        c();
        m2 m2Var = this.mContentInsets;
        m2Var.f815h = false;
        if (dimensionPixelSize != Integer.MIN_VALUE) {
            m2Var.f812e = dimensionPixelSize;
            m2Var.f810a = dimensionPixelSize;
        }
        if (dimensionPixelSize2 != Integer.MIN_VALUE) {
            m2Var.f813f = dimensionPixelSize2;
            m2Var.f811b = dimensionPixelSize2;
        }
        if (dimensionPixelOffset6 != Integer.MIN_VALUE || dimensionPixelOffset7 != Integer.MIN_VALUE) {
            m2Var.a(dimensionPixelOffset6, dimensionPixelOffset7);
        }
        this.mContentInsetStartWithNavigation = typedArray.getDimensionPixelOffset(R$styleable.Toolbar_contentInsetStartWithNavigation, Integer.MIN_VALUE);
        this.mContentInsetEndWithActions = typedArray.getDimensionPixelOffset(R$styleable.Toolbar_contentInsetEndWithActions, Integer.MIN_VALUE);
        this.mCollapseIcon = n3VarF.b(R$styleable.Toolbar_collapseIcon);
        this.mCollapseDescription = typedArray.getText(R$styleable.Toolbar_collapseContentDescription);
        CharSequence text = typedArray.getText(R$styleable.Toolbar_title);
        if (!TextUtils.isEmpty(text)) {
            setTitle(text);
        }
        CharSequence text2 = typedArray.getText(R$styleable.Toolbar_subtitle);
        if (!TextUtils.isEmpty(text2)) {
            setSubtitle(text2);
        }
        this.mPopupContext = getContext();
        setPopupTheme(typedArray.getResourceId(R$styleable.Toolbar_popupTheme, 0));
        Drawable drawableB = n3VarF.b(R$styleable.Toolbar_navigationIcon);
        if (drawableB != null) {
            setNavigationIcon(drawableB);
        }
        CharSequence text3 = typedArray.getText(R$styleable.Toolbar_navigationContentDescription);
        if (!TextUtils.isEmpty(text3)) {
            setNavigationContentDescription(text3);
        }
        Drawable drawableB2 = n3VarF.b(R$styleable.Toolbar_logo);
        if (drawableB2 != null) {
            setLogo(drawableB2);
        }
        CharSequence text4 = typedArray.getText(R$styleable.Toolbar_logoDescription);
        if (!TextUtils.isEmpty(text4)) {
            setLogoDescription(text4);
        }
        int i12 = R$styleable.Toolbar_titleTextColor;
        if (typedArray.hasValue(i12)) {
            setTitleTextColor(n3VarF.a(i12));
        }
        int i13 = R$styleable.Toolbar_subtitleTextColor;
        if (typedArray.hasValue(i13)) {
            setSubtitleTextColor(n3VarF.a(i13));
        }
        int i14 = R$styleable.Toolbar_menu;
        if (typedArray.hasValue(i14)) {
            inflateMenu(typedArray.getResourceId(i14, 0));
        }
        n3VarF.g();
    }

    @Override // android.view.ViewGroup
    public t3 generateLayoutParams(AttributeSet attributeSet) {
        return new t3(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public t3 generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof t3) {
            return new t3((t3) layoutParams);
        }
        if (layoutParams instanceof androidx.appcompat.app.a) {
            return new t3((androidx.appcompat.app.a) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new t3((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new t3(layoutParams);
    }

    public void addMenuProvider(androidx.core.view.q qVar, androidx.lifecycle.y yVar) {
        androidx.core.view.o oVar = this.mMenuHostHelper;
        oVar.f1403b.add(null);
        oVar.f1402a.run();
        androidx.lifecycle.r lifecycle = yVar.getLifecycle();
        HashMap map = oVar.c;
        androidx.core.view.n nVar = (androidx.core.view.n) map.remove(qVar);
        if (nVar != null) {
            nVar.f1398a.b(nVar.f1399b);
            nVar.f1399b = null;
        }
        map.put(qVar, new androidx.core.view.n(lifecycle, new androidx.core.view.m(oVar, 0)));
    }

    @SuppressLint({"LambdaLast"})
    public void addMenuProvider(androidx.core.view.q qVar, androidx.lifecycle.y yVar, Lifecycle$State lifecycle$State) {
        androidx.core.view.o oVar = this.mMenuHostHelper;
        oVar.getClass();
        androidx.lifecycle.r lifecycle = yVar.getLifecycle();
        HashMap map = oVar.c;
        androidx.core.view.n nVar = (androidx.core.view.n) map.remove(qVar);
        if (nVar != null) {
            nVar.f1398a.b(nVar.f1399b);
            nVar.f1399b = null;
        }
        map.put(qVar, new androidx.core.view.n(lifecycle, new androidx.core.view.l(0, oVar, lifecycle$State)));
    }
}
