package com.google.android.gms.internal.amapi;

import ag.e;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import androidx.appcompat.widget.c0;
import com.google.android.managementapi.common.exceptions.InternalException;
import com.google.android.managementapi.device.model.ApplicationReport$ApplicationSource;
import com.google.android.managementapi.device.model.Device$ManagementMode;
import com.google.android.managementapi.device.model.Device$Ownership;
import com.google.android.managementapi.device.model.Device$WorkProfileState;
import com.google.android.managementapi.device.model.DeviceSettings$EncryptionStatus;
import com.google.android.managementapi.device.model.DeviceSettings$GooglePlayProtectVerifyAppsState;
import com.google.android.managementapi.device.model.DeviceSettings$ScreenLockComplexity;
import com.google.android.managementapi.device.model.NetworkInfo$NetworkParams$NetworkTransport;
import com.google.android.managementapi.device.model.NetworkInfo$NetworkParams$PrivateDnsState;
import com.google.android.managementapi.device.model.NetworkInfo$NetworkParams$WifiSecurityLevel;
import com.google.android.managementapi.device.model.SoftwareInfo$SystemUpdateInfo$UpdateStatus;
import com.google.android.managementapi.environment.exception.AndroidDevicePolicyAppDisabledException;
import com.google.android.managementapi.environment.exception.AndroidDevicePolicyAppNotInstalledException;
import com.google.android.managementapi.environment.exception.AndroidDevicePolicyAppNotUpdatedException;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.u6;
import com.google.common.collect.x2;
import com.google.common.util.concurrent.d0;
import d8.q;
import h5.a;
import h5.h;
import h5.i;
import h5.k;
import h5.p;
import h5.v;
import h5.w;
import h5.x;
import h5.y;
import java.time.Instant;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeoutException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.o;
import kotlin.coroutines.c;
import kotlin.d;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.g0;
import kotlinx.coroutines.u;
import ta.b;

/* JADX INFO: loaded from: classes.dex */
public final class zzmc {
    private static final zzajh zza = zzajg.zza("AndroidDeviceManagementApiDeviceClient");
    private static final List zzb = o.s0(zzcdy.API_LAYER_WIRE, zzcdy.API_LAYER_PUBLIC);
    private final Context zzc;
    private final u zzd;
    private final zzqk zze;
    private final zzajm zzf;

    public zzmc(Context context) {
        j.g(context, "context");
        int i9 = zzajd.zza;
        ComponentName componentName = new ComponentName("com.google.android.apps.work.clouddpc", "com.google.android.apps.work.clouddpc.vanilla.deviceposture.services.DevicePostureEndpointService");
        zzapd zzapdVarZzc = zzape.zzc();
        zzaoy zzaoyVarZzd = zzapc.zzd();
        zzaoyVarZzd.zzb("com.google.android.managementapi.device.proto.wire.ClientDeviceHandler");
        zzaoyVarZzd.zza(zzajd.zze());
        zzapdVarZzc.zza(ImmutableSet.of(zzaoyVarZzd.zzd()));
        zzavn channel = zzajd.zza(context, componentName, zzapdVarZzc.zzc());
        zzajm zzajmVar = new zzajm(context, null, 2, null);
        e dispatcher = g0.f11138a;
        j.g(channel, "channel");
        j.g(dispatcher, "dispatcher");
        this.zzc = context;
        this.zzf = zzajmVar;
        this.zzd = dispatcher;
        zzavm DEFAULT = zzavm.zza;
        j.f(DEFAULT, "DEFAULT");
        this.zze = new zzqk(channel, DEFAULT);
    }

    public static /* synthetic */ void zza(zzmc zzmcVar, zzaji zzajiVar, Iterable iterable, zzajf zzajfVar, zzbxi zzbxiVar, zzbyw zzbywVar, int i9, Object obj) {
        if ((i9 & 4) != 0) {
            zzccq zzccqVarZza = zzccp.zza(zzbxi.zzc());
            zzccqVarZza.zzb(zzbxg.DEVICE_REQUEST_FAILURE_REASON_UNSPECIFIED);
            zzbxiVar = zzccqVarZza.zza();
        }
        if ((i9 & 8) != 0) {
            zzbywVar = null;
        }
        zzb(zzajiVar, iterable, zzajfVar, zzbxiVar, zzbywVar);
    }

    private static final void zzb(zzaji zzajiVar, Iterable iterable, zzajf zzajfVar, zzbxi value, zzbyw zzbywVar) {
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            zzcdy value2 = (zzcdy) it.next();
            zzbwl zzbwlVarZza = zzbwk.zza(zzbxb.zzc());
            zzbwlVarZza.zzn(zzcei.DEVICE_REQUEST_EVENT);
            zzbxe builder = zzbxn.zzc();
            j.g(builder, "builder");
            j.g(value2, "value");
            builder.zza(value2);
            zzajf zzajfVar2 = zzajf.PENDING;
            int iOrdinal = zzajfVar.ordinal();
            if (iOrdinal == 0) {
                zzbxj builder2 = zzbxk.zzc();
                j.g(builder2, "builder");
                zzarm zzarmVarZzA = builder2.zzA();
                j.f(zzarmVarZzA, "build(...)");
                builder.zzc((zzbxk) zzarmVarZzA);
            } else if (iOrdinal == 1) {
                zzbxl builder3 = zzbxm.zzc();
                j.g(builder3, "builder");
                zzarm zzarmVarZzA2 = builder3.zzA();
                j.f(zzarmVarZzA2, "build(...)");
                builder.zzd((zzbxm) zzarmVarZzA2);
            } else {
                if (iOrdinal != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                j.g(value, "value");
                builder.zzb(value);
            }
            zzarm zzarmVarZzA3 = builder.zzA();
            j.f(zzarmVarZzA3, "build(...)");
            zzbwlVarZza.zzl((zzbxn) zzarmVarZzA3);
            if (value2 == zzcdy.API_LAYER_WIRE && zzbywVar != null) {
                zzbwlVarZza.zzq(zzbywVar);
            }
            zzajiVar.zzc(zzbwlVarZza.zza());
        }
    }

    public final d0 getDevice(a request) {
        j.g(request, "request");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public final Object getDeviceAwait(a aVar, c<? super w> cVar) throws AndroidDevicePolicyAppNotInstalledException, InternalException, TimeoutException, AndroidDevicePolicyAppNotUpdatedException, AndroidDevicePolicyAppDisabledException {
        zzmb zzmbVar;
        zzaji zzajiVar;
        Device$ManagementMode device$ManagementMode;
        DeviceSettings$ScreenLockComplexity deviceSettings$ScreenLockComplexity;
        DeviceSettings$EncryptionStatus deviceSettings$EncryptionStatus;
        DeviceSettings$GooglePlayProtectVerifyAppsState deviceSettings$GooglePlayProtectVerifyAppsState;
        NetworkInfo$NetworkParams$WifiSecurityLevel networkInfo$NetworkParams$WifiSecurityLevel;
        NetworkInfo$NetworkParams$NetworkTransport networkInfo$NetworkParams$NetworkTransport;
        SoftwareInfo$SystemUpdateInfo$UpdateStatus softwareInfo$SystemUpdateInfo$UpdateStatus;
        ApplicationReport$ApplicationSource applicationReport$ApplicationSource;
        String str = "initialCapacity";
        if (cVar instanceof zzmb) {
            zzmbVar = (zzmb) cVar;
            int i9 = zzmbVar.zzd;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                zzmbVar.zzd = i9 - Integer.MIN_VALUE;
            } else {
                zzmbVar = new zzmb(this, cVar);
            }
        } else {
            zzmbVar = new zzmb(this, cVar);
        }
        Object obj = zzmbVar.zzb;
        v6.a.s();
        int i10 = zzmbVar.zzd;
        if (i10 == 0) {
            d.b(obj);
            zzaji zzajiVarZza = this.zzf.zza(zzava.GET_DEVICE);
            zzcdy zzcdyVar = zzcdy.API_LAYER_PUBLIC;
            List listE = o9.e.E(zzcdyVar);
            zzajf zzajfVar = zzajf.PENDING;
            zza(this, zzajiVarZza, listE, zzajfVar, null, null, 12, null);
            try {
                this.zzc.getPackageManager().getPackageInfo("com.google.android.apps.work.clouddpc", 0);
                zzajh zzajhVar = zza;
                zzajhVar.zzb("verified clouddpcInstalled");
                int applicationEnabledSetting = this.zzc.getPackageManager().getApplicationEnabledSetting("com.google.android.apps.work.clouddpc");
                if (applicationEnabledSetting != 0 && applicationEnabledSetting != 1) {
                    List listE2 = o9.e.E(zzcdyVar);
                    zzajf zzajfVar2 = zzajf.FAILURE;
                    zzccq zzccqVarZza = zzccp.zza(zzbxi.zzc());
                    zzccqVarZza.zzb(zzbxg.DEVICE_REQUEST_FAILURE_REASON_CLOUDDPC_NOT_ENABLED);
                    zza(this, zzajiVarZza, listE2, zzajfVar2, zzccqVarZza.zza(), null, 8, null);
                    throw new AndroidDevicePolicyAppDisabledException(null, 1, null);
                }
                zzajhVar.zzb("verified clouddpcEnabled");
                try {
                    zza(this, zzajiVarZza, o9.e.E(zzcdy.API_LAYER_WIRE), zzajfVar, null, null, 12, null);
                    j.g(aVar, "<this>");
                    throw null;
                } catch (zzbcg e3) {
                    e = e3;
                    zzajiVar = zzajiVarZza;
                }
            } catch (PackageManager.NameNotFoundException e10) {
                List listE3 = o9.e.E(zzcdy.API_LAYER_PUBLIC);
                zzajf zzajfVar3 = zzajf.FAILURE;
                zzccq zzccqVarZza2 = zzccp.zza(zzbxi.zzc());
                zzccqVarZza2.zzb(zzbxg.DEVICE_REQUEST_FAILURE_REASON_CLOUDDPC_NOT_INSTALLED);
                zza(this, zzajiVarZza, listE3, zzajfVar3, zzccqVarZza2.zza(), null, 8, null);
                throw new AndroidDevicePolicyAppNotInstalledException(e10);
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            zzajiVar = (zzaji) zzmbVar.zza;
            try {
                d.b(obj);
                zzqs zzqsVar = (zzqs) obj;
                j.g(zzqsVar, "<this>");
                Object objConvert = zznn.zza.reverse().convert(zzqsVar);
                j.d(objConvert);
                zzot zzotVar = (zzot) objConvert;
                v vVarA = w.a();
                List<zzoo> listZzy = zzotVar.zzy();
                int i11 = 4;
                u6.o(4, "initialCapacity");
                Object[] objArrCopyOf = new Object[4];
                int i12 = 0;
                boolean z10 = false;
                for (zzoo zzooVar : listZzy) {
                    q qVarA = h5.u.a();
                    qVarA.y(zzooVar.zzo());
                    qVarA.E(zzooVar.zzp());
                    qVarA.s(Long.valueOf(zzooVar.zza()));
                    qVarA.C(ImmutableList.copyOf((Collection) zzooVar.zzq()));
                    Instant instantZzc = zzmd.zzc(zzooVar.zzm());
                    if (instantZzc == null) {
                        throw new NullPointerException("Null lastUpdateTime");
                    }
                    qVarA.f8533i = instantZzc;
                    qVarA.p(zzooVar.zzn());
                    int iOrdinal = zzooVar.zzb().ordinal();
                    if (iOrdinal == 1) {
                        applicationReport$ApplicationSource = ApplicationReport$ApplicationSource.SYSTEM_APP_FACTORY_VERSION;
                    } else if (iOrdinal != 2) {
                        applicationReport$ApplicationSource = iOrdinal != 3 ? ApplicationReport$ApplicationSource.APPLICATION_SOURCE_UNSPECIFIED : ApplicationReport$ApplicationSource.INSTALLED_FROM_PLAY_STORE;
                    } else {
                        applicationReport$ApplicationSource = ApplicationReport$ApplicationSource.SYSTEM_APP_UPDATED_VERSION;
                    }
                    if (applicationReport$ApplicationSource == null) {
                        throw new NullPointerException("Null applicationSource");
                    }
                    qVarA.f8537m = applicationReport$ApplicationSource;
                    if (zzooVar.zzK()) {
                        qVarA.z(zzmd.zza(zzooVar.zzj()));
                    }
                    if (zzooVar.zzM()) {
                        qVarA.F(zzmd.zza(zzooVar.zzl()));
                    }
                    if (zzooVar.zzJ()) {
                        qVarA.t(zzmd.zza(zzooVar.zzi()));
                    }
                    if (zzooVar.zzL()) {
                        qVarA.D(zzmd.zza(zzooVar.zzk()));
                    }
                    if (zzooVar.zzI()) {
                        qVarA.r(zzmd.zza(zzooVar.zzh()));
                    }
                    if (zzooVar.zzG()) {
                        qVarA.q(zzmd.zza(zzooVar.zzg()));
                    }
                    if (zzooVar.zzF()) {
                        qVarA.i(zzmd.zza(zzooVar.zze()));
                    }
                    h5.u uVarD = qVarA.d();
                    int iC = x2.c(objArrCopyOf.length, i12 + 1);
                    if (iC > objArrCopyOf.length || z10) {
                        objArrCopyOf = Arrays.copyOf(objArrCopyOf, iC);
                        z10 = false;
                    }
                    objArrCopyOf[i12] = uVarD;
                    i12++;
                }
                vVarA.b(ImmutableList.asImmutableList(objArrCopyOf, i12));
                int iOrdinal2 = zzotVar.zzc().ordinal();
                Device$Ownership device$Ownership = iOrdinal2 != 1 ? iOrdinal2 != 2 ? Device$Ownership.OWNERSHIP_UNSPECIFIED : Device$Ownership.PERSONALLY_OWNED : Device$Ownership.COMPANY_OWNED;
                if (device$Ownership == null) {
                    throw new NullPointerException("Null ownership");
                }
                vVarA.f9446k = device$Ownership;
                int iOrdinal3 = zzotVar.zzb().ordinal();
                if (iOrdinal3 == 1) {
                    device$ManagementMode = Device$ManagementMode.DEVICE_OWNER;
                } else if (iOrdinal3 != 2) {
                    device$ManagementMode = iOrdinal3 != 3 ? Device$ManagementMode.MANAGEMENT_MODE_UNSPECIFIED : Device$ManagementMode.UNMANAGED;
                } else {
                    device$ManagementMode = Device$ManagementMode.PROFILE_OWNER;
                }
                if (device$ManagementMode == null) {
                    throw new NullPointerException("Null managementMode");
                }
                vVarA.f9448m = device$ManagementMode;
                vVarA.h(zzotVar.zzw());
                int iOrdinal4 = zzotVar.zzd().ordinal();
                Device$WorkProfileState device$WorkProfileState = iOrdinal4 != 1 ? iOrdinal4 != 2 ? Device$WorkProfileState.WORK_PROFILE_STATE_UNSPECIFIED : Device$WorkProfileState.WORK_PROFILE_NOT_PRESENT : Device$WorkProfileState.WORK_PROFILE_PRESENT;
                if (device$WorkProfileState == null) {
                    throw new NullPointerException("Null workProfileState");
                }
                vVarA.f9452q = device$WorkProfileState;
                vVarA.s(zzotVar.zzx());
                if (zzotVar.zzah()) {
                    zzqg zzqgVarZzv = zzotVar.zzv();
                    h5.j jVarA = k.a();
                    jVarA.h(zzqgVarZzv.zzq());
                    jVarA.b(Integer.valueOf(zzqgVarZzv.zza()));
                    jVarA.d(zzqgVarZzv.zzp());
                    jVarA.f(Integer.valueOf(zzqgVarZzv.zzb()));
                    jVarA.p(zzqgVarZzv.zzr());
                    jVarA.l(zzmd.zzb(zzqgVarZzv.zzt()));
                    jVarA.j(zzmd.zzb(zzqgVarZzv.zzs()));
                    if (zzqgVarZzv.zzN()) {
                        jVarA.i(zzmd.zza(zzqgVarZzv.zzg()));
                    }
                    if (zzqgVarZzv.zzK()) {
                        jVarA.c(zzmd.zza(zzqgVarZzv.zzc()));
                    }
                    if (zzqgVarZzv.zzL()) {
                        jVarA.e(zzmd.zza(zzqgVarZzv.zzd()));
                    }
                    if (zzqgVarZzv.zzM()) {
                        jVarA.g(zzmd.zza(zzqgVarZzv.zze()));
                    }
                    if (zzqgVarZzv.zzQ()) {
                        zzqf zzqfVarZzm = zzqgVarZzv.zzm();
                        b bVarA = p.a();
                        int iOrdinal5 = zzqfVarZzm.zzd().ordinal();
                        if (iOrdinal5 == 1) {
                            softwareInfo$SystemUpdateInfo$UpdateStatus = SoftwareInfo$SystemUpdateInfo$UpdateStatus.UP_TO_DATE;
                        } else if (iOrdinal5 == 2) {
                            softwareInfo$SystemUpdateInfo$UpdateStatus = SoftwareInfo$SystemUpdateInfo$UpdateStatus.UNKNOWN_UPDATE_AVAILABLE;
                        } else if (iOrdinal5 != 3) {
                            softwareInfo$SystemUpdateInfo$UpdateStatus = iOrdinal5 != 4 ? SoftwareInfo$SystemUpdateInfo$UpdateStatus.UPDATE_STATUS_UNKNOWN : SoftwareInfo$SystemUpdateInfo$UpdateStatus.OS_UPDATE_AVAILABLE;
                        } else {
                            softwareInfo$SystemUpdateInfo$UpdateStatus = SoftwareInfo$SystemUpdateInfo$UpdateStatus.SECURITY_UPDATE_AVAILABLE;
                        }
                        if (softwareInfo$SystemUpdateInfo$UpdateStatus == null) {
                            throw new NullPointerException("Null updateStatus");
                        }
                        bVarA.f13182b = softwareInfo$SystemUpdateInfo$UpdateStatus;
                        Instant instantZzc2 = zzmd.zzc(zzqfVarZzm.zzh());
                        if (instantZzc2 == null) {
                            throw new NullPointerException("Null updateReceivedTime");
                        }
                        bVarA.d = instantZzc2;
                        if (zzqfVarZzm.zzo()) {
                            bVarA.g(zzmd.zza(zzqfVarZzm.zzb()));
                        }
                        if (zzqfVarZzm.zzn()) {
                            bVarA.f(zzmd.zza(zzqfVarZzm.zza()));
                        }
                        jVarA.n(bVarA.a());
                    }
                    if (zzqgVarZzv.zzR()) {
                        jVarA.o(zzmd.zza(zzqgVarZzv.zzj()));
                    }
                    if (zzqgVarZzv.zzS()) {
                        jVarA.q(zzmd.zza(zzqgVarZzv.zzk()));
                    }
                    if (zzqgVarZzv.zzP()) {
                        jVarA.m(zzmd.zza(zzqgVarZzv.zzi()));
                    }
                    if (zzqgVarZzv.zzO()) {
                        jVarA.k(zzmd.zza(zzqgVarZzv.zzh()));
                    }
                    vVarA.p(jVarA.a());
                }
                if (zzotVar.zzai()) {
                    vVarA.q(zzmd.zza(zzotVar.zzr()));
                }
                if (zzotVar.zzY()) {
                    zzpc zzpcVarZzh = zzotVar.zzh();
                    q qVarA2 = y.a();
                    qVarA2.j(zzpcVarZzh.zzl());
                    qVarA2.n(zzpcVarZzh.zzo());
                    qVarA2.u(zzpcVarZzh.zzp());
                    qVarA2.w(zzpcVarZzh.zzq());
                    qVarA2.l(zzpcVarZzh.zzm());
                    qVarA2.A(zzpcVarZzh.zzr());
                    qVarA2.G(zzpcVarZzh.zzn());
                    if (zzpcVarZzh.zzG()) {
                        qVarA2.k(zzmd.zza(zzpcVarZzh.zzd()));
                    }
                    if (zzpcVarZzh.zzJ()) {
                        qVarA2.o(zzmd.zza(zzpcVarZzh.zzh()));
                    }
                    if (zzpcVarZzh.zzK()) {
                        qVarA2.v(zzmd.zza(zzpcVarZzh.zzi()));
                    }
                    if (zzpcVarZzh.zzL()) {
                        qVarA2.x(zzmd.zza(zzpcVarZzh.zzj()));
                    }
                    if (zzpcVarZzh.zzH()) {
                        qVarA2.m(zzmd.zza(zzpcVarZzh.zze()));
                    }
                    if (zzpcVarZzh.zzM()) {
                        qVarA2.B(zzmd.zza(zzpcVarZzh.zzk()));
                    }
                    if (zzpcVarZzh.zzI()) {
                        qVarA2.H(zzmd.zza(zzpcVarZzh.zzg()));
                    }
                    vVarA.f(qVarA2.e());
                }
                if (zzotVar.zzZ()) {
                    vVarA.g(zzmd.zza(zzotVar.zzl()));
                }
                if (zzotVar.zzV()) {
                    vVarA.c(zzmd.zza(zzotVar.zzj()));
                }
                if (zzotVar.zzae()) {
                    zzpu zzpuVarZzu = zzotVar.zzu();
                    com.oplus.drs.core.rt.c cVarA = h.a();
                    List<zzpt> listZze = zzpuVarZzu.zze();
                    u6.o(4, "initialCapacity");
                    Object[] objArrCopyOf2 = new Object[4];
                    int i13 = 0;
                    boolean z11 = false;
                    for (zzpt zzptVar : listZze) {
                        c0 c0VarA = i.a();
                        List listZzi = zzptVar.zzi();
                        u6.o(i11, str);
                        Object[] objArrCopyOf3 = new Object[i11];
                        Iterator it = listZzi.iterator();
                        int i14 = 0;
                        boolean z12 = false;
                        while (it.hasNext()) {
                            switch (((zzpq) it.next()).ordinal()) {
                                case 1:
                                    networkInfo$NetworkParams$NetworkTransport = NetworkInfo$NetworkParams$NetworkTransport.WIFI;
                                    break;
                                case 2:
                                    networkInfo$NetworkParams$NetworkTransport = NetworkInfo$NetworkParams$NetworkTransport.CELLULAR;
                                    break;
                                case 3:
                                    networkInfo$NetworkParams$NetworkTransport = NetworkInfo$NetworkParams$NetworkTransport.USB;
                                    break;
                                case 4:
                                    networkInfo$NetworkParams$NetworkTransport = NetworkInfo$NetworkParams$NetworkTransport.BLUETOOTH;
                                    break;
                                case 5:
                                    networkInfo$NetworkParams$NetworkTransport = NetworkInfo$NetworkParams$NetworkTransport.ETHERNET;
                                    break;
                                case 6:
                                    networkInfo$NetworkParams$NetworkTransport = NetworkInfo$NetworkParams$NetworkTransport.LOWPAN;
                                    break;
                                case 7:
                                    networkInfo$NetworkParams$NetworkTransport = NetworkInfo$NetworkParams$NetworkTransport.THREAD;
                                    break;
                                case 8:
                                    networkInfo$NetworkParams$NetworkTransport = NetworkInfo$NetworkParams$NetworkTransport.WIFI_AWARE;
                                    break;
                                case 9:
                                    networkInfo$NetworkParams$NetworkTransport = NetworkInfo$NetworkParams$NetworkTransport.VPN;
                                    break;
                                default:
                                    networkInfo$NetworkParams$NetworkTransport = NetworkInfo$NetworkParams$NetworkTransport.NETWORK_TRANSPORT_UNSPECIFIED;
                                    break;
                            }
                            networkInfo$NetworkParams$NetworkTransport.getClass();
                            String str2 = str;
                            int iC2 = x2.c(objArrCopyOf3.length, i14 + 1);
                            if (iC2 > objArrCopyOf3.length || z12) {
                                objArrCopyOf3 = Arrays.copyOf(objArrCopyOf3, iC2);
                                z12 = false;
                            }
                            objArrCopyOf3[i14] = networkInfo$NetworkParams$NetworkTransport;
                            i14++;
                            str = str2;
                        }
                        String str3 = str;
                        c0VarA.x(ImmutableList.asImmutableList(objArrCopyOf3, i14));
                        int iOrdinal6 = zzptVar.zzg().ordinal();
                        if (iOrdinal6 == 1) {
                            networkInfo$NetworkParams$WifiSecurityLevel = NetworkInfo$NetworkParams$WifiSecurityLevel.OPEN;
                        } else if (iOrdinal6 == 2) {
                            networkInfo$NetworkParams$WifiSecurityLevel = NetworkInfo$NetworkParams$WifiSecurityLevel.PERSONAL;
                        } else if (iOrdinal6 != 3) {
                            networkInfo$NetworkParams$WifiSecurityLevel = iOrdinal6 != 4 ? NetworkInfo$NetworkParams$WifiSecurityLevel.WIFI_SECURITY_UNSPECIFIED : NetworkInfo$NetworkParams$WifiSecurityLevel.ENTERPRISE_192;
                        } else {
                            networkInfo$NetworkParams$WifiSecurityLevel = NetworkInfo$NetworkParams$WifiSecurityLevel.ENTERPRISE_EAP;
                        }
                        if (networkInfo$NetworkParams$WifiSecurityLevel == null) {
                            throw new NullPointerException("Null wifiSecurityLevel");
                        }
                        c0VarA.c = networkInfo$NetworkParams$WifiSecurityLevel;
                        int iOrdinal7 = zzptVar.zze().ordinal();
                        NetworkInfo$NetworkParams$PrivateDnsState networkInfo$NetworkParams$PrivateDnsState = iOrdinal7 != 1 ? iOrdinal7 != 2 ? NetworkInfo$NetworkParams$PrivateDnsState.PRIVATE_DNS_STATE_UNSPECIFIED : NetworkInfo$NetworkParams$PrivateDnsState.INACTIVE : NetworkInfo$NetworkParams$PrivateDnsState.ACTIVE;
                        if (networkInfo$NetworkParams$PrivateDnsState == null) {
                            throw new NullPointerException("Null privateDnsState");
                        }
                        c0VarA.f718e = networkInfo$NetworkParams$PrivateDnsState;
                        if (zzptVar.zzp()) {
                            c0VarA.y(zzmd.zza(zzptVar.zza()));
                        }
                        if (zzptVar.zzr()) {
                            c0VarA.C(zzmd.zza(zzptVar.zzc()));
                        }
                        if (zzptVar.zzq()) {
                            c0VarA.A(zzmd.zza(zzptVar.zzb()));
                        }
                        i iVarD = c0VarA.d();
                        int iC3 = x2.c(objArrCopyOf2.length, i13 + 1);
                        if (iC3 > objArrCopyOf2.length || z11) {
                            objArrCopyOf2 = Arrays.copyOf(objArrCopyOf2, iC3);
                            z11 = false;
                        }
                        objArrCopyOf2[i13] = iVarD;
                        i13++;
                        str = str3;
                        i11 = 4;
                    }
                    cVarA.o(ImmutableList.asImmutableList(objArrCopyOf2, i13));
                    if (zzpuVarZzu.zzi()) {
                        cVarA.p(zzmd.zza(zzpuVarZzu.zza()));
                    }
                    vVarA.m(cVarA.b());
                }
                if (zzotVar.zzaf()) {
                    vVarA.n(zzmd.zza(zzotVar.zzp()));
                }
                if (zzotVar.zzW()) {
                    zzoy zzoyVarZzg = zzotVar.zzg();
                    c0 c0VarA2 = x.a();
                    int iOrdinal8 = zzoyVarZzg.zzd().ordinal();
                    if (iOrdinal8 == 1) {
                        deviceSettings$ScreenLockComplexity = DeviceSettings$ScreenLockComplexity.NONE;
                    } else if (iOrdinal8 == 2) {
                        deviceSettings$ScreenLockComplexity = DeviceSettings$ScreenLockComplexity.LOW;
                    } else if (iOrdinal8 != 3) {
                        deviceSettings$ScreenLockComplexity = iOrdinal8 != 4 ? DeviceSettings$ScreenLockComplexity.COMPLEXITY_UNSPECIFIED : DeviceSettings$ScreenLockComplexity.HIGH;
                    } else {
                        deviceSettings$ScreenLockComplexity = DeviceSettings$ScreenLockComplexity.MEDIUM;
                    }
                    if (deviceSettings$ScreenLockComplexity == null) {
                        throw new NullPointerException("Null screenLockComplexity");
                    }
                    c0VarA2.f716a = deviceSettings$ScreenLockComplexity;
                    switch (zzoyVarZzg.zzb().ordinal()) {
                        case 1:
                            deviceSettings$EncryptionStatus = DeviceSettings$EncryptionStatus.UNSUPPORTED;
                            break;
                        case 2:
                            deviceSettings$EncryptionStatus = DeviceSettings$EncryptionStatus.INACTIVE;
                            break;
                        case 3:
                            deviceSettings$EncryptionStatus = DeviceSettings$EncryptionStatus.ACTIVATING;
                            break;
                        case 4:
                            deviceSettings$EncryptionStatus = DeviceSettings$EncryptionStatus.ACTIVE;
                            break;
                        case 5:
                            deviceSettings$EncryptionStatus = DeviceSettings$EncryptionStatus.ACTIVE_DEFAULT_KEY;
                            break;
                        case 6:
                            deviceSettings$EncryptionStatus = DeviceSettings$EncryptionStatus.ACTIVE_PER_USER;
                            break;
                        default:
                            deviceSettings$EncryptionStatus = DeviceSettings$EncryptionStatus.ENCRYPTION_STATUS_UNSPECIFIED;
                            break;
                    }
                    if (deviceSettings$EncryptionStatus == null) {
                        throw new NullPointerException("Null encryptionStatus");
                    }
                    c0VarA2.c = deviceSettings$EncryptionStatus;
                    int iOrdinal9 = zzoyVarZzg.zzc().ordinal();
                    if (iOrdinal9 == 1) {
                        deviceSettings$GooglePlayProtectVerifyAppsState = DeviceSettings$GooglePlayProtectVerifyAppsState.ENFORCED_BY_POLICY;
                    } else if (iOrdinal9 != 2) {
                        deviceSettings$GooglePlayProtectVerifyAppsState = iOrdinal9 != 3 ? DeviceSettings$GooglePlayProtectVerifyAppsState.GOOGLE_PLAY_PROTECT_VERIFY_APPS_STATE_UNSPECIFIED : DeviceSettings$GooglePlayProtectVerifyAppsState.DISABLED;
                    } else {
                        deviceSettings$GooglePlayProtectVerifyAppsState = DeviceSettings$GooglePlayProtectVerifyAppsState.ENABLED;
                    }
                    if (deviceSettings$GooglePlayProtectVerifyAppsState == null) {
                        throw new NullPointerException("Null googlePlayProtectVerifyAppsState");
                    }
                    c0VarA2.f718e = deviceSettings$GooglePlayProtectVerifyAppsState;
                    if (zzoyVarZzg.zzs()) {
                        c0VarA2.B(zzmd.zza(zzoyVarZzg.zzj()));
                    }
                    if (zzoyVarZzg.zzq()) {
                        c0VarA2.v(zzmd.zza(zzoyVarZzg.zzh()));
                    }
                    if (zzoyVarZzg.zzr()) {
                        c0VarA2.w(zzmd.zza(zzoyVarZzg.zzi()));
                    }
                    vVarA.d(c0VarA2.e());
                }
                if (zzotVar.zzX()) {
                    vVarA.e(zzmd.zza(zzotVar.zzk()));
                }
                if (zzotVar.zzag()) {
                    vVarA.o(zzmd.zza(zzotVar.zzq()));
                }
                if (zzotVar.zzab()) {
                    vVarA.j(zzmd.zza(zzotVar.zzn()));
                }
                if (zzotVar.zzaa()) {
                    vVarA.i(zzmd.zza(zzotVar.zzm()));
                }
                if (zzotVar.zzak()) {
                    vVarA.r(zzmd.zza(zzotVar.zzt()));
                }
                if (zzotVar.zzac()) {
                    zzpe zzpeVarZzi = zzotVar.zzi();
                    com.google.gson.internal.b bVarA2 = h5.d.a();
                    bVarA2.b(zzpeVarZzi.zzd());
                    vVarA.k(bVarA2.a());
                }
                if (zzotVar.zzad()) {
                    vVarA.l(zzmd.zza(zzotVar.zzo()));
                }
                if (zzotVar.zzaj()) {
                    vVarA.t(zzmd.zza(zzotVar.zzs()));
                }
                w wVarA = vVarA.a();
                zza(this, zzajiVar, zzb, zzajf.SUCCESS, null, zzajl.zza(), 4, null);
                return wVarA;
            } catch (zzbcg e11) {
                e = e11;
            }
        }
        zza.zze("gRPC call to CloudDPC failed", e);
        zzbcb zzbcbVarZzb = e.zzb().zzb();
        if (zzbcbVarZzb == zzbcf.zze.zzb()) {
            List list = zzb;
            zzajf zzajfVar4 = zzajf.FAILURE;
            zzccq zzccqVarZza3 = zzccp.zza(zzbxi.zzc());
            zzccqVarZza3.zzb(zzbxg.DEVICE_REQUEST_FAILURE_REASON_SECURITY_EXCEPTION);
            zzb(zzajiVar, list, zzajfVar4, zzccqVarZza3.zza(), zzajl.zzb(e));
            throw new SecurityException("Permission denied.");
        }
        if (zzbcbVarZzb == zzbcf.zzh.zzb()) {
            List list2 = zzb;
            zzajf zzajfVar5 = zzajf.FAILURE;
            zzccq zzccqVarZza4 = zzccp.zza(zzbxi.zzc());
            zzccqVarZza4.zzb(zzbxg.DEVICE_REQUEST_FAILURE_REASON_API_NOT_IMPLEMENTED);
            zzb(zzajiVar, list2, zzajfVar5, zzccqVarZza4.zza(), zzajl.zzb(e));
            throw new AndroidDevicePolicyAppNotUpdatedException(e);
        }
        if (zzbcbVarZzb == zzbcf.zzd.zzb()) {
            List list3 = zzb;
            zzajf zzajfVar6 = zzajf.FAILURE;
            zzccq zzccqVarZza5 = zzccp.zza(zzbxi.zzc());
            zzccqVarZza5.zzb(zzbxg.DEVICE_REQUEST_FAILURE_REASON_DEADLINE_EXCEEDED);
            zzb(zzajiVar, list3, zzajfVar6, zzccqVarZza5.zza(), zzajl.zzb(e));
            throw new TimeoutException(dc.a.u("Timeout exceeded. [Request ID: ", zzajiVar.zzb().zzg(), "]"));
        }
        List list4 = zzb;
        zzajf zzajfVar7 = zzajf.FAILURE;
        zzccq zzccqVarZza6 = zzccp.zza(zzbxi.zzc());
        zzccqVarZza6.zzb(zzbxg.DEVICE_REQUEST_FAILURE_REASON_INTERNAL_EXCEPTION);
        zzccqVarZza6.zzc(e.zzb().zzb().zza());
        zzb(zzajiVar, list4, zzajfVar7, zzccqVarZza6.zza(), zzajl.zzb(e));
        throw new InternalException(e, zzajiVar.zzb().zzg());
    }
}
