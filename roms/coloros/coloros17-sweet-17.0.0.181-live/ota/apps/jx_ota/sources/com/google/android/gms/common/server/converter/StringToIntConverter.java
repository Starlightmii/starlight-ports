package com.google.android.gms.common.server.converter;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.HashMap;
import o4.a;

/* JADX INFO: loaded from: classes.dex */
public final class StringToIntConverter extends AbstractSafeParcelable {
    public static final Parcelable.Creator<StringToIntConverter> CREATOR = new a(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5152a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f5153b = new HashMap();
    public final SparseArray c = new SparseArray();

    public StringToIntConverter(ArrayList arrayList, int i9) {
        this.f5152a = i9;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            zac zacVar = (zac) arrayList.get(i10);
            String str = zacVar.f5157b;
            int i11 = zacVar.c;
            this.f5153b.put(str, Integer.valueOf(i11));
            this.c.put(i11, str);
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iI0 = s4.a.i0(20293, parcel);
        s4.a.h0(parcel, 1, 4);
        parcel.writeInt(this.f5152a);
        ArrayList arrayList = new ArrayList();
        HashMap map = this.f5153b;
        for (String str : map.keySet()) {
            arrayList.add(new zac(str, ((Integer) map.get(str)).intValue()));
        }
        s4.a.g0(parcel, 2, arrayList, false);
        s4.a.j0(parcel, iI0);
    }
}
