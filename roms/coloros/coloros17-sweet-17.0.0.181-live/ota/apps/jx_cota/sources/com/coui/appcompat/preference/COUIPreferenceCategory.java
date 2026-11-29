package com.coui.appcompat.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.ArrayMap;
import android.util.AttributeSet;
import androidx.preference.PreferenceCategory;
import com.support.preference.R$dimen;
import com.support.preference.R$layout;
import com.support.preference.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public class COUIPreferenceCategory extends PreferenceCategory {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final l5.b f3499h;

    public COUIPreferenceCategory(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIPreferenceCategory, 0, 0);
        typedArrayObtainStyledAttributes.getString(R$styleable.COUIPreferenceCategory_text_in_right);
        typedArrayObtainStyledAttributes.getResourceId(R$styleable.COUIPreferenceCategory_icon_in_right, 0);
        typedArrayObtainStyledAttributes.getResourceId(R$styleable.COUIPreferenceCategory_icon_with_title, 0);
        typedArrayObtainStyledAttributes.getString(R$styleable.COUIPreferenceCategory_text_in_reddot);
        typedArrayObtainStyledAttributes.getInteger(R$styleable.COUIPreferenceCategory_title_margin_start_type, 1);
        typedArrayObtainStyledAttributes.getInteger(R$styleable.COUIPreferenceCategory_title_type, 0);
        typedArrayObtainStyledAttributes.getInteger(R$styleable.COUIPreferenceCategory_top_margin_type, 0);
        typedArrayObtainStyledAttributes.getString(R$styleable.COUIPreferenceCategory_icon_with_title_content_description);
        typedArrayObtainStyledAttributes.getString(R$styleable.COUIPreferenceCategory_icon_in_right_content_description);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, androidx.preference.R$styleable.Preference, 0, 0);
        typedArrayObtainStyledAttributes2.getResourceId(androidx.preference.R$styleable.Preference_widgetLayout, typedArrayObtainStyledAttributes2.getResourceId(androidx.preference.R$styleable.Preference_android_widgetLayout, 0));
        typedArrayObtainStyledAttributes2.recycle();
        context.getResources().getDimensionPixelSize(R$dimen.support_preference_category_layout_title_margin_start_large);
        context.getResources().getDimensionPixelSize(R$dimen.support_preference_category_layout_title_margin_start_small);
        context.getResources().getDimensionPixelSize(R$dimen.support_preference_category_layout_title_margin_end_large);
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put(Integer.valueOf(R$layout.coui_preference_category_widget_layout_checkbox), 0);
        arrayMap.put(Integer.valueOf(R$layout.coui_preference_category_widget_layout_loading), 0);
        arrayMap.put(Integer.valueOf(R$layout.coui_preference_category_widget_layout_singleicon), Integer.valueOf(context.getResources().getDimensionPixelSize(R$dimen.coui_preference_category_Loading_marginend)));
        arrayMap.put(Integer.valueOf(R$layout.coui_preference_category_widget_layout_textbutton), Integer.valueOf(context.getResources().getDimensionPixelSize(R$dimen.coui_preference_category_textbutton_marginend)));
        arrayMap.put(Integer.valueOf(R$layout.coui_preference_category_widget_layout_textwithicon), 0);
        if (this.f3499h == null) {
            Context context2 = this.f1771a;
            l5.b bVar = new l5.b(context2);
            this.f3499h = bVar;
            bVar.i(context2.getResources().getDimensionPixelSize(R$dimen.coui_preference_widget_layout_single_icon_radius));
        }
    }
}
