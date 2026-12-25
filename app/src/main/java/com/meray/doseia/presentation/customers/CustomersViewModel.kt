package com.meray.doseia.presentation.customers

import androidx.lifecycle.ViewModel
import com.meray.core.data.repository.CrudRepository
import com.meray.core.data.repository.customer.CustomerRepository
import com.meray.core.model.Customer
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class CustomersViewModel @Inject constructor(
    private val repository: CrudRepository<Customer, String>
) : ViewModel(){
    //suspend fun customers() = repository.getAll()
    val customers = repository.getAll()
}