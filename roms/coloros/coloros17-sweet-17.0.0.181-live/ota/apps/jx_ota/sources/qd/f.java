package qd;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.provider.Settings;
import android.view.ContextThemeWrapper;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.j;
import com.heytap.msp.okipc.Constants;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.ota.R;
import com.oplus.otaui.activity.AgreementActivity;
import com.oplus.otaui.activity.BaseActivity;
import com.oplus.otaui.activity.EntryActivity;
import ec.g;
import i6.h;
import i6.m;
import i6.o;
import i6.v;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Locale;
import java.util.stream.Stream;
import n8.l;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static volatile f f12666m;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f12668b = new v[4];
    public Object c = new Matrix[4];
    public Object d = new Matrix[4];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f12669e = new PointF();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f12670f = new Path();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f12671g = new Path();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f12672h = new v();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f12673i = new float[2];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Object f12674j = new float[2];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Object f12675k = new Path();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Object f12676l = new Path();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f12667a = true;

    public f() {
        for (int i9 = 0; i9 < 4; i9++) {
            ((v[]) this.f12668b)[i9] = new v();
            ((Matrix[]) this.c)[i9] = new Matrix();
            ((Matrix[]) this.d)[i9] = new Matrix();
        }
    }

    public static f d() {
        if (f12666m == null) {
            synchronized (f.class) {
                try {
                    if (f12666m == null) {
                        f fVar = new f();
                        fVar.f12668b = null;
                        fVar.c = null;
                        fVar.d = null;
                        fVar.f12669e = null;
                        fVar.f12670f = null;
                        fVar.f12671g = null;
                        fVar.f12672h = null;
                        fVar.f12674j = null;
                        fVar.f12673i = null;
                        fVar.f12675k = null;
                        fVar.f12676l = null;
                        fVar.f12667a = false;
                        f12666m = fVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f12666m;
    }

    public static w1.e e(Context context) {
        if (context != null) {
            return new w1.e(context, 2131820877);
        }
        return null;
    }

    public static void f(Window window) {
        if (window == null) {
            l.g("OTADialogHelper", "ignoreMenuHOmeKey: window is null!");
            return;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        try {
            hg.c.Q(attributes);
        } catch (Exception unused) {
            l.c("OTADialogHelper", "Have some Exception");
        }
        window.setAttributes(attributes);
    }

    public void a(m mVar, float f3, RectF rectF, ra.a aVar, Path path) {
        Matrix[] matrixArr;
        Matrix[] matrixArr2;
        v[] vVarArr;
        int i9;
        float[] fArr;
        i6.e eVar;
        Path path2;
        i6.c cVar;
        v6.a aVar2;
        f fVar = this;
        m mVar2 = mVar;
        ra.a aVar3 = aVar;
        path.rewind();
        Path path3 = (Path) fVar.f12670f;
        path3.rewind();
        Path path4 = (Path) fVar.f12671g;
        path4.rewind();
        path4.addRect(rectF, Path.Direction.CW);
        int i10 = 0;
        while (true) {
            matrixArr = (Matrix[]) fVar.d;
            matrixArr2 = (Matrix[]) fVar.c;
            vVarArr = (v[]) fVar.f12668b;
            fArr = (float[]) fVar.f12673i;
            if (i10 >= 4) {
                break;
            }
            if (i10 == 1) {
                cVar = mVar2.f9843g;
            } else if (i10 != 2) {
                cVar = i10 != 3 ? mVar2.f9842f : mVar2.f9841e;
            } else {
                cVar = mVar2.f9844h;
            }
            if (i10 == 1) {
                aVar2 = mVar2.c;
            } else if (i10 != 2) {
                aVar2 = i10 != 3 ? mVar2.f9840b : mVar2.f9839a;
            } else {
                aVar2 = mVar2.d;
            }
            v vVar = vVarArr[i10];
            aVar2.getClass();
            aVar2.u(vVar, f3, cVar.a(rectF));
            int i11 = i10 + 1;
            float f10 = i11 * 90;
            matrixArr2[i10].reset();
            PointF pointF = (PointF) fVar.f12669e;
            if (i10 == 1) {
                pointF.set(rectF.right, rectF.bottom);
            } else if (i10 == 2) {
                pointF.set(rectF.left, rectF.bottom);
            } else if (i10 != 3) {
                pointF.set(rectF.right, rectF.top);
            } else {
                pointF.set(rectF.left, rectF.top);
            }
            matrixArr2[i10].setTranslate(pointF.x, pointF.y);
            matrixArr2[i10].preRotate(f10);
            v vVar2 = vVarArr[i10];
            fArr[0] = vVar2.c;
            fArr[1] = vVar2.d;
            matrixArr2[i10].mapPoints(fArr);
            matrixArr[i10].reset();
            matrixArr[i10].setTranslate(fArr[0], fArr[1]);
            matrixArr[i10].preRotate(f10);
            i10 = i11;
            path3 = path3;
        }
        Path path5 = path3;
        int i12 = 0;
        for (i9 = 4; i12 < i9; i9 = 4) {
            v vVar3 = vVarArr[i12];
            fArr[0] = vVar3.f9861a;
            fArr[1] = vVar3.f9862b;
            matrixArr2[i12].mapPoints(fArr);
            if (i12 == 0) {
                path.moveTo(fArr[0], fArr[1]);
            } else {
                path.lineTo(fArr[0], fArr[1]);
            }
            vVarArr[i12].c(matrixArr2[i12], path);
            if (aVar3 != null) {
                v vVar4 = vVarArr[i12];
                Matrix matrix = matrixArr2[i12];
                h hVar = (h) aVar3.f12797a;
                BitSet bitSet = hVar.d;
                vVar4.getClass();
                bitSet.set(i12, false);
                vVar4.b(vVar4.f9864f);
                hVar.f9809b[i12] = new o(new ArrayList(vVar4.f9866h), new Matrix(matrix));
            }
            int i13 = i12 + 1;
            int i14 = i13 % 4;
            v vVar5 = vVarArr[i12];
            fArr[0] = vVar5.c;
            fArr[1] = vVar5.d;
            matrixArr2[i12].mapPoints(fArr);
            v vVar6 = vVarArr[i14];
            float f11 = vVar6.f9861a;
            float[] fArr2 = (float[]) fVar.f12674j;
            fArr2[0] = f11;
            fArr2[1] = vVar6.f9862b;
            matrixArr2[i14].mapPoints(fArr2);
            float fMax = Math.max(((float) Math.hypot(fArr[0] - fArr2[0], fArr[1] - fArr2[1])) - 0.001f, 0.0f);
            v vVar7 = vVarArr[i12];
            fArr[0] = vVar7.c;
            fArr[1] = vVar7.d;
            matrixArr2[i12].mapPoints(fArr);
            float fAbs = (i12 == 1 || i12 == 3) ? Math.abs(rectF.centerX() - fArr[0]) : Math.abs(rectF.centerY() - fArr[1]);
            v vVar8 = (v) fVar.f12672h;
            vVar8.e(0.0f, 0.0f, 270.0f, 0.0f);
            if (i12 == 1) {
                eVar = mVar2.f9847k;
            } else if (i12 != 2) {
                eVar = i12 != 3 ? mVar2.f9846j : mVar2.f9845i;
            } else {
                eVar = mVar2.f9848l;
            }
            eVar.q(fMax, fAbs, f3, vVar8);
            Path path6 = (Path) fVar.f12675k;
            path6.reset();
            vVar8.c(matrixArr[i12], path6);
            if (fVar.f12667a && (eVar.p() || fVar.g(path6, i12) || fVar.g(path6, i14))) {
                path6.op(path6, path4, Path.Op.DIFFERENCE);
                fArr[0] = vVar8.f9861a;
                fArr[1] = vVar8.f9862b;
                matrixArr[i12].mapPoints(fArr);
                path2 = path5;
                path2.moveTo(fArr[0], fArr[1]);
                vVar8.c(matrixArr[i12], path2);
            } else {
                path2 = path5;
                vVar8.c(matrixArr[i12], path);
            }
            if (aVar != null) {
                Matrix matrix2 = matrixArr[i12];
                h hVar2 = (h) aVar.f12797a;
                hVar2.d.set(i12 + 4, false);
                vVar8.b(vVar8.f9864f);
                hVar2.c[i12] = new o(new ArrayList(vVar8.f9866h), new Matrix(matrix2));
            }
            fVar = this;
            mVar2 = mVar;
            aVar3 = aVar;
            path5 = path2;
            i12 = i13;
        }
        Path path7 = path5;
        path.close();
        path7.close();
        if (path7.isEmpty()) {
            return;
        }
        path.op(path7, Path.Op.UNION);
    }

    public j b(int i9, BaseActivity baseActivity) {
        if (i9 != 123470) {
            w1.e eVar = new w1.e(baseActivity, 2131820890);
            this.f12676l = eVar;
            j jVarA = eVar.a();
            jVarA.setTitle(R.string.main_card_tip_loading);
            ((w1.e) this.f12676l).q(true);
            jVarA.setCanceledOnTouchOutside(false);
            jVarA.create();
            return jVarA;
        }
        w1.e eVar2 = new w1.e(baseActivity, 2131820890);
        this.f12675k = eVar2;
        eVar2.q(true);
        j jVarA2 = ((w1.e) this.f12675k).a();
        jVarA2.setTitle(R.string.verify_data);
        jVarA2.setCancelable(false);
        jVarA2.setOnKeyListener(new ld.d(1));
        jVarA2.setCanceledOnTouchOutside(false);
        return jVarA2;
    }

    public void c(EntryActivity entryActivity) {
        j jVar = (j) this.f12671g;
        if (jVar != null && jVar.isShowing()) {
            l.c("OTADialogHelper", "new single list alert dialog already showing, do nothing!");
            return;
        }
        String[] stringArray = entryActivity.getResources().getStringArray(R.array.data_network_switch_array);
        int i9 = Settings.Global.getInt(entryActivity.getContentResolver(), "auto_download_network_type", 1);
        boolean[] zArr = new boolean[stringArray.length];
        zArr[i9] = true;
        x1.d dVar = new x1.d(entryActivity, R.layout.coui_select_dialog_singlechoice, stringArray, null, zArr, false);
        nd.a aVar = new nd.a(entryActivity, i9);
        w1.e eVar = new w1.e(entryActivity, 2131820875);
        eVar.B(R.string.button_open_auto_download);
        eVar.s(R.string.download_choice_tip);
        eVar.p(dVar, aVar);
        eVar.v(R.string.auto_download_tip_dialog_btn_ok_os16, null);
        eVar.r(true, b3.d.f2616a);
        j jVarE = eVar.E();
        this.f12671g = jVarE;
        jVarE.setOnDismissListener(new b(this, 0));
    }

    public boolean g(Path path, int i9) {
        Path path2 = (Path) this.f12676l;
        path2.reset();
        ((v[]) this.f12668b)[i9].c(((Matrix[]) this.c)[i9], path2);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        path2.computeBounds(rectF, true);
        path.op(path2, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        if (rectF.isEmpty()) {
            return rectF.width() > 1.0f && rectF.height() > 1.0f;
        }
        return true;
    }

    public void h() {
        l.c("OTADialogHelper", "removeRotatingDialog");
        j jVar = (j) this.c;
        if (jVar != null) {
            jVar.dismiss();
            this.c = null;
        }
        if (((w1.e) this.f12675k) != null) {
            this.f12675k = null;
        }
    }

    public void i(final Activity activity, AgreementActivity agreementActivity) {
        j jVar = (j) this.d;
        if (jVar != null && jVar.isShowing()) {
            l.c("OTADialogHelper", "isShowing, dismiss firstly");
            ((j) this.d).dismiss();
        }
        this.f12667a = false;
        w1.e eVar = new w1.e(agreementActivity, 2131820884);
        eVar.B(R.string.agreement_return_dialog_title);
        eVar.s(R.string.agreement_return_dialog_content);
        final int i9 = 0;
        eVar.x(R.string.agreement_return_dialog_finish_btn, new DialogInterface.OnClickListener() { // from class: qd.e
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                switch (i9) {
                    case 0:
                        activity.finish();
                        break;
                    default:
                        activity.finish();
                        break;
                }
            }
        }, true);
        final int i10 = 1;
        eVar.y(R.string.agreement_return_dialog_quit_btn, new DialogInterface.OnClickListener() { // from class: qd.e
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                switch (i10) {
                    case 0:
                        activity.finish();
                        break;
                    default:
                        activity.finish();
                        break;
                }
            }
        }, false);
        eVar.w(R.string.cancel, new c(this, 0));
        eVar.r(true, b3.d.f2616a);
        this.d = eVar.E();
        l.c("OTADialogHelper", "Alert Dialog is showing");
        TextView textView = (TextView) ((j) this.d).findViewById(android.R.id.message);
        if (textView != null) {
            textView.setGravity(17);
        }
    }

    public void j(int i9, Context context) {
        long jL;
        j jVarE;
        String string;
        String str;
        String string2;
        String str2;
        int i10 = 2;
        j jVar = (j) this.d;
        if (jVar != null && jVar.isShowing()) {
            l.c("OTADialogHelper", "isShowing, dismiss firstly");
            ((j) this.d).dismiss();
        }
        this.f12667a = false;
        w1.e eVarE = e(context);
        j jVarE2 = null;
        if (eVarE != null) {
            eVarE.q(true);
            switch (i9) {
                case 123472:
                    eVarE.B(R.string.package_broken_title);
                    eVarE.A(R.string.OK, new nd.a(context, i9, i10));
                    jVarE2 = eVarE.E();
                    break;
                case 123473:
                    eVarE.B(R.string.package_removed_title);
                    eVarE.A(R.string.OK, new nd.a(context, i9, i10));
                    jVarE2 = eVarE.E();
                    break;
                case 123474:
                    eVarE.B(R.string.install_check_failure_title);
                    eVarE.A(R.string.OK, new nd.a(context, i9, i10));
                    jVarE2 = eVarE.E();
                    break;
                case 123476:
                    if (g.r()) {
                        jL = ic.f.f9938f.g("ab_update_free_memory_size", 0L);
                    } else {
                        jL = com.oplus.ota.shelf.g.q() ? ic.b.f9933g.l() : ic.b.f9933g.n();
                    }
                    String str3 = String.format(context.getResources().getString(R.string.notify_at_low_storage), n8.g.Y(context, jL));
                    if (n8.g.t1(context)) {
                        int i11 = 2;
                        eVarE.C(str3);
                        eVarE.A(R.string.button_at_low_storage, new nd.a(context, i9, i11));
                        eVarE.v(R.string.OK, new nd.a(context, i9, i11));
                        jVarE = eVarE.E();
                    } else {
                        eVarE.C(str3);
                        eVarE.v(R.string.OK, new nd.a(context, i9, 2));
                        jVarE = eVarE.E();
                    }
                    jVarE2 = jVarE;
                    break;
                case 123478:
                    w1.e eVar = new w1.e(context, 2131820877);
                    eVar.B(R.string.device_root_notice_download_full_package);
                    eVar.A(R.string.root_notice_download_full_package_positive_button, new nd.a(context, i9, i10));
                    eVar.v(R.string.root_notice_download_full_package_negative_button, new nd.a(context, i9, i10));
                    eVar.r(true, b3.d.f2616a);
                    jVarE2 = eVar.E();
                    break;
                case 123486:
                    l.c("OTADialogHelper", "DIALOG_SHELF_INSTALL_SUCCESS");
                    eVarE.B(R.string.notify_installed_success_OS12);
                    eVarE.A(R.string.OK, new nd.a(context, i9, i10));
                    jVarE2 = eVarE.E();
                    break;
                case 123487:
                    eVarE.B(R.string.download_fail_notice);
                    eVarE.A(R.string.OK, new nd.a(context, i9, i10));
                    jVarE2 = eVarE.E();
                    break;
                case 20201217:
                    long jG = com.oplus.ota.shelf.g.q() ? ic.f.f9938f.g("sota_update_free_memory_size", 0L) : ic.f.f9938f.g("ab_update_free_memory_size", 0L);
                    String string3 = context.getResources().getString(R.string.low_memory_notice_os16);
                    String str4 = n8.g.f11863a;
                    try {
                        new DecimalFormat("0.00");
                        if (jG >= 1073741824) {
                            if (jG < 1073741824000L || jG >= 1099511627776L) {
                                DecimalFormat decimalFormat = new DecimalFormat("0.00");
                                string = context.getString(R.string.gigabyteShort);
                                Locale.getDefault();
                                str = decimalFormat.format(jG / 1.07374182E9f);
                            } else {
                                string = context.getString(R.string.terabyteShort);
                                str = String.format(Locale.getDefault(), "%.2f", Double.valueOf(0.98d));
                            }
                        } else if (jG >= 1048576) {
                            if (jG < 1048576000 || jG >= 1073741824) {
                                DecimalFormat decimalFormat2 = new DecimalFormat("0.00");
                                string = context.getString(R.string.megabyteShort);
                                Locale.getDefault();
                                str = decimalFormat2.format(jG / 1048576.0f);
                            } else {
                                string = context.getString(R.string.gigabyteShort);
                                str = String.format(Locale.getDefault(), "%.2f", Double.valueOf(0.98d));
                            }
                        } else if (jG >= 1024) {
                            if (jG < 1024000 || jG >= 1048576) {
                                DecimalFormat decimalFormat3 = new DecimalFormat("0");
                                string = context.getString(R.string.kilobyteShort);
                                Locale.getDefault();
                                str = decimalFormat3.format(jG / 1024.0f);
                            } else {
                                string2 = context.getString(R.string.megabyteShort);
                                str2 = String.format(Locale.getDefault(), "%d", 1);
                                string = string2;
                                str = str2;
                            }
                        } else if (jG < 1000 || jG >= 1024) {
                            string = context.getString(R.string.byteShort);
                            str = String.format(Locale.getDefault(), "%d", Long.valueOf(jG));
                        } else {
                            string2 = context.getString(R.string.kilobyteShort);
                            str2 = String.format(Locale.getDefault(), "%d", 1);
                            string = string2;
                            str = str2;
                        }
                    } catch (Exception unused) {
                        string = context.getString(R.string.byteShort);
                        str = String.format(Locale.getDefault(), "%d", 0);
                    }
                    String str5 = String.format(string3, androidx.view.e.l(str, string));
                    if (n8.g.t1(context)) {
                        int i12 = 2;
                        eVarE.C(str5);
                        eVarE.A(R.string.button_at_low_storage, new nd.a(context, i9, i12));
                        eVarE.v(R.string.OK, new nd.a(context, i9, i12));
                        jVarE = eVarE.E();
                    } else {
                        eVarE.C(str5);
                        eVarE.v(R.string.OK, new nd.a(context, i9, 2));
                        jVarE = eVarE.E();
                    }
                    jVarE2 = jVarE;
                    break;
                case 202008122:
                    String str6 = String.format(context.getResources().getString(R.string.notify_at_low_storage_one), n8.g.Y(context, ic.f.f9938f.c("is_local_update", false) ? ic.f.f9938f.g("ab_update_free_memory_size", 0L) : ic.b.f9933g.n()));
                    if (n8.g.t1(context)) {
                        eVarE.C(str6);
                        eVarE.A(R.string.button_at_low_storage, new nd.a(context, i9, i10));
                        eVarE.v(R.string.OK, new nd.a(context, i9, i10));
                        jVarE = eVarE.E();
                    } else {
                        eVarE.C(str6);
                        eVarE.v(R.string.OK, new nd.a(context, i9, i10));
                        jVarE = eVarE.E();
                    }
                    jVarE2 = jVarE;
                    break;
                default:
                    l.c("OTADialogHelper", "Id does not belong to COUIAlertDialog !!");
                    break;
            }
        } else {
            l.c("OTADialogHelper", "builder is null, so return null!");
        }
        this.d = jVarE2;
        if (jVarE2 == null) {
            l.c("OTADialogHelper", "Alert Dialog is null");
            return;
        }
        l.c("OTADialogHelper", "Alert Dialog is showing");
        TextView textView = (TextView) ((j) this.d).findViewById(android.R.id.message);
        if (textView != null) {
            textView.setGravity(17);
        }
    }

    public void k(EntryActivity entryActivity) {
        j jVar = (j) this.d;
        if (jVar != null && jVar.isShowing()) {
            l.c("OTADialogHelper", "2GNetwork Dialog is already showing, ignore repeated call");
            return;
        }
        w1.e eVarE = e(entryActivity);
        eVarE.B(R.string.altice_can_not_update);
        eVarE.s(R.string.altice_can_not_update_under_2g);
        eVarE.r(true, b3.d.f2616a);
        eVarE.A(R.string.altice_confirm, new hd.m(12));
        this.d = eVarE.E();
        l.c("OTADialogHelper", "2GNetwork Dialog is showing");
        this.f12667a = true;
        ((j) this.d).setOnDismissListener(new b(this, 1));
    }

    public void l(EntryActivity entryActivity) {
        j jVar = (j) this.d;
        if (jVar != null && jVar.isShowing()) {
            l.c("OTADialogHelper", "Roaming Dialog is already showing, ignore repeated call");
            return;
        }
        w1.e eVarE = e(entryActivity);
        eVarE.B(R.string.altice_can_not_update);
        eVarE.r(true, b3.d.f2616a);
        eVarE.s(R.string.altice_can_not_update_under_roaming);
        eVarE.A(R.string.altice_confirm, new hd.m(11));
        this.d = eVarE.E();
        l.c("OTADialogHelper", "Roaming Dialog is showing");
        this.f12667a = true;
        ((j) this.d).setOnDismissListener(new b(this, 2));
    }

    public void m(JSONObject jSONObject, Context context) {
        l.c("OTADialogHelper", "start showDialogBeforeJumpToActivity");
        this.f12674j = jSONObject;
        if (context == null) {
            return;
        }
        w1.e eVar = new w1.e(n8.g.P1(R.style.DarkDialogStyle, context), 2131820877);
        j jVar = (j) this.f12672h;
        if (jVar != null && jVar.isShowing()) {
            ((j) this.f12672h).dismiss();
        }
        String strOptString = jSONObject.optString("dialogTitle", "");
        String strOptString2 = jSONObject.optString("dialogContent", "");
        String strOptString3 = jSONObject.optString("dialogPositive", "");
        String strOptString4 = jSONObject.optString("dialogNegative", "");
        String strOptString5 = jSONObject.optString(Constants.URI, "");
        if (!Settings.canDrawOverlays(context)) {
            l.c("OTADialogHelper", "There are no overlays right to showDialogBeforeJumpToActivity, so return");
            Toast.makeText(context, strOptString2, 1).show();
            return;
        }
        if (Stream.of((Object[]) new String[]{strOptString, strOptString2, strOptString3, strOptString4, strOptString5}).anyMatch(new com.oplus.account.netrequest.intercepter.g(12))) {
            l.c("OTADialogHelper", "dialogInfo is null, not allow show dialog");
            return;
        }
        eVar.C(strOptString);
        eVar.t(strOptString2);
        eVar.r(true, b3.d.f2616a);
        eVar.C = 2038;
        eVar.d();
        eVar.h(strOptString3, new hd.h(context, strOptString5));
        eVar.f(strOptString4, new d());
        j jVarE = eVar.E();
        this.f12672h = jVarE;
        f(jVarE.getWindow());
    }

    public void n(ContextWrapper contextWrapper) {
        j jVar = (j) this.f12673i;
        if (jVar != null && jVar.isShowing()) {
            l.c("OTADialogHelper", "LocalABUpdateWipe Dialog is already showing, ignore repeated call");
            return;
        }
        ContextThemeWrapper contextThemeWrapperP1 = n8.g.P1(R.style.AppTheme, contextWrapper);
        String string = contextThemeWrapperP1.getResources().getString(R.string.device_wipe_package_dialog_notice_os16);
        String[] stringArray = contextThemeWrapperP1.getResources().getStringArray(R.array.wipe_package_dialog_array);
        w1.e eVar = new w1.e(contextThemeWrapperP1, 2131820884);
        x1.b bVar = new x1.b(contextThemeWrapperP1, stringArray, new int[]{R.style.VerticalButStyle, R.style.VerticalButStyle, R.style.VerticalButStyle});
        eVar.C(string);
        eVar.p(bVar, new c(contextWrapper, 1));
        eVar.q(true);
        j jVarA = eVar.a();
        this.f12673i = jVarA;
        jVarA.setCancelable(false);
        if (Settings.canDrawOverlays(contextWrapper)) {
            ((j) this.f12673i).getWindow().setType(2038);
        }
        f(((j) this.f12673i).getWindow());
        ((j) this.f12673i).show();
    }

    public void o(Context context, DialogInterface.OnClickListener onClickListener) {
        j jVarE;
        j jVar = (j) this.d;
        if (jVar != null && jVar.isShowing()) {
            l.c("OTADialogHelper", "LowBattery Dialog is already showing, ignore repeated call");
            return;
        }
        w1.e eVarE = e(context);
        if (eVarE == null) {
            l.c("OTADialogHelper", "builder is null, so return null!");
            jVarE = null;
        } else {
            eVarE.B(R.string.device_low_battery_notice_os16);
            eVarE.v(R.string.OK, onClickListener);
            eVarE.r(true, b3.d.f2616a);
            jVarE = eVarE.E();
        }
        this.d = jVarE;
        if (jVarE != null) {
            l.c("OTADialogHelper", "LowBattery Dialog is showing");
            this.f12667a = true;
            ((j) this.d).setOnDismissListener(new b(this, 3));
            TextView textView = (TextView) ((j) this.d).findViewById(android.R.id.message);
            if (textView != null) {
                textView.setGravity(17);
            }
        }
    }

    public void p(BaseActivity baseActivity) {
        j jVar = (j) this.c;
        if (jVar != null && jVar.isShowing()) {
            l.c("OTADialogHelper", "VerifyRotating Dialog is already showing, ignore repeated call");
            return;
        }
        this.c = b(123470, baseActivity);
        if (((w1.e) this.f12675k) != null) {
            l.c("OTADialogHelper", "show rotating dialog!");
            ((j) this.c).show();
            ((w1.e) this.f12675k).G();
            EffectiveAnimationView effectiveAnimationView = (EffectiveAnimationView) ((j) this.c).findViewById(R.id.progress);
            if (effectiveAnimationView != null) {
                effectiveAnimationView.d();
            }
        }
    }
}
