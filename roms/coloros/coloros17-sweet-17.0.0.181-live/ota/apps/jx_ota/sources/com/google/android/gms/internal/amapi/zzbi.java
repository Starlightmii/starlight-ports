package com.google.android.gms.internal.amapi;

import ag.e;
import android.accounts.AccountManager;
import android.app.admin.DevicePolicyManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.lifecycle.x;
import androidx.view.result.f;
import c5.a;
import c5.b;
import c5.c;
import c5.h;
import c5.l;
import com.google.android.managementapi.accountsetup.AccountSetupAttemptAlreadyInProgressException;
import com.google.android.managementapi.accountsetup.AccountSetupInvalidAdminComponentException;
import com.google.android.managementapi.accountsetup.AccountSetupInvalidEnrollmentTokenException;
import com.google.android.managementapi.accountsetup.AccountSetupInvalidNotificationReceiverComponentException;
import com.google.android.managementapi.accountsetup.AccountSetupUnknownException;
import com.google.android.managementapi.common.exceptions.AmapiSdkException;
import com.google.android.managementapi.environment.exception.EnvironmentNotReadyException;
import com.google.common.util.concurrent.d0;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.EmptyList;
import kotlin.collections.p;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.j;
import kotlin.n;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.g0;
import kotlinx.coroutines.u;
import kotlinx.coroutines.y;
import r.d;

/* JADX INFO: loaded from: classes.dex */
public final class zzbi {
    private static final zzajh zza = zzajg.zza("AndroidDeviceManagementApiAccountSetupClient");
    private final Context zzb;
    private final f zzc;
    private final zzbp zzd;
    private final DevicePolicyManager zze;
    private final u zzf;
    private final u zzg;
    private final zzde zzh;
    private final zzat zzi;
    private final x zzj;
    private a zzk;
    private final zzajm zzl;

    public zzbi(Context context, f registry) {
        j.g(context, "context");
        j.g(registry, "registry");
        AccountManager accountManager = AccountManager.get(context);
        j.f(accountManager, "get(...)");
        zzbp zzbpVar = new zzbp(accountManager);
        DevicePolicyManager devicePolicyManager = (DevicePolicyManager) d.b(context, DevicePolicyManager.class);
        if (devicePolicyManager == null) {
            throw new IllegalStateException("DevicePolicyManager is null");
        }
        int i9 = zzajd.zza;
        zzavn clientAccountSetupChannel = zzajd.zza(context, new ComponentName("com.google.android.apps.work.clouddpc", "com.google.android.apps.work.clouddpc.vanilla.accountsetup.services.AccountSetupEndpointService"), null);
        e dispatcher = g0.f11138a;
        ag.d backgroundDispatcher = ag.d.c;
        zzajm zzajmVar = new zzajm(context, null, 2, null);
        j.g(clientAccountSetupChannel, "clientAccountSetupChannel");
        j.g(dispatcher, "dispatcher");
        j.g(backgroundDispatcher, "backgroundDispatcher");
        this.zzb = context;
        this.zzc = registry;
        this.zzd = zzbpVar;
        this.zze = devicePolicyManager;
        this.zzf = dispatcher;
        this.zzg = backgroundDispatcher;
        this.zzl = zzajmVar;
        this.zzh = new zzde(clientAccountSetupChannel, null, 2, null);
        zzat zzatVar = new zzat(registry, new zzbb(this));
        this.zzi = zzatVar;
        this.zzj = zzatVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzj(c cVar, zzcdy zzcdyVar, kotlin.coroutines.c cVar2) throws AccountSetupUnknownException {
        zzaz zzazVar;
        if (cVar2 instanceof zzaz) {
            zzazVar = (zzaz) cVar2;
            int i9 = zzazVar.zzd;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                zzazVar.zzd = i9 - Integer.MIN_VALUE;
            } else {
                zzazVar = new zzaz(this, cVar2);
            }
        } else {
            zzazVar = new zzaz(this, cVar2);
        }
        Object obj = zzazVar.zzb;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = zzazVar.zzd;
        if (i10 == 0) {
            kotlin.d.b(obj);
            throw null;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        a aVar = (a) zzazVar.zza;
        try {
            kotlin.d.b(obj);
            h hVar = (h) aVar;
            String str = hVar.f2737a;
            ComponentName componentName = hVar.f2738b;
            ComponentName componentName2 = hVar.c;
            c5.e eVar = new c5.e(new l(), 3);
            if (str != null) {
                return new h(str, componentName, componentName2, eVar);
            }
            StringBuilder sb2 = new StringBuilder();
            if (str == null) {
                sb2.append(" name");
            }
            throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
        } catch (Exception e3) {
            throw new AccountSetupUnknownException("Error launching authentication activity.", e3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzk(Bundle bundle, a aVar, zzaji zzajiVar, kotlin.coroutines.c cVar) {
        zzba zzbaVar;
        if (cVar instanceof zzba) {
            zzbaVar = (zzba) cVar;
            int i9 = zzbaVar.zze;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                zzbaVar.zze = i9 - Integer.MIN_VALUE;
            } else {
                zzbaVar = new zzba(this, cVar);
            }
        } else {
            zzbaVar = new zzba(this, cVar);
        }
        Object objZzb = zzbaVar.zzc;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = zzbaVar.zze;
        if (i10 == 0) {
            kotlin.d.b(objZzb);
            zzbp zzbpVar = this.zzd;
            zzbaVar.zza = aVar;
            zzbaVar.zzb = zzajiVar;
            zzbaVar.zze = 1;
            objZzb = zzbpVar.zzb(bundle, zzbaVar);
            if (objZzb == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            zzajiVar = (zzaji) zzbaVar.zzb;
            aVar = (a) zzbaVar.zza;
            kotlin.d.b(objZzb);
        }
        this.zzk = aVar;
        zzcdg zzcdgVarZza = zzcdf.zza(zzbzk.zzc());
        zzcdk zzcdkVarZza = zzcdj.zza(zzbzf.zzc());
        zzcdkVarZza.zzb(zzbze.LAUNCH_AUTHENTICATION_ACTIVITY);
        zzcdgVarZza.zze(zzcdkVarZza.zza());
        zzcdgVarZza.zzb(zzcdy.API_LAYER_WIRE);
        zzr(zzajiVar, zzcdgVarZza.zza(), null);
        this.zzi.zza((Intent) objZzb);
        return n.f10928a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzl(zzfp zzfpVar, zzaji zzajiVar, kotlin.coroutines.c cVar) throws AmapiSdkException {
        zzbf zzbfVar;
        if (cVar instanceof zzbf) {
            zzbfVar = (zzbf) cVar;
            int i9 = zzbfVar.zzd;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                zzbfVar.zzd = i9 - Integer.MIN_VALUE;
            } else {
                zzbfVar = new zzbf(this, cVar);
            }
        } else {
            zzbfVar = new zzbf(this, cVar);
        }
        Object objZzh = zzbfVar.zzb;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = zzbfVar.zzd;
        try {
            if (i10 == 0) {
                kotlin.d.b(objZzh);
                zzbwd zzbwdVarZza = zzbwc.zza(zzbwx.zzc());
                zzbwh zzbwhVarZza = zzbwg.zza(zzbwu.zzc());
                zzbwhVarZza.zzb(zzbwt.SEND_START_ACCOUTNT_SETUP_REQUEST);
                zzbwdVarZza.zzd(zzbwhVarZza.zza());
                zzbwdVarZza.zzb(zzcdy.API_LAYER_WIRE);
                zzq(zzajiVar, zzbwdVarZza.zza(), null);
                zzde zzdeVar = this.zzh;
                zzbfVar.zza = zzajiVar;
                zzbfVar.zzd = 1;
                objZzh = zzdeVar.zzh(zzfpVar, new zzazu(), zzbfVar);
                if (objZzh == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                zzajiVar = (zzaji) zzbfVar.zza;
                kotlin.d.b(objZzh);
            }
            return objZzh;
        } catch (zzbcg e3) {
            zza.zze("Error starting account setup.", e3);
            throw zzt(e3, zzajiVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzm(c5.d dVar, zzcdy zzcdyVar, kotlin.coroutines.c cVar) throws AccountSetupUnknownException, EnvironmentNotReadyException {
        zzbh zzbhVar;
        if (cVar instanceof zzbh) {
            zzbhVar = (zzbh) cVar;
            int i9 = zzbhVar.zze;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                zzbhVar.zze = i9 - Integer.MIN_VALUE;
            } else {
                zzbhVar = new zzbh(this, cVar);
            }
        } else {
            zzbhVar = new zzbh(this, cVar);
        }
        Object obj = zzbhVar.zzc;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = zzbhVar.zze;
        if (i10 == 0) {
            kotlin.d.b(obj);
            zzaji zzajiVarZza = this.zzl.zza(zzava.START_ACCOUNT_SETUP);
            zzbwd zzbwdVarZza = zzbwc.zza(zzbwx.zzc());
            zzbwh zzbwhVarZza = zzbwg.zza(zzbwu.zzc());
            zzbwhVarZza.zzb(zzbwt.START_ACCOUNT_SETUP_TRIGGER);
            zzbwdVarZza.zzd(zzbwhVarZza.zza());
            zzbwdVarZza.zzb(zzcdyVar);
            zzq(zzajiVarZza, zzbwdVarZza.zza(), null);
            throw null;
        }
        if (i10 != 1) {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            zzaji zzajiVar = (zzaji) zzbhVar.zza;
            kotlin.d.b(obj);
            zzfr zzfrVar = (zzfr) obj;
            int i11 = zzbj.zza;
            String strZzl = zzfrVar.zza().zzl();
            j.f(strZzl, "getName(...)");
            zzbj.zzb(strZzl, zzajiVar.zzb());
            zzef zzefVarZza = zzfrVar.zza();
            j.f(zzefVarZza, "getAccountSetupAttempt(...)");
            return zzca.zza(zzefVarZza);
        }
        ComponentName componentName = zzbhVar.zzg;
        zzaji zzajiVar2 = (zzaji) zzbhVar.zzb;
        androidx.view.e.y(zzbhVar.zza);
        try {
            kotlin.d.b(obj);
            if (((zzfh) obj).zzc() != 4) {
                zzs(zzajiVar2, zzbwp.ENVIRONMENT_NOT_READY, zzcdy.API_LAYER_WIRE, null);
                throw new EnvironmentNotReadyException("[AccountSetup] Environment is not prepared.", null, 2, null);
            }
            zzo(componentName);
            zzfo builder = zzfp.zza();
            j.g(builder, "builder");
            throw null;
        } catch (zzbcg e3) {
            zza.zze("[AccountSetup] Error getting environment", e3);
            zzs(zzajiVar2, zzbwp.UNKNOWN_EXCEPTION, zzcdy.API_LAYER_WIRE, zzajl.zzb(e3));
            throw new AccountSetupUnknownException("[AccountSetup] Error getting environment", e3);
        }
    }

    private final y zzn() {
        return a0.a(this.zzf);
    }

    private final void zzo(ComponentName componentName) throws AccountSetupUnknownException {
        try {
            DevicePolicyManager devicePolicyManager = this.zze;
            List<String> delegatedScopes = devicePolicyManager.getDelegatedScopes(componentName, "com.google.android.apps.work.clouddpc");
            j.f(delegatedScopes, "getDelegatedScopes(...)");
            Set setN0 = kotlin.collections.n.N0(delegatedScopes);
            zzajh zzajhVar = zza;
            zzajhVar.zzb("Current delegated scopes for Android Device Policy: " + setN0);
            if (setN0.contains("delegation-app-restrictions")) {
                zzajhVar.zzb("DELEGATION_APP_RESTRICTIONS is already present in the delegated scopes for Android Device Policy.");
                return;
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet(kotlin.collections.x.o0(setN0.size() + 1));
            linkedHashSet.addAll(setN0);
            linkedHashSet.add("delegation-app-restrictions");
            zzajhVar.zzb("About to set updated delegated scopes for Android Device Policy: " + linkedHashSet);
            devicePolicyManager.setDelegatedScopes(componentName, "com.google.android.apps.work.clouddpc", kotlin.collections.n.K0(linkedHashSet));
        } catch (SecurityException e3) {
            throw new AccountSetupUnknownException("Failed to delegate app restriction management.", e3);
        }
    }

    private final void zzp(ComponentName componentName, zzaji zzajiVar) throws AccountSetupInvalidAdminComponentException {
        if (componentName == null) {
            zzs(zzajiVar, zzbwp.INVALID_ADMIN_COMPONENT_EXCEPTION, zzcdy.API_LAYER_PUBLIC_KOTLIN_SUSPEND, null);
            throw new AccountSetupInvalidAdminComponentException("adminComponentName is not set in the request.", null, 2, null);
        }
        if (!j.b(this.zzb.getPackageName(), componentName.getPackageName())) {
            zzs(zzajiVar, zzbwp.INVALID_ADMIN_COMPONENT_EXCEPTION, zzcdy.API_LAYER_PUBLIC_KOTLIN_SUSPEND, null);
            throw new AccountSetupInvalidAdminComponentException("adminComponentName must belong to the same package as the calling app.", null, 2, null);
        }
        List<ComponentName> activeAdmins = this.zze.getActiveAdmins();
        if (activeAdmins == null) {
            activeAdmins = EmptyList.INSTANCE;
        }
        if (activeAdmins.contains(componentName)) {
            zza.zzb("Verified adminComponentName");
        } else {
            zzs(zzajiVar, zzbwp.INVALID_ADMIN_COMPONENT_EXCEPTION, zzcdy.API_LAYER_PUBLIC_KOTLIN_SUSPEND, null);
            throw new AccountSetupInvalidAdminComponentException("adminComponentName must be an active admin.", null, 2, null);
        }
    }

    private static final void zzq(zzaji zzajiVar, zzbwx zzbwxVar, zzbyw zzbywVar) {
        zzbwl zzbwlVarZza = zzbwk.zza(zzbxb.zzc());
        zzbwlVarZza.zzn(zzcei.ACCOUNT_SETUP_EVENT);
        zzbwlVarZza.zzb(zzbwxVar);
        if (zzbywVar != null) {
            zzbwlVarZza.zzq(zzbywVar);
        }
        zzajiVar.zzc(zzbwlVarZza.zza());
    }

    private static final void zzr(zzaji zzajiVar, zzbzk zzbzkVar, zzbyw zzbywVar) {
        zzbwl zzbwlVarZza = zzbwk.zza(zzbxb.zzc());
        zzbwlVarZza.zzn(zzcei.ACCOUNT_SETUP_EVENT);
        zzbwlVarZza.zzr(zzbzkVar);
        zzajiVar.zzc(zzbwlVarZza.zza());
    }

    private static final void zzs(zzaji zzajiVar, zzbwp zzbwpVar, zzcdy zzcdyVar, zzbyw zzbywVar) {
        zzbwd zzbwdVarZza = zzbwc.zza(zzbwx.zzc());
        zzbwf zzbwfVarZza = zzbwe.zza(zzbwq.zzc());
        zzbwfVarZza.zzb(zzbwpVar);
        zzbwdVarZza.zzc(zzbwfVarZza.zza());
        zzbwdVarZza.zzb(zzcdyVar);
        zzq(zzajiVar, zzbwdVarZza.zza(), zzbywVar);
    }

    private static final AmapiSdkException zzt(zzbcg zzbcgVar, zzaji zzajiVar) {
        zzazu zzazuVarZza = zzbcgVar.zza();
        String message = zzbcgVar.getMessage();
        if (message == null) {
            message = "";
        }
        zzbcb zzbcbVarZzb = zzbcgVar.zzb().zzb();
        if (zzbcbVarZzb != null) {
            int iOrdinal = zzbcbVarZzb.ordinal();
            if (iOrdinal == 3) {
                if (zzazuVarZza == null || !zzazuVarZza.zzg(zzku.zzc())) {
                    return new AccountSetupUnknownException(message, zzbcgVar);
                }
                zzs(zzajiVar, zzbwp.INVALID_ENROLLMENT_TOKEN_EXCEPTION, zzcdy.API_LAYER_WIRE, zzajl.zzb(zzbcgVar));
                return new AccountSetupInvalidEnrollmentTokenException(message, zzbcgVar);
            }
            if (iOrdinal == 9) {
                if (zzazuVarZza == null) {
                    zzazuVarZza = null;
                } else if (zzazuVarZza.zzg(zzku.zzb())) {
                    return new AccountSetupInvalidAdminComponentException(message, zzbcgVar);
                }
                if (zzazuVarZza == null || !zzazuVarZza.zzg(zzku.zzd())) {
                    return (zzazuVarZza == null || !zzazuVarZza.zzg(zzku.zza())) ? new AccountSetupUnknownException(message, zzbcgVar) : new AccountSetupAttemptAlreadyInProgressException(message, zzbcgVar);
                }
                return new AccountSetupInvalidNotificationReceiverComponentException(message, zzbcgVar);
            }
        }
        return new AccountSetupUnknownException(message, zzbcgVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object cancelAccountSetupAttempt(b bVar, kotlin.coroutines.c<? super a> cVar) throws AmapiSdkException {
        zzaw zzawVar;
        if (cVar instanceof zzaw) {
            zzawVar = (zzaw) cVar;
            int i9 = zzawVar.zzd;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                zzawVar.zzd = i9 - Integer.MIN_VALUE;
            } else {
                zzawVar = new zzaw(this, cVar);
            }
        } else {
            zzawVar = new zzaw(this, cVar);
        }
        Object obj = zzawVar.zzb;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = zzawVar.zzd;
        if (i10 == 0) {
            kotlin.d.b(obj);
            throw null;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        zzaji zzajiVar = (zzaji) zzawVar.zza;
        try {
            kotlin.d.b(obj);
            zzef zzefVarZza = ((zzen) obj).zza();
            j.f(zzefVarZza, "getAccountSetupAttempt(...)");
            return zzca.zza(zzefVarZza);
        } catch (zzbcg e3) {
            zza.zze("Error canceling account setup attempt.", e3);
            throw zzt(e3, zzajiVar);
        }
    }

    public final d0 cancelAccountSetupAttemptFuture(b cancelAccountSetupAttemptRequest) {
        j.g(cancelAccountSetupAttemptRequest, "cancelAccountSetupAttemptRequest");
        throw null;
    }

    public final x getLifecycleObserver() {
        return this.zzj;
    }

    public final Object launchAuthenticationActivity(c cVar, kotlin.coroutines.c<? super a> cVar2) {
        return zzj(cVar, zzcdy.API_LAYER_PUBLIC_KOTLIN_SUSPEND, cVar2);
    }

    public final d0 launchAuthenticationActivityFuture(c launchAuthenticationActivityRequest) {
        j.g(launchAuthenticationActivityRequest, "launchAuthenticationActivityRequest");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object listAccountSetupAttempts(kotlin.coroutines.c<? super List<? extends a>> cVar) {
        zzbc zzbcVar;
        zzbcg e3;
        zzaji zzajiVar;
        if (cVar instanceof zzbc) {
            zzbcVar = (zzbc) cVar;
            int i9 = zzbcVar.zzd;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                zzbcVar.zzd = i9 - Integer.MIN_VALUE;
            } else {
                zzbcVar = new zzbc(this, cVar);
            }
        } else {
            zzbcVar = new zzbc(this, cVar);
        }
        Object objZzg = zzbcVar.zzb;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = zzbcVar.zzd;
        if (i10 == 0) {
            kotlin.d.b(objZzg);
            zzfk builder = zzfl.zza();
            j.g(builder, "builder");
            zzarm zzarmVarZzA = builder.zzA();
            j.f(zzarmVarZzA, "build(...)");
            zzfl zzflVar = (zzfl) zzarmVarZzA;
            zzaji zzajiVarZza = this.zzl.zza(zzava.LIST_ACCOUNT_SETUP_ATTEMPTS);
            try {
                zzde zzdeVar = this.zzh;
                zzbcVar.zza = zzajiVarZza;
                zzbcVar.zzd = 1;
                objZzg = zzdeVar.zzg(zzflVar, new zzazu(), zzbcVar);
                if (objZzg == coroutineSingletons) {
                    return coroutineSingletons;
                }
                zzajiVar = zzajiVarZza;
            } catch (zzbcg e10) {
                e3 = e10;
                zzajiVar = zzajiVarZza;
                zza.zze("Error listing account setup attempts.", e3);
                throw zzt(e3, zzajiVar);
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            zzajiVar = (zzaji) zzbcVar.zza;
            try {
                kotlin.d.b(objZzg);
            } catch (zzbcg e11) {
                e3 = e11;
                zza.zze("Error listing account setup attempts.", e3);
                throw zzt(e3, zzajiVar);
            }
        }
        List listZzc = ((zzfn) objZzg).zzc();
        j.f(listZzc, "getAccountSetupAttemptsList(...)");
        List<zzef> list = listZzc;
        ArrayList arrayList = new ArrayList(p.u0(list));
        for (zzef zzefVar : list) {
            j.d(zzefVar);
            arrayList.add(zzca.zza(zzefVar));
        }
        return arrayList;
    }

    public final d0 listAccountSetupAttemptsFuture() {
        return a8.e.q(zzn(), new zzbd(this, null));
    }

    public final Object startAccountSetup(c5.d dVar, kotlin.coroutines.c<? super a> cVar) {
        return zzm(dVar, zzcdy.API_LAYER_PUBLIC_KOTLIN_SUSPEND, cVar);
    }

    public final d0 startAccountSetupFuture(c5.d startAccountSetupRequest) {
        j.g(startAccountSetupRequest, "startAccountSetupRequest");
        throw null;
    }
}
