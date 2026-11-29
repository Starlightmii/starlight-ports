package com.oplus.systemui.plugins.seedling.notification.surface.viewholder;

import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.SurfaceControl;
import android.view.SurfaceControlViewHost;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.view.WindowMetrics;
import com.coui.appcompat.vibrateutil.VibrateUtils;
import com.oplus.systemui.plugins.common.util.n;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.C0086c5;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import java.lang.ref.WeakReference;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class i implements ViewTreeObserver.OnPreDrawListener {
    public final String b;
    public final SurfaceView c;
    public final int d;
    public final WeakReference e;
    public boolean f;
    public boolean g;
    public Rect h;
    public boolean i;
    public boolean j;
    public boolean k;
    public final Context l;
    public final SurfaceView m;
    public SurfaceControlViewHost n;
    public final InterfaceC0206ge o;
    public final SurfaceControl.Transaction p;
    public final InterfaceC0206ge q;
    public float r;
    public final InterfaceC0206ge s;

    public i(Context context, String cardKey, int i, com.oplus.systemui.plugins.seedling.notification.surface.b msgSender) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cardKey, "cardKey");
        Intrinsics.checkNotNullParameter(msgSender, "msgSender");
        SurfaceView view = new SurfaceView(context);
        WeakReference msgSender2 = new WeakReference(msgSender);
        Intrinsics.checkNotNullParameter(cardKey, "cardKey");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(msgSender2, "msgSender");
        this.b = cardKey;
        this.c = view;
        this.d = i;
        this.e = msgSender2;
        this.f = true;
        view.addOnLayoutChangeListener(new com.oplus.systemui.plugins.seedling.capsule.a(1, this));
        this.l = context;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.SurfaceView");
        this.m = view;
        this.o = kotlin.a.b(new com.oplus.systemui.livealert.classic.origin.a(24, this));
        this.p = new SurfaceControl.Transaction();
        this.q = kotlin.a.b(new e(i, this, 0));
        this.s = kotlin.a.b(new e(i, this, 1));
        view.getHolder().setFormat(-2);
        view.setBackgroundColor(0);
        view.addOnAttachStateChangeListener(new g(cardKey, i, this));
        view.getHolder().addCallback(new h(cardKey, this));
    }

    public static void p(i iVar, float f) {
        Object parent = iVar.c.getParent();
        View view = parent instanceof View ? (View) parent : null;
        if (view == null) {
            view = iVar.c;
        }
        iVar.o(f, view.getAlpha());
    }

    public final void a(SurfaceControl.Transaction transaction) {
        Object objA;
        InterfaceC0206ge interfaceC0206ge = this.o;
        if (interfaceC0206ge.getValue() == null) {
            transaction.apply();
            o.j("Notification", "SurfaceViewHolder", "[applyTransactionOnDraw] viewRootImpl is null", 8);
            return;
        }
        try {
            o.x(interfaceC0206ge.getValue(), "applyTransactionOnDraw", new Class[]{SurfaceControl.Transaction.class}, transaction);
            this.c.invalidate();
            objA = Unit.a;
        } catch (Throwable th) {
            objA = kotlin.b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            com.heytap.log.a.q(8, "[applyTransactionOnDraw] exception ", thA.getMessage(), "Notification", "SurfaceViewHolder");
            transaction.apply();
        }
    }

    public final boolean b(SurfaceControl surfaceControl) {
        SurfaceView surfaceView = this.c;
        if (surfaceControl != null && surfaceControl.isValid() && surfaceView.isAttachedToWindow()) {
            return true;
        }
        Boolean boolValueOf = surfaceControl != null ? Boolean.valueOf(surfaceControl.isValid()) : null;
        o.j("Notification", "SurfaceViewHolder", "[checkSfValid]sc.isValid=" + boolValueOf + ", isAttachedToWindow=" + surfaceView.isAttachedToWindow(), 8);
        return false;
    }

    public final void c(boolean z) {
        o.d("Notification", "SurfaceViewHolder", "[enterContent] key=" + this.b + ", withAnimation=" + z, null, 8);
        boolean z2 = h().i;
        int i = this.d;
        if (!z2) {
            float f = i == 1 ? 1.1f : 0.4f;
            h().j(f);
            q(f);
        }
        if (!g().i) {
            g().j(0.0f);
            p(this, 0.0f);
        }
        r(true);
        if (i == -1) {
            g().z.b(0.45f);
        }
        h().k(1.0f);
        g().k(1.0f);
        if (z) {
            return;
        }
        h().o();
        g().o();
    }

    public final void d() {
        d dVarJ;
        StringBuilder sb = new StringBuilder("[enterLoading] key=");
        sb.append(this.b);
        sb.append(", immersiveType=");
        int i = this.d;
        sb.append(i);
        o.d("Notification", "SurfaceViewHolder", sb.toString(), null, 8);
        if (i == -1 || (dVarJ = j()) == null) {
            return;
        }
        o.d("Notification", "OverlayView", "[enterLoadingDelayed] delay=500", null, 8);
        if (dVarJ.g) {
            Handler handler = n.a;
            com.oplus.systemui.plugins.seedling.data.interactor.a aVar = dVarJ.k;
            if (handler.hasCallbacks(aVar)) {
                return;
            }
            handler.postDelayed(aVar, 500L);
        }
    }

    public final void e(boolean z) {
        o.d("Notification", "SurfaceViewHolder", "[exitContent] key=" + this.b + ", withAnimation=" + z, null, 8);
        int i = this.d;
        float f = i == 1 ? 1.1f : 0.4f;
        if (i == -1) {
            g().z.b(0.15f);
        }
        if (h().i || f != ((float) h().z.i)) {
            h().k(f);
            if (!z) {
                h().o();
            }
        }
        if (!g().i && 0.0f == ((float) g().z.i)) {
            r(false);
            return;
        }
        g().k(0.0f);
        if (z) {
            return;
        }
        g().o();
    }

    public final void f(boolean z) {
        d dVarJ;
        StringBuilder sb = new StringBuilder("[exitLoading] key=");
        sb.append(this.b);
        sb.append(", withAnimation=");
        sb.append(z);
        sb.append(", immersiveType=");
        int i = this.d;
        sb.append(i);
        o.d("Notification", "SurfaceViewHolder", sb.toString(), null, 8);
        if (i == -1 || (dVarJ = j()) == null) {
            return;
        }
        dVarJ.d(z);
    }

    public final C0086c5 g() {
        return (C0086c5) this.s.getValue();
    }

    public final C0086c5 h() {
        return (C0086c5) this.q.getValue();
    }

    public final Bundle i() {
        Bundle bundle = new Bundle();
        SurfaceView surfaceView = this.c;
        int measuredWidth = surfaceView.getMeasuredWidth();
        int measuredHeight = surfaceView.getMeasuredHeight();
        int i = surfaceView.getContext().getResources().getConfiguration().orientation;
        bundle.putInt("width", measuredWidth);
        bundle.putInt("height", measuredHeight);
        bundle.putInt("orientation", i);
        Context context = surfaceView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int iA = com.oplus.systemui.plugins.seedling.util.c.a(context, 12.0f);
        Rect rect = this.h;
        if (rect == null) {
            rect = new Rect(0, VibrateUtils.STRENGTH_OFFSET, measuredWidth, measuredHeight - 500);
        }
        Rect rect2 = new Rect(rect.left, rect.top + iA, rect.right, rect.bottom - iA);
        StringBuilder sb = new StringBuilder("[getDisplayBundle] key=");
        String str = this.b;
        com.heytap.log.a.y(sb, str, ", measuredWidth=", measuredWidth, ", measuredHeight=");
        sb.append(measuredHeight);
        sb.append(", infoRect=");
        sb.append(rect2);
        sb.append(", orientation=");
        sb.append(i);
        o.t("Notification", "BaseSurfaceViewHolder", sb.toString());
        bundle.putParcelable("infoBounds", rect2);
        int i2 = rect2.bottom;
        Object systemService = surfaceView.getContext().getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        WindowMetrics currentWindowMetrics = ((WindowManager) systemService).getCurrentWindowMetrics();
        Intrinsics.checkNotNullExpressionValue(currentWindowMetrics, "getCurrentWindowMetrics(...)");
        int iWidth = currentWindowMetrics.getBounds().width();
        int iHeight = currentWindowMetrics.getBounds().height();
        o.d("Notification", "BaseSurfaceViewHolder", AbstractC0517rj.k(com.heytap.log.a.l(iWidth, "[getCriticalRect] key=", str, ", Screen screenWidth: ", ", screenHeight: "), iHeight, i2, ", fluidViewTop="), null, 8);
        int i3 = iWidth / 2;
        int i4 = (int) (iHeight * 0.6f);
        if (i2 - i4 < 50) {
            i4 = i2 - 50;
        }
        int i5 = i3 - 50;
        int i6 = i4 - 50;
        int i7 = i3 + 50;
        int i8 = i4 + 50;
        StringBuilder sbL = com.heytap.log.a.l(i5, "[getCriticalRect] key=", str, ", left:", ", top:");
        com.heytap.log.a.x(sbL, i6, ", right:", i7, ", bottom:");
        sbL.append(i8);
        o.d("Notification", "BaseSurfaceViewHolder", sbL.toString(), null, 8);
        bundle.putParcelable("criticalBounds", new Rect(i5, i6, i7, i8));
        return bundle;
    }

    public final d j() {
        SurfaceControlViewHost surfaceControlViewHost = this.n;
        View view = surfaceControlViewHost != null ? surfaceControlViewHost.getView() : null;
        if (view instanceof d) {
            return (d) view;
        }
        return null;
    }

    public final SurfaceControl k() {
        SurfaceControlViewHost.SurfacePackage childSurfacePackage;
        if (Build.VERSION.SDK_INT < 36 || (childSurfacePackage = this.m.getChildSurfacePackage()) == null) {
            return null;
        }
        return childSurfacePackage.getSurfaceControl();
    }

    public final void l() {
        SurfaceView surfaceView = this.m;
        SurfaceControl surfaceControl = surfaceView.getSurfaceControl();
        SurfaceControl surfaceControl2 = surfaceView.getSurfaceControl();
        o.t("Notification", "SurfaceViewHolder", "[hideSurface] " + surfaceControl + " " + (surfaceControl2 != null ? Boolean.valueOf(surfaceControl2.isValid()) : null));
        SurfaceControl surfaceControl3 = surfaceView.getSurfaceControl();
        if (surfaceControl3 == null || !surfaceControl3.isValid()) {
            return;
        }
        SurfaceControl.Transaction transaction = this.p;
        transaction.setVisibility(surfaceView.getSurfaceControl(), false);
        transaction.apply();
    }

    public final void m() {
        com.oplus.systemui.plugins.seedling.notification.surface.b bVar;
        boolean z = this.k;
        boolean z2 = this.f;
        StringBuilder sb = new StringBuilder("[onHide] key=");
        String str = this.b;
        sb.append(str);
        sb.append(", waitingForOnHide=");
        sb.append(z);
        sb.append(", observerLifecycle=");
        sb.append(z2);
        o.t("Notification", "BaseSurfaceViewHolder", sb.toString());
        if (this.k) {
            this.k = false;
            if (!this.f || (bVar = (com.oplus.systemui.plugins.seedling.notification.surface.b) this.e.get()) == null) {
                return;
            }
            bVar.f(2, null, str);
        }
    }

    public final void n(boolean z) {
        com.oplus.systemui.plugins.seedling.notification.surface.b bVar;
        boolean z2 = this.i;
        StringBuilder sb = new StringBuilder("[onStartToHide] key=");
        String str = this.b;
        sb.append(str);
        sb.append(", withAnimation=");
        sb.append(z);
        sb.append(", expectedToShow=");
        sb.append(z2);
        o.d("Notification", "SurfaceViewHolder", sb.toString(), null, 8);
        boolean z3 = this.i;
        if (z3) {
            o.t("Notification", "BaseSurfaceViewHolder", "[onStartToHide] key=" + str + ", observerAnim=" + this.g + ", expectedToShow=" + z3);
            if (this.i) {
                this.i = false;
                f(z);
                e(z);
                if (this.g && (bVar = (com.oplus.systemui.plugins.seedling.notification.surface.b) this.e.get()) != null) {
                    bVar.f(4, null, str);
                }
                this.k = true;
            }
            d dVarJ = j();
            if (dVarJ != null) {
                int i = d.l;
                dVarJ.e();
            }
        }
    }

    public final void o(float f, float f2) {
        d dVarJ;
        SurfaceControl surfaceControlK;
        this.r = f;
        float f3 = f * f2;
        if (b(k()) && (surfaceControlK = k()) != null) {
            SurfaceControl.Transaction transaction = this.p;
            transaction.setAlpha(surfaceControlK, f3);
            a(transaction);
        }
        if (this.d == 1 && b(k()) && (dVarJ = j()) != null) {
            dVarJ.setTopAndBottomMaskAlpha(f3);
        }
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        StringBuilder sb = new StringBuilder("[onPreDraw] key=");
        String str = this.b;
        o.d("Notification", "SurfaceViewHolder", com.heytap.log.a.j(sb, str, ", sendBindHostToken"), null, 8);
        com.oplus.systemui.plugins.seedling.notification.surface.b bVar = (com.oplus.systemui.plugins.seedling.notification.surface.b) this.e.get();
        if (bVar != null) {
            bVar.c(str, i(), this.m.getHostToken());
        }
        this.c.getViewTreeObserver().removeOnPreDrawListener(this);
        return true;
    }

    public final void q(float f) {
        SurfaceControl surfaceControlK;
        if (!b(k()) || (surfaceControlK = k()) == null) {
            return;
        }
        SurfaceView surfaceView = this.m;
        float width = surfaceView.getWidth();
        float height = surfaceView.getHeight();
        if (width <= 0.0f) {
            width = surfaceView.getMeasuredWidth();
        }
        float f2 = width / 2.0f;
        float measuredHeight = height > 0.0f ? height / 2.0f : surfaceView.getMeasuredHeight() / 2.0f;
        SurfaceControl.Transaction transaction = this.p;
        transaction.setPosition(surfaceControlK, -f2, -measuredHeight);
        transaction.setScale(surfaceControlK, f, f);
        float f3 = 1.0f - f;
        transaction.setPosition(surfaceControlK, f2 * f3, measuredHeight * f3);
        a(transaction);
    }

    public final void r(boolean z) {
        SurfaceControl surfaceControlK;
        if (!b(k()) || (surfaceControlK = k()) == null) {
            return;
        }
        SurfaceControl.Transaction transaction = this.p;
        transaction.setVisibility(surfaceControlK, z);
        a(transaction);
    }
}
