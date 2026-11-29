package jc;

import android.content.Context;
import android.net.ConnectivityManager;
import android.os.Bundle;
import android.os.HandlerThread;
import android.os.Message;
import android.os.Process;
import android.util.ArraySet;
import com.oplus.drs.statistics.DataTypeConstants;
import com.oplus.ota.db.PackageListInfo;
import com.oplus.ota.download.DownloadResult;
import hd.x;
import hd.y;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public final class g implements c {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static HandlerThread f10436p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile DownloadResult f10437a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f10438b;
    public d c;
    public PackageListInfo d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10439e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.oplus.ota.enterprise.a f10440f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.oplus.drs.rom.sdk.comm.util.a f10441g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public aa.e f10442h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public i f10443i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public byte[] f10444j;

    public static void a(g gVar, DownloadResult downloadResult) {
        synchronized (gVar.f10444j) {
            try {
                if (downloadResult != DownloadResult.NONE) {
                    gVar.f10437a = downloadResult;
                }
                gVar.f10444j.notifyAll();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(String str, long j2, long j3, String[] strArr) {
        l.c("StreamingDownloadTask", "receive applyPayload request");
        aa.e eVar = this.f10442h;
        Message messageObtainMessage = eVar.obtainMessage(DataTypeConstants.USER_ACTION);
        Bundle bundle = new Bundle();
        bundle.putString("url", str);
        bundle.putLong("offset", j2);
        bundle.putLong("size", j3);
        bundle.putStringArray("headers", strArr);
        messageObtainMessage.setData(bundle);
        eVar.sendMessage(messageObtainMessage);
    }

    public final void c(int i9) {
        dc.a.m(i9, "receive pause request pauseType : ", "StreamingDownloadTask");
        aa.e eVar = this.f10442h;
        Message messageObtainMessage = eVar.obtainMessage(1002);
        Bundle bundle = new Bundle();
        bundle.putInt("dueToJob", i9);
        messageObtainMessage.setData(bundle);
        eVar.sendMessage(messageObtainMessage);
    }

    @Override // jc.c
    public final void cancel() {
        l.c("StreamingDownloadTask", "receive cancel request");
        this.f10442h.sendEmptyMessage(DataTypeConstants.PAGE_VISIT);
    }

    @Override // jc.c
    public final PackageListInfo d() {
        return this.d;
    }

    public final void e() {
        ConnectivityManager connectivityManager = (ConnectivityManager) this.f10438b.getSystemService("connectivity");
        if (connectivityManager == null) {
            l.c("StreamingDownloadTask", "connectivityManager is null!");
            return;
        }
        com.oplus.drs.rom.sdk.comm.util.a aVar = this.f10441g;
        if (aVar != null) {
            connectivityManager.registerDefaultNetworkCallback(aVar);
        }
    }

    public final void f() {
        ConnectivityManager connectivityManager = (ConnectivityManager) this.f10438b.getSystemService("connectivity");
        if (connectivityManager == null) {
            l.c("StreamingDownloadTask", "connectivityManager is null!");
            return;
        }
        com.oplus.drs.rom.sdk.comm.util.a aVar = this.f10441g;
        if (aVar != null) {
            connectivityManager.unregisterNetworkCallback(aVar);
        }
    }

    @Override // jc.c
    public final void h() {
        l.c("StreamingDownloadTask", "receive clean request");
        this.f10442h.sendEmptyMessage(DataTypeConstants.EXCEPTION);
    }

    @Override // jc.c
    public final void p(boolean z10) {
        c(z10 ? 1 : 0);
    }

    @Override // java.lang.Runnable
    public final void run() {
        DownloadResult downloadResult;
        long j2;
        int i9;
        ArrayList arrayListC;
        int iB;
        try {
            try {
                e();
                this.f10439e = 0;
                while (this.f10439e < this.d.f7943a.size()) {
                    int i10 = this.f10439e;
                    if (i10 > 0) {
                        this.d.f7949i.set(i10 - 1, 2);
                    }
                    if (this.f10443i.b(true) != DownloadResult.SUCCESS || (arrayListC = i.c()) == null || (iB = y.b(this.f10438b, Arrays.asList(new x("streaming_update", arrayListC)), 20, false)) == 0) {
                        this.d.f7951p.set(this.f10439e, "AB Streaming Download");
                        int i11 = 7;
                        while (true) {
                            int iK0 = n8.g.K0(this.f10438b);
                            if (iK0 != 0) {
                                i11--;
                                if (i11 != 0) {
                                    l.c("StreamingDownloadTask", "try other times!");
                                } else if (iK0 == 1) {
                                    this.d.K = DownloadResult.PAUSED_WAIT_WIFI.getCode();
                                    this.c.g(this.d);
                                } else {
                                    this.d.K = DownloadResult.PAUSED_WAIT_NETWORK.getCode();
                                    this.c.g(this.d);
                                }
                            }
                        }
                        ec.h hVarJ = ec.g.j(this.d, "payload.bin");
                        if (hVarJ == null) {
                            this.d.K = DownloadResult.FAILED.getCode();
                            this.c.g(this.d);
                        } else {
                            ArraySet arraySet = new ArraySet((Collection) hVarJ.f8750e);
                            String str = hVarJ.f8748a;
                            if (ic.f.f9938f.e(-1, "speed_mode") == 0) {
                                Process.setThreadPriority(10);
                                l.i("StreamingDownloadTask", "set normal download speed url");
                            } else {
                                str = hVarJ.f8749b;
                                Process.setThreadPriority(10);
                                l.i("StreamingDownloadTask", "set fast download speed active_url");
                            }
                            l.c("StreamingDownloadTask", "downloadedSize: " + ((Long) this.d.f7950j.get(this.f10439e)).longValue() + ", offset: " + hVarJ.c + ", size: " + hVarJ.d + ", headersList: " + arraySet);
                            b(str, hVarJ.c, hVarJ.d, (String[]) arraySet.toArray(new String[arraySet.size()]));
                            synchronized (this.f10444j) {
                                while (true) {
                                    try {
                                        DownloadResult downloadResult2 = this.f10437a;
                                        downloadResult = DownloadResult.NONE;
                                        if (downloadResult2 != downloadResult) {
                                            break;
                                        }
                                        long j3 = 5000;
                                        if (i11 > 0) {
                                            int iG0 = n8.g.g0(this.f10438b);
                                            int iK1 = n8.g.K0(this.f10438b);
                                            if (iK1 != 0) {
                                                i11--;
                                                if (i11 == 0) {
                                                    l.c("StreamingDownloadTask", "NetType Error, now pause!");
                                                    if (iK1 == 1) {
                                                        c(2);
                                                    } else {
                                                        c(3);
                                                    }
                                                } else if (iG0 == 0) {
                                                    l.c("StreamingDownloadTask", "maybe network switch, wait 500");
                                                    j3 = 500;
                                                } else {
                                                    l.c("StreamingDownloadTask", "try other times");
                                                }
                                                j2 = j3;
                                                i9 = i11;
                                            } else {
                                                j2 = 5000;
                                                i9 = 7;
                                            }
                                        } else {
                                            j2 = j3;
                                            i9 = i11;
                                        }
                                        try {
                                            this.f10444j.wait(j2);
                                        } catch (InterruptedException e3) {
                                            l.i("StreamingDownloadTask", "wait download result InterruptedException" + e3.getMessage());
                                        }
                                        i11 = i9;
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                            }
                            l.c("StreamingDownloadTask", "downloadResult: " + this.f10437a);
                            if (this.f10437a == downloadResult || this.f10437a == DownloadResult.SUCCESS) {
                                this.c.f(this.d);
                                this.f10439e++;
                            } else {
                                this.d.K = this.f10437a.getCode();
                                this.c.g(this.d);
                            }
                        }
                    } else {
                        l.i("StreamingDownloadTask", "verifyVABPackage faied verifyResult: " + iB);
                        ic.f.f9938f.r(iB, "streaming_download_fail_extra_reason");
                        this.d.K = DownloadResult.FAILED_VERIFY_PACKAGE.getCode();
                        this.c.g(this.d);
                    }
                    ec.f.i().p(this.f10440f);
                    f();
                    return;
                }
                this.d.K = DownloadResult.SUCCESS.getCode();
                this.c.g(this.d);
                ec.f.i().p(this.f10440f);
                f();
            } catch (Throwable th2) {
                ec.f.i().p(this.f10440f);
                f();
                throw th2;
            }
        } catch (Exception e10) {
            throw e10;
        }
    }
}
