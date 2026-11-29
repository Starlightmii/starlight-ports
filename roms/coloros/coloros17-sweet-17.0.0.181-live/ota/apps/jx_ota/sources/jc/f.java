package jc;

import android.content.ContentValues;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.heytap.mspsdk.constants.MspSdkCode;
import com.oplus.ota.db.PackageListInfo;
import hd.x;
import hd.y;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.stream.Stream;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public final class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10433a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f10434b;
    public PackageListInfo c;
    public Handler d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f10435e;

    public /* synthetic */ f() {
    }

    public void a() {
        int i9;
        String str;
        l.c("PatchPackageSotaRunnable", "doPatch now!");
        int i10 = 0;
        while (true) {
            PackageListInfo packageListInfo = this.c;
            if (i10 >= packageListInfo.f7943a.size()) {
                return;
            }
            String str2 = (String) packageListInfo.f7943a.get(i10);
            if (((Integer) packageListInfo.c.get(i10)).intValue() != 31) {
                l.c("PatchPackageSotaRunnable", str2 + " is full package.");
            } else if (((Integer) packageListInfo.B.get(i10)).intValue() == 0) {
                StringBuilder sbU = androidx.view.e.u(str2, " ,patchResult = ");
                sbU.append(packageListInfo.B.get(i10));
                sbU.append(" patchResult is patch_success");
                l.c("PatchPackageSotaRunnable", sbU.toString());
            } else {
                String str3 = (String) packageListInfo.f7951p.get(i10);
                File file = !TextUtils.isEmpty(str3) ? new File(str3) : null;
                if (TextUtils.isEmpty(str3) || !(file == null || file.exists())) {
                    l.c("PatchPackageSotaRunnable", str2 + " ,filePath is empty or null");
                    packageListInfo.B.set(i10, -2000);
                    packageListInfo.C.set(i10, "patch_file_not_exist");
                    this.f10435e = true;
                } else {
                    l.c("PatchPackageSotaRunnable", str2 + " patchPath = " + str3);
                    String strH = com.oplus.ota.shelf.g.h(this.f10434b, (String) packageListInfo.f7943a.get(i10));
                    File file2 = TextUtils.isEmpty(strH) ? null : new File(strH);
                    if (TextUtils.isEmpty(strH) || !(file2 == null || file2.exists())) {
                        l.c("PatchPackageSotaRunnable", str2 + " ,installedPkgCodePath is empty or null");
                        packageListInfo.B.set(i10, -2001);
                        packageListInfo.C.set(i10, "base_file_not_exist");
                        this.f10435e = true;
                    } else {
                        l.c("PatchPackageSotaRunnable", "installedPkgCodePath = " + strH);
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append((String) packageListInfo.f7943a.get(i10));
                        sb2.append("_");
                        File file3 = new File(hd.e.k(), androidx.view.e.p(sb2, (String) packageListInfo.f7944b.get(i10), ".apk"));
                        String str4 = (String) packageListInfo.f7951p.get(i10);
                        String absolutePath = file3.getAbsolutePath();
                        String str5 = (String) packageListInfo.A.get(i10);
                        l.c("PatchUtil", n8.g.J("calling doPatch(%s, %s, %s, %s)", str4, strH, absolutePath, str5));
                        if (Stream.of((Object[]) new String[]{str4, strH, absolutePath, str5}).anyMatch(new com.oplus.account.netrequest.intercepter.g(12))) {
                            l.d("PatchUtil", "doPatch failed, invalid param!");
                            i9 = -2003;
                        } else {
                            try {
                                if (u4.d.U(strH, absolutePath, str4)) {
                                    File file4 = new File(absolutePath);
                                    if (file4.exists()) {
                                        String strN = hd.e.n(file4);
                                        if (str5.equals(strN)) {
                                            ec.g.e(file4);
                                            i9 = 0;
                                        } else {
                                            l.d("PatchUtil", "doPatch failed, file md5 mismatch, destFile md5=" + strN + " database Md5=" + str5);
                                            i9 = -2002;
                                        }
                                    } else {
                                        l.d("PatchUtil", "doPatch failed, destFile NOT exists");
                                        i9 = -2005;
                                    }
                                } else {
                                    l.d("PatchUtil", "doPatch failed, BspathUtils.patchFile return false");
                                    i9 = -2004;
                                }
                            } catch (IOException e3) {
                                l.e("PatchUtil", "doPatch failed, got IOException", e3);
                                i9 = -2008;
                            }
                        }
                        if (i9 != 0) {
                            switch (i9) {
                                case -2005:
                                    str = "dest_file_not_exists";
                                    break;
                                case -2004:
                                    str = "patch_result_failed";
                                    break;
                                case -2003:
                                    str = "patch_invalid_param";
                                    break;
                                case -2002:
                                    str = "patch_md5_no_match_reason";
                                    break;
                                default:
                                    str = "other_error";
                                    break;
                            }
                        } else {
                            str = "patch_success";
                        }
                        packageListInfo.B.set(i10, Integer.valueOf(i9));
                        packageListInfo.C.set(i10, str);
                        if (i9 != 0) {
                            this.f10435e = true;
                        }
                    }
                }
            }
            i10++;
        }
    }

    public final void b(int i9) {
        switch (this.f10433a) {
            case 0:
                dc.a.m(i9, "setResult ,result = ", "PatchPackageSotaRunnable");
                ic.f.f9938f.p("status_verify_ota_package", false);
                boolean z10 = i9 == 0;
                Message messageObtainMessage = this.d.obtainMessage(12005);
                messageObtainMessage.getData().putBoolean("isSuccess", z10);
                messageObtainMessage.getData().putInt("failedReason", i9);
                this.d.sendMessage(messageObtainMessage);
                break;
            default:
                dc.a.m(i9, "setResult ,result = ", "VerifyDownloadedPackageRunnable");
                ic.f.f9938f.p("status_verify_ota_package", false);
                boolean z11 = i9 == 0;
                Message messageObtainMessage2 = this.d.obtainMessage(MspSdkCode.CODE_FAILED_GET_DOWNLOAD_INFO);
                Bundle bundle = new Bundle();
                bundle.putBoolean("result", z11);
                bundle.putInt("failedReason", i9);
                bundle.putBoolean("autoDownload", this.f10435e);
                messageObtainMessage2.setData(bundle);
                this.d.sendMessage(messageObtainMessage2);
                break;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f10433a) {
            case 0:
                l.c("PatchPackageSotaRunnable", "PatchPackageSotaRunnable start");
                long jK = ic.b.f9933g.k();
                ic.f.f9938f.p("status_verify_ota_package", true);
                if (dd.a.L(this.f10434b, jK)) {
                    a();
                    if (this.f10435e) {
                        this.f10435e = false;
                        a();
                    }
                    if (this.f10435e) {
                        l.c("PatchPackageSotaRunnable", "setMultiPatchResult");
                        ArrayList arrayListK = com.oplus.ota.shelf.g.k();
                        l.c("PatchPackageSotaRunnable", "shelfMultiInstallList = " + arrayListK.toString());
                        Iterator it = arrayListK.iterator();
                        while (it.hasNext()) {
                            String[] strArrSplit = ((String) it.next()).split(":");
                            StringBuilder sb2 = new StringBuilder("mDownloadInfo packageName = ");
                            PackageListInfo packageListInfo = this.c;
                            sb2.append(packageListInfo.f7943a.toString());
                            l.c("PatchPackageSotaRunnable", sb2.toString());
                            for (String str : strArrSplit) {
                                if (packageListInfo.f7943a.contains(str)) {
                                    int iIndexOf = packageListInfo.f7943a.indexOf(str);
                                    if (((Integer) packageListInfo.B.get(iIndexOf)).intValue() != -1 && ((Integer) packageListInfo.B.get(iIndexOf)).intValue() != 0) {
                                        for (String str2 : strArrSplit) {
                                            if (packageListInfo.f7943a.contains(str2)) {
                                                int iIndexOf2 = packageListInfo.f7943a.indexOf(str2);
                                                if (((Integer) packageListInfo.B.get(iIndexOf2)).intValue() == -1 || ((Integer) packageListInfo.B.get(iIndexOf2)).intValue() == 0) {
                                                    l.c("PatchPackageSotaRunnable", "set " + str2 + " patch fail cause PATCH_MULTI_ERROR");
                                                    packageListInfo.B.set(iIndexOf2, -2006);
                                                    packageListInfo.C.set(iIndexOf2, "patch_multi_error");
                                                }
                                            }
                                        }
                                    }
                                    break;
                                }
                            }
                        }
                    } else {
                        l.c("PatchPackageSotaRunnable", "All patches successfully! no need setMultiPatchResult");
                    }
                    for (int i9 = 0; i9 < this.c.f7943a.size(); i9++) {
                        l.c("PatchPackageSotaRunnable", "patchResult = " + this.c.B.get(i9) + " patch_fail_reason = " + ((String) this.c.C.get(i9)));
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("md5", (String) this.c.f7945e.get(i9));
                        contentValues.put("patch_result", (Integer) this.c.B.get(i9));
                        contentValues.put("patch_fail_reason", (String) this.c.C.get(i9));
                        ic.b.f9933g.f9934a.getContentResolver().update(ic.c.f9935a, contentValues, "md5=?", new String[]{(String) contentValues.get("md5")});
                        try {
                            int iIntValue = ((Integer) this.c.B.get(i9)).intValue();
                            if (31 == ((Integer) this.c.c.get(i9)).intValue()) {
                                File file = new File((String) this.c.f7951p.get(i9));
                                if (file.exists()) {
                                    l.d("PatchPackageSotaRunnable", "delete downloaded patch file " + ((String) this.c.f7951p.get(i9)) + ", result=" + file.delete());
                                }
                            }
                            if ((30 == ((Integer) this.c.c.get(i9)).intValue() || 31 == ((Integer) this.c.c.get(i9)).intValue()) && iIntValue != 0 && iIntValue != -1) {
                                File file2 = new File(hd.e.k(), ((String) this.c.f7943a.get(i9)) + "_" + ((String) this.c.f7944b.get(i9)) + ".apk");
                                if (file2.exists()) {
                                    l.d("PatchPackageSotaRunnable", "delete downloaded patch apk file " + file2.getAbsolutePath() + ", result=" + file2.delete());
                                }
                            }
                        } catch (Exception e3) {
                            l.c("PatchPackageSotaRunnable", "error occur while cleaning files:" + e3.getMessage());
                        }
                    }
                    if (this.c.B.contains(0) || this.c.B.contains(-1)) {
                        b(0);
                    } else {
                        b(-2004);
                        ic.i.f9941f.p("is_support_app_patch", false);
                        ic.f.f9938f.p("clear_data_query_again", true);
                    }
                } else {
                    l.c("PatchPackageSotaRunnable", "apk doPatch space not enough!");
                    b(-2007);
                }
                break;
            default:
                PackageListInfo packageListInfo2 = this.c;
                if (packageListInfo2 == null) {
                    b(-8);
                } else {
                    l.g("VerifyDownloadedPackageRunnable", "info.path.size() = " + packageListInfo2.f7951p.size());
                    String str3 = (String) packageListInfo2.f7951p.get(0);
                    if (str3 == null || str3.isEmpty()) {
                        l.c("VerifyDownloadedPackageRunnable", "filePath is empty or null");
                        b(-8);
                    } else {
                        l.g("VerifyDownloadedPackageRunnable", "filePath = ".concat(str3));
                        boolean zD = ec.g.d(new File(hd.e.m()));
                        Context context = this.f10434b;
                        l.d("VerifyDownloadedPackageRunnable", "chmodResult = " + (zD && ec.g.d(hd.e.g()) && ec.g.d(new File(str3))));
                        l.c("VerifyDownloadedPackageRunnable", "Ota state is status_verify_ota_package, cannot pause");
                        b(y.b(context, Arrays.asList(new x(str3)), 30, false));
                    }
                }
                break;
        }
    }

    public f(Context context, PackageListInfo packageListInfo, Handler handler, boolean z10) {
        this.f10434b = context;
        this.c = packageListInfo;
        this.d = handler;
        this.f10435e = z10;
    }
}
