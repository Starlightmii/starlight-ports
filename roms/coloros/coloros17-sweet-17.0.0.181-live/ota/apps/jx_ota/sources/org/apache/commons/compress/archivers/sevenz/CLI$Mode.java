package org.apache.commons.compress.archivers.sevenz;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
enum CLI$Mode {
    LIST("Analysing") { // from class: org.apache.commons.compress.archivers.sevenz.CLI$Mode.1
        @Override // org.apache.commons.compress.archivers.sevenz.CLI$Mode
        public void takeAction(f fVar, e eVar) {
            throw null;
        }
    };

    private final String message;

    CLI$Mode(String str, b bVar) {
        this.message = str;
    }

    public String getMessage() {
        return this.message;
    }

    public abstract void takeAction(f fVar, e eVar) throws IOException;
}
