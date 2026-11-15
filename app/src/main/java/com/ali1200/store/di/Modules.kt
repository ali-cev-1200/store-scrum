package com.ali1200.store.di

import android.content.Context
import androidx.room.Room
import com.ali1200.store.model.db.AppDatabase
import com.ali1200.store.model.net.createApiService
import com.ali1200.store.model.repository.cart.CartRepository
import com.ali1200.store.model.repository.cart.CartRepositoryImpl
import com.ali1200.store.model.repository.comment.CommentRepository
import com.ali1200.store.model.repository.comment.CommentRepositoryImpl
import com.ali1200.store.model.repository.product.ProductRepository
import com.ali1200.store.model.repository.product.ProductRepositoryImpl
import com.ali1200.store.model.repository.user.UserRepository
import com.ali1200.store.model.repository.user.UserRepositoryImpl
import com.ali1200.store.ui.features.cart.CategoryViewModel
import com.ali1200.store.ui.features.category.CartViewModel
import com.ali1200.store.ui.features.main.MainViewModel
import com.ali1200.store.ui.features.product.ProductViewModel
import com.ali1200.store.ui.features.profile.ProfileViewModel
import com.ali1200.store.ui.features.signIn.SignInViewModel
import com.ali1200.store.ui.features.signUp.SignUpViewModel
import org.koin.android.ext.koin.androidContext
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val myModules = module {

    single { androidContext().getSharedPreferences("data", Context.MODE_PRIVATE) }
    single { createApiService() }

    single { Room.databaseBuilder(androidContext(), AppDatabase::class.java, "app_dataBase.db").build() }

    single<UserRepository> { UserRepositoryImpl(get(), get()) }
    single<ProductRepository> { ProductRepositoryImpl(get(), get<AppDatabase>().productDao()) }
    single<CommentRepository> { CommentRepositoryImpl(get()) }
    single<CartRepository> { CartRepositoryImpl(get() , get()) }

 viewModel { CategoryViewModel(get()) }
    viewModel { ProfileViewModel(get()) }
    viewModel { ProductViewModel(get(), get(), get()) }
    viewModel { SignUpViewModel(get()) }
    viewModel { SignInViewModel(get()) }
    viewModel { (isNetConnected: Boolean) -> MainViewModel(get(), get() , isNetConnected) }
    viewModel { CartViewModel(get() , get()) }

}