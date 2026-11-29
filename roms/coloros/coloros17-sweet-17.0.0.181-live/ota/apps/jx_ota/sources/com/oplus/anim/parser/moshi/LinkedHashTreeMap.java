package com.oplus.anim.parser.moshi;

import a0.i;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
final class LinkedHashTreeMap<K, V> extends AbstractMap<K, V> implements Serializable {
    static final /* synthetic */ boolean $assertionsDisabled = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.constraintlayout.motion.widget.d f7327a = new androidx.constraintlayout.motion.widget.d(4);
    Comparator<? super K> comparator;
    private e entrySet;
    final g header;
    private f keySet;
    int modCount;
    int size;
    g[] table;
    int threshold;

    public LinkedHashTreeMap() {
        this(null);
    }

    public static <K, V> g[] doubleCapacity(g[] gVarArr) {
        g gVar;
        g gVar2;
        g gVar3;
        int length = gVarArr.length;
        g[] gVarArr2 = new g[length * 2];
        c cVar = new c();
        c cVar2 = new c();
        for (int i9 = 0; i9 < length; i9++) {
            g gVar4 = gVarArr[i9];
            if (gVar4 != null) {
                g gVar5 = null;
                g gVar6 = null;
                for (g gVar7 = gVar4; gVar7 != null; gVar7 = gVar7.f7348b) {
                    gVar7.f7347a = gVar6;
                    gVar6 = gVar7;
                }
                int i10 = 0;
                int i11 = 0;
                while (true) {
                    if (gVar6 != null) {
                        g gVar8 = gVar6.f7347a;
                        gVar6.f7347a = null;
                        g gVar9 = gVar6.c;
                        while (true) {
                            g gVar10 = gVar9;
                            gVar = gVar8;
                            gVar8 = gVar10;
                            if (gVar8 == null) {
                                break;
                            }
                            gVar8.f7347a = gVar;
                            gVar9 = gVar8.f7348b;
                        }
                    } else {
                        gVar = gVar6;
                        gVar6 = null;
                    }
                    if (gVar6 == null) {
                        break;
                    }
                    if ((gVar6.f7351g & length) == 0) {
                        i10++;
                    } else {
                        i11++;
                    }
                    gVar6 = gVar;
                }
                cVar.f7341b = ((Integer.highestOneBit(i10) * 2) - 1) - i10;
                cVar.d = 0;
                cVar.c = 0;
                cVar.f7340a = null;
                cVar2.f7341b = ((Integer.highestOneBit(i11) * 2) - 1) - i11;
                cVar2.d = 0;
                cVar2.c = 0;
                cVar2.f7340a = null;
                g gVar11 = null;
                while (gVar4 != null) {
                    gVar4.f7347a = gVar11;
                    gVar11 = gVar4;
                    gVar4 = gVar4.f7348b;
                }
                while (true) {
                    if (gVar11 != null) {
                        g gVar12 = gVar11.f7347a;
                        gVar11.f7347a = null;
                        g gVar13 = gVar11.c;
                        while (true) {
                            g gVar14 = gVar13;
                            gVar2 = gVar12;
                            gVar12 = gVar14;
                            if (gVar12 == null) {
                                break;
                            }
                            gVar12.f7347a = gVar2;
                            gVar13 = gVar12.f7348b;
                        }
                    } else {
                        gVar2 = gVar11;
                        gVar11 = null;
                    }
                    if (gVar11 == null) {
                        break;
                    }
                    if ((gVar11.f7351g & length) == 0) {
                        cVar.a(gVar11);
                    } else {
                        cVar2.a(gVar11);
                    }
                    gVar11 = gVar2;
                }
                if (i10 > 0) {
                    gVar3 = cVar.f7340a;
                    if (gVar3.f7347a != null) {
                        throw new IllegalStateException();
                    }
                } else {
                    gVar3 = null;
                }
                gVarArr2[i9] = gVar3;
                int i12 = i9 + length;
                if (i11 > 0) {
                    gVar5 = cVar2.f7340a;
                    if (gVar5.f7347a != null) {
                        throw new IllegalStateException();
                    }
                }
                gVarArr2[i12] = gVar5;
            }
        }
        return gVarArr2;
    }

    private Object writeReplace() throws ObjectStreamException {
        return new LinkedHashMap(this);
    }

    public final void a(g gVar, boolean z10) {
        while (gVar != null) {
            g gVar2 = gVar.f7348b;
            g gVar3 = gVar.c;
            int i9 = gVar2 != null ? gVar2.f7353i : 0;
            int i10 = gVar3 != null ? gVar3.f7353i : 0;
            int i11 = i9 - i10;
            if (i11 == -2) {
                g gVar4 = gVar3.f7348b;
                g gVar5 = gVar3.c;
                int i12 = (gVar4 != null ? gVar4.f7353i : 0) - (gVar5 != null ? gVar5.f7353i : 0);
                if (i12 == -1 || (i12 == 0 && !z10)) {
                    c(gVar);
                } else {
                    d(gVar3);
                    c(gVar);
                }
                if (z10) {
                    return;
                }
            } else if (i11 == 2) {
                g gVar6 = gVar2.f7348b;
                g gVar7 = gVar2.c;
                int i13 = (gVar6 != null ? gVar6.f7353i : 0) - (gVar7 != null ? gVar7.f7353i : 0);
                if (i13 == 1 || (i13 == 0 && !z10)) {
                    d(gVar);
                } else {
                    c(gVar2);
                    d(gVar);
                }
                if (z10) {
                    return;
                }
            } else if (i11 == 0) {
                gVar.f7353i = i9 + 1;
                if (z10) {
                    return;
                }
            } else {
                gVar.f7353i = Math.max(i9, i10) + 1;
                if (!z10) {
                    return;
                }
            }
            gVar = gVar.f7347a;
        }
    }

    public final void b(g gVar, g gVar2) {
        g gVar3 = gVar.f7347a;
        gVar.f7347a = null;
        if (gVar2 != null) {
            gVar2.f7347a = gVar3;
        }
        if (gVar3 == null) {
            g[] gVarArr = this.table;
            gVarArr[gVar.f7351g & (gVarArr.length - 1)] = gVar2;
        } else if (gVar3.f7348b == gVar) {
            gVar3.f7348b = gVar2;
        } else {
            gVar3.c = gVar2;
        }
    }

    public final void c(g gVar) {
        g gVar2 = gVar.f7348b;
        g gVar3 = gVar.c;
        g gVar4 = gVar3.f7348b;
        g gVar5 = gVar3.c;
        gVar.c = gVar4;
        if (gVar4 != null) {
            gVar4.f7347a = gVar;
        }
        b(gVar, gVar3);
        gVar3.f7348b = gVar;
        gVar.f7347a = gVar3;
        int iMax = Math.max(gVar2 != null ? gVar2.f7353i : 0, gVar4 != null ? gVar4.f7353i : 0) + 1;
        gVar.f7353i = iMax;
        gVar3.f7353i = Math.max(iMax, gVar5 != null ? gVar5.f7353i : 0) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        Arrays.fill(this.table, (Object) null);
        this.size = 0;
        this.modCount++;
        g gVar = this.header;
        g gVar2 = gVar.d;
        while (gVar2 != gVar) {
            g gVar3 = gVar2.d;
            gVar2.f7349e = null;
            gVar2.d = null;
            gVar2 = gVar3;
        }
        gVar.f7349e = gVar;
        gVar.d = gVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return findByObject(obj) != null;
    }

    public final void d(g gVar) {
        g gVar2 = gVar.f7348b;
        g gVar3 = gVar.c;
        g gVar4 = gVar2.f7348b;
        g gVar5 = gVar2.c;
        gVar.f7348b = gVar5;
        if (gVar5 != null) {
            gVar5.f7347a = gVar;
        }
        b(gVar, gVar2);
        gVar2.c = gVar;
        gVar.f7347a = gVar2;
        int iMax = Math.max(gVar3 != null ? gVar3.f7353i : 0, gVar5 != null ? gVar5.f7353i : 0) + 1;
        gVar.f7353i = iMax;
        gVar2.f7353i = Math.max(iMax, gVar4 != null ? gVar4.f7353i : 0) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        e eVar = this.entrySet;
        if (eVar != null) {
            return eVar;
        }
        e eVar2 = new e(this);
        this.entrySet = eVar2;
        return eVar2;
    }

    public g find(K k3, boolean z10) {
        int iCompareTo;
        g gVar;
        Comparator<? super K> comparator = this.comparator;
        g[] gVarArr = this.table;
        int iHashCode = k3.hashCode();
        int i9 = iHashCode ^ ((iHashCode >>> 20) ^ (iHashCode >>> 12));
        int i10 = ((i9 >>> 7) ^ i9) ^ (i9 >>> 4);
        int length = (gVarArr.length - 1) & i10;
        g gVar2 = gVarArr[length];
        androidx.constraintlayout.motion.widget.d dVar = f7327a;
        if (gVar2 != null) {
            Comparable comparable = comparator == dVar ? (Comparable) k3 : null;
            while (true) {
                i iVar = (Object) gVar2.f7350f;
                iCompareTo = comparable != null ? comparable.compareTo(iVar) : comparator.compare(k3, iVar);
                if (iCompareTo == 0) {
                    return gVar2;
                }
                g gVar3 = iCompareTo < 0 ? gVar2.f7348b : gVar2.c;
                if (gVar3 == null) {
                    break;
                }
                gVar2 = gVar3;
            }
        } else {
            iCompareTo = 0;
        }
        g gVar4 = gVar2;
        int i11 = iCompareTo;
        if (!z10) {
            return null;
        }
        g gVar5 = this.header;
        if (gVar4 != null) {
            gVar = new g(gVar4, k3, i10, gVar5, gVar5.f7349e);
            if (i11 < 0) {
                gVar4.f7348b = gVar;
            } else {
                gVar4.c = gVar;
            }
            a(gVar4, true);
        } else {
            if (comparator == dVar && !(k3 instanceof Comparable)) {
                throw new ClassCastException(k3.getClass().getName().concat(" is not Comparable"));
            }
            gVar = new g(gVar4, k3, i10, gVar5, gVar5.f7349e);
            gVarArr[length] = gVar;
        }
        int i12 = this.size;
        this.size = i12 + 1;
        if (i12 > this.threshold) {
            g[] gVarArrDoubleCapacity = doubleCapacity(this.table);
            this.table = gVarArrDoubleCapacity;
            this.threshold = (gVarArrDoubleCapacity.length / 4) + (gVarArrDoubleCapacity.length / 2);
        }
        this.modCount++;
        return gVar;
    }

    public g findByEntry(Map.Entry<?, ?> entry) {
        g gVarFindByObject = findByObject(entry.getKey());
        if (gVarFindByObject != null) {
            Object obj = gVarFindByObject.f7352h;
            Object value = entry.getValue();
            if (obj == value) {
                return gVarFindByObject;
            }
            if (obj != null && obj.equals(value)) {
                return gVarFindByObject;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public g findByObject(Object obj) {
        if (obj == 0) {
            return null;
        }
        try {
            return find(obj, false);
        } catch (ClassCastException unused) {
            return null;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        g gVarFindByObject = findByObject(obj);
        if (gVarFindByObject != null) {
            return (V) gVarFindByObject.f7352h;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        f fVar = this.keySet;
        if (fVar != null) {
            return fVar;
        }
        f fVar2 = new f(this);
        this.keySet = fVar2;
        return fVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k3, V v5) {
        if (k3 == null) {
            throw new NullPointerException("key == null");
        }
        g gVarFind = find(k3, true);
        V v7 = (V) gVarFind.f7352h;
        gVarFind.f7352h = v5;
        return v7;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        g gVarRemoveInternalByKey = removeInternalByKey(obj);
        if (gVarRemoveInternalByKey != null) {
            return (V) gVarRemoveInternalByKey.f7352h;
        }
        return null;
    }

    public void removeInternal(g gVar, boolean z10) {
        g gVar2;
        g gVar3;
        int i9;
        if (z10) {
            g gVar4 = gVar.f7349e;
            gVar4.d = gVar.d;
            gVar.d.f7349e = gVar4;
            gVar.f7349e = null;
            gVar.d = null;
        }
        g gVar5 = gVar.f7348b;
        g gVar6 = gVar.c;
        g gVar7 = gVar.f7347a;
        int i10 = 0;
        if (gVar5 == null || gVar6 == null) {
            if (gVar5 != null) {
                b(gVar, gVar5);
                gVar.f7348b = null;
            } else if (gVar6 != null) {
                b(gVar, gVar6);
                gVar.c = null;
            } else {
                b(gVar, null);
            }
            a(gVar7, false);
            this.size--;
            this.modCount++;
            return;
        }
        if (gVar5.f7353i > gVar6.f7353i) {
            g gVar8 = gVar5.c;
            while (true) {
                g gVar9 = gVar8;
                gVar3 = gVar5;
                gVar5 = gVar9;
                if (gVar5 == null) {
                    break;
                } else {
                    gVar8 = gVar5.c;
                }
            }
        } else {
            g gVar10 = gVar6.f7348b;
            while (true) {
                gVar2 = gVar6;
                gVar6 = gVar10;
                if (gVar6 == null) {
                    break;
                } else {
                    gVar10 = gVar6.f7348b;
                }
            }
            gVar3 = gVar2;
        }
        removeInternal(gVar3, false);
        g gVar11 = gVar.f7348b;
        if (gVar11 != null) {
            i9 = gVar11.f7353i;
            gVar3.f7348b = gVar11;
            gVar11.f7347a = gVar3;
            gVar.f7348b = null;
        } else {
            i9 = 0;
        }
        g gVar12 = gVar.c;
        if (gVar12 != null) {
            i10 = gVar12.f7353i;
            gVar3.c = gVar12;
            gVar12.f7347a = gVar3;
            gVar.c = null;
        }
        gVar3.f7353i = Math.max(i9, i10) + 1;
        b(gVar, gVar3);
    }

    public g removeInternalByKey(Object obj) {
        g gVarFindByObject = findByObject(obj);
        if (gVarFindByObject != null) {
            removeInternal(gVarFindByObject, true);
        }
        return gVarFindByObject;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.size;
    }

    public LinkedHashTreeMap(Comparator<? super K> comparator) {
        this.size = 0;
        this.modCount = 0;
        this.comparator = comparator == null ? f7327a : comparator;
        this.header = new g();
        this.table = new g[16];
        this.threshold = 12;
    }
}
