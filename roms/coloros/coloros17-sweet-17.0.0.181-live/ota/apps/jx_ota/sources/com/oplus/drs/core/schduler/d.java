package com.oplus.drs.core.schduler;

import android.content.Context;
import androidx.core.view.v;
import com.oplus.drs.core.upload.upload.l;
import i6.e;
import java.util.Calendar;
import java.util.List;
import java.util.Random;
import v8.k;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Random f7536a = new Random();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ja.b f7537b = new ja.b();
    public static final ja.a c = new ja.a();
    public static final c d = new c("PSEUDO", new te.a(10), new a(0), new e(11), UploadJobScheduler$BackendStrategy.FIXED_THREAD, null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f7538e = new c("NON_REALTIME", new k9.a(11), new a(1), new te.a(11), UploadJobScheduler$BackendStrategy.THRESHOLD, new e(12));

    public static String a() {
        String str;
        if (!k.d()) {
            return "FixedInterval";
        }
        StringBuilder sb2 = new StringBuilder("ChinaTimeWindow(");
        List list = ja.a.f10408a;
        Calendar calendar = Calendar.getInstance();
        int i9 = calendar.get(12) + (calendar.get(11) * 60);
        for (ja.d dVar : ja.a.f10408a) {
            v vVar = dVar.f10411b;
            int i10 = vVar.f1411b;
            if (i9 >= i10 && i9 < vVar.c) {
                String strV = u4.d.v(i10);
                String strV2 = u4.d.v(vVar.c);
                double d10 = 1.2d;
                switch (dVar.f10410a) {
                    case "NIGHT_VALLEY":
                        d10 = 0.75d;
                        break;
                    case "AFTERNOON":
                        d10 = 0.95d;
                        break;
                    case "MORNING_PEAK":
                    case "MIDNIGHT_AVOID":
                        break;
                    case "EVENING_PEAK":
                        d10 = 1.3d;
                        break;
                    default:
                        d10 = 1.0d;
                        break;
                }
                str = strV + "-" + strV2 + " " + d10 + "x";
                return androidx.view.e.p(sb2, str, ")");
            }
        }
        str = "baseline 1.0x";
        return androidx.view.e.p(sb2, str, ")");
    }

    public static long b(long j2) {
        long jMax = (long) (Math.max(0L, j2) * 0.5d);
        if (jMax > 0) {
            return (long) (f7536a.nextDouble() * jMax);
        }
        return 0L;
    }

    public static String c() {
        StringBuilder sb2 = new StringBuilder("UploadJobScheduler Status:\n  mode: ");
        sb2.append(q8.a.c);
        sb2.append("\n  policy: ");
        sb2.append((k.d() ? c : f7537b).getClass().getSimpleName());
        sb2.append("\n  tasks:\n    - ");
        sb2.append(d.e());
        sb2.append("\n    - ");
        sb2.append(f7538e.e());
        sb2.append("\n");
        return sb2.toString();
    }

    public static void d(Context context) {
        if (context == null) {
            return;
        }
        v8.d.j("UploadJobScheduler", "UploadJobScheduler.start() called, channelMode=" + q8.a.c + ", threshold=" + u4.d.u(3600000L));
        l.e(context);
        Context applicationContext = context.getApplicationContext();
        d.l(applicationContext);
        f7538e.l(applicationContext);
    }
}
