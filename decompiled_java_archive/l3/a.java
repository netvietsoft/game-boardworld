package l3;

import com.badlogic.gdx.utils.z;
import java.net.HttpURLConnection;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ThreadPoolExecutor f67840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z<Object, HttpURLConnection> f67841b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z<Object, Object> f67842c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final z<Object, Future<?>> f67843d;

    /* JADX INFO: renamed from: l3.a$a, reason: collision with other inner class name */
    public class ThreadFactoryC1552a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public AtomicInteger f67844a = new AtomicInteger();

        public ThreadFactoryC1552a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, "NetThread" + this.f67844a.getAndIncrement());
            thread.setDaemon(true);
            return thread;
        }
    }

    public a(int i10) {
        boolean z10 = i10 == Integer.MAX_VALUE;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(z10 ? 0 : i10, i10, 60L, TimeUnit.SECONDS, (BlockingQueue<Runnable>) (z10 ? new SynchronousQueue() : new LinkedBlockingQueue()), new ThreadFactoryC1552a());
        this.f67840a = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(!z10);
        this.f67841b = new z<>();
        this.f67842c = new z<>();
        this.f67843d = new z<>();
    }
}
