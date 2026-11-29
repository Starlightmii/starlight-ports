package s1;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class a0 extends v {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Pattern f8775e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f8776f;

    public a0(String str, boolean z10, String str2, boolean z11) {
        super(str, z10);
        this.f8775e = Pattern.compile(str2);
        this.f8776f = z11;
    }

    @Override // s1.i
    public final boolean a(g0 g0Var, Object obj, Object obj2, Object obj3) {
        Object objB = b(g0Var, obj, obj3);
        if (objB == null) {
            return false;
        }
        boolean zMatches = this.f8775e.matcher(objB.toString()).matches();
        return this.f8776f ? !zMatches : zMatches;
    }
}
