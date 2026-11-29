package yd;

import com.google.common.collect.m8;
import com.oplus.thirdkit.sdk.diagnosis.switches.DiagnosisUtil;
import com.oplus.thirdkit.sdk.diagnosis.switches.item.NotificationEnableDiagnosis;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13678a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13679b;
    public final /* synthetic */ Object c;

    public /* synthetic */ a(int i9, Object obj, Object obj2) {
        this.f13678a = i9;
        this.f13679b = obj;
        this.c = obj2;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f13678a) {
            case 0:
                return DiagnosisUtil.lambda$sortItemListByOrder$1((List) this.f13679b, (List) this.c, (NotificationEnableDiagnosis.Item) obj, (NotificationEnableDiagnosis.Item) obj2);
            case 1:
                return DiagnosisUtil.lambda$sortListByOrderList$2((List) this.f13679b, (List) this.c, (String) obj, (String) obj2);
            default:
                m8 m8Var = (m8) obj;
                m8 m8Var2 = (m8) obj2;
                Comparator comparator = (Comparator) this.f13679b;
                int iCompare = comparator == null ? 0 : comparator.compare(m8Var.getRowKey(), m8Var2.getRowKey());
                if (iCompare != 0) {
                    return iCompare;
                }
                Comparator comparator2 = (Comparator) this.c;
                return comparator2 != null ? comparator2.compare(m8Var.getColumnKey(), m8Var2.getColumnKey()) : 0;
        }
    }
}
