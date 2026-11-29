package com.oplus.systemui.plugins.shared.template.wrapper.impl;

import android.animation.Animator;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import com.oplus.wrapper.os.Trace;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a implements com.oplus.systemui.plugins.shared.template.animator.page.d, com.oplus.systemui.plugins.shared.template.action.a {
    public final /* synthetic */ d b;

    public /* synthetic */ a(d dVar) {
        this.b = dVar;
    }

    @Override // com.oplus.systemui.plugins.shared.template.animator.page.d
    public void A(Animator animator, Bundle params) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.oplus.systemui.plugins.shared.template.animator.page.d
    public void a(Animator animator, Bundle params) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.oplus.systemui.plugins.shared.template.action.a
    public boolean f(PendingIntent pi) {
        boolean zAreEqual;
        d dVar = this.b;
        Intrinsics.checkNotNullParameter(pi, "pi");
        try {
            Trace.traceBegin(Trace.TRACE_TAG_VIEW, "ImmersiveCardWrapper pendingIntentStart");
            com.oplus.systemui.plugins.shared.template.page.entity.g gVar = dVar.g;
            if (gVar == null || gVar.d() == null) {
                zAreEqual = false;
            } else {
                com.heytap.log.collect.auto.d dVar2 = dVar.h;
                zAreEqual = Intrinsics.areEqual(dVar2 != null ? Boolean.valueOf(dVar2.G(dVar.j, pi)) : null, Boolean.TRUE);
            }
            return zAreEqual;
        } finally {
            Trace.traceEnd(Trace.TRACE_TAG_VIEW);
        }
    }

    @Override // com.oplus.systemui.plugins.shared.api.b
    public void onStatusChanged(String str, Bundle params) {
        Intrinsics.checkNotNullParameter(params, "params");
        com.oplus.systemui.plugins.shared.api.b bVar = this.b.r;
        if (bVar != null) {
            bVar.onStatusChanged(str, params);
        }
    }

    @Override // com.oplus.systemui.plugins.shared.template.action.a
    public boolean u(Intent intent) {
        boolean zAreEqual;
        d dVar = this.b;
        Intrinsics.checkNotNullParameter(intent, "intent");
        try {
            Trace.traceBegin(Trace.TRACE_TAG_VIEW, "ImmersiveCardWrapper intentStart");
            com.oplus.systemui.plugins.shared.template.page.entity.g gVar = dVar.g;
            if (gVar == null || gVar.d() == null) {
                zAreEqual = false;
            } else {
                com.heytap.log.collect.auto.d dVar2 = dVar.h;
                zAreEqual = Intrinsics.areEqual(dVar2 != null ? Boolean.valueOf(dVar2.H(dVar.j, intent)) : null, Boolean.TRUE);
            }
            return zAreEqual;
        } finally {
            Trace.traceEnd(Trace.TRACE_TAG_VIEW);
        }
    }
}
