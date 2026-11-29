package com.oplus.systemui.plugins.seedling.data.config;

import android.database.ContentObserver;
import android.os.Handler;
import android.provider.Settings;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.q;
import java.util.function.Consumer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class j extends ContentObserver {
    public final /* synthetic */ int a;
    public final /* synthetic */ l b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(l lVar, Handler handler, int i) {
        super(handler);
        this.a = i;
        this.b = lVar;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        switch (this.a) {
            case 0:
                final l lVar = this.b;
                int i = Settings.Global.getInt(lVar.a.getContentResolver(), "seedling_bubble_switch", 0);
                lVar.f = i;
                o.d("Base", "SettingsSwitchManager", AbstractC0517rj.h(i, "Setting has changed: seedling_bubble_switch="), null, 8);
                final int i2 = 0;
                lVar.c.c(new Consumer() { // from class: com.oplus.systemui.plugins.seedling.data.config.i
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        int i3 = 1;
                        l lVar2 = lVar;
                        switch (i2) {
                            case 0:
                                com.oplus.systemui.plugins.seedling.capsule.strategy.c it = (com.oplus.systemui.plugins.seedling.capsule.strategy.c) obj;
                                Intrinsics.checkNotNullParameter(it, "it");
                                boolean z2 = lVar2.f == 0;
                                com.oplus.systemui.plugins.seedling.capsule.strategy.d dVar = it.a;
                                dVar.getClass();
                                o.t("Capsule", "CapsuleBubbleEx", "onBubbleSwitchChanged: isSwitchOn=" + z2);
                                dVar.h = z2;
                                com.heytap.log.collect.auto.d dVar2 = dVar.a;
                                if (!z2) {
                                    dVar2.i("capsuleToBubble");
                                    com.oplus.systemui.plugins.seedling.statemachine.i.m(new com.oplus.systemui.plugins.seedling.capsule.strategy.a(dVar, i3), new com.oplus.systemui.plugins.seedling.capsule.strategy.a(dVar, 2));
                                } else {
                                    dVar.k();
                                    q qVar = com.oplus.systemui.plugins.seedling.statemachine.i.a;
                                    com.oplus.systemui.plugins.seedling.statemachine.i.k(dVar.k);
                                    if (dVar.h()) {
                                        dVar2.s(-1L, "capsuleToBubble");
                                    }
                                }
                                break;
                            default:
                                com.oplus.systemui.plugins.seedling.card.window.a it2 = (com.oplus.systemui.plugins.seedling.card.window.a) obj;
                                Intrinsics.checkNotNullParameter(it2, "it");
                                int i4 = lVar2.g;
                                it2.getClass();
                                o.t("CapsuleCard", "CardContainerRootViewController", "navBarKey：" + i4);
                                it2.a.r.g();
                                break;
                        }
                    }
                });
                break;
            case 1:
                final l lVar2 = this.b;
                int iB = lVar2.b();
                lVar2.g = iB;
                o.d("Base", "SettingsSwitchManager", AbstractC0517rj.h(iB, "Setting has changed: hide_navigationbar_enable="), null, 8);
                final int i3 = 1;
                lVar2.d.c(new Consumer() { // from class: com.oplus.systemui.plugins.seedling.data.config.i
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        int i4 = 1;
                        l lVar3 = lVar2;
                        switch (i3) {
                            case 0:
                                com.oplus.systemui.plugins.seedling.capsule.strategy.c it = (com.oplus.systemui.plugins.seedling.capsule.strategy.c) obj;
                                Intrinsics.checkNotNullParameter(it, "it");
                                boolean z2 = lVar3.f == 0;
                                com.oplus.systemui.plugins.seedling.capsule.strategy.d dVar = it.a;
                                dVar.getClass();
                                o.t("Capsule", "CapsuleBubbleEx", "onBubbleSwitchChanged: isSwitchOn=" + z2);
                                dVar.h = z2;
                                com.heytap.log.collect.auto.d dVar2 = dVar.a;
                                if (!z2) {
                                    dVar2.i("capsuleToBubble");
                                    com.oplus.systemui.plugins.seedling.statemachine.i.m(new com.oplus.systemui.plugins.seedling.capsule.strategy.a(dVar, i4), new com.oplus.systemui.plugins.seedling.capsule.strategy.a(dVar, 2));
                                } else {
                                    dVar.k();
                                    q qVar = com.oplus.systemui.plugins.seedling.statemachine.i.a;
                                    com.oplus.systemui.plugins.seedling.statemachine.i.k(dVar.k);
                                    if (dVar.h()) {
                                        dVar2.s(-1L, "capsuleToBubble");
                                    }
                                }
                                break;
                            default:
                                com.oplus.systemui.plugins.seedling.card.window.a it2 = (com.oplus.systemui.plugins.seedling.card.window.a) obj;
                                Intrinsics.checkNotNullParameter(it2, "it");
                                int i5 = lVar3.g;
                                it2.getClass();
                                o.t("CapsuleCard", "CardContainerRootViewController", "navBarKey：" + i5);
                                it2.a.r.g();
                                break;
                        }
                    }
                });
                break;
            default:
                l lVar3 = this.b;
                int iA = lVar3.a();
                lVar3.e = iA;
                o.d("Base", "SettingsSwitchManager", AbstractC0517rj.h(iA, "Setting has changed: fluid_settings_capsule_to_card="), null, 8);
                break;
        }
    }
}
