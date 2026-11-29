package he;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f9716b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f9717a;

    static {
        c cVar = new c();
        cVar.f9717a = Collections.synchronizedList(new ArrayList());
        f9716b = cVar;
    }
}
