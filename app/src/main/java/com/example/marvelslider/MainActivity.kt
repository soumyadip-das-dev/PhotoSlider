package com.example.marvelslider

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.PagerSnapHelper
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView

    private lateinit var marvelList: ArrayList<MarvelModel>

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerView)

        marvelList = ArrayList()

        marvelList.add(
            MarvelModel(
                R.drawable.ironman,
                "Iron Man",
                "Genius, billionaire, playboy, philanthropist. Tony Stark creates a high-tech suit of armor to fight evil."
            )
        )

        marvelList.add(
            MarvelModel(
                R.drawable.thor,
                "Thor",
                "The God of Thunder, prince of Asgard, wielding the powerful hammer Mjolnir."
            )
        )

        marvelList.add(
            MarvelModel(
                R.drawable.captain,
                "Captain America",
                "The First Avenger, Steve Rogers is a super-soldier fighting for freedom and justice."
            )
        )

        marvelList.add(
            MarvelModel(
                R.drawable.hulk,
                "Hulk",
                "Bruce Banner, a scientist who transforms into a giant green monster when angry."
            )
        )

        marvelList.add(
            MarvelModel(
                R.drawable.spiderman,
                "Spider-Man",
                "Peter Parker, a teenager who gained spider-like abilities and protects New York City."
            )
        )

        recyclerView.layoutManager =
            LinearLayoutManager(
                this,
                LinearLayoutManager.HORIZONTAL,
                false
            )

        val snapHelper = PagerSnapHelper()
        snapHelper.attachToRecyclerView(recyclerView)

        recyclerView.adapter =
            MarvelAdapter(marvelList)
    }
}