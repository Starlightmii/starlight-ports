package com.oplus.systemui.plugins.shared.data.parse;

import android.content.Context;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.T7;
import com.oplus.systemui.plugins.shared.template.component.model.C0859o;
import com.oplus.systemui.plugins.shared.template.component.model.FontWeight;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class o {
    public final Context a;
    public final C0859o b;
    public final C0859o c;
    public final C0859o d;
    public final C0859o e;
    public final C0859o f;
    public final C0859o g;
    public final C0859o h;
    public final C0859o i;
    public final C0859o j;
    public final C0859o k;
    public final C0859o l;
    public final C0859o m;
    public final C0859o n;
    public final C0859o o;
    public final C0859o p;
    public final C0859o q;
    public final C0859o r;

    public o(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        int iA = T7.a(context, R.color.card_content_title_color);
        int iA2 = T7.a(context, R.color.card_content_text_color);
        float dimension = context.getResources().getDimension(R.dimen.text_mini_size);
        FontWeight fontWeight = FontWeight.c;
        this.b = new C0859o(iA, dimension, 0, fontWeight, 0);
        this.c = new C0859o(iA, context.getResources().getDimension(R.dimen.text_mini_icon_text_size), 0, fontWeight, 0);
        float dimension2 = context.getResources().getDimension(R.dimen.text_icon_text_size);
        FontWeight fontWeight2 = FontWeight.d;
        this.d = new C0859o(iA, dimension2, 1, fontWeight2, 1);
        this.e = new C0859o(iA, context.getResources().getDimension(R.dimen.text_small_size), 0, fontWeight, 1);
        this.f = new C0859o(iA, context.getResources().getDimension(R.dimen.text_regular_size), 0, fontWeight, 1);
        this.g = new C0859o(-1, context.getResources().getDimension(R.dimen.text_small_size), 0, fontWeight, 1);
        this.h = new C0859o(iA, context.getResources().getDimension(R.dimen.text_small_size), 0, fontWeight, 0);
        this.i = new C0859o(iA2, context.getResources().getDimension(R.dimen.text_capsule_mini_size), 0, fontWeight, 0);
        this.j = new C0859o(iA, context.getResources().getDimension(R.dimen.text_large_size), 1, fontWeight2, 1);
        this.k = new C0859o(iA, context.getResources().getDimension(R.dimen.text_small_size), 1, fontWeight2, 1);
        this.l = new C0859o(iA, context.getResources().getDimension(R.dimen.text_regular_size), 0, fontWeight, 1);
        this.m = new C0859o(iA2, context.getResources().getDimension(R.dimen.text_small_size), 0, fontWeight, 1);
        this.n = new C0859o(iA2, context.getResources().getDimension(R.dimen.text_regular_size), 0, fontWeight, 1);
        this.o = new C0859o(iA2, context.getResources().getDimension(R.dimen.text_mini_size), 0, fontWeight, 1);
        this.p = new C0859o(iA2, context.getResources().getDimension(R.dimen.text_micro_size), 0, fontWeight, 1);
        this.q = new C0859o(iA2, context.getResources().getDimension(R.dimen.divider_label_text_size), 0, fontWeight, 1);
        this.r = new C0859o(iA2, context.getResources().getDimension(R.dimen.text_small_size), 0, fontWeight, 1);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof o) && Intrinsics.areEqual(this.a, ((o) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "DefaultContentModels(context=" + this.a + ")";
    }
}
