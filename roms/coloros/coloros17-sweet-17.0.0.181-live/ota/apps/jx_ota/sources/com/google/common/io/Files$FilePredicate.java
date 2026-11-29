package com.google.common.io;

import com.google.common.base.w;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
enum Files$FilePredicate implements w {
    IS_DIRECTORY { // from class: com.google.common.io.Files$FilePredicate.1
        @Override // java.lang.Enum
        public String toString() {
            return "Files.isDirectory()";
        }

        @Override // com.google.common.io.Files$FilePredicate, com.google.common.base.w
        public boolean apply(File file) {
            return file.isDirectory();
        }
    },
    IS_FILE { // from class: com.google.common.io.Files$FilePredicate.2
        @Override // java.lang.Enum
        public String toString() {
            return "Files.isFile()";
        }

        @Override // com.google.common.io.Files$FilePredicate, com.google.common.base.w
        public boolean apply(File file) {
            return file.isFile();
        }
    };

    Files$FilePredicate(f fVar) {
    }

    @Override // com.google.common.base.w
    public abstract /* synthetic */ boolean apply(Object obj);
}
