package ga;

import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f9177a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f9178b = "";
    public long c = 0;
    public int d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f9179e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f9180f = "{}";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f9181g = "{}";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f9182h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f9183i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f9184j = "{}";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f9185k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f9186l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f9187m = "{}";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f9188n = "{}";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f9189o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f9190p = "{}";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f9191q = "0";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f9192r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f9193s = System.currentTimeMillis();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f9194t = System.currentTimeMillis();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f9195u = 0;

    public final String toString() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(ClientDataEntity.COL_APP_ID, this.f9178b);
            jSONObject.put(ClientDataEntity.COL_EVENT_TIME, this.c);
            jSONObject.put("source_process", this.d);
            jSONObject.put("received_count", this.f9179e);
            jSONObject.put("validation_failed_reasons", this.f9180f);
            jSONObject.put("filtered_reasons", this.f9181g);
            jSONObject.put("cached_count", this.f9182h);
            jSONObject.put("cached_pending_count", this.f9183i);
            jSONObject.put("flow_control_reasons", this.f9184j);
            jSONObject.put("upload_attempt_count", this.f9185k);
            jSONObject.put("upload_request_count", this.f9186l);
            jSONObject.put("upload_failed_reasons", this.f9187m);
            jSONObject.put("upload_retry_distribution", this.f9188n);
            jSONObject.put("uploaded_count", this.f9189o);
            jSONObject.put("clear_reasons", this.f9190p);
            jSONObject.put("sequence_id", this.f9191q);
            jSONObject.put("record_date", this.f9192r);
            jSONObject.put("app_event_version", this.f9195u);
            long j2 = this.f9179e;
            jSONObject.put("completeness_rate", String.format("%.2f", Double.valueOf(j2 == 0 ? 100.0d : (this.f9189o * 100.0d) / j2)));
            long j3 = this.f9179e;
            jSONObject.put("loss_rate", String.format("%.2f", Double.valueOf(j3 == 0 ? 0.0d : ((j3 - this.f9189o) * 100.0d) / j3)));
            return jSONObject.toString();
        } catch (Exception unused) {
            return String.format("DataReconciliationEntity[appId=%s, eventTime=%d, recordDate=%d]", this.f9178b, Long.valueOf(this.c), Integer.valueOf(this.f9192r));
        }
    }
}
