package org.apache.commons.compress.archivers.jar;

import java.security.cert.Certificate;
import java.util.jar.Attributes;
import java.util.jar.JarEntry;
import java.util.zip.ZipEntry;
import org.apache.commons.compress.archivers.zip.ZipArchiveEntry;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class JarArchiveEntry extends ZipArchiveEntry {
    public JarArchiveEntry(JarEntry jarEntry) {
        super(jarEntry);
    }

    @Deprecated
    public Certificate[] getCertificates() {
        return null;
    }

    @Deprecated
    public Attributes getManifestAttributes() {
        return null;
    }

    public JarArchiveEntry(String str) {
        super(str);
    }

    public JarArchiveEntry(ZipArchiveEntry zipArchiveEntry) {
        super(zipArchiveEntry);
    }

    public JarArchiveEntry(ZipEntry zipEntry) {
        super(zipEntry);
    }
}
