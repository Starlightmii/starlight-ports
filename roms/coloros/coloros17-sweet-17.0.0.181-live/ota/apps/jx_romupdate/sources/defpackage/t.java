package defpackage;

import java.net.URI;
import java.nio.file.Path;
import java.nio.file.Paths;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class t extends v {
    @Override // defpackage.v
    public final Path getPath() {
        return Paths.get((URI) this.a);
    }
}
