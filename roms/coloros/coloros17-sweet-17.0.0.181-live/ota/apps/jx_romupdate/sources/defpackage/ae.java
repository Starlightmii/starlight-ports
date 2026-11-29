package defpackage;

import java.sql.Time;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class ae extends jf {
    public static final s3 c = new s3(3);
    public static final s3 d = new s3(4);
    public static final s3 e = new s3(1);
    public final /* synthetic */ int a;
    public Object b;

    public /* synthetic */ ae(int i) {
        this.a = i;
    }

    @Override // defpackage.jf
    public final Object b(v8 v8Var) {
        Date date;
        Time time;
        Date dateB;
        switch (this.a) {
            case 0:
                if (v8Var.S() == 9) {
                    v8Var.O();
                    return null;
                }
                String strQ = v8Var.Q();
                try {
                    synchronized (this) {
                        date = ((SimpleDateFormat) this.b).parse(strQ);
                        break;
                    }
                    return new java.sql.Date(date.getTime());
                } catch (ParseException e2) {
                    k3.i(strQ, "' as SQL Date; at path ", v8Var.E(true), e2);
                    return null;
                }
            case 1:
                if (v8Var.S() == 9) {
                    v8Var.O();
                    return null;
                }
                String strQ2 = v8Var.Q();
                try {
                    synchronized (this) {
                        try {
                            time = new Time(((SimpleDateFormat) this.b).parse(strQ2).getTime());
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    return time;
                } catch (ParseException e3) {
                    k3.i(strQ2, "' as SQL Time; at path ", v8Var.E(true), e3);
                    return null;
                }
            default:
                if (v8Var.S() == 9) {
                    v8Var.O();
                    return null;
                }
                String strQ3 = v8Var.Q();
                synchronized (((ArrayList) this.b)) {
                    try {
                        ArrayList arrayList = (ArrayList) this.b;
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            try {
                                dateB = ((DateFormat) obj).parse(strQ3);
                            } catch (ParseException unused) {
                            }
                        }
                        try {
                            dateB = f8.b(strQ3, new ParsePosition(0));
                        } catch (ParseException e4) {
                            k3.i(strQ3, "' as Date; at path ", v8Var.E(true), e4);
                            return null;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return dateB;
        }
    }

    @Override // defpackage.jf
    public final void c(w8 w8Var, Object obj) {
        String str;
        String str2;
        String str3;
        switch (this.a) {
            case 0:
                java.sql.Date date = (java.sql.Date) obj;
                if (date == null) {
                    w8Var.F();
                    return;
                }
                synchronized (this) {
                    str = ((SimpleDateFormat) this.b).format((Date) date);
                    break;
                }
                w8Var.L(str);
                return;
            case 1:
                Time time = (Time) obj;
                if (time == null) {
                    w8Var.F();
                    return;
                }
                synchronized (this) {
                    str2 = ((SimpleDateFormat) this.b).format((Date) time);
                    break;
                }
                w8Var.L(str2);
                return;
            default:
                Date date2 = (Date) obj;
                if (date2 == null) {
                    w8Var.F();
                    return;
                }
                DateFormat dateFormat = (DateFormat) ((ArrayList) this.b).get(0);
                synchronized (((ArrayList) this.b)) {
                    str3 = dateFormat.format(date2);
                    break;
                }
                w8Var.L(str3);
                return;
        }
    }
}
