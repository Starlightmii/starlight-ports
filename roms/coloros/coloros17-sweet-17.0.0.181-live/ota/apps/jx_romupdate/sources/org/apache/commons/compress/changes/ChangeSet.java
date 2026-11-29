package org.apache.commons.compress.changes;

import java.io.InputStream;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.regex.Pattern;
import org.apache.commons.compress.archivers.ArchiveEntry;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class ChangeSet<E extends ArchiveEntry> {
    private final Set<a> changes = new LinkedHashSet();

    private void addAddition(a aVar) {
        if (a.EnumC0004a.ADD != aVar.getType() || aVar.getInputStream() == null) {
            return;
        }
        if (!this.changes.isEmpty()) {
            Iterator<a> it = this.changes.iterator();
            while (it.hasNext()) {
                a next = it.next();
                if (next.getType() == a.EnumC0004a.ADD && next.getEntry() != null && next.getEntry().equals(aVar.getEntry())) {
                    if (aVar.isReplaceMode()) {
                        it.remove();
                        this.changes.add(aVar);
                        return;
                    }
                    return;
                }
            }
        }
        this.changes.add(aVar);
    }

    private void addDeletion(a aVar) {
        String name;
        if ((a.EnumC0004a.DELETE == aVar.getType() || a.EnumC0004a.DELETE_DIR == aVar.getType()) && aVar.getTargetFileName() != null) {
            String targetFileName = aVar.getTargetFileName();
            Pattern patternCompile = Pattern.compile(targetFileName + "/.*");
            if (targetFileName != null && !this.changes.isEmpty()) {
                Iterator<a> it = this.changes.iterator();
                while (it.hasNext()) {
                    a next = it.next();
                    if (next.getType() == a.EnumC0004a.ADD && next.getEntry() != null && (name = next.getEntry().getName()) != null && ((a.EnumC0004a.DELETE == aVar.getType() && targetFileName.equals(name)) || (a.EnumC0004a.DELETE_DIR == aVar.getType() && patternCompile.matcher(name).matches()))) {
                        it.remove();
                    }
                }
            }
            this.changes.add(aVar);
        }
    }

    public void add(E e, InputStream inputStream, boolean z) {
        addAddition(new a(e, inputStream, z));
    }

    public void delete(String str) {
        addDeletion(new a(str, a.EnumC0004a.DELETE));
    }

    public void deleteDir(String str) {
        addDeletion(new a(str, a.EnumC0004a.DELETE_DIR));
    }

    public Set<a> getChanges() {
        return new LinkedHashSet(this.changes);
    }

    public void add(E e, InputStream inputStream) {
        add(e, inputStream, true);
    }
}
