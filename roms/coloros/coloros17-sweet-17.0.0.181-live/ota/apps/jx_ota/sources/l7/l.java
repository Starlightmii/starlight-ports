package l7;

import java.security.Provider;
import java.security.Security;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.logging.Logger;
import kotlin.reflect.w;

/* JADX INFO: loaded from: classes.dex */
public final class l {
    public static final Logger c = Logger.getLogger(l.class.getName());
    public static final ArrayList d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final l f11381e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final l f11382f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final l f11383g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f11384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f11385b = d;

    static {
        if (w.z()) {
            String[] strArr = {"GmsCore_OpenSSL", "AndroidOpenSSL"};
            ArrayList arrayList = new ArrayList();
            for (int i9 = 0; i9 < 2; i9++) {
                String str = strArr[i9];
                Provider provider = Security.getProvider(str);
                if (provider != null) {
                    arrayList.add(provider);
                } else {
                    c.info(dc.a.u("Provider ", str, " not available"));
                }
            }
            d = arrayList;
        } else {
            d = new ArrayList();
        }
        f11381e = new l(new te.a(19));
        f11382f = new l(new k9.a(20));
        f11383g = new l(new i6.e(20));
    }

    public l(m mVar) {
        this.f11384a = mVar;
    }

    public final Object a(String str) {
        Iterator it = this.f11385b.iterator();
        Exception exc = null;
        while (true) {
            boolean zHasNext = it.hasNext();
            m mVar = this.f11384a;
            if (!zHasNext) {
                return mVar.b(str, null);
            }
            try {
                return mVar.b(str, (Provider) it.next());
            } catch (Exception e3) {
                if (exc == null) {
                    exc = e3;
                }
            }
        }
    }
}
