package h9;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f9568a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f9569b;
    public String c;

    public a(String str, String str2, String str3) {
        this.f9568a = str;
        this.f9569b = str2;
        this.c = str3;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AppSecret{appId='");
        sb2.append(this.f9568a);
        sb2.append("', appKey='");
        sb2.append(this.f9569b);
        sb2.append("', appSecret='");
        return androidx.view.e.p(sb2, this.c, "'}");
    }
}
