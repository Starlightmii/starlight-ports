package ja;

import androidx.core.view.v;
import com.heytap.msp.okipc.Constants;
import com.oplus.drs.statistics.DataTypeConstants;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f10408a = Arrays.asList(new d("MIDNIGHT_AVOID", v.a(0, 30), new c(1.2d)), new d("MORNING_PEAK", v.a(Constants.STATUS_EMPTY_RESPONSE, 750), new c(1.2d)), new d("EVENING_PEAK", v.a(DataTypeConstants.SETTING_KEY, 1260), new c(1.3d)), new d("AFTERNOON", v.a(840, 960), new c(0.95d)), new d("NIGHT_VALLEY", v.a(1320, 1440), new c(0.75d)));

    @Override // ja.e
    public final long a(long j2) {
        long j3 = j2 > 0 ? j2 : 180000L;
        Calendar calendar = Calendar.getInstance();
        int i9 = calendar.get(12) + (calendar.get(11) * 60);
        String strV = u4.d.v(i9);
        for (d dVar : f10408a) {
            v vVar = dVar.f10411b;
            if (i9 >= vVar.f1411b && i9 < vVar.c) {
                long jMax = Math.max(180000L, (long) (j3 * dVar.c.f10409a));
                String str = dVar.f10410a;
                double d = 1.2d;
                switch (str) {
                    case "NIGHT_VALLEY":
                        d = 0.75d;
                        break;
                    case "AFTERNOON":
                        d = 0.95d;
                        break;
                    case "MORNING_PEAK":
                    case "MIDNIGHT_AVOID":
                        break;
                    case "EVENING_PEAK":
                        d = 1.3d;
                        break;
                    default:
                        d = 1.0d;
                        break;
                }
                v8.d.j("ChinaTimeWindowPolicy", String.format("[%s] time=%s, window=%s, base=%s, scale=%.2f, result=%s", "MATCH", strV, str, u4.d.u(j3), Double.valueOf(d), u4.d.u(jMax)));
                return jMax;
            }
        }
        v8.d.j("ChinaTimeWindowPolicy", String.format("[%s] time=%s, window=%s, base=%s, scale=%.2f, result=%s", "DEFAULT", strV, "BASELINE", u4.d.u(j3), Double.valueOf(1.0d), u4.d.u(j3)));
        return Math.max(180000L, j3);
    }
}
