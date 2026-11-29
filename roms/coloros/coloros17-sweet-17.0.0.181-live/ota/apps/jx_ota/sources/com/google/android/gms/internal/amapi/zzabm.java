package com.google.android.gms.internal.amapi;

import ag.e;
import android.app.admin.DevicePolicyManager;
import android.content.ComponentName;
import android.content.Context;
import com.google.android.managementapi.common.exceptions.ApiLevelException;
import com.google.android.managementapi.common.exceptions.DeviceNotManagedException;
import com.google.android.managementapi.common.exceptions.InternalException;
import com.google.android.managementapi.common.exceptions.InvalidArgumentException;
import com.google.android.managementapi.environment.exception.AndroidDevicePolicyAppDisabledException;
import com.google.android.managementapi.environment.exception.AndroidDevicePolicyAppNotInstalledException;
import com.google.android.managementapi.environment.exception.AndroidDevicePolicyAppNotUpdatedException;
import com.google.android.managementapi.oemsystemupdate.InvalidSystemUpdateStateException;
import com.google.android.managementapi.oemsystemupdate.OemSystemUpdateClient;
import com.google.android.managementapi.oemsystemupdate.SystemUpdateAlreadyExistsException;
import com.google.android.managementapi.oemsystemupdate.SystemUpdateNotFoundException;
import com.google.android.managementapi.oemsystemupdate.UpdateControlStateNotFoundException;
import com.google.android.managementapi.oemsystemupdate.UpdateControlStateRequiredException;
import com.google.android.managementapi.oemsystemupdate.model.CreateSystemUpdateRequest;
import com.google.android.managementapi.oemsystemupdate.model.GetSystemUpdateRequest;
import com.google.android.managementapi.oemsystemupdate.model.GetUpdateControlStateRequest;
import com.google.android.managementapi.oemsystemupdate.model.ListSystemUpdatesRequest;
import com.google.android.managementapi.oemsystemupdate.model.ListSystemUpdatesResponse;
import com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateAbortedRequest;
import com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateAbortedResponse;
import com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateAppliedRequest;
import com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateAppliedResponse;
import com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateAppliedWithOverrideRequest;
import com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateAppliedWithOverrideResponse;
import com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateApplyPreventedRequest;
import com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateApplyPreventedResponse;
import com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateDownloadPreventedRequest;
import com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateDownloadPreventedResponse;
import com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateDownloadedRequest;
import com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateDownloadedResponse;
import com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateDownloadedWithOverrideRequest;
import com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateDownloadedWithOverrideResponse;
import com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateDownloadingRequest;
import com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateDownloadingResponse;
import com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateDownloadingWithOverrideRequest;
import com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateDownloadingWithOverrideResponse;
import com.google.android.managementapi.oemsystemupdate.model.SystemUpdate;
import com.google.android.managementapi.oemsystemupdate.model.SystemUpdateView;
import com.google.android.managementapi.oemsystemupdate.model.UpdateControlState;
import com.google.android.managementapi.oemsystemupdate.model.UpdateUpdateControlStateRequest;
import com.google.common.util.concurrent.d0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeoutException;
import kotlin.KotlinNothingValueException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.o;
import kotlin.coroutines.c;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.d;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.g0;
import kotlinx.coroutines.u;
import kotlinx.coroutines.y;
import sf.b;

/* JADX INFO: loaded from: classes.dex */
public final class zzabm implements OemSystemUpdateClient {
    private final u zza;
    private final zzavn zzb;
    private final Context zzc;
    private final zzaeq zzd;
    private final zzajm zze;

    public zzabm(Context context) {
        j.g(context, "context");
        int i9 = zzajd.zza;
        zzavn channel = zzajd.zza(context, new ComponentName("com.google.android.apps.work.clouddpc", "com.google.android.apps.work.clouddpc.vanilla.oemsystemupdate.services.OemSystemUpdateEndpointService"), null);
        e dispatcher = g0.f11138a;
        zzajm zzajmVar = new zzajm(context, null, 2, null);
        j.g(dispatcher, "dispatcher");
        j.g(channel, "channel");
        this.zza = dispatcher;
        this.zzb = channel;
        this.zzc = context;
        this.zze = zzajmVar;
        zzavm DEFAULT = zzavm.zza;
        j.f(DEFAULT, "DEFAULT");
        this.zzd = new zzaeq(channel, DEFAULT);
    }

    public static final /* synthetic */ SystemUpdate zza(zzabm zzabmVar, zzaik zzaikVar) {
        SystemUpdate systemUpdateZza = zzace.zza(zzaikVar.zza());
        j.f(systemUpdateZza, "convertSystemUpdate(...)");
        return systemUpdateZza;
    }

    public static final /* synthetic */ UpdateControlState zzb(zzabm zzabmVar, zzaiu zzaiuVar) {
        UpdateControlState.ControlState controlState;
        zzadw zzadwVarZza = zzaiuVar.zza();
        UpdateControlState.Builder builder = UpdateControlState.builder();
        int iZzd = zzadwVarZza.zzd() - 2;
        if (iZzd == 1) {
            controlState = UpdateControlState.ControlState.UNIFIED_UPDATE_CONTROL;
        } else if (iZzd != 2) {
            controlState = iZzd != 3 ? UpdateControlState.ControlState.CONTROL_STATE_UNSPECIFIED : UpdateControlState.ControlState.SYSTEM_UPDATE_POLICY_CONTROL;
        } else {
            controlState = UpdateControlState.ControlState.OEM_CUSTOM_CONTROL;
        }
        builder.setControlState(controlState);
        UpdateControlState updateControlStateBuild = builder.build();
        j.f(updateControlStateBuild, "convertUpdateControlState(...)");
        return updateControlStateBuild;
    }

    public static final /* synthetic */ zzadu zzc(zzabm zzabmVar, SystemUpdateView systemUpdateView) {
        zzbcb zzbcbVar = zzbcb.OK;
        SystemUpdateView systemUpdateView2 = SystemUpdateView.SYSTEM_UPDATE_VIEW_UNSPECIFIED;
        zzajf zzajfVar = zzajf.PENDING;
        int iOrdinal = systemUpdateView.ordinal();
        if (iOrdinal == 0) {
            return zzadu.SYSTEM_UPDATE_VIEW_UNSPECIFIED;
        }
        if (iOrdinal == 1) {
            return zzadu.SYSTEM_UPDATE_VIEW_BASIC;
        }
        if (iOrdinal == 2) {
            return zzadu.SYSTEM_UPDATE_VIEW_INSTRUCTIONS;
        }
        if (iOrdinal == 3) {
            return zzadu.SYSTEM_UPDATE_VIEW_FULL;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final /* synthetic */ zzafx zze(zzabm zzabmVar, SystemUpdate.SystemUpdateState.OverrideReason overrideReason) {
        zzafv builder = zzafx.zza();
        j.g(builder, "builder");
        zzadp zzadpVarZzb = zzacd.zzb(overrideReason);
        j.f(zzadpVarZzb, "convertSystemUpdateSyste…eStateOverrideReason(...)");
        builder.zza(zzadpVarZzb);
        zzarm zzarmVarZzA = builder.zzA();
        j.f(zzarmVarZzA, "build(...)");
        return (zzafx) zzarmVarZzA;
    }

    public static final /* synthetic */ zzaga zzf(zzabm zzabmVar, SystemUpdate.SystemUpdateState.PreventionReason preventionReason) {
        zzafy builder = zzaga.zza();
        j.g(builder, "builder");
        zzadr zzadrVarZzc = zzacd.zzc(preventionReason);
        j.f(zzadrVarZzc, "convertSystemUpdateSyste…tatePreventionReason(...)");
        builder.zza(zzadrVarZzc);
        zzarm zzarmVarZzA = builder.zzA();
        j.f(zzarmVarZzA, "build(...)");
        return (zzaga) zzarmVarZzA;
    }

    public static /* synthetic */ void zzj(zzabm zzabmVar, zzaji zzajiVar, Iterable iterable, zzajf zzajfVar, zzcap zzcapVar, int i9, int i10, Object obj) {
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            zzcdy zzcdyVar = (zzcdy) it.next();
            zzbwl zzbwlVarZza = zzbwk.zza(zzbxb.zzc());
            zzbwlVarZza.zzn(zzcei.OEM_SYSTEM_UPDATE_EVENT);
            zzcaj zzcajVarZzc = zzcat.zzc();
            zzcajVarZzc.zza(zzcdyVar);
            zzbcb zzbcbVar = zzbcb.OK;
            SystemUpdateView systemUpdateView = SystemUpdateView.SYSTEM_UPDATE_VIEW_UNSPECIFIED;
            zzajf zzajfVar2 = zzajf.PENDING;
            int iOrdinal = zzajfVar.ordinal();
            if (iOrdinal == 0) {
                zzcap zzcapVar2 = (i10 & 4) != 0 ? null : zzcapVar;
                zzcan zzcanVarZzc = zzcaq.zzc();
                if (zzcapVar2 != null) {
                    zzcanVarZzc.zza(zzcapVar2);
                }
                zzcajVarZzc.zzc((zzcaq) zzcanVarZzc.zzA());
            } else if (iOrdinal == 1) {
                zzcajVarZzc.zzd(zzcas.zze());
            } else {
                if (iOrdinal != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                int i11 = (i10 & 8) != 0 ? 0 : i9;
                zzcak zzcakVarZzc = zzcam.zzc();
                if (i11 != 0) {
                    zzcakVarZzc.zza(i11);
                }
                zzcajVarZzc.zzb((zzcam) zzcakVarZzc.zzA());
            }
            zzarm zzarmVarZzA = zzcajVarZzc.zzA();
            j.f(zzarmVarZzA, "build(...)");
            zzbwlVarZza.zzs((zzcat) zzarmVarZzA);
            zzajiVar.zzc(zzbwlVarZza.zza());
        }
    }

    public static /* synthetic */ void zzk(zzabm zzabmVar, zzaji zzajiVar, Iterable iterable, zzajf zzajfVar, zzcbo zzcboVar, int i9, int i10, Object obj) {
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            zzcdy zzcdyVar = (zzcdy) it.next();
            zzbwl zzbwlVarZza = zzbwk.zza(zzbxb.zzc());
            zzbwlVarZza.zzn(zzcei.OEM_SYSTEM_UPDATE_EVENT);
            zzcbi zzcbiVarZzc = zzcbs.zzc();
            zzcbiVarZzc.zza(zzcdyVar);
            zzbcb zzbcbVar = zzbcb.OK;
            SystemUpdateView systemUpdateView = SystemUpdateView.SYSTEM_UPDATE_VIEW_UNSPECIFIED;
            zzajf zzajfVar2 = zzajf.PENDING;
            int iOrdinal = zzajfVar.ordinal();
            if (iOrdinal == 0) {
                zzcbo zzcboVar2 = (i10 & 4) != 0 ? null : zzcboVar;
                zzcbm zzcbmVarZzc = zzcbp.zzc();
                if (zzcboVar2 != null) {
                    zzcbmVarZzc.zza(zzcboVar2);
                }
                zzcbiVarZzc.zzc((zzcbp) zzcbmVarZzc.zzA());
            } else if (iOrdinal == 1) {
                zzcbiVarZzc.zzd(zzcbr.zze());
            } else {
                if (iOrdinal != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                int i11 = (i10 & 8) != 0 ? 0 : i9;
                zzcbj zzcbjVarZzc = zzcbl.zzc();
                if (i11 != 0) {
                    zzcbjVarZzc.zza(i11);
                }
                zzcbiVarZzc.zzb((zzcbl) zzcbjVarZzc.zzA());
            }
            zzarm zzarmVarZzA = zzcbiVarZzc.zzA();
            j.f(zzarmVarZzA, "build(...)");
            zzbwlVarZza.zzu((zzcbs) zzarmVarZzA);
            zzajiVar.zzc(zzbwlVarZza.zza());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object zzl(GetSystemUpdateRequest getSystemUpdateRequest, c cVar) {
        return zzm(zzcap.GET, getSystemUpdateRequest.getName(), new zzaam(this, getSystemUpdateRequest, null), cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    public final Object zzm(zzcap zzcapVar, String str, b bVar, c cVar) {
        zzabi zzabiVar;
        zzaji zzajiVarZza;
        String str2;
        Object objInvoke;
        String str3;
        zzaji zzajiVar;
        Exception e3;
        if (cVar instanceof zzabi) {
            zzabiVar = (zzabi) cVar;
            int i9 = zzabiVar.zzd;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                zzabiVar.zzd = i9 - Integer.MIN_VALUE;
            } else {
                zzabiVar = new zzabi(this, cVar);
            }
        } else {
            zzabiVar = new zzabi(this, cVar);
        }
        zzabi zzabiVar2 = zzabiVar;
        Object obj = zzabiVar2.zzb;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = zzabiVar2.zzd;
        if (i10 == 0) {
            d.b(obj);
            zzajiVarZza = this.zze.zza(zzava.OEM_SYSTEM_UPDATE);
            zzj(this, zzajiVarZza, o.s0(zzcdy.API_LAYER_PUBLIC, zzcdy.API_LAYER_WIRE), zzajf.PENDING, zzcapVar, 0, 8, null);
            try {
                try {
                    zzr();
                    str2 = str;
                    try {
                        zzabiVar2.zze = str2;
                        zzabiVar2.zza = zzajiVarZza;
                        zzabiVar2.zzd = 1;
                        objInvoke = bVar.invoke(zzabiVar2);
                        if (objInvoke == obj2) {
                            return obj2;
                        }
                        str3 = str2;
                    } catch (zzbcg e10) {
                        e = e10;
                        zzajiVar = zzajiVarZza;
                        zzo(zzajiVar, zzt(e, str2));
                        throw new KotlinNothingValueException();
                    }
                } catch (Exception e11) {
                    e3 = e11;
                    zzajiVar = zzajiVarZza;
                    zzo(zzajiVar, e3);
                    throw new KotlinNothingValueException();
                }
            } catch (zzbcg e12) {
                e = e12;
                str2 = str;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            zzajiVar = (zzaji) zzabiVar2.zza;
            String str4 = zzabiVar2.zze;
            try {
                d.b(obj);
                objInvoke = obj;
                zzajiVarZza = zzajiVar;
                str3 = str4;
            } catch (zzbcg e13) {
                e = e13;
                str2 = str4;
                zzo(zzajiVar, zzt(e, str2));
                throw new KotlinNothingValueException();
            } catch (Exception e14) {
                e3 = e14;
                zzo(zzajiVar, e3);
                throw new KotlinNothingValueException();
            }
        }
        try {
            zzj(this, zzajiVarZza, o.s0(zzcdy.API_LAYER_WIRE, zzcdy.API_LAYER_PUBLIC), zzajf.SUCCESS, null, 0, 12, null);
            return objInvoke;
        } catch (zzbcg e15) {
            e = e15;
            str2 = str3;
            zzajiVar = zzajiVarZza;
            zzo(zzajiVar, zzt(e, str2));
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    public final Object zzn(zzcbo zzcboVar, b bVar, c cVar) {
        zzabj zzabjVar;
        zzaji zzajiVarZza;
        Object obj;
        zzaji zzajiVar;
        Exception e3;
        zzbcg e10;
        if (cVar instanceof zzabj) {
            zzabjVar = (zzabj) cVar;
            int i9 = zzabjVar.zzd;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                zzabjVar.zzd = i9 - Integer.MIN_VALUE;
            } else {
                zzabjVar = new zzabj(this, cVar);
            }
        } else {
            zzabjVar = new zzabj(this, cVar);
        }
        zzabj zzabjVar2 = zzabjVar;
        Object obj2 = zzabjVar2.zzb;
        Object obj3 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = zzabjVar2.zzd;
        if (i10 == 0) {
            d.b(obj2);
            zzajiVarZza = this.zze.zza(zzava.UPDATE_CONTROL_STATE);
            zzk(this, zzajiVarZza, o.s0(zzcdy.API_LAYER_PUBLIC, zzcdy.API_LAYER_WIRE), zzajf.PENDING, zzcboVar, 0, 8, null);
            try {
                zzr();
                zzabjVar2.zza = zzajiVarZza;
                zzabjVar2.zzd = 1;
                Object objInvoke = bVar.invoke(zzabjVar2);
                if (objInvoke == obj3) {
                    return obj3;
                }
                obj = objInvoke;
            } catch (zzbcg e11) {
                e10 = e11;
                zzajiVar = zzajiVarZza;
                zzp(zzajiVar, zzt(e10, null));
                throw new KotlinNothingValueException();
            } catch (Exception e12) {
                e3 = e12;
                zzajiVar = zzajiVarZza;
                zzp(zzajiVar, e3);
                throw new KotlinNothingValueException();
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            zzajiVar = (zzaji) zzabjVar2.zza;
            try {
                d.b(obj2);
                obj = obj2;
                zzajiVarZza = zzajiVar;
            } catch (zzbcg e13) {
                e10 = e13;
                zzp(zzajiVar, zzt(e10, null));
                throw new KotlinNothingValueException();
            } catch (Exception e14) {
                e3 = e14;
                zzp(zzajiVar, e3);
                throw new KotlinNothingValueException();
            }
        }
        zzk(this, zzajiVarZza, o.s0(zzcdy.API_LAYER_WIRE, zzcdy.API_LAYER_PUBLIC), zzajf.SUCCESS, null, 0, 12, null);
        return obj;
    }

    private final Void zzo(zzaji zzajiVar, Exception exc) {
        int i9;
        List listS0 = o.s0(zzcdy.API_LAYER_WIRE, zzcdy.API_LAYER_PUBLIC);
        boolean z10 = exc instanceof ApiLevelException;
        zzajf zzajfVar = zzajf.FAILURE;
        if (z10) {
            i9 = 2;
        } else if (exc instanceof DeviceNotManagedException) {
            i9 = 3;
        } else if (exc instanceof AndroidDevicePolicyAppNotInstalledException) {
            i9 = 4;
        } else if (exc instanceof AndroidDevicePolicyAppDisabledException) {
            i9 = 5;
        } else if (exc instanceof SecurityException) {
            i9 = 6;
        } else if (exc instanceof AndroidDevicePolicyAppNotUpdatedException) {
            i9 = 7;
        } else if (exc instanceof InvalidArgumentException) {
            i9 = 8;
        } else if (exc instanceof TimeoutException) {
            i9 = 9;
        } else if (exc instanceof SystemUpdateAlreadyExistsException) {
            i9 = 10;
        } else if (exc instanceof SystemUpdateNotFoundException) {
            i9 = 11;
        } else if (exc instanceof InvalidSystemUpdateStateException) {
            i9 = 14;
        } else if (exc instanceof UpdateControlStateRequiredException) {
            i9 = 15;
        } else if (exc instanceof UpdateControlStateNotFoundException) {
            i9 = 16;
        } else {
            i9 = exc instanceof InternalException ? 12 : 13;
        }
        zzj(this, zzajiVar, listS0, zzajfVar, null, i9, 4, null);
        throw exc;
    }

    private final Void zzp(zzaji zzajiVar, Exception exc) {
        int i9;
        List listS0 = o.s0(zzcdy.API_LAYER_WIRE, zzcdy.API_LAYER_PUBLIC);
        boolean z10 = exc instanceof ApiLevelException;
        zzajf zzajfVar = zzajf.FAILURE;
        if (z10) {
            i9 = 2;
        } else if (exc instanceof DeviceNotManagedException) {
            i9 = 3;
        } else if (exc instanceof AndroidDevicePolicyAppNotInstalledException) {
            i9 = 4;
        } else if (exc instanceof AndroidDevicePolicyAppDisabledException) {
            i9 = 5;
        } else if (exc instanceof SecurityException) {
            i9 = 6;
        } else if (exc instanceof AndroidDevicePolicyAppNotUpdatedException) {
            i9 = 7;
        } else if (exc instanceof InvalidArgumentException) {
            i9 = 8;
        } else if (exc instanceof TimeoutException) {
            i9 = 9;
        } else {
            i9 = exc instanceof InternalException ? 10 : 11;
        }
        zzk(this, zzajiVar, listS0, zzajfVar, null, i9, 4, null);
        throw exc;
    }

    private final y zzq() {
        return a0.a(this.zza);
    }

    private final void zzr() {
        Context context = this.zzc;
        if (!zzs(context)) {
            throw new DeviceNotManagedException(null, 1, null);
        }
        if (!zzaja.zza(context)) {
            throw new AndroidDevicePolicyAppNotInstalledException(null, 1, null);
        }
        j.g(context, "<this>");
        int applicationEnabledSetting = context.getPackageManager().getApplicationEnabledSetting("com.google.android.apps.work.clouddpc");
        if (applicationEnabledSetting != 0 && applicationEnabledSetting != 1) {
            throw new AndroidDevicePolicyAppDisabledException(null, 1, null);
        }
    }

    private static final boolean zzs(Context context) {
        Object systemService = context.getSystemService("device_policy");
        j.e(systemService, "null cannot be cast to non-null type android.app.admin.DevicePolicyManager");
        DevicePolicyManager devicePolicyManager = (DevicePolicyManager) systemService;
        List<ComponentName> activeAdmins = devicePolicyManager.getActiveAdmins();
        if (activeAdmins != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : activeAdmins) {
                if (obj != null) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (devicePolicyManager.isDeviceOwnerApp(((ComponentName) it.next()).getPackageName())) {
                        return true;
                    }
                }
            }
        }
        return devicePolicyManager.isOrganizationOwnedDeviceWithManagedProfile();
    }

    private static final Exception zzt(zzbcg zzbcgVar, String str) {
        Exception systemUpdateNotFoundException;
        String str2;
        zzbcb zzbcbVarZzb = zzbcgVar.zzb().zzb();
        if (zzbcbVarZzb != null) {
            SystemUpdateView systemUpdateView = SystemUpdateView.SYSTEM_UPDATE_VIEW_UNSPECIFIED;
            zzajf zzajfVar = zzajf.PENDING;
            int iOrdinal = zzbcbVarZzb.ordinal();
            if (iOrdinal == 3) {
                String strZzj = zzbcgVar.zzb().zzj();
                if (strZzj == null) {
                    strZzj = "Invalid argument";
                }
                return new InvalidArgumentException(strZzj, zzbcgVar);
            }
            if (iOrdinal == 4) {
                String strZzj2 = zzbcgVar.zzb().zzj();
                if (strZzj2 == null) {
                    strZzj2 = "Deadline exceeded";
                }
                return new TimeoutException(strZzj2);
            }
            if (iOrdinal == 5) {
                zzazu zzazuVarZza = zzbcgVar.zza();
                if (zzazuVarZza != null && zzazuVarZza.zzg(zzku.zzh())) {
                    String strZzj3 = zzbcgVar.zzb().zzj();
                    if (strZzj3 == null) {
                        strZzj3 = "Not found";
                    }
                    return new UpdateControlStateNotFoundException(strZzj3, zzbcgVar);
                }
                if (str == null) {
                    str = "unknown";
                }
                systemUpdateNotFoundException = new SystemUpdateNotFoundException(str, zzbcgVar);
            } else if (iOrdinal == 6) {
                if (str == null) {
                    str = "unknown";
                }
                systemUpdateNotFoundException = new SystemUpdateAlreadyExistsException(str, zzbcgVar);
            } else {
                if (iOrdinal == 7) {
                    return new SecurityException("Permission denied.", zzbcgVar);
                }
                if (iOrdinal == 9) {
                    zzazu zzazuVarZza2 = zzbcgVar.zza();
                    if (zzazuVarZza2 != null && zzazuVarZza2.zzg(zzku.zzf())) {
                        String strZzj4 = zzbcgVar.zzb().zzj();
                        if (strZzj4 == null) {
                            strZzj4 = "Invalid state transition";
                        }
                        return new InvalidSystemUpdateStateException(strZzj4, zzbcgVar);
                    }
                    zzazu zzazuVarZza3 = zzbcgVar.zza();
                    if (zzazuVarZza3 == null || !zzazuVarZza3.zzg(zzku.zzh())) {
                        return new InternalException(zzbcgVar);
                    }
                    zzazu zzazuVarZza4 = zzbcgVar.zza();
                    if (zzazuVarZza4 == null || (str2 = (String) zzazuVarZza4.zzb(zzazp.zzc("current_update_control_state", zzazu.zza))) == null) {
                        str2 = "UNKNOWN";
                    }
                    systemUpdateNotFoundException = new UpdateControlStateRequiredException(str2, zzbcgVar);
                } else if (iOrdinal == 12) {
                    return new AndroidDevicePolicyAppNotUpdatedException(zzbcgVar);
                }
            }
            return systemUpdateNotFoundException;
        }
        return new InternalException(zzbcgVar);
    }

    @Override // com.google.android.managementapi.oemsystemupdate.OemSystemUpdateClient
    public final Object createSystemUpdate(CreateSystemUpdateRequest createSystemUpdateRequest, c<? super SystemUpdate> cVar) {
        return zzm(zzcap.CREATE, createSystemUpdateRequest.getSystemUpdate().getName(), new zzaah(this, createSystemUpdateRequest, null), cVar);
    }

    @Override // com.google.android.managementapi.oemsystemupdate.OemSystemUpdateClient
    public final d0 createSystemUpdateFuture(CreateSystemUpdateRequest request) {
        j.g(request, "request");
        return a8.e.q(zzq(), new zzaai(this, request, null));
    }

    @Override // com.google.android.managementapi.oemsystemupdate.OemSystemUpdateClient
    public final Object getSystemUpdate(GetSystemUpdateRequest getSystemUpdateRequest, c<? super SystemUpdate> cVar) {
        return zzl(getSystemUpdateRequest, cVar);
    }

    @Override // com.google.android.managementapi.oemsystemupdate.OemSystemUpdateClient
    public final d0 getSystemUpdateFuture(GetSystemUpdateRequest request) {
        j.g(request, "request");
        return a8.e.q(zzq(), new zzaaj(this, request, null));
    }

    @Override // com.google.android.managementapi.oemsystemupdate.OemSystemUpdateClient
    public final Object getUpdateControlState(GetUpdateControlStateRequest getUpdateControlStateRequest, c<? super UpdateControlState> cVar) {
        return zzn(zzcbo.GET, new zzaak(this, null), cVar);
    }

    @Override // com.google.android.managementapi.oemsystemupdate.OemSystemUpdateClient
    public final d0 getUpdateControlStateFuture(GetUpdateControlStateRequest request) {
        j.g(request, "request");
        return a8.e.q(zzq(), new zzaal(this, request, null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.google.android.managementapi.oemsystemupdate.OemSystemUpdateClient
    public final Object listSystemUpdates(ListSystemUpdatesRequest listSystemUpdatesRequest, c<? super ListSystemUpdatesResponse> cVar) {
        zzaan zzaanVar;
        if (cVar instanceof zzaan) {
            zzaanVar = (zzaan) cVar;
            int i9 = zzaanVar.zzc;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                zzaanVar.zzc = i9 - Integer.MIN_VALUE;
            } else {
                zzaanVar = new zzaan(this, cVar);
            }
        } else {
            zzaanVar = new zzaan(this, cVar);
        }
        Object objZzm = zzaanVar.zza;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = zzaanVar.zzc;
        if (i10 == 0) {
            d.b(objZzm);
            zzcap zzcapVar = zzcap.LIST;
            b zzaaoVar = new zzaao(this, listSystemUpdatesRequest, null);
            zzaanVar.zzc = 1;
            objZzm = zzm(zzcapVar, null, zzaaoVar, zzaanVar);
            if (objZzm == obj) {
                return obj;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            d.b(objZzm);
        }
        j.d(objZzm);
        return objZzm;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.OemSystemUpdateClient
    public final d0 listSystemUpdatesFuture(ListSystemUpdatesRequest request) {
        j.g(request, "request");
        return a8.e.q(zzq(), new zzaap(this, request, null));
    }

    @Override // com.google.android.managementapi.oemsystemupdate.OemSystemUpdateClient
    public final Object reportSystemUpdateAborted(ReportSystemUpdateAbortedRequest reportSystemUpdateAbortedRequest, c<? super ReportSystemUpdateAbortedResponse> cVar) {
        return zzm(zzcap.REPORT_ABORTED, reportSystemUpdateAbortedRequest.getName(), new zzaaq(this, reportSystemUpdateAbortedRequest, null), cVar);
    }

    @Override // com.google.android.managementapi.oemsystemupdate.OemSystemUpdateClient
    public final d0 reportSystemUpdateAbortedFuture(ReportSystemUpdateAbortedRequest request) {
        j.g(request, "request");
        return a8.e.q(zzq(), new zzaar(this, request, null));
    }

    @Override // com.google.android.managementapi.oemsystemupdate.OemSystemUpdateClient
    public final Object reportSystemUpdateApplied(ReportSystemUpdateAppliedRequest reportSystemUpdateAppliedRequest, c<? super ReportSystemUpdateAppliedResponse> cVar) {
        return zzm(zzcap.REPORT_APPLIED, reportSystemUpdateAppliedRequest.getName(), new zzaas(this, reportSystemUpdateAppliedRequest, null), cVar);
    }

    @Override // com.google.android.managementapi.oemsystemupdate.OemSystemUpdateClient
    public final d0 reportSystemUpdateAppliedFuture(ReportSystemUpdateAppliedRequest request) {
        j.g(request, "request");
        return a8.e.q(zzq(), new zzaat(this, request, null));
    }

    @Override // com.google.android.managementapi.oemsystemupdate.OemSystemUpdateClient
    public final Object reportSystemUpdateAppliedWithOverride(ReportSystemUpdateAppliedWithOverrideRequest reportSystemUpdateAppliedWithOverrideRequest, c<? super ReportSystemUpdateAppliedWithOverrideResponse> cVar) {
        return zzm(zzcap.REPORT_APPLIED_WITH_OVERRIDE, reportSystemUpdateAppliedWithOverrideRequest.getName(), new zzaau(this, reportSystemUpdateAppliedWithOverrideRequest, null), cVar);
    }

    @Override // com.google.android.managementapi.oemsystemupdate.OemSystemUpdateClient
    public final d0 reportSystemUpdateAppliedWithOverrideFuture(ReportSystemUpdateAppliedWithOverrideRequest request) {
        j.g(request, "request");
        return a8.e.q(zzq(), new zzaav(this, request, null));
    }

    @Override // com.google.android.managementapi.oemsystemupdate.OemSystemUpdateClient
    public final Object reportSystemUpdateApplyPrevented(ReportSystemUpdateApplyPreventedRequest reportSystemUpdateApplyPreventedRequest, c<? super ReportSystemUpdateApplyPreventedResponse> cVar) {
        return zzm(zzcap.REPORT_APPLY_PREVENTED, reportSystemUpdateApplyPreventedRequest.getName(), new zzaaw(this, reportSystemUpdateApplyPreventedRequest, null), cVar);
    }

    @Override // com.google.android.managementapi.oemsystemupdate.OemSystemUpdateClient
    public final d0 reportSystemUpdateApplyPreventedFuture(ReportSystemUpdateApplyPreventedRequest request) {
        j.g(request, "request");
        return a8.e.q(zzq(), new zzaax(this, request, null));
    }

    @Override // com.google.android.managementapi.oemsystemupdate.OemSystemUpdateClient
    public final Object reportSystemUpdateDownloadPrevented(ReportSystemUpdateDownloadPreventedRequest reportSystemUpdateDownloadPreventedRequest, c<? super ReportSystemUpdateDownloadPreventedResponse> cVar) {
        return zzm(zzcap.REPORT_DOWNLOAD_PREVENTED, reportSystemUpdateDownloadPreventedRequest.getName(), new zzaay(this, reportSystemUpdateDownloadPreventedRequest, null), cVar);
    }

    @Override // com.google.android.managementapi.oemsystemupdate.OemSystemUpdateClient
    public final d0 reportSystemUpdateDownloadPreventedFuture(ReportSystemUpdateDownloadPreventedRequest request) {
        j.g(request, "request");
        return a8.e.q(zzq(), new zzaaz(this, request, null));
    }

    @Override // com.google.android.managementapi.oemsystemupdate.OemSystemUpdateClient
    public final Object reportSystemUpdateDownloaded(ReportSystemUpdateDownloadedRequest reportSystemUpdateDownloadedRequest, c<? super ReportSystemUpdateDownloadedResponse> cVar) {
        return zzm(zzcap.REPORT_DOWNLOADED, reportSystemUpdateDownloadedRequest.getName(), new zzaba(this, reportSystemUpdateDownloadedRequest, null), cVar);
    }

    @Override // com.google.android.managementapi.oemsystemupdate.OemSystemUpdateClient
    public final d0 reportSystemUpdateDownloadedFuture(ReportSystemUpdateDownloadedRequest request) {
        j.g(request, "request");
        return a8.e.q(zzq(), new zzabb(this, request, null));
    }

    @Override // com.google.android.managementapi.oemsystemupdate.OemSystemUpdateClient
    public final Object reportSystemUpdateDownloadedWithOverride(ReportSystemUpdateDownloadedWithOverrideRequest reportSystemUpdateDownloadedWithOverrideRequest, c<? super ReportSystemUpdateDownloadedWithOverrideResponse> cVar) {
        return zzm(zzcap.REPORT_DOWNLOADED_WITH_OVERRIDE, reportSystemUpdateDownloadedWithOverrideRequest.getName(), new zzabc(this, reportSystemUpdateDownloadedWithOverrideRequest, null), cVar);
    }

    @Override // com.google.android.managementapi.oemsystemupdate.OemSystemUpdateClient
    public final d0 reportSystemUpdateDownloadedWithOverrideFuture(ReportSystemUpdateDownloadedWithOverrideRequest request) {
        j.g(request, "request");
        return a8.e.q(zzq(), new zzabd(this, request, null));
    }

    @Override // com.google.android.managementapi.oemsystemupdate.OemSystemUpdateClient
    public final Object reportSystemUpdateDownloading(ReportSystemUpdateDownloadingRequest reportSystemUpdateDownloadingRequest, c<? super ReportSystemUpdateDownloadingResponse> cVar) {
        return zzm(zzcap.REPORT_DOWNLOADING, reportSystemUpdateDownloadingRequest.getName(), new zzabe(this, reportSystemUpdateDownloadingRequest, null), cVar);
    }

    @Override // com.google.android.managementapi.oemsystemupdate.OemSystemUpdateClient
    public final d0 reportSystemUpdateDownloadingFuture(ReportSystemUpdateDownloadingRequest request) {
        j.g(request, "request");
        return a8.e.q(zzq(), new zzabf(this, request, null));
    }

    @Override // com.google.android.managementapi.oemsystemupdate.OemSystemUpdateClient
    public final Object reportSystemUpdateDownloadingWithOverride(ReportSystemUpdateDownloadingWithOverrideRequest reportSystemUpdateDownloadingWithOverrideRequest, c<? super ReportSystemUpdateDownloadingWithOverrideResponse> cVar) {
        return zzm(zzcap.REPORT_DOWNLOADING_WITH_OVERRIDE, reportSystemUpdateDownloadingWithOverrideRequest.getName(), new zzabg(this, reportSystemUpdateDownloadingWithOverrideRequest, null), cVar);
    }

    @Override // com.google.android.managementapi.oemsystemupdate.OemSystemUpdateClient
    public final d0 reportSystemUpdateDownloadingWithOverrideFuture(ReportSystemUpdateDownloadingWithOverrideRequest request) {
        j.g(request, "request");
        return a8.e.q(zzq(), new zzabh(this, request, null));
    }

    @Override // com.google.android.managementapi.oemsystemupdate.OemSystemUpdateClient
    public final Object updateUpdateControlState(UpdateUpdateControlStateRequest updateUpdateControlStateRequest, c<? super UpdateControlState> cVar) {
        return zzn(zzcbo.UPDATE, new zzabk(this, updateUpdateControlStateRequest, null), cVar);
    }

    @Override // com.google.android.managementapi.oemsystemupdate.OemSystemUpdateClient
    public final d0 updateUpdateControlStateFuture(UpdateUpdateControlStateRequest request) {
        j.g(request, "request");
        return a8.e.q(zzq(), new zzabl(this, request, null));
    }
}
