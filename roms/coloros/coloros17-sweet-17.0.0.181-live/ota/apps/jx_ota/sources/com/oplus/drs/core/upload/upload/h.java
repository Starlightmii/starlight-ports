package com.oplus.drs.core.upload.upload;

import androidx.appcompat.widget.b0;
import androidx.appcompat.widget.c0;
import com.oplus.drs.core.db.service.t;
import com.oplus.drs.core.upload.AppServerDirectiveStore$DirectiveType;
import com.oplus.drs.core.upload.UploadBatchAssembler$ProtocolType;
import com.oplus.drs.core.upload.executor.FailureScenarioClassifier$FailureScenario;
import com.oplus.drs.core.upload.executor.UploadOutcome$Type;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final cb.a f7642a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c0 f7643b;
    public final com.oplus.drs.core.upload.g c;
    public final com.oplus.drs.core.upload.gate.n d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.oplus.drs.core.rt.c f7644e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p f7645f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final nd.b f7646g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final i f7647h = i.f7649b;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final EnumMap f7648i = new EnumMap(ChannelType.class);

    public h(cb.a aVar, c0 c0Var, com.oplus.drs.core.upload.g gVar, com.oplus.drs.core.upload.gate.n nVar, com.oplus.drs.core.rt.c cVar, nd.b bVar, p pVar) {
        this.f7642a = aVar;
        this.f7643b = c0Var;
        this.c = gVar;
        this.d = nVar;
        this.f7644e = cVar;
        this.f7646g = bVar;
        this.f7645f = pVar;
    }

    public static void a(h hVar, e eVar, k kVar, ChannelTaskRunner$TaskSubmitMode channelTaskRunner$TaskSubmitMode) throws Throwable {
        c cVarG;
        hVar.getClass();
        ChannelType channelTypeB = kVar.b();
        boolean z10 = false;
        boolean z11 = channelTaskRunner$TaskSubmitMode == ChannelTaskRunner$TaskSubmitMode.NEW_TASK;
        v8.d.j("ChannelTaskRunner", channelTypeB + " TASK BEGIN, request=" + eVar + ", submitMode=" + channelTaskRunner$TaskSubmitMode);
        EnumMap enumMap = hVar.f7648i;
        try {
            if (z11) {
                kVar.e();
                if (enumMap.containsKey(channelTypeB)) {
                    throw new IllegalStateException("Active reportBuilder already exists for channelType=" + channelTypeB);
                }
                cVarG = new c(channelTypeB, eVar);
                enumMap.put(channelTypeB, cVarG);
            } else {
                cVarG = hVar.g(channelTypeB);
            }
            try {
                hVar.i(eVar, kVar, cVarG);
                v8.d.j("ChannelTaskRunner", channelTypeB + " TASK END");
            } catch (Throwable th) {
                th = th;
                z10 = true;
                if (!z10) {
                    enumMap.remove(channelTypeB);
                    kVar.f7653a.a();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static void b(h hVar, e eVar, k kVar, b bVar, com.oplus.drs.core.upload.gate.h hVar2) {
        hVar.getClass();
        ChannelType channelType = eVar.f7634a;
        c cVarG = hVar.g(channelType);
        FailureScenarioClassifier$FailureScenario failureScenarioClassifier$FailureScenario = hVar2.f7597a ? FailureScenarioClassifier$FailureScenario.UNKNOWN : FailureScenarioClassifier$FailureScenario.PRECHECK_GATE_BLOCKED;
        if (!cVarG.c) {
            cVarG.c = true;
            cVarG.d = failureScenarioClassifier$FailureScenario;
        }
        cVarG.f7626i = ChannelTaskStopReason.ENV_ERROR;
        cVarG.f7625h = kVar.a();
        d dVar = new d(cVarG);
        kVar.d("GATE_BLOCKED:" + hVar2.c);
        hVar.f7648i.remove(channelType);
        bVar.a();
        hVar.f7645f.f(kVar, dVar);
    }

    public static d c(k kVar, c cVar) {
        d dVar = new d(cVar);
        ChannelTaskStopReason channelTaskStopReason = ChannelTaskStopReason.TASK_YIELDED;
        ChannelTaskStopReason channelTaskStopReason2 = dVar.f7633i;
        if (channelTaskStopReason2 != channelTaskStopReason) {
            cVar.f7625h = kVar.a();
            return new d(cVar);
        }
        v8.d.j("ChannelTaskRunner", dVar.f7627a + " task yield: stopReason=" + channelTaskStopReason2 + ", successfulApps=" + dVar.f7629e.size() + ", appErrorScenarios=" + dVar.f7631g.size() + ", skippedBatchCount=" + dVar.f7630f);
        return dVar;
    }

    public static FailureScenarioClassifier$FailureScenario h(la.d dVar) {
        FailureScenarioClassifier$FailureScenario failureScenarioClassifier$FailureScenario = dVar.d;
        if (failureScenarioClassifier$FailureScenario != null) {
            return failureScenarioClassifier$FailureScenario;
        }
        throw new IllegalStateException("Missing failureScenario for outcome=" + dVar);
    }

    public final la.d d(ChannelType channelType, com.oplus.drs.core.upload.d dVar, List list) {
        boolean z10 = dVar.d;
        com.oplus.drs.core.upload.g gVar = this.c;
        int i9 = dVar.f7552b;
        String str = dVar.f7551a;
        if (z10) {
            StringBuilder sb2 = new StringBuilder("dispatch HIGH_PRIORITY: channel=");
            sb2.append(channelType);
            sb2.append(", appId=");
            sb2.append(str);
            sb2.append(", eventCode=");
            int i10 = dVar.f7553e;
            androidx.view.e.A(sb2, i10, ", domainType=", i9, ", count=");
            sb2.append(list.size());
            v8.d.j("ChannelTaskRunner", sb2.toString());
            gVar.getClass();
            if (list.isEmpty()) {
                v8.d.i("DRS-Upload", "processHighPriorityBatch() received empty batch for appId=" + str + ", this should NOT happen - caller bug!");
                throw new IllegalArgumentException("Empty batch should not reach UploadManager");
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                h9.c cVar = (h9.c) it.next();
                if (com.oplus.drs.core.upload.g.f(cVar)) {
                    v8.d.i("DRS-Upload", "Fallback record entered high priority batch, appId=" + str + ", eventCode=" + i10 + ", triplet=" + cVar.a());
                    throw new IllegalStateException("Fallback record should not reach high priority batch");
                }
            }
            ArrayList arrayListL = com.oplus.drs.core.upload.g.l(list);
            if (arrayListL.size() == 1) {
                return gVar.h(i10, i9, str, (List) arrayListL.get(0));
            }
            v8.d.j("DRS-Upload", "Mixed appKey HIGH_PRIORITY batch detected, split into " + arrayListL.size() + " buckets, appId=" + str + ", eventCode=" + i10);
            Iterator it2 = arrayListL.iterator();
            la.d dVarH = null;
            la.d dVar2 = null;
            while (it2.hasNext()) {
                dVarH = gVar.h(i10, i9, str, (List) it2.next());
                if (dVar2 == null && !dVarH.c()) {
                    dVar2 = dVarH;
                }
            }
            return dVar2 != null ? dVar2 : dVarH;
        }
        v8.d.j("ChannelTaskRunner", "dispatch " + (dVar.f7554f == UploadBatchAssembler$ProtocolType.LEGACY_TRIPLET ? "LEGACY_NO_CONFIG" : "NORMAL") + ": channel=" + channelType + ", appId=" + str + ", domainType=" + i9 + ", count=" + list.size());
        gVar.getClass();
        if (list.isEmpty()) {
            v8.d.i("DRS-Upload", "processBatch() received empty batch for appId=" + str + ", this should NOT happen - caller bug!");
            throw new IllegalArgumentException("Empty batch should not reach UploadManager");
        }
        Iterator it3 = list.iterator();
        boolean z11 = false;
        boolean z12 = false;
        while (it3.hasNext()) {
            if (com.oplus.drs.core.upload.g.f((h9.c) it3.next())) {
                z11 = true;
            } else {
                z12 = true;
            }
            if (z11 && z12) {
                StringBuilder sbV = androidx.view.e.v("Mixed protocol batch detected, appId=", str, ", size=");
                sbV.append(list.size());
                sbV.append(", firstTriplet=");
                sbV.append(((h9.c) list.get(0)).a());
                v8.d.i("DRS-Upload", sbV.toString());
                throw new IllegalStateException("Mixed protocol batch should not reach UploadManager");
            }
        }
        ArrayList arrayListL2 = com.oplus.drs.core.upload.g.l(list);
        if (arrayListL2.size() == 1) {
            return gVar.i(str, i9, (List) arrayListL2.get(0));
        }
        v8.d.j("DRS-Upload", "Mixed appKey batch detected, split into " + arrayListL2.size() + " buckets, appId=" + str);
        Iterator it4 = arrayListL2.iterator();
        la.d dVarI = null;
        la.d dVar3 = null;
        while (it4.hasNext()) {
            dVarI = gVar.i(str, i9, (List) it4.next());
            if (dVar3 == null && !dVarI.c()) {
                dVar3 = dVarI;
            }
        }
        return dVar3 != null ? dVar3 : dVarI;
    }

    public final void e(k kVar, b bVar, ChannelType channelType, d dVar, boolean z10) {
        String str;
        if (z10) {
            kVar.c();
        } else {
            kVar.d("ENV_ERROR:" + dVar.d);
        }
        this.f7648i.remove(channelType);
        bVar.a();
        this.f7645f.f(kVar, dVar);
        if (z10) {
            str = channelType + " pending released";
        } else {
            str = channelType + " pending released (env stopped)";
        }
        v8.d.j("ChannelTaskRunner", str);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0085  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:49:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:51:0x010a  */
    /* JADX WARN: Code duplicated, block: B:53:0x010e  */
    /* JADX WARN: Code duplicated, block: B:61:0x0144  */
    /* JADX WARN: Code duplicated, block: B:63:0x0148  */
    /* JADX WARN: Code duplicated, block: B:65:0x0154  */
    /* JADX WARN: Code duplicated, block: B:68:0x016c  */
    /* JADX WARN: Code duplicated, block: B:77:0x011d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x0088 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:49:0x00cf, please report this as an issue */
    public final b0 f(ChannelType channelType, String str, la.d dVar, c cVar, k kVar) {
        b0 b0Var;
        b0 b0Var2;
        AppServerDirectiveStore$DirectiveType appServerDirectiveStore$DirectiveType;
        long jA;
        nd.b bVar;
        int i9;
        int i10;
        nd.b bVar2;
        int i11;
        nd.b bVar3;
        if (!dVar.c()) {
            UploadOutcome$Type uploadOutcome$Type = dVar.f11429a;
            if (uploadOutcome$Type == UploadOutcome$Type.ENV_ERROR) {
                Throwable th = dVar.f11434h;
                b0Var2 = new b0(str, false, dVar.d, false, false, th == null ? null : th.getClass().getSimpleName(), dVar);
            } else {
                UploadOutcome$Type uploadOutcome$Type2 = UploadOutcome$Type.APP_ERROR;
                boolean z10 = uploadOutcome$Type == uploadOutcome$Type2;
                FailureScenarioClassifier$FailureScenario failureScenarioClassifier$FailureScenario = dVar.d;
                b0Var = new b0(str, false, null, z10 && (failureScenarioClassifier$FailureScenario == FailureScenarioClassifier$FailureScenario.REQUEST_BUILD_FAILED || failureScenarioClassifier$FailureScenario == FailureScenarioClassifier$FailureScenario.APP_DATA_INVALID || failureScenarioClassifier$FailureScenario == FailureScenarioClassifier$FailureScenario.APP_ID_REJECTED), uploadOutcome$Type == uploadOutcome$Type2 && (failureScenarioClassifier$FailureScenario == FailureScenarioClassifier$FailureScenario.APP_RATE_LIMITED || failureScenarioClassifier$FailureScenario == FailureScenarioClassifier$FailureScenario.SERVER_BACKOFF), null, dVar);
            }
            if (b0Var.c) {
                bVar3 = this.f7646g;
                synchronized (bVar3) {
                    bVar3.c(str);
                }
                cVar.a(b0Var);
                com.oplus.drs.core.rt.c cVar2 = this.f7644e;
                cVar2.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                cVar2.t(channelType, new com.oplus.drs.core.upload.gate.i(jCurrentTimeMillis, 0));
                v8.d.j("GateStateManager", "markSuccess[" + channelType + "]: recorded at " + jCurrentTimeMillis + ", compensationRemain restored to 2");
                kVar.f7654b = true;
                return b0Var;
            }
            if (((FailureScenarioClassifier$FailureScenario) b0Var.f698a) != null) {
                v8.d.j("ChannelTaskRunner", "recordBatchOutcome ENV_ERROR: scenario=" + ((FailureScenarioClassifier$FailureScenario) b0Var.f698a) + ", resultCode=" + dVar.f11430b + ", httpCode=" + dVar.c + ", exception=" + ((String) b0Var.f699b));
                cVar.a(b0Var);
                return b0Var;
            }
            if (b0Var.d) {
                i iVar = this.f7647h;
                h(dVar);
                iVar.getClass();
                bVar2 = this.f7646g;
                i11 = dVar.f11430b;
                synchronized (bVar2) {
                    v8.d.k("AppServerDirectiveStore", "recordRejected ignored (REJECTED directive disabled): appId=" + str + ", reasonCode=" + i11);
                }
                cVar.f7624g.add(h(dVar));
            } else if (b0Var.f700e) {
                com.oplus.drs.core.upload.a aVarI = this.f7646g.i(str);
                AppServerDirectiveStore$DirectiveType appServerDirectiveStore$DirectiveType2 = aVarI.f7545a;
                appServerDirectiveStore$DirectiveType = AppServerDirectiveStore$DirectiveType.BACKOFF;
                int i12 = appServerDirectiveStore$DirectiveType2 == appServerDirectiveStore$DirectiveType ? aVarI.d : 0;
                jA = this.f7647h.a(channelType, h(dVar), i12, dVar.f11436j);
                bVar = this.f7646g;
                i9 = dVar.f11430b;
                i10 = i12 + 1;
                synchronized (bVar) {
                    bVar.o(str, appServerDirectiveStore$DirectiveType, i9, jA, i10);
                }
                cVar.f7624g.add(h(dVar));
            }
            cVar.a(b0Var);
            v8.d.j("ChannelTaskRunner", "recordBatchOutcome APP_ERROR: resultCode=" + dVar.f11430b + ", httpCode=" + dVar.c + ", appErrorType=" + dVar.f11433g + ", blockInTask=" + b0Var.d + ", appBackoff=" + b0Var.f700e);
            return b0Var;
        }
        b0Var2 = new b0(str, true, null, false, false, null, dVar);
        b0Var = b0Var2;
        if (b0Var.c) {
            bVar3 = this.f7646g;
            synchronized (bVar3) {
                bVar3.c(str);
                cVar.a(b0Var);
                com.oplus.drs.core.rt.c cVar3 = this.f7644e;
                cVar3.getClass();
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                cVar3.t(channelType, new com.oplus.drs.core.upload.gate.i(jCurrentTimeMillis2, 0));
                v8.d.j("GateStateManager", "markSuccess[" + channelType + "]: recorded at " + jCurrentTimeMillis2 + ", compensationRemain restored to 2");
                kVar.f7654b = true;
                return b0Var;
            }
        }
        if (((FailureScenarioClassifier$FailureScenario) b0Var.f698a) != null) {
            v8.d.j("ChannelTaskRunner", "recordBatchOutcome ENV_ERROR: scenario=" + ((FailureScenarioClassifier$FailureScenario) b0Var.f698a) + ", resultCode=" + dVar.f11430b + ", httpCode=" + dVar.c + ", exception=" + ((String) b0Var.f699b));
            cVar.a(b0Var);
            return b0Var;
        }
        if (b0Var.d) {
            i iVar2 = this.f7647h;
            h(dVar);
            iVar2.getClass();
            bVar2 = this.f7646g;
            i11 = dVar.f11430b;
            synchronized (bVar2) {
                v8.d.k("AppServerDirectiveStore", "recordRejected ignored (REJECTED directive disabled): appId=" + str + ", reasonCode=" + i11);
                cVar.f7624g.add(h(dVar));
            }
        } else if (b0Var.f700e) {
            com.oplus.drs.core.upload.a aVarI2 = this.f7646g.i(str);
            AppServerDirectiveStore$DirectiveType appServerDirectiveStore$DirectiveType3 = aVarI2.f7545a;
            appServerDirectiveStore$DirectiveType = AppServerDirectiveStore$DirectiveType.BACKOFF;
            if (appServerDirectiveStore$DirectiveType3 == appServerDirectiveStore$DirectiveType) {
            }
            jA = this.f7647h.a(channelType, h(dVar), i12, dVar.f11436j);
            bVar = this.f7646g;
            i9 = dVar.f11430b;
            i10 = i12 + 1;
            synchronized (bVar) {
                bVar.o(str, appServerDirectiveStore$DirectiveType, i9, jA, i10);
                cVar.f7624g.add(h(dVar));
            }
        }
        cVar.a(b0Var);
        v8.d.j("ChannelTaskRunner", "recordBatchOutcome APP_ERROR: resultCode=" + dVar.f11430b + ", httpCode=" + dVar.c + ", appErrorType=" + dVar.f11433g + ", blockInTask=" + b0Var.d + ", appBackoff=" + b0Var.f700e);
        return b0Var;
    }

    public final c g(ChannelType channelType) {
        c cVar = (c) this.f7648i.get(channelType);
        if (cVar != null) {
            return cVar;
        }
        throw new IllegalStateException("Missing active reportBuilder for channelType=" + channelType);
    }

    public final void i(e eVar, k kVar, c cVar) {
        ChannelType channelType;
        b bVar;
        k kVar2;
        h hVar;
        d dVarC;
        List list;
        c0 c0Var;
        List list2;
        String str;
        String str2;
        List list3;
        k kVar3 = kVar;
        ChannelType channelTypeB = kVar.b();
        b bVar2 = kVar3.f7653a;
        ChannelType channelTypeB2 = kVar.b();
        int i9 = 0;
        while (true) {
            int i10 = i9 + 1;
            v8.d.j("ChannelTaskRunner", channelTypeB2 + " executeLoop round=" + i10);
            this.d.f7607b.getClass();
            boolean zF = v8.i.f();
            ((ThreadLocal) this.f7643b.f718e).set(0L);
            List listG = kVar3.g(this.f7643b, zF);
            ThreadLocal threadLocal = (ThreadLocal) this.f7643b.f718e;
            Long l4 = (Long) threadLocal.get();
            threadLocal.remove();
            if (l4 != null) {
                Math.max(0L, l4.longValue());
            }
            if (listG == null || listG.isEmpty()) {
                channelType = channelTypeB;
                bVar = bVar2;
                v8.d.j("ChannelTaskRunner", channelTypeB2 + " NO MORE BATCHES, task complete");
                kVar2 = kVar;
                hVar = this;
                if (kVar2.f7654b) {
                    com.oplus.drs.core.rt.c cVar2 = hVar.f7644e;
                    cVar2.getClass();
                    cVar2.t(channelTypeB2, new com.oplus.drs.core.upload.gate.i(System.currentTimeMillis(), 1));
                    v8.d.j("GateStateManager", "markAllUploaded[" + channelTypeB2 + "]: all data uploaded, compensationRemain cleared to 0");
                }
                cVar.f7626i = kVar2.f7654b ? ChannelTaskStopReason.ALL_DATA_UPLOADED : ChannelTaskStopReason.TASK_COMPLETED;
                dVarC = c(kVar, cVar);
            } else {
                v8.d.j("ChannelTaskRunner", channelTypeB2 + " prepareBatch returned " + listG.size() + " batches");
                kVar3.f(listG, this.f7643b, zF);
                ChannelType channelTypeB3 = kVar.b();
                int i11 = 0;
                while (true) {
                    if (i11 < listG.size()) {
                        com.oplus.drs.core.upload.d dVar = (com.oplus.drs.core.upload.d) listG.get(i11);
                        List list4 = dVar.c;
                        String str3 = dVar.f7551a;
                        if (str3 == null || str3.isEmpty()) {
                            throw new IllegalStateException("Assembler produced batch without appId");
                        }
                        String str4 = dVar.f7551a;
                        if (dVar.c.isEmpty()) {
                            throw new IllegalStateException(androidx.view.e.D("Assembler produced empty batch for appId=", str4));
                        }
                        com.oplus.drs.core.upload.a aVarI = this.f7646g.i(str4);
                        String strN = (aVarI.a() && !o9.e.z(str4)) ? aVarI.f7545a == AppServerDirectiveStore$DirectiveType.BACKOFF ? androidx.view.e.n(new StringBuilder("app_backoff_"), aVarI.c, "ms") : "app_rejected" : null;
                        c0 c0Var2 = this.f7643b;
                        if (strN != null) {
                            v8.d.j("ChannelTaskRunner", "dispatch SKIP appId: channel=" + channelTypeB3 + ", appId=" + str4 + ", reason=" + strN);
                            ((t) c0Var2.f716a).l(list4);
                            cVar.f7623f = cVar.f7623f + 1;
                            channelType = channelTypeB;
                            bVar = bVar2;
                            list3 = listG;
                        } else {
                            try {
                                la.d dVarD = this.d(channelTypeB3, dVar, list4);
                                bVar = bVar2;
                                str = ", appId=";
                                channelType = channelTypeB;
                                str2 = str4;
                                list = list4;
                                c0Var = c0Var2;
                                List list5 = listG;
                                try {
                                    if (((FailureScenarioClassifier$FailureScenario) f(channelTypeB3, str4, dVarD, cVar, kVar).f698a) != null) {
                                        int i12 = i11 + 1;
                                        while (i12 < list5.size()) {
                                            list2 = list5;
                                            try {
                                                com.oplus.drs.core.upload.d dVar2 = (com.oplus.drs.core.upload.d) list2.get(i12);
                                                if (!dVar2.c.isEmpty()) {
                                                    ((t) c0Var.f716a).l(dVar2.c);
                                                }
                                                i12++;
                                                list5 = list2;
                                            } catch (Throwable th) {
                                                th = th;
                                            }
                                        }
                                        FailureScenarioClassifier$FailureScenario failureScenarioClassifier$FailureScenario = cVar.d;
                                        new LinkedHashSet(cVar.f7622e);
                                        new LinkedHashSet(cVar.f7624g);
                                        v8.d.j("ChannelTaskRunner", channelTypeB2 + " STOPPED by ENV_ERROR: " + failureScenarioClassifier$FailureScenario);
                                        cVar.f7626i = ChannelTaskStopReason.ENV_ERROR;
                                        dVarC = c(kVar, cVar);
                                    } else {
                                        list3 = list5;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    list2 = list5;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                list = list4;
                                c0Var = c0Var2;
                                channelType = channelTypeB;
                                bVar = bVar2;
                                list2 = listG;
                                str = ", appId=";
                                str2 = str4;
                            }
                            v8.d.d(5, "ChannelTaskRunner", "dispatchBatch crashed, treat as ENV_ERROR and release claims, channel=" + channelTypeB3 + str + str2, th);
                            ((t) c0Var.f716a).l(list);
                            for (int i13 = i11 + 1; i13 < list2.size(); i13++) {
                                com.oplus.drs.core.upload.d dVar3 = (com.oplus.drs.core.upload.d) list2.get(i13);
                                if (!dVar3.c.isEmpty()) {
                                    ((t) c0Var.f716a).l(dVar3.c);
                                }
                            }
                            FailureScenarioClassifier$FailureScenario failureScenarioClassifier$FailureScenario2 = FailureScenarioClassifier$FailureScenario.UNKNOWN;
                            if (!cVar.c) {
                                cVar.c = true;
                                cVar.d = failureScenarioClassifier$FailureScenario2;
                            }
                            FailureScenarioClassifier$FailureScenario failureScenarioClassifier$FailureScenario3 = cVar.d;
                            new LinkedHashSet(cVar.f7622e);
                            new LinkedHashSet(cVar.f7624g);
                            v8.d.j("ChannelTaskRunner", channelTypeB2 + " STOPPED by ENV_ERROR: " + failureScenarioClassifier$FailureScenario3);
                            cVar.f7626i = ChannelTaskStopReason.ENV_ERROR;
                            dVarC = c(kVar, cVar);
                        }
                        i11++;
                        this = this;
                        listG = list3;
                        bVar2 = bVar;
                        channelTypeB = channelType;
                    } else {
                        channelType = channelTypeB;
                        bVar = bVar2;
                        cVar.getClass();
                        new d(cVar);
                        ContinueAction continueActionH = kVar.h();
                        v8.d.j("ChannelTaskRunner", channelTypeB2 + " shouldContinue=" + continueActionH);
                        if (continueActionH == ContinueAction.CONTINUE_NOW) {
                            kVar3 = kVar;
                            i9 = i10;
                            bVar2 = bVar;
                            channelTypeB = channelType;
                        } else {
                            if (continueActionH == ContinueAction.YIELD_AND_CONTINUE) {
                                cVar.f7626i = ChannelTaskStopReason.TASK_YIELDED;
                            } else {
                                cVar.f7626i = ChannelTaskStopReason.TASK_COMPLETED;
                            }
                            dVarC = c(kVar, cVar);
                        }
                    }
                    hVar = this;
                    kVar2 = kVar;
                }
            }
            d dVar4 = dVarC;
            int i14 = g.f7641a[dVar4.f7633i.ordinal()];
            if (i14 == 1) {
                e(kVar, bVar, channelType, dVar4, false);
                return;
            }
            if (i14 == 2 || i14 == 3) {
                e(kVar, bVar, channelType, dVar4, true);
                return;
            }
            if (i14 != 4) {
                throw new IllegalStateException(channelType + " unexpected taskStopReason=" + dVar4.f7633i);
            }
            v8.d.j("ChannelTaskRunner", channelType + " TASK YIELD, will continue after requeue");
            hVar.j(eVar, kVar2, ChannelTaskRunner$TaskSubmitMode.YIELDED_CONTINUATION);
            return;
        }
    }

    public final void j(e eVar, k kVar, ChannelTaskRunner$TaskSubmitMode channelTaskRunner$TaskSubmitMode) {
        ChannelType channelType = eVar.f7634a;
        b bVar = kVar.f7653a;
        ChannelTaskRunner$TaskSubmitMode channelTaskRunner$TaskSubmitMode2 = ChannelTaskRunner$TaskSubmitMode.NEW_TASK;
        if (channelTaskRunner$TaskSubmitMode == channelTaskRunner$TaskSubmitMode2 && bVar.c.getAndSet(true)) {
            v8.d.j("ChannelTaskRunner", channelType + " SKIPPED, pending task exists (debounce)");
            return;
        }
        v8.d.j("ChannelTaskRunner", channelType + " ENQUEUE SUCCESS, request=" + eVar);
        f fVar = new f(this, eVar, channelType, channelTaskRunner$TaskSubmitMode, kVar, bVar);
        Executor executor = (Executor) ((EnumMap) this.f7642a.d).get(channelType);
        if (executor == null) {
            throw new IllegalStateException("Channel " + channelType + " not registered in WorkerRegistry! Please add mapping in initializeWorkerMap().");
        }
        if (!(executor instanceof j)) {
            executor.execute(fVar);
            return;
        }
        j jVar = (j) executor;
        if (channelType == ChannelType.REALTIME && channelTaskRunner$TaskSubmitMode == channelTaskRunner$TaskSubmitMode2) {
            jVar.a(fVar);
            return;
        }
        synchronized (jVar) {
            jVar.f7652b.offer(new a5.e(10, jVar, fVar));
            if (jVar.d == null) {
                jVar.b();
            }
        }
    }
}
