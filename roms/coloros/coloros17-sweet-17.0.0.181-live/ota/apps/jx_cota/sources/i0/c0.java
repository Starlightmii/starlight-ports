package i0;

import android.os.Build;
import android.view.View;
import java.nio.ByteBuffer;
import java.util.ConcurrentModificationException;

/* JADX INFO: loaded from: classes.dex */
public abstract class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6300a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6301b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6302c;
    public Object d;

    public c0() {
        if (w6.e.f10046c == null) {
            w6.e.f10046c = new w6.e(23);
        }
    }

    public int a(int i7) {
        if (i7 < this.f6302c) {
            return ((ByteBuffer) this.d).getShort(this.f6301b + i7);
        }
        return 0;
    }

    public void b() {
        if (((y9.e) this.d).f10837h != this.f6302c) {
            throw new ConcurrentModificationException();
        }
    }

    public abstract Object c(View view);

    public abstract void d(View view, Object obj);

    public void e() {
        while (true) {
            int i7 = this.f6300a;
            y9.e eVar = (y9.e) this.d;
            if (i7 >= eVar.f10835f || eVar.f10833c[i7] >= 0) {
                return;
            } else {
                this.f6300a = i7 + 1;
            }
        }
    }

    public void f(View view, Object obj) {
        Object tag;
        if (Build.VERSION.SDK_INT >= this.f6301b) {
            d(view, obj);
            return;
        }
        if (Build.VERSION.SDK_INT >= this.f6301b) {
            tag = c(view);
        } else {
            tag = view.getTag(this.f6300a);
            if (!((Class) this.d).isInstance(tag)) {
                tag = null;
            }
        }
        if (g(tag, obj)) {
            b bVarC = o0.c(view);
            if (bVarC == null) {
                bVarC = new b();
            }
            o0.j(view, bVarC);
            view.setTag(this.f6300a, obj);
            o0.e(view, this.f6302c);
        }
    }

    public abstract boolean g(Object obj, Object obj2);

    public boolean hasNext() {
        return this.f6300a < ((y9.e) this.d).f10835f;
    }

    public void remove() {
        b();
        if (this.f6301b == -1) {
            throw new IllegalStateException("Call next() before removing element from the iterator.");
        }
        y9.e eVar = (y9.e) this.d;
        eVar.b();
        eVar.j(this.f6301b);
        this.f6301b = -1;
        this.f6302c = eVar.f10837h;
    }
}
