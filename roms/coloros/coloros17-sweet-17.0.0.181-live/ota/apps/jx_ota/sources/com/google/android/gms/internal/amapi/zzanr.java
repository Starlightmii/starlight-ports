package com.google.android.gms.internal.amapi;

import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
final class zzanr extends AbstractMap {
    private static final Comparator zza = new zzano();
    private final Object[] zzb;
    private final int[] zzc;
    private final Set zzd = new zzanq(this, -1);
    private Integer zze = null;
    private String zzf = null;

    public zzanr(zzanr zzanrVar, zzanr zzanrVar2) {
        Object objZzc;
        Object[] objArr;
        int size = zzanrVar2.size() + zzanrVar.size();
        int i9 = zzanrVar.zzc[zzanrVar.size()] + zzanrVar2.zzc[zzanrVar2.size()];
        int i10 = size + 1;
        Object[] objArr2 = new Object[i9];
        int[] iArr = new int[i10];
        int i11 = 0;
        iArr[0] = size;
        Map.Entry entryZze = zzanrVar.zze(0);
        int i12 = size;
        Map.Entry entryZze2 = zzanrVar2.zze(0);
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        while (true) {
            if (entryZze == null && entryZze2 == null) {
                break;
            }
            i13++;
            if (entryZze != null) {
                if (entryZze2 != null) {
                    int iCompareTo = ((String) entryZze.getKey()).compareTo((String) entryZze2.getKey());
                    if (iCompareTo == 0) {
                        int i16 = i14 + 1;
                        int i17 = i15 + 1;
                        objArr2[i13] = zzf((String) entryZze.getKey(), i13);
                        zzanq zzanqVar = (zzanq) entryZze.getValue();
                        zzanq zzanqVar2 = (zzanq) entryZze2.getValue();
                        int i18 = i11;
                        int i19 = i18;
                        while (true) {
                            if (i19 >= zzanqVar.zza() - zzanqVar.zzb() && i18 >= zzanqVar2.zza() - zzanqVar2.zzb()) {
                                break;
                            }
                            int iCompare = i19 == zzanqVar.zza() - zzanqVar.zzb() ? 1 : i18 == zzanqVar2.zza() - zzanqVar2.zzb() ? -1 : i11;
                            if (iCompare == 0) {
                                iCompare = zzant.zza.compare(zzanqVar.zzc(i19), zzanqVar2.zzc(i18));
                            }
                            if (iCompare < 0) {
                                objZzc = zzanqVar.zzc(i19);
                                i19++;
                            } else {
                                int i20 = i18 + 1;
                                Object objZzc2 = zzanqVar2.zzc(i18);
                                i19 = iCompare == 0 ? i19 + 1 : i19;
                                objZzc = objZzc2;
                                i18 = i20;
                            }
                            objArr2[i12] = objZzc;
                            i12++;
                            i16 = i16;
                            i11 = 0;
                        }
                        iArr[i13] = i12;
                        entryZze = zzanrVar.zze(i17);
                        entryZze2 = zzanrVar2.zze(i16);
                        i14 = i16;
                        i15 = i17;
                    } else {
                        if (iCompareTo < 0) {
                        }
                        i11 = 0;
                    }
                }
                int i21 = i15 + 1;
                int iZzd = zzd(entryZze, i13, i12, objArr2, iArr);
                entryZze = zzanrVar.zze(i21);
                i12 = iZzd;
                i15 = i21;
                i11 = 0;
            }
            int i22 = i14 + 1;
            int iZzd2 = zzd(entryZze2, i13, i12, objArr2, iArr);
            entryZze2 = zzanrVar2.zze(i22);
            i12 = iZzd2;
            i14 = i22;
            i11 = 0;
        }
        int i23 = iArr[i11];
        int i24 = i23 - i13;
        if (i24 != 0) {
            for (int i25 = i11; i25 <= i13; i25++) {
                iArr[i25] = iArr[i25] - i24;
            }
            int i26 = iArr[i13];
            int i27 = i26 - i13;
            if (zzg(i9, i26)) {
                objArr = new Object[i26];
                System.arraycopy(objArr2, i11, objArr, i11, i13);
            } else {
                objArr = objArr2;
            }
            System.arraycopy(objArr2, i23, objArr, i13, i27);
            objArr2 = objArr;
        }
        this.zzb = objArr2;
        int i28 = iArr[i11] + 1;
        this.zzc = zzg(i10, i28) ? Arrays.copyOf(iArr, i28) : iArr;
    }

    private final int zzd(Map.Entry entry, int i9, int i10, Object[] objArr, int[] iArr) {
        zzanq zzanqVar = (zzanq) entry.getValue();
        int iZza = zzanqVar.zza() - zzanqVar.zzb();
        System.arraycopy(zzanqVar.zzb.zzb, zzanqVar.zzb(), objArr, i10, iZza);
        objArr[i9] = zzf((String) entry.getKey(), i9);
        int i11 = i10 + iZza;
        iArr[i9 + 1] = i11;
        return i11;
    }

    private final Map.Entry zze(int i9) {
        if (i9 < this.zzc[0]) {
            return (Map.Entry) this.zzb[i9];
        }
        return null;
    }

    private final Map.Entry zzf(String str, int i9) {
        return new AbstractMap.SimpleImmutableEntry(str, new zzanq(this, i9));
    }

    private static boolean zzg(int i9, int i10) {
        return i9 > 16 && i9 * 9 > i10 * 10;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return this.zzd;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        if (this.zze == null) {
            this.zze = Integer.valueOf(super.hashCode());
        }
        return this.zze.intValue();
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        if (this.zzf == null) {
            this.zzf = super.toString();
        }
        return this.zzf;
    }

    public zzanr(List list) {
        Iterator it = list.iterator();
        if (!it.hasNext()) {
            int size = list.size();
            Object[] objArr = new Object[size];
            Iterator it2 = list.iterator();
            if (!it2.hasNext()) {
                int[] iArr = {0};
                this.zzb = zzg(size, 0) ? Arrays.copyOf(objArr, 0) : objArr;
                this.zzc = iArr;
                return;
            }
            zzann.zza((zzann) it2.next());
            throw null;
        }
        zzann.zza((zzann) it.next());
        throw null;
    }
}
