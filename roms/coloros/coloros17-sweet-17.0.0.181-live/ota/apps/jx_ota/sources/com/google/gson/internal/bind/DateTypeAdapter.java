package com.google.gson.internal.bind;

import com.google.gson.JsonSyntaxException;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class DateTypeAdapter extends com.google.gson.l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.gson.m f6976b = new com.google.gson.m() { // from class: com.google.gson.internal.bind.DateTypeAdapter.1
        @Override // com.google.gson.m
        public final com.google.gson.l b(com.google.gson.b bVar, r7.a aVar) {
            if (aVar.f12769a == Date.class) {
                return new DateTypeAdapter();
            }
            return null;
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f6977a;

    public DateTypeAdapter() {
        ArrayList arrayList = new ArrayList();
        this.f6977a = arrayList;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(2, 2, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(2, 2));
        }
        if (com.google.gson.internal.d.f7066a >= 9) {
            arrayList.add(com.google.gson.internal.a.h(2, 2));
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
        synchronized (this.f6977a) {
            try {
                Iterator it = this.f6977a.iterator();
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
        return dateB;
    }

    @Override // com.google.gson.l
    public final void c(s7.c cVar, Object obj) throws IOException {
        String str;
        Date date = (Date) obj;
        if (date == null) {
            cVar.i();
            return;
        }
        DateFormat dateFormat = (DateFormat) this.f6977a.get(0);
        synchronized (this.f6977a) {
            str = dateFormat.format(date);
        }
        cVar.p(str);
    }
}
