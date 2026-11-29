package defpackage;

import java.nio.file.Path;
import java.util.function.IntFunction;
import org.apache.commons.compress.archivers.zip.ZipFile;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class nh implements IntFunction {
    public /* synthetic */ long a;
    public /* synthetic */ Path b;
    public /* synthetic */ Path c;
    public /* synthetic */ String d;

    @Override // java.util.function.IntFunction
    public final Object apply(int i) {
        return ZipFile.lambda$openZipChannel$0(this.a, this.b, this.c, this.d, i);
    }
}
