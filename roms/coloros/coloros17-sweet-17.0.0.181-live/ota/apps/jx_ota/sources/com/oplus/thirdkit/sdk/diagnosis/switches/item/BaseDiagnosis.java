package com.oplus.thirdkit.sdk.diagnosis.switches.item;

import android.content.Context;
import com.oplus.thirdkit.sdk.diagnosis.data.AppInfoItem;
import com.oplus.thirdkit.sdk.diagnosis.resultBean.DiagnosisResult;
import com.oplus.thirdkit.sdk.diagnosis.resultBean.RepairResult;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public interface BaseDiagnosis {
    void detect(Context context, String str, DiagnosisResult diagnosisResult);

    default void detect(Context context, String str, DiagnosisResult diagnosisResult, List<AppInfoItem> list) {
    }

    void init(Context context);

    boolean isItemSupport(Context context, String str);

    void repair(Context context, String str, List<RepairResult> list);

    default void repair(Context context, String str, List<RepairResult> list, AppInfoItem appInfoItem) {
    }
}
