package com.oplus.systemui.livealert.classic.origin;

import android.animation.Animator;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Color;
import android.graphics.RectF;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.android.systemui.plugins.anim.SpringAnimWrapper;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.livealert.lib.ViewSize;
import com.oplus.systemui.plugins.livealert.lib.ViewStatus;
import com.oplus.systemui.plugins.r8.C0294jj;
import com.oplus.systemui.plugins.r8.H6;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.systemui.plugins.r8.Lg;
import com.oplus.systemui.plugins.r8.Lm;
import com.oplus.systemui.plugins.r8.Q3;
import com.oplus.systemui.plugins.shared.template.component.media.view.SmartShapeableImageView;
import com.oplus.systemui.plugins.shared.template.page.entity.t;
import com.oplus.systemui.plugins.shared.template.section.media.C0890e;
import com.oplus.systemui.plugins.shared.template.section.media.C0914q;
import com.oplus.systemui.plugins.shared.template.section.media.K0;
import com.oplus.systemui.plugins.shared.template.section.media.T0;
import com.oplus.systemui.plugins.shared.template.section.media.Y0;
import com.oplus.systemui.plugins.shared.template.section.media.b1;
import com.oplus.systemui.plugins.shared.template.section.media.c1;
import com.oplus.systemui.plugins.shared.template.section.media.e1;
import com.oplus.systemui.plugins.shared.template.section.media.s1;
import com.oplus.systemui.plugins.shared.template.wrapper.impl.u;
import com.oplus.utrace.db.UTraceSQLiteHelperKt;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.p;

/* JADX INFO: loaded from: classes.dex */
public final class o extends com.oplus.systemui.plugins.livealert.lib.a implements com.oplus.systemui.plugins.livealert.lib.h, com.oplus.systemui.plugins.livealert.lib.f {
    public final e b;
    public final u c;
    public final ViewSize d;
    public com.oplus.systemui.plugins.livealert.lib.i e;
    public final Bundle f;
    public boolean g;
    public boolean h;
    public boolean i;
    public final n j;

    public o(e defaultLiveAlertDataModel, u viewWrapper, ViewSize viewSize) {
        Intrinsics.checkNotNullParameter(defaultLiveAlertDataModel, "defaultLiveAlertDataModel");
        Intrinsics.checkNotNullParameter(viewWrapper, "viewWrapper");
        Intrinsics.checkNotNullParameter(viewSize, "viewSize");
        this.b = defaultLiveAlertDataModel;
        this.c = viewWrapper;
        this.d = viewSize;
        this.f = new Bundle();
        this.j = new n(0, this);
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.a
    public final void A(int i) {
        boolean z = i == 2;
        this.f.putBoolean("notifyLockImmersiveMode", z);
        this.c.p(new g(5, z));
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.a
    public final void B(boolean z) {
        this.f.putBoolean("isFullScreen", z);
        this.c.p(new g(7, z));
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.a
    public final void C(int i, boolean z) {
        Bundle bundle = this.f;
        bundle.putBoolean("keyguardShowing", z);
        bundle.putInt("keyguardState", i);
        this.c.p(new j(z, i, 0));
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.a
    public final void D(boolean z) {
        this.f.putBoolean("isScreenOn", z);
        this.c.p(new g(4, z));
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
        this.c.p(new g(0, z));
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.a
    public final void H(int i) {
        this.f.putInt("maxHeight", i);
        this.c.p(new f(i, 4));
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
    public final void c(PrintWriter pw) {
        Intrinsics.checkNotNullParameter(pw, "pw");
        pw.println("\tDefaultViewWrapper " + hashCode());
        pw.println("\t\tviewSize:" + this.d);
        pw.println("\t\tdestroyed:" + this.h);
        pw.println("\t\tuiConfig:" + this.f);
        pw.println("\t\tblockReasons:" + L6.u0(this.a));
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
    public final void g(com.oplus.systemui.plugins.livealert.lib.k kVar) {
        this.c.f(new com.heytap.log.collect.auto.d(4, kVar, this));
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.f
    public final void h(boolean z) {
        this.f.putBoolean("canStartAnimation", z);
        this.c.p(new g(9, z));
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.f
    public final void i() {
        this.f.putBoolean("notifyCanStartPreAnimation", true);
        this.c.p(new m(0));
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
    public final void m(com.oplus.systemui.plugins.livealert.lib.i iVar) {
        this.e = iVar;
        u uVar = this.c;
        if (iVar == null) {
            uVar.h = null;
        } else {
            uVar.h = new com.heytap.log.collect.auto.d(3, iVar, this);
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
        this.c.p(new g(1, z));
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.f
    public final void onPreChange(Bundle bundle) {
        b1 b1Var;
        String str;
        boolean z;
        Object obj;
        char c;
        s1 s1Var;
        Context context;
        float f;
        String str2 = "bundle";
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        int i = bundle.getInt("toState");
        this.f.putInt("toState", i);
        f fVar = new f(i, 2);
        u uVar = this.c;
        uVar.p(fVar);
        uVar.getClass();
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        com.oplus.systemui.plugins.shared.template.page.entity.g gVar = uVar.g;
        boolean z2 = true;
        Object obj2 = null;
        char c2 = 2;
        if (!(gVar instanceof com.oplus.systemui.plugins.shared.template.page.entity.i)) {
            if (gVar instanceof t) {
                Intrinsics.checkNotNull(gVar, "null cannot be cast to non-null type com.oplus.systemui.plugins.shared.template.page.entity.SingleCardPage");
                t tVar = (t) gVar;
                tVar.getClass();
                Intrinsics.checkNotNullParameter(bundle, "bundle");
                Object obj3 = tVar.n.get(UTraceSQLiteHelperKt.COL_INFO);
                e1 e1Var = obj3 instanceof e1 ? (e1) obj3 : null;
                if (e1Var != null) {
                    Intrinsics.checkNotNullParameter(bundle, "bundle");
                    b1 b1Var2 = e1Var.t;
                    b1Var2.getClass();
                    Intrinsics.checkNotNullParameter(bundle, "bundle");
                    int itemCount = b1Var2.getItemCount();
                    int i2 = 0;
                    while (i2 < itemCount) {
                        Intrinsics.checkNotNullParameter(bundle, str2);
                        c1 c1VarA = b1Var2.a(i2);
                        if (c1VarA == null || (s1Var = c1VarA.b) == null) {
                            b1Var = b1Var2;
                            str = str2;
                            z = z2;
                            obj = obj2;
                            c = c2;
                        } else {
                            Intrinsics.checkNotNullParameter(bundle, str2);
                            boolean z3 = bundle.getBoolean("animate", z2);
                            K0 k0 = s1Var.k;
                            Object value = ((p) k0.h.b).getValue();
                            int i3 = s1Var.m0;
                            Lm lm = k0.b;
                            int i4 = ((com.oplus.systemui.plugins.shared.data.model.h) lm.getValue()).u;
                            int iHashCode = s1Var.hashCode();
                            b1Var = b1Var2;
                            StringBuilder sb = new StringBuilder("onPreChange bundle=");
                            sb.append(bundle);
                            str = str2;
                            sb.append(" pkg=");
                            sb.append(value);
                            sb.append(" position=");
                            com.heytap.log.a.x(sb, i3, " mediaIndex=", i4, " section=");
                            sb.append(iHashCode);
                            obj = null;
                            com.oplus.systemui.plugins.common.util.o.d("Template", "MediaPlayerSection", sb.toString(), null, 8);
                            if (z3 && s1Var.m0 == ((com.oplus.systemui.plugins.shared.data.model.h) lm.getValue()).u) {
                                int i5 = bundle.getInt("toState");
                                z = true;
                                c = 2;
                                if (i5 != 1) {
                                    s1Var.A.d(i5 == 2);
                                    s1Var.B.d(i5 == 2);
                                }
                            } else {
                                z = true;
                                c = 2;
                                T0 t0 = s1Var.a0;
                                if (t0 != null) {
                                    t0.b();
                                }
                            }
                        }
                        i2++;
                        c2 = c;
                        b1Var2 = b1Var;
                        obj2 = obj;
                        z2 = z;
                        str2 = str;
                    }
                    return;
                }
                return;
            }
            return;
        }
        Intrinsics.checkNotNull(gVar, "null cannot be cast to non-null type com.oplus.systemui.plugins.shared.template.page.entity.ImmersiveCardPage");
        com.oplus.systemui.plugins.shared.template.page.entity.i iVar = (com.oplus.systemui.plugins.shared.template.page.entity.i) gVar;
        iVar.getClass();
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Object obj4 = iVar.m.get(UTraceSQLiteHelperKt.COL_INFO);
        Y0 y0 = obj4 instanceof Y0 ? (Y0) obj4 : null;
        if (y0 != null) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            int i6 = bundle.getInt("toState", 0);
            boolean z4 = bundle.getBoolean("animate", true);
            C0914q c0914q = y0.e;
            boolean zBooleanValue = ((Boolean) ((p) c0914q.l.b).getValue()).booleanValue();
            C0294jj c0294jj = c0914q.m;
            com.oplus.systemui.plugins.common.util.o.d("Template", "MediaPlayerImmersiveSection", "onPreChange bundle=" + bundle + ", " + zBooleanValue + ", " + ((p) c0294jj.b).getValue(), null, 8);
            Lg lg = c0294jj.b;
            if (z4) {
                if (i6 == 2) {
                    if (zBooleanValue || (((p) lg).getValue() instanceof com.oplus.systemui.plugins.shared.template.section.model.media.b)) {
                        y0.k.setAlpha(0.0f);
                        y0.l.setAlpha(0.0f);
                        return;
                    }
                    return;
                }
                return;
            }
            C0890e c0890e = y0.x;
            if (i6 != 2) {
                c0890e.b();
                return;
            }
            z2 = (zBooleanValue || (((p) lg).getValue() instanceof com.oplus.systemui.plugins.shared.template.section.model.media.b)) ? false : true;
            Q3 q3 = y0.t;
            Iterator it = H6.S((SmartShapeableImageView) q3.c, (SmartShapeableImageView) q3.d).iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                context = (Context) q3.b;
                f = 1.0f;
                if (!zHasNext) {
                    break;
                }
                SmartShapeableImageView smartShapeableImageView = (SmartShapeableImageView) it.next();
                smartShapeableImageView.setScaleX(1.0f);
                smartShapeableImageView.setScaleY(1.0f);
                if (!z2 && !context.getResources().getBoolean(R.bool.config_qs_large_screen)) {
                    f = 0.0f;
                }
                smartShapeableImageView.setAlpha(f);
                smartShapeableImageView.setTranslationX(0.0f);
                smartShapeableImageView.setTranslationY(0.0f);
                smartShapeableImageView.n();
                smartShapeableImageView.setRenderEffect(null);
            }
            View view = (View) q3.e;
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
            if (z2 && !context.getResources().getBoolean(R.bool.config_qs_large_screen)) {
                f = 0.0f;
            }
            view.setAlpha(f);
            view.setTranslationX(0.0f);
            view.setTranslationY(0.0f);
            view.setRenderEffect(null);
            if (zBooleanValue) {
                y0.n.setVisibility(0);
                ViewGroup viewGroup = y0.m;
                if (viewGroup != null) {
                    viewGroup.setVisibility(0);
                }
            }
            c0890e.a();
        }
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.a
    public final void p(Bundle currentUiConfig) {
        Intrinsics.checkNotNullParameter(currentUiConfig, "currentUiConfig");
        if (currentUiConfig.isEmpty()) {
            return;
        }
        this.f.putAll(currentUiConfig);
        this.c.p(new k(0, currentUiConfig));
    }

    /* JADX WARN: Code duplicated, block: B:47:0x007e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x0080 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.oplus.systemui.plugins.livealert.lib.h
    public final Boolean performClick(Map map) {
        com.oplus.systemui.plugins.livealert.lib.i iVar;
        Bundle bundle;
        if (this.c.a()) {
            return Boolean.TRUE;
        }
        e eVar = this.b;
        Notification notification = eVar.a.getNotification();
        Bundle bundle2 = (notification == null || (bundle = notification.extras) == null) ? null : (Bundle) bundle.getParcelable("oplus.pinTaskInfo", Bundle.class);
        Notification notification2 = eVar.a.getNotification();
        PendingIntent pendingIntent = notification2 != null ? notification2.contentIntent : null;
        if (pendingIntent == null) {
            Notification notification3 = eVar.a.getNotification();
            pendingIntent = notification3 != null ? notification3.fullScreenIntent : null;
        }
        PendingIntent pendingIntent2 = pendingIntent;
        if (pendingIntent2 == null && bundle2 == null) {
            return Boolean.FALSE;
        }
        boolean z = true;
        View viewF = f(true);
        if (viewF == null) {
            return Boolean.FALSE;
        }
        boolean z2 = (pendingIntent2 != null && pendingIntent2.isActivity()) || bundle2 != null;
        if (!z2 || (iVar = this.e) == null) {
            if (pendingIntent2 != null) {
                try {
                    pendingIntent2.send();
                } catch (PendingIntent.CanceledException e) {
                    com.oplus.systemui.plugins.common.util.o.h("StatusBar", "DefaultViewWrapper", "PendingIntent send failed: " + e.getMessage(), e);
                }
            }
            z = z2;
        } else {
            if (!iVar.f(this.b, viewF, new ArrayList(), eVar.y(), pendingIntent2, pendingIntent2 == null ? bundle2 : null)) {
                if (pendingIntent2 != null) {
                    pendingIntent2.send();
                }
                z = z2;
            }
        }
        return Boolean.valueOf(z);
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.a
    public final void s(RectF rect) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        this.f.putParcelable("cameraConfig", rect);
        this.c.p(new i(rect, 0));
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.a
    public final void u(int i) {
        this.f.putInt("enableLight", i);
        this.c.p(new f(i, 3));
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.a
    public final void v(boolean z) {
        this.f.putBoolean("isDark", z);
        this.c.p(new g(3, z));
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
        this.c.p(new f(color2, 1));
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.a
    public final void x(float f) {
        this.f.putFloat("capsuleMiddleBlankWidth", f);
        this.c.p(new l(f, 0));
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.a
    public final void y(boolean z) {
        this.f.putBoolean("needDisplayStroke", z);
        this.c.p(new g(2, z));
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.a
    public final void z(boolean z) {
        this.f.putBoolean("isAlwaysOnDisplayMode", z);
        this.c.p(new g(8, z));
    }
}
