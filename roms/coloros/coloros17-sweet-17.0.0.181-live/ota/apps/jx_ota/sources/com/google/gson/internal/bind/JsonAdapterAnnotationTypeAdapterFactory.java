package com.google.gson.internal.bind;

/* JADX INFO: loaded from: classes.dex */
public final class JsonAdapterAnnotationTypeAdapterFactory implements com.google.gson.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a5.g f6980a;

    public JsonAdapterAnnotationTypeAdapterFactory(a5.g gVar) {
        this.f6980a = gVar;
    }

    public static com.google.gson.l a(a5.g gVar, com.google.gson.b bVar, r7.a aVar, o7.a aVar2) {
        com.google.gson.l treeTypeAdapter;
        Object objL = gVar.b(new r7.a(aVar2.value())).l();
        boolean zNullSafe = aVar2.nullSafe();
        if (objL instanceof com.google.gson.l) {
            treeTypeAdapter = (com.google.gson.l) objL;
        } else if (objL instanceof com.google.gson.m) {
            treeTypeAdapter = ((com.google.gson.m) objL).b(bVar, aVar);
        } else {
            boolean z10 = objL instanceof com.google.gson.j;
            if (!z10 && !(objL instanceof com.google.gson.e)) {
                throw new IllegalArgumentException("Invalid attempt to bind an instance of " + objL.getClass().getName() + " as a @JsonAdapter for " + com.google.gson.internal.a.l(aVar.f12770b) + ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
            }
            treeTypeAdapter = new TreeTypeAdapter(z10 ? (com.google.gson.j) objL : null, objL instanceof com.google.gson.e ? (com.google.gson.e) objL : null, bVar, aVar, null, zNullSafe);
            zNullSafe = false;
        }
        return (treeTypeAdapter == null || !zNullSafe) ? treeTypeAdapter : treeTypeAdapter.a();
    }

    @Override // com.google.gson.m
    public final com.google.gson.l b(com.google.gson.b bVar, r7.a aVar) {
        o7.a aVar2 = (o7.a) aVar.f12769a.getAnnotation(o7.a.class);
        if (aVar2 == null) {
            return null;
        }
        return a(this.f6980a, bVar, aVar, aVar2);
    }
}
