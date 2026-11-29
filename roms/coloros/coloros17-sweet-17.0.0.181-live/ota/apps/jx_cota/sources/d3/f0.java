package d3;

import android.net.Uri;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class f0 implements s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Set f5376b = Collections.unmodifiableSet(new HashSet(Arrays.asList("http", "https")));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f5377a;

    public f0(s sVar) {
        this.f5377a = sVar;
    }

    @Override // d3.s
    public final boolean a(Object obj) {
        return f5376b.contains(((Uri) obj).getScheme());
    }

    @Override // d3.s
    public final r b(Object obj, int i7, int i10, x2.i iVar) {
        return this.f5377a.b(new i(((Uri) obj).toString()), i7, i10, iVar);
    }
}
