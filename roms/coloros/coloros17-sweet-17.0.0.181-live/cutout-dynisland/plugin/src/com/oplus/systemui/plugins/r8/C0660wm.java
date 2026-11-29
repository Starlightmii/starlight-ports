package com.oplus.systemui.plugins.r8;

import com.google.gson.JsonSyntaxException;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.sql.Time;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.wm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0660wm extends AbstractC0746zo {
    public static final C2 c = new C2(3);
    public static final C2 d = new C2(4);
    public static final C2 e = new C2(1);
    public final /* synthetic */ int a;
    public final Object b;

    public C0660wm(int i) {
        this.a = i;
        switch (i) {
            case 1:
                this.b = new SimpleDateFormat("hh:mm:ss a");
                break;
            case 2:
                ArrayList arrayList = new ArrayList();
                this.b = arrayList;
                Locale locale = Locale.US;
                arrayList.add(DateFormat.getDateTimeInstance(2, 2, locale));
                if (!Locale.getDefault().equals(locale)) {
                    arrayList.add(DateFormat.getDateTimeInstance(2, 2));
                }
                if (Yc.a >= 9) {
                    arrayList.add(new SimpleDateFormat("MMM d, yyyy h:mm:ss a", locale));
                }
                break;
            default:
                this.b = new SimpleDateFormat("MMM d, yyyy");
                break;
        }
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0746zo
    public final Object a(C0456pd c0456pd) throws IOException {
        Date date;
        Time time;
        Date dateB;
        switch (this.a) {
            case 0:
                if (c0456pd.T() == JsonToken.j) {
                    c0456pd.P();
                    return null;
                }
                String strR = c0456pd.R();
                try {
                    synchronized (this) {
                        date = ((SimpleDateFormat) this.b).parse(strR);
                        break;
                    }
                    return new java.sql.Date(date.getTime());
                } catch (ParseException e2) {
                    StringBuilder sbO = com.heytap.log.a.o("Failed parsing '", strR, "' as SQL Date; at path ");
                    sbO.append(c0456pd.F());
                    throw new JsonSyntaxException(sbO.toString(), e2);
                }
            case 1:
                if (c0456pd.T() == JsonToken.j) {
                    c0456pd.P();
                    return null;
                }
                String strR2 = c0456pd.R();
                try {
                    synchronized (this) {
                        try {
                            time = new Time(((SimpleDateFormat) this.b).parse(strR2).getTime());
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    return time;
                } catch (ParseException e3) {
                    StringBuilder sbO2 = com.heytap.log.a.o("Failed parsing '", strR2, "' as SQL Time; at path ");
                    sbO2.append(c0456pd.F());
                    throw new JsonSyntaxException(sbO2.toString(), e3);
                }
            default:
                if (c0456pd.T() == JsonToken.j) {
                    c0456pd.P();
                    return null;
                }
                String strR3 = c0456pd.R();
                synchronized (((ArrayList) this.b)) {
                    try {
                        ArrayList arrayList = (ArrayList) this.b;
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            try {
                                dateB = ((DateFormat) obj).parse(strR3);
                            } catch (ParseException unused) {
                            }
                        }
                        try {
                            dateB = AbstractC0483qc.b(strR3, new ParsePosition(0));
                        } catch (ParseException e4) {
                            StringBuilder sbO3 = com.heytap.log.a.o("Failed parsing '", strR3, "' as Date; at path ");
                            sbO3.append(c0456pd.F());
                            throw new JsonSyntaxException(sbO3.toString(), e4);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return dateB;
        }
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0746zo
    public final void b(C0595ud c0595ud, Object obj) throws IOException {
        String str;
        String str2;
        String str3;
        switch (this.a) {
            case 0:
                java.sql.Date date = (java.sql.Date) obj;
                if (date == null) {
                    c0595ud.E();
                    return;
                }
                synchronized (this) {
                    str = ((SimpleDateFormat) this.b).format((Date) date);
                    break;
                }
                c0595ud.K(str);
                return;
            case 1:
                Time time = (Time) obj;
                if (time == null) {
                    c0595ud.E();
                    return;
                }
                synchronized (this) {
                    str2 = ((SimpleDateFormat) this.b).format((Date) time);
                    break;
                }
                c0595ud.K(str2);
                return;
            default:
                Date date2 = (Date) obj;
                if (date2 == null) {
                    c0595ud.E();
                    return;
                }
                DateFormat dateFormat = (DateFormat) ((ArrayList) this.b).get(0);
                synchronized (((ArrayList) this.b)) {
                    str3 = dateFormat.format(date2);
                    break;
                }
                c0595ud.K(str3);
                return;
        }
    }
}
