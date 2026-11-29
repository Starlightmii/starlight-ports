package com.oplus.systemui.livealert.seedling.origin;

import android.os.Bundle;
import com.android.systemui.plugins.anim.AnimListener;
import com.oplus.systemui.plugins.r8.AbstractC0029a4;
import com.oplus.systemui.plugins.r8.C0086c5;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.systemui.plugins.r8.Y3;
import com.oplus.systemui.plugins.shared.template.component.media.view.LyricsRecyclerView;
import com.oplus.systemui.plugins.shared.template.section.media.C0914q;
import com.oplus.systemui.plugins.shared.template.section.media.W0;
import com.oplus.systemui.plugins.shared.template.section.media.Y0;
import com.oplus.wrapper.os.Trace;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.livealert.seedling.origin.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0019e implements Y3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ C0019e(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // com.oplus.systemui.plugins.r8.Y3
    public final void a(AbstractC0029a4 abstractC0029a4, boolean z, float f, float f2) {
        Object obj = this.b;
        Object obj2 = this.c;
        switch (this.a) {
            case 0:
                C0086c5 c0086c5 = (C0086c5) obj;
                boolean z2 = c0086c5.i;
                C0020f c0020f = (C0020f) obj2;
                boolean z3 = c0020f.c;
                boolean z4 = c0020f.d;
                StringBuilder sb = new StringBuilder("[end] ");
                sb.append(c0086c5);
                sb.append(", ");
                sb.append(z2);
                sb.append(", ");
                com.heytap.log.a.A(sb, z, ", ", z3, ", ");
                sb.append(z4);
                com.oplus.systemui.plugins.common.util.o.d("Template", "DefaultSpringWrapper", sb.toString(), null, 8);
                if (!c0020f.isRunning() && c0020f.c) {
                    c0020f.c = false;
                    c0020f.a();
                }
                c0086c5.f(this);
                c0020f.a.remove(c0086c5);
                break;
            case 1:
                com.oplus.systemui.plugins.seedling.notification.n nVar = (com.oplus.systemui.plugins.seedling.notification.n) obj;
                com.oplus.systemui.plugins.common.util.o.d("Notification", "SpringAnimationWrapperImpl", "onAnimationEnd. springListener:" + nVar.b, null, 8);
                ((AnimListener) obj2).onAnimationEnd(nVar, z, f, f2);
                break;
            case 2:
                com.oplus.systemui.plugins.shared.template.animator.media.immersive.e eVar = (com.oplus.systemui.plugins.shared.template.animator.media.immersive.e) obj2;
                String str = eVar.A;
                C0086c5 c0086c6 = (C0086c5) obj;
                boolean z5 = c0086c6.i;
                boolean z6 = eVar.l;
                StringBuilder sb2 = new StringBuilder("[manageInternalAnimation-end] ");
                sb2.append(eVar);
                sb2.append(" ");
                sb2.append(c0086c6);
                sb2.append(", ");
                com.heytap.log.a.A(sb2, z5, ", ", z, ", ");
                sb2.append(z6);
                com.oplus.systemui.plugins.common.util.o.d("Template", str, sb2.toString(), null, 8);
                if (!eVar.i() && eVar.l) {
                    eVar.l = false;
                    com.oplus.systemui.plugins.common.util.o.t("Template", eVar.A, "[manageInternalAnimation] notifyInternalEnd");
                    com.oplus.systemui.plugins.shared.template.page.entity.i iVar = eVar.j;
                    if (iVar != null) {
                        Bundle bundle = new Bundle();
                        bundle.putString("reason", "ImmersiveStateAnimator#InternalAnimation");
                        Unit unit = Unit.a;
                        iVar.h(bundle, "resetProcessFps");
                    }
                    Trace.asyncTraceEnd(Trace.TRACE_TAG_VIEW, "ImmersiveStateAnimator#InternalAnimation", eVar.hashCode());
                    for (W0 listener : L6.r0(eVar.m)) {
                        Y0 y0 = listener.a;
                        LyricsRecyclerView lyricsRecyclerView = y0.n;
                        C0914q c0914q = y0.e;
                        lyricsRecyclerView.setVisibility((c0914q.q() && ((Boolean) ((kotlinx.coroutines.flow.p) c0914q.l.b).getValue()).booleanValue()) ? 0 : 8);
                        com.oplus.systemui.plugins.shared.template.animator.media.immersive.e eVarT = y0.t();
                        eVarT.getClass();
                        Intrinsics.checkNotNullParameter(listener, "listener");
                        eVarT.m.remove(listener);
                    }
                }
                c0086c6.f(this);
                eVar.k.remove(c0086c6);
                break;
            default:
                com.oplus.systemui.plugins.shared.template.animator.spring.a aVar = (com.oplus.systemui.plugins.shared.template.animator.spring.a) obj2;
                String strB = aVar.b();
                C0086c5 c0086c7 = (C0086c5) obj;
                boolean z7 = c0086c7.i;
                boolean z8 = aVar.c;
                boolean z9 = aVar.d;
                StringBuilder sb3 = new StringBuilder("[end] ");
                sb3.append(aVar);
                sb3.append(" ");
                sb3.append(c0086c7);
                sb3.append(", ");
                com.heytap.log.a.A(sb3, z7, ", ", z, ", ");
                sb3.append(z8);
                sb3.append(", ");
                sb3.append(z9);
                com.oplus.systemui.plugins.common.util.o.d("Template", strB, sb3.toString(), null, 8);
                if (!aVar.isRunning() && aVar.c) {
                    aVar.c = false;
                    aVar.d();
                }
                c0086c7.f(this);
                aVar.a.remove(c0086c7);
                break;
        }
    }

    public /* synthetic */ C0019e(com.oplus.systemui.plugins.shared.template.animator.spring.a aVar, C0086c5 c0086c5, int i) {
        this.a = i;
        this.c = aVar;
        this.b = c0086c5;
    }
}
