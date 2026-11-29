package okhttp3;

import java.util.ArrayList;
import java.util.UUID;
import okio.ByteString;

/* JADX INFO: loaded from: classes2.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ByteString f12079a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MediaType f12080b;
    public final ArrayList c;

    public b0() {
        String string = UUID.randomUUID().toString();
        kotlin.jvm.internal.j.f(string, "randomUUID().toString()");
        this.f12079a = ByteString.INSTANCE.encodeUtf8(string);
        this.f12080b = d0.f12095e;
        this.c = new ArrayList();
    }
}
