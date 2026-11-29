package com.google.android.gms.internal.amapi;

import android.content.Context;
import com.google.android.managementapi.common.model.Role$RoleType;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.u6;
import com.google.common.collect.x2;
import d5.a;
import g5.g;
import java.util.Arrays;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.c;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final class zzft extends zzgj {
    private static final zzajh zza = zzajg.zza("AppRolesListenerService");
    private final a zzb;
    private final zzajm zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzft(Context context, a appRolesListener, zzajm firelogFlowLoggerFactory) {
        super(null, 1, null);
        j.g(context, "context");
        j.g(appRolesListener, "appRolesListener");
        j.g(firelogFlowLoggerFactory, "firelogFlowLoggerFactory");
        this.zzc = firelogFlowLoggerFactory;
    }

    private static final void zzc(zzaji zzajiVar, zzcdy value, zzajf zzajfVar, List list, zzcch value2) {
        zzcce builder = zzcco.zzd();
        j.g(builder, "builder");
        j.g(value, "value");
        builder.zzc(value);
        List listZza = builder.zza();
        j.f(listZza, "getRolesList(...)");
        new zzaui(listZza);
        List values = list;
        j.g(values, "values");
        builder.zzb(values);
        zzajf zzajfVar2 = zzajf.PENDING;
        int iOrdinal = zzajfVar.ordinal();
        if (iOrdinal == 0) {
            zzccj builder2 = zzcck.zzc();
            j.g(builder2, "builder");
            zzarm zzarmVarZzA = builder2.zzA();
            j.f(zzarmVarZzA, "build(...)");
            builder.zze((zzcck) zzarmVarZzA);
        } else if (iOrdinal == 1) {
            zzccl builder3 = zzccm.zzc();
            j.g(builder3, "builder");
            zzarm zzarmVarZzA2 = builder3.zzA();
            j.f(zzarmVarZzA2, "build(...)");
            builder.zzf((zzccm) zzarmVarZzA2);
        } else {
            if (iOrdinal != 2) {
                throw new NoWhenBranchMatchedException();
            }
            zzccf builder4 = zzcci.zzc();
            j.g(builder4, "builder");
            if (value2 == null) {
                value2 = zzcch.FAILURE_REASON_UNSPECIFIED;
            }
            j.g(value2, "value");
            builder4.zza(value2);
            zzarm zzarmVarZzA3 = builder4.zzA();
            j.f(zzarmVarZzA3, "build(...)");
            builder.zzd((zzcci) zzarmVarZzA3);
        }
        zzarm zzarmVarZzA4 = builder.zzA();
        j.f(zzarmVarZzA4, "build(...)");
        zzbwl zzbwlVarZza = zzbwk.zza(zzbxb.zzc());
        zzbwlVarZza.zzn(zzcei.APP_ROLES_EVENT);
        zzbwlVarZza.zze((zzcco) zzarmVarZzA4);
        zzajiVar.zzc(zzbwlVarZza.zza());
    }

    @Override // com.google.android.gms.internal.amapi.zzgj
    public final Object zza(zzgl zzglVar, c cVar) {
        j.g(zzglVar, "<this>");
        Object objConvert = zzfu.zza.reverse().convert(zzglVar);
        j.d(objConvert);
        zzgd zzgdVar = (zzgd) objConvert;
        List listZzc = zzgdVar.zzc();
        j.f(listZzc, "getRolesList(...)");
        zzavb zzavbVarZzd = zzglVar.zzd();
        j.f(zzavbVarZzd, "getFlowData(...)");
        zzaji zzajiVarZzb = this.zzc.zzb(zzavbVarZzd);
        zzc(zzajiVarZzb, zzcdy.API_LAYER_WIRE, zzajf.SUCCESS, listZzc, null);
        try {
            zzc(zzajiVarZzb, zzcdy.API_LAYER_PUBLIC, zzajf.PENDING, listZzc, null);
            if (ImmutableList.of() == null) {
                throw new NullPointerException("Null roles");
            }
            List<zzlk> listZzc2 = zzgdVar.zzc();
            u6.o(4, "initialCapacity");
            Object[] objArrCopyOf = new Object[4];
            int i9 = 0;
            for (zzlk zzlkVar : listZzc2) {
                Role$RoleType role$RoleType = Role$RoleType.ROLE_TYPE_UNSPECIFIED;
                if (role$RoleType == null) {
                    throw new NullPointerException("Null roleType");
                }
                switch (zzlkVar.zzb().ordinal()) {
                    case 1:
                        role$RoleType = Role$RoleType.COMPANION_APP;
                        break;
                    case 2:
                        role$RoleType = Role$RoleType.MOBILE_THREAT_DEFENSE_ENDPOINT_DETECTION_RESPONSE;
                        break;
                    case 3:
                        role$RoleType = Role$RoleType.IDENTITY_PROVIDER;
                        break;
                    case 4:
                        role$RoleType = Role$RoleType.SECURITY_TOOL;
                        break;
                    case 5:
                        role$RoleType = Role$RoleType.DEVICE_POLICY_CONTROLLER;
                        break;
                    case 6:
                        role$RoleType = Role$RoleType.KIOSK;
                        break;
                    case 7:
                        role$RoleType = Role$RoleType.SYSTEM_HEALTH_MONITORING;
                        break;
                }
                if (role$RoleType == null) {
                    throw new NullPointerException("Null roleType");
                }
                g gVar = new g(role$RoleType);
                int i10 = i9 + 1;
                int iC = x2.c(objArrCopyOf.length, i10);
                if (iC > objArrCopyOf.length) {
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, iC);
                }
                objArrCopyOf[i9] = gVar;
                i9 = i10;
            }
            if (ImmutableList.copyOf((Iterable) ImmutableList.asImmutableList(objArrCopyOf, i9)) != null) {
                throw null;
            }
            throw new NullPointerException("Null roles");
        } catch (Exception e3) {
            zza.zze("AppRolesListener.onAppRolesSet failed", e3);
            zzc(zzajiVarZzb, zzcdy.API_LAYER_PUBLIC, zzajf.FAILURE, listZzc, zzcch.APP_ROLES_LISTENER_ON_APP_ROLES_SET_EXCEPTION);
            zzgf zzgfVar = (zzgf) zzgf.zza().zzA();
            j.f(zzgfVar, "convertAppRolesSetResponse(...)");
            Object objConvert2 = zzfv.zza.convert(zzgfVar);
            j.d(objConvert2);
            return (zzgn) objConvert2;
        }
    }
}
