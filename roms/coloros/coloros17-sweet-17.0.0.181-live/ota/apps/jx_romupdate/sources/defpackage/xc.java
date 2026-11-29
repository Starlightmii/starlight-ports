package defpackage;

import android.content.UriMatcher;
import android.net.Uri;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class xc {
    public static final HashMap f = new HashMap();
    public static final AtomicInteger g = new AtomicInteger(1);
    public static final UriMatcher h = new UriMatcher(-1);
    public String a;
    public String b;
    public int c;
    public int d;
    public int e;

    public static xc a(Uri uri) {
        int iMatch = h.match(uri);
        xc xcVar = (xc) f.get(Integer.valueOf(iMatch));
        if (xcVar != null) {
            if (iMatch == xcVar.c) {
                xcVar.e = 1;
                return xcVar;
            }
            if (iMatch == xcVar.d) {
                xcVar.e = 2;
                return xcVar;
            }
            xcVar.e = 0;
        }
        return xcVar;
    }
}
