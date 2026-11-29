package com.oplus.ota.util.livenotice;

import android.util.Log;
import com.google.gson.JsonParseException;
import com.google.gson.i;
import com.google.gson.j;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes2.dex */
public class ResourceSerializer implements j, com.google.gson.e {
    @Override // com.google.gson.e
    public final Object a(com.google.gson.f fVar, Type type, a0.d dVar) {
        if (fVar == null || (fVar instanceof com.google.gson.g)) {
            throw new JsonParseException("json is null");
        }
        String strB = fVar.b();
        Log.d("AAA-ResTypeAdapter", "deserialize: " + strB + ", type: " + type);
        if (strB == null || strB.isEmpty()) {
            throw new JsonParseException("json value is empty");
        }
        return Res.from(strB);
    }

    @Override // com.google.gson.j
    public final com.google.gson.f b(a0.d dVar, Object obj) {
        Res res = (Res) obj;
        Log.d("AAA-ResTypeAdapter", "serialize: " + res.getClass() + ", type:" + res.getType().name() + "/" + res.getType().getTypeName() + "/" + res.getType().ordinal() + ", value:" + res.getValue());
        return new i(res.getFormatted());
    }
}
