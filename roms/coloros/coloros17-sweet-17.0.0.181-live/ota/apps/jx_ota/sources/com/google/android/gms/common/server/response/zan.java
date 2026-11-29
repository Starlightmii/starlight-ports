package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import i4.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import o4.a;

/* JADX INFO: loaded from: classes.dex */
public final class zan extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zan> CREATOR = new a(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5176a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f5177b;
    public final String c;

    public zan(int i9, String str, ArrayList arrayList) {
        this.f5176a = i9;
        HashMap map = new HashMap();
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            zal zalVar = (zal) arrayList.get(i10);
            String str2 = zalVar.f5173b;
            HashMap map2 = new HashMap();
            ArrayList arrayList2 = zalVar.c;
            l.d(arrayList2);
            int size2 = arrayList2.size();
            for (int i11 = 0; i11 < size2; i11++) {
                zam zamVar = (zam) arrayList2.get(i11);
                map2.put(zamVar.f5175b, zamVar.c);
            }
            map.put(str2, map2);
        }
        this.f5177b = map;
        l.d(str);
        this.c = str;
        Iterator it = map.keySet().iterator();
        while (it.hasNext()) {
            Map map3 = (Map) map.get((String) it.next());
            Iterator it2 = map3.keySet().iterator();
            while (it2.hasNext()) {
                ((FastJsonResponse$Field) map3.get((String) it2.next())).f5165j = this;
            }
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        HashMap map = this.f5177b;
        for (String str : map.keySet()) {
            sb2.append(str);
            sb2.append(":\n");
            Map map2 = (Map) map.get(str);
            for (String str2 : map2.keySet()) {
                sb2.append("  ");
                sb2.append(str2);
                sb2.append(": ");
                sb2.append(map2.get(str2));
            }
        }
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iI0 = s4.a.i0(20293, parcel);
        s4.a.h0(parcel, 1, 4);
        parcel.writeInt(this.f5176a);
        ArrayList arrayList = new ArrayList();
        HashMap map = this.f5177b;
        for (String str : map.keySet()) {
            arrayList.add(new zal(str, (Map) map.get(str)));
        }
        s4.a.g0(parcel, 2, arrayList, false);
        s4.a.d0(parcel, 3, this.c, false);
        s4.a.j0(parcel, iI0);
    }
}
