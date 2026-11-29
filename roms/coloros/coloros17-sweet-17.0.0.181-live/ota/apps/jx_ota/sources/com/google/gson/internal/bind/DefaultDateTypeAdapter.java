package com.google.gson.internal.bind;

import com.google.gson.JsonSyntaxException;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class DefaultDateTypeAdapter<T extends Date> extends com.google.gson.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f6978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f6979b;

    public DefaultDateTypeAdapter(b bVar, int i9, int i10) {
        ArrayList arrayList = new ArrayList();
        this.f6979b = arrayList;
        Objects.requireNonNull(bVar);
        this.f6978a = bVar;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(i9, i10, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(i9, i10));
        }
        if (com.google.gson.internal.d.f7066a >= 9) {
            arrayList.add(com.google.gson.internal.a.h(i9, i10));
        }
    }

    @Override // com.google.gson.l
    public final Object b(s7.b bVar) throws IOException {
        Date dateB;
        if (bVar.x() == JsonToken.NULL) {
            bVar.t();
            return null;
        }
        String strV = bVar.v();
        synchronized (this.f6979b) {
            try {
                Iterator it = this.f6979b.iterator();
                while (it.hasNext()) {
                    try {
                        dateB = ((DateFormat) it.next()).parse(strV);
                    } catch (ParseException unused) {
                    }
                }
                try {
                    dateB = p7.a.b(strV, new ParsePosition(0));
                } catch (ParseException e3) {
                    StringBuilder sbV = androidx.view.e.v("Failed parsing '", strV, "' as Date; at path ");
                    sbV.append(bVar.j());
                    throw new JsonSyntaxException(sbV.toString(), e3);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.f6978a.b(dateB);
    }

    @Override // com.google.gson.l
    public final void c(s7.c cVar, Object obj) throws IOException {
        String str;
        Date date = (Date) obj;
        if (date == null) {
            cVar.i();
            return;
        }
        DateFormat dateFormat = (DateFormat) this.f6979b.get(0);
        synchronized (this.f6979b) {
            str = dateFormat.format(date);
        }
        cVar.p(str);
    }

    public final String toString() {
        DateFormat dateFormat = (DateFormat) this.f6979b.get(0);
        if (dateFormat instanceof SimpleDateFormat) {
            return "DefaultDateTypeAdapter(" + ((SimpleDateFormat) dateFormat).toPattern() + ')';
        }
        return "DefaultDateTypeAdapter(" + dateFormat.getClass().getSimpleName() + ')';
    }
}
