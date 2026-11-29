package y3;

import android.util.SparseArray;
import androidx.view.e;
import com.google.android.datatransport.Priority;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseArray f13651a = new SparseArray();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashMap f13652b;

    static {
        HashMap map = new HashMap();
        f13652b = map;
        map.put(Priority.DEFAULT, 0);
        map.put(Priority.VERY_LOW, 1);
        map.put(Priority.HIGHEST, 2);
        for (Priority priority : map.keySet()) {
            f13651a.append(((Integer) f13652b.get(priority)).intValue(), priority);
        }
    }

    public static int a(Priority priority) {
        Integer num = (Integer) f13652b.get(priority);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException("PriorityMapping is missing known Priority value " + priority);
    }

    public static Priority b(int i9) {
        Priority priority = (Priority) f13651a.get(i9);
        if (priority != null) {
            return priority;
        }
        throw new IllegalArgumentException(e.f(i9, "Unknown Priority for value "));
    }
}
