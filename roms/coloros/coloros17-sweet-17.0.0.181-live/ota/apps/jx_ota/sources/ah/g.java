package ah;

import java.io.IOException;
import java.io.StringWriter;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f309b;
    public final int c;

    public g(int i9, int i10) {
        this.f309b = i9;
        this.c = i10;
    }

    @Override // ah.c
    public final boolean b(int i9, StringWriter stringWriter) throws IOException {
        if (i9 < this.f309b || i9 > this.c) {
            return false;
        }
        stringWriter.write("&#");
        stringWriter.write(Integer.toString(i9, 10));
        stringWriter.write(59);
        return true;
    }
}
