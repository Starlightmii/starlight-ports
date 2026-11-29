package com.google.gson.internal;

import android.R;
import com.oplus.systemui.plugins.r8.C0736ze;
import com.oplus.systemui.plugins.r8.N0;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class LinkedTreeMap<K, V> extends AbstractMap<K, V> implements Serializable {
    public static final N0 b = new N0(3);
    private final boolean allowNullValues;
    private final Comparator<? super K> comparator;
    private b entrySet;
    final C0736ze header;
    private c keySet;
    int modCount;
    C0736ze root;
    int size;

    public LinkedTreeMap() {
        this(true);
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("Deserialization is unsupported");
    }

    private Object writeReplace() throws ObjectStreamException {
        return new LinkedHashMap(this);
    }

    public final C0736ze a(Object obj, boolean z) {
        int iCompareTo;
        C0736ze c0736ze;
        Comparator<? super K> comparator = this.comparator;
        C0736ze c0736ze2 = this.root;
        N0 n0 = b;
        if (c0736ze2 != null) {
            Comparable comparable = comparator == n0 ? (Comparable) obj : null;
            while (true) {
                R.bool boolVar = (Object) c0736ze2.g;
                iCompareTo = comparable != null ? comparable.compareTo(boolVar) : comparator.compare(obj, boolVar);
                if (iCompareTo == 0) {
                    return c0736ze2;
                }
                C0736ze c0736ze3 = iCompareTo < 0 ? c0736ze2.c : c0736ze2.d;
                if (c0736ze3 == null) {
                    break;
                }
                c0736ze2 = c0736ze3;
            }
        } else {
            iCompareTo = 0;
        }
        C0736ze c0736ze4 = c0736ze2;
        if (!z) {
            return null;
        }
        C0736ze c0736ze5 = this.header;
        if (c0736ze4 != null) {
            c0736ze = new C0736ze(this.allowNullValues, c0736ze4, obj, c0736ze5, c0736ze5.f);
            if (iCompareTo < 0) {
                c0736ze4.c = c0736ze;
            } else {
                c0736ze4.d = c0736ze;
            }
            b(c0736ze4, true);
        } else {
            if (comparator == n0 && !(obj instanceof Comparable)) {
                throw new ClassCastException(obj.getClass().getName().concat(" is not Comparable"));
            }
            c0736ze = new C0736ze(this.allowNullValues, c0736ze4, obj, c0736ze5, c0736ze5.f);
            this.root = c0736ze;
        }
        this.size++;
        this.modCount++;
        return c0736ze;
    }

    public final void b(C0736ze c0736ze, boolean z) {
        while (c0736ze != null) {
            C0736ze c0736ze2 = c0736ze.c;
            C0736ze c0736ze3 = c0736ze.d;
            int i = c0736ze2 != null ? c0736ze2.j : 0;
            int i2 = c0736ze3 != null ? c0736ze3.j : 0;
            int i3 = i - i2;
            if (i3 == -2) {
                C0736ze c0736ze4 = c0736ze3.c;
                C0736ze c0736ze5 = c0736ze3.d;
                int i4 = (c0736ze4 != null ? c0736ze4.j : 0) - (c0736ze5 != null ? c0736ze5.j : 0);
                if (i4 == -1 || (i4 == 0 && !z)) {
                    e(c0736ze);
                } else {
                    f(c0736ze3);
                    e(c0736ze);
                }
                if (z) {
                    return;
                }
            } else if (i3 == 2) {
                C0736ze c0736ze6 = c0736ze2.c;
                C0736ze c0736ze7 = c0736ze2.d;
                int i5 = (c0736ze6 != null ? c0736ze6.j : 0) - (c0736ze7 != null ? c0736ze7.j : 0);
                if (i5 == 1 || (i5 == 0 && !z)) {
                    f(c0736ze);
                } else {
                    e(c0736ze2);
                    f(c0736ze);
                }
                if (z) {
                    return;
                }
            } else if (i3 == 0) {
                c0736ze.j = i + 1;
                if (z) {
                    return;
                }
            } else {
                c0736ze.j = Math.max(i, i2) + 1;
                if (!z) {
                    return;
                }
            }
            c0736ze = c0736ze.b;
        }
    }

    public final void c(C0736ze c0736ze, boolean z) {
        C0736ze c0736ze2;
        C0736ze c0736ze3;
        int i;
        if (z) {
            C0736ze c0736ze4 = c0736ze.f;
            c0736ze4.e = c0736ze.e;
            c0736ze.e.f = c0736ze4;
        }
        C0736ze c0736ze5 = c0736ze.c;
        C0736ze c0736ze6 = c0736ze.d;
        C0736ze c0736ze7 = c0736ze.b;
        int i2 = 0;
        if (c0736ze5 == null || c0736ze6 == null) {
            if (c0736ze5 != null) {
                d(c0736ze, c0736ze5);
                c0736ze.c = null;
            } else if (c0736ze6 != null) {
                d(c0736ze, c0736ze6);
                c0736ze.d = null;
            } else {
                d(c0736ze, null);
            }
            b(c0736ze7, false);
            this.size--;
            this.modCount++;
            return;
        }
        if (c0736ze5.j > c0736ze6.j) {
            C0736ze c0736ze8 = c0736ze5.d;
            while (true) {
                C0736ze c0736ze9 = c0736ze8;
                c0736ze3 = c0736ze5;
                c0736ze5 = c0736ze9;
                if (c0736ze5 == null) {
                    break;
                } else {
                    c0736ze8 = c0736ze5.d;
                }
            }
        } else {
            C0736ze c0736ze10 = c0736ze6.c;
            while (true) {
                c0736ze2 = c0736ze6;
                c0736ze6 = c0736ze10;
                if (c0736ze6 == null) {
                    break;
                } else {
                    c0736ze10 = c0736ze6.c;
                }
            }
            c0736ze3 = c0736ze2;
        }
        c(c0736ze3, false);
        C0736ze c0736ze11 = c0736ze.c;
        if (c0736ze11 != null) {
            i = c0736ze11.j;
            c0736ze3.c = c0736ze11;
            c0736ze11.b = c0736ze3;
            c0736ze.c = null;
        } else {
            i = 0;
        }
        C0736ze c0736ze12 = c0736ze.d;
        if (c0736ze12 != null) {
            i2 = c0736ze12.j;
            c0736ze3.d = c0736ze12;
            c0736ze12.b = c0736ze3;
            c0736ze.d = null;
        }
        c0736ze3.j = Math.max(i, i2) + 1;
        d(c0736ze, c0736ze3);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.root = null;
        this.size = 0;
        this.modCount++;
        C0736ze c0736ze = this.header;
        c0736ze.f = c0736ze;
        c0736ze.e = c0736ze;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        C0736ze c0736zeA = null;
        if (obj != null) {
            try {
                c0736zeA = a(obj, false);
            } catch (ClassCastException unused) {
            }
        }
        return c0736zeA != null;
    }

    public final void d(C0736ze c0736ze, C0736ze c0736ze2) {
        C0736ze c0736ze3 = c0736ze.b;
        c0736ze.b = null;
        if (c0736ze2 != null) {
            c0736ze2.b = c0736ze3;
        }
        if (c0736ze3 == null) {
            this.root = c0736ze2;
        } else if (c0736ze3.c == c0736ze) {
            c0736ze3.c = c0736ze2;
        } else {
            c0736ze3.d = c0736ze2;
        }
    }

    public final void e(C0736ze c0736ze) {
        C0736ze c0736ze2 = c0736ze.c;
        C0736ze c0736ze3 = c0736ze.d;
        C0736ze c0736ze4 = c0736ze3.c;
        C0736ze c0736ze5 = c0736ze3.d;
        c0736ze.d = c0736ze4;
        if (c0736ze4 != null) {
            c0736ze4.b = c0736ze;
        }
        d(c0736ze, c0736ze3);
        c0736ze3.c = c0736ze;
        c0736ze.b = c0736ze3;
        int iMax = Math.max(c0736ze2 != null ? c0736ze2.j : 0, c0736ze4 != null ? c0736ze4.j : 0) + 1;
        c0736ze.j = iMax;
        c0736ze3.j = Math.max(iMax, c0736ze5 != null ? c0736ze5.j : 0) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        b bVar = this.entrySet;
        if (bVar != null) {
            return bVar;
        }
        b bVar2 = new b(this);
        this.entrySet = bVar2;
        return bVar2;
    }

    public final void f(C0736ze c0736ze) {
        C0736ze c0736ze2 = c0736ze.c;
        C0736ze c0736ze3 = c0736ze.d;
        C0736ze c0736ze4 = c0736ze2.c;
        C0736ze c0736ze5 = c0736ze2.d;
        c0736ze.c = c0736ze5;
        if (c0736ze5 != null) {
            c0736ze5.b = c0736ze;
        }
        d(c0736ze, c0736ze2);
        c0736ze2.d = c0736ze;
        c0736ze.b = c0736ze2;
        int iMax = Math.max(c0736ze3 != null ? c0736ze3.j : 0, c0736ze5 != null ? c0736ze5.j : 0) + 1;
        c0736ze.j = iMax;
        c0736ze2.j = Math.max(iMax, c0736ze4 != null ? c0736ze4.j : 0) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        C0736ze c0736zeA;
        if (obj != null) {
            try {
                c0736zeA = a(obj, false);
            } catch (ClassCastException unused) {
                c0736zeA = null;
            }
        } else {
            c0736zeA = null;
        }
        if (c0736zeA != null) {
            return c0736zeA.i;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        c cVar = this.keySet;
        if (cVar != null) {
            return cVar;
        }
        c cVar2 = new c(this);
        this.keySet = cVar2;
        return cVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("key == null");
        }
        if (obj2 == null && !this.allowNullValues) {
            throw new NullPointerException("value == null");
        }
        C0736ze c0736zeA = a(obj, true);
        Object obj3 = c0736zeA.i;
        c0736zeA.i = obj2;
        return obj3;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        C0736ze c0736zeA;
        if (obj != null) {
            try {
                c0736zeA = a(obj, false);
            } catch (ClassCastException unused) {
                c0736zeA = null;
            }
        } else {
            c0736zeA = null;
        }
        if (c0736zeA != null) {
            c(c0736zeA, true);
        }
        if (c0736zeA != null) {
            return c0736zeA.i;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.size;
    }

    public LinkedTreeMap(boolean z) {
        N0 n0 = b;
        this.size = 0;
        this.modCount = 0;
        this.comparator = n0;
        this.allowNullValues = z;
        this.header = new C0736ze(z);
    }
}
