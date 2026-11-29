package gg;

import okhttp3.internal.http2.ErrorCode;

/* JADX INFO: loaded from: classes2.dex */
public final class n extends dg.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f9280e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f9281f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(String str, q qVar, int i9, ErrorCode errorCode) {
        super(str, true);
        this.f9280e = qVar;
        this.f9281f = i9;
    }

    @Override // dg.a
    public final long a() {
        this.f9280e.f9295p.getClass();
        synchronized (this.f9280e) {
            this.f9280e.F.remove(Integer.valueOf(this.f9281f));
        }
        return -1L;
    }
}
