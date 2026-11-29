package f4;

/* JADX INFO: loaded from: classes.dex */
public class n {
    public static final n d = new n(true, null, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f8820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8821b;
    public final Exception c;

    public n(boolean z10, String str, Exception exc) {
        this.f8820a = z10;
        this.f8821b = str;
        this.c = exc;
    }

    public static n b(String str) {
        return new n(false, str, null);
    }

    public static n c(String str, Exception exc) {
        return new n(false, str, exc);
    }

    public String a() {
        return this.f8821b;
    }
}
