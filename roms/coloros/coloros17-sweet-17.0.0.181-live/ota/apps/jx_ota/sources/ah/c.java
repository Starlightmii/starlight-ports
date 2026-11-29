package ah;

import java.io.StringWriter;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c extends b {
    @Override // ah.b
    public final int a(String str, int i9, StringWriter stringWriter) {
        return b(Character.codePointAt(str, i9), stringWriter) ? 1 : 0;
    }

    public abstract boolean b(int i9, StringWriter stringWriter);
}
