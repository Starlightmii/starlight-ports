package org.apache.commons.compress.changes;

import defpackage.c8;
import defpackage.u4;
import java.io.IOException;
import java.io.InputStream;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import org.apache.commons.compress.archivers.ArchiveEntry;
import org.apache.commons.compress.archivers.ArchiveInputStream;
import org.apache.commons.compress.archivers.ArchiveOutputStream;
import org.apache.commons.compress.archivers.zip.ZipArchiveEntry;
import org.apache.commons.compress.archivers.zip.ZipFile;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class ChangeSetPerformer<I extends ArchiveInputStream<E>, O extends ArchiveOutputStream<E>, E extends ArchiveEntry> {
    private final Set<org.apache.commons.compress.changes.a> changes;

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public static final class a implements u4 {
        private final ArchiveInputStream<ArchiveEntry> inputStream;
        private ArchiveEntry next;

        public a(ArchiveInputStream<ArchiveEntry> archiveInputStream) {
            this.inputStream = archiveInputStream;
        }

        @Override // defpackage.u4
        public InputStream getInputStream() {
            return this.inputStream;
        }

        @Override // defpackage.u4
        public boolean hasNext() {
            ArchiveEntry nextEntry = this.inputStream.getNextEntry();
            this.next = nextEntry;
            return nextEntry != null;
        }

        @Override // defpackage.u4
        public ArchiveEntry next() {
            return this.next;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public static final class b implements u4 {
        private ZipArchiveEntry currentEntry;
        private final Enumeration<ZipArchiveEntry> nestedEnumeration;
        private final ZipFile zipFile;

        public b(ZipFile zipFile) {
            this.zipFile = zipFile;
            this.nestedEnumeration = zipFile.getEntriesInPhysicalOrder();
        }

        @Override // defpackage.u4
        public InputStream getInputStream() {
            return this.zipFile.getInputStream(this.currentEntry);
        }

        @Override // defpackage.u4
        public boolean hasNext() {
            return this.nestedEnumeration.hasMoreElements();
        }

        @Override // defpackage.u4
        public ZipArchiveEntry next() {
            ZipArchiveEntry zipArchiveEntryNextElement = this.nestedEnumeration.nextElement();
            this.currentEntry = zipArchiveEntryNextElement;
            return zipArchiveEntryNextElement;
        }
    }

    public ChangeSetPerformer(ChangeSet<E> changeSet) {
        this.changes = changeSet.getChanges();
    }

    private void copyStream(InputStream inputStream, O o, E e) throws IOException {
        o.putArchiveEntry(e);
        c8.b(inputStream, o);
        o.closeArchiveEntry();
    }

    private boolean isDeletedLater(Set<org.apache.commons.compress.changes.a> set, E e) {
        String name = e.getName();
        if (set.isEmpty()) {
            return false;
        }
        for (org.apache.commons.compress.changes.a aVar : set) {
            org.apache.commons.compress.changes.a.EnumC0004a type = aVar.getType();
            String targetFileName = aVar.getTargetFileName();
            if (type == org.apache.commons.compress.changes.a.EnumC0004a.DELETE && name.equals(targetFileName)) {
                return true;
            }
            if (type == org.apache.commons.compress.changes.a.EnumC0004a.DELETE_DIR) {
                if (name.startsWith(targetFileName + "/")) {
                    return true;
                }
            }
        }
        return false;
    }

    private ChangeSetResults perform(u4 u4Var, O o) throws IOException {
        ChangeSetResults changeSetResults = new ChangeSetResults();
        LinkedHashSet linkedHashSet = new LinkedHashSet(this.changes);
        Iterator<org.apache.commons.compress.changes.a> it = linkedHashSet.iterator();
        while (it.hasNext()) {
            org.apache.commons.compress.changes.a next = it.next();
            if (next.getType() == org.apache.commons.compress.changes.a.EnumC0004a.ADD && next.isReplaceMode()) {
                copyStream(next.getInputStream(), o, next.getEntry());
                it.remove();
                changeSetResults.addedFromChangeSet(next.getEntry().getName());
            }
        }
        while (u4Var.hasNext()) {
            ArchiveEntry next2 = u4Var.next();
            Iterator<org.apache.commons.compress.changes.a> it2 = linkedHashSet.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    if (!isDeletedLater(linkedHashSet, next2) && !changeSetResults.hasBeenAdded(next2.getName())) {
                        copyStream(u4Var.getInputStream(), o, next2);
                        changeSetResults.addedFromStream(next2.getName());
                        break;
                    }
                    break;
                }
                org.apache.commons.compress.changes.a next3 = it2.next();
                org.apache.commons.compress.changes.a.EnumC0004a type = next3.getType();
                String name = next2.getName();
                if (type != org.apache.commons.compress.changes.a.EnumC0004a.DELETE || name == null) {
                    if (type == org.apache.commons.compress.changes.a.EnumC0004a.DELETE_DIR && name != null) {
                        if (name.startsWith(next3.getTargetFileName() + "/")) {
                            changeSetResults.deleted(name);
                            break;
                        }
                    }
                } else if (name.equals(next3.getTargetFileName())) {
                    it2.remove();
                    changeSetResults.deleted(name);
                    break;
                }
            }
        }
        Iterator<org.apache.commons.compress.changes.a> it3 = linkedHashSet.iterator();
        while (it3.hasNext()) {
            org.apache.commons.compress.changes.a next4 = it3.next();
            if (next4.getType() == org.apache.commons.compress.changes.a.EnumC0004a.ADD && !next4.isReplaceMode() && !changeSetResults.hasBeenAdded(next4.getEntry().getName())) {
                copyStream(next4.getInputStream(), o, next4.getEntry());
                it3.remove();
                changeSetResults.addedFromChangeSet(next4.getEntry().getName());
            }
        }
        o.finish();
        return changeSetResults;
    }

    public ChangeSetResults perform(I i, O o) {
        return perform(new a(i), o);
    }

    public ChangeSetResults perform(ZipFile zipFile, O o) {
        return perform(new b(zipFile), o);
    }
}
