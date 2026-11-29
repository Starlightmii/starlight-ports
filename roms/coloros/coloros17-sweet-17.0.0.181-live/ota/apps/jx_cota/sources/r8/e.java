package r8;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q f8535b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8536c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ e(q qVar, Object obj, boolean z10, int i7) {
        this.f8534a = i7;
        this.f8535b = qVar;
        this.f8536c = obj;
        this.d = z10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8534a) {
            case 0:
                this.f8535b.getClass();
                q.f((Context) this.f8536c, this.d);
                break;
            case 1:
                this.f8535b.d((Context) this.f8536c, this.d);
                break;
            case 2:
                this.f8535b.getClass();
                q.e((Context) this.f8536c, this.d);
                break;
            case 3:
                this.f8535b.getClass();
                q.i((Context) this.f8536c, this.d);
                break;
            default:
                q qVar = this.f8535b;
                qVar.getClass();
                p pVar = (p) this.f8536c;
                qVar.m(pVar.f8590b, this.d, pVar.f8591c, pVar.d);
                break;
        }
    }
}
