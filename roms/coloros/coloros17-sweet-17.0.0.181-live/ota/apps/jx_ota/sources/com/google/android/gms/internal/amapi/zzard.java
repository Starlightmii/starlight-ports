package com.google.android.gms.internal.amapi;

import androidx.view.e;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class zzard {
    private static final zzard zzd = new zzard(true);
    final zzatl zza = new zzatg();
    boolean zzb;
    boolean zzc;

    private zzard() {
    }

    public static int zza(zzauf zzaufVar, int i9, Object obj) {
        int iZzy = zzaqt.zzy(i9 << 3);
        if (zzaufVar == zzauf.zzj) {
            iZzy += iZzy;
        }
        return iZzy + zzb(zzaufVar, obj);
    }

    public static int zzb(zzauf zzaufVar, Object obj) {
        int iZzb;
        int iZzy;
        zzauf zzaufVar2 = zzauf.zza;
        zzaug zzaugVar = zzaug.INT;
        switch (zzaufVar.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                int i9 = zzaqt.zzb;
                return 8;
            case 1:
                ((Float) obj).getClass();
                int i10 = zzaqt.zzb;
                return 4;
            case 2:
                return zzaqt.zzz(((Long) obj).longValue());
            case 3:
                return zzaqt.zzz(((Long) obj).longValue());
            case 4:
                return zzaqt.zzz(((Integer) obj).intValue());
            case 5:
                ((Long) obj).getClass();
                int i11 = zzaqt.zzb;
                return 8;
            case 6:
                ((Integer) obj).getClass();
                int i12 = zzaqt.zzb;
                return 4;
            case 7:
                ((Boolean) obj).getClass();
                int i13 = zzaqt.zzb;
                return 1;
            case 8:
                if (!(obj instanceof zzaqj)) {
                    int i14 = zzaqt.zzb;
                    iZzb = zzaue.zzb((String) obj);
                    iZzy = zzaqt.zzy(iZzb);
                } else {
                    int i15 = zzaqt.zzb;
                    iZzb = ((zzaqj) obj).zzd();
                    iZzy = zzaqt.zzy(iZzb);
                }
                break;
            case 9:
                return ((zzasr) obj).zzar();
            case 10:
                if (!(obj instanceof zzary)) {
                    return zzaqt.zzx((zzasr) obj);
                }
                iZzb = ((zzary) obj).zza();
                iZzy = zzaqt.zzy(iZzb);
                break;
                break;
            case 11:
                if (!(obj instanceof zzaqj)) {
                    int i16 = zzaqt.zzb;
                    iZzb = ((byte[]) obj).length;
                    iZzy = zzaqt.zzy(iZzb);
                } else {
                    int i17 = zzaqt.zzb;
                    iZzb = ((zzaqj) obj).zzd();
                    iZzy = zzaqt.zzy(iZzb);
                }
                break;
            case 12:
                return zzaqt.zzy(((Integer) obj).intValue());
            case 13:
                return obj instanceof zzaro ? zzaqt.zzz(((zzaro) obj).zza()) : zzaqt.zzz(((Integer) obj).intValue());
            case 14:
                ((Integer) obj).getClass();
                int i18 = zzaqt.zzb;
                return 4;
            case 15:
                ((Long) obj).getClass();
                int i19 = zzaqt.zzb;
                return 8;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                return zzaqt.zzy((iIntValue >> 31) ^ (iIntValue + iIntValue));
            case 17:
                long jLongValue = ((Long) obj).longValue();
                return zzaqt.zzz((jLongValue >> 63) ^ (jLongValue + jLongValue));
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
        return iZzy + iZzb;
    }

    public static int zzc(zzarc zzarcVar, Object obj) {
        zzauf zzaufVarZzb = zzarcVar.zzb();
        int iZza = zzarcVar.zza();
        if (!zzarcVar.zze()) {
            return zza(zzaufVarZzb, iZza, obj);
        }
        List list = (List) obj;
        int size = list.size();
        int i9 = 0;
        if (!zzarcVar.zzd()) {
            int iZza2 = 0;
            while (i9 < size) {
                iZza2 += zza(zzaufVarZzb, iZza, list.get(i9));
                i9++;
            }
            return iZza2;
        }
        if (list.isEmpty()) {
            return 0;
        }
        int iZzb = 0;
        while (i9 < size) {
            iZzb += zzb(zzaufVarZzb, list.get(i9));
            i9++;
        }
        return zzaqt.zzy(iZzb) + zzaqt.zzy(iZza << 3) + iZzb;
    }

    public static zzard zze() {
        return zzd;
    }

    public static void zzi(zzaqt zzaqtVar, zzauf zzaufVar, int i9, Object obj) throws IOException {
        if (zzaufVar == zzauf.zzj) {
            zzaqtVar.zzs(i9, 3);
            ((zzasr) obj).zzaM(zzaqtVar);
            zzaqtVar.zzs(i9, 4);
            return;
        }
        zzaqtVar.zzs(i9, zzaufVar.zza());
        zzaug zzaugVar = zzaug.INT;
        switch (zzaufVar.ordinal()) {
            case 0:
                zzaqtVar.zzk(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                zzaqtVar.zzi(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                zzaqtVar.zzw(((Long) obj).longValue());
                break;
            case 3:
                zzaqtVar.zzw(((Long) obj).longValue());
                break;
            case 4:
                zzaqtVar.zzm(((Integer) obj).intValue());
                break;
            case 5:
                zzaqtVar.zzk(((Long) obj).longValue());
                break;
            case 6:
                zzaqtVar.zzi(((Integer) obj).intValue());
                break;
            case 7:
                zzaqtVar.zzb(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof zzaqj)) {
                    zzaqtVar.zzr((String) obj);
                } else {
                    zzaqtVar.zzg((zzaqj) obj);
                }
                break;
            case 9:
                ((zzasr) obj).zzaM(zzaqtVar);
                break;
            case 10:
                zzaqtVar.zzn((zzasr) obj);
                break;
            case 11:
                if (!(obj instanceof zzaqj)) {
                    byte[] bArr = (byte[]) obj;
                    zzaqtVar.zze(bArr, 0, bArr.length);
                } else {
                    zzaqtVar.zzg((zzaqj) obj);
                }
                break;
            case 12:
                zzaqtVar.zzu(((Integer) obj).intValue());
                break;
            case 13:
                if (!(obj instanceof zzaro)) {
                    zzaqtVar.zzm(((Integer) obj).intValue());
                } else {
                    zzaqtVar.zzm(((zzaro) obj).zza());
                }
                break;
            case 14:
                zzaqtVar.zzi(((Integer) obj).intValue());
                break;
            case 15:
                zzaqtVar.zzk(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                zzaqtVar.zzu((iIntValue >> 31) ^ (iIntValue + iIntValue));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                zzaqtVar.zzw((jLongValue >> 63) ^ (jLongValue + jLongValue));
                break;
        }
    }

    private static boolean zzk(Map.Entry entry) {
        zzarc zzarcVar = (zzarc) entry.getKey();
        if (zzarcVar.zzc() != zzaug.MESSAGE) {
            return true;
        }
        if (!zzarcVar.zze()) {
            return zzl(entry.getValue());
        }
        List list = (List) entry.getValue();
        int size = list.size();
        for (int i9 = 0; i9 < size; i9++) {
            if (!zzl(list.get(i9))) {
                return false;
            }
        }
        return true;
    }

    private static boolean zzl(Object obj) {
        if (obj instanceof zzass) {
            return ((zzass) obj).zzaO();
        }
        if (obj instanceof zzary) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    private static final int zzm(Map.Entry entry) {
        int i9;
        int iZzy;
        int iZzx;
        zzarc zzarcVar = (zzarc) entry.getKey();
        Object value = entry.getValue();
        if (zzarcVar.zzc() != zzaug.MESSAGE || zzarcVar.zze() || zzarcVar.zzd()) {
            return zzc(zzarcVar, value);
        }
        if (value instanceof zzary) {
            int iZza = ((zzarc) entry.getKey()).zza();
            int iZzy2 = zzaqt.zzy(8);
            i9 = iZzy2 + iZzy2;
            iZzy = zzaqt.zzy(iZza) + zzaqt.zzy(16);
            int iZzy3 = zzaqt.zzy(24);
            int iZza2 = ((zzary) value).zza();
            iZzx = e.c(iZza2, iZza2, iZzy3);
        } else {
            int iZza3 = ((zzarc) entry.getKey()).zza();
            int iZzy4 = zzaqt.zzy(8);
            i9 = iZzy4 + iZzy4;
            iZzy = zzaqt.zzy(iZza3) + zzaqt.zzy(16);
            iZzx = zzaqt.zzx((zzasr) value) + zzaqt.zzy(24);
        }
        return i9 + iZzy + iZzx;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:32:? A[RETURN, SYNTHETIC] */
    private static final void zzn(zzarc zzarcVar, Object obj) {
        boolean z10;
        zzarcVar.zzb();
        obj.getClass();
        zzauf zzaufVar = zzauf.zza;
        zzaug zzaugVar = zzaug.INT;
        switch (r0.zzb()) {
            case INT:
                z10 = obj instanceof Integer;
                if (z10) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzarcVar.zza()), zzarcVar.zzb().zzb(), obj.getClass().getName()));
            case LONG:
                z10 = obj instanceof Long;
                if (z10) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzarcVar.zza()), zzarcVar.zzb().zzb(), obj.getClass().getName()));
            case FLOAT:
                z10 = obj instanceof Float;
                if (z10) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzarcVar.zza()), zzarcVar.zzb().zzb(), obj.getClass().getName()));
            case DOUBLE:
                z10 = obj instanceof Double;
                if (z10) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzarcVar.zza()), zzarcVar.zzb().zzb(), obj.getClass().getName()));
            case BOOLEAN:
                z10 = obj instanceof Boolean;
                if (z10) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzarcVar.zza()), zzarcVar.zzb().zzb(), obj.getClass().getName()));
            case STRING:
                z10 = obj instanceof String;
                if (z10) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzarcVar.zza()), zzarcVar.zzb().zzb(), obj.getClass().getName()));
            case BYTE_STRING:
                if ((obj instanceof zzaqj) || (obj instanceof byte[])) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzarcVar.zza()), zzarcVar.zzb().zzb(), obj.getClass().getName()));
            case ENUM:
                if ((obj instanceof Integer) || (obj instanceof zzaro)) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzarcVar.zza()), zzarcVar.zzb().zzb(), obj.getClass().getName()));
            case MESSAGE:
                if ((obj instanceof zzasr) || (obj instanceof zzary)) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzarcVar.zza()), zzarcVar.zzb().zzb(), obj.getClass().getName()));
            default:
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzarcVar.zza()), zzarcVar.zzb().zzb(), obj.getClass().getName()));
        }
    }

    public final /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        zzard zzardVar = new zzard();
        zzatl zzatlVar = this.zza;
        int iZzc = zzatlVar.zzc();
        for (int i9 = 0; i9 < iZzc; i9++) {
            Map.Entry entryZzg = zzatlVar.zzg(i9);
            zzardVar.zzh((zzarc) ((zzath) entryZzg).zza(), entryZzg.getValue());
        }
        for (Map.Entry entry : zzatlVar.zzd()) {
            zzardVar.zzh((zzarc) entry.getKey(), entry.getValue());
        }
        zzardVar.zzc = this.zzc;
        return zzardVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzard) {
            return this.zza.equals(((zzard) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final int zzd() {
        zzatl zzatlVar = this.zza;
        int iZzc = zzatlVar.zzc();
        int iZzm = 0;
        for (int i9 = 0; i9 < iZzc; i9++) {
            iZzm += zzm(zzatlVar.zzg(i9));
        }
        Iterator it = zzatlVar.zzd().iterator();
        while (it.hasNext()) {
            iZzm += zzm((Map.Entry) it.next());
        }
        return iZzm;
    }

    public final Iterator zzf() {
        zzatl zzatlVar = this.zza;
        if (zzatlVar.isEmpty()) {
            return Collections.emptyIterator();
        }
        return this.zzc ? new zzarw(zzatlVar.entrySet().iterator()) : zzatlVar.entrySet().iterator();
    }

    public final void zzg() {
        if (this.zzb) {
            return;
        }
        zzatl zzatlVar = this.zza;
        int iZzc = zzatlVar.zzc();
        for (int i9 = 0; i9 < iZzc; i9++) {
            Object value = zzatlVar.zzg(i9).getValue();
            if (value instanceof zzarm) {
                ((zzarm) value).zzaF();
            }
        }
        Iterator it = zzatlVar.zzd().iterator();
        while (it.hasNext()) {
            Object value2 = ((Map.Entry) it.next()).getValue();
            if (value2 instanceof zzarm) {
                ((zzarm) value2).zzaF();
            }
        }
        zzatlVar.zza();
        this.zzb = true;
    }

    public final void zzh(zzarc zzarcVar, Object obj) {
        if (!zzarcVar.zze()) {
            zzn(zzarcVar, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            List list = (List) obj;
            int size = list.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i9 = 0; i9 < size; i9++) {
                Object obj2 = list.get(i9);
                zzn(zzarcVar, obj2);
                arrayList.add(obj2);
            }
            obj = arrayList;
        }
        if (obj instanceof zzary) {
            this.zzc = true;
        }
        this.zza.put(zzarcVar, obj);
    }

    public final boolean zzj() {
        zzatl zzatlVar = this.zza;
        int iZzc = zzatlVar.zzc();
        for (int i9 = 0; i9 < iZzc; i9++) {
            if (!zzk(zzatlVar.zzg(i9))) {
                return false;
            }
        }
        Iterator it = zzatlVar.zzd().iterator();
        while (it.hasNext()) {
            if (!zzk((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    private zzard(boolean z10) {
        zzg();
        zzg();
    }
}
