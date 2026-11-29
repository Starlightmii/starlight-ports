package com.oppo.obus.common.protobuf;

import com.oppo.obus.common.configmetadata.core.exception.ProtobufDeserializationException;
import com.oppo.obus.common.configmetadata.core.exception.ProtobufSerializationException;
import ie.b;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public interface ProtobufSerializable extends Serializable {
    static <T extends ProtobufSerializable> T fromPb(Class<T> cls, byte[] bArr) throws ProtobufDeserializationException {
        b.a();
        throw new ProtobufDeserializationException("no resolver");
    }

    default byte[] toPb() throws ProtobufSerializationException {
        b.a();
        throw new ProtobufSerializationException("no resolver");
    }
}
