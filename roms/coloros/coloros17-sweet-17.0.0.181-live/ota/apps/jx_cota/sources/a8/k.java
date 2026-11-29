package a8;

import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.StrictMode;
import android.util.Log;
import android.view.View;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.heytap.mcssdk.PushService;
import com.heytap.msp.push.service.DataMessageCallbackService;
import com.oplus.cota.CotaApplication;
import com.oplus.cota.main.activity.DownloadActivity;
import com.oplus.cota.main.service.AppointmentDownloadJobService;
import com.oplus.cota.main.service.ConnectivityJobService;
import com.oplus.cota.main.service.CotaService;
import com.oplus.cota.statistics.ReportEventJobService;
import com.oplus.cota.util.networkmonitor.bean.NetworkState;
import i0.o0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.json.JSONObject;
import r8.f0;
import r8.g0;

/* JADX INFO: loaded from: classes.dex */
public final class k implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f154b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f155c;

    public /* synthetic */ k(int i7, Object obj, Object obj2) {
        this.f153a = i7;
        this.f155c = obj;
        this.f154b = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String string;
        boolean z10;
        String string2;
        int i7 = 3;
        boolean z11 = true;
        switch (this.f153a) {
            case 0:
                int i10 = z7.e.k().f11098k;
                r8.q qVarB = r8.q.b();
                androidx.appcompat.app.m mVar = qVarB.f8601c;
                if (mVar != null && mVar.isShowing()) {
                    qVarB.f8601c.dismiss();
                }
                g0.c("DownloadActivity", "onNetworkStateChange >>> :" + ((NetworkState) this.f154b).name() + ",download status:" + z2.i.d(i10));
                if ((i10 == 5 || i10 == 2 || i10 == 3) && ((NetworkState) this.f154b) == NetworkState.f5290b && z7.e.k().f11094f != 2 && !z7.e.k().i() && !r8.a.D0()) {
                    DownloadActivity downloadActivity = (DownloadActivity) this.f155c;
                    DownloadActivity downloadActivity2 = downloadActivity.f5254z;
                    r8.q.b().c(downloadActivity2, 6, false, new h(downloadActivity, downloadActivity2, 1), new i(downloadActivity, i7));
                }
                break;
            case 1:
                c3.c cVar = (c3.c) this.f155c;
                if (cVar.d) {
                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectNetwork().penaltyDeath().build());
                }
                try {
                    ((Runnable) this.f154b).run();
                } catch (Throwable th) {
                    cVar.f2670c.getClass();
                    if (Log.isLoggable("GlideExecutor", 6)) {
                        Log.e("GlideExecutor", "Request threw uncaught throwable", th);
                        return;
                    }
                    return;
                }
                break;
            case 2:
                com.google.android.material.textfield.d dVar = (com.google.android.material.textfield.d) this.f155c;
                ((EditText) this.f154b).removeTextChangedListener(((com.google.android.material.textfield.g) dVar.f4826b).f4831e);
                ((com.google.android.material.textfield.g) dVar.f4826b).e(true);
                break;
            case 3:
                boolean zIsPopupShowing = ((AutoCompleteTextView) this.f154b).isPopupShowing();
                com.google.android.material.textfield.j jVar = (com.google.android.material.textfield.j) this.f155c;
                ((com.google.android.material.textfield.o) jVar.f4839b).h(zIsPopupShowing);
                ((com.google.android.material.textfield.o) jVar.f4839b).j = zIsPopupShowing;
                break;
            case 4:
                ((AutoCompleteTextView) this.f154b).removeTextChangedListener(((com.google.android.material.textfield.o) ((com.google.android.material.textfield.d) this.f155c).f4826b).f4845e);
                break;
            case 5:
                ((EditText) this.f154b).removeTextChangedListener(((com.google.android.material.textfield.t) ((com.google.android.material.textfield.d) this.f155c).f4826b).f4884e);
                break;
            case 6:
                ArrayList arrayList = new ArrayList();
                arrayList.add("OUID");
                db.c cVar2 = (db.c) this.f155c;
                cVar2.i((Context) this.f154b, arrayList, true);
                ((ConcurrentHashMap) cVar2.f307a).remove("OUID");
                break;
            case 7:
                t2.d.q(new androidx.appcompat.app.t(9, this, (HashSet) this.f154b));
                t2.d.j().postDelayed(this, ((long) 1209600) * 1000);
                break;
            case 8:
                o0.e eVar = ((SwipeDismissBehavior) this.f155c).f4232a;
                if (eVar != null && eVar.h()) {
                    WeakHashMap weakHashMap = o0.f6329a;
                    ((View) this.f154b).postOnAnimation(this);
                    break;
                }
                break;
            case 9:
                AppointmentDownloadJobService appointmentDownloadJobService = (AppointmentDownloadJobService) this.f154b;
                int iN = r8.a.N(appointmentDownloadJobService);
                g0.c("AppointmentDownloadJobService", "net connected, status = " + iN);
                AppointmentDownloadJobService appointmentDownloadJobService2 = (AppointmentDownloadJobService) this.f155c;
                if (iN == 2 && r8.a.A(appointmentDownloadJobService) >= 20 && r8.a.z() > r8.a.C()) {
                    appointmentDownloadJobService2.f5269c = true;
                    f0.j(appointmentDownloadJobService).i();
                    f0.j(appointmentDownloadJobService).d.cancel(20200512);
                    f0.j(appointmentDownloadJobService).d();
                    Intent intent = new Intent("com.oplus.cota.COTA_START_DOWNLOAD");
                    intent.putExtra("wifiappointmentdownload", true);
                    intent.putExtra("downloadWithCellular", false);
                    intent.setClassName(appointmentDownloadJobService2.getPackageName(), CotaService.class.getName());
                    appointmentDownloadJobService2.startService(intent);
                    ((r8.x) r8.a.f8516f.get(r8.t.b().f8645m)).e(0, "pref.wifi_appointment");
                }
                appointmentDownloadJobService2.jobFinished(appointmentDownloadJobService2.f5267a, false);
                break;
            case 10:
                ConnectivityJobService connectivityJobService = (ConnectivityJobService) this.f154b;
                int iN2 = r8.a.N(connectivityJobService);
                g0.c("ConnectivityJobService", "net connected, status = " + iN2);
                if (iN2 != 0) {
                    int iIntValue = ((Integer) ((r8.x) r8.a.f8516f.get(r8.t.b().f8645m)).a(0, "pref.report_result_again")).intValue();
                    a0.c.w("isRetry = ", iIntValue, "ConnectivityJobService");
                    if (iIntValue != 0) {
                        if ((iIntValue & 1) == 1) {
                            String str = (String) ((r8.x) r8.a.f8516f.get(r8.t.b().f8645m)).a("", "pref.operation_download_type");
                            g0.a("ConnectivityJobService", "feedbackType = 1, operationType = " + str);
                            r8.a.u(1, connectivityJobService, str);
                        }
                        if ((iIntValue & 2) == 2) {
                            String str2 = (String) ((r8.x) r8.a.f8516f.get(r8.t.b().f8645m)).a("", "pref.operation_update_type");
                            g0.a("ConnectivityJobService", "feedbackType = 2, operationType = " + str2);
                            r8.a.u(2, connectivityJobService, str2);
                        }
                    }
                }
                ConnectivityJobService connectivityJobService2 = (ConnectivityJobService) this.f155c;
                connectivityJobService2.jobFinished(connectivityJobService2.f5271a, false);
                break;
            case 11:
                z.a aVar = (z.a) ((com.coui.appcompat.progressbar.q) this.f154b).f3684b;
                if (aVar != null) {
                    aVar.f((Typeface) this.f155c);
                }
                break;
            case 12:
                ((f0.e) this.f154b).accept(this.f155c);
                break;
            case 13:
                PushService pushService = PushService.getInstance();
                DataMessageCallbackService dataMessageCallbackService = (DataMessageCallbackService) this.f155c;
                pushService.innerInit(dataMessageCallbackService.getApplicationContext());
                com.heytap.mcssdk.c.a(dataMessageCallbackService.getApplicationContext(), (Intent) this.f154b, dataMessageCallbackService);
                break;
            default:
                ReportEventJobService reportEventJobService = (ReportEventJobService) this.f154b;
                ArrayList arrayListF = q8.b.h(reportEventJobService).f();
                g0.a("ReportEventJobService", "count = " + arrayListF.size());
                int size = arrayListF.size();
                ReportEventJobService reportEventJobService2 = (ReportEventJobService) this.f155c;
                if (size <= 0) {
                    reportEventJobService2.jobFinished(reportEventJobService2.f5287a, false);
                } else {
                    int size2 = arrayListF.size();
                    int i11 = 0;
                    while (i11 < size2) {
                        i11++;
                        p8.a aVar2 = (p8.a) arrayListF.get(i11);
                        if (aVar2.f8290c.equals("simcard_status")) {
                            String str3 = aVar2.d;
                            int i12 = ReportEventJobService.f5286c;
                            try {
                                JSONObject jSONObject = new JSONObject(str3);
                                jSONObject.put("sim_carrier_id", r8.a.n(jSONObject.optString("sim_carrier_id")));
                                jSONObject.put("sim_carrier_name", r8.a.n(jSONObject.optString("sim_carrier_name")));
                                string = jSONObject.toString();
                            } catch (Exception e10) {
                                g0.a("ReportEventJobService", "Failed to decrypt CarrierName and CarrierId: " + e10.getMessage());
                                string = str3;
                            }
                            if (!string.equals(str3)) {
                                aVar2.d = string;
                            }
                        } else {
                            if (aVar2.f8290c.equals("simcard_load_proof")) {
                                String str4 = aVar2.d;
                                int i13 = ReportEventJobService.f5286c;
                                try {
                                    JSONObject jSONObject2 = new JSONObject(str4);
                                    String strOptString = jSONObject2.optString("sim1_mcc");
                                    String strOptString2 = jSONObject2.optString("sim1_mnc");
                                    String strOptString3 = jSONObject2.optString("sim2_mcc");
                                    String strOptString4 = jSONObject2.optString("sim2_mnc");
                                    z10 = z11;
                                    try {
                                        jSONObject2.put("sim1_mcc", r8.a.n(strOptString));
                                        jSONObject2.put("sim1_mnc", r8.a.n(strOptString2));
                                        jSONObject2.put("sim2_mcc", r8.a.n(strOptString3));
                                        jSONObject2.put("sim2_mnc", r8.a.n(strOptString4));
                                        string2 = jSONObject2.toString();
                                    } catch (Exception e11) {
                                        e = e11;
                                        g0.a("ReportEventJobService", "Failed to decrypt MCC and MNC: " + e.getMessage());
                                        string2 = str4;
                                    }
                                } catch (Exception e12) {
                                    e = e12;
                                    z10 = z11;
                                }
                                if (!string2.equals(str4)) {
                                    aVar2.d = string2;
                                }
                            } else {
                                z10 = z11;
                            }
                            z11 = z10;
                        }
                        break;
                    }
                    Response responseExecute = null;
                    try {
                        String strZ = r8.a.Z(reportEventJobService);
                        if ("".equals(strZ)) {
                            strZ = r8.a.W(reportEventJobService);
                        }
                        Request requestA = i8.b.a(reportEventJobService, strZ.concat("/cota/dcs/report"), arrayListF);
                        if (requestA != null) {
                            OkHttpClient okHttpClientB = ((CotaApplication) reportEventJobService.getApplicationContext()).b();
                            if (okHttpClientB == null) {
                                g0.b("ReportEventJobService", "ReportEventRunnable.OkHttpClient is null");
                            } else {
                                responseExecute = okHttpClientB.newCall(requestA).execute();
                            }
                        }
                        if (responseExecute != null) {
                            int iCode = responseExecute.code();
                            if (iCode != 200) {
                                g0.d("ReportEventJobService", " response error code:" + iCode);
                            } else {
                                q8.b.h(reportEventJobService).a(arrayListF);
                                g0.a("ReportEventJobService", " response is:" + responseExecute.body().string());
                            }
                            if (responseExecute != null) {
                                try {
                                    responseExecute.close();
                                } catch (Exception e13) {
                                    g0.d("ReportEventJobService", e13.getMessage());
                                }
                            }
                            reportEventJobService2.jobFinished(reportEventJobService2.f5287a, false);
                        } else {
                            g0.d("ReportEventJobService", " response is null");
                            reportEventJobService2.jobFinished(reportEventJobService2.f5287a, false);
                        }
                    } catch (IOException unused) {
                        g0.b("ReportEventJobService", "ReportEventRunnable IOException");
                    } catch (Exception e14) {
                        g0.d("ReportEventJobService", " ReportEventRunnable Exception" + e14.getMessage());
                    }
                }
                break;
        }
    }

    public /* synthetic */ k(Object obj, Object obj2, int i7, boolean z10) {
        this.f153a = i7;
        this.f154b = obj;
        this.f155c = obj2;
    }

    public k(SwipeDismissBehavior swipeDismissBehavior, View view, boolean z10) {
        this.f153a = 8;
        this.f155c = swipeDismissBehavior;
        this.f154b = view;
    }
}
