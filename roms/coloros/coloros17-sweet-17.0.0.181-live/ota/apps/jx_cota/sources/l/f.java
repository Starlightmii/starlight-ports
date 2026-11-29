package l;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f6850a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6851b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6852c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6853e;

    public f(int i7) {
        if (i7 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.f6852c = i7;
        this.f6850a = new LinkedHashMap(0, 0.75f, true);
    }

    public final Object a(Object obj) {
        if (obj == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            try {
                Object obj2 = this.f6850a.get(obj);
                if (obj2 != null) {
                    this.d++;
                    return obj2;
                }
                this.f6853e++;
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Object b(Object obj, Object obj2) {
        Object objPut;
        if (obj == null || obj2 == null) {
            throw new NullPointerException("key == null || value == null");
        }
        synchronized (this) {
            try {
                this.f6851b++;
                objPut = this.f6850a.put(obj, obj2);
                if (objPut != null) {
                    this.f6851b--;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        int i7 = this.f6852c;
        while (true) {
            synchronized (this) {
                try {
                    if (this.f6851b < 0 || (this.f6850a.isEmpty() && this.f6851b != 0)) {
                        break;
                    }
                    if (this.f6851b > i7 && !this.f6850a.isEmpty()) {
                        Map.Entry entry = (Map.Entry) this.f6850a.entrySet().iterator().next();
                        Object key = entry.getKey();
                        entry.getValue();
                        this.f6850a.remove(key);
                        this.f6851b--;
                    }
                    return objPut;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        throw new IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
    }

    public final synchronized String toString() {
        int i7;
        int i10;
        int i11;
        try {
            i7 = this.d;
            i10 = this.f6853e;
            int i12 = i7 + i10;
            i11 = i12 != 0 ? (i7 * 100) / i12 : 0;
            Locale locale = Locale.US;
        } catch (Throwable th) {
            throw th;
        }
        return "LruCache[maxSize=" + this.f6852c + ",hits=" + i7 + ",misses=" + i10 + ",hitRate=" + i11 + "%]";
    }
}
