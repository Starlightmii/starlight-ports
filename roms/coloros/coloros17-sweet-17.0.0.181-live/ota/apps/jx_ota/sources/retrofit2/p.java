package retrofit2;

import java.io.IOException;
import okio.Buffer;
import okio.BufferedSource;
import okio.ForwardingSource;

/* JADX INFO: loaded from: classes2.dex */
public final class p extends ForwardingSource {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f12892a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(q qVar, BufferedSource bufferedSource) {
        super(bufferedSource);
        this.f12892a = qVar;
    }

    @Override // okio.ForwardingSource, okio.Source
    public final long read(Buffer buffer, long j2) throws IOException {
        try {
            return super.read(buffer, j2);
        } catch (IOException e3) {
            this.f12892a.d = e3;
            throw e3;
        }
    }
}
