package com.google.common.collect;

/* JADX INFO: loaded from: classes.dex */
public final class t0 extends r0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f6495b;
    public final /* synthetic */ ArrayTable c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(ArrayTable arrayTable, int i9) {
        super(arrayTable.columnKeyToIndex);
        this.f6495b = i9;
        switch (i9) {
            case 1:
                this.c = arrayTable;
                super(arrayTable.rowKeyToIndex);
                break;
            default:
                this.c = arrayTable;
                break;
        }
    }

    @Override // com.google.common.collect.r0
    public final String b() {
        switch (this.f6495b) {
            case 0:
                return "Column";
            default:
                return "Row";
        }
    }

    @Override // com.google.common.collect.r0
    public final Object c(int i9) {
        switch (this.f6495b) {
            case 0:
                return new s0(this.c, i9, 0);
            default:
                return new s0(this.c, i9, 1);
        }
    }

    @Override // com.google.common.collect.r0
    public final Object d(int i9, Object obj) {
        switch (this.f6495b) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // com.google.common.collect.r0, java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        switch (this.f6495b) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }
}
