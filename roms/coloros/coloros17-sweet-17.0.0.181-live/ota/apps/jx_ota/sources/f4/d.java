package f4;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.util.Log;
import com.allawn.cryptography.util.cbor.CborTagType;
import com.google.android.gms.internal.common.zzah;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class d {
    public static d c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f8803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile String f8804b;

    public d(Context context) {
        this.f8803a = context.getApplicationContext();
    }

    public static d a(Context context) {
        i4.l.d(context);
        synchronized (d.class) {
            if (c == null) {
                g gVar = l.f8816a;
                synchronized (l.class) {
                    if (l.f8818e == null) {
                        l.f8818e = context.getApplicationContext();
                    } else {
                        Log.w("GoogleCertificates", "GoogleCertificates has been initialized already");
                    }
                }
                c = new d(context);
            }
        }
        return c;
    }

    public static final boolean b(PackageInfo packageInfo, boolean z10) {
        zzah zzahVarZzj;
        com.google.android.gms.internal.common.a aVar;
        int i9;
        if (packageInfo == null) {
            return false;
        }
        if (z10 && ("com.android.vending".equals(packageInfo.packageName) || "com.google.android.gms".equals(packageInfo.packageName))) {
            ApplicationInfo applicationInfo = packageInfo.applicationInfo;
            z10 = (applicationInfo == null || (applicationInfo.flags & 129) == 0) ? false : true;
        }
        try {
            zzah zzahVar = z10 ? k.c : k.f8815b;
            SigningInfo signingInfo = packageInfo.signingInfo;
            if (signingInfo == null || signingInfo.hasMultipleSigners() || signingInfo.getSigningCertificateHistory() == null) {
                zzahVarZzj = zzah.zzj();
            } else {
                com.google.android.gms.internal.common.a aVar2 = zzah.f5241b;
                Object[] objArrCopyOf = new Object[4];
                Signature[] signingCertificateHistory = signingInfo.getSigningCertificateHistory();
                int length = signingCertificateHistory.length;
                int i10 = 0;
                int i11 = 0;
                while (i10 < length) {
                    byte[] byteArray = signingCertificateHistory[i10].toByteArray();
                    byteArray.getClass();
                    int length2 = objArrCopyOf.length;
                    int i12 = i11 + 1;
                    if (i12 < 0) {
                        throw new IllegalArgumentException("cannot store more than Integer.MAX_VALUE elements");
                    }
                    if (i12 <= length2) {
                        i9 = length2;
                    } else {
                        i9 = (length2 >> 1) + length2 + 1;
                        if (i9 < i12) {
                            int iHighestOneBit = Integer.highestOneBit(i11);
                            i9 = iHighestOneBit + iHighestOneBit;
                        }
                        if (i9 < 0) {
                            i9 = CborTagType.MAX_VALUE;
                        }
                    }
                    if (i9 > length2) {
                        objArrCopyOf = Arrays.copyOf(objArrCopyOf, i9);
                    }
                    objArrCopyOf[i11] = byteArray;
                    i10++;
                    i11 = i12;
                }
                zzahVarZzj = zzah.zzq(objArrCopyOf, i11);
            }
            if (zzahVarZzj.isEmpty()) {
                throw new IllegalArgumentException("Unable to obtain package certificate history.");
            }
            zzah zzahVarZzh = zzahVarZzj.zzh();
            int size = zzahVarZzh.size();
            int i13 = 0;
            while (i13 < size) {
                byte[] bArr = (byte[]) zzahVarZzh.get(i13);
                com.google.android.gms.internal.common.c cVarListIterator = zzahVar.listIterator(0);
                do {
                    aVar = (com.google.android.gms.internal.common.a) cVarListIterator;
                    int i14 = i13 + 1;
                    if (!aVar.hasNext()) {
                        i13 = i14;
                    }
                } while (!Arrays.equals(bArr, (byte[]) aVar.next()));
                return true;
            }
            return false;
        } catch (IllegalArgumentException unused) {
            Log.i("GoogleSignatureVerifier", "package info is not set correctly");
            return (z10 ? c(packageInfo, k.f8814a) : c(packageInfo, k.f8814a[0])) != null;
        }
    }

    public static h c(PackageInfo packageInfo, h... hVarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            if (signatureArr.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            i iVar = new i(packageInfo.signatures[0].toByteArray());
            for (int i9 = 0; i9 < hVarArr.length; i9++) {
                if (hVarArr[i9].equals(iVar)) {
                    return hVarArr[i9];
                }
            }
        }
        return null;
    }
}
