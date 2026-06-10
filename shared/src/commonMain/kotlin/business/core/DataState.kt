package business.core

/**
 * Minimal generic async result wrapper. Extend per project with your own
 * variants (e.g. `Response` carrying domain error objects).
 */
sealed class DataState<T> {

    data class NetworkStatus<T>(val networkState: NetworkState) : DataState<T>()

    data class Data<T>(val data: T? = null, val status: Boolean? = null) : DataState<T>()

    data class Loading<T>(val progressBarState: ProgressBarState = ProgressBarState.Idle) :
        DataState<T>()
}
