package defpackage;

import java.util.Comparator;
import okhttp3.CipherSuite;
import org.apache.commons.compress.archivers.dump.DumpArchiveEntry;
import org.apache.commons.compress.archivers.dump.DumpArchiveInputStream;
import org.apache.commons.compress.harmony.pack200.Archive;
import org.apache.commons.compress.harmony.pack200.ClassBands;
import org.apache.commons.compress.harmony.pack200.NewAttributeBands;
import org.apache.commons.compress.harmony.pack200.PackingUtils;
import org.apache.commons.compress.harmony.unpack200.IcBands;
import org.apache.commons.compress.harmony.unpack200.IcTuple;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w4 implements Comparator {
    public final /* synthetic */ int a;

    public /* synthetic */ w4(int i) {
        this.a = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                return CipherSuite.lambda$static$0((String) obj, (String) obj2);
            case 1:
                return ClassBands.lambda$finaliseBands$2((NewAttributeBands) obj, (NewAttributeBands) obj2);
            case 2:
                return DumpArchiveInputStream.lambda$new$0((DumpArchiveEntry) obj, (DumpArchiveEntry) obj2);
            case 3:
                return IcBands.lambda$getRelevantIcTuples$0((IcTuple) obj, (IcTuple) obj2);
            case 4:
                return PackingUtils.lambda$reorderPackingFiles$0((Archive.a) obj, (Archive.a) obj2);
            default:
                return ((String) obj).compareTo((String) obj2);
        }
    }
}
