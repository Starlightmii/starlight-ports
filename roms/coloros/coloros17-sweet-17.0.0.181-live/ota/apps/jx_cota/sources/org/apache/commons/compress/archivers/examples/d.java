package org.apache.commons.compress.archivers.examples;

import java.io.OutputStream;
import org.apache.commons.compress.archivers.ArchiveEntry;
import org.apache.commons.compress.archivers.ArchiveInputStream;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Expander.ArchiveEntrySupplier, Expander.ArchiveEntryBiConsumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArchiveInputStream f7613a;

    public /* synthetic */ d(ArchiveInputStream archiveInputStream) {
        this.f7613a = archiveInputStream;
    }

    @Override // org.apache.commons.compress.archivers.examples.Expander.ArchiveEntryBiConsumer
    public void accept(ArchiveEntry archiveEntry, OutputStream outputStream) {
        IOUtils.copy(this.f7613a, outputStream);
    }

    @Override // org.apache.commons.compress.archivers.examples.Expander.ArchiveEntrySupplier
    public ArchiveEntry get() {
        return Expander.lambda$expand$0(this.f7613a);
    }
}
