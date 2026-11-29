package com.coui.appcompat.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import androidx.preference.Preference;
import androidx.preference.c0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t0;
import com.support.appcompat.R$dimen;
import com.support.preference.R$attr;
import com.support.preference.R$layout;
import com.support.preference.R$string;
import com.support.preference.R$styleable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class COUIRecommendedPreference extends Preference {
    public final float T;
    public final int U;

    /* JADX WARN: Illegal instructions before constructor call */
    public COUIRecommendedPreference(Context context, AttributeSet attributeSet) {
        int i9 = R$attr.couiRecommendedPreferenceStyle;
        super(context, attributeSet, i9);
        this.K = R$layout.coui_recommended_preference_layout;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIRecommendedPreference, i9, 0);
        float dimension = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIRecommendedPreference_recommendedCardBgRadius, a8.e.x(com.support.appcompat.R$attr.couiRoundCornerXL, this.f1886a));
        if (o9.e.t() == 1 && s4.a.t() > 37) {
            dimension = this.f1886a.getResources().getDimensionPixelSize(R$dimen.coui_round_corner_xl_radius_normal_16_1);
        }
        this.T = dimension;
        int color = typedArrayObtainStyledAttributes.getColor(R$styleable.COUIRecommendedPreference_recommendedCardBgColor, a8.e.v(com.support.appcompat.R$attr.couiColorContainer4, this.f1886a));
        this.U = color;
        u uVar = new u();
        uVar.E = dimension;
        Paint paint = new Paint(1);
        uVar.F = paint;
        uVar.G = new Path();
        paint.setColor(color);
        if (typedArrayObtainStyledAttributes.getString(R$styleable.COUIRecommendedPreference_recommendedHeaderTitle) == null) {
            this.f1886a.getResources().getString(R$string.bottom_recommended_header_title);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    public final void r(c0 c0Var) {
        super.r(c0Var);
        RecyclerView recyclerView = (RecyclerView) c0Var.itemView;
        t0 adapter = recyclerView.getAdapter();
        if (adapter == null) {
            recyclerView.setHasFixedSize(true);
            recyclerView.setNestedScrollingEnabled(false);
            Context context = this.f1886a;
            recyclerView.setLayoutManager(new LinearLayoutManager(1));
            w wVar = new w();
            ArrayList arrayList = new ArrayList();
            wVar.d = arrayList;
            wVar.f4338a = context;
            wVar.f4339b = this.T;
            wVar.c = this.U;
            arrayList.clear();
            wVar.notifyDataSetChanged();
            recyclerView.setAdapter(wVar);
        } else {
            w wVar2 = (w) adapter;
            wVar2.d.clear();
            wVar2.notifyDataSetChanged();
        }
        recyclerView.setFocusable(false);
    }
}
