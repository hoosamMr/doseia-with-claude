package com.meray.doseia.di

import com.meray.core.data.repository.CrudRepository
import com.meray.core.data.repository.customer.CustomerRepository
import com.meray.core.data.repository.customer.CustomerRepositoryImp
import com.meray.core.data.repository.job.InMemoryJobRepository
import com.meray.core.data.repository.job.JobRepository
import com.meray.core.data.roomdb.customer.CustomerDao
import com.meray.core.model.Customer
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import android.content.Context
import com.meray.core.data.repository.customer.InMemoryCustomerRepository
import com.meray.core.data.roomdb.DoseiaDatabase
import dagger.hilt.android.qualifiers.ApplicationContext
@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides @Singleton fun provideCustomerDao(
        @ApplicationContext context: Context
    ): CustomerDao = DoseiaDatabase.getDatabase(context).customerDao

    @Provides @Singleton fun provideRoomCustomerRepository(
        customerDao: CustomerDao
    ): CrudRepository<Customer, String> =
        CustomerRepositoryImp(customerDao)

    @Provides
    @Singleton
    fun provideInMemoryCustomerRepository(): CustomerRepository =
        InMemoryCustomerRepository()

    @Provides
    @Singleton
    fun provideJobRepository(
        customerRepository: CustomerRepository
    ): JobRepository = InMemoryJobRepository(customerRepository)

}
