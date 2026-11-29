package t9;

import com.oplus.drs.core.model.OTrackEvent;
import com.oplus.drs.core.model.TrackType;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public String A;
    public String B;
    public String C;
    public String D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f13155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f13156b;
    public final HashMap c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TrackType f13157e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f13158f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f13159g = System.currentTimeMillis();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f13160h = 2;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f13161i = "";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f13162j = UUID.randomUUID().toString();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public HashMap f13163k = new HashMap();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f13164l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f13165m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public JSONObject f13166n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f13167o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f13168p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f13169q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f13170r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public String f13171s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f13172t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public String f13173u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public String f13174v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f13175w;
    public String x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f13176y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public String f13177z;

    public b(String str, String str2, Map map, String str3, TrackType trackType, int i9) {
        this.f13155a = str;
        this.f13156b = str2;
        this.c = new HashMap(map);
        this.d = str3;
        this.f13157e = trackType;
        this.f13158f = i9;
    }

    public final OTrackEvent a() {
        return new OTrackEvent(this, 0);
    }
}
