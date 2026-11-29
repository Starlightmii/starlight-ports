package com.google.gson.internal;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class LinkedTreeMap<K, V> extends AbstractMap<K, V> implements Serializable {
    static final /* synthetic */ boolean $assertionsDisabled = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.constraintlayout.motion.widget.d f6967a = new androidx.constraintlayout.motion.widget.d(3);
    private final boolean allowNullValues;
    private final Comparator<? super K> comparator;
    private f entrySet;
    final h header;
    private g keySet;
    int modCount;
    h root;
    int size;

    public LinkedTreeMap() {
        this(f6967a, true);
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("Deserialization is unsupported");
    }

    private Object writeReplace() throws ObjectStreamException {
        return new LinkedHashMap(this);
    }

    public final void a(h hVar, boolean z10) {
        while (hVar != null) {
            h hVar2 = hVar.f7073b;
            h hVar3 = hVar.c;
            int i9 = hVar2 != null ? hVar2.f7078i : 0;
            int i10 = hVar3 != null ? hVar3.f7078i : 0;
            int i11 = i9 - i10;
            if (i11 == -2) {
                h hVar4 = hVar3.f7073b;
                h hVar5 = hVar3.c;
                int i12 = (hVar4 != null ? hVar4.f7078i : 0) - (hVar5 != null ? hVar5.f7078i : 0);
                if (i12 == -1 || (i12 == 0 && !z10)) {
                    c(hVar);
                } else {
                    d(hVar3);
                    c(hVar);
                }
                if (z10) {
                    return;
                }
            } else if (i11 == 2) {
                h hVar6 = hVar2.f7073b;
                h hVar7 = hVar2.c;
                int i13 = (hVar6 != null ? hVar6.f7078i : 0) - (hVar7 != null ? hVar7.f7078i : 0);
                if (i13 == 1 || (i13 == 0 && !z10)) {
                    d(hVar);
                } else {
                    c(hVar2);
                    d(hVar);
                }
                if (z10) {
                    return;
                }
            } else if (i11 == 0) {
                hVar.f7078i = i9 + 1;
                if (z10) {
                    return;
                }
            } else {
                hVar.f7078i = Math.max(i9, i10) + 1;
                if (!z10) {
                    return;
                }
            }
            hVar = hVar.f7072a;
        }
    }

    public final void b(h hVar, h hVar2) {
        h hVar3 = hVar.f7072a;
        hVar.f7072a = null;
        if (hVar2 != null) {
            hVar2.f7072a = hVar3;
        }
        if (hVar3 == null) {
            this.root = hVar2;
        } else if (hVar3.f7073b == hVar) {
            hVar3.f7073b = hVar2;
        } else {
            hVar3.c = hVar2;
        }
    }

    public final void c(h hVar) {
        h hVar2 = hVar.f7073b;
        h hVar3 = hVar.c;
        h hVar4 = hVar3.f7073b;
        h hVar5 = hVar3.c;
        hVar.c = hVar4;
        if (hVar4 != null) {
            hVar4.f7072a = hVar;
        }
        b(hVar, hVar3);
        hVar3.f7073b = hVar;
        hVar.f7072a = hVar3;
        int iMax = Math.max(hVar2 != null ? hVar2.f7078i : 0, hVar4 != null ? hVar4.f7078i : 0) + 1;
        hVar.f7078i = iMax;
        hVar3.f7078i = Math.max(iMax, hVar5 != null ? hVar5.f7078i : 0) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.root = null;
        this.size = 0;
        this.modCount++;
        h hVar = this.header;
        hVar.f7074e = hVar;
        hVar.d = hVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return findByObject(obj) != null;
    }

    public final void d(h hVar) {
        h hVar2 = hVar.f7073b;
        h hVar3 = hVar.c;
        h hVar4 = hVar2.f7073b;
        h hVar5 = hVar2.c;
        hVar.f7073b = hVar5;
        if (hVar5 != null) {
            hVar5.f7072a = hVar;
        }
        b(hVar, hVar2);
        hVar2.c = hVar;
        hVar.f7072a = hVar2;
        int iMax = Math.max(hVar3 != null ? hVar3.f7078i : 0, hVar5 != null ? hVar5.f7078i : 0) + 1;
        hVar.f7078i = iMax;
        hVar2.f7078i = Math.max(iMax, hVar4 != null ? hVar4.f7078i : 0) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        f fVar = this.entrySet;
        if (fVar != null) {
            return fVar;
        }
        f fVar2 = new f(this);
        this.entrySet = fVar2;
        return fVar2;
    }

    public h find(K k3, boolean z10) {
        int iCompareTo;
        h hVar;
        Comparator<? super K> comparator = this.comparator;
        h hVar2 = this.root;
        androidx.constraintlayout.motion.widget.d dVar = f6967a;
        if (hVar2 != null) {
            Comparable comparable = comparator == dVar ? (Comparable) k3 : null;
            while (true) {
                a0.i iVar = (Object) hVar2.f7075f;
                iCompareTo = comparable != null ? comparable.compareTo(iVar) : comparator.compare(k3, iVar);
                if (iCompareTo == 0) {
                    return hVar2;
                }
                h hVar3 = iCompareTo < 0 ? hVar2.f7073b : hVar2.c;
                if (hVar3 == null) {
                    break;
                }
                hVar2 = hVar3;
            }
        } else {
            iCompareTo = 0;
        }
        if (!z10) {
            return null;
        }
        h hVar4 = this.header;
        if (hVar2 != null) {
            hVar = new h(this.allowNullValues, hVar2, k3, hVar4, hVar4.f7074e);
            if (iCompareTo < 0) {
                hVar2.f7073b = hVar;
            } else {
                hVar2.c = hVar;
            }
            a(hVar2, true);
        } else {
            if (comparator == dVar && !(k3 instanceof Comparable)) {
                throw new ClassCastException(k3.getClass().getName().concat(" is not Comparable"));
            }
            hVar = new h(this.allowNullValues, hVar2, k3, hVar4, hVar4.f7074e);
            this.root = hVar;
        }
        this.size++;
        this.modCount++;
        return hVar;
    }

    public h findByEntry(Map.Entry<?, ?> entry) {
        h hVarFindByObject = findByObject(entry.getKey());
        if (hVarFindByObject == null || !Objects.equals(hVarFindByObject.f7077h, entry.getValue())) {
            return null;
        }
        return hVarFindByObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public h findByObject(Object obj) {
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
        h hVarFindByObject = findByObject(obj);
        if (hVarFindByObject != null) {
            return (V) hVarFindByObject.f7077h;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        g gVar = this.keySet;
        if (gVar != null) {
            return gVar;
        }
        g gVar2 = new g(this);
        this.keySet = gVar2;
        return gVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k3, V v5) {
        if (k3 == null) {
            throw new NullPointerException("key == null");
        }
        if (v5 == null && !this.allowNullValues) {
            throw new NullPointerException("value == null");
        }
        h hVarFind = find(k3, true);
        V v7 = (V) hVarFind.f7077h;
        hVarFind.f7077h = v5;
        return v7;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        h hVarRemoveInternalByKey = removeInternalByKey(obj);
        if (hVarRemoveInternalByKey != null) {
            return (V) hVarRemoveInternalByKey.f7077h;
        }
        return null;
    }

    public void removeInternal(h hVar, boolean z10) {
        h hVar2;
        h hVar3;
        int i9;
        if (z10) {
            h hVar4 = hVar.f7074e;
            hVar4.d = hVar.d;
            hVar.d.f7074e = hVar4;
        }
        h hVar5 = hVar.f7073b;
        h hVar6 = hVar.c;
        h hVar7 = hVar.f7072a;
        int i10 = 0;
        if (hVar5 == null || hVar6 == null) {
            if (hVar5 != null) {
                b(hVar, hVar5);
                hVar.f7073b = null;
            } else if (hVar6 != null) {
                b(hVar, hVar6);
                hVar.c = null;
            } else {
                b(hVar, null);
            }
            a(hVar7, false);
            this.size--;
            this.modCount++;
            return;
        }
        if (hVar5.f7078i > hVar6.f7078i) {
            h hVar8 = hVar5.c;
            while (true) {
                h hVar9 = hVar8;
                hVar3 = hVar5;
                hVar5 = hVar9;
                if (hVar5 == null) {
                    break;
                } else {
                    hVar8 = hVar5.c;
                }
            }
        } else {
            h hVar10 = hVar6.f7073b;
            while (true) {
                hVar2 = hVar6;
                hVar6 = hVar10;
                if (hVar6 == null) {
                    break;
                } else {
                    hVar10 = hVar6.f7073b;
                }
            }
            hVar3 = hVar2;
        }
        removeInternal(hVar3, false);
        h hVar11 = hVar.f7073b;
        if (hVar11 != null) {
            i9 = hVar11.f7078i;
            hVar3.f7073b = hVar11;
            hVar11.f7072a = hVar3;
            hVar.f7073b = null;
        } else {
            i9 = 0;
        }
        h hVar12 = hVar.c;
        if (hVar12 != null) {
            i10 = hVar12.f7078i;
            hVar3.c = hVar12;
            hVar12.f7072a = hVar3;
            hVar.c = null;
        }
        hVar3.f7078i = Math.max(i9, i10) + 1;
        b(hVar, hVar3);
    }

    public h removeInternalByKey(Object obj) {
        h hVarFindByObject = findByObject(obj);
        if (hVarFindByObject != null) {
            removeInternal(hVarFindByObject, true);
        }
        return hVarFindByObject;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.size;
    }

    public LinkedTreeMap(boolean z10) {
        this(f6967a, z10);
    }

    public LinkedTreeMap(Comparator<? super K> comparator, boolean z10) {
        this.size = 0;
        this.modCount = 0;
        this.comparator = comparator == null ? f6967a : comparator;
        this.allowNullValues = z10;
        this.header = new h(z10);
    }
}
