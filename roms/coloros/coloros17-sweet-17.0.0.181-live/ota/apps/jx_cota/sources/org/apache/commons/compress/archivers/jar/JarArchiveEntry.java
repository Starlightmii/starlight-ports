package org.apache.commons.compress.archivers.jar;

import java.security.cert.Certificate;
import java.util.jar.Attributes;
import java.util.jar.JarEntry;
import java.util.zip.ZipEntry;
import org.apache.commons.compress.archivers.zip.ZipArchiveEntry;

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
