package retrofit2;

import okhttp3.MediaType;
import okio.BufferedSource;

/* JADX INFO: loaded from: classes2.dex */
public final class r extends okhttp3.m0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MediaType f12896b;
    public final long c;

    public r(MediaType mediaType, long j2) {
        this.f12896b = mediaType;
        this.c = j2;
    }

    @Override // okhttp3.m0
    public final long a() {
        return this.c;
    }

    @Override // okhttp3.m0
    public final MediaType b() {
        return this.f12896b;
    }

    @Override // okhttp3.m0
    public final BufferedSource d() {
        throw new IllegalStateException("Cannot read raw response body of a converted body.");
    }
}
