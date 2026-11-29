package com.squareup.wire;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class l extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f8476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Class f8477b;
    public final Map c;

    public l(Class cls, Class cls2, Map map) {
        super(FieldEncoding.LENGTH_DELIMITED, cls);
        this.f8476a = cls;
        this.f8477b = cls2;
        this.c = map;
    }

    @Override // com.squareup.wire.h
    public final Object decode(i iVar) throws IOException {
        try {
            d dVar = (d) this.f8477b.newInstance();
            long jC = iVar.c();
            while (true) {
                int iF = iVar.f();
                if (iF == -1) {
                    iVar.d(jC);
                    return dVar.build();
                }
                b bVar = (b) this.c.get(Integer.valueOf(iF));
                if (bVar != null) {
                    String str = bVar.d;
                    try {
                        Object objDecode = (!str.isEmpty() ? bVar.a() : bVar.d()).decode(iVar);
                        if (bVar.f8451a.isRepeated()) {
                            ((List) bVar.b(dVar)).add(objDecode);
                        } else if (str.isEmpty()) {
                            bVar.c(dVar, objDecode);
                        } else {
                            ((Map) bVar.b(dVar)).putAll((Map) objDecode);
                        }
                    } catch (ProtoAdapter$EnumConstantNotFoundException e3) {
                        dVar.addUnknownField(iF, FieldEncoding.VARINT, Long.valueOf(e3.value));
                    }
                } else {
                    FieldEncoding fieldEncoding = iVar.f8472h;
                    dVar.addUnknownField(iF, fieldEncoding, fieldEncoding.rawProtoAdapter().decode(iVar));
                }
            }
        } catch (IllegalAccessException | InstantiationException e10) {
            throw new AssertionError(e10);
        }
    }

    @Override // com.squareup.wire.h
    public final void encode(j jVar, Object obj) throws IOException {
        Message message = (Message) obj;
        for (b bVar : this.c.values()) {
            bVar.getClass();
            try {
                Object obj2 = bVar.f8455g.get(message);
                if (obj2 != null) {
                    bVar.a().encodeWithTag(jVar, bVar.c, obj2);
                }
            } catch (IllegalAccessException e3) {
                throw new AssertionError(e3);
            }
        }
        jVar.c(message.unknownFields());
    }

    @Override // com.squareup.wire.h
    public final int encodedSize(Object obj) {
        Message message = (Message) obj;
        int i9 = message.cachedSerializedSize;
        if (i9 != 0) {
            return i9;
        }
        int iEncodedSizeWithTag = 0;
        for (b bVar : this.c.values()) {
            bVar.getClass();
            try {
                Object obj2 = bVar.f8455g.get(message);
                if (obj2 != null) {
                    iEncodedSizeWithTag += bVar.a().encodedSizeWithTag(bVar.c, obj2);
                }
            } catch (IllegalAccessException e3) {
                throw new AssertionError(e3);
            }
        }
        int size = iEncodedSizeWithTag + message.unknownFields().size();
        message.cachedSerializedSize = size;
        return size;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof l) && ((l) obj).f8476a == this.f8476a;
    }

    public final int hashCode() {
        return this.f8476a.hashCode();
    }

    @Override // com.squareup.wire.h
    public final Object redact(Object obj) {
        d dVarNewBuilder = ((Message) obj).newBuilder();
        for (b bVar : this.c.values()) {
            boolean z10 = bVar.f8454f;
            WireField$Label wireField$Label = bVar.f8451a;
            if (z10 && wireField$Label == WireField$Label.REQUIRED) {
                throw new UnsupportedOperationException(dc.a.i(new StringBuilder("Field '"), bVar.f8452b, "' in ", this.javaType.getName(), " is required and cannot be redacted."));
            }
            boolean zIsAssignableFrom = Message.class.isAssignableFrom(bVar.d().javaType);
            if (bVar.f8454f || (zIsAssignableFrom && !wireField$Label.isRepeated())) {
                Object objB = bVar.b(dVarNewBuilder);
                if (objB != null) {
                    bVar.c(dVarNewBuilder, bVar.a().redact(objB));
                }
            } else if (zIsAssignableFrom && wireField$Label.isRepeated()) {
                com.squareup.wire.internal.a.f((List) bVar.b(dVarNewBuilder), bVar.d());
            }
        }
        dVarNewBuilder.clearUnknownFields();
        return dVarNewBuilder.build();
    }

    @Override // com.squareup.wire.h
    public final String toString(Object obj) {
        Message message = (Message) obj;
        StringBuilder sb2 = new StringBuilder();
        for (b bVar : this.c.values()) {
            bVar.getClass();
            try {
                Object obj2 = bVar.f8455g.get(message);
                if (obj2 != null) {
                    sb2.append(", ");
                    sb2.append(bVar.f8452b);
                    sb2.append('=');
                    if (bVar.f8454f) {
                        obj2 = "██";
                    }
                    sb2.append(obj2);
                }
            } catch (IllegalAccessException e3) {
                throw new AssertionError(e3);
            }
        }
        sb2.replace(0, 2, this.f8476a.getSimpleName().concat("{"));
        sb2.append('}');
        return sb2.toString();
    }
}
