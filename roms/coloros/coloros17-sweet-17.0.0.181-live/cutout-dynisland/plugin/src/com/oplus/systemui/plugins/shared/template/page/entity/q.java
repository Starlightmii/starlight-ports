package com.oplus.systemui.plugins.shared.template.page.entity;

import android.content.Context;
import androidx.viewpager2.widget.ViewPager2;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.shared.data.media.model.w;
import com.oplus.systemui.plugins.shared.template.page.viewmodel.B;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public abstract class q extends c {
    public final Context g;
    public final int h;
    public com.oplus.systemui.plugins.shared.template.common.a i;
    public final InterfaceC0206ge j;
    public m k;
    public boolean l;
    public final Map m;

    public q(Context context, B vm) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(vm, "vm");
        this.g = context;
        this.h = R.layout.single_card_page_root;
        this.j = kotlin.a.b(new w(11, this));
        this.m = kotlin.collections.a.E();
    }

    @Override // com.oplus.systemui.plugins.shared.template.page.entity.g
    public final void f() {
    }

    @Override // com.oplus.systemui.plugins.shared.template.page.entity.g
    public final Map g() {
        return this.m;
    }

    public final ViewPager2 k() {
        Object value = this.j.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ViewPager2) value;
    }
}
