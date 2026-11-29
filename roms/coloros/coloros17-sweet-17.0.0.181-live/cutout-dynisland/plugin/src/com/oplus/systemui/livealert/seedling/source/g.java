package com.oplus.systemui.livealert.seedling.source;

import android.os.SystemClock;
import android.view.View;
import android.view.ViewParent;
import com.oplus.systemui.plugins.r8.AbstractC0274j;
import com.oplus.systemui.plugins.seedling.capsule.animation.C0794c;
import com.oplus.systemui.plugins.seedling.card.animation.C0812b;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardView;
import com.oplus.systemui.plugins.seedling.card.ui.view.InstantContainer;
import com.oplus.systemui.plugins.seedling.card.ui.viewmodel.s;
import com.oplus.systemui.plugins.seedling.plugin.process.RequestHandler;
import com.oplus.systemui.plugins.shared.template.component.model.L;
import com.oplus.systemui.plugins.shared.template.component.module.p;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeReference;
import kotlin.text.MatcherMatchResult$groups$1;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements Function1 {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ g(int i, Object obj) {
        this.b = i;
        this.c = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C0794c animatorState;
        C0794c animatorState2;
        switch (this.b) {
            case 0:
                return Boolean.valueOf(SeedlingSourceProvider.pidObserver$lambda$7$lambda$6$lambda$0((SeedlingSourceProvider) this.c, (Integer) obj));
            case 1:
                return obj == ((AbstractC0274j) this.c) ? "(this Collection)" : String.valueOf(obj);
            case 2:
                return ((MatcherMatchResult$groups$1) this.c).get(((Integer) obj).intValue());
            case 3:
                if (obj == null) {
                    return TypeReference.asString$lambda$0((TypeReference) this.c, null);
                }
                throw new ClassCastException();
            case 4:
                Intrinsics.checkNotNullParameter((com.oplus.systemui.plugins.seedling.engine.utils.a) obj, "it");
                ((com.oplus.systemui.plugins.seedling.capsule.h) this.c).q();
                return Unit.a;
            case 5:
                float fFloatValue = ((Float) obj).floatValue();
                C0812b c0812b = (C0812b) this.c;
                ViewParent parent = ((View) c0812b.e).getParent();
                CardView cardView = parent instanceof CardView ? (CardView) parent : null;
                if (cardView != null && (animatorState2 = cardView.getAnimatorState()) != null) {
                    animatorState2.d = fFloatValue;
                }
                ViewParent parent2 = ((View) c0812b.e).getParent();
                InstantContainer instantContainer = parent2 instanceof InstantContainer ? (InstantContainer) parent2 : null;
                if (instantContainer != null && (animatorState = instantContainer.getAnimatorState()) != null) {
                    animatorState.d = fFloatValue;
                }
                return Unit.a;
            case 6:
                com.oplus.systemui.plugins.seedling.card.data.model.a it = (com.oplus.systemui.plugins.seedling.card.data.model.a) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                ((s) this.c).getClass();
                boolean z = SystemClock.uptimeMillis() - it.o > 10000;
                if (z) {
                    it.k.c();
                }
                return Boolean.valueOf(z);
            case 7:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                com.oplus.systemui.plugins.seedling.data.schedule.d dVar = (com.oplus.systemui.plugins.seedling.data.schedule.d) this.c;
                if (zBooleanValue) {
                    dVar.j();
                } else {
                    dVar.r();
                }
                return Unit.a;
            case 8:
                String it2 = (String) obj;
                Intrinsics.checkNotNullParameter(it2, "it");
                ((com.oplus.systemui.plugins.seedling.notification.c) this.c).d(0, 221, it2);
                return Unit.a;
            case 9:
                return RequestHandler.processCheckAvailable$lambda$20$lambda$19((RequestHandler) this.c, ((Boolean) obj).booleanValue());
            default:
                L it3 = (L) obj;
                Intrinsics.checkNotNullParameter(it3, "it");
                ((p) this.c).p(it3);
                return Unit.a;
        }
    }
}
