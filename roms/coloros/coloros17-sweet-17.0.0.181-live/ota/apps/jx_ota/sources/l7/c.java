package l7;

import android.graphics.Color;
import com.oplus.anim.parser.moshi.JsonReader$Token;
import java.util.ArrayList;
import java.util.Arrays;
import k8.f0;
import org.apache.commons.lang3.ObjectUtils$Null;

/* JADX INFO: loaded from: classes.dex */
public final class c implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11366a = 0;

    /* JADX WARN: Code duplicated, block: B:38:0x00d3  */
    @Override // k8.f0
    public Object a(com.oplus.anim.parser.moshi.a aVar, float f3) {
        int i9;
        boolean z10;
        int iArgb;
        float f10;
        int iArgb2;
        float f11;
        float fD;
        ArrayList arrayList = new ArrayList();
        int i10 = 1;
        boolean z11 = aVar.k() == JsonReader$Token.BEGIN_ARRAY;
        if (z11) {
            aVar.a();
        }
        while (aVar.f()) {
            arrayList.add(Float.valueOf((float) aVar.h()));
        }
        int i11 = 2;
        int i12 = 4;
        if (arrayList.size() == 4 && ((Float) arrayList.get(0)).floatValue() == 1.0f) {
            arrayList.set(0, Float.valueOf(0.0f));
            arrayList.add(Float.valueOf(1.0f));
            arrayList.add((Float) arrayList.get(1));
            arrayList.add((Float) arrayList.get(2));
            arrayList.add((Float) arrayList.get(3));
            this.f11366a = 2;
        }
        if (z11) {
            aVar.c();
        }
        if (this.f11366a == -1) {
            this.f11366a = arrayList.size() / 4;
        }
        int i13 = this.f11366a;
        float[] fArr = new float[i13];
        int[] iArr = new int[i13];
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        while (true) {
            i9 = this.f11366a * i12;
            if (i14 >= i9) {
                break;
            }
            int i17 = i14 / 4;
            double dFloatValue = ((Float) arrayList.get(i14)).floatValue();
            int i18 = i14 % 4;
            if (i18 != 0) {
                if (i18 == i10) {
                    i15 = (int) (dFloatValue * 255.0d);
                } else if (i18 == 2) {
                    i16 = (int) (dFloatValue * 255.0d);
                } else if (i18 == 3) {
                    iArr[i17] = Color.argb(255, i15, i16, (int) (dFloatValue * 255.0d));
                }
            } else if (i17 > 0) {
                float f12 = (float) dFloatValue;
                if (fArr[i17 - 1] >= f12) {
                    fArr[i17] = f12 + 0.01f;
                } else {
                    fArr[i17] = (float) dFloatValue;
                }
            } else {
                fArr[i17] = (float) dFloatValue;
            }
            i14++;
            i10 = 1;
            i12 = 4;
        }
        h8.c cVar = new h8.c(fArr, iArr);
        if (arrayList.size() <= i9) {
            return cVar;
        }
        int size = (arrayList.size() - i9) / 2;
        float[] fArr2 = new float[size];
        float[] fArr3 = new float[size];
        int i19 = 0;
        while (i9 < arrayList.size()) {
            if (i9 % 2 == 0) {
                fArr2[i19] = ((Float) arrayList.get(i9)).floatValue();
            } else {
                fArr3[i19] = ((Float) arrayList.get(i9)).floatValue();
                i19++;
            }
            i9++;
        }
        float[] fArrCopyOf = cVar.f9511a;
        if (fArrCopyOf.length == 0) {
            fArrCopyOf = fArr2;
        } else if (size != 0) {
            int length = fArrCopyOf.length + size;
            float[] fArr4 = new float[length];
            int i20 = 0;
            int i21 = 0;
            int i22 = 0;
            for (int i23 = 0; i23 < length; i23++) {
                float f13 = i21 < fArrCopyOf.length ? fArrCopyOf[i21] : Float.NaN;
                float f14 = i22 < size ? fArr2[i22] : Float.NaN;
                if (Float.isNaN(f14) || f13 < f14) {
                    fArr4[i23] = f13;
                    i21++;
                } else if (Float.isNaN(f13) || f14 < f13) {
                    fArr4[i23] = f14;
                    i22++;
                } else {
                    fArr4[i23] = f13;
                    i21++;
                    i22++;
                    i20++;
                }
            }
            fArrCopyOf = i20 == 0 ? fArr4 : Arrays.copyOf(fArr4, length - i20);
        }
        int length2 = fArrCopyOf.length;
        int[] iArr2 = new int[length2];
        int i24 = 0;
        while (i24 < length2) {
            float f15 = fArrCopyOf[i24];
            int iBinarySearch = Arrays.binarySearch(fArr, f15);
            int iBinarySearch2 = Arrays.binarySearch(fArr2, f15);
            int[] iArr3 = cVar.f9512b;
            if (iBinarySearch < 0 || iBinarySearch2 > 0) {
                if (iBinarySearch2 < 0) {
                    iBinarySearch2 = -(iBinarySearch2 + 1);
                }
                float f16 = fArr3[iBinarySearch2];
                if (iArr3.length < 2 || f15 == fArr[0]) {
                    z10 = false;
                    iArgb = iArr3[0];
                } else {
                    int i25 = 1;
                    while (true) {
                        if (i25 >= i13) {
                            throw new IllegalArgumentException("Unreachable code.");
                        }
                        f10 = fArr[i25];
                        if (f10 >= f15 || i25 == i13 - 1) {
                            break;
                        }
                        i25++;
                    }
                    int i26 = i25 - 1;
                    float f17 = fArr[i26];
                    float f18 = (f15 - f17) / (f10 - f17);
                    int i27 = iArr3[i25];
                    int i28 = iArr3[i26];
                    iArgb = Color.argb((int) (f16 * 255.0f), o9.e.n(Color.red(i28), Color.red(i27), f18), o9.e.n(Color.green(i28), Color.green(i27), f18), o9.e.n(Color.blue(i28), Color.blue(i27), f18));
                    z10 = false;
                }
                iArr2[i24] = iArgb;
            } else {
                int i29 = iArr3[iBinarySearch];
                if (size < i11 || f15 <= fArr2[0]) {
                    iArgb2 = Color.argb((int) (fArr3[0] * 255.0f), Color.red(i29), Color.green(i29), Color.blue(i29));
                } else {
                    int i30 = 1;
                    while (true) {
                        if (i30 >= size) {
                            throw new IllegalArgumentException("Unreachable code.");
                        }
                        f11 = fArr2[i30];
                        if (f11 >= f15 || i30 == size - 1) {
                            break;
                        }
                        i30++;
                    }
                    if (f11 <= f15) {
                        fD = fArr3[i30];
                    } else {
                        int i31 = i30 - 1;
                        float f19 = fArr2[i31];
                        fD = l8.e.d(fArr3[i31], fArr3[i30], (f15 - f19) / (f11 - f19));
                    }
                    iArgb2 = Color.argb((int) (fD * 255.0f), Color.red(i29), Color.green(i29), Color.blue(i29));
                }
                iArr2[i24] = iArgb2;
                cVar = cVar;
                z10 = false;
            }
            i24++;
            i11 = 2;
            cVar = cVar;
        }
        return new h8.c(fArrCopyOf, iArr2);
    }

    public void b(Object obj, Object obj2) {
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        if (this.f11366a == 0 && obj != obj2) {
            if (obj == null) {
                this.f11366a = -1;
                return;
            }
            if (obj2 == null) {
                this.f11366a = 1;
                return;
            }
            ObjectUtils$Null objectUtils$Null = org.apache.commons.lang3.n.f12371a;
            if (!obj.getClass().isArray()) {
                this.f11366a = ((Comparable) obj).compareTo(obj2);
                return;
            }
            int i17 = 0;
            if (obj instanceof long[]) {
                long[] jArr = (long[]) obj;
                long[] jArr2 = (long[]) obj2;
                if (this.f11366a == 0 && jArr != jArr2) {
                    if (jArr.length != jArr2.length) {
                        this.f11366a = jArr.length < jArr2.length ? -1 : 1;
                        return;
                    }
                    while (i17 < jArr.length && (i16 = this.f11366a) == 0) {
                        long j2 = jArr[i17];
                        long j3 = jArr2[i17];
                        if (i16 == 0) {
                            this.f11366a = Long.compare(j2, j3);
                        }
                        i17++;
                    }
                    return;
                }
                return;
            }
            if (obj instanceof int[]) {
                int[] iArr = (int[]) obj;
                int[] iArr2 = (int[]) obj2;
                if (this.f11366a == 0 && iArr != iArr2) {
                    if (iArr.length != iArr2.length) {
                        this.f11366a = iArr.length < iArr2.length ? -1 : 1;
                        return;
                    }
                    while (i17 < iArr.length && (i15 = this.f11366a) == 0) {
                        int i18 = iArr[i17];
                        int i19 = iArr2[i17];
                        if (i15 == 0) {
                            this.f11366a = Integer.compare(i18, i19);
                        }
                        i17++;
                    }
                    return;
                }
                return;
            }
            if (obj instanceof short[]) {
                short[] sArr = (short[]) obj;
                short[] sArr2 = (short[]) obj2;
                if (this.f11366a == 0 && sArr != sArr2) {
                    if (sArr.length != sArr2.length) {
                        this.f11366a = sArr.length < sArr2.length ? -1 : 1;
                        return;
                    }
                    while (i17 < sArr.length && (i14 = this.f11366a) == 0) {
                        short s3 = sArr[i17];
                        short s9 = sArr2[i17];
                        if (i14 == 0) {
                            this.f11366a = Short.compare(s3, s9);
                        }
                        i17++;
                    }
                    return;
                }
                return;
            }
            if (obj instanceof char[]) {
                char[] cArr = (char[]) obj;
                char[] cArr2 = (char[]) obj2;
                if (this.f11366a == 0 && cArr != cArr2) {
                    if (cArr.length != cArr2.length) {
                        this.f11366a = cArr.length < cArr2.length ? -1 : 1;
                        return;
                    }
                    while (i17 < cArr.length && (i13 = this.f11366a) == 0) {
                        char c = cArr[i17];
                        char c4 = cArr2[i17];
                        if (i13 == 0) {
                            this.f11366a = Character.compare(c, c4);
                        }
                        i17++;
                    }
                    return;
                }
                return;
            }
            if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (this.f11366a == 0 && bArr != bArr2) {
                    if (bArr.length != bArr2.length) {
                        this.f11366a = bArr.length < bArr2.length ? -1 : 1;
                        return;
                    }
                    while (i17 < bArr.length && (i12 = this.f11366a) == 0) {
                        byte b4 = bArr[i17];
                        byte b6 = bArr2[i17];
                        if (i12 == 0) {
                            this.f11366a = Byte.compare(b4, b6);
                        }
                        i17++;
                    }
                    return;
                }
                return;
            }
            if (obj instanceof double[]) {
                double[] dArr = (double[]) obj;
                double[] dArr2 = (double[]) obj2;
                if (this.f11366a == 0 && dArr != dArr2) {
                    if (dArr.length != dArr2.length) {
                        this.f11366a = dArr.length < dArr2.length ? -1 : 1;
                        return;
                    }
                    while (i17 < dArr.length && (i11 = this.f11366a) == 0) {
                        double d = dArr[i17];
                        double d10 = dArr2[i17];
                        if (i11 == 0) {
                            this.f11366a = Double.compare(d, d10);
                        }
                        i17++;
                    }
                    return;
                }
                return;
            }
            if (obj instanceof float[]) {
                float[] fArr = (float[]) obj;
                float[] fArr2 = (float[]) obj2;
                if (this.f11366a == 0 && fArr != fArr2) {
                    if (fArr.length != fArr2.length) {
                        this.f11366a = fArr.length < fArr2.length ? -1 : 1;
                        return;
                    }
                    while (i17 < fArr.length && (i10 = this.f11366a) == 0) {
                        float f3 = fArr[i17];
                        float f10 = fArr2[i17];
                        if (i10 == 0) {
                            this.f11366a = Float.compare(f3, f10);
                        }
                        i17++;
                    }
                    return;
                }
                return;
            }
            if (!(obj instanceof boolean[])) {
                Object[] objArr = (Object[]) obj;
                Object[] objArr2 = (Object[]) obj2;
                if (this.f11366a == 0 && objArr != objArr2) {
                    if (objArr.length != objArr2.length) {
                        this.f11366a = objArr.length < objArr2.length ? -1 : 1;
                        return;
                    }
                    while (i17 < objArr.length && this.f11366a == 0) {
                        b(objArr[i17], objArr2[i17]);
                        i17++;
                    }
                    return;
                }
                return;
            }
            boolean[] zArr = (boolean[]) obj;
            boolean[] zArr2 = (boolean[]) obj2;
            if (this.f11366a == 0 && zArr != zArr2) {
                if (zArr.length != zArr2.length) {
                    this.f11366a = zArr.length < zArr2.length ? -1 : 1;
                    return;
                }
                while (i17 < zArr.length && (i9 = this.f11366a) == 0) {
                    boolean z10 = zArr[i17];
                    boolean z11 = zArr2[i17];
                    if (i9 == 0 && z10 != z11) {
                        if (z10) {
                            this.f11366a = 1;
                        } else {
                            this.f11366a = -1;
                        }
                    }
                    i17++;
                }
            }
        }
    }
}
