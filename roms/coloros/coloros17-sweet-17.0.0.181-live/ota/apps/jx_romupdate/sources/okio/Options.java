package okio;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class Options extends AbstractList<ByteString> implements RandomAccess {
    public static final /* synthetic */ int c = 0;
    public final ByteString[] a;
    public final int[] b;

    public Options(ByteString[] byteStringArr, int[] iArr) {
        this.a = byteStringArr;
        this.b = iArr;
    }

    public static void a(long j, Buffer buffer, int i, ArrayList arrayList, int i2, int i3, ArrayList arrayList2) {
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
            if (((ByteString) arrayList4.get(i8)).m() < i) {
                throw new AssertionError();
            }
        }
        ByteString byteString = (ByteString) arrayList.get(i2);
        ByteString byteString2 = (ByteString) arrayList4.get(i3 - 1);
        if (i == byteString.m()) {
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
        if (byteString.g(i) == byteString2.g(i)) {
            int iMin = Math.min(byteString.m(), byteString2.m());
            int i10 = 0;
            for (int i11 = i; i11 < iMin && byteString.g(i11) == byteString2.g(i11); i11++) {
                i10++;
            }
            long j3 = j + ((long) ((int) (buffer.b / 4))) + 2 + ((long) i10) + 1;
            buffer.Q(-i10);
            buffer.Q(i5);
            int i12 = i;
            while (true) {
                i6 = i + i10;
                if (i12 >= i6) {
                    break;
                }
                buffer.Q(byteString.g(i12) & 255);
                i12++;
            }
            if (i4 + 1 == i3) {
                if (i6 != ((ByteString) arrayList4.get(i4)).m()) {
                    throw new AssertionError();
                }
                buffer.Q(((Integer) arrayList5.get(i4)).intValue());
                return;
            } else {
                Buffer buffer2 = new Buffer();
                buffer.Q((int) ((((long) ((int) (buffer2.b / 4))) + j3) * (-1)));
                a(j3, buffer2, i6, arrayList4, i4, i3, arrayList5);
                buffer.write(buffer2, buffer2.b);
                return;
            }
        }
        int i13 = 1;
        for (int i14 = i4 + 1; i14 < i3; i14++) {
            if (((ByteString) arrayList4.get(i14 - 1)).g(i) != ((ByteString) arrayList4.get(i14)).g(i)) {
                i13++;
            }
        }
        long j4 = j + ((long) ((int) (buffer.b / 4))) + 2 + ((long) (i13 * 2));
        buffer.Q(i13);
        buffer.Q(i5);
        for (int i15 = i4; i15 < i3; i15++) {
            byte bG = ((ByteString) arrayList4.get(i15)).g(i);
            if (i15 == i4 || bG != ((ByteString) arrayList4.get(i15 - 1)).g(i)) {
                buffer.Q(bG & 255);
            }
        }
        Buffer buffer3 = new Buffer();
        int i16 = i4;
        while (i16 < i3) {
            byte bG2 = ((ByteString) arrayList4.get(i16)).g(i);
            int i17 = i16 + 1;
            int i18 = i17;
            while (true) {
                if (i18 >= i3) {
                    i18 = i3;
                    break;
                } else if (bG2 != ((ByteString) arrayList4.get(i18)).g(i)) {
                    break;
                } else {
                    i18++;
                }
            }
            if (i17 == i18 && i + 1 == ((ByteString) arrayList4.get(i16)).m()) {
                buffer.Q(((Integer) arrayList5.get(i16)).intValue());
                arrayList3 = arrayList5;
                j2 = j4;
                i7 = i18;
            } else {
                buffer.Q((int) ((((long) ((int) (buffer3.b / 4))) + j4) * (-1)));
                arrayList3 = arrayList5;
                j2 = j4;
                i7 = i18;
                a(j2, buffer3, i + 1, arrayList, i16, i7, arrayList3);
                arrayList4 = arrayList;
            }
            j4 = j2;
            i16 = i7;
            arrayList5 = arrayList3;
        }
        buffer.write(buffer3, buffer3.b);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        return this.a[i];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.length;
    }
}
