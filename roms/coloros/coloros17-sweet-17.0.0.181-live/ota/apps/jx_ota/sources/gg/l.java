package gg;

import java.io.IOException;
import okhttp3.internal.http2.ErrorCode;
import okio.Buffer;

/* JADX INFO: loaded from: classes2.dex */
public final class l extends dg.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f9272e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f9273f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Buffer f9274g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f9275h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(String str, q qVar, int i9, Buffer buffer, int i10, boolean z10) {
        super(str, true);
        this.f9272e = qVar;
        this.f9273f = i9;
        this.f9274g = buffer;
        this.f9275h = i10;
    }

    @Override // dg.a
    public final long a() {
        try {
            b0 b0Var = this.f9272e.f9295p;
            Buffer buffer = this.f9274g;
            int i9 = this.f9275h;
            b0Var.getClass();
            buffer.skip(i9);
            this.f9272e.D.g(this.f9273f, ErrorCode.CANCEL);
            synchronized (this.f9272e) {
                this.f9272e.F.remove(Integer.valueOf(this.f9273f));
            }
            return -1L;
        } catch (IOException unused) {
            return -1L;
        }
    }
}
