package com.example.additem.ui

import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.additem.AddItemApplication
import com.example.additem.ui.home.HomeViewModel
import com.example.additem.ui.item.ItemDetailsViewModel
import com.example.additem.ui.item.ItemEditViewModel
import com.example.additem.ui.item.ItemEntryViewModel

object AppViewModelProvider {
    val Factory = viewModelFactory {
        // Initializer for ItemEditViewModel
        initializer {
            ItemEditViewModel(
                this.createSavedStateHandle(),
                addItemApplication().container.itemsRepository
            )
        }
        // Initializer for ItemEntryViewModel
        initializer {
            ItemEntryViewModel(addItemApplication().container.itemsRepository)
        }

        // Initializer for ItemDetailsViewModel
        initializer {
            ItemDetailsViewModel(
                this.createSavedStateHandle(),
                addItemApplication().container.itemsRepository
            )
        }

        // Initializer for HomeViewModel
        initializer {
            HomeViewModel(addItemApplication().container.itemsRepository)
        }
    }
}

fun CreationExtras.addItemApplication(): AddItemApplication =
    (this[AndroidViewModelFactory.APPLICATION_KEY] as AddItemApplication)
