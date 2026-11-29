package s6;

import android.R;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.util.StateSet;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.Button;
import android.widget.LinearLayout;
import com.google.android.setupcompat.PartnerCustomizationLayout;
import com.google.android.setupcompat.R$id;
import com.google.android.setupcompat.R$layout;
import com.google.android.setupcompat.R$style;
import com.google.android.setupcompat.R$styleable;
import com.google.android.setupcompat.partnerconfig.PartnerConfig;
import com.google.android.setupcompat.template.FooterActionButton;
import f8.i;
import java.util.EnumMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f12994a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ViewStub f12995b;
    public final boolean c;
    public LinearLayout d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f12996e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b f12997f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f12998g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f12999h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ColorStateList f13000i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ColorStateList f13001j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f13002k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f13003l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final i f13004m;

    static {
        new AtomicInteger(1);
    }

    public a(PartnerCustomizationLayout partnerCustomizationLayout, AttributeSet attributeSet, int i9) {
        i iVar = new i(1);
        iVar.f8887b = "Unknown";
        iVar.c = "Unknown";
        this.f13004m = iVar;
        Context context = partnerCustomizationLayout.getContext();
        this.f12994a = context;
        this.f12995b = (ViewStub) partnerCustomizationLayout.b(R$id.suc_layout_footer);
        boolean zL = partnerCustomizationLayout.l();
        this.c = zL;
        int i10 = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SucFooterBarMixin, i9, 0);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.SucFooterBarMixin_sucFooterBarPaddingVertical, 0);
        this.f13002k = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.SucFooterBarMixin_sucFooterBarPaddingTop, dimensionPixelSize);
        this.f13003l = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.SucFooterBarMixin_sucFooterBarPaddingBottom, dimensionPixelSize);
        int color = typedArrayObtainStyledAttributes.getColor(R$styleable.SucFooterBarMixin_sucFooterBarPrimaryFooterBackground, 0);
        int color2 = typedArrayObtainStyledAttributes.getColor(R$styleable.SucFooterBarMixin_sucFooterBarSecondaryFooterBackground, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.SucFooterBarMixin_sucFooterBarPrimaryFooterButton, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.SucFooterBarMixin_sucFooterBarSecondaryFooterButton, 0);
        typedArrayObtainStyledAttributes.recycle();
        cb.b bVar = new cb.b(context, 2);
        if (resourceId2 != 0) {
            XmlResourceParser xml = context.getResources().getXml(resourceId2);
            try {
                b bVarH = bVar.h(xml);
                xml.close();
                LinearLayout linearLayoutA = a();
                if (bVarH.c == 0 || zL) {
                    bVarH.c = R$style.SucPartnerCustomizationButton_Secondary;
                }
                int iC = com.google.android.setupcompat.partnerconfig.a.a(context).c(context, PartnerConfig.CONFIG_FOOTER_SECONDARY_BUTTON_BG_COLOR);
                if (zL && iC != 0 && iC != -1) {
                    bVarH.c = R$style.SucPartnerCustomizationButton_Primary;
                }
                FooterActionButton footerActionButtonD = d(bVarH);
                this.f12999h = footerActionButtonD.getId();
                linearLayoutA.addView(footerActionButtonD);
                if (zL) {
                    f(footerActionButtonD, false, bVarH.f13005a);
                } else if (color2 != 0) {
                    footerActionButtonD.getBackground().mutate().setColorFilter(color2, PorterDuff.Mode.SRC_ATOP);
                }
                this.f12997f = bVarH;
                e();
                iVar.f8887b = iVar.f8887b.equals("Unknown") ? "VisibleUsingXml" : iVar.f8887b;
            } catch (Throwable th) {
                xml.close();
                throw th;
            }
        }
        if (resourceId != 0) {
            XmlResourceParser xml2 = context.getResources().getXml(resourceId);
            try {
                b bVarH2 = bVar.h(xml2);
                xml2.close();
                LinearLayout linearLayoutA2 = a();
                if (bVarH2.c == 0 || zL) {
                    bVarH2.c = R$style.SucPartnerCustomizationButton_Primary;
                }
                if (zL && com.google.android.setupcompat.partnerconfig.a.a(context).c(context, PartnerConfig.CONFIG_FOOTER_PRIMARY_BUTTON_BG_COLOR) == 0) {
                    bVarH2.c = R$style.SucPartnerCustomizationButton_Secondary;
                }
                FooterActionButton footerActionButtonD2 = d(bVarH2);
                this.f12998g = footerActionButtonD2.getId();
                linearLayoutA2.addView(footerActionButtonD2);
                Button buttonB = b();
                Button buttonC = c();
                boolean z10 = buttonB != null && buttonB.getVisibility() == 0;
                boolean z11 = buttonC != null && buttonC.getVisibility() == 0;
                LinearLayout linearLayout = this.d;
                if (linearLayout != null) {
                    if (!z10 && !z11) {
                        i10 = 8;
                    }
                    linearLayout.setVisibility(i10);
                }
                if (zL) {
                    f(footerActionButtonD2, true, bVarH2.f13005a);
                } else if (color != 0) {
                    footerActionButtonD2.getBackground().mutate().setColorFilter(color, PorterDuff.Mode.SRC_ATOP);
                }
                this.f12996e = bVarH2;
                e();
                iVar.c = iVar.c.equals("Unknown") ? "VisibleUsingXml" : iVar.c;
            } catch (Throwable th2) {
                xml2.close();
                throw th2;
            }
        }
    }

    public final LinearLayout a() {
        if (this.d == null) {
            ViewStub viewStub = this.f12995b;
            if (viewStub == null) {
                throw new IllegalStateException("Footer stub is not found in this template");
            }
            int i9 = R$layout.suc_footer_button_bar;
            int i10 = R$style.SucPartnerCustomizationButtonBar_Stackable;
            Context context = this.f12994a;
            viewStub.setLayoutInflater(LayoutInflater.from(new ContextThemeWrapper(context, i10)));
            viewStub.setLayoutResource(i9);
            LinearLayout linearLayout = (LinearLayout) viewStub.inflate();
            this.d = linearLayout;
            linearLayout.setId(View.generateViewId());
            LinearLayout linearLayout2 = this.d;
            boolean z10 = this.c;
            if (linearLayout2 != null) {
                if (z10) {
                    this.f13002k = (int) com.google.android.setupcompat.partnerconfig.a.a(context).d(context, PartnerConfig.CONFIG_FOOTER_BUTTON_PADDING_TOP);
                    this.f13003l = (int) com.google.android.setupcompat.partnerconfig.a.a(context).d(context, PartnerConfig.CONFIG_FOOTER_BUTTON_PADDING_BOTTOM);
                }
                LinearLayout linearLayout3 = this.d;
                linearLayout3.setPadding(linearLayout3.getPaddingLeft(), this.f13002k, this.d.getPaddingRight(), this.f13003l);
            }
            if (z10) {
                this.d.setBackgroundColor(com.google.android.setupcompat.partnerconfig.a.a(context).c(context, PartnerConfig.CONFIG_FOOTER_BAR_BG_COLOR));
            }
        }
        return this.d;
    }

    public final Button b() {
        LinearLayout linearLayout = this.d;
        if (linearLayout == null) {
            return null;
        }
        return (Button) linearLayout.findViewById(this.f12998g);
    }

    public final Button c() {
        LinearLayout linearLayout = this.d;
        if (linearLayout == null) {
            return null;
        }
        return (Button) linearLayout.findViewById(this.f12999h);
    }

    public final FooterActionButton d(b bVar) {
        FooterActionButton footerActionButton = (FooterActionButton) LayoutInflater.from(new ContextThemeWrapper(this.f12994a, bVar.c)).inflate(R$layout.suc_button, (ViewGroup) null, false);
        footerActionButton.setId(View.generateViewId());
        footerActionButton.setText(bVar.f13006b);
        footerActionButton.setOnClickListener(bVar);
        footerActionButton.setVisibility(0);
        footerActionButton.setEnabled(true);
        footerActionButton.setFooterButton(bVar);
        return footerActionButton;
    }

    public final void e() {
        LinearLayout linearLayoutA = a();
        Button buttonB = b();
        Button buttonC = c();
        linearLayoutA.removeAllViews();
        if (buttonC != null) {
            linearLayoutA.addView(buttonC);
        }
        LinearLayout linearLayoutA2 = a();
        View view = new View(linearLayoutA2.getContext());
        view.setLayoutParams(new LinearLayout.LayoutParams(0, 0, 1.0f));
        view.setVisibility(4);
        linearLayoutA2.addView(view);
        if (buttonB != null) {
            linearLayoutA.addView(buttonB);
        }
    }

    public final void f(FooterActionButton footerActionButton, boolean z10, int i9) {
        int iC;
        GradientDrawable gradientDrawable;
        PartnerConfig partnerConfig;
        Drawable drawable;
        float fFloatValue;
        Context context = this.f12994a;
        if (z10) {
            iC = com.google.android.setupcompat.partnerconfig.a.a(context).c(context, PartnerConfig.CONFIG_FOOTER_PRIMARY_BUTTON_TEXT_COLOR);
            if (this.f13000i == null) {
                this.f13000i = footerActionButton.getTextColors();
            }
        } else {
            iC = com.google.android.setupcompat.partnerconfig.a.a(context).c(context, PartnerConfig.CONFIG_FOOTER_SECONDARY_BUTTON_TEXT_COLOR);
            if (this.f13001j == null) {
                this.f13001j = footerActionButton.getTextColors();
            }
        }
        if (footerActionButton.isEnabled()) {
            footerActionButton.setTextColor(ColorStateList.valueOf(iC));
        } else {
            footerActionButton.setTextColor(z10 ? this.f13000i : this.f13001j);
        }
        float fD = com.google.android.setupcompat.partnerconfig.a.a(context).d(context, PartnerConfig.CONFIG_FOOTER_BUTTON_TEXT_SIZE);
        float fraction = 0.0f;
        if (fD > 0.0f) {
            footerActionButton.setTextSize(0, fD);
        }
        Typeface typefaceCreate = Typeface.create(com.google.android.setupcompat.partnerconfig.a.a(context).h(context, PartnerConfig.CONFIG_FOOTER_BUTTON_FONT_FAMILY), 0);
        if (typefaceCreate != null) {
            footerActionButton.setTypeface(typefaceCreate);
        }
        int[] iArr = {-16842910};
        int[] iArr2 = new int[0];
        int iC2 = z10 ? com.google.android.setupcompat.partnerconfig.a.a(context).c(context, PartnerConfig.CONFIG_FOOTER_PRIMARY_BUTTON_BG_COLOR) : com.google.android.setupcompat.partnerconfig.a.a(context).c(context, PartnerConfig.CONFIG_FOOTER_SECONDARY_BUTTON_BG_COLOR);
        if (iC2 != 0) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{R.attr.disabledAlpha});
            float f3 = typedArrayObtainStyledAttributes.getFloat(0, 0.26f);
            typedArrayObtainStyledAttributes.recycle();
            ColorStateList colorStateList = new ColorStateList(new int[][]{iArr, iArr2}, new int[]{Color.argb((int) (f3 * 255.0f), Color.red(iC2), Color.green(iC2), Color.blue(iC2)), iC2});
            footerActionButton.getBackground().mutate().setState(new int[0]);
            footerActionButton.refreshDrawableState();
            footerActionButton.setBackgroundTintList(colorStateList);
        }
        float fD2 = com.google.android.setupcompat.partnerconfig.a.a(context).d(context, PartnerConfig.CONFIG_FOOTER_BUTTON_RADIUS);
        Drawable background = footerActionButton.getBackground();
        RippleDrawable rippleDrawable = null;
        if (background instanceof InsetDrawable) {
            gradientDrawable = (GradientDrawable) ((LayerDrawable) ((InsetDrawable) background).getDrawable()).getDrawable(0);
        } else {
            gradientDrawable = background instanceof RippleDrawable ? (GradientDrawable) ((InsetDrawable) ((RippleDrawable) background).getDrawable(0)).getDrawable() : null;
        }
        if (gradientDrawable != null) {
            gradientDrawable.setCornerRadius(fD2);
        }
        switch (i9) {
            case 1:
                partnerConfig = PartnerConfig.CONFIG_FOOTER_BUTTON_ICON_ADD_ANOTHER;
                break;
            case 2:
                partnerConfig = PartnerConfig.CONFIG_FOOTER_BUTTON_ICON_CANCEL;
                break;
            case 3:
                partnerConfig = PartnerConfig.CONFIG_FOOTER_BUTTON_ICON_CLEAR;
                break;
            case 4:
                partnerConfig = PartnerConfig.CONFIG_FOOTER_BUTTON_ICON_DONE;
                break;
            case 5:
                partnerConfig = PartnerConfig.CONFIG_FOOTER_BUTTON_ICON_NEXT;
                break;
            case 6:
                partnerConfig = PartnerConfig.CONFIG_FOOTER_BUTTON_ICON_OPT_IN;
                break;
            case 7:
                partnerConfig = PartnerConfig.CONFIG_FOOTER_BUTTON_ICON_SKIP;
                break;
            case 8:
                partnerConfig = PartnerConfig.CONFIG_FOOTER_BUTTON_ICON_STOP;
                break;
            default:
                partnerConfig = null;
                break;
        }
        Drawable drawableE = partnerConfig != null ? com.google.android.setupcompat.partnerconfig.a.a(context).e(context, partnerConfig) : null;
        if (drawableE != null) {
            drawableE.setBounds(0, 0, drawableE.getIntrinsicWidth(), drawableE.getIntrinsicHeight());
        }
        if (footerActionButton.getId() == this.f12998g) {
            drawable = drawableE;
            drawableE = null;
        } else if (footerActionButton.getId() == this.f12999h) {
            drawable = null;
        } else {
            drawable = null;
            drawableE = null;
        }
        footerActionButton.setCompoundDrawablesRelative(drawableE, null, drawable, null);
        Drawable background2 = footerActionButton.getBackground();
        if (background2 instanceof InsetDrawable) {
            rippleDrawable = (RippleDrawable) ((InsetDrawable) background2).getDrawable();
        } else if (background2 instanceof RippleDrawable) {
            rippleDrawable = (RippleDrawable) background2;
        }
        if (rippleDrawable == null) {
            return;
        }
        int[] iArr3 = {R.attr.state_pressed};
        int iC3 = z10 ? com.google.android.setupcompat.partnerconfig.a.a(context).c(context, PartnerConfig.CONFIG_FOOTER_PRIMARY_BUTTON_TEXT_COLOR) : com.google.android.setupcompat.partnerconfig.a.a(context).c(context, PartnerConfig.CONFIG_FOOTER_SECONDARY_BUTTON_TEXT_COLOR);
        com.google.android.setupcompat.partnerconfig.a aVarA = com.google.android.setupcompat.partnerconfig.a.a(context);
        PartnerConfig partnerConfig2 = PartnerConfig.CONFIG_FOOTER_BUTTON_RIPPLE_COLOR_ALPHA;
        aVarA.getClass();
        if (partnerConfig2.getResourceType() != PartnerConfig.ResourceType.FRACTION) {
            throw new IllegalArgumentException("Not a fraction resource");
        }
        EnumMap enumMap = aVarA.f5955b;
        if (enumMap.containsKey(partnerConfig2)) {
            fFloatValue = ((Float) enumMap.get(partnerConfig2)).floatValue();
        } else {
            try {
                aa.c cVarF = aVarA.f(partnerConfig2.getResourceName());
                fraction = com.google.android.setupcompat.partnerconfig.a.g(context, cVarF.f184a).getFraction(cVarF.f185b, 1, 1);
                enumMap.put(partnerConfig2, Float.valueOf(fraction));
            } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
            }
            fFloatValue = fraction;
        }
        rippleDrawable.setColor(new ColorStateList(new int[][]{iArr3, StateSet.NOTHING}, new int[]{Color.argb((int) (fFloatValue * 255.0f), Color.red(iC3), Color.green(iC3), Color.blue(iC3)), 0}));
    }
}
