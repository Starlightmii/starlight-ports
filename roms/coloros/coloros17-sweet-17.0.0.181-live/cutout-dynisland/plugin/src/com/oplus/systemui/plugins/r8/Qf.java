package com.oplus.systemui.plugins.r8;

import android.os.Build;
import android.view.View;
import java.nio.ByteBuffer;
import java.util.ConcurrentModificationException;
import java.util.WeakHashMap;
import kotlin.collections.builders.MapBuilder;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Qf {
    public int b;
    public int c;
    public int d;
    public Object e;

    public Qf() {
        if (C0161ep.a == null) {
            C0161ep.a = new C0161ep();
        }
    }

    public int a(int i) {
        if (i < this.d) {
            return ((ByteBuffer) this.e).getShort(this.c + i);
        }
        return 0;
    }

    public void b() {
        if (((MapBuilder) this.e).modCount != this.d) {
            throw new ConcurrentModificationException();
        }
    }

    public abstract Object c(View view);

    public abstract void d(View view, Object obj);

    public void e() {
        while (true) {
            int i = this.b;
            MapBuilder mapBuilder = (MapBuilder) this.e;
            if (i >= mapBuilder.length) {
                return;
            }
            int[] iArr = mapBuilder.presenceArray;
            int i2 = this.b;
            if (iArr[i2] >= 0) {
                return;
            } else {
                this.b = i2 + 1;
            }
        }
    }

    public void f(View view, Object obj) {
        Object tag;
        E e = null;
        if (Build.VERSION.SDK_INT >= this.c) {
            d(view, obj);
            return;
        }
        if (Build.VERSION.SDK_INT >= this.c) {
            tag = c(view);
        } else {
            tag = view.getTag(this.b);
            if (!((Class) this.e).isInstance(tag)) {
                tag = null;
            }
        }
        if (g(tag, obj)) {
            WeakHashMap weakHashMap = Yp.a;
            View.AccessibilityDelegate accessibilityDelegateA = Vp.a(view);
            if (accessibilityDelegateA != null) {
                e = accessibilityDelegateA instanceof D ? ((D) accessibilityDelegateA).a : new E(accessibilityDelegateA);
            }
            if (e == null) {
                e = new E();
            }
            Yp.e(view, e);
            view.setTag(this.b, obj);
            Yp.b(this.d, view);
        }
    }

    public abstract boolean g(Object obj, Object obj2);

    public boolean hasNext() {
        return this.b < ((MapBuilder) this.e).length;
    }

    public void remove() {
        b();
        if (this.c == -1) {
            throw new IllegalStateException("Call next() before removing element from the iterator.");
        }
        MapBuilder mapBuilder = (MapBuilder) this.e;
        mapBuilder.i();
        mapBuilder.t(this.c);
        this.c = -1;
        this.d = mapBuilder.modCount;
    }
}
