package com.google.android.gms.internal.amapi;

import androidx.view.e;
import com.google.android.gms.internal.amapi.zzapr;
import com.google.android.gms.internal.amapi.zzaps;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzapr<MessageType extends zzaps<MessageType, BuilderType>, BuilderType extends zzapr<MessageType, BuilderType>> implements zzasq {
    private static void zza(List list, int i9) {
        String strH = e.h(list.size() - i9, "Element at index ", " is null.");
        int size = list.size();
        while (true) {
            size--;
            if (size < i9) {
                throw new NullPointerException(strH);
            }
            list.remove(size);
        }
    }

    public static void zzx(Iterable iterable, List list) {
        iterable.getClass();
        if (iterable instanceof zzasc) {
            List listZza = ((zzasc) iterable).zza();
            zzasc zzascVar = (zzasc) list;
            int size = list.size();
            for (Object obj : listZza) {
                if (obj == null) {
                    String strH = e.h(zzascVar.size() - size, "Element at index ", " is null.");
                    int size2 = zzascVar.size();
                    while (true) {
                        size2--;
                        if (size2 < size) {
                            throw new NullPointerException(strH);
                        }
                        zzascVar.remove(size2);
                    }
                } else if (obj instanceof zzaqj) {
                    zzascVar.zzb();
                } else if (obj instanceof byte[]) {
                    byte[] bArr = (byte[]) obj;
                    zzaqj.zzl(bArr, 0, bArr.length);
                    zzascVar.zzb();
                } else {
                    zzascVar.add((String) obj);
                }
            }
            return;
        }
        if (iterable instanceof zzasz) {
            list.addAll((Collection) iterable);
            return;
        }
        if (iterable instanceof Collection) {
            int size3 = ((Collection) iterable).size();
            if (list instanceof ArrayList) {
                ((ArrayList) list).ensureCapacity(list.size() + size3);
            } else if (list instanceof zzatb) {
                ((zzatb) list).zzf(list.size() + size3);
            }
        }
        int size4 = list.size();
        if (!(iterable instanceof List) || !(iterable instanceof RandomAccess)) {
            for (Object obj2 : iterable) {
                if (obj2 == null) {
                    zza(list, size4);
                }
                list.add(obj2);
            }
            return;
        }
        List list2 = (List) iterable;
        int size5 = list2.size();
        for (int i9 = 0; i9 < size5; i9++) {
            Object obj3 = list2.get(i9);
            if (obj3 == null) {
                zza(list, size4);
            }
            list.add(obj3);
        }
    }

    @Override // 
    public abstract zzapr zzw();
}
