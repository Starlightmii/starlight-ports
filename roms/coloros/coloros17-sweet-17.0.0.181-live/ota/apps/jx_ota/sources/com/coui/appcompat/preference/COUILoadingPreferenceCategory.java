package com.coui.appcompat.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.preference.c0;
import com.coui.appcompat.progressbar.COUICompProgressIndicator;
import com.oplus.anim.EffectiveAnimationView;
import com.support.preference.R$id;
import com.support.preference.R$layout;
import com.support.preference.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public class COUILoadingPreferenceCategory extends COUIPreferenceCategory {

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public final LoadingType f4206u0;
    public final int v0;
    public final int w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public COUICompProgressIndicator f4207x0;
    public TextView y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public final String f4208z0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class LoadingType {
        public static final LoadingType AFTER_LOADING;
        public static final LoadingType BEFORE_LOADING;
        public static final LoadingType INVISIBLE;
        public static final LoadingType LOADING;
        public static final LoadingType PAUSE;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ LoadingType[] f4209a;

        static {
            LoadingType loadingType = new LoadingType("LOADING", 0);
            LOADING = loadingType;
            LoadingType loadingType2 = new LoadingType("PAUSE", 1);
            PAUSE = loadingType2;
            LoadingType loadingType3 = new LoadingType("INVISIBLE", 2);
            INVISIBLE = loadingType3;
            LoadingType loadingType4 = new LoadingType("AFTER_LOADING", 3);
            AFTER_LOADING = loadingType4;
            LoadingType loadingType5 = new LoadingType("BEFORE_LOADING", 4);
            BEFORE_LOADING = loadingType5;
            f4209a = new LoadingType[]{loadingType, loadingType2, loadingType3, loadingType4, loadingType5};
        }

        public static LoadingType valueOf(String str) {
            return (LoadingType) Enum.valueOf(LoadingType.class, str);
        }

        public static LoadingType[] values() {
            return (LoadingType[]) f4209a.clone();
        }
    }

    public COUILoadingPreferenceCategory(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4206u0 = LoadingType.LOADING;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUILoadingPreferenceCategory, 0, 0);
        this.v0 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.COUILoadingPreferenceCategory_coui_loading_after_layout, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.COUILoadingPreferenceCategory_coui_loading_before_layout, 0);
        this.w0 = resourceId;
        this.f4208z0 = typedArrayObtainStyledAttributes.getString(R$styleable.COUILoadingPreferenceCategory_text_in_loading);
        typedArrayObtainStyledAttributes.recycle();
        if (resourceId != 0) {
            this.f4206u0 = LoadingType.BEFORE_LOADING;
        }
    }

    @Override // com.coui.appcompat.preference.COUIPreferenceCategory, androidx.preference.PreferenceCategory, androidx.preference.Preference
    public final void r(c0 c0Var) {
        int iOrdinal = this.f4206u0.ordinal();
        if (iOrdinal == 0) {
            this.f4252c0 = R$layout.coui_preference_category_widget_layout_loading;
            super.r(c0Var);
            this.f4207x0 = (COUICompProgressIndicator) this.d0.findViewById(R$id.catagory_loading);
            this.y0 = (TextView) this.d0.findViewById(R$id.text_in_loading);
            this.f4207x0.setVisibility(0);
            if (this.f4207x0.getAnimationView() != null) {
                this.f4207x0.getAnimationView().d();
            }
            String str = this.f4208z0;
            if (TextUtils.isEmpty(str)) {
                this.y0.setVisibility(8);
            } else {
                this.y0.setText(str);
                this.y0.setVisibility(0);
            }
            if (TextUtils.isEmpty(str)) {
                this.d0.setBackground(null);
                return;
            }
            return;
        }
        if (iOrdinal == 1) {
            COUICompProgressIndicator cOUICompProgressIndicator = this.f4207x0;
            if (cOUICompProgressIndicator != null) {
                cOUICompProgressIndicator.setVisibility(0);
                EffectiveAnimationView animationView = this.f4207x0.getAnimationView();
                animationView.f7225t = false;
                animationView.f7221j.j();
                return;
            }
            return;
        }
        if (iOrdinal == 2) {
            COUICompProgressIndicator cOUICompProgressIndicator2 = this.f4207x0;
            if (cOUICompProgressIndicator2 != null) {
                cOUICompProgressIndicator2.setVisibility(8);
                return;
            }
            return;
        }
        if (iOrdinal == 3) {
            this.f4252c0 = this.v0;
            super.r(c0Var);
        } else {
            if (iOrdinal != 4) {
                return;
            }
            this.f4252c0 = this.w0;
            super.r(c0Var);
        }
    }
}
