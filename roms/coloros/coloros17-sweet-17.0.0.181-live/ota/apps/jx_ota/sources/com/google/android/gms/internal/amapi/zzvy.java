package com.google.android.gms.internal.amapi;

import a5.i;
import a8.d;
import android.content.ComponentName;
import android.content.Context;
import com.google.android.gms.auth.managed.deviceposture.PrepareEnvironmentException;
import com.google.android.gms.auth.managed.deviceposture.PrepareEnvironmentRequest;
import com.google.android.gms.auth.managed.deviceposture.PrepareEnvironmentResponse;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.UnsupportedApiCallException;
import com.google.android.managementapi.common.exceptions.InternalException;
import com.google.android.managementapi.common.model.Role$RoleType;
import com.google.android.managementapi.environment.exception.AndroidDevicePolicyAppNotUpdatedException;
import com.google.android.managementapi.environment.exception.AndroidDevicePolicyInstallConsentDeclinedException;
import com.google.android.managementapi.environment.exception.AndroidDevicePolicyInstallConsentDismissedException;
import com.google.android.managementapi.environment.exception.AndroidDevicePolicyInstallOrUpdateRecoverableException;
import com.google.android.managementapi.environment.exception.AndroidDevicePolicyInstallOrUpdateUnrecoverableException;
import com.google.android.managementapi.environment.exception.GooglePlayServicesAppNotUpdatedException;
import com.google.android.managementapi.environment.model.Environment$AndroidDevicePolicyEnvironment$State;
import com.google.android.managementapi.environment.model.Environment$AndroidDevicePolicyEnvironment$Version;
import com.google.common.util.concurrent.d0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import k5.a;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.o;
import kotlin.collections.p;
import kotlin.coroutines.c;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.j;
import kotlin.n;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.u;
import kotlinx.coroutines.y;
import l5.e;
import l5.f;
import l5.g;
import sf.b;

/* JADX INFO: loaded from: classes.dex */
public final class zzvy implements a {
    public static final /* synthetic */ int zza = 0;
    private static final zzajh zzb = zzajg.zza("BeaconEnvironmentClient");
    private static final Set zzc = s4.a.S(Role$RoleType.MOBILE_THREAT_DEFENSE_ENDPOINT_DETECTION_RESPONSE, Role$RoleType.COMPANION_APP, Role$RoleType.IDENTITY_PROVIDER, Role$RoleType.SECURITY_TOOL, Role$RoleType.DEVICE_POLICY_CONTROLLER);
    private static final l5.a zzd;
    private final Context zze;
    private final zzvz zzf;
    private final u zzg;
    private final e4.a zzh;
    private final zzajm zzi;

    static {
        d dVarA = f.a();
        Environment$AndroidDevicePolicyEnvironment$Version environment$AndroidDevicePolicyEnvironment$Version = Environment$AndroidDevicePolicyEnvironment$Version.UP_TO_DATE;
        dVarA.D(environment$AndroidDevicePolicyEnvironment$Version);
        dVarA.C(Environment$AndroidDevicePolicyEnvironment$State.INSTALLED);
        dVarA.g();
        d dVarA2 = f.a();
        dVarA2.c = environment$AndroidDevicePolicyEnvironment$Version;
        dVarA2.C(Environment$AndroidDevicePolicyEnvironment$State.READY);
        zzd = new e(dVarA2.g());
    }

    public zzvy(Context context, zzvz environmentAmapiClient, zzajm firelogFlowLoggerFactory, u dispatcher, e4.a devicePostureGmsClient, b amapiEnvironmentHandlerClientProvider) {
        j.g(context, "context");
        j.g(environmentAmapiClient, "environmentAmapiClient");
        j.g(firelogFlowLoggerFactory, "firelogFlowLoggerFactory");
        j.g(dispatcher, "dispatcher");
        j.g(devicePostureGmsClient, "devicePostureGmsClient");
        j.g(amapiEnvironmentHandlerClientProvider, "amapiEnvironmentHandlerClientProvider");
        this.zze = context;
        this.zzf = environmentAmapiClient;
        this.zzi = firelogFlowLoggerFactory;
        this.zzg = dispatcher;
        this.zzh = devicePostureGmsClient;
    }

    public static final zzyt zza(zzavn channel) {
        j.g(channel, "channel");
        zzavm DEFAULT = zzavm.zza;
        j.f(DEFAULT, "DEFAULT");
        return new zzyt(channel, DEFAULT);
    }

    public static final n zzj(zzvy zzvyVar, zzaji zzajiVar, zzaje zzajeVar, zzcay failure) {
        j.g(failure, "failure");
        zzl(zzvyVar, zzajiVar, o.s0(zzcdy.API_LAYER_WIRE_GMS, zzajeVar.zza()), zzajf.FAILURE, failure, null, 8, null);
        return n.f10928a;
    }

    public static /* synthetic */ void zzl(zzvy zzvyVar, zzaji zzajiVar, Iterable iterable, zzajf zzajfVar, zzcay zzcayVar, List list, int i9, Object obj) {
        if ((i9 & 4) != 0) {
            zzcdq zzcdqVarZza = zzcdp.zza(zzcay.zzc());
            zzcdqVarZza.zzb(zzcbe.PREPARE_ENVIRONMENT_FAILURE_REASON_UNSPECIFIED);
            zzcayVar = zzcdqVarZza.zza();
        }
        if ((i9 & 8) != 0) {
            list = null;
        }
        zzv(zzajiVar, iterable, zzajfVar, zzcayVar, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzm(zzaji zzajiVar, l5.b bVar, zzaje zzajeVar, c cVar) throws InternalException, AndroidDevicePolicyAppNotUpdatedException {
        zzvo zzvoVar;
        if (cVar instanceof zzvo) {
            zzvoVar = (zzvo) cVar;
            int i9 = zzvoVar.zzd;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                zzvoVar.zzd = i9 - Integer.MIN_VALUE;
            } else {
                zzvoVar = new zzvo(this, cVar);
            }
        } else {
            zzvoVar = new zzvo(this, cVar);
        }
        Object obj = zzvoVar.zzb;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = zzvoVar.zzd;
        try {
            if (i10 == 0) {
                kotlin.d.b(obj);
                zzu(zzajiVar, o9.e.E(zzcdy.API_LAYER_WIRE), zzajf.PENDING, zzbyi.GET_ENVIRONMENT_FAILURE_REASON_UNSPECIFIED);
                j.g(bVar, "<this>");
                throw null;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            zzaje zzajeVar2 = zzvoVar.zze;
            zzaji zzajiVar2 = (zzaji) zzvoVar.zza;
            kotlin.d.b(obj);
            zzzb zzzbVar = (zzzb) obj;
            zzu(zzajiVar2, o9.e.E(zzcdy.API_LAYER_WIRE), zzajf.SUCCESS, zzbyi.GET_ENVIRONMENT_FAILURE_REASON_UNSPECIFIED);
            return zzzbVar;
        } catch (zzbcg e3) {
            zzbcb zzbcbVarZzb = e3.zzb().zzb();
            if (zzbcbVarZzb != zzbcf.zze.zzb()) {
                if (zzbcbVarZzb == zzbcf.zzh.zzb()) {
                    zzu(zzajiVar, o9.e.E(zzcdy.API_LAYER_WIRE), zzajf.FAILURE, zzbyi.GET_ENVIRONMENT_FAILURE_REASON_API_NOT_IMPLEMENTED);
                    throw new AndroidDevicePolicyAppNotUpdatedException(e3);
                }
                zzu(zzajiVar, o.s0(zzcdy.API_LAYER_WIRE, zzajeVar.zza()), zzajf.FAILURE, zzbyi.GET_ENVIRONMENT_FAILURE_REASON_INTERNAL_EXCEPTION);
                throw new InternalException(e3, zzajiVar.zzb().zzg());
            }
            zzu(zzajiVar, o9.e.E(zzcdy.API_LAYER_WIRE), zzajf.FAILURE, zzbyi.GET_ENVIRONMENT_FAILURE_REASON_SECURITY_EXCEPTION);
            zzyy builder = zzzb.zza();
            j.g(builder, "builder");
            zzyz value = zzyz.NOT_PREPARED;
            j.g(value, "value");
            builder.zza(value);
            zzarm zzarmVarZzA = builder.zzA();
            j.f(zzarmVarZzA, "build(...)");
            return (zzzb) zzarmVarZzA;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:48:0x0113  */
    /* JADX WARN: Code duplicated, block: B:50:0x011b  */
    /* JADX WARN: Code duplicated, block: B:52:0x0137  */
    /* JADX WARN: Code duplicated, block: B:54:0x0153  */
    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    public final Object zzn(zzaji zzajiVar, l5.c cVar, zzaje zzajeVar, c cVar2) throws InternalException {
        zzvp zzvpVar;
        zzaji zzajiVar2;
        zzaje zzajeVar2;
        zzaje zzajeVar3;
        List listS0;
        zzaji zzajiVar3;
        zzaje zzajeVar4;
        List listS1;
        zzbcb zzbcbVarZzb;
        zzzr zzzrVar;
        if (cVar2 instanceof zzvp) {
            zzvpVar = (zzvp) cVar2;
            int i9 = zzvpVar.zze;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                zzvpVar.zze = i9 - Integer.MIN_VALUE;
            } else {
                zzvpVar = new zzvp(this, cVar2);
            }
        } else {
            zzvpVar = new zzvp(this, cVar2);
        }
        zzvp zzvpVar2 = zzvpVar;
        Object objZzb = zzvpVar2.zzc;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = zzvpVar2.zze;
        if (i10 == 0) {
            kotlin.d.b(objZzb);
            zzcdy zzcdyVar = zzcdy.API_LAYER_WIRE;
            zzl(this, zzajiVar, o9.e.E(zzcdyVar), zzajf.PENDING, null, null, 12, null);
            try {
                listS0 = o.s0(zzcdyVar, zzajeVar.zza());
                zzvz zzvzVar = this.zzf;
                zzzo zzzoVar = (zzzo) zzww.zza(cVar).zzat();
                zzzoVar.zzb(zzajiVar.zzb());
                zzarm zzarmVarZzA = zzzoVar.zzA();
                j.f(zzarmVarZzA, "build(...)");
                zzzp zzzpVar = (zzzp) zzarmVarZzA;
                zzajiVar2 = zzajiVar;
                try {
                    zzvpVar2.zza = zzajiVar2;
                    zzajeVar2 = zzajeVar;
                    try {
                        zzvpVar2.zzf = zzajeVar2;
                        zzvpVar2.zzb = listS0;
                        zzvpVar2.zze = 1;
                        objZzb = zzvzVar.zzb(zzzpVar, zzvpVar2);
                        if (objZzb == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        zzajiVar3 = zzajiVar2;
                        zzajeVar4 = zzajeVar2;
                        zzzrVar = (zzzr) objZzb;
                        if (zzzrVar.zzd()) {
                        }
                        zzw(zzajiVar3, listS0, zzajf.FAILURE, zzcbe.ANDROID_DEVICE_POLICY_UNEXPECTED_ENVIRONMENT_STATE_ERROR, null);
                        throw new InternalException(new Exception("Unknown error"), zzajiVar3.zzb().zzg());
                    } catch (zzbcg e3) {
                        e = e3;
                        zzajeVar3 = zzajeVar2;
                    }
                } catch (zzbcg e10) {
                    e = e10;
                    zzajeVar2 = zzajeVar;
                    zzajeVar3 = zzajeVar2;
                    listS1 = o.s0(zzcdy.API_LAYER_WIRE, zzajeVar3.zza());
                    zzbcbVarZzb = e.zzb().zzb();
                    if (zzbcbVarZzb != zzbcf.zze.zzb()) {
                        zzw(zzajiVar2, listS1, zzajf.FAILURE, zzcbe.PREPARE_ENVIRONMENT_FAILURE_REASON_SECURITY_EXCEPTION, null);
                        throw new SecurityException("Permission denied to call Android Device Policy app.");
                    }
                    if (zzbcbVarZzb == zzbcf.zzh.zzb()) {
                        zzw(zzajiVar2, listS1, zzajf.FAILURE, zzcbe.PREPARE_ENVIRONMENT_FAILURE_REASON_API_NOT_IMPLEMENTED, null);
                        throw new InternalException(new Exception("Unknown error"), zzajiVar2.zzb().zzg());
                    }
                    zzw(zzajiVar2, listS1, zzajf.FAILURE, zzcbe.PREPARE_ENVIRONMENT_FAILURE_REASON_INTERNAL_EXCEPTION, null);
                    throw new InternalException(new Exception("Unknown error"), zzajiVar2.zzb().zzg());
                }
            } catch (zzbcg e11) {
                e = e11;
                zzajiVar2 = zzajiVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            listS0 = (List) zzvpVar2.zzb;
            zzajeVar3 = zzvpVar2.zzf;
            zzajiVar2 = (zzaji) zzvpVar2.zza;
            try {
                kotlin.d.b(objZzb);
                zzajeVar4 = zzajeVar3;
                zzajiVar3 = zzajiVar2;
                try {
                    zzzrVar = (zzzr) objZzb;
                    if (zzzrVar.zzd() || zzzrVar.zza().zzb() != zzyz.PREPARED) {
                        zzw(zzajiVar3, listS0, zzajf.FAILURE, zzcbe.ANDROID_DEVICE_POLICY_UNEXPECTED_ENVIRONMENT_STATE_ERROR, null);
                        throw new InternalException(new Exception("Unknown error"), zzajiVar3.zzb().zzg());
                    }
                    zzl(this, zzajiVar3, listS0, zzajf.SUCCESS, null, null, 12, null);
                    return new g(zzd);
                } catch (zzbcg e12) {
                    e = e12;
                    zzajiVar2 = zzajiVar3;
                    zzajeVar3 = zzajeVar4;
                }
            } catch (zzbcg e13) {
                e = e13;
            }
        }
        listS1 = o.s0(zzcdy.API_LAYER_WIRE, zzajeVar3.zza());
        zzbcbVarZzb = e.zzb().zzb();
        if (zzbcbVarZzb != zzbcf.zze.zzb()) {
            zzw(zzajiVar2, listS1, zzajf.FAILURE, zzcbe.PREPARE_ENVIRONMENT_FAILURE_REASON_SECURITY_EXCEPTION, null);
            throw new SecurityException("Permission denied to call Android Device Policy app.");
        }
        if (zzbcbVarZzb == zzbcf.zzh.zzb()) {
            zzw(zzajiVar2, listS1, zzajf.FAILURE, zzcbe.PREPARE_ENVIRONMENT_FAILURE_REASON_API_NOT_IMPLEMENTED, null);
            throw new InternalException(new Exception("Unknown error"), zzajiVar2.zzb().zzg());
        }
        zzw(zzajiVar2, listS1, zzajf.FAILURE, zzcbe.PREPARE_ENVIRONMENT_FAILURE_REASON_INTERNAL_EXCEPTION, null);
        throw new InternalException(new Exception("Unknown error"), zzajiVar2.zzb().zzg());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public final Object zzo(zzyt zzytVar, l5.c cVar, zzaji zzajiVar, zzaje zzajeVar, c cVar2) throws Throwable {
        zzvq zzvqVar;
        Throwable androidDevicePolicyInstallOrUpdateUnrecoverableException;
        if (cVar2 instanceof zzvq) {
            zzvqVar = (zzvq) cVar2;
            int i9 = zzvqVar.zze;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                zzvqVar.zze = i9 - Integer.MIN_VALUE;
            } else {
                zzvqVar = new zzvq(this, cVar2);
            }
        } else {
            zzvqVar = new zzvq(this, cVar2);
        }
        Object objZzn = zzvqVar.zzc;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = zzvqVar.zze;
        if (i10 == 0) {
            kotlin.d.b(objZzn);
            j.g(cVar, "<this>");
            throw null;
        }
        if (i10 == 1) {
            zzaje zzajeVar2 = zzvqVar.zzf;
            zzaji zzajiVar2 = (zzaji) zzvqVar.zzb;
            androidx.view.e.y(zzvqVar.zza);
            kotlin.d.b(objZzn);
            PrepareEnvironmentResponse prepareEnvironmentResponse = (PrepareEnvironmentResponse) objZzn;
            zzajiVar2.zza();
            j.g(prepareEnvironmentResponse, "<this>");
            int i11 = prepareEnvironmentResponse.f5009a;
            if (i11 != 0 && i11 != 1 && i11 != 2) {
                zzl(this, zzajiVar2, o9.e.E(zzajeVar2.zza()), zzajf.FAILURE, zzww.zzb(prepareEnvironmentResponse), null, 8, null);
                Throwable th = new Throwable(androidx.view.e.f(i11, "GmsCore exception: "));
                switch (i11) {
                    case 4:
                    case 6:
                        androidDevicePolicyInstallOrUpdateUnrecoverableException = new AndroidDevicePolicyInstallOrUpdateUnrecoverableException(th);
                        break;
                    case 5:
                    case 7:
                        androidDevicePolicyInstallOrUpdateUnrecoverableException = new AndroidDevicePolicyInstallOrUpdateRecoverableException(th);
                        break;
                    case 8:
                    default:
                        throw new InternalException(new Exception(androidx.view.e.f(i11, "GmsCore exception: ")));
                    case 9:
                        androidDevicePolicyInstallOrUpdateUnrecoverableException = new AndroidDevicePolicyInstallConsentDeclinedException(th);
                        break;
                    case 10:
                        androidDevicePolicyInstallOrUpdateUnrecoverableException = new AndroidDevicePolicyInstallConsentDismissedException(th);
                        break;
                }
                throw androidDevicePolicyInstallOrUpdateUnrecoverableException;
            }
            zzvqVar.zza = null;
            zzvqVar.zzb = null;
            zzvqVar.zzf = null;
            zzvqVar.zze = 2;
            objZzn = zzn(zzajiVar2, null, zzajeVar2, zzvqVar);
            if (objZzn == obj) {
                return obj;
            }
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.d.b(objZzn);
        }
        return objZzn;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:48:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:54:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:55:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:58:0x0113  */
    /* JADX WARN: Code duplicated, block: B:59:0x0116  */
    /* JADX WARN: Code duplicated, block: B:62:0x012e  */
    /* JADX WARN: Code duplicated, block: B:64:0x0134  */
    /* JADX WARN: Code duplicated, block: B:66:0x013a  */
    /* JADX WARN: Code duplicated, block: B:68:0x0140  */
    /* JADX WARN: Code duplicated, block: B:8:0x0019  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [com.google.android.gms.internal.amapi.zzvl] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v15, types: [com.google.android.gms.internal.amapi.zzvl] */
    /* JADX WARN: Type inference failed for: r2v3, types: [sf.b] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [sf.b] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9, types: [sf.b] */
    public final Object zzp(zzyt zzytVar, PrepareEnvironmentRequest prepareEnvironmentRequest, zzaji zzajiVar, final zzaje zzajeVar, c cVar) throws InternalException, GooglePlayServicesAppNotUpdatedException {
        zzvr zzvrVar;
        ?? r13;
        Object obj;
        ?? r6;
        Exception e3;
        UnsupportedApiCallException e10;
        ApiException e11;
        zzcbe zzcbeVar;
        ConnectionResult connectionResult;
        int i9;
        zzaji zzajiVar2;
        PrepareEnvironmentException e12;
        final zzaji zzajiVar3 = zzajiVar;
        if (cVar instanceof zzvr) {
            zzvrVar = (zzvr) cVar;
            int i10 = zzvrVar.zzd;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                zzvrVar.zzd = i10 - Integer.MIN_VALUE;
            } else {
                zzvrVar = new zzvr(this, cVar);
            }
        } else {
            zzvrVar = new zzvr(this, cVar);
        }
        zzvr zzvrVar2 = zzvrVar;
        Object obj2 = zzvrVar2.zzb;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = zzvrVar2.zzd;
        if (i11 == 0) {
            kotlin.d.b(obj2);
            r13 = new b() { // from class: com.google.android.gms.internal.amapi.zzvl
                @Override // sf.b
                public final Object invoke(Object obj3) {
                    return zzvy.zzj(this.zza, zzajiVar3, zzajeVar, (zzcay) obj3);
                }
            };
            zzvt zzvtVar = new zzvt(zzytVar, this, zzajiVar3);
            try {
                zzl(this, zzajiVar, o9.e.E(zzcdy.API_LAYER_WIRE_GMS), zzajf.PENDING, null, null, 12, null);
                i iVarC = ((w4.f) this.zzh).c(prepareEnvironmentRequest, zzvtVar);
                zzvrVar2.zza = zzajiVar3;
                zzvrVar2.zze = r13;
                zzvrVar2.zzd = 1;
                Object objF = o9.e.f(iVarC, zzvrVar2);
                if (objF == coroutineSingletons) {
                    return coroutineSingletons;
                }
                obj = objF;
                r13 = r13;
            } catch (PrepareEnvironmentException e13) {
                e12 = e13;
                zzajiVar2 = zzajiVar3;
                zzl(this, zzajiVar2, o9.e.E(zzcdy.API_LAYER_WIRE_GMS), zzajf.FAILURE, zzww.zzb(e12.getZza()), null, 8, null);
                return e12.getZza();
            } catch (ApiException e14) {
                e11 = e14;
                r6 = r13;
                zzcdq zzcdqVarZza = zzcdp.zza(zzcay.zzc());
                if (zzvk.zzb(e11)) {
                    zzcbeVar = zzcbe.NOT_AUTHORISED_ERROR;
                } else if (zzvk.zza(e11)) {
                    zzcbeVar = zzcbe.GOOGLE_PLAY_SERVICES_UNSUPPORTED_API_CALL_EXCEPTION;
                } else if (e11.getStatus().d != null) {
                    zzcbeVar = zzcbe.GOOGLE_PLAY_SERVICES_CONNECTION_RESULT_FAILURE;
                } else {
                    zzcbeVar = zzcbe.GOOGLE_PLAY_SERVICES_API_EXCEPTION;
                }
                zzcdqVarZza.zzb(zzcbeVar);
                zzcdqVarZza.zzd(e11.getStatus().f5033a);
                connectionResult = e11.getStatus().d;
                if (connectionResult != null) {
                    i9 = connectionResult.f5013b;
                } else {
                    i9 = 0;
                }
                zzcdqVarZza.zzc(i9);
                r6.invoke(zzcdqVarZza.zza());
                zzb.zze("API exception", e11);
                if (!zzvk.zzb(e11)) {
                    throw new SecurityException("Permission denied to call Google Play Services app.");
                }
                if (zzvk.zza(e11)) {
                    throw new GooglePlayServicesAppNotUpdatedException(e11);
                }
                throw new InternalException(e11);
            } catch (UnsupportedApiCallException e15) {
                e10 = e15;
                r6 = r13;
                zzcdq zzcdqVarZza2 = zzcdp.zza(zzcay.zzc());
                zzcdqVarZza2.zzb(zzcbe.GOOGLE_PLAY_SERVICES_UNSUPPORTED_API_CALL_EXCEPTION);
                r6.invoke(zzcdqVarZza2.zza());
                zzb.zze("Unsupported API call exception", e10);
                throw new GooglePlayServicesAppNotUpdatedException(e10);
            } catch (Exception e16) {
                e3 = e16;
                r6 = r13;
                zzcdq zzcdqVarZza3 = zzcdp.zza(zzcay.zzc());
                zzcdqVarZza3.zzb(zzcbe.GMSCORE_CLIENT_UNKNOWN_EXCEPTION);
                r6.invoke(zzcdqVarZza3.zza());
                zzb.zze("Exception", e3);
                throw new InternalException(e3);
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r6 = zzvrVar2.zze;
            zzaji zzajiVar4 = (zzaji) zzvrVar2.zza;
            try {
                kotlin.d.b(obj2);
                obj = obj2;
                r13 = r6;
                zzajiVar3 = zzajiVar4;
            } catch (PrepareEnvironmentException e17) {
                e12 = e17;
                zzajiVar2 = zzajiVar4;
                zzl(this, zzajiVar2, o9.e.E(zzcdy.API_LAYER_WIRE_GMS), zzajf.FAILURE, zzww.zzb(e12.getZza()), null, 8, null);
                return e12.getZza();
            } catch (ApiException e18) {
                e11 = e18;
                zzcdq zzcdqVarZza4 = zzcdp.zza(zzcay.zzc());
                if (zzvk.zzb(e11)) {
                    zzcbeVar = zzcbe.NOT_AUTHORISED_ERROR;
                } else if (zzvk.zza(e11)) {
                    zzcbeVar = zzcbe.GOOGLE_PLAY_SERVICES_UNSUPPORTED_API_CALL_EXCEPTION;
                } else if (e11.getStatus().d != null) {
                    zzcbeVar = zzcbe.GOOGLE_PLAY_SERVICES_CONNECTION_RESULT_FAILURE;
                } else {
                    zzcbeVar = zzcbe.GOOGLE_PLAY_SERVICES_API_EXCEPTION;
                }
                zzcdqVarZza4.zzb(zzcbeVar);
                zzcdqVarZza4.zzd(e11.getStatus().f5033a);
                connectionResult = e11.getStatus().d;
                if (connectionResult != null) {
                    i9 = connectionResult.f5013b;
                } else {
                    i9 = 0;
                }
                zzcdqVarZza4.zzc(i9);
                r6.invoke(zzcdqVarZza4.zza());
                zzb.zze("API exception", e11);
                if (!zzvk.zzb(e11)) {
                    throw new SecurityException("Permission denied to call Google Play Services app.");
                }
                if (zzvk.zza(e11)) {
                    throw new GooglePlayServicesAppNotUpdatedException(e11);
                }
                throw new InternalException(e11);
            } catch (UnsupportedApiCallException e19) {
                e10 = e19;
                zzcdq zzcdqVarZza5 = zzcdp.zza(zzcay.zzc());
                zzcdqVarZza5.zzb(zzcbe.GOOGLE_PLAY_SERVICES_UNSUPPORTED_API_CALL_EXCEPTION);
                r6.invoke(zzcdqVarZza5.zza());
                zzb.zze("Unsupported API call exception", e10);
                throw new GooglePlayServicesAppNotUpdatedException(e10);
            } catch (Exception e20) {
                e3 = e20;
                zzcdq zzcdqVarZza6 = zzcdp.zza(zzcay.zzc());
                zzcdqVarZza6.zzb(zzcbe.GMSCORE_CLIENT_UNKNOWN_EXCEPTION);
                r6.invoke(zzcdqVarZza6.zza());
                zzb.zze("Exception", e3);
                throw new InternalException(e3);
            }
        }
        zzl(this, zzajiVar3, o9.e.E(zzcdy.API_LAYER_WIRE_GMS), zzajf.SUCCESS, null, null, 12, null);
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:32:0x00b9 A[Catch: AndroidDevicePolicyAppNotUpdatedException -> 0x00ff, TryCatch #1 {AndroidDevicePolicyAppNotUpdatedException -> 0x00ff, blocks: (B:12:0x0029, B:23:0x008d, B:29:0x00b0, B:30:0x00b5, B:31:0x00b6, B:33:0x00bb, B:39:0x00d4, B:40:0x00d9, B:41:0x00da, B:43:0x00df, B:42:0x00dd, B:32:0x00b9), top: B:52:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00dd A[Catch: AndroidDevicePolicyAppNotUpdatedException -> 0x00ff, TryCatch #1 {AndroidDevicePolicyAppNotUpdatedException -> 0x00ff, blocks: (B:12:0x0029, B:23:0x008d, B:29:0x00b0, B:30:0x00b5, B:31:0x00b6, B:33:0x00bb, B:39:0x00d4, B:40:0x00d9, B:41:0x00da, B:43:0x00df, B:42:0x00dd, B:32:0x00b9), top: B:52:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzq(l5.b bVar, zzaje zzajeVar, c cVar) throws InternalException {
        zzvv zzvvVar;
        zzaji zzajiVar;
        int iOrdinal;
        Environment$AndroidDevicePolicyEnvironment$State environment$AndroidDevicePolicyEnvironment$State;
        int iOrdinal2;
        Environment$AndroidDevicePolicyEnvironment$Version environment$AndroidDevicePolicyEnvironment$Version;
        if (cVar instanceof zzvv) {
            zzvvVar = (zzvv) cVar;
            int i9 = zzvvVar.zzd;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                zzvvVar.zzd = i9 - Integer.MIN_VALUE;
            } else {
                zzvvVar = new zzvv(this, cVar);
            }
        } else {
            zzvvVar = new zzvv(this, cVar);
        }
        Object obj = zzvvVar.zzb;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = zzvvVar.zzd;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            zzajiVar = (zzaji) zzvvVar.zza;
            zzajeVar = zzvvVar.zze;
            try {
                kotlin.d.b(obj);
                zzzb zzzbVar = (zzzb) obj;
                j.g(zzzbVar, "<this>");
                d dVarA = f.a();
                zzyz zzyzVarZzb = zzzbVar.zzb();
                j.f(zzyzVarZzb, "getState(...)");
                iOrdinal = zzyzVarZzb.ordinal();
                if (iOrdinal != 0 || iOrdinal == 1) {
                    environment$AndroidDevicePolicyEnvironment$State = Environment$AndroidDevicePolicyEnvironment$State.INSTALLED;
                } else if (iOrdinal == 2) {
                    environment$AndroidDevicePolicyEnvironment$State = Environment$AndroidDevicePolicyEnvironment$State.READY;
                } else {
                    if (iOrdinal != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    environment$AndroidDevicePolicyEnvironment$State = Environment$AndroidDevicePolicyEnvironment$State.INSTALLED;
                }
                dVarA.C(environment$AndroidDevicePolicyEnvironment$State);
                zzza zzzaVarZzc = zzzbVar.zzc();
                j.f(zzzaVarZzc, "getVersion(...)");
                iOrdinal2 = zzzaVarZzc.ordinal();
                if (iOrdinal2 != 0 || iOrdinal2 == 1) {
                    environment$AndroidDevicePolicyEnvironment$Version = Environment$AndroidDevicePolicyEnvironment$Version.NOT_UP_TO_DATE;
                } else if (iOrdinal2 == 2) {
                    environment$AndroidDevicePolicyEnvironment$Version = Environment$AndroidDevicePolicyEnvironment$Version.UP_TO_DATE;
                } else {
                    if (iOrdinal2 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    environment$AndroidDevicePolicyEnvironment$Version = Environment$AndroidDevicePolicyEnvironment$Version.NOT_UP_TO_DATE;
                }
                dVarA.D(environment$AndroidDevicePolicyEnvironment$Version);
                e eVar = new e(dVarA.g());
                zzu(zzajiVar, o9.e.E(zzajeVar.zza()), zzajf.SUCCESS, zzbyi.GET_ENVIRONMENT_FAILURE_REASON_UNSPECIFIED);
                return eVar;
            } catch (AndroidDevicePolicyAppNotUpdatedException unused) {
                zzu(zzajiVar, o9.e.E(zzajeVar.zza()), zzajf.SUCCESS, zzbyi.GET_ENVIRONMENT_FAILURE_REASON_UNSPECIFIED);
                d dVarA2 = f.a();
                dVarA2.C(Environment$AndroidDevicePolicyEnvironment$State.INSTALLED);
                dVarA2.D(Environment$AndroidDevicePolicyEnvironment$Version.NOT_UP_TO_DATE);
                return new e(dVarA2.g());
            }
        }
        kotlin.d.b(obj);
        zzaji zzajiVarZza = this.zzi.zza(zzava.GET_ENVIRONMENT);
        zzajiVarZza.zza();
        List listE = o9.e.E(zzajeVar.zza());
        zzajf zzajfVar = zzajf.PENDING;
        zzbyi zzbyiVar = zzbyi.GET_ENVIRONMENT_FAILURE_REASON_UNSPECIFIED;
        zzu(zzajiVarZza, listE, zzajfVar, zzbyiVar);
        if (!zzaja.zza(this.zze)) {
            zzu(zzajiVarZza, o9.e.E(zzajeVar.zza()), zzajf.SUCCESS, zzbyiVar);
            d dVarA3 = f.a();
            dVarA3.C(Environment$AndroidDevicePolicyEnvironment$State.NOT_INSTALLED);
            return new e(dVarA3.g());
        }
        try {
            zzvvVar.zze = zzajeVar;
            zzvvVar.zza = zzajiVarZza;
            zzvvVar.zzd = 1;
            Object objZzm = zzm(zzajiVarZza, bVar, zzajeVar, zzvvVar);
            if (objZzm == obj2) {
                return obj2;
            }
            obj = objZzm;
            zzajiVar = zzajiVarZza;
            zzzb zzzbVar2 = (zzzb) obj;
            j.g(zzzbVar2, "<this>");
            d dVarA4 = f.a();
            zzyz zzyzVarZzb2 = zzzbVar2.zzb();
            j.f(zzyzVarZzb2, "getState(...)");
            iOrdinal = zzyzVarZzb2.ordinal();
            if (iOrdinal != 0) {
                environment$AndroidDevicePolicyEnvironment$State = Environment$AndroidDevicePolicyEnvironment$State.INSTALLED;
            } else {
                environment$AndroidDevicePolicyEnvironment$State = Environment$AndroidDevicePolicyEnvironment$State.INSTALLED;
            }
            dVarA4.C(environment$AndroidDevicePolicyEnvironment$State);
            zzza zzzaVarZzc2 = zzzbVar2.zzc();
            j.f(zzzaVarZzc2, "getVersion(...)");
            iOrdinal2 = zzzaVarZzc2.ordinal();
            if (iOrdinal2 != 0) {
                environment$AndroidDevicePolicyEnvironment$Version = Environment$AndroidDevicePolicyEnvironment$Version.NOT_UP_TO_DATE;
            } else {
                environment$AndroidDevicePolicyEnvironment$Version = Environment$AndroidDevicePolicyEnvironment$Version.NOT_UP_TO_DATE;
            }
            dVarA4.D(environment$AndroidDevicePolicyEnvironment$Version);
            e eVar2 = new e(dVarA4.g());
            zzu(zzajiVar, o9.e.E(zzajeVar.zza()), zzajf.SUCCESS, zzbyi.GET_ENVIRONMENT_FAILURE_REASON_UNSPECIFIED);
            return eVar2;
        } catch (AndroidDevicePolicyAppNotUpdatedException unused2) {
            zzajiVar = zzajiVarZza;
            zzu(zzajiVar, o9.e.E(zzajeVar.zza()), zzajf.SUCCESS, zzbyi.GET_ENVIRONMENT_FAILURE_REASON_UNSPECIFIED);
            d dVarA5 = f.a();
            dVarA5.C(Environment$AndroidDevicePolicyEnvironment$State.INSTALLED);
            dVarA5.D(Environment$AndroidDevicePolicyEnvironment$Version.NOT_UP_TO_DATE);
            return new e(dVarA5.g());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzr(l5.c cVar, ComponentName componentName, zzaje zzajeVar, c cVar2) {
        zzvw zzvwVar;
        if (cVar2 instanceof zzvw) {
            zzvwVar = (zzvw) cVar2;
            int i9 = zzvwVar.zzd;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                zzvwVar.zzd = i9 - Integer.MIN_VALUE;
            } else {
                zzvwVar = new zzvw(this, cVar2);
            }
        } else {
            zzvwVar = new zzvw(this, cVar2);
        }
        Object obj = zzvwVar.zzb;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = zzvwVar.zzd;
        if (i10 == 0) {
            kotlin.d.b(obj);
            this.zzi.zza(zzava.PREPARE_ENVIRONMENT).zza();
            o9.e.E(zzajeVar.zza());
            zzajf zzajfVar = zzajf.PENDING;
            throw null;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        zzazj zzazjVar = (zzazj) zzvwVar.zza;
        kotlin.d.b(obj);
        if (zzazjVar != null) {
            zzazjVar.zzd();
        }
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final y zzs() {
        return a0.a(this.zzg);
    }

    private static final void zzt(zzvy zzvyVar, zzaji zzajiVar, zzaje zzajeVar, zzcbe zzcbeVar) {
        zzw(zzajiVar, o9.e.E(zzajeVar.zza()), zzajf.FAILURE, zzcbeVar, null);
    }

    private static final void zzu(zzaji zzajiVar, Iterable iterable, zzajf zzajfVar, zzbyi value) {
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            zzcdy value2 = (zzcdy) it.next();
            zzbwl zzbwlVarZza = zzbwk.zza(zzbxb.zzc());
            zzbwlVarZza.zzn(zzcei.GET_ENVIRONMENT_EVENT);
            zzbye builder = zzbyn.zzc();
            j.g(builder, "builder");
            j.g(value2, "value");
            builder.zza(value2);
            zzajf zzajfVar2 = zzajf.PENDING;
            int iOrdinal = zzajfVar.ordinal();
            if (iOrdinal == 0) {
                zzbyj builder2 = zzbyk.zzc();
                j.g(builder2, "builder");
                zzarm zzarmVarZzA = builder2.zzA();
                j.f(zzarmVarZzA, "build(...)");
                builder.zzc((zzbyk) zzarmVarZzA);
            } else if (iOrdinal == 1) {
                zzbyl builder3 = zzbym.zzc();
                j.g(builder3, "builder");
                zzarm zzarmVarZzA2 = builder3.zzA();
                j.f(zzarmVarZzA2, "build(...)");
                builder.zzd((zzbym) zzarmVarZzA2);
            } else {
                if (iOrdinal != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                zzbyf builder4 = zzbyg.zzc();
                j.g(builder4, "builder");
                j.g(value, "value");
                builder4.zza(value);
                zzarm zzarmVarZzA3 = builder4.zzA();
                j.f(zzarmVarZzA3, "build(...)");
                builder.zzb((zzbyg) zzarmVarZzA3);
            }
            zzarm zzarmVarZzA4 = builder.zzA();
            j.f(zzarmVarZzA4, "build(...)");
            zzbwlVarZza.zzp((zzbyn) zzarmVarZzA4);
            zzajiVar.zzc(zzbwlVarZza.zza());
        }
    }

    private static final void zzv(zzaji zzajiVar, Iterable iterable, zzajf zzajfVar, zzcay zzcayVar, List list) {
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            zzcdy zzcdyVar = (zzcdy) it.next();
            zzbwl zzbwlVarZza = zzbwk.zza(zzbxb.zzc());
            zzbwlVarZza.zzn(zzcei.PREPARE_ENVIRONMENT_EVENT);
            zzcdo zzcdoVarZza = zzcdn.zza(zzcbh.zzd());
            zzcdoVarZza.zzd(zzcdyVar);
            zzajf zzajfVar2 = zzajf.PENDING;
            int iOrdinal = zzajfVar.ordinal();
            if (iOrdinal == 0) {
                zzcdoVarZza.zzf(zzcdr.zza(zzcba.zzc()).zza());
            } else if (iOrdinal == 1) {
                zzcdoVarZza.zzg(zzcdt.zza(zzcbg.zzc()).zza());
            } else {
                if (iOrdinal != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                zzcdoVarZza.zze(zzcayVar);
            }
            if (list != null) {
                zzaui zzauiVarZza = zzcdoVarZza.zza();
                List list2 = list;
                ArrayList arrayList = new ArrayList(p.u0(list2));
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList.add(zzkv.zzb((g5.a) it2.next()));
                }
                zzcdoVarZza.zzc(zzauiVarZza, arrayList);
            }
            zzbwlVarZza.zzt(zzcdoVarZza.zzb());
            zzajiVar.zzc(zzbwlVarZza.zza());
        }
    }

    private static final void zzw(zzaji zzajiVar, Iterable iterable, zzajf zzajfVar, zzcbe zzcbeVar, List list) {
        zzcdq zzcdqVarZza = zzcdp.zza(zzcay.zzc());
        zzcdqVarZza.zzb(zzcbeVar);
        zzv(zzajiVar, iterable, zzajfVar, zzcdqVarZza.zza(), null);
    }

    public final Object getEnvironment(l5.b bVar, c<? super l5.a> cVar) {
        return zzq(bVar, zzaje.KOTLIN_SUSPEND, cVar);
    }

    public final d0 getEnvironmentAsync(l5.b request) {
        j.g(request, "request");
        throw null;
    }

    public final Object prepareEnvironment(l5.c cVar, ComponentName componentName, c<? super l5.d> cVar2) {
        return zzr(cVar, componentName, zzaje.KOTLIN_SUSPEND, cVar2);
    }

    public final d0 prepareEnvironmentAsync(l5.c request, ComponentName componentName) {
        j.g(request, "request");
        throw null;
    }
}
