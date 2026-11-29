package androidx.window.core;

import ja.a;
import java.math.BigInteger;
import ka.j;

/* JADX INFO: loaded from: classes.dex */
final class Version$bigInteger$2 extends j implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Version f2342a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Version$bigInteger$2(Version version) {
        super(0);
        this.f2342a = version;
    }

    @Override // ja.a
    public final Object invoke() {
        Version version = this.f2342a;
        return BigInteger.valueOf(version.f2338a).shiftLeft(32).or(BigInteger.valueOf(version.f2339b)).shiftLeft(32).or(BigInteger.valueOf(version.f2340c));
    }
}
