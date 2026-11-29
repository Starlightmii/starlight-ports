package org.apache.commons.lang3.time;

/* JADX INFO: loaded from: classes2.dex */
enum StopWatch$State {
    RUNNING { // from class: org.apache.commons.lang3.time.StopWatch$State.1
        @Override // org.apache.commons.lang3.time.StopWatch$State
        public boolean isStarted() {
            return true;
        }

        @Override // org.apache.commons.lang3.time.StopWatch$State
        public boolean isStopped() {
            return false;
        }

        @Override // org.apache.commons.lang3.time.StopWatch$State
        public boolean isSuspended() {
            return false;
        }
    },
    STOPPED { // from class: org.apache.commons.lang3.time.StopWatch$State.2
        @Override // org.apache.commons.lang3.time.StopWatch$State
        public boolean isStarted() {
            return false;
        }

        @Override // org.apache.commons.lang3.time.StopWatch$State
        public boolean isStopped() {
            return true;
        }

        @Override // org.apache.commons.lang3.time.StopWatch$State
        public boolean isSuspended() {
            return false;
        }
    },
    SUSPENDED { // from class: org.apache.commons.lang3.time.StopWatch$State.3
        @Override // org.apache.commons.lang3.time.StopWatch$State
        public boolean isStarted() {
            return true;
        }

        @Override // org.apache.commons.lang3.time.StopWatch$State
        public boolean isStopped() {
            return false;
        }

        @Override // org.apache.commons.lang3.time.StopWatch$State
        public boolean isSuspended() {
            return true;
        }
    },
    UNSTARTED { // from class: org.apache.commons.lang3.time.StopWatch$State.4
        @Override // org.apache.commons.lang3.time.StopWatch$State
        public boolean isStarted() {
            return false;
        }

        @Override // org.apache.commons.lang3.time.StopWatch$State
        public boolean isStopped() {
            return true;
        }

        @Override // org.apache.commons.lang3.time.StopWatch$State
        public boolean isSuspended() {
            return false;
        }
    };

    StopWatch$State(h0 h0Var) {
    }

    public abstract boolean isStarted();

    public abstract boolean isStopped();

    public abstract boolean isSuspended();
}
