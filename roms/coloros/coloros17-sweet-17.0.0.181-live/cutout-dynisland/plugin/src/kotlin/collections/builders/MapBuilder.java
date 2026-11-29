package kotlin.collections.builders;

import com.oplus.systemui.plugins.r8.AbstractC0442p;
import com.oplus.systemui.plugins.r8.AbstractC0510rc;
import com.oplus.systemui.plugins.r8.C0330l;
import com.oplus.systemui.plugins.r8.Of;
import com.oplus.systemui.plugins.r8.Rf;
import com.oplus.systemui.plugins.r8.Sf;
import com.oplus.systemui.plugins.r8.Tf;
import java.io.NotSerializableException;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableMap;

/* JADX INFO: loaded from: classes.dex */
public final class MapBuilder<K, V> implements Map<K, V>, Serializable, KMutableMap {
    public static final MapBuilder b;
    private Rf entriesView;
    private int[] hashArray;
    private int hashShift;
    private boolean isReadOnly;
    private K[] keysArray;
    private Sf keysView;
    private int length;
    private int maxProbeDistance;
    private int modCount;
    private int[] presenceArray;
    private int size;
    private V[] valuesArray;
    private Tf valuesView;

    static {
        MapBuilder mapBuilder = new MapBuilder(0);
        mapBuilder.isReadOnly = true;
        b = mapBuilder;
    }

    public MapBuilder(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("capacity must be non-negative.");
        }
        K[] kArr = (K[]) new Object[i];
        int[] iArr = new int[i];
        int iHighestOneBit = Integer.highestOneBit((i < 1 ? 1 : i) * 3);
        this.keysArray = kArr;
        this.valuesArray = null;
        this.presenceArray = iArr;
        this.hashArray = new int[iHighestOneBit];
        this.maxProbeDistance = 2;
        this.length = 0;
        this.hashShift = Integer.numberOfLeadingZeros(iHighestOneBit) + 1;
    }

    private final Object writeReplace() throws NotSerializableException {
        if (this.isReadOnly) {
            return new SerializedMap(this);
        }
        throw new NotSerializableException("The map cannot be serialized while it is being built.");
    }

    @Override // java.util.Map
    public final void clear() {
        i();
        int i = this.length - 1;
        if (i >= 0) {
            int i2 = 0;
            while (true) {
                int[] iArr = this.presenceArray;
                int i3 = iArr[i2];
                if (i3 >= 0) {
                    this.hashArray[i3] = 0;
                    iArr[i2] = -1;
                }
                if (i2 == i) {
                    break;
                } else {
                    i2++;
                }
            }
        }
        AbstractC0510rc.z(this.keysArray, 0, this.length);
        V[] vArr = this.valuesArray;
        if (vArr != null) {
            AbstractC0510rc.z(vArr, 0, this.length);
        }
        this.size = 0;
        this.length = 0;
        this.modCount++;
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return n(obj) >= 0;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return o(obj) >= 0;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        Rf rf = this.entriesView;
        if (rf != null) {
            return rf;
        }
        Rf rf2 = new Rf(this);
        this.entriesView = rf2;
        return rf2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        return this.size == map.size() && k(map.entrySet());
    }

    public final int f(Object obj) {
        i();
        while (true) {
            int iP = p(obj);
            int i = this.maxProbeDistance * 2;
            int length = this.hashArray.length / 2;
            if (i > length) {
                i = length;
            }
            int i2 = 0;
            while (true) {
                int[] iArr = this.hashArray;
                int i3 = iArr[iP];
                if (i3 <= 0) {
                    int i4 = this.length;
                    Object[] objArr = (K[]) this.keysArray;
                    if (i4 >= objArr.length) {
                        m(1);
                        break;
                    }
                    int i5 = i4 + 1;
                    this.length = i5;
                    objArr[i4] = obj;
                    this.presenceArray[i4] = iP;
                    iArr[iP] = i5;
                    this.size++;
                    this.modCount++;
                    if (i2 > this.maxProbeDistance) {
                        this.maxProbeDistance = i2;
                    }
                    return i4;
                }
                if (Intrinsics.areEqual(this.keysArray[i3 - 1], obj)) {
                    return -i3;
                }
                i2++;
                if (i2 > i) {
                    r(this.hashArray.length * 2);
                    break;
                }
                iP = iP == 0 ? this.hashArray.length - 1 : iP - 1;
            }
        }
    }

    public final Object[] g() {
        V[] vArr = this.valuesArray;
        if (vArr != null) {
            return vArr;
        }
        int length = this.keysArray.length;
        if (length < 0) {
            throw new IllegalArgumentException("capacity must be non-negative.");
        }
        V[] vArr2 = (V[]) new Object[length];
        this.valuesArray = vArr2;
        return vArr2;
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        int iN = n(obj);
        if (iN < 0) {
            return null;
        }
        V[] vArr = this.valuesArray;
        Intrinsics.checkNotNull(vArr);
        return vArr[iN];
    }

    public final MapBuilder h() {
        i();
        this.isReadOnly = true;
        if (this.size > 0) {
            return this;
        }
        MapBuilder mapBuilder = b;
        Intrinsics.checkNotNull(mapBuilder, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.builders.MapBuilder, V of kotlin.collections.builders.MapBuilder>");
        return mapBuilder;
    }

    @Override // java.util.Map
    public final int hashCode() {
        Intrinsics.checkNotNullParameter(this, "map");
        Of of = new Of(this, 0);
        int i = 0;
        while (of.hasNext()) {
            int i2 = of.b;
            MapBuilder mapBuilder = (MapBuilder) of.e;
            if (i2 >= mapBuilder.length) {
                throw new NoSuchElementException();
            }
            of.b = i2 + 1;
            of.c = i2;
            K k = mapBuilder.keysArray[i2];
            int iHashCode = k != null ? k.hashCode() : 0;
            V[] vArr = mapBuilder.valuesArray;
            Intrinsics.checkNotNull(vArr);
            V v = vArr[of.c];
            int iHashCode2 = v != null ? v.hashCode() : 0;
            of.e();
            i += iHashCode ^ iHashCode2;
        }
        return i;
    }

    public final void i() {
        if (this.isReadOnly) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.size == 0;
    }

    public final void j(boolean z) {
        int i;
        V[] vArr = this.valuesArray;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            i = this.length;
            if (i2 >= i) {
                break;
            }
            int[] iArr = this.presenceArray;
            int i4 = iArr[i2];
            if (i4 >= 0) {
                K[] kArr = this.keysArray;
                kArr[i3] = kArr[i2];
                if (vArr != null) {
                    vArr[i3] = vArr[i2];
                }
                if (z) {
                    iArr[i3] = i4;
                    this.hashArray[i4] = i3 + 1;
                }
                i3++;
            }
            i2++;
        }
        AbstractC0510rc.z(this.keysArray, i3, i);
        if (vArr != null) {
            AbstractC0510rc.z(vArr, i3, this.length);
        }
        this.length = i3;
    }

    public final boolean k(Collection m) {
        Intrinsics.checkNotNullParameter(m, "m");
        for (Object obj : m) {
            if (obj != null) {
                try {
                    if (!l((Map.Entry) obj)) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Map
    public final Set keySet() {
        Sf sf = this.keysView;
        if (sf != null) {
            return sf;
        }
        Sf sf2 = new Sf(this);
        this.keysView = sf2;
        return sf2;
    }

    public final boolean l(Map.Entry entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        int iN = n(entry.getKey());
        if (iN < 0) {
            return false;
        }
        V[] vArr = this.valuesArray;
        Intrinsics.checkNotNull(vArr);
        return Intrinsics.areEqual(vArr[iN], entry.getValue());
    }

    public final void m(int i) {
        V[] vArr;
        K[] kArr = this.keysArray;
        int length = kArr.length;
        int i2 = this.length;
        int i3 = length - i2;
        int i4 = i2 - this.size;
        if (i3 < i && i3 + i4 >= i && i4 >= kArr.length / 4) {
            j(true);
            return;
        }
        int i5 = i2 + i;
        if (i5 < 0) {
            throw new OutOfMemoryError();
        }
        if (i5 > kArr.length) {
            C0330l c0330l = AbstractC0442p.Companion;
            int length2 = kArr.length;
            c0330l.getClass();
            int iE = C0330l.e(length2, i5);
            K[] kArr2 = this.keysArray;
            Intrinsics.checkNotNullParameter(kArr2, "<this>");
            K[] kArr3 = (K[]) Arrays.copyOf(kArr2, iE);
            Intrinsics.checkNotNullExpressionValue(kArr3, "copyOf(...)");
            this.keysArray = kArr3;
            V[] vArr2 = this.valuesArray;
            if (vArr2 != null) {
                Intrinsics.checkNotNullParameter(vArr2, "<this>");
                vArr = (V[]) Arrays.copyOf(vArr2, iE);
                Intrinsics.checkNotNullExpressionValue(vArr, "copyOf(...)");
            } else {
                vArr = null;
            }
            this.valuesArray = vArr;
            int[] iArrCopyOf = Arrays.copyOf(this.presenceArray, iE);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
            this.presenceArray = iArrCopyOf;
            int iHighestOneBit = Integer.highestOneBit((iE >= 1 ? iE : 1) * 3);
            if (iHighestOneBit > this.hashArray.length) {
                r(iHighestOneBit);
            }
        }
    }

    public final int n(Object obj) {
        int iP = p(obj);
        int i = this.maxProbeDistance;
        while (true) {
            int i2 = this.hashArray[iP];
            if (i2 == 0) {
                return -1;
            }
            if (i2 > 0) {
                int i3 = i2 - 1;
                if (Intrinsics.areEqual(this.keysArray[i3], obj)) {
                    return i3;
                }
            }
            i--;
            if (i < 0) {
                return -1;
            }
            iP = iP == 0 ? this.hashArray.length - 1 : iP - 1;
        }
    }

    public final int o(Object obj) {
        int i = this.length;
        while (true) {
            i--;
            if (i < 0) {
                return -1;
            }
            if (this.presenceArray[i] >= 0) {
                V[] vArr = this.valuesArray;
                Intrinsics.checkNotNull(vArr);
                if (Intrinsics.areEqual(vArr[i], obj)) {
                    return i;
                }
            }
        }
    }

    public final int p(Object obj) {
        return ((obj != null ? obj.hashCode() : 0) * (-1640531527)) >>> this.hashShift;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        i();
        int iF = f(obj);
        Object[] objArrG = g();
        if (iF >= 0) {
            objArrG[iF] = obj2;
            return null;
        }
        int i = (-iF) - 1;
        Object obj3 = objArrG[i];
        objArrG[i] = obj2;
        return obj3;
    }

    @Override // java.util.Map
    public final void putAll(Map from) {
        Intrinsics.checkNotNullParameter(from, "from");
        i();
        Set<Map.Entry<K, V>> setEntrySet = from.entrySet();
        if (setEntrySet.isEmpty()) {
            return;
        }
        m(setEntrySet.size());
        for (Map.Entry<K, V> entry : setEntrySet) {
            int iF = f(entry.getKey());
            Object[] objArrG = g();
            if (iF >= 0) {
                objArrG[iF] = entry.getValue();
            } else {
                int i = (-iF) - 1;
                if (!Intrinsics.areEqual(entry.getValue(), objArrG[i])) {
                    objArrG[i] = entry.getValue();
                }
            }
        }
    }

    public final boolean q() {
        return this.isReadOnly;
    }

    public final void r(int i) {
        int[] iArr;
        this.modCount++;
        int i2 = 0;
        if (this.length > this.size) {
            j(false);
        }
        this.hashArray = new int[i];
        this.hashShift = Integer.numberOfLeadingZeros(i) + 1;
        while (i2 < this.length) {
            int i3 = i2 + 1;
            int iP = p(this.keysArray[i2]);
            int i4 = this.maxProbeDistance;
            while (true) {
                iArr = this.hashArray;
                if (iArr[iP] == 0) {
                    break;
                }
                i4--;
                if (i4 < 0) {
                    throw new IllegalStateException("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
                }
                iP = iP == 0 ? iArr.length - 1 : iP - 1;
            }
            iArr[iP] = i3;
            this.presenceArray[i2] = iP;
            i2 = i3;
        }
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        i();
        int iN = n(obj);
        if (iN < 0) {
            return null;
        }
        V[] vArr = this.valuesArray;
        Intrinsics.checkNotNull(vArr);
        V v = vArr[iN];
        t(iN);
        return v;
    }

    public final boolean s(Map.Entry entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        i();
        int iN = n(entry.getKey());
        if (iN < 0) {
            return false;
        }
        V[] vArr = this.valuesArray;
        Intrinsics.checkNotNull(vArr);
        if (!Intrinsics.areEqual(vArr[iN], entry.getValue())) {
            return false;
        }
        t(iN);
        return true;
    }

    @Override // java.util.Map
    public final int size() {
        return this.size;
    }

    public final void t(int i) {
        K[] kArr = this.keysArray;
        Intrinsics.checkNotNullParameter(kArr, "<this>");
        kArr[i] = null;
        V[] vArr = this.valuesArray;
        if (vArr != null) {
            Intrinsics.checkNotNullParameter(vArr, "<this>");
            vArr[i] = null;
        }
        int length = this.presenceArray[i];
        int i2 = this.maxProbeDistance * 2;
        int length2 = this.hashArray.length / 2;
        if (i2 > length2) {
            i2 = length2;
        }
        int i3 = i2;
        int i4 = 0;
        int i5 = length;
        do {
            length = length == 0 ? this.hashArray.length - 1 : length - 1;
            i4++;
            if (i4 > this.maxProbeDistance) {
                this.hashArray[i5] = 0;
            } else {
                int[] iArr = this.hashArray;
                int i6 = iArr[length];
                if (i6 == 0) {
                    iArr[i5] = 0;
                } else {
                    if (i6 < 0) {
                        iArr[i5] = -1;
                    } else {
                        int i7 = i6 - 1;
                        int iP = p(this.keysArray[i7]) - length;
                        int[] iArr2 = this.hashArray;
                        if ((iP & (iArr2.length - 1)) >= i4) {
                            iArr2[i5] = i6;
                            this.presenceArray[i7] = i5;
                        }
                        i3--;
                    }
                    i5 = length;
                    i4 = 0;
                    i3--;
                }
            }
            this.presenceArray[i] = -1;
            this.size--;
            this.modCount++;
        } while (i3 >= 0);
        this.hashArray[i5] = -1;
        this.presenceArray[i] = -1;
        this.size--;
        this.modCount++;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder((this.size * 3) + 2);
        sb.append("{");
        Intrinsics.checkNotNullParameter(this, "map");
        Of of = new Of(this, 0);
        int i = 0;
        while (of.hasNext()) {
            if (i > 0) {
                sb.append(", ");
            }
            Intrinsics.checkNotNullParameter(sb, "sb");
            int i2 = of.b;
            MapBuilder mapBuilder = (MapBuilder) of.e;
            if (i2 >= mapBuilder.length) {
                throw new NoSuchElementException();
            }
            of.b = i2 + 1;
            of.c = i2;
            K k = mapBuilder.keysArray[i2];
            if (k == mapBuilder) {
                sb.append("(this Map)");
            } else {
                sb.append(k);
            }
            sb.append('=');
            V[] vArr = mapBuilder.valuesArray;
            Intrinsics.checkNotNull(vArr);
            V v = vArr[of.c];
            if (v == mapBuilder) {
                sb.append("(this Map)");
            } else {
                sb.append(v);
            }
            of.e();
            i++;
        }
        sb.append("}");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // java.util.Map
    public final Collection values() {
        Tf tf = this.valuesView;
        if (tf != null) {
            return tf;
        }
        Tf tf2 = new Tf(this);
        this.valuesView = tf2;
        return tf2;
    }
}
