package com.oplus.ota.util.livenotice;

import com.google.gson.JsonParseException;
import com.google.gson.h;
import com.google.gson.i;
import com.google.gson.internal.bind.TreeTypeAdapter;
import com.google.gson.j;
import com.heytap.mcssdk.mode.Message;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes2.dex */
public class AreaLayoutSerializer implements j, com.google.gson.e {
    @Override // com.google.gson.e
    public final Object a(com.google.gson.f fVar, Type type, a0.d dVar) {
        if (fVar == null || !(fVar instanceof h)) {
            throw new JsonParseException("Expected JSON object for AreaLayout");
        }
        com.google.gson.f fVar2 = (com.google.gson.f) fVar.a().f6959a.get(Message.TYPE);
        if (fVar2 == null || !(fVar2 instanceof i)) {
            throw new JsonParseException("AreaLayout must have a 'type' field");
        }
        String strB = fVar2.b();
        if (dVar == null) {
            throw new JsonParseException("JsonDeserializationContext is null");
        }
        strB.getClass();
        switch (strB) {
            case "t_standard":
                return (AreaLayout) dVar.l(fVar, StandardLayout.class);
            case "t_sym":
                return (AreaLayout) dVar.l(fVar, SymLayout.class);
            case "t_sym_action":
                return (AreaLayout) dVar.l(fVar, SymActionLayout.class);
            case "t_custom":
                return (AreaLayout) dVar.l(fVar, CustomLayout.class);
            case "t_actions":
                return (AreaLayout) dVar.l(fVar, ActionsLayout.class);
            case "t_progress":
                return (AreaLayout) dVar.l(fVar, ProgressLayout.class);
            default:
                throw new JsonParseException("Unknown AreaLayout type: ".concat(strB));
        }
    }

    @Override // com.google.gson.j
    public final com.google.gson.f b(a0.d dVar, Object obj) {
        AreaLayout areaLayout = (AreaLayout) obj;
        if (areaLayout == null || dVar == null) {
            return com.google.gson.g.f6958a;
        }
        Class<?> cls = areaLayout.getClass();
        com.google.gson.b bVar = ((TreeTypeAdapter) dVar.f31a).c;
        bVar.getClass();
        com.google.gson.internal.bind.g gVar = new com.google.gson.internal.bind.g();
        bVar.k(areaLayout, cls, gVar);
        return gVar.s();
    }
}
