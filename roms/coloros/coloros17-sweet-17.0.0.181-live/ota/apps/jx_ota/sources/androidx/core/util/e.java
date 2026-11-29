package androidx.core.util;

/* JADX INFO: loaded from: classes.dex */
public class e implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f1377b;
    public int c;

    public e(int i9) {
        this.f1376a = 0;
        if (i9 <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.f1377b = new Object[i9];
    }

    @Override // androidx.core.util.d
    public boolean a(Object obj) {
        int i9 = 0;
        while (true) {
            int i10 = this.c;
            Object[] objArr = this.f1377b;
            if (i9 >= i10) {
                if (i10 >= objArr.length) {
                    return false;
                }
                objArr[i10] = obj;
                this.c = i10 + 1;
                return true;
            }
            if (objArr[i9] == obj) {
                throw new IllegalStateException("Already in the pool!");
            }
            i9++;
        }
    }

    @Override // androidx.core.util.d
    public Object b() {
        switch (this.f1376a) {
            case 0:
                int i9 = this.c;
                if (i9 <= 0) {
                    return null;
                }
                int i10 = i9 - 1;
                Object[] objArr = this.f1377b;
                Object obj = objArr[i10];
                objArr[i10] = null;
                this.c = i9 - 1;
                return obj;
            default:
                int i11 = this.c;
                if (i11 <= 0) {
                    return null;
                }
                int i12 = i11 - 1;
                Object[] objArr2 = this.f1377b;
                Object obj2 = objArr2[i12];
                objArr2[i12] = null;
                this.c = i11 - 1;
                return obj2;
        }
    }

    public void c(m.c cVar) {
        int i9 = this.c;
        Object[] objArr = this.f1377b;
        if (i9 < objArr.length) {
            objArr[i9] = cVar;
            this.c = i9 + 1;
        }
    }

    public e() {
        this.f1376a = 1;
        this.f1377b = new Object[256];
    }
}
