package com.oplus.systemui.plugins.r8;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableIterator;

/* JADX INFO: loaded from: classes2.dex */
public final class Of extends Qf implements Iterator, KMutableIterator {
    public final /* synthetic */ int f;

    public Of(MapBuilder map, int i) {
        this.f = i;
        Intrinsics.checkNotNullParameter(map, "map");
        this.e = map;
        this.c = -1;
        this.d = map.modCount;
        e();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f) {
            case 0:
                b();
                int i = this.b;
                MapBuilder mapBuilder = (MapBuilder) this.e;
                if (i >= mapBuilder.length) {
                    throw new NoSuchElementException();
                }
                int i2 = this.b;
                this.b = i2 + 1;
                this.c = i2;
                Pf pf = new Pf(mapBuilder, i2);
                e();
                return pf;
            case 1:
                b();
                int i3 = this.b;
                MapBuilder mapBuilder2 = (MapBuilder) this.e;
                if (i3 >= mapBuilder2.length) {
                    throw new NoSuchElementException();
                }
                int i4 = this.b;
                this.b = i4 + 1;
                this.c = i4;
                Object obj = mapBuilder2.keysArray[this.c];
                e();
                return obj;
            default:
                b();
                int i5 = this.b;
                MapBuilder mapBuilder3 = (MapBuilder) this.e;
                if (i5 >= mapBuilder3.length) {
                    throw new NoSuchElementException();
                }
                int i6 = this.b;
                this.b = i6 + 1;
                this.c = i6;
                Object[] objArr = mapBuilder3.valuesArray;
                Intrinsics.checkNotNull(objArr);
                Object obj2 = objArr[this.c];
                e();
                return obj2;
        }
    }
}
