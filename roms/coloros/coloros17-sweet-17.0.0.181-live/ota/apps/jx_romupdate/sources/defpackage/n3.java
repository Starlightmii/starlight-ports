package defpackage;

import java.util.AbstractMap;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.function.Consumer;
import org.apache.commons.compress.archivers.ArchiveStreamFactory;
import org.apache.commons.compress.archivers.ArchiveStreamProvider;
import org.apache.commons.compress.compressors.CompressorStreamFactory;
import org.apache.commons.compress.compressors.CompressorStreamProvider;
import org.apache.commons.compress.harmony.pack200.CPMethodOrField;
import org.apache.commons.compress.harmony.pack200.CpBands;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n3 implements Consumer {
    public final /* synthetic */ int a;
    public /* synthetic */ AbstractMap b;
    public /* synthetic */ Object c;

    public /* synthetic */ n3(int i) {
        this.a = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                ArchiveStreamFactory.lambda$putAll$4((TreeMap) this.b, (ArchiveStreamProvider) this.c, (String) obj);
                break;
            case 1:
                CompressorStreamFactory.lambda$putAll$4((TreeMap) this.b, (CompressorStreamProvider) this.c, (String) obj);
                break;
            default:
                CpBands.lambda$addIndices$1((HashMap) this.b, (HashMap) this.c, (CPMethodOrField) obj);
                break;
        }
    }
}
