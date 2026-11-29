package com.oplus.ota.shelf;

import defpackage.rd;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class NotifyBean {

    @rd("packageNames")
    public List<String> mPackageNames = new ArrayList();

    @rd("businessCode")
    public List<String> mBusinessCode = new ArrayList();

    public boolean hasBusinessCode() {
        List<String> list = this.mBusinessCode;
        return (list == null || list.isEmpty()) ? false : true;
    }
}
