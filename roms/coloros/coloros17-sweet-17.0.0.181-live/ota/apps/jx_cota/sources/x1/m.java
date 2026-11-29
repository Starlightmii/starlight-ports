package x1;

import java.io.IOException;
import java.lang.reflect.Type;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import javax.xml.datatype.DatatypeConfigurationException;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;

/* JADX INFO: loaded from: classes.dex */
public final class m extends w1.e implements f0, o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final m f10304b = new m();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public DatatypeFactory f10305a;

    @Override // x1.f0
    public final void a(x xVar, Object obj, Object obj2, Type type, int i7) throws IOException {
        char[] charArray;
        n0 n0Var = xVar.j;
        if (obj == null) {
            n0Var.N();
            return;
        }
        Calendar gregorianCalendar = obj instanceof XMLGregorianCalendar ? ((XMLGregorianCalendar) obj).toGregorianCalendar() : (Calendar) obj;
        if (!n0Var.o(o0.UseISO8601DateFormat)) {
            xVar.m(gregorianCalendar.getTime());
            return;
        }
        int i10 = n0Var.o(o0.UseSingleQuotes) ? 39 : 34;
        n0Var.write(i10);
        int i11 = gregorianCalendar.get(1);
        int i12 = gregorianCalendar.get(2) + 1;
        int i13 = gregorianCalendar.get(5);
        int i14 = gregorianCalendar.get(11);
        int i15 = gregorianCalendar.get(12);
        int i16 = gregorianCalendar.get(13);
        int i17 = gregorianCalendar.get(14);
        if (i17 != 0) {
            charArray = "0000-00-00T00:00:00.000".toCharArray();
            b2.g.d(charArray, i17, 23);
            b2.g.d(charArray, i16, 19);
            b2.g.d(charArray, i15, 16);
            b2.g.d(charArray, i14, 13);
            b2.g.d(charArray, i13, 10);
            b2.g.d(charArray, i12, 7);
            b2.g.d(charArray, i11, 4);
        } else if (i16 == 0 && i15 == 0 && i14 == 0) {
            charArray = "0000-00-00".toCharArray();
            b2.g.d(charArray, i13, 10);
            b2.g.d(charArray, i12, 7);
            b2.g.d(charArray, i11, 4);
        } else {
            charArray = "0000-00-00T00:00:00".toCharArray();
            b2.g.d(charArray, i16, 19);
            b2.g.d(charArray, i15, 16);
            b2.g.d(charArray, i14, 13);
            b2.g.d(charArray, i13, 10);
            b2.g.d(charArray, i12, 7);
            b2.g.d(charArray, i11, 4);
        }
        n0Var.write(charArray);
        float offset = gregorianCalendar.getTimeZone().getOffset(gregorianCalendar.getTimeInMillis()) / 3600000.0f;
        int i18 = (int) offset;
        if (i18 == 0.0d) {
            n0Var.write(90);
        } else {
            if (i18 > 9) {
                n0Var.write(43);
                n0Var.L(i18);
            } else if (i18 > 0) {
                n0Var.write(43);
                n0Var.write(48);
                n0Var.L(i18);
            } else if (i18 < -9) {
                n0Var.write(45);
                n0Var.L(i18);
            } else if (i18 < 0) {
                n0Var.write(45);
                n0Var.write(48);
                n0Var.L(-i18);
            }
            n0Var.write(58);
            n0Var.b(String.format("%02d", Integer.valueOf((int) ((offset - i18) * 60.0f))));
        }
        n0Var.write(i10);
    }

    @Override // w1.e, w1.r
    public final Object b(v1.b bVar, Type type, Object obj) {
        return e(bVar, type, obj, null, 0);
    }

    @Override // x1.o
    public final void c(x xVar, Object obj, i iVar) {
        n0 n0Var = xVar.j;
        Calendar calendar = (Calendar) obj;
        String str = (String) iVar.f10277c;
        if (str.equals("unixtime")) {
            n0Var.L((int) (calendar.getTimeInMillis() / 1000));
            return;
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str);
        simpleDateFormat.setTimeZone(xVar.f10379o);
        n0Var.Q(simpleDateFormat.format(calendar.getTime()));
    }

    @Override // w1.r
    public final int d() {
        return 2;
    }

    @Override // w1.e
    public final Object e(v1.b bVar, Type type, Object obj, String str, int i7) {
        Object objE = q.f10353a.e(bVar, type, obj, str, i7);
        if (objE instanceof Calendar) {
            return objE;
        }
        Date date = (Date) objE;
        if (date == null) {
            return null;
        }
        v1.g gVar = bVar.f9718e;
        Calendar calendar = Calendar.getInstance(gVar.f9759k, gVar.f9760l);
        calendar.setTime(date);
        return type == XMLGregorianCalendar.class ? f((GregorianCalendar) calendar) : calendar;
    }

    public final XMLGregorianCalendar f(Calendar calendar) {
        if (this.f10305a == null) {
            try {
                this.f10305a = DatatypeFactory.newInstance();
            } catch (DatatypeConfigurationException e10) {
                throw new IllegalStateException("Could not obtain an instance of DatatypeFactory.", e10);
            }
        }
        return this.f10305a.newXMLGregorianCalendar((GregorianCalendar) calendar);
    }
}
