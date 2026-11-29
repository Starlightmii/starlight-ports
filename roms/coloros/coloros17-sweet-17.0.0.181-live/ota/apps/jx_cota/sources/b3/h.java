package b3;

import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class h implements t3.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MessageDigest f2537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t3.d f2538b = new t3.d();

    public h(MessageDigest messageDigest) {
        this.f2537a = messageDigest;
    }

    @Override // t3.b
    public final t3.d b() {
        return this.f2538b;
    }
}
