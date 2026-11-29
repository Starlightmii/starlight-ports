package com.coui.appcompat.toolbar;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.widget.x3;
import com.support.toolbar.R$dimen;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"RestrictedApi"})
public class COUIActionMenuItemView extends ActionMenuItemView {
    private static final String TAG = "COUIActionMenuItem";
    private ToolbarMaterialEffectDelegate mEffectDelegate;
    private int mIconMenuMinHeight;
    private int mIconMenuMinWidth;
    private boolean mIfInBlurWindow;
    private boolean mIsText;
    private int mMarginEnd;
    private l5.b mMaskRippleDrawable;
    private boolean mMaterialEffectEnabled;
    private boolean mMaterialEffectOsSupported;
    private int mPaddingHorizontal;
    private int mPaddingVertical;
    private int mTextMenuItemMaxWidth;
    private int mTextMenuItemMinWidth;
    private int mTextPaddingHorizontal;
    private int mTextPaddingVertical;

    public COUIActionMenuItemView(Context context) {
        this(context, null);
    }

    private void configMenuIconBackground() {
        l5.b bVar = new l5.b(getContext());
        this.mMaskRippleDrawable = bVar;
        bVar.i(l5.b.h(getContext(), 0));
        setBackground(this.mMaskRippleDrawable);
        setForceDarkAllowed(false);
    }

    private void ensureEffectDelegate() {
        if (this.mEffectDelegate == null && hasVisualContent(getItemData())) {
            this.mEffectDelegate = ToolbarMaterialEffectDelegate.forMenuItem(this);
        }
    }

    private boolean hasVisualContent(MenuItemImpl menuItemImpl) {
        return (menuItemImpl != null && menuItemImpl.getIcon() != null) || (TextUtils.getTrimmedLength(getText()) > 0 || (menuItemImpl != null && !TextUtils.isEmpty(menuItemImpl.getTitle())));
    }

    private void setReflectField(Class cls, Object obj, String str, Object obj2) {
        try {
            Field declaredField = cls.getDeclaredField(str);
            declaredField.setAccessible(true);
            declaredField.set(obj, obj2);
        } catch (Exception e10) {
            Log.e(TAG, "setReflectField error: " + e10.getMessage());
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate = this.mEffectDelegate;
        if (toolbarMaterialEffectDelegate != null) {
            toolbarMaterialEffectDelegate.drawSpotLight(canvas);
        }
    }

    @Override // androidx.appcompat.view.menu.ActionMenuItemView, android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "android.widget.Button";
    }

    @Override // androidx.appcompat.view.menu.ActionMenuItemView, androidx.appcompat.view.menu.MenuView.ItemView
    public void initialize(MenuItemImpl menuItemImpl, int i7) {
        super.initialize(menuItemImpl, i7);
        boolean z10 = menuItemImpl.getIcon() == null;
        this.mIsText = z10;
        if (z10) {
            setMaxWidth(this.mTextMenuItemMaxWidth);
            if (this.mMaterialEffectOsSupported) {
                setReflectField(ActionMenuItemView.class, this, "mMinWidth", Integer.valueOf(this.mTextMenuItemMinWidth));
                int i10 = this.mTextPaddingHorizontal;
                setPadding(i10, 0, i10, 0);
            } else {
                x1.j.n(this);
            }
        } else {
            setReflectField(ActionMenuItemView.class, this, "mMinWidth", Integer.valueOf(this.mIconMenuMinWidth));
            int i11 = this.mPaddingHorizontal;
            int i12 = this.mPaddingVertical;
            setPadding(i11, i12, i11, i12);
            if (!this.mMaterialEffectOsSupported) {
                configMenuIconBackground();
            }
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (this.mMaterialEffectOsSupported) {
            setGravity(17);
            ensureEffectDelegate();
        } else {
            layoutParams.height = this.mIsText ? -2 : -1;
        }
        if (!this.mIsText && (layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            ((ViewGroup.MarginLayoutParams) layoutParams).setMarginEnd(this.mMarginEnd);
        }
        setLayoutParams(layoutParams);
    }

    public boolean isTextMenuItem() {
        return this.mIsText;
    }

    @Override // android.widget.TextView, android.view.View
    public void jumpDrawablesToCurrentState() {
    }

    @Override // androidx.appcompat.view.menu.ActionMenuItemView, android.widget.TextView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        MenuItemImpl itemData = getItemData();
        if (itemData == null || itemData.getIcon() == null) {
            return;
        }
        this.mMarginEnd = getContext().createConfigurationContext(configuration).getResources().getDimensionPixelSize(R$dimen.coui_action_menu_item_view_margin_end);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).setMarginEnd(this.mMarginEnd);
        }
        x3.a(this, null);
    }

    @Override // androidx.appcompat.view.menu.ActionMenuItemView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int i7, int i10) {
        super.onMeasure(i7, i10);
        if (this.mMaterialEffectOsSupported) {
            int mode = View.MeasureSpec.getMode(i10);
            int size = View.MeasureSpec.getSize(i10);
            int measuredHeight = getMeasuredHeight();
            int iMin = mode == Integer.MIN_VALUE ? Math.min(size, this.mIconMenuMinHeight) : this.mIconMenuMinHeight;
            if (mode == 1073741824 || this.mIconMenuMinHeight <= 0 || measuredHeight >= iMin) {
                return;
            }
            setMeasuredDimension(getMeasuredWidth(), iMin);
        }
    }

    public void refresh() {
        l5.b bVar = this.mMaskRippleDrawable;
        if (bVar != null) {
            bVar.a(getContext());
        }
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate = this.mEffectDelegate;
        if (toolbarMaterialEffectDelegate != null) {
            toolbarMaterialEffectDelegate.refreshRipple(getContext());
        }
    }

    @Override // androidx.appcompat.view.menu.ActionMenuItemView, androidx.appcompat.view.menu.MenuView.ItemView
    public void setIcon(Drawable drawable) {
        super.setIcon(drawable);
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate = this.mEffectDelegate;
        if (toolbarMaterialEffectDelegate != null) {
            toolbarMaterialEffectDelegate.setEnabled(hasVisualContent(getItemData()));
        }
        x3.a(this, null);
    }

    public void setIfInBlurWindow(boolean z10) {
        if (this.mIfInBlurWindow != z10) {
            this.mIfInBlurWindow = z10;
            if (x1.d.v(getContext()) || !hasVisualContent(getItemData())) {
                return;
            }
            if (this.mIfInBlurWindow) {
                setBackgroundColor(-1);
            } else {
                setBackgroundColor(0);
            }
            ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate = this.mEffectDelegate;
            if (toolbarMaterialEffectDelegate != null) {
                toolbarMaterialEffectDelegate.setBlurOn(!this.mIfInBlurWindow);
            }
        }
    }

    public void setItemWithGap(boolean z10) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (!this.mIsText && (layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            if (z10) {
                ((ViewGroup.MarginLayoutParams) layoutParams).setMarginEnd(this.mMarginEnd);
            } else {
                ((ViewGroup.MarginLayoutParams) layoutParams).setMarginEnd(0);
            }
        }
        setLayoutParams(layoutParams);
    }

    public void setMaterialEffectsEnabled(boolean z10) {
        if (this.mMaterialEffectEnabled != z10) {
            this.mMaterialEffectEnabled = z10;
            ensureEffectDelegate();
            ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate = this.mEffectDelegate;
            if (toolbarMaterialEffectDelegate != null) {
                toolbarMaterialEffectDelegate.setBlurOn(z10 && !this.mIfInBlurWindow);
                this.mEffectDelegate.setStrokeOn(z10);
            }
        }
    }

    @Override // androidx.appcompat.view.menu.ActionMenuItemView, androidx.appcompat.view.menu.MenuView.ItemView
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate = this.mEffectDelegate;
        if (toolbarMaterialEffectDelegate != null) {
            toolbarMaterialEffectDelegate.setEnabled(hasVisualContent(getItemData()));
        }
        x3.a(this, null);
    }

    public COUIActionMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUIActionMenuItemView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.mMaterialEffectEnabled = true;
        this.mIfInBlurWindow = false;
        this.mMaterialEffectOsSupported = false;
        this.mPaddingHorizontal = context.getResources().getDimensionPixelSize(R$dimen.coui_toolbar_menu_bg_padding_horizontal);
        this.mPaddingVertical = context.getResources().getDimensionPixelSize(R$dimen.coui_toolbar_menu_bg_padding_vertical);
        this.mTextPaddingHorizontal = context.getResources().getDimensionPixelSize(R$dimen.coui_toolbar_text_menu_bg_padding_horizontal);
        this.mTextPaddingVertical = context.getResources().getDimensionPixelSize(R$dimen.coui_toolbar_text_menu_bg_padding_vertical);
        this.mMarginEnd = context.getResources().getDimensionPixelSize(R$dimen.coui_action_menu_item_view_margin_end);
        this.mIconMenuMinWidth = context.getResources().getDimensionPixelSize(R$dimen.coui_action_menu_item_min_width);
        this.mIconMenuMinHeight = context.getResources().getDimensionPixelSize(R$dimen.coui_action_menu_item_min_height);
        this.mTextMenuItemMinWidth = context.getResources().getDimensionPixelSize(R$dimen.coui_action_text_menu_item_min_width);
        this.mTextMenuItemMaxWidth = context.getResources().getDimensionPixelSize(R$dimen.coui_action_bar_text_menu_item_max_width);
        this.mMaterialEffectOsSupported = ToolbarMaterialHelper.isMaterialEffectOsSupported();
    }
}
