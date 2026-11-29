package ta;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public abstract class f0 extends o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f9441c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.material.datepicker.u f9442e;

    public final void G() {
        long j = this.f9441c - 4294967296L;
        this.f9441c = j;
        if (j <= 0 && this.d) {
            shutdown();
        }
    }

    public final void H(z zVar) {
        com.google.android.material.datepicker.u uVar = this.f9442e;
        if (uVar == null) {
            uVar = new com.google.android.material.datepicker.u();
            uVar.f4484c = new Object[16];
            this.f9442e = uVar;
        }
        Object[] objArr = (Object[]) uVar.f4484c;
        int i7 = uVar.f4483b;
        objArr[i7] = zVar;
        int length = (i7 + 1) & (objArr.length - 1);
        uVar.f4483b = length;
        int i10 = uVar.f4482a;
        if (length == i10) {
            int length2 = objArr.length;
            Object[] objArr2 = new Object[length2 << 1];
            x9.j.D(objArr, objArr2, 0, i10, 0, 10);
            Object[] objArr3 = (Object[]) uVar.f4484c;
            int length3 = objArr3.length;
            int i11 = uVar.f4482a;
            x9.j.D(objArr3, objArr2, length3 - i11, 0, i11, 4);
            uVar.f4484c = objArr2;
            uVar.f4482a = 0;
            uVar.f4483b = length2;
        }
    }

    public abstract Thread I();

    public final void J(boolean z10) {
        this.f9441c = (z10 ? 4294967296L : 1L) + this.f9441c;
        if (z10) {
            return;
        }
        this.d = true;
    }

    public final boolean K() throws IllegalAccessException, InvocationTargetException {
        com.google.android.material.datepicker.u uVar = this.f9442e;
        if (uVar == null) {
            return false;
        }
        int i7 = uVar.f4482a;
        Object obj = null;
        if (i7 != uVar.f4483b) {
            Object[] objArr = (Object[]) uVar.f4484c;
            Object obj2 = objArr[i7];
            objArr[i7] = null;
            uVar.f4482a = (i7 + 1) & (objArr.length - 1);
            if (obj2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type T of kotlinx.coroutines.internal.ArrayQueue");
            }
            obj = obj2;
        }
        z zVar = (z) obj;
        if (zVar == null) {
            return false;
        }
        zVar.run();
        return true;
    }

    public abstract void shutdown();
}
