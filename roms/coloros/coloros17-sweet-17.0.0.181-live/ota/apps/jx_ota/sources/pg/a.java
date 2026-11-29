package pg;

import java.io.InputStream;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends s4.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final InputStream f12569i;

    public a(InputStream inputStream) {
        Objects.requireNonNull(inputStream, "origin");
        this.f12569i = inputStream;
    }

    @Override // tg.e
    public final Object get() {
        return this.f12569i;
    }

    public final String toString() {
        return a.class.getSimpleName() + "[" + this.f12569i.toString() + "]";
    }
}
