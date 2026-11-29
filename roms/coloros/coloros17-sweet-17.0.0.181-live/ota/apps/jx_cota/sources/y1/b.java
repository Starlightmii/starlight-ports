package y1;

import b2.g;
import java.nio.charset.Charset;
import java.util.Properties;
import javax.ws.rs.ext.MessageBodyReader;
import javax.ws.rs.ext.MessageBodyWriter;
import v1.l;
import x1.k0;
import x1.o0;

/* JADX INFO: loaded from: classes.dex */
public final class b implements MessageBodyReader, MessageBodyWriter {
    public b() {
        Charset.forName("UTF-8");
        Properties properties = g.f2459a;
        k0 k0Var = k0.f10289h;
        String[] strArr = l.f9772l;
        o0 o0Var = o0.QuoteFieldNames;
    }
}
