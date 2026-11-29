package d3;

import android.net.Uri;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class e0 implements s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Set f5370b = Collections.unmodifiableSet(new HashSet(Arrays.asList("file", com.heytap.mcssdk.constant.b.f5038g, "android.resource")));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f5371a;

    public e0(d0 d0Var) {
        this.f5371a = d0Var;
    }

    @Override // d3.s
    public final boolean a(Object obj) {
        return f5370b.contains(((Uri) obj).getScheme());
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [d3.d0, java.lang.Object] */
    @Override // d3.s
    public final r b(Object obj, int i7, int i10, x2.i iVar) {
        Uri uri = (Uri) obj;
        return new r(new r3.b(uri), this.f5371a.e(uri));
    }
}
