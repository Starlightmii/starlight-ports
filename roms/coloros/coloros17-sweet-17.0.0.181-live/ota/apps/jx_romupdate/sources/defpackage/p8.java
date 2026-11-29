package defpackage;

import java.io.IOException;
import java.io.StringWriter;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public abstract class p8 {
    public final String toString() {
        try {
            StringWriter stringWriter = new StringWriter();
            w8 w8Var = new w8(stringWriter);
            w8Var.e = true;
            of.z.getClass();
            r7.e(w8Var, this);
            return stringWriter.toString();
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }
}
