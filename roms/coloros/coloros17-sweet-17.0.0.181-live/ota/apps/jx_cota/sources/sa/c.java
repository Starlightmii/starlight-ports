package sa;

import java.io.Serializable;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9108a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9109b;

    public c(String str, int i7) {
        this.f9108a = str;
        this.f9109b = i7;
    }

    private final Object readResolve() {
        Pattern patternCompile = Pattern.compile(this.f9108a, this.f9109b);
        ka.i.d(patternCompile, "compile(...)");
        return new d(patternCompile);
    }
}
