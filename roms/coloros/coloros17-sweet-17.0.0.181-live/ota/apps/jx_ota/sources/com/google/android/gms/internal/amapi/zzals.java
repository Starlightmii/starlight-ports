package com.google.android.gms.internal.amapi;

import androidx.view.e;
import java.io.IOException;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Formattable;
import java.util.Formatter;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class zzals {
    static final Locale zza = Locale.ROOT;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    public static String zza(Object obj) {
        if (obj == 0) {
            return "null";
        }
        try {
            if (!obj.getClass().isArray()) {
                String string = obj.toString();
                obj = string != null ? string : zzd(obj, "toString() returned null");
            } else if (obj instanceof int[]) {
                obj = Arrays.toString((int[]) obj);
            } else if (obj instanceof long[]) {
                obj = Arrays.toString((long[]) obj);
            } else if (obj instanceof byte[]) {
                obj = Arrays.toString((byte[]) obj);
            } else if (obj instanceof char[]) {
                obj = Arrays.toString((char[]) obj);
            } else if (obj instanceof short[]) {
                obj = Arrays.toString((short[]) obj);
            } else if (obj instanceof float[]) {
                obj = Arrays.toString((float[]) obj);
            } else if (obj instanceof double[]) {
                obj = Arrays.toString((double[]) obj);
            } else {
                obj = obj instanceof boolean[] ? Arrays.toString((boolean[]) obj) : Arrays.toString((Object[]) obj);
            }
            return obj;
        } catch (RuntimeException e3) {
            return zze(obj, e3);
        }
    }

    public static void zzb(StringBuilder sb2, Number number, zzall zzallVar) {
        boolean zZzk = zzallVar.zzk();
        long jLongValue = number.longValue();
        if (number instanceof Long) {
            zzf(sb2, jLongValue, zZzk);
            return;
        }
        if (number instanceof Integer) {
            zzf(sb2, jLongValue & 4294967295L, zZzk);
            return;
        }
        if (number instanceof Byte) {
            zzf(sb2, jLongValue & 255, zZzk);
            return;
        }
        if (number instanceof Short) {
            zzf(sb2, jLongValue & 65535, zZzk);
        } else {
            if (!(number instanceof BigInteger)) {
                throw new IllegalStateException("unsupported number type: ".concat(String.valueOf(number.getClass())));
            }
            String string = ((BigInteger) number).toString(16);
            if (zZzk) {
                string = string.toUpperCase(zza);
            }
            sb2.append(string);
        }
    }

    public static void zzc(Formattable formattable, StringBuilder sb2, zzall zzallVar) {
        int iZza = zzallVar.zza();
        int i9 = iZza & 162;
        if (i9 != 0) {
            i9 = ((iZza & 32) != 0 ? 1 : 0) | ((iZza & 128) != 0 ? 2 : 0) | ((iZza & 2) != 0 ? 4 : 0);
        }
        int length = sb2.length();
        Formatter formatter = new Formatter(sb2, zza);
        try {
            formattable.formatTo(formatter, i9, zzallVar.zzc(), zzallVar.zzb());
        } catch (RuntimeException e3) {
            sb2.setLength(length);
            try {
                formatter.out().append(zze(formattable, e3));
            } catch (IOException unused) {
            }
        }
    }

    private static String zzd(Object obj, String str) {
        String name = obj.getClass().getName();
        int iIdentityHashCode = System.identityHashCode(obj);
        StringBuilder sb2 = new StringBuilder("{");
        sb2.append(name);
        sb2.append("@");
        sb2.append(iIdentityHashCode);
        sb2.append(": ");
        return e.p(sb2, str, "}");
    }

    private static String zze(Object obj, RuntimeException runtimeException) {
        String simpleName;
        try {
            simpleName = runtimeException.toString();
        } catch (RuntimeException e3) {
            simpleName = e3.getClass().getSimpleName();
        }
        return zzd(obj, simpleName);
    }

    private static void zzf(StringBuilder sb2, long j2, boolean z10) {
        if (j2 == 0) {
            sb2.append("0");
            return;
        }
        String str = true != z10 ? "0123456789abcdef" : "0123456789ABCDEF";
        for (int iNumberOfLeadingZeros = (63 - Long.numberOfLeadingZeros(j2)) & (-4); iNumberOfLeadingZeros >= 0; iNumberOfLeadingZeros -= 4) {
            sb2.append(str.charAt((int) ((j2 >>> iNumberOfLeadingZeros) & 15)));
        }
    }
}
