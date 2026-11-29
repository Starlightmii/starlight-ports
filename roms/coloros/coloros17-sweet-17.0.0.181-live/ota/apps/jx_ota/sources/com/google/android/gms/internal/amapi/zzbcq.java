package com.google.android.gms.internal.amapi;

import a7.b;
import androidx.view.e;
import com.google.common.base.d;
import com.google.common.base.y;
import java.net.InetAddress;
import java.util.Locale;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class zzbcq {
    private String zza;
    private String zzb = "";
    private String zzc;
    private String zzd;
    private String zze;
    private String zzf;
    private String zzg;

    private zzbcq() {
    }

    public final zzbcq zza(@Nullable String str) {
        if (str != null) {
            str = zzbcs.zzj(str.toLowerCase(Locale.ROOT), zzbcs.zze);
        }
        this.zzf = str;
        return this;
    }

    public final zzbcq zzb(String str) {
        this.zzb = zzbcs.zzj(str, zzbcs.zzh);
        return this;
    }

    public final zzbcq zzc(@Nullable String str) {
        char cCharAt;
        int i9 = -1;
        if (str == null) {
            zzj(null);
            zza(null);
            this.zzg = null;
        } else {
            int iIndexOf = str.indexOf(64);
            if (iIndexOf >= 0) {
                String strSubstring = str.substring(0, iIndexOf);
                zzbcs.zzm(strSubstring, "userInfo", zzbcs.zzf, null);
                this.zze = strSubstring;
            } else {
                zzj(null);
            }
            int i10 = iIndexOf >= 0 ? iIndexOf + 1 : 0;
            int length = str.length();
            int i11 = zzbcs.zzk;
            do {
                length--;
                if (length >= i10) {
                    cCharAt = str.charAt(length);
                    if (cCharAt == ':') {
                        i9 = length;
                        break;
                    }
                    if (cCharAt == ']') {
                        break;
                    }
                } else {
                    break;
                }
            } while (zzbcs.zza.get(cCharAt));
            if (i9 < 0) {
                zze(str.substring(i10));
                this.zzg = null;
            } else {
                zze(str.substring(i10, i9));
                String strSubstring2 = str.substring(i9 + 1);
                if (strSubstring2 != null && !strSubstring2.isEmpty()) {
                    try {
                        Integer.parseInt(strSubstring2);
                    } catch (NumberFormatException e3) {
                        throw new IllegalArgumentException("Invalid port", e3);
                    }
                }
                this.zzg = strSubstring2;
            }
        }
        return this;
    }

    public final zzbcq zzd(String str) {
        zzbcs.zzm(str, "fragment", zzbcs.zzj, null);
        this.zzd = str;
        return this;
    }

    public final zzbcq zze(String str) {
        int i9;
        String strSubstring;
        int iIndexOf;
        if (str.startsWith("[") && str.endsWith("]") && (iIndexOf = str.indexOf(37)) > 0) {
            zzbcs.zzm(str.substring(iIndexOf, str.length() - 1), "scope", zzbcs.zzd, null);
        }
        d dVar = b.f159a;
        if (str.startsWith("[") && str.endsWith("]")) {
            strSubstring = str.substring(1, str.length() - 1);
            i9 = 16;
        } else {
            i9 = 4;
            strSubstring = str;
        }
        InetAddress inetAddressA = null;
        byte[] bArrB = b.b(strSubstring, null);
        if (bArrB != null && bArrB.length == i9) {
            inetAddressA = b.a(null, bArrB);
        }
        if (inetAddressA == null) {
            zzbcs.zzm(str, "host", zzbcs.zze, null);
        }
        this.zzf = str;
        return this;
    }

    public final zzbcq zzf(String str) {
        y.f("Path can be empty but not null", str != null);
        zzbcs.zzl(str, null);
        this.zzb = str;
        return this;
    }

    public final zzbcq zzg(String str) {
        zzbcs.zzm(str, "query", zzbcs.zzi, null);
        this.zzc = str;
        return this;
    }

    public final zzbcq zzh(String str) {
        if (!str.isEmpty()) {
            if (zzbcs.zzb.get(str.charAt(0))) {
                for (int i9 = 0; i9 < str.length(); i9++) {
                    if (!zzbcs.zzc.get(str.charAt(i9))) {
                        throw new IllegalArgumentException(e.f(i9, "Invalid character in scheme at index "));
                    }
                }
                this.zza = str;
                return this;
            }
        }
        throw new IllegalArgumentException("Scheme must start with an alphabetic char");
    }

    public final zzbcq zzi(String str) {
        zzh(str.toLowerCase(Locale.ROOT));
        return this;
    }

    public final zzbcq zzj(@Nullable String str) {
        this.zze = zzbcs.zzj(null, zzbcs.zzf);
        return this;
    }

    public final zzbcs zzk() {
        y.p("Missing required scheme.", this.zza != null);
        if (this.zzf == null) {
            y.p("Cannot set port without host.", this.zzg == null);
            y.p("Cannot set userInfo without host.", this.zze == null);
        }
        return new zzbcs(this, null);
    }

    public /* synthetic */ zzbcq(zzbcr zzbcrVar) {
    }
}
