package retrofit2;

import java.util.Objects;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class HttpException extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient k0 f12810a;
    private final int code;
    private final String message;

    public HttpException(k0<?> k0Var) {
        Objects.requireNonNull(k0Var, "response == null");
        StringBuilder sb2 = new StringBuilder("HTTP ");
        okhttp3.k0 k0Var2 = k0Var.f12874a;
        sb2.append(k0Var2.b());
        sb2.append(" ");
        sb2.append(k0Var2.c);
        super(sb2.toString());
        this.code = k0Var2.b();
        this.message = k0Var2.c;
        this.f12810a = k0Var;
    }

    public int code() {
        return this.code;
    }

    public String message() {
        return this.message;
    }

    @Nullable
    public k0<?> response() {
        return this.f12810a;
    }
}
