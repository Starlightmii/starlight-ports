package defpackage;

import java.nio.file.Path;
import java.util.function.Predicate;
import java.util.regex.Pattern;
import org.apache.commons.compress.archivers.zip.ZipArchiveEntry;
import org.apache.commons.compress.archivers.zip.ZipEncodingHelper;
import org.apache.commons.compress.archivers.zip.ZipExtraField;
import org.apache.commons.compress.archivers.zip.ZipShort;
import org.apache.commons.compress.archivers.zip.ZipSplitReadOnlySeekableByteChannel;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements Predicate {
    public final /* synthetic */ int a;
    public /* synthetic */ Object b;

    public /* synthetic */ j(int i) {
        this.a = i;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i = this.a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                return k.lambda$isOptionInstance$0(obj2, (Class) obj);
            case 1:
                return ZipArchiveEntry.lambda$findMatching$0((ZipShort) obj2, (ZipExtraField) obj);
            case 2:
                return ZipEncodingHelper.lambda$isUTF8Alias$0((String) obj2, (String) obj);
            default:
                return ZipSplitReadOnlySeekableByteChannel.lambda$buildFromLastSplitSegment$1((Pattern) obj2, (Path) obj);
        }
    }
}
