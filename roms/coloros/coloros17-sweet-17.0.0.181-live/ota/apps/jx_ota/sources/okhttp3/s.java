package okhttp3;

import java.io.EOFException;
import java.util.ArrayList;
import java.util.List;
import okio.Buffer;
import okio.BufferedSink;

/* JADX INFO: loaded from: classes2.dex */
public final class s extends i0 {
    public static final MediaType c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f12240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f12241b;

    static {
        MediaType.Companion.getClass();
        c = a0.a("application/x-www-form-urlencoded");
    }

    public s(ArrayList encodedNames, ArrayList encodedValues) {
        kotlin.jvm.internal.j.g(encodedNames, "encodedNames");
        kotlin.jvm.internal.j.g(encodedValues, "encodedValues");
        this.f12240a = cg.b.z(encodedNames);
        this.f12241b = cg.b.z(encodedValues);
    }

    @Override // okhttp3.i0
    public final long a() {
        return d(null, true);
    }

    @Override // okhttp3.i0
    public final MediaType b() {
        return c;
    }

    @Override // okhttp3.i0
    public final void c(BufferedSink sink) throws EOFException {
        kotlin.jvm.internal.j.g(sink, "sink");
        d(sink, false);
    }

    public final long d(BufferedSink bufferedSink, boolean z10) throws EOFException {
        Buffer buffer;
        if (z10) {
            buffer = new Buffer();
        } else {
            kotlin.jvm.internal.j.d(bufferedSink);
            buffer = bufferedSink.getBuffer();
        }
        List list = this.f12240a;
        int size = list.size();
        for (int i9 = 0; i9 < size; i9++) {
            if (i9 > 0) {
                buffer.writeByte(38);
            }
            buffer.writeUtf8((String) list.get(i9));
            buffer.writeByte(61);
            buffer.writeUtf8((String) this.f12241b.get(i9));
        }
        if (!z10) {
            return 0L;
        }
        long size2 = buffer.size();
        buffer.clear();
        return size2;
    }
}
