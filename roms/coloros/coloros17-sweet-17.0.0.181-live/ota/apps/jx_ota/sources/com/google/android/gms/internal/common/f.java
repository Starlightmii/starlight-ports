package com.google.android.gms.internal.common;

import android.content.ComponentName;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.oplus.ota.db.PackageListInfo;
import com.oplus.ota.download.DownloadResult;
import com.oplus.ota.downloader.DownloadException;
import com.oplus.ota.downloader.DownloadPauseException;
import com.oplus.ota.shelf.g;
import ic.h;
import java.util.Arrays;
import n8.l;

/* JADX INFO: loaded from: classes.dex */
public class f extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5239a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(Looper looper, int i9, boolean z10) {
        super(looper);
        this.f5239a = i9;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        switch (this.f5239a) {
            case 1:
                mc.c cVar = (mc.c) message.obj;
                if (cVar == null) {
                    s4.a.h("DownloadResponse", "downloadInfo is null return");
                } else {
                    jc.e eVar = cVar.f11585j;
                    if (eVar == null) {
                        s4.a.h("DownloadResponse", "downloadListener is null, not callback return");
                    } else {
                        int i9 = message.what;
                        int i10 = 0;
                        if (i9 == 10) {
                            String str = cVar.f11580e;
                            if (str == null) {
                                str = "0";
                            }
                            String str2 = cVar.d;
                            long j2 = cVar.f11579b;
                            long j3 = cVar.c;
                            StringBuilder sbK = dc.a.k("downloading: downloadSize: ", j2, " totalSize: ");
                            sbK.append(j3);
                            sbK.append(" speed: ");
                            sbK.append(str);
                            l.c("OtaDownloadTask", sbK.toString());
                            if (eVar.f10432g || eVar.c.J == 4) {
                                l.c("OtaDownloadTask", "pause requested or paused, suppress progress callback");
                            } else {
                                while (i10 < eVar.c.f7943a.size()) {
                                    if (((String) eVar.c.f7952r.get(i10)).equals(str2)) {
                                        eVar.c.f7950j.set(i10, Long.valueOf(j2));
                                        eVar.f10429b.f(eVar.c);
                                    } else {
                                        i10++;
                                    }
                                }
                            }
                        } else if (i9 == 15) {
                            DownloadPauseException downloadPauseException = cVar.f11587l;
                            l.c("OtaDownloadTask", "onPaused: " + downloadPauseException);
                            eVar.f10432g = false;
                            if (eVar.c.K != DownloadResult.PAUSED_AUTO_JOB.getCode() && eVar.c.K != DownloadResult.PAUSED_MANUAL.getCode() && eVar.c.K != DownloadResult.CANCELED.getCode() && eVar.c.K != DownloadResult.FLOW_CONTROL_SINGLE_PIECE_DOWNLOAD_FINISH.getCode()) {
                                if (downloadPauseException != null) {
                                    eVar.c.K = ((DownloadResult) Arrays.stream(DownloadResult.values()).filter(new jc.a(downloadPauseException, 1)).findFirst().get()).getCode();
                                } else {
                                    eVar.c.K = DownloadResult.PAUSED_OTHER.getCode();
                                }
                            }
                            eVar.f10429b.g(eVar.c);
                            s4.a.h("DownloadResponse", "status: " + i9 + " onDownloadPaused: " + cVar.f11587l);
                        } else if (i9 == 20) {
                            DownloadException downloadException = cVar.f11586k;
                            String str3 = cVar.f11581f;
                            String str4 = cVar.f11582g;
                            eVar.f10432g = false;
                            if (downloadException != null) {
                                l.d("OtaDownloadTask", "onDownloadFailed: " + downloadException.toString() + "   " + downloadException.getCode());
                                downloadException.printStackTrace();
                                eVar.c.K = ((DownloadResult) Arrays.stream(DownloadResult.values()).filter(new jc.a(downloadException, 2)).findFirst().get()).getCode();
                                eVar.c.L = downloadException.getGKACode();
                            } else {
                                eVar.c.K = DownloadResult.FAILED.getCode();
                            }
                            while (i10 < eVar.c.f7943a.size()) {
                                if (((Integer) eVar.c.f7949i.get(i10)).intValue() != 2) {
                                    eVar.c.f7956v.set(i10, str3);
                                    if (eVar.c.K == DownloadResult.FAILED_MD5_MISMATCH_ERROR.getCode()) {
                                        eVar.c.f7946f.set(i10, str4);
                                    }
                                    eVar.f10429b.g(eVar.c);
                                    s4.a.h("DownloadResponse", "status: " + i9 + " onDownloadFailed: " + cVar.f11586k);
                                } else {
                                    i10++;
                                }
                                break;
                            }
                            eVar.f10429b.g(eVar.c);
                            s4.a.h("DownloadResponse", "status: " + i9 + " onDownloadFailed: " + cVar.f11586k);
                        } else if (i9 == 25) {
                            dc.a.p("onDownloadSuccess:", cVar.d, "OtaDownloadTask");
                            eVar.f10432g = false;
                            for (int i11 = 0; i11 < eVar.c.f7943a.size(); i11++) {
                                try {
                                    if (((Integer) eVar.c.f7949i.get(i11)).intValue() != 2) {
                                        PackageListInfo packageListInfo = eVar.c;
                                        packageListInfo.f7950j.set(i11, (Long) packageListInfo.d.get(i11));
                                        eVar.f10429b.f(eVar.c);
                                        eVar.c.f7949i.set(i11, 2);
                                        if (g.q()) {
                                            ec.g.e(eVar.f10431f);
                                        }
                                        ic.f.f9938f.r(new h(eVar.f10428a, 0).e(3, "key_download_threads_number"), "download_threads_number");
                                        eVar.a();
                                        StringBuilder sbR = androidx.view.e.r(i9, "status: ", " onDownloadSuccess: ");
                                        sbR.append(cVar.d);
                                        s4.a.h("DownloadResponse", sbR.toString());
                                    }
                                } catch (Exception e3) {
                                    e3.printStackTrace();
                                }
                                break;
                            }
                            ic.f.f9938f.r(new h(eVar.f10428a, 0).e(3, "key_download_threads_number"), "download_threads_number");
                            eVar.a();
                            StringBuilder sbR2 = androidx.view.e.r(i9, "status: ", " onDownloadSuccess: ");
                            sbR2.append(cVar.d);
                            s4.a.h("DownloadResponse", sbR2.toString());
                        } else if (i9 != 26) {
                            s4.a.h("DownloadResponse", "status: " + i9);
                        } else {
                            int i12 = cVar.f11583h;
                            long j4 = cVar.f11584i;
                            l.c("OtaDownloadTask", "flowcontrol onShardsDownloadSuccess and the number " + i12 + " is download finish");
                            ic.f.f9938f.r(0, "flow_query_refuse_download_count");
                            ic.f.f9938f.r(0, "flow_query_retry_count");
                            ic.f.f9938f.r(i12, "flow_control_shards_number");
                            ic.f.f9938f.s("flow_control_current_download_shards_size", j4);
                            if (a8.e.G()) {
                                l.c("OtaDownloadTask", "flowcontrol current is not ota package or is domestic or is manual download or IS_BAND_WIDTH_CONTROL is false so prepareNext");
                                eVar.a();
                            } else {
                                l.c("OtaDownloadTask", "flowcontrol current shards download finish, need flow check");
                                ic.f.f9938f.p("flow_control_need_delay_start", false);
                                Intent intent = new Intent("oplus.intent.action.FLOW_CONTROL_CHECK");
                                intent.setComponent(new ComponentName("com.oplus.ota", "com.oplus.ota.service.OTAService"));
                                eVar.f10428a.startService(intent);
                            }
                            StringBuilder sbR3 = androidx.view.e.r(i9, "status: ", " onShardsDownloadSuccess: ");
                            sbR3.append(cVar.d);
                            s4.a.h("DownloadResponse", sbR3.toString());
                        }
                    }
                }
                break;
            default:
                super.handleMessage(message);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(Looper looper, Handler.Callback callback, int i9) {
        super(looper, callback);
        this.f5239a = i9;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Looper looper, int i9) {
        super(looper);
        this.f5239a = i9;
        switch (i9) {
            case 2:
                super(looper);
                Looper.getMainLooper();
                break;
            default:
                Looper.getMainLooper();
                break;
        }
    }
}
