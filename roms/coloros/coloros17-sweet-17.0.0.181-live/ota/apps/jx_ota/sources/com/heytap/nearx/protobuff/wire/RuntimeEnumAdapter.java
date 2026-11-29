package com.heytap.nearx.protobuff.wire;

import com.heytap.nearx.protobuff.wire.WireEnum;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
final class RuntimeEnumAdapter<E extends WireEnum> extends ProtoAdapter<E> {
    private Method fromValueMethod;
    private final Class<E> type;

    public RuntimeEnumAdapter(Class<E> cls) {
        super(FieldEncoding.VARINT, cls);
        this.type = cls;
    }

    private Method getFromValueMethod() {
        Method method = this.fromValueMethod;
        if (method != null) {
            return method;
        }
        try {
            Method method2 = this.type.getMethod("fromValue", Integer.TYPE);
            this.fromValueMethod = method2;
            return method2;
        } catch (NoSuchMethodException e3) {
            throw new AssertionError(e3);
        }
    }

    @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
    public E decode(ProtoReader protoReader) throws IOException {
        int varint32 = protoReader.readVarint32();
        try {
            E e3 = (E) getFromValueMethod().invoke(null, Integer.valueOf(varint32));
            if (e3 != null) {
                return e3;
            }
            throw new ProtoAdapter.EnumConstantNotFoundException(varint32, this.type);
        } catch (IllegalAccessException | InvocationTargetException e10) {
            throw new AssertionError(e10);
        }
    }

    @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, E e3) throws IOException {
        protoWriter.writeVarint32(e3.getValue());
    }

    @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
    public int encodedSize(E e3) {
        return ProtoWriter.varint32Size(e3.getValue());
    }

    public boolean equals(Object obj) {
        return (obj instanceof RuntimeEnumAdapter) && ((RuntimeEnumAdapter) obj).type == this.type;
    }

    public int hashCode() {
        return this.type.hashCode();
    }
}
