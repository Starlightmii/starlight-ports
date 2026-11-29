package com.oplus.systemui.plugins.seedling.data.config;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.seedling.engine.utils.ListenerContainer$RepeatStrategy;
import com.oplus.wrapper.provider.Settings;

/* JADX INFO: loaded from: classes.dex */
public final class l {
    public static final com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e l = new com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e(5);
    public static volatile l m;
    public final Context a;
    public final InterfaceC0206ge b = kotlin.a.b(new com.oplus.systemui.livealert.classic.origin.a(12, this));
    public final com.oplus.systemui.plugins.seedling.engine.utils.d c;
    public final com.oplus.systemui.plugins.seedling.engine.utils.d d;
    public int e;
    public int f;
    public int g;
    public final j h;
    public final j i;
    public final j j;
    public final k k;

    public l(Context context) {
        this.a = context;
        ListenerContainer$RepeatStrategy listenerContainer$RepeatStrategy = ListenerContainer$RepeatStrategy.b;
        this.c = new com.oplus.systemui.plugins.seedling.engine.utils.d();
        this.d = new com.oplus.systemui.plugins.seedling.engine.utils.d();
        this.e = -1;
        this.f = -1;
        this.g = -1;
        this.h = new j(this, new Handler(Looper.getMainLooper()), 2);
        this.i = new j(this, new Handler(Looper.getMainLooper()), 0);
        this.j = new j(this, new Handler(Looper.getMainLooper()), 1);
        this.k = new k(0, this);
    }

    public final int a() {
        try {
            return Settings.Secure.getIntForUser(this.a.getContentResolver(), "fluid_settings_capsule_to_card", 1, ((com.oplus.systemui.plugins.baseservice.i) com.heytap.log.strategy.f.r(com.oplus.systemui.plugins.baseservice.i.class)).f);
        } catch (IllegalArgumentException unused) {
            return 1;
        }
    }

    public final int b() {
        int intForUser = -1;
        try {
            intForUser = Settings.Secure.getIntForUser(this.a.getContentResolver(), "hide_navigationbar_enable", -1, ((com.oplus.systemui.plugins.baseservice.i) com.heytap.log.strategy.f.r(com.oplus.systemui.plugins.baseservice.i.class)).f);
        } catch (IllegalArgumentException unused) {
        }
        this.g = intForUser;
        return intForUser;
    }
}
