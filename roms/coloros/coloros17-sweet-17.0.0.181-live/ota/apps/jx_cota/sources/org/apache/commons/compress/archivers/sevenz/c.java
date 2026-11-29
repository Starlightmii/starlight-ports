package org.apache.commons.compress.archivers.sevenz;

import java.io.Writer;
import java.nio.channels.SeekableByteChannel;
import java.nio.file.Path;
import java.util.Objects;
import java.util.function.Predicate;
import org.apache.commons.compress.archivers.tar.TarArchiveEntry;
import org.apache.commons.compress.archivers.tar.TarArchiveStructSparse;
import org.apache.commons.compress.archivers.zip.UnparseableExtraFieldData;
import org.apache.commons.compress.archivers.zip.ZipExtraField;
import org.apache.commons.compress.archivers.zip.ZipSplitReadOnlySeekableByteChannel;
import org.apache.commons.io.comparator.CompositeFileComparator;
import org.apache.commons.io.file.DeleteOption;
import org.apache.commons.io.file.PathUtils;
import org.apache.commons.io.file.StandardDeleteOption;
import org.apache.commons.lang3.concurrent.BackgroundInitializer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7618a;

    public /* synthetic */ c(int i7) {
        this.f7618a = i7;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f7618a) {
            case 0:
                return Objects.nonNull((SevenZArchiveEntry) obj);
            case 1:
                return SevenZOutputFile.lambda$writeFileEmptyStreams$1((SevenZArchiveEntry) obj);
            case 2:
                return TarArchiveEntry.lambda$getOrderedSparseHeaders$0((TarArchiveStructSparse) obj);
            case 3:
                return UnparseableExtraFieldData.class.isInstance((ZipExtraField) obj);
            case 4:
                return ZipSplitReadOnlySeekableByteChannel.lambda$buildFromLastSplitSegment$0((Path) obj);
            case 5:
                return ((SeekableByteChannel) obj).isOpen();
            case 6:
                return CompositeFileComparator.lambda$compare$2((Integer) obj);
            case 7:
                return PathUtils.lambda$overrideReadOnly$2((DeleteOption) obj);
            case 8:
                return StandardDeleteOption.lambda$overrideReadOnly$0((DeleteOption) obj);
            case 9:
                return Objects.nonNull((Writer) obj);
            case 10:
                return ((BackgroundInitializer) obj).isInitialized();
            default:
                return Objects.nonNull((Throwable) obj);
        }
    }
}
