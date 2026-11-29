package io.protostuff;

import java.io.UTFDataFormatException;
import java.io.UnsupportedEncodingException;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import okio.Utf8;

/* JADX INFO: loaded from: classes2.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9990a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9991b;
    public final int c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9992e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f9993f;

    public b(int i9) {
        this.f9990a = 1;
        if (i9 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.c = i9;
        this.f9993f = new LinkedHashMap(0, 0.75f, true);
    }

    public void a() throws ProtobufException {
        if (this.f9992e == 0 && (this.d & 7) == 2) {
            int iP = p();
            if (iP < 0) {
                throw ProtobufException.negativeSize();
            }
            int i9 = this.f9991b;
            if (i9 + iP > this.c) {
                throw ProtobufException.misreportedSize();
            }
            this.f9992e = i9 + iP;
        }
    }

    public Object b(Object obj) {
        if (obj == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            try {
                Object obj2 = ((LinkedHashMap) this.f9993f).get(obj);
                if (obj2 != null) {
                    this.d++;
                    return obj2;
                }
                this.f9992e++;
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Object c(Object obj, q qVar) throws ProtobufException {
        if (obj == null) {
            obj = qVar.newMessage();
        }
        qVar.d(this, obj);
        qVar.a(obj);
        if (this.d == 0) {
            return obj;
        }
        throw ProtobufException.invalidEndTag();
    }

    public Object d(Object obj, Object obj2) {
        Object objPut;
        if (obj == null || obj2 == null) {
            throw new NullPointerException("key == null || value == null");
        }
        synchronized (this) {
            try {
                this.f9991b++;
                objPut = ((LinkedHashMap) this.f9993f).put(obj, obj2);
                if (objPut != null) {
                    this.f9991b--;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        int i9 = this.c;
        while (true) {
            synchronized (this) {
                try {
                    if (this.f9991b < 0 || (((LinkedHashMap) this.f9993f).isEmpty() && this.f9991b != 0)) {
                        break;
                    }
                    if (this.f9991b > i9 && !((LinkedHashMap) this.f9993f).isEmpty()) {
                        Map.Entry entry = (Map.Entry) ((LinkedHashMap) this.f9993f).entrySet().iterator().next();
                        Object key = entry.getKey();
                        entry.getValue();
                        ((LinkedHashMap) this.f9993f).remove(key);
                        this.f9991b--;
                    }
                    return objPut;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        throw new IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
    }

    public boolean e() throws ProtobufException {
        a();
        int i9 = this.f9991b;
        this.f9991b = i9 + 1;
        return ((byte[]) this.f9993f)[i9] != 0;
    }

    public byte[] f() throws ProtobufException {
        int iP = p();
        if (iP < 0) {
            throw ProtobufException.negativeSize();
        }
        int i9 = this.f9991b;
        if (i9 + iP > this.c) {
            throw ProtobufException.misreportedSize();
        }
        byte[] bArr = new byte[iP];
        System.arraycopy((byte[]) this.f9993f, i9, bArr, 0, iP);
        this.f9991b += iP;
        return bArr;
    }

    public c g() {
        return new c(f());
    }

    public double h() throws ProtobufException {
        a();
        return Double.longBitsToDouble(o());
    }

    public int i() throws ProtobufException {
        int i9 = this.f9991b;
        if (i9 == this.c) {
            this.d = 0;
            return 0;
        }
        int i10 = this.f9992e;
        if (i10 != 0 && i10 != i9) {
            if (i10 >= i9) {
                return this.d >>> 3;
            }
            throw ProtobufException.misreportedSize();
        }
        this.f9992e = 0;
        int iP = p();
        int i11 = iP >>> 3;
        if (i11 == 0) {
            if (7 != (iP & 7)) {
                throw ProtobufException.invalidTag();
            }
            this.d = 0;
            return 0;
        }
        if (4 == (iP & 7)) {
            this.d = 0;
            return 0;
        }
        this.d = iP;
        return i11;
    }

    public long j() throws ProtobufException {
        a();
        return o();
    }

    public float k() throws ProtobufException {
        a();
        return Float.intBitsToFloat(n());
    }

    public int l() throws ProtobufException {
        a();
        return p();
    }

    public long m() throws ProtobufException {
        a();
        int i9 = this.f9991b;
        int i10 = 0;
        long j2 = 0;
        while (i10 < 64) {
            int i11 = i9 + 1;
            byte b4 = ((byte[]) this.f9993f)[i9];
            j2 |= ((long) (b4 & 127)) << i10;
            if ((b4 & 128) == 0) {
                this.f9991b = i11;
                return j2;
            }
            i10 += 7;
            i9 = i11;
        }
        throw ProtobufException.malformedVarint();
    }

    public int n() {
        int i9 = this.f9991b;
        byte[] bArr = (byte[]) this.f9993f;
        byte b4 = bArr[i9];
        byte b6 = bArr[i9 + 1];
        byte b10 = bArr[i9 + 2];
        byte b11 = bArr[i9 + 3];
        this.f9991b = i9 + 4;
        return (b4 & 255) | ((b6 & 255) << 8) | ((b10 & 255) << 16) | ((b11 & 255) << 24);
    }

    public long o() {
        int i9 = this.f9991b;
        byte[] bArr = (byte[]) this.f9993f;
        byte b4 = bArr[i9];
        byte b6 = bArr[i9 + 1];
        byte b10 = bArr[i9 + 2];
        byte b11 = bArr[i9 + 3];
        byte b12 = bArr[i9 + 4];
        byte b13 = bArr[i9 + 5];
        byte b14 = bArr[i9 + 6];
        byte b15 = bArr[i9 + 7];
        this.f9991b = i9 + 8;
        return ((((long) b6) & 255) << 8) | (((long) b4) & 255) | ((((long) b10) & 255) << 16) | ((((long) b11) & 255) << 24) | ((((long) b12) & 255) << 32) | ((((long) b13) & 255) << 40) | ((((long) b14) & 255) << 48) | ((((long) b15) & 255) << 56);
    }

    public int p() throws ProtobufException {
        int i9;
        int i10 = this.f9991b;
        int i11 = i10 + 1;
        this.f9991b = i11;
        byte[] bArr = (byte[]) this.f9993f;
        byte b4 = bArr[i10];
        if (b4 >= 0) {
            return b4;
        }
        int i12 = b4 & 127;
        int i13 = i10 + 2;
        this.f9991b = i13;
        byte b6 = bArr[i11];
        if (b6 >= 0) {
            return (b6 << 7) | i12;
        }
        int i14 = ((b6 & 127) << 7) | i12;
        int i15 = i10 + 3;
        this.f9991b = i15;
        byte b10 = bArr[i13];
        if (b10 >= 0) {
            i9 = b10 << 14;
        } else {
            i14 |= (b10 & 127) << 14;
            int i16 = i10 + 4;
            this.f9991b = i16;
            byte b11 = bArr[i15];
            if (b11 < 0) {
                this.f9991b = i10 + 5;
                byte b12 = bArr[i16];
                int i17 = i14 | ((b11 & 127) << 21) | (b12 << 28);
                if (b12 >= 0) {
                    return i17;
                }
                for (int i18 = 0; i18 < 5; i18++) {
                    int i19 = this.f9991b;
                    this.f9991b = i19 + 1;
                    if (bArr[i19] >= 0) {
                        return i17;
                    }
                }
                throw ProtobufException.malformedVarint();
            }
            i9 = b11 << 21;
        }
        return i9 | i14;
    }

    public String q() throws ProtobufException {
        int iP = p();
        if (iP < 0) {
            throw ProtobufException.negativeSize();
        }
        int i9 = this.f9991b;
        if (i9 + iP > this.c) {
            throw ProtobufException.misreportedSize();
        }
        this.f9991b = i9 + iP;
        byte[] bArr = (byte[]) this.f9993f;
        boolean z10 = r.f10004a;
        try {
            String str = new String(bArr, i9, iP, "UTF-8");
            if (!r.f10004a || str.indexOf(Utf8.REPLACEMENT_CODE_POINT) == -1) {
                return str;
            }
            try {
                return r.a(i9, bArr, iP);
            } catch (UTFDataFormatException unused) {
                return str;
            }
        } catch (UnsupportedEncodingException e3) {
            throw new RuntimeException(e3);
        }
    }

    public int r() throws ProtobufException {
        a();
        return p();
    }

    public boolean s(int i9) throws ProtobufException {
        int iP;
        int i10 = i9 & 7;
        if (i10 == 0) {
            l();
            return true;
        }
        if (i10 == 1) {
            o();
            return true;
        }
        if (i10 == 2) {
            int iP2 = p();
            if (iP2 < 0) {
                throw ProtobufException.negativeSize();
            }
            this.f9991b += iP2;
            return true;
        }
        if (i10 != 3) {
            if (i10 == 4) {
                return false;
            }
            if (i10 != 5) {
                throw ProtobufException.invalidWireType();
            }
            n();
            return true;
        }
        do {
            if (this.f9991b == this.c) {
                this.d = 0;
                iP = 0;
            } else {
                iP = p();
                if ((iP >>> 3) == 0) {
                    throw ProtobufException.invalidTag();
                }
                this.d = iP;
            }
            if (iP == 0) {
                break;
            }
        } while (s(iP));
        if (this.d == (((i9 >>> 3) << 3) | 4)) {
            return true;
        }
        throw ProtobufException.invalidEndTag();
    }

    public synchronized String toString() {
        String str;
        switch (this.f9990a) {
            case 1:
                synchronized (this) {
                    try {
                        int i9 = this.d;
                        int i10 = this.f9992e;
                        int i11 = i9 + i10;
                        int i12 = i11 != 0 ? (i9 * 100) / i11 : 0;
                        Locale locale = Locale.US;
                        str = "LruCache[maxSize=" + this.c + ",hits=" + i9 + ",misses=" + i10 + ",hitRate=" + i12 + "%]";
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return str;
            default:
                return super.toString();
        }
    }

    public b(byte[] bArr, int i9) {
        this.f9990a = 0;
        this.d = 0;
        this.f9992e = 0;
        this.f9993f = bArr;
        this.f9991b = 0;
        this.c = i9;
    }
}
