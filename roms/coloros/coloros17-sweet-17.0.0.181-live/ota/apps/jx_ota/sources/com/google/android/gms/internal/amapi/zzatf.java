package com.google.android.gms.internal.amapi;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
final class zzatf {
    public static final /* synthetic */ int zza = 0;
    private static final zzats zzb;

    static {
        int i9 = zzapw.zza;
        zzb = new zzatu();
    }

    public static void zzA(int i9, List list, zzauh zzauhVar, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzauhVar.zzB(i9, list, z10);
    }

    public static void zzB(int i9, List list, zzauh zzauhVar, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzauhVar.zzD(i9, list, z10);
    }

    public static void zzC(int i9, List list, zzauh zzauhVar, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzauhVar.zzF(i9, list, z10);
    }

    public static void zzD(int i9, List list, zzauh zzauhVar, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzauhVar.zzK(i9, list, z10);
    }

    public static void zzE(int i9, List list, zzauh zzauhVar, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzauhVar.zzM(i9, list, z10);
    }

    public static boolean zzF(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    @Deprecated
    public static int zza(int i9, zzasr zzasrVar, zzate zzateVar) {
        int iZzy = zzaqt.zzy(i9 << 3);
        return ((zzaps) zzasrVar).zzam(zzateVar) + iZzy + iZzy;
    }

    public static int zzb(List list) {
        int iZzz;
        int size = list.size();
        int i9 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzarn) {
            zzarn zzarnVar = (zzarn) list;
            iZzz = 0;
            while (i9 < size) {
                iZzz += zzaqt.zzz(zzarnVar.zze(i9));
                i9++;
            }
        } else {
            iZzz = 0;
            while (i9 < size) {
                iZzz += zzaqt.zzz(((Integer) list.get(i9)).intValue());
                i9++;
            }
        }
        return iZzz;
    }

    public static int zzc(int i9, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzaqt.zzy(i9 << 3) + 4) * size;
    }

    public static int zzd(List list) {
        return list.size() * 4;
    }

    public static int zze(int i9, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzaqt.zzy(i9 << 3) + 8) * size;
    }

    public static int zzf(List list) {
        return list.size() * 8;
    }

    public static int zzg(List list) {
        int iZzz;
        int size = list.size();
        int i9 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzarn) {
            zzarn zzarnVar = (zzarn) list;
            iZzz = 0;
            while (i9 < size) {
                iZzz += zzaqt.zzz(zzarnVar.zze(i9));
                i9++;
            }
        } else {
            iZzz = 0;
            while (i9 < size) {
                iZzz += zzaqt.zzz(((Integer) list.get(i9)).intValue());
                i9++;
            }
        }
        return iZzz;
    }

    public static int zzh(List list) {
        int iZzz;
        int size = list.size();
        int i9 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzasf) {
            zzasf zzasfVar = (zzasf) list;
            iZzz = 0;
            while (i9 < size) {
                iZzz += zzaqt.zzz(zzasfVar.zze(i9));
                i9++;
            }
        } else {
            iZzz = 0;
            while (i9 < size) {
                iZzz += zzaqt.zzz(((Long) list.get(i9)).longValue());
                i9++;
            }
        }
        return iZzz;
    }

    public static int zzi(List list) {
        int iZzy;
        int size = list.size();
        int i9 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzarn) {
            zzarn zzarnVar = (zzarn) list;
            iZzy = 0;
            while (i9 < size) {
                int iZze = zzarnVar.zze(i9);
                iZzy += zzaqt.zzy((iZze >> 31) ^ (iZze + iZze));
                i9++;
            }
        } else {
            iZzy = 0;
            while (i9 < size) {
                int iIntValue = ((Integer) list.get(i9)).intValue();
                iZzy += zzaqt.zzy((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i9++;
            }
        }
        return iZzy;
    }

    public static int zzj(List list) {
        int iZzz;
        int size = list.size();
        int i9 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzasf) {
            zzasf zzasfVar = (zzasf) list;
            iZzz = 0;
            while (i9 < size) {
                long jZze = zzasfVar.zze(i9);
                iZzz += zzaqt.zzz((jZze >> 63) ^ (jZze + jZze));
                i9++;
            }
        } else {
            iZzz = 0;
            while (i9 < size) {
                long jLongValue = ((Long) list.get(i9)).longValue();
                iZzz += zzaqt.zzz((jLongValue >> 63) ^ (jLongValue + jLongValue));
                i9++;
            }
        }
        return iZzz;
    }

    public static int zzk(List list) {
        int iZzy;
        int size = list.size();
        int i9 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzarn) {
            zzarn zzarnVar = (zzarn) list;
            iZzy = 0;
            while (i9 < size) {
                iZzy += zzaqt.zzy(zzarnVar.zze(i9));
                i9++;
            }
        } else {
            iZzy = 0;
            while (i9 < size) {
                iZzy += zzaqt.zzy(((Integer) list.get(i9)).intValue());
                i9++;
            }
        }
        return iZzy;
    }

    public static int zzl(List list) {
        int iZzz;
        int size = list.size();
        int i9 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzasf) {
            zzasf zzasfVar = (zzasf) list;
            iZzz = 0;
            while (i9 < size) {
                iZzz += zzaqt.zzz(zzasfVar.zze(i9));
                i9++;
            }
        } else {
            iZzz = 0;
            while (i9 < size) {
                iZzz += zzaqt.zzz(((Long) list.get(i9)).longValue());
                i9++;
            }
        }
        return iZzz;
    }

    public static zzats zzm() {
        return zzb;
    }

    public static Object zzn(Object obj, int i9, List list, zzarp zzarpVar, Object obj2, zzats zzatsVar) {
        if (zzarpVar == null) {
            return obj2;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i10 = 0;
            for (int i11 = 0; i11 < size; i11++) {
                Integer num = (Integer) list.get(i11);
                int iIntValue = num.intValue();
                if (zzarpVar.zza(iIntValue)) {
                    if (i11 != i10) {
                        list.set(i10, num);
                    }
                    i10++;
                } else {
                    obj2 = zzo(obj, i9, iIntValue, obj2, zzatsVar);
                }
            }
            if (i10 != size) {
                list.subList(i10, size).clear();
                return obj2;
            }
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iIntValue2 = ((Integer) it.next()).intValue();
                if (!zzarpVar.zza(iIntValue2)) {
                    obj2 = zzo(obj, i9, iIntValue2, obj2, zzatsVar);
                    it.remove();
                }
            }
        }
        return obj2;
    }

    public static Object zzo(Object obj, int i9, int i10, Object obj2, zzats zzatsVar) {
        if (obj2 == null) {
            obj2 = zzatsVar.zza(obj);
        }
        zzatsVar.zzh(obj2, i9, i10);
        return obj2;
    }

    public static void zzp(zzaqz zzaqzVar, Object obj, Object obj2) {
        if (((zzarj) obj2).zzb.zza.isEmpty()) {
            return;
        }
        throw null;
    }

    public static void zzq(zzats zzatsVar, Object obj, Object obj2) {
        zzarm zzarmVar = (zzarm) obj;
        zzatt zzattVarZze = zzarmVar.zzc;
        zzatt zzattVar = ((zzarm) obj2).zzc;
        if (!zzatt.zzc().equals(zzattVar)) {
            if (zzatt.zzc().equals(zzattVarZze)) {
                zzattVarZze = zzatt.zze(zzattVarZze, zzattVar);
            } else {
                zzattVarZze.zzd(zzattVar);
            }
        }
        zzarmVar.zzc = zzattVarZze;
    }

    public static void zzr(int i9, List list, zzauh zzauhVar, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzauhVar.zzc(i9, list, z10);
    }

    public static void zzs(int i9, List list, zzauh zzauhVar, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzauhVar.zzg(i9, list, z10);
    }

    public static void zzt(int i9, List list, zzauh zzauhVar, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzauhVar.zzj(i9, list, z10);
    }

    public static void zzu(int i9, List list, zzauh zzauhVar, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzauhVar.zzl(i9, list, z10);
    }

    public static void zzv(int i9, List list, zzauh zzauhVar, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzauhVar.zzn(i9, list, z10);
    }

    public static void zzw(int i9, List list, zzauh zzauhVar, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzauhVar.zzp(i9, list, z10);
    }

    public static void zzx(int i9, List list, zzauh zzauhVar, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzauhVar.zzs(i9, list, z10);
    }

    public static void zzy(int i9, List list, zzauh zzauhVar, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzauhVar.zzu(i9, list, z10);
    }

    public static void zzz(int i9, List list, zzauh zzauhVar, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzauhVar.zzz(i9, list, z10);
    }
}
