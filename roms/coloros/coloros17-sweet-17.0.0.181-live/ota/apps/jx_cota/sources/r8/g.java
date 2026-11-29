package r8;

import android.content.Context;
import android.content.DialogInterface;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8551a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q f8552b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f8553c;
    public final /* synthetic */ boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ DialogInterface.OnClickListener f8554e;

    public /* synthetic */ g(q qVar, Context context, boolean z10, DialogInterface.OnClickListener onClickListener) {
        this.f8551a = 0;
        this.f8552b = qVar;
        this.f8553c = context;
        this.d = z10;
        this.f8554e = onClickListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8551a) {
            case 0:
                this.f8552b.getClass();
                q.o(this.f8553c, this.d, this.f8554e);
                break;
            case 1:
                this.f8552b.p(this.f8553c, this.d, this.f8554e);
                break;
            case 2:
                this.f8552b.g(this.f8553c, this.d, this.f8554e);
                break;
            default:
                this.f8552b.getClass();
                q.j(this.f8553c, this.d, this.f8554e);
                break;
        }
    }

    public /* synthetic */ g(q qVar, Context context, boolean z10, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2) {
        this.f8551a = 2;
        this.f8552b = qVar;
        this.f8553c = context;
        this.d = z10;
        this.f8554e = onClickListener;
    }

    public /* synthetic */ g(q qVar, Context context, boolean z10, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2, int i7) {
        this.f8551a = i7;
        this.f8552b = qVar;
        this.f8553c = context;
        this.d = z10;
        this.f8554e = onClickListener2;
    }
}
