package okhttp3;

import defpackage.k3;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public interface Authenticator {
    public static final Authenticator NONE = new k3();

    /* JADX INFO: Access modifiers changed from: private */
    static /* synthetic */ Request lambda$static$0(Route route, Response response) {
        return null;
    }

    @Nullable
    Request authenticate(@Nullable Route route, Response response);
}
