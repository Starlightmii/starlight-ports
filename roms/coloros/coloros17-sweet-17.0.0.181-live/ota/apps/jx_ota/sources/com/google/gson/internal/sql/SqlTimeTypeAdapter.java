package com.google.gson.internal.sql;

import androidx.view.e;
import com.google.gson.JsonSyntaxException;
import com.google.gson.l;
import com.google.gson.m;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.sql.Time;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import s7.c;

/* JADX INFO: loaded from: classes.dex */
final class SqlTimeTypeAdapter extends l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final m f7087b = new m() { // from class: com.google.gson.internal.sql.SqlTimeTypeAdapter.1
        @Override // com.google.gson.m
        public final l b(com.google.gson.b bVar, r7.a aVar) {
            if (aVar.f12769a == Time.class) {
                return new SqlTimeTypeAdapter(0);
            }
            return null;
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SimpleDateFormat f7088a;

    public /* synthetic */ SqlTimeTypeAdapter(int i9) {
        this();
    }

    @Override // com.google.gson.l
    public final Object b(s7.b bVar) throws IOException {
        Time time;
        if (bVar.x() == JsonToken.NULL) {
            bVar.t();
            return null;
        }
        String strV = bVar.v();
        try {
            synchronized (this) {
                try {
                    time = new Time(this.f7088a.parse(strV).getTime());
                } catch (Throwable th) {
                    throw th;
                }
            }
            return time;
        } catch (ParseException e3) {
            StringBuilder sbV = e.v("Failed parsing '", strV, "' as SQL Time; at path ");
            sbV.append(bVar.j());
            throw new JsonSyntaxException(sbV.toString(), e3);
        }
    }

    @Override // com.google.gson.l
    public final void c(c cVar, Object obj) throws IOException {
        String str;
        Time time = (Time) obj;
        if (time == null) {
            cVar.i();
            return;
        }
        synchronized (this) {
            str = this.f7088a.format((Date) time);
        }
        cVar.p(str);
    }

    private SqlTimeTypeAdapter() {
        this.f7088a = new SimpleDateFormat("hh:mm:ss a");
    }
}
