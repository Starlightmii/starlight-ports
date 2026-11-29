package com.oplus.drs.core.upload.gate;

import com.oplus.drs.base.util.Consumer;
import com.oplus.drs.core.upload.upload.ChannelTaskTriggerReason;
import com.oplus.drs.core.upload.upload.ChannelType;
import com.oplus.drs.core.upload.upload.p;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class l implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7603b;

    public /* synthetic */ l(Object obj, int i9) {
        this.f7602a = i9;
        this.f7603b = obj;
    }

    @Override // com.oplus.drs.base.util.Consumer
    public final void accept(Object obj) {
        switch (this.f7602a) {
            case 0:
                f fVar = (f) obj;
                n nVar = (n) this.f7603b;
                nVar.getClass();
                StringBuilder sb2 = new StringBuilder("env recovered, profiles=");
                sb2.append(fVar.f7584a);
                sb2.append(", reason=");
                sb2.append(fVar.f7585b);
                sb2.append(", listenerCount=");
                CopyOnWriteArrayList copyOnWriteArrayList = nVar.f7608e;
                sb2.append(copyOnWriteArrayList.size());
                v8.d.j("UploadGateFacade", sb2.toString());
                if (copyOnWriteArrayList.isEmpty()) {
                    v8.d.k("UploadGateFacade", "env recovered but no listener registered");
                    return;
                }
                Iterator it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    try {
                        ((Consumer) it.next()).accept(fVar);
                    } catch (Throwable th) {
                        v8.d.k("UploadGateFacade", "env recovery listener error: " + th);
                    }
                }
                return;
            default:
                f fVar2 = (f) obj;
                p pVar = ((com.oplus.drs.core.upload.upload.l) this.f7603b).f7656b;
                pVar.getClass();
                v8.d.j("UploadSchedulingCoordinator", "env recovered, profiles=" + fVar2.f7584a + ", reason=" + fVar2.f7585b);
                EnumSet<ChannelType> enumSetNoneOf = EnumSet.noneOf(ChannelType.class);
                EnvRecoveryDetector$GateCheckProfile envRecoveryDetector$GateCheckProfile = EnvRecoveryDetector$GateCheckProfile.SKIP_BATTERY;
                EnumSet enumSet = fVar2.f7584a;
                if (enumSet.contains(envRecoveryDetector$GateCheckProfile)) {
                    enumSetNoneOf.add(ChannelType.REALTIME);
                }
                if (enumSet.contains(EnvRecoveryDetector$GateCheckProfile.FULL_CHECK)) {
                    enumSetNoneOf.add(ChannelType.PSEUDO);
                    enumSetNoneOf.add(ChannelType.NON_REALTIME);
                }
                for (ChannelType channelType : enumSetNoneOf) {
                    h hVarA = pVar.f7666a.f7606a.a();
                    if (hVarA.f7597a) {
                        com.oplus.drs.core.rt.c cVar = pVar.f7667b;
                        AtomicReference atomicReference = (AtomicReference) ((EnumMap) cVar.f7520b).get(channelType);
                        if (atomicReference == null) {
                            throw new IllegalArgumentException("Unknown channel type: " + channelType);
                        }
                        b bVar = (b) atomicReference.get();
                        boolean zT = cVar.t(channelType, new te.a(12));
                        if (zT) {
                            AtomicReference atomicReference2 = (AtomicReference) ((EnumMap) cVar.f7520b).get(channelType);
                            if (atomicReference2 == null) {
                                throw new IllegalArgumentException("Unknown channel type: " + channelType);
                            }
                            v8.d.j("GateStateManager", "tryConsumeCompensationBudget[" + channelType + "]: SUCCESS, remain=" + ((b) atomicReference2.get()).f7575b + "/2");
                        } else {
                            v8.d.k("GateStateManager", "tryConsumeCompensationBudget[" + channelType + "]: BUDGET EXHAUSTED! compensationRemain=" + bVar.f7575b + ", lastSuccessMs=" + bVar.f7574a + ". Compensation blocked until next cycle trigger or ingest trigger (resetCompensationBudget).");
                        }
                        if (zT) {
                            pVar.c(channelType);
                            pVar.h(channelType, ChannelTaskTriggerReason.ENV_RECOVERED);
                        } else {
                            v8.d.j("UploadSchedulingCoordinator", "compensation for " + channelType + " skipped: budget exhausted");
                        }
                    } else {
                        v8.d.j("UploadSchedulingCoordinator", "compensation for " + channelType + " blocked by business: " + hVarA.c);
                    }
                }
                return;
        }
    }
}
