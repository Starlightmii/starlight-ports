package kotlin.text;

import java.util.regex.Matcher;

/* JADX INFO: loaded from: classes2.dex */
public final class k implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Matcher f10974a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CharSequence f10975b;
    public i c;

    public k(Matcher matcher, CharSequence input) {
        kotlin.jvm.internal.j.g(input, "input");
        this.f10974a = matcher;
        this.f10975b = input;
    }

    public final k a() {
        Matcher matcher = this.f10974a;
        int iEnd = matcher.end() + (matcher.end() == matcher.start() ? 1 : 0);
        CharSequence charSequence = this.f10975b;
        if (iEnd > charSequence.length()) {
            return null;
        }
        Matcher matcher2 = matcher.pattern().matcher(charSequence);
        kotlin.jvm.internal.j.f(matcher2, "matcher(...)");
        if (matcher2.find(iEnd)) {
            return new k(matcher2, charSequence);
        }
        return null;
    }
}
