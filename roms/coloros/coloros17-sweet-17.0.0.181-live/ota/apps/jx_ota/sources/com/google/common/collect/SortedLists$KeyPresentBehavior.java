package com.google.common.collect;

import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
enum SortedLists$KeyPresentBehavior {
    ANY_PRESENT { // from class: com.google.common.collect.SortedLists$KeyPresentBehavior.1
        @Override // com.google.common.collect.SortedLists$KeyPresentBehavior
        public <E> int resultIndex(Comparator<? super E> comparator, E e3, List<? extends E> list, int i9) {
            return i9;
        }
    },
    LAST_PRESENT { // from class: com.google.common.collect.SortedLists$KeyPresentBehavior.2
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.SortedLists$KeyPresentBehavior
        public <E> int resultIndex(Comparator<? super E> comparator, E e3, List<? extends E> list, int i9) {
            int size = list.size() - 1;
            while (i9 < size) {
                int i10 = ((i9 + size) + 1) >>> 1;
                if (comparator.compare(list.get(i10), e3) > 0) {
                    size = i10 - 1;
                } else {
                    i9 = i10;
                }
            }
            return i9;
        }
    },
    FIRST_PRESENT { // from class: com.google.common.collect.SortedLists$KeyPresentBehavior.3
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.SortedLists$KeyPresentBehavior
        public <E> int resultIndex(Comparator<? super E> comparator, E e3, List<? extends E> list, int i9) {
            int i10 = 0;
            while (i10 < i9) {
                int i11 = (i10 + i9) >>> 1;
                if (comparator.compare(list.get(i11), e3) < 0) {
                    i10 = i11 + 1;
                } else {
                    i9 = i11;
                }
            }
            return i10;
        }
    },
    FIRST_AFTER { // from class: com.google.common.collect.SortedLists$KeyPresentBehavior.4
        @Override // com.google.common.collect.SortedLists$KeyPresentBehavior
        public <E> int resultIndex(Comparator<? super E> comparator, E e3, List<? extends E> list, int i9) {
            return SortedLists$KeyPresentBehavior.LAST_PRESENT.resultIndex(comparator, e3, list, i9) + 1;
        }
    },
    LAST_BEFORE { // from class: com.google.common.collect.SortedLists$KeyPresentBehavior.5
        @Override // com.google.common.collect.SortedLists$KeyPresentBehavior
        public <E> int resultIndex(Comparator<? super E> comparator, E e3, List<? extends E> list, int i9) {
            return SortedLists$KeyPresentBehavior.FIRST_PRESENT.resultIndex(comparator, e3, list, i9) - 1;
        }
    };

    SortedLists$KeyPresentBehavior(v7 v7Var) {
    }

    public abstract <E> int resultIndex(Comparator<? super E> comparator, E e3, List<? extends E> list, int i9);
}
