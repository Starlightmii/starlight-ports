package a2;

import android.os.PowerManager;
import android.provider.Settings;
import com.heytap.msp.okipc.Constants;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import com.oplus.ota.OTAApplication;
import com.oplus.ota.enterprise.EnterpriseJobService;
import com.oplus.ota.strategy.ConnectivityJobService;
import okhttp3.OkHttpClient;
import okhttp3.k0;
import okhttp3.m0;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class k implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f75a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f76b;

    public /* synthetic */ k(int i9) {
        this.f75a = i9;
    }

    private final void a() {
        k0 k0VarF;
        n8.l.c("QueryRecruitCardInfoRunnable", "QueryRecruitCardInfoRunnable start");
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) ((ConnectivityJobService) this.f76b).getSystemService("power")).newWakeLock(1, "ota:QueryRecruitCardInfoRunnable");
        wakeLockNewWakeLock.acquire(20000L);
        try {
            okhttp3.f0 f0VarC = com.oplus.ota.query.i.C((ConnectivityJobService) this.f76b);
            if (Settings.Secure.getInt(((ConnectivityJobService) this.f76b).getContentResolver(), "user_setup_complete", 0) == 1) {
                OkHttpClient okHttpClientD = OTAApplication.d();
                synchronized (OTAApplication.f7926e) {
                    k0VarF = ((okhttp3.internal.connection.i) okHttpClientD.newCall(f0VarC)).f();
                }
            } else {
                k0VarF = null;
            }
            if (k0VarF != null) {
                m0 m0Var = k0VarF.f12211g;
                int iB = k0VarF.b();
                dc.a.v(iB, "QueryOTAHttpTask response state is ", "QueryRecruitCardInfoRunnable");
                if (iB == 200) {
                    n8.l.c("ResponseParser", "parseUpgradeRecruitTypeResponse start");
                    String str = "";
                    if (m0Var == null) {
                        n8.l.d("ResponseParser", "parseUpgradeRecruitTypeResponse, HttpResponse is null.");
                    } else {
                        try {
                            String strE = m0Var.e();
                            n8.l.c("ResponseParser", "parseUpgradeRecruitTypeResponse strResult=" + strE);
                            JSONObject jSONObject = new JSONObject(strE);
                            int iOptInt = jSONObject.optInt("responseCode");
                            n8.l.c("ResponseParser", "resultCode = " + iOptInt);
                            if (iOptInt == 200) {
                                String strOptString = jSONObject.optString(Constants.BODY);
                                if (!strOptString.equals("{}")) {
                                    JSONObject jSONObject2 = new JSONObject(strOptString);
                                    String strI = ic.i.f9941f.i("recruit_aid");
                                    String strI2 = ic.i.f9941f.i("recruit_status");
                                    String strOptString2 = jSONObject2.optString("recruitAid");
                                    String strOptString3 = new JSONObject(jSONObject2.optString("appointment")).optString(ClientDataEntity.COL_STATUS);
                                    n8.l.c("ResponseParser", "recruitAid = " + strOptString2 + " lastRecordRecruitAid = " + strI + " lastRecordRecruitstatus = " + strI2);
                                    if (!strI.equals(strOptString2) || !strI2.equals(strOptString3)) {
                                        try {
                                            ic.i.f9941f.u(strOptString2, "recruit_aid");
                                            ic.i.f9941f.u(strOptString3, "recruit_status");
                                            str = strOptString3;
                                        } catch (Exception unused) {
                                            str = strOptString3;
                                            n8.l.d("ResponseParser", "error occur while parsing recruit response");
                                        }
                                    }
                                }
                            }
                        } catch (Exception unused2) {
                        }
                    }
                    n8.l.c("QueryRecruitCardInfoRunnable", "processQueryRecruitCardResponseCallbackData result: " + str);
                    str.getClass();
                    switch (str) {
                        case "reject":
                            n8.g.w2((ConnectivityJobService) this.f76b, 0, "recruit_card_tag", 2);
                            break;
                        case "pass":
                            n8.g.w2((ConnectivityJobService) this.f76b, 0, "recruit_card_tag", 1);
                            n8.g.w2((ConnectivityJobService) this.f76b, 1, "FZTJ0002", 12);
                            break;
                        case "not_appointment":
                            n8.g.w2((ConnectivityJobService) this.f76b, 1, "FZTJ0001", 11);
                            break;
                    }
                } else {
                    n8.l.c("QueryRecruitCardInfoRunnable", "Httpresponse return error.");
                }
            } else {
                n8.l.g("QueryRecruitCardInfoRunnable", "HttpResponse response is null");
            }
            if (k0VarF != null) {
                k0VarF.close();
            }
            if (wakeLockNewWakeLock.isHeld()) {
                wakeLockNewWakeLock.release();
            }
        } catch (Exception e3) {
            n8.l.d("QueryRecruitCardInfoRunnable", "" + e3);
            if (wakeLockNewWakeLock.isHeld()) {
                wakeLockNewWakeLock.release();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:323:0x0215 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x0208 A[Catch: all -> 0x0204, TRY_LEAVE, TryCatch #1 {all -> 0x0204, blocks: (B:76:0x01fe, B:80:0x0208), top: B:294:0x01fe }] */
    /* JADX WARN: Code duplicated, block: B:87:0x021c A[DONT_INVERT, PHI: r8
      0x021c: PHI (r8v6 int) = (r8v0 ??), (r8v3 ??) binds: [B:83:0x0213, B:84:0x0215] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:88:0x021e A[Catch: all -> 0x021a, TryCatch #17 {all -> 0x021a, blocks: (B:84:0x0215, B:88:0x021e, B:90:0x0225), top: B:323:0x0215 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x0225 A[Catch: all -> 0x021a, TRY_LEAVE, TryCatch #17 {all -> 0x021a, blocks: (B:84:0x0215, B:88:0x021e, B:90:0x0225), top: B:323:0x0215 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x024d  */
    /* JADX WARN: Code restructure failed: missing block: B:342:?, code lost:
    
        return;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:95:0x024d, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v3, types: [int] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instruction units count: 1742
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a2.k.run():void");
    }

    public /* synthetic */ k(Object obj, int i9) {
        this.f75a = i9;
        this.f76b = obj;
    }

    public k(EnterpriseJobService enterpriseJobService, EnterpriseJobService enterpriseJobService2) {
        this.f75a = 25;
        this.f76b = enterpriseJobService;
        enterpriseJobService.f7978b = enterpriseJobService2;
    }
}
