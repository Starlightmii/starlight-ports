package ta;

import android.R;
import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.SQLException;
import android.net.Uri;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.view.Choreographer;
import android.view.View;
import android.widget.ListView;
import androidx.recyclerview.widget.w1;
import androidx.view.e;
import com.coui.appcompat.poplist.COUIPopupMenuRootView;
import com.coui.appcompat.poplist.COUITouchRecyclerView;
import com.coui.appcompat.poplist.RoundFrameLayout;
import com.coui.appcompat.poplist.f1;
import com.coui.appcompat.poplist.m;
import com.coui.appcompat.poplist.o;
import com.google.android.datatransport.Priority;
import com.oplus.drs.core.upload.gate.n;
import com.oplus.ota.downloader.DownloadException;
import com.oplus.thirdkit.sdk.util.Constants;
import com.oppo.obus.common.configmetadata.core.entity.AreaConfig;
import com.oppo.obus.common.configmetadata.core.entity.event.MinAppEventConfig;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import ka.f;
import ka.g;
import ka.i;
import kotlin.reflect.w;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile d f13186e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f13188b;
    public Object c;
    public Object d;

    public /* synthetic */ d(int i9) {
        this.f13187a = i9;
    }

    public static void a(d dVar, String str, int i9, String str2) {
        boolean zB;
        String string;
        String strF;
        String str3;
        String str4;
        AreaConfig areaConfig;
        dVar.getClass();
        v8.d.j("ConfigRetryMgr", "[doFetchAndScheduleRetry] ====== appId=" + str + ", attemptIndex=" + i9 + ", trigger=" + str2 + " ======");
        z8.c cVar = (z8.c) ((ConcurrentHashMap) dVar.f13188b).get(str);
        if (cVar == null || cVar.f13797a == 4) {
            v8.d.e("ConfigRetryMgr", "[doFetchAndScheduleRetry] state=null or already success, skip");
            return;
        }
        boolean zG = w.f(q8.a.f12648b).g(str);
        StringBuilder sb2 = new StringBuilder("[doFetchAndScheduleRetry] appId=");
        sb2.append(str);
        sb2.append(" hasConfig=");
        sb2.append(!zG);
        v8.d.j("ConfigRetryMgr", sb2.toString());
        if (!zG) {
            v8.d.j("ConfigRetryMgr", "[doFetchAndScheduleRetry] appId=" + str + " already has config, stop retry");
            cVar.f13797a = 4;
            ((ConcurrentHashMap) dVar.c).remove(str);
            i.f10786a.k(str);
            return;
        }
        boolean zE = v8.i.e();
        v8.d.j("ConfigRetryMgr", "[doFetchAndScheduleRetry] networkAvailable=" + zE);
        if (!zE) {
            v8.d.j("ConfigRetryMgr", "[doFetchAndScheduleRetry] No network, suspending retry for appId=" + str + ", attemptIndex=" + i9);
            cVar.f13797a = 3;
            ((ConcurrentHashMap) dVar.c).put(str, Integer.valueOf(i9));
            g gVar = new g();
            gVar.f10769a = i9 + 1;
            gVar.f10770b = str2;
            gVar.c = System.currentTimeMillis();
            gVar.d = false;
            gVar.f10771e = "NONE";
            gVar.f10772f = true;
            gVar.f10780n = "NO_NETWORK";
            gVar.f10781o = "Suspended, waiting for network recovery";
            i.f10786a.m(str, gVar);
            return;
        }
        cVar.f13797a = 1;
        g gVar2 = new g();
        int i10 = i9 + 1;
        gVar2.f10769a = i10;
        gVar2.f10770b = str2;
        gVar2.c = System.currentTimeMillis();
        gVar2.d = true;
        gVar2.f10771e = v8.i.d();
        gVar2.f10773g = str2.startsWith("NETWORK_RESUME");
        try {
            zB = n.d(q8.a.f12647a).b();
            v8.d.j("ConfigRetryMgr", "[doFetchAndScheduleRetry] gateAllowed=" + zB);
        } catch (Throwable th) {
            v8.d.k("ConfigRetryMgr", "[doFetchAndScheduleRetry] Gate check error, allow by default: " + v8.c.a(th));
            zB = true;
        }
        if (zB) {
            gVar2.f10774h = "PASS";
            StringBuilder sbV = e.v("[doFetchAndScheduleRetry] starting fetch for appId=", str, ", configService=");
            sbV.append(x8.b.c == null ? "NULL" : "OK");
            v8.d.j("ConfigRetryMgr", sbV.toString());
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                b9.e eVar = x8.b.c;
                if (eVar != null) {
                    ArrayList arrayList = new ArrayList(1);
                    arrayList.add(str);
                    v8.d.j("ConfigRetryMgr", "[doFetchAndScheduleRetry] calling fetchConfigDirectly for appId=" + str);
                    x9.a aVarG = eVar.g(arrayList);
                    gVar2.f10782p = System.currentTimeMillis() - jCurrentTimeMillis;
                    StringBuilder sb3 = new StringBuilder("[doFetchAndScheduleRetry] rawResponse=");
                    if (aVarG == null) {
                        string = "NULL";
                    } else {
                        StringBuilder sb4 = new StringBuilder("code=");
                        sb4.append(aVarG.f13595a);
                        sb4.append(", httpCode=");
                        sb4.append(aVarG.c);
                        sb4.append(", data=");
                        sb4.append(aVarG.f13596b == null ? "NULL" : "exists");
                        sb4.append(", ex=");
                        sb4.append(v8.c.a(aVarG.f13597e));
                        string = sb4.toString();
                    }
                    sb3.append(string);
                    sb3.append(", duration=");
                    sb3.append(gVar2.f10782p);
                    sb3.append("ms");
                    v8.d.j("ConfigRetryMgr", sb3.toString());
                    if (aVarG != null) {
                        gVar2.f10775i = aVarG.f13595a;
                        gVar2.f10776j = aVarG.c;
                        gVar2.f10777k = aVarG.d;
                        Exception exc = aVarG.f13597e;
                        if (exc != null) {
                            gVar2.f10783q = exc.getClass().getName();
                        }
                        if (!(aVarG.f13595a == 200) || (areaConfig = aVarG.f13596b) == null) {
                            gVar2.f10778l = false;
                            int i11 = aVarG.f13595a;
                            switch (i11) {
                                case 1:
                                    strF = "NO_APP_KEY_SECRET";
                                    break;
                                case 2:
                                    strF = "INPUT_JSON_ERROR";
                                    break;
                                case 3:
                                    strF = "OUTPUT_JSON_ERROR";
                                    break;
                                case 4:
                                    strF = "NETWORK_ERROR";
                                    break;
                                case 5:
                                    strF = "NO_NETWORK";
                                    break;
                                case 6:
                                    strF = "SERVER_GATEWAY_ERROR";
                                    break;
                                case 7:
                                    strF = "SERVER_BUSINESS_ERROR";
                                    break;
                                default:
                                    if (i11 < 500 || i11 >= 600) {
                                        str4 = (i11 < 400 || i11 >= 500) ? "ERROR_CODE_" : "CLIENT_ERROR_";
                                    } else {
                                        str4 = "SERVER_ERROR_";
                                    }
                                    strF = e.f(i11, str4);
                                    break;
                            }
                            gVar2.f10780n = strF;
                            StringBuilder sb5 = new StringBuilder("code=");
                            sb5.append(aVarG.f13595a);
                            sb5.append(", httpCode=");
                            sb5.append(aVarG.c);
                            sb5.append(", bizResp=");
                            sb5.append(aVarG.d);
                            if (aVarG.f13597e != null) {
                                str3 = ", ex=" + v8.c.a(aVarG.f13597e);
                            } else {
                                str3 = "";
                            }
                            sb5.append(str3);
                            gVar2.f10781o = sb5.toString();
                            v8.d.k("ConfigRetryMgr", "[doFetchAndScheduleRetry] Config fetch failed for appId=" + str + ", " + gVar2.f10781o);
                        } else {
                            gVar2.f10778l = true;
                            gVar2.f10779m = d(areaConfig, str);
                            v8.d.j("ConfigRetryMgr", "[doFetchAndScheduleRetry] Config fetch succeeded for appId=" + str + ", code=" + aVarG.f13595a + ", httpCode=" + aVarG.c + ", rulesCount=" + gVar2.f10779m);
                        }
                    } else {
                        gVar2.f10782p = System.currentTimeMillis() - jCurrentTimeMillis;
                        gVar2.f10778l = true;
                        gVar2.f10775i = 200;
                        v8.d.j("ConfigRetryMgr", "[doFetchAndScheduleRetry] Config already exists for appId=" + str + " (fetchConfigDirectly returned null)");
                    }
                } else {
                    gVar2.f10782p = System.currentTimeMillis() - jCurrentTimeMillis;
                    gVar2.f10780n = "EXCEPTION";
                    gVar2.f10781o = "configService is null";
                    v8.d.i("ConfigRetryMgr", "[doFetchAndScheduleRetry] CRITICAL: configService is NULL!");
                }
            } catch (Throwable th2) {
                gVar2.f10782p = System.currentTimeMillis() - jCurrentTimeMillis;
                gVar2.f10780n = "EXCEPTION";
                gVar2.f10781o = v8.c.a(th2);
                gVar2.f10783q = th2.getClass().getName();
                StringBuilder sbV2 = e.v("[doFetchAndScheduleRetry] Config fetch exception for appId=", str, ", ex=");
                sbV2.append(v8.c.a(th2));
                v8.d.i("ConfigRetryMgr", sbV2.toString());
                v8.d.g("ConfigRetryMgr", "[doFetchAndScheduleRetry] Config fetch exception stack for appId=" + str, th2);
            }
        } else {
            gVar2.f10774h = "BLOCKED";
            gVar2.f10780n = "GATE_BLOCKED";
            gVar2.f10781o = "enableNetRequest=false or other gate restriction";
            v8.d.j("ConfigRetryMgr", "[doFetchAndScheduleRetry] Gate blocked for appId=" + str + ", attemptIndex=" + i9);
        }
        com.oplus.drs.core.rt.c cVar2 = i.f10786a;
        cVar2.m(str, gVar2);
        boolean zG2 = w.f(q8.a.f12648b).g(str);
        StringBuilder sb6 = new StringBuilder("[doFetchAndScheduleRetry] post-fetch check: appId=");
        sb6.append(str);
        sb6.append(", hasConfig=");
        sb6.append(!zG2);
        v8.d.j("ConfigRetryMgr", sb6.toString());
        if (!zG2) {
            v8.d.j("ConfigRetryMgr", "[doFetchAndScheduleRetry] Config fetch SUCCEEDED for appId=" + str + " after attempt " + i10);
            cVar.f13797a = 4;
            ((ConcurrentHashMap) dVar.c).remove(str);
            cVar2.k(str);
            return;
        }
        if (i9 < 3) {
            long jMin = Math.min((long) (Math.pow(2.0d, i9) * 5000.0d), 20000L);
            cVar.f13797a = 2;
            StringBuilder sbV3 = e.v("[doFetchAndScheduleRetry] Scheduling retry for appId=", str, ", nextAttempt=");
            sbV3.append(2 + i9);
            sbV3.append(", delay=");
            sbV3.append(jMin);
            sbV3.append("ms");
            v8.d.j("ConfigRetryMgr", sbV3.toString());
            ((ScheduledThreadPoolExecutor) r8.e.h()).schedule(new z8.a(dVar, str, i10, 0), jMin, TimeUnit.MILLISECONDS);
            return;
        }
        v8.d.k("ConfigRetryMgr", "[doFetchAndScheduleRetry] Max retry reached for appId=" + str + ", totalAttempts=" + i10 + ", GIVING UP");
        cVar.f13797a = 5;
        ((ConcurrentHashMap) dVar.c).remove(str);
        try {
            f fVar = (f) ((ConcurrentHashMap) cVar2.f7520b).get(str);
            if (fVar == null) {
                return;
            }
            synchronized (fVar) {
                fVar.d = Constants.REPAIR_RESULT_FAILED;
            }
            v8.d.j("ConfigFetchTracker", "onMaxRetryReached: appId=" + str);
            cVar2.s(str);
        } catch (Throwable th3) {
            v8.d.d(5, "ConfigFetchTracker", "onMaxRetryReached error", th3);
        }
    }

    public static int d(AreaConfig areaConfig, String str) {
        try {
            List<MinAppEventConfig> event = areaConfig.getEvent();
            if (event != null) {
                for (MinAppEventConfig minAppEventConfig : event) {
                    if (str.equals(String.valueOf(minAppEventConfig.getAppId()))) {
                        if (minAppEventConfig.getEvents() != null) {
                            return minAppEventConfig.getEvents().size();
                        }
                        return 0;
                    }
                }
            }
        } catch (Exception e3) {
            v8.d.k("ConfigRetryMgr", "[ConfigRetryMgr] countRulesFromResponse error: " + e3.getMessage());
        }
        return 0;
    }

    public static d e(Context context) {
        d dVar = f13186e;
        if (dVar == null) {
            synchronized (d.class) {
                try {
                    dVar = f13186e;
                    if (dVar == null) {
                        dVar = new d(context);
                        f13186e = dVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return dVar;
    }

    public void b(double d, float f3) {
        int length = ((float[]) this.f13188b).length + 1;
        int iBinarySearch = Arrays.binarySearch((double[]) this.c, d);
        if (iBinarySearch < 0) {
            iBinarySearch = (-iBinarySearch) - 1;
        }
        this.c = Arrays.copyOf((double[]) this.c, length);
        this.f13188b = Arrays.copyOf((float[]) this.f13188b, length);
        this.d = new double[length];
        double[] dArr = (double[]) this.c;
        System.arraycopy(dArr, iBinarySearch, dArr, iBinarySearch + 1, (length - iBinarySearch) - 1);
        ((double[]) this.c)[iBinarySearch] = d;
        ((float[]) this.f13188b)[iBinarySearch] = f3;
    }

    public q3.b c() {
        String strConcat = ((String) this.c) == null ? " backendName" : "";
        if (((Priority) this.d) == null) {
            strConcat = strConcat.concat(" priority");
        }
        if (strConcat.isEmpty()) {
            return new q3.b((String) this.c, (byte[]) this.f13188b, (Priority) this.d);
        }
        throw new IllegalStateException("Missing required properties:".concat(strConcat));
    }

    public double f(double d) {
        if (d < 0.0d) {
            d = 0.0d;
        } else if (d > 1.0d) {
            d = 1.0d;
        }
        int iBinarySearch = Arrays.binarySearch((double[]) this.c, d);
        if (iBinarySearch > 0) {
            return 1.0d;
        }
        if (iBinarySearch == 0) {
            return 0.0d;
        }
        int i9 = -iBinarySearch;
        int i10 = i9 - 1;
        float[] fArr = (float[]) this.f13188b;
        float f3 = fArr[i10];
        int i11 = i9 - 2;
        float f10 = fArr[i11];
        double[] dArr = (double[]) this.c;
        double d10 = dArr[i10];
        double d11 = dArr[i11];
        double d12 = ((double) (f3 - f10)) / (d10 - d11);
        return ((((d * d) - (d11 * d11)) * d12) / 2.0d) + ((d - d11) * (((double) f10) - (d12 * d11))) + ((double[]) this.d)[i11];
    }

    public ContentProviderClient g(ContentResolver contentResolver) {
        synchronized (this.f13188b) {
            try {
                ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = (ContentProviderClient) ((ConcurrentHashMap) this.c).get(-100);
                if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                    contentProviderClientAcquireUnstableContentProviderClient = contentResolver.acquireUnstableContentProviderClient(((Uri) this.d).getAuthority());
                    if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                        Log.e("AppSettings", "Cannot get correct uri: " + ((Uri) this.d).getAuthority() + " , due to OS VERSION below 11.3");
                        return null;
                    }
                    ((ConcurrentHashMap) this.c).put(-100, contentProviderClientAcquireUnstableContentProviderClient);
                }
                return contentProviderClientAcquireUnstableContentProviderClient;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public double h(double d) {
        return Math.sin(f(d) * 6.283185307179586d);
    }

    public boolean i(String str, byte[] bArr) {
        if (bArr.length == 0) {
            return false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put(com.heytap.msp.okipc.Constants.BODY, bArr);
        if (str != null) {
            contentValues.put("requestId", str);
        }
        try {
            return ((Context) this.f13188b).getContentResolver().insert((Uri) this.d, contentValues) != null;
        } catch (Exception e3) {
            com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMM_StandaloneProviderClient", "insert DeadObjectException, main process killed?", e3, new Object[0]);
            return false;
        } catch (Throwable th) {
            com.oplus.drs.rom.sdk.comm.log.c.c("DRS_SDK_COMM_StandaloneProviderClient", "insert failed, authority=%s", th, (String) this.c);
            return false;
        }
    }

    public void j() {
        o oVar = ((COUIPopupMenuRootView) this.d).G;
        if (oVar != null) {
            m mVar = (m) ((sc.c) oVar).f13066a;
            mVar.O = false;
            mVar.f4051l = null;
            mVar.f4064z.getClass();
            try {
                super/*android.widget.PopupWindow*/.dismiss();
            } catch (IllegalArgumentException e3) {
                e2.a.f("COUIPopupListWindow", "Failed to dismiss popup window, view may be detached: " + e3.getMessage());
            }
        }
    }

    public void k() {
        View childAt;
        COUITouchRecyclerView cOUITouchRecyclerView;
        View view;
        o oVar = ((COUIPopupMenuRootView) this.d).G;
        if (oVar != null) {
            m mVar = (m) ((sc.c) oVar).f13066a;
            if (!mVar.x || (cOUITouchRecyclerView = mVar.f4057r) == null) {
                ListView listView = mVar.f4054o;
                if (listView == null || (childAt = listView.getChildAt(0)) == null) {
                    return;
                }
                childAt.performAccessibilityAction(64, null);
                return;
            }
            w1 w1VarFindViewHolderForAdapterPosition = cOUITouchRecyclerView.findViewHolderForAdapterPosition(0);
            if (w1VarFindViewHolderForAdapterPosition == null || (view = w1VarFindViewHolderForAdapterPosition.itemView) == null) {
                return;
            }
            view.performAccessibilityAction(64, null);
        }
    }

    public void l() {
        o oVar = ((COUIPopupMenuRootView) this.d).G;
        if (oVar != null) {
            m mVar = (m) ((sc.c) oVar).f13066a;
            mVar.O = false;
            mVar.f4051l = null;
            m.q(mVar.f4050k, false);
            mVar.C = 0;
            mVar.D = 0;
            mVar.f4064z.getClass();
            try {
                super/*android.widget.PopupWindow*/.dismiss();
            } catch (IllegalArgumentException e3) {
                e2.a.f("COUIPopupListWindow", "Failed to dismiss popup window, view may be detached: " + e3.getMessage());
            }
        }
    }

    public void m() {
        boolean z10;
        o oVar = ((COUIPopupMenuRootView) this.d).G;
        if (oVar != null) {
            m mVar = (m) ((sc.c) oVar).f13066a;
            mVar.O = false;
            boolean z11 = true;
            if (mVar.R) {
                mVar.setTouchable(true);
                mVar.R = false;
                z10 = true;
            } else {
                z10 = false;
            }
            if (mVar.S) {
                mVar.setFocusable(true);
                mVar.R = false;
            } else {
                z11 = z10;
            }
            if (z11) {
                mVar.update();
            }
        }
    }

    public void n(mc.d dVar) {
        if (!t(dVar) && 10 >= dVar.f11588a) {
            dVar.f11588a = 20;
            dVar.f11602q = new DownloadException(6, "database error");
            s4.a.h("DownloadResponse", "download database error, but in downloading return");
            return;
        }
        ((mc.c) this.d).a(dVar);
        if (25 == dVar.f11588a) {
            ((com.google.common.reflect.w) this.f13188b).c(dVar.f11592g);
            s4.a.h("DownloadResponse", "delete downloadInfo by status is complete");
        }
        if (20 == dVar.f11588a) {
            ((com.google.common.reflect.w) this.f13188b).c(dVar.f11592g);
            try {
                s4.a.h("DownloadResponse", "delete downloadInfo and file by status error, result: " + new File(dVar.f11593h).delete());
            } catch (Exception e3) {
                s4.a.k("DownloadResponse", "delete file failed, when download status error: " + e3.toString());
            }
        }
        DownloadException downloadException = dVar.f11602q;
        if (downloadException != null && 6 == downloadException.getCode()) {
            com.google.common.reflect.w wVar = (com.google.common.reflect.w) this.f13188b;
            try {
                ((nc.a) wVar.d).close();
            } catch (Exception e10) {
                s4.a.k("DownloadDatabaseController", "close database error:" + e10.toString());
            }
            wVar.d = new nc.a((Context) wVar.f6708b, (androidx.appcompat.app.i) wVar.c);
            s4.a.C("DownloadResponse", 1, "restore database for download");
        }
        Message messageObtainMessage = ((com.google.android.gms.internal.common.f) this.c).obtainMessage();
        mc.c cVar = (mc.c) this.d;
        messageObtainMessage.obj = cVar;
        messageObtainMessage.what = cVar.f11578a;
        messageObtainMessage.sendToTarget();
    }

    public void o() {
        View childAt;
        COUITouchRecyclerView cOUITouchRecyclerView;
        View view;
        COUIPopupMenuRootView cOUIPopupMenuRootView = (COUIPopupMenuRootView) this.d;
        cOUIPopupMenuRootView.f3829e = true;
        f1 f1Var = cOUIPopupMenuRootView.f3840v;
        if (f1Var != null && f1Var.f4000u != null) {
            f1Var.f3995p = true;
        }
        o oVar = cOUIPopupMenuRootView.G;
        if (oVar != null) {
            m mVar = (m) ((sc.c) oVar).f13066a;
            if (!mVar.x || (cOUITouchRecyclerView = mVar.f4058s) == null) {
                ListView listView = mVar.f4055p;
                if (listView != null && (childAt = listView.getChildAt(0)) != null) {
                    childAt.performAccessibilityAction(64, null);
                }
            } else {
                w1 w1VarFindViewHolderForAdapterPosition = cOUITouchRecyclerView.findViewHolderForAdapterPosition(0);
                if (w1VarFindViewHolderForAdapterPosition != null && (view = w1VarFindViewHolderForAdapterPosition.itemView) != null) {
                    view.performAccessibilityAction(64, null);
                }
            }
        }
        RoundFrameLayout roundFrameLayout = cOUIPopupMenuRootView.f3842y;
        if (roundFrameLayout != null) {
            roundFrameLayout.f3877b.setEmpty();
            roundFrameLayout.f3883j = 1.0f;
            roundFrameLayout.invalidateOutline();
        }
    }

    public void p() {
        RoundFrameLayout roundFrameLayout;
        COUITouchRecyclerView cOUITouchRecyclerView;
        View view;
        COUITouchRecyclerView cOUITouchRecyclerView2;
        COUIPopupMenuRootView cOUIPopupMenuRootView = (COUIPopupMenuRootView) this.d;
        f1 f1Var = cOUIPopupMenuRootView.f3840v;
        if (f1Var != null) {
            f1Var.f3995p = false;
            f1Var.f4000u = null;
            f1Var.f4001v = -1;
            f1Var.f4002w = false;
        }
        cOUIPopupMenuRootView.f3827a = false;
        RoundFrameLayout roundFrameLayout2 = cOUIPopupMenuRootView.f3842y;
        if (roundFrameLayout2 != null) {
            roundFrameLayout2.setAllowDispatchEvent(true);
        }
        RoundFrameLayout roundFrameLayout3 = cOUIPopupMenuRootView.x;
        if (roundFrameLayout3 != null) {
            roundFrameLayout3.setSpotLightTouchEnabled(true);
        }
        o oVar = cOUIPopupMenuRootView.G;
        if (oVar != null) {
            m mVar = (m) ((sc.c) oVar).f13066a;
            if (mVar.x && (cOUITouchRecyclerView2 = mVar.f4058s) != null) {
                s2.a aVar = cOUITouchRecyclerView2.f3869u;
                if (aVar != null) {
                    aVar.c(R.attr.state_hovered, false, false, false);
                    cOUITouchRecyclerView2.f3869u.c(1, false, false, false);
                }
                cOUITouchRecyclerView2.y(false);
            }
            if (mVar.f4051l != null) {
                if (!mVar.x || (cOUITouchRecyclerView = mVar.f4058s) == null) {
                    ListView listView = mVar.f4055p;
                    if (listView != null && listView.getChildAt(0) != null) {
                        mVar.f4055p.getChildAt(0).setBackground(null);
                    }
                } else {
                    w1 w1VarFindViewHolderForAdapterPosition = cOUITouchRecyclerView.findViewHolderForAdapterPosition(0);
                    if (w1VarFindViewHolderForAdapterPosition != null && (view = w1VarFindViewHolderForAdapterPosition.itemView) != null) {
                        view.setBackground(null);
                    }
                }
                mVar.f4051l = null;
            }
        }
        if (cOUIPopupMenuRootView.f3830f && (roundFrameLayout = cOUIPopupMenuRootView.x) != null) {
            COUIPopupMenuRootView.a(roundFrameLayout, true);
            cOUIPopupMenuRootView.f3830f = false;
        }
        COUIPopupMenuRootView.b(cOUIPopupMenuRootView.x, true);
        cOUIPopupMenuRootView.f3839u = null;
        cOUIPopupMenuRootView.g();
        Runnable runnable = cOUIPopupMenuRootView.f3828b;
        if (runnable != null) {
            cOUIPopupMenuRootView.f3828b = null;
            runnable.run();
        }
    }

    public void q() {
        r2.d dVar;
        r2.c cVar;
        COUIPopupMenuRootView cOUIPopupMenuRootView = (COUIPopupMenuRootView) this.d;
        cOUIPopupMenuRootView.f3827a = false;
        cOUIPopupMenuRootView.d = false;
        cOUIPopupMenuRootView.f3829e = false;
        RoundFrameLayout roundFrameLayout = cOUIPopupMenuRootView.f3842y;
        if (roundFrameLayout != null) {
            roundFrameLayout.setAllowDispatchEvent(true);
        }
        o oVar = cOUIPopupMenuRootView.G;
        if (oVar != null) {
            m mVar = (m) ((sc.c) oVar).f13066a;
            m.c(mVar, true);
            if (mVar.x) {
                COUITouchRecyclerView cOUITouchRecyclerView = mVar.f4057r;
                if (cOUITouchRecyclerView != null) {
                    cOUITouchRecyclerView.setFocusable(false);
                    for (int i9 = 0; i9 < cOUITouchRecyclerView.getChildCount(); i9++) {
                        cOUITouchRecyclerView.getChildAt(i9).setFocusable(false);
                    }
                }
            } else {
                ListView listView = mVar.f4054o;
                if (listView != null) {
                    listView.setFocusable(false);
                    for (int i10 = 0; i10 < listView.getChildCount(); i10++) {
                        listView.getChildAt(i10).setFocusable(false);
                    }
                }
            }
        }
        RoundFrameLayout roundFrameLayout2 = cOUIPopupMenuRootView.x;
        if (roundFrameLayout2 != null) {
            if (roundFrameLayout2.f3887t.c && (dVar = roundFrameLayout2.d) != null && (cVar = dVar.c) != null) {
                cVar.a(false);
            }
            cOUIPopupMenuRootView.x.setSpotLightTouchEnabled(false);
            COUIPopupMenuRootView.a(cOUIPopupMenuRootView.x, false);
            COUIPopupMenuRootView.b(cOUIPopupMenuRootView.x, false);
            cOUIPopupMenuRootView.c();
            RoundFrameLayout roundFrameLayout3 = cOUIPopupMenuRootView.x;
            com.coui.appcompat.poplist.n nVar = (com.coui.appcompat.poplist.n) this.f13188b;
            roundFrameLayout3.setOnClickListener(nVar);
            COUIPopupMenuRootView.b(cOUIPopupMenuRootView.f3842y, true);
            cOUIPopupMenuRootView.f3839u = nVar;
        }
    }

    public void r() {
        r2.d dVar;
        r2.c cVar;
        COUIPopupMenuRootView cOUIPopupMenuRootView = (COUIPopupMenuRootView) this.d;
        cOUIPopupMenuRootView.f3827a = true;
        cOUIPopupMenuRootView.d = false;
        cOUIPopupMenuRootView.f3829e = false;
        RoundFrameLayout roundFrameLayout = cOUIPopupMenuRootView.f3842y;
        if (roundFrameLayout != null) {
            roundFrameLayout.setAllowDispatchEvent(false);
        }
        o oVar = cOUIPopupMenuRootView.G;
        if (oVar != null) {
            m mVar = (m) ((sc.c) oVar).f13066a;
            m.c(mVar, false);
            if (mVar.x) {
                COUITouchRecyclerView cOUITouchRecyclerView = mVar.f4057r;
                if (cOUITouchRecyclerView != null) {
                    cOUITouchRecyclerView.setFocusable(false);
                    for (int i9 = 0; i9 < cOUITouchRecyclerView.getChildCount(); i9++) {
                        cOUITouchRecyclerView.getChildAt(i9).setFocusable(true);
                    }
                }
                COUITouchRecyclerView cOUITouchRecyclerView2 = mVar.f4058s;
                if (cOUITouchRecyclerView2 != null) {
                    cOUITouchRecyclerView2.y(true);
                }
            } else {
                ListView listView = mVar.f4054o;
                if (listView != null) {
                    listView.setFocusable(false);
                    for (int i10 = 0; i10 < listView.getChildCount(); i10++) {
                        listView.getChildAt(i10).setFocusable(true);
                    }
                }
            }
        }
        RoundFrameLayout roundFrameLayout2 = cOUIPopupMenuRootView.x;
        if (roundFrameLayout2 != null) {
            roundFrameLayout2.setFocusable(false);
            cOUIPopupMenuRootView.x.setClickable(false);
            cOUIPopupMenuRootView.x.setOnClickListener(null);
            if (!cOUIPopupMenuRootView.f3830f) {
                COUIPopupMenuRootView.a(cOUIPopupMenuRootView.x, true);
            }
            COUIPopupMenuRootView.b(cOUIPopupMenuRootView.f3842y, false);
            cOUIPopupMenuRootView.f3839u = (com.coui.appcompat.poplist.n) this.c;
        }
        RoundFrameLayout roundFrameLayout3 = cOUIPopupMenuRootView.f3842y;
        if (roundFrameLayout3 == null || !roundFrameLayout3.f3887t.c || (dVar = roundFrameLayout3.d) == null || (cVar = dVar.c) == null) {
            return;
        }
        cVar.a(false);
    }

    public void s(String str) {
        if (str == null) {
            throw new NullPointerException("Null backendName");
        }
        this.c = str;
    }

    public boolean t(mc.d dVar) {
        String str;
        String str2;
        d dVar2 = this;
        nc.a aVar = (nc.a) ((com.google.common.reflect.w) dVar2.f13188b).d;
        aVar.getClass();
        try {
            str = "DatabaseHelper";
            try {
                aVar.getWritableDatabase().execSQL("REPLACE INTO download_info (_id,path,manualUrl,autoUrl,pcdnAutoUrl,status,createTime,totalSize,downloadProgress,md5,pieceNum,type,shardsCount,shardsNumber,shardsSize,flowControlShardsSize) VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?);", new Object[]{dVar.f11592g, dVar.f11589b, dVar.c, dVar.d, dVar.f11590e, Integer.valueOf(dVar.f11588a), Long.valueOf(dVar.f11594i), Long.valueOf(dVar.f11597l), Long.valueOf(dVar.f11598m), dVar.f11591f, Integer.valueOf(dVar.f11595j), Integer.valueOf(dVar.f11608w), Integer.valueOf(dVar.x), Integer.valueOf(dVar.f11609y), Long.valueOf(dVar.f11610z), Long.valueOf(dVar.A)});
                ArrayList arrayList = dVar.f11605t;
                if (arrayList == null) {
                    return true;
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    mc.a aVar2 = (mc.a) it.next();
                    nc.a aVar3 = (nc.a) ((com.google.common.reflect.w) dVar2.f13188b).d;
                    aVar3.getClass();
                    try {
                        Iterator it2 = it;
                        aVar3.getWritableDatabase().execSQL("REPLACE INTO download_piece_info (_id,threadId,downloadInfoId,path,startPosition,endPosition,progress,shardsNumber,shardsSize) VALUES(?,?,?,?,?,?,?,?,?);", new Object[]{Integer.valueOf(aVar2.f11563a), Integer.valueOf(aVar2.f11564b), aVar2.c, aVar2.d, Long.valueOf(aVar2.f11565e), Long.valueOf(aVar2.f11566f), Long.valueOf(aVar2.f11570j), Integer.valueOf(aVar2.f11568h), Long.valueOf(aVar2.f11569i)});
                        dVar2 = this;
                        it = it2;
                    } catch (SQLException e3) {
                        s4.a.k(str, "update download piece in sql failed: " + e3.toString());
                        return false;
                    }
                }
                return true;
            } catch (SQLException e10) {
                e = e10;
                str2 = "update download piece in sql failed: ";
                s4.a.k(str, str2 + e.toString());
                return false;
            }
        } catch (SQLException e11) {
            e = e11;
            str = "DatabaseHelper";
            str2 = "update download piece in sql failed: ";
        }
    }

    public String toString() {
        switch (this.f13187a) {
            case 5:
                return "pos =" + Arrays.toString((double[]) this.c) + " period=" + Arrays.toString((float[]) this.f13188b);
            default:
                return super.toString();
        }
    }

    public d(List list) {
        this.f13187a = 4;
        this.d = list;
        this.f13188b = new ArrayList(list.size());
        this.c = new ArrayList(list.size());
        for (int i9 = 0; i9 < list.size(); i9++) {
            ((ArrayList) this.f13188b).add(new d8.n((List) ((h8.f) list.get(i9)).f9531b.f2749b));
            ((ArrayList) this.c).add(((h8.f) list.get(i9)).c.c());
        }
    }

    public d(com.google.common.reflect.w wVar) {
        this.f13187a = 6;
        this.d = new mc.c();
        this.f13188b = wVar;
        this.c = new com.google.android.gms.internal.common.f(Looper.getMainLooper(), 1, false);
    }

    public d() {
        this.f13187a = 9;
        this.f13188b = new ConcurrentHashMap();
        this.c = new ConcurrentHashMap();
        this.d = new AtomicBoolean(false);
    }

    public d(Context context) {
        this.f13187a = 0;
        Context applicationContext = context.getApplicationContext();
        context = applicationContext != null ? applicationContext : context;
        this.f13188b = context;
        String str = context.getPackageName() + ".drs.standalone.track";
        this.c = str;
        this.d = new Uri.Builder().scheme("content").authority(str).appendPath("track").build();
    }

    public d(Uri uri) {
        this.f13187a = 8;
        this.f13188b = new Object();
        this.d = uri;
        this.c = new ConcurrentHashMap();
    }

    public d(COUIPopupMenuRootView cOUIPopupMenuRootView) {
        this.f13187a = 2;
        this.d = cOUIPopupMenuRootView;
        final int i9 = 0;
        this.f13188b = new View.OnClickListener(this) { // from class: com.coui.appcompat.poplist.n

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ ta.d f4089b;

            {
                this.f4089b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i9) {
                    case 0:
                        COUIPopupMenuRootView cOUIPopupMenuRootView2 = (COUIPopupMenuRootView) this.f4089b.d;
                        cOUIPopupMenuRootView2.d(true);
                        cOUIPopupMenuRootView2.x.setOnClickListener(null);
                        break;
                    default:
                        ((COUIPopupMenuRootView) this.f4089b.d).D.t();
                        break;
                }
            }
        };
        final int i10 = 1;
        this.c = new View.OnClickListener(this) { // from class: com.coui.appcompat.poplist.n

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ ta.d f4089b;

            {
                this.f4089b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i10) {
                    case 0:
                        COUIPopupMenuRootView cOUIPopupMenuRootView2 = (COUIPopupMenuRootView) this.f4089b.d;
                        cOUIPopupMenuRootView2.d(true);
                        cOUIPopupMenuRootView2.x.setOnClickListener(null);
                        break;
                    default:
                        ((COUIPopupMenuRootView) this.f4089b.d).D.t();
                        break;
                }
            }
        };
    }

    public d(h9.a aVar, com.oppo.obus.common.report.core.entity.v32.Message message, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4) {
        this.f13187a = 3;
        this.f13188b = aVar;
        this.c = message;
        this.d = arrayList4;
    }

    public d(a0.d dVar) {
        this.f13187a = 1;
        this.f13187a = 1;
        this.f13188b = dVar;
        this.c = Choreographer.getInstance();
        this.d = new androidx.dynamicanimation.animation.a(this, 0);
    }
}
