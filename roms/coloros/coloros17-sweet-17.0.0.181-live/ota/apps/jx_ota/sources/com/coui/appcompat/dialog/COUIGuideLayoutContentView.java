package com.coui.appcompat.dialog;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.t0;
import androidx.window.area.c;
import com.coui.appcompat.animation.b;
import com.coui.appcompat.animation.j;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.indicator.COUIPageIndicator;
import com.coui.appcompat.viewpager.COUIViewPager2;
import com.coui.appcompat.viewpager.d;
import com.coui.appcompat.viewpager.e;
import com.heytap.msp.okipc.Constants;
import com.support.dialog.R$dimen;
import com.support.dialog.R$string;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import w1.i;
import w1.l;
import w1.m;

/* JADX INFO: loaded from: classes.dex */
public class COUIGuideLayoutContentView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final COUIViewPager2 f3469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final COUIPageIndicator f3470b;
    public final i c;
    public ImageHeightStyle d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f3471e;

    public enum ImageHeightStyle {
        DEFAULT(328),
        HEIGHT_240DP(240);

        private final int mHeightDp;

        ImageHeightStyle(int i9) {
            this.mHeightDp = i9;
        }

        public int getHeightDp() {
            return this.mHeightDp;
        }
    }

    public COUIGuideLayoutContentView(Context context) {
        this(context, null);
    }

    private void setDefaultButtonText(int i9) {
        String string = getResources().getString(R$string.coui_guide_dialog_skip_text);
        String string2 = getResources().getString(R$string.coui_guide_dialog_next_text);
        String string3 = getResources().getString(R$string.coui_guide_dialog_known_text);
        if (i9 <= 1) {
            m mVar = this.c.d;
            mVar.getClass();
            mVar.f13517k0 = string3;
            this.c.d.setText(string3);
            i iVar = this.c;
            iVar.getClass();
            iVar.f13506p = false;
            return;
        }
        this.c.c.setText(string);
        m mVar2 = this.c.d;
        mVar2.getClass();
        mVar2.f13518l0 = string2;
        m mVar3 = this.c.d;
        mVar3.getClass();
        mVar3.f13517k0 = string3;
        this.c.d.setText(string2);
        i iVar2 = this.c;
        iVar2.getClass();
        iVar2.f13506p = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c.getClass();
    }

    public void setBlurState(boolean z10) {
        i iVar = this.c;
        iVar.getClass();
        COUIButton.MaterialEffectState materialEffectState = z10 ? COUIButton.MaterialEffectState.FORCE_ENABLE : COUIButton.MaterialEffectState.FORCE_DISABLE;
        iVar.c.o(materialEffectState, COUIButton.ButtonType.SECONDARY);
        iVar.d.o(materialEffectState, COUIButton.ButtonType.PRIMARY);
    }

    public void setButtonText(CharSequence charSequence) {
        this.f3471e = true;
        m mVar = this.c.d;
        mVar.getClass();
        mVar.f13517k0 = (String) charSequence;
        this.c.d.setText(charSequence);
        i iVar = this.c;
        iVar.getClass();
        iVar.f13506p = false;
    }

    public void setGuidePages(List<Object> list) {
        l lVar = new l(getContext(), list);
        lVar.notifyDataSetChanged();
        this.d.getHeightDp();
        lVar.notifyDataSetChanged();
        setViewPagerAdapter(lVar);
    }

    public void setImageHeightStyle(ImageHeightStyle imageHeightStyle) {
        this.d = imageHeightStyle;
        COUIViewPager2 cOUIViewPager2 = this.f3469a;
        t0 adapter = cOUIViewPager2 != null ? cOUIViewPager2.getAdapter() : null;
        if (adapter instanceof l) {
            imageHeightStyle.getHeightDp();
            ((l) adapter).notifyDataSetChanged();
        }
    }

    public void setViewPagerAdapter(t0 t0Var) {
        int dimensionPixelSize;
        this.f3469a.setAdapter(t0Var);
        if (t0Var instanceof l) {
            this.d.getHeightDp();
            ((l) t0Var).notifyDataSetChanged();
        }
        t0 adapter = this.f3469a.getAdapter();
        int itemCount = adapter != null ? adapter.getItemCount() : 0;
        this.f3470b.setDotsCount(itemCount);
        COUIPageIndicator cOUIPageIndicator = this.f3470b;
        COUIViewPager2 cOUIViewPager2 = this.f3469a;
        Objects.requireNonNull(cOUIViewPager2);
        cOUIPageIndicator.setOnDotClickListener(new c(cOUIViewPager2, 19));
        this.c.f13502g = itemCount;
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f3469a.getLayoutParams();
        if (layoutParams != null) {
            if (itemCount <= 1) {
                this.f3469a.setUserInputEnabled(false);
                this.f3470b.setVisibility(8);
                dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.coui_dialog_guide_viewpager2_margin_single_bottom);
            } else {
                this.f3469a.setUserInputEnabled(true);
                this.f3470b.setVisibility(0);
                dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.coui_dialog_guide_viewpager2_margin_bottom);
            }
            layoutParams.setMargins(0, 0, 0, dimensionPixelSize);
            this.f3469a.setLayoutParams(layoutParams);
        }
        if (this.f3471e) {
            return;
        }
        setDefaultButtonText(itemCount);
    }

    public COUIGuideLayoutContentView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUIGuideLayoutContentView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.d = ImageHeightStyle.DEFAULT;
        this.f3471e = false;
        setOrientation(1);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.coui_dialog_guide_button_layout_padding_horizontal);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R$dimen.coui_dialog_guide_viewpager2_margin_bottom);
        int dimensionPixelSize3 = getResources().getDimensionPixelSize(R$dimen.coui_dialog_guide_indicator_margin_bottom);
        int dimensionPixelSize4 = getResources().getDimensionPixelSize(R$dimen.coui_dialog_guide_button_layout_margin_bottom);
        COUIViewPager2 cOUIViewPager2 = new COUIViewPager2(getContext());
        this.f3469a = cOUIViewPager2;
        cOUIViewPager2.setClickable(false);
        COUIViewPager2 cOUIViewPager3 = this.f3469a;
        new b(1);
        j jVar = new j(0.6000000238418579d, 0.0d);
        e eVar = new e();
        androidx.appcompat.app.i iVar = new androidx.appcompat.app.i();
        iVar.f476a = 650;
        iVar.f477b = jVar;
        d dVar = new d();
        dVar.f4842a = Constants.STATUS_INTER_ERROR;
        dVar.f4843b = 1000;
        dVar.c = jVar;
        dVar.d = 2500.0f;
        dVar.f4844e = 6000;
        dVar.f4845f = 2.0f;
        eVar.f4846a = iVar;
        eVar.f4847b = dVar;
        eVar.c = true;
        cOUIViewPager3.setAnimationConfig(eVar);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0, 1.0f);
        layoutParams.setMargins(0, 0, 0, dimensionPixelSize2);
        addView(this.f3469a, layoutParams);
        COUIPageIndicator cOUIPageIndicator = new COUIPageIndicator(getContext());
        this.f3470b = cOUIPageIndicator;
        cOUIPageIndicator.setIsClickable(false);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.setMargins(0, 0, 0, dimensionPixelSize3);
        layoutParams2.gravity = 1;
        addView(this.f3470b, layoutParams2);
        i iVar2 = new i(getContext());
        this.c = iVar2;
        iVar2.setClipToPadding(false);
        this.c.setPadding(dimensionPixelSize, 0, dimensionPixelSize, 0);
        this.c.getClass();
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.setMargins(0, 0, 0, dimensionPixelSize4);
        addView(this.c, layoutParams3);
        setClipChildren(false);
        this.f3469a.setClickable(false);
        COUIViewPager2 cOUIViewPager4 = this.f3469a;
        ((ArrayList) cOUIViewPager4.f4824h.f2392b).add(new androidx.viewpager2.widget.b(this));
    }
}
