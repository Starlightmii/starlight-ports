package y7;

import com.google.gson.b;
import com.google.gson.l;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import okhttp3.MediaType;
import okhttp3.i0;
import okio.Buffer;
import retrofit2.j;
import s7.c;

/* JADX INFO: loaded from: classes.dex */
public final class a implements j {
    public static final MediaType c = MediaType.parse("application/json; charset=UTF-8");
    public static final Charset d = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f13655a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public l f13656b;

    @Override // retrofit2.j
    public final Object convert(Object obj) throws IOException {
        Buffer buffer = new Buffer();
        c cVarI = this.f13655a.i(new OutputStreamWriter(buffer.outputStream(), d));
        this.f13656b.c(cVarI, obj);
        cVarI.close();
        return i0.create(c, buffer.readByteArray());
    }
}
