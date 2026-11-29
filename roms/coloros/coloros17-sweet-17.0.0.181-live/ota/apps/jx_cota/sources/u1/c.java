package u1;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9537b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9538c;
    public int[] d;

    public final void a(int i7, int i10, int i11) {
        if (this.d == null) {
            this.d = new int[6];
        }
        int i12 = this.f9538c;
        int[] iArr = this.d;
        if (i12 >= iArr.length) {
            int[] iArr2 = new int[iArr.length + 6];
            System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            this.d = iArr2;
        }
        int[] iArr3 = this.d;
        int i13 = this.f9538c;
        int i14 = i13 + 1;
        this.f9538c = i14;
        iArr3[i13] = i7;
        this.f9538c = i13 + 2;
        iArr3[i14] = i10 | i11;
    }
}
