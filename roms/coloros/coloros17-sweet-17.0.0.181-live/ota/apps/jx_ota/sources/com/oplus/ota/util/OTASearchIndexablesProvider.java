package com.oplus.ota.util;

import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.provider.SearchIndexablesContract;
import android.provider.SearchIndexablesProvider;
import com.heytap.backup.sdk.common.utils.Constants;
import com.oplus.ota.R;
import com.oplus.otaui.activity.AppointmentActivity;
import com.oplus.otaui.activity.EntryActivity;
import com.oplus.otaui.activity.OtaFeatureSelectActivity;
import hd.b;
import hd.t;
import n8.l;
import ub.a;

/* JADX INFO: loaded from: classes2.dex */
public class OTASearchIndexablesProvider extends SearchIndexablesProvider {
    public static final int[] c = {R.string.about_device, R.string.new_app_label};
    public static final int[] d = {R.string.new_app_label, R.string.update, R.string.upgrade, R.string.software_upgrade};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f8194e = {R.string.about_device, R.string.new_app_label, R.string.more_settings, R.string.auto_update_settings};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f8195f = {R.string.auto_update_settings, R.string.auto_update, R.string.auto_upgrade, R.string.auto_download};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int[] f8196g = {R.string.about_device, R.string.new_app_label, R.string.more_settings, R.string.appointment_label};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int[] f8197h = {R.string.appointment_label, R.string.appointment_activity_label, R.string.appointment, R.string.beta_version, R.string.internal_test_version, R.string.alpha_version};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f8198a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f8199b;

    public static String a(Context context, int[] iArr) {
        StringBuilder sb2 = new StringBuilder();
        int length = iArr.length;
        for (int i9 = 0; i9 < length; i9++) {
            sb2.append(context.getString(iArr[i9]));
            if (i9 != length - 1) {
                sb2.append(Constants.DataMigration.SPLIT_TAG);
            }
        }
        return sb2.toString();
    }

    public static String b(String str, boolean z10) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(Constants.DataMigration.SPLIT_TAG);
        sb2.append(z10 ? "enable" : "disable");
        return sb2.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean onCreate() {
        this.f8198a = b.b(getContext());
        this.f8199b = b.c(getContext());
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Cursor queryNonIndexableKeys(String[] strArr) {
        l.c("OTASearchIndexablesProvider", "queryNonIndexableKeys start");
        MatrixCursor matrixCursor = new MatrixCursor(SearchIndexablesContract.NON_INDEXABLES_KEYS_COLUMNS);
        Context context = getContext();
        boolean z10 = false;
        boolean z11 = this.f8199b || t.a(context).c() || a.f(context);
        boolean z12 = !z11;
        matrixCursor.addRow(new Object[]{b("ota_entry", z12)});
        matrixCursor.addRow(new Object[]{b("ota_settings_entry", z12)});
        if (!z11 && this.f8198a) {
            z10 = true;
        }
        matrixCursor.addRow(new Object[]{b("appointment_entry", z10)});
        if (z11) {
            l.c("OTASearchIndexablesProvider", "dismiss all indexable keys");
        } else if (!this.f8198a) {
            l.c("OTASearchIndexablesProvider", "No appointment entry, dismiss appointment indexable key");
        }
        return matrixCursor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Cursor queryRawData(String[] strArr) {
        l.c("OTASearchIndexablesProvider", "queryRawData enter");
        Context context = getContext();
        String[] strArr2 = SearchIndexablesContract.INDEXABLES_RAW_COLUMNS;
        MatrixCursor matrixCursor = new MatrixCursor(strArr2);
        if (!this.f8199b && !t.a(context).c()) {
            Object[] objArr = new Object[strArr2.length];
            objArr[0] = 1;
            objArr[1] = context.getString(R.string.new_app_label);
            objArr[6] = a(context, c);
            objArr[2] = a(context, d);
            objArr[3] = null;
            objArr[4] = null;
            objArr[5] = null;
            objArr[12] = "ota_entry";
            objArr[8] = Integer.valueOf(R.drawable.notice_logo);
            objArr[10] = "com.oplus.ota";
            objArr[9] = "com.oplus.ota.MAIN";
            objArr[7] = EntryActivity.class.getName();
            objArr[11] = EntryActivity.class.getName();
            objArr[13] = -1;
            matrixCursor.addRow(objArr);
            Object[] objArr2 = new Object[strArr2.length];
            objArr2[0] = 2;
            objArr2[1] = context.getString(R.string.auto_update_settings);
            objArr2[6] = a(context, f8194e);
            objArr2[2] = a(context, f8195f);
            objArr2[3] = null;
            objArr2[4] = null;
            objArr2[5] = null;
            objArr2[12] = "ota_settings_entry";
            objArr2[8] = Integer.valueOf(R.drawable.notice_logo);
            objArr2[10] = "com.oplus.ota";
            objArr2[9] = "oplus.intent.action.Ota_Feature_Select";
            objArr2[7] = OtaFeatureSelectActivity.class.getName();
            objArr2[11] = OtaFeatureSelectActivity.class.getName();
            objArr2[13] = -1;
            matrixCursor.addRow(objArr2);
            if (this.f8198a) {
                Object[] objArr3 = new Object[strArr2.length];
                objArr3[0] = 3;
                objArr3[1] = context.getString(R.string.appointment_label);
                objArr3[6] = a(context, f8196g);
                objArr3[2] = a(context, f8197h);
                objArr3[3] = null;
                objArr3[4] = null;
                objArr3[5] = null;
                objArr3[12] = "appointment_entry";
                objArr3[8] = Integer.valueOf(R.drawable.notice_logo);
                objArr3[10] = "com.oplus.ota";
                objArr3[9] = "oplus.intent.action.ota_appointment";
                objArr3[7] = AppointmentActivity.class.getName();
                objArr3[11] = AppointmentActivity.class.getName();
                objArr3[13] = -1;
                matrixCursor.addRow(objArr3);
            }
        }
        return matrixCursor;
    }

    public final Cursor queryXmlResources(String[] strArr) {
        return new MatrixCursor(SearchIndexablesContract.INDEXABLES_XML_RES_COLUMNS);
    }
}
