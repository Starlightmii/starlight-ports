package com.oplus.systemui.plugins.seedling.capsule;

import android.content.Context;
import com.android.systemui.plugins.statusbar.SeedlingPlugin;
import com.oplus.systemui.plugins.seedling.animatorscenes.C0749a;
import com.oplus.systemui.plugins.seedling.animatorscenes.C0777o;
import com.oplus.systemui.plugins.seedling.state.q;
import com.oplus.systemui.plugins.seedling.state.v;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class i implements com.oplus.systemui.plugins.seedling.state.e, com.oplus.systemui.plugins.seedling.state.f {
    public static final com.heytap.log.core.bean.c e = new com.heytap.log.core.bean.c(20);
    public static volatile i f;
    public final Context a;
    public SeedlingPlugin.IStub b;
    public n c;
    public o d;

    /* JADX WARN: Type inference failed for: r2v0, types: [com.oplus.systemui.plugins.r8.ge, java.lang.Object] */
    public i(Context context) {
        this.a = context;
        C0749a c0749a = (C0749a) C0749a.b.getValue();
        c0749a.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        if (c0749a.a.compareAndSet(false, true)) {
            ConcurrentHashMap concurrentHashMap = com.oplus.systemui.plugins.seedling.statemachine.animation.d.a;
            com.oplus.systemui.plugins.seedling.statemachine.animation.d.b("START_TO_CAPSULE", new C0777o(context, 12));
            com.oplus.systemui.plugins.seedling.statemachine.animation.d.b("START_TO_INSTANT", new C0777o(context, 14));
            com.oplus.systemui.plugins.seedling.statemachine.animation.d.b("START_TO_CARD", new C0777o(context, 13));
            com.oplus.systemui.plugins.seedling.statemachine.animation.d.b("CAPSULE_TO_START", new C0777o(context, 3));
            com.oplus.systemui.plugins.seedling.statemachine.animation.d.b("CAPSULE_TO_INSTANT", new C0777o(context, 2));
            com.oplus.systemui.plugins.seedling.statemachine.animation.d.b("CAPSULE_TO_CARD", new C0777o(context, 1));
            com.oplus.systemui.plugins.seedling.statemachine.animation.d.b("CARD_TO_START", new C0777o(context, 7));
            com.oplus.systemui.plugins.seedling.statemachine.animation.d.b("CARD_TO_CAPSULE", new C0777o(context, 5));
            com.oplus.systemui.plugins.seedling.statemachine.animation.d.b("CARD_TO_INSTANT", new C0777o(context, 6));
            com.oplus.systemui.plugins.seedling.statemachine.animation.d.b("INSTANT_TO_START", new C0777o(context, 11));
            com.oplus.systemui.plugins.seedling.statemachine.animation.d.b("INSTANT_TO_CAPSULE", new C0777o(context, 9));
            com.oplus.systemui.plugins.seedling.statemachine.animation.d.b("INSTANT_TO_CARD", new C0777o(context, 10));
            com.oplus.systemui.plugins.seedling.statemachine.animation.d.b("CAPSULE_STATE_DOO", new C0777o(context, 0));
            com.oplus.systemui.plugins.seedling.statemachine.animation.d.b("CARD_STATE_DOO", new C0777o(context, 4));
            com.oplus.systemui.plugins.seedling.statemachine.animation.d.b("INSTANT_STATE_DOO", new C0777o(context, 8));
        }
        com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e eVar = q.i;
        eVar.D().a(this);
        eVar.D().b(this);
    }

    @Override // com.oplus.systemui.plugins.seedling.state.f
    public final void a() {
    }

    @Override // com.oplus.systemui.plugins.seedling.state.f
    public final void b(int i) {
    }

    @Override // com.oplus.systemui.plugins.seedling.state.f
    public final void c(int i, boolean z) {
    }

    @Override // com.oplus.systemui.plugins.seedling.state.f
    public final void d(v windowState) {
        Intrinsics.checkNotNullParameter(windowState, "windowState");
    }

    @Override // com.oplus.systemui.plugins.seedling.state.f
    public final void e(int i) {
    }

    @Override // com.oplus.systemui.plugins.seedling.state.f
    public final void f() {
    }

    @Override // com.oplus.systemui.plugins.seedling.state.f
    public final void g(boolean z) {
    }

    @Override // com.oplus.systemui.plugins.seedling.state.e
    public final void h(boolean z) {
        if (z || q.i.D().c.c) {
            n nVar = this.c;
            if (nVar != null) {
                nVar.C = false;
                nVar.A();
            }
        } else {
            n nVar2 = this.c;
            if (nVar2 != null) {
                nVar2.C = true;
                nVar2.D();
            }
        }
        Object obj = m.c;
        m mVarY = com.heytap.log.strategy.f.y();
        if (mVarY != null) {
            mVarY.a(false);
        }
    }

    public final h i(boolean z) {
        return z ? this.d : this.c;
    }

    public final void onQSExpandedChanged(boolean z) {
        if (z || q.i.D().c.b) {
            n nVar = this.c;
            if (nVar != null) {
                nVar.C = false;
                nVar.A();
                return;
            }
            return;
        }
        n nVar2 = this.c;
        if (nVar2 != null) {
            nVar2.C = true;
            nVar2.D();
        }
    }
}
