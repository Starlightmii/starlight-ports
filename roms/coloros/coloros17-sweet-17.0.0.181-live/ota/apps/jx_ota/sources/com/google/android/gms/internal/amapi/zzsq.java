package com.google.android.gms.internal.amapi;

import android.app.admin.DevicePolicyManager;
import android.content.ComponentName;
import android.content.Context;
import android.net.wifi.WifiManager;
import com.google.android.managementapi.dpcmigration.model.DpcMigrationAttempt$State;
import i5.a;
import java.util.Objects;
import kotlin.coroutines.c;
import kotlin.jvm.internal.j;
import r.d;

/* JADX INFO: loaded from: classes.dex */
public final class zzsq extends zztj {
    private static final zzajh zza = zzajg.zza("DpcMigrationListenerService");
    private final Context zzb;
    private final a zzc;
    private final WifiManager zzd;
    private final DevicePolicyManager zze;
    private final String zzf;
    private final zzajm zzg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzsq(Context applicationContext, a aVar, WifiManager wifiManager, zzajm firelogFlowLoggerFactory) {
        super(null, 1, null);
        j.g(applicationContext, "applicationContext");
        j.g(firelogFlowLoggerFactory, "firelogFlowLoggerFactory");
        this.zzb = applicationContext;
        this.zzd = wifiManager;
        this.zzg = firelogFlowLoggerFactory;
        this.zze = (DevicePolicyManager) d.b(applicationContext, DevicePolicyManager.class);
        this.zzf = applicationContext.getPackageName();
    }

    public static /* synthetic */ void zzc(zzaji zzajiVar, zztx zztxVar, zzceo value, zzcdy zzcdyVar, boolean z10, boolean z11, zzcem zzcemVar, int i9, Object obj) {
        zzccs zzccsVarZza = zzccr.zza(zzbyd.zzc());
        zzccsVarZza.zzd(zzcek.MIGRATION_EVENT_TYPE_ATTEMPT_CHANGED);
        String strZzi = zztxVar.zza().zzi();
        j.f(strZzi, "getName(...)");
        zzccsVarZza.zzf(strZzi);
        zzccsVarZza.zzb(zzcdyVar);
        boolean z12 = z10 & ((i9 & 8) == 0);
        if (z12) {
            zzccsVarZza.zzh(zzccv.zza(zzbxu.zzc()).zza());
        }
        boolean z13 = z11 & ((i9 & 16) == 0);
        if (z13) {
            zzccsVarZza.zzi(zzccx.zza(zzbxw.zzc()).zza());
        }
        if ((i9 & 32) != 0) {
            zzcemVar = null;
        }
        if (zzcemVar != null) {
            zzccu zzccuVarZza = zzcct.zza(zzbxs.zzc());
            zzccuVarZza.zzb(zzcemVar);
            zzccsVarZza.zze(zzccuVarZza.zza());
        }
        zzbxo builder = zzbxp.zzc();
        j.g(builder, "builder");
        j.g(value, "value");
        builder.zza(value);
        zzarm zzarmVarZzA = builder.zzA();
        j.f(zzarmVarZzA, "build(...)");
        zzccsVarZza.zzc((zzbxp) zzarmVarZzA);
        zzbyd zzbydVarZza = zzccsVarZza.zza();
        zzajh zzajhVar = zza;
        zzajhVar.zzb("Sending MIGRATION_EVENT_TYPE_ATTEMPT_CHANGED event, apiLayer=" + zzcdyVar + ", isPending=" + z12 + ", isSuccess=" + z13 + ", migrationFailureReason=" + zzcemVar + ", state=" + value);
        zzajhVar.zzb("with attemptName=".concat(String.valueOf(zztxVar.zza().zzi())));
        zzavb zzavbVarZzb = zzajiVar.zzb();
        Objects.toString(zzavbVarZzb);
        zzajhVar.zzb("with flowData=".concat(String.valueOf(zzavbVarZzb)));
        String string = zzbydVarZza.toString();
        j.f(string, "toString(...)");
        zzajhVar.zzb(string);
        zzbwl zzbwlVarZza = zzbwk.zza(zzbxb.zzc());
        zzbwlVarZza.zzn(zzcei.DPC_MIGRATION_EVENT);
        zzbwlVarZza.zzm(zzbydVarZza);
        zzajiVar.zzc(zzbwlVarZza.zza());
    }

    @Override // com.google.android.gms.internal.amapi.zztj
    public final Object zza(zztx zztxVar, c cVar) throws zzbcg {
        zzavb zzavbVarZzd = zztxVar.zzd();
        j.f(zzavbVarZzd, "getFlowData(...)");
        zzaji zzajiVarZzb = this.zzg.zzb(zzavbVarZzd);
        zzts zztsVarZzc = zztxVar.zza().zzc();
        j.f(zztsVarZzc, "getState(...)");
        Object objConvert = zzsp.zza.convert(zztsVarZzc);
        j.d(objConvert);
        zzceo zzceoVar = (zzceo) objConvert;
        zzc(zzajiVarZzb, zztxVar, zzceoVar, zzcdy.API_LAYER_WIRE, true, false, null, 48, null);
        zztv zztvVarZza = zztxVar.zza();
        j.f(zztvVarZza, "getDpcMigrationAttempt(...)");
        j5.a aVarZza = zzst.zza(zzsz.zza(zztvVarZza));
        if (((j5.d) aVarZza).c == DpcMigrationAttempt$State.MIGRATING) {
            DevicePolicyManager devicePolicyManager = this.zze;
            if (devicePolicyManager != null) {
                String packageName = this.zzf;
                j.f(packageName, "packageName");
                if (!zzajb.zza(devicePolicyManager, packageName)) {
                    zztu zztuVarZzd = zztxVar.zza().zzd();
                    j.f(zztuVarZzd, "getWifiNetworkRemovalData(...)");
                    try {
                        WifiManager wifiManager = this.zzd;
                        if (wifiManager == null) {
                            throw new IllegalStateException("Cannot retrieve instance of WifiManager");
                        }
                        int i9 = zzss.zza;
                        String strZzi = zztxVar.zza().zzi();
                        j.f(strZzi, "getName(...)");
                        zzss.zza(zztuVarZzd, strZzi, zzajiVarZzb, wifiManager);
                    } catch (Exception e3) {
                        zza.zze("Failed to remove all configured Wi-Fi networks.", e3);
                        if (!zztuVarZzd.zzd()) {
                            zzc(zzajiVarZzb, zztxVar, zzceoVar, zzcdy.API_LAYER_WIRE, false, false, zzcem.MIGRATION_FAILURE_REASON_CONFIGURED_NETWORK_REMOVAL_FAILED, 24, null);
                            zzazu zzazuVar = new zzazu();
                            zzazuVar.zzf(zzku.zze(), "");
                            throw new zzbcg(zzbcf.zzc.zzh(e3.getMessage()).zzg(e3), zzazuVar);
                        }
                    }
                }
            }
            try {
                zzlt zzltVarZza = zztxVar.zza().zza();
                j.f(zzltVarZza, "getAdminComponentName(...)");
                ComponentName componentName = new ComponentName(zzltVarZza.zze(), zzltVarZza.zzd());
                DevicePolicyManager devicePolicyManager2 = this.zze;
                if (devicePolicyManager2 == null) {
                    throw new IllegalStateException("Cannot retrieve instance of DevicePolicyManager");
                }
                ComponentName componentName2 = new ComponentName("com.google.android.apps.work.clouddpc", "com.google.android.apps.work.clouddpc.receivers.CloudDeviceAdminReceiver");
                zza.zzb("About to call transferOwnership with source=" + componentName + " and target =" + componentName2);
                devicePolicyManager2.transferOwnership(componentName, componentName2, null);
            } catch (Exception e10) {
                zzc(zzajiVarZzb, zztxVar, zzceoVar, zzcdy.API_LAYER_WIRE, false, false, zzcem.MIGRATION_FAILURE_REASON_TRANSFER_OWNERSHIP_FAILED, 24, null);
                zzazu zzazuVar2 = new zzazu();
                zzazuVar2.zzf(zzku.zzg(), "");
                throw new zzbcg(zzbcf.zzc.zzh(e10.getMessage()).zzg(e10), zzazuVar2);
            }
        }
        zzc(zzajiVarZzb, zztxVar, zzceoVar, zzcdy.API_LAYER_PUBLIC, true, false, null, 48, null);
        zzajh zzajhVar = zza;
        aVarZza.toString();
        zzajhVar.zzb("Calling onMigrationStateChanged on listener with ".concat(aVarZza.toString()));
        try {
            throw null;
        } catch (Exception e11) {
            zzajh zzajhVar2 = zza;
            zzajhVar2.zzc("Suppressing exception thrown by dpcMigrationListener", e11);
            zzajhVar2.zzb("Returned from onMigrationStateChanged on listener");
            zzc(zzajiVarZzb, zztxVar, zzceoVar, zzcdy.API_LAYER_PUBLIC, false, true, null, 40, null);
            zztz zztzVarZzb = zztz.zzb();
            j.f(zztzVarZzb, "getDefaultInstance(...)");
            zzc(zzajiVarZzb, zztxVar, zzceoVar, zzcdy.API_LAYER_WIRE, false, true, null, 40, null);
            return zztzVarZzb;
        }
    }
}
