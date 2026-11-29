package com.google.android.gms.internal.amapi;

import android.content.Context;
import com.google.android.managementapi.oemsystemupdate.OemSystemUpdateHandler;
import com.google.android.managementapi.oemsystemupdate.model.GetUpdateControlStateRequest;
import com.google.android.managementapi.oemsystemupdate.model.ListPendingSystemUpdatesRequest;
import com.google.android.managementapi.oemsystemupdate.model.ListPendingSystemUpdatesResponse;
import com.google.android.managementapi.oemsystemupdate.model.NotifySystemUpdatesChangedRequest;
import com.google.android.managementapi.oemsystemupdate.model.NotifySystemUpdatesChangedResponse;
import com.google.android.managementapi.oemsystemupdate.model.SystemUpdate;
import com.google.android.managementapi.oemsystemupdate.model.UpdateControlState;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.u6;
import com.google.common.collect.x2;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.c;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final class zzacb extends zzaih {
    private final OemSystemUpdateHandler zza;
    private final zzajm zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzacb(Context appContext, OemSystemUpdateHandler oemSystemUpdateHandler, zzajm firelogFlowLoggerFactory) {
        super(null, 1, null);
        j.g(appContext, "appContext");
        j.g(oemSystemUpdateHandler, "oemSystemUpdateHandler");
        j.g(firelogFlowLoggerFactory, "firelogFlowLoggerFactory");
        this.zza = oemSystemUpdateHandler;
        this.zzb = firelogFlowLoggerFactory;
    }

    public static /* synthetic */ void zze(zzacb zzacbVar, zzaji zzajiVar, zzajf zzajfVar, zzcap zzcapVar, int i9, zzcdy zzcdyVar, int i10, Object obj) {
        zzcdy value = zzcdy.API_LAYER_WIRE;
        zzbwl zzbwlVarZza = zzbwk.zza(zzbxb.zzc());
        zzbwlVarZza.zzn(zzcei.OEM_SYSTEM_UPDATE_EVENT);
        zzcaj builder = zzcat.zzc();
        j.g(builder, "builder");
        j.g(value, "value");
        builder.zza(value);
        zzajf zzajfVar2 = zzajf.PENDING;
        int iOrdinal = zzajfVar.ordinal();
        if (iOrdinal == 0) {
            if ((i10 & 2) != 0) {
                zzcapVar = null;
            }
            zzcan builder2 = zzcaq.zzc();
            j.g(builder2, "builder");
            if (zzcapVar != null) {
                builder2.zza(zzcapVar);
            }
            zzarm zzarmVarZzA = builder2.zzA();
            j.f(zzarmVarZzA, "build(...)");
            builder.zzc((zzcaq) zzarmVarZzA);
        } else if (iOrdinal == 1) {
            zzcar builder3 = zzcas.zzc();
            j.g(builder3, "builder");
            zzarm zzarmVarZzA2 = builder3.zzA();
            j.f(zzarmVarZzA2, "build(...)");
            builder.zzd((zzcas) zzarmVarZzA2);
        } else {
            if (iOrdinal != 2) {
                throw new NoWhenBranchMatchedException();
            }
            zzcak builder4 = zzcam.zzc();
            j.g(builder4, "builder");
            zzarm zzarmVarZzA3 = builder4.zzA();
            j.f(zzarmVarZzA3, "build(...)");
            builder.zzb((zzcam) zzarmVarZzA3);
        }
        zzarm zzarmVarZzA4 = builder.zzA();
        j.f(zzarmVarZzA4, "build(...)");
        zzbwlVarZza.zzs((zzcat) zzarmVarZzA4);
        zzajiVar.zzc(zzbwlVarZza.zza());
    }

    public static /* synthetic */ void zzf(zzacb zzacbVar, zzaji zzajiVar, zzajf zzajfVar, zzcbo zzcboVar, int i9, zzcdy zzcdyVar, int i10, Object obj) {
        zzcdy value = zzcdy.API_LAYER_WIRE;
        zzbwl zzbwlVarZza = zzbwk.zza(zzbxb.zzc());
        zzbwlVarZza.zzn(zzcei.OEM_SYSTEM_UPDATE_EVENT);
        zzcbi builder = zzcbs.zzc();
        j.g(builder, "builder");
        j.g(value, "value");
        builder.zza(value);
        zzajf zzajfVar2 = zzajf.PENDING;
        int iOrdinal = zzajfVar.ordinal();
        if (iOrdinal == 0) {
            if ((i10 & 2) != 0) {
                zzcboVar = null;
            }
            zzcbm builder2 = zzcbp.zzc();
            j.g(builder2, "builder");
            if (zzcboVar != null) {
                builder2.zza(zzcboVar);
            }
            zzarm zzarmVarZzA = builder2.zzA();
            j.f(zzarmVarZzA, "build(...)");
            builder.zzc((zzcbp) zzarmVarZzA);
        } else if (iOrdinal == 1) {
            zzcbq builder3 = zzcbr.zzc();
            j.g(builder3, "builder");
            zzarm zzarmVarZzA2 = builder3.zzA();
            j.f(zzarmVarZzA2, "build(...)");
            builder.zzd((zzcbr) zzarmVarZzA2);
        } else {
            if (iOrdinal != 2) {
                throw new NoWhenBranchMatchedException();
            }
            zzcbj builder4 = zzcbl.zzc();
            j.g(builder4, "builder");
            zzarm zzarmVarZzA3 = builder4.zzA();
            j.f(zzarmVarZzA3, "build(...)");
            builder.zzb((zzcbl) zzarmVarZzA3);
        }
        zzarm zzarmVarZzA4 = builder.zzA();
        j.f(zzarmVarZzA4, "build(...)");
        zzbwlVarZza.zzu((zzcbs) zzarmVarZzA4);
        zzajiVar.zzc(zzbwlVarZza.zza());
    }

    @Override // com.google.android.gms.internal.amapi.zzaih
    public final Object zza(zzaew zzaewVar, c cVar) throws Exception {
        zzaji zzajiVarZza;
        if (zzaewVar.zze()) {
            zzajm zzajmVar = this.zzb;
            zzavb zzavbVarZzd = zzaewVar.zzd();
            j.f(zzavbVarZzd, "getFlowData(...)");
            zzajiVarZza = zzajmVar.zzb(zzavbVarZzd);
        } else {
            zzajiVarZza = this.zzb.zza(zzava.UPDATE_CONTROL_STATE);
        }
        try {
            zzf(this, zzajiVarZza, zzajf.PENDING, zzcbo.OEM_GET, 0, null, 12, null);
            OemSystemUpdateHandler oemSystemUpdateHandler = this.zza;
            Object objConvert = zzabn.zza.reverse().convert(zzaewVar);
            if (objConvert == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            GetUpdateControlStateRequest getUpdateControlStateRequestBuild = GetUpdateControlStateRequest.builder().build();
            j.f(getUpdateControlStateRequestBuild, "convertGetUpdateControlStateRequest(...)");
            UpdateControlState updateControlState = oemSystemUpdateHandler.getUpdateControlState(getUpdateControlStateRequestBuild);
            zzf(this, zzajiVarZza, zzajf.SUCCESS, null, 0, null, 14, null);
            j.g(updateControlState, "<this>");
            zzadw zzadwVarZze = zzacd.zze(updateControlState);
            j.f(zzadwVarZze, "convertUpdateControlState(...)");
            zzaiw zzaiwVarZza = zzaiv.zza(zzaiu.zzb());
            zzaiwVarZza.zzb(zzadwVarZze);
            return zzaiwVarZza.zza();
        } catch (Exception e3) {
            zzf(this, zzajiVarZza, zzajf.FAILURE, null, 0, null, 14, null);
            throw e3;
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzaih
    public final Object zzc(zzaff zzaffVar, c cVar) throws Exception {
        zzaji zzajiVarZza;
        if (zzaffVar.zze()) {
            zzajm zzajmVar = this.zzb;
            zzavb zzavbVarZzd = zzaffVar.zzd();
            j.f(zzavbVarZzd, "getFlowData(...)");
            zzajiVarZza = zzajmVar.zzb(zzavbVarZzd);
        } else {
            zzajiVarZza = this.zzb.zza(zzava.OEM_SYSTEM_UPDATE);
        }
        try {
            zze(this, zzajiVarZza, zzajf.PENDING, zzcap.LIST_PENDING_SYSTEM_UPDATES, 0, null, 12, null);
            OemSystemUpdateHandler oemSystemUpdateHandler = this.zza;
            Object objConvert = zzabo.zza.reverse().convert(zzaffVar);
            if (objConvert == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            ListPendingSystemUpdatesRequest listPendingSystemUpdatesRequestBuild = ListPendingSystemUpdatesRequest.builder().build();
            j.f(listPendingSystemUpdatesRequestBuild, "convertListPendingSystemUpdatesRequest(...)");
            ListPendingSystemUpdatesResponse listPendingSystemUpdatesResponseListPendingSystemUpdates = oemSystemUpdateHandler.listPendingSystemUpdates(listPendingSystemUpdatesRequestBuild);
            zze(this, zzajiVarZza, zzajf.SUCCESS, null, 0, null, 14, null);
            j.g(listPendingSystemUpdatesResponseListPendingSystemUpdates, "<this>");
            zzacm zzacmVarZza = zzacn.zza();
            ImmutableList<SystemUpdate> systemUpdates = listPendingSystemUpdatesResponseListPendingSystemUpdates.getSystemUpdates();
            u6.o(4, "initialCapacity");
            Object[] objArrCopyOf = new Object[4];
            int size = systemUpdates.size();
            int i9 = 0;
            int i10 = 0;
            while (i9 < size) {
                zzadt zzadtVarZzd = zzacd.zzd(systemUpdates.get(i9));
                zzadtVarZzd.getClass();
                int i11 = i10 + 1;
                int iC = x2.c(objArrCopyOf.length, i11);
                if (iC > objArrCopyOf.length) {
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, iC);
                }
                objArrCopyOf[i10] = zzadtVarZzd;
                i9++;
                i10 = i11;
            }
            zzacmVarZza.zza(ImmutableList.asImmutableList(objArrCopyOf, i10));
            zzacn zzacnVar = (zzacn) zzacmVarZza.zzA();
            j.f(zzacnVar, "convertListPendingSystemUpdatesResponse(...)");
            Object objConvert2 = zzabp.zza.convert(zzacnVar);
            if (objConvert2 != null) {
                return (zzafi) objConvert2;
            }
            throw new IllegalArgumentException("Required value was null.");
        } catch (Exception e3) {
            zze(this, zzajiVarZza, zzajf.FAILURE, null, 0, null, 14, null);
            throw e3;
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzaih
    public final Object zzd(zzafr zzafrVar, c cVar) throws Exception {
        zzaji zzajiVarZza;
        if (zzafrVar.zzh()) {
            zzajm zzajmVar = this.zzb;
            zzavb zzavbVarZzd = zzafrVar.zzd();
            j.f(zzavbVarZzd, "getFlowData(...)");
            zzajiVarZza = zzajmVar.zzb(zzavbVarZzd);
        } else {
            zzajiVarZza = this.zzb.zza(zzava.OEM_SYSTEM_UPDATE);
        }
        try {
            zze(this, zzajiVarZza, zzajf.PENDING, zzcap.NOTIFY_SYSTEM_UPDATES_CHANGED, 0, null, 12, null);
            OemSystemUpdateHandler oemSystemUpdateHandler = this.zza;
            Object objConvert = zzabq.zza.reverse().convert(zzafrVar);
            if (objConvert == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            NotifySystemUpdatesChangedRequest.Builder builder = NotifySystemUpdatesChangedRequest.builder();
            List listZzc = ((zzacp) objConvert).zzc();
            u6.o(4, "initialCapacity");
            Object[] objArrCopyOf = new Object[4];
            Iterator it = listZzc.iterator();
            int i9 = 0;
            while (it.hasNext()) {
                SystemUpdate systemUpdateZza = zzace.zza((zzadt) it.next());
                systemUpdateZza.getClass();
                int i10 = i9 + 1;
                int iC = x2.c(objArrCopyOf.length, i10);
                if (iC > objArrCopyOf.length) {
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, iC);
                }
                objArrCopyOf[i9] = systemUpdateZza;
                i9 = i10;
            }
            builder.setSystemUpdates(ImmutableList.asImmutableList(objArrCopyOf, i9));
            NotifySystemUpdatesChangedRequest notifySystemUpdatesChangedRequestBuild = builder.build();
            j.f(notifySystemUpdatesChangedRequestBuild, "convertNotifySystemUpdatesChangedRequest(...)");
            NotifySystemUpdatesChangedResponse notifySystemUpdatesChangedResponseOnSystemUpdatesChanged = oemSystemUpdateHandler.onSystemUpdatesChanged(notifySystemUpdatesChangedRequestBuild);
            zze(this, zzajiVarZza, zzajf.SUCCESS, null, 0, null, 14, null);
            j.g(notifySystemUpdatesChangedResponseOnSystemUpdatesChanged, "<this>");
            zzacr zzacrVar = (zzacr) zzacr.zza().zzA();
            j.f(zzacrVar, "convertNotifySystemUpdatesChangedResponse(...)");
            Object objConvert2 = zzabr.zza.convert(zzacrVar);
            if (objConvert2 != null) {
                return (zzafu) objConvert2;
            }
            throw new IllegalArgumentException("Required value was null.");
        } catch (Exception e3) {
            zze(this, zzajiVarZza, zzajf.FAILURE, null, 0, null, 14, null);
            throw e3;
        }
    }
}
