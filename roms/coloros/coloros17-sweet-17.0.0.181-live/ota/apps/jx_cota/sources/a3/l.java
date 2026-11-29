package a3;

import android.graphics.Bitmap;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;
import s3.o;

/* JADX INFO: loaded from: classes.dex */
public final class l {
    public static final Bitmap.Config[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Bitmap.Config[] f49e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Bitmap.Config[] f50f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Bitmap.Config[] f51g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Bitmap.Config[] f52h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f53a = new f(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q8.b f54b = new q8.b(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f55c = new HashMap();

    static {
        Bitmap.Config[] configArr = (Bitmap.Config[]) Arrays.copyOf(new Bitmap.Config[]{Bitmap.Config.ARGB_8888, null}, 3);
        configArr[configArr.length - 1] = Bitmap.Config.RGBA_F16;
        d = configArr;
        f49e = configArr;
        f50f = new Bitmap.Config[]{Bitmap.Config.RGB_565};
        f51g = new Bitmap.Config[]{Bitmap.Config.ARGB_4444};
        f52h = new Bitmap.Config[]{Bitmap.Config.ALPHA_8};
    }

    public static String c(int i7, Bitmap.Config config) {
        return "[" + i7 + "](" + config + ")";
    }

    public final void a(Integer num, Bitmap bitmap) {
        NavigableMap navigableMapD = d(bitmap.getConfig());
        Integer num2 = (Integer) navigableMapD.get(num);
        if (num2 != null) {
            if (num2.intValue() == 1) {
                navigableMapD.remove(num);
                return;
            } else {
                navigableMapD.put(num, Integer.valueOf(num2.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + num + ", removed: " + c(o.c(bitmap), bitmap.getConfig()) + ", this: " + this);
    }

    public final Bitmap b(int i7, int i10, Bitmap.Config config) {
        Bitmap.Config[] configArr;
        int iD = o.d(config) * i7 * i10;
        f fVar = this.f53a;
        i iVarE = (i) ((ArrayDeque) fVar.f23a).poll();
        if (iVarE == null) {
            iVarE = fVar.e();
        }
        k kVar = (k) iVarE;
        kVar.f47b = iD;
        kVar.f48c = config;
        if (Bitmap.Config.RGBA_F16.equals(config)) {
            configArr = f49e;
        } else {
            int i11 = j.f45a[config.ordinal()];
            if (i11 == 1) {
                configArr = d;
            } else if (i11 == 2) {
                configArr = f50f;
            } else if (i11 != 3) {
                configArr = i11 != 4 ? new Bitmap.Config[]{config} : f52h;
            } else {
                configArr = f51g;
            }
        }
        for (Bitmap.Config config2 : configArr) {
            Integer num = (Integer) d(config2).ceilingKey(Integer.valueOf(iD));
            if (num != null && num.intValue() <= iD * 8) {
                if (num.intValue() == iD && (config2 != null ? config2.equals(config) : config == null)) {
                    break;
                    break;
                }
                fVar.d(kVar);
                int iIntValue = num.intValue();
                i iVarE2 = (i) ((ArrayDeque) fVar.f23a).poll();
                if (iVarE2 == null) {
                    iVarE2 = fVar.e();
                }
                kVar = (k) iVarE2;
                kVar.f47b = iIntValue;
                kVar.f48c = config2;
                break;
            }
        }
        Bitmap bitmap = (Bitmap) this.f54b.e(kVar);
        if (bitmap != null) {
            a(Integer.valueOf(kVar.f47b), bitmap);
            bitmap.reconfigure(i7, i10, config);
        }
        return bitmap;
    }

    public final NavigableMap d(Bitmap.Config config) {
        HashMap map = this.f55c;
        NavigableMap navigableMap = (NavigableMap) map.get(config);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        map.put(config, treeMap);
        return treeMap;
    }

    public final void e(Bitmap bitmap) {
        int iC = o.c(bitmap);
        Bitmap.Config config = bitmap.getConfig();
        f fVar = this.f53a;
        i iVarE = (i) ((ArrayDeque) fVar.f23a).poll();
        if (iVarE == null) {
            iVarE = fVar.e();
        }
        k kVar = (k) iVarE;
        kVar.f47b = iC;
        kVar.f48c = config;
        this.f54b.s(kVar, bitmap);
        NavigableMap navigableMapD = d(bitmap.getConfig());
        Integer num = (Integer) navigableMapD.get(Integer.valueOf(kVar.f47b));
        navigableMapD.put(Integer.valueOf(kVar.f47b), Integer.valueOf(num != null ? 1 + num.intValue() : 1));
    }

    public final String toString() {
        StringBuilder sbA = n.f.a("SizeConfigStrategy{groupedMap=");
        sbA.append(this.f54b);
        sbA.append(", sortedSizes=(");
        HashMap map = this.f55c;
        for (Map.Entry entry : map.entrySet()) {
            sbA.append(entry.getKey());
            sbA.append('[');
            sbA.append(entry.getValue());
            sbA.append("], ");
        }
        if (!map.isEmpty()) {
            sbA.replace(sbA.length() - 2, sbA.length(), "");
        }
        sbA.append(")}");
        return sbA.toString();
    }
}
