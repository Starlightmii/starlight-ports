package com.coui.appcompat.panel;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.coui.appcompat.buttonBar.COUIButtonBarLayout;
import com.support.panel.R$dimen;
import com.support.panel.R$drawable;
import com.support.panel.R$id;
import pa.e;
import x4.g0;

/* JADX INFO: loaded from: classes.dex */
public class COUIPanelContentLayout extends LinearLayout implements g0 {
    private static final Rect PANEL_OUTSETS = new Rect();
    private COUIPanelPressHelper mCOUIPanelPressHelper;
    private Rect mDisplayFrame;
    private boolean mIsLayoutAtMaxHeight;
    public boolean mIsTurnOnAnim;
    private int mPaddingBottomTemp;
    private final int mPanelHorizontalPadding;
    private boolean mPopupRuleEnable;

    public COUIPanelContentLayout(Context context) {
        this(context, null);
    }

    private int getNavigationBarHeight(WindowInsets windowInsets, Configuration configuration) {
        if (windowInsets != null) {
            return windowInsets.getInsets(WindowInsets.Type.navigationBars()).bottom;
        }
        int identifier = getContext().getResources().getIdentifier("navigation_bar_height", "dimen", "android");
        return configuration != null ? getContext().createConfigurationContext(configuration).getResources().getDimensionPixelSize(identifier) : getContext().getResources().getDimensionPixelSize(identifier);
    }

    private void initButton(Button button, String str, View.OnClickListener onClickListener) {
        if (button != null) {
            if (TextUtils.isEmpty(str)) {
                button.setVisibility(8);
                return;
            }
            button.setVisibility(0);
            button.setText(str);
            button.setOnClickListener(onClickListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$setDragViewPressAnim$0(View view, boolean z10, View view2, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            if (view != null) {
                view.setVisibility(0);
            }
            if (z10) {
                this.mIsTurnOnAnim = true;
                this.mCOUIPanelPressHelper.startAnim(view);
            }
        }
        return true;
    }

    private void setSpecifyViewPaddingButton(boolean z10, int i7) {
        View viewFindViewById = getRootView().findViewById(R$id.coui_need_set_paddingbottom_id);
        if (viewFindViewById != null) {
            if (!z10) {
                if (this.mPaddingBottomTemp != -1) {
                    viewFindViewById.setPadding(viewFindViewById.getPaddingStart(), viewFindViewById.getPaddingTop(), viewFindViewById.getPaddingEnd(), this.mPaddingBottomTemp);
                    this.mPaddingBottomTemp = -1;
                    return;
                }
                return;
            }
            if (i7 > 0) {
                if (this.mPaddingBottomTemp == -1) {
                    this.mPaddingBottomTemp = viewFindViewById.getPaddingBottom();
                    viewFindViewById.setPadding(viewFindViewById.getPaddingStart(), viewFindViewById.getPaddingTop(), viewFindViewById.getPaddingEnd(), i7 + this.mPaddingBottomTemp);
                    return;
                }
                return;
            }
            if (this.mPaddingBottomTemp != -1) {
                viewFindViewById.setPadding(viewFindViewById.getPaddingStart(), viewFindViewById.getPaddingTop(), viewFindViewById.getPaddingEnd(), this.mPaddingBottomTemp);
                this.mPaddingBottomTemp = -1;
            }
        }
    }

    public void addContentView(View view) {
        LinearLayout linearLayout;
        if (view == null || (linearLayout = (LinearLayout) findViewById(R$id.panel_content)) == null) {
            return;
        }
        linearLayout.setClipChildren(false);
        linearLayout.addView(view, new LinearLayout.LayoutParams(-1, -1));
    }

    public void dragBgEndAnim() {
        this.mCOUIPanelPressHelper.endAnim(findViewById(R$id.tv_drag_press_bg));
    }

    @Override // x4.g0
    public int getBarrierDirection() {
        return 4;
    }

    public COUIButtonBarLayout getBtnBarLayout() {
        return (COUIButtonBarLayout) findViewById(R$id.bottom_bar);
    }

    @Override // x4.g0
    public Rect getDisplayFrame() {
        if (this.mDisplayFrame == null) {
            this.mDisplayFrame = new Rect();
        }
        getGlobalVisibleRect(this.mDisplayFrame);
        Rect rect = this.mDisplayFrame;
        int i7 = rect.left;
        int i10 = this.mPanelHorizontalPadding;
        rect.left = i7 + i10;
        rect.right -= i10;
        return rect;
    }

    public View getDivider() {
        return findViewById(R$id.divider_line);
    }

    public View getDragBgView() {
        return findViewById(R$id.tv_drag_press_bg);
    }

    public ImageView getDragView() {
        return (ImageView) findViewById(R$id.drag_img);
    }

    public FrameLayout getDrawLayout() {
        return (FrameLayout) findViewById(R$id.drag_layout);
    }

    public boolean getLayoutAtMaxHeight() {
        return this.mIsLayoutAtMaxHeight;
    }

    public int getMaxHeight() {
        return COUIPanelMultiWindowUtils.getPanelMaxHeight(getContext(), null);
    }

    @Override // x4.g0
    public Rect getOutsets() {
        return PANEL_OUTSETS;
    }

    public COUIPanelBarView getPanelBarView() {
        return (COUIPanelBarView) findViewById(R$id.panel_drag_bar);
    }

    @Override // x4.g0
    public boolean getPopupMenuRuleEnabled() {
        return this.mPopupRuleEnable;
    }

    @Override // x4.g0
    public int getType() {
        return 2;
    }

    public void refresh() {
        findViewById(R$id.tv_drag_press_bg).setBackground(e.n(getContext(), R$drawable.coui_pannel_press_shadow_bg));
    }

    public void removeContentView() {
        ((LinearLayout) findViewById(R$id.panel_content)).removeAllViews();
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void removeDragViewPressAnim() {
        View viewFindViewById = findViewById(R$id.tv_drag_press_bg);
        if (viewFindViewById != null) {
            viewFindViewById.setOnTouchListener(null);
        }
    }

    public void setCenterButton(String str, View.OnClickListener onClickListener) {
        initButton((Button) findViewById(R.id.button3), str, onClickListener);
    }

    public void setDividerVisibility(boolean z10) {
        View viewFindViewById = findViewById(R$id.divider_line);
        if (z10) {
            viewFindViewById.setVisibility(0);
        } else {
            viewFindViewById.setVisibility(8);
        }
    }

    public void setDragViewDrawable(Drawable drawable) {
        if (drawable != null) {
            ((ImageView) findViewById(R$id.drag_img)).setImageDrawable(drawable);
        }
    }

    public void setDragViewDrawableTintColor(int i7) {
        ((AppCompatImageView) findViewById(R$id.drag_img)).getDrawable().setTint(i7);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void setDragViewPressAnim(final boolean z10) {
        final View viewFindViewById = findViewById(R$id.tv_drag_press_bg);
        if (viewFindViewById != null) {
            viewFindViewById.setOnTouchListener(null);
            viewFindViewById.setOnTouchListener(new View.OnTouchListener() { // from class: com.coui.appcompat.panel.c
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return this.f3392a.lambda$setDragViewPressAnim$0(viewFindViewById, z10, view, motionEvent);
                }
            });
        }
    }

    public void setLayoutAtMaxHeight(boolean z10) {
        this.mIsLayoutAtMaxHeight = z10;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            if (z10) {
                layoutParams.height = -1;
            } else {
                layoutParams.height = -2;
            }
            requestLayout();
        }
    }

    public void setLeftButton(String str, View.OnClickListener onClickListener) {
        initButton((Button) findViewById(R.id.button2), str, onClickListener);
    }

    @Deprecated
    public void setNavigationMargin(Configuration configuration, int i7, WindowInsets windowInsets) {
        setNavigationMargin(configuration, windowInsets, true, false);
    }

    public void setPopupMenuRuleEnabled(boolean z10) {
        this.mPopupRuleEnable = z10;
    }

    public void setRightButton(String str, View.OnClickListener onClickListener) {
        initButton((Button) findViewById(R.id.button1), str, onClickListener);
    }

    public void setUpBottomBar(boolean z10, String str, View.OnClickListener onClickListener, String str2, View.OnClickListener onClickListener2, String str3, View.OnClickListener onClickListener3) {
        setDividerVisibility(z10);
        COUIButtonBarLayout cOUIButtonBarLayout = (COUIButtonBarLayout) findViewById(R$id.bottom_bar);
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
            cOUIButtonBarLayout.setVisibility(8);
            return;
        }
        cOUIButtonBarLayout.setVisibility(0);
        cOUIButtonBarLayout.setVerButDividerVerMargin(getContext().getResources().getDimensionPixelOffset(R$dimen.coui_panel_bottom_bar_padding_top));
        cOUIButtonBarLayout.setVerButVerPadding(getContext().getResources().getDimensionPixelOffset(R$dimen.coui_panel_bottom_button_vertical_padding));
        cOUIButtonBarLayout.setVerPaddingBottom(getContext().getResources().getDimensionPixelOffset(R$dimen.coui_panel_bottom_bar_padding_bottom));
        cOUIButtonBarLayout.setVerButPaddingOffset(0);
        Button button = (Button) findViewById(R.id.button2);
        Button button2 = (Button) findViewById(R.id.button3);
        Button button3 = (Button) findViewById(R.id.button1);
        initButton(button, str, onClickListener);
        initButton(button2, str2, onClickListener2);
        initButton(button3, str3, onClickListener3);
    }

    public COUIPanelContentLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0043  */
    public void setNavigationMargin(Configuration configuration, WindowInsets windowInsets, boolean z10, boolean z11) {
        boolean zIsIsHandlePanel;
        boolean zIsDisplayInUpperWindow = COUIPanelMultiWindowUtils.isDisplayInUpperWindow(COUIPanelMultiWindowUtils.contextToActivity(getContext()));
        boolean zIsInMultiWindowMode = COUIPanelMultiWindowUtils.isInMultiWindowMode(COUIPanelMultiWindowUtils.contextToActivity(getContext()));
        boolean zIsSmallScreen = COUIPanelMultiWindowUtils.isSmallScreen(getContext(), null);
        int navigationBarHeight = getNavigationBarHeight(windowInsets, configuration);
        View viewFindViewById = getRootView().findViewById(R$id.coordinator);
        int i7 = 0;
        if (viewFindViewById != null) {
            View viewFindViewById2 = viewFindViewById.findViewById(com.support.appcompat.R$id.design_bottom_sheet);
            if (viewFindViewById2 instanceof COUIPanelPercentFrameLayout) {
                zIsIsHandlePanel = ((COUIPanelPercentFrameLayout) viewFindViewById2).isIsHandlePanel();
            } else {
                zIsIsHandlePanel = false;
            }
        } else {
            zIsIsHandlePanel = false;
        }
        if ((zIsDisplayInUpperWindow && zIsInMultiWindowMode) || zIsSmallScreen || zIsIsHandlePanel) {
            i7 = navigationBarHeight;
            navigationBarHeight = 0;
        }
        if (COUINavigationBarUtil.isGestureNavigation(getContext())) {
            COUIViewMarginUtil.setMargin(viewFindViewById, 3, navigationBarHeight);
            setSpecifyViewPaddingButton(z10, i7);
        } else if (z11) {
            setSpecifyViewPaddingButton(z10, i7);
        }
    }

    public COUIPanelContentLayout(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.mPopupRuleEnable = true;
        this.mCOUIPanelPressHelper = new COUIPanelPressHelper();
        this.mPanelHorizontalPadding = context.getResources().getDimensionPixelOffset(R$dimen.coui_bottom_sheet_content_horizontal_padding_with_card);
        this.mPaddingBottomTemp = -1;
    }
}
