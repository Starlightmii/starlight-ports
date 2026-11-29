package com.oplus.systemui.plugins.shared.template.section.factory;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.oplus.seedling.sdk.seedling.SeedlingUIData;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.shared.data.model.LACardSectionStyle;
import com.oplus.systemui.plugins.shared.template.page.entity.t;
import com.oplus.systemui.plugins.shared.template.section.entity.j;
import com.oplus.systemui.plugins.shared.template.section.entity.k;
import com.oplus.systemui.plugins.shared.template.section.entity.l;
import com.oplus.systemui.plugins.shared.template.section.entity.m;
import com.oplus.systemui.plugins.shared.template.section.entity.n;
import com.oplus.systemui.plugins.shared.template.section.entity.s;
import com.oplus.systemui.plugins.shared.template.section.entity.u;
import com.oplus.systemui.plugins.shared.template.section.entity.v;
import com.oplus.systemui.plugins.shared.template.section.entity.w;
import com.oplus.systemui.plugins.shared.template.section.media.C0914q;
import com.oplus.systemui.plugins.shared.template.section.media.F;
import com.oplus.systemui.plugins.shared.template.section.media.K0;
import com.oplus.systemui.plugins.shared.template.section.media.M;
import com.oplus.systemui.plugins.shared.template.section.media.N0;
import com.oplus.systemui.plugins.shared.template.section.media.Y0;
import com.oplus.systemui.plugins.shared.template.section.media.e1;
import com.oplus.systemui.plugins.shared.template.section.media.s1;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static final b a = new b();
    public static final Object b = kotlin.collections.a.J(new Pair(LACardSectionStyle.c, Integer.valueOf(R.layout.card_standard_template)), new Pair(LACardSectionStyle.d, Integer.valueOf(R.layout.card_single_module_template)), new Pair(LACardSectionStyle.f, Integer.valueOf(R.layout.card_button_template)), new Pair(LACardSectionStyle.e, Integer.valueOf(R.layout.card_custom_template)), new Pair(LACardSectionStyle.g, Integer.valueOf(R.layout.card_symmetry_template)), new Pair(LACardSectionStyle.h, Integer.valueOf(R.layout.card_infos_template)), new Pair(LACardSectionStyle.i, Integer.valueOf(R.layout.card_image_text_template)), new Pair(LACardSectionStyle.k, Integer.valueOf(R.layout.card_progress_button_template)), new Pair(LACardSectionStyle.j, Integer.valueOf(R.layout.card_divider_template)), new Pair(LACardSectionStyle.l, Integer.valueOf(R.layout.card_progress_template)), new Pair(LACardSectionStyle.m, Integer.valueOf(R.layout.media_card_section)), new Pair(LACardSectionStyle.o, Integer.valueOf(R.layout.media_mini_card_section)), new Pair(LACardSectionStyle.p, Integer.valueOf(R.layout.media_immersive_card_section)), new Pair(LACardSectionStyle.n, Integer.valueOf(R.layout.media_multi_card_section)));

    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object, java.util.Map] */
    public static w a(Context context, Context hostContext, LACardSectionStyle sectionStyle, com.oplus.systemui.plugins.shared.template.section.viewmodel.a vm, t tVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(hostContext, "hostContext");
        Intrinsics.checkNotNullParameter(sectionStyle, "sectionStyle");
        Intrinsics.checkNotNullParameter(vm, "vm");
        Integer num = (Integer) b.get(sectionStyle);
        if (num != null) {
            View viewInflate = LayoutInflater.from(context).inflate(num.intValue(), (ViewGroup) null, false);
            ViewGroup viewGroup = viewInflate instanceof ViewGroup ? (ViewGroup) viewInflate : null;
            if (viewGroup != null) {
                viewGroup.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
                viewGroup.setImportantForAccessibility(2);
                switch (sectionStyle.ordinal()) {
                    case 1:
                        return new s(context, vm, viewGroup);
                    case 2:
                        return new u(context, vm, viewGroup);
                    case 3:
                        return new k(context, vm, viewGroup);
                    case 4:
                        return new j(context, vm, viewGroup, tVar);
                    case 5:
                        return new v(context, vm, viewGroup);
                    case 6:
                        return new n(context, vm, viewGroup, 0);
                    case 7:
                        return new m(context, vm, viewGroup, tVar);
                    case 8:
                        return new l(context, vm, viewGroup);
                    case 9:
                        return new com.oplus.systemui.plugins.shared.template.section.entity.t(context, vm, viewGroup, tVar);
                    case 10:
                        return new n(context, vm, viewGroup, 1);
                    case SeedlingUIData.REMIND_LEVEL_STRONG_SHORT /* 11 */:
                        return new s1(context, (K0) vm, viewGroup, tVar);
                    case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
                        LACardSectionStyle lACardSectionStyle = LACardSectionStyle.b;
                        return new e1(context, (M) vm, viewGroup, tVar);
                    case SeedlingUIData.REMIND_LEVEL_STRONG_ALWAYS /* 13 */:
                        return new N0(context, (F) vm, viewGroup);
                    case 14:
                        viewGroup.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                        return new Y0(context, hostContext, (C0914q) vm, viewGroup);
                }
            }
        }
        return null;
    }

    public final /* bridge */ /* synthetic */ w b(Context context, Context context2, Enum r3, com.oplus.systemui.plugins.shared.template.section.viewmodel.a aVar) {
        return a(context, context2, (LACardSectionStyle) r3, aVar, null);
    }
}
