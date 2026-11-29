package com.google.gson;

import com.google.gson.stream.JsonToken;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
class Gson$2 extends l {
    @Override // com.google.gson.l
    public final Object b(s7.b bVar) {
        if (bVar.x() != JsonToken.NULL) {
            return Float.valueOf((float) bVar.o());
        }
        bVar.t();
        return null;
    }

    @Override // com.google.gson.l
    public final void c(s7.c cVar, Object obj) throws IOException {
        Number numberValueOf = (Number) obj;
        if (numberValueOf == null) {
            cVar.i();
            return;
        }
        float fFloatValue = numberValueOf.floatValue();
        b.a(fFloatValue);
        if (!(numberValueOf instanceof Float)) {
            numberValueOf = Float.valueOf(fFloatValue);
        }
        cVar.o(numberValueOf);
    }
}
