package com.oplus.systemui.plugins.seedling.notification.rule;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import com.android.systemui.plugins.OplusPluginDependency;
import com.android.systemui.plugins.Plugin;
import com.android.systemui.plugins.statusbar.UserProxy;
import com.oplus.seedling.sdk.seedling.SeedlingUIData;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.AbstractC0324kl;
import com.oplus.systemui.plugins.r8.C0057b4;
import com.oplus.systemui.plugins.r8.C0369ma;
import com.oplus.systemui.plugins.r8.H6;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e;
import com.oplus.systemui.plugins.seedling.plugin.ContextHandler;
import com.oplus.systemui.plugins.seedling.plugin.PluginProxyManager;
import com.oplus.systemui.plugins.seedling.plugin.process.CallHandler;
import com.oplus.systemui.plugins.seedling.state.h;
import com.oplus.systemui.plugins.shared.data.protocol.f;
import com.oplus.systemui.plugins.shared.data.protocol.g;
import com.oplus.systemui.plugins.shared.data.protocol.i;
import com.oplus.systemui.plugins.shared.data.protocol.j;
import com.oplus.systemui.plugins.shared.data.protocol.k;
import com.oplus.systemui.plugins.shared.data.protocol.l;
import com.oplus.systemui.plugins.shared.data.protocol.m;
import com.oplus.systemui.plugins.shared.data.protocol.n;
import com.oplus.systemui.plugins.shared.data.protocol.o;
import com.oplus.systemui.plugins.shared.data.protocol.p;
import com.oplus.systemui.plugins.shared.data.protocol.q;
import com.oplus.systemui.plugins.shared.template.component.media.view.LyricsRecyclerView;
import com.oplus.systemui.plugins.shared.template.component.media.view.TimeTextView;
import com.oplus.systemui.plugins.shared.template.component.view.IconLabelView;
import java.text.NumberFormat;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import pantanal.annotaions.EntranceTypeKt;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements Function0 {
    public final /* synthetic */ int b;

    public /* synthetic */ c(int i) {
        this.b = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Resources resources;
        String strU;
        String strU2;
        e eVar = com.oplus.systemui.plugins.shared.data.protocol.a.c;
        boolean z = false;
        switch (this.b) {
            case 0:
                return new d();
            case 1:
                return (UserProxy) OplusPluginDependency.get((Plugin) null, UserProxy.class);
            case 2:
                return PluginProxyManager.instance_delegate$lambda$1();
            case 3:
                return new h();
            case 4:
                com.oplus.systemui.plugins.seedling.util.b bVar = new com.oplus.systemui.plugins.seedling.util.b();
                bVar.start();
                return bVar;
            case 5:
                Object obj = com.oplus.systemui.plugins.seedling.util.b.c;
                return new Handler(com.heytap.log.core.bean.b.q().getLooper());
            case 6:
                Context pluginContext = CallHandler.Companion.getInstance().getPluginContext();
                if (pluginContext == null || (resources = pluginContext.getResources()) == null) {
                    return null;
                }
                return resources.getStringArray(R.array.call_service_id_list);
            case 7:
                Context sysUiCtx = ContextHandler.Companion.getInstance().getSysUiCtx();
                if (sysUiCtx != null && (strU = AbstractC0324kl.u(sysUiCtx.getContentResolver(), "com.oplus.systemui.livealert_effect_light.enable", "boolean")) != null) {
                    z = "".equals(strU) ? true : Boolean.parseBoolean(strU);
                }
                return Boolean.valueOf(z);
            case 8:
                Context sysUiCtx2 = ContextHandler.Companion.getInstance().getSysUiCtx();
                if (sysUiCtx2 != null && (strU2 = AbstractC0324kl.u(sysUiCtx2.getContentResolver(), "com.oplus.appcompat.texture_effect.Enable", "boolean")) != null) {
                    z = "".equals(strU2) ? true : Boolean.parseBoolean(strU2);
                }
                return Boolean.valueOf(z);
            case 9:
                ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
                Intrinsics.checkNotNullExpressionValue(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
                return new C0369ma(executorServiceNewSingleThreadExecutor);
            case 10:
                return eVar.F();
            case SeedlingUIData.REMIND_LEVEL_STRONG_SHORT /* 11 */:
                return eVar.F();
            case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
                return H6.S(j.e, k.e, q.e, p.e, f.e, m.e, com.oplus.systemui.plugins.shared.data.protocol.e.e, g.e, com.oplus.systemui.plugins.shared.data.protocol.h.e, l.e, o.e, n.e, i.e);
            case SeedlingUIData.REMIND_LEVEL_STRONG_ALWAYS /* 13 */:
                return Unit.a;
            case 14:
                return Unit.a;
            case 15:
                return Unit.a;
            case 16:
                InterfaceC0206ge interfaceC0206ge = LyricsRecyclerView.A;
                return RenderEffect.createBlurEffect(0.0f, 0.0f, Shader.TileMode.CLAMP);
            case 17:
                InterfaceC0206ge interfaceC0206ge2 = LyricsRecyclerView.A;
                return RenderEffect.createBlurEffect(6.0f, 6.0f, Shader.TileMode.CLAMP);
            case 18:
                int i = TimeTextView.k;
                return NumberFormat.getIntegerInstance();
            case 19:
                Paint paint = new Paint();
                paint.setColor(-1);
                paint.setStyle(Paint.Style.FILL);
                paint.setAntiAlias(true);
                return paint;
            case EntranceTypeKt.ENTRANCE_HOST_ID_STATUS_BAR /* 20 */:
                int i2 = IconLabelView.v;
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setColor(IconLabelView.v);
                gradientDrawable.setAlpha(100);
                return gradientDrawable;
            case 21:
                return Unit.a;
            case 22:
                return Unit.a;
            case 23:
                return new C0057b4(2);
            default:
                return new C0057b4(1);
        }
    }
}
