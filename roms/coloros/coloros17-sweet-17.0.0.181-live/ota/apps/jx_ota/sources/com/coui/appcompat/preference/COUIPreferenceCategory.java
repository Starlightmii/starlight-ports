package com.coui.appcompat.preference;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.preference.PreferenceCategory;
import androidx.preference.c0;
import com.coui.appcompat.reddot.COUIHintRedDot;
import com.support.appcompat.R$attr;
import com.support.preference.R$dimen;
import com.support.preference.R$id;
import com.support.preference.R$layout;
import com.support.preference.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public class COUIPreferenceCategory extends PreferenceCategory {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final Context f4251b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f4252c0;
    public View d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final String f4253e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final int f4254f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final int f4255g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final String f4256h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final int f4257i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final int f4258j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final int f4259k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final int f4260l0;
    public final int m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final int f4261n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final ArrayMap f4262o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final s2.b f4263p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public TextView f4264q0;
    public boolean r0;
    public final String s0;
    public final String t0;

    public COUIPreferenceCategory(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4257i0 = 1;
        this.m0 = 0;
        this.f4261n0 = 0;
        this.f4264q0 = null;
        this.r0 = false;
        this.f4251b0 = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIPreferenceCategory, 0, 0);
        this.f4253e0 = typedArrayObtainStyledAttributes.getString(R$styleable.COUIPreferenceCategory_text_in_right);
        this.f4254f0 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.COUIPreferenceCategory_icon_in_right, 0);
        this.f4255g0 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.COUIPreferenceCategory_icon_with_title, 0);
        this.f4256h0 = typedArrayObtainStyledAttributes.getString(R$styleable.COUIPreferenceCategory_text_in_reddot);
        this.f4257i0 = typedArrayObtainStyledAttributes.getInteger(R$styleable.COUIPreferenceCategory_title_margin_start_type, 1);
        this.m0 = typedArrayObtainStyledAttributes.getInteger(R$styleable.COUIPreferenceCategory_title_type, 0);
        this.f4261n0 = typedArrayObtainStyledAttributes.getInteger(R$styleable.COUIPreferenceCategory_top_margin_type, 0);
        this.s0 = typedArrayObtainStyledAttributes.getString(R$styleable.COUIPreferenceCategory_icon_with_title_content_description);
        this.t0 = typedArrayObtainStyledAttributes.getString(R$styleable.COUIPreferenceCategory_icon_in_right_content_description);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, androidx.preference.R$styleable.Preference, 0, 0);
        this.f4252c0 = typedArrayObtainStyledAttributes2.getResourceId(androidx.preference.R$styleable.Preference_widgetLayout, typedArrayObtainStyledAttributes2.getResourceId(androidx.preference.R$styleable.Preference_android_widgetLayout, 0));
        typedArrayObtainStyledAttributes2.recycle();
        this.f4260l0 = context.getResources().getDimensionPixelSize(R$dimen.support_preference_category_layout_title_margin_start_large);
        this.f4258j0 = context.getResources().getDimensionPixelSize(R$dimen.support_preference_category_layout_title_margin_start_small);
        this.f4259k0 = context.getResources().getDimensionPixelSize(R$dimen.support_preference_category_layout_title_margin_end_large);
        ArrayMap arrayMap = new ArrayMap();
        this.f4262o0 = arrayMap;
        arrayMap.put(Integer.valueOf(R$layout.coui_preference_category_widget_layout_checkbox), 0);
        arrayMap.put(Integer.valueOf(R$layout.coui_preference_category_widget_layout_loading), 0);
        arrayMap.put(Integer.valueOf(R$layout.coui_preference_category_widget_layout_singleicon), Integer.valueOf(context.getResources().getDimensionPixelSize(R$dimen.coui_preference_category_Loading_marginend)));
        arrayMap.put(Integer.valueOf(R$layout.coui_preference_category_widget_layout_textbutton), Integer.valueOf(context.getResources().getDimensionPixelSize(R$dimen.coui_preference_category_textbutton_marginend)));
        arrayMap.put(Integer.valueOf(R$layout.coui_preference_category_widget_layout_textwithicon), 0);
        if (this.f4263p0 == null) {
            Context context2 = this.f1886a;
            s2.b bVar = new s2.b(context2);
            this.f4263p0 = bVar;
            bVar.j(context2.getResources().getDimensionPixelSize(R$dimen.coui_preference_widget_layout_single_icon_radius));
        }
    }

    @Override // androidx.preference.PreferenceCategory, androidx.preference.Preference
    public void r(c0 c0Var) {
        ImageView imageView;
        boolean z10;
        TextView textView;
        super.r(c0Var);
        this.r0 = true;
        View viewC = c0Var.c(R.id.title);
        if (viewC instanceof TextView) {
            this.f4264q0 = (TextView) viewC;
        }
        View viewC2 = c0Var.c(R$id.icon_with_title);
        TextView textView2 = null;
        if (viewC2 instanceof ImageView) {
            imageView = (ImageView) viewC2;
            String str = this.s0;
            if (!TextUtils.isEmpty(str)) {
                imageView.setContentDescription(str);
            }
        } else {
            imageView = null;
        }
        View viewC3 = c0Var.c(R$id.reddot_with_title);
        COUIHintRedDot cOUIHintRedDot = viewC3 instanceof COUIHintRedDot ? (COUIHintRedDot) viewC3 : null;
        Context context = this.f1886a;
        int i9 = this.m0;
        if (imageView == null) {
            z10 = false;
        } else {
            int i10 = this.f4255g0;
            if (i10 != 0) {
                imageView.setImageResource(i10);
                imageView.setVisibility(0);
                this.r0 = false;
                if (viewC.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewC.getLayoutParams();
                    if (i9 == 2) {
                        marginLayoutParams.setMarginEnd(context.getResources().getDimensionPixelSize(R$dimen.coui_category_title_margin_end_with_icon_large));
                    } else {
                        marginLayoutParams.setMarginEnd(context.getResources().getDimensionPixelSize(R$dimen.coui_category_title_margin_end_with_icon_small));
                    }
                    viewC.setLayoutParams(marginLayoutParams);
                }
                z10 = true;
            } else {
                imageView.setVisibility(8);
                z10 = false;
            }
        }
        if (cOUIHintRedDot != null) {
            String str2 = this.f4256h0;
            if (TextUtils.isEmpty(str2) || z10) {
                cOUIHintRedDot.setVisibility(8);
            } else {
                cOUIHintRedDot.setPointMode(2);
                cOUIHintRedDot.setPointText(str2);
                cOUIHintRedDot.setVisibility(0);
                this.r0 = false;
                if ((viewC.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) && (viewC.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) viewC.getLayoutParams();
                    marginLayoutParams2.setMarginEnd(context.getResources().getDimensionPixelSize(R$dimen.coui_category_title_pading_end_with_reddot_default));
                    viewC.setLayoutParams(marginLayoutParams2);
                }
            }
        }
        TextView textView3 = this.f4264q0;
        int i11 = this.f4257i0;
        if (textView3 != null && textView3.getVisibility() == 0) {
            if (i9 == 0) {
                this.f4264q0.setTextSize(2, 12.0f);
                this.f4264q0.setMinHeight(context.getResources().getDimensionPixelSize(R$dimen.coui_preference_category_text_height));
                if (z10) {
                    this.f4264q0.setTextColor(a8.e.v(R$attr.couiColorPrimaryNeutral, context));
                } else {
                    this.f4264q0.setTextColor(a8.e.v(R$attr.couiColorSecondNeutral, context));
                }
            } else if (i9 == 2) {
                this.f4264q0.setTextSize(2, 16.0f);
                this.f4264q0.setMinHeight(context.getResources().getDimensionPixelSize(R$dimen.coui_preference_category_text_height_large));
                this.f4264q0.setTextColor(a8.e.v(R$attr.couiColorPrimaryNeutral, context));
            } else {
                this.f4264q0.setTextSize(2, 14.0f);
                this.f4264q0.setMinHeight(context.getResources().getDimensionPixelSize(R$dimen.coui_preference_category_text_height_medium));
                this.f4264q0.setTextColor(a8.e.v(R$attr.couiColorPrimaryNeutral, context));
            }
            if (this.f4264q0.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) this.f4264q0.getLayoutParams();
                if (i11 == 0) {
                    int marginStart = marginLayoutParams3.getMarginStart();
                    int i12 = this.f4258j0;
                    if (marginStart != i12) {
                        marginLayoutParams3.setMarginStart(i12);
                    }
                } else {
                    this.f4264q0.setLayoutParams(marginLayoutParams3);
                    int marginStart2 = marginLayoutParams3.getMarginStart();
                    int i13 = this.f4260l0;
                    if (marginStart2 != i13) {
                        marginLayoutParams3.setMarginStart(i13);
                    }
                }
                this.f4264q0.setLayoutParams(marginLayoutParams3);
                View view = c0Var.itemView;
                view.setPadding(view.getPaddingStart(), 0, c0Var.itemView.getPaddingEnd(), 0);
                if (i9 == 0) {
                    Resources resources = context.getResources();
                    int i14 = R$dimen.support_preference_category_layout_title_margin_end_new;
                    marginLayoutParams3.topMargin = resources.getDimensionPixelSize(i14);
                    marginLayoutParams3.bottomMargin = context.getResources().getDimensionPixelSize(i14);
                } else if (i9 == 2) {
                    marginLayoutParams3.topMargin = context.getResources().getDimensionPixelSize(R$dimen.coui_common_category_text_padding_top_Large_style);
                    marginLayoutParams3.bottomMargin = context.getResources().getDimensionPixelSize(R$dimen.coui_common_category_text_padding_bottom_large_style);
                } else {
                    marginLayoutParams3.topMargin = context.getResources().getDimensionPixelSize(R$dimen.coui_common_category_text_padding_top_medium_style);
                    marginLayoutParams3.bottomMargin = context.getResources().getDimensionPixelSize(R$dimen.coui_common_category_text_padding_bottom_medium_style);
                }
                this.f4264q0.setLayoutParams(marginLayoutParams3);
            }
        }
        if (c0Var.itemView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) c0Var.itemView.getLayoutParams();
            int i15 = this.f4261n0;
            if (i15 == 0) {
                marginLayoutParams4.topMargin = context.getResources().getDimensionPixelSize(R$dimen.coui_preference_category_margintop_large);
            } else if (i15 == 1) {
                marginLayoutParams4.topMargin = context.getResources().getDimensionPixelSize(R$dimen.coui_preference_category_margintop_small);
            } else if (i15 == 2) {
                marginLayoutParams4.topMargin = context.getResources().getDimensionPixelSize(R$dimen.coui_preference_category_margintop_zero);
            }
        }
        View viewC4 = c0Var.c(R.id.widget_frame);
        if (this.f4252c0 != 0) {
            if (!(viewC4 instanceof LinearLayout)) {
                return;
            }
            LinearLayout linearLayout = (LinearLayout) viewC4;
            if (linearLayout != null && linearLayout.getChildCount() > 0) {
                linearLayout.removeAllViews();
            }
            View viewInflate = LayoutInflater.from(this.f4251b0).inflate(this.f4252c0, (ViewGroup) linearLayout, false);
            this.d0 = viewInflate;
            if (viewInflate == null) {
                Log.e("COUIPreferenceCategory", "inflate mWidgetLayoutRes failed");
                return;
            }
            this.r0 = false;
            if (viewInflate.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams5 = (ViewGroup.MarginLayoutParams) this.d0.getLayoutParams();
                ArrayMap arrayMap = this.f4262o0;
                if (i11 != 0) {
                    int marginEnd = marginLayoutParams5.getMarginEnd();
                    int iIntValue = ((Integer) arrayMap.get(Integer.valueOf(this.f4252c0))).intValue();
                    int i16 = this.f4259k0;
                    if (marginEnd != iIntValue + i16) {
                        marginLayoutParams5.setMarginEnd(((Integer) arrayMap.get(Integer.valueOf(this.f4252c0))).intValue() + i16);
                        this.d0.setLayoutParams(marginLayoutParams5);
                    }
                } else if (marginLayoutParams5.getMarginEnd() != ((Integer) arrayMap.get(Integer.valueOf(this.f4252c0))).intValue()) {
                    marginLayoutParams5.setMarginEnd(((Integer) arrayMap.get(Integer.valueOf(this.f4252c0))).intValue());
                    this.d0.setLayoutParams(marginLayoutParams5);
                }
            }
            if (!(this.d0.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
                return;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams6 = (ViewGroup.MarginLayoutParams) this.d0.getLayoutParams();
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(marginLayoutParams6.width, marginLayoutParams6.height);
            layoutParams.gravity = 16;
            layoutParams.setMarginStart(marginLayoutParams6.getMarginStart());
            layoutParams.topMargin = marginLayoutParams6.topMargin;
            layoutParams.setMarginEnd(marginLayoutParams6.getMarginEnd());
            layoutParams.bottomMargin = marginLayoutParams6.bottomMargin;
            linearLayout.addView(this.d0, layoutParams);
            linearLayout.setVisibility(0);
            int i17 = this.f4252c0;
            int i18 = R$layout.coui_preference_category_widget_layout_textwithicon;
            int i19 = this.f4254f0;
            String str3 = this.f4253e0;
            if (i17 == i18) {
                textView2 = (TextView) linearLayout.findViewById(R$id.text_in_composition);
                if (textView2 != null && !TextUtils.isEmpty(str3)) {
                    textView2.setText(str3);
                    textView2.setVisibility(0);
                }
                textView2.setTextColor(a8.e.w(context, R$attr.couiColorSecondNeutral, 0));
                ImageView imageView2 = (ImageView) linearLayout.findViewById(R$id.icon_in_composition);
                if (imageView2 != null && i19 != 0) {
                    imageView2.setImageResource(i19);
                    imageView2.setVisibility(0);
                }
            } else if (i17 == R$layout.coui_preference_category_widget_layout_textbutton) {
                textView2 = (TextView) linearLayout.findViewById(R$id.text_button);
                if (textView2 != null && !TextUtils.isEmpty(str3)) {
                    textView2.setText(str3);
                    textView2.setVisibility(0);
                    re.c.h0(textView2);
                }
            } else if (i17 == R$layout.coui_preference_category_widget_layout_singleicon) {
                ImageView imageView3 = (ImageView) linearLayout.findViewById(R$id.singleIcon);
                if (imageView3 != null && i19 != 0) {
                    imageView3.setImageResource(i19);
                    imageView3.setVisibility(0);
                    String str4 = this.t0;
                    if (!TextUtils.isEmpty(str4)) {
                        imageView3.setContentDescription(str4);
                    }
                }
            } else if (i17 == R$layout.coui_preference_category_widget_layout_loading) {
                textView2 = (TextView) this.d0.findViewById(R$id.text_in_loading);
            }
            if (textView2 != null) {
                if (i9 == 0) {
                    textView2.setTextSize(2, 12.0f);
                } else {
                    textView2.setTextSize(2, 14.0f);
                    linearLayout.getChildAt(0).setMinimumHeight(context.getResources().getDimensionPixelSize(R$dimen.coui_preference_widget_layout_min_height_when_title_isnot_small));
                }
            }
        } else if (viewC4 != null) {
            viewC4.setVisibility(8);
        }
        if (this.r0 && (textView = this.f4264q0) != null && (textView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            ViewGroup.MarginLayoutParams marginLayoutParams7 = (ViewGroup.MarginLayoutParams) this.f4264q0.getLayoutParams();
            marginLayoutParams7.setMarginEnd(marginLayoutParams7.getMarginStart());
            this.f4264q0.setLayoutParams(marginLayoutParams7);
        }
    }
}
