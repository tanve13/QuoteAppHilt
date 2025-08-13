package com.tanveer.quoteapphilt.di

import com.tanveer.quoteapphilt.data.QuoteRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

//@module :  declares hilt module objects....(how to create dependencies)dependency ko mange krega
//installin :single single cheez ko module ko batega(singleton components::class)
// tells hilt that the provided dependencies should live as long as the app
//object : koi state ja fir kudh k depency ko store nai krta (define as an object instead of class
// REASON modules usually don't hold state and are the best used as singleton themeselevess.)
//@provides tells hilt how to create a quoterepository object
//@Singleton this ensures that hilt creates only one instance of quotesrepository across the app
//fun provideQuoteRepository():: this function returns a new instance of quoteRepository

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Provides
    @Singleton
    fun providesQuoteRepository():QuoteRepository{
        return QuoteRepository()
    }
}