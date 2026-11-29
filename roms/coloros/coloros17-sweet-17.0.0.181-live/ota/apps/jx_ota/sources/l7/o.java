package l7;

import java.security.GeneralSecurityException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public final class o extends ThreadLocal {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f11386a;

    public o(p pVar) {
        this.f11386a = pVar;
    }

    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        p pVar = this.f11386a;
        try {
            Mac mac = (Mac) l.f11382f.a(pVar.f11388b);
            mac.init((SecretKeySpec) pVar.f11389e);
            return mac;
        } catch (GeneralSecurityException e3) {
            throw new IllegalStateException(e3);
        }
    }
}
