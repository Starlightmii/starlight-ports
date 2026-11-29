package retrofit2;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class y extends o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f12916b;
    public final j c;

    public y(String str, j jVar) {
        Objects.requireNonNull(str, "name == null");
        this.f12916b = str;
        this.c = jVar;
    }

    @Override // retrofit2.o
    public final void a(h0 h0Var, Object obj) {
        String str;
        if (obj == null || (str = (String) this.c.convert(obj)) == null) {
            return;
        }
        h0Var.b(this.f12916b, str);
    }
}
