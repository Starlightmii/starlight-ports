package com.google.gson.internal.sql;

import androidx.view.e;
import com.google.gson.JsonSyntaxException;
import com.google.gson.l;
import com.google.gson.m;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.sql.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import s7.c;

/* JADX INFO: loaded from: classes.dex */
final class SqlDateTypeAdapter extends l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final m f7085b = new m() { // from class: com.google.gson.internal.sql.SqlDateTypeAdapter.1
        @Override // com.google.gson.m
        public final l b(com.google.gson.b bVar, r7.a aVar) {
            if (aVar.f12769a == Date.class) {
                return new SqlDateTypeAdapter(0);
            }
            return null;
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SimpleDateFormat f7086a;

    public /* synthetic */ SqlDateTypeAdapter(int i9) {
        this();
    }

    @Override // com.google.gson.l
    public final Object b(s7.b bVar) throws IOException {
        java.util.Date date;
        if (bVar.x() == JsonToken.NULL) {
            bVar.t();
            return null;
        }
        String strV = bVar.v();
        try {
            synchronized (this) {
                date = this.f7086a.parse(strV);
            }
            return new Date(date.getTime());
        } catch (ParseException e3) {
            StringBuilder sbV = e.v("Failed parsing '", strV, "' as SQL Date; at path ");
            sbV.append(bVar.j());
            throw new JsonSyntaxException(sbV.toString(), e3);
        }
    }

    @Override // com.google.gson.l
    public final void c(c cVar, Object obj) throws IOException {
        String str;
        Date date = (Date) obj;
        if (date == null) {
            cVar.i();
            return;
        }
        synchronized (this) {
            str = this.f7086a.format((java.util.Date) date);
        }
        cVar.p(str);
    }

    private SqlDateTypeAdapter() {
        this.f7086a = new SimpleDateFormat("MMM d, yyyy");
    }
}
