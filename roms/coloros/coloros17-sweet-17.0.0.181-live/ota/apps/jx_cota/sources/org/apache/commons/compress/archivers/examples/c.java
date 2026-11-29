package org.apache.commons.compress.archivers.examples;

import java.io.IOException;
import java.io.OutputStream;
import java.util.Iterator;
import org.apache.commons.compress.archivers.ArchiveEntry;
import org.apache.commons.compress.archivers.tar.TarArchiveEntry;
import org.apache.commons.compress.archivers.tar.TarFile;
import org.apache.commons.compress.archivers.zip.ZipArchiveEntry;
import org.apache.commons.compress.archivers.zip.ZipFile;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Expander.ArchiveEntrySupplier, Expander.ArchiveEntryBiConsumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7612b;

    public /* synthetic */ c(int i7, Object obj) {
        this.f7611a = i7;
        this.f7612b = obj;
    }

    @Override // org.apache.commons.compress.archivers.examples.Expander.ArchiveEntryBiConsumer
    public void accept(ArchiveEntry archiveEntry, OutputStream outputStream) throws IOException {
        int i7 = this.f7611a;
        Object obj = this.f7612b;
        switch (i7) {
            case 1:
                Expander.lambda$expand$4((TarFile) obj, (TarArchiveEntry) archiveEntry, outputStream);
                break;
            default:
                Expander.lambda$expand$6((ZipFile) obj, (ZipArchiveEntry) archiveEntry, outputStream);
                break;
        }
    }

    @Override // org.apache.commons.compress.archivers.examples.Expander.ArchiveEntrySupplier
    public ArchiveEntry get() {
        return Expander.lambda$expand$3((Iterator) this.f7612b);
    }
}
