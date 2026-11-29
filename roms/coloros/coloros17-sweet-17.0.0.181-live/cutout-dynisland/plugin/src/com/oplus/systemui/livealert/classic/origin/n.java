package com.oplus.systemui.livealert.classic.origin;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewTreeObserver;
import com.oplus.systemui.livealert.seedling.origin.F;
import com.oplus.systemui.livealert.seedling.origin.v;
import com.oplus.systemui.plugins.livealert.lib.EntryType;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.shared.template.section.media.C0890e;
import com.oplus.systemui.plugins.shared.template.section.media.InterfaceC0884b;
import com.oplus.systemui.plugins.shared.template.wrapper.impl.u;
import kotlin.jvm.internal.Intrinsics;
import pantanal.app.Card;
import pantanal.app.SeedlingCard;

/* JADX INFO: loaded from: classes.dex */
public final class n implements View.OnAttachStateChangeListener {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ n(int i, Object obj) {
        this.b = i;
        this.c = obj;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        switch (this.b) {
            case 0:
                Intrinsics.checkNotNullParameter(v, "v");
                break;
            case 1:
                Intrinsics.checkNotNullParameter(v, "v");
                break;
            case 2:
                Intrinsics.checkNotNullParameter(v, "v");
                Context context = v.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                F f = (F) this.c;
                v vVar = f.b;
                if (vVar.d != EntryType.ENTRY_NOTIFICATION) {
                    com.oplus.systemui.plugins.common.util.o.d("Track", "SeedlingViewWrapper", "notification onShow - return.", null, 8);
                    break;
                } else {
                    com.oplus.systemui.plugins.common.util.o.d("Notification", "SeedlingViewWrapper", "notification onShow viewSize:" + f.c, null, 8);
                    Card card = vVar.E;
                    if ((card instanceof SeedlingCard ? (SeedlingCard) card : null) != null && !f.g) {
                        f.g = true;
                        vVar.z.onShow();
                        StringBuilder sb = new StringBuilder("notification onShow - ");
                        String str = vVar.C;
                        sb.append(str);
                        com.oplus.systemui.plugins.common.util.o.t("Track", "SeedlingViewWrapper", sb.toString());
                        com.heytap.log.core.bean.c cVar = com.oplus.systemui.plugins.common.track.k.g;
                        cVar.r().c(context, 5, str);
                        cVar.r().c(context, 4, str);
                        break;
                    }
                }
                break;
            case 3:
                ((com.oplus.systemui.plugins.seedling.base.k) this.c).g();
                break;
            case 4:
                Intrinsics.checkNotNullParameter(v, "view");
                break;
            case 5:
                Intrinsics.checkNotNullParameter(v, "v");
                com.oplus.systemui.plugins.shared.template.component.module.animator.c cVar2 = (com.oplus.systemui.plugins.shared.template.component.module.animator.c) this.c;
                cVar2.e = true;
                cVar2.d();
                break;
            case 6:
                Intrinsics.checkNotNullParameter(v, "p0");
                C0890e c0890e = (C0890e) this.c;
                com.oplus.systemui.plugins.common.util.o.t("Template", "ImmersiveBackgroundController", "[onViewAttached] " + c0890e.h);
                InterfaceC0884b interfaceC0884b = c0890e.i;
                if (interfaceC0884b != null) {
                    interfaceC0884b.f(c0890e.q);
                }
                break;
            default:
                Intrinsics.checkNotNullParameter(v, "v");
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        ValueAnimator valueAnimator;
        switch (this.b) {
            case 0:
                Intrinsics.checkNotNullParameter(v, "v");
                o oVar = (o) this.c;
                oVar.getClass();
                com.oplus.systemui.plugins.common.util.n.a(new h(true, (Object) oVar, 0));
                break;
            case 1:
                Intrinsics.checkNotNullParameter(v, "v");
                com.oplus.systemui.livealert.notification.origin.e eVar = (com.oplus.systemui.livealert.notification.origin.e) this.c;
                eVar.getClass();
                com.oplus.systemui.plugins.common.util.n.a(new h(true, (Object) eVar, 1));
                break;
            case 2:
                Intrinsics.checkNotNullParameter(v, "v");
                Context context = v.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                ((F) this.c).I(context);
                break;
            case 3:
                ((com.oplus.systemui.plugins.seedling.base.k) this.c).h();
                break;
            case 4:
                Intrinsics.checkNotNullParameter(v, "view");
                com.oplus.systemui.plugins.shared.template.animator.media.immersive.e eVar2 = (com.oplus.systemui.plugins.shared.template.animator.media.immersive.e) this.c;
                if (!eVar2.isRunning()) {
                    com.oplus.systemui.plugins.common.util.o.t("Template", eVar2.A, AbstractC0517rj.g(eVar2.w, eVar2.x, "detached, onTransitionEnd fromState=", " toState="));
                    eVar2.l();
                }
                break;
            case 5:
                Intrinsics.checkNotNullParameter(v, "v");
                com.oplus.systemui.plugins.shared.template.component.module.animator.c cVar = (com.oplus.systemui.plugins.shared.template.component.module.animator.c) this.c;
                cVar.e = false;
                cVar.d();
                break;
            case 6:
                Intrinsics.checkNotNullParameter(v, "p0");
                C0890e c0890e = (C0890e) this.c;
                com.oplus.systemui.plugins.common.util.o.t("Template", "ImmersiveBackgroundController", "[onViewDetached] " + c0890e.h + ", " + c0890e.i + ", " + c0890e.q);
                InterfaceC0884b interfaceC0884b = c0890e.i;
                if (interfaceC0884b != null) {
                    interfaceC0884b.f(false);
                }
                break;
            default:
                Intrinsics.checkNotNullParameter(v, "v");
                u uVar = (u) this.c;
                ViewTreeObserver viewTreeObserver = uVar.j.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeOnPreDrawListener(uVar.s);
                }
                ValueAnimator valueAnimator2 = uVar.k;
                if (valueAnimator2 != null && valueAnimator2.isRunning() && (valueAnimator = uVar.k) != null) {
                    valueAnimator.cancel();
                    break;
                }
                break;
        }
    }
}
