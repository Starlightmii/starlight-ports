package com.heytap.log.core;

/* JADX INFO: loaded from: classes.dex */
public final class f implements g {
    public g a;
    public boolean b;
    public j c;

    @Override // com.heytap.log.core.g
    public final void logan_clean() {
        g gVar = this.a;
        if (gVar != null) {
            gVar.logan_clean();
        }
    }

    @Override // com.heytap.log.core.g
    public final void logan_debug(boolean z) {
        g gVar = this.a;
        if (gVar != null) {
            gVar.logan_debug(z);
        }
    }

    @Override // com.heytap.log.core.g
    public final void logan_flush() {
        g gVar = this.a;
        if (gVar != null) {
            gVar.logan_flush();
        }
    }

    @Override // com.heytap.log.core.g
    public final void logan_init(String str, String str2, int i, String str3, String str4, int i2) {
        if (this.b) {
            return;
        }
        if (!CLoganProtocol.isCloganSuccess()) {
            this.a = null;
            return;
        }
        CLoganProtocol cLoganProtocol = new CLoganProtocol();
        this.a = cLoganProtocol;
        cLoganProtocol.setOnLoganProtocolStatus(this.c);
        this.a.logan_init(str, str2, i, str3, str4, 768000);
        this.b = true;
    }

    @Override // com.heytap.log.core.g
    public final void logan_open(String str) {
        g gVar = this.a;
        if (gVar != null) {
            gVar.logan_open(str);
        }
    }

    @Override // com.heytap.log.core.g
    public final void logan_write(int i, String str, long j, String str2, long j2) {
        g gVar = this.a;
        if (gVar != null) {
            gVar.logan_write(i, str, j, str2, j2);
        }
    }

    @Override // com.heytap.log.core.g
    public final void setOnLoganProtocolStatus(j jVar) {
        throw null;
    }
}
