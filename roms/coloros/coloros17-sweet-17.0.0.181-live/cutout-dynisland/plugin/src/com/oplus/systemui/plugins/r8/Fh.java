package com.oplus.systemui.plugins.r8;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.RandomAccess;
import okio.ByteString;

/* JADX INFO: loaded from: classes.dex */
public final class Fh extends AbstractList implements RandomAccess {
    public final ByteString[] b;
    public final int[] c;

    public Fh(ByteString[] byteStringArr, int[] iArr) {
        this.b = byteStringArr;
        this.c = iArr;
    }

    public static void a(long j, okio.a aVar, int i, ArrayList arrayList, int i2, int i3, ArrayList arrayList2) {
        int i4;
        int i5;
        int i6;
        ArrayList arrayList3;
        long j2;
        int i7;
        ArrayList arrayList4 = arrayList;
        ArrayList arrayList5 = arrayList2;
        if (i2 >= i3) {
            throw new AssertionError();
        }
        for (int i8 = i2; i8 < i3; i8++) {
            if (((ByteString) arrayList4.get(i8)).f() < i) {
                throw new AssertionError();
            }
        }
        ByteString byteString = (ByteString) arrayList.get(i2);
        ByteString byteString2 = (ByteString) arrayList4.get(i3 - 1);
        if (i == byteString.f()) {
            int iIntValue = ((Integer) arrayList5.get(i2)).intValue();
            int i9 = i2 + 1;
            ByteString byteString3 = (ByteString) arrayList4.get(i9);
            i4 = i9;
            i5 = iIntValue;
            byteString = byteString3;
        } else {
            i4 = i2;
            i5 = -1;
        }
        if (byteString.b(i) == byteString2.b(i)) {
            int iMin = Math.min(byteString.f(), byteString2.f());
            int i10 = 0;
            for (int i11 = i; i11 < iMin && byteString.b(i11) == byteString2.b(i11); i11++) {
                i10++;
            }
            long j3 = j + ((long) ((int) (aVar.c / 4))) + 2 + ((long) i10) + 1;
            aVar.G(-i10);
            aVar.G(i5);
            int i12 = i;
            while (true) {
                i6 = i + i10;
                if (i12 >= i6) {
                    break;
                }
                aVar.G(byteString.b(i12) & 255);
                i12++;
            }
            if (i4 + 1 == i3) {
                if (i6 != ((ByteString) arrayList4.get(i4)).f()) {
                    throw new AssertionError();
                }
                aVar.G(((Integer) arrayList5.get(i4)).intValue());
                return;
            } else {
                okio.a aVar2 = new okio.a();
                aVar.G((int) ((((long) ((int) (aVar2.c / 4))) + j3) * (-1)));
                a(j3, aVar2, i6, arrayList4, i4, i3, arrayList5);
                aVar.E(aVar2, aVar2.c);
                return;
            }
        }
        int i13 = 1;
        for (int i14 = i4 + 1; i14 < i3; i14++) {
            if (((ByteString) arrayList4.get(i14 - 1)).b(i) != ((ByteString) arrayList4.get(i14)).b(i)) {
                i13++;
            }
        }
        long j4 = j + ((long) ((int) (aVar.c / 4))) + 2 + ((long) (i13 * 2));
        aVar.G(i13);
        aVar.G(i5);
        for (int i15 = i4; i15 < i3; i15++) {
            byte b = ((ByteString) arrayList4.get(i15)).b(i);
            if (i15 == i4 || b != ((ByteString) arrayList4.get(i15 - 1)).b(i)) {
                aVar.G(b & 255);
            }
        }
        okio.a aVar3 = new okio.a();
        int i16 = i4;
        while (i16 < i3) {
            byte b2 = ((ByteString) arrayList4.get(i16)).b(i);
            int i17 = i16 + 1;
            int i18 = i17;
            while (true) {
                if (i18 >= i3) {
                    i18 = i3;
                    break;
                } else if (b2 != ((ByteString) arrayList4.get(i18)).b(i)) {
                    break;
                } else {
                    i18++;
                }
            }
            if (i17 == i18 && i + 1 == ((ByteString) arrayList4.get(i16)).f()) {
                aVar.G(((Integer) arrayList5.get(i16)).intValue());
                arrayList3 = arrayList5;
                j2 = j4;
                i7 = i18;
            } else {
                aVar.G((int) ((((long) ((int) (aVar3.c / 4))) + j4) * (-1)));
                arrayList3 = arrayList5;
                j2 = j4;
                i7 = i18;
                a(j2, aVar3, i + 1, arrayList, i16, i7, arrayList3);
                arrayList4 = arrayList;
            }
            j4 = j2;
            i16 = i7;
            arrayList5 = arrayList3;
        }
        aVar.E(aVar3, aVar3.c);
    }

    public static Fh b(ByteString... byteStringArr) {
        int iP;
        if (byteStringArr.length == 0) {
            return new Fh(new ByteString[0], new int[]{0, -1});
        }
        ArrayList arrayList = new ArrayList(Arrays.asList(byteStringArr));
        Collections.sort(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            arrayList2.add(-1);
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            arrayList2.set(Collections.binarySearch(arrayList, byteStringArr[i2]), Integer.valueOf(i2));
        }
        if (((ByteString) arrayList.get(0)).f() == 0) {
            throw new IllegalArgumentException("the empty byte string is not a supported option");
        }
        int i3 = 0;
        while (i3 < arrayList.size()) {
            ByteString byteString = (ByteString) arrayList.get(i3);
            int i4 = i3 + 1;
            int i5 = i4;
            while (i5 < arrayList.size()) {
                ByteString byteString2 = (ByteString) arrayList.get(i5);
                byteString2.getClass();
                if (!byteString2.e(byteString, byteString.f())) {
                    break;
                }
                if (byteString2.f() == byteString.f()) {
                    throw new IllegalArgumentException("duplicate option: " + byteString2);
                }
                if (((Integer) arrayList2.get(i5)).intValue() > ((Integer) arrayList2.get(i3)).intValue()) {
                    arrayList.remove(i5);
                    arrayList2.remove(i5);
                } else {
                    i5++;
                }
            }
            i3 = i4;
        }
        okio.a aVar = new okio.a();
        a(0L, aVar, 0, arrayList, 0, arrayList.size(), arrayList2);
        int i6 = (int) (aVar.c / 4);
        int[] iArr = new int[i6];
        for (int i7 = 0; i7 < i6; i7++) {
            long j = aVar.c;
            if (j < 4) {
                throw new IllegalStateException("size < 4: " + aVar.c);
            }
            C0268il c0268il = aVar.b;
            int i8 = c0268il.b;
            int i9 = c0268il.c;
            if (i9 - i8 < 4) {
                iP = ((aVar.p() & 255) << 24) | ((aVar.p() & 255) << 16) | ((aVar.p() & 255) << 8) | (aVar.p() & 255);
            } else {
                byte[] bArr = c0268il.a;
                int i10 = i8 + 3;
                int i11 = ((bArr[i8 + 1] & 255) << 16) | ((bArr[i8] & 255) << 24) | ((bArr[i8 + 2] & 255) << 8);
                int i12 = i8 + 4;
                int i13 = i11 | (bArr[i10] & 255);
                aVar.c = j - 4;
                if (i12 == i9) {
                    aVar.b = c0268il.a();
                    AbstractC0324kl.J(c0268il);
                } else {
                    c0268il.b = i12;
                }
                iP = i13;
            }
            iArr[i7] = iP;
        }
        if (aVar.c == 0) {
            return new Fh((ByteString[]) byteStringArr.clone(), iArr);
        }
        throw new AssertionError();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        return this.b[i];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.length;
    }
}
