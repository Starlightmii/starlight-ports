package e2;

import a8.k;
import java.util.HashSet;
import t2.d;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f5547b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ HashSet f5548c;

    public /* synthetic */ a(b bVar, HashSet hashSet, int i7) {
        this.f5546a = i7;
        this.f5547b = bVar;
        this.f5548c = hashSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f5546a) {
            case 0:
                b bVar = this.f5547b;
                bVar.getClass();
                d.q(new a(bVar, this.f5548c, 1));
                break;
            default:
                HashSet hashSet = this.f5548c;
                b bVar2 = this.f5547b;
                bVar2.i(hashSet);
                d.j().postDelayed(new k(7, bVar2, hashSet), ((long) 1209600) * 1000);
                break;
        }
    }
}
