package com.google.gson.internal.bind;

import com.google.gson.JsonSyntaxException;
import com.google.gson.ToNumberPolicy;
import com.google.gson.stream.JsonToken;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class NumberTypeAdapter extends com.google.gson.l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.gson.m f6984b = d(ToNumberPolicy.LAZILY_PARSED_NUMBER);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ToNumberPolicy f6985a;

    public NumberTypeAdapter(ToNumberPolicy toNumberPolicy) {
        this.f6985a = toNumberPolicy;
    }

    public static com.google.gson.m d(ToNumberPolicy toNumberPolicy) {
        return new com.google.gson.m() { // from class: com.google.gson.internal.bind.NumberTypeAdapter.1
            @Override // com.google.gson.m
            public final com.google.gson.l b(com.google.gson.b bVar, r7.a aVar) {
                if (aVar.f12769a == Number.class) {
                    return NumberTypeAdapter.this;
                }
                return null;
            }
        };
    }

    @Override // com.google.gson.l
    public final Object b(s7.b bVar) {
        JsonToken jsonTokenX = bVar.x();
        int i9 = h.f7027a[jsonTokenX.ordinal()];
        if (i9 == 1) {
            bVar.t();
            return null;
        }
        if (i9 == 2 || i9 == 3) {
            return this.f6985a.readNumber(bVar);
        }
        throw new JsonSyntaxException("Expecting number, got: " + jsonTokenX + "; at path " + bVar.h());
    }

    @Override // com.google.gson.l
    public final void c(s7.c cVar, Object obj) throws IOException {
        cVar.o((Number) obj);
    }
}
