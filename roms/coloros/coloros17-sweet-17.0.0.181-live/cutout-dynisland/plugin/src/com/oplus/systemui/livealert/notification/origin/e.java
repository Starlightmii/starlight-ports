package com.oplus.systemui.livealert.notification.origin;

import android.animation.Animator;
import android.app.Notification;
import android.app.PendingIntent;
import android.graphics.Color;
import android.graphics.RectF;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import com.android.systemui.plugins.anim.SpringAnimWrapper;
import com.oplus.systemui.livealert.classic.origin.g;
import com.oplus.systemui.livealert.classic.origin.j;
import com.oplus.systemui.livealert.classic.origin.l;
import com.oplus.systemui.livealert.classic.origin.m;
import com.oplus.systemui.livealert.classic.origin.n;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.livealert.lib.ViewSize;
import com.oplus.systemui.plugins.livealert.lib.ViewStatus;
import com.oplus.systemui.plugins.livealert.lib.f;
import com.oplus.systemui.plugins.livealert.lib.h;
import com.oplus.systemui.plugins.livealert.lib.i;
import com.oplus.systemui.plugins.livealert.lib.k;
import com.oplus.systemui.plugins.shared.template.wrapper.impl.u;
import java.util.ArrayList;
import java.util.Map;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class e extends com.oplus.systemui.plugins.livealert.lib.a implements h, f {
    public final d b;
    public final u c;
    public final ViewSize d;
    public i e;
    public final Bundle f;
    public boolean g;
    public boolean h;
    public boolean i;
    public final n j;

    public e(d notificationLADataModel, u viewWrapper, ViewSize viewSize) {
        Intrinsics.checkNotNullParameter(notificationLADataModel, "notificationLADataModel");
        Intrinsics.checkNotNullParameter(viewWrapper, "viewWrapper");
        Intrinsics.checkNotNullParameter(viewSize, "viewSize");
        this.b = notificationLADataModel;
        this.c = viewWrapper;
        this.d = viewSize;
        this.f = new Bundle();
        this.j = new n(1, this);
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.a
    public final void A(int i) {
        boolean z = i == 2;
        this.f.putBoolean("notifyLockImmersiveMode", z);
        this.c.p(new g(18, z));
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.a
    public final void B(boolean z) {
        this.f.putBoolean("isFullScreen", z);
        this.c.p(new g(17, z));
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.a
    public final void C(int i, boolean z) {
        Bundle bundle = this.f;
        bundle.putBoolean("keyguardShowing", z);
        bundle.putInt("keyguardState", i);
        this.c.p(new j(z, i, 1));
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.a
    public final void D(boolean z) {
        this.f.putBoolean("isScreenOn", z);
        this.c.p(new g(16, z));
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.a
    public final void E() {
        this.c.n();
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.a
    public final void F(int i) {
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.a
    public final void G(boolean z) {
        this.f.putBoolean("lockImmersiveEnable", z);
        this.c.p(new g(15, z));
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.a
    public final void H(int i) {
        this.f.putInt("maxHeight", i);
        this.c.p(new com.oplus.systemui.livealert.classic.origin.f(i, 7));
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.f
    public final EmptyList a(Bundle config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return this.c.j(config);
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.h
    public final Object b(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.c.b(key);
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.h
    public final ViewSize d() {
        return this.d;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.f
    public final void e(ViewStatus targetStatus) {
        Intrinsics.checkNotNullParameter(targetStatus, "targetStatus");
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.h
    public final View f(boolean z) {
        if (this.h) {
            return null;
        }
        FrameLayout frameLayoutK = this.c.k();
        if (!this.i && !this.h) {
            this.i = true;
            frameLayoutK.addOnAttachStateChangeListener(this.j);
        }
        return frameLayoutK;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.h
    public final void g(k kVar) {
        this.c.f(new com.oplus.systemui.plugins.baseservice.common.d(5, kVar));
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.f
    public final void h(boolean z) {
        this.f.putBoolean("canStartAnimation", z);
        this.c.p(new g(13, z));
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.f
    public final void i() {
        this.f.putBoolean("notifyCanStartPreAnimation", true);
        this.c.p(new m(1));
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.f
    public final Animator j(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Object objB = this.c.b(key);
        if (objB instanceof Animator) {
            return (Animator) objB;
        }
        return null;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.f
    public final void k(ViewStatus startStatus) {
        Intrinsics.checkNotNullParameter(startStatus, "startStatus");
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.h
    public final void m(i iVar) {
        this.e = iVar;
        u uVar = this.c;
        if (iVar == null) {
            uVar.h = null;
        } else {
            uVar.h = new com.heytap.log.collect.auto.d(5, iVar, this);
        }
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.f
    public final SpringAnimWrapper n(Bundle config) {
        Intrinsics.checkNotNullParameter(config, "config");
        config.getInt("fromState", 0);
        config.getInt("toState", 0);
        return this.c.e(config);
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.a
    public final void o(boolean z) {
        this.f.putBoolean("blockViewUpdate", z);
        this.c.p(new g(19, z));
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.a
    public final void p(Bundle currentUiConfig) {
        Intrinsics.checkNotNullParameter(currentUiConfig, "currentUiConfig");
        if (currentUiConfig.isEmpty()) {
            return;
        }
        this.f.putAll(currentUiConfig);
        this.c.p(new com.oplus.systemui.livealert.classic.origin.k(1, currentUiConfig));
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0056 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.oplus.systemui.plugins.livealert.lib.h
    public final Boolean performClick(Map map) {
        PendingIntent pendingIntent;
        i iVar;
        if (this.c.a()) {
            return Boolean.TRUE;
        }
        d dVar = this.b;
        Notification notification = dVar.a.getNotification();
        PendingIntent pendingIntent2 = notification != null ? notification.contentIntent : null;
        if (pendingIntent2 == null) {
            Notification notification2 = dVar.a.getNotification();
            pendingIntent = notification2 != null ? notification2.fullScreenIntent : null;
        } else {
            pendingIntent = pendingIntent2;
        }
        if (pendingIntent == null) {
            return Boolean.FALSE;
        }
        boolean z = true;
        View viewF = f(true);
        if (viewF == null) {
            return Boolean.FALSE;
        }
        boolean zIsActivity = pendingIntent.isActivity();
        if (!zIsActivity || (iVar = this.e) == null) {
            try {
                pendingIntent.send();
            } catch (PendingIntent.CanceledException e) {
                o.h("StatusBar", "NotificationViewWrapper", "PendingIntent send failed: " + e.getMessage(), e);
            }
            z = zIsActivity;
        } else if (!i.a(iVar, this.b, viewF, new ArrayList(), dVar.y(), pendingIntent, 32)) {
            pendingIntent.send();
            z = zIsActivity;
        }
        return Boolean.valueOf(z);
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.a
    public final void s(RectF rect) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        this.f.putParcelable("cameraConfig", rect);
        this.c.p(new com.oplus.systemui.livealert.classic.origin.i(rect, 1));
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.a
    public final void t(int i) {
        boolean z = i != 0;
        this.f.putBoolean("disableBgColor", z);
        this.c.p(new g(10, z));
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.a
    public final void u(int i) {
        this.f.putInt("enableLight", i);
        this.c.p(new com.oplus.systemui.livealert.classic.origin.f(i, 6));
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.a
    public final void v(boolean z) {
        this.f.putBoolean("isDark", z);
        this.c.p(new g(11, z));
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.a
    public final void w(String color) {
        int color2;
        Intrinsics.checkNotNullParameter(color, "color");
        try {
            color2 = Color.parseColor(color);
        } catch (IllegalArgumentException unused) {
            color2 = -1;
        }
        this.f.putInt("lockscreenCapsuleTextColor", color2);
        this.c.p(new com.oplus.systemui.livealert.classic.origin.f(color2, 5));
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.a
    public final void x(float f) {
        this.f.putFloat("capsuleMiddleBlankWidth", f);
        this.c.p(new l(f, 1));
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.a
    public final void y(boolean z) {
        this.f.putBoolean("needDisplayStroke", z);
        this.c.p(new g(14, z));
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.a
    public final void z(boolean z) {
        this.f.putBoolean("isAlwaysOnDisplayMode", z);
        this.c.p(new g(12, z));
    }
}
