package com.squareup.wire;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Field;
import java.util.Collections;
import java.util.LinkedHashMap;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;
import okio.Okio;

/* JADX INFO: loaded from: classes2.dex */
public abstract class h {
    public static final h BOOL;
    public static final h BYTES;
    public static final h DOUBLE;
    public static final h FIXED32;
    public static final h FIXED64;
    private static final int FIXED_32_SIZE = 4;
    private static final int FIXED_64_SIZE = 8;
    private static final int FIXED_BOOL_SIZE = 1;
    public static final h FLOAT;
    public static final h INT32;
    public static final h INT64;
    public static final h SFIXED32;
    public static final h SFIXED64;
    public static final h SINT32;
    public static final h SINT64;
    public static final h STRING;
    public static final h UINT32;
    public static final h UINT64;
    private final FieldEncoding fieldEncoding;
    final Class<?> javaType;
    h packedAdapter;
    h repeatedAdapter;

    static {
        FieldEncoding fieldEncoding = FieldEncoding.VARINT;
        BOOL = new e(fieldEncoding, Boolean.class, 4);
        Class<Integer> cls = Integer.class;
        INT32 = new e(fieldEncoding, cls, 5);
        UINT32 = new e(fieldEncoding, cls, 6);
        SINT32 = new e(fieldEncoding, cls, 7);
        FieldEncoding fieldEncoding2 = FieldEncoding.FIXED32;
        e eVar = new e(fieldEncoding2, cls, 8);
        FIXED32 = eVar;
        SFIXED32 = eVar;
        Class<Long> cls2 = Long.class;
        INT64 = new e(fieldEncoding, cls2, 9);
        UINT64 = new e(fieldEncoding, cls2, 10);
        SINT64 = new e(fieldEncoding, cls2, 11);
        FieldEncoding fieldEncoding3 = FieldEncoding.FIXED64;
        e eVar2 = new e(fieldEncoding3, cls2, 12);
        FIXED64 = eVar2;
        SFIXED64 = eVar2;
        FLOAT = new e(fieldEncoding2, Float.class, 0);
        DOUBLE = new e(fieldEncoding3, Double.class, 1);
        FieldEncoding fieldEncoding4 = FieldEncoding.LENGTH_DELIMITED;
        STRING = new e(fieldEncoding4, String.class, 2);
        BYTES = new e(fieldEncoding4, ByteString.class, 3);
    }

    public h(FieldEncoding fieldEncoding, Class cls) {
        this.fieldEncoding = fieldEncoding;
        this.javaType = cls;
    }

    public static <M extends Message> h get(M m4) {
        return get(m4.getClass());
    }

    public static <E> k newEnumAdapter(Class<E> cls) {
        return new k(cls);
    }

    public static <K, V> h newMapAdapter(h hVar, h hVar2) {
        return new f(hVar, hVar2);
    }

    public static <M extends Message<M, B>, B extends d> h newMessageAdapter(Class<M> cls) {
        try {
            Class<?> cls2 = Class.forName(cls.getName().concat("$Builder"));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Field field : cls.getDeclaredFields()) {
                m mVar = (m) field.getAnnotation(m.class);
                if (mVar != null) {
                    linkedHashMap.put(Integer.valueOf(mVar.tag()), new b(mVar, field, cls2));
                }
            }
            return new l(cls, cls2, Collections.unmodifiableMap(linkedHashMap));
        } catch (ClassNotFoundException unused) {
            throw new IllegalArgumentException("No builder class found for message type ".concat(cls.getName()));
        }
    }

    public final h asPacked() {
        h hVar = this.packedAdapter;
        if (hVar != null) {
            return hVar;
        }
        FieldEncoding fieldEncoding = this.fieldEncoding;
        FieldEncoding fieldEncoding2 = FieldEncoding.LENGTH_DELIMITED;
        if (fieldEncoding == fieldEncoding2) {
            throw new IllegalArgumentException("Unable to pack a length-delimited type.");
        }
        f fVar = new f(this, fieldEncoding2, 0);
        this.packedAdapter = fVar;
        return fVar;
    }

    public final h asRepeated() {
        h hVar = this.repeatedAdapter;
        if (hVar != null) {
            return hVar;
        }
        f fVar = new f(this, this.fieldEncoding, 1);
        this.repeatedAdapter = fVar;
        return fVar;
    }

    public abstract Object decode(i iVar);

    public final Object decode(byte[] bArr) throws IOException {
        e9.a.e(bArr, "bytes == null");
        return decode(new Buffer().write(bArr));
    }

    public abstract void encode(j jVar, Object obj);

    public final void encode(BufferedSink bufferedSink, Object obj) throws IOException {
        e9.a.e(obj, "value == null");
        e9.a.e(bufferedSink, "sink == null");
        encode(new j(bufferedSink), obj);
    }

    public void encodeWithTag(j jVar, int i9, Object obj) throws IOException {
        FieldEncoding fieldEncoding = this.fieldEncoding;
        jVar.getClass();
        jVar.d((i9 << 3) | fieldEncoding.value);
        if (this.fieldEncoding == FieldEncoding.LENGTH_DELIMITED) {
            jVar.d(encodedSize(obj));
        }
        encode(jVar, obj);
    }

    public abstract int encodedSize(Object obj);

    public int encodedSizeWithTag(int i9, Object obj) {
        int iEncodedSize = encodedSize(obj);
        if (this.fieldEncoding == FieldEncoding.LENGTH_DELIMITED) {
            iEncodedSize += j.a(iEncodedSize);
        }
        return j.a(FieldEncoding.VARINT.value | (i9 << 3)) + iEncodedSize;
    }

    public Object redact(Object obj) {
        return null;
    }

    public String toString(Object obj) {
        return obj.toString();
    }

    public h withLabel(WireField$Label wireField$Label) {
        if (wireField$Label.isRepeated()) {
            return wireField$Label.isPacked() ? asPacked() : asRepeated();
        }
        return this;
    }

    public static <M> h get(Class<M> cls) {
        try {
            return (h) cls.getField("ADAPTER").get(null);
        } catch (IllegalAccessException | NoSuchFieldException e3) {
            throw new IllegalArgumentException("failed to access " + cls.getName() + "#ADAPTER", e3);
        }
    }

    public final Object decode(ByteString byteString) throws IOException {
        e9.a.e(byteString, "bytes == null");
        return decode(new Buffer().write(byteString));
    }

    public static h get(String str) {
        try {
            int iIndexOf = str.indexOf(35);
            String strSubstring = str.substring(0, iIndexOf);
            return (h) Class.forName(strSubstring).getField(str.substring(iIndexOf + 1)).get(null);
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e3) {
            throw new IllegalArgumentException(androidx.view.e.D("failed to access ", str), e3);
        }
    }

    public final byte[] encode(Object obj) {
        e9.a.e(obj, "value == null");
        Buffer buffer = new Buffer();
        try {
            encode(buffer, obj);
            return buffer.readByteArray();
        } catch (IOException e3) {
            throw new AssertionError(e3);
        }
    }

    public final Object decode(InputStream inputStream) throws IOException {
        e9.a.e(inputStream, "stream == null");
        return decode(Okio.buffer(Okio.source(inputStream)));
    }

    public final Object decode(BufferedSource bufferedSource) throws IOException {
        e9.a.e(bufferedSource, "source == null");
        return decode(new i(bufferedSource));
    }

    public final void encode(OutputStream outputStream, Object obj) throws IOException {
        e9.a.e(obj, "value == null");
        e9.a.e(outputStream, "stream == null");
        BufferedSink bufferedSinkBuffer = Okio.buffer(Okio.sink(outputStream));
        encode(bufferedSinkBuffer, obj);
        bufferedSinkBuffer.emit();
    }
}
