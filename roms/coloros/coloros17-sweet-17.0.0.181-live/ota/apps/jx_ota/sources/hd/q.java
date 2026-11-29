package hd;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.provider.Settings;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.util.ArrayMap;
import android.util.Base64;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.coui.appcompat.button.COUIButton;
import com.oplus.drs.core.model.OTrackEvent;
import com.oplus.drs.core.model.TrackType;
import com.oplus.drs.rom.sdk.comm.router.IpcChannelChooser$Transport;
import com.oplus.drs.rom.sdk.comm.router.IpcChannelDispatcher$RtSendOutcome;
import com.oplus.drs.rom.sdk.comm.sender.SendResult$Code;
import com.oplus.ota.R;
import com.oplus.otaui.activity.EntryActivity;
import com.oplus.sau.common.R$string;
import com.oppo.obus.common.configmetadata.core.entity.sample.MinAppSampleConfig;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public final class q {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static volatile q f9683j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f9684a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f9685b;
    public Object c;
    public Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f9686e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f9687f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f9688g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f9689h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f9690i;

    public q(Context context, String str, TrackType trackType, oa.b bVar, w9.a aVar) {
        Context applicationContext = context.getApplicationContext();
        context = applicationContext != null ? applicationContext : context;
        this.f9684a = str;
        this.f9685b = bVar;
        ua.a aVarC = ua.a.c(context, trackType);
        this.c = aVarC;
        this.f9686e = ta.c.e(context);
        this.d = new wa.b(context, str, trackType, bVar, aVarC);
        this.f9690i = aVar;
        boolean zEquals = context.getPackageName().equals(kotlin.reflect.w.u(context));
        if (trackType != TrackType.OBUS) {
            this.f9687f = null;
            this.f9688g = null;
            this.f9689h = null;
        } else if (zEquals) {
            this.f9687f = new sc.b(bVar, aVarC);
            this.f9688g = null;
            this.f9689h = null;
        } else {
            this.f9687f = null;
            this.f9689h = ta.d.e(context);
            this.f9688g = new xa.c(context, str, bVar, aVarC);
        }
    }

    public static HashMap J(List list) {
        HashMap map = new HashMap(f(list.size()));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            h9.d dVar = (h9.d) it.next();
            if (dVar != null) {
                map.put(dVar.f9597a + "#" + dVar.c + "#" + dVar.d, dVar);
            }
        }
        return map;
    }

    public static void K(int i9, Context context) {
        ec.g.x(false);
        String str = (String) ic.f.f9938f.l("3,3,3,3,3", "upgrade_show_install_dialog_time_interval");
        int iE = ic.f.f9938f.e(0, "show_install_dialog_count_dcs");
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put("notification_type", String.valueOf(1));
        arrayMap.put("frequency", str);
        arrayMap.put("dialog_cur_index", String.valueOf(iE));
        arrayMap.put("click_type", String.valueOf(i9));
        ed.a.o(context, arrayMap);
    }

    public static void L(int i9, Context context) {
        n8.l.c("OTA_NoticeAlertDialog", "uploadDownloadDialogDCSDataAndCountAdd clickType: " + i9);
        ec.g.x(false);
        String str = (String) ic.f.f9938f.l("1,1,1", "upgrade_show_download_dialog_time_interval");
        int iE = ic.f.f9938f.e(0, "show_download_dialog_count_dcs");
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put("notification_type", String.valueOf(1));
        arrayMap.put("frequency", str);
        arrayMap.put("dialog_cur_index", String.valueOf(iE));
        ic.i.f9941f.r(ic.i.f9941f.e(0, "notice_download_dialog_show_number") + 1, "notice_download_dialog_show_number");
        arrayMap.put("click_type", String.valueOf(i9));
        ed.a.n(context, arrayMap);
    }

    public static void b(w1.e eVar, com.google.android.material.datepicker.c cVar) {
        ContextThemeWrapper contextThemeWrapper = ((androidx.appcompat.app.e) eVar.f477b).f399a;
        n8.l.c("OTA_NoticeAlertDialog", "dialogRrs = " + cVar.toString());
        if (1 != cVar.b() || ((Integer) cVar.f5504f) == null || ((Integer) cVar.f5505g) == null) {
            eVar.C((String) cVar.c);
            eVar.t((SpannableString) cVar.d);
            return;
        }
        View viewInflate = LayoutInflater.from(contextThemeWrapper).inflate(R.layout.layout_custom_kv_dialog, (ViewGroup) null);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.iv_coloros_logo);
        ImageView imageView2 = (ImageView) viewInflate.findViewById(R.id.iv_version_logo);
        TextView textView = (TextView) viewInflate.findViewById(R.id.tv_coloros_title);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.tv_coloros_describe);
        if (textView2 == null || textView == null || imageView == null || imageView2 == null) {
            n8.l.d("OTA_NoticeAlertDialog", "setDialogView: textMessage or textTitle or brandView or versionView is null");
            eVar.C((String) cVar.c);
            eVar.t((SpannableString) cVar.d);
            cVar.f5502b = 0;
            return;
        }
        textView2.setText((SpannableString) cVar.d);
        textView2.setMovementMethod(LinkMovementMethod.getInstance());
        textView2.setIncludeFontPadding(false);
        textView2.setForceDarkAllowed(false);
        textView2.setTextColor(contextThemeWrapper.getColor(R.color.coui_color_white));
        textView2.post(new androidx.view.b(textView2, 19));
        textView.setText((String) cVar.c);
        textView.setForceDarkAllowed(false);
        textView.setTextColor(contextThemeWrapper.getColor(R.color.coui_color_white));
        if (n8.g.i0() == 17) {
            imageView.setVisibility(4);
            imageView2.setVisibility(4);
        } else {
            imageView.setImageResource(((Integer) cVar.f5504f).intValue());
            imageView2.setImageResource(((Integer) cVar.f5505g).intValue());
        }
        eVar.i(viewInflate);
    }

    public static HashMap d(List list) {
        HashMap map = new HashMap(f(list.size()));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            h9.d dVar = (h9.d) it.next();
            if (dVar != null) {
                map.put(Long.valueOf(dVar.f9598b), Integer.valueOf(dVar.f9604j));
            }
        }
        return map;
    }

    public static int f(int i9) {
        if (i9 <= 0) {
            return 1;
        }
        return ((int) (i9 / 0.75f)) + 1;
    }

    public static w1.e g(int i9, Context context) {
        Configuration configuration = new Configuration(context.getResources().getConfiguration());
        configuration.uiMode = (configuration.uiMode & (-49)) | 32;
        Context contextCreateConfigurationContext = context.createConfigurationContext(configuration);
        contextCreateConfigurationContext.getTheme().applyStyle(2131821506, true);
        return new w1.e(new k(context, contextCreateConfigurationContext), i9);
    }

    public static q l() {
        if (f9683j == null) {
            synchronized (q.class) {
                try {
                    if (f9683j == null) {
                        q qVar = new q();
                        qVar.f9685b = null;
                        qVar.c = null;
                        qVar.d = null;
                        qVar.f9686e = null;
                        qVar.f9687f = null;
                        qVar.f9688g = null;
                        qVar.f9689h = null;
                        f9683j = qVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f9683j;
    }

    public static void o(Window window) {
        if (window == null) {
            n8.l.g("OTA_NoticeAlertDialog", "ignoreMenuHOmeKey: window is null!");
            return;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        try {
            hg.c.Q(attributes);
        } catch (Exception unused) {
            n8.l.c("OTA_NoticeAlertDialog", "Have some exception");
        }
        window.setAttributes(attributes);
    }

    public static void q(Context context, DialogInterface dialogInterface) {
        L(1, context);
        Intent intentK = n8.g.K(context, new Intent("com.oplus.ota.MAIN"));
        if (intentK == null) {
            n8.l.c("OTA_NoticeAlertDialog", "entry ui is not exist!!");
            return;
        }
        Intent intent = new Intent(intentK);
        intent.setFlags(268435456);
        intent.setPackage(context.getPackageName());
        intent.putExtra("button_click", "manualDownloadStart");
        intent.putExtra("enter_from_any", 3);
        intent.putExtra("downloadType", "dialogManualDownloadInstall");
        context.startActivity(intent);
        dialogInterface.dismiss();
        ic.f.f9938f.u("global_dialog_download", "shelf_download_entry");
    }

    public static void y(androidx.appcompat.app.j jVar, com.google.android.material.datepicker.c cVar) {
        if (cVar.b() == 0) {
            TextView textView = (TextView) jVar.findViewById(android.R.id.message);
            if (textView != null) {
                textView.setMovementMethod(LinkMovementMethod.getInstance());
                textView.setIncludeFontPadding(false);
                return;
            }
            return;
        }
        Context context = jVar.getContext();
        View viewFindViewById = jVar.findViewById(R.id.rootView);
        if (viewFindViewById != null) {
            viewFindViewById.setBackgroundColor(context.getColor(R.color.Gray12));
        }
        COUIButton cOUIButton = (COUIButton) jVar.g(-3);
        COUIButton cOUIButton2 = (COUIButton) jVar.g(-1);
        COUIButton cOUIButton3 = (COUIButton) jVar.g(-2);
        boolean z10 = (cOUIButton != null && cOUIButton.getVisibility() == 0) && (cOUIButton2 != null && cOUIButton2.getVisibility() == 0) && !(cOUIButton3 != null && cOUIButton3.getVisibility() == 0);
        int i9 = R.color.coui_color_hint_neutral_dark;
        if (cOUIButton != null) {
            cOUIButton.setDrawableColor(context.getColor(z10 ? R.color.coui_transparence : R.color.coui_color_hint_neutral_dark));
            cOUIButton.setTextColor(context.getColor(R.color.coui_color_white));
            cOUIButton.setTextSize(1, 16.0f);
        }
        if (cOUIButton2 != null) {
            if (!z10) {
                i9 = R.color.coui_transparence;
            }
            cOUIButton2.setDrawableColor(context.getColor(i9));
            cOUIButton2.setTextColor(context.getColor(R.color.coui_color_white));
            cOUIButton2.setTextSize(1, 16.0f);
        }
        if (cOUIButton3 != null) {
            cOUIButton3.setDrawableColor(context.getColor(R.color.coui_transparence));
            cOUIButton3.setTextColor(context.getColor(R.color.coui_color_white));
            cOUIButton3.setTextSize(1, 16.0f);
        }
        FrameLayout frameLayout = (FrameLayout) jVar.findViewById(R.id.customPanel);
        if (frameLayout != null) {
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.layout_custom_kv_dialog_bg, (ViewGroup) null);
            viewInflate.setLayoutParams(new ViewGroup.LayoutParams(-1, n8.g.E(context, n8.g.i0() == 17 ? 300 : 220)));
            ((ImageView) viewInflate.findViewById(R.id.iv_bg)).setBackgroundResource(((Integer) cVar.f5503e).intValue());
            frameLayout.addView(viewInflate, 0);
        }
    }

    public void A(String str) {
        this.f9687f = ((EntryActivity) this.f9688g).getString(R$string.sau_dialog_description_head) + '\n' + str;
    }

    public void B() {
        w1.e eVar;
        if (((androidx.appcompat.app.j) this.c) == null || (eVar = (w1.e) this.f9690i) == null) {
            return;
        }
        eVar.t(a());
        androidx.appcompat.app.j jVar = (androidx.appcompat.app.j) this.c;
        String strA = a();
        androidx.appcompat.app.h hVar = jVar.f480e;
        hVar.f453e = strA;
        TextView textView = hVar.x;
        if (textView != null) {
            textView.setText(strA);
        }
        ((androidx.appcompat.app.j) this.c).show();
        TextView textView2 = (TextView) ((androidx.appcompat.app.j) this.c).findViewById(android.R.id.message);
        if (textView2 != null) {
            textView2.setFallbackLineSpacing(false);
        }
        ((w1.e) this.f9690i).G();
    }

    public void C(Context context) {
        if (context == null) {
            return;
        }
        w1.e eVar = new w1.e(n8.g.P1(R.style.DarkDialogStyle, context), 2131820877);
        androidx.appcompat.app.j jVar = (androidx.appcompat.app.j) this.f9688g;
        if (jVar != null && jVar.isShowing()) {
            ((androidx.appcompat.app.j) this.f9688g).dismiss();
        }
        eVar.B(R.string.at_night_udpate_titile);
        eVar.d();
        eVar.A(R.string.at_night_udpate_sure, new n(context, 2));
        eVar.v(R.string.cancel, new m(2));
        ((androidx.appcompat.app.e) eVar.f477b).f411o = new o(context);
        if (Settings.canDrawOverlays(context)) {
            eVar.C = 2038;
        }
        this.f9688g = eVar.E();
        eVar.q(true);
        o(((androidx.appcompat.app.j) this.f9688g).getWindow());
    }

    public androidx.appcompat.app.j D(ContextWrapper contextWrapper, String str, List list) {
        this.f9690i = list;
        w1.e eVar = new w1.e(n8.g.P1(R.style.AppTheme, contextWrapper), 2131820875);
        eVar.C = 2038;
        eVar.B(R.string.compability_dialog_tile);
        eVar.r(true, b3.d.f2616a);
        eVar.s(R.string.compability_new_warn_msg);
        gc.c cVar = new gc.c();
        cVar.f9217a = contextWrapper;
        cVar.f9218b = list;
        eVar.p(cVar, null);
        androidx.appcompat.app.e eVar2 = (androidx.appcompat.app.e) eVar.f477b;
        eVar2.f410n = false;
        eVar.v(R.string.cancel, new androidx.preference.g(contextWrapper, 4));
        eVar.A(R.string.button_continue, new j(contextWrapper, str));
        eVar2.f411o = new i();
        androidx.appcompat.app.j jVarE = eVar.E();
        jVarE.setCanceledOnTouchOutside(false);
        o(jVarE.getWindow());
        return jVarE;
    }

    public void E(Context context) {
        Integer numValueOf;
        Integer numValueOf2;
        if (n8.g.B1()) {
            n8.l.c("OTA_NoticeAlertDialog", "sellMode has disable showInstallWarningDialog");
            return;
        }
        n8.l.c("OTA_NoticeAlertDialog", "show install warning dialogs");
        if (context == null || !Settings.canDrawOverlays(context)) {
            n8.l.c("OTA_NoticeAlertDialog", "There are no overlays right to showInstallWarningDialog, so return");
            return;
        }
        androidx.appcompat.app.j jVar = (androidx.appcompat.app.j) this.f9685b;
        if (jVar != null && jVar.isShowing()) {
            ((androidx.appcompat.app.j) this.f9685b).dismiss();
        }
        com.google.android.material.datepicker.c cVar = new com.google.android.material.datepicker.c();
        int iI0 = n8.g.i0();
        if (iI0 != 0) {
            Integer numValueOf3 = null;
            if (iI0 == 17) {
                numValueOf = Integer.valueOf(R.drawable.dialog_coloros_bg_17);
            } else {
                numValueOf = iI0 == 16 ? Integer.valueOf(R.drawable.dialog_coloros_bg_16_1) : null;
            }
            cVar.f5503e = numValueOf;
            if (iI0 == 17) {
                numValueOf2 = Integer.valueOf(R.drawable.kv_17);
            } else {
                numValueOf2 = iI0 == 16 ? Integer.valueOf(R.drawable.kv_16_1) : null;
            }
            cVar.f5505g = numValueOf2;
            if (iI0 == 17) {
                numValueOf3 = Integer.valueOf(R.drawable.logo_coloros_17);
            } else if (iI0 == 16) {
                numValueOf3 = Integer.valueOf(R.drawable.logo_coloros_dark_16_1);
            }
            cVar.f5504f = numValueOf3;
        }
        w1.e eVarG = cVar.b() == 1 ? g(2131820873, context) : new w1.e(n8.g.P1(R.style.AppTheme, context), 2131820873);
        androidx.appcompat.app.e eVar = (androidx.appcompat.app.e) eVarG.f477b;
        ContextThemeWrapper contextThemeWrapper = eVar.f399a;
        cVar.c = context.getString(R.string.dialog_and_notify_reboot_title);
        context.getString(R.string.upgarde_invite_content);
        cVar.d = m(context, "install", n8.g.V(context, context.getString(R.string.dialog_and_notify_reboot_message) + context.getString(R.string.dialog_at_night_reboot_message)));
        b(eVarG, cVar);
        n8.l.g("OTA_NoticeAlertDialog", "real display dialog type = " + cVar.b());
        if (cVar.b() == 1) {
            eVarG.x(R.string.reboot_now_button, new h(this, context, 0), true);
            eVarG.y(R.string.reboot_at_night_button, new h(this, context, 1), false);
            eVarG.w(R.string.reminder_later, new h(this, context, 2));
        } else {
            eVarG.p(new x1.b(contextThemeWrapper, context.getResources().getStringArray(R.array.dialog_notice_install), new int[]{R.style.VerticalButStyle, R.style.VerticalButStyle, R.style.VerticalButStyle}), new h(this, context, 3));
        }
        eVar.f410n = false;
        eVarG.q(cVar.b() != 1);
        eVarG.C = 2038;
        androidx.appcompat.app.j jVarE = eVarG.E();
        this.f9685b = jVarE;
        y(jVarE, cVar);
        try {
            o(((androidx.appcompat.app.j) this.f9685b).getWindow());
            ec.g.x(true);
        } catch (WindowManager.BadTokenException e3) {
            n8.l.d("OTA_NoticeAlertDialog", "Unable to add window -- token null is not valid: " + e3.getMessage());
        }
    }

    /* JADX WARN: Unreachable blocks removed: 14, instructions: 41 */
    public void F(Context context) {
    }

    public void G(Context context) {
        if (context == null) {
            return;
        }
        int i9 = Settings.Global.getInt(context.getContentResolver(), "auto_download_network_type", 1);
        dc.a.m(i9, "dataType = ", "OTA_NoticeAlertDialog");
        if (3 == i9) {
            w1.e eVar = new w1.e(n8.g.P1(R.style.DarkDialogStyle, context), 2131820877);
            androidx.appcompat.app.j jVar = (androidx.appcompat.app.j) this.f9686e;
            if (jVar != null && jVar.isShowing()) {
                ((androidx.appcompat.app.j) this.f9686e).dismiss();
            }
            eVar.C(context.getString(R.string.notify_auto_download_title));
            eVar.d();
            eVar.h(context.getString(R.string.enable_now), new n(context, 0));
            eVar.f(context.getString(R.string.enable_later), new m(0));
            if (Settings.canDrawOverlays(context)) {
                eVar.C = 2038;
            }
            eVar.q(true);
            androidx.appcompat.app.j jVarE = eVar.E();
            this.f9686e = jVarE;
            o(jVarE.getWindow());
        }
    }

    public void H(Context context) {
        if (context == null) {
            return;
        }
        if (n8.g.c0()) {
            n8.l.c("OTA_NoticeAlertDialog", "Is manualDownloaded no need to showNoticeAutoInstallDialog.");
        } else {
            int i9 = Settings.Global.getInt(context.getContentResolver(), "can_update_at_night", 0);
            dc.a.m(i9, "updateFlags = ", "OTA_NoticeAlertDialog");
            if (i9 == 0) {
                w1.e eVar = new w1.e(n8.g.P1(R.style.DarkDialogStyle, context), 2131820877);
                androidx.appcompat.app.j jVar = (androidx.appcompat.app.j) this.f9687f;
                if (jVar != null && jVar.isShowing()) {
                    ((androidx.appcompat.app.j) this.f9687f).dismiss();
                }
                eVar.C(context.getString(R.string.notify_auto_install_title));
                eVar.d();
                eVar.h(context.getString(R.string.enable_now), new n(context, 1));
                eVar.f(context.getString(R.string.enable_later), new m(1));
                if (Settings.canDrawOverlays(context)) {
                    eVar.C = 2038;
                }
                eVar.q(true);
                androidx.appcompat.app.j jVarE = eVar.E();
                this.f9687f = jVarE;
                o(jVarE.getWindow());
                return;
            }
        }
        n8.l.c("OTA_NoticeAlertDialog", "Night install switch is on ,no need to showNoticeAutoInstallDialog.");
    }

    public void I(Context context) {
        Integer numValueOf;
        Integer numValueOf2;
        if (n8.g.B1()) {
            n8.l.c("OTA_NoticeAlertDialog", "sellMode has disable showNotifyDownloadDialog");
            return;
        }
        if (context == null || !Settings.canDrawOverlays(context)) {
            n8.l.c("OTA_NoticeAlertDialog", "There are no overlays right to showNotifyDownloadDialog, so return");
            return;
        }
        if (ec.g.r() && ec.g.p()) {
            n8.l.c("OTA_NoticeAlertDialog", "sau popup ,ota do not popup dialog");
            return;
        }
        androidx.appcompat.app.j jVar = (androidx.appcompat.app.j) this.c;
        if (jVar != null && jVar.isShowing()) {
            ((androidx.appcompat.app.j) this.c).dismiss();
        }
        com.google.android.material.datepicker.c cVar = new com.google.android.material.datepicker.c();
        int iI0 = n8.g.i0();
        if (iI0 != 0) {
            Integer numValueOf3 = null;
            if (iI0 == 17) {
                numValueOf = Integer.valueOf(R.drawable.dialog_coloros_bg_17);
            } else {
                numValueOf = iI0 == 16 ? Integer.valueOf(R.drawable.dialog_coloros_bg_16_1) : null;
            }
            cVar.f5503e = numValueOf;
            if (iI0 == 17) {
                numValueOf2 = Integer.valueOf(R.drawable.kv_17);
            } else {
                numValueOf2 = iI0 == 16 ? Integer.valueOf(R.drawable.kv_16_1) : null;
            }
            cVar.f5505g = numValueOf2;
            if (iI0 == 17) {
                numValueOf3 = Integer.valueOf(R.drawable.logo_coloros_17);
            } else if (iI0 == 16) {
                numValueOf3 = Integer.valueOf(R.drawable.logo_coloros_dark_16_1);
            }
            cVar.f5504f = numValueOf3;
        }
        w1.e eVarG = cVar.b() == 1 ? g(2131820884, context) : new w1.e(n8.g.P1(R.style.AppTheme, context), 2131820884);
        androidx.appcompat.app.e eVar = (androidx.appcompat.app.e) eVarG.f477b;
        ContextThemeWrapper contextThemeWrapper = eVar.f399a;
        cVar.c = context.getString(R.string.dialog_download_title);
        cVar.d = m(context, "download", n8.g.X(context));
        b(eVarG, cVar);
        n8.l.g("OTA_NoticeAlertDialog", "real display dialog type = " + cVar.b());
        if (cVar.b() == 1) {
            eVarG.x(R.string.dialog_later_install, new h(this, context, 5), false);
            eVarG.y(R.string.download_and_install, new h(this, context, 6), true);
        } else {
            eVarG.p(new x1.b(contextThemeWrapper, context.getResources().getStringArray(R.array.dialog_notice_download), new int[]{R.style.VerticalButStyle, R.style.VerticalButStyle}), new h(this, context, 4));
        }
        eVar.f410n = false;
        eVarG.C = 2038;
        eVarG.q(cVar.b() != 1);
        androidx.appcompat.app.j jVarE = eVarG.E();
        this.c = jVarE;
        y(jVarE, cVar);
        try {
            o(((androidx.appcompat.app.j) this.c).getWindow());
            ec.g.x(true);
        } catch (WindowManager.BadTokenException e3) {
            n8.l.d("OTA_NoticeAlertDialog", "Unable to add window -- token null is not valid: " + e3.getMessage());
        }
    }

    public String a() {
        StringBuilder sb2 = new StringBuilder();
        if (!TextUtils.isEmpty(this.f9684a)) {
            sb2.append(this.f9684a);
            sb2.append("\n");
        }
        sb2.append((String) this.f9686e);
        sb2.append("\n");
        sb2.append((String) this.d);
        sb2.append("\n");
        sb2.append((String) this.f9687f);
        return sb2.toString();
    }

    public void c(String str, List list, HashMap map, nd.b bVar) {
        Integer numValueOf;
        b9.c cVar = (b9.c) ((HashMap) bVar.f11912a).get(str);
        if (cVar == null) {
            cVar = (b9.c) ((HashMap) this.f9689h).get(str);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            h9.d dVar = (h9.d) it.next();
            if (cVar != null) {
                Integer num = (Integer) cVar.c.get(Long.valueOf(dVar.f9598b));
                numValueOf = Integer.valueOf(num != null ? num.intValue() : cVar.f2620b);
            } else {
                numValueOf = (Integer) map.get(Long.valueOf(dVar.f9598b));
            }
            dVar.f9604j = numValueOf != null ? numValueOf.intValue() : 100000;
        }
    }

    public String e(String str) {
        return androidx.view.e.p(new StringBuilder(), (String) this.f9690i, Base64.encodeToString(str.getBytes(StandardCharsets.UTF_8), 10));
    }

    public void h() {
        androidx.appcompat.app.j jVar = (androidx.appcompat.app.j) this.f9685b;
        if (jVar != null) {
            jVar.dismiss();
        }
    }

    public long i(OTrackEvent oTrackEvent) {
        long jL = ((oa.b) this.f9685b).l(oTrackEvent);
        if (jL <= 0) {
            return jL;
        }
        int i9 = ua.b.f13316a[((ua.a) this.c).a().ordinal()];
        if (i9 != 1) {
            w9.a aVar = (w9.a) this.f9690i;
            if (i9 != 2) {
                sc.b bVar = (sc.b) this.f9687f;
                if (i9 != 3) {
                    if (i9 != 4) {
                        com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMM_IpcChannelDispatcher", "uninitialized transport, skip trigger", null, new Object[0]);
                    } else {
                        xa.c cVar = (xa.c) this.f9688g;
                        if (cVar != null) {
                            cVar.c();
                        } else if (bVar != null) {
                            bVar.n();
                        } else if (aVar != null) {
                            aVar.p();
                        }
                    }
                } else if (bVar != null) {
                    bVar.n();
                } else {
                    com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMM_IpcChannelDispatcher", "LOCAL_STANDALONE in non-main process, fallback to legacy", null, new Object[0]);
                    if (aVar != null) {
                        aVar.p();
                    }
                }
            } else if (aVar != null) {
                aVar.p();
            }
        } else {
            ((wa.b) this.d).c();
        }
        return jL;
    }

    public IpcChannelDispatcher$RtSendOutcome j(OTrackEvent oTrackEvent) {
        if (i(oTrackEvent) > 0) {
            return IpcChannelDispatcher$RtSendOutcome.FALLBACK_OK;
        }
        com.oplus.drs.rom.sdk.comm.log.c.c("DRS_SDK_COMM_IpcChannelDispatcher", "RT fallback DB write failed, appId=%s", null, this.f9684a);
        return IpcChannelDispatcher$RtSendOutcome.FALLBACK_FAILED;
    }

    public ArrayList k(List list) {
        if (list == null || list.isEmpty()) {
            return new ArrayList(0);
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MinAppSampleConfig minAppSampleConfig = (MinAppSampleConfig) it.next();
            if (minAppSampleConfig == null || TextUtils.isEmpty(minAppSampleConfig.getAppId())) {
                v8.d.k("ConfigService", "drop invalid sample config item: " + minAppSampleConfig);
            } else {
                arrayList.add(minAppSampleConfig);
            }
        }
        return arrayList;
    }

    public SpannableString m(Context context, String str, String str2) {
        String string = context.getString(R.string.dialog_btn_details);
        String strE = dc.a.e(str2, " ", string);
        int iIndexOf = strE.indexOf(string);
        int length = string.length();
        if (TextUtils.isEmpty(strE) || iIndexOf >= strE.length()) {
            return new SpannableString(strE);
        }
        SpannableString spannableString = new SpannableString(strE);
        int length2 = length + iIndexOf;
        if (length2 > strE.length()) {
            length2 = strE.length() - 1;
        }
        spannableString.setSpan(new l(this, context, str), iIndexOf, length2, 33);
        return spannableString;
    }

    public void n(Context context) {
        L(3, context);
        int iE = ic.i.f9941f.e(0, "select_later_button_number") + 1;
        ic.i.f9941f.r(iE, "select_later_button_number");
        G(context);
        dc.a.m(iE, "handleDownloadLaterLogic: executed, count=", "OTA_NoticeAlertDialog");
    }

    public boolean p() {
        androidx.appcompat.app.j jVar = (androidx.appcompat.app.j) this.c;
        return jVar != null && jVar.isShowing();
    }

    public void r(Context context, DialogInterface dialogInterface) {
        K(2, context);
        ed.a.I(context, "12", "install_dialog");
        if (n8.g.v(context, "global_dialog_install_delay")) {
            dd.a.l0(context, "global_dialog_install_delay");
            int i9 = Settings.Global.getInt(context.getContentResolver(), "can_update_at_night", 0);
            dc.a.m(i9, "show at night update flags: ", "OTA_NoticeAlertDialog");
            if (i9 == 0) {
                C(context);
            } else {
                Toast.makeText(context, R.string.device_will_update_at_night_msg, 0).show();
            }
        }
        dialogInterface.dismiss();
    }

    public void s(Map map, HashSet hashSet) {
        HashSet hashSet2 = new HashSet(f(map.size()));
        w8.b bVar = (w8.b) this.c;
        if (!map.isEmpty()) {
            hashSet2.addAll(map.keySet());
            for (Map.Entry entry : map.entrySet()) {
                if (!TextUtils.isEmpty((CharSequence) entry.getKey()) && entry.getValue() != null) {
                    bVar.f(e((String) entry.getKey()), ((com.google.gson.b) this.d).j(entry.getValue()));
                }
            }
        }
        if (hashSet != null && !hashSet.isEmpty()) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (!hashSet2.contains(str)) {
                    bVar.g(e(str));
                }
            }
        }
        String str2 = this.f9684a;
        SharedPreferences sharedPreferences = bVar.f13530a.f13531a;
        if (sharedPreferences == null) {
            return;
        }
        try {
            sharedPreferences.edit().putStringSet(str2, hashSet2).apply();
        } catch (Throwable unused) {
        }
    }

    public void t() {
        androidx.appcompat.app.j jVar = (androidx.appcompat.app.j) this.f9689h;
        if (jVar != null) {
            jVar.dismiss();
            this.f9689h = null;
        }
    }

    public void u(Map map) {
        if (map.isEmpty()) {
            return;
        }
        ((HashMap) this.f9689h).putAll(map);
        for (Map.Entry entry : map.entrySet()) {
            if (entry.getValue() != null) {
                ((HashMap) this.f9688g).put((String) entry.getKey(), Integer.valueOf(((b9.c) entry.getValue()).f2619a));
            }
        }
    }

    public IpcChannelDispatcher$RtSendOutcome v(OTrackEvent oTrackEvent, IpcChannelChooser$Transport ipcChannelChooser$Transport) {
        String json;
        int i9 = ua.b.f13316a[ipcChannelChooser$Transport.ordinal()];
        boolean zI = false;
        if (i9 != 1) {
            if (i9 == 3) {
                if (((sb.a) xa.d.f13611a.get()) != null) {
                    try {
                        if (sb.a.a(Collections.singletonList(oTrackEvent))) {
                            return IpcChannelDispatcher$RtSendOutcome.FAST_PATH_OK;
                        }
                    } catch (Throwable th) {
                        com.oplus.drs.rom.sdk.comm.log.c.c("DRS_SDK_COMM_IpcChannelDispatcher", "RT consumer threw", th, new Object[0]);
                    }
                }
                return j(oTrackEvent);
            }
            if (i9 != 4) {
                return j(oTrackEvent);
            }
            ta.d dVar = (ta.d) this.f9689h;
            if (dVar != null && (json = oTrackEvent.toJson()) != null && !json.isEmpty()) {
                try {
                    zI = dVar.i(UUID.randomUUID().toString(), dc.a.u("[", json, "]").getBytes(StandardCharsets.UTF_8));
                } catch (Throwable th2) {
                    com.oplus.drs.rom.sdk.comm.log.c.c("DRS_SDK_COMM_IpcChannelDispatcher", "RT standalone provider insert threw", th2, new Object[0]);
                }
                if (zI) {
                    return IpcChannelDispatcher$RtSendOutcome.FAST_PATH_OK;
                }
            }
            return j(oTrackEvent);
        }
        wa.b bVar = (wa.b) this.d;
        String str = this.f9684a;
        if (bVar != null) {
            if (bVar.f13540g.s(str != null ? str : bVar.f13537b)) {
                return j(oTrackEvent);
            }
        }
        String json2 = oTrackEvent.toJson();
        if (json2 == null || json2.isEmpty()) {
            return j(oTrackEvent);
        }
        a8.d dVarB = ((ta.c) this.f9686e).b("trackRt", UUID.randomUUID().toString(), dc.a.u("[", json2, "]").getBytes(StandardCharsets.UTF_8));
        SendResult$Code sendResult$Code = SendResult$Code.OK;
        SendResult$Code sendResult$Code2 = (SendResult$Code) dVarB.f167b;
        if (sendResult$Code2 == sendResult$Code) {
            return IpcChannelDispatcher$RtSendOutcome.FAST_PATH_OK;
        }
        if (sendResult$Code2 == SendResult$Code.FLOW_CONTROLLED) {
            if (bVar != null) {
                bVar.f13540g.u(str != null ? str : bVar.f13537b);
            }
            com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMM_IpcChannelDispatcher", "RT flow-controlled, mark appId=%s + fallback DB, msg=%s", null, str, (String) dVarB.c);
            return j(oTrackEvent);
        }
        ((ua.a) this.c).d("RT_" + sendResult$Code2);
        return j(oTrackEvent);
    }

    public void w(int i9) {
        if (((androidx.appcompat.app.j) this.f9685b) != null) {
            EntryActivity entryActivity = (EntryActivity) this.f9688g;
            switch (i9) {
                case 6:
                    x(entryActivity.getString(R$string.sau_dialog_install_later), entryActivity.getString(R$string.sau_dialog_install_now));
                    ((androidx.appcompat.app.j) this.f9685b).setCancelable(true);
                    break;
                case 7:
                    x(entryActivity.getString(R$string.sau_dialog_upgrade_exit), entryActivity.getString(R$string.sau_dialog_install_now));
                    ((androidx.appcompat.app.j) this.f9685b).setCancelable(false);
                    break;
                case 8:
                    x(entryActivity.getString(R$string.sau_dialog_upgrade_later), entryActivity.getString(R$string.sau_dialog_download_install));
                    ((androidx.appcompat.app.j) this.f9685b).setCancelable(true);
                    break;
                case 9:
                    x(entryActivity.getString(R$string.sau_dialog_upgrade_exit), entryActivity.getString(R$string.sau_dialog_download_install));
                    ((androidx.appcompat.app.j) this.f9685b).setCancelable(false);
                    break;
            }
        }
    }

    public void x(String str, String str2) {
        androidx.appcompat.app.j jVar = (androidx.appcompat.app.j) this.c;
        if (jVar != null) {
            jVar.f480e.c(-2, str, new androidx.preference.g(this, 2));
            androidx.appcompat.app.j jVar2 = (androidx.appcompat.app.j) this.c;
            jVar2.f480e.c(-1, str2, new androidx.preference.g(this, 2));
        }
    }

    public void z(int i9) {
        EntryActivity entryActivity = (EntryActivity) this.f9688g;
        if (i9 == 1) {
            this.f9684a = entryActivity.getString(R$string.sau_dialog_mobile_propmt);
        } else {
            if (i9 != 2) {
                return;
            }
            this.f9684a = entryActivity.getString(R$string.sau_dialog_downloaded_prompt);
        }
    }
}
