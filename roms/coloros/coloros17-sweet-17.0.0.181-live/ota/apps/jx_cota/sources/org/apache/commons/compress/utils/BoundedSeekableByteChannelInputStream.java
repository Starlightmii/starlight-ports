package org.apache.commons.compress.utils;

import java.nio.ByteBuffer;
import java.nio.channels.SeekableByteChannel;

/* JADX INFO: loaded from: classes.dex */
public class BoundedSeekableByteChannelInputStream extends BoundedArchiveInputStream {
    private final SeekableByteChannel channel;

    public BoundedSeekableByteChannelInputStream(long j, long j3, SeekableByteChannel seekableByteChannel) {
        super(j, j3);
        this.channel = seekableByteChannel;
    }

    @Override // org.apache.commons.compress.utils.BoundedArchiveInputStream
    public int read(long j, ByteBuffer byteBuffer) {
        int i7;
        synchronized (this.channel) {
            this.channel.position(j);
            i7 = this.channel.read(byteBuffer);
        }
        byteBuffer.flip();
        return i7;
    }
}
