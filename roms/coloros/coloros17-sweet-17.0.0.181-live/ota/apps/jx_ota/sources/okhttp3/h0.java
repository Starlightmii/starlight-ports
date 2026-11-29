package okhttp3;

import java.io.IOException;
import okio.BufferedSink;

/* JADX INFO: loaded from: classes2.dex */
public final class h0 extends i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MediaType f12110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f12111b;
    public final /* synthetic */ byte[] c;
    public final /* synthetic */ int d;

    public h0(int i9, int i10, MediaType mediaType, byte[] bArr) {
        this.f12110a = mediaType;
        this.f12111b = i9;
        this.c = bArr;
        this.d = i10;
    }

    @Override // okhttp3.i0
    public final long a() {
        return this.f12111b;
    }

    @Override // okhttp3.i0
    public final MediaType b() {
        return this.f12110a;
    }

    @Override // okhttp3.i0
    public final void c(BufferedSink sink) throws IOException {
        kotlin.jvm.internal.j.g(sink, "sink");
        sink.write(this.c, this.d, this.f12111b);
    }
}
