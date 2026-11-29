package org.apache.commons.compress.compressors.lz4;

import java.io.Closeable;
import java.io.IOException;
import org.apache.commons.compress.compressors.lz77support.LZ77Compressor;
import org.apache.commons.compress.utils.ByteUtils;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements LZ77Compressor.Callback, ByteUtils.ByteSupplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Closeable f7641a;

    public /* synthetic */ a(Closeable closeable) {
        this.f7641a = closeable;
    }

    @Override // org.apache.commons.compress.compressors.lz77support.LZ77Compressor.Callback
    public void accept(LZ77Compressor.Block block) throws IOException {
        ((BlockLZ4CompressorOutputStream) this.f7641a).lambda$new$0(block);
    }

    @Override // org.apache.commons.compress.utils.ByteUtils.ByteSupplier
    public int getAsByte() {
        return ((FramedLZ4CompressorInputStream) this.f7641a).readOneByte();
    }
}
