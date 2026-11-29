package com.heytap.nearx.tangramconfig.business;

import dc.a;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class ConfigResult {
    private int code;
    private File file;

    public ConfigResult(File file, int i9) {
        this.file = file;
        this.code = i9;
    }

    public int getCode() {
        return this.code;
    }

    public File getFile() {
        return this.file;
    }

    public void setCode(int i9) {
        this.code = i9;
    }

    public void setFile(File file) {
        this.file = file;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ConfigResult{file=");
        sb2.append(this.file);
        sb2.append(", code=");
        return a.g(sb2, this.code, '}');
    }
}
