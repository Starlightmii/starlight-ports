package com.heytap.log.dto;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class TraceConfigDto implements Serializable {
    private long beginTime;
    private String business;
    private String commons;
    private int console;
    private String encryClientId;
    private long endTime;
    private int exactMatchTracePkg;
    private int force;
    private String keyWords;
    private int level;
    private int maxLogSize;
    private String openid;
    private String phyid;
    private int queueSize;
    private int sample;
    private int timesPerDay;
    private long traceId;
    private String tracePkg;
    private int isUploaded = 0;
    private int src = 0;

    public final void A(int i) {
        this.exactMatchTracePkg = i;
    }

    public final void B(int i) {
        this.force = i;
    }

    public final void C(int i) {
        this.isUploaded = i;
    }

    public final void D(String str) {
        this.keyWords = str;
    }

    public final void E(int i) {
        this.level = i;
    }

    public final void F(int i) {
        this.maxLogSize = i;
    }

    public final void G(String str) {
        this.phyid = str;
    }

    public final void H(int i) {
        this.queueSize = i;
    }

    public final void I(int i) {
        this.sample = i;
    }

    public final void J(int i) {
        this.src = i;
    }

    public final void K(int i) {
        this.timesPerDay = i;
    }

    public final void L(long j) {
        this.traceId = j;
    }

    public final void M(String str) {
        this.tracePkg = str;
    }

    public final long a() {
        return this.beginTime;
    }

    public final String b() {
        return this.business;
    }

    public final int c() {
        return this.console;
    }

    public final String d() {
        return this.encryClientId;
    }

    public final long e() {
        return this.endTime;
    }

    public final int f() {
        return this.exactMatchTracePkg;
    }

    public final int g() {
        return this.force;
    }

    public final int h() {
        return this.isUploaded;
    }

    public final String i() {
        return this.keyWords;
    }

    public final int j() {
        return this.level;
    }

    public final int k() {
        return this.maxLogSize;
    }

    public final String l() {
        return this.openid;
    }

    public final String m() {
        return this.phyid;
    }

    public final int n() {
        return this.queueSize;
    }

    public final int o() {
        return this.sample;
    }

    public final int p() {
        return this.src;
    }

    public final int q() {
        return this.timesPerDay;
    }

    public final long r() {
        return this.traceId;
    }

    public final String s() {
        return this.tracePkg;
    }

    public final boolean t() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        return jCurrentTimeMillis >= this.beginTime && jCurrentTimeMillis <= this.endTime;
    }

    public final String toString() {
        return "TraceConfigDto{business='" + this.business + "', traceId=" + this.traceId + ", encryClientId='" + this.encryClientId + "', force=" + this.force + ", tracePkg='" + this.tracePkg + "', beginTime=" + this.beginTime + ", endTime=" + this.endTime + ", exactMatchTracePkg=" + this.exactMatchTracePkg + ", level=" + this.level + ", console=" + this.console + ", maxLogSize=" + this.maxLogSize + ", timesPerDay=" + this.timesPerDay + ", queueSize=" + this.queueSize + ", sample=" + this.sample + ", openid='" + this.openid + "', phyid='" + this.phyid + "', keyWords='" + this.keyWords + "', commons='" + this.commons + "', isUploaded=" + this.isUploaded + ", src=" + this.src + '}';
    }

    public final void u(long j) {
        this.beginTime = j;
    }

    public final void v(String str) {
        this.business = str;
    }

    public final void w(String str) {
        this.commons = str;
    }

    public final void x(int i) {
        this.console = i;
    }

    public final void y(String str) {
        this.encryClientId = str;
    }

    public final void z(long j) {
        this.endTime = j;
    }
}
