package com.example.todoweathercompose.domain.util

sealed class OrderType {
    data object Ascending: OrderType()
    data object Descending: OrderType()
}