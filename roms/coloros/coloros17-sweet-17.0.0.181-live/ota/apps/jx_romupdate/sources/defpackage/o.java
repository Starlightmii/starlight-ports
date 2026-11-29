package defpackage;

import java.io.File;
import java.nio.file.Path;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class o extends v {
    @Override // defpackage.v
    public final Path getPath() {
        return ((File) this.a).toPath();
    }
}
