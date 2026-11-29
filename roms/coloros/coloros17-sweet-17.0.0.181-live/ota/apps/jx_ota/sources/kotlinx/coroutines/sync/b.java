package kotlinx.coroutines.sync;

import kotlin.n;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements sf.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f11235b;
    public final /* synthetic */ Object c;

    public /* synthetic */ b(int i9, Object obj, Object obj2) {
        this.f11234a = i9;
        this.f11235b = obj;
        this.c = obj2;
    }

    @Override // sf.b
    public final Object invoke(Object obj) {
        switch (this.f11234a) {
            case 0:
                ((c) this.c).getClass();
                ((e) this.f11235b).d(null);
                break;
            default:
                ((xf.d) this.f11235b).c.removeCallbacks((ta.a) this.c);
                break;
        }
        return n.f10928a;
    }
}
