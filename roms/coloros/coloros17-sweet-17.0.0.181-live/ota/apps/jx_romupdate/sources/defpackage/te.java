package defpackage;

import java.io.FilterInputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class te extends x {
    private final Path path;

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public class a extends FilterInputStream {
        public a(InputStream inputStream) {
            super(inputStream);
        }

        @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            try {
                super.close();
            } finally {
                try {
                    Files.deleteIfExists(te.this.path);
                } catch (IOException unused) {
                }
            }
        }
    }

    public te() throws IOException {
        Path pathCreateTempFile = Files.createTempFile("commons-compress", "packtemp", new FileAttribute[0]);
        this.path = pathCreateTempFile;
        pathCreateTempFile.toFile().deleteOnExit();
        ((FilterOutputStream) this).out = Files.newOutputStream(pathCreateTempFile, new OpenOption[0]);
    }

    @Override // defpackage.x
    public InputStream createInputStream() throws IOException {
        ((FilterOutputStream) this).out.close();
        return new a(Files.newInputStream(this.path, new OpenOption[0]));
    }
}
