package com.oplus.nearx.protobuff.wire;

import okio.Buffer;
import okio.BufferedSink;
import okio.ByteString;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {
    public static final d d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d f7908e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final d f7909f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final d f7910g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final d f7911h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final d f7912i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final d f7913j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FieldEncoding f7914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Class f7915b;
    public e c;

    static {
        FieldEncoding fieldEncoding = FieldEncoding.VARINT;
        d = new d(fieldEncoding, Boolean.class, 2);
        Class<Integer> cls = Integer.class;
        f7908e = new d(fieldEncoding, cls, 3);
        f7909f = new d(FieldEncoding.FIXED32, cls, 4);
        Class<Long> cls2 = Long.class;
        f7910g = new d(fieldEncoding, cls2, 5);
        f7911h = new d(FieldEncoding.FIXED64, cls2, 6);
        FieldEncoding fieldEncoding2 = FieldEncoding.LENGTH_DELIMITED;
        f7912i = new d(fieldEncoding2, String.class, 0);
        f7913j = new d(fieldEncoding2, ByteString.class, 1);
    }

    public g(FieldEncoding fieldEncoding, Class cls) {
        this.f7914a = fieldEncoding;
        this.f7915b = cls;
    }

    public final g a() {
        e eVar = this.c;
        if (eVar != null) {
            return eVar;
        }
        e eVar2 = new e(this, this.f7914a);
        this.c = eVar2;
        return eVar2;
    }

    public abstract Object b(h hVar);

    public final Object c(byte[] bArr) {
        if (bArr == null) {
            throw new NullPointerException("bytes == null");
        }
        Buffer bufferWrite = new Buffer().write(bArr);
        if (bufferWrite != null) {
            return b(new h(bufferWrite));
        }
        throw new NullPointerException("source == null");
    }

    public abstract void d(a0.d dVar, Object obj);

    public final void e(BufferedSink bufferedSink, Message message) {
        if (bufferedSink == null) {
            throw new NullPointerException("sink == null");
        }
        d(new a0.d(bufferedSink), message);
    }

    public void f(a0.d dVar, int i9, Object obj) {
        dVar.getClass();
        FieldEncoding fieldEncoding = this.f7914a;
        dVar.u((i9 << 3) | fieldEncoding.value);
        if (fieldEncoding == FieldEncoding.LENGTH_DELIMITED) {
            dVar.u(g(obj));
        }
        d(dVar, obj);
    }

    public abstract int g(Object obj);

    public int h(int i9, Object obj) {
        int iG = g(obj);
        if (this.f7914a == FieldEncoding.LENGTH_DELIMITED) {
            iG += a0.d.s(iG);
        }
        return a0.d.s(FieldEncoding.VARINT.value | (i9 << 3)) + iG;
    }
}
