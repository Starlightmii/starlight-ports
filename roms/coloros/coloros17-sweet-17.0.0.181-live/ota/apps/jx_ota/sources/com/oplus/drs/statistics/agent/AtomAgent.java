package com.oplus.drs.statistics.agent;

import a.a;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import com.oplus.drs.core.provider.DcsCompatEventConverter;
import com.oplus.drs.statistics.data.CommonBean;
import u4.d;

/* JADX INFO: loaded from: classes.dex */
public class AtomAgent {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Uri f7760a = Uri.parse("content://com.oplus.atom.db_sys/atom_delegate");

    public static void recordAtomCommon(Context context, String str, CommonBean commonBean) {
        if (commonBean == null || context == null) {
            a.o("AtomAgent", "AtomAgent add Task error -- bean or context is null--" + commonBean + "," + context);
            return;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("appId", str);
        contentValues.put("appPackage", d.C(context));
        contentValues.put(DcsCompatEventConverter.EVT_LOG_TAG, commonBean.getLogTag());
        contentValues.put("eventID", commonBean.getEventID());
        contentValues.put(DcsCompatEventConverter.EVT_LOG_MAP, commonBean.getLogMap());
        try {
            context.getContentResolver().insert(f7760a, contentValues);
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }
}
