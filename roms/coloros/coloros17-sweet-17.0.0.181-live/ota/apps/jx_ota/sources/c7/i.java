package c7;

import java.security.GeneralSecurityException;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final CopyOnWriteArrayList f2752a = new CopyOnWriteArrayList();

    public static g7.a a(String str) throws GeneralSecurityException {
        boolean zStartsWith;
        for (g7.a aVar : f2752a) {
            synchronized (aVar) {
                zStartsWith = str.toLowerCase(Locale.US).startsWith("android-keystore://");
            }
            if (zStartsWith) {
                return aVar;
            }
        }
        throw new GeneralSecurityException(androidx.view.e.D("No KMS client does support: ", str));
    }
}
