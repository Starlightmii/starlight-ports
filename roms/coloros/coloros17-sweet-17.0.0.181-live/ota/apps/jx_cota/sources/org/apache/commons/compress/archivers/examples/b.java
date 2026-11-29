package org.apache.commons.compress.archivers.examples;

import java.io.IOException;
import java.io.OutputStream;
import org.apache.commons.compress.archivers.ArchiveEntry;
import org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry;
import org.apache.commons.compress.archivers.sevenz.SevenZFile;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Expander.ArchiveEntrySupplier, Expander.ArchiveEntryBiConsumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SevenZFile f7610a;

    public /* synthetic */ b(SevenZFile sevenZFile) {
        this.f7610a = sevenZFile;
    }

    @Override // org.apache.commons.compress.archivers.examples.Expander.ArchiveEntryBiConsumer
    public void accept(ArchiveEntry archiveEntry, OutputStream outputStream) throws IOException {
        Expander.lambda$expand$2(this.f7610a, (SevenZArchiveEntry) archiveEntry, outputStream);
    }

    @Override // org.apache.commons.compress.archivers.examples.Expander.ArchiveEntrySupplier
    public ArchiveEntry get() {
        return this.f7610a.getNextEntry();
    }
}
