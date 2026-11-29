package com.google.gson;

import com.google.gson.stream.JsonToken;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
class Gson$1 extends l {
    @Override // com.google.gson.l
    public final Object b(s7.b bVar) {
        if (bVar.x() != JsonToken.NULL) {
            return Double.valueOf(bVar.o());
        }
        bVar.t();
        return null;
    }

    @Override // com.google.gson.l
    public final void c(s7.c cVar, Object obj) throws IOException {
        Number number = (Number) obj;
        if (number == null) {
            cVar.i();
            return;
        }
        double dDoubleValue = number.doubleValue();
        b.a(dDoubleValue);
        cVar.l(dDoubleValue);
    }
}
