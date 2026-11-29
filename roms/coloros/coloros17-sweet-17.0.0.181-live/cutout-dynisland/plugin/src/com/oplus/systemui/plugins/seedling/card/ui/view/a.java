package com.oplus.systemui.plugins.seedling.card.ui.view;

import android.content.Context;
import android.view.ViewConfiguration;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.oplus.systemui.plugins.shared.template.component.media.view.ViewPager2Container;
import com.oplus.systemui.plugins.shared.template.section.media.q1;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Function0 {
    public final /* synthetic */ int b;
    public final /* synthetic */ Context c;

    public /* synthetic */ a(Context context, int i) {
        this.b = i;
        this.c = context;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Context context = this.c;
        switch (this.b) {
            case 0:
                int i = CardContainer.x;
                return new com.oplus.systemui.plugins.seedling.card.ui.adapter.d(context);
            case 1:
                int i2 = CardContainer.x;
                return new LinearLayoutManager(context, 1, false);
            case 2:
                int i3 = ViewPager2Container.f;
                return Integer.valueOf(ViewConfiguration.get(context).getScaledTouchSlop());
            case 3:
                return new q1(context);
            default:
                return Integer.valueOf(ViewConfiguration.get(context).getScaledTouchSlop());
        }
    }
}
