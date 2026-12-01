package com.app.tiktokcompose.di

import javax.inject.Qualifier
import javax.inject.Scope

@Qualifier
@Retention(AnnotationRetention.RUNTIME)
annotation class ApiKey

@Qualifier
@Retention(AnnotationRetention.RUNTIME)
annotation class BaseUrl

@Scope
@Retention(AnnotationRetention.RUNTIME)
annotation class FeatureScope
