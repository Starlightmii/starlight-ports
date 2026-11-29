package kotlin.collections.builders;

import androidx.core.view.c0;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends c0 implements Iterator {
    @Override // java.util.Iterator
    public final Object next() {
        c();
        int i9 = this.f1381a;
        MapBuilder mapBuilder = (MapBuilder) this.d;
        if (i9 >= mapBuilder.length) {
            throw new NoSuchElementException();
        }
        int i10 = this.f1381a;
        this.f1381a = i10 + 1;
        this.f1382b = i10;
        Object[] objArr = mapBuilder.valuesArray;
        kotlin.jvm.internal.j.d(objArr);
        Object obj = objArr[this.f1382b];
        f();
        return obj;
    }
}
