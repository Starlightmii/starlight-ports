package fg;

import androidx.recyclerview.widget.l;
import com.heytap.backup.sdk.common.utils.Constants;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.j;
import kotlin.text.o;
import kotlin.text.v;
import okhttp3.OkHttpClient;
import okhttp3.internal.connection.k;
import okhttp3.m;
import okhttp3.x;
import okio.Buffer;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends a {
    public final x d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f8959e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f8960f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ g f8961g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(g gVar, x url) {
        super(gVar);
        j.g(url, "url");
        this.f8961g = gVar;
        this.d = url;
        this.f8959e = -1L;
        this.f8960f = true;
    }

    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f8956b) {
            return;
        }
        if (this.f8960f && !cg.b.i(this, TimeUnit.MILLISECONDS)) {
            ((k) this.f8961g.f8967e).k();
            a();
        }
        this.f8956b = true;
    }

    @Override // fg.a, okio.Source
    public final long read(Buffer sink, long j2) throws IOException {
        j.g(sink, "sink");
        if (j2 < 0) {
            throw new IllegalArgumentException(androidx.view.e.k("byteCount < 0: ", j2).toString());
        }
        if (this.f8956b) {
            throw new IllegalStateException("closed");
        }
        if (!this.f8960f) {
            return -1L;
        }
        long j3 = this.f8959e;
        g gVar = this.f8961g;
        if (j3 == 0 || j3 == -1) {
            if (j3 != -1) {
                gVar.f8965a.readUtf8LineStrict();
            }
            try {
                this.f8959e = gVar.f8965a.readHexadecimalUnsignedLong();
                String string = o.w0(gVar.f8965a.readUtf8LineStrict()).toString();
                if (this.f8959e < 0 || (string.length() > 0 && !v.U(string, Constants.DataMigration.SPLIT_TAG, false))) {
                    throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.f8959e + string + '\"');
                }
                if (this.f8959e == 0) {
                    this.f8960f = false;
                    gVar.f8969g = ((l) gVar.f8968f).f();
                    OkHttpClient okHttpClient = (OkHttpClient) gVar.d;
                    j.d(okHttpClient);
                    m mVarCookieJar = okHttpClient.cookieJar();
                    okhttp3.v vVar = (okhttp3.v) gVar.f8969g;
                    j.d(vVar);
                    eg.e.b(mVarCookieJar, this.d, vVar);
                    a();
                }
                if (!this.f8960f) {
                    return -1L;
                }
            } catch (NumberFormatException e3) {
                throw new ProtocolException(e3.getMessage());
            }
        }
        long j4 = super.read(sink, Math.min(j2, this.f8959e));
        if (j4 != -1) {
            this.f8959e -= j4;
            return j4;
        }
        ((k) gVar.f8967e).k();
        ProtocolException protocolException = new ProtocolException("unexpected end of stream");
        a();
        throw protocolException;
    }
}
