package a3;

import androidx.appcompat.widget.b1;
import d3.b0;
import d3.s;
import d3.t;
import d3.y;
import java.util.ArrayDeque;
import s3.o;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements b1, t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f23a;

    public /* synthetic */ a(Object obj) {
        this.f23a = obj;
    }

    public void d(i iVar) {
        ArrayDeque arrayDeque = (ArrayDeque) this.f23a;
        if (arrayDeque.size() < 20) {
            arrayDeque.offer(iVar);
        }
    }

    @Override // d3.t
    public s n(y yVar) {
        return new d3.c(2, (b0) this.f23a);
    }

    public a() {
        char[] cArr = o.f8879a;
        this.f23a = new ArrayDeque(20);
    }
}
