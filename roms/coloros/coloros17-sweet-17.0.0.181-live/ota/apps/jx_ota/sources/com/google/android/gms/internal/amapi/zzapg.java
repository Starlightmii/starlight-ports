package com.google.android.gms.internal.amapi;

import a8.e;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.RemoteException;
import android.os.StrictMode;
import android.util.Log;
import com.google.android.gms.dynamic.a;
import com.google.android.gms.dynamite.DynamiteModule$LoadingException;
import com.google.common.collect.ImmutableSet;
import f4.c;
import f4.d;
import f4.g;
import f4.i;
import f4.n;
import i4.l;

/* JADX INFO: loaded from: classes.dex */
final class zzapg extends zzbdn {
    final /* synthetic */ PackageManager zza;
    final /* synthetic */ ImmutableSet zzb;
    final /* synthetic */ d zzc;

    public zzapg(PackageManager packageManager, ImmutableSet immutableSet, d dVar) {
        this.zza = packageManager;
        this.zzb = immutableSet;
        this.zzc = dVar;
    }

    /* JADX WARN: Code duplicated, block: B:84:0x018a  */
    @Override // com.google.android.gms.internal.amapi.zzbdn
    public final zzbcf zza(int i9) {
        n nVarB;
        int length;
        String str;
        ApplicationInfo applicationInfo;
        String str2;
        String[] packagesForUid = this.zza.getPackagesForUid(i9);
        if (packagesForUid != null) {
            for (String str3 : packagesForUid) {
                if (this.zzb.contains(str3)) {
                    d dVar = this.zzc;
                    String[] packagesForUid2 = dVar.f8803a.getPackageManager().getPackagesForUid(i9);
                    if (packagesForUid2 == null || (length = packagesForUid2.length) == 0) {
                        nVarB = n.b("no pkgs");
                    } else {
                        int i10 = 0;
                        nVarB = null;
                        while (true) {
                            if (i10 >= length) {
                                l.d(nVarB);
                                break;
                            }
                            String str4 = packagesForUid2[i10];
                            if (str4 == null) {
                                nVarB = n.b("null pkg");
                            } else if (str4.equals(dVar.f8804b)) {
                                nVarB = n.d;
                            } else {
                                g gVar = f4.l.f8816a;
                                StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                                try {
                                    try {
                                        f4.l.a();
                                        boolean zZzg = f4.l.c.zzg();
                                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                                        if (zZzg) {
                                            boolean zA = c.a(dVar.f8803a);
                                            StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads2 = StrictMode.allowThreadDiskReads();
                                            try {
                                                l.d(f4.l.f8818e);
                                                try {
                                                    f4.l.a();
                                                    l.d(f4.l.f8818e);
                                                    str2 = str4;
                                                    try {
                                                        com.google.android.gms.common.zzr zzrVarZzf = f4.l.c.zzf(new com.google.android.gms.common.zzp(str4, zA, false, new a(f4.l.f8818e), false, true, false));
                                                        if (zzrVarZzf.f5196a) {
                                                            a.a.U(zzrVarZzf.d);
                                                            nVarB = new n(true, null, null);
                                                        } else {
                                                            String str5 = zzrVarZzf.f5197b;
                                                            PackageManager.NameNotFoundException nameNotFoundException = e.V(zzrVarZzf.c) == 4 ? new PackageManager.NameNotFoundException() : null;
                                                            if (str5 == null) {
                                                                str5 = "error checking package certificate";
                                                            }
                                                            a.a.U(zzrVarZzf.d);
                                                            e.V(zzrVarZzf.c);
                                                            nVarB = new n(false, str5, nameNotFoundException);
                                                        }
                                                    } catch (RemoteException e3) {
                                                        Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e3);
                                                        nVarB = n.c("module call", e3);
                                                    }
                                                } catch (DynamiteModule$LoadingException e10) {
                                                    str2 = str4;
                                                    Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e10);
                                                    nVarB = n.c("module init: ".concat(String.valueOf(e10.getMessage())), e10);
                                                }
                                                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads2);
                                                str = str2;
                                            } catch (Throwable th) {
                                                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads2);
                                                throw th;
                                            }
                                        } else {
                                            try {
                                                str = str4;
                                                try {
                                                    PackageInfo packageInfo = dVar.f8803a.getPackageManager().getPackageInfo(str, 134217792);
                                                    boolean zA2 = c.a(dVar.f8803a);
                                                    if (packageInfo == null) {
                                                        nVarB = n.b("null pkg");
                                                    } else {
                                                        Signature[] signatureArr = packageInfo.signatures;
                                                        if (signatureArr == null || signatureArr.length != 1) {
                                                            nVarB = n.b("single cert required");
                                                        } else {
                                                            i iVar = new i(packageInfo.signatures[0].toByteArray());
                                                            String str6 = packageInfo.packageName;
                                                            StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads3 = StrictMode.allowThreadDiskReads();
                                                            try {
                                                                n nVarB2 = f4.l.b(str6, iVar, zA2, false);
                                                                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads3);
                                                                if (!nVarB2.f8820a || (applicationInfo = packageInfo.applicationInfo) == null || (applicationInfo.flags & 2) == 0) {
                                                                    nVarB = nVarB2;
                                                                } else {
                                                                    StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads4 = StrictMode.allowThreadDiskReads();
                                                                    try {
                                                                        n nVarB3 = f4.l.b(str6, iVar, false, true);
                                                                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads4);
                                                                        if (nVarB3.f8820a) {
                                                                            nVarB = n.b("debuggable release cert app rejected");
                                                                        } else {
                                                                            nVarB = nVarB2;
                                                                        }
                                                                    } catch (Throwable th2) {
                                                                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads4);
                                                                        throw th2;
                                                                    }
                                                                }
                                                            } catch (Throwable th3) {
                                                                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads3);
                                                                throw th3;
                                                            }
                                                        }
                                                    }
                                                } catch (PackageManager.NameNotFoundException e11) {
                                                    e = e11;
                                                    nVarB = n.c("no pkg ".concat(str), e);
                                                }
                                            } catch (PackageManager.NameNotFoundException e12) {
                                                e = e12;
                                                str = str4;
                                            }
                                        }
                                    } catch (RemoteException | DynamiteModule$LoadingException e13) {
                                        Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e13);
                                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                                    }
                                    if (nVarB.f8820a) {
                                        dVar.f8804b = str;
                                    }
                                } catch (Throwable th4) {
                                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                                    throw th4;
                                }
                            }
                            if (nVarB.f8820a) {
                                break;
                            }
                            i10++;
                        }
                    }
                    if (!nVarB.f8820a && Log.isLoggable("GoogleCertificatesRslt", 3)) {
                        Exception exc = nVarB.c;
                        if (exc != null) {
                            Log.d("GoogleCertificatesRslt", nVarB.a(), exc);
                        } else {
                            Log.d("GoogleCertificatesRslt", nVarB.a());
                        }
                    }
                    return !nVarB.f8820a ? zzbcf.zze.zzh("Rejected by (1st-party only Allowlist) security policy. Not google-signed.") : zzbcf.zza;
                }
            }
        }
        return zzbcf.zze.zzh("Rejected by (1st-party only Allowlist) security policy. Package not allowed.");
    }
}
