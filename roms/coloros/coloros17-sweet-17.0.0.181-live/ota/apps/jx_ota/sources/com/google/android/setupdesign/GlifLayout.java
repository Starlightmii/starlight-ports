package com.google.android.setupdesign;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import com.google.android.setupcompat.PartnerCustomizationLayout;
import com.google.android.setupcompat.internal.TemplateLayout;
import com.google.android.setupcompat.partnerconfig.PartnerConfig;
import com.google.android.setupdesign.view.BottomScrollView;
import com.platform.usercenter.account.ams.trace.AcTraceConstant;
import java.util.Locale;
import s6.d;
import u6.c;
import x6.b;
import x6.e;
import x6.g;

/* JADX INFO: loaded from: classes.dex */
public class GlifLayout extends PartnerCustomizationLayout {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f5961g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f5962h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f5963i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ColorStateList f5964j;

    public GlifLayout(Context context) {
        this(context, 0);
    }

    @Override // com.google.android.setupcompat.PartnerCustomizationLayout, com.google.android.setupcompat.internal.TemplateLayout
    public ViewGroup a(int i9) {
        if (i9 == 0) {
            i9 = R$id.sud_layout_content;
        }
        return super.a(i9);
    }

    @Override // com.google.android.setupcompat.PartnerCustomizationLayout, com.google.android.setupcompat.internal.TemplateLayout
    public View g(LayoutInflater layoutInflater, int i9) {
        if (i9 == 0) {
            i9 = R$layout.sud_glif_template;
        }
        return d(layoutInflater, R$style.SudThemeGlif_Light, i9);
    }

    public ColorStateList getBackgroundBaseColor() {
        return this.f5964j;
    }

    public ColorStateList getHeaderColor() {
        TextView textViewA = ((x6.a) c(x6.a.class)).a();
        if (textViewA != null) {
            return textViewA.getTextColors();
        }
        return null;
    }

    public CharSequence getHeaderText() {
        TextView textViewA = ((x6.a) c(x6.a.class)).a();
        if (textViewA != null) {
            return textViewA.getText();
        }
        return null;
    }

    public TextView getHeaderTextView() {
        return ((x6.a) c(x6.a.class)).a();
    }

    public Drawable getIcon() {
        ImageView imageViewA = ((b) c(b.class)).a();
        if (imageViewA != null) {
            return imageViewA.getDrawable();
        }
        return null;
    }

    public ColorStateList getPrimaryColor() {
        return this.f5961g;
    }

    public ScrollView getScrollView() {
        View viewB = b(R$id.sud_scroll_view);
        if (viewB instanceof ScrollView) {
            return (ScrollView) viewB;
        }
        return null;
    }

    public final void m(AttributeSet attributeSet, int i9) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.SudGlifLayout, i9, 0);
        this.f5963i = l() && typedArrayObtainStyledAttributes.getBoolean(R$styleable.SudGlifLayout_sudUsePartnerHeavyTheme, false);
        i(x6.a.class, new x6.a(this, attributeSet, i9));
        i(b.class, new b(this, attributeSet, i9));
        i(e.class, new e(this));
        i(g.class, new g());
        ScrollView scrollView = getScrollView();
        if (scrollView != null && !(scrollView instanceof BottomScrollView)) {
            Log.w("ScrollViewDelegate", "Cannot set non-BottomScrollView. Found=" + scrollView);
        }
        ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(R$styleable.SudGlifLayout_sudColorPrimary);
        if (colorStateList != null) {
            setPrimaryColor(colorStateList);
        }
        if (this.f5963i) {
            getRootView().setBackgroundColor(com.google.android.setupcompat.partnerconfig.a.a(getContext()).c(getContext(), PartnerConfig.CONFIG_LAYOUT_BACKGROUND_COLOR));
        }
        setBackgroundBaseColor(typedArrayObtainStyledAttributes.getColorStateList(R$styleable.SudGlifLayout_sudBackgroundBaseColor));
        setBackgroundPatterned(typedArrayObtainStyledAttributes.getBoolean(R$styleable.SudGlifLayout_sudBackgroundPatterned, true));
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.SudGlifLayout_sudStickyHeader, 0);
        if (resourceId != 0) {
            ViewStub viewStub = (ViewStub) b(R$id.sud_layout_sticky_header);
            viewStub.setLayoutResource(resourceId);
            viewStub.inflate();
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void n() {
        int defaultColor;
        if (b(R$id.suc_layout_status) != null) {
            ColorStateList colorStateList = this.f5964j;
            if (colorStateList != null) {
                defaultColor = colorStateList.getDefaultColor();
            } else {
                ColorStateList colorStateList2 = this.f5961g;
                defaultColor = colorStateList2 != null ? colorStateList2.getDefaultColor() : 0;
            }
            ((d) c(d.class)).a(this.f5962h ? new c(defaultColor) : new ColorDrawable(defaultColor));
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0083  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c8  */
    @Override // android.view.View
    public final void onFinishInflate() {
        TextView textViewA;
        int i9;
        int i10;
        super.onFinishInflate();
        TextView textView = (TextView) b(R$id.sud_layout_description);
        if (textView != null && this.f5963i) {
            Context context = textView.getContext();
            int iC = com.google.android.setupcompat.partnerconfig.a.a(context).c(context, PartnerConfig.CONFIG_DESCRIPTION_TEXT_COLOR);
            if (iC != 0) {
                textView.setTextColor(iC);
            }
            int iC2 = com.google.android.setupcompat.partnerconfig.a.a(context).c(context, PartnerConfig.CONFIG_DESCRIPTION_LINK_TEXT_COLOR);
            if (iC2 != 0) {
                textView.setLinkTextColor(iC2);
            }
            float fD = com.google.android.setupcompat.partnerconfig.a.a(context).d(context, PartnerConfig.CONFIG_DESCRIPTION_TEXT_SIZE);
            if (fD != 0.0f) {
                textView.setTextSize(0, fD);
            }
            Typeface typefaceCreate = Typeface.create(com.google.android.setupcompat.partnerconfig.a.a(context).h(context, PartnerConfig.CONFIG_DESCRIPTION_FONT_FAMILY), 0);
            if (typefaceCreate != null) {
                textView.setTypeface(typefaceCreate);
            }
            String strH = com.google.android.setupcompat.partnerconfig.a.a(context).h(context, PartnerConfig.CONFIG_LAYOUT_GRAVITY);
            if (strH != null) {
                String lowerCase = strH.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                if (lowerCase.equals("center")) {
                    i10 = 17;
                } else if (lowerCase.equals(AcTraceConstant.EVENT_START)) {
                    i10 = 8388611;
                } else {
                    i10 = 0;
                }
            } else {
                i10 = 0;
            }
            textView.setGravity(i10);
        }
        GlifLayout glifLayout = ((b) c(b.class)).f13567a;
        Context context2 = glifLayout.getContext();
        ImageView imageView = (ImageView) glifLayout.b(R$id.sud_layout_icon);
        if (imageView != null && glifLayout.f5963i) {
            String strH2 = com.google.android.setupcompat.partnerconfig.a.a(context2).h(context2, PartnerConfig.CONFIG_LAYOUT_GRAVITY);
            if (strH2 != null) {
                String lowerCase2 = strH2.toLowerCase(Locale.ROOT);
                lowerCase2.getClass();
                if (lowerCase2.equals("center")) {
                    i9 = 17;
                } else if (lowerCase2.equals(AcTraceConstant.EVENT_START)) {
                    i9 = 8388611;
                } else {
                    i9 = 0;
                }
            } else {
                i9 = 0;
            }
            if (i9 != 0 && (imageView.getLayoutParams() instanceof LinearLayout.LayoutParams)) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) imageView.getLayoutParams();
                layoutParams.gravity = i9;
                imageView.setLayoutParams(layoutParams);
            }
        }
        x6.a aVar = (x6.a) c(x6.a.class);
        TemplateLayout templateLayout = aVar.f13566a;
        Context context3 = templateLayout.getContext();
        TextView textView2 = (TextView) templateLayout.b(com.google.android.setupcompat.R$id.suc_layout_title);
        if (textView2 != null && (templateLayout instanceof GlifLayout) && ((GlifLayout) templateLayout).f5963i) {
            int iC3 = com.google.android.setupcompat.partnerconfig.a.a(context3).c(context3, PartnerConfig.CONFIG_HEADER_TEXT_COLOR);
            if (iC3 != 0) {
                ColorStateList colorStateListValueOf = ColorStateList.valueOf(iC3);
                TextView textViewA2 = aVar.a();
                if (textViewA2 != null) {
                    textViewA2.setTextColor(colorStateListValueOf);
                }
            }
            float fD2 = com.google.android.setupcompat.partnerconfig.a.a(context3).d(context3, PartnerConfig.CONFIG_HEADER_TEXT_SIZE);
            if (fD2 != 0.0f && (textViewA = aVar.a()) != null) {
                textViewA.setTextSize(0, fD2);
            }
            String strH3 = com.google.android.setupcompat.partnerconfig.a.a(context3).h(context3, PartnerConfig.CONFIG_HEADER_FONT_FAMILY);
            if (strH3 != null) {
                Typeface typefaceCreate2 = Typeface.create(strH3, 0);
                TextView textViewA3 = aVar.a();
                if (textViewA3 != null) {
                    textViewA3.setTypeface(typefaceCreate2);
                }
            }
            String strH4 = com.google.android.setupcompat.partnerconfig.a.a(context3).h(context3, PartnerConfig.CONFIG_LAYOUT_GRAVITY);
            if (strH4 != null) {
                String lowerCase3 = strH4.toLowerCase(Locale.ROOT);
                lowerCase3.getClass();
                if (lowerCase3.equals("center")) {
                    textView2.setGravity(17);
                } else if (lowerCase3.equals(AcTraceConstant.EVENT_START)) {
                    textView2.setGravity(8388611);
                }
            }
            int iC4 = com.google.android.setupcompat.partnerconfig.a.a(context3).c(context3, PartnerConfig.CONFIG_HEADER_AREA_BACKGROUND_COLOR);
            TextView textViewA4 = aVar.a();
            if (textViewA4 != null) {
                ViewParent parent = textViewA4.getParent();
                if (parent instanceof LinearLayout) {
                    ((LinearLayout) parent).setBackgroundColor(iC4);
                }
            }
        }
    }

    public void setBackgroundBaseColor(ColorStateList colorStateList) {
        this.f5964j = colorStateList;
        n();
    }

    public void setBackgroundPatterned(boolean z10) {
        this.f5962h = z10;
        n();
    }

    public void setHeaderColor(ColorStateList colorStateList) {
        TextView textViewA = ((x6.a) c(x6.a.class)).a();
        if (textViewA != null) {
            textViewA.setTextColor(colorStateList);
        }
    }

    public void setHeaderText(int i9) {
        TextView textViewA = ((x6.a) c(x6.a.class)).a();
        if (textViewA != null) {
            textViewA.setText(i9);
        }
    }

    public void setIcon(Drawable drawable) {
        ImageView imageViewA = ((b) c(b.class)).a();
        if (imageViewA != null) {
            imageViewA.setImageDrawable(drawable);
            imageViewA.setVisibility(drawable != null ? 0 : 8);
        }
    }

    public void setPrimaryColor(ColorStateList colorStateList) {
        this.f5961g = colorStateList;
        n();
        e eVar = (e) c(e.class);
        eVar.f13575b = colorStateList;
        ProgressBar progressBar = (ProgressBar) eVar.f13574a.b(R$id.sud_layout_progress);
        if (progressBar != null) {
            progressBar.setIndeterminateTintList(colorStateList);
            progressBar.setProgressBackgroundTintList(colorStateList);
        }
    }

    public void setProgressBarShown(boolean z10) {
        ((e) c(e.class)).a(z10);
    }

    public GlifLayout(Context context, int i9) {
        super(context, 0);
        this.f5962h = true;
        this.f5963i = false;
        m(null, R$attr.sudLayoutTheme);
    }

    public void setHeaderText(CharSequence charSequence) {
        TextView textViewA = ((x6.a) c(x6.a.class)).a();
        if (textViewA != null) {
            textViewA.setText(charSequence);
        }
    }

    public GlifLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5962h = true;
        this.f5963i = false;
        m(attributeSet, R$attr.sudLayoutTheme);
    }

    @TargetApi(11)
    public GlifLayout(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f5962h = true;
        this.f5963i = false;
        m(attributeSet, i9);
    }
}
