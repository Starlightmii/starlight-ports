package org.apache.commons.lang3.text;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import org.apache.commons.lang3.r;

/* JADX INFO: loaded from: classes2.dex */
public class i implements ListIterator, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public char[] f12390a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String[] f12391b;
    public int c;
    public h d = h.c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public h f12392e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public g f12393f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public h f12394g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f12395h;

    static {
        i iVar = new i();
        iVar.d = h.f12386a;
        e eVar = h.f12388e;
        if (eVar != null) {
            iVar.f12392e = eVar;
        }
        g gVar = h.f12389f;
        if (gVar != null) {
            iVar.f12393f = gVar;
        }
        g gVar2 = h.d;
        if (gVar2 != null) {
            iVar.f12394g = gVar2;
        }
        iVar.f12395h = false;
        i iVar2 = new i();
        iVar2.d = h.f12387b;
        if (eVar != null) {
            iVar2.f12392e = eVar;
        }
        if (gVar != null) {
            iVar2.f12393f = gVar;
        }
        if (gVar2 != null) {
            iVar2.f12394g = gVar2;
        }
        iVar2.f12395h = false;
    }

    public i() {
        g gVar = h.f12389f;
        this.f12392e = gVar;
        this.f12393f = gVar;
        this.f12394g = gVar;
        this.f12395h = true;
        this.f12390a = null;
    }

    public static boolean e(char[] cArr, int i9, int i10, int i11, int i12) {
        for (int i13 = 0; i13 < i12; i13++) {
            int i14 = i9 + i13;
            if (i14 >= i10 || cArr[i14] != cArr[i11 + i13]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException("add() is unsupported");
    }

    public final void c(String str, ArrayList arrayList) {
        if (r.a(str) && this.f12395h) {
            return;
        }
        arrayList.add(str);
    }

    public final Object clone() {
        try {
            i iVar = (i) super.clone();
            char[] cArr = iVar.f12390a;
            if (cArr != null) {
                iVar.f12390a = (char[]) cArr.clone();
            }
            iVar.c = 0;
            iVar.f12391b = null;
            return iVar;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public final void d() {
        if (this.f12391b == null) {
            char[] cArr = this.f12390a;
            String[] strArr = org.apache.commons.lang3.e.c;
            if (cArr == null) {
                this.f12391b = (String[]) g(0, null).toArray(strArr);
            } else {
                this.f12391b = (String[]) g(cArr.length, cArr).toArray(strArr);
            }
        }
    }

    public final int f(char[] cArr, int i9, int i10, StrBuilder strBuilder, ArrayList arrayList, int i11, int i12) {
        strBuilder.clear();
        boolean z10 = i12 > 0;
        int size = 0;
        while (i9 < i10) {
            if (!z10) {
                int iA = this.d.a(i9, cArr);
                if (iA > 0) {
                    c(strBuilder.substring(0, size), arrayList);
                    return i9 + iA;
                }
                if (i12 <= 0 || !e(cArr, i9, i10, i11, i12)) {
                    this.f12393f.getClass();
                    int iA2 = this.f12394g.a(i9, cArr);
                    if (iA2 > 0) {
                        strBuilder.append(cArr, i9, iA2);
                        i9 += iA2;
                    } else {
                        strBuilder.append(cArr[i9]);
                        size = strBuilder.size();
                        i9++;
                    }
                } else {
                    i9 += i12;
                    z10 = true;
                }
            } else if (e(cArr, i9, i10, i11, i12)) {
                int i13 = i9 + i12;
                if (e(cArr, i13, i10, i11, i12)) {
                    strBuilder.append(cArr, i9, i12);
                    i9 += i12 * 2;
                    size = strBuilder.size();
                } else {
                    z10 = false;
                    i9 = i13;
                }
            } else {
                strBuilder.append(cArr[i9]);
                size = strBuilder.size();
                i9++;
            }
        }
        c(strBuilder.substring(0, size), arrayList);
        return -1;
    }

    public List g(int i9, char[] cArr) {
        if (org.apache.commons.lang3.e.c(cArr)) {
            return Collections.emptyList();
        }
        StrBuilder strBuilder = new StrBuilder();
        ArrayList arrayList = new ArrayList();
        int iF = 0;
        while (iF >= 0 && iF < i9) {
            int i10 = iF;
            while (i10 < i9) {
                this.f12393f.getClass();
                int iMax = Math.max(0, this.f12394g.a(i10, cArr));
                if (iMax == 0 || this.d.a(i10, cArr) > 0 || this.f12392e.a(i10, cArr) > 0) {
                    break;
                }
                i10 += iMax;
            }
            if (i10 >= i9) {
                c("", arrayList);
                iF = -1;
            } else {
                int iA = this.d.a(i10, cArr);
                if (iA > 0) {
                    c("", arrayList);
                    iF = i10 + iA;
                } else {
                    int iA2 = this.f12392e.a(i10, cArr);
                    iF = iA2 > 0 ? f(cArr, i10 + iA2, i9, strBuilder, arrayList, i10, iA2) : f(cArr, i10, i9, strBuilder, arrayList, 0, 0);
                }
            }
            if (iF >= i9) {
                c("", arrayList);
            }
        }
        return arrayList;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        d();
        return this.c < this.f12391b.length;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        d();
        return this.c > 0;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        String[] strArr = this.f12391b;
        int i9 = this.c;
        this.c = i9 + 1;
        return strArr[i9];
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.c;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        String[] strArr = this.f12391b;
        int i9 = this.c - 1;
        this.c = i9;
        return strArr[i9];
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.c - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("remove() is unsupported");
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException("set() is unsupported");
    }

    public final String toString() {
        if (this.f12391b == null) {
            return "StrTokenizer[not tokenized yet]";
        }
        StringBuilder sb2 = new StringBuilder("StrTokenizer");
        d();
        ArrayList arrayList = new ArrayList(this.f12391b.length);
        arrayList.addAll(Arrays.asList(this.f12391b));
        sb2.append(arrayList);
        return sb2.toString();
    }
}
