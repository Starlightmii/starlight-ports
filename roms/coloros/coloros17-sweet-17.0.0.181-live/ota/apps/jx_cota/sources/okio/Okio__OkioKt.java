package okio;

import ja.l;
import java.io.Closeable;
import ka.i;
import x1.d;

/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class Okio__OkioKt {
    public static final Sink blackhole() {
        return new BlackholeSink();
    }

    public static final BufferedSource buffer(Source source) {
        i.e(source, "<this>");
        return new RealBufferedSource(source);
    }

    public static final <T extends Closeable, R> R use(T t9, l lVar) throws Throwable {
        R r5;
        i.e(lVar, "block");
        Throwable th = null;
        try {
            r5 = (R) lVar.invoke(t9);
            if (t9 != null) {
                try {
                    t9.close();
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        } catch (Throwable th3) {
            if (t9 != null) {
                try {
                    t9.close();
                } catch (Throwable th4) {
                    d.a(th3, th4);
                }
            }
            th = th3;
            r5 = null;
        }
        if (th != null) {
            throw th;
        }
        i.b(r5);
        return r5;
    }

    public static final BufferedSink buffer(Sink sink) {
        i.e(sink, "<this>");
        return new RealBufferedSink(sink);
    }
}
