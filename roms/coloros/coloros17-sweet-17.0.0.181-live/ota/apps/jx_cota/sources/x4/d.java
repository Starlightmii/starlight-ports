package x4;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f10490b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f10491c;
    public final /* synthetic */ int d;

    public /* synthetic */ d(j jVar, View view, int i7, int i10) {
        this.f10489a = i10;
        this.f10490b = jVar;
        this.f10491c = view;
        this.d = i7;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f10489a) {
            case 0:
                this.f10490b.r(this.f10491c, this.d);
                break;
            default:
                this.f10490b.r(this.f10491c, this.d);
                break;
        }
    }
}
