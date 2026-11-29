package com.google.common.collect;

/* JADX INFO: loaded from: classes.dex */
enum SortedLists$KeyAbsentBehavior {
    NEXT_LOWER { // from class: com.google.common.collect.SortedLists$KeyAbsentBehavior.1
        @Override // com.google.common.collect.SortedLists$KeyAbsentBehavior
        public int resultIndex(int i9) {
            return i9 - 1;
        }
    },
    NEXT_HIGHER { // from class: com.google.common.collect.SortedLists$KeyAbsentBehavior.2
        @Override // com.google.common.collect.SortedLists$KeyAbsentBehavior
        public int resultIndex(int i9) {
            return i9;
        }
    },
    INVERTED_INSERTION_INDEX { // from class: com.google.common.collect.SortedLists$KeyAbsentBehavior.3
        @Override // com.google.common.collect.SortedLists$KeyAbsentBehavior
        public int resultIndex(int i9) {
            return ~i9;
        }
    };

    SortedLists$KeyAbsentBehavior(v7 v7Var) {
    }

    public abstract int resultIndex(int i9);
}
