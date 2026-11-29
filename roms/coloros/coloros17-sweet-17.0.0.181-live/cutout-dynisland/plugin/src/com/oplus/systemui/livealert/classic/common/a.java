package com.oplus.systemui.livealert.classic.common;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import android.os.Handler;
import android.service.notification.StatusBarNotification;
import com.coui.appcompat.vibrateutil.VibrateUtils;
import com.heytap.log.strategy.f;
import com.oplus.content.OplusFeatureConfigManager;
import com.oplus.seedling.sdk.seedling.SeedlingUIData;
import com.oplus.systemui.livealert.seedling.origin.C;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.livealert.lib.l;
import com.oplus.systemui.plugins.seedling.animatorscenes.AbstractC0751b;
import com.oplus.systemui.plugins.seedling.animatorscenes.C0749a;
import com.oplus.systemui.plugins.seedling.capsule.m;
import com.oplus.systemui.plugins.seedling.data.config.g;
import com.oplus.systemui.plugins.seedling.data.config.n;
import com.oplus.systemui.plugins.seedling.plugin.ContextHandler;
import com.oplus.systemui.plugins.shared.data.parse.r;
import com.oplus.wrapper.os.SystemProperties;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharDirectionality;
import pantanal.annotaions.EntranceTypeKt;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Function0 {
    public final /* synthetic */ int b;

    public /* synthetic */ a(int i) {
        this.b = i;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0048  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object objA;
        Resources resources;
        String string;
        Resources resources2;
        String string2;
        boolean z = true;
        switch (this.b) {
            case 0:
                return new b("DefaultLiveAlertSource", 10);
            case 1:
                l lVar = c.b.i().a;
                if (lVar == null) {
                    return null;
                }
                Object obj = b.c;
                Handler workHandler = f.w().a();
                Context context = lVar.b;
                Intrinsics.checkNotNullParameter(context, "context");
                Context hostContext = lVar.a;
                Intrinsics.checkNotNullParameter(hostContext, "hostContext");
                Intrinsics.checkNotNullParameter(workHandler, "workHandler");
                Intrinsics.checkNotNullParameter(StatusBarNotification.class, "clazz");
                if (Intrinsics.areEqual(StatusBarNotification.class, StatusBarNotification.class)) {
                    return new r(context, hostContext);
                }
                return null;
            case 2:
                return new com.oplus.systemui.livealert.notification.common.a("NotificationLiveAlertSource", 10);
            case 3:
                return new com.oplus.systemui.livealert.seedling.common.a("DataSeedlingBg", -10);
            case 4:
                return new C();
            case 5:
                return new com.oplus.systemui.livealert.template.common.a("TemplateLiveAlertSource", 10);
            case 6:
                return Boolean.valueOf(OplusFeatureConfigManager.getInstance().hasFeature("oplus.hardware.type.tablet"));
            case 7:
                return Boolean.valueOf((com.oplus.systemui.plugins.common.config.a.d() || ((Boolean) com.oplus.systemui.plugins.common.config.a.h.getValue()).booleanValue()) ? false : true);
            case 8:
                return Boolean.valueOf(com.oplus.systemui.plugins.common.config.a.a());
            case 9:
                return Boolean.valueOf(SystemProperties.getBoolean("ro.oplus.config.go", false));
            case 10:
                return Integer.valueOf(SystemProperties.getInt("oplus.software.lockscreen.capsule_default_state", 0));
            case SeedlingUIData.REMIND_LEVEL_STRONG_SHORT /* 11 */:
                if (!OplusFeatureConfigManager.getInstance().hasFeature("oplus.hardware.type.fold") && !OplusFeatureConfigManager.getInstance().hasFeature("oplus.software.revise_square_display_orientation")) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
                if (!OplusFeatureConfigManager.getInstance().hasFeature("oplus.software.systemui.pin_task") && !SystemProperties.getBoolean("persist.debug.pin_task", false)) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case SeedlingUIData.REMIND_LEVEL_STRONG_ALWAYS /* 13 */:
                return Boolean.valueOf(SystemProperties.getBoolean("persist.debug.lite_livealert", false));
            case 14:
                return Boolean.valueOf(OplusFeatureConfigManager.getInstance().hasFeature("oplus.software.support_fluid_entry") && !((Boolean) com.oplus.systemui.plugins.common.config.a.d.getValue()).booleanValue());
            case 15:
                if (!OplusFeatureConfigManager.getInstance().hasFeature("oplus.software.support_lite_livealert") && !((Boolean) com.oplus.systemui.plugins.common.config.a.d.getValue()).booleanValue()) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 16:
                return Boolean.valueOf(OplusFeatureConfigManager.getInstance().hasFeature("oplus.software.fold_remap_display_disabled"));
            case 17:
                return Boolean.valueOf(com.oplus.systemui.plugins.common.config.a.c() && !((Boolean) com.oplus.systemui.plugins.common.config.a.g.getValue()).booleanValue());
            case 18:
                return CharDirectionality.directionalityMap_delegate$lambda$1();
            case 19:
                C0749a c0749a = new C0749a();
                c0749a.a = new AtomicBoolean(false);
                return c0749a;
            case EntranceTypeKt.ENTRANCE_HOST_ID_STATUS_BAR /* 20 */:
                return Unit.a;
            case 21:
                com.oplus.systemui.plugins.seedling.base.l lVar2 = new com.oplus.systemui.plugins.seedling.base.l();
                lVar2.a = new RectF();
                return lVar2;
            case 22:
                return new com.oplus.systemui.plugins.seedling.capsule.l();
            case 23:
                if (AbstractC0751b.c) {
                    return new m();
                }
                return null;
            case 24:
                Float fValueOf = Float.valueOf(0.1f);
                return kotlin.collections.a.K(new Pair(1, fValueOf), new Pair(2, Float.valueOf(0.15f)), new Pair(3, fValueOf));
            case VibrateUtils.MIN_VIBRATOR_TIME /* 25 */:
                return Boolean.valueOf(com.oplus.systemui.plugins.common.util.a.b());
            case 26:
                try {
                    if (com.oplus.systemui.plugins.common.config.a.b()) {
                        Context pluginCtx = ContextHandler.Companion.getInstance().getPluginCtx();
                        if (pluginCtx == null || (resources2 = pluginCtx.getResources()) == null || (string2 = resources2.getString(R.string.lite_seedling_config_version)) == null) {
                            objA = null;
                        } else {
                            objA = Long.valueOf(Long.parseLong(string2));
                        }
                    } else {
                        Context pluginCtx2 = ContextHandler.Companion.getInstance().getPluginCtx();
                        if (pluginCtx2 == null || (resources = pluginCtx2.getResources()) == null || (string = resources.getString(R.string.seedling_config_version)) == null) {
                            objA = null;
                        } else {
                            objA = Long.valueOf(Long.parseLong(string));
                        }
                    }
                    break;
                } catch (Throwable th) {
                    objA = kotlin.b.a(th);
                }
                Long l = (Long) (objA instanceof Result.Failure ? null : objA);
                return Long.valueOf(l != null ? l.longValue() : -1L);
            case 27:
                return new n();
            case 28:
                return new g();
            default:
                return new com.oplus.systemui.plugins.seedling.notification.rule.b();
        }
    }
}
