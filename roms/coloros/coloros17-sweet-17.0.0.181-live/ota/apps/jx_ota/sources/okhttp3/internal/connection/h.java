package okhttp3.internal.connection;

import okio.AsyncTimeout;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends AsyncTimeout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f12152a;

    public h(i iVar) {
        this.f12152a = iVar;
    }

    @Override // okio.AsyncTimeout
    public final void timedOut() {
        this.f12152a.cancel();
    }
}
