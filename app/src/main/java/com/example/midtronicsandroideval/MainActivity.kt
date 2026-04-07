package com.example.midtronicsandroideval

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val profileFragment = ProfileFragment()
        val countriesFragment = CountriesFragment()

        setCurrentScreen(profileFragment)

        val bottomNavigationView = findViewById<BottomNavigationView>(R.id.bottom_navigation)
        bottomNavigationView.setOnItemSelectedListener {
            when (it.itemId) {
                R.id.profile -> setCurrentScreen(profileFragment)
                R.id.countries -> setCurrentScreen(countriesFragment)
            }
            true
        }

        val topBar = findViewById<MaterialToolbar>(R.id.top_bar)
        topBar.setTitle(R.string.profile_fragment_header)
    }

    fun setCurrentScreen(fragment: Fragment) =
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container_view, fragment)
            .commit()
}