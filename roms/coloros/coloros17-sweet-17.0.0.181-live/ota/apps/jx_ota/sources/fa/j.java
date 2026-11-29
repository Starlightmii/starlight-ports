package fa;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseIntArray;
import c7.l;
import c7.m;
import c7.o;
import com.allawn.cryptography.util.cbor.CborTagType;
import com.coui.appcompat.poplist.i1;
import com.google.crypto.tink.proto.KeyData$KeyMaterialType;
import com.google.crypto.tink.proto.KeyStatusType;
import com.google.crypto.tink.proto.OutputPrefixType;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.crypto.tink.shaded.protobuf.x;
import com.heytap.msp.okipc.client.Callback;
import com.heytap.msp.okipc.client.ICall;
import com.heytap.msp.okipc.client.Response;
import com.oplus.drs.core.reconciliation.ClearReason;
import com.oplus.drs.core.reconciliation.FilterReason;
import com.oplus.drs.core.reconciliation.FlowControlReason;
import com.oplus.drs.core.reconciliation.ReconciliationStage;
import com.oplus.drs.core.reconciliation.UploadFailReason;
import com.oplus.drs.core.reconciliation.ValidationReason;
import com.oplus.otaui.activity.EntryActivity;
import com.oppo.obus.common.configmetadata.core.entity.common.MinCommonConfig;
import io.protostuff.p;
import io.protostuff.runtime.m0;
import io.protostuff.runtime.n0;
import j1.q;
import j7.c2;
import j7.d2;
import j7.j1;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.reflect.w;
import retrofit2.HttpException;
import retrofit2.k0;

/* JADX INFO: loaded from: classes.dex */
public final class j implements f, q, io.protostuff.q, retrofit2.f, Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8910a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f8911b;

    public /* synthetic */ j(Object obj, int i9) {
        this.f8910a = i9;
        this.f8911b = obj;
    }

    public static UploadFailReason v(String str) {
        if (str == null) {
            return UploadFailReason.OTHER;
        }
        switch (str) {
            case "MISSING_SECRET":
                return UploadFailReason.MISSING_SECRET;
            case "SERVER_GATEWAY_ERROR":
                return UploadFailReason.SERVER_GATEWAY_ERROR;
            case "SERVER_TIMEOUT":
                return UploadFailReason.SERVER_TIMEOUT;
            case "INPUT_JSON_ERROR":
                return UploadFailReason.INPUT_JSON_ERROR;
            case "NETWORK_ERROR":
                return UploadFailReason.NETWORK_ERROR;
            case "SERVER_BUSINESS_ERROR":
                return UploadFailReason.SERVER_BUSINESS_ERROR;
            case "HTTP_429":
                return UploadFailReason.HTTP_429;
            case "HTTP_503":
                return UploadFailReason.HTTP_503;
            case "HTTP_4XX":
                return UploadFailReason.HTTP_4XX;
            case "HTTP_5XX":
                return UploadFailReason.HTTP_5XX;
            case "NO_NETWORK":
                return UploadFailReason.NO_NETWORK;
            case "OUTPUT_JSON_ERROR":
                return UploadFailReason.OUTPUT_JSON_ERROR;
            case "SERVER_APP_ID_NOT_SUPPORTED":
                return UploadFailReason.SERVER_APP_ID_NOT_SUPPORTED;
            default:
                try {
                    return UploadFailReason.valueOf(str);
                } catch (Exception unused) {
                    return UploadFailReason.OTHER;
                }
        }
    }

    public static final j w(a8.d dVar, d7.b bVar) throws GeneralSecurityException {
        j1 j1VarQ = j1.q(dVar.x(), x.a());
        if (j1VarQ.o().size() == 0) {
            throw new GeneralSecurityException("empty keyset");
        }
        try {
            d2 d2VarT = d2.t(bVar.b(j1VarQ.o().toByteArray(), new byte[0]), x.a());
            if (d2VarT.p() > 0) {
                return new j(d2VarT, 3);
            }
            throw new GeneralSecurityException("empty keyset");
        } catch (InvalidProtocolBufferException unused) {
            throw new GeneralSecurityException("invalid keyset, corrupted key material");
        }
    }

    @Override // io.protostuff.q
    public void a(Object obj) {
    }

    @Override // io.protostuff.q
    public Class b() {
        return Object.class;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // fa.f
    public void c(String str, long j2, String str2) {
        FlowControlReason flowControlReason;
        byte b4 = -1;
        switch (str2.hashCode()) {
            case -1904907882:
                if (str2.equals("flow_control_system_busy")) {
                    b4 = 0;
                }
                break;
            case -1858952931:
                if (str2.equals("QUEUE_FULL")) {
                    b4 = 1;
                }
                break;
            case -1800638118:
                if (str2.equals("QUOTA_EXCEEDED")) {
                    b4 = 2;
                }
                break;
            case -1692405624:
                if (str2.equals("QUOTA_GLOBAL_EXCEEDED")) {
                    b4 = 3;
                }
                break;
            case -1095861781:
                if (str2.equals("flow_control_quota_app_exceeded")) {
                    b4 = 4;
                }
                break;
            case 646849033:
                if (str2.equals("SYSTEM_BUSY")) {
                    b4 = 5;
                }
                break;
            case 1493816272:
                if (str2.equals("flow_control_queue_full")) {
                    b4 = 6;
                }
                break;
            case 1636477941:
                if (str2.equals("flow_control_quota_global_exceeded")) {
                    b4 = 7;
                }
                break;
            case 1669601933:
                if (str2.equals("flow_control_quota_exceeded")) {
                    b4 = 8;
                }
                break;
            case 1803778648:
                if (str2.equals("QUOTA_APP_EXCEEDED")) {
                    b4 = 9;
                }
                break;
        }
        try {
            switch (b4) {
                case 0:
                case 5:
                    flowControlReason = FlowControlReason.SYSTEM_BUSY;
                    break;
                case 1:
                case 6:
                    flowControlReason = FlowControlReason.QUEUE_FULL;
                    break;
                case 2:
                case 8:
                    flowControlReason = FlowControlReason.QUOTA_GLOBAL_EXCEEDED;
                    break;
                case 3:
                case 7:
                    flowControlReason = FlowControlReason.QUOTA_GLOBAL_EXCEEDED;
                    break;
                case 4:
                case 9:
                    flowControlReason = FlowControlReason.QUOTA_APP_EXCEEDED;
                    break;
                default:
                    flowControlReason = FlowControlReason.OTHER;
                    break;
            }
            e eVarI = e.i((Context) this.f8911b);
            eVarI.getClass();
            ga.g gVarA = ga.g.a();
            gVarA.f9198a = ReconciliationStage.RATE_LIMITED;
            gVarA.f9199b = 1;
            gVarA.f9203h = j2;
            gVarA.f9200e = flowControlReason;
            eVarI.e(str, gVarA);
        } catch (Exception e3) {
            v8.d.d(5, "ReconciliationServiceImpl", "recordFlowControl error", e3);
        }
    }

    @Override // io.protostuff.q
    public void d(io.protostuff.b bVar, Object obj) {
        ((m0) obj).f10090a = io.protostuff.runtime.b.j(bVar, this, obj, (n0) this.f8911b);
    }

    @Override // fa.f
    public void e(int i9, long j2, String str) {
        try {
            e eVarI = e.i((Context) this.f8911b);
            eVarI.getClass();
            if (i9 <= 0) {
                return;
            }
            ga.g gVarA = ga.g.a();
            gVarA.f9198a = ReconciliationStage.RECEIVED;
            gVarA.f9199b = i9;
            gVarA.f9203h = j2;
            eVarI.e(str, gVarA);
        } catch (Exception e3) {
            v8.d.d(5, "ReconciliationServiceImpl", "recordReceived error", e3);
        }
    }

    @Override // io.protostuff.q
    public void f(p pVar, Object obj) {
        io.protostuff.runtime.b.m(pVar, obj, (n0) this.f8911b);
    }

    @Override // fa.f
    public void g(String str, HashMap map, String str2, int i9) {
        try {
            UploadFailReason uploadFailReasonV = v(str2);
            e eVarI = e.i((Context) this.f8911b);
            eVarI.getClass();
            if (map.isEmpty()) {
                return;
            }
            eVarI.c.execute(new d(eVarI, str, map, uploadFailReasonV, i9));
        } catch (Exception e3) {
            v8.d.d(5, "ReconciliationServiceImpl", "recordUploadFailedBatch error", e3);
        }
    }

    @Override // fa.f
    public void h(int i9, long j2, String str, String str2) {
        FilterReason filterReason;
        try {
            if (str2 != null) {
                switch (str2) {
                    case "SAMPLE_REJECT":
                        filterReason = FilterReason.SAMPLE_REJECT;
                        break;
                    case "SDK_PREFILTER_STATUS_DROP":
                        filterReason = FilterReason.SDK_PREFILTER_STATUS;
                        break;
                    case "SDK_PREFILTER_SAMPLE_DROP":
                        filterReason = FilterReason.SDK_PREFILTER_SAMPLE;
                        break;
                    case "ILLEGAL_PKG":
                        filterReason = FilterReason.ILLEGAL_PKG;
                        break;
                    case "RULE_DISABLED":
                        filterReason = FilterReason.RULE_DISABLED;
                        break;
                    default:
                        filterReason = FilterReason.OTHER;
                        break;
                }
            } else {
                filterReason = FilterReason.OTHER;
            }
            e eVarI = e.i((Context) this.f8911b);
            eVarI.getClass();
            if (i9 <= 0) {
                return;
            }
            ga.g gVarA = ga.g.a();
            gVarA.f9198a = ReconciliationStage.FILTERED;
            gVarA.f9199b = i9;
            gVarA.f9203h = j2;
            gVarA.d = filterReason;
            eVarI.e(str, gVarA);
        } catch (Exception e3) {
            v8.d.d(5, "ReconciliationServiceImpl", "recordFiltered error", e3);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // fa.f
    public void i(int i9, long j2, String str, String str2) {
        ClearReason clearReason;
        byte b4 = -1;
        switch (str2.hashCode()) {
            case -2048452342:
                if (str2.equals("SDK_EXPIRED_CLEAN")) {
                    b4 = 0;
                }
                break;
            case -1899146057:
                if (str2.equals("PENDING_DATA_CLEANUP")) {
                    b4 = 1;
                }
                break;
            case -820844247:
                if (str2.equals("SDK_CAPACITY_CLEAN")) {
                    b4 = 2;
                }
                break;
            case -755429655:
                if (str2.equals("PRIORITY_CLEANUP")) {
                    b4 = 3;
                }
                break;
            case -396966959:
                if (str2.equals("clear_sdk_capacity")) {
                    b4 = 4;
                }
                break;
            case -391083785:
                if (str2.equals("DATA_CORRUPTED")) {
                    b4 = 5;
                }
                break;
            case -194266282:
                if (str2.equals("clear_priority")) {
                    b4 = 6;
                }
                break;
            case -141980752:
                if (str2.equals("REALTIME_CLEANUP")) {
                    b4 = 7;
                }
                break;
            case -72926930:
                if (str2.equals("clear_sdk_expired")) {
                    b4 = 8;
                }
                break;
            case 111996701:
                if (str2.equals("clear_realtime")) {
                    b4 = 9;
                }
                break;
            case 198591653:
                if (str2.equals("clear_db_capacity_full")) {
                    b4 = 10;
                }
                break;
            case 574698825:
                if (str2.equals("clear_data_corrupted")) {
                    b4 = 11;
                }
                break;
            case 937008644:
                if (str2.equals("clear_pending_data")) {
                    b4 = 12;
                }
                break;
            case 990304499:
                if (str2.equals("DB_CAPACITY_FULL")) {
                    b4 = 13;
                }
                break;
            case 1768385760:
                if (str2.equals("clear_ttl_expired")) {
                    b4 = 14;
                }
                break;
            case 1892062098:
                if (str2.equals("TTL_EXPIRED")) {
                    b4 = 15;
                }
                break;
        }
        try {
            switch (b4) {
                case 0:
                case 8:
                    clearReason = ClearReason.SDK_EXPIRED_CLEAN;
                    break;
                case 1:
                case 12:
                    clearReason = ClearReason.PENDING_DATA_CLEANUP;
                    break;
                case 2:
                case 4:
                    clearReason = ClearReason.SDK_CAPACITY_CLEAN;
                    break;
                case 3:
                case 6:
                    clearReason = ClearReason.PRIORITY_CLEANUP;
                    break;
                case 5:
                case 11:
                    clearReason = ClearReason.DATA_CORRUPTED;
                    break;
                case 7:
                case 9:
                    clearReason = ClearReason.REALTIME_CLEANUP;
                    break;
                case 10:
                case 13:
                    clearReason = ClearReason.DB_CAPACITY_FULL;
                    break;
                case 14:
                case 15:
                    clearReason = ClearReason.TTL_EXPIRED;
                    break;
                default:
                    clearReason = ClearReason.OTHER;
                    break;
            }
            e eVarI = e.i((Context) this.f8911b);
            eVarI.getClass();
            if (i9 <= 0) {
                return;
            }
            ga.g gVarA = ga.g.a();
            gVarA.f9198a = ReconciliationStage.EXPIRED;
            gVarA.f9199b = i9;
            gVarA.f9203h = j2;
            gVarA.f9202g = clearReason;
            eVarI.e(str, gVarA);
        } catch (Exception e3) {
            v8.d.d(5, "ReconciliationServiceImpl", "recordCleared error", e3);
        }
    }

    @Override // fa.f
    public void j(int i9, String str, ArrayList arrayList) {
        try {
            e.i((Context) this.f8911b).o(i9, str, arrayList);
        } catch (Exception e3) {
            v8.d.d(5, "ReconciliationServiceImpl", "recordUploadedBatch error", e3);
        }
    }

    @Override // fa.f
    public void k(String str, Map map) {
        try {
            ValidationReason validationReason = ValidationReason.OTHER;
            e eVarI = e.i((Context) this.f8911b);
            eVarI.getClass();
            if (map != null && !map.isEmpty()) {
                eVarI.c.execute(new aa.b((Object) eVarI, str, (Object) map, (Object) validationReason, 4));
            }
        } catch (Exception e3) {
            v8.d.d(5, "ReconciliationServiceImpl", "recordValidationFailedBatch error", e3);
        }
    }

    @Override // fa.f
    public void l(String str, Map map) {
        try {
            e eVarI = e.i((Context) this.f8911b);
            eVarI.getClass();
            if (map != null && !map.isEmpty()) {
                eVarI.c.execute(new ab.f(eVarI, 5, str, map));
            }
        } catch (Exception e3) {
            v8.d.d(5, "ReconciliationServiceImpl", "recordCachedBatch error", e3);
        }
    }

    @Override // fa.f
    public void m(String str, HashMap map) {
        try {
            e eVarI = e.i((Context) this.f8911b);
            eVarI.getClass();
            if (map.isEmpty()) {
                return;
            }
            eVarI.c.execute(new c(eVarI, str, map, 0));
        } catch (Exception e3) {
            v8.d.d(5, "ReconciliationServiceImpl", "recordUploadAttemptBatch error", e3);
        }
    }

    @Override // fa.f
    public void n(String str, long j2, g gVar) {
        try {
            e.i((Context) this.f8911b).n(str, j2, gVar);
        } catch (Exception e3) {
            v8.d.d(5, "ReconciliationServiceImpl", "recordAllMetricsBatch error", e3);
        }
    }

    @Override // io.protostuff.q
    public Object newMessage() {
        throw new UnsupportedOperationException();
    }

    @Override // fa.f
    public boolean o(String str) {
        MinCommonConfig minCommonConfig;
        List<String> reconciliationAppIds;
        String str2 = h.f8907a;
        if (TextUtils.isEmpty(str) || "149700".equals(str)) {
            return false;
        }
        try {
            b9.e eVar = x8.b.c;
            if (eVar != null && (minCommonConfig = eVar.f2627g) != null && (reconciliationAppIds = minCommonConfig.getReconciliationAppIds()) != null && !reconciliationAppIds.isEmpty()) {
                return reconciliationAppIds.contains("ALL") || reconciliationAppIds.contains(str);
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // retrofit2.f
    public void onFailure(retrofit2.c cVar, Throwable th) {
        ((retrofit2.g) this.f8911b).completeExceptionally(th);
    }

    @Override // retrofit2.f
    public void onResponse(retrofit2.c cVar, k0 k0Var) {
        boolean zD = k0Var.f12874a.d();
        retrofit2.g gVar = (retrofit2.g) this.f8911b;
        if (zD) {
            gVar.complete(k0Var.f12875b);
        } else {
            gVar.completeExceptionally(new HttpException(k0Var));
        }
    }

    @Override // fa.f
    public void p(ArrayList arrayList) {
        try {
            int size = arrayList.size();
            String string = "";
            try {
                if (!arrayList.isEmpty()) {
                    string = arrayList.subList(0, Math.min(3, size)).toString();
                }
            } catch (Exception unused) {
            }
            v8.d.j("ReconciliationServiceImpl", "removeUploadedReconciliationData dispatch to manager, count=" + size + ", sample=" + string);
            e eVarI = e.i((Context) this.f8911b);
            eVarI.getClass();
            if (arrayList.isEmpty()) {
                return;
            }
            eVarI.c.execute(new a5.e(15, eVarI, arrayList));
        } catch (Exception e3) {
            v8.d.d(5, "ReconciliationServiceImpl", "removeUploadedReconciliationData error", e3);
        }
    }

    @Override // fa.f
    public void q(int i9, long j2, String str, String str2) {
        ValidationReason validationReason;
        try {
            if (str2 != null) {
                switch (str2) {
                    case "MISSING_REQUIRED_FIELD":
                        validationReason = ValidationReason.MISSING_REQUIRED_FIELD;
                        break;
                    case "CLIENT_STORAGE_FULL":
                        validationReason = ValidationReason.CLIENT_STORAGE_FULL;
                        break;
                    case "CLIENT_EXPIRED_CLEAN":
                        validationReason = ValidationReason.CLIENT_EXPIRED_CLEAN;
                        break;
                    case "CLIENT_DB_WRITE_FAILED":
                        validationReason = ValidationReason.CLIENT_DB_WRITE_FAILED;
                        break;
                    case "CLIENT_DATA_TOO_LARGE":
                        validationReason = ValidationReason.CLIENT_DATA_TOO_LARGE;
                        break;
                    case "CLIENT_CAPACITY_CLEAN":
                        validationReason = ValidationReason.CLIENT_CAPACITY_CLEAN;
                        break;
                    case "CLIENT_IPC_TIMEOUT":
                        validationReason = ValidationReason.CLIENT_IPC_TIMEOUT;
                        break;
                    case "CLIENT_IPC_SERVICE_UNAVAILABLE":
                        validationReason = ValidationReason.CLIENT_IPC_SERVICE_UNAVAILABLE;
                        break;
                    case "ENCRYPTION_ERROR":
                        validationReason = ValidationReason.ENCRYPTION_ERROR;
                        break;
                    case "JSON_PARSE_ERROR":
                        validationReason = ValidationReason.JSON_PARSE_ERROR;
                        break;
                    case "CLIENT_IPC_RETRY_EXHAUSTED":
                        validationReason = ValidationReason.CLIENT_IPC_RETRY_EXHAUSTED;
                        break;
                    default:
                        validationReason = ValidationReason.OTHER;
                        break;
                }
            } else {
                validationReason = ValidationReason.OTHER;
            }
            e eVarI = e.i((Context) this.f8911b);
            eVarI.getClass();
            if (i9 <= 0) {
                return;
            }
            ga.g gVarA = ga.g.a();
            gVarA.f9198a = ReconciliationStage.VALIDATION_FAILED;
            gVarA.f9199b = i9;
            gVarA.f9203h = j2;
            gVarA.c = validationReason;
            eVarI.e(str, gVarA);
        } catch (Exception e3) {
            v8.d.d(5, "ReconciliationServiceImpl", "recordValidationFailed error", e3);
        }
    }

    @Override // j1.q
    public void r(j1.d dVar, boolean z10, float f3, float f10) {
        if (i1.E) {
            Log.d("PopupMenuAnimCtrl-S", "onAnimationEnd exit popupKit: canceled=" + z10);
        }
        ta.d dVar2 = ((i1) this.f8911b).f3948n;
        if (dVar2 != null) {
            if (z10) {
                dVar2.j();
            } else {
                dVar2.l();
            }
        }
    }

    @Override // fa.f
    public void s(String str, HashMap map) {
        try {
            e eVarI = e.i((Context) this.f8911b);
            eVarI.getClass();
            if (map.isEmpty()) {
                return;
            }
            eVarI.c.execute(new c(eVarI, str, map, 1));
        } catch (Exception e3) {
            v8.d.d(5, "ReconciliationServiceImpl", "recordUploadRequestBatch error", e3);
        }
    }

    public void t(int i9) {
        ce.a aVar = (ce.a) ((WeakReference) this.f8911b).get();
        if (aVar == null) {
            return;
        }
        w1.f fVar = aVar.f2936a;
        EntryActivity entryActivity = aVar.f2937b;
        if (entryActivity == null) {
            a8.e.d("SauSelfUpdateAgent", "context is not activity context or service context,or activity is finished");
            return;
        }
        a8.e.d("SauSelfUpdateAgent", "context is activity context");
        if (entryActivity.isFinishing()) {
            a8.e.g("SauSelfUpdateAgent", "activity is finished");
            return;
        }
        try {
            aVar.f2944k.post(new ae.c(aVar, fVar, i9, 0));
            aVar.f2943j = true;
            a8.e.d("SauSelfUpdateAgent", "createOnlyInstallSauDialog success!");
        } catch (Exception e3) {
            StringBuilder sbA = w.a("create dialog error, the exception message is  ");
            sbA.append(e3.getMessage());
            a8.e.g("SauSelfUpdateAgent", sbA.toString());
        }
    }

    public String toString() {
        switch (this.f8910a) {
            case 3:
                return c7.p.a((d2) this.f8911b).toString();
            default:
                return super.toString();
        }
    }

    public Object u(Class cls) throws GeneralSecurityException {
        byte[] bArrArray;
        m mVar = (m) o.f2759e.get(cls);
        Class clsA = mVar == null ? null : mVar.a();
        if (clsA == null) {
            throw new GeneralSecurityException("No wrapper found for ".concat(cls.getName()));
        }
        int i9 = c7.p.f2760a;
        d2 d2Var = (d2) this.f8911b;
        int iR = d2Var.r();
        boolean z10 = true;
        int i10 = 0;
        boolean z11 = false;
        for (c2 c2Var : d2Var.q()) {
            if (c2Var.t() == KeyStatusType.ENABLED) {
                if (!c2Var.u()) {
                    throw new GeneralSecurityException(String.format("key %d has no key data", Integer.valueOf(c2Var.r())));
                }
                if (c2Var.s() == OutputPrefixType.UNKNOWN_PREFIX) {
                    throw new GeneralSecurityException(String.format("key %d has unknown prefix", Integer.valueOf(c2Var.r())));
                }
                if (c2Var.t() == KeyStatusType.UNKNOWN_STATUS) {
                    throw new GeneralSecurityException(String.format("key %d has unknown status", Integer.valueOf(c2Var.r())));
                }
                if (c2Var.r() == iR) {
                    if (z11) {
                        throw new GeneralSecurityException("keyset contains multiple primary keys");
                    }
                    z11 = true;
                }
                if (c2Var.q().q() != KeyData$KeyMaterialType.ASYMMETRIC_PUBLIC) {
                    z10 = false;
                }
                i10++;
            }
        }
        if (i10 == 0) {
            throw new GeneralSecurityException("keyset must contain at least one ENABLED key");
        }
        if (!z11 && !z10) {
            throw new GeneralSecurityException("keyset doesn't contain a valid primary key");
        }
        sd.a aVar = new sd.a();
        aVar.f13067a = new ConcurrentHashMap();
        aVar.c = clsA;
        for (c2 c2Var2 : d2Var.q()) {
            KeyStatusType keyStatusTypeT = c2Var2.t();
            KeyStatusType keyStatusType = KeyStatusType.ENABLED;
            if (keyStatusTypeT == keyStatusType) {
                Object objD = o.d(c2Var2.q().r(), c2Var2.q().s(), clsA);
                if (c2Var2.t() != keyStatusType) {
                    throw new GeneralSecurityException("only ENABLED key is allowed");
                }
                int i11 = c7.b.f2743a[c2Var2.s().ordinal()];
                if (i11 == 1 || i11 == 2) {
                    bArrArray = ByteBuffer.allocate(5).put((byte) 0).putInt(c2Var2.r()).array();
                } else if (i11 == 3) {
                    bArrArray = ByteBuffer.allocate(5).put((byte) 1).putInt(c2Var2.r()).array();
                } else {
                    if (i11 != 4) {
                        throw new GeneralSecurityException("unknown output prefix type");
                    }
                    bArrArray = c7.c.f2744a;
                }
                c7.k kVar = new c7.k(objD, bArrArray, c2Var2.t(), c2Var2.s());
                ArrayList arrayList = new ArrayList();
                arrayList.add(kVar);
                l lVar = new l(kVar.a());
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) aVar.f13067a;
                List list = (List) concurrentHashMap.put(lVar, Collections.unmodifiableList(arrayList));
                if (list != null) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.addAll(list);
                    arrayList2.add(kVar);
                    concurrentHashMap.put(lVar, Collections.unmodifiableList(arrayList2));
                }
                if (c2Var2.r() != d2Var.r()) {
                    continue;
                } else {
                    if (kVar.c != keyStatusType) {
                        throw new IllegalArgumentException("the primary entry has to be ENABLED");
                    }
                    if (aVar.a(kVar.a()).isEmpty()) {
                        throw new IllegalArgumentException("the primary entry cannot be set to an entry which is not held by this primitive set");
                    }
                    aVar.f13068b = kVar;
                }
            }
        }
        m mVar2 = (m) o.f2759e.get(cls);
        Class cls2 = (Class) aVar.c;
        if (mVar2 == null) {
            throw new GeneralSecurityException("No wrapper found for ".concat(cls2.getName()));
        }
        if (mVar2.a().equals(cls2)) {
            return mVar2.b(aVar);
        }
        throw new GeneralSecurityException("Wrong input primitive class, expected " + mVar2.a() + ", got " + cls2);
    }

    public j(Context context) {
        this.f8910a = 0;
        this.f8911b = context.getApplicationContext();
    }

    @Override // com.heytap.msp.okipc.client.Callback
    public void onFailure(ICall iCall, Throwable th) {
        sc.b bVar = (sc.b) this.f8911b;
        if (((AtomicBoolean) bVar.f13062a).compareAndSet(false, true)) {
            ScheduledFuture scheduledFuture = ((ScheduledFuture[]) bVar.f13063b)[0];
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMMON_DrsTrackImpl", "RT IPC failed, fallback to batch mode, code=%s, msg=%s", null, 0, "RT IPC failed");
            ((bf.b) bVar.f13064e).run();
        }
    }

    public j(int i9) {
        this.f8910a = i9;
        switch (i9) {
            case 7:
                this.f8911b = null;
                try {
                    KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                    this.f8911b = keyStore;
                    keyStore.load(null);
                    return;
                } catch (IOException | GeneralSecurityException e3) {
                    throw new IllegalStateException(e3);
                }
            case 11:
                this.f8911b = new SparseIntArray();
                return;
            default:
                return;
        }
    }

    @Override // com.heytap.msp.okipc.client.Callback
    public void onResponse(ICall iCall, Response response) {
        ((sc.b) this.f8911b).j(response != null ? (String) response.body : null);
    }

    public j(cg.a aVar) {
        this.f8910a = 6;
        this.f8911b = new ThreadPoolExecutor(0, CborTagType.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), aVar);
    }
}
