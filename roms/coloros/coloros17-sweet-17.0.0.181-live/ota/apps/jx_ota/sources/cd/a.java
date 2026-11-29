package cd;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Pattern f2932f = Pattern.compile("^([A-Z])([0-9]+)(P)([0-9]{2})\\((BR)([A-D])([1-6])(CN01|EX01|GDPR)\\)$");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f2933a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f2934b;
    public String c = "P";
    public String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f2935e;

    public a(String str) {
        this.f2935e = str;
    }

    public final String toString() {
        return this.f2935e;
    }
}
