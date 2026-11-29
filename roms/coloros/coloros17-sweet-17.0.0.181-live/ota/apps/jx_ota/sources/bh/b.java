package bh;

import com.google.gson.l;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import okhttp3.MediaType;
import okhttp3.g0;
import okio.Buffer;
import okio.ByteString;
import retrofit2.j;
import s7.c;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements j {
    public static final MediaType c = MediaType.get("application/json; charset=UTF-8");
    public static final Charset d = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.gson.b f2690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l f2691b;

    public b(com.google.gson.b bVar, l lVar) {
        this.f2690a = bVar;
        this.f2691b = lVar;
    }

    @Override // retrofit2.j
    public final Object convert(Object obj) throws IOException {
        Buffer buffer = new Buffer();
        c cVarI = this.f2690a.i(new OutputStreamWriter(buffer.outputStream(), d));
        this.f2691b.c(cVarI, obj);
        cVarI.close();
        ByteString content = buffer.readByteString();
        kotlin.jvm.internal.j.g(content, "content");
        return new g0(c, content);
    }
}
