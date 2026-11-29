package org.apache.commons.compress.archivers.zip;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public interface ZipEncoding {
    boolean canEncode(String str);

    String decode(byte[] bArr);

    ByteBuffer encode(String str);
}
