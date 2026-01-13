package com.example.examplemvvm.data.database.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.examplemvvm.domain.model.Quote

@Entity("quote_table")
data class QuoteEntity(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo("id") var id: Int = 0,
    @ColumnInfo("quote") var quote: String,
    @ColumnInfo(name = "author") var author: String
)

fun Quote.toDatabase() = QuoteEntity(quote = quote, author = author)