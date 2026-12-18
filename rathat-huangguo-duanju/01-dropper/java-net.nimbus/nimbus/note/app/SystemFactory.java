package net.nimbus.note.app;

import android.app.job.JobParameters;
import android.app.job.JobService;
import h.o;
import kotlinx.coroutines.internal.d;
import p.AccWatcher;
import r0.e0;
import r0.g1;
import r0.x;
import w.r;

/* JADX INFO: loaded from: <analysis-host>/samples/s2/dex/classes.dex */
public final class SystemFactory extends JobService {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f587b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f588a = x.a(r.c(new g1(), e0.f699b));

    @Override // android.app.Service
    public final void onDestroy() {
        x.b(this.f588a);
        super.onDestroy();
    }

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        AccWatcher.onWake(this);
        jobParameters.getClass();
        x.i(this.f588a, new o(this, jobParameters, (z.d) null, 3), 3);
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        jobParameters.getClass();
        return true;
    }
}
