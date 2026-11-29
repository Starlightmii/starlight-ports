package md;

import android.app.Activity;
import android.database.Cursor;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.u;
import com.coui.appcompat.progressbar.COUIInstallLoadProgress;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.ota.R;
import com.oplus.ota.enterprise.db.EnterpriseContentProvider;
import com.oplus.otaui.enterprise.ui.EnterpriseDownloadActivity;
import hg.k;
import ic.f;
import java.text.DecimalFormat;
import jd.e0;
import jd.g0;
import n8.g;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public class a extends u implements g0 {
    public View Y;
    public COUIInstallLoadProgress Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public TextView f11617a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public TextView f11618b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public EffectiveAnimationView f11619c0 = null;
    public View d0 = null;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public Activity f11620e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public EnterpriseDownloadActivity f11621f0;

    @Override // androidx.fragment.app.u
    public final View B(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        l.c("DownloadFragment", "onCreateView");
        View viewInflate = layoutInflater.inflate(R.layout.enterprise_fragment_download, viewGroup, false);
        this.Y = viewInflate;
        viewInflate.findViewById(R.id.static_bg);
        this.d0 = this.Y.findViewById(R.id.dynamic_package_status);
        this.f11619c0 = (EffectiveAnimationView) this.Y.findViewById(R.id.animation_view);
        TextView textView = (TextView) this.Y.findViewById(R.id.text_file_size);
        this.f11617a0 = textView;
        textView.setTypeface(Typeface.create("sans-serif-medium", 0));
        COUIInstallLoadProgress cOUIInstallLoadProgress = (COUIInstallLoadProgress) this.Y.findViewById(R.id.download_button);
        this.Z = cOUIInstallLoadProgress;
        cOUIInstallLoadProgress.setLongClickable(false);
        this.f11618b0 = (TextView) this.Y.findViewById(R.id.update_string);
        if ((this.f11620e0.getResources().getConfiguration().uiMode & 48) == 32) {
            this.f11619c0.setAnimation(R.raw.new_version_black);
        }
        this.f11618b0.setText(o(R.string.device_open_platform_update_step_desp_one_os16) + "\n" + o(R.string.open_platform_update_step_desp_two_os16));
        this.Z.setOnClickListener(new e0(this, 2));
        return this.Y;
    }

    @Override // androidx.fragment.app.u
    public final void C() {
        l.c("DownloadFragment", "onDestory");
        this.J = true;
    }

    @Override // androidx.fragment.app.u
    public final void E() {
        l.c("DownloadFragment", "onDetach");
        this.J = true;
        this.f11620e0 = null;
        this.f11621f0 = null;
    }

    @Override // androidx.fragment.app.u
    public final void I() {
        this.J = true;
        this.f11621f0.getClass();
        this.f11619c0 = (EffectiveAnimationView) this.Y.findViewById(R.id.animation_view);
        if ((this.f11620e0.getResources().getConfiguration().uiMode & 48) == 32) {
            this.f11619c0.setAnimation(R.raw.new_version_black);
        } else {
            this.f11619c0.setAnimation(R.raw.new_version);
        }
        try {
            this.f11619c0.getLayoutParams().height = this.f11620e0.getResources().getDisplayMetrics().heightPixels - 70;
            this.f11619c0.requestLayout();
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        this.f11619c0.d();
        k.J(this.d0, this.f11620e0);
    }

    @Override // androidx.fragment.app.u
    public final void K() {
        l.c("DownloadFragment", "onStart");
        this.J = true;
        try {
            y(oc.a.e(this.f11620e0));
        } catch (RuntimeException e3) {
            l.c("DownloadFragment", "RuntimeException" + e3.toString());
        }
    }

    public final void a0(int i9) {
        l.c("DownloadFragment", "changeToDownloadResultView");
        COUIInstallLoadProgress cOUIInstallLoadProgress = this.Z;
        if (cOUIInstallLoadProgress == null || this.f11617a0 == null) {
            return;
        }
        if (3 != i9 && 6 > i9) {
            l.c("DownloadFragment", "state: " + i9 + "is wrong, not change to download result view");
            return;
        }
        if (3 == i9) {
            cOUIInstallLoadProgress.setState(3);
            this.Z.setTextId(R.string.download_new);
        } else {
            cOUIInstallLoadProgress.setState(0);
            this.Z.setTextId(R.string.install_now);
        }
    }

    public final void b0(int i9) {
        long j2;
        l.c("DownloadFragment", "changeToDownloadingStateView");
        if (this.Z == null || this.f11617a0 == null) {
            return;
        }
        if (4 != i9 && 5 != i9 && 2 != i9) {
            l.c("DownloadFragment", "state: " + i9 + "is wrong, not change to has update view");
            return;
        }
        Cursor cursorQuery = this.f11620e0.getContentResolver().query(EnterpriseContentProvider.f7997b, null, null, null, null, null);
        long j3 = 0;
        long j4 = 0;
        if (cursorQuery != null) {
            while (cursorQuery.moveToNext()) {
                try {
                    j4 = cursorQuery.getLong(cursorQuery.getColumnIndex("downloadedSize"));
                } catch (Throwable th) {
                    cursorQuery.close();
                    throw th;
                }
            }
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        l.c("EnterpriseDBUtil", "getDownloadedSize = " + j4);
        long jF = oc.a.f(this.f11620e0);
        if (jF == 0) {
            j2 = 1;
        } else {
            j3 = j4;
            j2 = jF;
        }
        this.f11617a0.setText(String.format(n().getString(R.string.size_info), g.Y(this.f11620e0, j2)));
        this.f11617a0.setTypeface(Typeface.create("sans-serif-medium", 0));
        if (4 != i9 && 5 != i9) {
            d0("", j3, j2);
            this.Z.setState(1);
        } else {
            this.Z.setTextId(R.string.download_next);
            this.Z.setState(2);
            this.Z.setProgress((int) (((j3 * 1.0f) / j2) * 100.0f));
        }
    }

    public final void c0(String str, float f3) {
        float f10 = f3 * 100.0f;
        try {
            this.Z.setProgress((int) f10);
            String strValueOf = new DecimalFormat("##0.0").format(f10);
            if (g.s(f10)) {
                strValueOf = String.valueOf(100);
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.Z.setText(str + " " + strValueOf + g.s0(this.f11620e0));
        } catch (Exception e3) {
            l.g("DownloadFragment", "updateProgress percent= " + e3.toString());
        }
    }

    public final void d0(String str, long j2, long j3) {
        StringBuilder sbK = dc.a.k("[", j2, "] / [");
        sbK.append(j3);
        sbK.append("]");
        l.c("DownloadFragment", sbK.toString());
        if (0 == j3) {
            return;
        }
        float f3 = ((j2 * 1.0f) / j3) * 100.0f;
        try {
            this.Z.setProgress((int) f3);
            String strValueOf = new DecimalFormat("##0.0").format(f3);
            if (g.s(f3)) {
                strValueOf = String.valueOf(100);
            }
            this.Z.setText(str + " " + strValueOf + g.s0(this.f11620e0));
        } catch (Exception e3) {
            l.g("DownloadFragment", "updateProgress percent= " + e3.toString());
        }
    }

    @Override // androidx.fragment.app.u
    public final void w(Activity activity) {
        l.c("DownloadFragment", "onAttach");
        this.J = true;
        this.f11620e0 = activity;
        this.f11621f0 = (EnterpriseDownloadActivity) activity;
    }

    @Override // jd.g0
    public final void y(int i9) {
        COUIInstallLoadProgress cOUIInstallLoadProgress;
        dc.a.v(i9, "onStateChanged state=", "DownloadFragment");
        if (this.f11620e0 == null) {
            l.g("DownloadFragment", "mContext is null, cant not onStateChanged!");
        }
        if (i9 > 1 && (cOUIInstallLoadProgress = this.Z) != null) {
            cOUIInstallLoadProgress.setGravity(16);
        }
        if (this.Y != null) {
            if (i9 == 14) {
                a0(i9);
                return;
            }
            if (i9 == 18) {
                COUIInstallLoadProgress cOUIInstallLoadProgress2 = this.Z;
                if (cOUIInstallLoadProgress2 == null || this.f11617a0 == null) {
                    return;
                }
                cOUIInstallLoadProgress2.setState(1);
                this.f11617a0.setText("");
                c0(this.f11620e0.getString(R.string.btn_verifying), new f(this.f11620e0).d("ab_verifying_progress_float"));
                return;
            }
            switch (i9) {
                case 1:
                    l.c("DownloadFragment", "changeToHasUpdateStateView");
                    COUIInstallLoadProgress cOUIInstallLoadProgress3 = this.Z;
                    if (cOUIInstallLoadProgress3 != null && this.f11617a0 != null) {
                        if (1 == i9) {
                            cOUIInstallLoadProgress3.setState(0);
                            this.Z.setTextId(R.string.download_now);
                            this.f11617a0.setText(String.format(n().getString(R.string.size_info), g.Y(this.f11620e0, oc.a.f(this.f11620e0))));
                            this.f11617a0.setTypeface(Typeface.create("sans-serif-medium", 0));
                        } else {
                            l.c("DownloadFragment", "state: " + i9 + "is wrong, not change to has update view");
                        }
                        break;
                    }
                    break;
                case 2:
                    b0(i9);
                    break;
                case 3:
                    a0(i9);
                    break;
                case 4:
                case 5:
                    b0(i9);
                    break;
                case 6:
                    a0(i9);
                    break;
                case 7:
                    COUIInstallLoadProgress cOUIInstallLoadProgress4 = this.Z;
                    if (cOUIInstallLoadProgress4 != null && this.f11617a0 != null) {
                        cOUIInstallLoadProgress4.setTextId(R.string.btn_continue);
                        this.Z.setState(0);
                        this.f11617a0.setText("");
                        break;
                    }
                    break;
                case 8:
                    COUIInstallLoadProgress cOUIInstallLoadProgress5 = this.Z;
                    if (cOUIInstallLoadProgress5 != null && this.f11617a0 != null) {
                        cOUIInstallLoadProgress5.setState(1);
                        this.Z.setTextId(R.string.btn_unzipping);
                        this.f11617a0.setText("");
                        d0(this.f11620e0.getString(R.string.btn_unzipping), 0L, 100L);
                        break;
                    }
                    break;
                case 9:
                    COUIInstallLoadProgress cOUIInstallLoadProgress6 = this.Z;
                    if (cOUIInstallLoadProgress6 != null && this.f11617a0 != null) {
                        cOUIInstallLoadProgress6.setState(1);
                        this.f11617a0.setText("");
                        c0(this.f11620e0.getString(R.string.btn_unzipping), new f(this.f11620e0).d("ab_update_progress_float"));
                        break;
                    }
                    break;
                case 10:
                    COUIInstallLoadProgress cOUIInstallLoadProgress7 = this.Z;
                    if (cOUIInstallLoadProgress7 != null && this.f11617a0 != null) {
                        cOUIInstallLoadProgress7.setState(0);
                        this.Z.setTextId(R.string.vab_install_retry);
                        this.f11617a0.setText(R.string.download_fail_notice);
                        break;
                    }
                    break;
                case 11:
                    COUIInstallLoadProgress cOUIInstallLoadProgress8 = this.Z;
                    if (cOUIInstallLoadProgress8 != null && this.f11617a0 != null) {
                        cOUIInstallLoadProgress8.setState(1);
                        this.f11617a0.setText("");
                        c0(this.f11620e0.getString(R.string.btn_verifying), new f(this.f11620e0).d("ab_finalizing_progress_float"));
                        break;
                    }
                    break;
                case 12:
                    COUIInstallLoadProgress cOUIInstallLoadProgress9 = this.Z;
                    if (cOUIInstallLoadProgress9 != null && this.f11617a0 != null) {
                        cOUIInstallLoadProgress9.setTextId(R.string.btn_install);
                        this.Z.setState(0);
                        this.f11617a0.setText("");
                        break;
                    }
                    break;
            }
        }
    }
}
