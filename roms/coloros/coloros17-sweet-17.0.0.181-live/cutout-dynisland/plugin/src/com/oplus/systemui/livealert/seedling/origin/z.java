package com.oplus.systemui.livealert.seedling.origin;

import android.os.Message;
import android.view.View;
import com.oplus.systemui.livealert.seedling.source.SeedlingSourceProvider;
import com.oplus.systemui.plugins.livealert.lib.EntryType;
import com.oplus.systemui.plugins.livealert.lib.SourceType;
import com.oplus.systemui.plugins.seedling.animatorscenes.C0764h0;
import com.oplus.systemui.plugins.seedling.animatorscenes.K;
import com.oplus.systemui.plugins.seedling.animatorscenes.v0;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z implements Function1 {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ z(int i, Object obj, Object obj2) {
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0149  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                A a = (A) this.c;
                I i = (I) this.d;
                Boolean bool = (Boolean) obj;
                a.g = bool.booleanValue();
                com.oplus.systemui.plugins.common.util.o.t("Base", "SeedlingSdkController", "isSupportFluidCloud result: " + bool + " isDestroy: " + a.f + " userId：" + a.c);
                if (a.f) {
                    return Unit.a;
                }
                a.d.removeMessages(1);
                B b = a.d;
                b.sendMessage(Message.obtain(b, 1, new com.heytap.log.strategy.a(a, i, bool)));
                return Unit.a;
            case 1:
                return SeedlingSourceProvider.attach$lambda$9$lambda$8((SeedlingSourceProvider) this.c, (Function1) this.d, ((Boolean) obj).booleanValue());
            case 2:
                return Boolean.valueOf(SeedlingSourceProvider.pidObserver$lambda$7$lambda$6$lambda$5$lambda$3((SeedlingSourceProvider) this.c, (Map.Entry) this.d, (Integer) obj));
            case 3:
                K k = (K) this.c;
                k.j.i(false);
                k.m = (com.oplus.systemui.plugins.seedling.common.transition.w) obj;
                ((v0) this.d).invoke();
                return Boolean.TRUE;
            case 4:
                com.oplus.systemui.plugins.seedling.common.transition.w wVar = (com.oplus.systemui.plugins.seedling.common.transition.w) obj;
                com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "LargeInstantCardToApp", "onPreAnimation, windowData=" + wVar, null, 8);
                C0764h0 c0764h0 = (C0764h0) this.c;
                c0764h0.l.i(false);
                c0764h0.m = wVar;
                ((v0) this.d).invoke();
                return Boolean.TRUE;
            case 5:
                com.oplus.systemui.plugins.seedling.common.transition.w wVar2 = (com.oplus.systemui.plugins.seedling.common.transition.w) obj;
                com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "SmallInstantCardToApp", "onPreAnimation, windowData=" + wVar2, null, 8);
                ((C0764h0) this.c).m = wVar2;
                ((v0) this.d).invoke();
                return Boolean.TRUE;
            case 6:
                Intrinsics.checkNotNullParameter((com.oplus.systemui.plugins.seedling.engine.utils.a) obj, "it");
                com.oplus.systemui.plugins.common.util.o.B("Capsule", "CapsuleContainerViewController", "requestAnimation timeout! requester=" + ((String) this.c), 8);
                ((com.oplus.systemui.plugins.seedling.capsule.h) this.d).q();
                return Unit.a;
            case 7:
                Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
                com.oplus.systemui.plugins.seedling.card.ui.viewmodel.s sVar = (com.oplus.systemui.plugins.seedling.card.ui.viewmodel.s) this.c;
                boolean z = sVar.g;
                com.oplus.systemui.plugins.seedling.card.data.model.a aVar = (com.oplus.systemui.plugins.seedling.card.data.model.a) this.d;
                if (z || !aVar.f) {
                    com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "InstantViewModel", com.heytap.log.a.B("time out, close service, key:", aVar.a), null, 8);
                    if (sVar.h) {
                        sVar.h = false;
                    }
                    sVar.d.remove(aVar);
                    aVar.k.c();
                } else {
                    View viewF = aVar.i.f();
                    String str = aVar.a;
                    if (viewF == null) {
                        com.oplus.systemui.plugins.common.util.o.B("CapsuleCard", "InstantViewModel", "smallView is null, key: " + str, 8);
                        com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "InstantViewModel", com.heytap.log.a.B("time out, close service, key:", aVar.a), null, 8);
                        if (sVar.h) {
                            sVar.h = false;
                        }
                        sVar.d.remove(aVar);
                        aVar.k.c();
                    } else {
                        com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "InstantViewModel", com.heytap.log.a.B("time out, show small card, key:", str), null, 8);
                        sVar.g = true;
                        sVar.q(aVar, 2, false);
                    }
                }
                return Unit.a;
            case 8:
                com.oplus.systemui.plugins.seedling.data.interactor.n model = (com.oplus.systemui.plugins.seedling.data.interactor.n) obj;
                Intrinsics.checkNotNullParameter(model, "model");
                List list = (List) ((com.oplus.systemui.plugins.seedling.data.interactor.m) this.c).h.get((EntryType) this.d);
                Object obj2 = null;
                if (list != null) {
                    for (Object obj3 : list) {
                        if (Intrinsics.areEqual(((com.oplus.systemui.plugins.livealert.lib.m) obj3).getKey(), model.a.getKey())) {
                            obj2 = obj3;
                            obj2 = (com.oplus.systemui.plugins.livealert.lib.m) obj2;
                        }
                    }
                    obj2 = (com.oplus.systemui.plugins.livealert.lib.m) obj2;
                }
                return Boolean.valueOf(obj2 == null);
            case 9:
                Boolean bool2 = (Boolean) obj;
                boolean zBooleanValue = bool2.booleanValue();
                LinkedHashMap linkedHashMap = ((com.oplus.systemui.plugins.seedling.data.interactor.q) this.c).a;
                SourceType sourceType = SourceType.SOURCE_SEEDLING;
                Pair pair = (Pair) this.d;
                linkedHashMap.put(sourceType, new Pair(pair.c(), bool2));
                if (zBooleanValue) {
                    com.oplus.systemui.plugins.seedling.data.interactor.m mVar = com.oplus.systemui.plugins.seedling.data.interactor.m.o;
                    com.oplus.systemui.plugins.livealert.lib.g builder = ((com.oplus.systemui.plugins.livealert.lib.e) pair.c()).getLiveAlertViewBuilder();
                    mVar.getClass();
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    mVar.c.put(builder.getSourceType(), builder);
                    mVar.e(((com.oplus.systemui.plugins.livealert.lib.e) pair.c()).getLiveAlertRepository());
                }
                return Unit.a;
            case 10:
                com.oplus.systemui.plugins.seedling.engine.utils.a it = (com.oplus.systemui.plugins.seedling.engine.utils.a) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                ((Function2) this.c).invoke(this.d, it);
                return Unit.a;
            default:
                Intrinsics.checkNotNullParameter((String) obj, "it");
                com.oplus.systemui.plugins.livealert.lib.m mVar2 = ((com.oplus.systemui.plugins.seedling.data.interactor.n) this.d).a;
                Pair pair2 = new Pair(mVar2.getKey(), Boolean.FALSE);
                com.oplus.systemui.plugins.seedling.notification.m mVar3 = (com.oplus.systemui.plugins.seedling.notification.m) this.c;
                mVar3.e = pair2;
                mVar3.d.i(mVar2.getKey());
                com.oplus.systemui.plugins.seedling.notification.j jVarY = com.oplus.systemui.plugins.seedling.notification.j.w.y(mVar3.a);
                if (jVarY.l) {
                    jVarY.e();
                    jVarY.f("Keyguard lock update remind flag.", jVarY.g, false);
                }
                return Unit.a;
        }
    }
}
