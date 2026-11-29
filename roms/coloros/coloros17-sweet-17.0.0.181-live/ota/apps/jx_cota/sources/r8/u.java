package r8;

import android.content.Context;
import java.util.HashMap;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes.dex */
public abstract class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LinkedHashSet f8647a;

    static {
        Integer[] numArr = {1, 2, 3, 4, 5, 6, 7};
        LinkedHashSet linkedHashSet = new LinkedHashSet(x9.x.q(7));
        for (int i7 = 0; i7 < 7; i7++) {
            linkedHashSet.add(numArr[i7]);
        }
        f8647a = linkedHashSet;
    }

    public static void a(Context context, int i7) {
        ka.i.e(context, "context");
        HashMap map = new HashMap();
        if (f8647a.contains(Integer.valueOf(i7))) {
            map.put("activity_user_motion", String.valueOf(i7));
            map.put("user_completed", String.valueOf(!a.O0(context)));
            a.a1(context, "pac_activity_user_motion", map);
        } else {
            g0.b("DcsStatisticsUtil", "unknown type id: " + i7);
        }
    }
}
