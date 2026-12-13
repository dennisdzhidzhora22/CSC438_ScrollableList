package com.example.scrollablelist.data

import com.example.scrollablelist.R
import com.example.scrollablelist.model.Photo

class Datasource {
    fun loadPhotos(): List<Photo> {
        return listOf<Photo>(
            Photo(R.string.photo1, R.drawable.img_0),
            Photo(R.string.photo2, R.drawable.img_1),
            Photo(R.string.photo3, R.drawable.img_2),
            Photo(R.string.photo4, R.drawable.img_3),
            Photo(R.string.photo5, R.drawable.img_4),
            Photo(R.string.photo6, R.drawable.img_5),
            Photo(R.string.photo7, R.drawable.img_6),
            Photo(R.string.photo8, R.drawable.img_7),
            Photo(R.string.photo9, R.drawable.img_8),
            Photo(R.string.photo10, R.drawable.img_9),
        )
    }
}