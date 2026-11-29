package okhttp3;

import java.io.IOException;
import java.util.List;
import okio.Buffer;
import okio.BufferedSink;
import okio.ByteString;

/* JADX INFO: loaded from: classes2.dex */
public final class d0 extends i0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final MediaType f12095e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final MediaType f12096f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final byte[] f12097g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final byte[] f12098h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final byte[] f12099i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ByteString f12100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f12101b;
    public final MediaType c;
    public long d;

    static {
        MediaType.Companion.getClass();
        f12095e = a0.a("multipart/mixed");
        a0.a("multipart/alternative");
        a0.a("multipart/digest");
        a0.a("multipart/parallel");
        f12096f = a0.a("multipart/form-data");
        f12097g = new byte[]{58, 32};
        f12098h = new byte[]{13, 10};
        f12099i = new byte[]{45, 45};
    }

    public d0(ByteString boundaryByteString, MediaType type, List list) {
        kotlin.jvm.internal.j.g(boundaryByteString, "boundaryByteString");
        kotlin.jvm.internal.j.g(type, "type");
        this.f12100a = boundaryByteString;
        this.f12101b = list;
        a0 a0Var = MediaType.Companion;
        String str = type + "; boundary=" + boundaryByteString.utf8();
        a0Var.getClass();
        this.c = a0.a(str);
        this.d = -1L;
    }

    @Override // okhttp3.i0
    public final long a() throws IOException {
        long j2 = this.d;
        if (j2 != -1) {
            return j2;
        }
        long jD = d(null, true);
        this.d = jD;
        return jD;
    }

    @Override // okhttp3.i0
    public final MediaType b() {
        return this.c;
    }

    @Override // okhttp3.i0
    public final void c(BufferedSink sink) throws IOException {
        kotlin.jvm.internal.j.g(sink, "sink");
        d(sink, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long d(BufferedSink bufferedSink, boolean z10) throws IOException {
        Buffer buffer;
        BufferedSink buffer2;
        if (z10) {
            buffer2 = new Buffer();
            buffer = buffer2;
        } else {
            buffer = 0;
            buffer2 = bufferedSink;
        }
        List list = this.f12101b;
        int size = list.size();
        long j2 = 0;
        int i9 = 0;
        while (true) {
            ByteString byteString = this.f12100a;
            byte[] bArr = f12099i;
            byte[] bArr2 = f12098h;
            if (i9 >= size) {
                kotlin.jvm.internal.j.d(buffer2);
                buffer2.write(bArr);
                buffer2.write(byteString);
                buffer2.write(bArr);
                buffer2.write(bArr2);
                if (!z10) {
                    return j2;
                }
                kotlin.jvm.internal.j.d(buffer);
                long size2 = j2 + buffer.size();
                buffer.clear();
                return size2;
            }
            c0 c0Var = (c0) list.get(i9);
            v vVar = c0Var.f12081a;
            kotlin.jvm.internal.j.d(buffer2);
            buffer2.write(bArr);
            buffer2.write(byteString);
            buffer2.write(bArr2);
            int size3 = vVar.size();
            for (int i10 = 0; i10 < size3; i10++) {
                buffer2.writeUtf8(vVar.b(i10)).write(f12097g).writeUtf8(vVar.j(i10)).write(bArr2);
            }
            i0 i0Var = c0Var.f12082b;
            MediaType mediaTypeB = i0Var.b();
            if (mediaTypeB != null) {
                buffer2.writeUtf8("Content-Type: ").writeUtf8(mediaTypeB.getMediaType()).write(bArr2);
            }
            long jA = i0Var.a();
            if (jA != -1) {
                buffer2.writeUtf8("Content-Length: ").writeDecimalLong(jA).write(bArr2);
            } else if (z10) {
                kotlin.jvm.internal.j.d(buffer);
                buffer.clear();
                return -1L;
            }
            buffer2.write(bArr2);
            if (z10) {
                j2 += jA;
            } else {
                i0Var.c(buffer2);
            }
            buffer2.write(bArr2);
            i9++;
        }
    }
}
