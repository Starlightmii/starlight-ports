package com.google.android.material.appbar;

import androidx.recyclerview.widget.RecyclerView;
import com.heytap.nearx.tangramconfig.stat.Const;
import com.oplus.ota.amapi.OtaAmapiOemClientHooks;
import com.oplus.otaui.activity.EntryActivity;
import com.oplus.otaui.activity.fragment.FragmentBusy;
import java.util.Arrays;
import jd.z;
import n8.l;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f5292b;
    public final /* synthetic */ Object c;

    public /* synthetic */ f(int i9, Object obj, int i10) {
        this.f5291a = i10;
        this.f5292b = i9;
        this.c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        int i9 = this.f5292b;
        Object obj = this.c;
        switch (this.f5291a) {
            case 0:
                COUIFloatingScrollingViewBehavior.lambda$restorePendingScrollOffset$1(i9, (RecyclerView) obj);
                break;
            case 1:
                OtaAmapiOemClientHooks.lambda$onDownloadFailed$5(i9, (String) obj);
                break;
            case 2:
                EntryActivity entryActivity = ((z) obj).f10503a;
                entryActivity.T = false;
                qd.f.d().h();
                entryActivity.C0(entryActivity.M);
                if (Arrays.asList(-37, -124).contains(Integer.valueOf(i9)) || n8.g.D0() == 1) {
                    if (i9 == -124) {
                        str = "The dm-verity is disable. Please check fastboot unlock status";
                    } else if (i9 == -43) {
                        str = "NOT_MATCH_COMPONENT_NAME";
                    } else if (i9 == -37) {
                        str = "The build type is mismatched. Please check the updated package";
                    } else if (i9 == -35) {
                        str = "METADATA_NOT_EXIST";
                    } else if (i9 == -34) {
                        str = "OTA_TYPE_NOT_EXIST";
                    } else if (i9 == -24) {
                        str = "NOT_MATCH_SECURITY_PATCH_VENDOR";
                    } else if (i9 == -23) {
                        str = "NOT_MATCH_SECURITY_PATCH";
                    } else if (i9 == -8) {
                        str = "FILE_NOT_EXIST";
                    } else if (i9 == -7) {
                        str = "READ_EXCEPTION";
                    } else if (i9 != -6) {
                        switch (i9) {
                            case -135:
                                str = "METADATA_LINES_NOT_EXIST";
                                break;
                            case -134:
                                str = "SUB_FILE_LIST_NOT_EXIST";
                                break;
                            case -133:
                                str = "ZIP_FILE_NOT_EXIST";
                                break;
                            case -132:
                                str = "SUB_FILES_NOT_EXIST";
                                break;
                            case -131:
                                str = "SIGN_TXT_NOT_EXIST";
                                break;
                            case -130:
                                str = "DOWNGRADE_TXT_NOT_EXIST";
                                break;
                            default:
                                switch (i9) {
                                    case -13:
                                        str = "NOT_MATCH_PREFIX";
                                        break;
                                    case Const.STEP_CONFIG_DOWNLOAD_NETWORK_NOTMATCH /* -12 */:
                                        str = "NOT_MATCH_NUMBER_VERSION";
                                        break;
                                    case Const.STEP_CONFIG_RESPONSE_CONFIG_CODE_ERROR /* -11 */:
                                        str = "NOT_MATCH_NV";
                                        break;
                                    case Const.STEP_CONFIG_CHECK_NETWORK_RETRY_END /* -10 */:
                                        str = "NOT_MATCH_PRODUCT_NAME";
                                        break;
                                    default:
                                        str = "";
                                        break;
                                }
                                break;
                        }
                    } else {
                        str = "NOT_INSTALL_PKG";
                    }
                    if (!str.isEmpty()) {
                        entryActivity.f8224n0.post(new a5.e(24, entryActivity, str));
                    }
                    l.c("EntryActivity", "toastVerifyError:".concat(str));
                }
                break;
            case 3:
                int i10 = FragmentBusy.N;
                ((FragmentBusy) obj).y0(i9);
                break;
            default:
                ((t.a) obj).e(i9);
                break;
        }
    }

    public /* synthetic */ f(Object obj, int i9, int i10) {
        this.f5291a = i10;
        this.c = obj;
        this.f5292b = i9;
    }
}
