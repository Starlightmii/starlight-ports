package defpackage;

import java.nio.channels.SeekableByteChannel;
import java.nio.file.Path;
import java.util.Objects;
import java.util.function.Predicate;
import org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry;
import org.apache.commons.compress.archivers.sevenz.SevenZOutputFile;
import org.apache.commons.compress.archivers.tar.TarArchiveEntry;
import org.apache.commons.compress.archivers.tar.TarArchiveStructSparse;
import org.apache.commons.compress.archivers.zip.UnparseableExtraFieldData;
import org.apache.commons.compress.archivers.zip.ZipExtraField;
import org.apache.commons.compress.archivers.zip.ZipSplitReadOnlySeekableByteChannel;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wa implements Predicate {
    public final /* synthetic */ int a;

    public /* synthetic */ wa(int i) {
        this.a = i;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.a) {
            case 0:
                return ((SeekableByteChannel) obj).isOpen();
            case 1:
                return Objects.nonNull((SevenZArchiveEntry) obj);
            case 2:
                return SevenZOutputFile.lambda$writeFileEmptyStreams$1((SevenZArchiveEntry) obj);
            case 3:
                return TarArchiveEntry.lambda$getOrderedSparseHeaders$0((TarArchiveStructSparse) obj);
            case 4:
                return UnparseableExtraFieldData.class.isInstance((ZipExtraField) obj);
            default:
                return ZipSplitReadOnlySeekableByteChannel.lambda$buildFromLastSplitSegment$0((Path) obj);
        }
    }
}
