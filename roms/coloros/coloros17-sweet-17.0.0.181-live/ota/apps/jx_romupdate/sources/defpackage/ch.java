package defpackage;

import androidx.annotation.NonNull;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public abstract class ch {
    public ch() {
        ih ihVar = new ih();
        ihVar.a = new hh(ihVar);
        VarHandle.storeStoreFence();
        this(ihVar);
    }

    @NonNull
    public abstract ih a();

    public ch(@NonNull ih ihVar) {
    }
}
