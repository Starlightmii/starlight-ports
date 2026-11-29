package je;

import androidx.view.e;
import io.protostuff.t;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @t(1)
    @o7.b("$sequence_id")
    private String f10504a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @t(2)
    @o7.b("$event_time_type")
    private int f10505b;

    @t(3)
    @o7.b("$event_time")
    private long c;

    @t(4)
    @o7.b("$event_count")
    private long d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @t(5)
    @o7.b("$event_access")
    private String f10506e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @t(6)
    @o7.b("$session_id")
    private String f10507f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @t(7)
    @o7.b("$event_info")
    private Map<String, Object> f10508g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @t(8)
    @o7.b("$event_code")
    private Integer f10509h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @t(9)
    @o7.b("$event_group")
    private String f10510i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @t(10)
    @o7.b("$event_id")
    private String f10511j;

    public a(String str, int i9, long j2, String str2, HashMap map, Integer num, String str3, String str4) {
        this.f10504a = str;
        this.f10505b = i9;
        this.c = j2;
        this.f10507f = str2;
        this.f10508g = map;
        this.f10509h = num;
        this.f10510i = str3;
        this.f10511j = str4;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        aVar.getClass();
        if (this.f10505b != aVar.f10505b || this.c != aVar.c || this.d != aVar.d) {
            return false;
        }
        Integer num = this.f10509h;
        Integer num2 = aVar.f10509h;
        if (num != null ? !num.equals(num2) : num2 != null) {
            return false;
        }
        String str = this.f10504a;
        String str2 = aVar.f10504a;
        if (str != null ? !str.equals(str2) : str2 != null) {
            return false;
        }
        String str3 = this.f10506e;
        String str4 = aVar.f10506e;
        if (str3 != null ? !str3.equals(str4) : str4 != null) {
            return false;
        }
        String str5 = this.f10507f;
        String str6 = aVar.f10507f;
        if (str5 != null ? !str5.equals(str6) : str6 != null) {
            return false;
        }
        Map<String, Object> map = this.f10508g;
        Map<String, Object> map2 = aVar.f10508g;
        if (map != null ? !map.equals(map2) : map2 != null) {
            return false;
        }
        String str7 = this.f10510i;
        String str8 = aVar.f10510i;
        if (str7 != null ? !str7.equals(str8) : str8 != null) {
            return false;
        }
        String str9 = this.f10511j;
        String str10 = aVar.f10511j;
        return str9 != null ? str9.equals(str10) : str10 == null;
    }

    public final int hashCode() {
        int i9 = this.f10505b + 59;
        long j2 = this.c;
        int i10 = (i9 * 59) + ((int) (j2 ^ (j2 >>> 32)));
        long j3 = this.d;
        int i11 = (i10 * 59) + ((int) (j3 ^ (j3 >>> 32)));
        Integer num = this.f10509h;
        int iHashCode = (i11 * 59) + (num == null ? 43 : num.hashCode());
        String str = this.f10504a;
        int iHashCode2 = (iHashCode * 59) + (str == null ? 43 : str.hashCode());
        String str2 = this.f10506e;
        int iHashCode3 = (iHashCode2 * 59) + (str2 == null ? 43 : str2.hashCode());
        String str3 = this.f10507f;
        int iHashCode4 = (iHashCode3 * 59) + (str3 == null ? 43 : str3.hashCode());
        Map<String, Object> map = this.f10508g;
        int iHashCode5 = (iHashCode4 * 59) + (map == null ? 43 : map.hashCode());
        String str4 = this.f10510i;
        int i12 = iHashCode5 * 59;
        int iHashCode6 = str4 == null ? 43 : str4.hashCode();
        String str5 = this.f10511j;
        return ((i12 + iHashCode6) * 59) + (str5 != null ? str5.hashCode() : 43);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Body(sequenceId=");
        sb2.append(this.f10504a);
        sb2.append(", eventTimeType=");
        sb2.append(this.f10505b);
        sb2.append(", eventTime=");
        sb2.append(this.c);
        sb2.append(", eventCount=");
        sb2.append(this.d);
        sb2.append(", eventAccess=");
        sb2.append(this.f10506e);
        sb2.append(", sessionId=");
        sb2.append(this.f10507f);
        sb2.append(", eventInfo=");
        sb2.append(this.f10508g);
        sb2.append(", eventCode=");
        sb2.append(this.f10509h);
        sb2.append(", eventGroup=");
        sb2.append(this.f10510i);
        sb2.append(", eventId=");
        return e.p(sb2, this.f10511j, ")");
    }
}
