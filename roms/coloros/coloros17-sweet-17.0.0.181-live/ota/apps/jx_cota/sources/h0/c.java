package h0;

import ka.i;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f6117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6118b;

    public c(int i7) {
        if (i7 <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.f6117a = new Object[i7];
    }

    public Object a() {
        int i7 = this.f6118b;
        if (i7 <= 0) {
            return null;
        }
        int i10 = i7 - 1;
        Object[] objArr = this.f6117a;
        Object obj = objArr[i10];
        i.c(obj, "null cannot be cast to non-null type T of androidx.core.util.Pools.SimplePool");
        objArr[i10] = null;
        this.f6118b--;
        return obj;
    }

    public void b(n.b bVar) {
        int i7 = this.f6118b;
        Object[] objArr = this.f6117a;
        if (i7 < objArr.length) {
            objArr[i7] = bVar;
            this.f6118b = i7 + 1;
        }
    }

    public boolean c(Object obj) {
        Object[] objArr;
        boolean z10;
        i.e(obj, "instance");
        int i7 = this.f6118b;
        int i10 = 0;
        while (true) {
            objArr = this.f6117a;
            if (i10 >= i7) {
                z10 = false;
                break;
            }
            if (objArr[i10] == obj) {
                z10 = true;
                break;
            }
            i10++;
        }
        if (z10) {
            throw new IllegalStateException("Already in the pool!");
        }
        int i11 = this.f6118b;
        if (i11 >= objArr.length) {
            return false;
        }
        objArr[i11] = obj;
        this.f6118b = i11 + 1;
        return true;
    }

    public c() {
        this.f6117a = new Object[CpioConstants.C_IRUSR];
    }
}
