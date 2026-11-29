package com.google.android.gms.common.server.response;

import android.util.Base64;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.server.converter.StringToIntConverter;
import i4.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import r4.a;
import r4.b;

/* JADX INFO: loaded from: classes.dex */
public abstract class FastSafeParcelableJsonResponse implements SafeParcelable {
    public static final Object o(FastJsonResponse$Field fastJsonResponse$Field, Object obj) {
        StringToIntConverter stringToIntConverter = fastJsonResponse$Field.f5166p;
        if (stringToIntConverter == null) {
            return obj;
        }
        String str = (String) stringToIntConverter.c.get(((Integer) obj).intValue());
        return (str == null && stringToIntConverter.f5153b.containsKey("gms_unknown")) ? "gms_unknown" : str;
    }

    public static final void p(StringBuilder sb2, FastJsonResponse$Field fastJsonResponse$Field, Object obj) {
        int i9 = fastJsonResponse$Field.f5159b;
        if (i9 == 11) {
            Class cls = fastJsonResponse$Field.f5163h;
            l.d(cls);
            sb2.append(((FastSafeParcelableJsonResponse) cls.cast(obj)).toString());
        } else {
            if (i9 != 7) {
                sb2.append(obj);
                return;
            }
            sb2.append("\"");
            sb2.append(b.a((String) obj));
            sb2.append("\"");
        }
    }

    public abstract Map a();

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!getClass().isInstance(obj)) {
            return false;
        }
        FastSafeParcelableJsonResponse fastSafeParcelableJsonResponse = (FastSafeParcelableJsonResponse) obj;
        for (FastJsonResponse$Field fastJsonResponse$Field : a().values()) {
            if (m(fastJsonResponse$Field)) {
                if (!fastSafeParcelableJsonResponse.m(fastJsonResponse$Field) || !l.g(k(fastJsonResponse$Field), fastSafeParcelableJsonResponse.k(fastJsonResponse$Field))) {
                    return false;
                }
            } else if (fastSafeParcelableJsonResponse.m(fastJsonResponse$Field)) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        int iHashCode = 0;
        for (FastJsonResponse$Field fastJsonResponse$Field : a().values()) {
            if (m(fastJsonResponse$Field)) {
                Object objK = k(fastJsonResponse$Field);
                l.d(objK);
                iHashCode = (iHashCode * 31) + objK.hashCode();
            }
        }
        return iHashCode;
    }

    public Object k(FastJsonResponse$Field fastJsonResponse$Field) {
        String str = fastJsonResponse$Field.f5161f;
        if (fastJsonResponse$Field.f5163h == null) {
            return l();
        }
        if (l() != null) {
            throw new IllegalStateException("Concrete field shouldn't be value object: " + fastJsonResponse$Field.f5161f);
        }
        try {
            return getClass().getMethod("get" + Character.toUpperCase(str.charAt(0)) + str.substring(1), null).invoke(this, null);
        } catch (Exception e3) {
            throw new RuntimeException(e3);
        }
    }

    public Object l() {
        return null;
    }

    public boolean m(FastJsonResponse$Field fastJsonResponse$Field) {
        if (fastJsonResponse$Field.d != 11) {
            return n();
        }
        if (fastJsonResponse$Field.f5160e) {
            throw new UnsupportedOperationException("Concrete type arrays not supported");
        }
        throw new UnsupportedOperationException("Concrete types not supported");
    }

    public boolean n() {
        return false;
    }

    public String toString() {
        Map mapA = a();
        StringBuilder sb2 = new StringBuilder(100);
        for (String str : mapA.keySet()) {
            FastJsonResponse$Field fastJsonResponse$Field = (FastJsonResponse$Field) mapA.get(str);
            if (m(fastJsonResponse$Field)) {
                Object objO = o(fastJsonResponse$Field, k(fastJsonResponse$Field));
                if (sb2.length() == 0) {
                    sb2.append("{");
                } else {
                    sb2.append(",");
                }
                sb2.append("\"");
                sb2.append(str);
                sb2.append("\":");
                if (objO != null) {
                    switch (fastJsonResponse$Field.d) {
                        case 8:
                            sb2.append("\"");
                            sb2.append(Base64.encodeToString((byte[]) objO, 0));
                            sb2.append("\"");
                            break;
                        case 9:
                            sb2.append("\"");
                            sb2.append(Base64.encodeToString((byte[]) objO, 10));
                            sb2.append("\"");
                            break;
                        case 10:
                            a.c(sb2, (HashMap) objO);
                            break;
                        default:
                            if (fastJsonResponse$Field.c) {
                                ArrayList arrayList = (ArrayList) objO;
                                sb2.append("[");
                                int size = arrayList.size();
                                for (int i9 = 0; i9 < size; i9++) {
                                    if (i9 > 0) {
                                        sb2.append(",");
                                    }
                                    Object obj = arrayList.get(i9);
                                    if (obj != null) {
                                        p(sb2, fastJsonResponse$Field, obj);
                                    }
                                }
                                sb2.append("]");
                            } else {
                                p(sb2, fastJsonResponse$Field, objO);
                            }
                            break;
                    }
                } else {
                    sb2.append("null");
                }
            }
        }
        if (sb2.length() > 0) {
            sb2.append("}");
        } else {
            sb2.append("{}");
        }
        return sb2.toString();
    }
}
