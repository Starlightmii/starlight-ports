package defpackage;

import java.io.File;
import java.nio.channels.SeekableByteChannel;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.function.Consumer;
import org.apache.commons.compress.archivers.zip.ZipSplitReadOnlySeekableByteChannel;
import org.apache.commons.compress.harmony.unpack200.IcTuple;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ld implements Consumer {
    public final /* synthetic */ int a;
    public /* synthetic */ ArrayList b;

    public /* synthetic */ ld(int i) {
        this.a = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.a;
        ArrayList arrayList = this.b;
        switch (i) {
            case 0:
                arrayList.remove((IcTuple) obj);
                break;
            case 1:
                arrayList.add((Path) obj);
                break;
            case 2:
                ZipSplitReadOnlySeekableByteChannel.lambda$forFiles$2(arrayList, (File) obj);
                break;
            default:
                arrayList.add((SeekableByteChannel) obj);
                break;
        }
    }
}
