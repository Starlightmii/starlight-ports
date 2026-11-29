package pantanal.app.instant;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public interface IInstantCardStatisticCallback {
    void onClickEvent(String str, String str2, String str3);

    void onStatisticsEvent(String str, String str2, Map<String, String> map, String str3);
}
