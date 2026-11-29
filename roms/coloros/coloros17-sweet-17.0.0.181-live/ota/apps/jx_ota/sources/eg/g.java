package eg;

import kotlin.jvm.internal.j;
import okhttp3.MediaType;
import okhttp3.a0;
import okhttp3.m0;
import okio.Buffer;
import okio.BufferedSource;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends m0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f8765b = 0;
    public final long c;
    public final Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final BufferedSource f8766e;

    public g(String str, long j2, BufferedSource source) {
        j.g(source, "source");
        this.d = str;
        this.c = j2;
        this.f8766e = source;
    }

    @Override // okhttp3.m0
    public final long a() {
        switch (this.f8765b) {
            case 0:
                break;
        }
        return this.c;
    }

    @Override // okhttp3.m0
    public final MediaType b() {
        switch (this.f8765b) {
            case 0:
                String str = (String) this.d;
                if (str == null) {
                    return null;
                }
                MediaType.Companion.getClass();
                return a0.b(str);
            default:
                return (MediaType) this.d;
        }
    }

    @Override // okhttp3.m0
    public final BufferedSource d() {
        switch (this.f8765b) {
            case 0:
                return this.f8766e;
            default:
                return (Buffer) this.f8766e;
        }
    }

    public g(MediaType mediaType, long j2, Buffer buffer) {
        this.d = mediaType;
        this.c = j2;
        this.f8766e = buffer;
    }
}
