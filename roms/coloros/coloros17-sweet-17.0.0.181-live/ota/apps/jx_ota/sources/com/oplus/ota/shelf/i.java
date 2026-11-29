package com.oplus.ota.shelf;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8146a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f8147b;

    public /* synthetic */ i(ArrayList arrayList, int i9) {
        this.f8146a = i9;
        this.f8147b = arrayList;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f8146a) {
            case 0:
                ShelfInfo shelfInfo = (ShelfInfo) obj;
                RUSShelfInfo rUSShelfInfo = new RUSShelfInfo();
                rUSShelfInfo.c = shelfInfo.f8137i;
                rUSShelfInfo.f8118a = shelfInfo.c;
                this.f8147b.add(rUSShelfInfo);
                break;
            default:
                ArrayList arrayList = this.f8147b;
                String str = (String) obj;
                if (!TextUtils.isEmpty(str)) {
                    try {
                        String[] strArrSplit = str.split("/", 5);
                        if (strArrSplit.length != 0) {
                            String str2 = strArrSplit[0];
                            xc.a aVar = new xc.a();
                            aVar.f13612a = "";
                            aVar.f13614e = "";
                            if ("s".equals(str2)) {
                                aVar.c = true;
                                aVar.f13612a = strArrSplit[1];
                                aVar.f13613b = Integer.parseInt(strArrSplit[2]);
                            } else {
                                aVar.c = false;
                                aVar.f13612a = strArrSplit[1];
                                aVar.f13613b = Integer.parseInt(strArrSplit[2]);
                                aVar.d = Integer.parseInt(strArrSplit[3]) * (-1);
                                aVar.f13614e = strArrSplit[4];
                            }
                            arrayList.add(aVar);
                        }
                    } catch (Exception e3) {
                        e3.printStackTrace();
                        n8.l.d("OpexUtils", e3.getMessage());
                    }
                    break;
                }
                break;
        }
    }
}
