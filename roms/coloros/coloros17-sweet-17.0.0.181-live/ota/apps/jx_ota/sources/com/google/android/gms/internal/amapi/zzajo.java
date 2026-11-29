package com.google.android.gms.internal.amapi;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import kotlin.jvm.internal.j;
import s.a;

/* JADX INFO: loaded from: classes.dex */
public final class zzajo implements zzaji {
    private static final zzajn zza = new zzajn(0, "", zzbxa.CLOUDDPC_VERSION_INFO_STATUS_UNSPECIFIED, zzcdw.ANDROID_COMPONENT_ENABLED_STATE_UNSPECIFIED);
    private static final zzajh zzb = zzajg.zza("FirelogFlowLoggerImpl");
    private final Context zzc;
    private final zzavb zzd;
    private long zze;
    private zzajn zzf;
    private final zzajq zzg;

    public zzajo(Context context, zzavb flowData, zzajq transport) {
        j.g(context, "context");
        j.g(flowData, "flowData");
        j.g(transport, "transport");
        this.zzc = context;
        this.zzd = flowData;
        this.zzg = transport;
        this.zzf = zza;
    }

    private final zzajn zzd() {
        zzcdw zzcdwVar;
        try {
            PackageInfo packageInfo = this.zzc.getPackageManager().getPackageInfo("com.google.android.apps.work.clouddpc", PackageManager.PackageInfoFlags.of(0L));
            try {
                int applicationEnabledSetting = this.zzc.getPackageManager().getApplicationEnabledSetting("com.google.android.apps.work.clouddpc");
                if (applicationEnabledSetting == 0) {
                    zzcdwVar = zzcdw.ENABLED_STATE_DEFAULT;
                } else if (applicationEnabledSetting == 1) {
                    zzcdwVar = zzcdw.ENABLED;
                } else if (applicationEnabledSetting == 2) {
                    zzcdwVar = zzcdw.DISABLED;
                } else if (applicationEnabledSetting == 3) {
                    zzcdwVar = zzcdw.DISABLED_USER;
                } else if (applicationEnabledSetting != 4) {
                    zzb.zzd("Unrecognized enabled state!");
                    zzcdwVar = zzcdw.ENABLED_STATE_UNRECOGNIZED;
                } else {
                    zzcdwVar = zzcdw.DISABLED_UNTIL_USED;
                }
            } catch (Exception e3) {
                zzb.zze("Failed to get CloudDPC enabled state!", e3);
                zzcdwVar = zzcdw.ENABLED_STATE_ERROR;
            }
            zzcdw zzcdwVar2 = zzcdwVar;
            long jB = a.b(packageInfo);
            String str = packageInfo.versionName;
            if (str == null) {
                str = "";
            }
            return new zzajn(jB, str, zzbxa.CLOUDDPC_INSTALLED, zzcdwVar2);
        } catch (PackageManager.NameNotFoundException e10) {
            zzb.zze("CloudDPC is not installed!", e10);
            return new zzajn(0L, "", zzbxa.CLOUDDPC_NOT_INSTALLED, zzcdw.ANDROID_COMPONENT_ENABLED_STATE_UNSPECIFIED);
        } catch (Exception e11) {
            zzb.zze("Failed to get CloudDPC version info!", e11);
            return new zzajn(0L, "", zzbxa.CLOUDDPC_VERSION_INFO_ERROR, zzcdw.ANDROID_COMPONENT_ENABLED_STATE_UNSPECIFIED);
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzaji
    public final zzaji zza() {
        this.zzf = zzd();
        return this;
    }

    @Override // com.google.android.gms.internal.amapi.zzaji
    public final zzavb zzb() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.amapi.zzaji
    public final void zzc(zzbxb event) {
        j.g(event, "event");
        if (this.zze == 0) {
            this.zze = zzag.zza(this.zzc.getContentResolver(), "android_id", 0L);
        }
        if (j.b(this.zzf, zza)) {
            this.zzf = zzd();
        }
        zzajq zzajqVar = this.zzg;
        zzbwl zzbwlVarZza = zzbwk.zza((zzbwy) event.zzat());
        zzbwlVarZza.zzd(this.zze);
        String packageName = this.zzc.getPackageName();
        j.f(packageName, "getPackageName(...)");
        zzbwlVarZza.zzf(packageName);
        zzbwlVarZza.zzc("amapi:1.8.0");
        zzbwlVarZza.zzh(this.zzf.zza());
        zzbwlVarZza.zzj(this.zzf.zzb());
        zzbwlVarZza.zzi(this.zzf.zzc());
        zzbwlVarZza.zzg(this.zzf.zzd());
        zzbwlVarZza.zzo(this.zzd);
        zzajqVar.zza(zzbwlVarZza.zza());
    }
}
