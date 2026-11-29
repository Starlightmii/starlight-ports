package com.oplus.systemui.plugins.r8;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.util.Base64;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.PriorityQueue;

/* JADX INFO: loaded from: classes.dex */
public final class N6 {
    public static final N0 g = new N0(2);
    public final /* synthetic */ int a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public Object f;

    public N6(E0 e0, F0 f0, F0 f1, F0 f2, F0 f3) {
        this.a = 1;
        this.b = e0;
        this.c = f0;
        this.d = f1;
        this.e = f2;
        this.f = f3;
    }

    public static void a(int i, int i2, int i3, int[] iArr) {
        if (i == -2) {
            while (i2 <= i3) {
                int i4 = iArr[i2];
                iArr[i2] = (i4 & 31) | (((i4 >> 5) & 31) << 10) | (((i4 >> 10) & 31) << 5);
                i2++;
            }
            return;
        }
        if (i != -1) {
            return;
        }
        while (i2 <= i3) {
            int i5 = iArr[i2];
            iArr[i2] = ((i5 >> 10) & 31) | ((i5 & 31) << 10) | (((i5 >> 5) & 31) << 5);
            i2++;
        }
    }

    public static int b(int i, int i2, int i3) {
        return (i3 > i2 ? i << (i3 - i2) : i >> (i2 - i3)) & ((1 << i3) - 1);
    }

    public boolean c(float[] fArr) {
        Lh[] lhArr = (Lh[]) this.e;
        if (lhArr != null && lhArr.length > 0) {
            for (Lh lh : lhArr) {
                lh.getClass();
                float f = fArr[2];
                if (f < 0.95f && f > 0.05f) {
                    float f2 = fArr[0];
                    if (f2 < 10.0f || f2 > 37.0f || fArr[1] > 0.82f) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public String toString() {
        switch (this.a) {
            case 3:
                StringBuilder sb = new StringBuilder();
                sb.append("FontRequest {mProviderAuthority: " + ((String) this.b) + ", mProviderPackage: " + ((String) this.c) + ", mQuery: " + ((String) this.d) + ", mCertificates:");
                int i = 0;
                while (true) {
                    List list = (List) this.e;
                    if (i >= list.size()) {
                        sb.append("}mCertificatesArray: 0");
                        return sb.toString();
                    }
                    sb.append(" [");
                    List list2 = (List) list.get(i);
                    for (int i2 = 0; i2 < list2.size(); i2++) {
                        sb.append(" \"");
                        sb.append(Base64.encodeToString((byte[]) list2.get(i2), 0));
                        sb.append("\"");
                    }
                    sb.append(" ]");
                    i++;
                }
                break;
            default:
                return super.toString();
        }
    }

    public N6(Drawable.Callback callback) {
        this.a = 2;
        this.b = new C0667x1(18, false);
        this.c = new HashMap();
        this.d = new HashMap();
        this.f = ".ttf";
        if (!(callback instanceof View)) {
            AbstractC0068bf.b("LottieDrawable must be inside of a view for images to work.");
            this.e = null;
        } else {
            this.e = ((View) callback).getContext().getAssets();
        }
    }

    public N6(String str, List list, String str2, String str3) {
        this.a = 3;
        str.getClass();
        this.b = str;
        str2.getClass();
        this.c = str2;
        this.d = str3;
        list.getClass();
        this.e = list;
        this.f = str + "-" + str2 + "-" + str3;
    }

    public N6(int[] iArr, Lh[] lhArr) {
        M6 m6;
        int i;
        int i2 = 1;
        this.a = 0;
        this.f = new float[3];
        this.e = lhArr;
        int[] iArr2 = new int[32768];
        this.c = iArr2;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            int i4 = iArr[i3];
            int iB = b(Color.blue(i4), 8, 5) | (b(Color.red(i4), 8, 5) << 10) | (b(Color.green(i4), 8, 5) << 5);
            iArr[i3] = iB;
            iArr2[iB] = iArr2[iB] + 1;
        }
        int i5 = 0;
        for (int i6 = 0; i6 < 32768; i6++) {
            if (iArr2[i6] > 0) {
                int iRgb = Color.rgb(b((i6 >> 10) & 31, 5, 8), b((i6 >> 5) & 31, 5, 8), b(i6 & 31, 5, 8));
                float[] fArr = (float[]) this.f;
                ThreadLocal threadLocal = Q6.a;
                Q6.a(Color.red(iRgb), Color.green(iRgb), Color.blue(iRgb), fArr);
                if (c(fArr)) {
                    iArr2[i6] = 0;
                }
            }
            if (iArr2[i6] > 0) {
                i5++;
            }
        }
        int[] iArr3 = new int[i5];
        this.b = iArr3;
        int i7 = 0;
        for (int i8 = 0; i8 < 32768; i8++) {
            if (iArr2[i8] > 0) {
                iArr3[i7] = i8;
                i7++;
            }
        }
        if (i5 <= 16) {
            this.d = new ArrayList();
            for (int i9 = 0; i9 < i5; i9++) {
                int i10 = iArr3[i9];
                ((ArrayList) this.d).add(new Mh(Color.rgb(b((i10 >> 10) & 31, 5, 8), b((i10 >> 5) & 31, 5, 8), b(i10 & 31, 5, 8)), iArr2[i10]));
            }
            return;
        }
        PriorityQueue<M6> priorityQueue = new PriorityQueue(16, g);
        priorityQueue.offer(new M6(this, 0, ((int[]) this.b).length - 1));
        while (priorityQueue.size() < 16 && (m6 = (M6) priorityQueue.poll()) != null) {
            int i11 = m6.b;
            int iMin = m6.a;
            if ((i11 + 1) - iMin <= i2) {
                break;
            }
            if ((i11 + 1) - iMin > i2) {
                int i12 = m6.e - m6.d;
                int i13 = m6.g - m6.f;
                int i14 = m6.i - m6.h;
                int i15 = (i12 < i13 || i12 < i14) ? (i13 < i12 || i13 < i14) ? -1 : -2 : -3;
                N6 n6 = m6.j;
                int[] iArr4 = (int[]) n6.b;
                a(i15, iMin, i11, iArr4);
                Arrays.sort(iArr4, iMin, m6.b + i2);
                a(i15, iMin, m6.b, iArr4);
                int i16 = m6.c / 2;
                int i17 = 0;
                int i18 = iMin;
                while (true) {
                    int i19 = m6.b;
                    if (i18 > i19) {
                        i = i2;
                        break;
                    }
                    i = i2;
                    i17 += ((int[]) n6.c)[iArr4[i18]];
                    if (i17 >= i16) {
                        iMin = Math.min(i19 - 1, i18);
                        break;
                    } else {
                        i18++;
                        i2 = i;
                    }
                }
                M6 m7 = new M6(n6, iMin + 1, m6.b);
                m6.b = iMin;
                m6.a();
                priorityQueue.offer(m7);
                priorityQueue.offer(m6);
                i2 = i;
            } else {
                throw new IllegalStateException("Can not split a box with only 1 color");
            }
        }
        ArrayList arrayList = new ArrayList(priorityQueue.size());
        for (M6 m8 : priorityQueue) {
            N6 n7 = m8.j;
            int[] iArr5 = (int[]) n7.b;
            int i20 = 0;
            int i21 = 0;
            int i22 = 0;
            int i23 = 0;
            for (int i24 = m8.a; i24 <= m8.b; i24++) {
                int i25 = iArr5[i24];
                int i26 = ((int[]) n7.c)[i25];
                i21 += i26;
                i20 = (((i25 >> 10) & 31) * i26) + i20;
                i22 = (((i25 >> 5) & 31) * i26) + i22;
                i23 += i26 * (i25 & 31);
            }
            float f = i21;
            Mh mh = new Mh(Color.rgb(b(Math.round(i20 / f), 5, 8), b(Math.round(i22 / f), 5, 8), b(Math.round(i23 / f), 5, 8)), i21);
            if (!c(mh.b())) {
                arrayList.add(mh);
            }
        }
        this.d = arrayList;
    }
}
