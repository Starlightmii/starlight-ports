package com.google.android.gms.internal.amapi;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Calendar;
import java.util.Date;
import java.util.Formattable;

/* JADX INFO: loaded from: classes.dex */
public final class zzalj extends zzaob implements zzanx {
    protected final Object[] zza;
    protected final StringBuilder zzb;
    private int zzc;

    public zzalj(zzams zzamsVar, Object[] objArr, StringBuilder sb2) {
        super(zzamsVar);
        this.zzc = 0;
        this.zza = objArr;
        this.zzb = sb2;
    }

    public static StringBuilder zzb(zzalo zzaloVar, StringBuilder sb2) {
        if (zzaloVar.zzj() != null) {
            zzalj zzaljVar = new zzalj(zzaloVar.zzj(), zzaloVar.zzp(), sb2);
            sb2 = (StringBuilder) zzaljVar.zzj();
            zzaloVar.zzp();
            if (zzaljVar.zzh() <= 0) {
                sb2.append(" [ERROR: UNUSED LOG ARGUMENTS]");
                return sb2;
            }
        } else {
            sb2.append(zzals.zza(zzaloVar.zzk()));
        }
        return sb2;
    }

    private static void zzm(StringBuilder sb2, Object obj, String str) {
        sb2.append("[INVALID: format=");
        sb2.append(str);
        sb2.append(", type=");
        sb2.append(obj.getClass().getCanonicalName());
        sb2.append(", value=");
        sb2.append(zzals.zza(obj));
        sb2.append("]");
    }

    @Override // com.google.android.gms.internal.amapi.zzaob
    public final /* bridge */ /* synthetic */ Object zza() {
        zzaoc zzaocVarZzi = zzi();
        String strZzk = zzk();
        int i9 = this.zzc;
        int length = zzk().length();
        StringBuilder sb2 = this.zzb;
        zzaocVarZzi.zzd(sb2, strZzk, i9, length);
        return sb2;
    }

    @Override // com.google.android.gms.internal.amapi.zzaob
    public final void zzc(int i9, int i10, zzanw zzanwVar) {
        zzi().zzd(this.zzb, zzk(), this.zzc, i9);
        zzanwVar.zze(this, this.zza);
        this.zzc = i10;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0023  */
    /* JADX WARN: Code duplicated, block: B:16:0x0025  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:71:0x00b9  */
    @Override // com.google.android.gms.internal.amapi.zzanx
    public final void zzd(Object obj, zzalk zzalkVar, zzall zzallVar) {
        boolean zIsValidCodePoint;
        int iOrdinal = zzalkVar.zzd().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                zIsValidCodePoint = obj instanceof Boolean;
            } else if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    if (iOrdinal != 4) {
                        throw null;
                    }
                    if ((obj instanceof Double) || (obj instanceof Float) || (obj instanceof BigDecimal)) {
                        zIsValidCodePoint = true;
                    } else {
                        zIsValidCodePoint = false;
                    }
                } else if ((obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Byte) || (obj instanceof Short) || (obj instanceof BigInteger)) {
                    zIsValidCodePoint = true;
                } else {
                    zIsValidCodePoint = false;
                }
            } else if (obj instanceof Character) {
                zIsValidCodePoint = true;
            } else if ((obj instanceof Integer) || (obj instanceof Byte) || (obj instanceof Short)) {
                zIsValidCodePoint = Character.isValidCodePoint(((Number) obj).intValue());
            } else {
                zIsValidCodePoint = false;
            }
            if (!zIsValidCodePoint) {
                zzm(this.zzb, obj, zzalkVar.zze());
                return;
            }
        }
        StringBuilder sb2 = this.zzb;
        int iOrdinal2 = zzalkVar.ordinal();
        if (iOrdinal2 != 0) {
            if (iOrdinal2 == 1) {
                if (zzallVar.zzj()) {
                    sb2.append(obj);
                    return;
                }
            } else if (iOrdinal2 != 2) {
                if (iOrdinal2 != 3) {
                    if (iOrdinal2 == 5 && zzallVar.zze(128, false, false).equals(zzallVar)) {
                        zzals.zzb(sb2, (Number) obj, zzallVar);
                        return;
                    }
                } else if (zzallVar.zzj()) {
                    sb2.append(obj);
                    return;
                }
            } else if (zzallVar.zzj()) {
                if (obj instanceof Character) {
                    sb2.append(obj);
                    return;
                }
                int iIntValue = ((Number) obj).intValue();
                if ((iIntValue >>> 16) == 0) {
                    sb2.append((char) iIntValue);
                    return;
                } else {
                    sb2.append(Character.toChars(iIntValue));
                    return;
                }
            }
        } else if (obj instanceof Formattable) {
            zzals.zzc((Formattable) obj, sb2, zzallVar);
            return;
        } else if (zzallVar.zzj()) {
            sb2.append(zzals.zza(obj));
            return;
        }
        String strZze = zzalkVar.zze();
        if (!zzallVar.zzj()) {
            int iZza = zzalkVar.zza();
            if (zzallVar.zzk()) {
                iZza &= 65503;
            }
            StringBuilder sb3 = new StringBuilder("%");
            zzallVar.zzh(sb3);
            sb3.append((char) iZza);
            strZze = sb3.toString();
        }
        sb2.append(String.format(zzals.zza, strZze, obj));
    }

    @Override // com.google.android.gms.internal.amapi.zzanx
    public final void zze(Object obj, zzanu zzanuVar, zzall zzallVar) {
        if ((obj instanceof Date) || (obj instanceof Calendar) || (obj instanceof Long)) {
            StringBuilder sb2 = new StringBuilder("%");
            zzallVar.zzh(sb2);
            sb2.append(true != zzallVar.zzk() ? 't' : 'T');
            sb2.append(zzanuVar.zza());
            this.zzb.append(String.format(zzals.zza, sb2.toString(), obj));
            return;
        }
        zzm(this.zzb, obj, "%t" + zzanuVar.zza());
    }

    @Override // com.google.android.gms.internal.amapi.zzanx
    public final void zzf() {
        this.zzb.append("[ERROR: MISSING LOG ARGUMENT]");
    }

    @Override // com.google.android.gms.internal.amapi.zzanx
    public final void zzg() {
        this.zzb.append("null");
    }
}
