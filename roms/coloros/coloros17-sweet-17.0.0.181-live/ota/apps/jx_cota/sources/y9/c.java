package y9;

import i0.c0;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class c extends c0 implements Iterator, la.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f10827e;

    public c(e eVar, int i7) {
        this.f10827e = i7;
        ka.i.e(eVar, "map");
        this.d = eVar;
        this.f6301b = -1;
        this.f6302c = eVar.f10837h;
        e();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f10827e) {
            case 0:
                b();
                int i7 = this.f6300a;
                e eVar = (e) this.d;
                if (i7 >= eVar.f10835f) {
                    throw new NoSuchElementException();
                }
                this.f6300a = i7 + 1;
                this.f6301b = i7;
                d dVar = new d(eVar, i7);
                e();
                return dVar;
            case 1:
                b();
                int i10 = this.f6300a;
                e eVar2 = (e) this.d;
                if (i10 >= eVar2.f10835f) {
                    throw new NoSuchElementException();
                }
                this.f6300a = i10 + 1;
                this.f6301b = i10;
                Object obj = eVar2.f10831a[i10];
                e();
                return obj;
            default:
                b();
                int i11 = this.f6300a;
                e eVar3 = (e) this.d;
                if (i11 >= eVar3.f10835f) {
                    throw new NoSuchElementException();
                }
                this.f6300a = i11 + 1;
                this.f6301b = i11;
                Object[] objArr = eVar3.f10832b;
                ka.i.b(objArr);
                Object obj2 = objArr[this.f6301b];
                e();
                return obj2;
        }
    }
}
