package kotlin.io;

import java.io.ByteArrayOutputStream;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends ByteArrayOutputStream {
    public final byte[] a() {
        byte[] buf = ((ByteArrayOutputStream) this).buf;
        j.f(buf, "buf");
        return buf;
    }
}
