package com.google.android.gms.internal.amapi;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public final class zzaln implements zzaku {
    private static final Set zza = new HashSet(Arrays.asList(Boolean.class, Byte.class, Short.class, Integer.class, Long.class, Float.class, Double.class));
    private final StringBuilder zzd;
    private boolean zze = false;
    private final String zzb = "[CONTEXT ";
    private final String zzc = " ]";

    public zzaln(String str, String str2, StringBuilder sb2) {
        this.zzd = sb2;
    }

    private static int zzc(String str, int i9) {
        while (i9 < str.length()) {
            char cCharAt = str.charAt(i9);
            if (cCharAt < ' ' || cCharAt == '\"' || cCharAt == '\\') {
                return i9;
            }
            i9++;
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.amapi.zzaku
    public final void zza(String str, Object obj) {
        if (this.zze) {
            this.zzd.append(' ');
        } else {
            StringBuilder sb2 = this.zzd;
            if (sb2.length() > 0) {
                sb2.append((sb2.length() > 1000 || sb2.indexOf("\n") != -1) ? '\n' : ' ');
            }
            sb2.append(this.zzb);
            this.zze = true;
        }
        StringBuilder sb3 = this.zzd;
        sb3.append(str);
        sb3.append('=');
        if (obj == null) {
            sb3.append(true);
            return;
        }
        if (zza.contains(obj.getClass())) {
            sb3.append(obj);
            return;
        }
        sb3.append('\"');
        String string = obj.toString();
        int i9 = 0;
        while (true) {
            int iZzc = zzc(string, i9);
            if (iZzc == -1) {
                sb3.append((CharSequence) string, i9, string.length());
                sb3.append('\"');
                return;
            }
            sb3.append((CharSequence) string, i9, iZzc);
            i9 = iZzc + 1;
            char cCharAt = string.charAt(iZzc);
            if (cCharAt == '\t') {
                cCharAt = 't';
            } else if (cCharAt == '\n') {
                cCharAt = 'n';
            } else if (cCharAt == '\r') {
                cCharAt = 'r';
            } else if (cCharAt != '\"' && cCharAt != '\\') {
                sb3.append(Utf8.REPLACEMENT_CHARACTER);
            }
            sb3.append("\\");
            sb3.append(cCharAt);
        }
    }

    public final void zzb() {
        if (this.zze) {
            this.zzd.append(this.zzc);
        }
    }
}
