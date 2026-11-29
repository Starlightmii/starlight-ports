package kotlin.collections;

/* JADX INFO: loaded from: classes2.dex */
public final class y extends a {
    public int c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z f10880e;

    public y(z zVar) {
        this.f10880e = zVar;
        this.c = zVar.size();
        this.d = zVar.c;
    }

    @Override // kotlin.collections.a
    public final void a() {
        int i9 = this.c;
        if (i9 == 0) {
            this.f10853a = 2;
            return;
        }
        z zVar = this.f10880e;
        Object[] objArr = zVar.f10881a;
        int i10 = this.d;
        this.f10854b = objArr[i10];
        this.f10853a = 1;
        this.d = (i10 + 1) % zVar.f10882b;
        this.c = i9 - 1;
    }
}
