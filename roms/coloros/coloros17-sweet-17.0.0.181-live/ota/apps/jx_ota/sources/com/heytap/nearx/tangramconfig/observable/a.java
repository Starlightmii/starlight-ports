package com.heytap.nearx.tangramconfig.observable;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ sf.b f7136b;
    public final /* synthetic */ Object c;

    public /* synthetic */ a(sf.b bVar, Object obj, int i9) {
        this.f7135a = i9;
        this.f7136b = bVar;
        this.c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f7135a) {
            case 0:
                Observable$observeOn$1$call$1.invoke$lambda$0(this.f7136b, this.c);
                break;
            default:
                Observable$subscribeOn$2$call$1.invoke$lambda$0(this.f7136b, this.c);
                break;
        }
    }
}
