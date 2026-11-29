package com.google.android.gms.common.server.response;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import android.util.SparseArray;
import androidx.view.e;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader$ParseException;
import com.google.android.gms.common.server.converter.StringToIntConverter;
import i4.l;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import o4.a;
import r4.b;
import re.c;

/* JADX INFO: loaded from: classes.dex */
public class SafeParcelResponse extends FastSafeParcelableJsonResponse {
    public static final Parcelable.Creator<SafeParcelResponse> CREATOR = new a(7);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Parcel f5168b;
    public final int c;
    public final zan d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f5169e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5170f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5171g;

    public SafeParcelResponse(int i9, Parcel parcel, zan zanVar) {
        this.f5167a = i9;
        l.d(parcel);
        this.f5168b = parcel;
        this.c = 2;
        this.d = zanVar;
        this.f5169e = zanVar == null ? null : zanVar.c;
        this.f5170f = 2;
    }

    public static void r(StringBuilder sb2, Map map, Parcel parcel) {
        SparseArray sparseArray = new SparseArray();
        for (Map.Entry entry : map.entrySet()) {
            sparseArray.put(((FastJsonResponse$Field) entry.getValue()).f5162g, entry);
        }
        sb2.append('{');
        int iJ0 = c.j0(parcel);
        boolean z10 = false;
        while (parcel.dataPosition() < iJ0) {
            int i9 = parcel.readInt();
            Map.Entry entry2 = (Map.Entry) sparseArray.get((char) i9);
            if (entry2 != null) {
                if (z10) {
                    sb2.append(",");
                }
                String str = (String) entry2.getKey();
                FastJsonResponse$Field fastJsonResponse$Field = (FastJsonResponse$Field) entry2.getValue();
                sb2.append("\"");
                sb2.append(str);
                sb2.append("\":");
                StringToIntConverter stringToIntConverter = fastJsonResponse$Field.f5166p;
                BigInteger bigInteger = null;
                BigInteger bigInteger2 = null;
                Parcel[] parcelArr = null;
                String[] strArrCreateStringArray = null;
                boolean[] zArrCreateBooleanArray = null;
                BigDecimal[] bigDecimalArr = null;
                double[] dArrCreateDoubleArray = null;
                float[] fArrCreateFloatArray = null;
                long[] jArrCreateLongArray = null;
                BigInteger[] bigIntegerArr = null;
                Parcel parcelObtain = null;
                int i10 = fastJsonResponse$Field.d;
                if (stringToIntConverter != null) {
                    switch (i10) {
                        case 0:
                            t(sb2, fastJsonResponse$Field, FastSafeParcelableJsonResponse.o(fastJsonResponse$Field, Integer.valueOf(c.R(i9, parcel))));
                            break;
                        case 1:
                            int iU = c.U(i9, parcel);
                            int iDataPosition = parcel.dataPosition();
                            if (iU != 0) {
                                byte[] bArrCreateByteArray = parcel.createByteArray();
                                parcel.setDataPosition(iDataPosition + iU);
                                bigInteger2 = new BigInteger(bArrCreateByteArray);
                            }
                            t(sb2, fastJsonResponse$Field, FastSafeParcelableJsonResponse.o(fastJsonResponse$Field, bigInteger2));
                            break;
                        case 2:
                            t(sb2, fastJsonResponse$Field, FastSafeParcelableJsonResponse.o(fastJsonResponse$Field, Long.valueOf(c.S(i9, parcel))));
                            break;
                        case 3:
                            c.l0(parcel, i9, 4);
                            t(sb2, fastJsonResponse$Field, FastSafeParcelableJsonResponse.o(fastJsonResponse$Field, Float.valueOf(parcel.readFloat())));
                            break;
                        case 4:
                            c.l0(parcel, i9, 8);
                            t(sb2, fastJsonResponse$Field, FastSafeParcelableJsonResponse.o(fastJsonResponse$Field, Double.valueOf(parcel.readDouble())));
                            break;
                        case 5:
                            t(sb2, fastJsonResponse$Field, FastSafeParcelableJsonResponse.o(fastJsonResponse$Field, c.n(i9, parcel)));
                            break;
                        case 6:
                            t(sb2, fastJsonResponse$Field, FastSafeParcelableJsonResponse.o(fastJsonResponse$Field, Boolean.valueOf(c.P(i9, parcel))));
                            break;
                        case 7:
                            t(sb2, fastJsonResponse$Field, FastSafeParcelableJsonResponse.o(fastJsonResponse$Field, c.t(i9, parcel)));
                            break;
                        case 8:
                        case 9:
                            t(sb2, fastJsonResponse$Field, FastSafeParcelableJsonResponse.o(fastJsonResponse$Field, c.p(i9, parcel)));
                            break;
                        case 10:
                            Bundle bundleO = c.o(i9, parcel);
                            HashMap map2 = new HashMap();
                            for (String str2 : bundleO.keySet()) {
                                String string = bundleO.getString(str2);
                                l.d(string);
                                map2.put(str2, string);
                            }
                            t(sb2, fastJsonResponse$Field, FastSafeParcelableJsonResponse.o(fastJsonResponse$Field, map2));
                            break;
                        case 11:
                            throw new IllegalArgumentException("Method does not accept concrete type.");
                        default:
                            throw new IllegalArgumentException(e.f(i10, "Unknown field out type = "));
                    }
                } else {
                    boolean z11 = fastJsonResponse$Field.f5160e;
                    String str3 = fastJsonResponse$Field.f5164i;
                    if (z11) {
                        sb2.append("[");
                        switch (i10) {
                            case 0:
                                int[] iArrQ = c.q(i9, parcel);
                                int length = iArrQ.length;
                                for (int i11 = 0; i11 < length; i11++) {
                                    if (i11 != 0) {
                                        sb2.append(",");
                                    }
                                    sb2.append(iArrQ[i11]);
                                }
                                break;
                            case 1:
                                int iU2 = c.U(i9, parcel);
                                int iDataPosition2 = parcel.dataPosition();
                                if (iU2 != 0) {
                                    int i12 = parcel.readInt();
                                    bigIntegerArr = new BigInteger[i12];
                                    for (int i13 = 0; i13 < i12; i13++) {
                                        bigIntegerArr[i13] = new BigInteger(parcel.createByteArray());
                                    }
                                    parcel.setDataPosition(iDataPosition2 + iU2);
                                }
                                int length2 = bigIntegerArr.length;
                                for (int i14 = 0; i14 < length2; i14++) {
                                    if (i14 != 0) {
                                        sb2.append(",");
                                    }
                                    sb2.append(bigIntegerArr[i14]);
                                }
                                break;
                            case 2:
                                int iU3 = c.U(i9, parcel);
                                int iDataPosition3 = parcel.dataPosition();
                                if (iU3 != 0) {
                                    jArrCreateLongArray = parcel.createLongArray();
                                    parcel.setDataPosition(iDataPosition3 + iU3);
                                }
                                int length3 = jArrCreateLongArray.length;
                                for (int i15 = 0; i15 < length3; i15++) {
                                    if (i15 != 0) {
                                        sb2.append(",");
                                    }
                                    sb2.append(jArrCreateLongArray[i15]);
                                }
                                break;
                            case 3:
                                int iU4 = c.U(i9, parcel);
                                int iDataPosition4 = parcel.dataPosition();
                                if (iU4 != 0) {
                                    fArrCreateFloatArray = parcel.createFloatArray();
                                    parcel.setDataPosition(iDataPosition4 + iU4);
                                }
                                int length4 = fArrCreateFloatArray.length;
                                for (int i16 = 0; i16 < length4; i16++) {
                                    if (i16 != 0) {
                                        sb2.append(",");
                                    }
                                    sb2.append(fArrCreateFloatArray[i16]);
                                }
                                break;
                            case 4:
                                int iU5 = c.U(i9, parcel);
                                int iDataPosition5 = parcel.dataPosition();
                                if (iU5 != 0) {
                                    dArrCreateDoubleArray = parcel.createDoubleArray();
                                    parcel.setDataPosition(iDataPosition5 + iU5);
                                }
                                int length5 = dArrCreateDoubleArray.length;
                                for (int i17 = 0; i17 < length5; i17++) {
                                    if (i17 != 0) {
                                        sb2.append(",");
                                    }
                                    sb2.append(dArrCreateDoubleArray[i17]);
                                }
                                break;
                            case 5:
                                int iU6 = c.U(i9, parcel);
                                int iDataPosition6 = parcel.dataPosition();
                                if (iU6 != 0) {
                                    int i18 = parcel.readInt();
                                    bigDecimalArr = new BigDecimal[i18];
                                    for (int i19 = 0; i19 < i18; i19++) {
                                        bigDecimalArr[i19] = new BigDecimal(new BigInteger(parcel.createByteArray()), parcel.readInt());
                                    }
                                    parcel.setDataPosition(iDataPosition6 + iU6);
                                }
                                int length6 = bigDecimalArr.length;
                                for (int i20 = 0; i20 < length6; i20++) {
                                    if (i20 != 0) {
                                        sb2.append(",");
                                    }
                                    sb2.append(bigDecimalArr[i20]);
                                }
                                break;
                            case 6:
                                int iU7 = c.U(i9, parcel);
                                int iDataPosition7 = parcel.dataPosition();
                                if (iU7 != 0) {
                                    zArrCreateBooleanArray = parcel.createBooleanArray();
                                    parcel.setDataPosition(iDataPosition7 + iU7);
                                }
                                int length7 = zArrCreateBooleanArray.length;
                                for (int i21 = 0; i21 < length7; i21++) {
                                    if (i21 != 0) {
                                        sb2.append(",");
                                    }
                                    sb2.append(zArrCreateBooleanArray[i21]);
                                }
                                break;
                            case 7:
                                int iU8 = c.U(i9, parcel);
                                int iDataPosition8 = parcel.dataPosition();
                                if (iU8 != 0) {
                                    strArrCreateStringArray = parcel.createStringArray();
                                    parcel.setDataPosition(iDataPosition8 + iU8);
                                }
                                int length8 = strArrCreateStringArray.length;
                                for (int i22 = 0; i22 < length8; i22++) {
                                    if (i22 != 0) {
                                        sb2.append(",");
                                    }
                                    sb2.append("\"");
                                    sb2.append(strArrCreateStringArray[i22]);
                                    sb2.append("\"");
                                }
                                break;
                            case 8:
                            case 9:
                            case 10:
                                throw new UnsupportedOperationException("List of type BASE64, BASE64_URL_SAFE, or STRING_MAP is not supported");
                            case 11:
                                int iU9 = c.U(i9, parcel);
                                int iDataPosition9 = parcel.dataPosition();
                                if (iU9 != 0) {
                                    int i23 = parcel.readInt();
                                    Parcel[] parcelArr2 = new Parcel[i23];
                                    for (int i24 = 0; i24 < i23; i24++) {
                                        int i25 = parcel.readInt();
                                        if (i25 != 0) {
                                            int iDataPosition10 = parcel.dataPosition();
                                            Parcel parcelObtain2 = Parcel.obtain();
                                            parcelObtain2.appendFrom(parcel, iDataPosition10, i25);
                                            parcelArr2[i24] = parcelObtain2;
                                            parcel.setDataPosition(iDataPosition10 + i25);
                                        } else {
                                            parcelArr2[i24] = null;
                                        }
                                    }
                                    parcel.setDataPosition(iDataPosition9 + iU9);
                                    parcelArr = parcelArr2;
                                }
                                int length9 = parcelArr.length;
                                for (int i26 = 0; i26 < length9; i26++) {
                                    if (i26 > 0) {
                                        sb2.append(",");
                                    }
                                    parcelArr[i26].setDataPosition(0);
                                    l.d(str3);
                                    l.d(fastJsonResponse$Field.f5165j);
                                    Map map3 = (Map) fastJsonResponse$Field.f5165j.f5177b.get(str3);
                                    l.d(map3);
                                    r(sb2, map3, parcelArr[i26]);
                                }
                                break;
                            default:
                                throw new IllegalStateException("Unknown field type out.");
                        }
                        sb2.append("]");
                    } else {
                        switch (i10) {
                            case 0:
                                sb2.append(c.R(i9, parcel));
                                break;
                            case 1:
                                int iU10 = c.U(i9, parcel);
                                int iDataPosition11 = parcel.dataPosition();
                                if (iU10 != 0) {
                                    byte[] bArrCreateByteArray2 = parcel.createByteArray();
                                    parcel.setDataPosition(iDataPosition11 + iU10);
                                    bigInteger = new BigInteger(bArrCreateByteArray2);
                                }
                                sb2.append(bigInteger);
                                break;
                            case 2:
                                sb2.append(c.S(i9, parcel));
                                break;
                            case 3:
                                c.l0(parcel, i9, 4);
                                sb2.append(parcel.readFloat());
                                break;
                            case 4:
                                c.l0(parcel, i9, 8);
                                sb2.append(parcel.readDouble());
                                break;
                            case 5:
                                sb2.append(c.n(i9, parcel));
                                break;
                            case 6:
                                sb2.append(c.P(i9, parcel));
                                break;
                            case 7:
                                String strT = c.t(i9, parcel);
                                sb2.append("\"");
                                sb2.append(b.a(strT));
                                sb2.append("\"");
                                break;
                            case 8:
                                byte[] bArrP = c.p(i9, parcel);
                                sb2.append("\"");
                                sb2.append(bArrP != null ? Base64.encodeToString(bArrP, 0) : null);
                                sb2.append("\"");
                                break;
                            case 9:
                                byte[] bArrP2 = c.p(i9, parcel);
                                sb2.append("\"");
                                sb2.append(bArrP2 != null ? Base64.encodeToString(bArrP2, 10) : null);
                                sb2.append("\"");
                                break;
                            case 10:
                                Bundle bundleO2 = c.o(i9, parcel);
                                Set<String> setKeySet = bundleO2.keySet();
                                sb2.append("{");
                                boolean z12 = true;
                                for (String str4 : setKeySet) {
                                    if (!z12) {
                                        sb2.append(",");
                                    }
                                    sb2.append("\"");
                                    sb2.append(str4);
                                    sb2.append("\":\"");
                                    sb2.append(b.a(bundleO2.getString(str4)));
                                    sb2.append("\"");
                                    z12 = false;
                                }
                                sb2.append("}");
                                break;
                            case 11:
                                int iU11 = c.U(i9, parcel);
                                int iDataPosition12 = parcel.dataPosition();
                                if (iU11 != 0) {
                                    parcelObtain = Parcel.obtain();
                                    parcelObtain.appendFrom(parcel, iDataPosition12, iU11);
                                    parcel.setDataPosition(iDataPosition12 + iU11);
                                }
                                parcelObtain.setDataPosition(0);
                                l.d(str3);
                                l.d(fastJsonResponse$Field.f5165j);
                                Map map4 = (Map) fastJsonResponse$Field.f5165j.f5177b.get(str3);
                                l.d(map4);
                                r(sb2, map4, parcelObtain);
                                break;
                            default:
                                throw new IllegalStateException("Unknown field type out");
                        }
                    }
                }
                z10 = true;
            }
        }
        if (parcel.dataPosition() != iJ0) {
            throw new SafeParcelReader$ParseException(e.f(iJ0, "Overread allowed size end="), parcel);
        }
        sb2.append('}');
    }

    public static final void s(StringBuilder sb2, int i9, Object obj) {
        switch (i9) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                sb2.append(obj);
                return;
            case 7:
                sb2.append("\"");
                l.d(obj);
                sb2.append(b.a(obj.toString()));
                sb2.append("\"");
                return;
            case 8:
                sb2.append("\"");
                byte[] bArr = (byte[]) obj;
                sb2.append(bArr != null ? Base64.encodeToString(bArr, 0) : null);
                sb2.append("\"");
                return;
            case 9:
                sb2.append("\"");
                byte[] bArr2 = (byte[]) obj;
                sb2.append(bArr2 != null ? Base64.encodeToString(bArr2, 10) : null);
                sb2.append("\"");
                return;
            case 10:
                l.d(obj);
                r4.a.c(sb2, (HashMap) obj);
                return;
            case 11:
                throw new IllegalArgumentException("Method does not accept concrete type.");
            default:
                throw new IllegalArgumentException(e.f(i9, "Unknown type = "));
        }
    }

    public static final void t(StringBuilder sb2, FastJsonResponse$Field fastJsonResponse$Field, Object obj) {
        boolean z10 = fastJsonResponse$Field.c;
        int i9 = fastJsonResponse$Field.f5159b;
        if (!z10) {
            s(sb2, i9, obj);
            return;
        }
        ArrayList arrayList = (ArrayList) obj;
        sb2.append("[");
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (i10 != 0) {
                sb2.append(",");
            }
            s(sb2, i9, arrayList.get(i10));
        }
        sb2.append("]");
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse
    public final Map a() {
        zan zanVar = this.d;
        if (zanVar == null) {
            return null;
        }
        String str = this.f5169e;
        l.d(str);
        return (Map) zanVar.f5177b.get(str);
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse
    public final Object l() {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse
    public final boolean n() {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    public final Parcel q() {
        int i9 = this.f5170f;
        Parcel parcel = this.f5168b;
        if (i9 == 0) {
            int iI0 = s4.a.i0(20293, parcel);
            this.f5171g = iI0;
            s4.a.j0(parcel, iI0);
            this.f5170f = 2;
        } else if (i9 == 1) {
            s4.a.j0(parcel, this.f5171g);
            this.f5170f = 2;
        }
        return parcel;
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse
    public final String toString() {
        zan zanVar = this.d;
        l.e(zanVar, "Cannot convert to JSON on client side.");
        Parcel parcelQ = q();
        parcelQ.setDataPosition(0);
        StringBuilder sb2 = new StringBuilder(100);
        String str = this.f5169e;
        l.d(str);
        Map map = (Map) zanVar.f5177b.get(str);
        l.d(map);
        r(sb2, map, parcelQ);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iI0 = s4.a.i0(20293, parcel);
        s4.a.h0(parcel, 1, 4);
        parcel.writeInt(this.f5167a);
        Parcel parcelQ = q();
        if (parcelQ != null) {
            int iI1 = s4.a.i0(2, parcel);
            parcel.appendFrom(parcelQ, 0, parcelQ.dataSize());
            s4.a.j0(parcel, iI1);
        }
        s4.a.c0(parcel, 3, this.c != 0 ? this.d : null, i9, false);
        s4.a.j0(parcel, iI0);
    }
}
