package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.Map;
import o4.a;

/* JADX INFO: loaded from: classes.dex */
public final class zal extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zal> CREATOR = new a(6);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5173b;
    public final ArrayList c;

    public zal(int i9, String str, ArrayList arrayList) {
        this.f5172a = i9;
        this.f5173b = str;
        this.c = arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iI0 = s4.a.i0(20293, parcel);
        s4.a.h0(parcel, 1, 4);
        parcel.writeInt(this.f5172a);
        s4.a.d0(parcel, 2, this.f5173b, false);
        s4.a.g0(parcel, 3, this.c, false);
        s4.a.j0(parcel, iI0);
    }

    public zal(String str, Map map) {
        ArrayList arrayList;
        this.f5172a = 1;
        this.f5173b = str;
        if (map == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (String str2 : map.keySet()) {
                arrayList.add(new zam(str2, (FastJsonResponse$Field) map.get(str2)));
            }
        }
        this.c = arrayList;
    }
}
