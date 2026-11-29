package sa;

import java.io.Serializable;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Pattern f9110a;

    public d(Pattern pattern) {
        this.f9110a = pattern;
    }

    private final Object writeReplace() {
        Pattern pattern = this.f9110a;
        String strPattern = pattern.pattern();
        ka.i.d(strPattern, "pattern(...)");
        return new c(strPattern, pattern.flags());
    }

    public final String toString() {
        String string = this.f9110a.toString();
        ka.i.d(string, "toString(...)");
        return string;
    }

    public d(String str) {
        Pattern patternCompile = Pattern.compile(str);
        ka.i.d(patternCompile, "compile(...)");
        this.f9110a = patternCompile;
    }
}
