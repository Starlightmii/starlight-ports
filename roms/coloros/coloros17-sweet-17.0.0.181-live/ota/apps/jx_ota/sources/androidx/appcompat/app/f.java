package androidx.appcompat.app;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.widget.TextView;
import android.widget.Toast;
import com.heytap.mcssdk.mode.CommandMessage;
import com.heytap.msp.okipc.Constants;
import com.heytap.nearx.tangramconfig.stat.Const;
import com.oplus.drs.statistics.DataTypeConstants;
import com.oplus.ota.OTAApplication;
import com.oplus.ota.R;
import com.oplus.otaui.activity.AppointmentActivity;
import com.oplus.otaui.activity.ContributorsListActivity;
import com.oplus.otaui.activity.EntryActivity;
import com.oplus.otaui.activity.fragment.FragmentBusy;
import com.oplus.otaui.enterprise.ui.EnterpriseDownloadActivity;
import com.oplus.otaui.enterprise.ui.EnterpriseEntryActivity;
import com.oplus.otaui.enterprise.ui.PackageInfoActivity;
import com.oplus.otaui.enterprise.ui.VerificationCodeInput;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class f extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public WeakReference f424b;

    public /* synthetic */ f(int i9) {
        this.f423a = i9;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i9;
        String str = "";
        int i10 = 0;
        int i11 = -1;
        int i12 = 1;
        switch (this.f423a) {
            case 0:
                int i13 = message.what;
                if (i13 == -3 || i13 == -2 || i13 == -1) {
                    ((DialogInterface.OnClickListener) message.obj).onClick((DialogInterface) this.f424b.get(), message.what);
                    break;
                } else if (i13 == 1) {
                    ((DialogInterface) message.obj).dismiss();
                    break;
                }
                break;
            case 1:
                AppointmentActivity appointmentActivity = (AppointmentActivity) this.f424b.get();
                if (appointmentActivity == null) {
                    n8.l.c("AppointmentActivity", "weak get is null!");
                    break;
                } else {
                    switch (message.what) {
                        case 100:
                            String string = message.getData().getString("recruitInfo");
                            int i14 = AppointmentActivity.m0;
                            if (TextUtils.isEmpty(string)) {
                                JSONObject jSONObject = new JSONObject();
                                try {
                                    jSONObject.put(CommandMessage.CODE, -1);
                                    jSONObject.put(Constants.BODY, "[]");
                                } catch (JSONException e3) {
                                    n8.l.c("AppointmentActivity", "updateRecruitInfo JSONException : " + e3.getMessage());
                                }
                                string = jSONObject.toString();
                            }
                            appointmentActivity.S.post(new p000if.c(i12, appointmentActivity, string));
                            break;
                        case 101:
                            String string2 = message.getData().getString("accountInfo");
                            int i15 = message.getData().getInt("responseCode");
                            if (string2 != null && !string2.isEmpty()) {
                                str = string2;
                                i11 = 1;
                            }
                            int i16 = AppointmentActivity.m0;
                            appointmentActivity.x0(i11, i15, str);
                            break;
                        case 102:
                            int i17 = AppointmentActivity.m0;
                            appointmentActivity.u0();
                            break;
                    }
                }
                break;
            case 2:
                ContributorsListActivity contributorsListActivity = (ContributorsListActivity) this.f424b.get();
                if (contributorsListActivity != null && message.what == 1) {
                    int i18 = contributorsListActivity.U;
                    if (i18 < 50) {
                        contributorsListActivity.U = i18 + 10;
                    } else if (i18 >= 90) {
                        if (i18 < 95) {
                            contributorsListActivity.U = i18 + 1;
                            i9 = Constants.STATUS_INTER_ERROR;
                        }
                        contributorsListActivity.L.setProgress(contributorsListActivity.U, true);
                        contributorsListActivity.M.sendEmptyMessageDelayed(1, i9);
                    } else {
                        contributorsListActivity.U = i18 + 5;
                    }
                    i9 = 100;
                    contributorsListActivity.L.setProgress(contributorsListActivity.U, true);
                    contributorsListActivity.M.sendEmptyMessageDelayed(1, i9);
                    break;
                }
                break;
            case 3:
                super.handleMessage(message);
                EntryActivity entryActivity = (EntryActivity) this.f424b.get();
                if (entryActivity == null) {
                    n8.l.c("EntryActivity", "weak get is null!");
                    break;
                } else {
                    int iE = ic.f.f9938f.e(-1, "update_state");
                    dc.a.m(iE, "UiHandler state = ", "EntryActivity");
                    if (iE != 14) {
                        int i19 = message.what;
                        if (i19 != -1) {
                            if (i19 != 7005) {
                                if (i19 != 2 && i19 != 3) {
                                    switch (i19) {
                                        case 1000:
                                            FragmentBusy fragmentBusy = entryActivity.J;
                                            if (fragmentBusy != null && fragmentBusy.isAdded() && entryActivity.J.isResumed() && !entryActivity.J.f8273t) {
                                                sendEmptyMessageDelayed(DataTypeConstants.USER_ACTION, 10000L);
                                                Toast.makeText(entryActivity, entryActivity.getString(R.string.weak_net_change_net), 0).show();
                                                break;
                                            }
                                            break;
                                        case DataTypeConstants.USER_ACTION /* 1001 */:
                                            AtomicBoolean atomicBoolean = EntryActivity.r0;
                                            entryActivity.D0();
                                            break;
                                        case 1002:
                                            if (iE == 17 || iE == 13) {
                                                n8.l.c("EntryActivity", "Reboot from recovery, user enter OtaUI, show FargmentIdle!");
                                                entryActivity.C0(entryActivity.K);
                                            } else {
                                                entryActivity.C0(entryActivity.J);
                                            }
                                            break;
                                        default:
                                            switch (i19) {
                                                case 7000:
                                                    n8.l.c("EntryActivity", "show broken dialog!");
                                                    qd.f.d().j(123472, entryActivity);
                                                    break;
                                                case 7001:
                                                    n8.l.c("EntryActivity", "show delete dialog!");
                                                    qd.f.d().j(123473, entryActivity);
                                                    break;
                                                case 7002:
                                                    n8.l.c("EntryActivity", "remove verify rotating dialog!");
                                                    qd.f.d().h();
                                                    Bundle data = message.getData();
                                                    if (data == null) {
                                                        n8.l.c("EntryActivity", "bundle is empty!");
                                                        data = new Bundle();
                                                    }
                                                    int i20 = data.getInt("reason", 7002);
                                                    if (7002 == i20) {
                                                        dc.a.m(i20, "UiHandler verify reason: ", "EntryActivity");
                                                    } else {
                                                        sendEmptyMessage(i20);
                                                    }
                                                    break;
                                            }
                                            break;
                                    }
                                } else {
                                    if (!ic.f.f9938f.c("is_local_update", false)) {
                                        entryActivity.N0();
                                    } else {
                                        n8.l.c("EntryActivity", "is local update ,no need to refresh UI after check network");
                                    }
                                    break;
                                }
                            } else {
                                n8.l.c("EntryActivity", "show delete dialog!");
                                qd.f.d().j(123474, entryActivity);
                                break;
                            }
                        } else {
                            if (iE == 17 || iE == 13) {
                                removeMessages(1000);
                                removeMessages(DataTypeConstants.USER_ACTION);
                                n8.l.c("EntryActivity", "Reboot from recovery, user enter OtaUI, show FargmentIdle!");
                                entryActivity.C0(entryActivity.K);
                            } else if (EntryActivity.v0) {
                                n8.l.c("EntryActivity", "not need refresh UI after check network, because forbid check update");
                                EntryActivity.v0 = false;
                            } else if (ic.f.f9938f.c("is_local_update", false)) {
                                n8.l.c("EntryActivity", "is local update ,no need to refresh UI after check network");
                            } else if (!n8.g.o1(entryActivity)) {
                                EntryActivity.y0(entryActivity);
                            } else {
                                n8.l.c("EntryActivity", "do not query update under roaming");
                                removeMessages(1000);
                                removeMessages(DataTypeConstants.USER_ACTION);
                                entryActivity.C0(entryActivity.J);
                            }
                            break;
                        }
                    }
                }
                break;
            case 4:
                Object obj = this.f424b.get();
                if (obj != null) {
                    super.handleMessage(message);
                } else {
                    Log.w("StaticHandler", "ref.get is null.");
                }
                break;
            case 5:
                super.handleMessage(message);
                EnterpriseDownloadActivity enterpriseDownloadActivity = (EnterpriseDownloadActivity) this.f424b.get();
                if (enterpriseDownloadActivity == null) {
                    n8.l.c("EnterpriseDownloadActivity", "weak get is null!");
                    break;
                } else {
                    int iE2 = oc.a.e(enterpriseDownloadActivity);
                    int i21 = message.what;
                    if (i21 != -1) {
                        if (i21 != 0 && i21 != 1 && i21 != 2 && i21 != 3) {
                            if (i21 != 1008) {
                                if (i21 != 1009) {
                                    if (i21 != 1011) {
                                        if (i21 != 1012) {
                                            if (i21 != 1016) {
                                                if (i21 != 10010) {
                                                    if (i21 != 100001) {
                                                        switch (i21) {
                                                            case DataTypeConstants.USER_ACTION /* 1001 */:
                                                                enterpriseDownloadActivity.r0(enterpriseDownloadActivity.K);
                                                                break;
                                                            case 1002:
                                                            case DataTypeConstants.PAGE_VISIT /* 1003 */:
                                                                enterpriseDownloadActivity.r0(enterpriseDownloadActivity.J);
                                                                break;
                                                            case DataTypeConstants.EXCEPTION /* 1004 */:
                                                            case DataTypeConstants.SPECIAL_APP_START /* 1005 */:
                                                                enterpriseDownloadActivity.r0(enterpriseDownloadActivity.K);
                                                                break;
                                                            case DataTypeConstants.COMMON /* 1006 */:
                                                                enterpriseDownloadActivity.r0(enterpriseDownloadActivity.K);
                                                                break;
                                                        }
                                                    } else {
                                                        if (enterpriseDownloadActivity.K == null) {
                                                            enterpriseDownloadActivity.K = new md.b();
                                                        }
                                                        if (enterpriseDownloadActivity.L.s()) {
                                                            enterpriseDownloadActivity.r0(enterpriseDownloadActivity.K);
                                                        }
                                                        break;
                                                    }
                                                } else {
                                                    enterpriseDownloadActivity.r0(enterpriseDownloadActivity.J);
                                                    qd.f.d().h();
                                                    Toast.makeText(enterpriseDownloadActivity, R.string.lower_battery, 0).show();
                                                    break;
                                                }
                                            } else {
                                                enterpriseDownloadActivity.r0(enterpriseDownloadActivity.J);
                                                qd.f.d().h();
                                                nd.b.k().p(2, enterpriseDownloadActivity);
                                                break;
                                            }
                                        } else {
                                            qd.f.d().h();
                                            w1.e eVar = new w1.e(enterpriseDownloadActivity.G, 2131820878);
                                            eVar.B(R.string.install_check_failure_title);
                                            eVar.A(R.string.OK, new ld.a(4, enterpriseDownloadActivity));
                                            eVar.a().show();
                                            break;
                                        }
                                    } else {
                                        qd.f.d().h();
                                        w1.e eVar2 = new w1.e(enterpriseDownloadActivity.G, 2131820878);
                                        eVar2.B(R.string.package_removed_title);
                                        eVar2.A(R.string.OK, new ld.a(5, enterpriseDownloadActivity));
                                        eVar2.E();
                                        break;
                                    }
                                } else {
                                    enterpriseDownloadActivity.r0(enterpriseDownloadActivity.J);
                                    qd.f.d().h();
                                    Toast.makeText(enterpriseDownloadActivity, R.string.open_platform_in_call, 0).show();
                                    break;
                                }
                            } else {
                                qd.f.d().h();
                                w1.e eVar3 = new w1.e(enterpriseDownloadActivity.G, 2131820878);
                                eVar3.B(R.string.package_broken_title);
                                eVar3.A(R.string.OK, new ld.a(3, enterpriseDownloadActivity));
                                eVar3.E();
                                break;
                            }
                        } else {
                            if (!EnterpriseDownloadActivity.T.contains(Integer.valueOf(iE2))) {
                                enterpriseDownloadActivity.r0(enterpriseDownloadActivity.J);
                            } else if (!enterpriseDownloadActivity.M.s()) {
                                Bundle bundle = new Bundle();
                                bundle.putInt("showStringId", EnterpriseDownloadActivity.U[i21]);
                                if (2 == i21) {
                                    bundle.putBoolean("need_login", true);
                                }
                                enterpriseDownloadActivity.M.Y(bundle);
                                enterpriseDownloadActivity.r0(enterpriseDownloadActivity.M);
                            }
                            break;
                        }
                    } else {
                        if (EnterpriseDownloadActivity.T.contains(Integer.valueOf(iE2))) {
                            if (((OTAApplication) enterpriseDownloadActivity.getApplication()).a() == null) {
                                n8.l.c("EnterpriseDownloadActivity", "Enterprise Service in null");
                            } else {
                                try {
                                    n8.l.g("EnterpriseDownloadActivity", "startQueryUpdate from activity");
                                    String strD = ub.a.d(enterpriseDownloadActivity.G, "");
                                    if (enterpriseDownloadActivity.N || strD.length() != 6) {
                                        strD = "000000";
                                    }
                                    ((OTAApplication) enterpriseDownloadActivity.getApplication()).a().registerUpdateObserver(enterpriseDownloadActivity.R);
                                    ((OTAApplication) enterpriseDownloadActivity.getApplication()).a().startQueryUpdate(strD);
                                } catch (RemoteException e10) {
                                    e10.printStackTrace();
                                    return;
                                }
                            }
                        }
                        break;
                    }
                }
                break;
            default:
                super.handleMessage(message);
                EnterpriseEntryActivity enterpriseEntryActivity = (EnterpriseEntryActivity) this.f424b.get();
                int i22 = message.what;
                dc.a.m(i22, "UIHandler : handleMessage state = ", "EnterpriseEntryActivity");
                switch (i22) {
                    case -102:
                        enterpriseEntryActivity.s0();
                        break;
                    case Const.STEP_CHECK_UPDATE_FAILED /* -101 */:
                        enterpriseEntryActivity.I.removeMessages(-102);
                        enterpriseEntryActivity.s0();
                        break;
                    case Const.ERROR_CODE_UPDATE /* -100 */:
                        enterpriseEntryActivity.r0();
                        break;
                    default:
                        switch (i22) {
                            case DataTypeConstants.USER_ACTION /* 1001 */:
                                enterpriseEntryActivity.r0();
                                Toast.makeText(enterpriseEntryActivity, R.string.open_platform_already_new_version, 0).show();
                                break;
                            case 1002:
                            case DataTypeConstants.PAGE_VISIT /* 1003 */:
                                enterpriseEntryActivity.r0();
                                enterpriseEntryActivity.startActivity(new Intent(enterpriseEntryActivity, (Class<?>) PackageInfoActivity.class));
                                break;
                            case DataTypeConstants.EXCEPTION /* 1004 */:
                            case DataTypeConstants.SPECIAL_APP_START /* 1005 */:
                                enterpriseEntryActivity.r0();
                                EnterpriseEntryActivity.R.setText(R.string.open_platform_code_err_os16);
                                EnterpriseEntryActivity.R.setTextColor(a8.e.v(R.attr.couiColorError, enterpriseEntryActivity));
                                VerificationCodeInput verificationCodeInput = enterpriseEntryActivity.G;
                                while (true) {
                                    ArrayList arrayList = verificationCodeInput.f8288e;
                                    if (i10 >= arrayList.size()) {
                                        verificationCodeInput.f8292i = true;
                                        enterpriseEntryActivity.G.b();
                                        enterpriseEntryActivity.I.sendEmptyMessageDelayed(-102, 1500L);
                                    } else {
                                        ((TextView) arrayList.get(i10)).setBackground(verificationCodeInput.c);
                                        i10++;
                                    }
                                    break;
                                }
                                break;
                            case DataTypeConstants.COMMON /* 1006 */:
                                enterpriseEntryActivity.r0();
                                Toast.makeText(enterpriseEntryActivity, R.string.upgrade_network_error, 0).show();
                                break;
                        }
                        break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(Looper looper) {
        super(looper);
        this.f423a = 2;
    }
}
