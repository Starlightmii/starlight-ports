package d3;

import android.text.TextUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class m implements j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f5387b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile Map f5388c;

    public m(Map map) {
        this.f5387b = Collections.unmodifiableMap(map);
    }

    public final HashMap a() {
        HashMap map = new HashMap();
        for (Map.Entry entry : this.f5387b.entrySet()) {
            List list = (List) entry.getValue();
            StringBuilder sb = new StringBuilder();
            int size = list.size();
            for (int i7 = 0; i7 < size; i7++) {
                String str = ((l) list.get(i7)).f5386a;
                if (!TextUtils.isEmpty(str)) {
                    sb.append(str);
                    if (i7 != list.size() - 1) {
                        sb.append(',');
                    }
                }
            }
            String string = sb.toString();
            if (!TextUtils.isEmpty(string)) {
                map.put(entry.getKey(), string);
            }
        }
        return map;
    }

    public final Map b() {
        if (this.f5388c == null) {
            synchronized (this) {
                try {
                    if (this.f5388c == null) {
                        this.f5388c = Collections.unmodifiableMap(a());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f5388c;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof m) {
            return this.f5387b.equals(((m) obj).f5387b);
        }
        return false;
    }

    public final int hashCode() {
        return this.f5387b.hashCode();
    }

    public final String toString() {
        return "LazyHeaders{headers=" + this.f5387b + '}';
    }
}
