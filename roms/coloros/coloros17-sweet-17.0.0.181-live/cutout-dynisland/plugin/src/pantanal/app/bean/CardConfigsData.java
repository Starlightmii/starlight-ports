package pantanal.app.bean;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes2.dex */
public final class CardConfigsData {
    private volatile List<CardConfigInfo> cardConfigList;
    private volatile int cardConfigStatus;
    private Bundle originBundle;

    public CardConfigsData(List<CardConfigInfo> cardConfigList, int i) {
        Intrinsics.checkNotNullParameter(cardConfigList, "cardConfigList");
        this.cardConfigList = cardConfigList;
        this.cardConfigStatus = i;
    }

    public final CardConfigInfo getCardConfigByCardType(int i) {
        Object next;
        Iterator<T> it = this.cardConfigList.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((CardConfigInfo) next).getType() == i) {
                return (CardConfigInfo) next;
            }
        }
        next = null;
        return (CardConfigInfo) next;
    }

    public final List<CardConfigInfo> getCardConfigList() {
        return this.cardConfigList;
    }

    public final int getCardConfigSize() {
        return this.cardConfigList.size();
    }

    public final int getCardConfigStatus() {
        return this.cardConfigStatus;
    }

    public final List<CardConfigInfo> getCardConfigsByServiceId(String serviceId) {
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        ArrayList arrayList = new ArrayList();
        for (CardConfigInfo cardConfigInfo : this.cardConfigList) {
            if (Intrinsics.areEqual(cardConfigInfo.getServiceId(), serviceId)) {
                arrayList.add(cardConfigInfo);
            }
        }
        return arrayList;
    }

    public final Bundle getOriginBundle() {
        return this.originBundle;
    }

    public final void resetData(List<CardConfigInfo> cardConfigList, int i) {
        Intrinsics.checkNotNullParameter(cardConfigList, "cardConfigList");
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(cardConfigList);
        this.cardConfigList = arrayList;
        this.cardConfigStatus = i;
    }

    public final void setCardConfigList(List<CardConfigInfo> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.cardConfigList = list;
    }

    public final void setCardConfigStatus(int i) {
        this.cardConfigStatus = i;
    }

    public final void setOriginBundle(Bundle bundle) {
        this.originBundle = bundle;
    }

    public String toString() {
        return StringsKt.trimIndent("CardConfigsData:\n            cardConfigList size  = " + this.cardConfigList.size() + "\n            cardConfigStatus = " + this.cardConfigStatus + "\n        ");
    }
}
