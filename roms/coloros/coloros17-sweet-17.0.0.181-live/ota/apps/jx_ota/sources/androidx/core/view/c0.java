package androidx.core.view;

import android.os.Build;
import android.view.View;
import java.nio.ByteBuffer;
import java.util.ConcurrentModificationException;
import kotlin.collections.builders.MapBuilder;

/* JADX INFO: loaded from: classes.dex */
public abstract class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1381a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1382b;
    public int c;
    public Object d;

    public c0() {
        if (te.a.c == null) {
            te.a.c = new te.a(2);
        }
    }

    public int a(int i9) {
        if (i9 < this.c) {
            return ((ByteBuffer) this.d).getShort(this.f1382b + i9);
        }
        return 0;
    }

    public void c() {
        if (((MapBuilder) this.d).modCount != this.c) {
            throw new ConcurrentModificationException();
        }
    }

    public abstract Object d(View view);

    public abstract void e(View view, Object obj);

    public void f() {
        while (true) {
            int i9 = this.f1381a;
            MapBuilder mapBuilder = (MapBuilder) this.d;
            if (i9 >= mapBuilder.length) {
                return;
            }
            int[] iArr = mapBuilder.presenceArray;
            int i10 = this.f1381a;
            if (iArr[i10] >= 0) {
                return;
            } else {
                this.f1381a = i10 + 1;
            }
        }
    }

    public void g(View view, Object obj) {
        Object tag;
        if (Build.VERSION.SDK_INT >= this.f1382b) {
            e(view, obj);
            return;
        }
        if (Build.VERSION.SDK_INT >= this.f1382b) {
            tag = d(view);
        } else {
            tag = view.getTag(this.f1381a);
            if (!((Class) this.d).isInstance(tag)) {
                tag = null;
            }
        }
        if (h(tag, obj)) {
            c cVarC = t0.c(view);
            if (cVarC == null) {
                cVarC = new c();
            }
            t0.j(view, cVarC);
            view.setTag(this.f1381a, obj);
            t0.e(view, this.c);
        }
    }

    public abstract boolean h(Object obj, Object obj2);

    public boolean hasNext() {
        return this.f1381a < ((MapBuilder) this.d).length;
    }

    public void remove() {
        c();
        if (this.f1382b == -1) {
            throw new IllegalStateException("Call next() before removing element from the iterator.");
        }
        MapBuilder mapBuilder = (MapBuilder) this.d;
        mapBuilder.checkIsMutable$kotlin_stdlib();
        mapBuilder.f(this.f1382b);
        this.f1382b = -1;
        this.c = mapBuilder.modCount;
    }

    public c0(MapBuilder map) {
        kotlin.jvm.internal.j.g(map, "map");
        this.d = map;
        this.f1382b = -1;
        this.c = map.modCount;
        f();
    }
}
