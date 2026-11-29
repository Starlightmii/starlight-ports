package org.apache.commons.compress.compressors;

import java.io.InputStream;
import java.io.OutputStream;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public interface CompressorStreamProvider {
    CompressorInputStream createCompressorInputStream(String str, InputStream inputStream, boolean z10);

    CompressorOutputStream createCompressorOutputStream(String str, OutputStream outputStream);

    Set<String> getInputStreamCompressorNames();

    Set<String> getOutputStreamCompressorNames();
}
