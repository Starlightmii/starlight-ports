package okio;

import a0.c;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;
import ka.f;
import ka.i;
import x9.e;
import x9.h;
import x9.q;

/* JADX INFO: loaded from: classes.dex */
public final class Options extends e implements RandomAccess {
    public static final Companion Companion = new Companion(null);
    private final ByteString[] byteStrings;
    private final int[] trie;

    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        private final void buildTrieRecursive(long j, Buffer buffer, int i7, List<? extends ByteString> list, int i10, int i11, List<Integer> list2) {
            int i12;
            int i13;
            int i14;
            long j3;
            int i15 = i7;
            if (i10 >= i11) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            for (int i16 = i10; i16 < i11; i16++) {
                if (list.get(i16).size() < i15) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
            }
            ByteString byteString = list.get(i10);
            ByteString byteString2 = list.get(i11 - 1);
            if (i15 == byteString.size()) {
                int iIntValue = list2.get(i10).intValue();
                int i17 = i10 + 1;
                ByteString byteString3 = list.get(i17);
                i12 = i17;
                i13 = iIntValue;
                byteString = byteString3;
            } else {
                i12 = i10;
                i13 = -1;
            }
            if (byteString.getByte(i15) == byteString2.getByte(i15)) {
                int iMin = Math.min(byteString.size(), byteString2.size());
                int i18 = 0;
                for (int i19 = i15; i19 < iMin && byteString.getByte(i19) == byteString2.getByte(i19); i19++) {
                    i18++;
                }
                long intCount = j + getIntCount(buffer) + ((long) 2) + ((long) i18) + 1;
                buffer.writeInt(-i18);
                buffer.writeInt(i13);
                int i20 = i15 + i18;
                while (i15 < i20) {
                    buffer.writeInt(byteString.getByte(i15) & 255);
                    i15++;
                }
                if (i12 + 1 == i11) {
                    if (i20 != list.get(i12).size()) {
                        throw new IllegalStateException("Check failed.");
                    }
                    buffer.writeInt(list2.get(i12).intValue());
                    return;
                } else {
                    Buffer buffer2 = new Buffer();
                    buffer.writeInt(((int) (getIntCount(buffer2) + intCount)) * (-1));
                    buildTrieRecursive(intCount, buffer2, i20, list, i12, i11, list2);
                    buffer.writeAll(buffer2);
                    return;
                }
            }
            int i21 = 1;
            for (int i22 = i12 + 1; i22 < i11; i22++) {
                if (list.get(i22 - 1).getByte(i15) != list.get(i22).getByte(i15)) {
                    i21++;
                }
            }
            long intCount2 = j + getIntCount(buffer) + ((long) 2) + ((long) (i21 * 2));
            buffer.writeInt(i21);
            buffer.writeInt(i13);
            for (int i23 = i12; i23 < i11; i23++) {
                byte b10 = list.get(i23).getByte(i15);
                if (i23 == i12 || b10 != list.get(i23 - 1).getByte(i15)) {
                    buffer.writeInt(b10 & 255);
                }
            }
            Buffer buffer3 = new Buffer();
            while (i12 < i11) {
                byte b11 = list.get(i12).getByte(i15);
                int i24 = i12 + 1;
                int i25 = i24;
                while (true) {
                    if (i25 >= i11) {
                        i14 = i11;
                        break;
                    } else {
                        if (b11 != list.get(i25).getByte(i15)) {
                            i14 = i25;
                            break;
                        }
                        i25++;
                    }
                }
                if (i24 == i14 && i15 + 1 == list.get(i12).size()) {
                    buffer.writeInt(list2.get(i12).intValue());
                    j3 = intCount2;
                } else {
                    buffer.writeInt(((int) (getIntCount(buffer3) + intCount2)) * (-1));
                    j3 = intCount2;
                    buildTrieRecursive(j3, buffer3, i15 + 1, list, i12, i14, list2);
                }
                intCount2 = j3;
                i12 = i14;
            }
            buffer.writeAll(buffer3);
        }

        public static /* synthetic */ void buildTrieRecursive$default(Companion companion, long j, Buffer buffer, int i7, List list, int i10, int i11, List list2, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                j = 0;
            }
            companion.buildTrieRecursive(j, buffer, (i12 & 4) != 0 ? 0 : i7, list, (i12 & 16) != 0 ? 0 : i10, (i12 & 32) != 0 ? list.size() : i11, list2);
        }

        private final long getIntCount(Buffer buffer) {
            return buffer.size() / ((long) 4);
        }

        public final Options of(ByteString... byteStringArr) {
            int i7;
            int iCompareTo;
            i.e(byteStringArr, "byteStrings");
            f fVar = null;
            int i10 = 0;
            if (byteStringArr.length == 0) {
                return new Options(new ByteString[0], new int[]{0, -1}, fVar);
            }
            ArrayList arrayList = new ArrayList(new h(byteStringArr, false));
            q.z(arrayList);
            ArrayList arrayList2 = new ArrayList(byteStringArr.length);
            for (ByteString byteString : byteStringArr) {
                arrayList2.add(-1);
            }
            Integer[] numArr = (Integer[]) arrayList2.toArray(new Integer[0]);
            Object[] objArrCopyOf = Arrays.copyOf(numArr, numArr.length);
            i.e(objArrCopyOf, "elements");
            ArrayList arrayList3 = objArrCopyOf.length == 0 ? new ArrayList() : new ArrayList(new h(objArrCopyOf, true));
            int length = byteStringArr.length;
            int i11 = 0;
            int i12 = 0;
            while (i11 < length) {
                ByteString byteString2 = byteStringArr[i11];
                int i13 = i12 + 1;
                int size = arrayList.size();
                int size2 = arrayList.size();
                if (size < 0) {
                    throw new IllegalArgumentException(c.l("fromIndex (0) is greater than toIndex (", size, ")."));
                }
                if (size > size2) {
                    throw new IndexOutOfBoundsException("toIndex (" + size + ") is greater than size (" + size2 + ").");
                }
                int i14 = size - 1;
                int i15 = 0;
                while (true) {
                    if (i15 > i14) {
                        i7 = -(i15 + 1);
                        break;
                    }
                    i7 = (i15 + i14) >>> 1;
                    Comparable comparable = (Comparable) arrayList.get(i7);
                    if (comparable == byteString2) {
                        iCompareTo = 0;
                    } else if (comparable == null) {
                        iCompareTo = -1;
                    } else {
                        iCompareTo = byteString2 == null ? 1 : comparable.compareTo(byteString2);
                    }
                    if (iCompareTo >= 0) {
                        if (iCompareTo <= 0) {
                            break;
                        }
                        i14 = i7 - 1;
                    } else {
                        i15 = i7 + 1;
                    }
                }
                arrayList3.set(i7, Integer.valueOf(i12));
                i11++;
                i12 = i13;
            }
            if (((ByteString) arrayList.get(0)).size() <= 0) {
                throw new IllegalArgumentException("the empty byte string is not a supported option");
            }
            int i16 = 0;
            while (i16 < arrayList.size()) {
                ByteString byteString3 = (ByteString) arrayList.get(i16);
                int i17 = i16 + 1;
                int i18 = i17;
                while (i18 < arrayList.size()) {
                    ByteString byteString4 = (ByteString) arrayList.get(i18);
                    if (!byteString4.startsWith(byteString3)) {
                        break;
                    }
                    if (byteString4.size() == byteString3.size()) {
                        throw new IllegalArgumentException(("duplicate option: " + byteString4).toString());
                    }
                    if (((Number) arrayList3.get(i18)).intValue() > ((Number) arrayList3.get(i16)).intValue()) {
                        arrayList.remove(i18);
                        arrayList3.remove(i18);
                    } else {
                        i18++;
                    }
                }
                i16 = i17;
            }
            Buffer buffer = new Buffer();
            buildTrieRecursive$default(this, 0L, buffer, 0, arrayList, 0, 0, arrayList3, 53, null);
            int[] iArr = new int[(int) getIntCount(buffer)];
            while (!buffer.exhausted()) {
                iArr[i10] = buffer.readInt();
                i10++;
            }
            Object[] objArrCopyOf2 = Arrays.copyOf(byteStringArr, byteStringArr.length);
            i.d(objArrCopyOf2, "copyOf(this, size)");
            return new Options((ByteString[]) objArrCopyOf2, iArr, fVar);
        }

        private Companion() {
        }
    }

    public /* synthetic */ Options(ByteString[] byteStringArr, int[] iArr, f fVar) {
        this(byteStringArr, iArr);
    }

    public static final Options of(ByteString... byteStringArr) {
        return Companion.of(byteStringArr);
    }

    @Override // x9.a, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof ByteString) {
            return contains((ByteString) obj);
        }
        return false;
    }

    public final ByteString[] getByteStrings$okio() {
        return this.byteStrings;
    }

    @Override // x9.a
    public int getSize() {
        return this.byteStrings.length;
    }

    public final int[] getTrie$okio() {
        return this.trie;
    }

    @Override // x9.e, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof ByteString) {
            return indexOf((ByteString) obj);
        }
        return -1;
    }

    @Override // x9.e, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof ByteString) {
            return lastIndexOf((ByteString) obj);
        }
        return -1;
    }

    private Options(ByteString[] byteStringArr, int[] iArr) {
        this.byteStrings = byteStringArr;
        this.trie = iArr;
    }

    public /* bridge */ boolean contains(ByteString byteString) {
        return super.contains((Object) byteString);
    }

    @Override // java.util.List
    public ByteString get(int i7) {
        return this.byteStrings[i7];
    }

    public /* bridge */ int indexOf(ByteString byteString) {
        return super.indexOf((Object) byteString);
    }

    public /* bridge */ int lastIndexOf(ByteString byteString) {
        return super.lastIndexOf((Object) byteString);
    }
}
