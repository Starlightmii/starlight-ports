package com.squareup.wire;

import java.io.IOException;
import okio.Buffer;
import okio.ByteString;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d {
    Buffer unknownFieldsBuffer;
    j unknownFieldsWriter;

    public final d addUnknownField(int i9, FieldEncoding fieldEncoding, Object obj) {
        if (this.unknownFieldsWriter == null) {
            Buffer buffer = new Buffer();
            this.unknownFieldsBuffer = buffer;
            this.unknownFieldsWriter = new j(buffer);
        }
        try {
            fieldEncoding.rawProtoAdapter().encodeWithTag(this.unknownFieldsWriter, i9, obj);
            return this;
        } catch (IOException unused) {
            throw new AssertionError();
        }
    }

    public final d addUnknownFields(ByteString byteString) {
        if (byteString.size() > 0) {
            if (this.unknownFieldsWriter == null) {
                Buffer buffer = new Buffer();
                this.unknownFieldsBuffer = buffer;
                this.unknownFieldsWriter = new j(buffer);
            }
            try {
                this.unknownFieldsWriter.c(byteString);
            } catch (IOException unused) {
                throw new AssertionError();
            }
        }
        return this;
    }

    public abstract Message build();

    public final ByteString buildUnknownFields() {
        Buffer buffer = this.unknownFieldsBuffer;
        return buffer != null ? buffer.clone().readByteString() : ByteString.EMPTY;
    }

    public final d clearUnknownFields() {
        this.unknownFieldsWriter = null;
        this.unknownFieldsBuffer = null;
        return this;
    }
}
