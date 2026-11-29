package com.oplus.systemui.plugins.shared.template.section.media;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.oplus.systemui.plugins.r8.AbstractC0029a4;
import com.oplus.systemui.plugins.r8.C0086c5;
import com.oplus.systemui.plugins.r8.Y3;
import com.oplus.wrapper.os.Trace;
import kotlin.Unit;
import kotlin.jvm.internal.Ref;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0886c implements Y3 {
    public final /* synthetic */ Ref.IntRef a;
    public final /* synthetic */ int b;
    public final /* synthetic */ InterfaceC0884b c;
    public final /* synthetic */ C0890e d;
    public final /* synthetic */ com.oplus.systemui.plugins.shared.template.section.model.media.a e;
    public final /* synthetic */ C0086c5 f;

    public C0886c(Ref.IntRef intRef, int i, InterfaceC0884b interfaceC0884b, C0890e c0890e, com.oplus.systemui.plugins.shared.template.section.model.media.a aVar, C0086c5 c0086c5) {
        this.a = intRef;
        this.b = i;
        this.c = interfaceC0884b;
        this.d = c0890e;
        this.e = aVar;
        this.f = c0086c5;
    }

    @Override // com.oplus.systemui.plugins.r8.Y3
    public final void a(AbstractC0029a4 abstractC0029a4, boolean z, float f, float f2) {
        View viewD;
        ViewGroup viewGroup;
        Ref.IntRef intRef = this.a;
        int i = intRef.element + 1;
        intRef.element = i;
        if (i >= this.b) {
            C0890e c0890e = this.d;
            InterfaceC0884b interfaceC0884b = c0890e.i;
            com.oplus.systemui.plugins.shared.template.section.model.media.a aVar = c0890e.j;
            StringBuilder sb = new StringBuilder("[updateFromState] animation end, cancel is ");
            sb.append(z);
            sb.append(": ");
            InterfaceC0884b interfaceC0884b2 = this.c;
            sb.append(interfaceC0884b2);
            sb.append(", ");
            sb.append(interfaceC0884b);
            sb.append(", pending: ");
            sb.append(aVar);
            com.oplus.systemui.plugins.common.util.o.t("Template", "ImmersiveBackgroundController", sb.toString());
            c0890e.n = false;
            com.oplus.systemui.plugins.baseservice.common.d dVar = c0890e.d;
            Bundle bundle = new Bundle();
            bundle.putString("reason", "MPImmersiveBgSwitch");
            Unit unit = Unit.a;
            dVar.C(bundle, "resetProcessFps");
            Trace.asyncTraceEnd(Trace.TRACE_TAG_VIEW, "MPImmersiveBgSwitch", c0890e.hashCode());
            c0890e.e(this.e.a(), false);
            if (interfaceC0884b2 != c0890e.i) {
                if (interfaceC0884b2 != null && (viewD = interfaceC0884b2.d()) != null && (viewGroup = c0890e.h) != null) {
                    viewGroup.removeView(viewD);
                }
                if (interfaceC0884b2 != null) {
                    interfaceC0884b2.b();
                }
                InterfaceC0884b interfaceC0884b3 = c0890e.i;
                if (interfaceC0884b3 != null) {
                    interfaceC0884b3.g();
                }
                InterfaceC0884b interfaceC0884b4 = c0890e.i;
                if (interfaceC0884b4 != null) {
                    interfaceC0884b4.f(c0890e.q);
                }
            }
            com.oplus.systemui.plugins.shared.template.section.model.media.a aVar2 = c0890e.j;
            if (aVar2 != null) {
                c0890e.g(aVar2);
                c0890e.j = null;
            }
        }
        this.f.f(this);
    }
}
