package sa;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Iterator, la.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9104a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9105b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9106c;
    public pa.h d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ra.l f9107e;

    public b(ra.l lVar) {
        this.f9107e = lVar;
        lVar.getClass();
        int iD = z7.d.d(0, ((String) lVar.f8723c).length());
        this.f9105b = iD;
        this.f9106c = iD;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [ja.p, ka.j] */
    public final void a() {
        w9.f fVar;
        int i7 = this.f9106c;
        if (i7 < 0) {
            this.f9104a = 0;
            this.d = null;
            return;
        }
        ra.l lVar = this.f9107e;
        lVar.getClass();
        String str = (String) lVar.f8723c;
        if (i7 <= str.length() && (fVar = (w9.f) lVar.f8722b.invoke(str, Integer.valueOf(this.f9106c))) != null) {
            int iIntValue = ((Number) fVar.f10207a).intValue();
            int iIntValue2 = ((Number) fVar.f10208b).intValue();
            this.d = z7.d.w(this.f9105b, iIntValue);
            int i10 = iIntValue + iIntValue2;
            this.f9105b = i10;
            this.f9106c = i10 + (iIntValue2 == 0 ? 1 : 0);
        } else {
            this.d = new pa.h(this.f9105b, e.M(str), 1);
            this.f9106c = -1;
        }
        this.f9104a = 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f9104a == -1) {
            a();
        }
        return this.f9104a == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f9104a == -1) {
            a();
        }
        if (this.f9104a == 0) {
            throw new NoSuchElementException();
        }
        pa.h hVar = this.d;
        ka.i.c(hVar, "null cannot be cast to non-null type kotlin.ranges.IntRange");
        this.d = null;
        this.f9104a = -1;
        return hVar;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
