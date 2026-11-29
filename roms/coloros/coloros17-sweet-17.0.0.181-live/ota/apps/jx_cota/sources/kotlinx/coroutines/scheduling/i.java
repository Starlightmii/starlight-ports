package kotlinx.coroutines.scheduling;

import android.graphics.Color;
import java.util.ArrayList;
import java.util.Arrays;
import o1.d0;

/* JADX INFO: loaded from: classes.dex */
public final class i implements d0, s7.d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6807a;

    public i(int i7) {
        this.f6807a = i7;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00d3  */
    @Override // s7.d0
    public Object a(t7.a aVar, float f2) {
        int i7;
        int iArgb;
        float f10;
        int iArgb2;
        float f11;
        float fD;
        ArrayList arrayList = new ArrayList();
        int i10 = 1;
        int i11 = 0;
        boolean z10 = aVar.J() == 1;
        if (z10) {
            aVar.b();
        }
        while (aVar.E()) {
            arrayList.add(Float.valueOf((float) aVar.G()));
        }
        int i12 = 2;
        if (arrayList.size() == 4 && ((Float) arrayList.get(0)).floatValue() == 1.0f) {
            arrayList.set(0, Float.valueOf(0.0f));
            arrayList.add(Float.valueOf(1.0f));
            arrayList.add((Float) arrayList.get(1));
            arrayList.add((Float) arrayList.get(2));
            arrayList.add((Float) arrayList.get(3));
            this.f6807a = 2;
        }
        if (z10) {
            aVar.n();
        }
        if (this.f6807a == -1) {
            this.f6807a = arrayList.size() / 4;
        }
        int i13 = this.f6807a;
        float[] fArr = new float[i13];
        int[] iArr = new int[i13];
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        while (true) {
            i7 = this.f6807a * 4;
            if (i14 >= i7) {
                break;
            }
            int i17 = i14 / 4;
            double dFloatValue = ((Float) arrayList.get(i14)).floatValue();
            int i18 = i11;
            int i19 = i14 % 4;
            if (i19 != 0) {
                if (i19 == i10) {
                    i15 = (int) (dFloatValue * 255.0d);
                } else if (i19 == 2) {
                    i16 = (int) (dFloatValue * 255.0d);
                } else if (i19 == 3) {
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
            i11 = i18;
            i10 = 1;
        }
        int i20 = i11;
        p7.c cVar = new p7.c(fArr, iArr);
        if (arrayList.size() <= i7) {
            return cVar;
        }
        int size = (arrayList.size() - i7) / 2;
        float[] fArr2 = new float[size];
        float[] fArr3 = new float[size];
        int i21 = i20;
        while (i7 < arrayList.size()) {
            if (i7 % 2 == 0) {
                fArr2[i21] = ((Float) arrayList.get(i7)).floatValue();
            } else {
                fArr3[i21] = ((Float) arrayList.get(i7)).floatValue();
                i21++;
            }
            i7++;
        }
        float[] fArrCopyOf = cVar.f8222a;
        if (fArrCopyOf.length == 0) {
            fArrCopyOf = fArr2;
        } else if (size != 0) {
            int length = fArrCopyOf.length + size;
            float[] fArr4 = new float[length];
            int i22 = i20;
            int i23 = i22;
            int i24 = i23;
            int i25 = i24;
            while (i22 < length) {
                float f13 = i24 < fArrCopyOf.length ? fArrCopyOf[i24] : Float.NaN;
                float f14 = i25 < size ? fArr2[i25] : Float.NaN;
                if (Float.isNaN(f14) || f13 < f14) {
                    fArr4[i22] = f13;
                    i24++;
                } else if (Float.isNaN(f13) || f14 < f13) {
                    fArr4[i22] = f14;
                    i25++;
                } else {
                    fArr4[i22] = f13;
                    i24++;
                    i25++;
                    i23++;
                }
                i22++;
            }
            fArrCopyOf = i23 == 0 ? fArr4 : Arrays.copyOf(fArr4, length - i23);
        }
        int length2 = fArrCopyOf.length;
        int[] iArr2 = new int[length2];
        int i26 = i20;
        while (i26 < length2) {
            float f15 = fArrCopyOf[i26];
            int iBinarySearch = Arrays.binarySearch(fArr, f15);
            int iBinarySearch2 = Arrays.binarySearch(fArr2, f15);
            int[] iArr3 = cVar.f8223b;
            if (iBinarySearch < 0 || iBinarySearch2 > 0) {
                if (iBinarySearch2 < 0) {
                    iBinarySearch2 = -(iBinarySearch2 + 1);
                }
                float f16 = fArr3[iBinarySearch2];
                if (iArr3.length < 2 || f15 == fArr[i20]) {
                    iArgb = iArr3[i20];
                } else {
                    int i27 = 1;
                    while (true) {
                        if (i27 >= i13) {
                            throw new IllegalArgumentException("Unreachable code.");
                        }
                        f10 = fArr[i27];
                        if (f10 >= f15 || i27 == i13 - 1) {
                            break;
                        }
                        i27++;
                    }
                    int i28 = i27 - 1;
                    float f17 = fArr[i28];
                    float f18 = (f15 - f17) / (f10 - f17);
                    int i29 = iArr3[i27];
                    int i30 = iArr3[i28];
                    iArgb = Color.argb((int) (f16 * 255.0f), com.bumptech.glide.d.g(Color.red(i30), Color.red(i29), f18), com.bumptech.glide.d.g(Color.green(i30), Color.green(i29), f18), com.bumptech.glide.d.g(Color.blue(i30), Color.blue(i29), f18));
                }
                iArr2[i26] = iArgb;
            } else {
                int i31 = iArr3[iBinarySearch];
                if (size < i12 || f15 <= fArr2[i20]) {
                    iArgb2 = Color.argb((int) (fArr3[i20] * 255.0f), Color.red(i31), Color.green(i31), Color.blue(i31));
                } else {
                    int i32 = 1;
                    while (true) {
                        if (i32 >= size) {
                            throw new IllegalArgumentException("Unreachable code.");
                        }
                        f11 = fArr2[i32];
                        if (f11 >= f15 || i32 == size - 1) {
                            break;
                        }
                        i32++;
                    }
                    if (f11 <= f15) {
                        fD = fArr3[i32];
                    } else {
                        int i33 = i32 - 1;
                        float f19 = fArr2[i33];
                        fD = u7.e.d(fArr3[i33], fArr3[i32], (f15 - f19) / (f11 - f19));
                    }
                    iArgb2 = Color.argb((int) (fD * 255.0f), Color.red(i31), Color.green(i31), Color.blue(i31));
                }
                iArr2[i26] = iArgb2;
                cVar = cVar;
            }
            i26++;
            cVar = cVar;
            i12 = 2;
        }
        return new p7.c(fArrCopyOf, iArr2);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00d3  */
    @Override // o1.d0
    public Object b(p1.b bVar, float f2) {
        int i7;
        int iArgb;
        float f10;
        int iArgb2;
        float f11;
        float fE;
        ArrayList arrayList = new ArrayList();
        int i10 = 1;
        int i11 = 0;
        boolean z10 = bVar.J() == 1;
        if (z10) {
            bVar.b();
        }
        while (bVar.E()) {
            arrayList.add(Float.valueOf((float) bVar.G()));
        }
        int i12 = 2;
        if (arrayList.size() == 4 && ((Float) arrayList.get(0)).floatValue() == 1.0f) {
            arrayList.set(0, Float.valueOf(0.0f));
            arrayList.add(Float.valueOf(1.0f));
            arrayList.add((Float) arrayList.get(1));
            arrayList.add((Float) arrayList.get(2));
            arrayList.add((Float) arrayList.get(3));
            this.f6807a = 2;
        }
        if (z10) {
            bVar.n();
        }
        if (this.f6807a == -1) {
            this.f6807a = arrayList.size() / 4;
        }
        int i13 = this.f6807a;
        float[] fArr = new float[i13];
        int[] iArr = new int[i13];
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        while (true) {
            i7 = this.f6807a * 4;
            if (i14 >= i7) {
                break;
            }
            int i17 = i14 / 4;
            double dFloatValue = ((Float) arrayList.get(i14)).floatValue();
            int i18 = i11;
            int i19 = i14 % 4;
            if (i19 != 0) {
                if (i19 == i10) {
                    i15 = (int) (dFloatValue * 255.0d);
                } else if (i19 == 2) {
                    i16 = (int) (dFloatValue * 255.0d);
                } else if (i19 == 3) {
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
            i11 = i18;
            i10 = 1;
        }
        int i20 = i11;
        l1.c cVar = new l1.c(fArr, iArr);
        if (arrayList.size() <= i7) {
            return cVar;
        }
        int size = (arrayList.size() - i7) / 2;
        float[] fArr2 = new float[size];
        float[] fArr3 = new float[size];
        int i21 = i20;
        while (i7 < arrayList.size()) {
            if (i7 % 2 == 0) {
                fArr2[i21] = ((Float) arrayList.get(i7)).floatValue();
            } else {
                fArr3[i21] = ((Float) arrayList.get(i7)).floatValue();
                i21++;
            }
            i7++;
        }
        float[] fArrCopyOf = cVar.f6880a;
        if (fArrCopyOf.length == 0) {
            fArrCopyOf = fArr2;
        } else if (size != 0) {
            int length = fArrCopyOf.length + size;
            float[] fArr4 = new float[length];
            int i22 = i20;
            int i23 = i22;
            int i24 = i23;
            int i25 = i24;
            while (i22 < length) {
                float f13 = i24 < fArrCopyOf.length ? fArrCopyOf[i24] : Float.NaN;
                float f14 = i25 < size ? fArr2[i25] : Float.NaN;
                if (Float.isNaN(f14) || f13 < f14) {
                    fArr4[i22] = f13;
                    i24++;
                } else if (Float.isNaN(f13) || f14 < f13) {
                    fArr4[i22] = f14;
                    i25++;
                } else {
                    fArr4[i22] = f13;
                    i24++;
                    i25++;
                    i23++;
                }
                i22++;
            }
            fArrCopyOf = i23 == 0 ? fArr4 : Arrays.copyOf(fArr4, length - i23);
        }
        int length2 = fArrCopyOf.length;
        int[] iArr2 = new int[length2];
        int i26 = i20;
        while (i26 < length2) {
            float f15 = fArrCopyOf[i26];
            int iBinarySearch = Arrays.binarySearch(fArr, f15);
            int iBinarySearch2 = Arrays.binarySearch(fArr2, f15);
            int[] iArr3 = cVar.f6881b;
            if (iBinarySearch < 0 || iBinarySearch2 > 0) {
                if (iBinarySearch2 < 0) {
                    iBinarySearch2 = -(iBinarySearch2 + 1);
                }
                float f16 = fArr3[iBinarySearch2];
                if (iArr3.length < 2 || f15 == fArr[i20]) {
                    iArgb = iArr3[i20];
                } else {
                    int i27 = 1;
                    while (true) {
                        if (i27 >= i13) {
                            throw new IllegalArgumentException("Unreachable code.");
                        }
                        f10 = fArr[i27];
                        if (f10 >= f15 || i27 == i13 - 1) {
                            break;
                        }
                        i27++;
                    }
                    if (i27 != i13 - 1 || f15 < f10) {
                        int i28 = i27 - 1;
                        float f17 = fArr[i28];
                        int iE = com.bumptech.glide.c.e(iArr3[i28], iArr3[i27], (f15 - f17) / (f10 - f17));
                        iArgb = Color.argb((int) (f16 * 255.0f), Color.red(iE), Color.green(iE), Color.blue(iE));
                    } else {
                        iArgb = Color.argb((int) (f16 * 255.0f), Color.red(iArr3[i27]), Color.green(iArr3[i27]), Color.blue(iArr3[i27]));
                    }
                }
                iArr2[i26] = iArgb;
            } else {
                int i29 = iArr3[iBinarySearch];
                if (size < i12 || f15 <= fArr2[i20]) {
                    iArgb2 = Color.argb((int) (fArr3[i20] * 255.0f), Color.red(i29), Color.green(i29), Color.blue(i29));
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
                        fE = fArr3[i30];
                    } else {
                        int i31 = i30 - 1;
                        float f18 = fArr2[i31];
                        fE = q1.f.e(fArr3[i31], fArr3[i30], (f15 - f18) / (f11 - f18));
                    }
                    iArgb2 = Color.argb((int) (fE * 255.0f), Color.red(i29), Color.green(i29), Color.blue(i29));
                }
                iArr2[i26] = iArgb2;
            }
            i26++;
            i12 = 2;
        }
        return new l1.c(fArrCopyOf, iArr2);
    }
}
