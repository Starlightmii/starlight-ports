package com.google.android.gms.internal.amapi;

import android.app.admin.DevicePolicyManager;
import android.content.ComponentName;
import android.content.Context;
import com.google.android.managementapi.common.exceptions.InternalException;
import com.google.android.managementapi.common.model.Role$RoleType;
import com.google.android.managementapi.environment.exception.AndroidDevicePolicyInstallOrUpdateRecoverableException;
import com.google.android.managementapi.environment.exception.AndroidDevicePolicyInstallOrUpdateUnrecoverableException;
import com.google.android.managementapi.environment.model.Environment$AndroidDevicePolicyEnvironment$State;
import com.google.android.managementapi.environment.model.Environment$AndroidDevicePolicyEnvironment$Version;
import com.google.common.util.concurrent.d0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import k5.a;
import kotlin.collections.p;
import kotlin.coroutines.c;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.n;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q;
import kotlinx.coroutines.u;
import kotlinx.coroutines.y;
import l5.d;
import l5.f;
import l5.g;
import o9.e;
import sf.b;

/* JADX INFO: loaded from: classes.dex */
public final class zzxz implements a {
    public static final /* synthetic */ int zza = 0;
    private static final zzajh zzb = zzajg.zza("ProvisioningEnvironmentClient");
    private static final Set zzc = s4.a.R(Role$RoleType.DEVICE_POLICY_CONTROLLER);
    private static final Set zzd = s4.a.S(zzwo.zza, zzwl.zza, zzwm.zza);
    private static final Set zze = s4.a.S(zzyc.zza, zzye.zza, zzya.zza);
    private static final long zzf;
    private static final long zzg;
    private static final l5.a zzh;
    private static final d zzi;
    private final Context zzj;
    private final u zzk;
    private final b zzl;
    private final zzwr zzm;
    private final DevicePolicyManager zzn;
    private final zzvz zzo;
    private final zzyh zzp;
    private final zzajm zzq;

    static {
        int i9 = kotlin.time.b.c;
        DurationUnit durationUnit = DurationUnit.MINUTES;
        zzf = e.m0(3, durationUnit);
        zzg = e.m0(2, durationUnit);
        a8.d dVarA = f.a();
        dVarA.D(Environment$AndroidDevicePolicyEnvironment$Version.UP_TO_DATE);
        dVarA.C(Environment$AndroidDevicePolicyEnvironment$State.READY);
        l5.e eVar = new l5.e(dVarA.g());
        zzh = eVar;
        zzi = new g(eVar);
    }

    public zzxz(Context context, u dispatcher, b phoneskyUpdaterClientFactory, zzwr playInstallClient, DevicePolicyManager devicePolicyManager, zzvz environmentAmapiClient, zzyh provisioningEnvironmentFlow, zzajm firelogFlowLoggerFactory) {
        j.g(context, "context");
        j.g(dispatcher, "dispatcher");
        j.g(phoneskyUpdaterClientFactory, "phoneskyUpdaterClientFactory");
        j.g(playInstallClient, "playInstallClient");
        j.g(devicePolicyManager, "devicePolicyManager");
        j.g(environmentAmapiClient, "environmentAmapiClient");
        j.g(provisioningEnvironmentFlow, "provisioningEnvironmentFlow");
        j.g(firelogFlowLoggerFactory, "firelogFlowLoggerFactory");
        this.zzj = context;
        this.zzk = dispatcher;
        this.zzl = phoneskyUpdaterClientFactory;
        this.zzm = playInstallClient;
        this.zzn = devicePolicyManager;
        this.zzo = environmentAmapiClient;
        this.zzp = provisioningEnvironmentFlow;
        this.zzq = firelogFlowLoggerFactory;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public final Object zzi(c cVar) throws Throwable {
        zzxo zzxoVar;
        Object objR;
        if (cVar instanceof zzxo) {
            zzxoVar = (zzxo) cVar;
            int i9 = zzxoVar.zzc;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                zzxoVar.zzc = i9 - Integer.MIN_VALUE;
            } else {
                zzxoVar = new zzxo(this, cVar);
            }
        } else {
            zzxoVar = new zzxo(this, cVar);
        }
        Object qVar = zzxoVar.zza;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = zzxoVar.zzc;
        try {
            if (i10 == 0) {
                kotlin.d.b(qVar);
                zzb.zzb("Waiting for environment preparation...");
                long j2 = zzf;
                zzxs zzxsVar = new zzxs(this, null);
                zzxoVar.zzc = 1;
                long jU = a0.u(j2);
                if (jU <= 0) {
                    throw new TimeoutCancellationException("Timed out immediately");
                }
                p1 p1Var = new p1(jU, zzxoVar);
                a0.n(p1Var, new i0(a0.i(p1Var.d.getContext()).e(p1Var.f11204e, p1Var, p1Var.c), 0));
                try {
                    n.a(2, zzxsVar);
                    qVar = zzxsVar.invoke(p1Var, p1Var);
                } catch (Throwable th) {
                    qVar = new q(th, false);
                }
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (qVar == coroutineSingletons2 || (objR = p1Var.R(qVar)) == a0.f10988e) {
                    qVar = coroutineSingletons2;
                } else if (objR instanceof q) {
                    Throwable th2 = ((q) objR).f11206a;
                    if (!(th2 instanceof TimeoutCancellationException) || ((TimeoutCancellationException) th2).coroutine != p1Var) {
                        throw th2;
                    }
                    if (qVar instanceof q) {
                        throw ((q) qVar).f11206a;
                    }
                } else {
                    qVar = a0.v(objR);
                }
                if (qVar == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.d.b(qVar);
            }
            zzyg zzygVar = (zzyg) qVar;
            zzajh zzajhVar = zzb;
            zzajhVar.zzb("Environment preparation finished with state: " + zzygVar);
            if (zzygVar instanceof zzyc) {
                d dVar = zzi;
                j.d(dVar);
                return dVar;
            }
            if (!(zzygVar instanceof zzye) && !(zzygVar instanceof zzya)) {
                zzajhVar.zzd("Reached unexpected state while waiting: " + zzygVar);
                throw new InternalException(new Exception("Unexpected state while waiting for environment preparation: " + zzygVar));
            }
            zzajhVar.zzd("Environment preparation failed with state: " + zzygVar);
            throw new InternalException(new Exception("Environment preparation failed with state: " + zzygVar));
        } catch (TimeoutCancellationException e3) {
            this.zzp.zzb(zzya.zza);
            zzb.zze("Timed out waiting for environment preparation to complete.", e3);
            throw new AndroidDevicePolicyInstallOrUpdateRecoverableException(e3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzj(l5.c cVar, zzaji zzajiVar, c cVar2) throws InternalException, AndroidDevicePolicyInstallOrUpdateRecoverableException {
        zzxt zzxtVar;
        if (cVar2 instanceof zzxt) {
            zzxtVar = (zzxt) cVar2;
            int i9 = zzxtVar.zzd;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                zzxtVar.zzd = i9 - Integer.MIN_VALUE;
            } else {
                zzxtVar = new zzxt(this, cVar2);
            }
        } else {
            zzxtVar = new zzxt(this, cVar2);
        }
        Object objZzb = zzxtVar.zzb;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = zzxtVar.zzd;
        try {
            if (i10 == 0) {
                kotlin.d.b(objZzb);
                zzvz zzvzVar = this.zzo;
                zzzp zzzpVarZza = zzww.zza(cVar);
                zzxtVar.zza = zzajiVar;
                zzxtVar.zzd = 1;
                objZzb = zzvzVar.zzb(zzzpVarZza, zzxtVar);
                if (objZzb == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                zzajiVar = (zzaji) zzxtVar.zza;
                kotlin.d.b(objZzb);
            }
            zzzr zzzrVar = (zzzr) objZzb;
            if (!zzzrVar.zzd() || zzzrVar.zza().zzb() != zzyz.PREPARED) {
                this.zzp.zzb(zzya.zza);
                zzb.zzd("Unknown error in CloudDPC");
                zzn(zzajiVar, e.E(zzcdy.API_LAYER_WIRE), zzcbe.ANDROID_DEVICE_POLICY_INSTALL_OR_UPDATE_RECOVERABLE_EXCEPTION);
                throw new AndroidDevicePolicyInstallOrUpdateRecoverableException(null, 1, null);
            }
            for (zzcdy zzcdyVar : e.E(zzcdy.API_LAYER_WIRE)) {
                zzbwl zzbwlVarZza = zzbwk.zza(zzbxb.zzc());
                zzbwlVarZza.zzn(zzcei.PREPARE_ENVIRONMENT_EVENT);
                zzcdo zzcdoVarZza = zzcdn.zza(zzcbh.zzd());
                zzcdoVarZza.zzd(zzcdyVar);
                zzcdoVarZza.zzg(zzcdt.zza(zzcbg.zzc()).zza());
                zzbwlVarZza.zzt(zzcdoVarZza.zzb());
                zzajiVar.zzc(zzbwlVarZza.zza());
            }
            this.zzp.zzb(zzyc.zza);
            return new g(zzh);
        } catch (zzbcg e3) {
            zzbcb zzbcbVarZzb = e3.zzb().zzb();
            if (zzbcbVarZzb == zzbcf.zze.zzb()) {
                zzb.zzd("Permission denied to call Android Device Policy app.");
                throw new SecurityException("Permission denied to call Android Device Policy app.");
            }
            if (zzbcbVarZzb == zzbcf.zzh.zzb()) {
                zzb.zzd("CloudDPC API not implemented.");
                throw new InternalException(new Exception("Unknown error"));
            }
            zzb.zzd("Unknown error in CloudDPC");
            throw new InternalException(new Exception("Unknown error"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzk(l5.c cVar, ComponentName componentName, ComponentName componentName2, c cVar2) throws InternalException, AndroidDevicePolicyInstallOrUpdateUnrecoverableException, AndroidDevicePolicyInstallOrUpdateRecoverableException {
        zzxw zzxwVar;
        if (cVar2 instanceof zzxw) {
            zzxwVar = (zzxw) cVar2;
            int i9 = zzxwVar.zze;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                zzxwVar.zze = i9 - Integer.MIN_VALUE;
            } else {
                zzxwVar = new zzxw(this, cVar2);
            }
        } else {
            zzxwVar = new zzxw(this, cVar2);
        }
        Object objZzb = zzxwVar.zzc;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = zzxwVar.zze;
        if (i10 == 0) {
            kotlin.d.b(objZzb);
            zzaji zzajiVarZza = this.zzq.zza(zzava.PREPARE_ENVIRONMENT);
            this.zzp.zzb(zzyf.zza);
            zzxl zzxlVar = (zzxl) this.zzl.invoke(componentName2);
            zzxwVar.zza = cVar;
            zzxwVar.zzb = zzajiVarZza;
            zzxwVar.zze = 1;
            objZzb = zzxlVar.zzb(zzxwVar);
            if (objZzb == obj) {
                return obj;
            }
        } else {
            if (i10 != 1) {
                try {
                    if (i10 == 2) {
                        zzaji zzajiVar = (zzaji) zzxwVar.zzb;
                        androidx.view.e.y(zzxwVar.zza);
                        kotlin.d.b(objZzb);
                        zzajiVar.zza();
                        if (!zzd.contains((zzwq) objZzb)) {
                            this.zzp.zzb(zzya.zza);
                            zzn(zzajiVar, e.E(zzcdy.API_LAYER_WIRE_PHONESKY), zzcbe.ANDROID_DEVICE_POLICY_INSTALL_OR_UPDATE_UNRECOVERABLE_EXCEPTION);
                            throw new AndroidDevicePolicyInstallOrUpdateUnrecoverableException(null, 1, null);
                        }
                        zzb.zzb("CloudDPC install and Phonesky update succeeded");
                        zzxwVar.zza = zzajiVar;
                        zzxwVar.zzb = null;
                        zzxwVar.zze = 3;
                        objZzb = zzj(null, zzajiVar, zzxwVar);
                        if (objZzb == obj) {
                            return obj;
                        }
                    } else {
                        if (i10 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        kotlin.d.b(objZzb);
                    }
                    return objZzb;
                } catch (TimeoutCancellationException e3) {
                    zzb.zze("Timed out waiting for CloudDPC install to complete.", e3);
                    this.zzp.zzb(zzya.zza);
                    zzn(2, e.E(zzcdy.API_LAYER_WIRE_PHONESKY), zzcbe.ANDROID_DEVICE_POLICY_INSTALL_OR_UPDATE_RECOVERABLE_EXCEPTION);
                    throw new AndroidDevicePolicyInstallOrUpdateRecoverableException(e3);
                }
            }
            androidx.view.e.y(zzxwVar.zza);
            kotlin.d.b(objZzb);
        }
        zzxk zzxkVar = (zzxk) objZzb;
        zzajh zzajhVar = zzb;
        Objects.toString(zzxkVar);
        zzajhVar.zzb("Phonesky update result: ".concat(String.valueOf(zzxkVar)));
        e.E(zzcdy.API_LAYER_PUBLIC);
        zzcbc zzcbcVar = zzcbc.PENDING_STATE_UNSPECIFIED;
        throw null;
    }

    private final y zzl() {
        return a0.a(this.zzk);
    }

    private final boolean zzm() {
        return s4.a.S(zzyd.zza, zzye.zza, zzya.zza).contains(this.zzp.zza().getValue());
    }

    private static final void zzn(zzaji zzajiVar, Iterable iterable, zzcbe zzcbeVar) {
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            zzcdy zzcdyVar = (zzcdy) it.next();
            zzbwl zzbwlVarZza = zzbwk.zza(zzbxb.zzc());
            zzbwlVarZza.zzn(zzcei.PREPARE_ENVIRONMENT_EVENT);
            zzcdo zzcdoVarZza = zzcdn.zza(zzcbh.zzd());
            zzcdoVarZza.zzd(zzcdyVar);
            zzcdq zzcdqVarZza = zzcdp.zza(zzcay.zzc());
            zzcdqVarZza.zzb(zzcbeVar);
            zzcdoVarZza.zze(zzcdqVarZza.zza());
            zzbwlVarZza.zzt(zzcdoVarZza.zzb());
            zzajiVar.zzc(zzbwlVarZza.zza());
        }
    }

    private static final void zzo(zzaji zzajiVar, Iterable iterable, zzcbc zzcbcVar, List list) {
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            zzcdy zzcdyVar = (zzcdy) it.next();
            zzbwl zzbwlVarZza = zzbwk.zza(zzbxb.zzc());
            zzbwlVarZza.zzn(zzcei.PREPARE_ENVIRONMENT_EVENT);
            zzcdo zzcdoVarZza = zzcdn.zza(zzcbh.zzd());
            zzcdoVarZza.zzd(zzcdyVar);
            zzcds zzcdsVarZza = zzcdr.zza(zzcba.zzc());
            zzcdsVarZza.zzb(zzcbcVar);
            zzcdoVarZza.zzf(zzcdsVarZza.zza());
            zzaui zzauiVarZza = zzcdoVarZza.zza();
            List list2 = list;
            ArrayList arrayList = new ArrayList(p.u0(list2));
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList.add(zzkv.zzb((g5.a) it2.next()));
            }
            zzcdoVarZza.zzc(zzauiVarZza, arrayList);
            zzbwlVarZza.zzt(zzcdoVarZza.zzb());
            zzajiVar.zzc(zzbwlVarZza.zza());
        }
    }

    public final Object getEnvironment(l5.b bVar, c<? super l5.a> cVar) {
        if (j.b(this.zzp.zza().getValue(), zzyc.zza)) {
            l5.a ENVIRONMENT_READY = zzh;
            j.f(ENVIRONMENT_READY, "ENVIRONMENT_READY");
            return ENVIRONMENT_READY;
        }
        Environment$AndroidDevicePolicyEnvironment$State environment$AndroidDevicePolicyEnvironment$State = zzaja.zza(this.zzj) ? Environment$AndroidDevicePolicyEnvironment$State.INSTALLED : Environment$AndroidDevicePolicyEnvironment$State.NOT_INSTALLED;
        a8.d dVarA = f.a();
        dVarA.D(Environment$AndroidDevicePolicyEnvironment$Version.NOT_UP_TO_DATE);
        dVarA.C(environment$AndroidDevicePolicyEnvironment$State);
        return new l5.e(dVarA.g());
    }

    public final d0 getEnvironmentAsync(l5.b request) {
        j.g(request, "request");
        throw null;
    }

    public final Object prepareEnvironment(l5.c cVar, ComponentName componentName, c<? super d> cVar2) {
        throw null;
    }

    public final d0 prepareEnvironmentAsync(l5.c request, ComponentName componentName) {
        j.g(request, "request");
        throw null;
    }

    public final zzwr zza() {
        return this.zzm;
    }

    public final u zzh() {
        return this.zzk;
    }
}
