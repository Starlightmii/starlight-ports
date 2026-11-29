package com.oplus.nearx.protobuff.wire;

import com.oplus.nearx.protobuff.wire.Message;
import com.oplus.nearx.protobuff.wire.c;
import java.io.IOException;
import java.io.ObjectStreamException;
import java.io.OutputStream;
import java.io.Serializable;
import okio.Buffer;
import okio.BufferedSink;
import okio.ByteString;
import okio.Okio;

/* JADX INFO: loaded from: classes.dex */
public abstract class Message<M extends Message<M, B>, B extends c> implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient g f7900a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final transient ByteString f7901b;
    transient int cachedSerializedSize = 0;
    protected transient int hashCode = 0;

    public Message(g gVar, ByteString byteString) {
        if (gVar == null) {
            throw new NullPointerException("adapter == null");
        }
        if (byteString == null) {
            throw new NullPointerException("unknownFields == null");
        }
        this.f7900a = gVar;
        this.f7901b = byteString;
    }

    public final g adapter() {
        return this.f7900a;
    }

    public final void encode(OutputStream outputStream) throws IOException {
        g gVar = this.f7900a;
        gVar.getClass();
        if (outputStream == null) {
            throw new NullPointerException("stream == null");
        }
        BufferedSink bufferedSinkBuffer = Okio.buffer(Okio.sink(outputStream));
        gVar.e(bufferedSinkBuffer, this);
        bufferedSinkBuffer.emit();
    }

    public abstract c newBuilder();

    public String toString() {
        this.f7900a.getClass();
        return toString();
    }

    public final ByteString unknownFields() {
        ByteString byteString = this.f7901b;
        return byteString != null ? byteString : ByteString.EMPTY;
    }

    public final M withoutUnknownFields() {
        newBuilder();
        throw null;
    }

    public final Object writeReplace() throws ObjectStreamException {
        return new MessageSerializedForm(encode(), getClass());
    }

    public final void encode(BufferedSink bufferedSink) throws IOException {
        this.f7900a.e(bufferedSink, this);
    }

    public final byte[] encode() {
        g gVar = this.f7900a;
        gVar.getClass();
        Buffer buffer = new Buffer();
        try {
            gVar.e(buffer, this);
            return buffer.readByteArray();
        } catch (IOException e3) {
            throw new AssertionError(e3);
        }
    }
}
