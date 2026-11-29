package wc;

import aa.e;
import android.os.Bundle;
import android.os.Message;
import android.os.Process;
import com.allawn.cryptography.entity.ExceptionCode;
import com.allawn.cryptography.util.cbor.CborTagType;
import com.oplus.ota.opex.g;
import com.oplus.otaui.activity.OpexUpdateActivity;
import ic.f;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13545a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f13546b;
    public final OpexUpdateActivity c;

    public /* synthetic */ a(OpexUpdateActivity opexUpdateActivity, e eVar, int i9) {
        this.f13545a = i9;
        this.c = opexUpdateActivity;
        this.f13546b = eVar;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:102:0x020a A[ADDED_TO_REGION] */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        int iE;
        switch (this.f13545a) {
            case 0:
                OpexUpdateActivity opexUpdateActivity = this.c;
                try {
                    Bundle bundleA = g.a(opexUpdateActivity, "downloadOpex");
                    e eVar = this.f13546b;
                    if (bundleA == null || bundleA.getInt("taskStatus") == 0) {
                        for (int i9 = 0; i9 < 3; i9++) {
                            Thread.sleep(1000L);
                            Bundle bundleA2 = g.a(opexUpdateActivity, "getOpexUpdateInfo");
                            if (bundleA2 != null) {
                                if (bundleA2.getInt("opexStatus") > 0) {
                                    Message messageObtainMessage = eVar.obtainMessage(ExceptionCode.ACCESS_ID_INCONSISTENT_ERROR);
                                    messageObtainMessage.setData(bundleA2);
                                    eVar.sendMessage(messageObtainMessage);
                                    break;
                                } else if (i9 == 2) {
                                    Message messageObtainMessage2 = eVar.obtainMessage(ExceptionCode.ACCESS_ID_INCONSISTENT_ERROR);
                                    messageObtainMessage2.setData(bundleA2);
                                    eVar.sendMessage(messageObtainMessage2);
                                }
                            }
                        }
                    } else {
                        Message messageObtainMessage3 = eVar.obtainMessage(20000);
                        messageObtainMessage3.setData(bundleA);
                        eVar.sendMessage(messageObtainMessage3);
                    }
                } catch (Exception e3) {
                    l.d("DownloadOpexTask", "download opex failed:" + e3.toString() + " msg:" + e3.getMessage());
                    return;
                }
                break;
            case 1:
                try {
                    Bundle bundleA3 = g.a(this.c, "installOpex");
                    if (bundleA3 == null || bundleA3.getInt("taskStatus") == 0) {
                        for (int i10 = 0; i10 < 10; i10++) {
                            Thread.sleep(2000L);
                            Bundle bundleA4 = g.a(this.c, "getOpexUpdateInfo");
                            if (bundleA4 != null) {
                                int i11 = bundleA4.getInt("opexStatus");
                                if (i11 <= f.f9938f.e(CborTagType.MAX_VALUE, "opex_update_state") && i11 != -1) {
                                    if (i10 == 9) {
                                        Message messageObtainMessage4 = this.f13546b.obtainMessage(ExceptionCode.ACCESS_ID_INCONSISTENT_ERROR);
                                        messageObtainMessage4.setData(bundleA4);
                                        this.f13546b.sendMessage(messageObtainMessage4);
                                    }
                                }
                                Message messageObtainMessage5 = this.f13546b.obtainMessage(ExceptionCode.ACCESS_ID_INCONSISTENT_ERROR);
                                messageObtainMessage5.setData(bundleA4);
                                this.f13546b.sendMessage(messageObtainMessage5);
                                break;
                            }
                        }
                    } else {
                        Message messageObtainMessage6 = this.f13546b.obtainMessage(20000);
                        messageObtainMessage6.setData(bundleA3);
                        this.f13546b.sendMessage(messageObtainMessage6);
                    }
                } catch (Exception e10) {
                    l.d("InstallOpexTask", "install opex failed:" + e10.toString() + " msg:" + e10.getMessage());
                    return;
                }
                break;
            case 2:
                Process.setThreadPriority(10);
                do {
                    Bundle bundleA5 = g.a(this.c, "getOpexUpdateInfo");
                    if (bundleA5 != null) {
                        int i12 = bundleA5.getInt("opexStatus");
                        dc.a.m(i12, "opexStatus:", "ListenOpexStatueTask");
                        if (i12 == -1) {
                            iE = f.f9938f.e(CborTagType.MAX_VALUE, "opex_update_state");
                            if (iE != Integer.MAX_VALUE && i12 != iE) {
                                Message messageObtainMessage7 = this.f13546b.obtainMessage(ExceptionCode.ACCESS_ID_INCONSISTENT_ERROR);
                                messageObtainMessage7.setData(bundleA5);
                                this.f13546b.sendMessage(messageObtainMessage7);
                            }
                        } else if (i12 == 1 || i12 == 2 || i12 == 3) {
                            Message messageObtainMessage8 = this.f13546b.obtainMessage(ExceptionCode.ACCESS_ID_INCONSISTENT_ERROR);
                            messageObtainMessage8.setData(bundleA5);
                            this.f13546b.sendMessage(messageObtainMessage8);
                        } else if (i12 == 4 || i12 == 5 || i12 == 11 || i12 == 12) {
                            iE = f.f9938f.e(CborTagType.MAX_VALUE, "opex_update_state");
                            if (iE != Integer.MAX_VALUE) {
                                Message messageObtainMessage9 = this.f13546b.obtainMessage(ExceptionCode.ACCESS_ID_INCONSISTENT_ERROR);
                                messageObtainMessage9.setData(bundleA5);
                                this.f13546b.sendMessage(messageObtainMessage9);
                            }
                        } else {
                            switch (i12) {
                                case 20:
                                case 21:
                                case 22:
                                    iE = f.f9938f.e(CborTagType.MAX_VALUE, "opex_update_state");
                                    if (iE != Integer.MAX_VALUE) {
                                        Message messageObtainMessage10 = this.f13546b.obtainMessage(ExceptionCode.ACCESS_ID_INCONSISTENT_ERROR);
                                        messageObtainMessage10.setData(bundleA5);
                                        this.f13546b.sendMessage(messageObtainMessage10);
                                    }
                            }
                        }
                    }
                    try {
                        Thread.sleep(1000L);
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                    break;
                } while (!f.f9938f.c("need_shut_down", false));
                f.f9938f.p("need_shut_down", false);
                l.c("ListenOpexStatueTask", "need to shut down...");
                break;
            case 3:
                OpexUpdateActivity opexUpdateActivity2 = this.c;
                try {
                    Bundle bundleA6 = g.a(opexUpdateActivity2, "pauseDownloadOpex");
                    e eVar2 = this.f13546b;
                    if (bundleA6 == null || bundleA6.getInt("taskStatus") == 0) {
                        for (int i13 = 0; i13 < 3; i13++) {
                            Thread.sleep(500L);
                            Bundle bundleA7 = g.a(opexUpdateActivity2, "getOpexUpdateInfo");
                            if (bundleA7 != null) {
                                if (bundleA7.getInt("opexStatus") > 1) {
                                    Message messageObtainMessage11 = eVar2.obtainMessage(ExceptionCode.ACCESS_ID_INCONSISTENT_ERROR);
                                    messageObtainMessage11.setData(bundleA7);
                                    eVar2.sendMessage(messageObtainMessage11);
                                    break;
                                } else if (i13 == 2) {
                                    Message messageObtainMessage12 = eVar2.obtainMessage(ExceptionCode.ACCESS_ID_INCONSISTENT_ERROR);
                                    messageObtainMessage12.setData(bundleA7);
                                    eVar2.sendMessage(messageObtainMessage12);
                                }
                            }
                        }
                    } else {
                        Message messageObtainMessage13 = eVar2.obtainMessage(20000);
                        messageObtainMessage13.setData(bundleA6);
                        eVar2.sendMessage(messageObtainMessage13);
                    }
                } catch (Exception e12) {
                    l.d("PauseDownloadOpexTask", "pause download opex failed:" + e12.toString() + " msg:" + e12.getMessage());
                    return;
                }
                break;
            case 4:
                OpexUpdateActivity opexUpdateActivity3 = this.c;
                try {
                    Bundle bundleA8 = g.a(opexUpdateActivity3, "queryOpexUpdate");
                    e eVar3 = this.f13546b;
                    if (bundleA8 == null) {
                        Bundle bundle = new Bundle();
                        bundle.putInt("opexStatus", -1);
                        bundle.putString("opexExtraData", "{}");
                        Message messageObtainMessage14 = eVar3.obtainMessage(ExceptionCode.ACCESS_ID_INCONSISTENT_ERROR);
                        messageObtainMessage14.setData(bundle);
                        eVar3.sendMessage(messageObtainMessage14);
                    } else if (bundleA8.getInt("taskStatus") != 0) {
                        Message messageObtainMessage15 = eVar3.obtainMessage(20000);
                        messageObtainMessage15.setData(bundleA8);
                        eVar3.sendMessage(messageObtainMessage15);
                    } else {
                        for (int i14 = 0; i14 < 3; i14++) {
                            Thread.sleep(2000L);
                            Bundle bundleA9 = g.a(opexUpdateActivity3, "getOpexUpdateInfo");
                            if (bundleA9 != null) {
                                try {
                                    if (bundleA9.getInt("opexStatus") > -1) {
                                        Message messageObtainMessage16 = eVar3.obtainMessage(ExceptionCode.ACCESS_ID_INCONSISTENT_ERROR);
                                        messageObtainMessage16.setData(bundleA9);
                                        eVar3.sendMessage(messageObtainMessage16);
                                    }
                                } catch (Exception e13) {
                                    l.d("QueryOpexUpdateTask", "get opex update info exception:" + e13.getMessage());
                                }
                                if (i14 == 2) {
                                    Message messageObtainMessage17 = eVar3.obtainMessage(ExceptionCode.ACCESS_ID_INCONSISTENT_ERROR);
                                    messageObtainMessage17.setData(bundleA9);
                                    eVar3.sendMessage(messageObtainMessage17);
                                }
                                break;
                            }
                        }
                    }
                } catch (Exception e14) {
                    l.d("QueryOpexUpdateTask", "query opex failed:" + e14.toString() + " msg:" + e14.getMessage());
                    return;
                }
                break;
            default:
                OpexUpdateActivity opexUpdateActivity4 = this.c;
                try {
                    Bundle bundleA10 = g.a(opexUpdateActivity4, "resumeDownloadOpex");
                    e eVar4 = this.f13546b;
                    if (bundleA10 == null || bundleA10.getInt("taskStatus") == 0) {
                        for (int i15 = 0; i15 < 3; i15++) {
                            Thread.sleep(500L);
                            Bundle bundleA11 = g.a(opexUpdateActivity4, "getOpexUpdateInfo");
                            if (bundleA11 != null) {
                                if (bundleA11.getInt("opexStatus") > 0) {
                                    Message messageObtainMessage18 = eVar4.obtainMessage(ExceptionCode.ACCESS_ID_INCONSISTENT_ERROR);
                                    messageObtainMessage18.setData(bundleA11);
                                    eVar4.sendMessage(messageObtainMessage18);
                                    break;
                                } else if (i15 == 2) {
                                    Message messageObtainMessage19 = eVar4.obtainMessage(ExceptionCode.ACCESS_ID_INCONSISTENT_ERROR);
                                    messageObtainMessage19.setData(bundleA11);
                                    eVar4.sendMessage(messageObtainMessage19);
                                }
                            }
                        }
                    } else {
                        Message messageObtainMessage20 = eVar4.obtainMessage(20000);
                        messageObtainMessage20.setData(bundleA10);
                        eVar4.sendMessage(messageObtainMessage20);
                    }
                } catch (Exception e15) {
                    l.d("ResumeDownloadTask", "resume download opex failed:" + e15.toString() + " msg:" + e15.getMessage());
                }
                break;
        }
    }
}
