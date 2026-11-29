package com.google.android.gms.internal.amapi;

import android.accounts.Account;
import android.app.admin.DevicePolicyManager;
import android.content.ComponentName;
import android.content.Context;
import b5.a;
import c5.e;
import c5.h;
import c5.k;
import com.google.android.managementapi.accountsetup.model.AccountSetupAttempt$EnterpriseAccount$AuthenticationType;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Result;
import kotlin.collections.n;
import kotlin.coroutines.c;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.j;
import r.d;

/* JADX INFO: loaded from: classes.dex */
public final class zzav extends zzdp {
    private static final zzajh zza = zzajg.zza("AccountSetupListenerService");
    private final a zzb;
    private final zzbt zzc;
    private final DevicePolicyManager zzd;
    private final zzde zze;
    private final zzajm zzf;

    public zzav(Context context, a accountSetupListener) {
        j.g(context, "context");
        j.g(accountSetupListener, "accountSetupListener");
        zzbt zzbtVar = new zzbt(context);
        Object objB = d.b(context, DevicePolicyManager.class);
        j.e(objB, "null cannot be cast to non-null type android.app.admin.DevicePolicyManager");
        int i9 = zzajd.zza;
        zzavn channel = zzajd.zza(context, new ComponentName("com.google.android.apps.work.clouddpc", "com.google.android.apps.work.clouddpc.vanilla.accountsetup.services.AccountSetupEndpointService"), null);
        zzajm zzajmVar = new zzajm(context, null, 2, null);
        j.g(channel, "channel");
        super(null, 1, null);
        this.zzc = zzbtVar;
        this.zzd = (DevicePolicyManager) objB;
        this.zzf = zzajmVar;
        this.zze = new zzde(channel, null, 2, null);
    }

    private final void zzc(c5.a aVar, zzaji zzajiVar) {
        zza.zzb("[AccountSetup] calling onAccountSetupResponseChanged on accountSetupListener: attemptId=".concat(String.valueOf(((h) aVar).f2737a)));
        try {
            throw null;
        } catch (Exception e3) {
            zza.zze("[AccountSetup] Call to onAccountSetupResponseChanged on accountSetupListener failed: attemptId=".concat(String.valueOf(((h) aVar).f2737a)), e3);
            zzbwd zzbwdVarZza = zzbwc.zza(zzbwx.zzc());
            zzbwf zzbwfVarZza = zzbwe.zza(zzbwq.zzc());
            zzbwfVarZza.zzb(zzbwp.UNKNOWN_EXCEPTION);
            zzbwdVarZza.zzc(zzbwfVarZza.zza());
            zzbwdVarZza.zzb(zzcdy.API_LAYER_PUBLIC);
            zze(zzajiVar, zzbwdVarZza.zza());
        }
    }

    private final void zzd(ComponentName componentName) {
        if (componentName == null) {
            zza.zzd("Failed to remove app restriction management delegation: adminComponentName is null.");
            return;
        }
        try {
            DevicePolicyManager devicePolicyManager = this.zzd;
            List<String> delegatedScopes = devicePolicyManager.getDelegatedScopes(componentName, "com.google.android.apps.work.clouddpc");
            j.f(delegatedScopes, "getDelegatedScopes(...)");
            Set setN0 = n.N0(delegatedScopes);
            zzajh zzajhVar = zza;
            zzajhVar.zzb("Current delegated scopes for Android Device Policy: " + setN0 + ".");
            if (!setN0.contains("delegation-app-restrictions")) {
                zzajhVar.zzb("DELEGATION_APP_RESTRICTIONS is not present in the delegated scopes for Android Device Policy.");
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : setN0) {
                if (!j.b((String) obj, "delegation-app-restrictions")) {
                    arrayList.add(obj);
                }
            }
            List<String> listK0 = n.K0(arrayList);
            zzajhVar.zzb("About to set updated delegated scopes for Android Device Policy: " + listK0 + ".");
            devicePolicyManager.setDelegatedScopes(componentName, "com.google.android.apps.work.clouddpc", listK0);
        } catch (SecurityException e3) {
            zza.zze("Failed to remove app restriction management delegation.", e3);
        }
    }

    private static final void zze(zzaji zzajiVar, zzbwx zzbwxVar) {
        zzbwl zzbwlVarZza = zzbwk.zza(zzbxb.zzc());
        zzbwlVarZza.zzn(zzcei.ACCOUNT_SETUP_EVENT);
        zzbwlVarZza.zzb(zzbwxVar);
        zzajiVar.zzc(zzbwlVarZza.zza());
    }

    /* JADX WARN: Code duplicated, block: B:48:0x019b  */
    /* JADX WARN: Code duplicated, block: B:50:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:53:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:55:0x0215  */
    /* JADX WARN: Code duplicated, block: B:57:0x023a  */
    /* JADX WARN: Code duplicated, block: B:60:0x0254  */
    /* JADX WARN: Code duplicated, block: B:8:0x0019  */
    @Override // com.google.android.gms.internal.amapi.zzdp
    public final Object zza(zzeh zzehVar, c cVar) {
        zzau zzauVar;
        zzavb zzavbVarZza;
        zzavb zzavbVarZze;
        zzaji zzajiVarZzb;
        zzef zzefVar;
        Object value;
        zzee zzeeVar;
        Object objZzb;
        zzef zzefVar2;
        zzaji zzajiVar;
        zzdk zzdkVarZza;
        zzaji zzajiVar2;
        zzdk zzdkVarZza2;
        zzaji zzajiVar3;
        if (cVar instanceof zzau) {
            zzauVar = (zzau) cVar;
            int i9 = zzauVar.zze;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                zzauVar.zze = i9 - Integer.MIN_VALUE;
            } else {
                zzauVar = new zzau(this, cVar);
            }
        } else {
            zzauVar = new zzau(this, cVar);
        }
        zzau zzauVar2 = zzauVar;
        Object objZzd = zzauVar2.zzc;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = zzauVar2.zze;
        if (i10 == 0) {
            kotlin.d.b(objZzd);
            zzef zzefVarZza = zzehVar.zza();
            j.f(zzefVarZza, "getAccountSetupAttempt(...)");
            int i11 = zzbj.zza;
            String strZzl = zzefVarZza.zzl();
            j.f(strZzl, "getName(...)");
            zzavbVarZza = zzbj.zza(strZzl);
            zzajm zzajmVar = this.zzf;
            if (zzavbVarZza == null) {
                zzavbVarZze = zzavb.zze();
                j.f(zzavbVarZze, "getDefaultInstance(...)");
            } else {
                zzavbVarZze = zzavbVarZza;
            }
            zzajiVarZzb = zzajmVar.zzb(zzavbVarZze);
            if (zzefVarZza.zzz()) {
                zzee zzeeVarZzi = zzefVarZza.zzi();
                j.f(zzeeVarZzi, "getLaforgeAccountInformation(...)");
                zzbt zzbtVar = this.zzc;
                zzauVar2.zza = zzefVarZza;
                zzauVar2.zzf = zzavbVarZza;
                zzauVar2.zzb = zzajiVarZzb;
                zzauVar2.zzg = zzeeVarZzi;
                zzauVar2.zze = 1;
                Object objZzc = zzbtVar.zzc(zzauVar2);
                if (objZzc != coroutineSingletons) {
                    zzefVar = zzefVarZza;
                    value = objZzc;
                    zzeeVar = zzeeVarZzi;
                }
                return coroutineSingletons;
            }
            if (zzefVarZza.zzu()) {
                zzap zzapVarZza = zzefVarZza.zza();
                j.f(zzapVarZza, "getAdminComponentName(...)");
                zzd(zzlm.zza(zzapVarZza));
                zzc(zzca.zza(zzefVarZza), zzajiVarZzb);
            } else if (zzefVarZza.zzx()) {
                zzbwd zzbwdVarZza = zzbwc.zza(zzbwx.zzc());
                zzbwh zzbwhVarZza = zzbwg.zza(zzbwu.zzc());
                zzbwhVarZza.zzb(zzbwt.ADD_DASHER_ACCOUNT);
                zzbwdVarZza.zzd(zzbwhVarZza.zza());
                zzcdy zzcdyVar = zzcdy.API_LAYER_WIRE;
                zzbwdVarZza.zzb(zzcdyVar);
                zze(zzajiVarZzb, zzbwdVarZza.zza());
                zzc(zzca.zza(zzefVarZza), zzajiVarZzb);
                zzbwd zzbwdVarZza2 = zzbwc.zza(zzbwx.zzc());
                zzbwdVarZza2.zze(zzbwi.zza(zzbww.zzc()).zza());
                zzbwdVarZza2.zzb(zzcdyVar);
                zze(zzajiVarZzb, zzbwdVarZza2.zza());
            } else if (zzefVarZza.zzv()) {
                zzap zzapVarZza2 = zzefVarZza.zza();
                j.f(zzapVarZza2, "getAdminComponentName(...)");
                zzd(zzlm.zza(zzapVarZza2));
                zzdx zzdxVarZzd = zzefVarZza.zzd();
                j.f(zzdxVarZzd, "getAddedAccountInformation(...)");
                c5.a aVarZza = zzca.zza(zzefVarZza);
                String strZzh = zzdxVarZzd.zzh();
                j.f(strZzh, "getUserId(...)");
                String strZzg = zzdxVarZzd.zzg();
                j.f(strZzg, "getEmailAddress(...)");
                zzdv zzdvVarZza = zzdxVarZzd.zza();
                j.f(zzdvVarZza, "getAuthenticationType(...)");
                Object objConvert = zzcb.zza.reverse().convert(zzdvVarZza);
                j.d(objConvert);
                AccountSetupAttempt$EnterpriseAccount$AuthenticationType accountSetupAttempt$EnterpriseAccount$AuthenticationTypeZza = zzbu.zza((zzcq) objConvert);
                j.f(accountSetupAttempt$EnterpriseAccount$AuthenticationTypeZza, "convertAccountSetupAttem…ntAuthenticationType(...)");
                String strZze = zzdxVarZzd.zze();
                j.f(strZze, "getDeviceId(...)");
                if (AccountSetupAttempt$EnterpriseAccount$AuthenticationType.AUTHENTICATION_TYPE_UNSPECIFIED == null) {
                    throw new NullPointerException("Null authenticationType");
                }
                k kVar = new k(strZzg, strZzh, strZze, accountSetupAttempt$EnterpriseAccount$AuthenticationTypeZza);
                j.g(aVarZza, "<this>");
                h hVar = (h) aVarZza;
                e eVar = new e(kVar, 1);
                String str = hVar.f2737a;
                if (str == null) {
                    StringBuilder sb2 = new StringBuilder();
                    if (str == null) {
                        sb2.append(" name");
                    }
                    throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
                }
                zzc(new h(str, hVar.f2738b, hVar.c, eVar), zzajiVarZzb);
            }
            zzej zzejVarZzb = zzej.zzb();
            j.f(zzejVarZzb, "getDefaultInstance(...)");
            return zzejVarZzb;
        }
        if (i10 != 1) {
            if (i10 == 2) {
                zzajiVar = (zzaji) zzauVar2.zza;
                kotlin.d.b(objZzd);
                zzbwd zzbwdVarZza3 = zzbwc.zza(zzbwx.zzc());
                zzbwf zzbwfVarZza = zzbwe.zza(zzbwq.zzc());
                zzbwfVarZza.zzb(zzbwp.LAFORGE_ADDITION_ACCOUNT_ERROR);
                zzbwdVarZza3.zzc(zzbwfVarZza.zza());
                zzbwdVarZza3.zzb(zzcdy.API_LAYER_WIRE);
                zze(zzajiVar, zzbwdVarZza3.zza());
                zzej zzejVarZzb2 = zzej.zzb();
                j.f(zzejVarZzb2, "getDefaultInstance(...)");
                return zzejVarZzb2;
            }
            if (i10 != 3) {
                if (i10 == 4) {
                    zzajiVar3 = (zzaji) zzauVar2.zza;
                    kotlin.d.b(objZzd);
                    zzbwd zzbwdVarZza4 = zzbwc.zza(zzbwx.zzc());
                    zzbwdVarZza4.zze(zzbwi.zza(zzbww.zzc()).zza());
                    zzbwdVarZza4.zzb(zzcdy.API_LAYER_WIRE);
                    zze(zzajiVar3, zzbwdVarZza4.zza());
                    zzej zzejVarZzb3 = zzej.zzb();
                    j.f(zzejVarZzb3, "getDefaultInstance(...)");
                    return zzejVarZzb3;
                }
                if (i10 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                zzajiVar2 = (zzaji) zzauVar2.zza;
                kotlin.d.b(objZzd);
                zzbwd zzbwdVarZza5 = zzbwc.zza(zzbwx.zzc());
                zzbwf zzbwfVarZza2 = zzbwe.zza(zzbwq.zzc());
                zzbwfVarZza2.zzb(zzbwp.LAFORGE_ADDITION_ACCOUNT_ERROR);
                zzbwdVarZza5.zzc(zzbwfVarZza2.zza());
                zzbwdVarZza5.zzb(zzcdy.API_LAYER_WIRE);
                zze(zzajiVar2, zzbwdVarZza5.zza());
                zzej zzejVarZzb4 = zzej.zzb();
                j.f(zzejVarZzb4, "getDefaultInstance(...)");
                return zzejVarZzb4;
            }
            zzaji zzajiVar4 = (zzaji) zzauVar2.zzb;
            zzavbVarZza = zzauVar2.zzf;
            zzefVar2 = (zzef) zzauVar2.zza;
            kotlin.d.b(objZzd);
            objZzb = ((Result) objZzd).getValue();
            zzajiVarZzb = zzajiVar4;
            if (Result.m51exceptionOrNullimpl(objZzb) == null) {
                zzde zzdeVar = this.zze;
                zzdkVarZza2 = zzdj.zza(zzfd.zza());
                String strZzl2 = zzefVar2.zzl();
                j.f(strZzl2, "getName(...)");
                zzdkVarZza2.zzb(strZzl2);
                zzey builder = zzez.zza();
                j.g(builder, "builder");
                String name = ((Account) objZzb).name;
                j.f(name, "name");
                builder.zza(name);
                zzarm zzarmVarZzA = builder.zzA();
                j.f(zzarmVarZzA, "build(...)");
                zzdkVarZza2.zzc((zzez) zzarmVarZzA);
                if (zzavbVarZza != null) {
                    zzdkVarZza2.zzd(zzavbVarZza);
                }
                zzfd zzfdVarZza = zzdkVarZza2.zza();
                zzauVar2.zza = zzajiVarZzb;
                zzauVar2.zzf = null;
                zzauVar2.zzb = null;
                zzauVar2.zze = 4;
                objZzd = zzdeVar.zzd(zzfdVarZza, new zzazu(), zzauVar2);
                if (objZzd != coroutineSingletons) {
                    zzajiVar3 = zzajiVarZzb;
                    zzbwd zzbwdVarZza6 = zzbwc.zza(zzbwx.zzc());
                    zzbwdVarZza6.zze(zzbwi.zza(zzbww.zzc()).zza());
                    zzbwdVarZza6.zzb(zzcdy.API_LAYER_WIRE);
                    zze(zzajiVar3, zzbwdVarZza6.zza());
                    zzej zzejVarZzb5 = zzej.zzb();
                    j.f(zzejVarZzb5, "getDefaultInstance(...)");
                    return zzejVarZzb5;
                }
            } else {
                zzde zzdeVar2 = this.zze;
                zzdkVarZza = zzdj.zza(zzfd.zza());
                String strZzl3 = zzefVar2.zzl();
                j.f(strZzl3, "getName(...)");
                zzdkVarZza.zzb(strZzl3);
                zzdkVarZza.zze(zzdl.zza(zzfc.zza()).zza());
                if (zzavbVarZza != null) {
                    zzdkVarZza.zzd(zzavbVarZza);
                }
                zzfd zzfdVarZza2 = zzdkVarZza.zza();
                zzauVar2.zza = zzajiVarZzb;
                zzauVar2.zzf = null;
                zzauVar2.zzb = null;
                zzauVar2.zze = 5;
                objZzd = zzdeVar2.zzd(zzfdVarZza2, new zzazu(), zzauVar2);
                if (objZzd != coroutineSingletons) {
                    zzajiVar2 = zzajiVarZzb;
                    zzbwd zzbwdVarZza7 = zzbwc.zza(zzbwx.zzc());
                    zzbwf zzbwfVarZza3 = zzbwe.zza(zzbwq.zzc());
                    zzbwfVarZza3.zzb(zzbwp.LAFORGE_ADDITION_ACCOUNT_ERROR);
                    zzbwdVarZza7.zzc(zzbwfVarZza3.zza());
                    zzbwdVarZza7.zzb(zzcdy.API_LAYER_WIRE);
                    zze(zzajiVar2, zzbwdVarZza7.zza());
                    zzej zzejVarZzb6 = zzej.zzb();
                    j.f(zzejVarZzb6, "getDefaultInstance(...)");
                    return zzejVarZzb6;
                }
            }
            return coroutineSingletons;
        }
        zzeeVar = zzauVar2.zzg;
        zzaji zzajiVar5 = (zzaji) zzauVar2.zzb;
        zzavb zzavbVar = zzauVar2.zzf;
        zzefVar = (zzef) zzauVar2.zza;
        kotlin.d.b(objZzd);
        value = ((Result) objZzd).getValue();
        zzajiVarZzb = zzajiVar5;
        zzavbVarZza = zzavbVar;
        if (Result.m53isFailureimpl(value)) {
            zzde zzdeVar3 = this.zze;
            zzdk zzdkVarZza3 = zzdj.zza(zzfd.zza());
            String strZzl4 = zzefVar.zzl();
            j.f(strZzl4, "getName(...)");
            zzdkVarZza3.zzb(strZzl4);
            zzdkVarZza3.zze(zzdl.zza(zzfc.zza()).zza());
            if (zzavbVarZza != null) {
                zzdkVarZza3.zzd(zzavbVarZza);
            }
            zzfd zzfdVarZza3 = zzdkVarZza3.zza();
            zzauVar2.zza = zzajiVarZzb;
            zzauVar2.zzf = null;
            zzauVar2.zzb = null;
            zzauVar2.zzg = null;
            zzauVar2.zze = 2;
            objZzd = zzdeVar3.zzd(zzfdVarZza3, new zzazu(), zzauVar2);
            if (objZzd != coroutineSingletons) {
                zzajiVar = zzajiVarZzb;
                zzbwd zzbwdVarZza8 = zzbwc.zza(zzbwx.zzc());
                zzbwf zzbwfVarZza4 = zzbwe.zza(zzbwq.zzc());
                zzbwfVarZza4.zzb(zzbwp.LAFORGE_ADDITION_ACCOUNT_ERROR);
                zzbwdVarZza8.zzc(zzbwfVarZza4.zza());
                zzbwdVarZza8.zzb(zzcdy.API_LAYER_WIRE);
                zze(zzajiVar, zzbwdVarZza8.zza());
                zzej zzejVarZzb7 = zzej.zzb();
                j.f(zzejVarZzb7, "getDefaultInstance(...)");
                return zzejVarZzb7;
            }
        } else {
            zzbwd zzbwdVarZza9 = zzbwc.zza(zzbwx.zzc());
            zzbwh zzbwhVarZza2 = zzbwg.zza(zzbwu.zzc());
            zzbwhVarZza2.zzb(zzbwt.ADD_LAFORGE_ACCOUNT);
            zzbwdVarZza9.zzd(zzbwhVarZza2.zza());
            zzbwdVarZza9.zzb(zzcdy.API_LAYER_WIRE);
            zze(zzajiVarZzb, zzbwdVarZza9.zza());
            zzbt zzbtVar2 = this.zzc;
            zzauVar2.zza = zzefVar;
            zzauVar2.zzf = zzavbVarZza;
            zzauVar2.zzb = zzajiVarZzb;
            zzauVar2.zzg = null;
            zzauVar2.zze = 3;
            objZzb = zzbtVar2.zzb(zzeeVar, zzauVar2);
            if (objZzb != coroutineSingletons) {
                zzefVar2 = zzefVar;
                if (Result.m51exceptionOrNullimpl(objZzb) == null) {
                    zzde zzdeVar4 = this.zze;
                    zzdkVarZza2 = zzdj.zza(zzfd.zza());
                    String strZzl5 = zzefVar2.zzl();
                    j.f(strZzl5, "getName(...)");
                    zzdkVarZza2.zzb(strZzl5);
                    zzey builder2 = zzez.zza();
                    j.g(builder2, "builder");
                    String name2 = ((Account) objZzb).name;
                    j.f(name2, "name");
                    builder2.zza(name2);
                    zzarm zzarmVarZzA2 = builder2.zzA();
                    j.f(zzarmVarZzA2, "build(...)");
                    zzdkVarZza2.zzc((zzez) zzarmVarZzA2);
                    if (zzavbVarZza != null) {
                        zzdkVarZza2.zzd(zzavbVarZza);
                    }
                    zzfd zzfdVarZza4 = zzdkVarZza2.zza();
                    zzauVar2.zza = zzajiVarZzb;
                    zzauVar2.zzf = null;
                    zzauVar2.zzb = null;
                    zzauVar2.zze = 4;
                    objZzd = zzdeVar4.zzd(zzfdVarZza4, new zzazu(), zzauVar2);
                    if (objZzd != coroutineSingletons) {
                        zzajiVar3 = zzajiVarZzb;
                        zzbwd zzbwdVarZza10 = zzbwc.zza(zzbwx.zzc());
                        zzbwdVarZza10.zze(zzbwi.zza(zzbww.zzc()).zza());
                        zzbwdVarZza10.zzb(zzcdy.API_LAYER_WIRE);
                        zze(zzajiVar3, zzbwdVarZza10.zza());
                        zzej zzejVarZzb8 = zzej.zzb();
                        j.f(zzejVarZzb8, "getDefaultInstance(...)");
                        return zzejVarZzb8;
                    }
                } else {
                    zzde zzdeVar5 = this.zze;
                    zzdkVarZza = zzdj.zza(zzfd.zza());
                    String strZzl6 = zzefVar2.zzl();
                    j.f(strZzl6, "getName(...)");
                    zzdkVarZza.zzb(strZzl6);
                    zzdkVarZza.zze(zzdl.zza(zzfc.zza()).zza());
                    if (zzavbVarZza != null) {
                        zzdkVarZza.zzd(zzavbVarZza);
                    }
                    zzfd zzfdVarZza5 = zzdkVarZza.zza();
                    zzauVar2.zza = zzajiVarZzb;
                    zzauVar2.zzf = null;
                    zzauVar2.zzb = null;
                    zzauVar2.zze = 5;
                    objZzd = zzdeVar5.zzd(zzfdVarZza5, new zzazu(), zzauVar2);
                    if (objZzd != coroutineSingletons) {
                        zzajiVar2 = zzajiVarZzb;
                        zzbwd zzbwdVarZza11 = zzbwc.zza(zzbwx.zzc());
                        zzbwf zzbwfVarZza5 = zzbwe.zza(zzbwq.zzc());
                        zzbwfVarZza5.zzb(zzbwp.LAFORGE_ADDITION_ACCOUNT_ERROR);
                        zzbwdVarZza11.zzc(zzbwfVarZza5.zza());
                        zzbwdVarZza11.zzb(zzcdy.API_LAYER_WIRE);
                        zze(zzajiVar2, zzbwdVarZza11.zza());
                        zzej zzejVarZzb9 = zzej.zzb();
                        j.f(zzejVarZzb9, "getDefaultInstance(...)");
                        return zzejVarZzb9;
                    }
                }
            }
        }
        return coroutineSingletons;
    }
}
