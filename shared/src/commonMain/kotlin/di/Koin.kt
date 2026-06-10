package di

import business.core.AppDataStore
import business.core.AppDataStoreManager
import business.core.KtorHttpClient
import common.Context
import kotlinx.serialization.json.Json
import org.koin.dsl.module

/**
 * Minimal Koin module: JSON serializer, HTTP client, DataStore.
 * Add your ViewModels, repositories, use cases by appending `single { ... }`
 * / `factory { ... }` declarations.
 */
fun appModule(context: Context) = module {
    single { Json { isLenient = true; ignoreUnknownKeys = true } }
    single { KtorHttpClient.httpClient(get()) }
    single<AppDataStore> { AppDataStoreManager(context) }
}
