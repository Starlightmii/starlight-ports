package r8;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.format.Formatter;
import android.view.ContextThemeWrapper;
import android.widget.TextView;
import com.oplus.cota.R;
import com.oplus.cota.main.receiver.AlarmReceiver;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import org.apache.commons.compress.archivers.tar.TarArchiveEntry;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static volatile q f8598l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f8599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f8600b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.appcompat.app.m f8601c = null;
    public androidx.appcompat.app.m d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.appcompat.app.m f8602e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.appcompat.app.m f8603f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public androidx.appcompat.app.m f8604g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public androidx.appcompat.app.m f8605h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Handler f8606i = new Handler(Looper.getMainLooper());
    public final ArrayList j = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final CopyOnWriteArrayList f8607k = new CopyOnWriteArrayList();

    public static void a(q qVar, Context context) {
        qVar.getClass();
        long jIntValue = ((long) (((Integer) ((x) a.f8516f.get(f8.b.TYPE_CARRIER)).a(8, "pref.query_result_hint_cycle")).intValue() * 3600)) * 1000;
        Intent intent = new Intent("oplus.cota.action.ALARM_RECEIVER");
        intent.setClass(context, AlarmReceiver.class);
        intent.putExtra("from", "UpdateDialog Dismiss");
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 1, intent, 201326592);
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        alarmManager.cancel(broadcast);
        alarmManager.setInexactRepeating(3, SystemClock.elapsedRealtime() + jIntValue, jIntValue, broadcast);
    }

    public static q b() {
        if (f8598l == null) {
            synchronized (q.class) {
                try {
                    if (f8598l == null) {
                        f8598l = new q();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f8598l;
    }

    public static void e(final Context context, boolean z10) {
        String str;
        p4.e eVar = new p4.e(context, R.style.dialog_setting);
        r rVarB = s.b();
        if (a.i(rVarB)) {
            str = "";
            eVar.p(context.getResources().getQuantityString(R.plurals.oplus_operator_change_message, 10, "", 10));
        } else {
            str = rVarB.f8620o;
            eVar.p(context.getResources().getQuantityString(R.plurals.oplus_operator_change_message, 10, str, 10));
        }
        eVar.m(R.string.notice_button_restart_now, new DialogInterface.OnClickListener() { // from class: r8.f
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i7) {
                a.W0(context);
            }
        });
        androidx.appcompat.app.m mVarCreate = eVar.create();
        l lVar = new l(mVarCreate, context, str);
        if (z10) {
            mVarCreate.getWindow().setType(2038);
        }
        mVarCreate.setCancelable(false);
        mVarCreate.setCanceledOnTouchOutside(false);
        mVarCreate.show();
        lVar.start();
        eVar.e(true);
        eVar.s();
    }

    public static void f(Context context, boolean z10) {
        String str = String.format(new com.coui.appcompat.progressbar.q(4, context).i(a.P(), R.string.company_apps_download_with_data_desc), a.B(context));
        String string = context.getString(R.string.company_apps_download_with_data);
        p4.e eVar = new p4.e(context, R.style.dialog_setting);
        eVar.p(string);
        eVar.g(str);
        eVar.h(R.string.cancel, new h(context, 1));
        eVar.m(R.string.company_apps_update, new h(context, 0));
        androidx.appcompat.app.m mVarCreate = eVar.create();
        mVarCreate.setOnDismissListener(new i(context, 0));
        if (z10) {
            mVarCreate.getWindow().setType(2038);
        }
        mVarCreate.show();
        eVar.e(true);
        eVar.s();
    }

    public static void h(Context context, String str, long j) {
        g0.a("CotaDialogHelper", "showDownloadPacDialog: ".concat(str));
        ((x) a.f8516f.get(f8.b.TYPE_PAC)).c("pref.appointment_install_".concat(str));
        String string = context.getString(R.string.dialog_mobile_data_hint, Formatter.formatFileSize(context, j));
        int i7 = p4.e.G;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(new ContextThemeWrapper(context, 2131886957), 2131886420);
        String str2 = s5.b.f8968b;
        s5.a.f8967a.a(contextThemeWrapper);
        p4.e eVar = new p4.e(contextThemeWrapper, 2131886420);
        eVar.p(string);
        eVar.n(context.getString(R.string.wlan_schedule_install), new o(1, context, str), false);
        eVar.j(context.getString(R.string.cancel_download), new a8.e(3, str), false);
        eVar.l(context.getString(R.string.keep_install), new o(0, context, str));
        eVar.f8151s = 2038;
        a.h(context, str.hashCode() % TarArchiveEntry.MILLIS_PER_SECOND);
        androidx.appcompat.app.m mVarCreate = eVar.create();
        mVarCreate.setCancelable(false);
        mVarCreate.show();
        eVar.e(true);
        eVar.s();
    }

    public static void i(Context context, boolean z10) {
        String strI = new com.coui.appcompat.progressbar.q(4, context).i(a.P(), R.string.dialog_notice_reboot);
        if (a.A0()) {
            strI = context.getString(R.string.dialog_notice_reboot_enterprise);
        }
        String str = String.format(strI, a.P());
        p4.e eVar = new p4.e(context, R.style.dialog_setting);
        eVar.o(R.string.notice_button_reboot);
        eVar.g(str);
        eVar.m(R.string.notice_button_restart_now, new h(context, 4));
        eVar.h(R.string.btn_txt_cancel, new h(context, 5));
        androidx.appcompat.app.m mVarCreate = eVar.create();
        if (z10) {
            mVarCreate.getWindow().setType(2038);
        }
        mVarCreate.setCancelable(false);
        mVarCreate.show();
        eVar.e(true);
        eVar.s();
    }

    public static void j(Context context, boolean z10, DialogInterface.OnClickListener onClickListener) {
        p4.e eVar = new p4.e(context, R.style.dialog_setting);
        eVar.o(R.string.restart_at_night);
        eVar.f(R.string.dialog_restart_at_night_summary_text);
        eVar.m(R.string.OK, onClickListener);
        androidx.appcompat.app.m mVarCreate = eVar.create();
        if (z10) {
            mVarCreate.getWindow().setType(2038);
        }
        mVarCreate.setCancelable(false);
        mVarCreate.show();
        eVar.e(true);
        eVar.s();
    }

    public static void o(Context context, boolean z10, DialogInterface.OnClickListener onClickListener) {
        p4.e eVar = new p4.e(context, R.style.dialog_setting);
        eVar.o(R.string.show_more_new_property);
        eVar.f(R.string.more_new_property);
        eVar.m(R.string.company_apps_know, onClickListener);
        androidx.appcompat.app.m mVarCreate = eVar.create();
        if (z10) {
            mVarCreate.getWindow().setType(2038);
        }
        mVarCreate.setCancelable(false);
        mVarCreate.setCanceledOnTouchOutside(true);
        mVarCreate.show();
        eVar.e(true);
        eVar.s();
    }

    public static void q(Context context, boolean z10, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2) {
        p4.e eVar = new p4.e(context, R.style.dialog_setting);
        eVar.o(R.string.wifi_appointment_update);
        eVar.f(R.string.wifi_appointment_download_description);
        if (a.A0()) {
            eVar.f(R.string.wifi_appointment_download_description_enterprise);
        }
        eVar.h(R.string.cancel, onClickListener);
        eVar.m(R.string.OK, onClickListener2);
        androidx.appcompat.app.m mVarCreate = eVar.create();
        mVarCreate.setOnDismissListener(new i(context, 1));
        if (z10) {
            mVarCreate.getWindow().setType(2038);
        }
        mVarCreate.setCancelable(false);
        mVarCreate.show();
        eVar.e(true);
        eVar.s();
    }

    public final void c(final Context context, int i7, final boolean z10, final DialogInterface.OnClickListener onClickListener, final DialogInterface.OnClickListener onClickListener2) {
        int iC = n.f.c(i7);
        Handler handler = this.f8606i;
        switch (iC) {
            case 0:
                if (!z10) {
                    m(context, z10, onClickListener, onClickListener2);
                } else {
                    final int i10 = 0;
                    handler.post(new Runnable(this) { // from class: r8.d

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public final /* synthetic */ q f8530b;

                        {
                            this.f8530b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i10) {
                                case 0:
                                    this.f8530b.m(context, z10, onClickListener, onClickListener2);
                                    break;
                                case 1:
                                    this.f8530b.getClass();
                                    q.q(context, z10, onClickListener, onClickListener2);
                                    break;
                                case 2:
                                    this.f8530b.k(context, z10, onClickListener, onClickListener2);
                                    break;
                                case 3:
                                    this.f8530b.n(context, z10, onClickListener, onClickListener2);
                                    break;
                                default:
                                    this.f8530b.l(context, z10, onClickListener, onClickListener2);
                                    break;
                            }
                        }
                    });
                }
                break;
            case 1:
                if (!z10) {
                    i(context, z10);
                } else {
                    handler.post(new e(this, context, z10, 3));
                }
                break;
            case 2:
                if (!z10) {
                    p(context, z10, onClickListener2);
                } else {
                    handler.post(new g(this, context, z10, onClickListener, onClickListener2, 1));
                }
                break;
            case 3:
                if (!z10) {
                    g(context, z10, onClickListener);
                } else {
                    handler.post(new g(this, context, z10, onClickListener, onClickListener2));
                }
                break;
            case 4:
                if (!z10) {
                    n(context, z10, onClickListener, onClickListener2);
                } else {
                    final int i11 = 3;
                    handler.post(new Runnable(this) { // from class: r8.d

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public final /* synthetic */ q f8530b;

                        {
                            this.f8530b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i11) {
                                case 0:
                                    this.f8530b.m(context, z10, onClickListener, onClickListener2);
                                    break;
                                case 1:
                                    this.f8530b.getClass();
                                    q.q(context, z10, onClickListener, onClickListener2);
                                    break;
                                case 2:
                                    this.f8530b.k(context, z10, onClickListener, onClickListener2);
                                    break;
                                case 3:
                                    this.f8530b.n(context, z10, onClickListener, onClickListener2);
                                    break;
                                default:
                                    this.f8530b.l(context, z10, onClickListener, onClickListener2);
                                    break;
                            }
                        }
                    });
                }
                break;
            case 5:
                if (!z10) {
                    l(context, z10, onClickListener, onClickListener2);
                } else {
                    final int i12 = 4;
                    handler.post(new Runnable(this) { // from class: r8.d

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public final /* synthetic */ q f8530b;

                        {
                            this.f8530b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i12) {
                                case 0:
                                    this.f8530b.m(context, z10, onClickListener, onClickListener2);
                                    break;
                                case 1:
                                    this.f8530b.getClass();
                                    q.q(context, z10, onClickListener, onClickListener2);
                                    break;
                                case 2:
                                    this.f8530b.k(context, z10, onClickListener, onClickListener2);
                                    break;
                                case 3:
                                    this.f8530b.n(context, z10, onClickListener, onClickListener2);
                                    break;
                                default:
                                    this.f8530b.l(context, z10, onClickListener, onClickListener2);
                                    break;
                            }
                        }
                    });
                }
                break;
            case 6:
                if (!z10) {
                    j(context, z10, onClickListener2);
                } else {
                    handler.post(new g(this, context, z10, onClickListener, onClickListener2, 3));
                }
                break;
            case 7:
                if (!z10) {
                    q(context, z10, onClickListener, onClickListener2);
                } else {
                    final int i13 = 1;
                    handler.post(new Runnable(this) { // from class: r8.d

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public final /* synthetic */ q f8530b;

                        {
                            this.f8530b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i13) {
                                case 0:
                                    this.f8530b.m(context, z10, onClickListener, onClickListener2);
                                    break;
                                case 1:
                                    this.f8530b.getClass();
                                    q.q(context, z10, onClickListener, onClickListener2);
                                    break;
                                case 2:
                                    this.f8530b.k(context, z10, onClickListener, onClickListener2);
                                    break;
                                case 3:
                                    this.f8530b.n(context, z10, onClickListener, onClickListener2);
                                    break;
                                default:
                                    this.f8530b.l(context, z10, onClickListener, onClickListener2);
                                    break;
                            }
                        }
                    });
                }
                break;
            case 8:
                if (!z10) {
                    k(context, z10, onClickListener, onClickListener2);
                } else {
                    final int i14 = 2;
                    handler.post(new Runnable(this) { // from class: r8.d

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public final /* synthetic */ q f8530b;

                        {
                            this.f8530b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i14) {
                                case 0:
                                    this.f8530b.m(context, z10, onClickListener, onClickListener2);
                                    break;
                                case 1:
                                    this.f8530b.getClass();
                                    q.q(context, z10, onClickListener, onClickListener2);
                                    break;
                                case 2:
                                    this.f8530b.k(context, z10, onClickListener, onClickListener2);
                                    break;
                                case 3:
                                    this.f8530b.n(context, z10, onClickListener, onClickListener2);
                                    break;
                                default:
                                    this.f8530b.l(context, z10, onClickListener, onClickListener2);
                                    break;
                            }
                        }
                    });
                }
                break;
            case 9:
                if (!z10) {
                    f(context, z10);
                } else {
                    handler.post(new e(this, context, z10, 0));
                }
                break;
            case 10:
                if (!z10) {
                    d(context, z10);
                } else {
                    handler.post(new e(this, context, z10, 1));
                }
                break;
            case 11:
                if (!z10) {
                    o(context, z10, onClickListener2);
                } else {
                    handler.post(new g(this, context, z10, onClickListener2));
                }
                break;
            case 12:
                if (!z10) {
                    e(context, z10);
                } else {
                    handler.post(new e(this, context, z10, 2));
                }
                break;
        }
    }

    public final void d(Context context, boolean z10) {
        if (this.f8600b) {
            g0.a("CotaDialogHelper", "CompanyClearConfirmDialog is already show return");
            return;
        }
        String string = context.getString(R.string.company_apps_clear_confirm_title);
        p4.e eVar = new p4.e(context, R.style.dialog_setting);
        eVar.p(string);
        eVar.h(R.string.cancel, new k(this, context, 0));
        eVar.m(R.string.company_apps_clear_onekey, new j(this, context, z10));
        androidx.appcompat.app.m mVarCreate = eVar.create();
        mVarCreate.setCancelable(false);
        if (z10) {
            mVarCreate.getWindow().setType(2038);
        }
        mVarCreate.show();
        this.f8600b = true;
        eVar.e(true);
        eVar.s();
    }

    public final void g(Context context, boolean z10, DialogInterface.OnClickListener onClickListener) {
        androidx.appcompat.app.m mVar = this.f8604g;
        if (mVar != null && mVar.isShowing()) {
            g0.b("CotaDialogHelper", "NoEnoughSpaceDialog is showing");
            return;
        }
        String str = String.format(context.getString(R.string.data_space_intall_noenough), a.B(context));
        p4.e eVar = new p4.e(context, R.style.dialog_setting);
        eVar.o(R.string.data_space_intall_noenough_title);
        eVar.g(str);
        eVar.i(onClickListener);
        androidx.appcompat.app.m mVarCreate = eVar.create();
        if (z10) {
            mVarCreate.getWindow().setType(2038);
        }
        mVarCreate.setCancelable(false);
        mVarCreate.show();
        this.f8604g = mVarCreate;
        eVar.e(true);
        eVar.s();
    }

    public final void k(Context context, boolean z10, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2) {
        String string = context.getString(R.string.dialog_resume_download);
        if (a.A0()) {
            string = context.getString(R.string.dialog_resume_download_enterprise);
        }
        String str = String.format(string, a.P());
        p4.e eVar = new p4.e(context, R.style.dialog_setting);
        if (a.A0()) {
            eVar.o(R.string.dialog_discovery_new_version_title_enterprise);
        } else {
            eVar.o(R.string.dialog_discovery_new_version_title);
        }
        eVar.g(str);
        eVar.h(R.string.cancel, onClickListener);
        if (a.u0()) {
            eVar.h(R.string.button_wait_wifi_vodafong, onClickListener);
        }
        eVar.m(R.string.button_continue, onClickListener2);
        androidx.appcompat.app.m mVarCreate = eVar.create();
        mVarCreate.setOnDismissListener(new a8.y(2, this));
        if (z10) {
            mVarCreate.getWindow().setType(2038);
        }
        mVarCreate.setCancelable(false);
        mVarCreate.show();
        this.d = mVarCreate;
        this.f8599a = true;
        eVar.e(true);
        eVar.s();
    }

    public final void l(Context context, boolean z10, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2) {
        p4.e eVar = new p4.e(context, R.style.dialog_setting);
        eVar.o(R.string.download_switch_to_cellular_alert_title);
        if (a.i(s.a()) || !a.C0()) {
            eVar.f(R.string.download_switch_to_cellular_alert);
        } else {
            eVar.f(R.string.download_switch_to_cellular_free_alert);
            if (a.A0()) {
                eVar.f(R.string.download_switch_to_cellular_free_alert_enterprise);
            }
        }
        eVar.h(R.string.button_wait_wifi_vodafong, onClickListener);
        eVar.m(R.string.download_continue, onClickListener2);
        androidx.appcompat.app.m mVarCreate = eVar.create();
        if (z10) {
            mVarCreate.getWindow().setType(2038);
        }
        mVarCreate.setCancelable(false);
        mVarCreate.show();
        this.f8601c = mVarCreate;
        eVar.e(true);
        eVar.s();
    }

    public final void m(Context context, boolean z10, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2) {
        int i7;
        String strI = new com.coui.appcompat.progressbar.q(4, context).i(a.P(), R.string.dialog_discovery_new_version_content);
        if (a.C0() && !a.P0(context)) {
            StringBuilder sbA = n.f.a(strI);
            sbA.append(context.getResources().getString(R.string.download_in_free_alert));
            strI = sbA.toString();
        }
        if (a.A0()) {
            strI = context.getString(R.string.dialog_discovery_new_version_content_enterprise);
        }
        String strReplace = String.format(strI, a.P());
        p4.e eVar = new p4.e(context, R.style.dialog_setting);
        if ("Vodafone".equals(a.P())) {
            eVar.o(R.string.actionbar_title_vodafong);
            if (a.J0() && !a.p0(context)) {
                String strReplace2 = context.getString(R.string.actionbar_title_vodafong).replace("Vodafone", "Carrier");
                strReplace = strReplace.replace("Vodafone", "Carrier");
                eVar.p(strReplace2);
            }
        } else if ("Vodacom".equals(a.P())) {
            eVar.o(R.string.actionbar_title_vodacom);
        } else if (a.A0()) {
            eVar.o(R.string.dialog_discovery_new_version_title_enterprise);
        } else {
            eVar.o(R.string.dialog_discovery_new_version_title);
        }
        eVar.g(strReplace);
        r rVarA = s.a();
        if (!a.i(rVarA) && !rVarA.f8630y && !rVarA.f8631z) {
            eVar.h(a.I0() ? R.string.cancel : R.string.button_update_delay, onClickListener);
            String strA = h9.a.a(context.getContentResolver(), "cota_has_skipped_pom");
            if (strA != null) {
                try {
                    i7 = Integer.parseInt(strA);
                } catch (NumberFormatException unused) {
                    i7 = 0;
                }
            } else {
                i7 = 0;
            }
            if (i7 == a.M() - 1 || ((Integer) ((x) a.f8516f.get(t.b().f8645m)).a(0, "pref.cancel_update_times")).intValue() == a.M() - 1) {
                eVar.h(R.string.cancel, onClickListener);
                String string = context.getString(R.string.dialog_max_discovery_new_pom_version_content);
                if (a.A0()) {
                    string = context.getString(R.string.dialog_max_discovery_new_pom_version_content_enterprise);
                }
                eVar.g(String.format(string, a.P()));
            }
        }
        eVar.n(("Vodafone".equals(a.P()) || "Vodacom".equals(a.P())) ? context.getString(R.string.button_update_vodafong) : context.getString(R.string.button_update), onClickListener2, true);
        androidx.appcompat.app.m mVarCreate = eVar.create();
        if (z10) {
            mVarCreate.getWindow().setType(2038);
        }
        mVarCreate.setOnDismissListener(new m(this, context, mVarCreate));
        mVarCreate.setCancelable(false);
        mVarCreate.show();
        this.j.add(mVarCreate);
        p pVar = new p();
        pVar.f8589a = mVarCreate;
        pVar.f8590b = context;
        pVar.f8591c = onClickListener;
        pVar.d = onClickListener2;
        this.f8607k.add(pVar);
        TextView textView = (TextView) mVarCreate.findViewById(android.R.id.message);
        if (textView != null) {
            textView.setTextDirection(5);
        }
        this.f8599a = true;
        h0.l(true);
        eVar.e(true);
        eVar.s();
        m0 m0VarC = m0.c();
        if (context == null) {
            m0VarC.getClass();
        } else {
            m0VarC.getClass();
            m0VarC.f8580a = context.getResources().getConfiguration().uiMode & 48;
        }
    }

    public final void n(Context context, boolean z10, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2) {
        String str = String.format(new com.coui.appcompat.progressbar.q(4, context).i(a.P(), R.string.download_in_nowifi_alert), a.B(context));
        String string = context.getString(R.string.download_in_nowifi_title);
        p4.e eVar = new p4.e(context, R.style.dialog_setting);
        eVar.p(string);
        eVar.g(str);
        if (a.i(s.a()) || s.a().B != 0) {
            eVar.k(R.string.OK, onClickListener2);
        } else {
            eVar.h(R.string.button_wait_wifi_vodafong, onClickListener);
            eVar.m(R.string.download_use_data, onClickListener2);
        }
        androidx.appcompat.app.m mVarCreate = eVar.create();
        if (z10) {
            mVarCreate.getWindow().setType(2038);
        }
        mVarCreate.setCancelable(false);
        if (t.b().f8635a) {
            a.l0(mVarCreate.getWindow());
        }
        mVarCreate.show();
        this.f8602e = mVarCreate;
        eVar.e(true);
        eVar.s();
    }

    public final void p(Context context, boolean z10, DialogInterface.OnClickListener onClickListener) {
        androidx.appcompat.app.m mVar = this.f8603f;
        if (mVar != null && mVar.isShowing()) {
            g0.b("CotaDialogHelper", "WarningBatteryLevelDialog is showing");
            return;
        }
        String string = context.getString(R.string.lower_battery);
        if (a.o0() && !a.L0()) {
            string = context.getString(R.string.pac_low_battery_message);
        }
        if (a.u0() && (a.O(context) == 1 || a.C0())) {
            string = context.getString(R.string.lower_battery_auto_download);
        }
        String str = String.format(Locale.getDefault(), string, NumberFormat.getPercentInstance(Locale.getDefault()).format(((double) 20) / 100.0d));
        p4.e eVar = new p4.e(context, R.style.dialog_setting);
        eVar.o(R.string.lower_battery_title);
        eVar.g(str);
        eVar.m(R.string.OK, onClickListener);
        androidx.appcompat.app.m mVarCreate = eVar.create();
        mVarCreate.setOnDismissListener(new i(context, 2));
        if (z10) {
            mVarCreate.getWindow().setType(2038);
        }
        mVarCreate.setCancelable(false);
        mVarCreate.show();
        this.f8603f = mVarCreate;
        eVar.e(true);
        eVar.s();
    }
}
