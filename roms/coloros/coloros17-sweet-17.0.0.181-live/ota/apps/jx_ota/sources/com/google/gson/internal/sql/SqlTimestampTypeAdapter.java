package com.google.gson.internal.sql;

import com.google.gson.l;
import com.google.gson.m;
import java.sql.Timestamp;
import java.util.Date;
import s7.c;

/* JADX INFO: loaded from: classes.dex */
class SqlTimestampTypeAdapter extends l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final m f7089b = new m() { // from class: com.google.gson.internal.sql.SqlTimestampTypeAdapter.1
        @Override // com.google.gson.m
        public final l b(com.google.gson.b bVar, r7.a aVar) {
            if (aVar.f12769a != Timestamp.class) {
                return null;
            }
            bVar.getClass();
            return new SqlTimestampTypeAdapter(bVar.g(new r7.a(Date.class)));
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f7090a;

    public SqlTimestampTypeAdapter(l lVar) {
        this.f7090a = lVar;
    }

    @Override // com.google.gson.l
    public final Object b(s7.b bVar) {
        Date date = (Date) this.f7090a.b(bVar);
        if (date != null) {
            return new Timestamp(date.getTime());
        }
        return null;
    }

    @Override // com.google.gson.l
    public final void c(c cVar, Object obj) {
        this.f7090a.c(cVar, (Timestamp) obj);
    }
}
