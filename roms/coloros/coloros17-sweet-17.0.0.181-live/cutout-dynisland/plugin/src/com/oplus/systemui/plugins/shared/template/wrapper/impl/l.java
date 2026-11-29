package com.oplus.systemui.plugins.shared.template.wrapper.impl;

import android.animation.Animator;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import com.oplus.wrapper.os.Trace;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class l implements com.oplus.systemui.plugins.shared.template.animator.page.d, com.oplus.systemui.plugins.shared.template.action.a {
    public final /* synthetic */ int b;
    public final /* synthetic */ h c;

    public /* synthetic */ l(h hVar, int i) {
        this.b = i;
        this.c = hVar;
    }

    @Override // com.oplus.systemui.plugins.shared.template.animator.page.d
    public void A(Animator animator, Bundle params) {
        switch (this.b) {
            case 0:
                Intrinsics.checkNotNullParameter(animator, "animator");
                Intrinsics.checkNotNullParameter(params, "params");
                break;
            default:
                Intrinsics.checkNotNullParameter(animator, "animator");
                Intrinsics.checkNotNullParameter(params, "params");
                break;
        }
    }

    @Override // com.oplus.systemui.plugins.shared.template.animator.page.d
    public void a(Animator animator, Bundle params) {
        switch (this.b) {
            case 0:
                Intrinsics.checkNotNullParameter(animator, "animator");
                Intrinsics.checkNotNullParameter(params, "params");
                break;
            default:
                Intrinsics.checkNotNullParameter(animator, "animator");
                Intrinsics.checkNotNullParameter(params, "params");
                break;
        }
    }

    @Override // com.oplus.systemui.plugins.shared.template.action.a
    public boolean f(PendingIntent pi) {
        boolean zAreEqual;
        h hVar = this.c;
        Intrinsics.checkNotNullParameter(pi, "pi");
        try {
            Trace.traceBegin(Trace.TRACE_TAG_VIEW, "NormalCardWrapper pendingIntentStart");
            com.oplus.systemui.plugins.shared.template.page.entity.g gVar = hVar.g;
            if (gVar == null || gVar.d() == null) {
                zAreEqual = false;
            } else {
                com.heytap.log.collect.auto.d dVar = hVar.h;
                zAreEqual = Intrinsics.areEqual(dVar != null ? Boolean.valueOf(dVar.G(hVar.j, pi)) : null, Boolean.TRUE);
            }
            return zAreEqual;
        } finally {
            Trace.traceEnd(Trace.TRACE_TAG_VIEW);
        }
    }

    @Override // com.oplus.systemui.plugins.shared.api.b
    public void onStatusChanged(String str, Bundle params) {
        switch (this.b) {
            case 0:
                Intrinsics.checkNotNullParameter(params, "params");
                com.oplus.systemui.plugins.shared.api.b bVar = this.c.r;
                if (bVar != null) {
                    bVar.onStatusChanged(str, params);
                }
                break;
            default:
                Intrinsics.checkNotNullParameter(params, "params");
                com.oplus.systemui.plugins.shared.api.b bVar2 = this.c.r;
                if (bVar2 != null) {
                    bVar2.onStatusChanged(str, params);
                }
                break;
        }
    }

    @Override // com.oplus.systemui.plugins.shared.template.action.a
    public boolean u(Intent intent) {
        boolean zAreEqual;
        h hVar = this.c;
        Intrinsics.checkNotNullParameter(intent, "intent");
        try {
            Trace.traceBegin(Trace.TRACE_TAG_VIEW, "NormalCardWrapper intentStart");
            com.oplus.systemui.plugins.shared.template.page.entity.g gVar = hVar.g;
            if (gVar == null || gVar.d() == null) {
                zAreEqual = false;
            } else {
                com.heytap.log.collect.auto.d dVar = hVar.h;
                zAreEqual = Intrinsics.areEqual(dVar != null ? Boolean.valueOf(dVar.H(hVar.j, intent)) : null, Boolean.TRUE);
            }
            return zAreEqual;
        } finally {
            Trace.traceEnd(Trace.TRACE_TAG_VIEW);
        }
    }
}
