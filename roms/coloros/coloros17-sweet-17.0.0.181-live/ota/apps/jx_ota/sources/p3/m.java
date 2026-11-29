package p3;

import com.google.android.datatransport.cct.internal.QosTier;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class m extends s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f12553a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f12554b;
    public final j c;
    public final Integer d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f12555e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f12556f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final QosTier f12557g;

    public m(long j2, long j3, j jVar, Integer num, String str, ArrayList arrayList, QosTier qosTier) {
        this.f12553a = j2;
        this.f12554b = j3;
        this.c = jVar;
        this.d = num;
        this.f12555e = str;
        this.f12556f = arrayList;
        this.f12557g = qosTier;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        m mVar = (m) ((s) obj);
        if (this.f12553a == mVar.f12553a) {
            if (this.f12554b == mVar.f12554b) {
                if (this.c.equals(mVar.c)) {
                    Integer num = mVar.d;
                    Integer num2 = this.d;
                    if (num2 != null ? num2.equals(num) : num == null) {
                        String str = mVar.f12555e;
                        String str2 = this.f12555e;
                        if (str2 != null ? str2.equals(str) : str == null) {
                            if (this.f12556f.equals(mVar.f12556f)) {
                                QosTier qosTier = mVar.f12557g;
                                QosTier qosTier2 = this.f12557g;
                                if (qosTier2 == null) {
                                    if (qosTier == null) {
                                        return true;
                                    }
                                } else if (qosTier2.equals(qosTier)) {
                                    return true;
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        long j2 = this.f12553a;
        long j3 = this.f12554b;
        int iHashCode = (((((((int) (j2 ^ (j2 >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j3 >>> 32) ^ j3))) * 1000003) ^ this.c.hashCode()) * 1000003;
        Integer num = this.d;
        int iHashCode2 = (iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str = this.f12555e;
        int iHashCode3 = (((iHashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.f12556f.hashCode()) * 1000003;
        QosTier qosTier = this.f12557g;
        return iHashCode3 ^ (qosTier != null ? qosTier.hashCode() : 0);
    }

    public final String toString() {
        return "LogRequest{requestTimeMs=" + this.f12553a + ", requestUptimeMs=" + this.f12554b + ", clientInfo=" + this.c + ", logSource=" + this.d + ", logSourceName=" + this.f12555e + ", logEvents=" + this.f12556f + ", qosTier=" + this.f12557g + "}";
    }
}
