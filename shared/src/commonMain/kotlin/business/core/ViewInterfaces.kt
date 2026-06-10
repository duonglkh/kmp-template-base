package business.core

/**
 * Marker interfaces used by [BaseViewModel].
 * - [ViewEvent]        — UI-originated triggers (button taps, screen entry, ...)
 * - [ViewState]        — immutable screen state held by the ViewModel
 * - [ViewSingleAction] — one-shot effects (navigation, snackbar)
 */
interface ViewEvent
interface ViewState
interface ViewSingleAction
