package tw.com.ts.tsnovelette.worker

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject
import tw.com.ts.tsnovelette.domain.NovelSiteRepository

@HiltWorker
class SiteInitializationWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted params: WorkerParameters,
    private val repository: NovelSiteRepository
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        repository.initializeSitesIfEmpty()
        return Result.success()
    }
}
