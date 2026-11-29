package org.apache.commons.compress.changes;

import java.io.InputStream;
import java.util.Objects;
import org.apache.commons.compress.archivers.ArchiveEntry;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    private final ArchiveEntry entry;
    private final InputStream inputStream;
    private final boolean replaceMode;
    private final String targetFileName;
    private final EnumC0004a type;

    /* JADX INFO: renamed from: org.apache.commons.compress.changes.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public enum EnumC0004a {
        DELETE,
        ADD,
        MOVE,
        DELETE_DIR
    }

    public a(ArchiveEntry archiveEntry, InputStream inputStream, boolean z) {
        Objects.requireNonNull(archiveEntry, "archiveEntry");
        this.entry = archiveEntry;
        Objects.requireNonNull(inputStream, "inputStream");
        this.inputStream = inputStream;
        this.type = EnumC0004a.ADD;
        this.targetFileName = null;
        this.replaceMode = z;
    }

    public ArchiveEntry getEntry() {
        return this.entry;
    }

    public InputStream getInputStream() {
        return this.inputStream;
    }

    public String getTargetFileName() {
        return this.targetFileName;
    }

    public EnumC0004a getType() {
        return this.type;
    }

    public boolean isReplaceMode() {
        return this.replaceMode;
    }

    public a(String str, EnumC0004a enumC0004a) {
        Objects.requireNonNull(str, "fileName");
        this.targetFileName = str;
        this.type = enumC0004a;
        this.inputStream = null;
        this.entry = null;
        this.replaceMode = true;
    }
}
