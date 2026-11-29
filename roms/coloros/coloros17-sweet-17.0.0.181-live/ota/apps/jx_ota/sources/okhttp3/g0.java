package okhttp3;

import java.io.IOException;
import okio.BufferedSink;
import okio.ByteString;

/* JADX INFO: loaded from: classes2.dex */
public final class g0 extends i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12106a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MediaType f12107b;
    public final Object c;

    public g0(MediaType mediaType, ByteString byteString) {
        this.f12107b = mediaType;
        this.c = byteString;
    }

    @Override // okhttp3.i0
    public final long a() {
        switch (this.f12106a) {
            case 0:
                return ((ByteString) this.c).size();
            default:
                return ((i0) this.c).a();
        }
    }

    @Override // okhttp3.i0
    public final MediaType b() {
        switch (this.f12106a) {
            case 0:
                break;
        }
        return this.f12107b;
    }

    @Override // okhttp3.i0
    public final void c(BufferedSink sink) throws IOException {
        switch (this.f12106a) {
            case 0:
                kotlin.jvm.internal.j.g(sink, "sink");
                sink.write((ByteString) this.c);
                break;
            default:
                ((i0) this.c).c(sink);
                break;
        }
    }

    public g0(i0 i0Var, MediaType mediaType) {
        this.c = i0Var;
        this.f12107b = mediaType;
    }
}
