package ga;

import com.oplus.drs.core.reconciliation.ClearReason;
import com.oplus.drs.core.reconciliation.FilterReason;
import com.oplus.drs.core.reconciliation.FlowControlReason;
import com.oplus.drs.core.reconciliation.ReconciliationStage;
import com.oplus.drs.core.reconciliation.UploadFailReason;
import com.oplus.drs.core.reconciliation.ValidationReason;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ConcurrentLinkedQueue f9197i = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ReconciliationStage f9198a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9199b;
    public ValidationReason c;
    public FilterReason d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public FlowControlReason f9200e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public UploadFailReason f9201f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ClearReason f9202g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f9203h;

    public static g a() {
        g gVar = (g) f9197i.poll();
        if (gVar != null) {
            return gVar;
        }
        g gVar2 = new g();
        gVar2.f9198a = ReconciliationStage.RECEIVED;
        gVar2.f9199b = 0;
        gVar2.c = ValidationReason.NONE;
        gVar2.d = FilterReason.NONE;
        gVar2.f9200e = FlowControlReason.NONE;
        gVar2.f9201f = UploadFailReason.NONE;
        gVar2.f9202g = ClearReason.NONE;
        gVar2.f9203h = 0L;
        return gVar2;
    }

    public final synchronized void b() {
        c();
        ConcurrentLinkedQueue concurrentLinkedQueue = f9197i;
        if (concurrentLinkedQueue.size() < 20) {
            concurrentLinkedQueue.offer(this);
        }
    }

    public final synchronized void c() {
        this.f9198a = ReconciliationStage.RECEIVED;
        this.f9199b = 0;
        this.c = ValidationReason.NONE;
        this.d = FilterReason.NONE;
        this.f9200e = FlowControlReason.NONE;
        this.f9201f = UploadFailReason.NONE;
        this.f9202g = ClearReason.NONE;
        this.f9203h = 0L;
    }

    public final String toString() {
        switch (f.f9196a[this.f9198a.ordinal()]) {
            case 1:
                return String.format("RECEIVED[count=%d]", Integer.valueOf(this.f9199b));
            case 2:
                return String.format("VALIDATION_FAILED[count=%d, reason=%s]", Integer.valueOf(this.f9199b), this.c.getDescription());
            case 3:
                return String.format("FILTERED[count=%d, reason=%s]", Integer.valueOf(this.f9199b), this.d.getDescription());
            case 4:
                return String.format("CACHED[count=%d, flag=%d]", Integer.valueOf(this.f9199b), 0);
            case 5:
                return String.format("RATE_LIMITED[count=%d, reason=%s]", Integer.valueOf(this.f9199b), this.f9200e.getDescription());
            case 6:
                return String.format("UPLOAD_ATTEMPT[count=%d]", Integer.valueOf(this.f9199b));
            case 7:
                return String.format("UPLOAD_FAILED[count=%d, reason=%s, retry=%d]", Integer.valueOf(this.f9199b), this.f9201f.getDescription(), 0);
            case 8:
                return String.format("UPLOADED[count=%d, cost=%dms]", Integer.valueOf(this.f9199b), 0L);
            case 9:
                return String.format("EXPIRED[count=%d, reason=%s]", Integer.valueOf(this.f9199b), this.f9202g.getDescription());
            default:
                return super.toString();
        }
    }
}
