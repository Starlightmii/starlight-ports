package com.squareup.wire;

import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f8465a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f8466b;

    public g(h hVar, h hVar2) {
        super(FieldEncoding.LENGTH_DELIMITED, null);
        this.f8465a = hVar;
        this.f8466b = hVar2;
    }

    @Override // com.squareup.wire.h
    public final Object decode(i iVar) {
        throw new UnsupportedOperationException();
    }

    @Override // com.squareup.wire.h
    public final void encode(j jVar, Object obj) throws IOException {
        Map.Entry entry = (Map.Entry) obj;
        this.f8465a.encodeWithTag(jVar, 1, entry.getKey());
        this.f8466b.encodeWithTag(jVar, 2, entry.getValue());
    }

    @Override // com.squareup.wire.h
    public final int encodedSize(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        return this.f8466b.encodedSizeWithTag(2, entry.getValue()) + this.f8465a.encodedSizeWithTag(1, entry.getKey());
    }
}
