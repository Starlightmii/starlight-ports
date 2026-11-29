package s1;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class z extends v {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Pattern f8851e;

    public z(String str, boolean z10, Pattern pattern) {
        super(str, z10);
        this.f8851e = pattern;
    }

    @Override // s1.i
    public final boolean a(g0 g0Var, Object obj, Object obj2, Object obj3) {
        Object objB = b(g0Var, obj, obj3);
        if (objB == null) {
            return false;
        }
        return this.f8851e.matcher(objB.toString()).matches();
    }
}
