package kotlin.collections.builders;

import java.io.NotSerializableException;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010&\n\u0002\b\u0004\n\u0002\u0010\u001e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0010\u001f\n\u0002\b\u0003\n\u0002\u0010'\n\u0002\b\t\b\u0000\u0018\u0000 u*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u00060\u0004j\u0002`\u0005:\u0006vFwx>BB\t\b\u0016¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nJ\u0019\u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0015\u0010\u0013J\u001a\u0010\u0016\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0011\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0018\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0011\u001a\u00028\u00002\u0006\u0010\u0014\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001c\u001a\u00020\u001b2\u0014\u0010\u001a\u001a\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001e\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0011\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001e\u0010\u0017J\u000f\u0010\u001f\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001f\u0010\u0007J\u001a\u0010\"\u001a\u00020\u000e2\b\u0010!\u001a\u0004\u0018\u00010 H\u0096\u0002¢\u0006\u0004\b\"\u0010\u0013J\u000f\u0010#\u001a\u00020\bH\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010)\u001a\u00020\u001bH\u0000¢\u0006\u0004\b(\u0010\u0007J\u0017\u0010,\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00028\u0000H\u0000¢\u0006\u0004\b*\u0010+J\u0017\u0010.\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00028\u0000H\u0000¢\u0006\u0004\b-\u0010\u0013J#\u00103\u001a\u00020\u000e2\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010/H\u0000¢\u0006\u0004\b1\u00102J\u001b\u00108\u001a\u00020\u000e2\n\u00105\u001a\u0006\u0012\u0002\b\u000304H\u0000¢\u0006\u0004\b6\u00107J#\u0010:\u001a\u00020\u000e2\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010/H\u0000¢\u0006\u0004\b9\u00102J\u0017\u0010=\u001a\u00020\u000e2\u0006\u0010;\u001a\u00028\u0001H\u0000¢\u0006\u0004\b<\u0010\u0013J\u001b\u0010A\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010>H\u0000¢\u0006\u0004\b?\u0010@J\u001b\u0010E\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010BH\u0000¢\u0006\u0004\bC\u0010DJ\u001b\u0010I\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010FH\u0000¢\u0006\u0004\bG\u0010HJ\u000f\u0010J\u001a\u00020 H\u0002¢\u0006\u0004\bJ\u0010KR\u001c\u0010M\u001a\b\u0012\u0004\u0012\u00028\u00000L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u001e\u0010O\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010NR\u0016\u0010Q\u001a\u00020P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010S\u001a\u00020P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010RR\u0016\u0010T\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010V\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010UR\u0016\u0010W\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010UR\u0016\u0010X\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010UR$\u0010Z\u001a\u00020\b2\u0006\u0010Y\u001a\u00020\b8\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\bZ\u0010U\u001a\u0004\b[\u0010$R\u001e\u0010]\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u001e\u0010`\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010_8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR$\u0010c\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR$\u0010e\u001a\u00020\u000e2\u0006\u0010Y\u001a\u00020\u000e8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\be\u0010f\u001a\u0004\bg\u0010\u0010R\u001a\u0010k\u001a\b\u0012\u0004\u0012\u00028\u00000h8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bi\u0010jR\u001a\u0010o\u001a\b\u0012\u0004\u0012\u00028\u00010l8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bm\u0010nR&\u0010r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010p0h8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bq\u0010jR\u0014\u0010t\u001a\u00020\b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bs\u0010$¨\u0006y"}, d2 = {"Lkotlin/collections/builders/MapBuilder;", "K", "V", "", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "<init>", "()V", "", "initialCapacity", "(I)V", "", "build", "()Ljava/util/Map;", "", "isEmpty", "()Z", "key", "containsKey", "(Ljava/lang/Object;)Z", "value", "containsValue", "get", "(Ljava/lang/Object;)Ljava/lang/Object;", "put", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "from", "Lkotlin/n;", "putAll", "(Ljava/util/Map;)V", "remove", "clear", "", "other", "equals", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "checkIsMutable$kotlin_stdlib", "checkIsMutable", "addKey$kotlin_stdlib", "(Ljava/lang/Object;)I", "addKey", "removeKey$kotlin_stdlib", "removeKey", "", "entry", "containsEntry$kotlin_stdlib", "(Ljava/util/Map$Entry;)Z", "containsEntry", "", "m", "containsAllEntries$kotlin_stdlib", "(Ljava/util/Collection;)Z", "containsAllEntries", "removeEntry$kotlin_stdlib", "removeEntry", "element", "removeValue$kotlin_stdlib", "removeValue", "Lkotlin/collections/builders/f;", "keysIterator$kotlin_stdlib", "()Lkotlin/collections/builders/f;", "keysIterator", "Lkotlin/collections/builders/g;", "valuesIterator$kotlin_stdlib", "()Lkotlin/collections/builders/g;", "valuesIterator", "Lkotlin/collections/builders/d;", "entriesIterator$kotlin_stdlib", "()Lkotlin/collections/builders/d;", "entriesIterator", "writeReplace", "()Ljava/lang/Object;", "", "keysArray", "[Ljava/lang/Object;", "valuesArray", "", "presenceArray", "[I", "hashArray", "maxProbeDistance", "I", "length", "hashShift", "modCount", "<set-?>", "size", "getSize", "Lkotlin/collections/builders/i;", "keysView", "Lkotlin/collections/builders/i;", "Lkotlin/collections/builders/j;", "valuesView", "Lkotlin/collections/builders/j;", "Lkotlin/collections/builders/h;", "entriesView", "Lkotlin/collections/builders/h;", "isReadOnly", "Z", "isReadOnly$kotlin_stdlib", "", "getKeys", "()Ljava/util/Set;", "keys", "", "getValues", "()Ljava/util/Collection;", "values", "", "getEntries", "entries", "getCapacity$kotlin_stdlib", "capacity", "Companion", "kotlin/collections/builders/c", "kotlin/collections/builders/e", "androidx/core/view/c0", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class MapBuilder<K, V> implements Map<K, V>, Serializable {
    public static final c Companion = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final MapBuilder f10856a;
    private h entriesView;
    private int[] hashArray;
    private int hashShift;
    private boolean isReadOnly;
    private K[] keysArray;
    private i keysView;
    private int length;
    private int maxProbeDistance;
    private int modCount;
    private int[] presenceArray;
    private int size;
    private V[] valuesArray;
    private j valuesView;

    static {
        MapBuilder mapBuilder = new MapBuilder(0);
        mapBuilder.isReadOnly = true;
        f10856a = mapBuilder;
    }

    public MapBuilder() {
        this(8);
    }

    public static final Object[] access$allocateValuesArray(MapBuilder mapBuilder) {
        V[] vArr = mapBuilder.valuesArray;
        if (vArr != null) {
            return vArr;
        }
        int capacity$kotlin_stdlib = mapBuilder.getCapacity$kotlin_stdlib();
        if (capacity$kotlin_stdlib < 0) {
            throw new IllegalArgumentException("capacity must be non-negative.");
        }
        V[] vArr2 = (V[]) new Object[capacity$kotlin_stdlib];
        mapBuilder.valuesArray = vArr2;
        return vArr2;
    }

    private final Object writeReplace() throws NotSerializableException {
        if (this.isReadOnly) {
            return new SerializedMap(this);
        }
        throw new NotSerializableException("The map cannot be serialized while it is being built.");
    }

    public final void a(int i9) {
        V[] vArr;
        int capacity$kotlin_stdlib = getCapacity$kotlin_stdlib();
        int i10 = this.length;
        int i11 = capacity$kotlin_stdlib - i10;
        int size = i10 - size();
        if (i11 < i9 && i11 + size >= i9 && size >= getCapacity$kotlin_stdlib() / 4) {
            e(this.hashArray.length);
            return;
        }
        int i12 = this.length + i9;
        if (i12 < 0) {
            throw new OutOfMemoryError();
        }
        if (i12 > getCapacity$kotlin_stdlib()) {
            kotlin.collections.b bVar = kotlin.collections.e.Companion;
            int capacity$kotlin_stdlib2 = getCapacity$kotlin_stdlib();
            bVar.getClass();
            int iD = kotlin.collections.b.d(capacity$kotlin_stdlib2, i12);
            K[] kArr = this.keysArray;
            kotlin.jvm.internal.j.g(kArr, "<this>");
            K[] kArr2 = (K[]) Arrays.copyOf(kArr, iD);
            kotlin.jvm.internal.j.f(kArr2, "copyOf(...)");
            this.keysArray = kArr2;
            V[] vArr2 = this.valuesArray;
            if (vArr2 != null) {
                vArr = (V[]) Arrays.copyOf(vArr2, iD);
                kotlin.jvm.internal.j.f(vArr, "copyOf(...)");
            } else {
                vArr = null;
            }
            this.valuesArray = vArr;
            int[] iArrCopyOf = Arrays.copyOf(this.presenceArray, iD);
            kotlin.jvm.internal.j.f(iArrCopyOf, "copyOf(...)");
            this.presenceArray = iArrCopyOf;
            Companion.getClass();
            if (iD < 1) {
                iD = 1;
            }
            int iHighestOneBit = Integer.highestOneBit(iD * 3);
            if (iHighestOneBit > this.hashArray.length) {
                e(iHighestOneBit);
            }
        }
    }

    public final int addKey$kotlin_stdlib(K key) {
        checkIsMutable$kotlin_stdlib();
        while (true) {
            int iD = d(key);
            int i9 = this.maxProbeDistance * 2;
            int length = this.hashArray.length / 2;
            if (i9 > length) {
                i9 = length;
            }
            int i10 = 0;
            while (true) {
                int i11 = this.hashArray[iD];
                if (i11 <= 0) {
                    if (this.length >= getCapacity$kotlin_stdlib()) {
                        a(1);
                        break;
                    }
                    int i12 = this.length;
                    int i13 = i12 + 1;
                    this.length = i13;
                    this.keysArray[i12] = key;
                    this.presenceArray[i12] = iD;
                    this.hashArray[iD] = i13;
                    this.size = size() + 1;
                    this.modCount++;
                    if (i10 > this.maxProbeDistance) {
                        this.maxProbeDistance = i10;
                    }
                    return i12;
                }
                if (kotlin.jvm.internal.j.b(this.keysArray[i11 - 1], key)) {
                    return -i11;
                }
                i10++;
                if (i10 > i9) {
                    e(this.hashArray.length * 2);
                    break;
                }
                iD = iD == 0 ? this.hashArray.length - 1 : iD - 1;
            }
        }
    }

    public final int b(Object obj) {
        int iD = d(obj);
        int i9 = this.maxProbeDistance;
        while (true) {
            int i10 = this.hashArray[iD];
            if (i10 == 0) {
                return -1;
            }
            if (i10 > 0) {
                int i11 = i10 - 1;
                if (kotlin.jvm.internal.j.b(this.keysArray[i11], obj)) {
                    return i11;
                }
            }
            i9--;
            if (i9 < 0) {
                return -1;
            }
            iD = iD == 0 ? this.hashArray.length - 1 : iD - 1;
        }
    }

    public final Map<K, V> build() {
        checkIsMutable$kotlin_stdlib();
        this.isReadOnly = true;
        if (size() > 0) {
            return this;
        }
        MapBuilder mapBuilder = f10856a;
        kotlin.jvm.internal.j.e(mapBuilder, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.builders.MapBuilder, V of kotlin.collections.builders.MapBuilder>");
        return mapBuilder;
    }

    public final int c(Object obj) {
        int i9 = this.length;
        while (true) {
            i9--;
            if (i9 < 0) {
                return -1;
            }
            if (this.presenceArray[i9] >= 0) {
                V[] vArr = this.valuesArray;
                kotlin.jvm.internal.j.d(vArr);
                if (kotlin.jvm.internal.j.b(vArr[i9], obj)) {
                    return i9;
                }
            }
        }
    }

    public final void checkIsMutable$kotlin_stdlib() {
        if (this.isReadOnly) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public void clear() {
        checkIsMutable$kotlin_stdlib();
        int i9 = this.length - 1;
        if (i9 >= 0) {
            int i10 = 0;
            while (true) {
                int[] iArr = this.presenceArray;
                int i11 = iArr[i10];
                if (i11 >= 0) {
                    this.hashArray[i11] = 0;
                    iArr[i10] = -1;
                }
                if (i10 == i9) {
                    break;
                } else {
                    i10++;
                }
            }
        }
        u4.d.Z(this.keysArray, 0, this.length);
        V[] vArr = this.valuesArray;
        if (vArr != null) {
            u4.d.Z(vArr, 0, this.length);
        }
        this.size = 0;
        this.length = 0;
        this.modCount++;
    }

    public final boolean containsAllEntries$kotlin_stdlib(Collection<?> m4) {
        kotlin.jvm.internal.j.g(m4, "m");
        for (Object obj : m4) {
            if (obj != null) {
                try {
                    if (!containsEntry$kotlin_stdlib((Map.Entry) obj)) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    public final boolean containsEntry$kotlin_stdlib(Map.Entry<? extends K, ? extends V> entry) {
        kotlin.jvm.internal.j.g(entry, "entry");
        int iB = b(entry.getKey());
        if (iB < 0) {
            return false;
        }
        V[] vArr = this.valuesArray;
        kotlin.jvm.internal.j.d(vArr);
        return kotlin.jvm.internal.j.b(vArr[iB], entry.getValue());
    }

    @Override // java.util.Map
    public boolean containsKey(Object key) {
        return b(key) >= 0;
    }

    @Override // java.util.Map
    public boolean containsValue(Object value) {
        return c(value) >= 0;
    }

    public final int d(Object obj) {
        return ((obj != null ? obj.hashCode() : 0) * (-1640531527)) >>> this.hashShift;
    }

    public final void e(int i9) {
        int[] iArr;
        int i10;
        this.modCount++;
        int i11 = 0;
        if (this.length > size()) {
            V[] vArr = this.valuesArray;
            int i12 = 0;
            int i13 = 0;
            while (true) {
                i10 = this.length;
                if (i12 >= i10) {
                    break;
                }
                if (this.presenceArray[i12] >= 0) {
                    K[] kArr = this.keysArray;
                    kArr[i13] = kArr[i12];
                    if (vArr != null) {
                        vArr[i13] = vArr[i12];
                    }
                    i13++;
                }
                i12++;
            }
            u4.d.Z(this.keysArray, i13, i10);
            if (vArr != null) {
                u4.d.Z(vArr, i13, this.length);
            }
            this.length = i13;
        }
        int[] iArr2 = this.hashArray;
        if (i9 != iArr2.length) {
            this.hashArray = new int[i9];
            Companion.getClass();
            this.hashShift = Integer.numberOfLeadingZeros(i9) + 1;
        } else {
            Arrays.fill(iArr2, 0, iArr2.length, 0);
        }
        while (i11 < this.length) {
            int i14 = i11 + 1;
            int iD = d(this.keysArray[i11]);
            int i15 = this.maxProbeDistance;
            while (true) {
                iArr = this.hashArray;
                if (iArr[iD] == 0) {
                    break;
                }
                i15--;
                if (i15 < 0) {
                    throw new IllegalStateException("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
                }
                iD = iD == 0 ? iArr.length - 1 : iD - 1;
            }
            iArr[iD] = i14;
            this.presenceArray[i11] = iD;
            i11 = i14;
        }
    }

    public final d entriesIterator$kotlin_stdlib() {
        return new d(this);
    }

    @Override // java.util.Map
    public final /* bridge */ Set<Map.Entry<K, V>> entrySet() {
        return getEntries();
    }

    @Override // java.util.Map
    public boolean equals(Object other) {
        if (other != this) {
            if (other instanceof Map) {
                Map map = (Map) other;
                if (size() != map.size() || !containsAllEntries$kotlin_stdlib(map.entrySet())) {
                }
            }
            return false;
        }
        return true;
    }

    public final void f(int i9) {
        K[] kArr = this.keysArray;
        kotlin.jvm.internal.j.g(kArr, "<this>");
        kArr[i9] = null;
        V[] vArr = this.valuesArray;
        if (vArr != null) {
            vArr[i9] = null;
        }
        int length = this.presenceArray[i9];
        int i10 = this.maxProbeDistance * 2;
        int length2 = this.hashArray.length / 2;
        if (i10 > length2) {
            i10 = length2;
        }
        int i11 = i10;
        int i12 = 0;
        int i13 = length;
        do {
            length = length == 0 ? this.hashArray.length - 1 : length - 1;
            i12++;
            if (i12 > this.maxProbeDistance) {
                this.hashArray[i13] = 0;
            } else {
                int[] iArr = this.hashArray;
                int i14 = iArr[length];
                if (i14 == 0) {
                    iArr[i13] = 0;
                } else {
                    if (i14 < 0) {
                        iArr[i13] = -1;
                    } else {
                        int i15 = i14 - 1;
                        int iD = d(this.keysArray[i15]) - length;
                        int[] iArr2 = this.hashArray;
                        if ((iD & (iArr2.length - 1)) >= i12) {
                            iArr2[i13] = i14;
                            this.presenceArray[i15] = i13;
                        }
                        i11--;
                    }
                    i13 = length;
                    i12 = 0;
                    i11--;
                }
            }
            this.presenceArray[i9] = -1;
            this.size = size() - 1;
            this.modCount++;
        } while (i11 >= 0);
        this.hashArray[i13] = -1;
        this.presenceArray[i9] = -1;
        this.size = size() - 1;
        this.modCount++;
    }

    @Override // java.util.Map
    public V get(Object key) {
        int iB = b(key);
        if (iB < 0) {
            return null;
        }
        V[] vArr = this.valuesArray;
        kotlin.jvm.internal.j.d(vArr);
        return vArr[iB];
    }

    public final int getCapacity$kotlin_stdlib() {
        return this.keysArray.length;
    }

    public Set<Map.Entry<K, V>> getEntries() {
        h hVar = this.entriesView;
        if (hVar != null) {
            return hVar;
        }
        h hVar2 = new h(this);
        this.entriesView = hVar2;
        return hVar2;
    }

    public Set<K> getKeys() {
        i iVar = this.keysView;
        if (iVar != null) {
            return iVar;
        }
        i iVar2 = new i(this);
        this.keysView = iVar2;
        return iVar2;
    }

    public int getSize() {
        return this.size;
    }

    public Collection<V> getValues() {
        j jVar = this.valuesView;
        if (jVar != null) {
            return jVar;
        }
        j jVar2 = new j(this);
        this.valuesView = jVar2;
        return jVar2;
    }

    @Override // java.util.Map
    public int hashCode() {
        d dVarEntriesIterator$kotlin_stdlib = entriesIterator$kotlin_stdlib();
        int i9 = 0;
        while (dVarEntriesIterator$kotlin_stdlib.hasNext()) {
            int i10 = dVarEntriesIterator$kotlin_stdlib.f1381a;
            MapBuilder mapBuilder = (MapBuilder) dVarEntriesIterator$kotlin_stdlib.d;
            if (i10 >= mapBuilder.length) {
                throw new NoSuchElementException();
            }
            int i11 = dVarEntriesIterator$kotlin_stdlib.f1381a;
            dVarEntriesIterator$kotlin_stdlib.f1381a = i11 + 1;
            dVarEntriesIterator$kotlin_stdlib.f1382b = i11;
            Object obj = mapBuilder.keysArray[dVarEntriesIterator$kotlin_stdlib.f1382b];
            int iHashCode = obj != null ? obj.hashCode() : 0;
            Object[] objArr = mapBuilder.valuesArray;
            kotlin.jvm.internal.j.d(objArr);
            Object obj2 = objArr[dVarEntriesIterator$kotlin_stdlib.f1382b];
            int iHashCode2 = obj2 != null ? obj2.hashCode() : 0;
            dVarEntriesIterator$kotlin_stdlib.f();
            i9 += iHashCode ^ iHashCode2;
        }
        return i9;
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    /* JADX INFO: renamed from: isReadOnly$kotlin_stdlib, reason: from getter */
    public final boolean getIsReadOnly() {
        return this.isReadOnly;
    }

    @Override // java.util.Map
    public final /* bridge */ Set<K> keySet() {
        return getKeys();
    }

    public final f keysIterator$kotlin_stdlib() {
        return new f(this);
    }

    @Override // java.util.Map
    public V put(K key, V value) {
        checkIsMutable$kotlin_stdlib();
        int iAddKey$kotlin_stdlib = addKey$kotlin_stdlib(key);
        V[] vArr = this.valuesArray;
        if (vArr == null) {
            int capacity$kotlin_stdlib = getCapacity$kotlin_stdlib();
            if (capacity$kotlin_stdlib < 0) {
                throw new IllegalArgumentException("capacity must be non-negative.");
            }
            vArr = (V[]) new Object[capacity$kotlin_stdlib];
            this.valuesArray = vArr;
        }
        if (iAddKey$kotlin_stdlib >= 0) {
            vArr[iAddKey$kotlin_stdlib] = value;
            return null;
        }
        int i9 = (-iAddKey$kotlin_stdlib) - 1;
        V v5 = vArr[i9];
        vArr[i9] = value;
        return v5;
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> from) {
        kotlin.jvm.internal.j.g(from, "from");
        checkIsMutable$kotlin_stdlib();
        Set<Map.Entry<? extends K, ? extends V>> setEntrySet = from.entrySet();
        if (setEntrySet.isEmpty()) {
            return;
        }
        a(setEntrySet.size());
        for (Map.Entry<? extends K, ? extends V> entry : setEntrySet) {
            int iAddKey$kotlin_stdlib = addKey$kotlin_stdlib(entry.getKey());
            V[] vArr = this.valuesArray;
            if (vArr == null) {
                int capacity$kotlin_stdlib = getCapacity$kotlin_stdlib();
                if (capacity$kotlin_stdlib < 0) {
                    throw new IllegalArgumentException("capacity must be non-negative.");
                }
                vArr = (V[]) new Object[capacity$kotlin_stdlib];
                this.valuesArray = vArr;
            }
            if (iAddKey$kotlin_stdlib >= 0) {
                vArr[iAddKey$kotlin_stdlib] = entry.getValue();
            } else {
                int i9 = (-iAddKey$kotlin_stdlib) - 1;
                if (!kotlin.jvm.internal.j.b(entry.getValue(), vArr[i9])) {
                    vArr[i9] = entry.getValue();
                }
            }
        }
    }

    @Override // java.util.Map
    public V remove(Object key) {
        checkIsMutable$kotlin_stdlib();
        int iB = b(key);
        if (iB < 0) {
            return null;
        }
        V[] vArr = this.valuesArray;
        kotlin.jvm.internal.j.d(vArr);
        V v5 = vArr[iB];
        f(iB);
        return v5;
    }

    public final boolean removeEntry$kotlin_stdlib(Map.Entry<? extends K, ? extends V> entry) {
        kotlin.jvm.internal.j.g(entry, "entry");
        checkIsMutable$kotlin_stdlib();
        int iB = b(entry.getKey());
        if (iB < 0) {
            return false;
        }
        V[] vArr = this.valuesArray;
        kotlin.jvm.internal.j.d(vArr);
        if (!kotlin.jvm.internal.j.b(vArr[iB], entry.getValue())) {
            return false;
        }
        f(iB);
        return true;
    }

    public final boolean removeKey$kotlin_stdlib(K key) {
        checkIsMutable$kotlin_stdlib();
        int iB = b(key);
        if (iB < 0) {
            return false;
        }
        f(iB);
        return true;
    }

    public final boolean removeValue$kotlin_stdlib(V element) {
        checkIsMutable$kotlin_stdlib();
        int iC = c(element);
        if (iC < 0) {
            return false;
        }
        f(iC);
        return true;
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return getSize();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder((size() * 3) + 2);
        sb2.append("{");
        d dVarEntriesIterator$kotlin_stdlib = entriesIterator$kotlin_stdlib();
        int i9 = 0;
        while (dVarEntriesIterator$kotlin_stdlib.hasNext()) {
            if (i9 > 0) {
                sb2.append(", ");
            }
            int i10 = dVarEntriesIterator$kotlin_stdlib.f1381a;
            MapBuilder mapBuilder = (MapBuilder) dVarEntriesIterator$kotlin_stdlib.d;
            if (i10 >= mapBuilder.length) {
                throw new NoSuchElementException();
            }
            int i11 = dVarEntriesIterator$kotlin_stdlib.f1381a;
            dVarEntriesIterator$kotlin_stdlib.f1381a = i11 + 1;
            dVarEntriesIterator$kotlin_stdlib.f1382b = i11;
            Object obj = mapBuilder.keysArray[dVarEntriesIterator$kotlin_stdlib.f1382b];
            if (obj == mapBuilder) {
                sb2.append("(this Map)");
            } else {
                sb2.append(obj);
            }
            sb2.append('=');
            Object[] objArr = mapBuilder.valuesArray;
            kotlin.jvm.internal.j.d(objArr);
            Object obj2 = objArr[dVarEntriesIterator$kotlin_stdlib.f1382b];
            if (obj2 == mapBuilder) {
                sb2.append("(this Map)");
            } else {
                sb2.append(obj2);
            }
            dVarEntriesIterator$kotlin_stdlib.f();
            i9++;
        }
        sb2.append("}");
        String string = sb2.toString();
        kotlin.jvm.internal.j.f(string, "toString(...)");
        return string;
    }

    @Override // java.util.Map
    public final /* bridge */ Collection<V> values() {
        return getValues();
    }

    public final g valuesIterator$kotlin_stdlib() {
        return new g(this);
    }

    public MapBuilder(int i9) {
        if (i9 < 0) {
            throw new IllegalArgumentException("capacity must be non-negative.");
        }
        K[] kArr = (K[]) new Object[i9];
        int[] iArr = new int[i9];
        Companion.getClass();
        int iHighestOneBit = Integer.highestOneBit((i9 < 1 ? 1 : i9) * 3);
        this.keysArray = kArr;
        this.valuesArray = null;
        this.presenceArray = iArr;
        this.hashArray = new int[iHighestOneBit];
        this.maxProbeDistance = 2;
        this.length = 0;
        this.hashShift = Integer.numberOfLeadingZeros(iHighestOneBit) + 1;
    }
}
