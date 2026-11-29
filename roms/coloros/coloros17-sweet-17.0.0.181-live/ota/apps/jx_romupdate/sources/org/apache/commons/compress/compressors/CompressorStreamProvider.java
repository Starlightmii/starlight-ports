package org.apache.commons.compress.compressors;

import java.io.InputStream;
import java.io.OutputStream;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public interface CompressorStreamProvider {
    CompressorInputStream createCompressorInputStream(String str, InputStream inputStream, boolean z);

    CompressorOutputStream createCompressorOutputStream(String str, OutputStream outputStream);

    Set<String> getInputStreamCompressorNames();

    Set<String> getOutputStreamCompressorNames();
}
