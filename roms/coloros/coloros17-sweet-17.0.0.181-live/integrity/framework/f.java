package k;

import com.oplus.port.compat.CompatProvider;
import java.security.Provider;

/* JADX INFO: loaded from: /home/starlight/rom-work/v176/native/framework/dex/classes.dex */
public final class f extends Provider.Service {
    public final Provider a;
    public final boolean b;

    public f(CompatProvider compatProvider, Provider provider, boolean z) {
        super(compatProvider, "KeyStore", "AndroidKeyStore", e.class.getName(), null, null);
        this.a = provider;
        this.b = z;
    }

    @Override // java.security.Provider.Service
    public final Object newInstance(Object obj) {
        return new e(this.a, this.b);
    }
}
