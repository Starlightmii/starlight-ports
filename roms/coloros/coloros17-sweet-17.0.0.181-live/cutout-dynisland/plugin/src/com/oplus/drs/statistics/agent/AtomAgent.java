package com.oplus.drs.statistics.agent;

import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import com.oplus.drs.statistics.data.CommonBean;
import com.oplus.systemui.plugins.r8.AbstractC0423o8;
import com.oplus.systemui.plugins.r8.AbstractC0594uc;

/* JADX INFO: loaded from: classes2.dex */
public class AtomAgent {
    public static final Uri a = Uri.parse("content://com.oplus.atom.db_sys/atom_delegate");

    public static void recordAtomCommon(Context context, String str, CommonBean commonBean) {
        if (commonBean == null || context == null) {
            AbstractC0594uc.f("AtomAgent", "AtomAgent add Task error -- bean or context is null--" + commonBean + "," + context);
            return;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("appId", str);
        contentValues.put("appPackage", AbstractC0423o8.w(context));
        contentValues.put("logTag", commonBean.getLogTag());
        contentValues.put("eventID", commonBean.getEventID());
        contentValues.put("logMap", commonBean.getLogMap());
        try {
            context.getContentResolver().insert(a, contentValues);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
