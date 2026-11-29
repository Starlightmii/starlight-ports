package defpackage;

import java.io.Serializable;
import java.security.PrivilegedAction;
import java.util.Locale;
import org.apache.commons.compress.harmony.archive.internal.nls.Messages;
import org.apache.commons.compress.java.util.jar.Pack200;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class sa implements PrivilegedAction {
    public final /* synthetic */ int a;
    public /* synthetic */ String b;
    public /* synthetic */ Serializable c;

    public /* synthetic */ sa(int i) {
        this.a = i;
    }

    @Override // java.security.PrivilegedAction
    public final Object run() {
        switch (this.a) {
            case 0:
                return Messages.lambda$setLocale$1(this.b, (Locale) this.c, null);
            default:
                return Pack200.lambda$newInstance$0(this.b, (String) this.c);
        }
    }
}
