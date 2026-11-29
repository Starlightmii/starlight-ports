package com.google.common.collect;

/* JADX INFO: loaded from: classes.dex */
public final class n0 extends e {
    public final /* synthetic */ int c;
    public final /* synthetic */ ArrayTable d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n0(ArrayTable arrayTable, int i9, int i10) {
        super(i9, 0);
        this.c = i10;
        this.d = arrayTable;
    }

    @Override // com.google.common.collect.e
    public final Object a(int i9) {
        switch (this.c) {
            case 0:
                return ArrayTable.access$000(this.d, i9);
            default:
                ArrayTable arrayTable = this.d;
                return arrayTable.at(i9 / arrayTable.columnList.size(), i9 % arrayTable.columnList.size());
        }
    }
}
