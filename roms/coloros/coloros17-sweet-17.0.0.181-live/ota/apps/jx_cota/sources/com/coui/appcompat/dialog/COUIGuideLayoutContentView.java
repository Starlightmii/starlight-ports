package com.coui.appcompat.dialog;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.p0;
import com.coui.appcompat.indicator.COUIPageIndicator;
import com.coui.appcompat.progressbar.q;
import com.coui.appcompat.viewpager.COUIViewPager2;
import com.coui.appcompat.viewpager.d;
import com.support.dialog.R$dimen;
import com.support.dialog.R$string;
import java.util.List;
import java.util.Objects;
import p4.g;
import p4.h;
import p4.i;
import p4.j;
import p4.l;
import p4.n;
import x3.b;
import x3.k;
import y8.c;

/* JADX INFO: loaded from: classes.dex */
public class COUIGuideLayoutContentView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public COUIViewPager2 f3159a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public COUIPageIndicator f3160b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public g f3161c;
    public j d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f3162e;

    public COUIGuideLayoutContentView(Context context) {
        this(context, null);
    }

    private void setDefaultButtonText(int i7) {
        String string = getResources().getString(R$string.coui_guide_dialog_skip_text);
        String string2 = getResources().getString(R$string.coui_guide_dialog_next_text);
        String string3 = getResources().getString(R$string.coui_guide_dialog_known_text);
        if (i7 <= 1) {
            n nVar = this.f3161c.d;
            nVar.getClass();
            nVar.f8183b0 = string3;
            this.f3161c.d.setText(string3);
            g gVar = this.f3161c;
            gVar.getClass();
            gVar.f8170k = false;
            return;
        }
        this.f3161c.f8164c.setText(string);
        n nVar2 = this.f3161c.d;
        nVar2.getClass();
        nVar2.f8184c0 = string2;
        n nVar3 = this.f3161c.d;
        nVar3.getClass();
        nVar3.f8183b0 = string3;
        this.f3161c.d.setText(string2);
        g gVar2 = this.f3161c;
        gVar2.getClass();
        gVar2.f8170k = true;
    }

    public final void a() {
        int dimensionPixelSize;
        p0 adapter = this.f3159a.getAdapter();
        int itemCount = adapter != null ? adapter.getItemCount() : 0;
        this.f3160b.setDotsCount(itemCount);
        COUIPageIndicator cOUIPageIndicator = this.f3160b;
        Objects.requireNonNull(this.f3159a);
        cOUIPageIndicator.setOnDotClickListener(new h());
        this.f3161c.f8167g = itemCount;
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f3159a.getLayoutParams();
        if (layoutParams != null) {
            if (itemCount <= 1) {
                this.f3159a.setUserInputEnabled(false);
                this.f3160b.setVisibility(8);
                dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.coui_dialog_guide_viewpager2_margin_single_bottom);
            } else {
                this.f3159a.setUserInputEnabled(true);
                this.f3160b.setVisibility(0);
                dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.coui_dialog_guide_viewpager2_margin_bottom);
            }
            layoutParams.setMargins(0, 0, 0, dimensionPixelSize);
            this.f3159a.setLayoutParams(layoutParams);
        }
        if (this.f3162e) {
            return;
        }
        setDefaultButtonText(itemCount);
    }

    public final void b() {
        setOrientation(1);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.coui_dialog_guide_button_layout_padding_horizontal);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R$dimen.coui_dialog_guide_viewpager2_margin_bottom);
        int dimensionPixelSize3 = getResources().getDimensionPixelSize(R$dimen.coui_dialog_guide_indicator_margin_bottom);
        int dimensionPixelSize4 = getResources().getDimensionPixelSize(R$dimen.coui_dialog_guide_button_layout_margin_bottom);
        COUIViewPager2 cOUIViewPager2 = new COUIViewPager2(getContext());
        this.f3159a = cOUIViewPager2;
        cOUIViewPager2.setClickable(false);
        COUIViewPager2 cOUIViewPager3 = this.f3159a;
        new b(1);
        k kVar = new k(0.6000000238418579d, 0.0d);
        d dVar = new d();
        q qVar = new q(5, false);
        qVar.f3684b = kVar;
        c cVar = new c(4, false);
        cVar.f10811b = kVar;
        dVar.f4117a = qVar;
        dVar.f4118b = cVar;
        dVar.f4119c = true;
        cOUIViewPager3.setAnimationConfig(dVar);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0, 1.0f);
        layoutParams.setMargins(0, 0, 0, dimensionPixelSize2);
        addView(this.f3159a, layoutParams);
        COUIPageIndicator cOUIPageIndicator = new COUIPageIndicator(getContext());
        this.f3160b = cOUIPageIndicator;
        cOUIPageIndicator.setIsClickable(false);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.setMargins(0, 0, 0, dimensionPixelSize3);
        layoutParams2.gravity = 1;
        addView(this.f3160b, layoutParams2);
        g gVar = new g(getContext());
        this.f3161c = gVar;
        gVar.setClipToPadding(false);
        this.f3161c.setPadding(dimensionPixelSize, 0, dimensionPixelSize, 0);
        this.f3161c.getClass();
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.setMargins(0, 0, 0, dimensionPixelSize4);
        addView(this.f3161c, layoutParams3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f3161c.getClass();
    }

    public void setButtonText(CharSequence charSequence) {
        this.f3162e = true;
        n nVar = this.f3161c.d;
        nVar.getClass();
        nVar.f8183b0 = (String) charSequence;
        this.f3161c.d.setText(charSequence);
        g gVar = this.f3161c;
        gVar.getClass();
        gVar.f8170k = false;
    }

    public void setGuidePages(List<Object> list) {
        l lVar = new l(getContext(), list);
        lVar.notifyDataSetChanged();
        int i7 = this.d.f8179a;
        lVar.notifyDataSetChanged();
        setViewPagerAdapter(lVar);
    }

    public void setImageHeightStyle(j jVar) {
        this.d = jVar;
        COUIViewPager2 cOUIViewPager2 = this.f3159a;
        p0 adapter = cOUIViewPager2 != null ? cOUIViewPager2.getAdapter() : null;
        if (adapter instanceof l) {
            int i7 = jVar.f8179a;
            ((l) adapter).notifyDataSetChanged();
        }
    }

    public void setViewPagerAdapter(p0 p0Var) {
        this.f3159a.setAdapter(p0Var);
        if (p0Var instanceof l) {
            int i7 = this.d.f8179a;
            ((l) p0Var).notifyDataSetChanged();
        }
        a();
    }

    public COUIGuideLayoutContentView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUIGuideLayoutContentView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.d = j.DEFAULT;
        this.f3162e = false;
        b();
        this.f3159a.setClickable(false);
        COUIViewPager2 cOUIViewPager2 = this.f3159a;
        cOUIViewPager2.f4091h.f2290b.add(new i(this));
    }
}
