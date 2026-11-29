package com.google.android.gms.common.server.response;

import aa.g;
import android.os.Parcel;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.server.converter.StringToIntConverter;
import com.google.android.gms.common.server.converter.zaa;
import com.heytap.nearx.tangramconfig.strategy.Fields;
import p4.a;

/* JADX INFO: loaded from: classes.dex */
public class FastJsonResponse$Field<I, O> extends AbstractSafeParcelable {
    public static final a CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5159b;
    public final boolean c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f5160e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f5161f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f5162g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Class f5163h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f5164i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public zan f5165j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final StringToIntConverter f5166p;

    public FastJsonResponse$Field(int i9, int i10, boolean z10, int i11, boolean z11, String str, int i12, String str2, zaa zaaVar) {
        this.f5158a = i9;
        this.f5159b = i10;
        this.c = z10;
        this.d = i11;
        this.f5160e = z11;
        this.f5161f = str;
        this.f5162g = i12;
        if (str2 == null) {
            this.f5163h = null;
            this.f5164i = null;
        } else {
            this.f5163h = SafeParcelResponse.class;
            this.f5164i = str2;
        }
        if (zaaVar == null) {
            this.f5166p = null;
            return;
        }
        StringToIntConverter stringToIntConverter = zaaVar.f5155b;
        if (stringToIntConverter == null) {
            throw new IllegalStateException("There was no converter wrapped in this ConverterWrapper.");
        }
        this.f5166p = stringToIntConverter;
    }

    public static FastJsonResponse$Field k(int i9, String str) {
        return new FastJsonResponse$Field(7, true, 7, true, str, i9, null);
    }

    public final String toString() {
        g gVar = new g(this);
        gVar.a(Integer.valueOf(this.f5158a), Fields.VERSION_CODE);
        gVar.a(Integer.valueOf(this.f5159b), "typeIn");
        gVar.a(Boolean.valueOf(this.c), "typeInArray");
        gVar.a(Integer.valueOf(this.d), "typeOut");
        gVar.a(Boolean.valueOf(this.f5160e), "typeOutArray");
        gVar.a(this.f5161f, "outputFieldName");
        gVar.a(Integer.valueOf(this.f5162g), "safeParcelFieldId");
        String str = this.f5164i;
        if (str == null) {
            str = null;
        }
        gVar.a(str, "concreteTypeName");
        Class cls = this.f5163h;
        if (cls != null) {
            gVar.a(cls.getCanonicalName(), "concreteType.class");
        }
        StringToIntConverter stringToIntConverter = this.f5166p;
        if (stringToIntConverter != null) {
            gVar.a(stringToIntConverter.getClass().getCanonicalName(), "converterName");
        }
        return gVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iI0 = s4.a.i0(20293, parcel);
        s4.a.h0(parcel, 1, 4);
        parcel.writeInt(this.f5158a);
        s4.a.h0(parcel, 2, 4);
        parcel.writeInt(this.f5159b);
        s4.a.h0(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        s4.a.h0(parcel, 4, 4);
        parcel.writeInt(this.d);
        s4.a.h0(parcel, 5, 4);
        parcel.writeInt(this.f5160e ? 1 : 0);
        s4.a.d0(parcel, 6, this.f5161f, false);
        s4.a.h0(parcel, 7, 4);
        parcel.writeInt(this.f5162g);
        zaa zaaVar = null;
        String str = this.f5164i;
        if (str == null) {
            str = null;
        }
        s4.a.d0(parcel, 8, str, false);
        StringToIntConverter stringToIntConverter = this.f5166p;
        if (stringToIntConverter != null) {
            if (!(stringToIntConverter instanceof StringToIntConverter)) {
                throw new IllegalArgumentException("Unsupported safe parcelable field converter class.");
            }
            zaaVar = new zaa(stringToIntConverter);
        }
        s4.a.c0(parcel, 9, zaaVar, i9, false);
        s4.a.j0(parcel, iI0);
    }

    public FastJsonResponse$Field(int i9, boolean z10, int i10, boolean z11, String str, int i11, Class cls) {
        this.f5158a = 1;
        this.f5159b = i9;
        this.c = z10;
        this.d = i10;
        this.f5160e = z11;
        this.f5161f = str;
        this.f5162g = i11;
        this.f5163h = cls;
        if (cls == null) {
            this.f5164i = null;
        } else {
            this.f5164i = cls.getCanonicalName();
        }
        this.f5166p = null;
    }
}
