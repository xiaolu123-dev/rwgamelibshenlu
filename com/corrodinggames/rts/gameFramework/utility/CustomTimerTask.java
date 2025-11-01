package com.corrodinggames.rts.gameFramework.utility;

/* renamed from: a.a.a.i */
/* loaded from: game-lib.jar:a/a/a/i.class */
public class CustomTimerTask implements Runnable {

    /* renamed from: a */
    boolean started;

    /* renamed from: b */
    String name;

    /* renamed from: c */
    private Runnable task;

    /* renamed from: f */
    private boolean cancelled;

    /* renamed from: g */
    private boolean scheduled;

    /* renamed from: h */
    private boolean paused;

    /* renamed from: i */
    private boolean stopped;

    /* renamed from: j */
    private Object lock = new Object();

    /* renamed from: d */
    private long delay = 0;

    /* renamed from: e */
    private long period = 0;

    public CustomTimerTask(String str, Runnable runnable) {
        this.name = str;
        this.task = runnable;
    }

    /* renamed from: a */
    public void start() {
        this.started = true;
        Thread thread = new Thread(this, this.name);
        thread.setDaemon(true);
        thread.start();
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x003e, code lost:
    
        r0 = r5.lock;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0044, code lost:
    
        monitor-enter(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0045, code lost:
    
        r5.paused = false;
        r5.cancelled = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0055, code lost:
    
        if (r5.delay <= 0) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0058, code lost:
    
        r5.lock.wait(r5.delay);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0066, code lost:
    
        r7 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0067, code lost:
    
        r7.printStackTrace();
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x00df, code lost:
    
        r5.task.run();
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x00c2 A[EDGE_INSN: B:106:0x00c2->B:59:0x00c2 BREAK  A[LOOP:2: B:51:0x009c->B:109:0x009c], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c7 A[Catch: all -> 0x00d8, TRY_ENTER, TryCatch #3 {, blocks: (B:53:0x00a3, B:54:0x00a8, B:57:0x00bb, B:60:0x00c3, B:62:0x00c7, B:65:0x00cf, B:68:0x00d4, B:56:0x00b7), top: B:86:0x00a3, inners: #0 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            Method dump skipped, instructions count: 248
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.corrodinggames.rts.gameFramework.utility.CustomTimerTask.run():void");
    }

    /* renamed from: a */
    public synchronized void scheduleAtFixedRate(long j) {
        schedule(j, 0L);
    }

    /* renamed from: a */
    public synchronized void schedule(long j, long j2) {
        this.delay = j;
        this.period = j2;
        if (this.scheduled) {
            throw new IllegalStateException("already scheduled");
        }
        this.scheduled = true;
        notify();
        synchronized (this.lock) {
            this.lock.notify();
        }
    }

    /* renamed from: b */
    public synchronized boolean isScheduled() {
        return this.scheduled;
    }

    /* renamed from: c */
    public synchronized boolean isNotScheduled() {
        return !isScheduled();
    }

    /* renamed from: d */
    public synchronized void pause() {
        synchronized (this.lock) {
            this.paused = true;
            this.lock.notify();
        }
    }

    /* renamed from: e */
    public synchronized void cancel() {
        this.scheduled = false;
        synchronized (this.lock) {
            this.cancelled = true;
            this.lock.notify();
        }
    }

    /* renamed from: f */
    public synchronized void stop() {
        cancel();
        this.stopped = true;
        notify();
    }
}
