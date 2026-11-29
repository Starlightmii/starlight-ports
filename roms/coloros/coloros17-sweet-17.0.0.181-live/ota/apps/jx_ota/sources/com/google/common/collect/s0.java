package com.google.common.collect;

/* JADX INFO: loaded from: classes.dex */
public final class s0 extends r0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f6484b;
    public final int c;
    public final /* synthetic */ ArrayTable d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(ArrayTable arrayTable, int i9, int i10) {
        super(arrayTable.rowKeyToIndex);
        this.f6484b = i10;
        switch (i10) {
            case 1:
                this.d = arrayTable;
                super(arrayTable.columnKeyToIndex);
                this.c = i9;
                break;
            default:
                this.d = arrayTable;
                this.c = i9;
                break;
        }
    }

    @Override // com.google.common.collect.r0
    public final String b() {
        switch (this.f6484b) {
            case 0:
                return "Row";
            default:
                return "Column";
        }
    }

    @Override // com.google.common.collect.r0
    public final Object c(int i9) {
        switch (this.f6484b) {
            case 0:
                return this.d.at(i9, this.c);
            default:
                return this.d.at(this.c, i9);
        }
    }

    @Override // com.google.common.collect.r0
    public final Object d(int i9, Object obj) {
        switch (this.f6484b) {
            case 0:
                return this.d.set(i9, this.c, obj);
            default:
                return this.d.set(this.c, i9, obj);
        }
    }
}
